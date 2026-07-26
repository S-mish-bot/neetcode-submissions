class Solution {

    public int countStudents(int[] students, int[] sandwiches) {
        int[] counts = new int[2];
        int res = students.length;
        for (int s : students) {
            counts[s]++;
        }

        for (int s : sandwiches) {
            if (counts[s] > 0) {
                res --;
                counts[s]--;
            } else {
                return res;
            }
        }


    
    return 0;
    }

}