package On;

import java.util.ArrayList;
import net.one97.paytm.common.entity.trustlist.MessageInfo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class RFQ3AA8 {
    public static RFQ3AA8 zDWsfFRp;
    public boolean eszJ2B0a = false;
    public ArrayList aXYSYCVY = new ArrayList();
    public String eLbhX59K = "";

    public static RFQ3AA8 eszJ2B0a() {
        if (zDWsfFRp == null) {
            zDWsfFRp = new RFQ3AA8();
        }
        return zDWsfFRp;
    }

    public ArrayList aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public synchronized void eLbhX59K(boolean z10) {
        if (!z10) {
            try {
                this.aXYSYCVY = new ArrayList();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.eszJ2B0a = z10;
    }

    public synchronized void zDWsfFRp(String str) {
        ArrayList arrayList = new ArrayList();
        if (!this.eszJ2B0a) {
            this.aXYSYCVY = arrayList;
            return;
        }
        this.eLbhX59K = str;
        for (MessageInfo messageInfo : this.aXYSYCVY) {
            if (messageInfo.getBody().contains(str)) {
                arrayList.add(messageInfo);
            }
        }
        this.aXYSYCVY = arrayList;
    }
}
