package androidx.compose.ui.text.font;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Kuh1mAB7 implements U080F {
    public final ZKBAd aXYSYCVY;
    public final int eLbhX59K;
    public final int eszJ2B0a;
    public final int ivfTYNl;
    public final GMtmhHQ zDWsfFRp;

    public /* synthetic */ Kuh1mAB7(int i10, ZKBAd zKBAd, int i11, GMtmhHQ gMtmhHQ, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, zKBAd, i11, gMtmhHQ, i12);
    }

    @Override // androidx.compose.ui.text.font.U080F
    public ZKBAd aXYSYCVY() {
        return this.aXYSYCVY;
    }

    @Override // androidx.compose.ui.text.font.U080F
    public int eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Kuh1mAB7)) {
            return false;
        }
        Kuh1mAB7 kuh1mAB7 = (Kuh1mAB7) obj;
        return this.eszJ2B0a == kuh1mAB7.eszJ2B0a && Intrinsics.areEqual(aXYSYCVY(), kuh1mAB7.aXYSYCVY()) && IMpOqqn.osx7Pl0E(eLbhX59K(), kuh1mAB7.eLbhX59K()) && Intrinsics.areEqual(this.zDWsfFRp, kuh1mAB7.zDWsfFRp) && LksRT6.ivfTYNl(eszJ2B0a(), kuh1mAB7.eszJ2B0a());
    }

    @Override // androidx.compose.ui.text.font.U080F
    public int eszJ2B0a() {
        return this.ivfTYNl;
    }

    public int hashCode() {
        return (((((((this.eszJ2B0a * 31) + aXYSYCVY().hashCode()) * 31) + IMpOqqn.dUI84(eLbhX59K())) * 31) + LksRT6.osx7Pl0E(eszJ2B0a())) * 31) + this.zDWsfFRp.hashCode();
    }

    public final GMtmhHQ ivfTYNl() {
        return this.zDWsfFRp;
    }

    public String toString() {
        return "ResourceFont(resId=" + this.eszJ2B0a + ", weight=" + aXYSYCVY() + ", style=" + ((Object) IMpOqqn.oZ7qYn(eLbhX59K())) + ", loadingStrategy=" + ((Object) LksRT6.dUI84(eszJ2B0a())) + ')';
    }

    public final int zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public Kuh1mAB7(int i10, ZKBAd zKBAd, int i11, GMtmhHQ gMtmhHQ, int i12) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = zKBAd;
        this.eLbhX59K = i11;
        this.zDWsfFRp = gMtmhHQ;
        this.ivfTYNl = i12;
    }
}
