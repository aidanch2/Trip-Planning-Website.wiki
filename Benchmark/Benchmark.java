/* Example of a template method used to benchmark operations.
 */
//package performance;

import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Collections;

class Benchmark {
	public static void main(String[] args) {

		try (
			PrintStream log = new PrintStream("dynmemuse4.txt");
		) {
			BenchmarkRunner.showHeadings(log);
			for (int n = 128; n <= 513; n += 128) {
				runBenchmarks(n, log);
			}
		} catch (FileNotFoundException e) {};
	}

	private static void runBenchmarks(int n, PrintStream log) {
		System.out.println(n);
		new ArrLstDefN().time(n, log);
		new ArrLstSet().time(n, log);
		new ArrLst1().time(n, log);
		new ArrLstN().time(n, log);
		new ArrLong1().time(n, log);
		new ArrLongN().time(n, log);
		new Arr1().time(n, log);
		new ArrN().time(n, log);
		log.flush();
	}
}





class Arr1 extends BenchmarkRunner {

	long[] array;

	public String name() {
		return "long[n] init";
	}

	public void init(int n) {
		array = new long[n];
	}

	public void create(int n) { }

	public void add(int value) {
		array[value] = (long) value;
	}
}


class ArrN extends BenchmarkRunner {

	long[] array;

	public String name() {
		return "long[n] create";
	}

	public void init(int n) { }

	public void create(int n) {
		array = new long[n];
	}

	public void add(int value) {
		array[value] = (long) value;
	}
}


class ArrLong1 extends BenchmarkRunner {

	Long[] array;

	public String name() {
		return "Long[n] init";
	}

	public void init(int n) { array = new Long[n]; }

	public void create(int n) { }

	public void add(int value) {
		array[value] = (long) value;
	}
}


class ArrLongN extends BenchmarkRunner {

	Long[] array;

	public String name() {
		return "Long[n] create";
	}

	public void init(int n) { }

	public void create(int n) {
		array = new Long[n];
	}

	public void add(int value) {
		array[value] = (long) value;
	}
}


class ArrLst1 extends BenchmarkRunner {

	ArrayList<Long> array;

	public String name() {
		return "new ArrayList<Long>(n) init/clear/add";
	}

	public void init(int n) { array = new ArrayList<>(n);}

	public void create(int n) { array.clear(); }

	public void add(int value) {
		array.add((long) value);
	}
}


class ArrLstN extends BenchmarkRunner {

	ArrayList<Long> array;

	public String name() {
		return "new ArrayList<Long>(n) create/add";
	}

	public void init(int n) { }

	public void create(int n) {
		array = new ArrayList<>(n);
	}

	public void add(int value) {
		array.add((long) value);
	}
}


class ArrLstDefN extends BenchmarkRunner {

	ArrayList<Long> array;

	public String name() {
		return "new ArrayList<Long>() create/add";
	}

	public void init(int n) { }

	public void create(int n) {
		array = new ArrayList<>();
	}

	public void add(int value) {
		array.add((long) value);
	}
}


class ArrLstSet extends BenchmarkRunner {

	ArrayList<Long> array;

	public String name() {
		return "new ArrayList<Long>(n) init/set";
	}

	public void init(int n) { array = new ArrayList<Long>(Collections.nCopies(n,0L));  }

	public void create(int n) {  }

	public void add(int value) { array.set(value, (long) value); }
}




