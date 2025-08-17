package top.springframework.boot.core.util.validate.string;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.function.Predicate;


/**
 * @author wen7.online
 */
public class MinLengthPredicate implements Predicate<String>{
    private static final Logger log = LoggerFactory.getLogger(MinLengthPredicate.class);
    private final int minLength;

    public MinLengthPredicate(int length) {
        this.minLength = length;
    }

    @Override
    public boolean test(String s) {
        boolean b = s.length() >= minLength;
        if (!b) {
            log.warn("校验字符串长度不满足要求: {} < {}", s.length(), minLength);
        }
        return b;
    }
}