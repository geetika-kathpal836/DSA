class Solution {
    public String findOrder(String[] words) {
        // code here
        StringBuilder sb=new StringBuilder();
        ArrayList<ArrayList<Character>> arrl=new ArrayList<>();
        for(int i=0;i<26;i++){
            arrl.add(new ArrayList<Character>());
        }
        int[] exists=new int[26];
        int[] indegree=new int[26];
        for(String s:words){
            for(char ch:s.toCharArray()){
                exists[ch-'a']=1;
            }
        }
        for(int i=0;i<words.length-1;i++){
            String s1=words[i];
            String s2=words[i+1];
            if(s1.length()>s2.length() && s1.startsWith(s2)) return "";
            for(int j=0;j<Math.min(s1.length(),s2.length());j++){
                if(s1.charAt(j)!=s2.charAt(j)){
                    arrl.get(s1.charAt(j)-'a').add(s2.charAt(j));
                    indegree[s2.charAt(j)-'a']++;
                    break;
                }
            }
        }
        Queue<Character> q=new LinkedList<>();
        int totalexists=0;
        for(int i=0;i<26;i++){
            if(exists[i]==1){
                totalexists++;
                if(indegree[i]==0){
                    q.offer((char)(i+'a'));
                }
            }
        }
        
        int cnt=0;
        while(!q.isEmpty()){
            char c=q.poll();
            cnt++;
            sb.append(c);
            for(int i=0;i<arrl.get(c-'a').size();i++){
                
                indegree[arrl.get(c-'a').get(i)-'a']--;
                if(indegree[arrl.get(c-'a').get(i)-'a']==0){
                    q.offer(arrl.get(c-'a').get(i));
                }
            }
        }
        if(cnt==totalexists) return sb.toString();
        return "";
    }
}