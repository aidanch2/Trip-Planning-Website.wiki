package com.tco.requests;
import com.tco.misc.BadRequestException;
import com.tco.misc.OptimizerFactory;
import com.tco.misc.TourOptimizer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Advice to use a logger from t27 because I was stuck as we're not supposed to use print statements

public class TourRequest extends Request {
    private final transient Logger log = LoggerFactory.getLogger(TourRequest.class);
    private Places places;
    private Double earthRadius;
    private String formula;
    private Double response;

    public TourRequest() {
        this.places = null;
        this.earthRadius = null;
        this.formula = null;
        this.response = null;
        this.requestType = "tour";
    }

    public TourRequest(Places places, Double earthRadius, String formula, Double response, String requestType){
        this.places = places;
        this.earthRadius = earthRadius;
        this.formula = formula;
        this.response = response;
        this.requestType = requestType;
    }

    @Override 
    public void buildResponse() throws BadRequestException {
        TourOptimizer optimizer = OptimizerFactory.get(places, earthRadius, formula, response);
        places = optimizer.construct();
        places = optimizer.improve();
        log.info("buildResponse -> {}", this); // used to avoid print statements
    }
}
