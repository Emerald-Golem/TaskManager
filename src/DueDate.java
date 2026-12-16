public class DueDate implements Comparable<DueDate>{
    private int month;
    private int day;
    private int year;

    public DueDate(int m, int d, int y){
        this.month =m;
        this.day = d;
        this.year = y;
    }

    public void extend(int d){
        day+=d;
        if(month==1&&day>31){
            day-=31;
            month++;
            extend(0);
        }else if((year%400==0||(year%4==0&&year%100!=0))&&month==2&&day>29){
            day-=29;
            month++;
            extend(0);
        }else if(!(year%400==0||(year%4==0&&year%100!=0))&&month==2&&day>28){
            day-=28;
            month++;
            extend(0);
        }else if(month==3&&day>31){
            day-=31;
            month++;
            extend(0);
        }else if(month==4&&day>30){
            day-=30;
            month++;
            extend(0);
        }else if(month==5&&day>31){
            day-=31;
            month++;
            extend(0);
        }else if(month==6&&day>30){
            day-=30;
            month++;
            extend(0);
        }else if(month==7&&day>31){
            day-=31;
            month++;
            extend(0);
        }else if(month==8&&day>31){
            day-=31;
            month++;
            extend(0);
        }else if(month==9&&day>30){
            day-=30;
            month++;
            extend(0);
        }else if(month==10&&day>31){
            day-=31;
            month++;
            extend(0);
        }else if(month==11&&day>30){
            day-=30;
            month++;
            extend(0);
        }else if(month==12&&day>31){
            day-=31;
            month=1;
            year++;
            extend(0);
        }
    }

    public void removeTime(int d){
        day-=d;
        if(month==1&&day<1){
            day+=31;
            month=12;
            year--;
            removeTime(0);
        }else if((year%400==0||(year%4==0&&year%100!=0))&&month==3&&day<1){
            day+=29;
            month--;
            removeTime(0);
        }else if(!(year%400==0||(year%4==0&&year%100!=0))&&month==3&&day<1){
            day+=28;
            month--;
            removeTime(0);
        }else if(month==2&&day<1){
            day+=31;
            month--;
            removeTime(0);
        }else if(month==4&&day<1){
            day+=31;
            month--;
            removeTime(0);
        }else if(month==5&&day<1){
            day+=30;
            month--;
            removeTime(0);
        }else if(month==6&&day<1){
            day+=31;
            month--;
            removeTime(0);
        }else if(month==7&&day<1){
            day+=30;
            month--;
            removeTime(0);
        }else if(month==8&&day<1){
            day+=31;
            month--;
            removeTime(0);
        }else if(month==9&&day<1){
            day+=31;
            month--;
            removeTime(0);
        }else if(month==10&&day<1){
            day+=30;
            month--;
            removeTime(0);
        }else if(month==11&&day<1){
            day+=31;
            month--;
            removeTime(0);
        }else if(month==12&&day<1){
            day+=30;
            month--;
            removeTime(0);
        }
    }

    public String toString(){
        return month + "/" + day + "/" + year;
    }

    public int compareTo(DueDate other){
        if(this.year>other.year){
            return this.year - other.year;
        }
        if(this.year<other.year){
            return other.year - this.year;
        }
        if(this.month>other.month){
            return this.month - other.month;
        }
        if(this.month<other.month){
            return other.month - this.month;
        }
        if(this.day>other.day){
            return this.day - other.day;
        }
        if(this.day<other.day){
            return other.day - this.day;
        }
        return 0;
    }
}
