package icu.doxn.rulejava.service;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class Rule {
    static void main() {
        Rule rule = new Rule();
        System.out.println("rule.calculateFee(1, 1.2) = " + rule.calculateFee(1, 1.2));
        System.out.println("rule.calculateFee(1, 1.2) = " + rule.calculateFee(1, 1.6));
        System.out.println("rule.calculateFee(1, 1.2) = " + rule.calculateFee(1, 2));
    }
    // 单位分
    public int calculateFee(double startTime, double endTime) {
        int fee = 0;
        if(startTime >= endTime) {
            throw new IllegalArgumentException("Start time must be less than end time");
        }
        double duration = endTime - startTime;
        if(duration < 0.5) {
            return 0;
        }
        fee =  (250 * (int) Math.ceil(duration * 2)) /2;
        log.info("fee = " + fee);
        System.out.println("toYuan(fee) = " + toYuan(fee));
        return fee;
    }


    public String toYuan(int amount) {
        return String.valueOf(amount / 100);
    }
}
