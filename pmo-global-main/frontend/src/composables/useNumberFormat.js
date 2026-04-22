import { computed } from 'vue';

export function useNumberFormat(valueRef, { locale, style='plain', maximumFractionDigits=1 } = {}) {
  // Formatação de número genérica com suporte a computed
  const formatNumber = (value) => {
    if (value == null) return '';
    try {
      if (style === 'compact') {
        return new Intl.NumberFormat(locale, { notation: 'compact', maximumFractionDigits }).format(value);
      }
      return new Intl.NumberFormat(locale, { maximumFractionDigits }).format(value);
    } catch {
      return String(value);
    }
  };

  // Formatação de percentagem
  const formatPercentage = (value, decimals = 1) => {
    if (value == null || isNaN(value)) return '0%';
    try {
      return `${Number(value).toFixed(decimals)}%`;
    } catch {
      return '0%';
    }
  };

  // Se valueRef for fornecido, retorna computed (comportamento antigo)
  if (valueRef) {
    return computed(() => formatNumber(valueRef.value));
  }

  // Se não, retorna as funções de formatação (novo comportamento)
  return {
    formatNumber,
    formatPercentage
  };
}
