/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prototype;

/**
 *
 * @author ESTACION
 */
public class Enemy implements EnemyPrototype{
    private int health;
    private int damage;
    private String type;

    public Enemy(int health, int damage, String type) {
        this.health = health;
        this.damage = damage;
        this.type = type;
    }
    
    
    @Override
    public EnemyPrototype Clonar() {
        return new Enemy(health, damage, type);
    }
    
    public void showStats(){
        System.out.println("Estadisticas del enemigo:");
        System.out.println("Vida: "+health);
        System.out.println("Daño: "+damage);
        System.out.println("Tipo: "+type);
        
        System.out.println("------------------------------------");
    }
    
}
