package Jf;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class VVpVRy {
    public static final VVpVRy eszJ2B0a = new VVpVRy();
    public static final AtomicReference aXYSYCVY = new AtomicReference();
    public static final int eLbhX59K = 8;

    public final void aXYSYCVY() {
        AtomicReference atomicReference = aXYSYCVY;
        AAnYcst aAnYcst = (AAnYcst) atomicReference.get();
        if (aAnYcst != null) {
            aAnYcst.aNB31q("holder_cleared");
        }
        atomicReference.set(null);
    }

    public final AAnYcst eLbhX59K() {
        AAnYcst aAnYcst = (AAnYcst) aXYSYCVY.getAndSet(null);
        if (aAnYcst != null) {
            Gyx10a.eszJ2B0a("Post-payment screen took over the same payment orchestration.");
        }
        return aAnYcst;
    }

    public final void eszJ2B0a(AAnYcst bridge) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Gyx10a.eszJ2B0a("Saving payment orchestration for the post-payment screen.");
        aXYSYCVY.set(bridge);
    }
}
