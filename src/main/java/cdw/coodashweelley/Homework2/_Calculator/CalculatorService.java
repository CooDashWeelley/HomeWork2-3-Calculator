package cdw.coodashweelley.Homework2._Calculator;

import org.springframework.stereotype.Service;

@Service
public class CalculatorService {

    public String startCalculator() {
        return "welcome to calculator";
    }

    public String plus(Integer num1, Integer num2) {
        if (num1 == null || num2 == null) {
            return "enter data";
        } else {
            float i = (float) num1 + num2;
            return num1 + "+" + num2 + "=" + i;
        }
    }

    public String minus(Integer num1, Integer num2) {
        if (num1 == null || num2 == null) {
            return "enter data";
        } else {
            float i = (float) num1 - num2;
            return num1 + "-" + num2 + "=" + i;
        }
    }

    public String multiply(Integer num1, Integer num2) {
        if (num1 == null || num2 == null) {
            return "enter data";
        } else {
            float i = (float) num1 * num2;
            return num1 + "*" + num2 + "=" + i;
        }
    }

    public String divide(Integer num1, Integer num2) {
        if (num1 == null || num2 == null) {
            return "enter data";
        } else if (num2 == 0) {
            return "division by 0 impossible";
        } else {
            float i = (float) num1 / num2;
            return num1 + "/" + num2 + "=" + i;
        }
    }
}
