package D;

import A.JQAVH;
import android.content.Context;
import com.google.android.gms.tasks.Task;
import hd07qwtb.JmXmcSi;
import java.nio.charset.Charset;
import p669w.AliKj1I;
import p669w.QLaNltKD;
import p756z.ZKBAd;
import qszy7qz.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AAnYcst {
    public final GU39Hcg aXYSYCVY;
    public final N1vNRFSd eszJ2B0a;
    public static final JQAVH eLbhX59K = new JQAVH();
    public static final String zDWsfFRp = zDWsfFRp("hts/cahyiseot-agolai.o/1frlglgc/aclg", "tp:/rsltcrprsp.ogepscmv/ieo/eaybtho");
    public static final String ivfTYNl = zDWsfFRp("AzSBpY4F0rHiHFdinTvM", "IayrSTFL9eJ69YeSUO2");
    public static final GU39Hcg osx7Pl0E = new GU39Hcg() { // from class: D.MY3jR
        @Override // qszy7qz.GU39Hcg
        public final Object apply(Object obj) {
            return AAnYcst.eLbhX59K.sgXstV((ZKBAd) obj).getBytes(Charset.forName("UTF-8"));
        }
    };

    public AAnYcst(N1vNRFSd n1vNRFSd, GU39Hcg gU39Hcg) {
        this.eszJ2B0a = n1vNRFSd;
        this.aXYSYCVY = gU39Hcg;
    }

    public static AAnYcst aXYSYCVY(Context context, E.JQAVH jqavh, QLaNltKD qLaNltKD) {
        JmXmcSi.osx7Pl0E(context);
        qszy7qz.JQAVH jqavhDUI84 = JmXmcSi.eLbhX59K().dUI84(new mf6yt.MY3jR(zDWsfFRp, ivfTYNl));
        qszy7qz.RFQ3AA8 rfq3aa8AXYSYCVY = qszy7qz.RFQ3AA8.aXYSYCVY("json");
        GU39Hcg gU39Hcg = osx7Pl0E;
        return new AAnYcst(new N1vNRFSd(jqavhDUI84.eszJ2B0a("FIREBASE_CRASHLYTICS_REPORT", ZKBAd.class, rfq3aa8AXYSYCVY, gU39Hcg), jqavh.eszJ2B0a(), qLaNltKD), gU39Hcg);
    }

    public static String zDWsfFRp(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            throw new IllegalArgumentException("Invalid input received");
        }
        StringBuilder sb2 = new StringBuilder(str.length() + str2.length());
        for (int i10 = 0; i10 < str.length(); i10++) {
            sb2.append(str.charAt(i10));
            if (str2.length() > i10) {
                sb2.append(str2.charAt(i10));
            }
        }
        return sb2.toString();
    }

    public Task eLbhX59K(AliKj1I aliKj1I, boolean z10) {
        return this.eszJ2B0a.rjljd6i(aliKj1I, z10).eszJ2B0a();
    }
}
