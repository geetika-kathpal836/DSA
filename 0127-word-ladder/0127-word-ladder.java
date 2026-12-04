class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        if(beginWord==endWord)return 1;
        HashSet<String> st=new HashSet<>();
        Queue<Pair> q=new LinkedList<>();
        for(int i=0;i<wordList.size();i++){
            st.add(wordList.get(i));
        }
        st.remove(beginWord);
        q.offer(new Pair(beginWord,1));
        while(!q.isEmpty()){
            String str=q.peek().st;
            int steps=q.peek().number;
            if(str.equals(endWord)) return steps;
            q.poll();
            for(int i=0;i<str.length();i++){
                for(char ch='a';ch<='z';ch++){
                    char[] replacedchararr=str.toCharArray();
                    replacedchararr[i]=ch;
                    String newword=new  String(replacedchararr);
                    if(st.contains(newword)){
                        st.remove(newword);
                        q.offer(new Pair(newword,steps+1));
                    }
                }
            }
        }
        return 0;
    }
}
class Pair{
    String st;
    int number;
    Pair(String st, int number){
        this.st=st;
        this.number=number;
    }
}