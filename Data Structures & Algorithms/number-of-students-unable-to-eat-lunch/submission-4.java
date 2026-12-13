class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        ArrayDeque<Integer> stu = new ArrayDeque();
        ArrayDeque<Integer> san = new ArrayDeque();
        for (int i = 0; i < students.length; i++) {
            stu.add(students[i]);
        }
        for (int i = 0; i < sandwiches.length; i++) {
            san.add(sandwiches[i]);
        }
        int counter = 0;
        while (!san.isEmpty()) {
            int beforeSize = san.size();
            int studentsInQueue = stu.size();
            for (int i = 0; i < studentsInQueue; i++) {
                if (counter >= stu.size())
                    return stu.size();
                if (stu.peek() == san.peek()) {
                    san.pop();
                    stu.pop();
                    counter = 0;
                } else {
                    stu.add(stu.pop());
                }
            }
            if (san.size() == beforeSize) {
                break;
            }
        }
        return stu.size();
    }
}