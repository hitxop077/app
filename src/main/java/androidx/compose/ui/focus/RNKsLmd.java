package androidx.compose.ui.focus;

import androidx.compose.ui.node.Db8eU7XV;
import androidx.compose.ui.node.IJQvNt;
import androidx.compose.ui.node.VX4rr;
import com.paytm.network.utils.RedirectTrail;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RNKsLmd {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function0 {
        final /* synthetic */ FocusTargetNode $this_grantFocus;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(FocusTargetNode focusTargetNode) {
            super(0);
            this.$this_grantFocus = focusTargetNode;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m198invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m198invoke() {
            this.$this_grantFocus.mtvoSHYx();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[androidx.compose.ui.focus.AAnYcst.values().length];
            try {
                iArr[androidx.compose.ui.focus.AAnYcst.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[androidx.compose.ui.focus.AAnYcst.Redirected.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[androidx.compose.ui.focus.AAnYcst.Cancelled.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[androidx.compose.ui.focus.AAnYcst.RedirectCancelled.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[GMtmhHQ.values().length];
            try {
                iArr2[GMtmhHQ.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[GMtmhHQ.Captured.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[GMtmhHQ.ActiveParent.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[GMtmhHQ.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            aXYSYCVY = iArr2;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function0 {
        final /* synthetic */ FocusTargetNode $this_requestFocus;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(FocusTargetNode focusTargetNode) {
            super(0);
            this.$this_requestFocus = focusTargetNode;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m199invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m199invoke() {
            if (this.$this_requestFocus.wtGiK9b().aaT6EaG()) {
                GU39Hcg.eLbhX59K(this.$this_requestFocus);
            }
        }
    }

    public static /* synthetic */ boolean aXYSYCVY(FocusTargetNode focusTargetNode, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        return eszJ2B0a(focusTargetNode, z10, z11);
    }

    public static final androidx.compose.ui.focus.AAnYcst dUI84(FocusTargetNode focusTargetNode, int i10) {
        if (!focusTargetNode.cOkM2) {
            focusTargetNode.cOkM2 = true;
            try {
                LksRT6 lksRT6 = (LksRT6) focusTargetNode.mtvoSHYx().sMxPLer().invoke(N1vNRFSd.rjljd6i(i10));
                LksRT6.MY3jR mY3jR = LksRT6.aXYSYCVY;
                if (lksRT6 != mY3jR.aXYSYCVY()) {
                    if (lksRT6 == mY3jR.eszJ2B0a()) {
                        return androidx.compose.ui.focus.AAnYcst.Cancelled;
                    }
                    return lksRT6.zDWsfFRp() ? androidx.compose.ui.focus.AAnYcst.Redirected : androidx.compose.ui.focus.AAnYcst.RedirectCancelled;
                }
            } finally {
                focusTargetNode.cOkM2 = false;
            }
        }
        return androidx.compose.ui.focus.AAnYcst.None;
    }

    public static final boolean eLbhX59K(FocusTargetNode focusTargetNode, boolean z10, boolean z11) {
        int i10 = MY3jR.aXYSYCVY[focusTargetNode.j7Fl83().ordinal()];
        if (i10 == 1) {
            focusTargetNode.jG8vLKI(GMtmhHQ.Inactive);
            if (z11) {
                GU39Hcg.eLbhX59K(focusTargetNode);
            }
            return true;
        }
        if (i10 == 2) {
            if (z10) {
                focusTargetNode.jG8vLKI(GMtmhHQ.Inactive);
                if (z11) {
                    GU39Hcg.eLbhX59K(focusTargetNode);
                }
            }
            return z10;
        }
        if (i10 != 3) {
            if (i10 == 4) {
                return true;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (!eszJ2B0a(focusTargetNode, z10, z11)) {
            return false;
        }
        focusTargetNode.jG8vLKI(GMtmhHQ.Inactive);
        if (z11) {
            GU39Hcg.eLbhX59K(focusTargetNode);
        }
        return true;
    }

    public static final boolean eszJ2B0a(FocusTargetNode focusTargetNode, boolean z10, boolean z11) {
        FocusTargetNode focusTargetNodeOsx7Pl0E = I1KGSb0S.osx7Pl0E(focusTargetNode);
        if (focusTargetNodeOsx7Pl0E != null) {
            return eLbhX59K(focusTargetNodeOsx7Pl0E, z10, z11);
        }
        return true;
    }

    public static final boolean ivfTYNl(FocusTargetNode focusTargetNode) {
        IJQvNt.eszJ2B0a(focusTargetNode, new AAnYcst(focusTargetNode));
        int i10 = MY3jR.aXYSYCVY[focusTargetNode.j7Fl83().ordinal()];
        if (i10 != 3 && i10 != 4) {
            return true;
        }
        focusTargetNode.jG8vLKI(GMtmhHQ.Active);
        return true;
    }

    public static final androidx.compose.ui.focus.AAnYcst oZ7qYn(FocusTargetNode focusTargetNode, int i10) {
        if (!focusTargetNode.xnFvJEz) {
            focusTargetNode.xnFvJEz = true;
            try {
                LksRT6 lksRT6 = (LksRT6) focusTargetNode.mtvoSHYx().rJCQt16().invoke(N1vNRFSd.rjljd6i(i10));
                LksRT6.MY3jR mY3jR = LksRT6.aXYSYCVY;
                if (lksRT6 != mY3jR.aXYSYCVY()) {
                    if (lksRT6 == mY3jR.eszJ2B0a()) {
                        return androidx.compose.ui.focus.AAnYcst.Cancelled;
                    }
                    return lksRT6.zDWsfFRp() ? androidx.compose.ui.focus.AAnYcst.Redirected : androidx.compose.ui.focus.AAnYcst.RedirectCancelled;
                }
            } finally {
                focusTargetNode.xnFvJEz = false;
            }
        }
        return androidx.compose.ui.focus.AAnYcst.None;
    }

    public static final androidx.compose.ui.focus.AAnYcst osx7Pl0E(FocusTargetNode focusTargetNode, int i10) {
        int i11 = MY3jR.aXYSYCVY[focusTargetNode.j7Fl83().ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                return androidx.compose.ui.focus.AAnYcst.Cancelled;
            }
            if (i11 == 3) {
                androidx.compose.ui.focus.AAnYcst aAnYcstOsx7Pl0E = osx7Pl0E(yxejkub(focusTargetNode), i10);
                if (aAnYcstOsx7Pl0E == androidx.compose.ui.focus.AAnYcst.None) {
                    aAnYcstOsx7Pl0E = null;
                }
                return aAnYcstOsx7Pl0E == null ? oZ7qYn(focusTargetNode, i10) : aAnYcstOsx7Pl0E;
            }
            if (i11 != 4) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return androidx.compose.ui.focus.AAnYcst.None;
    }

    public static final Boolean q1ORKN(FocusTargetNode focusTargetNode, int i10) {
        Boolean boolValueOf;
        AfGFIA afGFIAZDWsfFRp = Qq2TyU2J.zDWsfFRp(focusTargetNode);
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(focusTargetNode);
        try {
            if (afGFIAZDWsfFRp.eLbhX59K) {
                afGFIAZDWsfFRp.dUI84();
            }
            afGFIAZDWsfFRp.osx7Pl0E();
            afGFIAZDWsfFRp.aXYSYCVY.eLbhX59K(rfq3aa8);
            int i11 = MY3jR.eszJ2B0a[rjljd6i(focusTargetNode, i10).ordinal()];
            if (i11 == 1) {
                boolValueOf = Boolean.valueOf(zPJpxWz(focusTargetNode));
            } else if (i11 != 2) {
                if (i11 != 3 && i11 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.TRUE;
            }
            afGFIAZDWsfFRp.oZ7qYn();
            return boolValueOf;
        } catch (Throwable th2) {
            afGFIAZDWsfFRp.oZ7qYn();
            throw th2;
        }
    }

    public static final boolean qLLw0g(FocusTargetNode focusTargetNode) {
        Boolean boolQ1ORKN = q1ORKN(focusTargetNode, N1vNRFSd.aXYSYCVY.aXYSYCVY());
        if (boolQ1ORKN != null) {
            return boolQ1ORKN.booleanValue();
        }
        return false;
    }

    public static final androidx.compose.ui.focus.AAnYcst rjljd6i(FocusTargetNode focusTargetNode, int i10) {
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8DUI84;
        VX4rr vX4rrE13FQ6;
        int i11 = MY3jR.aXYSYCVY[focusTargetNode.j7Fl83().ordinal()];
        if (i11 == 1 || i11 == 2) {
            return androidx.compose.ui.focus.AAnYcst.None;
        }
        if (i11 == 3) {
            return osx7Pl0E(yxejkub(focusTargetNode), i10);
        }
        if (i11 != 4) {
            throw new NoWhenBranchMatchedException();
        }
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
                                int i12 = 0;
                                for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = ((androidx.compose.ui.node.VVpVRy) rfq3aa8DUI84).aJzbOa5L(); rfq3aa8AJzbOa5L != null; rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L()) {
                                    if ((rfq3aa8AJzbOa5L.lRish() & iEszJ2B0a) != 0) {
                                        i12++;
                                        if (i12 == 1) {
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
                                if (i12 == 1) {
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
        if (focusTargetNode2 == null) {
            return androidx.compose.ui.focus.AAnYcst.None;
        }
        int i13 = MY3jR.aXYSYCVY[focusTargetNode2.j7Fl83().ordinal()];
        if (i13 == 1) {
            return dUI84(focusTargetNode2, i10);
        }
        if (i13 == 2) {
            return androidx.compose.ui.focus.AAnYcst.Cancelled;
        }
        if (i13 == 3) {
            return rjljd6i(focusTargetNode2, i10);
        }
        if (i13 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        androidx.compose.ui.focus.AAnYcst aAnYcstRjljd6i = rjljd6i(focusTargetNode2, i10);
        androidx.compose.ui.focus.AAnYcst aAnYcst2 = aAnYcstRjljd6i != androidx.compose.ui.focus.AAnYcst.None ? aAnYcstRjljd6i : null;
        return aAnYcst2 == null ? dUI84(focusTargetNode2, i10) : aAnYcst2;
    }

    public static final boolean uTIfLNK0(FocusTargetNode focusTargetNode, FocusTargetNode focusTargetNode2) {
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8;
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8DUI84;
        VX4rr vX4rrE13FQ6;
        VX4rr vX4rrE13FQ7;
        int iEszJ2B0a = Db8eU7XV.eszJ2B0a(RedirectTrail.MAX_SERIALIZED_LEN);
        if (!focusTargetNode2.wtGiK9b().aaT6EaG()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8ROicYIrx = focusTargetNode2.wtGiK9b().rOicYIrx();
        androidx.compose.ui.node.EY5bX eY5bXUTIfLNK0 = androidx.compose.ui.node.Lx1jI.uTIfLNK0(focusTargetNode2);
        loop0: while (true) {
            rfq3aa8 = null;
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
            rfq3aa8ROicYIrx = (eY5bXUTIfLNK0 == null || (vX4rrE13FQ7 = eY5bXUTIfLNK0.e13FQ6()) == null) ? null : vX4rrE13FQ7.mTWLV();
        }
        if (!Intrinsics.areEqual(rfq3aa8DUI84, focusTargetNode)) {
            throw new IllegalStateException("Non child node cannot request focus.");
        }
        int i11 = MY3jR.aXYSYCVY[focusTargetNode.j7Fl83().ordinal()];
        if (i11 == 1) {
            boolean zIvfTYNl = ivfTYNl(focusTargetNode2);
            if (zIvfTYNl) {
                focusTargetNode.jG8vLKI(GMtmhHQ.ActiveParent);
            }
            return zIvfTYNl;
        }
        if (i11 != 2) {
            if (i11 != 3) {
                if (i11 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                int iEszJ2B0a2 = Db8eU7XV.eszJ2B0a(RedirectTrail.MAX_SERIALIZED_LEN);
                if (!focusTargetNode.wtGiK9b().aaT6EaG()) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8ROicYIrx2 = focusTargetNode.wtGiK9b().rOicYIrx();
                androidx.compose.ui.node.EY5bX eY5bXUTIfLNK1 = androidx.compose.ui.node.Lx1jI.uTIfLNK0(focusTargetNode);
                loop4: while (eY5bXUTIfLNK1 != null) {
                    if ((eY5bXUTIfLNK1.e13FQ6().qLLw0g().zY0gbzI() & iEszJ2B0a2) != 0) {
                        while (rfq3aa8ROicYIrx2 != null) {
                            if ((rfq3aa8ROicYIrx2.lRish() & iEszJ2B0a2) != 0) {
                                androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8DUI85 = rfq3aa8ROicYIrx2;
                                androidx.compose.runtime.collection.AAnYcst aAnYcst2 = null;
                                while (rfq3aa8DUI85 != null) {
                                    if (rfq3aa8DUI85 instanceof FocusTargetNode) {
                                        rfq3aa8 = rfq3aa8DUI85;
                                        break loop4;
                                    }
                                    if ((rfq3aa8DUI85.lRish() & iEszJ2B0a2) != 0 && (rfq3aa8DUI85 instanceof androidx.compose.ui.node.VVpVRy)) {
                                        int i12 = 0;
                                        for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L2 = ((androidx.compose.ui.node.VVpVRy) rfq3aa8DUI85).aJzbOa5L(); rfq3aa8AJzbOa5L2 != null; rfq3aa8AJzbOa5L2 = rfq3aa8AJzbOa5L2.fxjjp3L()) {
                                            if ((rfq3aa8AJzbOa5L2.lRish() & iEszJ2B0a2) != 0) {
                                                i12++;
                                                if (i12 == 1) {
                                                    rfq3aa8DUI85 = rfq3aa8AJzbOa5L2;
                                                } else {
                                                    if (aAnYcst2 == null) {
                                                        aAnYcst2 = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                                                    }
                                                    if (rfq3aa8DUI85 != null) {
                                                        aAnYcst2.eLbhX59K(rfq3aa8DUI85);
                                                        rfq3aa8DUI85 = null;
                                                    }
                                                    aAnYcst2.eLbhX59K(rfq3aa8AJzbOa5L2);
                                                }
                                            }
                                        }
                                        if (i12 == 1) {
                                        }
                                    }
                                    rfq3aa8DUI85 = androidx.compose.ui.node.Lx1jI.dUI84(aAnYcst2);
                                }
                            }
                            rfq3aa8ROicYIrx2 = rfq3aa8ROicYIrx2.rOicYIrx();
                        }
                    }
                    eY5bXUTIfLNK1 = eY5bXUTIfLNK1.rCZ0V();
                    rfq3aa8ROicYIrx2 = (eY5bXUTIfLNK1 == null || (vX4rrE13FQ6 = eY5bXUTIfLNK1.e13FQ6()) == null) ? null : vX4rrE13FQ6.mTWLV();
                }
                FocusTargetNode focusTargetNode3 = (FocusTargetNode) rfq3aa8;
                if (focusTargetNode3 == null && uYRSwDm(focusTargetNode)) {
                    boolean zIvfTYNl2 = ivfTYNl(focusTargetNode2);
                    if (zIvfTYNl2) {
                        focusTargetNode.jG8vLKI(GMtmhHQ.ActiveParent);
                    }
                    return zIvfTYNl2;
                }
                if (focusTargetNode3 == null || !uTIfLNK0(focusTargetNode3, focusTargetNode)) {
                    return false;
                }
                boolean zUTIfLNK0 = uTIfLNK0(focusTargetNode, focusTargetNode2);
                if (focusTargetNode.j7Fl83() != GMtmhHQ.ActiveParent) {
                    throw new IllegalStateException("Deactivated node is focused");
                }
                if (zUTIfLNK0) {
                    GU39Hcg.eLbhX59K(focusTargetNode3);
                }
                return zUTIfLNK0;
            }
            yxejkub(focusTargetNode);
            if (aXYSYCVY(focusTargetNode, false, false, 3, null) && ivfTYNl(focusTargetNode2)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean uYRSwDm(FocusTargetNode focusTargetNode) {
        return androidx.compose.ui.node.Lx1jI.uYRSwDm(focusTargetNode).getFocusOwner().yxejkub(null, null);
    }

    public static final FocusTargetNode yxejkub(FocusTargetNode focusTargetNode) {
        FocusTargetNode focusTargetNodeOsx7Pl0E = I1KGSb0S.osx7Pl0E(focusTargetNode);
        if (focusTargetNodeOsx7Pl0E != null) {
            return focusTargetNodeOsx7Pl0E;
        }
        throw new IllegalArgumentException("ActiveParent with no focused child");
    }

    public static final boolean zDWsfFRp(FocusTargetNode focusTargetNode) {
        AfGFIA afGFIAZDWsfFRp = Qq2TyU2J.zDWsfFRp(focusTargetNode);
        try {
            if (afGFIAZDWsfFRp.eLbhX59K) {
                afGFIAZDWsfFRp.dUI84();
            }
            afGFIAZDWsfFRp.osx7Pl0E();
            int i10 = MY3jR.aXYSYCVY[focusTargetNode.j7Fl83().ordinal()];
            boolean z10 = true;
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3 && i10 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    z10 = false;
                } else {
                    focusTargetNode.jG8vLKI(GMtmhHQ.Active);
                    GU39Hcg.eLbhX59K(focusTargetNode);
                }
            }
            afGFIAZDWsfFRp.oZ7qYn();
            return z10;
        } catch (Throwable th2) {
            afGFIAZDWsfFRp.oZ7qYn();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00da  */
    public static final boolean zPJpxWz(FocusTargetNode focusTargetNode) {
        VX4rr vX4rrE13FQ6;
        int i10 = MY3jR.aXYSYCVY[focusTargetNode.j7Fl83().ordinal()];
        boolean zUTIfLNK0 = true;
        if (i10 != 1 && i10 != 2) {
            androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8 = null;
            if (i10 != 3) {
                if (i10 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                int iEszJ2B0a = Db8eU7XV.eszJ2B0a(RedirectTrail.MAX_SERIALIZED_LEN);
                if (!focusTargetNode.wtGiK9b().aaT6EaG()) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8ROicYIrx = focusTargetNode.wtGiK9b().rOicYIrx();
                androidx.compose.ui.node.EY5bX eY5bXUTIfLNK0 = androidx.compose.ui.node.Lx1jI.uTIfLNK0(focusTargetNode);
                loop0: while (eY5bXUTIfLNK0 != null) {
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
                FocusTargetNode focusTargetNode2 = (FocusTargetNode) rfq3aa8;
                if (focusTargetNode2 != null) {
                    GMtmhHQ gMtmhHQJ7Fl83 = focusTargetNode2.j7Fl83();
                    zUTIfLNK0 = uTIfLNK0(focusTargetNode2, focusTargetNode);
                    if (zUTIfLNK0 && gMtmhHQJ7Fl83 != focusTargetNode2.j7Fl83()) {
                        GU39Hcg.eLbhX59K(focusTargetNode2);
                    }
                } else if (!uYRSwDm(focusTargetNode) || !ivfTYNl(focusTargetNode)) {
                    zUTIfLNK0 = false;
                }
            } else if (!aXYSYCVY(focusTargetNode, false, false, 3, null) || !ivfTYNl(focusTargetNode)) {
                zUTIfLNK0 = false;
            }
        }
        if (zUTIfLNK0) {
            GU39Hcg.eLbhX59K(focusTargetNode);
        }
        return zUTIfLNK0;
    }
}
