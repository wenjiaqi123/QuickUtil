package top.springframework.boot.core.lang;

import java.util.Collections;
import java.util.List;

public class ListUtils {
	public static <T> boolean isEmpty(List<T> list) {
		return list == null || list.isEmpty();
	}
	public static <T> boolean isNotEmpty(List<T> list) {
		return list != null && !list.isEmpty();
	}
	public static <T> List<T> emptyList() {
		return Collections.emptyList();
	}
}