package androidx.compose.ui.text.input;

import com.google.android.exoplayer2.WRf.SMGb;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class O5Z56VT6 {
    public static final MY3jR dUI84 = new MY3jR(null);
    public static final O5Z56VT6 oZ7qYn = new O5Z56VT6(false, 0, false, 0, 0, null, null, 127, null);
    public final int aXYSYCVY;
    public final boolean eLbhX59K;
    public final boolean eszJ2B0a;
    public final int ivfTYNl;
    public final yerx2.N1vNRFSd osx7Pl0E;
    public final int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final O5Z56VT6 eszJ2B0a() {
            return O5Z56VT6.oZ7qYn;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ O5Z56VT6(boolean z10, int i10, boolean z11, int i11, int i12, UjGBKKw ujGBKKw, yerx2.N1vNRFSd n1vNRFSd, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, i10, z11, i11, i12, ujGBKKw, n1vNRFSd);
    }

    public final boolean aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final UjGBKKw dUI84() {
        return null;
    }

    public final int eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O5Z56VT6)) {
            return false;
        }
        O5Z56VT6 o5z56vt6 = (O5Z56VT6) obj;
        if (this.eszJ2B0a != o5z56vt6.eszJ2B0a || !H8UuVVi.rjljd6i(this.aXYSYCVY, o5z56vt6.aXYSYCVY) || this.eLbhX59K != o5z56vt6.eLbhX59K || !LksRT6.uYRSwDm(this.zDWsfFRp, o5z56vt6.zDWsfFRp) || !NUIvmoc.uTIfLNK0(this.ivfTYNl, o5z56vt6.ivfTYNl)) {
            return false;
        }
        o5z56vt6.getClass();
        return Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.osx7Pl0E, o5z56vt6.osx7Pl0E);
    }

    public int hashCode() {
        return (((((((((Boolean.hashCode(this.eszJ2B0a) * 31) + H8UuVVi.zPJpxWz(this.aXYSYCVY)) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + LksRT6.yxejkub(this.zDWsfFRp)) * 31) + NUIvmoc.uYRSwDm(this.ivfTYNl)) * 961) + this.osx7Pl0E.hashCode();
    }

    public final int ivfTYNl() {
        return this.ivfTYNl;
    }

    public final boolean oZ7qYn() {
        return this.eszJ2B0a;
    }

    public final int osx7Pl0E() {
        return this.zDWsfFRp;
    }

    public final yerx2.N1vNRFSd zDWsfFRp() {
        return this.osx7Pl0E;
    }

    public O5Z56VT6(boolean z10, int i10, boolean z11, int i11, int i12, UjGBKKw ujGBKKw, yerx2.N1vNRFSd n1vNRFSd) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = i10;
        this.eLbhX59K = z11;
        this.zDWsfFRp = i11;
        this.ivfTYNl = i12;
        this.osx7Pl0E = n1vNRFSd;
    }

    public String toString() {
        return "ImeOptions(singleLine=" + this.eszJ2B0a + ", capitalization=" + ((Object) H8UuVVi.qLLw0g(this.aXYSYCVY)) + ", autoCorrect=" + this.eLbhX59K + ", keyboardType=" + ((Object) LksRT6.mTWLV(this.zDWsfFRp)) + SMGb.apkmryR + ((Object) NUIvmoc.yxejkub(this.ivfTYNl)) + ", platformImeOptions=" + ((Object) null) + ", hintLocales=" + this.osx7Pl0E + ')';
    }

    public /* synthetic */ O5Z56VT6(boolean z10, int i10, boolean z11, int i11, int i12, UjGBKKw ujGBKKw, yerx2.N1vNRFSd n1vNRFSd, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? false : z10, (i13 & 2) != 0 ? H8UuVVi.aXYSYCVY.aXYSYCVY() : i10, (i13 & 4) != 0 ? true : z11, (i13 & 8) != 0 ? LksRT6.aXYSYCVY.oZ7qYn() : i11, (i13 & 16) != 0 ? NUIvmoc.aXYSYCVY.eszJ2B0a() : i12, (i13 & 32) != 0 ? null : ujGBKKw, (i13 & 64) != 0 ? yerx2.N1vNRFSd.gmzPK.aXYSYCVY() : n1vNRFSd, null);
    }
}
