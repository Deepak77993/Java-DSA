class Solution {
    public int revNum(int num) {
        int newNum = 0;
        while (num > 0) {
            int a = num % 10;
            newNum = newNum * 10 + a;
            num = num / 10;
        }
        return newNum;
    }

    public boolean isSameAfterReversals(int num) {
        int b = revNum(num);
        int c = revNum(b);
        return c == num;
    }
}