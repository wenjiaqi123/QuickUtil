package top.springframework.boot.core.lang;

/**
 * 字符串工具类
 * @author wen7.online
 */
public class StringUtils {
	/**
	 * 判断字符串是否为空
	 * @param str 字符串
	 * @return true: 为空 false: 不为空
	 */
	public static boolean isEmpty(String str) {
		return str == null || str.trim().isEmpty();
	}

	/**
	 * 判断字符串是否不为空
	 * @param str 字符串
	 * @return true: 不为空 false: 为空
	 */
	public static boolean isNotEmpty(String str) {
		return str != null && !str.trim().isEmpty();
	}
}