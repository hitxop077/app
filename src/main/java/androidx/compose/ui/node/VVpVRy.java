package androidx.compose.ui.node;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class VVpVRy extends androidx.compose.ui.JQAVH.RFQ3AA8 {
    public androidx.compose.ui.JQAVH.RFQ3AA8 cOkM2;
    public final int xnFvJEz = TPlO3.dUI84(this);

    public final androidx.compose.ui.JQAVH.RFQ3AA8 aJzbOa5L() {
        return this.cOkM2;
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public void cS1hSU() {
        super.cS1hSU();
        for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = aJzbOa5L(); rfq3aa8AJzbOa5L != null; rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L()) {
            rfq3aa8AJzbOa5L.mnnFu(xaBTL6e());
            if (!rfq3aa8AJzbOa5L.aaT6EaG()) {
                rfq3aa8AJzbOa5L.cS1hSU();
            }
        }
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public void gUh8W() {
        for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = aJzbOa5L(); rfq3aa8AJzbOa5L != null; rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L()) {
            rfq3aa8AJzbOa5L.gUh8W();
        }
        super.gUh8W();
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public void hOufK() {
        for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = aJzbOa5L(); rfq3aa8AJzbOa5L != null; rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L()) {
            rfq3aa8AJzbOa5L.hOufK();
        }
        super.hOufK();
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public void kYt7w() {
        super.kYt7w();
        for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = aJzbOa5L(); rfq3aa8AJzbOa5L != null; rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L()) {
            rfq3aa8AJzbOa5L.kYt7w();
        }
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public void kwniG(androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8) {
        super.kwniG(rfq3aa8);
        for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = aJzbOa5L(); rfq3aa8AJzbOa5L != null; rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L()) {
            rfq3aa8AJzbOa5L.kwniG(rfq3aa8);
        }
    }

    public final JQAVH mbqfW(JQAVH jqavh) {
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8WtGiK9b = jqavh.wtGiK9b();
        if (rfq3aa8WtGiK9b != jqavh) {
            androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8 = jqavh instanceof androidx.compose.ui.JQAVH.RFQ3AA8 ? (androidx.compose.ui.JQAVH.RFQ3AA8) jqavh : null;
            androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8ROicYIrx = rfq3aa8 != null ? rfq3aa8.rOicYIrx() : null;
            if (rfq3aa8WtGiK9b == wtGiK9b() && Intrinsics.areEqual(rfq3aa8ROicYIrx, this)) {
                return jqavh;
            }
            throw new IllegalStateException("Cannot delegate to an already delegated node");
        }
        if (rfq3aa8WtGiK9b.aaT6EaG()) {
            hery3p.MY3jR.aXYSYCVY("Cannot delegate to an already attached node");
        }
        rfq3aa8WtGiK9b.kwniG(wtGiK9b());
        int iLRish = lRish();
        int iOZ7qYn = TPlO3.oZ7qYn(rfq3aa8WtGiK9b);
        rfq3aa8WtGiK9b.o8XBpFs(iOZ7qYn);
        mtvoSHYx(iOZ7qYn, rfq3aa8WtGiK9b);
        rfq3aa8WtGiK9b.eeGvX4e(this.cOkM2);
        this.cOkM2 = rfq3aa8WtGiK9b;
        rfq3aa8WtGiK9b.ouycaSm(this);
        ytuWpJ(lRish() | iOZ7qYn, false);
        if (aaT6EaG()) {
            if ((iOZ7qYn & Db8eU7XV.eszJ2B0a(2)) == 0 || (iLRish & Db8eU7XV.eszJ2B0a(2)) != 0) {
                mnnFu(xaBTL6e());
            } else {
                VX4rr vX4rrE13FQ6 = Lx1jI.uTIfLNK0(this).e13FQ6();
                wtGiK9b().mnnFu(null);
                vX4rrE13FQ6.jdF33N();
            }
            rfq3aa8WtGiK9b.cS1hSU();
            rfq3aa8WtGiK9b.gUh8W();
            TPlO3.eszJ2B0a(rfq3aa8WtGiK9b);
        }
        return jqavh;
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public void mnnFu(DrXCNOo9 drXCNOo9) {
        super.mnnFu(drXCNOo9);
        for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = aJzbOa5L(); rfq3aa8AJzbOa5L != null; rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L()) {
            rfq3aa8AJzbOa5L.mnnFu(drXCNOo9);
        }
    }

    public final void mpAwBV(JQAVH jqavh) {
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8 = null;
        for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8Fxjjp3L = this.cOkM2; rfq3aa8Fxjjp3L != null; rfq3aa8Fxjjp3L = rfq3aa8Fxjjp3L.fxjjp3L()) {
            if (rfq3aa8Fxjjp3L == jqavh) {
                if (rfq3aa8Fxjjp3L.aaT6EaG()) {
                    TPlO3.zDWsfFRp(rfq3aa8Fxjjp3L);
                    rfq3aa8Fxjjp3L.kYt7w();
                    rfq3aa8Fxjjp3L.hOufK();
                }
                rfq3aa8Fxjjp3L.kwniG(rfq3aa8Fxjjp3L);
                rfq3aa8Fxjjp3L.eGN7m5(0);
                if (rfq3aa8 == null) {
                    this.cOkM2 = rfq3aa8Fxjjp3L.fxjjp3L();
                } else {
                    rfq3aa8.eeGvX4e(rfq3aa8Fxjjp3L.fxjjp3L());
                }
                rfq3aa8Fxjjp3L.eeGvX4e(null);
                rfq3aa8Fxjjp3L.ouycaSm(null);
                int iLRish = lRish();
                int iOZ7qYn = TPlO3.oZ7qYn(this);
                ytuWpJ(iOZ7qYn, true);
                if (aaT6EaG() && (iLRish & Db8eU7XV.eszJ2B0a(2)) != 0 && (Db8eU7XV.eszJ2B0a(2) & iOZ7qYn) == 0) {
                    VX4rr vX4rrE13FQ6 = Lx1jI.uTIfLNK0(this).e13FQ6();
                    wtGiK9b().mnnFu(null);
                    vX4rrE13FQ6.jdF33N();
                    return;
                }
                return;
            }
            rfq3aa8 = rfq3aa8Fxjjp3L;
        }
        throw new IllegalStateException(("Could not find delegate: " + jqavh).toString());
    }

    public final void mtvoSHYx(int i10, androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8) {
        int iLRish = lRish();
        if ((i10 & Db8eU7XV.eszJ2B0a(2)) == 0 || (Db8eU7XV.eszJ2B0a(2) & iLRish) == 0 || (this instanceof PGzD6265)) {
            return;
        }
        hery3p.MY3jR.aXYSYCVY("Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: " + this + "\nDelegate Node: " + rfq3aa8);
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public void rJZoEBN() {
        super.rJZoEBN();
        for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = aJzbOa5L(); rfq3aa8AJzbOa5L != null; rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L()) {
            rfq3aa8AJzbOa5L.rJZoEBN();
        }
    }

    public final int ygu2r() {
        return this.xnFvJEz;
    }

    public final void ytuWpJ(int i10, boolean z10) {
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8Fxjjp3L;
        int iLRish = lRish();
        o8XBpFs(i10);
        if (iLRish != i10) {
            if (Lx1jI.osx7Pl0E(this)) {
                eGN7m5(i10);
            }
            if (aaT6EaG()) {
                androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8WtGiK9b = wtGiK9b();
                androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8ROicYIrx = this;
                while (rfq3aa8ROicYIrx != null) {
                    i10 |= rfq3aa8ROicYIrx.lRish();
                    rfq3aa8ROicYIrx.o8XBpFs(i10);
                    if (rfq3aa8ROicYIrx == rfq3aa8WtGiK9b) {
                        break;
                    } else {
                        rfq3aa8ROicYIrx = rfq3aa8ROicYIrx.rOicYIrx();
                    }
                }
                if (z10 && rfq3aa8ROicYIrx == rfq3aa8WtGiK9b) {
                    i10 = TPlO3.oZ7qYn(rfq3aa8WtGiK9b);
                    rfq3aa8WtGiK9b.o8XBpFs(i10);
                }
                int iZY0gbzI = i10 | ((rfq3aa8ROicYIrx == null || (rfq3aa8Fxjjp3L = rfq3aa8ROicYIrx.fxjjp3L()) == null) ? 0 : rfq3aa8Fxjjp3L.zY0gbzI());
                while (rfq3aa8ROicYIrx != null) {
                    iZY0gbzI |= rfq3aa8ROicYIrx.lRish();
                    rfq3aa8ROicYIrx.eGN7m5(iZY0gbzI);
                    rfq3aa8ROicYIrx = rfq3aa8ROicYIrx.rOicYIrx();
                }
            }
        }
    }
}
