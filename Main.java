import java.util.ArrayList;
import java.util.Scanner; 
import java.util.Random;

public class Main
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();
        
        System.out.println("=== SHADOWS OF AETHER ===");
        
        System.out.println("Enter Your Player Name: ");
        String name = input.nextLine();
        
        Player player = new Player(name, 100 , 100);
        
        Shop shop = new Shop();
        ArrayList<Enemy> enemies = new ArrayList<Enemy>();
        
        enemies.add(new Enemy("Bull", 40, 8));
        enemies.add(new Enemy("Wolf", 30, 12));
        enemies.add(new Enemy("Snake", 25, 15));
        
        Boss boss = new Boss("Puppet Master", 120 , 20);
        
        boolean running = true;
        
        while(running && player.getHealth() > 0)
        {
            System.out.println("\n=== Main Menu ===");
            System.out.println("1. Visit Shop");
            System.out.println("2. Enter Forest");
            System.out.println("3. Fight Puppet Master");
            System.out.println("4. View Stats");
            System.out.println("5. Quit");
            
            int choice = input.nextInt();
            
            if(choice == 1)
            {
                shop.displayWeapons();
                
                System.out.println("Choose Weapons (1-3)");
                
                int weaponChoice = input.nextInt();
                
                if(weaponChoice >= 1 && weaponChoice <= 3)
                {
                    shop.buyWeapon(player, shop.getWeapon(weaponChoice - 1));
                }
            }
            
            else if (choice == 2)
            {
                Enemy enemy = enemies.get(rand.nextInt(enemies.size()));
                
                System.out.println("\nA wild " + enemy.getName() + " appears!");
                
                while(player.getHealth() > 0 && enemy.getHealth() > 0)
                {
                    System.out.println("\n1. Attack");
                    System.out.println("2. Heal");
                    
                    int action = input.nextInt();
                    
                    if(action == 1)
                    {
                        player.attack(enemy);
                    }
                    else
                    {
                        player.heal(20);
                    }
                    
                    if(enemy.getHealth() > 0)
                    {
                        enemy.attack(player);
                    }
                    
                    System.out.println(player);
                    System.out.println(enemy);
                }
                
                if(player.getHealth() > 0)
                {
                    System.out.println("You defeated the " + enemy.getName());
                    player.setGold(player.getGold() + 25);
                }
            }
            
            else if (choice == 3)
            {
                System.out.println("You Challenge The Puppet Master !");
                
                boss.summonPuppets();
                
                while(player.getHealth() > 0 && boss.getHealth() > 0)
                {
                    System.out.println("\n1. Attack");
                    System.out.println("2. Heal");
                    
                    int action = input.nextInt();
                    
                    if(action == 1)
                    {
                        player.attack(boss);
                    }
                    else
                    {
                        player.heal(20);
                    }
                    
                    if(boss.getHealth() > 0)
                    {
                        boss.attack(player);
                    }
                    
                    System.out.println(player);
                    System.out.println(boss);
                }
                
                if(player.getHealth() > 0)
                {
                    System.out.println("You Defeated The Puppet Master!");
                }
                
                running = false;
            }
            
            else if (choice == 4)
            {
                System.out.println(player);
            }
            
            else if (choice == 5)
            {
                running = false;
            }
            
        }
        
        System.out.println("\nGame Over");
    }
}
