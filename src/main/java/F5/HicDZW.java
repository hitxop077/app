package F5;

import E5.IntegrityChecks;
import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class HicDZW extends p646v5.RFQ3AA8 {
    public final LinkedHashMap dUI84;
    public boolean oZ7qYn;
    public p675w5.RFQ3AA8 rjljd6i;
    public final Lazy zPJpxWz;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HicDZW(final WeakReference context, IntegrityChecks integrityChecks, t5.AAnYcst.MY3jR signalInterface, QLaNltKD coroutineScope) {
        super(context, integrityChecks, signalInterface, "OTHERCHECK", coroutineScope);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(signalInterface, "signalInterface");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.dUI84 = new LinkedHashMap();
        this.zPJpxWz = LazyKt.lazy(new Function0() { // from class: F5.GU39Hcg
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HicDZW.rjljd6i(context);
            }
        });
    }

    public static final Unit qLLw0g(HicDZW hicDZW, A5.AAnYcst a10, String d10) {
        Intrinsics.checkNotNullParameter(a10, "a");
        Intrinsics.checkNotNullParameter(d10, "d");
        hicDZW.oZ7qYn = true;
        hicDZW.dUI84.put(a10, d10);
        return Unit.INSTANCE;
    }

    public static final H5.MY3jR rjljd6i(WeakReference weakReference) {
        G5.AAnYcst aAnYcst;
        Context context = (Context) weakReference.get();
        if (context == null) {
            return null;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        G5.MY3jR mY3jR = G5.AAnYcst.aXYSYCVY;
        Intrinsics.checkNotNullParameter(context, "context");
        G5.AAnYcst aAnYcst2 = G5.AAnYcst.eLbhX59K;
        if (aAnYcst2 != null) {
            return aAnYcst2;
        }
        synchronized (mY3jR) {
            aAnYcst = G5.AAnYcst.eLbhX59K;
            if (aAnYcst == null) {
                aAnYcst = new G5.AAnYcst(context);
                G5.AAnYcst.eLbhX59K = aAnYcst;
            }
        }
        return aAnYcst;
    }

    @Override // p646v5.RFQ3AA8
    public final void eLbhX59K() {
        this.oZ7qYn = false;
        this.dUI84.clear();
    }

    @Override // p646v5.RFQ3AA8
    public final Unit oZ7qYn() {
        boolean z10 = this.oZ7qYn;
        p675w5.RFQ3AA8 rfq3aa8 = this.rjljd6i;
        if (rfq3aa8 != null) {
            rfq3aa8.eszJ2B0a(z10, MapsKt.toMap(this.dUI84));
        }
        return Unit.INSTANCE;
    }

    @Override // p646v5.RFQ3AA8
    public final void zDWsfFRp(Enum r10, String details) {
        A5.AAnYcst area = (A5.AAnYcst) r10;
        Intrinsics.checkNotNullParameter(area, "area");
        Intrinsics.checkNotNullParameter(details, "details");
        this.oZ7qYn = true;
        this.dUI84.put(area, details);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00cc, code lost:
    
        if (r2.aXYSYCVY(r15, r4, r0, "", r7, r8, r9, r10, r11, r12) == r1) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object zPJpxWz(E5.SimpleFeatureConfig r14, java.lang.String r15, java.lang.String r16, A5.AAnYcst r17, F5.MY3jR r18, F5.AAnYcst r19, kotlin.coroutines.jvm.internal.ContinuationImpl r20) {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: F5.HicDZW.zPJpxWz(E5.HicDZW, java.lang.String, java.lang.String, A5.AAnYcst, F5.MY3jR, F5.AAnYcst, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
