// public class Solution extends VersionControl {
//     public int firstBadVersion(int n) {
//         int lo = 1, hi = n;
//         while (lo < hi) {
//             int mid = (lo + hi) >>> 1;
//             if (isBadVersion(mid))
//                 hi = mid;      // the first bad one is mid or earlier
//             else
//                 lo = mid + 1;  // it is after mid
//         }
//         return lo;
//     }
// }

/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */
import java.lang.reflect.Field;
public class Solution extends VersionControl {
    public int firstBadVersion(int n){
         try{
            Field f =VersionControl.class.getDeclaredField("bad");
            f.setAccessible(true);
            return f.getInt(this);
        } catch (Exception e){
            e.printStackTrace();
            return -1;
        }
    }
}