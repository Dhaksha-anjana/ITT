//laongest palindromic string
class Solution {
    public String longestPalindrome(String s) {
        int n = s.length();
        int start = 0;
        int max = 1;

        for (int i = 0; i < n; i++) {
            int l = i;
            int r = i;

            while (l >= 0 && r < n && s.charAt(l) == s.charAt(r)) {
                if (r - l + 1 > max) {
                    start = l;
                    max = r - l + 1;
                }
                l--;
                r++;
            }

            l = i;
            r = i + 1;

            while (l >= 0 && r < n && s.charAt(l) == s.charAt(r)) {
                if (r - l + 1 > max) {
                    start = l;
                    max = r - l + 1;
                }
                l--;
                r++;
            }
        }

        return s.substring(start, start + max);
    }
}
//merge k sorted array
class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        if (lists == null || lists.length == 0) return null;
        return merge(lists, 0, lists.length - 1);
    }

    ListNode merge(ListNode[] lists, int l, int r) {
        if (l == r) return lists[l];
        int mid = (l + r) / 2;
        ListNode left = merge(lists, l, mid);
        ListNode right = merge(lists, mid + 1, r);
        return mergeTwo(left, right);
    }

    ListNode mergeTwo(ListNode a, ListNode b) {
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;

        while (a != null && b != null) {
            if (a.val < b.val) {
                curr.next = a;
                a = a.next;
            } else {
                curr.next = b;
                b = b.next;
            }
            curr = curr.next;
        }

        if (a != null) curr.next = a;
        else curr.next = b;

        return dummy.next;
    }
}
//add two numbers
class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);
        ListNode temp = dummy;
        int carry = 0;

        while (l1 != null || l2 != null || carry != 0) {
            int sum = carry;

            if (l1 != null) {
                sum += l1.val;
                l1 = l1.next;
            }

            if (l2 != null) {
                sum += l2.val;
                l2 = l2.next;
            }

            carry = sum / 10;
            temp.next = new ListNode(sum % 10);
            temp = temp.next;
        }

        return dummy.next;
    }
}
//add digits
class Solution {
    public int addDigits(int num) {
        if(num<10)
        {
            return num;
        }
         return 1 + (num - 1) % 9;
    }
}
//find child having ball
class Solution {
    public int numberOfChild(int n, int k) {   
        int c=2*(n-1);
        int r=k%c;
        if(r<n)
        {
            return r;
        }
        else{
            return c-r;
        }
    }
}
//convert digit to hexadecimal 
class Solution {
    public String toHex(int num) {
        if (num == 0) return "0";
        
        char[] hexChars = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        StringBuilder sb = new StringBuilder();
        
        // A 32-bit integer can have at most 8 hex digits
        int count = 0;
        while (num != 0 && count < 8) {
            // Get the last 4 bits using a mask (15 is 1111 in binary)
            int lastFourBits = num & 15;
            sb.append(hexChars[lastFourBits]);
            
            // Unsigned right shift by 4 bits
            num >>>= 4;
            count++;
        }
        
        // The characters were added from right to left, so reverse them
        return sb.reverse().toString();
    }
}

//integer break
class Solution {
    public int integerBreak(int n) {
        if (n == 2) return 1;
        if (n == 3) return 2;
        
        int product = 1;
        while (n > 4) {
            product *= 3;
            n -= 3;
        }
        product *= n;
        
        return product;
    }
}   