package com.arrays.twod;

import java.util.Scanner;

public class NamesPrint {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a  row size : "); 
		int row = sc.nextInt();
		System.out.println("Enter a column size : "); 
		int col = sc.nextInt();
		
		String[][] names = new String[row][col];
		
		System.out.println("Enter Names : "); 
		for(int i = 0; i < row ; i++ ) {
			for(int j = 0; j < col; j++) {
				names[i][j] = sc.next();
			}
		} 
		
		for(String[] name : names) {
			for(String n : name) {
				System.out.print(n+" | ");
			} 
			System.out.println();
		} 
		System.out.println();
		for(int i = 0; i<row; i++) {
			for(int j = 0; j<col; j++) {
				System.out.print(names[i][j]+" || ");
			} 
			System.out.println();
		}

	}

}
