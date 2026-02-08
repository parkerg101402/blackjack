public class Card{
	private String suit;
	private int val;
	private String hasFace;
	public Card(String type, String face){
		suit = type;
		val = 10;
		hasFace = face;
	}
	public Card(String type, int value){
		suit = type;
		val = value;
		hasFace = "";
	}
	public Card(String type, String ace, int value){
		suit = type;
		val = value;
		hasFace = ace;
	}

	 
	public String getType(){
		return this.suit;
	}
	public void setType(String type){
		this.suit=type; 
	}
	public int getValue(){
		return this.val;
	}
	public void setValue(int value){
		this.val = value;
	}
	public String getFace(){
		return this.hasFace;
	}
	public void setFace(String face){
		this.hasFace = face;
	}
	public void switchAce(){
		this.val = 1;
	}
	public boolean isAce(){
		if(this.hasFace == "ace"){
			return true;
		}else{
			return false;
		}
	}

	public String toString(){
		String card = "";
		if(hasFace.length()>1)card = this.hasFace+" of "+this.suit;
		else card = this.val+ " of "+this.suit;
		return card;
	}


}