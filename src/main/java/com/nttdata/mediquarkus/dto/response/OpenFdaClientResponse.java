package com.nttdata.mediquarkus.dto.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class OpenFdaClientResponse {

  public List<OpenFdaClientResponse.DrugResult> results;

  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class DrugResult {
    @JsonProperty("openfda")
    public OpenFdaClientResponse.DrugResult.OpenFda openfda;

    @JsonProperty("indications_and_usage")
    public List<String> indicationsAndUsage;

    @JsonProperty("warnings")
    public List<String> warnings;

    @JsonProperty("dosage_and_administration")
    public List<String> dosageAndAdministration;

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class OpenFda {
      @JsonProperty("generic_name")
      public List<String> genericName;

      @JsonProperty("brand_name")
      public List<String> brandName;
    }
  }

}
