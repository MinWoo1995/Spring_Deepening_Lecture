package com.example.spring_deepening_filter.common.utils;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {
    Calculator calculator;

    @BeforeEach//각각의 어노테이션을 실행하기전에 먼저 실행하는것!(중복값을 모아서 먼저 실행)
    void setUp() {
        calculator = new Calculator();
        System.out.println("사전 실행");
    }

    @AfterEach
    void clear() {
        System.out.println("각각의 테스트 끝");
    }

    @Test//테스트 코드라고 선언
    void add() {
        System.out.println("add 실행");
        //given
        int num1 = 2;
        int num2 = 3;
        //when
        int result = calculator.add(num1, num2);
        //then
        assertEquals(5, result);//(내가 예상한 값, 실제 변수에 저장된 값의 비교)->참 거짓으로 표현
    }

    @Test
    void subtract() {
        System.out.println("sub 실행");
        //calculator = new Calculator();
        int result = calculator.sub(1, 2);
        assertEquals(-1, result);
    }

    @Test
    @DisplayName("나누기 실패 케이스 테스트-0으로 나눌떄")
    void divide_fail(){

        //given
        int num1 = 2;
        int num2 = 0;
        //when & then
        assertThrows(ArithmeticException.class,
                () -> calculator.div(10,0));

    }

}