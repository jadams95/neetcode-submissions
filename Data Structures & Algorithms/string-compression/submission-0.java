class Solution {
    public int compress(char[] chars) {
        int read = 0, write = 0;

        while(read < chars.length){
            char current = chars[read];
            int runStart = read;

            while(read < chars.length && chars[read] == current){
                read++;
            }

            int count = read - runStart;
            chars[write++] = current;

            if(count > 1){
                for(char digit: String.valueOf(count).toCharArray()){
                    chars[write++] = digit;
                }
            }
        }
        return write;
    }
}