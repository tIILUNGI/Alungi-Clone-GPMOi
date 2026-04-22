import { ref, onUnmounted } from 'vue';

export function useExamTimer(totalSeconds, onExpire){
  const remaining = ref(totalSeconds);
  const warning = ref(false);
  let interval = setInterval(() => {
    remaining.value--;
    if(remaining.value <= 300) warning.value = true;
    if(remaining.value <= 0){ clearInterval(interval); onExpire && onExpire(); }
  }, 1000);
  onUnmounted(()=> clearInterval(interval));
  return { remaining, warning };
}