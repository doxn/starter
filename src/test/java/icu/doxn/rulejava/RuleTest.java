package icu.doxn.rulejava;

import icu.doxn.rulejava.service.Rule;
import org.junit.jupiter.api.Test;

public class RuleTest {

    @Test
    public void test() {
        Rule rule = new Rule();
        String yuan = rule.toYuan(0);
        System.out.println("yuan = " + yuan);
    }
}
