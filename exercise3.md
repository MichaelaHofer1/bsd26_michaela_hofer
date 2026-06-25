
# Advantages of Unit Testing

- finding errors early makes solving them easier
- the later the error is detected, the more expensive the fix will be
- Unit tests are quick to run 
- prevents dragging the error to later stages and potentially making it worse and harder to fix


## Testcases in CalculatorTest.java:
1. Addition:
    - addition with positive integers: 6+4=10
    - addition with negative integers: (-5)+(-5)=(-10)
    - addition with doubles: 0.3+0.7=1

2. Subtraction:
   - subtraction with positive integers: 15-5=10
   - subtraction with negative integers: (-3)-(-4)=1
   - subtraction with doubles: 1.3-0.3= 1
   
3. Division:
    - division with positive integers: 6/3=2
    - division with negative integers: (-6)/(-3)=2
    - division by zero: 6/0=0 () (testcase returns "Error - division by zero" as expected output)

4. Multiplication
    - multiplication with positive integers: 2*4=8
    - multiplication with negative integers: (-2)*(-4)=8
    - multiplication with doubles: 2.1*4=8.4