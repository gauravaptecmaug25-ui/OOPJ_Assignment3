class TemperatureSensor{
	private int temperature;
	
	int getTemperature(){
		return temperature;
	}
	void setTemperature(int temperature){
		if(temperature >= 0 && temperature <= 100){
			System.out.println(temperature);
		}else{
			System.out.println("Temperature out of range");
		}
	}
	
	public static void main(String[] args){
		TemperatureSensor t1 = new TemperatureSensor();
		t1.setTemperature(-5);
		
		System.out.println(t1.getTemperature());
	}
}