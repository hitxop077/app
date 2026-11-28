package hd07qwtb;

import android.content.Context;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class JmXmcSi implements AXWzg4r {
    public static volatile Jg4Z0Io9 ivfTYNl;
    public final ksex6.MY3jR aXYSYCVY;
    public final dt09zy0s.N1vNRFSd eLbhX59K;
    public final ksex6.MY3jR eszJ2B0a;
    public final k6vab.NUIvmoc zDWsfFRp;

    public JmXmcSi(ksex6.MY3jR mY3jR, ksex6.MY3jR mY3jR2, dt09zy0s.N1vNRFSd n1vNRFSd, k6vab.NUIvmoc nUIvmoc, k6vab.Jg4Z0Io9 jg4Z0Io9) {
        this.eszJ2B0a = mY3jR;
        this.aXYSYCVY = mY3jR2;
        this.eLbhX59K = n1vNRFSd;
        this.zDWsfFRp = nUIvmoc;
        jg4Z0Io9.eLbhX59K();
    }

    public static JmXmcSi eLbhX59K() {
        Jg4Z0Io9 jg4Z0Io9 = ivfTYNl;
        if (jg4Z0Io9 != null) {
            return jg4Z0Io9.ivfTYNl();
        }
        throw new IllegalStateException("Not initialized!");
    }

    public static void osx7Pl0E(Context context) {
        if (ivfTYNl == null) {
            synchronized (JmXmcSi.class) {
                try {
                    if (ivfTYNl == null) {
                        ivfTYNl = N1vNRFSd.eszJ2B0a().eszJ2B0a(context).build();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public static Set zDWsfFRp(XbU7b xbU7b) {
        return xbU7b instanceof W7Cnq5 ? Collections.unmodifiableSet(((W7Cnq5) xbU7b).eszJ2B0a()) : Collections.singleton(qszy7qz.RFQ3AA8.aXYSYCVY("proto"));
    }

    public final HicDZW aXYSYCVY(U080F u080f) {
        HicDZW.MY3jR mY3jRDUI84 = HicDZW.eszJ2B0a().rjljd6i(this.eszJ2B0a.eszJ2B0a()).yxejkub(this.aXYSYCVY.eszJ2B0a()).uYRSwDm(u080f.dUI84()).oZ7qYn(new GU39Hcg(u080f.aXYSYCVY(), u080f.zDWsfFRp())).dUI84(u080f.eLbhX59K().eszJ2B0a());
        if (u080f.eLbhX59K().ivfTYNl() != null && u080f.eLbhX59K().ivfTYNl().eszJ2B0a() != null) {
            mY3jRDUI84.q1ORKN(u080f.eLbhX59K().ivfTYNl().eszJ2B0a());
        }
        u080f.eLbhX59K().aXYSYCVY();
        return mY3jRDUI84.zDWsfFRp();
    }

    public qszy7qz.JQAVH dUI84(XbU7b xbU7b) {
        return new Gyx10a(zDWsfFRp(xbU7b), VI3TfJlk.eszJ2B0a().aXYSYCVY(xbU7b.getName()).eLbhX59K(xbU7b.getExtras()).eszJ2B0a(), this);
    }

    @Override // hd07qwtb.AXWzg4r
    public void eszJ2B0a(U080F u080f, qszy7qz.Lx1jI lx1jI) {
        this.eLbhX59K.eszJ2B0a(u080f.osx7Pl0E().osx7Pl0E(u080f.eLbhX59K().zDWsfFRp()), aXYSYCVY(u080f), lx1jI);
    }

    public k6vab.NUIvmoc ivfTYNl() {
        return this.zDWsfFRp;
    }
}
