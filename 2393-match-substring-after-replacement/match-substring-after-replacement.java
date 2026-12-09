class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
       int n = s.length();
       int m = sub.length();

       boolean[][] match = new boolean[128][128];

       for(char[] map : mappings){
          match[map[0]][map[1]] = true; 
       }   

       for(int i =0;i<=n-m;i++){
          
           boolean valid = true;

           for(int j = 0 ;j< m;j++){
              char subChar = sub.charAt(j);
              char sChar = s.charAt(i + j);

              if(subChar != sChar && !match[subChar][sChar]){
                  valid = false;
                  break;
              }
           }
           if(valid){
            return true;
           }
       }
       return false;
    }
}