package com.springai.springaifirstproject.BugDetectiveAI;

public class BugReportDTO {

    private String errorExplanation;
    private String rootCause;
    private String suggestedFix;
    private String correctedCode;
    private String preventionTips;
    private String developerVerdict;

    public String getErrorExplanation() {
        return errorExplanation;
    }

    public void setErrorExplanation(String errorExplanation) {
        this.errorExplanation = errorExplanation;
    }

    public String getRootCause() {
        return rootCause;
    }

    public void setRootCause(String rootCause) {
        this.rootCause = rootCause;
    }

    public String getSuggestedFix() {
        return suggestedFix;
    }

    public void setSuggestedFix(String suggestedFix) {
        this.suggestedFix = suggestedFix;
    }

    public String getCorrectedCode() {
        return correctedCode;
    }

    public void setCorrectedCode(String correctedCode) {
        this.correctedCode = correctedCode;
    }

    public String getPreventionTips() {
        return preventionTips;
    }

    public void setPreventionTips(String preventionTips) {
        this.preventionTips = preventionTips;
    }

    public String getDeveloperVerdict() {
        return developerVerdict;
    }

    public void setDeveloperVerdict(String developerVerdict) {
        this.developerVerdict = developerVerdict;
    }
}
