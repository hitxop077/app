package p004a0;

import android.content.Context;
import com.google.firebase.perf.config.RemoteConfigManager;
import com.google.firebase.perf.util.SFMiYa;
import com.google.firebase.perf.util.W7Cnq5;
import com.google.firebase.perf.util.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MY3jR {
    public static volatile MY3jR ivfTYNl;
    public static final p094d0.MY3jR zDWsfFRp = p094d0.MY3jR.ivfTYNl();
    public XbU7b aXYSYCVY;
    public H8UuVVi eLbhX59K;
    public final RemoteConfigManager eszJ2B0a;

    public MY3jR(RemoteConfigManager remoteConfigManager, XbU7b xbU7b, H8UuVVi h8UuVVi) {
        this.eszJ2B0a = remoteConfigManager == null ? RemoteConfigManager.getInstance() : remoteConfigManager;
        this.aXYSYCVY = xbU7b == null ? new XbU7b() : xbU7b;
        this.eLbhX59K = h8UuVVi == null ? H8UuVVi.ivfTYNl() : h8UuVVi;
    }

    public static synchronized MY3jR dUI84() {
        try {
            if (ivfTYNl == null) {
                ivfTYNl = new MY3jR(null, null, null);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return ivfTYNl;
    }

    public void aNB31q(Context context) {
        zDWsfFRp.rjljd6i(SFMiYa.aXYSYCVY(context));
        this.eLbhX59K.oZ7qYn(context);
    }

    public final W7Cnq5 aXYSYCVY(Jg4Z0Io9 jg4Z0Io9) {
        return this.eLbhX59K.aXYSYCVY(jg4Z0Io9.eszJ2B0a());
    }

    public final W7Cnq5 bsO5Vo(Jg4Z0Io9 jg4Z0Io9) {
        return this.eszJ2B0a.getDouble(jg4Z0Io9.eLbhX59K());
    }

    public final W7Cnq5 c1pvtY(Jg4Z0Io9 jg4Z0Io9) {
        return this.eszJ2B0a.getString(jg4Z0Io9.eLbhX59K());
    }

    public final boolean ceTXybVl(String str) {
        if (str.trim().isEmpty()) {
            return false;
        }
        for (String str2 : str.split(";")) {
            if (str2.trim().equals(Y.MY3jR.aXYSYCVY)) {
                return true;
            }
        }
        return false;
    }

    public final boolean d3penA(long j10) {
        return j10 >= 0;
    }

    public long eImdmIyv() {
        VVpVRy vVpVRyIvfTYNl = VVpVRy.ivfTYNl();
        W7Cnq5 w7Cnq5MTWLV = mTWLV(vVpVRyIvfTYNl);
        if (w7Cnq5MTWLV.zDWsfFRp() && d3penA(((Long) w7Cnq5MTWLV.eLbhX59K()).longValue())) {
            return ((Long) w7Cnq5MTWLV.eLbhX59K()).longValue();
        }
        W7Cnq5 w7Cnq5SMxPLer = sMxPLer(vVpVRyIvfTYNl);
        if (w7Cnq5SMxPLer.zDWsfFRp() && d3penA(((Long) w7Cnq5SMxPLer.eLbhX59K()).longValue())) {
            this.eLbhX59K.zPJpxWz(vVpVRyIvfTYNl.eszJ2B0a(), ((Long) w7Cnq5SMxPLer.eLbhX59K()).longValue());
            return ((Long) w7Cnq5SMxPLer.eLbhX59K()).longValue();
        }
        W7Cnq5 w7Cnq5ZDWsfFRp = zDWsfFRp(vVpVRyIvfTYNl);
        return (w7Cnq5ZDWsfFRp.zDWsfFRp() && d3penA(((Long) w7Cnq5ZDWsfFRp.eLbhX59K()).longValue())) ? ((Long) w7Cnq5ZDWsfFRp.eLbhX59K()).longValue() : vVpVRyIvfTYNl.zDWsfFRp().longValue();
    }

    public final W7Cnq5 eLbhX59K(Jg4Z0Io9 jg4Z0Io9) {
        return this.eLbhX59K.eLbhX59K(jg4Z0Io9.eszJ2B0a());
    }

    public long eTQUrp() {
        U080F u080fIvfTYNl = U080F.ivfTYNl();
        W7Cnq5 w7Cnq5MTWLV = mTWLV(u080fIvfTYNl);
        if (w7Cnq5MTWLV.zDWsfFRp() && sgXstV(((Long) w7Cnq5MTWLV.eLbhX59K()).longValue())) {
            return ((Long) w7Cnq5MTWLV.eLbhX59K()).longValue();
        }
        W7Cnq5 w7Cnq5SMxPLer = sMxPLer(u080fIvfTYNl);
        if (w7Cnq5SMxPLer.zDWsfFRp() && sgXstV(((Long) w7Cnq5SMxPLer.eLbhX59K()).longValue())) {
            this.eLbhX59K.zPJpxWz(u080fIvfTYNl.eszJ2B0a(), ((Long) w7Cnq5SMxPLer.eLbhX59K()).longValue());
            return ((Long) w7Cnq5SMxPLer.eLbhX59K()).longValue();
        }
        W7Cnq5 w7Cnq5ZDWsfFRp = zDWsfFRp(u080fIvfTYNl);
        return (w7Cnq5ZDWsfFRp.zDWsfFRp() && sgXstV(((Long) w7Cnq5ZDWsfFRp.eLbhX59K()).longValue())) ? ((Long) w7Cnq5ZDWsfFRp.eLbhX59K()).longValue() : u080fIvfTYNl.zDWsfFRp().longValue();
    }

    public final boolean egsKh(long j10) {
        return j10 >= 0;
    }

    public String eszJ2B0a() {
        String strOsx7Pl0E;
        XbU7b xbU7bIvfTYNl = XbU7b.ivfTYNl();
        if (Y.MY3jR.eszJ2B0a.booleanValue()) {
            return xbU7bIvfTYNl.zDWsfFRp();
        }
        String strELbhX59K = xbU7bIvfTYNl.eLbhX59K();
        long jLongValue = strELbhX59K != null ? ((Long) this.eszJ2B0a.getRemoteConfigValueOrDefault(strELbhX59K, -1L)).longValue() : -1L;
        String strEszJ2B0a = xbU7bIvfTYNl.eszJ2B0a();
        if (!XbU7b.dUI84(jLongValue) || (strOsx7Pl0E = XbU7b.osx7Pl0E(jLongValue)) == null) {
            W7Cnq5 w7Cnq5IvfTYNl = ivfTYNl(xbU7bIvfTYNl);
            return w7Cnq5IvfTYNl.zDWsfFRp() ? (String) w7Cnq5IvfTYNl.eLbhX59K() : xbU7bIvfTYNl.zDWsfFRp();
        }
        this.eLbhX59K.qLLw0g(strEszJ2B0a, strOsx7Pl0E);
        return strOsx7Pl0E;
    }

    public boolean f4bPf() {
        Boolean boolZPJpxWz = zPJpxWz();
        return (boolZPJpxWz == null || boolZPJpxWz.booleanValue()) && uTIfLNK0();
    }

    public void fIz14cTt(XbU7b xbU7b) {
        this.aXYSYCVY = xbU7b;
    }

    public long fk0tr() {
        AXWzg4r aXWzg4rIvfTYNl = AXWzg4r.ivfTYNl();
        W7Cnq5 w7Cnq5SMxPLer = sMxPLer(aXWzg4rIvfTYNl);
        if (w7Cnq5SMxPLer.zDWsfFRp() && egsKh(((Long) w7Cnq5SMxPLer.eLbhX59K()).longValue())) {
            this.eLbhX59K.zPJpxWz(aXWzg4rIvfTYNl.eszJ2B0a(), ((Long) w7Cnq5SMxPLer.eLbhX59K()).longValue());
            return ((Long) w7Cnq5SMxPLer.eLbhX59K()).longValue();
        }
        W7Cnq5 w7Cnq5ZDWsfFRp = zDWsfFRp(aXWzg4rIvfTYNl);
        return (w7Cnq5ZDWsfFRp.zDWsfFRp() && egsKh(((Long) w7Cnq5ZDWsfFRp.eLbhX59K()).longValue())) ? ((Long) w7Cnq5ZDWsfFRp.eLbhX59K()).longValue() : aXWzg4rIvfTYNl.zDWsfFRp().longValue();
    }

    public long gA0EO() {
        O5Z56VT6 o5z56vt6IvfTYNl = O5Z56VT6.ivfTYNl();
        W7Cnq5 w7Cnq5SMxPLer = sMxPLer(o5z56vt6IvfTYNl);
        if (w7Cnq5SMxPLer.zDWsfFRp() && egsKh(((Long) w7Cnq5SMxPLer.eLbhX59K()).longValue())) {
            this.eLbhX59K.zPJpxWz(o5z56vt6IvfTYNl.eszJ2B0a(), ((Long) w7Cnq5SMxPLer.eLbhX59K()).longValue());
            return ((Long) w7Cnq5SMxPLer.eLbhX59K()).longValue();
        }
        W7Cnq5 w7Cnq5ZDWsfFRp = zDWsfFRp(o5z56vt6IvfTYNl);
        return (w7Cnq5ZDWsfFRp.zDWsfFRp() && egsKh(((Long) w7Cnq5ZDWsfFRp.eLbhX59K()).longValue())) ? ((Long) w7Cnq5ZDWsfFRp.eLbhX59K()).longValue() : o5z56vt6IvfTYNl.zDWsfFRp().longValue();
    }

    public final W7Cnq5 ivfTYNl(Jg4Z0Io9 jg4Z0Io9) {
        return this.eLbhX59K.dUI84(jg4Z0Io9.eszJ2B0a());
    }

    public long jAM6dcNA() {
        GU39Hcg gU39HcgIvfTYNl = GU39Hcg.ivfTYNl();
        W7Cnq5 w7Cnq5SMxPLer = sMxPLer(gU39HcgIvfTYNl);
        if (w7Cnq5SMxPLer.zDWsfFRp() && egsKh(((Long) w7Cnq5SMxPLer.eLbhX59K()).longValue())) {
            this.eLbhX59K.zPJpxWz(gU39HcgIvfTYNl.eszJ2B0a(), ((Long) w7Cnq5SMxPLer.eLbhX59K()).longValue());
            return ((Long) w7Cnq5SMxPLer.eLbhX59K()).longValue();
        }
        W7Cnq5 w7Cnq5ZDWsfFRp = zDWsfFRp(gU39HcgIvfTYNl);
        return (w7Cnq5ZDWsfFRp.zDWsfFRp() && egsKh(((Long) w7Cnq5ZDWsfFRp.eLbhX59K()).longValue())) ? ((Long) w7Cnq5ZDWsfFRp.eLbhX59K()).longValue() : gU39HcgIvfTYNl.zDWsfFRp().longValue();
    }

    public double jdF33N() {
        NUIvmoc nUIvmocOsx7Pl0E = NUIvmoc.osx7Pl0E();
        W7Cnq5 w7Cnq5Yxejkub = yxejkub(nUIvmocOsx7Pl0E);
        if (w7Cnq5Yxejkub.zDWsfFRp()) {
            double dDoubleValue = ((Double) w7Cnq5Yxejkub.eLbhX59K()).doubleValue() / 100.0d;
            if (myMyVU(dDoubleValue)) {
                return dDoubleValue;
            }
        }
        W7Cnq5 w7Cnq5BsO5Vo = bsO5Vo(nUIvmocOsx7Pl0E);
        if (w7Cnq5BsO5Vo.zDWsfFRp() && myMyVU(((Double) w7Cnq5BsO5Vo.eLbhX59K()).doubleValue())) {
            this.eLbhX59K.rjljd6i(nUIvmocOsx7Pl0E.eszJ2B0a(), ((Double) w7Cnq5BsO5Vo.eLbhX59K()).doubleValue());
            return ((Double) w7Cnq5BsO5Vo.eLbhX59K()).doubleValue();
        }
        W7Cnq5 w7Cnq5ELbhX59K = eLbhX59K(nUIvmocOsx7Pl0E);
        if (w7Cnq5ELbhX59K.zDWsfFRp() && myMyVU(((Double) w7Cnq5ELbhX59K.eLbhX59K()).doubleValue())) {
            return ((Double) w7Cnq5ELbhX59K.eLbhX59K()).doubleValue();
        }
        return this.eszJ2B0a.isLastFetchFailed() ? nUIvmocOsx7Pl0E.ivfTYNl().doubleValue() : nUIvmocOsx7Pl0E.zDWsfFRp().doubleValue();
    }

    public long mK94T() {
        SFMiYa sFMiYaOsx7Pl0E = SFMiYa.osx7Pl0E();
        W7Cnq5 w7Cnq5MTWLV = mTWLV(sFMiYaOsx7Pl0E);
        if (w7Cnq5MTWLV.zDWsfFRp() && d3penA(((Long) w7Cnq5MTWLV.eLbhX59K()).longValue())) {
            return ((Long) w7Cnq5MTWLV.eLbhX59K()).longValue();
        }
        W7Cnq5 w7Cnq5SMxPLer = sMxPLer(sFMiYaOsx7Pl0E);
        if (w7Cnq5SMxPLer.zDWsfFRp() && d3penA(((Long) w7Cnq5SMxPLer.eLbhX59K()).longValue())) {
            this.eLbhX59K.zPJpxWz(sFMiYaOsx7Pl0E.eszJ2B0a(), ((Long) w7Cnq5SMxPLer.eLbhX59K()).longValue());
            return ((Long) w7Cnq5SMxPLer.eLbhX59K()).longValue();
        }
        W7Cnq5 w7Cnq5ZDWsfFRp = zDWsfFRp(sFMiYaOsx7Pl0E);
        if (w7Cnq5ZDWsfFRp.zDWsfFRp() && d3penA(((Long) w7Cnq5ZDWsfFRp.eLbhX59K()).longValue())) {
            return ((Long) w7Cnq5ZDWsfFRp.eLbhX59K()).longValue();
        }
        return this.eszJ2B0a.isLastFetchFailed() ? sFMiYaOsx7Pl0E.ivfTYNl().longValue() : sFMiYaOsx7Pl0E.zDWsfFRp().longValue();
    }

    public final W7Cnq5 mTWLV(Jg4Z0Io9 jg4Z0Io9) {
        return this.aXYSYCVY.ivfTYNl(jg4Z0Io9.aXYSYCVY());
    }

    public final boolean myMyVU(double d10) {
        return 0.0d <= d10 && d10 <= 1.0d;
    }

    public final W7Cnq5 n84TFkA9(Jg4Z0Io9 jg4Z0Io9) {
        return this.eszJ2B0a.getBoolean(jg4Z0Io9.eLbhX59K());
    }

    public long nyeBEo() {
        VI3TfJlk vI3TfJlkIvfTYNl = VI3TfJlk.ivfTYNl();
        W7Cnq5 w7Cnq5MTWLV = mTWLV(vI3TfJlkIvfTYNl);
        if (w7Cnq5MTWLV.zDWsfFRp() && d3penA(((Long) w7Cnq5MTWLV.eLbhX59K()).longValue())) {
            return ((Long) w7Cnq5MTWLV.eLbhX59K()).longValue();
        }
        W7Cnq5 w7Cnq5SMxPLer = sMxPLer(vI3TfJlkIvfTYNl);
        if (w7Cnq5SMxPLer.zDWsfFRp() && d3penA(((Long) w7Cnq5SMxPLer.eLbhX59K()).longValue())) {
            this.eLbhX59K.zPJpxWz(vI3TfJlkIvfTYNl.eszJ2B0a(), ((Long) w7Cnq5SMxPLer.eLbhX59K()).longValue());
            return ((Long) w7Cnq5SMxPLer.eLbhX59K()).longValue();
        }
        W7Cnq5 w7Cnq5ZDWsfFRp = zDWsfFRp(vI3TfJlkIvfTYNl);
        return (w7Cnq5ZDWsfFRp.zDWsfFRp() && d3penA(((Long) w7Cnq5ZDWsfFRp.eLbhX59K()).longValue())) ? ((Long) w7Cnq5ZDWsfFRp.eLbhX59K()).longValue() : vI3TfJlkIvfTYNl.zDWsfFRp().longValue();
    }

    public boolean oZ7qYn() {
        LNd998w lNd998wIvfTYNl = LNd998w.ivfTYNl();
        W7Cnq5 w7Cnq5UYRSwDm = uYRSwDm(lNd998wIvfTYNl);
        if (w7Cnq5UYRSwDm.zDWsfFRp()) {
            return ((Boolean) w7Cnq5UYRSwDm.eLbhX59K()).booleanValue();
        }
        W7Cnq5 w7Cnq5N84TFkA9 = n84TFkA9(lNd998wIvfTYNl);
        if (w7Cnq5N84TFkA9.zDWsfFRp()) {
            this.eLbhX59K.q1ORKN(lNd998wIvfTYNl.eszJ2B0a(), ((Boolean) w7Cnq5N84TFkA9.eLbhX59K()).booleanValue());
            return ((Boolean) w7Cnq5N84TFkA9.eLbhX59K()).booleanValue();
        }
        W7Cnq5 w7Cnq5AXYSYCVY = aXYSYCVY(lNd998wIvfTYNl);
        return w7Cnq5AXYSYCVY.zDWsfFRp() ? ((Boolean) w7Cnq5AXYSYCVY.eLbhX59K()).booleanValue() : lNd998wIvfTYNl.zDWsfFRp().booleanValue();
    }

    public double osx7Pl0E() {
        N1vNRFSd n1vNRFSdIvfTYNl = N1vNRFSd.ivfTYNl();
        W7Cnq5 w7Cnq5Yxejkub = yxejkub(n1vNRFSdIvfTYNl);
        if (w7Cnq5Yxejkub.zDWsfFRp()) {
            double dDoubleValue = ((Double) w7Cnq5Yxejkub.eLbhX59K()).doubleValue() / 100.0d;
            if (myMyVU(dDoubleValue)) {
                return dDoubleValue;
            }
        }
        W7Cnq5 w7Cnq5BsO5Vo = bsO5Vo(n1vNRFSdIvfTYNl);
        if (w7Cnq5BsO5Vo.zDWsfFRp() && myMyVU(((Double) w7Cnq5BsO5Vo.eLbhX59K()).doubleValue())) {
            this.eLbhX59K.rjljd6i(n1vNRFSdIvfTYNl.eszJ2B0a(), ((Double) w7Cnq5BsO5Vo.eLbhX59K()).doubleValue());
            return ((Double) w7Cnq5BsO5Vo.eLbhX59K()).doubleValue();
        }
        W7Cnq5 w7Cnq5ELbhX59K = eLbhX59K(n1vNRFSdIvfTYNl);
        return (w7Cnq5ELbhX59K.zDWsfFRp() && myMyVU(((Double) w7Cnq5ELbhX59K.eLbhX59K()).doubleValue())) ? ((Double) w7Cnq5ELbhX59K.eLbhX59K()).doubleValue() : n1vNRFSdIvfTYNl.zDWsfFRp().doubleValue();
    }

    public long oyaOvpOs() {
        JQAVH jqavhIvfTYNl = JQAVH.ivfTYNl();
        W7Cnq5 w7Cnq5SMxPLer = sMxPLer(jqavhIvfTYNl);
        if (w7Cnq5SMxPLer.zDWsfFRp() && ydGaB1bU(((Long) w7Cnq5SMxPLer.eLbhX59K()).longValue())) {
            this.eLbhX59K.zPJpxWz(jqavhIvfTYNl.eszJ2B0a(), ((Long) w7Cnq5SMxPLer.eLbhX59K()).longValue());
            return ((Long) w7Cnq5SMxPLer.eLbhX59K()).longValue();
        }
        W7Cnq5 w7Cnq5ZDWsfFRp = zDWsfFRp(jqavhIvfTYNl);
        return (w7Cnq5ZDWsfFRp.zDWsfFRp() && ydGaB1bU(((Long) w7Cnq5ZDWsfFRp.eLbhX59K()).longValue())) ? ((Long) w7Cnq5ZDWsfFRp.eLbhX59K()).longValue() : jqavhIvfTYNl.zDWsfFRp().longValue();
    }

    public final boolean q1ORKN() {
        Lx1jI lx1jIIvfTYNl = Lx1jI.ivfTYNl();
        W7Cnq5 w7Cnq5C1pvtY = c1pvtY(lx1jIIvfTYNl);
        if (w7Cnq5C1pvtY.zDWsfFRp()) {
            this.eLbhX59K.qLLw0g(lx1jIIvfTYNl.eszJ2B0a(), (String) w7Cnq5C1pvtY.eLbhX59K());
            return ceTXybVl((String) w7Cnq5C1pvtY.eLbhX59K());
        }
        W7Cnq5 w7Cnq5IvfTYNl = ivfTYNl(lx1jIIvfTYNl);
        return w7Cnq5IvfTYNl.zDWsfFRp() ? ceTXybVl((String) w7Cnq5IvfTYNl.eLbhX59K()) : ceTXybVl(lx1jIIvfTYNl.zDWsfFRp());
    }

    public final boolean qLLw0g() {
        Bv3FS bv3FSIvfTYNl = Bv3FS.ivfTYNl();
        W7Cnq5 w7Cnq5N84TFkA9 = n84TFkA9(bv3FSIvfTYNl);
        if (!w7Cnq5N84TFkA9.zDWsfFRp()) {
            W7Cnq5 w7Cnq5AXYSYCVY = aXYSYCVY(bv3FSIvfTYNl);
            return w7Cnq5AXYSYCVY.zDWsfFRp() ? ((Boolean) w7Cnq5AXYSYCVY.eLbhX59K()).booleanValue() : bv3FSIvfTYNl.zDWsfFRp().booleanValue();
        }
        if (this.eszJ2B0a.isLastFetchFailed()) {
            return false;
        }
        this.eLbhX59K.q1ORKN(bv3FSIvfTYNl.eszJ2B0a(), ((Boolean) w7Cnq5N84TFkA9.eLbhX59K()).booleanValue());
        return ((Boolean) w7Cnq5N84TFkA9.eLbhX59K()).booleanValue();
    }

    public long rJCQt16() {
        W7Cnq5 w7Cnq5IvfTYNl = W7Cnq5.ivfTYNl();
        W7Cnq5 w7Cnq5SMxPLer = sMxPLer(w7Cnq5IvfTYNl);
        if (w7Cnq5SMxPLer.zDWsfFRp() && egsKh(((Long) w7Cnq5SMxPLer.eLbhX59K()).longValue())) {
            this.eLbhX59K.zPJpxWz(w7Cnq5IvfTYNl.eszJ2B0a(), ((Long) w7Cnq5SMxPLer.eLbhX59K()).longValue());
            return ((Long) w7Cnq5SMxPLer.eLbhX59K()).longValue();
        }
        W7Cnq5 w7Cnq5ZDWsfFRp = zDWsfFRp(w7Cnq5IvfTYNl);
        return (w7Cnq5ZDWsfFRp.zDWsfFRp() && egsKh(((Long) w7Cnq5ZDWsfFRp.eLbhX59K()).longValue())) ? ((Long) w7Cnq5ZDWsfFRp.eLbhX59K()).longValue() : w7Cnq5IvfTYNl.zDWsfFRp().longValue();
    }

    public Boolean rjljd6i() {
        AAnYcst aAnYcstIvfTYNl = AAnYcst.ivfTYNl();
        W7Cnq5 w7Cnq5UYRSwDm = uYRSwDm(aAnYcstIvfTYNl);
        return w7Cnq5UYRSwDm.zDWsfFRp() ? (Boolean) w7Cnq5UYRSwDm.eLbhX59K() : aAnYcstIvfTYNl.zDWsfFRp();
    }

    public double rtsRj() {
        HicDZW hicDZWOsx7Pl0E = HicDZW.osx7Pl0E();
        W7Cnq5 w7Cnq5BsO5Vo = bsO5Vo(hicDZWOsx7Pl0E);
        if (w7Cnq5BsO5Vo.zDWsfFRp() && myMyVU(((Double) w7Cnq5BsO5Vo.eLbhX59K()).doubleValue())) {
            this.eLbhX59K.rjljd6i(hicDZWOsx7Pl0E.eszJ2B0a(), ((Double) w7Cnq5BsO5Vo.eLbhX59K()).doubleValue());
            return ((Double) w7Cnq5BsO5Vo.eLbhX59K()).doubleValue();
        }
        W7Cnq5 w7Cnq5ELbhX59K = eLbhX59K(hicDZWOsx7Pl0E);
        if (w7Cnq5ELbhX59K.zDWsfFRp() && myMyVU(((Double) w7Cnq5ELbhX59K.eLbhX59K()).doubleValue())) {
            return ((Double) w7Cnq5ELbhX59K.eLbhX59K()).doubleValue();
        }
        return this.eszJ2B0a.isLastFetchFailed() ? hicDZWOsx7Pl0E.ivfTYNl().doubleValue() : hicDZWOsx7Pl0E.zDWsfFRp().doubleValue();
    }

    public final W7Cnq5 sMxPLer(Jg4Z0Io9 jg4Z0Io9) {
        return this.eszJ2B0a.getLong(jg4Z0Io9.eLbhX59K());
    }

    public final boolean sgXstV(long j10) {
        return j10 > 0;
    }

    public boolean uTIfLNK0() {
        return qLLw0g() && !q1ORKN();
    }

    public final W7Cnq5 uYRSwDm(Jg4Z0Io9 jg4Z0Io9) {
        return this.aXYSYCVY.aXYSYCVY(jg4Z0Io9.aXYSYCVY());
    }

    public long wtGiK9b() {
        Gyx10a gyx10aOsx7Pl0E = Gyx10a.osx7Pl0E();
        W7Cnq5 w7Cnq5MTWLV = mTWLV(gyx10aOsx7Pl0E);
        if (w7Cnq5MTWLV.zDWsfFRp() && d3penA(((Long) w7Cnq5MTWLV.eLbhX59K()).longValue())) {
            return ((Long) w7Cnq5MTWLV.eLbhX59K()).longValue();
        }
        W7Cnq5 w7Cnq5SMxPLer = sMxPLer(gyx10aOsx7Pl0E);
        if (w7Cnq5SMxPLer.zDWsfFRp() && d3penA(((Long) w7Cnq5SMxPLer.eLbhX59K()).longValue())) {
            this.eLbhX59K.zPJpxWz(gyx10aOsx7Pl0E.eszJ2B0a(), ((Long) w7Cnq5SMxPLer.eLbhX59K()).longValue());
            return ((Long) w7Cnq5SMxPLer.eLbhX59K()).longValue();
        }
        W7Cnq5 w7Cnq5ZDWsfFRp = zDWsfFRp(gyx10aOsx7Pl0E);
        if (w7Cnq5ZDWsfFRp.zDWsfFRp() && d3penA(((Long) w7Cnq5ZDWsfFRp.eLbhX59K()).longValue())) {
            return ((Long) w7Cnq5ZDWsfFRp.eLbhX59K()).longValue();
        }
        return this.eszJ2B0a.isLastFetchFailed() ? gyx10aOsx7Pl0E.ivfTYNl().longValue() : gyx10aOsx7Pl0E.zDWsfFRp().longValue();
    }

    public final boolean ydGaB1bU(long j10) {
        return j10 > 0;
    }

    public final W7Cnq5 yxejkub(Jg4Z0Io9 jg4Z0Io9) {
        return this.aXYSYCVY.eLbhX59K(jg4Z0Io9.aXYSYCVY());
    }

    public double z3luKc() {
        JmXmcSi jmXmcSiOsx7Pl0E = JmXmcSi.osx7Pl0E();
        W7Cnq5 w7Cnq5BsO5Vo = bsO5Vo(jmXmcSiOsx7Pl0E);
        if (w7Cnq5BsO5Vo.zDWsfFRp() && myMyVU(((Double) w7Cnq5BsO5Vo.eLbhX59K()).doubleValue())) {
            this.eLbhX59K.rjljd6i(jmXmcSiOsx7Pl0E.eszJ2B0a(), ((Double) w7Cnq5BsO5Vo.eLbhX59K()).doubleValue());
            return ((Double) w7Cnq5BsO5Vo.eLbhX59K()).doubleValue();
        }
        W7Cnq5 w7Cnq5ELbhX59K = eLbhX59K(jmXmcSiOsx7Pl0E);
        if (w7Cnq5ELbhX59K.zDWsfFRp() && myMyVU(((Double) w7Cnq5ELbhX59K.eLbhX59K()).doubleValue())) {
            return ((Double) w7Cnq5ELbhX59K.eLbhX59K()).doubleValue();
        }
        return this.eszJ2B0a.isLastFetchFailed() ? jmXmcSiOsx7Pl0E.ivfTYNl().doubleValue() : jmXmcSiOsx7Pl0E.zDWsfFRp().doubleValue();
    }

    public final W7Cnq5 zDWsfFRp(Jg4Z0Io9 jg4Z0Io9) {
        return this.eLbhX59K.osx7Pl0E(jg4Z0Io9.eszJ2B0a());
    }

    public Boolean zPJpxWz() {
        if (rjljd6i().booleanValue()) {
            return Boolean.FALSE;
        }
        RFQ3AA8 rfq3aa8ZDWsfFRp = RFQ3AA8.zDWsfFRp();
        W7Cnq5 w7Cnq5AXYSYCVY = aXYSYCVY(rfq3aa8ZDWsfFRp);
        if (w7Cnq5AXYSYCVY.zDWsfFRp()) {
            return (Boolean) w7Cnq5AXYSYCVY.eLbhX59K();
        }
        W7Cnq5 w7Cnq5UYRSwDm = uYRSwDm(rfq3aa8ZDWsfFRp);
        if (w7Cnq5UYRSwDm.zDWsfFRp()) {
            return (Boolean) w7Cnq5UYRSwDm.eLbhX59K();
        }
        return null;
    }
}
