package day15;

class Students {
    String names;
    int rollNos;

    Students(String names, int rollNos) {
        this.names = names;
        this.rollNos = rollNos;
    }
}

class Exam extends Students {
    int mark1, mark2, mark3;

    Exam(String names, int rollNos, int mark1,
         int mark2, int mark3) {

        super(names, rollNos);

        this.mark1 = mark1;
        this.mark2 = mark2;
        this.mark3 = mark3;
    }
}

class Result extends Exam {

    Result(String names, int rollNos, int mark1,
           int mark2, int mark3) {

        super(names, rollNos, mark1, mark2, mark3);
    }
    void displayResult() {
        int total = mark1 + mark2 + mark3;
        double average = total / 3.0;

        System.out.println("Name: " + names);
        System.out.println("Roll No: " + rollNos);
        System.out.println("Total: " + total);
        System.out.println("Average: " + average);
    }
}
public class StudentExamResult {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Result r = new Result("Rajiv", 101, 80, 90, 85);

        r.displayResult();
	}

}
