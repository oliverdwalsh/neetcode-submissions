// Definition for a pair
// class Pair {
//     int key;
//     String value;
//
//     Pair(int key, String value) {
//         this.key = key;
//         this.value = value;
//     }
// }
public class Solution {
    public List<List<Pair>> insertionSort(List<Pair> pairs) {

        List<List<Pair>> result = new ArrayList<>();

        for(int i = 0; i <= pairs.size() - 1; i++){
            int j = i;
            while(j > 0 && pairs.get(j - 1).key > pairs.get(j).key){
                Collections.swap(pairs, j, j-1);
                j--;
            }
            result.add(new ArrayList<>(pairs));
        }

        return result;

    }
}
