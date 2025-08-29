package com.example.bfh.service;

import com.example.bfh.AppProperties;
import org.springframework.stereotype.Service;

@Service
public class SolverService {

    private final AppProperties props;

    public SolverService(AppProperties props) {
        this.props = props;
    }

    public int decideQuestionNumber() {
        String reg = props.getRegNo();
        String lastTwoDigits = reg.replaceAll("\\D", "");
        if (lastTwoDigits.length() >= 2) {
            lastTwoDigits = lastTwoDigits.substring(lastTwoDigits.length() - 2);
        } else if (lastTwoDigits.length() == 1) {
            // only one digit present
        } else {
            // no digits; default to Q1
            return 1;
        }
        int n = Integer.parseInt(lastTwoDigits);
        return (n % 2 == 0) ? 2 : 1;
    }

    /**
     * TODO: Replace the placeholder SQL with the solution required by the Google Drive question.
     * The PDF assigns the SQL problem based on the last two digits of regNo.
     */
    public String computeFinalQuery(int questionNumber) {
        if (questionNumber == 1) {
            // Placeholder: replace with the actual solution for Question 1
            return "/* TODO: Replace with real SQL for Question 1 */ SELECT 1 AS result;";
        } else {
            // Placeholder: replace with the actual solution for Question 2
            return "/* TODO: Replace with real SQL for Question 2 */ SELECT 2 AS result;";
        }
    }
}
