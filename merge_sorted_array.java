class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = 0;
        int j = 0;
        int k = 0;
        int[] a = new int[m+n];
        while(i<m && j <n){
            if(nums1[i] > nums2[j]){
                   a[k++] =  nums2[j++];
            }else{
                a[k++] = nums1[i++];
            }
        }
        while(i<m){
            a[k++] = nums1[i++];
        }
        while(j<n){
            a[k++] = nums2[j++];
        }
        System.arraycopy(a, 0, nums1, 0,m);
    }
}