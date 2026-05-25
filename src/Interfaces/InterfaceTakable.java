package Interfaces;

public interface InterfaceTakable {

    public boolean isTaken();
    public String getTakableStringItem();
    public void setTakenStatus(boolean s);
    public void printTakenOK();
    public String getBagStringItem();
    public boolean isWeapon();
    public boolean isKey();
}
