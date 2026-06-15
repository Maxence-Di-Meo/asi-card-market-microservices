package com.asi.equipe1.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.sp.controller.StaticCrt;
import org.junit.jupiter.api.Test;
import org.springframework.ui.ExtendedModelMap;
import org.springframework.ui.Model;

public class StaticCrtTest {

    @Test
    public void testIndex() {
        StaticCrt controller = new StaticCrt();
        String viewName = controller.index();
        assertEquals("home.html", viewName);
    }

    @Test
    public void testSell() {
        StaticCrt controller = new StaticCrt();
        String viewName = controller.sell();
        assertEquals("cardList-market-sell.html", viewName);
    }

    @Test
    public void testBuy() {
        StaticCrt controller = new StaticCrt();
        String viewName = controller.buy();
        assertEquals("cardList-market-buy.html", viewName);
    }

    @Test
    public void testLogin() {
        StaticCrt controller = new StaticCrt();
        String viewName = controller.login();
        assertEquals("loginUser.html", viewName);
    }

    @Test
    public void testRegister() {
        StaticCrt controller = new StaticCrt();
        String viewName = controller.register();
        assertEquals("formUser.html", viewName);
    }
}
