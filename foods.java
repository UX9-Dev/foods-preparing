import java.util.Random;
import java.util.Scanner;
import java.util.ArrayList;

public class foods {
public static void main (String [] args){

Random r = new Random();

Scanner read = new Scanner (System.in);
ArrayList<String> see = new ArrayList<String> ();

/*Arraylist has  commands : add  , get "to read ", remove ,set "for edit"
and size "for counting" , contains(value) for searching*/



int n;
int i = 1 ;

int rn = r.nextInt(1,11)*10000;
int rn2 = r.nextInt(1,5)*250;

do {

System.out.print("how many numbers of food you want? (MAX : 4) : ");
n = read.nextInt();
read.nextLine();
System.out.println(" ");

if (n>=1 && n<= 4){


for(i=1 ; i<=n ; i++){
	System.out.print("Enter food  #"+i+" : ");
	String food = read.nextLine().trim();
	see.add(food);
}

System.out.println(see);

System.out.println(" ");

int cook;

do{

System.out.print("Choose what recipe you want to cook ? : ");
cook = read.nextInt();
read.nextLine();

if (cook<1 || cook>n){ 
System.out.println(" ");
System.out.println("Unknown Choice ,Check your food\'s number");  }
System.out.println(" ");
    } while (cook<1 || cook>n);


	

switch(cook){
case 1 : System.out.print("You want to prepare "+see.get(0)+" ? hot or warm? : ");

String choice = read.nextLine().trim();

if(choice.equalsIgnoreCase("hot") || choice.equalsIgnoreCase("warm")){
System.out.println(" ");

	System.out.println("you have to pay "+rn+" IQD to get your order as you want");
}else { System.out.println(" ");
System.out.println("We\'re lazy to understand your weird Order... "); }

break;

case 2 : System.out.print("You want to prepare "+see.get(1)+" ? \n Salty or Chilly? : ");
choice = read.next();

if (choice.equalsIgnoreCase("salty") || choice.equalsIgnoreCase("chilly") ){

	System.out.println("I won\'t make it free though, \n it cost "+rn2+" IQD ,Alot for just a Spices Huh?");
}else { System.out.println(" ");
System.out.println("for the love of GOD , WRITE IT CORRECTLY !!! ");}


break;


case 3 : System.out.print("You want to prepare "+see.get(2)+" ? \nWant it cheap or expensive ? : ");

choice = read.next();

if(choice.equalsIgnoreCase("Cheap") || choice.equalsIgnoreCase("Expensive")){

	System.out.println("Doesn\'t matter , you\'ll pay "+rn2+" IQD Just to tip us.");
		
}else{ System.out.println(" ");
System.out.println("Go away with your Unproffetional Speach !");}


break;

case 4 : System.out.print("You want to prepare "+see.get(3)+" ? \n Sliced Or one Piece ? : ");

choice = read.nextLine().trim();

if (choice.equalsIgnoreCase("sliced") || choice.equalsIgnoreCase("one piece")){

System.out.println("Here\'s your order sir , UX9 Say\'s welcome here...");
	
}else {  System.out.println(" ");
System.out.println("GET OUT OF MY PROGRAM,YOU EVEN DON\'N KNOW HOW TO WRITE !!");}

break;

default :
System.out.println("Wrong Choice , Check again....");

}

}else{ System.out.println("Invalid number , choose from 1 to 4 .");
System.out.println(" ");}

}while(n<1 || n>4);
	
}
	
    }
