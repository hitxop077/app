package I5;

import E5.IntegrityChecks;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class VI3TfJlk extends p646v5.RFQ3AA8 {
    public final LinkedHashMap dUI84;
    public boolean oZ7qYn;
    public p675w5.LNd998w rjljd6i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VI3TfJlk(WeakReference context, IntegrityChecks integrityChecks, t5.AAnYcst.MY3jR signalInterface, QLaNltKD coroutineScope) {
        super(context, integrityChecks, signalInterface, "ROOTBEER", coroutineScope);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(signalInterface, "signalInterface");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.dUI84 = new LinkedHashMap();
    }

    public static final Unit zPJpxWz(VI3TfJlk vI3TfJlk, A5.RFQ3AA8 a10, String d10) {
        Intrinsics.checkNotNullParameter(a10, "a");
        Intrinsics.checkNotNullParameter(d10, "d");
        vI3TfJlk.oZ7qYn = true;
        vI3TfJlk.dUI84.put(a10, d10);
        return Unit.INSTANCE;
    }

    @Override // p646v5.RFQ3AA8
    public final void eLbhX59K() {
        this.oZ7qYn = false;
        this.dUI84.clear();
    }

    @Override // p646v5.RFQ3AA8
    public final Unit oZ7qYn() {
        boolean z10 = this.oZ7qYn;
        p675w5.LNd998w lNd998w = this.rjljd6i;
        if (lNd998w != null) {
            lNd998w.eszJ2B0a(z10, MapsKt.toMap(this.dUI84));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00cc, code lost:
    
        if (r2.aXYSYCVY(r15, r4, r0, "", r7, r8, r9, r10, r11, r12) == r1) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object rjljd6i(E5.SimpleFeatureConfig r14, java.lang.String r15, java.lang.String r16, A5.RFQ3AA8 r17, kotlin.jvm.functions.Function1 r18, kotlin.jvm.functions.Function1 r19, kotlin.coroutines.jvm.internal.ContinuationImpl r20) {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: I5.VI3TfJlk.rjljd6i(E5.HicDZW, java.lang.String, java.lang.String, A5.RFQ3AA8, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // p646v5.RFQ3AA8
    public final void zDWsfFRp(Enum r10, String details) {
        A5.RFQ3AA8 area = (A5.RFQ3AA8) r10;
        Intrinsics.checkNotNullParameter(area, "area");
        Intrinsics.checkNotNullParameter(details, "details");
        this.oZ7qYn = true;
        this.dUI84.put(area, details);
    }
}
