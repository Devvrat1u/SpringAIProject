package com.springai.springaifirstproject.StructuredResponse;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class TestCaseController {
    private final TestCaseGeneratorService testCaseGeneratorService;

    public TestCaseController(TestCaseGeneratorService testCaseGeneratorService){
        this.testCaseGeneratorService=testCaseGeneratorService;
    }

    @GetMapping("/testCase")
    public String getTestCase(){
        return "StructuredResponse/testcase";
    }

    @PostMapping("/caseTested")
    public String caseTested(@RequestParam("applicationName") String applicationName,@RequestParam("numberOfTestCases") Integer numberOfTestCases,@RequestParam("featureDescription") String featureDescription,@RequestParam("featureName") String featureName, Model model){
        model.addAttribute("applicationName",applicationName);
        model.addAttribute("numberOfTestCases",numberOfTestCases);
        model.addAttribute("featureDescription",featureDescription);
        model.addAttribute("featureName",featureName);

        if(applicationName == null || applicationName.isBlank() || numberOfTestCases == null || featureDescription == null || featureDescription.isBlank() || featureName == null || featureName.isBlank()){
            model.addAttribute("error","Please enter valid java code review");
            return "StructuredResponse/testcase";
        }

        try {
            List<String> testCases = testCaseGeneratorService.generateTestCase(applicationName, featureName, featureDescription, numberOfTestCases);
            model.addAttribute("testCases",testCases);
        }catch (Exception e){
            e.printStackTrace();
            model.addAttribute("error","Unable to review ypur code");
        }
        return "StructuredResponse/testcase";
    }
}
