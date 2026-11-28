package androidx.compose.ui.focus;

import androidx.compose.ui.node.Db8eU7XV;
import androidx.compose.ui.node.VX4rr;
import com.paytm.network.utils.RedirectTrail;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class GU39Hcg {

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[GMtmhHQ.values().length];
            try {
                iArr[GMtmhHQ.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GMtmhHQ.ActiveParent.ordinal()] = 2;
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

    public static final void aXYSYCVY(W7Cnq5 w7Cnq5) {
        androidx.compose.ui.node.Lx1jI.uYRSwDm(w7Cnq5).getFocusOwner().oZ7qYn(w7Cnq5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r5v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v5 */
    public static final void eLbhX59K(FocusTargetNode focusTargetNode) {
        VX4rr vX4rrE13FQ6;
        int iEszJ2B0a = Db8eU7XV.eszJ2B0a(4096);
        int iEszJ2B0a2 = Db8eU7XV.eszJ2B0a(RedirectTrail.MAX_SERIALIZED_LEN);
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8WtGiK9b = focusTargetNode.wtGiK9b();
        int i10 = iEszJ2B0a | iEszJ2B0a2;
        if (!focusTargetNode.wtGiK9b().aaT6EaG()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8WtGiK9b2 = focusTargetNode.wtGiK9b();
        androidx.compose.ui.node.EY5bX eY5bXUTIfLNK0 = androidx.compose.ui.node.Lx1jI.uTIfLNK0(focusTargetNode);
        while (eY5bXUTIfLNK0 != null) {
            if ((eY5bXUTIfLNK0.e13FQ6().qLLw0g().zY0gbzI() & i10) != 0) {
                while (rfq3aa8WtGiK9b2 != null) {
                    if ((rfq3aa8WtGiK9b2.lRish() & i10) != 0) {
                        if (rfq3aa8WtGiK9b2 != rfq3aa8WtGiK9b && (rfq3aa8WtGiK9b2.lRish() & iEszJ2B0a2) != 0) {
                            return;
                        }
                        if ((rfq3aa8WtGiK9b2.lRish() & iEszJ2B0a) != 0) {
                            ?? DUI84 = rfq3aa8WtGiK9b2;
                            ?? aAnYcst = 0;
                            while (DUI84 != 0) {
                                if (DUI84 instanceof W7Cnq5) {
                                    W7Cnq5 w7Cnq5 = (W7Cnq5) DUI84;
                                    w7Cnq5.o2Yc6s8(eszJ2B0a(w7Cnq5));
                                } else if ((DUI84.lRish() & iEszJ2B0a) != 0 && (DUI84 instanceof androidx.compose.ui.node.VVpVRy)) {
                                    androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = ((androidx.compose.ui.node.VVpVRy) DUI84).aJzbOa5L();
                                    int i11 = 0;
                                    DUI84 = DUI84;
                                    aAnYcst = aAnYcst;
                                    while (rfq3aa8AJzbOa5L != null) {
                                        if ((rfq3aa8AJzbOa5L.lRish() & iEszJ2B0a) != 0) {
                                            i11++;
                                            aAnYcst = aAnYcst;
                                            if (i11 == 1) {
                                                DUI84 = rfq3aa8AJzbOa5L;
                                            } else {
                                                if (aAnYcst == 0) {
                                                    aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                                                }
                                                if (DUI84 != 0) {
                                                    aAnYcst.eLbhX59K(DUI84);
                                                    DUI84 = 0;
                                                }
                                                aAnYcst.eLbhX59K(rfq3aa8AJzbOa5L);
                                            }
                                        }
                                        rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L();
                                        DUI84 = DUI84;
                                        aAnYcst = aAnYcst;
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                DUI84 = androidx.compose.ui.node.Lx1jI.dUI84(aAnYcst);
                            }
                        }
                    }
                    rfq3aa8WtGiK9b2 = rfq3aa8WtGiK9b2.rOicYIrx();
                }
            }
            eY5bXUTIfLNK0 = eY5bXUTIfLNK0.rCZ0V();
            rfq3aa8WtGiK9b2 = (eY5bXUTIfLNK0 == null || (vX4rrE13FQ6 = eY5bXUTIfLNK0.e13FQ6()) == null) ? null : vX4rrE13FQ6.mTWLV();
        }
    }

    public static final ItX6BnZf eszJ2B0a(W7Cnq5 w7Cnq5) {
        int iEszJ2B0a = Db8eU7XV.eszJ2B0a(RedirectTrail.MAX_SERIALIZED_LEN);
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8WtGiK9b = w7Cnq5.wtGiK9b();
        androidx.compose.runtime.collection.AAnYcst aAnYcst = null;
        while (rfq3aa8WtGiK9b != null) {
            if (rfq3aa8WtGiK9b instanceof FocusTargetNode) {
                GMtmhHQ gMtmhHQJ7Fl83 = ((FocusTargetNode) rfq3aa8WtGiK9b).j7Fl83();
                int i10 = MY3jR.eszJ2B0a[gMtmhHQJ7Fl83.ordinal()];
                if (i10 == 1 || i10 == 2 || i10 == 3) {
                    return gMtmhHQJ7Fl83;
                }
            } else if ((rfq3aa8WtGiK9b.lRish() & iEszJ2B0a) != 0 && (rfq3aa8WtGiK9b instanceof androidx.compose.ui.node.VVpVRy)) {
                int i11 = 0;
                for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = ((androidx.compose.ui.node.VVpVRy) rfq3aa8WtGiK9b).aJzbOa5L(); rfq3aa8AJzbOa5L != null; rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L()) {
                    if ((rfq3aa8AJzbOa5L.lRish() & iEszJ2B0a) != 0) {
                        i11++;
                        if (i11 == 1) {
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
                if (i11 == 1) {
                }
            }
            rfq3aa8WtGiK9b = androidx.compose.ui.node.Lx1jI.dUI84(aAnYcst);
        }
        if (!w7Cnq5.wtGiK9b().aaT6EaG()) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        androidx.compose.runtime.collection.AAnYcst aAnYcst2 = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8Fxjjp3L = w7Cnq5.wtGiK9b().fxjjp3L();
        if (rfq3aa8Fxjjp3L == null) {
            androidx.compose.ui.node.Lx1jI.eLbhX59K(aAnYcst2, w7Cnq5.wtGiK9b());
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
                                GMtmhHQ gMtmhHQJ7Fl84 = ((FocusTargetNode) rfq3aa8DUI84).j7Fl83();
                                int i12 = MY3jR.eszJ2B0a[gMtmhHQJ7Fl84.ordinal()];
                                if (i12 == 1 || i12 == 2 || i12 == 3) {
                                    return gMtmhHQJ7Fl84;
                                }
                            } else if ((rfq3aa8DUI84.lRish() & iEszJ2B0a) != 0 && (rfq3aa8DUI84 instanceof androidx.compose.ui.node.VVpVRy)) {
                                int i13 = 0;
                                for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L2 = ((androidx.compose.ui.node.VVpVRy) rfq3aa8DUI84).aJzbOa5L(); rfq3aa8AJzbOa5L2 != null; rfq3aa8AJzbOa5L2 = rfq3aa8AJzbOa5L2.fxjjp3L()) {
                                    if ((rfq3aa8AJzbOa5L2.lRish() & iEszJ2B0a) != 0) {
                                        i13++;
                                        if (i13 == 1) {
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
                                if (i13 == 1) {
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
        return GMtmhHQ.Inactive;
    }
}
