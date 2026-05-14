package com.javarush.kalaida.arrival.service;

import com.javarush.kalaida.arrival.model.QuestStep;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QuestServiceTest {

    private QuestService questService;

    @BeforeEach
    void setUp(){
        questService = new QuestService();

    }

    // Шаг start
    @Test
    @DisplayName("Тест проверки начального шага на null")
    void testStartStepNotNull () {
        QuestStep step = questService.getStep("start");
        assertNotNull(step, "Шаг \"start\" не должен быть null");
    }

    @Test
    @DisplayName("Проверка id шага start")
    void testStartStepIdConcurrence () {
        QuestStep step = questService.getStep("start");
        assertEquals("start", step.getId(), "ID шага должен быть \"start\"");
    }

    @Test
    @DisplayName("Проверка текста стартового шага")
    void testGetStartStepTextTrue () {
        QuestStep step = questService.getStep("start");
        assertTrue(step.getText().contains("К профессору Луизе Бэнкс приезжают"),
                "Текст должен содержать отрывок \"К профессору Луизе Бэнкс приезжают\"");
    }

    @Test
    @DisplayName("Проверка текста первого варианта ответа в стартовом шаге")
    void testStartStepOption1True () {
        QuestStep step = questService.getStep("start");
        assertTrue(step.getOption1().contains("Луизе Бэнкс немного страшно,"),
                "Текст должен содержать отрывок \"Луизе Бэнкс немного страшно,\"");
    }

    @Test
    @DisplayName("Проверка текста второго варианта ответа в стартовом шаге")
    void testStartStepOption2True () {
        QuestStep step = questService.getStep("start");
        assertTrue(step.getOption2().contains("Луиза Бэнкс отказывается."),
                "Текст должен содержать отрывок \"Луиза Бэнкс отказывается.\"");
    }

    @Test
    @DisplayName("Проверка перехода из шага start на шаг firstContact")
    void testStartStepNextStepId1Concurrence () {
        QuestStep step = questService.getStep("start");
        assertEquals("firstContact", step.getNextStepId1(), "Должен быть: \"firstContact\"");
    }

    @Test
    @DisplayName("Проверка перехода из шага start на шаг проигрыша loseStart")
    void testStartStepNextStepId2Concurrence () {
        QuestStep step = questService.getStep("start");
        assertEquals("loseStart", step.getNextStepId2(), "Должен быть: \"loseStart\"");
    }

    // Шаг firstContact
    @Test
    @DisplayName("Тест проверки шага firstContact на null")
    void testFirstContactStepNotNull () {
        QuestStep step = questService.getStep("firstContact");
        assertNotNull(step, "Шаг \"firstContact\" не должен быть null");
    }

    @Test
    @DisplayName("Проверка id шага firstContact")
    void testFirstContactIdConcurrence () {
        QuestStep step = questService.getStep("firstContact");
        assertEquals("firstContact", step.getId(), "ID шага должен быть \"firstContact\"");
    }

    @Test
    @DisplayName("Проверка текста шага firstContact")
    void testFirstContactTextTrue () {
        QuestStep step = questService.getStep("firstContact");
        assertTrue(step.getText().contains("Вместе с военной делегацией профессор прилетает на военную базу"),
                "Текст должен содержать отрывок \"Вместе с военной делегацией профессор прилетает на военную базу\"");
    }

    @Test
    @DisplayName("Проверка текста первого варианта ответа на шаге firstContact")
    void testFirstContactOption1True () {
        QuestStep step = questService.getStep("firstContact");
        assertTrue(step.getOption1().contains("Ей страшно, но миссия превыше всего."),
                "Текст должен содержать отрывок \"Ей страшно, но миссия превыше всего.\"");
    }

    @Test
    @DisplayName("Проверка текста второго варианта ответа на шаге firstContact")
    void testFirstContactOption2True () {
        QuestStep step = questService.getStep("firstContact");
        assertTrue(step.getOption2().contains("У Луизы начинается паническая атака от страха."),
                "Текст должен содержать отрывок \"У Луизы начинается паническая атака от страха.\"");
    }

    @Test
    @DisplayName("Проверка перехода из шага firstContact на шаг deadlock")
    void testFirstContactNextStepId1Concurrence () {
        QuestStep step = questService.getStep("firstContact");
        assertEquals("deadlock", step.getNextStepId1(), "Должен быть: \"deadlock\"");
    }

    @Test
    @DisplayName("Проверка перехода из шага firstContact на шаг проигрыша loseFirstContact")
    void testFirstContactNextStepId2Concurrence () {
        QuestStep step = questService.getStep("firstContact");
        assertEquals("loseFirstContact", step.getNextStepId2(), "Должен быть: \"loseFirstContact\"");
    }

    // Шаг deadlock
    @Test
    @DisplayName("Тест проверки шага deadlock на null")
    void testDeadlockStepNotNull () {
        QuestStep step = questService.getStep("deadlock");
        assertNotNull(step, "Шаг \"deadlock\" не должен быть null");
    }

    @Test
    @DisplayName("Проверка id шага deadlock")
    void testDeadlockIdConcurrence () {
        QuestStep step = questService.getStep("deadlock");
        assertEquals("deadlock", step.getId(), "ID шага должен быть \"deadlock\"");
    }

    @Test
    @DisplayName("Проверка текста шага deadlock")
    void testDeadlockTextTrue () {
        QuestStep step = questService.getStep("deadlock");
        assertTrue(step.getText().contains("Стоит отметить, что члены экспедиции облачены в защитные костюмы."),
                "Текст должен содержать отрывок \"Стоит отметить, что члены экспедиции облачены в защитные костюмы.\"");
    }

    @Test
    @DisplayName("Проверка текста первого варианта ответа на шаге deadlock")
    void testDeadlockOption1True () {
        QuestStep step = questService.getStep("deadlock");
        assertTrue(step.getOption1().contains("Во время очередной экспедиции, доктор Бэнкс"),
                "Текст должен содержать отрывок \"Во время очередной экспедиции, доктор Бэнкс\"");
    }

    @Test
    @DisplayName("Проверка текста второго варианта ответа на шаге deadlock")
    void testDeadlockOption2True () {
        QuestStep step = questService.getStep("deadlock");
        assertTrue(step.getOption2().contains("Луиза все так же пытается разобраться в символах,"),
                "Текст должен содержать отрывок \"Луиза все так же пытается разобраться в символах,\"");
    }

    @Test
    @DisplayName("Проверка перехода из шага deadlock на шаг weapon")
    void testDeadlockNextStepId1Concurrence () {
        QuestStep step = questService.getStep("deadlock");
        assertEquals("weapon", step.getNextStepId1(), "Должен быть: \"weapon\"");
    }

    @Test
    @DisplayName("Проверка перехода из шага deadlock на шаг проигрыша loseDeadlock")
    void testDeadlockNextStepId2Concurrence () {
        QuestStep step = questService.getStep("deadlock");
        assertEquals("loseDeadlock", step.getNextStepId2(), "Должен быть: \"loseDeadlock\"");
    }

    // Шаг weapon
    @Test
    @DisplayName("Тест проверки шага weapon на null")
    void testWeaponStepNotNull () {
        QuestStep step = questService.getStep("weapon");
        assertNotNull(step, "Шаг \"weapon\" не должен быть null");
    }

    @Test
    @DisplayName("Проверка id шага weapon")
    void testWeaponIdConcurrence () {
        QuestStep step = questService.getStep("weapon");
        assertEquals("weapon", step.getId(), "ID шага должен быть \"weapon\"");
    }

    @Test
    @DisplayName("Проверка текста шага weapon")
    void testWeaponTextTrue () {
        QuestStep step = questService.getStep("weapon");
        assertTrue(step.getText().contains("Исследователям удается продвинуться в расшифровке символов"),
                "Текст должен содержать отрывок \"Исследователям удается продвинуться в расшифровке символов\"");
    }

    @Test
    @DisplayName("Проверка текста первого варианта ответа на шаге weapon")
    void testWeaponOption1True () {
        QuestStep step = questService.getStep("weapon");
        assertTrue(step.getOption1().contains("Луиза Бэнкс считает, что инопланетяне имели ввиду не"),
                "Текст должен содержать отрывок \"Луиза Бэнкс считает, что инопланетяне имели ввиду не\"");
    }

    @Test
    @DisplayName("Проверка текста второго варианта ответа на шаге weapon")
    void testWeaponOption2True () {
        QuestStep step = questService.getStep("weapon");
        assertTrue(step.getOption2().contains("В лагере, Луиза и Ян пытаются разобраться,"),
                "Текст должен содержать отрывок \"В лагере, Луиза и Ян пытаются разобраться,\"");
    }

    @Test
    @DisplayName("Проверка перехода из шага weapon на шаг general")
    void testWeaponNextStepId1Concurrence () {
        QuestStep step = questService.getStep("weapon");
        assertEquals("general", step.getNextStepId1(), "Должен быть: \"general\"");
    }

    @Test
    @DisplayName("Проверка перехода из шага weapon на шаг проигрыша loseWeapon")
    void testWeaponNextStepId2Concurrence () {
        QuestStep step = questService.getStep("weapon");
        assertEquals("loseWeapon", step.getNextStepId2(), "Должен быть: \"loseWeapon\"");
    }

    //Шаг general
    @Test
    @DisplayName("Тест проверки шага general на null")
    void testGeneralStepNotNull () {
        QuestStep step = questService.getStep("general");
        assertNotNull(step, "Шаг \"general\" не должен быть null");
    }

    @Test
    @DisplayName("Проверка id шага general")
    void testGeneralIdConcurrence () {
        QuestStep step = questService.getStep("general");
        assertEquals("general", step.getId(), "ID шага должен быть \"general\"");
    }

    @Test
    @DisplayName("Проверка текста шага general")
    void testGeneralTextTrue () {
        QuestStep step = questService.getStep("general");
        assertTrue(step.getText().contains("Происходит взрыв..."),
                "Текст должен содержать отрывок \"Происходит взрыв...\"");
    }

    @Test
    @DisplayName("Проверка текста первого варианта ответа на шаге general")
    void testGeneralOption1True () {
        QuestStep step = questService.getStep("general");
        assertTrue(step.getOption1().contains("Луиза в своём «будущем видении» (через 18 лет)"),
                "Текст должен содержать отрывок \"Луиза в своём «будущем видении» (через 18 лет)\"");
    }

    @Test
    @DisplayName("Проверка текста второго варианта ответа на шаге general")
    void testGeneralOption2True () {
        QuestStep step = questService.getStep("general");
        assertTrue(step.getOption2().contains("Луиза не осмеливается лично связаться с китайским генералом."),
                "Текст должен содержать отрывок \"Луиза не осмеливается лично связаться с китайским генералом.\"");
    }

    @Test
    @DisplayName("Проверка перехода из шага general на шаг end")
    void testGeneralNextStepId1Concurrence () {
        QuestStep step = questService.getStep("general");
        assertEquals("end", step.getNextStepId1(), "Должен быть: \"end\"");
    }

    @Test
    @DisplayName("Проверка перехода из шага general на шаг проигрыша loseGeneral")
    void testGeneralNextStepId2Concurrence () {
        QuestStep step = questService.getStep("general");
        assertEquals("loseGeneral", step.getNextStepId2(), "Должен быть: \"loseGeneral\"");
    }

    //Шаг end
    @Test
    @DisplayName("Тест проверки шага end на null")
    void testEndStepNotNull () {
        QuestStep step = questService.getStep("end");
        assertNotNull(step, "Шаг \"end\" не должен быть null");
    }

    @Test
    @DisplayName("Проверка id шага end")
    void testEndIdConcurrence () {
        QuestStep step = questService.getStep("end");
        assertEquals("end", step.getId(), "ID шага должен быть \"end\"");
    }

    @Test
    @DisplayName("Проверка текста шага end")
    void testEndTextTrue () {
        QuestStep step = questService.getStep("end");
        assertTrue(step.getText().contains("Мир спасен. Пришельцы покидают Землю."),
                "Текст должен содержать отрывок \"Мир спасен. Пришельцы покидают Землю.\"");
    }

    @Test
    @DisplayName("Проверка текста первого варианта ответа на шаге end")
    void testEndOption1True () {
        QuestStep step = questService.getStep("end");
        assertTrue(step.getOption1().contains("Отказаться от этих отношений и избежать страданий."),
                "Текст должен содержать отрывок \"Отказаться от этих отношений и избежать страданий.\"");
    }

    @Test
    @DisplayName("Проверка текста второго варианта ответа на шаге end")
    void testEndOption2True () {
        QuestStep step = questService.getStep("end");
        assertTrue(step.getOption2().contains("Принять эти отношения, зная весь путь от начала до конца."),
                "Текст должен содержать отрывок \"Принять эти отношения, зная весь путь от начала до конца.\"");
    }

    @Test
    @DisplayName("Проверка перехода из шага end на шаг winRefusal")
    void testEndNextStepId1Concurrence () {
        QuestStep step = questService.getStep("end");
        assertEquals("winRefusal", step.getNextStepId1(), "Должен быть: \"winRefusal\"");
    }

    @Test
    @DisplayName("Проверка перехода из шага end на шаг проигрыша winAccept")
    void testEndNextStepId2Concurrence () {
        QuestStep step = questService.getStep("end");
        assertEquals("winAccept", step.getNextStepId2(), "Должен быть: \"winAccept\"");
    }

    //Шаг loseStart
    @Test
    @DisplayName("Тест проверки шага loseStart на null")
    void testLoseStartStepNotNull () {
        QuestStep step = questService.getStep("loseStart");
        assertNotNull(step, "Шаг \"loseStart\" не должен быть null");
    }

    @Test
    @DisplayName("Проверка id шага loseStart")
    void testLoseStartStepIdConcurrence () {
        QuestStep step = questService.getStep("loseStart");
        assertEquals("loseStart", step.getId(), "ID шага должен быть \"loseStart\"");
    }

    @Test
    @DisplayName("Проверка текста шага loseStart")
    void testLoseStartStepTextTrue () {
        QuestStep step = questService.getStep("loseStart");
        assertTrue(step.getText().contains("Луиза смотрит по телевизору, как в обществе нарастает паника"),
                "Текст должен содержать отрывок \"Луиза смотрит по телевизору, как в обществе нарастает паника\"");
    }

    @Test
    @DisplayName("Проверка, что первый вариант ответа на шаге loseStart null")
    void testLoseStartStepOption1Null () {
        QuestStep step = questService.getStep("loseStart");
        assertNull(step.getOption1(), "не должно быть вариантов ответа");
    }

    @Test
    @DisplayName("Проверка, что второй вариант ответа на шаге loseStart null")
    void testLoseStartStepOption2Null () {
        QuestStep step = questService.getStep("loseStart");
        assertNull(step.getOption1(), "не должно быть вариантов ответа");
    }

    @Test
    @DisplayName("Проверка, что шаг loseStart финальный")
    void testLoseStartStepIsFinal () {
        assertTrue(questService.isFinalStep("loseStart"), "\"loseStart\" должен быть финальным шагом");
    }

    // Шаг loseFirstContact
    @Test
    @DisplayName("Тест проверки шага loseFirstContact на null")
    void testLoseFirstContactStepNotNull () {
        QuestStep step = questService.getStep("loseFirstContact");
        assertNotNull(step, "Шаг \"loseFirstContact\" не должен быть null");
    }

    @Test
    @DisplayName("Проверка id шага loseFirstContact")
    void testLoseFirstContactStepIdConcurrence () {
        QuestStep step = questService.getStep("loseFirstContact");
        assertEquals("loseFirstContact", step.getId(), "ID шага должен быть \"loseFirstContact\"");
    }

    @Test
    @DisplayName("Проверка текста шага loseFirstContact")
    void testLoseFirstContactStepTextTrue () {
        QuestStep step = questService.getStep("loseFirstContact");
        assertTrue(step.getText().contains("Луиза остается в военном лагере и пытается помочь"),
                "Текст должен содержать отрывок \"Луиза остается в военном лагере и пытается помочь\"");
    }

    @Test
    @DisplayName("Проверка, что первый вариант ответа на шаге loseFirstContact null")
    void testLoseFirstContactStepOption1Null () {
        QuestStep step = questService.getStep("loseFirstContact");
        assertNull(step.getOption1(), "не должно быть вариантов ответа");
    }

    @Test
    @DisplayName("Проверка, что второй вариант ответа на шаге loseFirstContact null")
    void testLoseFirstContactStepOption2Null () {
        QuestStep step = questService.getStep("loseFirstContact");
        assertNull(step.getOption1(), "не должно быть вариантов ответа");
    }

    @Test
    @DisplayName("Проверка, что шаг loseFirstContact финальный")
    void testLoseFirstContactStepIsFinal () {
        assertTrue(questService.isFinalStep("loseFirstContact"), "\"loseFirstContact\" должен быть финальным шагом");
    }

    //Шаг loseDeadlock
    @Test
    @DisplayName("Тест проверки шага loseDeadlock на null")
    void testLoseDeadlockStepNotNull () {
        QuestStep step = questService.getStep("loseDeadlock");
        assertNotNull(step, "Шаг \"loseDeadlock\" не должен быть null");
    }

    @Test
    @DisplayName("Проверка id шага loseDeadlock")
    void testLoseDeadlockStepIdConcurrence () {
        QuestStep step = questService.getStep("loseDeadlock");
        assertEquals("loseDeadlock", step.getId(), "ID шага должен быть \"loseDeadlock\"");
    }

    @Test
    @DisplayName("Проверка текста шага loseDeadlock")
    void testLoseDeadlockStepTextTrue () {
        QuestStep step = questService.getStep("loseDeadlock");
        assertTrue(step.getText().contains("Ученые прилагают невероятные усилия"),
                "Текст должен содержать отрывок \"Ученые прилагают невероятные усилия\"");
    }

    @Test
    @DisplayName("Проверка, что первый вариант ответа на шаге loseDeadlock null")
    void testLoseDeadlockStepOption1Null () {
        QuestStep step = questService.getStep("loseDeadlock");
        assertNull(step.getOption1(), "не должно быть вариантов ответа");
    }

    @Test
    @DisplayName("Проверка, что второй вариант ответа на шаге loseDeadlock null")
    void testLoseDeadlockStepOption2Null () {
        QuestStep step = questService.getStep("loseDeadlock");
        assertNull(step.getOption1(), "не должно быть вариантов ответа");
    }

    @Test
    @DisplayName("Проверка, что шаг loseDeadlock финальный")
    void testLoseDeadlockStepIsFinal () {
        assertTrue(questService.isFinalStep("loseDeadlock"), "\"loseDeadlock\" должен быть финальным шагом");
    }

    //Шаг loseWeapon
    @Test
    @DisplayName("Тест проверки шага loseWeapon на null")
    void testLoseWeaponStepNotNull () {
        QuestStep step = questService.getStep("loseWeapon");
        assertNotNull(step, "Шаг \"loseWeapon\" не должен быть null");
    }

    @Test
    @DisplayName("Проверка id шага loseWeapon")
    void testLoseWeaponStepIdConcurrence () {
        QuestStep step = questService.getStep("loseWeapon");
        assertEquals("loseWeapon", step.getId(), "ID шага должен быть \"loseWeapon\"");
    }

    @Test
    @DisplayName("Проверка текста шага loseWeapon")
    void testLoseWeaponStepTextTrue () {
        QuestStep step = questService.getStep("loseWeapon");
        assertTrue(step.getText().contains("Военные пытаются подорвать корабль пришельцев"),
                "Текст должен содержать отрывок \"Военные пытаются подорвать корабль пришельцев\"");
    }

    @Test
    @DisplayName("Проверка, что первый вариант ответа на шаге loseWeapon null")
    void testLoseWeaponStepOption1Null () {
        QuestStep step = questService.getStep("loseWeapon");
        assertNull(step.getOption1(), "не должно быть вариантов ответа");
    }

    @Test
    @DisplayName("Проверка, что второй вариант ответа на шаге loseWeapon null")
    void testLoseWeaponStepOption2Null () {
        QuestStep step = questService.getStep("loseWeapon");
        assertNull(step.getOption1(), "не должно быть вариантов ответа");
    }

    @Test
    @DisplayName("Проверка, что шаг loseGeneral финальный")
    void testLoseWeaponStepIsFinal () {
        assertTrue(questService.isFinalStep("loseGeneral"), "\"loseGeneral\" должен быть финальным шагом");
    }

    //Шаг loseGeneral
    @Test
    @DisplayName("Тест проверки шага loseGeneral на null")
    void testLoseGeneralStepNotNull () {
        QuestStep step = questService.getStep("loseGeneral");
        assertNotNull(step, "Шаг \"loseGeneral\" не должен быть null");
    }

    @Test
    @DisplayName("Проверка id шага loseGeneral")
    void testLoseGeneralStepIdConcurrence () {
        QuestStep step = questService.getStep("loseGeneral");
        assertEquals("loseGeneral", step.getId(), "ID шага должен быть \"loseGeneral\"");
    }

    @Test
    @DisplayName("Проверка текста шага loseGeneral")
    void testLoseGeneralStepTextTrue () {
        QuestStep step = questService.getStep("loseGeneral");
        assertTrue(step.getText().contains("Военные в лагере решают, что, после взрыва,"),
                "Текст должен содержать отрывок \"Военные в лагере решают, что, после взрыва,\"");
    }

    @Test
    @DisplayName("Проверка, что первый вариант ответа на шаге loseGeneral null")
    void testLoseGeneralStepOption1Null () {
        QuestStep step = questService.getStep("loseGeneral");
        assertNull(step.getOption1(), "не должно быть вариантов ответа");
    }

    @Test
    @DisplayName("Проверка, что второй вариант ответа на шаге loseGeneral null")
    void testLoseGeneralStepOption2Null () {
        QuestStep step = questService.getStep("loseGeneral");
        assertNull(step.getOption1(), "не должно быть вариантов ответа");
    }

    @Test
    @DisplayName("Проверка, что шаг loseGeneral финальный")
    void testLoseGeneralStepIsFinal () {
        assertTrue(questService.isFinalStep("loseGeneral"), "\"loseGeneral\" должен быть финальным шагом");
    }

    // Шаг winRefusal
    @Test
    @DisplayName("Тест проверки шага winRefusal на null")
    void testWinRefusalStepNotNull () {
        QuestStep step = questService.getStep("winRefusal");
        assertNotNull(step, "Шаг \"winRefusal\" не должен быть null");
    }

    @Test
    @DisplayName("Проверка id шага winRefusal")
    void testWinRefusalStepIdConcurrence () {
        QuestStep step = questService.getStep("winRefusal");
        assertEquals("winRefusal", step.getId(), "ID шага должен быть \"winRefusal\"");
    }

    @Test
    @DisplayName("Проверка текста шага winRefusal")
    void testWinRefusalStepTextTrue () {
        QuestStep step = questService.getStep("winRefusal");
        assertTrue(step.getText().contains("Это очень сложный выбор. Не каждый сможет выбрать жизнь"),
                "Текст должен содержать отрывок \"Это очень сложный выбор. Не каждый сможет выбрать жизнь\"");
    }

    @Test
    @DisplayName("Проверка, что первый вариант ответа на шаге winRefusal null")
    void testWinRefusalStepOption1Null () {
        QuestStep step = questService.getStep("winRefusal");
        assertNull(step.getOption1(), "не должно быть вариантов ответа");
    }

    @Test
    @DisplayName("Проверка, что второй вариант ответа на шаге winRefusal null")
    void testWinRefusalStepOption2Null () {
        QuestStep step = questService.getStep("winRefusal");
        assertNull(step.getOption1(), "не должно быть вариантов ответа");
    }

    @Test
    @DisplayName("Проверка, что шаг winRefusal финальный")
    void testWinRefusalStepIsFinal () {
        assertTrue(questService.isFinalStep("winRefusal"), "\"winRefusal\" должен быть финальным шагом");
    }

    //Шаг winAccept
    @Test
    @DisplayName("Тест проверки шага winAccept на null")
    void testWinAcceptStepNotNull () {
        QuestStep step = questService.getStep("winAccept");
        assertNotNull(step, "Шаг \"winAccept\" не должен быть null");
    }

    @Test
    @DisplayName("Проверка id шага winAccept")
    void testWinAcceptStepIdConcurrence () {
        QuestStep step = questService.getStep("winAccept");
        assertEquals("winAccept", step.getId(), "ID шага должен быть \"winAccept\"");
    }

    @Test
    @DisplayName("Проверка текста шага winAccept")
    void testWinAcceptStepTextTrue () {
        QuestStep step = questService.getStep("winAccept");
        assertTrue(step.getText().contains("Это очень сложный выбор. Смысл в том, чтобы принять жизнь"),
                "Текст должен содержать отрывок \"Это очень сложный выбор. Смысл в том, чтобы принять жизнь\"");
    }

    @Test
    @DisplayName("Проверка, что первый вариант ответа на шаге winAccept null")
    void testWinAcceptStepOption1Null () {
        QuestStep step = questService.getStep("winAccept");
        assertNull(step.getOption1(), "не должно быть вариантов ответа");
    }

    @Test
    @DisplayName("Проверка, что второй вариант ответа на шаге winAccept null")
    void testWinAcceptStepOption2Null () {
        QuestStep step = questService.getStep("winAccept");
        assertNull(step.getOption1(), "не должно быть вариантов ответа");
    }

    @Test
    @DisplayName("Проверка, что шаг winAccept финальный")
    void testWinAcceptStepIsFinal () {
        assertTrue(questService.isFinalStep("winAccept"), "\"winAccept\" должен быть финальным шагом");
    }

    //Тест получения несуществующего шага

    @Test
    @DisplayName("Тест получения несуществующего шага")
    void textGetNonExistentStep() {
        QuestStep step = questService.getStep("non-existent");
        assertNull(step, "несуществующий шаг должен возвращать null");
    }
}