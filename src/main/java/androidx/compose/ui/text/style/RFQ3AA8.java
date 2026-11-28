package androidx.compose.ui.text.style;

import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.BcXKTU;
import androidx.compose.ui.graphics.O4dWSEah;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 implements SFMiYa {
    public final O4dWSEah aXYSYCVY;
    public final float eLbhX59K;

    public RFQ3AA8(O4dWSEah o4dWSEah, float f10) {
        this.aXYSYCVY = o4dWSEah;
        this.eLbhX59K = f10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RFQ3AA8)) {
            return false;
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
        return Intrinsics.areEqual(this.aXYSYCVY, rfq3aa8.aXYSYCVY) && Float.compare(this.eLbhX59K, rfq3aa8.eLbhX59K) == 0;
    }

    @Override // androidx.compose.ui.text.style.SFMiYa
    public float eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        return (this.aXYSYCVY.hashCode() * 31) + Float.hashCode(this.eLbhX59K);
    }

    @Override // androidx.compose.ui.text.style.SFMiYa
    public BcXKTU ivfTYNl() {
        return this.aXYSYCVY;
    }

    public final O4dWSEah osx7Pl0E() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "BrushStyle(value=" + this.aXYSYCVY + ", alpha=" + this.eLbhX59K + ')';
    }

    @Override // androidx.compose.ui.text.style.SFMiYa
    public long zDWsfFRp() {
        return ANa7XE.aXYSYCVY.osx7Pl0E();
    }
}
