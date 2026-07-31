public class Bulb {

    private boolean isOn = false;


    public void setOn(){
        isOn = true;
    }

    public void setOff(){
        isOn = false;
    }

    public boolean getStatus(){
        return isOn;

    }

}

