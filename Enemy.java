public class Enemy 
{
    protected String name;
    protected int health;
    protected int damage;
   
   public Enemy()
   {
       name = "Enemy";
       health = 20;
       damage = 5;
   }
   
   public Enemy(String name, int health, int damage)
   {
       this.name = name;
       this.health = health;
       this.damage = damage;
   }
   
   public void attack(Player player)
   {
       player.setHealth(player.getHealth() - damage);
       
       System.out.println(name + " attacks for " + damage + " damage!");
   }
   
   public String getName()
   {
       return name;
   }
   
   public int getHealth()
   {
       return health;
   }
   
   public int getDamage()
   {
       return damage;
   }
   
   public void setName(String name)
   {
       this.name = name;
   }
   
   public void setHealth(int health)
   {
       this.health = health;
   }
   
   public void setDamage(int damage)
   {
       this.damage = damage;
   }
   
   public String toString()
   {
       return "Enemy: " + name + "\nHP: " + health + "\nDamage: " + damage;
   }
}
