package androidx.compose.ui.focus;

import androidx.compose.ui.node.Db8eU7XV;
import com.paytm.network.utils.RedirectTrail;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class PGzD6265 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(FocusTargetNode focusTargetNode) {
            return Boolean.valueOf(RNKsLmd.qLLw0g(focusTargetNode));
        }
    }

    public static final boolean aXYSYCVY(IMpOqqn iMpOqqn) {
        int iEszJ2B0a = Db8eU7XV.eszJ2B0a(RedirectTrail.MAX_SERIALIZED_LEN);
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8WtGiK9b = iMpOqqn.wtGiK9b();
        androidx.compose.runtime.collection.AAnYcst aAnYcst = null;
        while (rfq3aa8WtGiK9b != null) {
            if (rfq3aa8WtGiK9b instanceof FocusTargetNode) {
                FocusTargetNode focusTargetNode = (FocusTargetNode) rfq3aa8WtGiK9b;
                return focusTargetNode.mtvoSHYx().c1pvtY() ? RNKsLmd.qLLw0g(focusTargetNode) : UvR31Td.qLLw0g(focusTargetNode, N1vNRFSd.aXYSYCVY.aXYSYCVY(), MY3jR.INSTANCE);
            }
            if ((rfq3aa8WtGiK9b.lRish() & iEszJ2B0a) != 0 && (rfq3aa8WtGiK9b instanceof androidx.compose.ui.node.VVpVRy)) {
                int i10 = 0;
                for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = ((androidx.compose.ui.node.VVpVRy) rfq3aa8WtGiK9b).aJzbOa5L(); rfq3aa8AJzbOa5L != null; rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L()) {
                    if ((rfq3aa8AJzbOa5L.lRish() & iEszJ2B0a) != 0) {
                        i10++;
                        if (i10 == 1) {
                            rfq3aa8WtGiK9b = rfq3aa8AJzbOa5L;
                        } else {
                            if (aAnYcst == null) {
                                aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                            }
                            if (rfq3aa8WtGiK9b != null) {
                                aAnYcst.eLbhX59K(rfq3aa8WtGiK9b);
                                rfq3aa8WtGiK9b = null;
                            }
                            aAnYcst.eLbhX59K(rfq3aa8AJzbOa5L);
                        }
                    }
                }
                if (i10 == 1) {
                }
            }
            rfq3aa8WtGiK9b = androidx.compose.ui.node.Lx1jI.dUI84(aAnYcst);
        }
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
                                FocusTargetNode focusTargetNode2 = (FocusTargetNode) rfq3aa8DUI84;
                                return focusTargetNode2.mtvoSHYx().c1pvtY() ? RNKsLmd.qLLw0g(focusTargetNode2) : UvR31Td.qLLw0g(focusTargetNode2, N1vNRFSd.aXYSYCVY.aXYSYCVY(), MY3jR.INSTANCE);
                            }
                            if ((rfq3aa8DUI84.lRish() & iEszJ2B0a) != 0 && (rfq3aa8DUI84 instanceof androidx.compose.ui.node.VVpVRy)) {
                                int i11 = 0;
                                for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L2 = ((androidx.compose.ui.node.VVpVRy) rfq3aa8DUI84).aJzbOa5L(); rfq3aa8AJzbOa5L2 != null; rfq3aa8AJzbOa5L2 = rfq3aa8AJzbOa5L2.fxjjp3L()) {
                                    if ((rfq3aa8AJzbOa5L2.lRish() & iEszJ2B0a) != 0) {
                                        i11++;
                                        if (i11 == 1) {
                                            rfq3aa8DUI84 = rfq3aa8AJzbOa5L2;
                                        } else {
                                            if (aAnYcst3 == null) {
                                                aAnYcst3 = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                                            }
                                            if (rfq3aa8DUI84 != null) {
                                                aAnYcst3.eLbhX59K(rfq3aa8DUI84);
                                                rfq3aa8DUI84 = null;
                                            }
                                            aAnYcst3.eLbhX59K(rfq3aa8AJzbOa5L2);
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
        return false;
    }

    public static final boolean eszJ2B0a(IMpOqqn iMpOqqn) {
        int iEszJ2B0a = Db8eU7XV.eszJ2B0a(RedirectTrail.MAX_SERIALIZED_LEN);
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8WtGiK9b = iMpOqqn.wtGiK9b();
        androidx.compose.runtime.collection.AAnYcst aAnYcst = null;
        while (rfq3aa8WtGiK9b != null) {
            if (rfq3aa8WtGiK9b instanceof FocusTargetNode) {
                if (RNKsLmd.zDWsfFRp((FocusTargetNode) rfq3aa8WtGiK9b)) {
                    return true;
                }
            } else if ((rfq3aa8WtGiK9b.lRish() & iEszJ2B0a) != 0 && (rfq3aa8WtGiK9b instanceof androidx.compose.ui.node.VVpVRy)) {
                int i10 = 0;
                for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = ((androidx.compose.ui.node.VVpVRy) rfq3aa8WtGiK9b).aJzbOa5L(); rfq3aa8AJzbOa5L != null; rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L()) {
                    if ((rfq3aa8AJzbOa5L.lRish() & iEszJ2B0a) != 0) {
                        i10++;
                        if (i10 == 1) {
                            rfq3aa8WtGiK9b = rfq3aa8AJzbOa5L;
                        } else {
                            if (aAnYcst == null) {
                                aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                            }
                            if (rfq3aa8WtGiK9b != null) {
                                aAnYcst.eLbhX59K(rfq3aa8WtGiK9b);
                                rfq3aa8WtGiK9b = null;
                            }
                            aAnYcst.eLbhX59K(rfq3aa8AJzbOa5L);
                        }
                    }
                }
                if (i10 == 1) {
                }
            }
            rfq3aa8WtGiK9b = androidx.compose.ui.node.Lx1jI.dUI84(aAnYcst);
        }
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
                                if (RNKsLmd.zDWsfFRp((FocusTargetNode) rfq3aa8DUI84)) {
                                    return true;
                                }
                            } else if ((rfq3aa8DUI84.lRish() & iEszJ2B0a) != 0 && (rfq3aa8DUI84 instanceof androidx.compose.ui.node.VVpVRy)) {
                                int i11 = 0;
                                for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L2 = ((androidx.compose.ui.node.VVpVRy) rfq3aa8DUI84).aJzbOa5L(); rfq3aa8AJzbOa5L2 != null; rfq3aa8AJzbOa5L2 = rfq3aa8AJzbOa5L2.fxjjp3L()) {
                                    if ((rfq3aa8AJzbOa5L2.lRish() & iEszJ2B0a) != 0) {
                                        i11++;
                                        if (i11 == 1) {
                                            rfq3aa8DUI84 = rfq3aa8AJzbOa5L2;
                                        } else {
                                            if (aAnYcst3 == null) {
                                                aAnYcst3 = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                                            }
                                            if (rfq3aa8DUI84 != null) {
                                                aAnYcst3.eLbhX59K(rfq3aa8DUI84);
                                                rfq3aa8DUI84 = null;
                                            }
                                            aAnYcst3.eLbhX59K(rfq3aa8AJzbOa5L2);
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
        return false;
    }
}
