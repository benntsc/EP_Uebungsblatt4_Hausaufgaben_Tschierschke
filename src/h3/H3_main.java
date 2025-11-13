package h3;

public class H3_main {

	public static void main(String[] args) {
		float celsiusFloat = 0.0F;
		float fahrenheitFloat = 0.0F;

		double celsiusDouble = 0.0;
		double fahrenheitDouble = 0.0;

		celsiusFloat = 14.2F;

		celsiusDouble = 14.2;

		fahrenheitFloat = celsiusFloat * (9.0F / 5.0F) + 32.0F;

		fahrenheitDouble = celsiusDouble * (9.0 / 5.0) + 32.0;

		System.out.println("Berechnung mit float:");
		System.out.println("Celsius: " + celsiusFloat + " ist Fahrenheit: " + fahrenheitFloat);

		System.out.println("Berechnung mit double:");
		System.out.println("Celsius: " + celsiusDouble + " ist Fahrenheit: " + fahrenheitDouble);
	}

}
