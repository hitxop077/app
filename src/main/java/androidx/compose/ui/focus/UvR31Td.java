package androidx.compose.ui.focus;

import androidx.compose.ui.node.Db8eU7XV;
import com.paytm.network.utils.RedirectTrail;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class UvR31Td {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ int $direction;
        final /* synthetic */ fu36n3.HicDZW $focusedItem;
        final /* synthetic */ Function1<FocusTargetNode, Boolean> $onFound;
        final /* synthetic */ FocusTargetNode $this_generateAndSearchChildren;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(FocusTargetNode focusTargetNode, fu36n3.HicDZW hicDZW, int i10, Function1<? super FocusTargetNode, Boolean> function1) {
            super(1);
            this.$this_generateAndSearchChildren = focusTargetNode;
            this.$focusedItem = hicDZW;
            this.$direction = i10;
            this.$onFound = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(androidx.compose.ui.layout.GU39Hcg.MY3jR mY3jR) {
            boolean zJAM6dcNA = UvR31Td.jAM6dcNA(this.$this_generateAndSearchChildren, this.$focusedItem, this.$direction, this.$onFound);
            Boolean boolValueOf = Boolean.valueOf(zJAM6dcNA);
            if (zJAM6dcNA || !mY3jR.eszJ2B0a()) {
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

    public static final FocusTargetNode aXYSYCVY(FocusTargetNode focusTargetNode) {
        if (focusTargetNode.j7Fl83() != GMtmhHQ.ActiveParent) {
            throw new IllegalStateException("Searching for active node in inactive hierarchy");
        }
        FocusTargetNode focusTargetNodeAXYSYCVY = I1KGSb0S.aXYSYCVY(focusTargetNode);
        if (focusTargetNodeAXYSYCVY != null) {
            return focusTargetNodeAXYSYCVY;
        }
        throw new IllegalStateException("ActiveParent must have a focusedChild");
    }

    public static final float dUI84(fu36n3.HicDZW hicDZW, int i10, fu36n3.HicDZW hicDZW2) {
        float fIvfTYNl;
        float fIvfTYNl2;
        float fQ1ORKN;
        float fQ1ORKN2;
        float f10;
        N1vNRFSd.MY3jR mY3jR = N1vNRFSd.aXYSYCVY;
        if (!N1vNRFSd.q1ORKN(i10, mY3jR.zDWsfFRp())) {
            if (N1vNRFSd.q1ORKN(i10, mY3jR.dUI84())) {
                fIvfTYNl = hicDZW.zPJpxWz();
                fIvfTYNl2 = hicDZW2.zPJpxWz();
            } else if (N1vNRFSd.q1ORKN(i10, mY3jR.oZ7qYn())) {
                fQ1ORKN = hicDZW2.q1ORKN();
                fQ1ORKN2 = hicDZW.q1ORKN();
            } else {
                if (!N1vNRFSd.q1ORKN(i10, mY3jR.eszJ2B0a())) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                fIvfTYNl = hicDZW.ivfTYNl();
                fIvfTYNl2 = hicDZW2.ivfTYNl();
            }
            f10 = fIvfTYNl - fIvfTYNl2;
            return Math.max(1.0f, f10);
        }
        fQ1ORKN = hicDZW2.rjljd6i();
        fQ1ORKN2 = hicDZW.rjljd6i();
        f10 = fQ1ORKN - fQ1ORKN2;
        return Math.max(1.0f, f10);
    }

    public static final boolean eLbhX59K(fu36n3.HicDZW hicDZW, fu36n3.HicDZW hicDZW2, fu36n3.HicDZW hicDZW3, int i10) {
        if (zDWsfFRp(hicDZW3, i10, hicDZW) || !zDWsfFRp(hicDZW2, i10, hicDZW)) {
            return false;
        }
        if (!ivfTYNl(hicDZW3, i10, hicDZW)) {
            return true;
        }
        N1vNRFSd.MY3jR mY3jR = N1vNRFSd.aXYSYCVY;
        return N1vNRFSd.q1ORKN(i10, mY3jR.zDWsfFRp()) || N1vNRFSd.q1ORKN(i10, mY3jR.dUI84()) || osx7Pl0E(hicDZW2, i10, hicDZW) < dUI84(hicDZW3, i10, hicDZW);
    }

    public static final boolean ivfTYNl(fu36n3.HicDZW hicDZW, int i10, fu36n3.HicDZW hicDZW2) {
        N1vNRFSd.MY3jR mY3jR = N1vNRFSd.aXYSYCVY;
        if (N1vNRFSd.q1ORKN(i10, mY3jR.zDWsfFRp())) {
            return hicDZW2.rjljd6i() >= hicDZW.zPJpxWz();
        }
        if (N1vNRFSd.q1ORKN(i10, mY3jR.dUI84())) {
            return hicDZW2.zPJpxWz() <= hicDZW.rjljd6i();
        }
        if (N1vNRFSd.q1ORKN(i10, mY3jR.oZ7qYn())) {
            return hicDZW2.q1ORKN() >= hicDZW.ivfTYNl();
        }
        if (N1vNRFSd.q1ORKN(i10, mY3jR.eszJ2B0a())) {
            return hicDZW2.ivfTYNl() <= hicDZW.q1ORKN();
        }
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    }

    public static final boolean jAM6dcNA(FocusTargetNode focusTargetNode, fu36n3.HicDZW hicDZW, int i10, Function1 function1) {
        FocusTargetNode focusTargetNodeZPJpxWz;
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
                                FocusTargetNode focusTargetNode2 = (FocusTargetNode) rfq3aa8DUI84;
                                if (focusTargetNode2.aaT6EaG()) {
                                    aAnYcst.eLbhX59K(focusTargetNode2);
                                }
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
        while (aAnYcst.eImdmIyv() && (focusTargetNodeZPJpxWz = zPJpxWz(aAnYcst, hicDZW, i10)) != null) {
            if (focusTargetNodeZPJpxWz.mtvoSHYx().c1pvtY()) {
                return ((Boolean) function1.invoke(focusTargetNodeZPJpxWz)).booleanValue();
            }
            if (q1ORKN(focusTargetNodeZPJpxWz, hicDZW, i10, function1)) {
                return true;
            }
            aAnYcst.nyeBEo(focusTargetNodeZPJpxWz);
        }
        return false;
    }

    public static final float mTWLV(fu36n3.HicDZW hicDZW, int i10, fu36n3.HicDZW hicDZW2) {
        float f10;
        float fRjljd6i;
        float fRjljd6i2;
        float fUYRSwDm;
        N1vNRFSd.MY3jR mY3jR = N1vNRFSd.aXYSYCVY;
        if (N1vNRFSd.q1ORKN(i10, mY3jR.zDWsfFRp()) ? true : N1vNRFSd.q1ORKN(i10, mY3jR.dUI84())) {
            f10 = 2;
            fRjljd6i = hicDZW2.q1ORKN() + (hicDZW2.oZ7qYn() / f10);
            fRjljd6i2 = hicDZW.q1ORKN();
            fUYRSwDm = hicDZW.oZ7qYn();
        } else {
            if (!(N1vNRFSd.q1ORKN(i10, mY3jR.oZ7qYn()) ? true : N1vNRFSd.q1ORKN(i10, mY3jR.eszJ2B0a()))) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            f10 = 2;
            fRjljd6i = hicDZW2.rjljd6i() + (hicDZW2.uYRSwDm() / f10);
            fRjljd6i2 = hicDZW.rjljd6i();
            fUYRSwDm = hicDZW.uYRSwDm();
        }
        return fRjljd6i - (fRjljd6i2 + (fUYRSwDm / f10));
    }

    public static final fu36n3.HicDZW oZ7qYn(fu36n3.HicDZW hicDZW) {
        return new fu36n3.HicDZW(hicDZW.zPJpxWz(), hicDZW.ivfTYNl(), hicDZW.zPJpxWz(), hicDZW.ivfTYNl());
    }

    public static final float osx7Pl0E(fu36n3.HicDZW hicDZW, int i10, fu36n3.HicDZW hicDZW2) {
        float fQ1ORKN;
        float fIvfTYNl;
        float fQ1ORKN2;
        float fIvfTYNl2;
        float f10;
        N1vNRFSd.MY3jR mY3jR = N1vNRFSd.aXYSYCVY;
        if (!N1vNRFSd.q1ORKN(i10, mY3jR.zDWsfFRp())) {
            if (N1vNRFSd.q1ORKN(i10, mY3jR.dUI84())) {
                fQ1ORKN = hicDZW.rjljd6i();
                fIvfTYNl = hicDZW2.zPJpxWz();
            } else if (N1vNRFSd.q1ORKN(i10, mY3jR.oZ7qYn())) {
                fQ1ORKN2 = hicDZW2.q1ORKN();
                fIvfTYNl2 = hicDZW.ivfTYNl();
            } else {
                if (!N1vNRFSd.q1ORKN(i10, mY3jR.eszJ2B0a())) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                fQ1ORKN = hicDZW.q1ORKN();
                fIvfTYNl = hicDZW2.ivfTYNl();
            }
            f10 = fQ1ORKN - fIvfTYNl;
            return Math.max(0.0f, f10);
        }
        fQ1ORKN2 = hicDZW2.rjljd6i();
        fIvfTYNl2 = hicDZW.zPJpxWz();
        f10 = fQ1ORKN2 - fIvfTYNl2;
        return Math.max(0.0f, f10);
    }

    public static final Boolean oyaOvpOs(FocusTargetNode focusTargetNode, int i10, fu36n3.HicDZW hicDZW, Function1 function1) {
        GMtmhHQ gMtmhHQJ7Fl83 = focusTargetNode.j7Fl83();
        int[] iArr = MY3jR.eszJ2B0a;
        int i11 = iArr[gMtmhHQJ7Fl83.ordinal()];
        if (i11 != 1) {
            if (i11 == 2 || i11 == 3) {
                return Boolean.valueOf(qLLw0g(focusTargetNode, i10, function1));
            }
            if (i11 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            if (focusTargetNode.mtvoSHYx().c1pvtY()) {
                return (Boolean) function1.invoke(focusTargetNode);
            }
            return hicDZW == null ? Boolean.valueOf(qLLw0g(focusTargetNode, i10, function1)) : Boolean.valueOf(jAM6dcNA(focusTargetNode, hicDZW, i10, function1));
        }
        FocusTargetNode focusTargetNodeOsx7Pl0E = I1KGSb0S.osx7Pl0E(focusTargetNode);
        if (focusTargetNodeOsx7Pl0E == null) {
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        int i12 = iArr[focusTargetNodeOsx7Pl0E.j7Fl83().ordinal()];
        if (i12 == 1) {
            Boolean boolOyaOvpOs = oyaOvpOs(focusTargetNodeOsx7Pl0E, i10, hicDZW, function1);
            if (!Intrinsics.areEqual(boolOyaOvpOs, Boolean.FALSE)) {
                return boolOyaOvpOs;
            }
            if (hicDZW == null) {
                hicDZW = I1KGSb0S.zDWsfFRp(aXYSYCVY(focusTargetNodeOsx7Pl0E));
            }
            return Boolean.valueOf(q1ORKN(focusTargetNode, hicDZW, i10, function1));
        }
        if (i12 == 2 || i12 == 3) {
            if (hicDZW == null) {
                hicDZW = I1KGSb0S.zDWsfFRp(focusTargetNodeOsx7Pl0E);
            }
            return Boolean.valueOf(q1ORKN(focusTargetNode, hicDZW, i10, function1));
        }
        if (i12 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        throw new IllegalStateException("ActiveParent must have a focusedChild");
    }

    public static final boolean q1ORKN(FocusTargetNode focusTargetNode, fu36n3.HicDZW hicDZW, int i10, Function1 function1) {
        if (jAM6dcNA(focusTargetNode, hicDZW, i10, function1)) {
            return true;
        }
        Boolean bool = (Boolean) androidx.compose.ui.focus.MY3jR.eszJ2B0a(focusTargetNode, i10, new AAnYcst(focusTargetNode, hicDZW, i10, function1));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean qLLw0g(FocusTargetNode focusTargetNode, int i10, Function1 function1) {
        fu36n3.HicDZW hicDZWOZ7qYn;
        androidx.compose.runtime.collection.AAnYcst aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new FocusTargetNode[16], 0);
        rjljd6i(focusTargetNode, aAnYcst);
        if (aAnYcst.bsO5Vo() <= 1) {
            FocusTargetNode focusTargetNode2 = (FocusTargetNode) (aAnYcst.c1pvtY() ? null : aAnYcst.oyaOvpOs()[0]);
            if (focusTargetNode2 != null) {
                return ((Boolean) function1.invoke(focusTargetNode2)).booleanValue();
            }
            return false;
        }
        N1vNRFSd.MY3jR mY3jR = N1vNRFSd.aXYSYCVY;
        if (N1vNRFSd.q1ORKN(i10, mY3jR.aXYSYCVY())) {
            i10 = mY3jR.dUI84();
        }
        if (N1vNRFSd.q1ORKN(i10, mY3jR.dUI84()) ? true : N1vNRFSd.q1ORKN(i10, mY3jR.eszJ2B0a())) {
            hicDZWOZ7qYn = rtsRj(I1KGSb0S.zDWsfFRp(focusTargetNode));
        } else {
            if (!(N1vNRFSd.q1ORKN(i10, mY3jR.zDWsfFRp()) ? true : N1vNRFSd.q1ORKN(i10, mY3jR.oZ7qYn()))) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            hicDZWOZ7qYn = oZ7qYn(I1KGSb0S.zDWsfFRp(focusTargetNode));
        }
        FocusTargetNode focusTargetNodeZPJpxWz = zPJpxWz(aAnYcst, hicDZWOZ7qYn, i10);
        if (focusTargetNodeZPJpxWz != null) {
            return ((Boolean) function1.invoke(focusTargetNodeZPJpxWz)).booleanValue();
        }
        return false;
    }

    public static final long rJCQt16(int i10, fu36n3.HicDZW hicDZW, fu36n3.HicDZW hicDZW2) {
        long jAbs = (long) Math.abs(yxejkub(hicDZW2, i10, hicDZW));
        long jAbs2 = (long) Math.abs(mTWLV(hicDZW2, i10, hicDZW));
        return (((long) 13) * jAbs * jAbs) + (jAbs2 * jAbs2);
    }

    public static final void rjljd6i(androidx.compose.ui.node.JQAVH jqavh, androidx.compose.runtime.collection.AAnYcst aAnYcst) {
        int iEszJ2B0a = Db8eU7XV.eszJ2B0a(RedirectTrail.MAX_SERIALIZED_LEN);
        if (!jqavh.wtGiK9b().aaT6EaG()) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        androidx.compose.runtime.collection.AAnYcst aAnYcst2 = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8Fxjjp3L = jqavh.wtGiK9b().fxjjp3L();
        if (rfq3aa8Fxjjp3L == null) {
            androidx.compose.ui.node.Lx1jI.eLbhX59K(aAnYcst2, jqavh.wtGiK9b());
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
                                FocusTargetNode focusTargetNode = (FocusTargetNode) rfq3aa8DUI84;
                                if (focusTargetNode.aaT6EaG() && !androidx.compose.ui.node.Lx1jI.uTIfLNK0(focusTargetNode).bJd1xA()) {
                                    if (focusTargetNode.mtvoSHYx().c1pvtY()) {
                                        aAnYcst.eLbhX59K(focusTargetNode);
                                    } else {
                                        rjljd6i(focusTargetNode, aAnYcst);
                                    }
                                }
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
    }

    public static final fu36n3.HicDZW rtsRj(fu36n3.HicDZW hicDZW) {
        return new fu36n3.HicDZW(hicDZW.rjljd6i(), hicDZW.q1ORKN(), hicDZW.rjljd6i(), hicDZW.q1ORKN());
    }

    public static final boolean uTIfLNK0(fu36n3.HicDZW hicDZW, fu36n3.HicDZW hicDZW2, fu36n3.HicDZW hicDZW3, int i10) {
        if (!uYRSwDm(hicDZW, i10, hicDZW3)) {
            return false;
        }
        if (uYRSwDm(hicDZW2, i10, hicDZW3) && !eLbhX59K(hicDZW3, hicDZW, hicDZW2, i10)) {
            return !eLbhX59K(hicDZW3, hicDZW2, hicDZW, i10) && rJCQt16(i10, hicDZW3, hicDZW) < rJCQt16(i10, hicDZW3, hicDZW2);
        }
        return true;
    }

    public static final boolean uYRSwDm(fu36n3.HicDZW hicDZW, int i10, fu36n3.HicDZW hicDZW2) {
        N1vNRFSd.MY3jR mY3jR = N1vNRFSd.aXYSYCVY;
        if (N1vNRFSd.q1ORKN(i10, mY3jR.zDWsfFRp())) {
            return (hicDZW2.zPJpxWz() > hicDZW.zPJpxWz() || hicDZW2.rjljd6i() >= hicDZW.zPJpxWz()) && hicDZW2.rjljd6i() > hicDZW.rjljd6i();
        }
        if (N1vNRFSd.q1ORKN(i10, mY3jR.dUI84())) {
            return (hicDZW2.rjljd6i() < hicDZW.rjljd6i() || hicDZW2.zPJpxWz() <= hicDZW.rjljd6i()) && hicDZW2.zPJpxWz() < hicDZW.zPJpxWz();
        }
        if (N1vNRFSd.q1ORKN(i10, mY3jR.oZ7qYn())) {
            return (hicDZW2.ivfTYNl() > hicDZW.ivfTYNl() || hicDZW2.q1ORKN() >= hicDZW.ivfTYNl()) && hicDZW2.q1ORKN() > hicDZW.q1ORKN();
        }
        if (N1vNRFSd.q1ORKN(i10, mY3jR.eszJ2B0a())) {
            return (hicDZW2.q1ORKN() < hicDZW.q1ORKN() || hicDZW2.ivfTYNl() <= hicDZW.q1ORKN()) && hicDZW2.ivfTYNl() < hicDZW.ivfTYNl();
        }
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    }

    public static final float yxejkub(fu36n3.HicDZW hicDZW, int i10, fu36n3.HicDZW hicDZW2) {
        float fQ1ORKN;
        float fIvfTYNl;
        float fQ1ORKN2;
        float fIvfTYNl2;
        float f10;
        N1vNRFSd.MY3jR mY3jR = N1vNRFSd.aXYSYCVY;
        if (!N1vNRFSd.q1ORKN(i10, mY3jR.zDWsfFRp())) {
            if (N1vNRFSd.q1ORKN(i10, mY3jR.dUI84())) {
                fQ1ORKN = hicDZW.rjljd6i();
                fIvfTYNl = hicDZW2.zPJpxWz();
            } else if (N1vNRFSd.q1ORKN(i10, mY3jR.oZ7qYn())) {
                fQ1ORKN2 = hicDZW2.q1ORKN();
                fIvfTYNl2 = hicDZW.ivfTYNl();
            } else {
                if (!N1vNRFSd.q1ORKN(i10, mY3jR.eszJ2B0a())) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                fQ1ORKN = hicDZW.q1ORKN();
                fIvfTYNl = hicDZW2.ivfTYNl();
            }
            f10 = fQ1ORKN - fIvfTYNl;
            return Math.max(0.0f, f10);
        }
        fQ1ORKN2 = hicDZW2.rjljd6i();
        fIvfTYNl2 = hicDZW.zPJpxWz();
        f10 = fQ1ORKN2 - fIvfTYNl2;
        return Math.max(0.0f, f10);
    }

    public static final boolean zDWsfFRp(fu36n3.HicDZW hicDZW, int i10, fu36n3.HicDZW hicDZW2) {
        N1vNRFSd.MY3jR mY3jR = N1vNRFSd.aXYSYCVY;
        if (N1vNRFSd.q1ORKN(i10, mY3jR.zDWsfFRp()) ? true : N1vNRFSd.q1ORKN(i10, mY3jR.dUI84())) {
            return hicDZW.ivfTYNl() > hicDZW2.q1ORKN() && hicDZW.q1ORKN() < hicDZW2.ivfTYNl();
        }
        if (N1vNRFSd.q1ORKN(i10, mY3jR.oZ7qYn()) ? true : N1vNRFSd.q1ORKN(i10, mY3jR.eszJ2B0a())) {
            return hicDZW.zPJpxWz() > hicDZW2.rjljd6i() && hicDZW.rjljd6i() < hicDZW2.zPJpxWz();
        }
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    }

    public static final FocusTargetNode zPJpxWz(androidx.compose.runtime.collection.AAnYcst aAnYcst, fu36n3.HicDZW hicDZW, int i10) {
        fu36n3.HicDZW hicDZWRtsRj;
        N1vNRFSd.MY3jR mY3jR = N1vNRFSd.aXYSYCVY;
        if (N1vNRFSd.q1ORKN(i10, mY3jR.zDWsfFRp())) {
            hicDZWRtsRj = hicDZW.rtsRj(hicDZW.uYRSwDm() + 1, 0.0f);
        } else if (N1vNRFSd.q1ORKN(i10, mY3jR.dUI84())) {
            hicDZWRtsRj = hicDZW.rtsRj(-(hicDZW.uYRSwDm() + 1), 0.0f);
        } else if (N1vNRFSd.q1ORKN(i10, mY3jR.oZ7qYn())) {
            hicDZWRtsRj = hicDZW.rtsRj(0.0f, hicDZW.oZ7qYn() + 1);
        } else {
            if (!N1vNRFSd.q1ORKN(i10, mY3jR.eszJ2B0a())) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            hicDZWRtsRj = hicDZW.rtsRj(0.0f, -(hicDZW.oZ7qYn() + 1));
        }
        int iBsO5Vo = aAnYcst.bsO5Vo();
        FocusTargetNode focusTargetNode = null;
        if (iBsO5Vo > 0) {
            Object[] objArrOyaOvpOs = aAnYcst.oyaOvpOs();
            int i11 = 0;
            do {
                FocusTargetNode focusTargetNode2 = (FocusTargetNode) objArrOyaOvpOs[i11];
                if (I1KGSb0S.dUI84(focusTargetNode2)) {
                    fu36n3.HicDZW hicDZWZDWsfFRp = I1KGSb0S.zDWsfFRp(focusTargetNode2);
                    if (uTIfLNK0(hicDZWZDWsfFRp, hicDZWRtsRj, hicDZW, i10)) {
                        focusTargetNode = focusTargetNode2;
                        hicDZWRtsRj = hicDZWZDWsfFRp;
                    }
                }
                i11++;
            } while (i11 < iBsO5Vo);
        }
        return focusTargetNode;
    }
}
