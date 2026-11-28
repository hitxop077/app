package ojezz;

import androidx.compose.animation.core.HUwff;
import androidx.compose.animation.core.HicDZW;
import androidx.compose.animation.core.QChIE25g;
import androidx.compose.animation.core.UvR31Td;
import androidx.compose.animation.core.VX4rr;
import androidx.compose.ui.tooling.animation.W7Cnq5;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w implements RFQ3AA8 {
    public final Function0 aXYSYCVY;
    public yadzbrf.AAnYcst eLbhX59K = new yadzbrf.AAnYcst(0, 0);
    public final W7Cnq5 eszJ2B0a;

    public LNd998w(W7Cnq5 w7Cnq5, Function0 function0) {
        this.eszJ2B0a = w7Cnq5;
        this.aXYSYCVY = function0;
    }

    public W7Cnq5 aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final long eLbhX59K(UvR31Td.MY3jR mY3jR) {
        HicDZW hicDZWQ1ORKN = mY3jR.q1ORKN();
        Intrinsics.checkNotNull(hicDZWQ1ORKN, "null cannot be cast to non-null type androidx.compose.animation.core.InfiniteRepeatableSpec<T of androidx.compose.ui.tooling.animation.clock.InfiniteTransitionClock.getIterationDuration>");
        QChIE25g qChIE25g = (QChIE25g) hicDZWQ1ORKN;
        int i10 = qChIE25g.dUI84() == VX4rr.Reverse ? 2 : 1;
        HUwff hUwffEszJ2B0a = qChIE25g.osx7Pl0E().eszJ2B0a(mY3jR.jdF33N());
        return XbU7b.eszJ2B0a(((long) hUwffEszJ2B0a.dUI84()) + ((long) (hUwffEszJ2B0a.eLbhX59K() * i10)));
    }

    @Override // ojezz.RFQ3AA8
    public long eszJ2B0a() {
        return Math.max(zDWsfFRp(), ((Number) this.aXYSYCVY.invoke()).longValue());
    }

    public long zDWsfFRp() {
        Long l10;
        Iterator it2 = aXYSYCVY().aXYSYCVY().dUI84().iterator();
        if (it2.hasNext()) {
            Long lValueOf = Long.valueOf(eLbhX59K((UvR31Td.MY3jR) it2.next()));
            while (it2.hasNext()) {
                Long lValueOf2 = Long.valueOf(eLbhX59K((UvR31Td.MY3jR) it2.next()));
                if (lValueOf.compareTo(lValueOf2) < 0) {
                    lValueOf = lValueOf2;
                }
            }
            l10 = lValueOf;
        } else {
            l10 = null;
        }
        return XbU7b.aXYSYCVY(l10 != null ? l10.longValue() : 0L);
    }
}
