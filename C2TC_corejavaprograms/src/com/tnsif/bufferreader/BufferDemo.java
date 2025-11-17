package com.tnsif.bufferreader;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;


public class BufferDemo {

	public static void main(String[] args) throws IOException{
		// TODO Auto-generated method stub
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		String name=br.readLine();
		int age=Integer.parseInt(br.readLine());

	}

}
