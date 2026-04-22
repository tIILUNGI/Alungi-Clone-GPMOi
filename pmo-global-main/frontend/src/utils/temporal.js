import dayjs from 'dayjs';
import utc from 'dayjs/plugin/utc';
import customParseFormat from 'dayjs/plugin/customParseFormat';

dayjs.extend(utc);
dayjs.extend(customParseFormat);

const OFFSET_PATTERN = /([zZ]|[+-]\d{2}:?\d{2})$/;

const pad = (value, size = 2) => String(value ?? '').padStart(size, '0');

const buildFromStructured = (value) => {
  if (value == null || typeof value !== 'object') {
    return null;
  }

  if (value instanceof Date) {
    return value.toISOString();
  }

  if (typeof value.toISOString === 'function') {
    try {
      return value.toISOString();
    } catch (error) {
      return null;
    }
  }

  if (typeof value.epochSecond === 'number' || typeof value.seconds === 'number') {
    const seconds = typeof value.epochSecond === 'number' ? value.epochSecond : value.seconds;
    const nanos = value.nano ?? value.nanoOfSecond ?? value.nanos ?? 0;
    const millis = seconds * 1_000 + Math.floor(nanos / 1_000_000);
    return new Date(millis).toISOString();
  }

  if (typeof value.year === 'number' && typeof value.monthValue === 'number' && typeof value.dayOfMonth === 'number') {
    const hour = value.hour ?? value.hours ?? 0;
    const minute = value.minute ?? value.minutes ?? 0;
    const second = value.second ?? value.seconds ?? 0;
    const millisecond = value.milli ?? value.millis ?? Math.floor((value.nano ?? 0) / 1_000_000);
    let iso = `${pad(value.year, 4)}-${pad(value.monthValue)}-${pad(value.dayOfMonth)}T${pad(hour)}:${pad(minute)}:${pad(second)}`;

    if (millisecond && millisecond > 0) {
      iso += `.${pad(millisecond, 3)}`;
    }

    if (typeof value.offset === 'string' && value.offset.trim() !== '') {
      iso += value.offset;
    } else if (typeof value.offsetSeconds === 'number') {
      const totalMinutes = Math.trunc(value.offsetSeconds / 60);
      const sign = totalMinutes >= 0 ? '+' : '-';
      const abs = Math.abs(totalMinutes);
      const hoursOffset = Math.trunc(abs / 60);
      const minutesOffset = abs % 60;
      iso += `${sign}${pad(hoursOffset)}:${pad(minutesOffset)}`;
    }

    return iso;
  }

  if (typeof value.timestamp === 'number') {
    return new Date(value.timestamp).toISOString();
  }

  return null;
};

export const toDayjs = (value, { assumeUtc = false } = {}) => {
  if (value == null) {
    return null;
  }

  if (dayjs.isDayjs(value)) {
    return value;
  }

  if (value instanceof Date) {
    const parsed = dayjs(value);
    return parsed.isValid() ? parsed : null;
  }

  if (typeof value === 'number') {
    const parsed = dayjs(value);
    return parsed.isValid() ? parsed : null;
  }

  if (typeof value === 'string') {
    const trimmed = value.trim();
    if (!trimmed) {
      return null;
    }

    if (OFFSET_PATTERN.test(trimmed)) {
      const parsed = dayjs.utc(trimmed);
      return parsed.isValid() ? parsed.local() : null;
    }

    const parsed = dayjs(trimmed);
    if (parsed.isValid()) {
      return assumeUtc ? parsed.utc().local() : parsed;
    }

    const normalized = trimmed.replace(' ', 'T');
    const fallback = dayjs(normalized);
    if (fallback.isValid()) {
      return assumeUtc ? fallback.utc().local() : fallback;
    }

    return null;
  }

  const structured = buildFromStructured(value);
  if (structured) {
    return toDayjs(structured, { assumeUtc });
  }

  return null;
};

export const formatDateDisplay = (value, format = 'MMM D, YYYY') => {
  const parsed = toDayjs(value);
  return parsed ? parsed.format(format) : '—';
};

export const formatDateTimeDisplay = (value, format = 'MMM D, YYYY HH:mm') => {
  const parsed = toDayjs(value);
  return parsed ? parsed.format(format) : '—';
};

export const formatTimeDisplay = (value, format = 'HH:mm') => {
  const parsed = toDayjs(value);
  return parsed ? parsed.format(format) : '—';
};

export const diffInMinutes = (target, reference) => {
  const end = toDayjs(target);
  const start = reference ? toDayjs(reference) : dayjs();
  if (!end || !start) {
    return null;
  }
  return end.diff(start, 'minute');
};

export const diffInHours = (target, reference) => {
  const end = toDayjs(target);
  const start = reference ? toDayjs(reference) : dayjs();
  if (!end || !start) {
    return null;
  }
  return end.diff(start, 'hour');
};

export const diffInSeconds = (target, reference) => {
  const end = toDayjs(target);
  const start = reference ? toDayjs(reference) : dayjs();
  if (!end || !start) {
    return null;
  }
  return end.diff(start, 'second');
};

export const diffInMilliseconds = (target, reference) => {
  const end = toDayjs(target);
  const start = reference ? toDayjs(reference) : dayjs();
  if (!end || !start) {
    return null;
  }
  return end.diff(start);
};

export const isAfterNow = (value) => {
  const parsed = toDayjs(value);
  return parsed ? parsed.isAfter(dayjs()) : false;
};

export const toIsoUtcString = (value) => {
  const parsed = toDayjs(value);
  return parsed ? parsed.toDate().toISOString() : null;
};

export const toLocalDate = (value) => {
  const parsed = toDayjs(value);
  return parsed ? parsed.toDate() : null;
};

export const startOfDay = (value) => {
  const parsed = toDayjs(value);
  return parsed ? parsed.startOf('day') : null;
};

export default {
  toDayjs,
  formatDateDisplay,
  formatDateTimeDisplay,
  formatTimeDisplay,
  diffInMinutes,
  diffInHours,
  diffInSeconds,
  diffInMilliseconds,
  isAfterNow,
  toIsoUtcString,
  toLocalDate,
  startOfDay
};
