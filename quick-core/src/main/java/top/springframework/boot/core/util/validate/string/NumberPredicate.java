package top.springframework.boot.core.util.validate.string;

import java.util.function.Predicate;

/**
 * 纯数字检测
 *
 * @author wen7.online
 */
public class NumberPredicate implements Predicate<String> {

    /**
     * 纯数字检测
     *
     * @param s 校验字符串
     * @return 是否是纯数字 true: 是纯数字 false: 不是纯数字
     */
    @Override
    public boolean test(String s) {
        return s.matches("\\d+");
    }

    public static void main(String[] args) {
        boolean test = new NumberPredicate().test("");
        System.out.println("test = " + test);
    }
}
