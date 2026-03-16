//shuffle array
class Solution {
    public int[] shuffle(int[] nums, int n) {
        int j=0;
        int [] ans=new int[2*n];
        for(int i=0;i<n;i++){
         ans[j]=nums[i];
         j++;
         ans[j]=nums[i+n];
         j++;
        }
        return ans;
    }
}
//concat of array
class Solution {
    public int[] getConcatenation(int[] nums) {
        int []a=new int[2*nums.length];
        for(int j=0;j<nums.length;j++){
            a[j]=nums[j];
            a[j+nums.length]=nums[j];
        }
        return a;
    }
}
//valid perfect square
class Solution {
public static boolean isPerfectSquare(int num) {
    if (num < 0) return false;
    
    int root = (int) Math.sqrt(num);
    return (root * root == num);
}
 
    }
//backspace string 
class Solution {
    public boolean backspaceCompare(String s, String t) {

        StringBuilder sb = new StringBuilder();
        StringBuilder b = new StringBuilder();

        // process string s
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '#') {
                if (sb.length() > 0) {
                    sb.deleteCharAt(sb.length() - 1);
                }
            } else {
                sb.append(s.charAt(i));
            }
        }

        // process string t
        for (int j = 0; j < t.length(); j++) {
            if (t.charAt(j) == '#') {
                if (b.length() > 0) {
                    b.deleteCharAt(b.length() - 1);
                }
            } else {
                b.append(t.charAt(j));
            }
        }

        return sb.toString().equals(b.toString());
    }
}
//move zeros
class Solution {
    public void moveZeroes(int[] nums) {
       int l=0;
       for(int i=0;i<nums.length;i++){
        if(nums[i]!=0){
        int temp=nums[l];
        nums[l]=nums[i];
        nums[i]=temp;
        l++;
       }
       }
    }
}
//search in sorted array
class Solution {
    public int search(int[] nums, int target) {
        
for(int i=0;i<nums.length;i++){
    if(nums[i]==target)
    return i;
}
return -1;
    }
}
//valid number
class Solution {
    public boolean isNumber(String s) {
        s = s.trim();
        
        boolean seenDigit = false;
        boolean seenDot = false;
        boolean seenE = false;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (Character.isDigit(c)) {
                seenDigit = true;
            } else if (c == '.') {
                if (seenDot || seenE) return false;
                seenDot = true;
            } else if (c == 'e' || c == 'E') {
                if (seenE || !seenDigit) return false;
                seenE = true;
                seenDigit = false; 
            } else if (c == '+' || c == '-') {
                if (i != 0 && s.charAt(i - 1) != 'e' && s.charAt(i - 1) != 'E') {
                    return false;
                }
            } else {
                return false;
            }
        }

            return seenDigit;
    }
}
