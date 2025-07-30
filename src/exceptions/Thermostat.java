package exceptions;

public class Thermostat {
	
	public void setTemp(double temperature) throws TemperatureTooLow, TemperatureTooHigh {
		if(temperature < 0) {
			throw new TemperatureTooLow("Temperature low");
		}else if(temperature > 35) {
			throw new TemperatureTooHigh("Temperature high");
		}
		System.out.println("Setting temperature to "+ temperature + "degree celsius");
	}

}
