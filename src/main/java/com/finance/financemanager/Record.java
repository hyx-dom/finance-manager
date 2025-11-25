package com.finance.financemanager;
import java.time.LocalDateTime;
public class Record {
    private double amount;
    private RecordType type;//收入或者支出
    private String category;
    private LocalDateTime date;
    private String note;
    public Record(double amount,RecordType type,String category,LocalDateTime date,String note)
    {
        this.amount=amount;
        this.type=type;
        this.category=category;
        this.date=date;
        this.note=note;
    }
    public double getAmount()
    {
        return amount;
    }
    public void setAmount(double amount)
    {
        this.amount=amount;
    }
    public RecordType getType()
    {
        return type;
    }
    public void setType(RecordType type)
    {
        this.type=type;
    }
    public String getCategory()
    {
        return category;
    }
    public void setCategory(String category)
    {
        this.category=category;
    }
    public LocalDateTime getDate()
    {
        return date;
    }
    public void setDate(LocalDateTime date)
    {
        this.date=date;
    }
    public String getNote()
    {
        return note;
    }
    public void setNote(String note)
    {
        this.note=note;
    }
    @Override
    public String toString()
    {
        return "Record{"+
                "amount="+amount+
                ",type="+type+
                ",category='"+category+'\''+
                ",date="+date+
                ",note='"+note+'\''+
                '}';
    }
}
