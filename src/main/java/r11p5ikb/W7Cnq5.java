package r11p5ikb;

import androidx.compose.ui.graphics.OKFkKs;
import fu36n3.Bv3FS;
import fu36n3.HicDZW;
import fu36n3.SFMiYa;
import fxz8mb.AXWzg4r;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class W7Cnq5 extends MY3jR {
    public W7Cnq5(AAnYcst aAnYcst, AAnYcst aAnYcst2, AAnYcst aAnYcst3, AAnYcst aAnYcst4) {
        super(aAnYcst, aAnYcst2, aAnYcst3, aAnYcst4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W7Cnq5)) {
            return false;
        }
        W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
        return Intrinsics.areEqual(rjljd6i(), w7Cnq5.rjljd6i()) && Intrinsics.areEqual(oZ7qYn(), w7Cnq5.oZ7qYn()) && Intrinsics.areEqual(osx7Pl0E(), w7Cnq5.osx7Pl0E()) && Intrinsics.areEqual(dUI84(), w7Cnq5.dUI84());
    }

    public int hashCode() {
        return (((((rjljd6i().hashCode() * 31) + oZ7qYn().hashCode()) * 31) + osx7Pl0E().hashCode()) * 31) + dUI84().hashCode();
    }

    @Override // r11p5ikb.MY3jR
    public OKFkKs ivfTYNl(long j10, float f10, float f11, float f12, float f13, AXWzg4r aXWzg4r) {
        if (f10 + f11 + f12 + f13 == 0.0f) {
            return new OKFkKs.AAnYcst(SFMiYa.eLbhX59K(j10));
        }
        HicDZW hicDZWELbhX59K = SFMiYa.eLbhX59K(j10);
        AXWzg4r aXWzg4r2 = AXWzg4r.Ltr;
        return new OKFkKs.RFQ3AA8(Bv3FS.eLbhX59K(hicDZWELbhX59K, fu36n3.AAnYcst.aXYSYCVY(aXWzg4r == aXWzg4r2 ? f10 : f11, 0.0f, 2, null), fu36n3.AAnYcst.aXYSYCVY(aXWzg4r == aXWzg4r2 ? f11 : f10, 0.0f, 2, null), fu36n3.AAnYcst.aXYSYCVY(aXWzg4r == aXWzg4r2 ? f12 : f13, 0.0f, 2, null), fu36n3.AAnYcst.aXYSYCVY(aXWzg4r == aXWzg4r2 ? f13 : f12, 0.0f, 2, null)));
    }

    public String toString() {
        return "RoundedCornerShape(topStart = " + rjljd6i() + ", topEnd = " + oZ7qYn() + ", bottomEnd = " + osx7Pl0E() + ", bottomStart = " + dUI84() + ')';
    }

    @Override // r11p5ikb.MY3jR
    /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
    public W7Cnq5 eLbhX59K(AAnYcst aAnYcst, AAnYcst aAnYcst2, AAnYcst aAnYcst3, AAnYcst aAnYcst4) {
        return new W7Cnq5(aAnYcst, aAnYcst2, aAnYcst3, aAnYcst4);
    }
}
