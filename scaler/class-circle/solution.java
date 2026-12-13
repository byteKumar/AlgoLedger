class Circle {
    // Define properties here
    int radius;
    
    // Define constructor here
    public Circle(int radius) {
        this.radius = radius;
    }


    float perimeter(){
		// Complete the function
        return (float)(2 * 3.14 * this.radius);
		
	}
	
	float area(){
		// Complete the function
        return (float)(3.14 * this.radius * this.radius);
		
	}
}

/*
    Circle a = new Circle(3)  // Radius = 3
	a.perimeter() // 18.84
    a.area() // 28.26
*/
