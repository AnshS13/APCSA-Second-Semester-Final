public class Boss extends Enemy
{
    public Boss()
    {
        super("Puppet Master", 120, 20);
    }
    
    public Boss(String name, int health, int damage)
    {
        super(name, health, damage);
    }
    
    public void summonPuppets()
    {
        System.out.println(" The Pupper Master Summons: ");
        System.out.println("Knight");
        System.out.println("Archer");
        System.out.println("Mage");
        System.out.println("Beast");
    }
    
    public String toString()
    {
        return "Boss: " + name + " HP: " + health + " Damage: " + damage;
    }
}
