package sctyryv;

import android.util.Base64;
import java.util.List;
import wodoxfe.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd {
    public final String aXYSYCVY;
    public final String dUI84;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final int ivfTYNl;
    public final String oZ7qYn;
    public final String osx7Pl0E;
    public final List zDWsfFRp;

    public N1vNRFSd(String str, String str2, String str3, List list) {
        this(str, str2, str3, list, null, null);
    }

    public List aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public String dUI84() {
        return this.eLbhX59K;
    }

    public int eLbhX59K() {
        return this.ivfTYNl;
    }

    public final String eszJ2B0a(String str, String str2, String str3, String str4, String str5) {
        return str + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + str2 + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + str3 + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + str4 + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + str5;
    }

    public String ivfTYNl() {
        return this.eszJ2B0a;
    }

    public String oZ7qYn() {
        return this.osx7Pl0E;
    }

    public String osx7Pl0E() {
        return this.aXYSYCVY;
    }

    public String rjljd6i() {
        return this.dUI84;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("FontRequest {mProviderAuthority: " + this.eszJ2B0a + ", mProviderPackage: " + this.aXYSYCVY + ", mQuery: " + this.eLbhX59K + ", mSystemFont: " + this.osx7Pl0E + ", mVariationSettings: " + this.dUI84 + ", mCertificates:");
        for (int i10 = 0; i10 < this.zDWsfFRp.size(); i10++) {
            sb2.append(" [");
            List list = (List) this.zDWsfFRp.get(i10);
            for (int i11 = 0; i11 < list.size(); i11++) {
                sb2.append(" \"");
                sb2.append(Base64.encodeToString((byte[]) list.get(i11), 0));
                sb2.append("\"");
            }
            sb2.append(" ]");
        }
        sb2.append("}");
        sb2.append("mCertificatesArray: " + this.ivfTYNl);
        return sb2.toString();
    }

    public String zDWsfFRp() {
        return this.oZ7qYn;
    }

    public N1vNRFSd(String str, String str2, String str3, List list, String str4, String str5) {
        this.eszJ2B0a = (String) HicDZW.dUI84(str);
        this.aXYSYCVY = (String) HicDZW.dUI84(str2);
        this.eLbhX59K = (String) HicDZW.dUI84(str3);
        this.zDWsfFRp = (List) HicDZW.dUI84(list);
        this.ivfTYNl = 0;
        this.osx7Pl0E = str4;
        this.dUI84 = str5;
        this.oZ7qYn = eszJ2B0a(str, str2, str3, str4, str5);
    }
}
