package p154f0;

import com.google.firebase.perf.util.AAnYcst;
import java.util.Iterator;
import java.util.Map;
import p094d0.MY3jR;
import p307k0.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w extends N1vNRFSd {
    public static final MY3jR aXYSYCVY = MY3jR.ivfTYNl();
    public final VVpVRy eszJ2B0a;

    public LNd998w(VVpVRy vVpVRy) {
        this.eszJ2B0a = vVpVRy;
    }

    public final boolean dUI84(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            try {
                N1vNRFSd.zDWsfFRp((String) entry.getKey(), (String) entry.getValue());
            } catch (IllegalArgumentException e10) {
                aXYSYCVY.zPJpxWz(e10.getLocalizedMessage());
                return false;
            }
        }
        return true;
    }

    @Override // p154f0.N1vNRFSd
    public boolean eLbhX59K() {
        if (!yxejkub(this.eszJ2B0a, 0)) {
            aXYSYCVY.zPJpxWz("Invalid Trace:" + this.eszJ2B0a.pIeOLUO0());
            return false;
        }
        if (!zPJpxWz(this.eszJ2B0a) || oZ7qYn(this.eszJ2B0a)) {
            return true;
        }
        aXYSYCVY.zPJpxWz("Invalid Counters for Trace:" + this.eszJ2B0a.pIeOLUO0());
        return false;
    }

    public final boolean mTWLV(VVpVRy vVpVRy) {
        return vVpVRy != null && vVpVRy.ax4dV() > 0;
    }

    public final boolean oZ7qYn(VVpVRy vVpVRy) {
        return rjljd6i(vVpVRy, 0);
    }

    public final boolean q1ORKN(String str) {
        if (str == null) {
            return false;
        }
        String strTrim = str.trim();
        if (strTrim.isEmpty()) {
            aXYSYCVY.zPJpxWz("counterId is empty");
            return false;
        }
        if (strTrim.length() <= 100) {
            return true;
        }
        aXYSYCVY.zPJpxWz("counterId exceeded max length 100");
        return false;
    }

    public final boolean qLLw0g(VVpVRy vVpVRy) {
        return vVpVRy.pIeOLUO0().startsWith("_st_");
    }

    public final boolean rJCQt16(String str) {
        if (str == null) {
            return false;
        }
        String strTrim = str.trim();
        return !strTrim.isEmpty() && strTrim.length() <= 100;
    }

    public final boolean rjljd6i(VVpVRy vVpVRy, int i10) {
        if (vVpVRy == null) {
            return false;
        }
        if (i10 > 1) {
            aXYSYCVY.zPJpxWz("Exceed MAX_SUBTRACE_DEEP:1");
            return false;
        }
        for (Map.Entry entry : vVpVRy.rCZ0V().entrySet()) {
            if (!q1ORKN((String) entry.getKey())) {
                aXYSYCVY.zPJpxWz("invalid CounterId:" + ((String) entry.getKey()));
                return false;
            }
            if (!uTIfLNK0((Long) entry.getValue())) {
                aXYSYCVY.zPJpxWz("invalid CounterValue:" + entry.getValue());
                return false;
            }
        }
        Iterator it2 = vVpVRy.u4hrVG5i().iterator();
        while (it2.hasNext()) {
            if (!rjljd6i((VVpVRy) it2.next(), i10 + 1)) {
                return false;
            }
        }
        return true;
    }

    public final boolean uTIfLNK0(Long l10) {
        return l10 != null;
    }

    public final boolean uYRSwDm(VVpVRy vVpVRy) {
        Long l10 = (Long) vVpVRy.rCZ0V().get(AAnYcst.FRAMES_TOTAL.toString());
        return l10 != null && l10.compareTo((Long) 0L) > 0;
    }

    public final boolean yxejkub(VVpVRy vVpVRy, int i10) {
        if (vVpVRy == null) {
            aXYSYCVY.zPJpxWz("TraceMetric is null");
            return false;
        }
        if (i10 > 1) {
            aXYSYCVY.zPJpxWz("Exceed MAX_SUBTRACE_DEEP:1");
            return false;
        }
        if (!rJCQt16(vVpVRy.pIeOLUO0())) {
            aXYSYCVY.zPJpxWz("invalid TraceId:" + vVpVRy.pIeOLUO0());
            return false;
        }
        if (!mTWLV(vVpVRy)) {
            aXYSYCVY.zPJpxWz("invalid TraceDuration:" + vVpVRy.ax4dV());
            return false;
        }
        if (!vVpVRy.aB0u11()) {
            aXYSYCVY.zPJpxWz("clientStartTimeUs is null.");
            return false;
        }
        if (!qLLw0g(vVpVRy) || uYRSwDm(vVpVRy)) {
            Iterator it2 = vVpVRy.u4hrVG5i().iterator();
            while (it2.hasNext()) {
                if (!yxejkub((VVpVRy) it2.next(), i10 + 1)) {
                    return false;
                }
            }
            return dUI84(vVpVRy.pGHyP());
        }
        aXYSYCVY.zPJpxWz("non-positive totalFrames in screen trace " + vVpVRy.pIeOLUO0());
        return false;
    }

    public final boolean zPJpxWz(VVpVRy vVpVRy) {
        if (vVpVRy.iQPti() > 0) {
            return true;
        }
        Iterator it2 = vVpVRy.u4hrVG5i().iterator();
        while (it2.hasNext()) {
            if (((VVpVRy) it2.next()).iQPti() > 0) {
                return true;
            }
        }
        return false;
    }
}
