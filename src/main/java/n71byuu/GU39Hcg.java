package n71byuu;

import androidx.camera.core.impl.B7jyquGm;
import androidx.camera.core.impl.CkUmZ9;
import androidx.camera.core.impl.MkXy0K3;
import androidx.camera.core.impl.Ncz6mJ;
import androidx.camera.core.impl.OTtpwH;
import java.util.UUID;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class GU39Hcg implements Ncz6mJ.AAnYcst {
    public final B7jyquGm eszJ2B0a;

    public GU39Hcg() {
        this(B7jyquGm.zlPyDfl());
    }

    @Override // nuw20tz.I1KGSb0S
    public MkXy0K3 aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public GU39Hcg eLbhX59K(CkUmZ9.AAnYcst aAnYcst) {
        aXYSYCVY().f4bPf(Ncz6mJ.z3luKc, aAnYcst);
        return this;
    }

    @Override // androidx.camera.core.impl.Ncz6mJ.AAnYcst
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public HicDZW ivfTYNl() {
        return new HicDZW(OTtpwH.baBvqf(this.eszJ2B0a));
    }

    public GU39Hcg osx7Pl0E(String str) {
        aXYSYCVY().f4bPf(o6e1e5.Gyx10a.sgXstV, str);
        return this;
    }

    public GU39Hcg zDWsfFRp(Class cls) {
        aXYSYCVY().f4bPf(o6e1e5.Gyx10a.ydGaB1bU, cls);
        if (aXYSYCVY().zDWsfFRp(o6e1e5.Gyx10a.sgXstV, null) == null) {
            osx7Pl0E(cls.getCanonicalName() + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + UUID.randomUUID());
        }
        return this;
    }

    public GU39Hcg(B7jyquGm b7jyquGm) {
        this.eszJ2B0a = b7jyquGm;
        Class cls = (Class) b7jyquGm.zDWsfFRp(o6e1e5.Gyx10a.ydGaB1bU, null);
        if (cls == null || cls.equals(W7Cnq5.class)) {
            eLbhX59K(CkUmZ9.AAnYcst.STREAM_SHARING);
            zDWsfFRp(W7Cnq5.class);
            return;
        }
        throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
    }
}
