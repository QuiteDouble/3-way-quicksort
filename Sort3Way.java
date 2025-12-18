
public class Sort3Way {

	public static <T extends Comparable<T>> void quickSort3Way(T[] a, int lo, int hi) {
		if ((hi - lo) <= 1)
			return;

		T p = a[lo];
		int i = lo; // see hint 1
		int j = lo + 1;
		int k = hi;

		while (j < k) { // see hint 2
			int c = a[j].compareTo(p);
			if (c < 0) {
				ArrayUtils.swap(a, i, j); // see hint 3
				i++;
			}
			else if (c > 0) {
				k--;
				ArrayUtils.swap(a, j, k); // see hint 3
			}
			else {
				j++; // see hint 3
			}
		}

		quickSort3Way(a,lo,i); // see hint 4
		quickSort3Way(a,k,hi); // see hint 4
	}

	public static <T extends Comparable<T>> void quickSort3Way(T[] a) {
		RandomUtils.shuffle(a);
		quickSort3Way(a, 0, a.length);
	}
}
