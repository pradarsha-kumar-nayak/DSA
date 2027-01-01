/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int lft=1;
        int rit=n;

        while(lft < rit){

            int mid = lft + (rit - lft) / 2;

            if(!isBadVersion(mid)){
                lft=mid+1;
                
            }else{
                
                rit=mid;
            }
        }

        return lft;
    }
}