package androidx.compose.ui.text.font;

import android.content.Context;
import android.graphics.Typeface;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Bv3FS extends MY3jR {
    public final ZKBAd ivfTYNl;
    public final int osx7Pl0E;
    public final String zDWsfFRp;

    public /* synthetic */ Bv3FS(String str, ZKBAd zKBAd, int i10, GMtmhHQ gMtmhHQ, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, zKBAd, i10, gMtmhHQ);
    }

    @Override // androidx.compose.ui.text.font.U080F
    public ZKBAd aXYSYCVY() {
        return this.ivfTYNl;
    }

    @Override // androidx.compose.ui.text.font.U080F
    public int eLbhX59K() {
        return this.osx7Pl0E;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Bv3FS)) {
            return false;
        }
        Bv3FS bv3FS = (Bv3FS) obj;
        return Lx1jI.aXYSYCVY(this.zDWsfFRp, bv3FS.zDWsfFRp) && Intrinsics.areEqual(aXYSYCVY(), bv3FS.aXYSYCVY()) && IMpOqqn.osx7Pl0E(eLbhX59K(), bv3FS.eLbhX59K()) && Intrinsics.areEqual(ivfTYNl(), bv3FS.ivfTYNl());
    }

    public int hashCode() {
        return (((((Lx1jI.eLbhX59K(this.zDWsfFRp) * 31) + aXYSYCVY().hashCode()) * 31) + IMpOqqn.dUI84(eLbhX59K())) * 31) + ivfTYNl().hashCode();
    }

    public final Typeface osx7Pl0E(Context context) {
        return FsJiNjAN.eszJ2B0a().eLbhX59K(this.zDWsfFRp, aXYSYCVY(), eLbhX59K(), ivfTYNl(), context);
    }

    public String toString() {
        return "Font(familyName=\"" + ((Object) Lx1jI.zDWsfFRp(this.zDWsfFRp)) + "\", weight=" + aXYSYCVY() + ", style=" + ((Object) IMpOqqn.oZ7qYn(eLbhX59K())) + ')';
    }

    public Bv3FS(String str, ZKBAd zKBAd, int i10, GMtmhHQ gMtmhHQ) {
        super(LksRT6.eszJ2B0a.eLbhX59K(), UjGBKKw.eszJ2B0a, gMtmhHQ, null);
        this.zDWsfFRp = str;
        this.ivfTYNl = zKBAd;
        this.osx7Pl0E = i10;
    }
}
