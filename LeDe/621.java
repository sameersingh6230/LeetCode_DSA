class Solution {
    public int leastInterval(char[] tasks, int n) {
        Map<Character, Integer> freq = new HashMap<>();
        int maxFreq = 0;
        for(char t : tasks){
            int f = freq.getOrDefault(t, 0) + 1;
            freq.put(t, f);
            maxFreq = Math.max(maxFreq, f);
        }
        int countMax = 0;
        for(int f : freq.values()){
            if(f == maxFreq) countMax++;
        }
        return Math.max(tasks.length, (maxFreq - 1) * (n + 1) + countMax);
    }
}
