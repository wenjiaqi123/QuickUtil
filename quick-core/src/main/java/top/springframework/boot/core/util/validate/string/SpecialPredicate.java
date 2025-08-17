package top.springframework.boot.core.util.validate.string;

import top.springframework.boot.core.lang.ListUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.function.Predicate;

/**
 * 特殊字符校验
 * 白名单: 至少包含一个白名单中的特殊字符
 * 黑名单: 不能包含黑名单中的特殊字符
 * 特殊字符校验规则: 白名单和黑名单不能有交集
 *
 * @author wen7.online
 */
public class SpecialPredicate implements Predicate<String> {
    private static final Logger log = LoggerFactory.getLogger(SpecialPredicate.class);

    private final List<String> specialWhiteList;
    private final List<String> specialBlackList;

    /**
     * 构造器
     *
     * @param specialWhiteList 白名单
     * @param specialBlackList 黑名单
     */
    public SpecialPredicate(List<String> specialWhiteList, List<String> specialBlackList) {
        this.specialWhiteList = specialWhiteList;
        this.specialBlackList = specialBlackList;
    }


    @Override
    public boolean test(String s) {
        // 白名单==null && 黑名单==null,则不校验
        if (ListUtils.isEmpty(specialWhiteList) && ListUtils.isEmpty(specialBlackList)) {
            return true;
        }

        // 白名单=null && 黑名单!=null,只校验黑名单
        if (ListUtils.isEmpty(specialWhiteList) && ListUtils.isNotEmpty(specialBlackList)) {
            return testBlackListRegular(s, specialBlackList);
        }

        // 白名单!=null && 黑名单==null,只校验白名单
        if (ListUtils.isNotEmpty(specialWhiteList) && ListUtils.isEmpty(specialBlackList)) {
            return testWhiteListRegular(s, specialWhiteList);
        }

        // 白名单!=null && 黑名单!=null,校验黑白名单是否有交集
        if (ListUtils.isNotEmpty(specialWhiteList) && ListUtils.isNotEmpty(specialBlackList)) {
            boolean testCharList = testCharList(specialWhiteList, specialBlackList);

            boolean whiteListRegular = testWhiteListRegular(s, specialWhiteList);
            boolean blackListRegular = testBlackListRegular(s, specialBlackList);
            return whiteListRegular && blackListRegular;
        }
        return false;
    }

    /**
     * 检查字符串与字符白名单 是否符合规则
     *
     * @param s             待校验字符串
     * @param whiteCharList 白名单
     * @return true:校验通过 false:校验不通过
     */
    public boolean testWhiteListRegular(String s, List<String> whiteCharList) {
        boolean containsSpecialChar = false;
        for (String whiteChar : whiteCharList) {
            if (s.contains(whiteChar)) {
                containsSpecialChar = true;
                break;
            }
        }
        return containsSpecialChar;
    }

    /**
     * 检查字符串与字符黑名单 是否符合规则
     *
     * @param s             待校验字符串
     * @param blackCharList 黑名单
     * @return true:校验通过 false:校验不通过
     */
    public boolean testBlackListRegular(String s, List<String> blackCharList) {
        for (String blackChar : blackCharList) {
            if (s.contains(blackChar)) {
                log.warn("{} 包含黑名单里的字符:{} - {}", s, blackCharList, blackChar);
                return false;
            }
        }
        return true;
    }

    /**
     * 校验黑白名单是否有交集,有交集说明有误
     *
     * @param specialWhiteList 白名单
     * @param specialBlackList 黑名单
     * @return 是否校验通过 true:通过 false:不通过
     */
    public boolean testCharList(List<String> specialWhiteList, List<String> specialBlackList) {
        for (String white : specialWhiteList) {
            for (String black : specialBlackList) {
                if (white.equals(black)) {
                    log.warn("特殊字符白名单 :{} 黑名单 :{} 有交集 :{}", specialWhiteList, specialBlackList, white);
                    throw new IllegalArgumentException("特殊字符校验规则有误,白名单和黑名单有交集");
                }
            }
        }
        return true;
    }
}