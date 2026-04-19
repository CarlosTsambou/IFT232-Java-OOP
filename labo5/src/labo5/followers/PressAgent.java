package labo5.followers;

import labo5.Util;

public class PressAgent implements VetoFollower {
    @Override
    public boolean checkVeto(String proposedStatus) {
        return Util.contains(proposedStatus, Util.TROLL_DICTIONNARY1);
    }
}