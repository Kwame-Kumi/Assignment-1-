public void executeGradeReport(double score) {

    if (!validateScore(score)) {
        System.out.println("Invalid Score");
        return; // Stop execution if invalid
    }

    char letterGrade = calculateLetterGrade(score);

    // 3. Pass the result to the display method
    displayPerformanceMessage(letterGrade);
}
