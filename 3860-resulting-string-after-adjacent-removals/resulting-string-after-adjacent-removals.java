// class Solution {
//     // the two neighbours of every letter
//     private static final String[] NEAR = new String[128];
//     static {
//         for (int i = 0; i < 26; i++)
//             NEAR['a' + i] = "" + (char) ('a' + (i + 25) % 26) + (char) ('a' + (i + 1) % 26);
//     }

//     public String resultingString(String s) {
//         StringBuilder stack = new StringBuilder(" ");
//         for (char ch : s.toCharArray())
//             if (NEAR[ch].indexOf(stack.charAt(stack.length() - 1)) >= 0)
//                 stack.setLength(stack.length() - 1);
//             else
//                 stack.append(ch);
//         return stack.substring(1);
//     }
// }

class Solution {
    public String resultingString(String s) {
        StringBuilder sb=new StringBuilder();
        for(char ch:s.toCharArray()){
            if(sb.length()>=1){
                int diff=Math.abs(ch-sb.charAt(sb.length()-1));
                if(diff==1 || diff==25){
                    sb.deleteCharAt(sb.length()-1);
                    continue;
                }
            }
            sb.append(ch);
        }
        return sb.toString();
    }
}