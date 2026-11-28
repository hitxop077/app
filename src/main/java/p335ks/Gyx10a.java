package p335ks;

import java.security.cert.CertPathParameters;
import java.security.cert.PKIXBuilderParameters;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class Gyx10a implements CertPathParameters {
    public final int gmzPK;
    public final NUIvmoc njNibPNp;
    public final Set vo5p9AUA;

    public static class AAnYcst {
        public int aXYSYCVY;
        public Set eLbhX59K;
        public final NUIvmoc eszJ2B0a;

        public AAnYcst(PKIXBuilderParameters pKIXBuilderParameters) {
            this.aXYSYCVY = 5;
            this.eLbhX59K = new HashSet();
            this.eszJ2B0a = new NUIvmoc.AAnYcst(pKIXBuilderParameters).uYRSwDm();
            this.aXYSYCVY = pKIXBuilderParameters.getMaxPathLength();
        }

        public Gyx10a zDWsfFRp() {
            return new Gyx10a(this);
        }

        public AAnYcst(NUIvmoc nUIvmoc) {
            this.aXYSYCVY = 5;
            this.eLbhX59K = new HashSet();
            this.eszJ2B0a = nUIvmoc;
        }
    }

    public Gyx10a(AAnYcst aAnYcst) {
        this.njNibPNp = aAnYcst.eszJ2B0a;
        this.vo5p9AUA = Collections.unmodifiableSet(aAnYcst.eLbhX59K);
        this.gmzPK = aAnYcst.aXYSYCVY;
    }

    public Set aXYSYCVY() {
        return this.vo5p9AUA;
    }

    public int eLbhX59K() {
        return this.gmzPK;
    }

    public NUIvmoc eszJ2B0a() {
        return this.njNibPNp;
    }

    @Override // java.security.cert.CertPathParameters
    public Object clone() {
        return this;
    }
}
