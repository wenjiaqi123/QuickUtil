package top.springframework.boot.core.util.random;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

/**
 * 随机数工具类
 *
 * @author wen7.online
 */
public class RandomUtils {
	private static final String NUMERICAL_CHARACTERS = "0123456789";
	private static final String UPPERCASE_CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
	private static final String LOWERCASE_CHARACTERS = "abcdefghijklmnopqrstuvwxyz";

	/**
	 * 获得随机数,获得一个从 [min,max] 之间的随机数
	 */
	public static int getInt(Integer min, Integer max) {
		int realMin = (min != null) ? min : Integer.MIN_VALUE;
		int realMax = (max != null) ? max : Integer.MAX_VALUE;

		// 确保 realMin <= realMax
		if (realMin > realMax) {
			int temp = realMin;
			realMin = realMax;
			realMax = temp;
		}

		if (realMin == realMax) {
			return realMin;
		}

		long range = (long) realMax - realMin + 1;

		if (range <= Integer.MAX_VALUE) {
			return ThreadLocalRandom.current().nextInt((int) range) + realMin;
		} else {
			// 范围超过int最大值时，循环生成直到落在区间内
			int randomNum;
			do {
				randomNum = ThreadLocalRandom.current().nextInt();
			} while (randomNum < realMin || randomNum > realMax);
			return randomNum;
		}
	}
	/**
	 * 获得随机数,获得一个从 [0,max] 之间的随机数
	 */
	public static boolean getBoolean() {
		return new Random().nextBoolean();
	}

	/**
	 * 随机生成 4位验证码
	 */
	public static String getVerifyCode4() {
		return String.valueOf(getInt(1000, 9999));
	}

	/**
	 * 随机生成 6位验证码
	 */
	public static String getVerifyCode6() {
		return String.valueOf(getInt(100000, 999999));
	}
}