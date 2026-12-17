class HotelRoom{
	private int roomNumber;
	private boolean isAC;
	private int pricePerNight;
	
	HotelRoom(int roomNumber,boolean isAC,int pricePerNight){
		this.roomNumber=roomNumber;
		this.isAC=isAC;
		this.pricePerNight=pricePerNight;
	}
	HotelRoom(int roomNumber){
		this.roomNumber=roomNumber;
		this.isAC=true;
		this.pricePerNight=2000;
	}
	public void printRoomDetails(){
		System.out.println("roomNumber is "+this.roomNumber);
		if(isAC){
			System.out.println("you have a AC room");
		}
		else{
			System.out.println("you have a non-AC room");
		}
		System.out.println("your room's price is "+this.pricePerNight);
	}
}
class HotelRoomDemo{
	public static void main(String[] args){
		HotelRoom h1 = new HotelRoom(201,true,3000);
		HotelRoom h2 = new HotelRoom(202,false,4000);
		HotelRoom h3 = new HotelRoom(203);
		h1.printRoomDetails();
		h2.printRoomDetails();
		h3.printRoomDetails();
		
	}
}