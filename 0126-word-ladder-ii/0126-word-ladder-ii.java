class Solution {
    String b;
    HashMap<String,Integer> mpp;
    List<List<String>> ans;
    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
        ans=new ArrayList<>();
        HashSet<String> st=new HashSet<>();
        for(int i=0;i<wordList.size();i++){
            st.add(wordList.get(i));
        }
        mpp=new HashMap<>();
        Queue<String> q=new LinkedList<>();
        b=beginWord;
        q.offer(beginWord);
        st.remove(beginWord);
        mpp.put(beginWord,1);
        while(!q.isEmpty()){
            String str=q.poll();
            int steps=mpp.get(str);
            if(str.equals(endWord)) break;
            for(int i=0;i<str.length();i++){
                for(char ch='a';ch<='z';ch++){
                    char[] chararr=str.toCharArray();
                    chararr[i]=ch;
                    String replacedWord=new String(chararr);
                    if(st.contains(replacedWord)){
                        q.offer(replacedWord);
                        mpp.put(replacedWord,steps+1);
                        st.remove(replacedWord);
                    }
                }
            }
        }
        if(mpp.containsKey(endWord)){
            List<String> seq=new ArrayList<>();
            seq.add(endWord);
            dfs(endWord,seq);
        }
        return ans;
    }
    public void dfs(String endWord, List<String> seq){
        if(endWord.equals(b)){
            List<String> dup=new ArrayList<String>(seq);
            Collections.reverse(dup);
            ans.add(dup);
            return;
        }
        int steps=mpp.get(endWord);
        for(int i=0;i<endWord.length();i++){
            for(char ch='a';ch<='z';ch++){
                char[] chararr=endWord.toCharArray();
                chararr[i]=ch;
                String replacedWord=new String(chararr);
                if(mpp.containsKey(replacedWord) && mpp.get(replacedWord)+1==steps){
                    seq.add(replacedWord);
                    dfs(replacedWord,seq);
                    seq.remove(seq.size()-1);
                }
            }
        }
    }
}