package androidx.compose.ui.draw;

import androidx.collection.AfGFIA;
import androidx.collection.YcaGN;
import androidx.compose.ui.graphics.Uax1Qkb;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class O5Z56VT6 implements Uax1Qkb {
    public Uax1Qkb aXYSYCVY;
    public AfGFIA eszJ2B0a;

    @Override // androidx.compose.ui.graphics.Uax1Qkb
    public void aXYSYCVY(androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8) {
        Uax1Qkb uax1Qkb = this.aXYSYCVY;
        if (uax1Qkb != null) {
            uax1Qkb.aXYSYCVY(rfq3aa8);
        }
    }

    public final Uax1Qkb eLbhX59K() {
        return this.aXYSYCVY;
    }

    @Override // androidx.compose.ui.graphics.Uax1Qkb
    public androidx.compose.ui.graphics.layer.RFQ3AA8 eszJ2B0a() {
        Uax1Qkb uax1Qkb = this.aXYSYCVY;
        if (!(uax1Qkb != null)) {
            hery3p.MY3jR.aXYSYCVY("GraphicsContext not provided");
        }
        androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8EszJ2B0a = uax1Qkb.eszJ2B0a();
        AfGFIA afGFIA = this.eszJ2B0a;
        if (afGFIA == null) {
            this.eszJ2B0a = YcaGN.aXYSYCVY(rfq3aa8EszJ2B0a);
            return rfq3aa8EszJ2B0a;
        }
        afGFIA.ivfTYNl(rfq3aa8EszJ2B0a);
        return rfq3aa8EszJ2B0a;
    }

    public final void ivfTYNl(Uax1Qkb uax1Qkb) {
        zDWsfFRp();
        this.aXYSYCVY = uax1Qkb;
    }

    public final void zDWsfFRp() {
        AfGFIA afGFIA = this.eszJ2B0a;
        if (afGFIA != null) {
            Object[] objArr = afGFIA.eszJ2B0a;
            int i10 = afGFIA.aXYSYCVY;
            for (int i11 = 0; i11 < i10; i11++) {
                aXYSYCVY((androidx.compose.ui.graphics.layer.RFQ3AA8) objArr[i11]);
            }
            afGFIA.osx7Pl0E();
        }
    }
}
