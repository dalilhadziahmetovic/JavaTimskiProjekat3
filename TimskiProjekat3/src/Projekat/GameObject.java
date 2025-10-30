
package Projekat;



import java.util.Scanner;



public class GameObject {



	public static void main(String[] args) {

Scanner sc = new Scanner(System.in);

String line = sc.nextLine();

	}

		//Clanovi grupe: Haris Sutović 24/084, Dalil Hadžiahmetovic 24/043

		//Opis funkcije koda:

		

private int x, y;

private int width;

private int height;



public GameObject(int x, int y, int width, int height) {

	super();

	this.x = x;

	this.y = y;

	this.width = width;

	this.height = height;

}



public int getX() {

	return x;

}



public void setX(int x) {

	this.x = x;

}



public int getY() {

	return y;

}



public void setY(int y) {

	this.y = y;

}



public int getWidth() {

	return width;

}



public void setWidth(int width) {

	this.width = width;

}



public int getHeight() {

	return height;

}



public void setHeight(int height) {

	this.height = height;

}





class Player extends GameObject {

    private String name;

    private int health;

    

    public Player(String name, int x, int y, int width, int height, int health) {

        super(x, y, width, height);

    }

    

    @Override

    public String toString() {

        return "Player[" + name + "] @ (" + getX() + "," + getY() + ") "

                + getWidth() + "x" + getHeight() + " HP=" + health;

  }

}



class Enemy extends GameObject {

 private String type;

 private int damage;

 private int health;



 public Enemy(String type, int x, int y, int width, int height, int damage, int health) {

     super(x, y, width, height);

     

 }

   @Override

   public String toString() {

      return "Enemy[" + type + "] @ (" + getX() + "," + getY() + ") "

               + getWidth() + "x" + getHeight() + " DMG=" + damage + " HP=" + health;

    }

  }



class MeleeEnemy extends Enemy {

    public MeleeEnemy(String type, int x, int y, int width, int height, int damage, int health) {

        super(type, x, y, width, height, damage, health);

       

    }

   }

class BossEnemy extends Enemy {

    public BossEnemy(String type, int x, int y, int width, int height, int damage, int health) {

        super(type, x, y, width, height, damage, health);

  }

}

}

