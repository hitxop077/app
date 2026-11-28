package androidx.compose.ui.node;

import androidx.compose.ui.graphics.Uax1Qkb;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Lx1jI {
    public static final androidx.compose.ui.JQAVH.RFQ3AA8 dUI84(androidx.compose.runtime.collection.AAnYcst aAnYcst) {
        if (aAnYcst == null || aAnYcst.c1pvtY()) {
            return null;
        }
        return (androidx.compose.ui.JQAVH.RFQ3AA8) aAnYcst.jdF33N(aAnYcst.bsO5Vo() - 1);
    }

    public static final void eLbhX59K(androidx.compose.runtime.collection.AAnYcst aAnYcst, androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8) {
        androidx.compose.runtime.collection.AAnYcst aAnYcstCNOKsX = uTIfLNK0(rfq3aa8).cNOKsX();
        int iBsO5Vo = aAnYcstCNOKsX.bsO5Vo();
        if (iBsO5Vo > 0) {
            int i10 = iBsO5Vo - 1;
            Object[] objArrOyaOvpOs = aAnYcstCNOKsX.oyaOvpOs();
            do {
                aAnYcst.eLbhX59K(((EY5bX) objArrOyaOvpOs[i10]).e13FQ6().qLLw0g());
                i10--;
            } while (i10 >= 0);
        }
    }

    public static final boolean ivfTYNl(JQAVH jqavh, int i10) {
        return (jqavh.wtGiK9b().zY0gbzI() & i10) != 0;
    }

    public static final DrXCNOo9 oZ7qYn(JQAVH jqavh, int i10) {
        DrXCNOo9 drXCNOo9XaBTL6e = jqavh.wtGiK9b().xaBTL6e();
        Intrinsics.checkNotNull(drXCNOo9XaBTL6e);
        if (drXCNOo9XaBTL6e.yFlnvGrD() != jqavh || !TPlO3.rjljd6i(i10)) {
            return drXCNOo9XaBTL6e;
        }
        DrXCNOo9 drXCNOo9RoOlr = drXCNOo9XaBTL6e.roOlr();
        Intrinsics.checkNotNull(drXCNOo9RoOlr);
        return drXCNOo9RoOlr;
    }

    public static final boolean osx7Pl0E(JQAVH jqavh) {
        return jqavh.wtGiK9b() == jqavh;
    }

    public static final fxz8mb.AXWzg4r q1ORKN(JQAVH jqavh) {
        return uTIfLNK0(jqavh).getLayoutDirection();
    }

    public static final androidx.compose.ui.layout.Jg4Z0Io9 qLLw0g(JQAVH jqavh) {
        if (!jqavh.wtGiK9b().aaT6EaG()) {
            hery3p.MY3jR.aXYSYCVY("Cannot get LayoutCoordinates, Modifier.Node is not attached.");
        }
        androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9IH2Sq1o7 = oZ7qYn(jqavh, Db8eU7XV.eszJ2B0a(2)).iH2Sq1o7();
        if (!jg4Z0Io9IH2Sq1o7.oyaOvpOs()) {
            hery3p.MY3jR.aXYSYCVY("LayoutCoordinates is not attached.");
        }
        return jg4Z0Io9IH2Sq1o7;
    }

    public static final fxz8mb.LNd998w rjljd6i(JQAVH jqavh) {
        return uTIfLNK0(jqavh).ydGaB1bU();
    }

    public static final EY5bX uTIfLNK0(JQAVH jqavh) {
        DrXCNOo9 drXCNOo9XaBTL6e = jqavh.wtGiK9b().xaBTL6e();
        if (drXCNOo9XaBTL6e != null) {
            return drXCNOo9XaBTL6e.jwHWK();
        }
        hery3p.MY3jR.eLbhX59K("Cannot obtain node coordinator. Is the Modifier.Node attached?");
        throw new KotlinNothingValueException();
    }

    public static final PNhZ1c uYRSwDm(JQAVH jqavh) {
        PNhZ1c pNhZ1cIQPti = uTIfLNK0(jqavh).iQPti();
        if (pNhZ1cIQPti != null) {
            return pNhZ1cIQPti;
        }
        hery3p.MY3jR.eLbhX59K("This node does not have an owner.");
        throw new KotlinNothingValueException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final PGzD6265 zDWsfFRp(androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8) {
        if ((Db8eU7XV.eszJ2B0a(2) & rfq3aa8.lRish()) != 0) {
            if (rfq3aa8 instanceof PGzD6265) {
                return (PGzD6265) rfq3aa8;
            }
            if (rfq3aa8 instanceof VVpVRy) {
                androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = ((VVpVRy) rfq3aa8).aJzbOa5L();
                while (rfq3aa8AJzbOa5L != 0) {
                    if (rfq3aa8AJzbOa5L instanceof PGzD6265) {
                        return (PGzD6265) rfq3aa8AJzbOa5L;
                    }
                    rfq3aa8AJzbOa5L = (!(rfq3aa8AJzbOa5L instanceof VVpVRy) || (Db8eU7XV.eszJ2B0a(2) & rfq3aa8AJzbOa5L.lRish()) == 0) ? rfq3aa8AJzbOa5L.fxjjp3L() : ((VVpVRy) rfq3aa8AJzbOa5L).aJzbOa5L();
                }
            }
        }
        return null;
    }

    public static final Uax1Qkb zPJpxWz(JQAVH jqavh) {
        return uYRSwDm(jqavh).getGraphicsContext();
    }
}
