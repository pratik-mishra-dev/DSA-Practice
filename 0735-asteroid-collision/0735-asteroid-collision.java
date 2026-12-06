
class Solution {
    public int[] asteroidCollision(int[] nums) {
        Stack<Integer> st = new Stack<>();

        int n = nums.length;
        for (int i = 0; i < n; i++) {
            if (nums[i] > 0 || st.size() == 0)
                st.push(nums[i]);

            else if (nums[i] < 0 && st.peek() < 0)
                st.push(nums[i]);

            else {
                boolean flag = true;

                while (st.size() > 0 && st.peek() > 0) {
                    if (nums[i] == -1 * st.peek()) {
                        st.pop();
                        flag = false;
                        break;
                    }
                    else if (Math.abs(nums[i]) < st.peek()) {
                        flag = false;
                        break;
                    }
                    else {
                        st.pop();
                    }
                }

                if (flag)
                    st.push(nums[i]);
            }
        }

        int size = st.size();
        int[] arr = new int[size];

        for (int i = size - 1; i >= 0; i--) {
            arr[i] = st.pop();
        }

        return arr;
    }
}
