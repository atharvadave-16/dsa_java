class Solution {
    public int fib(int n) {
       if(n==0 ){
        return 0;
       }
       if(n == 1){
        return 1;
       }

       return fib(n-1) + fib(n-2);

    }
}

// Pattern: Recursion (two branches)
// Base cases: fib(0)=0, fib(1)=1 (keep them separate!)
// Recurrence: fib(n) = fib(n-1) + fib(n-2)
// TC: O(2^n) | SC: O(n) recursion stack
// Improvement: memoization → O(n)