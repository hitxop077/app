package p257ib;

import java.util.Iterator;
import kotlin.ExceptionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.QChIE25g;
import kotlinx.coroutines.UvR31Td;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class W7Cnq5 {
    public static final void eszJ2B0a(CoroutineContext coroutineContext, Throwable th2) {
        Iterator it2 = XbU7b.eszJ2B0a().iterator();
        while (it2.hasNext()) {
            try {
                ((QChIE25g) it2.next()).handleException(coroutineContext, th2);
            } catch (Lx1jI unused) {
                return;
            } catch (Throwable th3) {
                XbU7b.aXYSYCVY(UvR31Td.aXYSYCVY(th2, th3));
            }
        }
        try {
            ExceptionsKt.addSuppressed(th2, new GU39Hcg(coroutineContext));
        } catch (Throwable unused2) {
        }
        XbU7b.aXYSYCVY(th2);
    }
}
