package p704x5;

import E5.IntegrityChecks;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;
import p585t5.AAnYcst;
import p646v5.LNd998w;
import p646v5.RFQ3AA8;
import p675w5.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Bv3FS extends RFQ3AA8 {
    public final LinkedHashMap dUI84;
    public boolean oZ7qYn;
    public MY3jR rjljd6i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Bv3FS(WeakReference context, IntegrityChecks integrityChecks, AAnYcst.MY3jR signalInterface, QLaNltKD coroutineScope) {
        super(context, integrityChecks, signalInterface, "EMUCHECK", coroutineScope);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(signalInterface, "signalInterface");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.dUI84 = new LinkedHashMap();
    }

    @Override // p646v5.RFQ3AA8
    public final void eLbhX59K() {
        this.oZ7qYn = false;
        this.dUI84.clear();
    }

    @Override // p646v5.RFQ3AA8
    public final Unit oZ7qYn() {
        boolean z10 = this.oZ7qYn;
        LNd998w.eszJ2B0a = z10;
        MY3jR mY3jR = this.rjljd6i;
        if (mY3jR != null) {
            mY3jR.eszJ2B0a(z10, MapsKt.toMap(this.dUI84));
        }
        return Unit.INSTANCE;
    }

    @Override // p646v5.RFQ3AA8
    public final void zDWsfFRp(Enum r10, String details) {
        A5.MY3jR area = (A5.MY3jR) r10;
        Intrinsics.checkNotNullParameter(area, "area");
        Intrinsics.checkNotNullParameter(details, "details");
        this.oZ7qYn = true;
        this.dUI84.put(area, details);
    }
}
