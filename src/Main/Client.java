/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Main;

import prototype.Enemy;


public class Client {


    public static void main(String[] args) {
        
        Enemy enemyBase = new Enemy(100, 50, "Dragon");
        enemyBase.showStats();
        
        Enemy enemyClone1 = (Enemy) enemyBase.Clonar();
        enemyClone1 = new Enemy(200, 150, "Leviathan");
        enemyClone1.showStats();
        
        Enemy enemyClone2 = (Enemy) enemyBase.Clonar();
        enemyClone2 = new Enemy(50, 75, "Troll");
        enemyClone2.showStats();
        
        Enemy enemyClone3 = (Enemy) enemyBase.Clonar();
        enemyClone3 = new Enemy(1500, 500, "Alduin el Oscuro");
        enemyClone3.showStats();
        
        
        
        
        
        
                }
    
}
