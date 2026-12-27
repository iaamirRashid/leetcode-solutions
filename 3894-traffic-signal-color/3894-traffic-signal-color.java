class Solution {
    public String signalTraffic(int timer) {

        if(timer == 0) {
            return "Green";
        } else if(timer == 30) {
            return "Orange";
        } else if(timer > 30 && timer <= 90) {
            return "Red";
        }
        return "Invalid";
    }
    public String trafficSignal(int timer) {
        return signalTraffic(timer);
    }
}