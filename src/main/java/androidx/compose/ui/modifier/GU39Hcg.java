package androidx.compose.ui.modifier;

import androidx.compose.ui.node.Db8eU7XV;
import androidx.compose.ui.node.EY5bX;
import androidx.compose.ui.node.VX4rr;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface GU39Hcg extends Lx1jI, androidx.compose.ui.node.JQAVH {
    default W7Cnq5 bzHsCEa() {
        return AAnYcst.eszJ2B0a;
    }

    default void jAMNa31d(RFQ3AA8 rfq3aa8, Object obj) {
        if (!(bzHsCEa() != AAnYcst.eszJ2B0a)) {
            hery3p.MY3jR.eszJ2B0a("In order to provide locals you must override providedValues: ModifierLocalMap");
        }
        if (!bzHsCEa().eszJ2B0a(rfq3aa8)) {
            hery3p.MY3jR.eszJ2B0a("Any provided key must be initially provided in the overridden providedValues: ModifierLocalMap property. Key " + rfq3aa8 + " was not found.");
        }
        bzHsCEa().eLbhX59K(rfq3aa8, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v6 */
    @Override // androidx.compose.ui.modifier.Lx1jI
    default Object yxejkub(RFQ3AA8 rfq3aa8) {
        VX4rr vX4rrE13FQ6;
        if (!wtGiK9b().aaT6EaG()) {
            hery3p.MY3jR.eszJ2B0a("ModifierLocal accessed from an unattached node");
        }
        int iEszJ2B0a = Db8eU7XV.eszJ2B0a(32);
        if (!wtGiK9b().aaT6EaG()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8ROicYIrx = wtGiK9b().rOicYIrx();
        EY5bX eY5bXUTIfLNK0 = androidx.compose.ui.node.Lx1jI.uTIfLNK0(this);
        while (eY5bXUTIfLNK0 != null) {
            if ((eY5bXUTIfLNK0.e13FQ6().qLLw0g().zY0gbzI() & iEszJ2B0a) != 0) {
                while (rfq3aa8ROicYIrx != null) {
                    if ((rfq3aa8ROicYIrx.lRish() & iEszJ2B0a) != 0) {
                        ?? DUI84 = rfq3aa8ROicYIrx;
                        ?? aAnYcst = 0;
                        while (DUI84 != 0) {
                            if (DUI84 instanceof GU39Hcg) {
                                GU39Hcg gU39Hcg = (GU39Hcg) DUI84;
                                if (gU39Hcg.bzHsCEa().eszJ2B0a(rfq3aa8)) {
                                    return gU39Hcg.bzHsCEa().aXYSYCVY(rfq3aa8);
                                }
                            } else if ((DUI84.lRish() & iEszJ2B0a) != 0 && (DUI84 instanceof androidx.compose.ui.node.VVpVRy)) {
                                androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = ((androidx.compose.ui.node.VVpVRy) DUI84).aJzbOa5L();
                                int i10 = 0;
                                DUI84 = DUI84;
                                aAnYcst = aAnYcst;
                                while (rfq3aa8AJzbOa5L != null) {
                                    if ((rfq3aa8AJzbOa5L.lRish() & iEszJ2B0a) != 0) {
                                        i10++;
                                        aAnYcst = aAnYcst;
                                        if (i10 == 1) {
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
                                if (i10 == 1) {
                                }
                            }
                            DUI84 = androidx.compose.ui.node.Lx1jI.dUI84(aAnYcst);
                        }
                    }
                    rfq3aa8ROicYIrx = rfq3aa8ROicYIrx.rOicYIrx();
                }
            }
            eY5bXUTIfLNK0 = eY5bXUTIfLNK0.rCZ0V();
            rfq3aa8ROicYIrx = (eY5bXUTIfLNK0 == null || (vX4rrE13FQ6 = eY5bXUTIfLNK0.e13FQ6()) == null) ? null : vX4rrE13FQ6.mTWLV();
        }
        return rfq3aa8.eszJ2B0a().invoke();
    }
}
