class Solution {
    public int calPoints(String[] operations) {
        ArrayList<Integer> arr = new ArrayList<>();
        for (String op : operations) {
            if (op.equals("C")) {
                arr.remove(arr.size() - 1);
            }
            else if (op.equals("D")) {
                int last = arr.get(arr.size() - 1);
                arr.add(last * 2);
            }
            else if (op.equals("+")) {
                int last = arr.get(arr.size() - 1);
                int secondLast = arr.get(arr.size() - 2);
                arr.add(last + secondLast);
            }
            else {
                arr.add(Integer.parseInt(op));
            }
        }
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        return sum;
    }
}