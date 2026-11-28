package p335ks;

import java.security.cert.CertPathParameters;
import java.security.cert.CertSelector;
import java.security.cert.PKIXParameters;
import java.security.cert.TrustAnchor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class NUIvmoc implements CertPathParameters {
    public final Set ca3iT;
    public final boolean dNE3s;
    public final Map fdmP9GD;
    public final Date gmzPK;
    public final boolean i2VlO;
    public final PKIXParameters njNibPNp;
    public final Map pz7TsV;
    public final VI3TfJlk vo5p9AUA;
    public final List vskcqLTQ;
    public final List xINpNt2d;
    public final Date zYD7SXW6;
    public final int zigsCJW;

    public static class AAnYcst {
        public final Date aXYSYCVY;
        public List dUI84;
        public final Date eLbhX59K;
        public final PKIXParameters eszJ2B0a;
        public List ivfTYNl;
        public Map oZ7qYn;
        public Map osx7Pl0E;
        public Set q1ORKN;
        public boolean qLLw0g;
        public boolean rjljd6i;
        public VI3TfJlk zDWsfFRp;
        public int zPJpxWz;

        public AAnYcst(PKIXParameters pKIXParameters) {
            this.ivfTYNl = new ArrayList();
            this.osx7Pl0E = new HashMap();
            this.dUI84 = new ArrayList();
            this.oZ7qYn = new HashMap();
            this.zPJpxWz = 0;
            this.qLLw0g = false;
            this.eszJ2B0a = (PKIXParameters) pKIXParameters.clone();
            CertSelector targetCertConstraints = pKIXParameters.getTargetCertConstraints();
            if (targetCertConstraints != null) {
                this.zDWsfFRp = new VI3TfJlk.AAnYcst(targetCertConstraints).eszJ2B0a();
            }
            Date date = pKIXParameters.getDate();
            this.aXYSYCVY = date;
            this.eLbhX59K = date == null ? new Date() : date;
            this.rjljd6i = pKIXParameters.isRevocationEnabled();
            this.q1ORKN = pKIXParameters.getTrustAnchors();
        }

        public AAnYcst mTWLV(VI3TfJlk vI3TfJlk) {
            this.zDWsfFRp = vI3TfJlk;
            return this;
        }

        public AAnYcst rJCQt16(TrustAnchor trustAnchor) {
            this.q1ORKN = Collections.singleton(trustAnchor);
            return this;
        }

        public AAnYcst uTIfLNK0(Bv3FS bv3FS) {
            this.dUI84.add(bv3FS);
            return this;
        }

        public NUIvmoc uYRSwDm() {
            return new NUIvmoc(this);
        }

        public void yxejkub(boolean z10) {
            this.rjljd6i = z10;
        }

        public AAnYcst(NUIvmoc nUIvmoc) {
            this.ivfTYNl = new ArrayList();
            this.osx7Pl0E = new HashMap();
            this.dUI84 = new ArrayList();
            this.oZ7qYn = new HashMap();
            this.zPJpxWz = 0;
            this.qLLw0g = false;
            this.eszJ2B0a = nUIvmoc.njNibPNp;
            this.aXYSYCVY = nUIvmoc.gmzPK;
            this.eLbhX59K = nUIvmoc.zYD7SXW6;
            this.zDWsfFRp = nUIvmoc.vo5p9AUA;
            this.ivfTYNl = new ArrayList(nUIvmoc.xINpNt2d);
            this.osx7Pl0E = new HashMap(nUIvmoc.fdmP9GD);
            this.dUI84 = new ArrayList(nUIvmoc.vskcqLTQ);
            this.oZ7qYn = new HashMap(nUIvmoc.pz7TsV);
            this.qLLw0g = nUIvmoc.i2VlO;
            this.zPJpxWz = nUIvmoc.zigsCJW;
            this.rjljd6i = nUIvmoc.jdF33N();
            this.q1ORKN = nUIvmoc.c1pvtY();
        }
    }

    public NUIvmoc(AAnYcst aAnYcst) {
        this.njNibPNp = aAnYcst.eszJ2B0a;
        this.gmzPK = aAnYcst.aXYSYCVY;
        this.zYD7SXW6 = aAnYcst.eLbhX59K;
        this.xINpNt2d = Collections.unmodifiableList(aAnYcst.ivfTYNl);
        this.fdmP9GD = Collections.unmodifiableMap(new HashMap(aAnYcst.osx7Pl0E));
        this.vskcqLTQ = Collections.unmodifiableList(aAnYcst.dUI84);
        this.pz7TsV = Collections.unmodifiableMap(new HashMap(aAnYcst.oZ7qYn));
        this.vo5p9AUA = aAnYcst.zDWsfFRp;
        this.dNE3s = aAnYcst.rjljd6i;
        this.i2VlO = aAnYcst.qLLw0g;
        this.zigsCJW = aAnYcst.zPJpxWz;
        this.ca3iT = Collections.unmodifiableSet(aAnYcst.q1ORKN);
    }

    public String bsO5Vo() {
        return this.njNibPNp.getSigProvider();
    }

    public Set c1pvtY() {
        return this.ca3iT;
    }

    public Date eImdmIyv() {
        if (this.gmzPK == null) {
            return null;
        }
        return new Date(this.gmzPK.getTime());
    }

    public boolean eTQUrp() {
        return this.njNibPNp.isAnyPolicyInhibited();
    }

    public boolean gA0EO() {
        return this.i2VlO;
    }

    public List jAM6dcNA() {
        return this.xINpNt2d;
    }

    public boolean jdF33N() {
        return this.dNE3s;
    }

    public int mK94T() {
        return this.zigsCJW;
    }

    public List mTWLV() {
        return this.njNibPNp.getCertPathCheckers();
    }

    public Map n84TFkA9() {
        return this.fdmP9GD;
    }

    public boolean nyeBEo() {
        return this.njNibPNp.isExplicitPolicyRequired();
    }

    public Map oyaOvpOs() {
        return this.pz7TsV;
    }

    public List rJCQt16() {
        return this.njNibPNp.getCertStores();
    }

    public Set rtsRj() {
        return this.njNibPNp.getInitialPolicies();
    }

    public VI3TfJlk sMxPLer() {
        return this.vo5p9AUA;
    }

    public List uYRSwDm() {
        return this.vskcqLTQ;
    }

    public boolean wtGiK9b() {
        return this.njNibPNp.isPolicyMappingInhibited();
    }

    @Override // java.security.cert.CertPathParameters
    public Object clone() {
        return this;
    }
}
