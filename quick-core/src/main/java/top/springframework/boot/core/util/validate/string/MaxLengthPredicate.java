package top.springframework.boot.core.util.validate.string;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.function.Predicate;

/**
 * 最大长度检测
 *
 * @author wen7.online
 */
public class MaxLengthPredicate implements Predicate<String> {
    private static final Logger log = LoggerFactory.getLogger(MaxLengthPredicate.class);

    private final int maxLength;    // 最大长度

    public MaxLengthPredicate(int maxLength) {
        this.maxLength = maxLength;
    }

    @Override
    public boolean test(String s) {
        boolean b = s.length() <= maxLength;
        if (!b) {
            log.warn("字符串长度超过最大限制: {}，实际长度: {}", maxLength, s.length());
        }
        return b;
    }
}