package androidx.compose.ui.focus;

import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class UjGBKKw implements Comparator {
    public static final UjGBKKw njNibPNp = new UjGBKKw();

    public final androidx.compose.runtime.collection.AAnYcst aXYSYCVY(androidx.compose.ui.node.EY5bX eY5bX) {
        androidx.compose.runtime.collection.AAnYcst aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.node.EY5bX[16], 0);
        while (eY5bX != null) {
            aAnYcst.aXYSYCVY(0, eY5bX);
            eY5bX = eY5bX.rCZ0V();
        }
        return aAnYcst;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public int compare(FocusTargetNode focusTargetNode, FocusTargetNode focusTargetNode2) {
        int i10 = 0;
        if (!I1KGSb0S.dUI84(focusTargetNode) || !I1KGSb0S.dUI84(focusTargetNode2)) {
            if (I1KGSb0S.dUI84(focusTargetNode)) {
                return -1;
            }
            return I1KGSb0S.dUI84(focusTargetNode2) ? 1 : 0;
        }
        androidx.compose.ui.node.EY5bX eY5bXUTIfLNK0 = androidx.compose.ui.node.Lx1jI.uTIfLNK0(focusTargetNode);
        androidx.compose.ui.node.EY5bX eY5bXUTIfLNK1 = androidx.compose.ui.node.Lx1jI.uTIfLNK0(focusTargetNode2);
        if (Intrinsics.areEqual(eY5bXUTIfLNK0, eY5bXUTIfLNK1)) {
            return 0;
        }
        androidx.compose.runtime.collection.AAnYcst aAnYcstAXYSYCVY = aXYSYCVY(eY5bXUTIfLNK0);
        androidx.compose.runtime.collection.AAnYcst aAnYcstAXYSYCVY2 = aXYSYCVY(eY5bXUTIfLNK1);
        int iMin = Math.min(aAnYcstAXYSYCVY.bsO5Vo() - 1, aAnYcstAXYSYCVY2.bsO5Vo() - 1);
        if (iMin >= 0) {
            while (Intrinsics.areEqual(aAnYcstAXYSYCVY.oyaOvpOs()[i10], aAnYcstAXYSYCVY2.oyaOvpOs()[i10])) {
                if (i10 != iMin) {
                    i10++;
                }
            }
            return Intrinsics.compare(((androidx.compose.ui.node.EY5bX) aAnYcstAXYSYCVY.oyaOvpOs()[i10]).pGHyP(), ((androidx.compose.ui.node.EY5bX) aAnYcstAXYSYCVY2.oyaOvpOs()[i10]).pGHyP());
        }
        throw new IllegalStateException("Could not find a common ancestor between the two FocusModifiers.");
    }
}
