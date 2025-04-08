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

    public FindRequest(String match, List<String> type, List<String> where, Integer limit, Integer found, Places places){
        this.match = match;
        this.type = type;
        this.where = where; 
        this.limit = limit;
        this.found = found; 
        this.places = places;
    }
    @Override
    public void buildResponse() throws BadRequestException{
        throw new UnsupportedOperationException("buildResponse() not yet implemented");
    }
    
}
