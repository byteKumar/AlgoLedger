class Solution {
    public int romanToInt(String s) {
        int answer = 0;
        for(int i=0;i<s.length();i++){
            int current = values(s.charAt(i));
            if(i+1<s.length() && current<values(s.charAt(i+1))){
                answer -= current;
            } else {
                answer += current;
            }
        }
        return answer;
    }

    private int values(char symbol) {
        return switch (symbol) {
            case 'I' -> 1;
            case 'V' -> 5;
            case 'X' -> 10;
            case 'L' -> 50;
            case 'C' -> 100;
            case 'D' -> 500;
            case 'M' -> 1000;
            default -> throw new IllegalArgumentException("Unknow Symbol: " + symbol);
        };
    }
}
