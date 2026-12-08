class Solution {

    static class Info implements Comparable<Info> {
        char ch;
        int freq;

        public Info(char ch, int freq) {
            this.ch = ch;
            this.freq = freq;
        }

        @Override
        public int compareTo(Info info) {
            return info.freq - this.freq;
        }

    }

    public String reorganizeString(String s) {

        PriorityQueue<Info> pq = new PriorityQueue<>();

        int[] freq = new int[26];
        for(int i=0;i<s.length();i++) {
            freq[s.charAt(i) - 'a']++;
        }

        for(int i=0;i<26;i++) {
            if(freq[i] != 0) {
                pq.add(new Info((char)('a' + i), freq[i]));
            }
        }

        StringBuilder sb = new StringBuilder("");
        int seat = 0;
        while(!pq.isEmpty()) {
            Info info = pq.remove();
            if(seat == 0 || info.ch != sb.charAt(seat-1)) {
                sb.append(info.ch);
                seat++;
                info.freq--;
                if(info.freq > 0) {
                    pq.add(info);
                }
            } else {
                if(pq.isEmpty()) return "";
                Info second = pq.remove();
                sb.append(second.ch);
                seat++;
                second.freq--;
                if(second.freq > 0) {
                    pq.add(second);
                }
                pq.add(info);
            }
        }
        return sb.toString();
    }
}