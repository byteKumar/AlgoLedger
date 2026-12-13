class Fraction {
    int numerator, denominator;
		
	// Define constructor here
    public Fraction(int numerator,int denominator) {
        int gg = gcd(numerator,denominator);
        this.numerator = numerator/gg;
        this.denominator = denominator/gg;
    }

    public int gcd(int a,int b) {
        if(b==0) return Math.abs(a);
        return gcd(b,a%b);
    }
		
	Fraction add(Fraction a){
		// Complete the function
        int newnu = (this.numerator * a.denominator + a.numerator * this.denominator);
        int newde = (this.denominator * a.denominator);
        return new Fraction(newnu, newde);
	}
		
	Fraction subtract(Fraction a){
		// Complete the function
        int newnu = (this.numerator * a.denominator - a.numerator * this.denominator);
        int newde = (this.denominator * a.denominator);
        return new Fraction(newnu, newde);
			
	}
		
	Fraction multiply(Fraction a){
		// Complete the function
        return new Fraction(this.numerator * a.numerator, this.denominator * a.denominator);
			
	}
}

/*
    Fraction x = new Fraction(2, 3)  // 2/3
	Fraction y = new Fraction(4, 5) // 4/5
    Fraction z = x.add(y) // 22/15
    Fraction z = x.subtract(y) // -2/15
    Fraction z = x.multiply(y) // 8/15
*/
