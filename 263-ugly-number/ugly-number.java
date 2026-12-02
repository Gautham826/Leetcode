class Solution {
    public boolean isUgly(int n) {
        int t = n;
        if(n<=0){
            return false;
        }
        while (t > 1) {
            if (t % 2 == 0) {
                t = t / 2;
            } else if (t % 3 == 0) {
                t /= 3;
            } else if (t % 5 == 0) {
                t /= 5;
            } else {
                return false;
            }
        }
        return true;
    }
}
