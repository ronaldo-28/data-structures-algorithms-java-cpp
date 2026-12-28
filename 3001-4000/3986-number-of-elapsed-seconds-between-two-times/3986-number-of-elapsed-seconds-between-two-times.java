class Solution {
    public int secondsBetweenTimes(String startTime, String endTime) {
        return secs(endTime)-secs(startTime);
    }
    static int secs(String s){
        int hour1=s.charAt(0)-'0';
        int hour2=s.charAt(1)-'0';
        int totalHour=(hour1*10)+hour2;
        int minute1= s.charAt(3);
        int minute2= s.charAt(4);
        int totalMinute=(minute1*10)+minute2;
        int second1=s.charAt(6);
        int second2=s.charAt(7);
        int totalSecond = (10*second1)+second2;
        return (totalHour*3600)+(totalMinute*60)+totalSecond;
    }
}