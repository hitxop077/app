package Pa;

import Qa.Gyx10a;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AAnYcst {
    public static final Gyx10a eszJ2B0a = Oa.MY3jR.zDWsfFRp(new Callable() { // from class: Pa.MY3jR
        @Override // java.util.concurrent.Callable
        public final Object call() {
            return AAnYcst.MY3jR.eszJ2B0a;
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final Gyx10a eszJ2B0a = AAnYcst.eLbhX59K(Looper.getMainLooper(), true);
    }

    public static Gyx10a eLbhX59K(Looper looper, boolean z10) {
        return new RFQ3AA8(new Handler(looper), z10);
    }

    public static Gyx10a zDWsfFRp() {
        return Oa.MY3jR.ivfTYNl(eszJ2B0a);
    }
}
