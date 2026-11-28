package androidx.compose.ui.focus;

import androidx.compose.ui.node.Db8eU7XV;
import com.paytm.network.utils.RedirectTrail;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LksRT6 {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final LksRT6 eLbhX59K = new LksRT6();
    public static final LksRT6 zDWsfFRp = new LksRT6();
    public final androidx.compose.runtime.collection.AAnYcst eszJ2B0a = new androidx.compose.runtime.collection.AAnYcst(new IMpOqqn[16], 0);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        public static final AAnYcst INSTANCE = new AAnYcst();

        public AAnYcst() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(FocusTargetNode focusTargetNode) {
            return Boolean.valueOf(RNKsLmd.qLLw0g(focusTargetNode));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final LksRT6 aXYSYCVY() {
            return LksRT6.eLbhX59K;
        }

        public final LksRT6 eszJ2B0a() {
            return LksRT6.zDWsfFRp;
        }

        public MY3jR() {
        }
    }

    public final void dUI84() {
        zDWsfFRp();
    }

    public final boolean eLbhX59K(Function1 function1) {
        MY3jR mY3jR = aXYSYCVY;
        if (this == mY3jR.aXYSYCVY()) {
            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
        }
        if (this == mY3jR.eszJ2B0a()) {
            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
        }
        if (!this.eszJ2B0a.eImdmIyv()) {
            throw new IllegalStateException("\n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
        }
        androidx.compose.runtime.collection.AAnYcst aAnYcst = this.eszJ2B0a;
        int iBsO5Vo = aAnYcst.bsO5Vo();
        if (iBsO5Vo <= 0) {
            return false;
        }
        Object[] objArrOyaOvpOs = aAnYcst.oyaOvpOs();
        int i10 = 0;
        boolean z10 = false;
        do {
            IMpOqqn iMpOqqn = (IMpOqqn) objArrOyaOvpOs[i10];
            int iEszJ2B0a = Db8eU7XV.eszJ2B0a(RedirectTrail.MAX_SERIALIZED_LEN);
            if (!iMpOqqn.wtGiK9b().aaT6EaG()) {
                throw new IllegalStateException("visitChildren called on an unattached node");
            }
            androidx.compose.runtime.collection.AAnYcst aAnYcst2 = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
            androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8Fxjjp3L = iMpOqqn.wtGiK9b().fxjjp3L();
            if (rfq3aa8Fxjjp3L == null) {
                androidx.compose.ui.node.Lx1jI.eLbhX59K(aAnYcst2, iMpOqqn.wtGiK9b());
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
                                    if (focusTargetNode.mtvoSHYx().c1pvtY() ? ((Boolean) function1.invoke(focusTargetNode)).booleanValue() : UvR31Td.qLLw0g(focusTargetNode, N1vNRFSd.aXYSYCVY.aXYSYCVY(), function1)) {
                                        z10 = true;
                                        break;
                                    }
                                } else if (((rfq3aa8DUI84.lRish() & iEszJ2B0a) != 0) && (rfq3aa8DUI84 instanceof androidx.compose.ui.node.VVpVRy)) {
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
            i10++;
        } while (i10 < iBsO5Vo);
        return z10;
    }

    public final boolean ivfTYNl() {
        if (!this.eszJ2B0a.eImdmIyv()) {
            throw new IllegalStateException("\n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
        }
        androidx.compose.runtime.collection.AAnYcst aAnYcst = this.eszJ2B0a;
        int iBsO5Vo = aAnYcst.bsO5Vo();
        if (iBsO5Vo > 0) {
            Object[] objArrOyaOvpOs = aAnYcst.oyaOvpOs();
            int i10 = 0;
            while (!PGzD6265.eszJ2B0a((IMpOqqn) objArrOyaOvpOs[i10])) {
                i10++;
                if (i10 >= iBsO5Vo) {
                }
            }
            return true;
        }
        return false;
    }

    public final androidx.compose.runtime.collection.AAnYcst osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public final boolean zDWsfFRp() {
        return eLbhX59K(AAnYcst.INSTANCE);
    }
}
