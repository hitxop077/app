package p168ff;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.one97.paytm.moneytransfer.base.helper.UhFXwfhx;
import net.one97.paytm.pluginupi.common.utils.QLaNltKD;
import p497q7.ZQB7k;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();

    public static /* synthetic */ void osx7Pl0E(AAnYcst aAnYcst, Context context, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = aAnYcst.eszJ2B0a();
        }
        aAnYcst.ivfTYNl(context, j10);
    }

    public static /* synthetic */ boolean zDWsfFRp(AAnYcst aAnYcst, Context context, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = aAnYcst.eszJ2B0a();
        }
        return aAnYcst.eLbhX59K(context, j10);
    }

    public final Long aXYSYCVY(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Long lValueOf = Long.valueOf(QLaNltKD.eszJ2B0a.aXYSYCVY(context).rtsRj("bio_auth_invite_dismiss_timestamp", -1L, true));
        if (lValueOf.longValue() >= 0) {
            return lValueOf;
        }
        return null;
    }

    public final boolean eLbhX59K(Context context, long j10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Long lAXYSYCVY = aXYSYCVY(context);
        long jRJf1uA1G = UhFXwfhx.pOWyalWZ.q1ORKN().rJf1uA1G();
        boolean z10 = false;
        if (lAXYSYCVY != null && jRJf1uA1G > 0) {
            long jLongValue = j10 - lAXYSYCVY.longValue();
            z10 = jLongValue < jRJf1uA1G;
            RangesKt.coerceAtLeast(jRJf1uA1G - jLongValue, 0L);
        }
        return z10;
    }

    public final long eszJ2B0a() {
        return ZQB7k.eszJ2B0a.ivfTYNl();
    }

    public final void ivfTYNl(Context context, long j10) {
        Intrinsics.checkNotNullParameter(context, "context");
        QLaNltKD.eszJ2B0a.aXYSYCVY(context).nyeBEo("bio_auth_invite_dismiss_timestamp", j10, true);
    }
}
