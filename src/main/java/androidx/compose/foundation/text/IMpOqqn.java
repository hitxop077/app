package androidx.compose.foundation.text;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class IMpOqqn {
    public static final MY3jR dUI84 = new MY3jR(null);
    public static final IMpOqqn oZ7qYn = new IMpOqqn(0, null, 0, 0, null, null, null, 127, null);
    public static final IMpOqqn rjljd6i = new IMpOqqn(0, Boolean.FALSE, androidx.compose.ui.text.input.LksRT6.aXYSYCVY.osx7Pl0E(), 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, null, 121, null);
    public final Boolean aXYSYCVY;
    public final int eLbhX59K;
    public final int eszJ2B0a;
    public final Boolean ivfTYNl;
    public final yerx2.N1vNRFSd osx7Pl0E;
    public final int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final IMpOqqn eszJ2B0a() {
            return IMpOqqn.oZ7qYn;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ IMpOqqn(int i10, Boolean bool, int i11, int i12, androidx.compose.ui.text.input.UjGBKKw ujGBKKw, Boolean bool2, yerx2.N1vNRFSd n1vNRFSd, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, bool, i11, i12, ujGBKKw, bool2, n1vNRFSd);
    }

    public static /* synthetic */ IMpOqqn eLbhX59K(IMpOqqn iMpOqqn, int i10, Boolean bool, int i11, int i12, androidx.compose.ui.text.input.UjGBKKw ujGBKKw, Boolean bool2, yerx2.N1vNRFSd n1vNRFSd, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i10 = iMpOqqn.eszJ2B0a;
        }
        if ((i13 & 2) != 0) {
            bool = iMpOqqn.aXYSYCVY;
        }
        if ((i13 & 4) != 0) {
            i11 = iMpOqqn.eLbhX59K;
        }
        if ((i13 & 8) != 0) {
            i12 = iMpOqqn.zDWsfFRp;
        }
        if ((i13 & 16) != 0) {
            iMpOqqn.getClass();
            ujGBKKw = null;
        }
        if ((i13 & 32) != 0) {
            bool2 = null;
        }
        return iMpOqqn.aXYSYCVY(i10, bool, i11, i12, ujGBKKw, bool2, (i13 & 64) != 0 ? null : n1vNRFSd);
    }

    public final IMpOqqn aXYSYCVY(int i10, Boolean bool, int i11, int i12, androidx.compose.ui.text.input.UjGBKKw ujGBKKw, Boolean bool2, yerx2.N1vNRFSd n1vNRFSd) {
        return new IMpOqqn(i10, bool, i11, i12, ujGBKKw, bool2, n1vNRFSd, null);
    }

    public final int dUI84() {
        androidx.compose.ui.text.input.NUIvmoc nUIvmocZPJpxWz = androidx.compose.ui.text.input.NUIvmoc.zPJpxWz(this.zDWsfFRp);
        int iMTWLV = nUIvmocZPJpxWz.mTWLV();
        androidx.compose.ui.text.input.NUIvmoc.MY3jR mY3jR = androidx.compose.ui.text.input.NUIvmoc.aXYSYCVY;
        if (androidx.compose.ui.text.input.NUIvmoc.uTIfLNK0(iMTWLV, mY3jR.rjljd6i())) {
            nUIvmocZPJpxWz = null;
        }
        return nUIvmocZPJpxWz != null ? nUIvmocZPJpxWz.mTWLV() : mY3jR.eszJ2B0a();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IMpOqqn)) {
            return false;
        }
        IMpOqqn iMpOqqn = (IMpOqqn) obj;
        if (!androidx.compose.ui.text.input.H8UuVVi.rjljd6i(this.eszJ2B0a, iMpOqqn.eszJ2B0a) || !Intrinsics.areEqual(this.aXYSYCVY, iMpOqqn.aXYSYCVY) || !androidx.compose.ui.text.input.LksRT6.uYRSwDm(this.eLbhX59K, iMpOqqn.eLbhX59K) || !androidx.compose.ui.text.input.NUIvmoc.uTIfLNK0(this.zDWsfFRp, iMpOqqn.zDWsfFRp)) {
            return false;
        }
        iMpOqqn.getClass();
        return Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.ivfTYNl, iMpOqqn.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, iMpOqqn.osx7Pl0E);
    }

    public int hashCode() {
        int iZPJpxWz = androidx.compose.ui.text.input.H8UuVVi.zPJpxWz(this.eszJ2B0a) * 31;
        Boolean bool = this.aXYSYCVY;
        int iHashCode = (((((iZPJpxWz + (bool != null ? bool.hashCode() : 0)) * 31) + androidx.compose.ui.text.input.LksRT6.yxejkub(this.eLbhX59K)) * 31) + androidx.compose.ui.text.input.NUIvmoc.uYRSwDm(this.zDWsfFRp)) * 961;
        Boolean bool2 = this.ivfTYNl;
        int iHashCode2 = (iHashCode + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        yerx2.N1vNRFSd n1vNRFSd = this.osx7Pl0E;
        return iHashCode2 + (n1vNRFSd != null ? n1vNRFSd.hashCode() : 0);
    }

    public final int ivfTYNl() {
        androidx.compose.ui.text.input.H8UuVVi h8UuVViOsx7Pl0E = androidx.compose.ui.text.input.H8UuVVi.osx7Pl0E(this.eszJ2B0a);
        int iQ1ORKN = h8UuVViOsx7Pl0E.q1ORKN();
        androidx.compose.ui.text.input.H8UuVVi.MY3jR mY3jR = androidx.compose.ui.text.input.H8UuVVi.aXYSYCVY;
        if (androidx.compose.ui.text.input.H8UuVVi.rjljd6i(iQ1ORKN, mY3jR.zDWsfFRp())) {
            h8UuVViOsx7Pl0E = null;
        }
        return h8UuVViOsx7Pl0E != null ? h8UuVViOsx7Pl0E.q1ORKN() : mY3jR.aXYSYCVY();
    }

    public final int oZ7qYn() {
        androidx.compose.ui.text.input.LksRT6 lksRT6QLLw0g = androidx.compose.ui.text.input.LksRT6.qLLw0g(this.eLbhX59K);
        int iRJCQt16 = lksRT6QLLw0g.rJCQt16();
        androidx.compose.ui.text.input.LksRT6.MY3jR mY3jR = androidx.compose.ui.text.input.LksRT6.aXYSYCVY;
        if (androidx.compose.ui.text.input.LksRT6.uYRSwDm(iRJCQt16, mY3jR.rjljd6i())) {
            lksRT6QLLw0g = null;
        }
        return lksRT6QLLw0g != null ? lksRT6QLLw0g.rJCQt16() : mY3jR.oZ7qYn();
    }

    public final yerx2.N1vNRFSd osx7Pl0E() {
        yerx2.N1vNRFSd n1vNRFSd = this.osx7Pl0E;
        return n1vNRFSd == null ? yerx2.N1vNRFSd.gmzPK.aXYSYCVY() : n1vNRFSd;
    }

    public final androidx.compose.ui.text.input.O5Z56VT6 rjljd6i(boolean z10) {
        return new androidx.compose.ui.text.input.O5Z56VT6(z10, ivfTYNl(), zDWsfFRp(), oZ7qYn(), dUI84(), null, osx7Pl0E(), null);
    }

    public String toString() {
        return "KeyboardOptions(capitalization=" + ((Object) androidx.compose.ui.text.input.H8UuVVi.qLLw0g(this.eszJ2B0a)) + ", autoCorrectEnabled=" + this.aXYSYCVY + ", keyboardType=" + ((Object) androidx.compose.ui.text.input.LksRT6.mTWLV(this.eLbhX59K)) + ", imeAction=" + ((Object) androidx.compose.ui.text.input.NUIvmoc.yxejkub(this.zDWsfFRp)) + ", platformImeOptions=" + ((Object) null) + "showKeyboardOnFocus=" + this.ivfTYNl + ", hintLocales=" + this.osx7Pl0E + ')';
    }

    public final boolean zDWsfFRp() {
        Boolean bool = this.aXYSYCVY;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public IMpOqqn(int i10, Boolean bool, int i11, int i12, androidx.compose.ui.text.input.UjGBKKw ujGBKKw, Boolean bool2, yerx2.N1vNRFSd n1vNRFSd) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = bool;
        this.eLbhX59K = i11;
        this.zDWsfFRp = i12;
        this.ivfTYNl = bool2;
        this.osx7Pl0E = n1vNRFSd;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ IMpOqqn(int i10, Boolean bool, int i11, int i12, androidx.compose.ui.text.input.UjGBKKw ujGBKKw, Boolean bool2, yerx2.N1vNRFSd n1vNRFSd, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        int iZDWsfFRp = (i13 & 1) != 0 ? androidx.compose.ui.text.input.H8UuVVi.aXYSYCVY.zDWsfFRp() : i10;
        Boolean bool3 = (i13 & 2) != 0 ? null : bool;
        int iRjljd6i = (i13 & 4) != 0 ? androidx.compose.ui.text.input.LksRT6.aXYSYCVY.rjljd6i() : i11;
        int iRjljd6i2 = (i13 & 8) != 0 ? androidx.compose.ui.text.input.NUIvmoc.aXYSYCVY.rjljd6i() : i12;
        androidx.compose.ui.text.input.UjGBKKw ujGBKKw2 = (i13 & 16) != 0 ? null : ujGBKKw;
        Boolean bool4 = (i13 & 32) != 0 ? null : bool2;
        this(iZDWsfFRp, bool3, iRjljd6i, iRjljd6i2, ujGBKKw2, bool4, (i13 & 64) == 0 ? n1vNRFSd : null, null);
    }
}
