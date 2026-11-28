package p688wj;

import Pj.N1vNRFSd;
import Pj.RFQ3AA8;
import java.util.HashMap;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class Bv3FS {
    public static N1vNRFSd aXYSYCVY;
    public static N1vNRFSd eLbhX59K;
    public static final Bv3FS eszJ2B0a = new Bv3FS();
    public static final int ivfTYNl = 8;
    public static N1vNRFSd zDWsfFRp;

    public final void aXYSYCVY() {
        N1vNRFSd n1vNRFSd = new N1vNRFSd(eszJ2B0a("SELECT_BANK_TO_LINK_BANK"));
        zDWsfFRp = n1vNRFSd;
        n1vNRFSd.startTrace();
        String str = RFQ3AA8.class.getSimpleName() + " start-addBankEvent";
        N1vNRFSd n1vNRFSd2 = eLbhX59K;
        O0DWnU.eszJ2B0a(str, String.valueOf(n1vNRFSd2 != null ? Long.valueOf(n1vNRFSd2.getCurrentTraceStartResumeTime()) : null));
    }

    public final void eLbhX59K() {
        N1vNRFSd n1vNRFSd = new N1vNRFSd(eszJ2B0a("LAP_TO_SELECT_BANK"));
        eLbhX59K = n1vNRFSd;
        n1vNRFSd.startTrace();
        String str = RFQ3AA8.class.getSimpleName() + " start-addBankEvent";
        N1vNRFSd n1vNRFSd2 = eLbhX59K;
        O0DWnU.eszJ2B0a(str, String.valueOf(n1vNRFSd2 != null ? Long.valueOf(n1vNRFSd2.getCurrentTraceStartResumeTime()) : null));
    }

    public final HashMap eszJ2B0a(String str) {
        HashMap map = new HashMap();
        map.put("actionEvent", "Navigate");
        map.put("category", "AddBankOnEAS");
        map.put("screenName", str);
        return map;
    }

    public final void ivfTYNl() {
        N1vNRFSd n1vNRFSd = eLbhX59K;
        if (n1vNRFSd != null) {
            n1vNRFSd.stopTrace();
            RFQ3AA8.eszJ2B0a.ivfTYNl(n1vNRFSd);
        }
        String str = RFQ3AA8.class.getSimpleName() + " push-addBankEvent";
        N1vNRFSd n1vNRFSd2 = eLbhX59K;
        O0DWnU.eszJ2B0a(str, String.valueOf(n1vNRFSd2 != null ? Long.valueOf(n1vNRFSd2.getTraceTime()) : null));
    }

    public final void zDWsfFRp() {
        N1vNRFSd n1vNRFSd = aXYSYCVY;
        if (n1vNRFSd != null) {
            n1vNRFSd.stopTrace();
            RFQ3AA8.eszJ2B0a.ivfTYNl(n1vNRFSd);
        }
        String str = RFQ3AA8.class.getSimpleName() + " push-addBankEvent";
        N1vNRFSd n1vNRFSd2 = aXYSYCVY;
        O0DWnU.eszJ2B0a(str, String.valueOf(n1vNRFSd2 != null ? Long.valueOf(n1vNRFSd2.getTraceTime()) : null));
    }
}
