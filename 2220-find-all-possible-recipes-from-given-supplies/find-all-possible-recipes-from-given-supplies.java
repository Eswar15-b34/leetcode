class Solution {
    public List<String> findAllRecipes(String[] recipes, List<List<String>> ingredients, String[] supplies) {
        HashSet<String> al = new HashSet<>();
        HashSet<String> sp = new HashSet<>();
        boolean flag = true;

        for (String s : supplies) {
            sp.add(s);
        }

        boolean added = true;
        while (added) {
            added = false;
            for (int j = 0; j < ingredients.size(); j++) {
                if (al.contains(recipes[j])) continue;

                for (int i = 0; i < ingredients.get(j).size(); i++) {
                    if (!sp.contains(ingredients.get(j).get(i))) {
                        flag = false;
                    }
                }
                if (flag == true) {
                    sp.add(recipes[j]);
                    al.add(recipes[j]);
                    added = true;
                }
                flag = true;
            }
        }

        List<String> sl = new ArrayList<>(al);
        return sl;
    }
}
