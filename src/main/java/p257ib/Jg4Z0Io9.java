package p257ib;

import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlinx.coroutines.MNBnd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class Jg4Z0Io9 {
    public static /* synthetic */ XR9Xco aXYSYCVY(Throwable th2, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            th2 = null;
        }
        if ((i10 & 2) != 0) {
            str = null;
        }
        return eszJ2B0a(th2, str);
    }

    public static final boolean eLbhX59K(MNBnd mNBnd) {
        return mNBnd.cn2fu() instanceof XR9Xco;
    }

    public static final XR9Xco eszJ2B0a(Throwable th2, String str) throws Throwable {
        if (th2 != null) {
            throw th2;
        }
        zDWsfFRp();
        throw new KotlinNothingValueException();
    }

    public static final MNBnd ivfTYNl(AXWzg4r aXWzg4r, List list) {
        try {
            return aXWzg4r.eLbhX59K(list);
        } catch (Throwable th2) {
            return eszJ2B0a(th2, aXWzg4r.aXYSYCVY());
        }
    }

    public static final Void zDWsfFRp() {
        throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
    }
}
