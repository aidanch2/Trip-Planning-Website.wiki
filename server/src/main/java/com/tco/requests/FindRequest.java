package com.tco.requests;
import com.tco.misc.BadRequestException;
import java.util.List;

public class FindRequest extends Request {
    private String match;
    private List<String> type;
    private List<String> where;
    private Integer limit;
    private Integer found;
    private Places places;
    private Double earthRadius;
    private String formula;
    private static final int DEFAULT_LIMIT = 50;
    private static final double DEFAULT_EARTH_RADIUS = 6371.0;

    public FindRequest(String match, List<String> type, List<String> where, Integer limit, Integer found, Places places){
        this.match = match;
        this.type = type;
        this.where = where; 
        this.limit = limit;
        this.found = found; 
        this.places = places;
        this.requestType = "find";
    }
    
    public FindRequest(String match, List<String> type, List<String> where, Integer limit, 
                       Integer found, Places places, Double earthRadius, String formula){
        this(match, type, where, limit, found, places);
        this.earthRadius = earthRadius;
        this.formula = formula;
    }
    
    public FindRequest() {
        this.requestType = "find";
    }

    @Override
    public void buildResponse() throws BadRequestException {
    if (places == null) {
        places = new Places();
    }
    
    if (limit == null) {
        limit = DEFAULT_LIMIT;
    }
    if(found == null){
        found = 0;
    }
    if(match == null){
        throw new BadRequestException();
    }
    try {
        Double radius = (this.earthRadius != null) ? this.earthRadius : DEFAULT_EARTH_RADIUS;
        String calcFormula = (this.formula != null) ? this.formula : "vincenty";
        
        com.tco.misc.GeographicLocations locations = new com.tco.misc.GeographicLocations(
            radius, calcFormula
        );
        
        String typeStr = null;
        String whereStr = null;
        
        if (type != null && !type.isEmpty()) {
            typeStr = type.get(0); 
        }
        
        if (where != null && !where.isEmpty()) {
            whereStr = where.get(0); 
        }
        
        found = locations.found(match, typeStr, whereStr);
        
        if (found > 0 && limit > 0) {
            places = locations.find(match, typeStr, whereStr, limit);
        }
    } catch (Exception e) {
        throw new BadRequestException();
    }
}
}