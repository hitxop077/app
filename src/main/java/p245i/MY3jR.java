package p245i;

import Q.AAnYcst;
import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import p214h.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MY3jR {
    public final Context aXYSYCVY;
    public final AAnYcst eLbhX59K;
    public final Map eszJ2B0a = new HashMap();

    public MY3jR(Context context, AAnYcst aAnYcst) {
        this.aXYSYCVY = context;
        this.eLbhX59K = aAnYcst;
    }

    public synchronized RFQ3AA8 aXYSYCVY(String str) {
        try {
            if (!this.eszJ2B0a.containsKey(str)) {
                this.eszJ2B0a.put(str, eszJ2B0a(str));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (RFQ3AA8) this.eszJ2B0a.get(str);
    }

    public RFQ3AA8 eszJ2B0a(String str) {
        return new RFQ3AA8(this.aXYSYCVY, this.eLbhX59K, str);
    }
}
