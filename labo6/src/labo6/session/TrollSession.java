package labo6.session;

import labo6.Labo6Main;
import labo6.User;
import labo6.session.profiler.Profiler;
import labo6.session.profiler.TrollProfiler;

public class TrollSession extends Session {
	
	public TrollSession(Labo6Main l, User u) {
        super(l, u);  // Appel explicite
    }

    @Override
    protected Profiler createProfiler() {
        return new TrollProfiler(human);
    }
}