package androidx.compose.ui.modifier;

import androidx.compose.ui.node.Db8eU7XV;
import androidx.compose.ui.node.EY5bX;
import androidx.compose.ui.node.PNhZ1c;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XbU7b {
    public final PNhZ1c eszJ2B0a;
    public boolean osx7Pl0E;
    public final androidx.compose.runtime.collection.AAnYcst aXYSYCVY = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.node.RFQ3AA8[16], 0);
    public final androidx.compose.runtime.collection.AAnYcst eLbhX59K = new androidx.compose.runtime.collection.AAnYcst(new RFQ3AA8[16], 0);
    public final androidx.compose.runtime.collection.AAnYcst zDWsfFRp = new androidx.compose.runtime.collection.AAnYcst(new EY5bX[16], 0);
    public final androidx.compose.runtime.collection.AAnYcst ivfTYNl = new androidx.compose.runtime.collection.AAnYcst(new RFQ3AA8[16], 0);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m206invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m206invoke() {
            XbU7b.this.ivfTYNl();
        }
    }

    public XbU7b(PNhZ1c pNhZ1c) {
        this.eszJ2B0a = pNhZ1c;
    }

    public final void aXYSYCVY() {
        if (this.osx7Pl0E) {
            return;
        }
        this.osx7Pl0E = true;
        this.eszJ2B0a.sMxPLer(new MY3jR());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public final void eLbhX59K(androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8, RFQ3AA8 rfq3aa9, Set set) {
        int iEszJ2B0a = Db8eU7XV.eszJ2B0a(32);
        if (!rfq3aa8.wtGiK9b().aaT6EaG()) {
            hery3p.MY3jR.aXYSYCVY("visitSubtreeIf called on an unattached node");
        }
        androidx.compose.runtime.collection.AAnYcst aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8Fxjjp3L = rfq3aa8.wtGiK9b().fxjjp3L();
        if (rfq3aa8Fxjjp3L == null) {
            androidx.compose.ui.node.Lx1jI.eLbhX59K(aAnYcst, rfq3aa8.wtGiK9b());
        } else {
            aAnYcst.eLbhX59K(rfq3aa8Fxjjp3L);
        }
        while (aAnYcst.eImdmIyv()) {
            androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa10 = (androidx.compose.ui.JQAVH.RFQ3AA8) aAnYcst.jdF33N(aAnYcst.bsO5Vo() - 1);
            if ((rfq3aa10.zY0gbzI() & iEszJ2B0a) != 0) {
                androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8Fxjjp3L2 = rfq3aa10;
                while (true) {
                    if (rfq3aa8Fxjjp3L2 != null) {
                        if ((rfq3aa8Fxjjp3L2.lRish() & iEszJ2B0a) != 0) {
                            ?? DUI84 = rfq3aa8Fxjjp3L2;
                            ?? aAnYcst2 = 0;
                            while (DUI84 != 0) {
                                if (DUI84 instanceof GU39Hcg) {
                                    GU39Hcg gU39Hcg = (GU39Hcg) DUI84;
                                    if (gU39Hcg instanceof androidx.compose.ui.node.RFQ3AA8) {
                                        androidx.compose.ui.node.RFQ3AA8 rfq3aa11 = (androidx.compose.ui.node.RFQ3AA8) gU39Hcg;
                                        if ((rfq3aa11.mbqfW() instanceof LNd998w) && rfq3aa11.aJzbOa5L().contains(rfq3aa9)) {
                                            set.add(gU39Hcg);
                                        }
                                    }
                                    if (gU39Hcg.bzHsCEa().eszJ2B0a(rfq3aa9)) {
                                        break;
                                    }
                                } else if ((DUI84.lRish() & iEszJ2B0a) != 0 && (DUI84 instanceof androidx.compose.ui.node.VVpVRy)) {
                                    androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = ((androidx.compose.ui.node.VVpVRy) DUI84).aJzbOa5L();
                                    int i10 = 0;
                                    DUI84 = DUI84;
                                    aAnYcst2 = aAnYcst2;
                                    while (rfq3aa8AJzbOa5L != null) {
                                        if ((rfq3aa8AJzbOa5L.lRish() & iEszJ2B0a) != 0) {
                                            i10++;
                                            aAnYcst2 = aAnYcst2;
                                            if (i10 == 1) {
                                                DUI84 = rfq3aa8AJzbOa5L;
                                            } else {
                                                if (aAnYcst2 == 0) {
                                                    aAnYcst2 = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                                                }
                                                if (DUI84 != 0) {
                                                    aAnYcst2.eLbhX59K(DUI84);
                                                    DUI84 = 0;
                                                }
                                                aAnYcst2.eLbhX59K(rfq3aa8AJzbOa5L);
                                            }
                                        }
                                        rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L();
                                        DUI84 = DUI84;
                                        aAnYcst2 = aAnYcst2;
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                DUI84 = androidx.compose.ui.node.Lx1jI.dUI84(aAnYcst2);
                            }
                        }
                        rfq3aa8Fxjjp3L2 = rfq3aa8Fxjjp3L2.fxjjp3L();
                    }
                }
            }
            androidx.compose.ui.node.Lx1jI.eLbhX59K(aAnYcst, rfq3aa10);
        }
    }

    public final void eszJ2B0a(androidx.compose.ui.node.RFQ3AA8 rfq3aa8, RFQ3AA8 rfq3aa9) {
        this.aXYSYCVY.eLbhX59K(rfq3aa8);
        this.eLbhX59K.eLbhX59K(rfq3aa9);
        aXYSYCVY();
    }

    public final void ivfTYNl() {
        int i10 = 0;
        this.osx7Pl0E = false;
        HashSet hashSet = new HashSet();
        androidx.compose.runtime.collection.AAnYcst aAnYcst = this.zDWsfFRp;
        int iBsO5Vo = aAnYcst.bsO5Vo();
        if (iBsO5Vo > 0) {
            Object[] objArrOyaOvpOs = aAnYcst.oyaOvpOs();
            int i11 = 0;
            do {
                EY5bX eY5bX = (EY5bX) objArrOyaOvpOs[i11];
                RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.ivfTYNl.oyaOvpOs()[i11];
                if (eY5bX.e13FQ6().qLLw0g().aaT6EaG()) {
                    eLbhX59K(eY5bX.e13FQ6().qLLw0g(), rfq3aa8, hashSet);
                }
                i11++;
            } while (i11 < iBsO5Vo);
        }
        this.zDWsfFRp.q1ORKN();
        this.ivfTYNl.q1ORKN();
        androidx.compose.runtime.collection.AAnYcst aAnYcst2 = this.aXYSYCVY;
        int iBsO5Vo2 = aAnYcst2.bsO5Vo();
        if (iBsO5Vo2 > 0) {
            Object[] objArrOyaOvpOs2 = aAnYcst2.oyaOvpOs();
            do {
                androidx.compose.ui.node.RFQ3AA8 rfq3aa9 = (androidx.compose.ui.node.RFQ3AA8) objArrOyaOvpOs2[i10];
                RFQ3AA8 rfq3aa10 = (RFQ3AA8) this.eLbhX59K.oyaOvpOs()[i10];
                if (rfq3aa9.aaT6EaG()) {
                    eLbhX59K(rfq3aa9, rfq3aa10, hashSet);
                }
                i10++;
            } while (i10 < iBsO5Vo2);
        }
        this.aXYSYCVY.q1ORKN();
        this.eLbhX59K.q1ORKN();
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            ((androidx.compose.ui.node.RFQ3AA8) it2.next()).xtQACAHT();
        }
    }

    public final void osx7Pl0E(androidx.compose.ui.node.RFQ3AA8 rfq3aa8, RFQ3AA8 rfq3aa9) {
        this.aXYSYCVY.eLbhX59K(rfq3aa8);
        this.eLbhX59K.eLbhX59K(rfq3aa9);
        aXYSYCVY();
    }

    public final void zDWsfFRp(androidx.compose.ui.node.RFQ3AA8 rfq3aa8, RFQ3AA8 rfq3aa9) {
        this.zDWsfFRp.eLbhX59K(androidx.compose.ui.node.Lx1jI.uTIfLNK0(rfq3aa8));
        this.ivfTYNl.eLbhX59K(rfq3aa9);
        aXYSYCVY();
    }
}
