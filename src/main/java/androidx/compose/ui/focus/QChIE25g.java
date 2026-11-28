package androidx.compose.ui.focus;

import androidx.compose.ui.node.Db8eU7XV;
import androidx.compose.ui.node.VX4rr;
import com.paytm.network.utils.RedirectTrail;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class QChIE25g {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ int $direction;
        final /* synthetic */ FocusTargetNode $focusedItem;
        final /* synthetic */ Function1<FocusTargetNode, Boolean> $onFound;
        final /* synthetic */ FocusTargetNode $this_generateAndSearchChildren;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(FocusTargetNode focusTargetNode, FocusTargetNode focusTargetNode2, int i10, Function1<? super FocusTargetNode, Boolean> function1) {
            super(1);
            this.$this_generateAndSearchChildren = focusTargetNode;
            this.$focusedItem = focusTargetNode2;
            this.$direction = i10;
            this.$onFound = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(androidx.compose.ui.layout.GU39Hcg.MY3jR mY3jR) {
            boolean zRjljd6i = QChIE25g.rjljd6i(this.$this_generateAndSearchChildren, this.$focusedItem, this.$direction, this.$onFound);
            Boolean boolValueOf = Boolean.valueOf(zRjljd6i);
            if (zRjljd6i || !mY3jR.eszJ2B0a()) {
                return boolValueOf;
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[GMtmhHQ.values().length];
            try {
                iArr[GMtmhHQ.ActiveParent.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GMtmhHQ.Active.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GMtmhHQ.Captured.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[GMtmhHQ.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            eszJ2B0a = iArr;
        }
    }

    public static final boolean aXYSYCVY(FocusTargetNode focusTargetNode, Function1 function1) {
        GMtmhHQ gMtmhHQJ7Fl83 = focusTargetNode.j7Fl83();
        int[] iArr = MY3jR.eszJ2B0a;
        int i10 = iArr[gMtmhHQJ7Fl83.ordinal()];
        if (i10 != 1) {
            if (i10 == 2 || i10 == 3) {
                return dUI84(focusTargetNode, function1);
            }
            if (i10 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            if (!dUI84(focusTargetNode, function1)) {
                if (!(focusTargetNode.mtvoSHYx().c1pvtY() ? ((Boolean) function1.invoke(focusTargetNode)).booleanValue() : false)) {
                    return false;
                }
            }
            return true;
        }
        FocusTargetNode focusTargetNodeOsx7Pl0E = I1KGSb0S.osx7Pl0E(focusTargetNode);
        if (focusTargetNodeOsx7Pl0E == null) {
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        int i11 = iArr[focusTargetNodeOsx7Pl0E.j7Fl83().ordinal()];
        if (i11 == 1) {
            return aXYSYCVY(focusTargetNodeOsx7Pl0E, function1) || zDWsfFRp(focusTargetNode, focusTargetNodeOsx7Pl0E, N1vNRFSd.aXYSYCVY.osx7Pl0E(), function1) || (focusTargetNodeOsx7Pl0E.mtvoSHYx().c1pvtY() && ((Boolean) function1.invoke(focusTargetNodeOsx7Pl0E)).booleanValue());
        }
        if (i11 == 2 || i11 == 3) {
            return zDWsfFRp(focusTargetNode, focusTargetNodeOsx7Pl0E, N1vNRFSd.aXYSYCVY.osx7Pl0E(), function1);
        }
        if (i11 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        throw new IllegalStateException("ActiveParent must have a focusedChild");
    }

    public static final boolean dUI84(FocusTargetNode focusTargetNode, Function1 function1) {
        androidx.compose.runtime.collection.AAnYcst aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new FocusTargetNode[16], 0);
        int iEszJ2B0a = Db8eU7XV.eszJ2B0a(RedirectTrail.MAX_SERIALIZED_LEN);
        if (!focusTargetNode.wtGiK9b().aaT6EaG()) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        androidx.compose.runtime.collection.AAnYcst aAnYcst2 = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8Fxjjp3L = focusTargetNode.wtGiK9b().fxjjp3L();
        if (rfq3aa8Fxjjp3L == null) {
            androidx.compose.ui.node.Lx1jI.eLbhX59K(aAnYcst2, focusTargetNode.wtGiK9b());
        } else {
            aAnYcst2.eLbhX59K(rfq3aa8Fxjjp3L);
        }
        while (aAnYcst2.eImdmIyv()) {
            androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8DUI84 = (androidx.compose.ui.JQAVH.RFQ3AA8) aAnYcst2.jdF33N(aAnYcst2.bsO5Vo() - 1);
            if ((rfq3aa8DUI84.zY0gbzI() & iEszJ2B0a) == 0) {
                androidx.compose.ui.node.Lx1jI.eLbhX59K(aAnYcst2, rfq3aa8DUI84);
            } else {
                while (rfq3aa8DUI84 != null) {
                    if ((rfq3aa8DUI84.lRish() & iEszJ2B0a) != 0) {
                        androidx.compose.runtime.collection.AAnYcst aAnYcst3 = null;
                        while (rfq3aa8DUI84 != null) {
                            if (rfq3aa8DUI84 instanceof FocusTargetNode) {
                                aAnYcst.eLbhX59K((FocusTargetNode) rfq3aa8DUI84);
                            } else if ((rfq3aa8DUI84.lRish() & iEszJ2B0a) != 0 && (rfq3aa8DUI84 instanceof androidx.compose.ui.node.VVpVRy)) {
                                int i10 = 0;
                                for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = ((androidx.compose.ui.node.VVpVRy) rfq3aa8DUI84).aJzbOa5L(); rfq3aa8AJzbOa5L != null; rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L()) {
                                    if ((rfq3aa8AJzbOa5L.lRish() & iEszJ2B0a) != 0) {
                                        i10++;
                                        if (i10 == 1) {
                                            rfq3aa8DUI84 = rfq3aa8AJzbOa5L;
                                        } else {
                                            if (aAnYcst3 == null) {
                                                aAnYcst3 = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                                            }
                                            if (rfq3aa8DUI84 != null) {
                                                aAnYcst3.eLbhX59K(rfq3aa8DUI84);
                                                rfq3aa8DUI84 = null;
                                            }
                                            aAnYcst3.eLbhX59K(rfq3aa8AJzbOa5L);
                                        }
                                    }
                                }
                                if (i10 == 1) {
                                }
                            }
                            rfq3aa8DUI84 = androidx.compose.ui.node.Lx1jI.dUI84(aAnYcst3);
                        }
                        break;
                    }
                    rfq3aa8DUI84 = rfq3aa8DUI84.fxjjp3L();
                }
            }
        }
        aAnYcst.ceTXybVl(UjGBKKw.njNibPNp);
        int iBsO5Vo = aAnYcst.bsO5Vo();
        if (iBsO5Vo > 0) {
            int i11 = iBsO5Vo - 1;
            Object[] objArrOyaOvpOs = aAnYcst.oyaOvpOs();
            do {
                FocusTargetNode focusTargetNode2 = (FocusTargetNode) objArrOyaOvpOs[i11];
                if (I1KGSb0S.dUI84(focusTargetNode2) && aXYSYCVY(focusTargetNode2, function1)) {
                    return true;
                }
                i11--;
            } while (i11 >= 0);
        }
        return false;
    }

    public static final boolean eLbhX59K(FocusTargetNode focusTargetNode, Function1 function1) {
        int i10 = MY3jR.eszJ2B0a[focusTargetNode.j7Fl83().ordinal()];
        if (i10 == 1) {
            FocusTargetNode focusTargetNodeOsx7Pl0E = I1KGSb0S.osx7Pl0E(focusTargetNode);
            if (focusTargetNodeOsx7Pl0E != null) {
                return eLbhX59K(focusTargetNodeOsx7Pl0E, function1) || zDWsfFRp(focusTargetNode, focusTargetNodeOsx7Pl0E, N1vNRFSd.aXYSYCVY.ivfTYNl(), function1);
            }
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        if (i10 == 2 || i10 == 3) {
            return oZ7qYn(focusTargetNode, function1);
        }
        if (i10 == 4) {
            return focusTargetNode.mtvoSHYx().c1pvtY() ? ((Boolean) function1.invoke(focusTargetNode)).booleanValue() : oZ7qYn(focusTargetNode, function1);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final boolean ivfTYNl(FocusTargetNode focusTargetNode) {
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8;
        VX4rr vX4rrE13FQ6;
        int iEszJ2B0a = Db8eU7XV.eszJ2B0a(RedirectTrail.MAX_SERIALIZED_LEN);
        if (!focusTargetNode.wtGiK9b().aaT6EaG()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8ROicYIrx = focusTargetNode.wtGiK9b().rOicYIrx();
        androidx.compose.ui.node.EY5bX eY5bXUTIfLNK0 = androidx.compose.ui.node.Lx1jI.uTIfLNK0(focusTargetNode);
        loop0: while (true) {
            rfq3aa8 = null;
            if (eY5bXUTIfLNK0 == null) {
                break;
            }
            if ((eY5bXUTIfLNK0.e13FQ6().qLLw0g().zY0gbzI() & iEszJ2B0a) != 0) {
                while (rfq3aa8ROicYIrx != null) {
                    if ((rfq3aa8ROicYIrx.lRish() & iEszJ2B0a) != 0) {
                        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8DUI84 = rfq3aa8ROicYIrx;
                        androidx.compose.runtime.collection.AAnYcst aAnYcst = null;
                        while (rfq3aa8DUI84 != null) {
                            if (rfq3aa8DUI84 instanceof FocusTargetNode) {
                                rfq3aa8 = rfq3aa8DUI84;
                                break loop0;
                            }
                            if ((rfq3aa8DUI84.lRish() & iEszJ2B0a) != 0 && (rfq3aa8DUI84 instanceof androidx.compose.ui.node.VVpVRy)) {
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
        return rfq3aa8 == null;
    }

    public static final boolean oZ7qYn(FocusTargetNode focusTargetNode, Function1 function1) {
        androidx.compose.runtime.collection.AAnYcst aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new FocusTargetNode[16], 0);
        int iEszJ2B0a = Db8eU7XV.eszJ2B0a(RedirectTrail.MAX_SERIALIZED_LEN);
        if (!focusTargetNode.wtGiK9b().aaT6EaG()) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        androidx.compose.runtime.collection.AAnYcst aAnYcst2 = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8Fxjjp3L = focusTargetNode.wtGiK9b().fxjjp3L();
        if (rfq3aa8Fxjjp3L == null) {
            androidx.compose.ui.node.Lx1jI.eLbhX59K(aAnYcst2, focusTargetNode.wtGiK9b());
        } else {
            aAnYcst2.eLbhX59K(rfq3aa8Fxjjp3L);
        }
        while (aAnYcst2.eImdmIyv()) {
            androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8DUI84 = (androidx.compose.ui.JQAVH.RFQ3AA8) aAnYcst2.jdF33N(aAnYcst2.bsO5Vo() - 1);
            if ((rfq3aa8DUI84.zY0gbzI() & iEszJ2B0a) == 0) {
                androidx.compose.ui.node.Lx1jI.eLbhX59K(aAnYcst2, rfq3aa8DUI84);
            } else {
                while (rfq3aa8DUI84 != null) {
                    if ((rfq3aa8DUI84.lRish() & iEszJ2B0a) != 0) {
                        androidx.compose.runtime.collection.AAnYcst aAnYcst3 = null;
                        while (rfq3aa8DUI84 != null) {
                            if (rfq3aa8DUI84 instanceof FocusTargetNode) {
                                aAnYcst.eLbhX59K((FocusTargetNode) rfq3aa8DUI84);
                            } else if ((rfq3aa8DUI84.lRish() & iEszJ2B0a) != 0 && (rfq3aa8DUI84 instanceof androidx.compose.ui.node.VVpVRy)) {
                                int i10 = 0;
                                for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = ((androidx.compose.ui.node.VVpVRy) rfq3aa8DUI84).aJzbOa5L(); rfq3aa8AJzbOa5L != null; rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L()) {
                                    if ((rfq3aa8AJzbOa5L.lRish() & iEszJ2B0a) != 0) {
                                        i10++;
                                        if (i10 == 1) {
                                            rfq3aa8DUI84 = rfq3aa8AJzbOa5L;
                                        } else {
                                            if (aAnYcst3 == null) {
                                                aAnYcst3 = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                                            }
                                            if (rfq3aa8DUI84 != null) {
                                                aAnYcst3.eLbhX59K(rfq3aa8DUI84);
                                                rfq3aa8DUI84 = null;
                                            }
                                            aAnYcst3.eLbhX59K(rfq3aa8AJzbOa5L);
                                        }
                                    }
                                }
                                if (i10 == 1) {
                                }
                            }
                            rfq3aa8DUI84 = androidx.compose.ui.node.Lx1jI.dUI84(aAnYcst3);
                        }
                        break;
                    }
                    rfq3aa8DUI84 = rfq3aa8DUI84.fxjjp3L();
                }
            }
        }
        aAnYcst.ceTXybVl(UjGBKKw.njNibPNp);
        int iBsO5Vo = aAnYcst.bsO5Vo();
        if (iBsO5Vo > 0) {
            Object[] objArrOyaOvpOs = aAnYcst.oyaOvpOs();
            int i11 = 0;
            do {
                FocusTargetNode focusTargetNode2 = (FocusTargetNode) objArrOyaOvpOs[i11];
                if (I1KGSb0S.dUI84(focusTargetNode2) && eLbhX59K(focusTargetNode2, function1)) {
                    return true;
                }
                i11++;
            } while (i11 < iBsO5Vo);
        }
        return false;
    }

    public static final boolean osx7Pl0E(FocusTargetNode focusTargetNode, int i10, Function1 function1) {
        N1vNRFSd.MY3jR mY3jR = N1vNRFSd.aXYSYCVY;
        if (N1vNRFSd.q1ORKN(i10, mY3jR.ivfTYNl())) {
            return eLbhX59K(focusTargetNode, function1);
        }
        if (N1vNRFSd.q1ORKN(i10, mY3jR.osx7Pl0E())) {
            return aXYSYCVY(focusTargetNode, function1);
        }
        throw new IllegalStateException("This function should only be used for 1-D focus search");
    }

    public static final boolean rjljd6i(FocusTargetNode focusTargetNode, FocusTargetNode focusTargetNode2, int i10, Function1 function1) {
        if (focusTargetNode.j7Fl83() != GMtmhHQ.ActiveParent) {
            throw new IllegalStateException("This function should only be used within a parent that has focus.");
        }
        androidx.compose.runtime.collection.AAnYcst aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new FocusTargetNode[16], 0);
        int iEszJ2B0a = Db8eU7XV.eszJ2B0a(RedirectTrail.MAX_SERIALIZED_LEN);
        if (!focusTargetNode.wtGiK9b().aaT6EaG()) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        androidx.compose.runtime.collection.AAnYcst aAnYcst2 = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8Fxjjp3L = focusTargetNode.wtGiK9b().fxjjp3L();
        if (rfq3aa8Fxjjp3L == null) {
            androidx.compose.ui.node.Lx1jI.eLbhX59K(aAnYcst2, focusTargetNode.wtGiK9b());
        } else {
            aAnYcst2.eLbhX59K(rfq3aa8Fxjjp3L);
        }
        while (aAnYcst2.eImdmIyv()) {
            androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8DUI84 = (androidx.compose.ui.JQAVH.RFQ3AA8) aAnYcst2.jdF33N(aAnYcst2.bsO5Vo() - 1);
            if ((rfq3aa8DUI84.zY0gbzI() & iEszJ2B0a) == 0) {
                androidx.compose.ui.node.Lx1jI.eLbhX59K(aAnYcst2, rfq3aa8DUI84);
            } else {
                while (rfq3aa8DUI84 != null) {
                    if ((rfq3aa8DUI84.lRish() & iEszJ2B0a) != 0) {
                        androidx.compose.runtime.collection.AAnYcst aAnYcst3 = null;
                        while (rfq3aa8DUI84 != null) {
                            if (rfq3aa8DUI84 instanceof FocusTargetNode) {
                                aAnYcst.eLbhX59K((FocusTargetNode) rfq3aa8DUI84);
                            } else if ((rfq3aa8DUI84.lRish() & iEszJ2B0a) != 0 && (rfq3aa8DUI84 instanceof androidx.compose.ui.node.VVpVRy)) {
                                int i11 = 0;
                                for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = ((androidx.compose.ui.node.VVpVRy) rfq3aa8DUI84).aJzbOa5L(); rfq3aa8AJzbOa5L != null; rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L()) {
                                    if ((rfq3aa8AJzbOa5L.lRish() & iEszJ2B0a) != 0) {
                                        i11++;
                                        if (i11 == 1) {
                                            rfq3aa8DUI84 = rfq3aa8AJzbOa5L;
                                        } else {
                                            if (aAnYcst3 == null) {
                                                aAnYcst3 = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                                            }
                                            if (rfq3aa8DUI84 != null) {
                                                aAnYcst3.eLbhX59K(rfq3aa8DUI84);
                                                rfq3aa8DUI84 = null;
                                            }
                                            aAnYcst3.eLbhX59K(rfq3aa8AJzbOa5L);
                                        }
                                    }
                                }
                                if (i11 == 1) {
                                }
                            }
                            rfq3aa8DUI84 = androidx.compose.ui.node.Lx1jI.dUI84(aAnYcst3);
                        }
                        break;
                    }
                    rfq3aa8DUI84 = rfq3aa8DUI84.fxjjp3L();
                }
            }
        }
        aAnYcst.ceTXybVl(UjGBKKw.njNibPNp);
        N1vNRFSd.MY3jR mY3jR = N1vNRFSd.aXYSYCVY;
        if (N1vNRFSd.q1ORKN(i10, mY3jR.ivfTYNl())) {
            IntRange intRange = new IntRange(0, aAnYcst.bsO5Vo() - 1);
            int first = intRange.getFirst();
            int last = intRange.getLast();
            if (first <= last) {
                boolean z10 = false;
                while (true) {
                    if (z10) {
                        FocusTargetNode focusTargetNode3 = (FocusTargetNode) aAnYcst.oyaOvpOs()[first];
                        if (I1KGSb0S.dUI84(focusTargetNode3) && eLbhX59K(focusTargetNode3, function1)) {
                            return true;
                        }
                    }
                    if (Intrinsics.areEqual(aAnYcst.oyaOvpOs()[first], focusTargetNode2)) {
                        z10 = true;
                    }
                    if (first == last) {
                        break;
                    }
                    first++;
                }
            }
        } else {
            if (!N1vNRFSd.q1ORKN(i10, mY3jR.osx7Pl0E())) {
                throw new IllegalStateException("This function should only be used for 1-D focus search");
            }
            IntRange intRange2 = new IntRange(0, aAnYcst.bsO5Vo() - 1);
            int first2 = intRange2.getFirst();
            int last2 = intRange2.getLast();
            if (first2 <= last2) {
                boolean z11 = false;
                while (true) {
                    if (z11) {
                        FocusTargetNode focusTargetNode4 = (FocusTargetNode) aAnYcst.oyaOvpOs()[last2];
                        if (I1KGSb0S.dUI84(focusTargetNode4) && aXYSYCVY(focusTargetNode4, function1)) {
                            return true;
                        }
                    }
                    if (Intrinsics.areEqual(aAnYcst.oyaOvpOs()[last2], focusTargetNode2)) {
                        z11 = true;
                    }
                    if (last2 == first2) {
                        break;
                    }
                    last2--;
                }
            }
        }
        if (N1vNRFSd.q1ORKN(i10, N1vNRFSd.aXYSYCVY.ivfTYNl()) || !focusTargetNode.mtvoSHYx().c1pvtY() || ivfTYNl(focusTargetNode)) {
            return false;
        }
        return ((Boolean) function1.invoke(focusTargetNode)).booleanValue();
    }

    public static final boolean zDWsfFRp(FocusTargetNode focusTargetNode, FocusTargetNode focusTargetNode2, int i10, Function1 function1) {
        if (rjljd6i(focusTargetNode, focusTargetNode2, i10, function1)) {
            return true;
        }
        Boolean bool = (Boolean) androidx.compose.ui.focus.MY3jR.eszJ2B0a(focusTargetNode, i10, new AAnYcst(focusTargetNode, focusTargetNode2, i10, function1));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }
}
