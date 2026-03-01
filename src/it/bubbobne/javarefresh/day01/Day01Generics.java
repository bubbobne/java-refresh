package it.bubbobne.javarefresh.day01;

import java.util.ArrayList;
import java.util.List;

/**
 * Producr extends consumer super PECS,  the list produce integer or the list consume integer
 */
public class Day01Generics {

	public static void main(String[] args) {
		List<Integer> myIntList = new ArrayList();
		List<Double> myDoubleList = new ArrayList();

		myIntList.add(1);
		myDoubleList.add(1.0);
		// as producer
		Day01Generics.printMyList(myIntList);
		Day01Generics.printMyList(myDoubleList);

		// as consumer
		Day01Generics.addNumber(myIntList);
		Day01Generics.printMyList(myIntList);
		Day01Generics.addNumber(new ArrayList<Number>());

		// other example
		
		Day01Generics.process(myIntList, 10);
		Day01Generics.process(myDoubleList, 10.0);

		
	}

	public static void printMyList(final List<? extends Number> myList) {
		for (Number item : myList) {
			System.out.println(" " + item);

		}
	}

	public static List<?> addNumber(List<? super Integer> myList) {
		myList.add(10);
		return myList;
	}

	public static <T> void process(final List<T> myList, T a) {
		myList.add(a);
		for (T item : myList) {
			System.out.println("process" + item);
		}
	}

}
