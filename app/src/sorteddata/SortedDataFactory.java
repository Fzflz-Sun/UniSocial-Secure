package sorteddata;

import java.util.Comparator;

/**
 * As of week 3, the only concrete class implementing SortedData is SortedArrayList.
 * Accordingly, every class that needs to store sorted data - such as UserDAO and PostDAO
 * which extend DAO, as well as Post (for its replies) - could invoke the constructor
 * of SortedArrayList manually.
 * However, suppose that another implementation of SortedData existed, as indeed it will
 * next week. If that implementation is superior, we would need to modify each of the
 * existing classes, because they are strongly dependent on the particular implementation.
 * By using this simple instance of the Factory design pattern, we can instead direct
 * each of UserDAO, PostDAO, and Post through this Factory, and centralise any necessary
 * changes to just the single line of code here.
 */
public class SortedDataFactory {
	public static <T> SortedData<T> makeSortedData(Comparator<T> comparator) {
		return new sorteddata.sortedarraylist.SortedArrayList<>(comparator);
	}
}
