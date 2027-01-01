// Split into Sorted Subsequences

class Solution {
  public int minDecreasingSub(ArrayList<Integer> arr) {

    ArrayList<Integer> list = new ArrayList<>();

    for (int num : arr) {
      int low = 0;
      int high = list.size();

      while (low < high) {
        int mid = low + (high - low) / 2;

        if (list.get(mid) <= num) {
          low = mid + 1;
        } else {
          high = mid;
        }
      }

      if (low == list.size()) {
        list.add(num);
      } else {
        list.set(low, num);
      }
    }

    return list.size();
  }
}
