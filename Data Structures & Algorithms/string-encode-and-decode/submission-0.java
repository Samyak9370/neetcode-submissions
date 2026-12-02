
class Solution {

    public String encode(List<String> strs) {
           StringBuilder s=new StringBuilder("");
        for(String st:strs){
            s.append(st.length());
            s.append("#");
            s.append(st);
        }
        return s.toString();
    }
public List<String> decode(String str) {
    ArrayList<String> as = new ArrayList<>();
    int i = 0;

    while (i < str.length()) {
        int j = i;

        while (str.charAt(j) != '#') {
            j++;
        }

        int len = Integer.parseInt(str.substring(i, j));

        String word = str.substring(j + 1, j + 1 + len);

        as.add(word);

        i = j + 1 + len;
    }

    return as;
}
}
