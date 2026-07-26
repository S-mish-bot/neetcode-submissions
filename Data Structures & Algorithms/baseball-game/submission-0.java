class Solution {
    public int calPoints(String[] operations) {

        ArrayList<Integer> scores = new ArrayList<>();
        for (String ops : operations) {
            switch(ops) {
            case "+":
                scores.add(scores.get(scores.size()-1) + scores.get(scores.size()-2));
                break;
            case "D":
                scores.add(scores.get(scores.size()-1) * 2);
                break;
            case "C":
                scores.remove(scores.size()-1);
                break;
            default:
                scores.add(Integer.parseInt(ops));

            }
        }

        return scores.stream().mapToInt(Integer::intValue).sum();
        
    }
}