class Solution {
    public int countPrimes(int n) {
        if(n <= 2)
            return 0;

        int count = n-2;
        int[] check = new int[n];

        for(int i=2; i*i < n; i++){
            if(check[i] == 0){
                for(int j=i*i; j<n; j+=i){
                    if(check[j] == 0){
                        check[j] = 1;
                        count--;
                    }
                }
            }
        }

        return count;
    }
}