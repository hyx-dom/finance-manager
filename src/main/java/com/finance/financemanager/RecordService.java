package com.finance.financemanager;
import java.util.List;
import java.util.ArrayList;
public class RecordService {
    private List<Record>records;
    public RecordService()//构造函数
    {
        this.records=new ArrayList<>();
    }
    public void addRecords(Record record)
    {
        this.records.add(record);
    }
    public List<Record> getAllRecords()
    {
        return new ArrayList<>(records);
    }
    public int getRecordCount()
    {
        return records.size();
    }
}
