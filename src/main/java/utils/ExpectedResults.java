package utils;

public enum ExpectedResults {
    COMPUTE_ENGINE_TITLE ("Compute Engine"),
    EESTIMATE_PREVIEW_LINK ("https://cloud.google.com/products/calculator/estimate-preview/");

    private String expectedResult;

    ExpectedResults(String expectedResult){
        this.expectedResult = expectedResult;
    }

    public String getExpectedResult(){
        return expectedResult;
    }

    
}
