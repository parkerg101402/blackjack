import java.util.Scanner;


public class Game {

	public static void checkAce(Card c ){
		if(c.isAce()){
			c.switchAce();
		}

	}

	public static boolean checkBlack(int total){
		if(total==21){
			return true;

	}else{
		return false;
	}
	
	}
	public static boolean checkLos(int total){
		if (total>21)return true;
		else return false;


	}

	public static int checkGame(int playerSum){
		if(checkBlack(playerSum)){
			System.out.println("Black jack!!! you win");
			return 1;
		}else if(checkLos(playerSum)){
			System.out.println("Sorry, the dealer wins");
			return 1;
		}else{
			return 2;
		}
	}

	public static int dCheckGame(int playerSum){
		if(checkBlack(playerSum)){
			System.out.println("Black jack, sorry the dealer wins");
			return 1;
		}else if(checkLos(playerSum)){
			System.out.println("the dealer went over 21");
			System.out.println("you win!!!");
			return 1;
		}else{
			return 2;
		}
	}

	public static int checkSum(Card [] cards){
		int realSum = 0;
		for(int i = 0; i<cards.length; i++){
			if(cards[i]==null) break;
			else {checkAce(cards[i]);
			realSum+=cards[i].getValue();
			}
		}
		return realSum;
	}

	public static boolean hit(){
		boolean hit = false;
		int userInput;
		Scanner scan = new Scanner(System.in);
		System.out.print("type 1 to take a hit, type a 2 to stay ");
		userInput = scan.nextInt();
		if(userInput == 1){
			hit = true;
		}else if(userInput == 2){
			hit = false;
		}else{
			System.out.print("your entry was invalid, you must type 1 or a 2");
			hit();
		}
		return hit;


	}

	public static void main(String [] args){

		int playerSum;
		boolean next = true;
		boolean checksFaceDown = false;
		Card [] playerCards = new Card [10];
		Card [] dealerCards = new Card [10];
		String userInput;
		int dealerSum;
		int ind = 0;
		int playerInd = 0;
		int dealerInd = 0;
		int knownTotal;
		int playerKnownTotal;
		int finalDealerTotal = 0;

		Scanner scan = new Scanner(System.in);
		System.out.println("lets play Black Jack!!!");

		

		Deck deck = new Deck(11);


		deck.shuffle();
		deck.shuffle();
		deck.shuffle();

		System.out.println("here are your first two cards");
		Card first = deck.getCard(ind);
		playerCards[playerInd]=first;
		playerInd++;
		System.out.println(first.toString());
		ind++;
		Card second = deck.getCard(ind);
		playerCards[playerInd]= second;
		playerInd++;
		System.out.println(second.toString());
		
		ind++;

		playerSum = first.getValue()+second.getValue();
		if(playerSum>21){
			playerSum = checkSum(playerCards);
		}

		System.out.println("your total is: "+playerSum);
		if(checkGame(playerSum)==1) System.exit(0);


		System.out.println("The dealer has now been dealt 2 cards with one face up");

		first = deck.getCard(ind);
		dealerCards[dealerInd] = first;
		dealerInd++;
		ind++;
		second = deck.getCard(ind);
		dealerCards[dealerInd] = second;
		dealerInd++;
		ind++;

		System.out.println("The dealer's first card is "+first.toString());

		if(first.getFace().length()>1){
			checksFaceDown = true;
		}
		if(checksFaceDown){
			System.out.println("the dealer has looked at the Face down card because the face up card is a face card.");
			if(first.getValue()+second.getValue()==21){
				System.out.println("The dealer has black Jack");
				System.out.println("The dealer's face down card is a "+dealerCards[1]);
				System.exit(0);
			}else if(first.getValue()+second.getValue()>21){
				System.out.println("The dealer has gone over 21, and has lost");
				System.exit(0);
			}
		}

		dealerSum = first.getValue()+second.getValue();

		

		next = hit();
		while(next){
			Card nextCard = deck.getCard(ind);
			playerCards[playerInd]=nextCard;
			playerInd++;
			playerSum+=nextCard.getValue();
			ind++;

			System.out.println("your new card is a: "+nextCard.toString());
			if(playerSum>21){
			playerSum = checkSum(playerCards);
		}

		System.out.println("your total is: "+playerSum);
		if(checkGame(playerSum)==1) System.exit(0);

		next = hit();

		}
		
		
			System.out.println("The dealer has flipped the face down card and it is a "+dealerCards[1]);
			System.out.println("The dealer's total is "+dealerSum);	
			while(dealerSum<17){
				
				Card nextCard = deck.getCard(ind);
				ind++;
				dealerCards[dealerInd]=nextCard;
				dealerInd++;
				System.out.println("The dealer has taken a hit and recieved a "+nextCard.toString());
				int tot =0;
				dealerSum+=nextCard.getValue();
				System.out.println("the dealer's total is: "+dealerSum);
				dealerSum = checkSum(dealerCards);
				if(dCheckGame(dealerSum)==1){
					
					System.exit(0);
				} 
			}

			System.out.println("the dealer has decided to stay");
		
			

		System.out.println("the dealer's total is "+dealerSum);
		if(dealerSum<playerSum)System.out.println("you win!!!");
		else if(dealerSum==playerSum)System.out.println("nobody wins");
		else System.out.println("the dealer wins!!!");

}

	}
	

