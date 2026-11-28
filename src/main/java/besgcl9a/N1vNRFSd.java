package besgcl9a;

import android.content.Context;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd {
    public final HashMap eszJ2B0a = new HashMap();

    public final synchronized void aXYSYCVY(AfGFIA afGFIA) {
        if (afGFIA == null) {
            return;
        }
        for (Map.Entry<MY3jR, List<LNd998w>> entry : afGFIA.entrySet()) {
            RNKsLmd rNKsLmdIvfTYNl = ivfTYNl(entry.getKey());
            if (rNKsLmdIvfTYNl != null) {
                Iterator<LNd998w> it2 = entry.getValue().iterator();
                while (it2.hasNext()) {
                    rNKsLmdIvfTYNl.eszJ2B0a(it2.next());
                }
            }
        }
    }

    public final synchronized RNKsLmd eLbhX59K(MY3jR accessTokenAppIdPair) {
        Intrinsics.checkNotNullParameter(accessTokenAppIdPair, "accessTokenAppIdPair");
        return (RNKsLmd) this.eszJ2B0a.get(accessTokenAppIdPair);
    }

    public final synchronized void eszJ2B0a(MY3jR accessTokenAppIdPair, LNd998w appEvent) {
        Intrinsics.checkNotNullParameter(accessTokenAppIdPair, "accessTokenAppIdPair");
        Intrinsics.checkNotNullParameter(appEvent, "appEvent");
        RNKsLmd rNKsLmdIvfTYNl = ivfTYNl(accessTokenAppIdPair);
        if (rNKsLmdIvfTYNl != null) {
            rNKsLmdIvfTYNl.eszJ2B0a(appEvent);
        }
    }

    public final synchronized RNKsLmd ivfTYNl(MY3jR mY3jR) {
        Context contextQ1ORKN;
        dwu4u.MY3jR mY3jRIvfTYNl;
        RNKsLmd rNKsLmd = (RNKsLmd) this.eszJ2B0a.get(mY3jR);
        if (rNKsLmd == null && (mY3jRIvfTYNl = dwu4u.MY3jR.osx7Pl0E.ivfTYNl((contextQ1ORKN = ui8rywy.O5Z56VT6.q1ORKN()))) != null) {
            rNKsLmd = new RNKsLmd(mY3jRIvfTYNl, U080F.aXYSYCVY.aXYSYCVY(contextQ1ORKN));
        }
        if (rNKsLmd == null) {
            return null;
        }
        this.eszJ2B0a.put(mY3jR, rNKsLmd);
        return rNKsLmd;
    }

    public final synchronized Set osx7Pl0E() {
        Set setKeySet;
        setKeySet = this.eszJ2B0a.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "stateMap.keys");
        return setKeySet;
    }

    public final synchronized int zDWsfFRp() {
        int iELbhX59K;
        Iterator it2 = this.eszJ2B0a.values().iterator();
        iELbhX59K = 0;
        while (it2.hasNext()) {
            iELbhX59K += ((RNKsLmd) it2.next()).eLbhX59K();
        }
        return iELbhX59K;
    }
}
