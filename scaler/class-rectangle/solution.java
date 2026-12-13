class Rectangle {
    // Define properties here
    int length, breadth;

    public Rectangle(int length,int breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    int perimeter(){
		// Complete the function
        return 2 * (this.length + this.breadth);
	}
	
	int area(){
		// Complete the function
        return this.length * this.breadth;
	}
}

/*
    Rectangle a = new Rectangle(2, 3)  // Length = 2, Breadth = 3
	a.perimeter() // Should give 10
    a.area() // Should give 6
*/
