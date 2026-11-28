package androidx.compose.ui.modifier;

import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FjjWA4N;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class VVpVRy extends W7Cnq5 {
    public final FjjWA4N aXYSYCVY;
    public final RFQ3AA8 eszJ2B0a;

    public VVpVRy(RFQ3AA8 rfq3aa8) {
        super(null);
        this.eszJ2B0a = rfq3aa8;
        this.aXYSYCVY = AWBQ0Hz.ivfTYNl(null, null, 2, null);
    }

    @Override // androidx.compose.ui.modifier.W7Cnq5
    public Object aXYSYCVY(RFQ3AA8 rfq3aa8) {
        if (!(rfq3aa8 == this.eszJ2B0a)) {
            hery3p.MY3jR.aXYSYCVY("Check failed.");
        }
        Object objZDWsfFRp = zDWsfFRp();
        if (objZDWsfFRp == null) {
            return null;
        }
        return objZDWsfFRp;
    }

    @Override // androidx.compose.ui.modifier.W7Cnq5
    public void eLbhX59K(RFQ3AA8 rfq3aa8, Object obj) {
        if (!(rfq3aa8 == this.eszJ2B0a)) {
            hery3p.MY3jR.aXYSYCVY("Check failed.");
        }
        ivfTYNl(obj);
    }

    @Override // androidx.compose.ui.modifier.W7Cnq5
    public boolean eszJ2B0a(RFQ3AA8 rfq3aa8) {
        return rfq3aa8 == this.eszJ2B0a;
    }

    public final void ivfTYNl(Object obj) {
        this.aXYSYCVY.setValue(obj);
    }

    public final Object zDWsfFRp() {
        return this.aXYSYCVY.getValue();
    }
}
