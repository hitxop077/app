package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class AliKj1I {
    public static final /* synthetic */ AtomicIntegerFieldUpdater aXYSYCVY = AtomicIntegerFieldUpdater.newUpdater(AliKj1I.class, "_handled$volatile");
    private volatile /* synthetic */ int _handled$volatile;
    public final Throwable eszJ2B0a;

    public AliKj1I(Throwable th2, boolean z10) {
        this.eszJ2B0a = th2;
        this._handled$volatile = z10 ? 1 : 0;
    }

    public final boolean eLbhX59K() {
        return aXYSYCVY.compareAndSet(this, 0, 1);
    }

    public final boolean eszJ2B0a() {
        return aXYSYCVY.get(this) == 1;
    }

    public String toString() {
        return FsJiNjAN.eszJ2B0a(this) + '[' + this.eszJ2B0a + ']';
    }

    public /* synthetic */ AliKj1I(Throwable th2, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(th2, (i10 & 2) != 0 ? false : z10);
    }
}
