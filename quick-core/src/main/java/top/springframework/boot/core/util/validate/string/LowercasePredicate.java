package top.springframework.boot.core.util.validate.string;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.function.Predicate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 强度校验策略：小写字母
 * @author wen7.online
 */
public class LowercasePredicate implements Predicate<String> {
    private static final Logger log = LoggerFactory.getLogger(LowercasePredicate.class);

    private int atLeastNumber = 1;

    public LowercasePredicate() {
        this(1);
    }

    public LowercasePredicate(int atLeastNumber) {
        this.atLeastNumber = atLeastNumber;
    }

    @Override
    public boolean test(String s) {
        Pattern pattern = Pattern.compile("[a-z]");
        Matcher matcher = pattern.matcher(s);

        int count = 0;
        while (matcher.find()) {
            count++;
            if (count >= atLeastNumber) {
                return true;
            }
        }
        log.warn("校验字符串 '{}' 中小写字母数量不足，至少需要 {} 个，但实际有 {} 个", s, atLeastNumber, count);
        return false;
    }
}