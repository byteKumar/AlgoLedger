class ComplexNumber {
    
    float real, imaginary;

	public ComplexNumber(float real, float imaginary){
		this.real = real;
		this.imaginary = imaginary;
	}
		
		
	ComplexNumber add(ComplexNumber x){
		// Complete the function
		return new ComplexNumber(this.real + x.real, this.imaginary + x.imaginary);
		
	}
	
	ComplexNumber subtract(ComplexNumber x){
		// Complete the function
		return new ComplexNumber(this.real - x.real, this.imaginary - x.imaginary);
		
	}
		
	ComplexNumber multiply(ComplexNumber x){
		// Complete the function
		float newReal = (this.real * x.real) - (this.imaginary * x.imaginary);
		float newImag = (this.real * x.imaginary) + (this.imaginary * x.real);
		return new ComplexNumber(newReal, newImag);
	}
	
	ComplexNumber divide(ComplexNumber x){
		// Complete the function
		float deno = (x.real * x.real + x.imaginary * x.imaginary);
		if (deno == 0){
			throw new ArithmeticException("Division by zero is not allowed");
		}
		float newrea = (this.real * x.real + this.imaginary * x.imaginary)/deno;
		float newImg = (this.imaginary * x.real - this.real * x.imaginary)/deno;
		return new ComplexNumber(newrea,newImg);
	}
}

/*
    ComplexNumber a = new ComplexNumber(10, 5)
	ComplexNumber b = new ComplexNumber(2, 3)
	ComplexNumber c1 = a.add(b) 
	ComplexNumber c2 = a.subtract(b)
	ComplexNumber c3 = a.multiply(b)
	ComplexNumber c4 = a.divide(b)

*/
