package p577ss;

import java.security.spec.AlgorithmParameterSpec;
import p211gr.JmXmcSi;
import p334kr.LNd998w;
import p334kr.MY3jR;
import p334kr.N1vNRFSd;
import p334kr.XbU7b;
import p547rs.GU39Hcg;

/* JADX INFO: loaded from: classes5.dex */
public class Bv3FS implements AlgorithmParameterSpec, GU39Hcg {
    public String gmzPK;
    public SFMiYa njNibPNp;
    public String vo5p9AUA;
    public String zYD7SXW6;

    public Bv3FS(String str) {
        this(str, MY3jR.mTWLV.d3penA(), null);
    }

    public static Bv3FS ivfTYNl(XbU7b xbU7b) {
        if (xbU7b.ivfTYNl() != null) {
            return new Bv3FS(xbU7b.qLLw0g().d3penA(), xbU7b.zDWsfFRp().d3penA(), xbU7b.ivfTYNl().d3penA());
        }
        return xbU7b.zDWsfFRp() != null ? new Bv3FS(xbU7b.qLLw0g().d3penA(), xbU7b.zDWsfFRp().d3penA()) : new Bv3FS(xbU7b.qLLw0g().d3penA(), null);
    }

    @Override // p547rs.GU39Hcg
    public String aXYSYCVY() {
        return this.vo5p9AUA;
    }

    @Override // p547rs.GU39Hcg
    public String eLbhX59K() {
        return this.zYD7SXW6;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (obj instanceof Bv3FS) {
            Bv3FS bv3FS = (Bv3FS) obj;
            if (this.njNibPNp.equals(bv3FS.njNibPNp) && ((str = this.gmzPK) == (str2 = bv3FS.gmzPK) || (str != null && str.equals(str2)))) {
                String str3 = this.zYD7SXW6;
                String str4 = bv3FS.zYD7SXW6;
                if (str3 == str4) {
                    return true;
                }
                if (str3 != null && str3.equals(str4)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p547rs.GU39Hcg
    public SFMiYa eszJ2B0a() {
        return this.njNibPNp;
    }

    public int hashCode() {
        int iHashCode = this.njNibPNp.hashCode() ^ this.gmzPK.hashCode();
        String str = this.zYD7SXW6;
        return iHashCode ^ (str != null ? str.hashCode() : 0);
    }

    @Override // p547rs.GU39Hcg
    public String zDWsfFRp() {
        return this.gmzPK;
    }

    public Bv3FS(String str, String str2) {
        this(str, str2, null);
    }

    public Bv3FS(String str, String str2, String str3) {
        N1vNRFSd n1vNRFSdEszJ2B0a;
        try {
            n1vNRFSdEszJ2B0a = LNd998w.eszJ2B0a(new JmXmcSi(str));
        } catch (IllegalArgumentException unused) {
            JmXmcSi jmXmcSiAXYSYCVY = LNd998w.aXYSYCVY(str);
            if (jmXmcSiAXYSYCVY != null) {
                str = jmXmcSiAXYSYCVY.d3penA();
                n1vNRFSdEszJ2B0a = LNd998w.eszJ2B0a(jmXmcSiAXYSYCVY);
            } else {
                n1vNRFSdEszJ2B0a = null;
            }
        }
        if (n1vNRFSdEszJ2B0a == null) {
            throw new IllegalArgumentException("no key parameter set for passed in name/OID.");
        }
        this.njNibPNp = new SFMiYa(n1vNRFSdEszJ2B0a.ivfTYNl(), n1vNRFSdEszJ2B0a.dUI84(), n1vNRFSdEszJ2B0a.zDWsfFRp());
        this.vo5p9AUA = str;
        this.gmzPK = str2;
        this.zYD7SXW6 = str3;
    }

    public Bv3FS(SFMiYa sFMiYa) {
        this.njNibPNp = sFMiYa;
        this.gmzPK = MY3jR.mTWLV.d3penA();
        this.zYD7SXW6 = null;
    }
}
