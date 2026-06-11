import java.util.ArrayList;

public class Shop 
{
    private ArrayList<Weapon> weapons;
    
    public Shop()
    {
        weapons = new ArrayList<Weapon>();
        
        weapons.add(new Weapon("Wooden Sword", 10, 25, 20));
        
        weapons.add(new Weapon("Iron Sword", 20, 35 , 50));
        
        weapons.add(new Weapon("Crystal Sword", 35, 40, 100));
    }
    
    public void displayWeapons()
    {
        System.out.println("\n=== SHOP ===");
        
        for(int i = 0; i < weapons.size(); i++)
        {
            System.out.println((i+1) + ". " + weapons.get(i));
        }
    }
    
    public void buyWeapon(Player player, Weapon weapon)
    {
        if(player.getGold() >= weapon.getPrice())
        {
            player.setGold(player.getGold() - weapon.getPrice());
            
            player.setWeapon(weapon);
            
            System.out.println("Purchased " + weapon.getName());
        }
        else
        {
            System.out.println("Not Enough Gold!");
        }
    }
    
    public Weapon getWeapon(int index)
    {
        return weapons.get(index);
    }
    
    public String toString()
    {
        return "Shop with " + weapons.size() + " weapons";
    }
}
