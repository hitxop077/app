package androidx.compose.runtime;

import android.os.Looper;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AAnYcst {
    public static final long aXYSYCVY;
    public static final Lazy eszJ2B0a = LazyKt.lazy(MY3jR.INSTANCE);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final D4KLUvX invoke() {
            return Looper.getMainLooper() != null ? AfGFIA.njNibPNp : QeEV5ji.njNibPNp;
        }
    }

    static {
        long id2;
        try {
            id2 = Looper.getMainLooper().getThread().getId();
        } catch (Exception unused) {
            id2 = -1;
        }
        aXYSYCVY = id2;
    }

    public static final AjKBk aXYSYCVY(int i10) {
        return new ParcelableSnapshotMutableIntState(i10);
    }

    public static final Wg91SLQ eLbhX59K(long j10) {
        return new ParcelableSnapshotMutableLongState(j10);
    }

    public static final BcXKTU eszJ2B0a(float f10) {
        return new ParcelableSnapshotMutableFloatState(f10);
    }

    public static final long ivfTYNl() {
        return aXYSYCVY;
    }

    public static final androidx.compose.runtime.snapshots.JmXmcSi zDWsfFRp(Object obj, KeEzd6Yp keEzd6Yp) {
        return new ParcelableSnapshotMutableState(obj, keEzd6Yp);
    }

    public static final void osx7Pl0E(String str, Throwable th2) {
    }
}
