package com.javarush.kalaida.arrival.controller;


import com.javarush.kalaida.arrival.model.QuestStep;
import com.javarush.kalaida.arrival.service.QuestService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/game")
public class GameServlet extends HttpServlet {

    private final QuestService questService = new QuestService();

    @Override
    protected void doGet (HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        String stepId = request.getParameter("step");
        if (stepId == null || stepId.isEmpty()){
        stepId = "start";
        }

        QuestStep step = questService.getStep(stepId);
        if (step == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "Шаг не найден");
            return;
        }

        request.setAttribute("step", step);
        request.getRequestDispatcher("/game.jsp").forward(request, response);
    }

    @Override
    protected void doPost (HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        HttpSession session = request.getSession();
        String answer = request.getParameter("answer");
        String currentStepId = request.getParameter("currentStep");

        if (answer == null || currentStepId == null) {
            response.sendRedirect(request.getContextPath() + "/game?step=start");
            return;
        }

        QuestStep currentStep = questService.getStep(currentStepId);
        if (currentStep == null) {
            response.sendRedirect(request.getContextPath() + "/game?step=start");
            return;
        }

        String nextStepId;
        if ("1".equals(answer)) {
            nextStepId = currentStep.getNextStepId1();
        } else {
            nextStepId = currentStep.getNextStepId2();
        }

        if (questService.isFinalStep(nextStepId)) {
            Integer gamesPlayed = (Integer) session.getAttribute("gamesPlayed");
            if (gamesPlayed == null) {
                gamesPlayed = 0;
            }
            gamesPlayed++;
            session.setAttribute("gamesPlayed", gamesPlayed);
        }

        response.sendRedirect(request.getContextPath() + "/game?step=" + nextStepId);

    }
}
