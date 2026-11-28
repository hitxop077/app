package p178fp;

import android.content.Context;
import net.one97.paytm.pluginupi.common.network.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class MY3jR implements p148ep.MY3jR {
    public static MY3jR aXYSYCVY;
    public final Context eszJ2B0a;

    public MY3jR(Context context) {
        this.eszJ2B0a = context;
    }

    public static synchronized MY3jR zDWsfFRp(Context context) {
        try {
            if (aXYSYCVY == null) {
                aXYSYCVY = new MY3jR(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return aXYSYCVY;
    }

    @Override // p148ep.MY3jR
    public void eszJ2B0a(p148ep.MY3jR.InterfaceC1351MY3jR interfaceC1351MY3jR, String str, int i10, String str2) {
    }

    @Override // p148ep.MY3jR
    public void aXYSYCVY(p148ep.MY3jR.InterfaceC1351MY3jR interfaceC1351MY3jR, String str, String str2, String str3, String str4) {
    }

    @Override // p148ep.MY3jR
    public void eLbhX59K(RFQ3AA8 rfq3aa8, String str, String str2, String str3, String str4) {
    }
}
