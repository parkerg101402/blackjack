public class Deck{

	private Card [] deck;
	private int aceValue;
	public Deck(int aceVal){
		aceValue = aceVal;
		deck = new Card [52];
		for(int x = 0; x<52;x++){
		for(int i =0; i <9;i++){

			

			Card card = new Card("diamonds",i+2);
			deck[x]=card;
			x+=1;
			if(i+2 == 10){
				
				Card jack = new Card("diamonds", "jack");
				deck[x] = jack;
				x+=1;
				Card queen = new Card("diamonds", "queen");
				deck[x] = queen;
				x+=1;
				Card king = new Card("diamonds", "king");
				deck[x] = king;
				x+=1;
				Card ace = new Card("diamonds", "ace",aceValue);
				deck[x] = ace;
				x+=1;
			}

	}
		for(int i =0; i <9;i++){

			

			Card card = new Card("hearts",i+2);
			deck[x]=card;
			x+=1;
			if(i+2 == 10){
				
				Card jack = new Card("hearts", "jack");
				deck[x] = jack;
				x+=1;
				Card queen = new Card("hearts", "queen");
				deck[x] = queen;
				x+=1;
				Card king = new Card("hearts", "king");
				deck[x] = king;
				x+=1;
				Card ace = new Card("hearts", "ace",aceValue);
				deck[x] = ace;
				x+=1;
			}

	}

		for(int i =0; i <9;i++){

			

			Card card = new Card("spades",i+2);
			deck[x]=card;
			x+=1;
			if(i+2 == 10){
				
				Card jack = new Card("spades", "jack");
				deck[x] = jack;
				x+=1;
				Card queen = new Card("spades", "queen");
				deck[x] = queen;
				x+=1;
				Card king = new Card("spades", "king");
				deck[x] = king;
				x+=1;
				Card ace = new Card("spades", "ace",aceValue);
				deck[x] = ace;
				x+=1;
			}

	}

		for(int i =0; i <9;i++){

			

			Card card = new Card("clubs",i+2);
			deck[x]=card;
			x+=1;
			if(i+2 == 10){
				
				Card jack = new Card("clubs", "jack");
				deck[x] = jack;
				x+=1;
				Card queen = new Card("clubs", "queen");
				deck[x] = queen;
				x+=1;
				Card king = new Card("clubs", "king");
				deck[x] = king;
				x+=1;
				Card ace = new Card("clubs", "ace",aceValue);
				deck[x] = ace;
				x+=1;
			}

	}
}
}
	
	public void shuffle(){
		for(int i =0;i<52;i++){
			int first = (int)(Math.random()*52);
			int tmp = first;
			

			deck[first] = deck[i];
			deck[i]= deck[tmp];
			


		}
	}

	public void setAce(int aceVal){
		this.aceValue = aceVal;

	} 

	public Card getCard(int ind){
		Card card = this.deck[ind];
		return card;
	}

	public String toString(){
		String result = "";
		for(int i = 0; i<deck.length;i++){
			result+=" "+deck[i].getFace()+" "+deck[i].getValue()+" "+deck[i].getType()+" ";
			
		}
		return result;
	}

	


}