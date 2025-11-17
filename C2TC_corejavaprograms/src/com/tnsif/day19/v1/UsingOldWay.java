package com.tnsif.day19.v1;


//1. Defining Implementable class
class MycubeImpl implements Mycube
{
	@Override
	public int getCube(int no) {
		return no*no*no;
	}
}
public class UsingOldWay {
	
		public static void main(String[] args) {
			//1. Using object of implementable class
			Mycube obj=new MycubeImpl();
			System.out.println("Cube is "+obj.getCube(3));

			//2. Using Anonymous class
			Mycube cubeObj=new Mycube() {	
				@Override
				public int getCube(int no) {				
					return no*no*no;
				}
			};
			System.out.println("Cube is "+cubeObj.getCube(5));				
		}

}
