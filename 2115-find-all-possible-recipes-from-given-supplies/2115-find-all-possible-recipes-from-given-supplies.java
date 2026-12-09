class Solution {
    public List<String> findAllRecipes(String[] recipes, List<List<String>> ingredients, String[] supplies) {
        List<String> menu = new ArrayList<>();
        Map<String,List<String>> cookBook = new HashMap<>();
        for(int i = 0; i<recipes.length; i++){cookBook.put(recipes[i],ingredients.get(i));}

        Set<String> supply = new HashSet<>();
        for(String item : supplies){supply.add(item);}

        Set<String> visited = new HashSet<>();

        for(String currRecipe : recipes){
            if(cook(currRecipe,cookBook,supply,visited)){menu.add(currRecipe);}
        }

        return menu;
    }

    public boolean cook(String dish,Map<String,List<String>> cookBook,Set<String> supply,Set<String> visited){
        if(supply.contains(dish))return true;
        if(visited.contains(dish))return false;

        visited.add(dish);
        if(!cookBook.containsKey(dish))return false;
        for(String ingredient : cookBook.get(dish)){
            if(!supply.contains(ingredient) && !cook(ingredient,cookBook,supply,visited)){return false;}
        }
        supply.add(dish);
        return true;
    }
}
