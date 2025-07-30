package exceptions;

public class MainThermostat {
	
	public static void main(String[] args) {
		Thermostat thermo = new Thermostat();
		try {
			thermo.setTemp(-10.00);
		} catch (TemperatureTooLow | TemperatureTooHigh e) {
			e.printStackTrace();
		}
	}

}
