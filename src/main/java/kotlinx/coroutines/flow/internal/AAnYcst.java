package kotlinx.coroutines.flow.internal;

import java.util.Arrays;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.CWlPQz9u;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AAnYcst {
    public int gmzPK;
    public LNd998w[] njNibPNp;
    public int vo5p9AUA;
    public AliKj1I zYD7SXW6;

    public final LNd998w oZ7qYn() {
        LNd998w lNd998wRjljd6i;
        AliKj1I aliKj1I;
        synchronized (this) {
            try {
                LNd998w[] lNd998wArrZPJpxWz = this.njNibPNp;
                if (lNd998wArrZPJpxWz == null) {
                    lNd998wArrZPJpxWz = zPJpxWz(2);
                    this.njNibPNp = lNd998wArrZPJpxWz;
                } else if (this.vo5p9AUA >= lNd998wArrZPJpxWz.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(lNd998wArrZPJpxWz, lNd998wArrZPJpxWz.length * 2);
                    Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
                    this.njNibPNp = (LNd998w[]) objArrCopyOf;
                    lNd998wArrZPJpxWz = (LNd998w[]) objArrCopyOf;
                }
                int i10 = this.gmzPK;
                do {
                    lNd998wRjljd6i = lNd998wArrZPJpxWz[i10];
                    if (lNd998wRjljd6i == null) {
                        lNd998wRjljd6i = rjljd6i();
                        lNd998wArrZPJpxWz[i10] = lNd998wRjljd6i;
                    }
                    i10++;
                    if (i10 >= lNd998wArrZPJpxWz.length) {
                        i10 = 0;
                    }
                    Intrinsics.checkNotNull(lNd998wRjljd6i, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                } while (!lNd998wRjljd6i.eszJ2B0a(this));
                this.gmzPK = i10;
                this.vo5p9AUA++;
                aliKj1I = this.zYD7SXW6;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (aliKj1I != null) {
            aliKj1I.wZvYQ(1);
        }
        return lNd998wRjljd6i;
    }

    public final int q1ORKN() {
        return this.vo5p9AUA;
    }

    public final void qLLw0g(LNd998w lNd998w) {
        AliKj1I aliKj1I;
        int i10;
        Continuation[] continuationArrAXYSYCVY;
        synchronized (this) {
            try {
                int i11 = this.vo5p9AUA - 1;
                this.vo5p9AUA = i11;
                aliKj1I = this.zYD7SXW6;
                if (i11 == 0) {
                    this.gmzPK = 0;
                }
                Intrinsics.checkNotNull(lNd998w, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                continuationArrAXYSYCVY = lNd998w.aXYSYCVY(this);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        for (Continuation continuation : continuationArrAXYSYCVY) {
            if (continuation != null) {
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m429constructorimpl(Unit.INSTANCE));
            }
        }
        if (aliKj1I != null) {
            aliKj1I.wZvYQ(-1);
        }
    }

    public abstract LNd998w rjljd6i();

    public final LNd998w[] uTIfLNK0() {
        return this.njNibPNp;
    }

    public final CWlPQz9u zDWsfFRp() {
        AliKj1I aliKj1I;
        synchronized (this) {
            aliKj1I = this.zYD7SXW6;
            if (aliKj1I == null) {
                aliKj1I = new AliKj1I(this.vo5p9AUA);
                this.zYD7SXW6 = aliKj1I;
            }
        }
        return aliKj1I;
    }

    public abstract LNd998w[] zPJpxWz(int i10);
}
