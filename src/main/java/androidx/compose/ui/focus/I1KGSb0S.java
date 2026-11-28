package androidx.compose.ui.focus;

import androidx.compose.ui.node.Db8eU7XV;
import androidx.compose.ui.node.DrXCNOo9;
import androidx.compose.ui.node.VX4rr;
import com.paytm.network.utils.RedirectTrail;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class I1KGSb0S {

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[fxz8mb.AXWzg4r.values().length];
            try {
                iArr[fxz8mb.AXWzg4r.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[fxz8mb.AXWzg4r.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[GMtmhHQ.values().length];
            try {
                iArr2[GMtmhHQ.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[GMtmhHQ.ActiveParent.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[GMtmhHQ.Captured.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[GMtmhHQ.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            aXYSYCVY = iArr2;
        }
    }

    public static final FocusTargetNode aXYSYCVY(FocusTargetNode focusTargetNode) {
        int i10 = MY3jR.aXYSYCVY[focusTargetNode.j7Fl83().ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                int iEszJ2B0a = Db8eU7XV.eszJ2B0a(RedirectTrail.MAX_SERIALIZED_LEN);
                if (!focusTargetNode.wtGiK9b().aaT6EaG()) {
                    throw new IllegalStateException("visitChildren called on an unattached node");
                }
                androidx.compose.runtime.collection.AAnYcst aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8Fxjjp3L = focusTargetNode.wtGiK9b().fxjjp3L();
                if (rfq3aa8Fxjjp3L == null) {
                    androidx.compose.ui.node.Lx1jI.eLbhX59K(aAnYcst, focusTargetNode.wtGiK9b());
                } else {
                    aAnYcst.eLbhX59K(rfq3aa8Fxjjp3L);
                }
                while (aAnYcst.eImdmIyv()) {
                    androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8DUI84 = (androidx.compose.ui.JQAVH.RFQ3AA8) aAnYcst.jdF33N(aAnYcst.bsO5Vo() - 1);
                    if ((rfq3aa8DUI84.zY0gbzI() & iEszJ2B0a) == 0) {
                        androidx.compose.ui.node.Lx1jI.eLbhX59K(aAnYcst, rfq3aa8DUI84);
                    } else {
                        while (rfq3aa8DUI84 != null) {
                            if ((rfq3aa8DUI84.lRish() & iEszJ2B0a) != 0) {
                                androidx.compose.runtime.collection.AAnYcst aAnYcst2 = null;
                                while (rfq3aa8DUI84 != null) {
                                    if (rfq3aa8DUI84 instanceof FocusTargetNode) {
                                        FocusTargetNode focusTargetNodeAXYSYCVY = aXYSYCVY((FocusTargetNode) rfq3aa8DUI84);
                                        if (focusTargetNodeAXYSYCVY != null) {
                                            return focusTargetNodeAXYSYCVY;
                                        }
                                    } else if ((rfq3aa8DUI84.lRish() & iEszJ2B0a) != 0 && (rfq3aa8DUI84 instanceof androidx.compose.ui.node.VVpVRy)) {
                                        int i11 = 0;
                                        for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = ((androidx.compose.ui.node.VVpVRy) rfq3aa8DUI84).aJzbOa5L(); rfq3aa8AJzbOa5L != null; rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L()) {
                                            if ((rfq3aa8AJzbOa5L.lRish() & iEszJ2B0a) != 0) {
                                                i11++;
                                                if (i11 == 1) {
                                                    rfq3aa8DUI84 = rfq3aa8AJzbOa5L;
                                                } else {
                                                    if (aAnYcst2 == null) {
                                                        aAnYcst2 = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                                                    }
                                                    if (rfq3aa8DUI84 != null) {
                                                        aAnYcst2.eLbhX59K(rfq3aa8DUI84);
                                                        rfq3aa8DUI84 = null;
                                                    }
                                                    aAnYcst2.eLbhX59K(rfq3aa8AJzbOa5L);
                                                }
                                            }
                                        }
                                        if (i11 == 1) {
                                        }
                                    }
                                    rfq3aa8DUI84 = androidx.compose.ui.node.Lx1jI.dUI84(aAnYcst2);
                                }
                                break;
                            }
                            rfq3aa8DUI84 = rfq3aa8DUI84.fxjjp3L();
                        }
                    }
                }
                return null;
            }
            if (i10 != 3) {
                if (i10 == 4) {
                    return null;
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        return focusTargetNode;
    }

    public static final boolean dUI84(FocusTargetNode focusTargetNode) {
        androidx.compose.ui.node.EY5bX eY5bXJwHWK;
        DrXCNOo9 drXCNOo9XaBTL6e;
        androidx.compose.ui.node.EY5bX eY5bXJwHWK2;
        DrXCNOo9 drXCNOo9XaBTL6e2 = focusTargetNode.xaBTL6e();
        return (drXCNOo9XaBTL6e2 == null || (eY5bXJwHWK = drXCNOo9XaBTL6e2.jwHWK()) == null || !eY5bXJwHWK.bsO5Vo() || (drXCNOo9XaBTL6e = focusTargetNode.xaBTL6e()) == null || (eY5bXJwHWK2 = drXCNOo9XaBTL6e.jwHWK()) == null || !eY5bXJwHWK2.oyaOvpOs()) ? false : true;
    }

    public static final FocusTargetNode eLbhX59K(FocusTargetNode focusTargetNode) {
        VX4rr vX4rrE13FQ6;
        int iEszJ2B0a = Db8eU7XV.eszJ2B0a(RedirectTrail.MAX_SERIALIZED_LEN);
        if (!focusTargetNode.wtGiK9b().aaT6EaG()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8ROicYIrx = focusTargetNode.wtGiK9b().rOicYIrx();
        androidx.compose.ui.node.EY5bX eY5bXUTIfLNK0 = androidx.compose.ui.node.Lx1jI.uTIfLNK0(focusTargetNode);
        while (eY5bXUTIfLNK0 != null) {
            if ((eY5bXUTIfLNK0.e13FQ6().qLLw0g().zY0gbzI() & iEszJ2B0a) != 0) {
                while (rfq3aa8ROicYIrx != null) {
                    if ((rfq3aa8ROicYIrx.lRish() & iEszJ2B0a) != 0) {
                        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8DUI84 = rfq3aa8ROicYIrx;
                        androidx.compose.runtime.collection.AAnYcst aAnYcst = null;
                        while (rfq3aa8DUI84 != null) {
                            if (rfq3aa8DUI84 instanceof FocusTargetNode) {
                                FocusTargetNode focusTargetNode2 = (FocusTargetNode) rfq3aa8DUI84;
                                if (focusTargetNode2.mtvoSHYx().c1pvtY()) {
                                    return focusTargetNode2;
                                }
                            } else if ((rfq3aa8DUI84.lRish() & iEszJ2B0a) != 0 && (rfq3aa8DUI84 instanceof androidx.compose.ui.node.VVpVRy)) {
                                int i10 = 0;
                                for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = ((androidx.compose.ui.node.VVpVRy) rfq3aa8DUI84).aJzbOa5L(); rfq3aa8AJzbOa5L != null; rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L()) {
                                    if ((rfq3aa8AJzbOa5L.lRish() & iEszJ2B0a) != 0) {
                                        i10++;
                                        if (i10 == 1) {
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
                                if (i10 == 1) {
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
        return null;
    }

    public static final LksRT6 eszJ2B0a(FocusTargetNode focusTargetNode, int i10, fxz8mb.AXWzg4r aXWzg4r) {
        LksRT6 lksRT6BsO5Vo;
        LksRT6 lksRT6;
        LksRT6 start;
        NUIvmoc nUIvmocMtvoSHYx = focusTargetNode.mtvoSHYx();
        N1vNRFSd.MY3jR mY3jR = N1vNRFSd.aXYSYCVY;
        if (N1vNRFSd.q1ORKN(i10, mY3jR.ivfTYNl())) {
            return nUIvmocMtvoSHYx.eszJ2B0a();
        }
        if (N1vNRFSd.q1ORKN(i10, mY3jR.osx7Pl0E())) {
            return nUIvmocMtvoSHYx.oyaOvpOs();
        }
        if (N1vNRFSd.q1ORKN(i10, mY3jR.oZ7qYn())) {
            return nUIvmocMtvoSHYx.mTWLV();
        }
        if (N1vNRFSd.q1ORKN(i10, mY3jR.eszJ2B0a())) {
            return nUIvmocMtvoSHYx.jAM6dcNA();
        }
        if (N1vNRFSd.q1ORKN(i10, mY3jR.zDWsfFRp())) {
            int i11 = MY3jR.eszJ2B0a[aXWzg4r.ordinal()];
            if (i11 == 1) {
                start = nUIvmocMtvoSHYx.getStart();
            } else {
                if (i11 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                start = nUIvmocMtvoSHYx.bsO5Vo();
            }
            lksRT6 = start != LksRT6.aXYSYCVY.aXYSYCVY() ? start : null;
            return lksRT6 == null ? nUIvmocMtvoSHYx.yxejkub() : lksRT6;
        }
        if (!N1vNRFSd.q1ORKN(i10, mY3jR.dUI84())) {
            if (N1vNRFSd.q1ORKN(i10, mY3jR.aXYSYCVY())) {
                return (LksRT6) nUIvmocMtvoSHYx.sMxPLer().invoke(N1vNRFSd.rjljd6i(i10));
            }
            if (N1vNRFSd.q1ORKN(i10, mY3jR.eLbhX59K())) {
                return (LksRT6) nUIvmocMtvoSHYx.rJCQt16().invoke(N1vNRFSd.rjljd6i(i10));
            }
            throw new IllegalStateException("invalid FocusDirection");
        }
        int i12 = MY3jR.eszJ2B0a[aXWzg4r.ordinal()];
        if (i12 == 1) {
            lksRT6BsO5Vo = nUIvmocMtvoSHYx.bsO5Vo();
        } else {
            if (i12 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            lksRT6BsO5Vo = nUIvmocMtvoSHYx.getStart();
        }
        lksRT6 = lksRT6BsO5Vo != LksRT6.aXYSYCVY.aXYSYCVY() ? lksRT6BsO5Vo : null;
        return lksRT6 == null ? nUIvmocMtvoSHYx.aXYSYCVY() : lksRT6;
    }

    public static final Boolean ivfTYNl(FocusTargetNode focusTargetNode, int i10, fxz8mb.AXWzg4r aXWzg4r, fu36n3.HicDZW hicDZW, Function1 function1) {
        int iDUI84;
        N1vNRFSd.MY3jR mY3jR = N1vNRFSd.aXYSYCVY;
        if (N1vNRFSd.q1ORKN(i10, mY3jR.ivfTYNl()) ? true : N1vNRFSd.q1ORKN(i10, mY3jR.osx7Pl0E())) {
            return Boolean.valueOf(QChIE25g.osx7Pl0E(focusTargetNode, i10, function1));
        }
        if (N1vNRFSd.q1ORKN(i10, mY3jR.zDWsfFRp()) ? true : N1vNRFSd.q1ORKN(i10, mY3jR.dUI84()) ? true : N1vNRFSd.q1ORKN(i10, mY3jR.oZ7qYn()) ? true : N1vNRFSd.q1ORKN(i10, mY3jR.eszJ2B0a())) {
            return UvR31Td.oyaOvpOs(focusTargetNode, i10, hicDZW, function1);
        }
        if (!N1vNRFSd.q1ORKN(i10, mY3jR.aXYSYCVY())) {
            if (N1vNRFSd.q1ORKN(i10, mY3jR.eLbhX59K())) {
                FocusTargetNode focusTargetNodeAXYSYCVY = aXYSYCVY(focusTargetNode);
                FocusTargetNode focusTargetNodeELbhX59K = focusTargetNodeAXYSYCVY != null ? eLbhX59K(focusTargetNodeAXYSYCVY) : null;
                return Boolean.valueOf((focusTargetNodeELbhX59K == null || Intrinsics.areEqual(focusTargetNodeELbhX59K, focusTargetNode)) ? false : ((Boolean) function1.invoke(focusTargetNodeELbhX59K)).booleanValue());
            }
            throw new IllegalStateException(("Focus search invoked with invalid FocusDirection " + ((Object) N1vNRFSd.uYRSwDm(i10))).toString());
        }
        int i11 = MY3jR.eszJ2B0a[aXWzg4r.ordinal()];
        if (i11 == 1) {
            iDUI84 = mY3jR.dUI84();
        } else {
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            iDUI84 = mY3jR.zDWsfFRp();
        }
        FocusTargetNode focusTargetNodeAXYSYCVY2 = aXYSYCVY(focusTargetNode);
        if (focusTargetNodeAXYSYCVY2 != null) {
            return UvR31Td.oyaOvpOs(focusTargetNodeAXYSYCVY2, iDUI84, hicDZW, function1);
        }
        return null;
    }

    public static final FocusTargetNode osx7Pl0E(FocusTargetNode focusTargetNode) {
        if (!focusTargetNode.wtGiK9b().aaT6EaG()) {
            return null;
        }
        int iEszJ2B0a = Db8eU7XV.eszJ2B0a(RedirectTrail.MAX_SERIALIZED_LEN);
        if (!focusTargetNode.wtGiK9b().aaT6EaG()) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        androidx.compose.runtime.collection.AAnYcst aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8Fxjjp3L = focusTargetNode.wtGiK9b().fxjjp3L();
        if (rfq3aa8Fxjjp3L == null) {
            androidx.compose.ui.node.Lx1jI.eLbhX59K(aAnYcst, focusTargetNode.wtGiK9b());
        } else {
            aAnYcst.eLbhX59K(rfq3aa8Fxjjp3L);
        }
        while (aAnYcst.eImdmIyv()) {
            androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8DUI84 = (androidx.compose.ui.JQAVH.RFQ3AA8) aAnYcst.jdF33N(aAnYcst.bsO5Vo() - 1);
            if ((rfq3aa8DUI84.zY0gbzI() & iEszJ2B0a) == 0) {
                androidx.compose.ui.node.Lx1jI.eLbhX59K(aAnYcst, rfq3aa8DUI84);
            } else {
                while (rfq3aa8DUI84 != null) {
                    if ((rfq3aa8DUI84.lRish() & iEszJ2B0a) != 0) {
                        androidx.compose.runtime.collection.AAnYcst aAnYcst2 = null;
                        while (rfq3aa8DUI84 != null) {
                            if (rfq3aa8DUI84 instanceof FocusTargetNode) {
                                FocusTargetNode focusTargetNode2 = (FocusTargetNode) rfq3aa8DUI84;
                                if (focusTargetNode2.wtGiK9b().aaT6EaG()) {
                                    int i10 = MY3jR.aXYSYCVY[focusTargetNode2.j7Fl83().ordinal()];
                                    if (i10 == 1 || i10 == 2 || i10 == 3) {
                                        return focusTargetNode2;
                                    }
                                }
                            } else if ((rfq3aa8DUI84.lRish() & iEszJ2B0a) != 0 && (rfq3aa8DUI84 instanceof androidx.compose.ui.node.VVpVRy)) {
                                int i11 = 0;
                                for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = ((androidx.compose.ui.node.VVpVRy) rfq3aa8DUI84).aJzbOa5L(); rfq3aa8AJzbOa5L != null; rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L()) {
                                    if ((rfq3aa8AJzbOa5L.lRish() & iEszJ2B0a) != 0) {
                                        i11++;
                                        if (i11 == 1) {
                                            rfq3aa8DUI84 = rfq3aa8AJzbOa5L;
                                        } else {
                                            if (aAnYcst2 == null) {
                                                aAnYcst2 = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                                            }
                                            if (rfq3aa8DUI84 != null) {
                                                aAnYcst2.eLbhX59K(rfq3aa8DUI84);
                                                rfq3aa8DUI84 = null;
                                            }
                                            aAnYcst2.eLbhX59K(rfq3aa8AJzbOa5L);
                                        }
                                    }
                                }
                                if (i11 == 1) {
                                }
                            }
                            rfq3aa8DUI84 = androidx.compose.ui.node.Lx1jI.dUI84(aAnYcst2);
                        }
                        break;
                    }
                    rfq3aa8DUI84 = rfq3aa8DUI84.fxjjp3L();
                }
            }
        }
        return null;
    }

    public static final fu36n3.HicDZW zDWsfFRp(FocusTargetNode focusTargetNode) {
        fu36n3.HicDZW hicDZWF4bPf;
        DrXCNOo9 drXCNOo9XaBTL6e = focusTargetNode.xaBTL6e();
        return (drXCNOo9XaBTL6e == null || (hicDZWF4bPf = androidx.compose.ui.layout.XR9Xco.zDWsfFRp(drXCNOo9XaBTL6e).f4bPf(drXCNOo9XaBTL6e, false)) == null) ? fu36n3.HicDZW.ivfTYNl.eszJ2B0a() : hicDZWF4bPf;
    }
}
