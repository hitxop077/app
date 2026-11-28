package I6;

import Q6.N1vNRFSd;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AAnYcst {
    public static J6.AAnYcst.RFQ3AA8 oZ7qYn;
    public static final AAnYcst eszJ2B0a = new AAnYcst();
    public static final List aXYSYCVY = new ArrayList();
    public static final AtomicInteger eLbhX59K = new AtomicInteger(0);
    public static final AtomicInteger zDWsfFRp = new AtomicInteger(0);
    public static final AtomicBoolean ivfTYNl = new AtomicBoolean(false);
    public static final AtomicReference osx7Pl0E = new AtomicReference(null);
    public static final AtomicReference dUI84 = new AtomicReference(null);

    public static final CharSequence ivfTYNl(Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        String message = ((Throwable) pair.component1()).getMessage();
        return message != null ? message : "";
    }

    public final boolean aXYSYCVY(Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
        return aXYSYCVY.add(TuplesKt.to(error, Long.valueOf(System.currentTimeMillis())));
    }

    public final int dUI84() {
        return eLbhX59K.incrementAndGet();
    }

    public final J6.AAnYcst.MY3jR eLbhX59K(long j10, J6.AAnYcst.RFQ3AA8 resolution) {
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        return new J6.AAnYcst.MY3jR(j10, resolution, oZ7qYn, aXYSYCVY.size(), zDWsfFRp(), osx7Pl0E(), eLbhX59K.get(), zDWsfFRp.get(), ivfTYNl.get(), (N1vNRFSd) osx7Pl0E.get(), (J6.AAnYcst.C0088AAnYcst) dUI84.get());
    }

    public final int oZ7qYn() {
        return zDWsfFRp.incrementAndGet();
    }

    public final long osx7Pl0E() {
        List list = aXYSYCVY;
        Pair pair = (Pair) CollectionsKt.lastOrNull(list);
        Long l10 = pair != null ? (Long) pair.getSecond() : null;
        Pair pair2 = (Pair) CollectionsKt.firstOrNull(list);
        Long l11 = pair2 != null ? (Long) pair2.getSecond() : null;
        if (l11 == null || l10 == null) {
            return 0L;
        }
        return l10.longValue() - l11.longValue();
    }

    public final void q1ORKN(N1vNRFSd metadata) {
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        osx7Pl0E.set(metadata);
    }

    public final void qLLw0g(boolean z10) {
        ivfTYNl.set(z10);
    }

    public final void rjljd6i() {
        aXYSYCVY.clear();
        eLbhX59K.set(0);
        zDWsfFRp.set(0);
        ivfTYNl.set(false);
        osx7Pl0E.set(null);
        dUI84.set(null);
    }

    public final void uTIfLNK0(int i10, int i11) {
        oZ7qYn = new J6.AAnYcst.RFQ3AA8(i10, i11);
    }

    public final /* synthetic */ String zDWsfFRp() {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(CollectionsKt.joinToString$default(aXYSYCVY, null, null, null, 0, null, new Function1() { // from class: I6.MY3jR
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AAnYcst.ivfTYNl((Pair) obj);
                }
            }, 31, null));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = "";
        }
        return (String) objM429constructorimpl;
    }

    public final void zPJpxWz(J6.AAnYcst.C0088AAnYcst meta) {
        Intrinsics.checkNotNullParameter(meta, "meta");
        dUI84.set(meta);
    }
}
