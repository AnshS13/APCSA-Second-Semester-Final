public class Weapon 
{
    private String name;
    private int damage;
    private int durability;
    private int price;
    
    public Weapon()
    {
        name = "Wooden Sword";
        damage = 5;
        durability = 20;
        price = 10;
    }
    
    public Weapon(String name, int damage, int durability, int price)
    {
        this.name = name;
        this.damage = damage;
        this.durability = durability;
        this.price = price;
    }
    
    public void useWeapon()
    {
        durability = durability - 1;
        
        if(durability <= 0)
        {
            System.out.println(name + "broken!");
        }
    }
    
    public boolean isBroken()
    {
        return durability <= 0;
    }
    
    public String getName()
    {
        return name;
    }
    
    public int getDamage()
    {
        return damage;
    }
    
    public int getDurability()
    {
        return durability;
    }
    
    public int getPrice()
    {
        return price;
    }
    
    public void setName(String name)
    {
        this.name = name;
    }
    
    public void setDamage(int damage)
    {
        this.damage = damage;
    }
    
    public void setDurability(int durability)
    {
        this.durability = durability;
    }
    
    public void setPrice(int price)
    {
        this.price = price;
    }
    
    public String toString()
    {
        return name + " Damage: " + damage + " Durability:" + durability + " Price:" + price;
    }
}
