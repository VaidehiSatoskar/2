//write a program to see the elegibility criteria for a student to get in engineering college

class EngineeringAdmission{
	public static void main(String[] args){
		int hscMarks=79;
		int entrance=91;
		int diploma=52;
		if((hscMarks>=60&&entrance>=91)||(diploma>=60&&entrance>=90)){
			System.out.println("you are eligible for engineering admission");
		}else{
			System.out.println("better luck next time");
		}
	}
}
