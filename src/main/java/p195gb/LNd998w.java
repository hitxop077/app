package p195gb;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.time.DurationKt;
import kotlinx.coroutines.AL02fFI;
import kotlinx.coroutines.CadWAic;
import kotlinx.coroutines.FtzTzIH2;
import kotlinx.coroutines.IJQvNt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class LNd998w extends N1vNRFSd implements AL02fFI {
    public final String gmzPK;
    public final Handler vo5p9AUA;
    public final LNd998w xINpNt2d;
    public final boolean zYD7SXW6;

    public LNd998w(Handler handler, String str, boolean z10) {
        super(null);
        this.vo5p9AUA = handler;
        this.gmzPK = str;
        this.zYD7SXW6 = z10;
        this.xINpNt2d = z10 ? this : new LNd998w(handler, str, true);
    }

    public static final Unit pwNLHN6(LNd998w lNd998w, Runnable runnable, Throwable th2) {
        lNd998w.vo5p9AUA.removeCallbacks(runnable);
        return Unit.INSTANCE;
    }

    public static final void r5PETn(LNd998w lNd998w, Runnable runnable) {
        lNd998w.vo5p9AUA.removeCallbacks(runnable);
    }

    public static final void rD35B(SFMiYa sFMiYa, LNd998w lNd998w) {
        sFMiYa.fk0tr(lNd998w, Unit.INSTANCE);
    }

    public final void aB0u11(CoroutineContext coroutineContext, Runnable runnable) {
        FtzTzIH2.eLbhX59K(coroutineContext, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        Q5YIo.aXYSYCVY().jAM6dcNA(coroutineContext, runnable);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof LNd998w)) {
            return false;
        }
        LNd998w lNd998w = (LNd998w) obj;
        return lNd998w.vo5p9AUA == this.vo5p9AUA && lNd998w.zYD7SXW6 == this.zYD7SXW6;
    }

    public int hashCode() {
        return System.identityHashCode(this.vo5p9AUA) ^ (this.zYD7SXW6 ? 1231 : 1237);
    }

    @Override // kotlinx.coroutines.UjGBKKw
    public void jAM6dcNA(CoroutineContext coroutineContext, Runnable runnable) {
        if (this.vo5p9AUA.post(runnable)) {
            return;
        }
        aB0u11(coroutineContext, runnable);
    }

    @Override // kotlinx.coroutines.UjGBKKw
    public boolean n84TFkA9(CoroutineContext coroutineContext) {
        return (this.zYD7SXW6 && Intrinsics.areEqual(Looper.myLooper(), this.vo5p9AUA.getLooper())) ? false : true;
    }

    @Override // kotlinx.coroutines.MNBnd
    /* JADX INFO: renamed from: nZaGFW, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public LNd998w cn2fu() {
        return this.xINpNt2d;
    }

    @Override // kotlinx.coroutines.AL02fFI
    public void osx7Pl0E(long j10, final SFMiYa sFMiYa) {
        final Runnable runnable = new Runnable() { // from class: gb.AAnYcst
            @Override // java.lang.Runnable
            public final void run() {
                LNd998w.rD35B(sFMiYa, this);
            }
        };
        if (this.vo5p9AUA.postDelayed(runnable, RangesKt.coerceAtMost(j10, DurationKt.MAX_MILLIS))) {
            sFMiYa.wtGiK9b(new Function1() { // from class: gb.RFQ3AA8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LNd998w.pwNLHN6(this.njNibPNp, runnable, (Throwable) obj);
                }
            });
        } else {
            aB0u11(sFMiYa.get$context(), runnable);
        }
    }

    @Override // kotlinx.coroutines.AL02fFI
    public IJQvNt rJCQt16(long j10, final Runnable runnable, CoroutineContext coroutineContext) {
        if (this.vo5p9AUA.postDelayed(runnable, RangesKt.coerceAtMost(j10, DurationKt.MAX_MILLIS))) {
            return new IJQvNt() { // from class: gb.MY3jR
                @Override // kotlinx.coroutines.IJQvNt
                public final void dispose() {
                    LNd998w.r5PETn(this.njNibPNp, runnable);
                }
            };
        }
        aB0u11(coroutineContext, runnable);
        return CadWAic.njNibPNp;
    }

    @Override // kotlinx.coroutines.MNBnd, kotlinx.coroutines.UjGBKKw
    public String toString() {
        String strQCP0O = qCP0O();
        if (strQCP0O != null) {
            return strQCP0O;
        }
        String string = this.gmzPK;
        if (string == null) {
            string = this.vo5p9AUA.toString();
        }
        if (!this.zYD7SXW6) {
            return string;
        }
        return string + ".immediate";
    }

    public /* synthetic */ LNd998w(Handler handler, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(handler, (i10 & 2) != 0 ? null : str);
    }

    public LNd998w(Handler handler, String str) {
        this(handler, str, false);
    }
}
