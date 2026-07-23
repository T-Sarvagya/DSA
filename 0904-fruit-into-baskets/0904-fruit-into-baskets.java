class Solution {
    public int totalFruit(int[] fruits) {
        int low = 0, res = 0, n = fruits.length;
        Map<Integer, Integer> basket = new HashMap<>();

        for(int high=0; high<n; high++){
            int fruit = fruits[high];
            basket.put(fruit, basket.getOrDefault(fruit, 0)+ 1);

            while(basket.size() > 2){
                int leftFruit = fruits[low];
                basket.put(leftFruit, basket.get(leftFruit)-1);
                if(basket.get(leftFruit) == 0){
                    basket.remove(leftFruit);
                }
                low++;
            }
            res = Math.max(res, high-low+1);
        }

        return res;
    }
}