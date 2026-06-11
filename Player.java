public class Player 
{
    private String name;
    private int health;
    private int gold; 
    private Weapon weapon;
    
    public Player()
    {
        name = "Hero";
        health = 100;
        gold = 50;
        weapon = null;
    }
    
    public Player(String name, int health, int gold)
    {
        this.name = name;
        this.health = health;
        this.gold = gold;
        weapon = null;
    }
    
    public void attack (Enemy enemy)
    {
        if(weapon == null)
        {
            System.out.println("No weapon equipped!");
            return;
        }
        
        enemy.setHealth(enemy.getHealth() - weapon.getDamage());
        
        weapon.useWeapon();
        
        System.out.println(name + " attacks for " + weapon.getDamage() + " damage!");
    }
    
    public void heal(int amount)
    {
        health += amount;
        
        System.out.println(name +  " healed for " + amount);
    }
    
    public String getName()
    {
        return name;
    }
    
    public int getHealth()
    {
        return health;
    }
    
    public int getGold()
    {
        return gold;
    }
    
    public Weapon getWeapon()
    {
        return weapon;
    }
    
    public void setName(String name)
    {
        this.name = name;
    }
    
    public void setHealth(int health)
    {
        this.health = health;
    }
    
    public void setGold(int gold)
    {
        this.gold = gold;
    }
    
    public void setWeapon(Weapon weapon)
    {
        this.weapon = weapon;
    }
    
    public String toString()
    {
        String weaponName = "None";
        
        if(weapon != null)
        {
            weaponName = weapon.getName();
        }
        
        return "Player: " + name + "\nHP: " + health + "\nGold: " + gold + "\nWeapon: " + weaponName;
    }
    
}
