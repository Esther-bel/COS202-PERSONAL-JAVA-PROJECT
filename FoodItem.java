public class FoodItem {
    private String name;
    private int daysUntilExpiration;

    public FoodItem(String name, int daysUntilExpiration) {
        this.name = name;
        this.daysUntilExpiration = daysUntilExpiration;
    }
    public String getName() {
        return name;
    }
    public int getDaysUntilExpiration(){
        return daysUntilExpiration;
    }
    public String getStatus(){
        if (daysUntilExpiration < 0){
            return " 🔴 Expired";
        }else if (daysUntilExpiration <= 7) {
            return "🟡 Expiring Soon";
        }else{
            return "🟢 Fresh";
        }
    }
    @Override
    public String toString() {
        return name + " - " + daysUntilExpiration + " days";
    }
}
