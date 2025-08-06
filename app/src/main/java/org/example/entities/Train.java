package org.example.entities;
import java.sql.Time;
import java.util.List;
import java.util.Map;

public class Train
{
    public String trainId;
    private String trainNo;
    private List<List<Integer>> seats;
    private Map<Integer, Time> stationsTimes;
    private List<String> stations;
}