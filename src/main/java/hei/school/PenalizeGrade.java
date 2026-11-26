package hei.school;

public class PenalizeGrade {
    static double penalize(double grade, long daysLate) {
        double new_grade = grade;
        int jours = 0;
        while (daysLate > 0 && jours < 5) {
            new_grade = new_grade - (grade * 10) / 100.0;
            daysLate--;
            jours++;
        }
        return Math.max(0, Math.round(new_grade * 10) / 10.0);
    }
}