package androidx.compose.ui.platform;

import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class LksRT6 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(1);
        }

        /* JADX WARN: Code duplicated, block: B:9:0x001a  */
        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(androidx.compose.ui.node.EY5bX eY5bX) {
            boolean z10;
            androidx.compose.ui.semantics.JQAVH jqavhMyMyVU = eY5bX.myMyVU();
            if (jqavhMyMyVU != null) {
                z10 = jqavhMyMyVU.eImdmIyv() && jqavhMyMyVU.dUI84(androidx.compose.ui.semantics.Gyx10a.eszJ2B0a.dUI84());
            }
            return Boolean.valueOf(z10);
        }
    }

    public static final boolean oZ7qYn(androidx.compose.ui.semantics.MY3jR mY3jR, Object obj) {
        if (mY3jR == obj) {
            return true;
        }
        if (!(obj instanceof androidx.compose.ui.semantics.MY3jR)) {
            return false;
        }
        androidx.compose.ui.semantics.MY3jR mY3jR2 = (androidx.compose.ui.semantics.MY3jR) obj;
        if (!Intrinsics.areEqual(mY3jR.aXYSYCVY(), mY3jR2.aXYSYCVY())) {
            return false;
        }
        if (mY3jR.eszJ2B0a() != null || mY3jR2.eszJ2B0a() == null) {
            return mY3jR.eszJ2B0a() == null || mY3jR2.eszJ2B0a() != null;
        }
        return false;
    }

    public static final boolean q1ORKN(androidx.compose.ui.semantics.SFMiYa sFMiYa) {
        return sFMiYa.mTWLV().getLayoutDirection() == fxz8mb.AXWzg4r.Rtl;
    }

    public static final androidx.compose.ui.node.EY5bX qLLw0g(androidx.compose.ui.node.EY5bX eY5bX, Function1 function1) {
        for (androidx.compose.ui.node.EY5bX eY5bXRCZ0V = eY5bX.rCZ0V(); eY5bXRCZ0V != null; eY5bXRCZ0V = eY5bXRCZ0V.rCZ0V()) {
            if (((Boolean) function1.invoke(eY5bXRCZ0V)).booleanValue()) {
                return eY5bXRCZ0V;
            }
        }
        return null;
    }

    public static final boolean rjljd6i(androidx.compose.ui.semantics.SFMiYa sFMiYa) {
        return !sFMiYa.uYRSwDm().dUI84(androidx.compose.ui.semantics.Gyx10a.eszJ2B0a.osx7Pl0E());
    }

    public static final boolean uTIfLNK0(androidx.compose.ui.semantics.SFMiYa sFMiYa) {
        return (sFMiYa.mK94T() || sFMiYa.sMxPLer().dUI84(androidx.compose.ui.semantics.Gyx10a.eszJ2B0a.uYRSwDm())) ? false : true;
    }

    public static final boolean uYRSwDm(androidx.compose.ui.semantics.SFMiYa sFMiYa, androidx.compose.ui.semantics.JQAVH jqavh) {
        Iterator it2 = jqavh.iterator();
        while (it2.hasNext()) {
            if (!sFMiYa.uYRSwDm().dUI84((androidx.compose.ui.semantics.Jg4Z0Io9) ((Map.Entry) it2.next()).getKey())) {
                return true;
            }
        }
        return false;
    }

    public static final boolean zPJpxWz(androidx.compose.ui.semantics.SFMiYa sFMiYa) {
        androidx.compose.ui.semantics.JQAVH jqavhSMxPLer = sFMiYa.sMxPLer();
        androidx.compose.ui.semantics.Gyx10a gyx10a = androidx.compose.ui.semantics.Gyx10a.eszJ2B0a;
        if (jqavhSMxPLer.dUI84(gyx10a.dUI84()) && !Intrinsics.areEqual(androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYa.sMxPLer(), gyx10a.rjljd6i()), Boolean.TRUE)) {
            return true;
        }
        androidx.compose.ui.node.EY5bX eY5bXQLLw0g = qLLw0g(sFMiYa.rJCQt16(), MY3jR.INSTANCE);
        if (eY5bXQLLw0g != null) {
            androidx.compose.ui.semantics.JQAVH jqavhMyMyVU = eY5bXQLLw0g.myMyVU();
            if (!(jqavhMyMyVU != null ? Intrinsics.areEqual(androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(jqavhMyMyVU, gyx10a.rjljd6i()), Boolean.TRUE) : false)) {
                return true;
            }
        }
        return false;
    }
}
