package androidx.compose.ui.focus;

import androidx.compose.ui.node.Db8eU7XV;
import androidx.compose.ui.node.VX4rr;
import com.paytm.network.utils.RedirectTrail;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MY3jR {
    public static final Object eszJ2B0a(FocusTargetNode focusTargetNode, int i10, Function1 function1) {
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8DUI84;
        androidx.compose.ui.layout.GU39Hcg gU39HcgXtQACAHT;
        int iELbhX59K;
        VX4rr vX4rrE13FQ6;
        int iEszJ2B0a = Db8eU7XV.eszJ2B0a(RedirectTrail.MAX_SERIALIZED_LEN);
        if (!focusTargetNode.wtGiK9b().aaT6EaG()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8ROicYIrx = focusTargetNode.wtGiK9b().rOicYIrx();
        androidx.compose.ui.node.EY5bX eY5bXUTIfLNK0 = androidx.compose.ui.node.Lx1jI.uTIfLNK0(focusTargetNode);
        loop0: while (true) {
            if (eY5bXUTIfLNK0 == null) {
                rfq3aa8DUI84 = null;
                break;
            }
            if ((eY5bXUTIfLNK0.e13FQ6().qLLw0g().zY0gbzI() & iEszJ2B0a) != 0) {
                while (rfq3aa8ROicYIrx != null) {
                    if ((rfq3aa8ROicYIrx.lRish() & iEszJ2B0a) != 0) {
                        rfq3aa8DUI84 = rfq3aa8ROicYIrx;
                        androidx.compose.runtime.collection.AAnYcst aAnYcst = null;
                        while (rfq3aa8DUI84 != null) {
                            if (rfq3aa8DUI84 instanceof FocusTargetNode) {
                                break loop0;
                            }
                            if ((rfq3aa8DUI84.lRish() & iEszJ2B0a) != 0 && (rfq3aa8DUI84 instanceof androidx.compose.ui.node.VVpVRy)) {
                                int i11 = 0;
                                for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = ((androidx.compose.ui.node.VVpVRy) rfq3aa8DUI84).aJzbOa5L(); rfq3aa8AJzbOa5L != null; rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L()) {
                                    if ((rfq3aa8AJzbOa5L.lRish() & iEszJ2B0a) != 0) {
                                        i11++;
                                        if (i11 == 1) {
                                            rfq3aa8DUI84 = rfq3aa8AJzbOa5L;
                                        } else {
                                            if (aAnYcst == null) {
                                                aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                                            }
                                            if (rfq3aa8DUI84 != null) {
                                                aAnYcst.eLbhX59K(rfq3aa8DUI84);
                                                rfq3aa8DUI84 = null;
                                            }
                                            aAnYcst.eLbhX59K(rfq3aa8AJzbOa5L);
                                        }
                                    }
                                }
                                if (i11 == 1) {
                                }
                            }
                            rfq3aa8DUI84 = androidx.compose.ui.node.Lx1jI.dUI84(aAnYcst);
                        }
                    }
                    rfq3aa8ROicYIrx = rfq3aa8ROicYIrx.rOicYIrx();
                }
            }
            eY5bXUTIfLNK0 = eY5bXUTIfLNK0.rCZ0V();
            rfq3aa8ROicYIrx = (eY5bXUTIfLNK0 == null || (vX4rrE13FQ6 = eY5bXUTIfLNK0.e13FQ6()) == null) ? null : vX4rrE13FQ6.mTWLV();
        }
        FocusTargetNode focusTargetNode2 = (FocusTargetNode) rfq3aa8DUI84;
        if ((focusTargetNode2 != null && Intrinsics.areEqual(focusTargetNode2.xtQACAHT(), focusTargetNode.xtQACAHT())) || (gU39HcgXtQACAHT = focusTargetNode.xtQACAHT()) == null) {
            return null;
        }
        N1vNRFSd.MY3jR mY3jR = N1vNRFSd.aXYSYCVY;
        if (N1vNRFSd.q1ORKN(i10, mY3jR.oZ7qYn())) {
            iELbhX59K = androidx.compose.ui.layout.GU39Hcg.AAnYcst.eszJ2B0a.eszJ2B0a();
        } else if (N1vNRFSd.q1ORKN(i10, mY3jR.eszJ2B0a())) {
            iELbhX59K = androidx.compose.ui.layout.GU39Hcg.AAnYcst.eszJ2B0a.zDWsfFRp();
        } else if (N1vNRFSd.q1ORKN(i10, mY3jR.zDWsfFRp())) {
            iELbhX59K = androidx.compose.ui.layout.GU39Hcg.AAnYcst.eszJ2B0a.ivfTYNl();
        } else if (N1vNRFSd.q1ORKN(i10, mY3jR.dUI84())) {
            iELbhX59K = androidx.compose.ui.layout.GU39Hcg.AAnYcst.eszJ2B0a.osx7Pl0E();
        } else if (N1vNRFSd.q1ORKN(i10, mY3jR.ivfTYNl())) {
            iELbhX59K = androidx.compose.ui.layout.GU39Hcg.AAnYcst.eszJ2B0a.aXYSYCVY();
        } else {
            if (!N1vNRFSd.q1ORKN(i10, mY3jR.osx7Pl0E())) {
                throw new IllegalStateException("Unsupported direction for beyond bounds layout");
            }
            iELbhX59K = androidx.compose.ui.layout.GU39Hcg.AAnYcst.eszJ2B0a.eLbhX59K();
        }
        return gU39HcgXtQACAHT.zDWsfFRp(iELbhX59K, function1);
    }
}
