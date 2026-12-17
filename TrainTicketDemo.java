
class Train{
	private String passengerName;
	private int trainNumber;
	private String seatType;
	private int fare;
	Train(String passengerName,int trainNumber,String seatType,int fare){
		this.passengerName=passengerName;
		this.trainNumber=trainNumber;
		this.seatType=seatType;
		this.fare=fare;
	}
	Train(String passengerName,int trainNumber){
		this.passengerName=passengerName;
		this.trainNumber=trainNumber;
		this.seatType="sleeper";
		this.fare=150;
	}
	Train(String passengerName,int trainNumber,String seatType){
		this.passengerName=passengerName;
		this.trainNumber=trainNumber;
		if(this.seatType=="AC"){
			this.fare=300;
		}
		else{
			this.fare=250;
		}
	}
	public int getfare(){
		return this.fare;
	}
		
	

}
class TrainTicketDemo{
	public static void main(String[] args){
		Train t1= new Train("krish1",07,"AC");
		Train t2= new Train("krish2",80,"sleeper");
		Train t3= new Train("krish3",90);
		System.out.println(t1.getfare());
		System.out.println(t2.getfare());
		System.out.println(t3.getfare());
	}
}
