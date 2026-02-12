class Selftest {
    public static void main(String[] args) {
        // Question1
        System.out.println("Hello Java");
        // Question 2
        System.out.println("Susruthi");
        System.out.println("24");
        System.out.println("India");
        System.out.println("ITM");
        System.out.println("Deeplearning");
        // Question 3
        System.out.print("JavaIsEasy");
        System.out.println("JavaIsEasy");
        // Question 4
        String name = "susruthi";
        int age = 24;
        double height = 158.1;
        System.out.println(name);
        System.out.println(age);
        System.out.println(height);
        // Question 5
        int a = 20;
        int b = 30;
        int c = a + b;
        System.out.println(c);
        // question 6
        int i = 12;
        System.out.println(i);
        i = 40;
        System.out.println(i);
        int result = addnumbers();
        System.out.println(result);

        calculatetotalPrice();
        // Question9
        char grade = 'A';
        char gender = 'F';
        System.out.println(grade);
        System.out.println(gender);

        int totalmarks = 35;
        int passmarks = 30;
        boolean ispassed = totalmarks >= passmarks;
        System.out.println(ispassed);

        // q11
        String sentence = "Java is best programming language";
        System.out.println(sentence);
        // q12
        String Firstname = "siri";
        int aged = 29;
        System.out.print("My name is " + Firstname + " and my age is " + aged);
        // q13
        String Name = "Preethi";
        int rollnumber = 33;
        double fee = 10090.3;
        boolean isPaid = true;
        System.out.println(Name);
        System.out.println(rollnumber);
        System.out.println(fee);
        System.out.println(isPaid);
        // q14
        int temperature = 32;
        boolean isHot = temperature >= 30;
        System.out.println(isHot);

        // q18
        int x = 29;
        int y = 45;
        int sum = x + y;
        boolean isGreat = sum >= 50;
        System.out.println(sum);
        System.out.println(isGreat);

        double length = 112.5;
        double width = 176.5;
        double area = length * width;
        System.out.println("Area of rectangle is " + area);
        int p = 123;
        int q = 345;

        System.out.println("addition:" + (p + q));
        System.out.println("subtraction:" + (p - q));
        System.out.println("multiplication:" + (p * q));
        // Operators

        int e = 18;
        int f = 32;
        int Sumation = e + f;
        int difference = e - f;
        int product = e * f;
        int Quotient = e / f;
        System.out.println(Sumation);
        System.out.println(difference);
        System.out.println(product);
        System.out.println(Quotient);

        int M = 12;
        int N = 5;
        int remainder = M % N;
        System.out.println(remainder);

        int telugu = 44;
        int english = 46;
        int summarks = telugu + english;
        int numof_subjects = 2;
        double average_marks = (double) summarks / numof_subjects;
        System.out.println(summarks);
        System.out.println(numof_subjects);
        System.out.println(average_marks);

        int Num = 100;
        boolean isGreater = Num > 100;
        System.out.println(isGreater);

        int twonumber = 4;
        int numbers = 4;
        boolean isEqual = twonumber == numbers;
        System.out.println(isEqual);
        int myage = 20;
        int voteage = 18;
        boolean isCorrectage = myage >= voteage;
        System.out.println(myage);
        System.out.println(voteage);
        System.out.println(isCorrectage);
        String studentName = "Joy";
        int mark = 50;
        int attendance = 80;
        boolean istrue = mark >= 35 && attendance >= 75;
        System.out.println(studentName);
        System.out.println(istrue);
        int value = 30;
        boolean isValid = value < 10 || value > 50;
        System.out.println(isValid);

        boolean xy = true;
        System.out.println(!xy);

        int val = 10;

    }

    // Question 7
    static int addnumbers() {
        int maths = 98;
        int science = 92;
        int History = 97;

        return maths + science + History;
    }

    // Question8
    static void calculatetotalPrice() {
        double Glass = 99.99;
        double Chips = 60.00;
        double totalprice = Glass + Chips;
        System.out.println(totalprice);
    }

}
