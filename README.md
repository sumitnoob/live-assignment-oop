# Vehicle Class - Java OOP

**Name:** Ridhikanta Sarkar Sumit  
**ID:** IT24045

## Code

```java
class Vehicle {
    private String brand;
    private String color;

    public Vehicle(String brand, String color) {
        this.brand = brand;
        this.color = color;
    }

    public void Drive() {
        System.out.println("Vehicle Brand : " + brand);
        System.out.println("Vehicle Color : " + color);
        System.out.println("Vehicle is starting.....");
    }
}

public class IT24045 {
    public static void main(String[] args) {
        for (int i = 0; i < args.length; i++) {
            Vehicle v2 = new Vehicle(args[i], args[++i]);
            v2.Drive();
        }
    }
}
```

## How to Run

**Compile:**
```bash
javac IT24045.java
```

**Run:**
```bash
java IT24045 Toyota Red BMW Blue
```

**Output:**
```
Vehicle Brand : Toyota
Vehicle Color : Red
Vehicle is starting.....
Vehicle Brand : BMW
Vehicle Color : Blue
Vehicle is starting.....
```

## Note
Arguments must be in pairs — brand then color.
