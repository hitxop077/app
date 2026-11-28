package p291jf;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class O5Z56VT6 {
    public final boolean aXYSYCVY;
    public final String eLbhX59K;
    public final boolean eszJ2B0a;
    public final boolean ivfTYNl;
    public final String osx7Pl0E;
    public final boolean zDWsfFRp;

    public O5Z56VT6(boolean z10, boolean z11, String consentCopy, boolean z12, boolean z13, String obConsentType) {
        Intrinsics.checkNotNullParameter(consentCopy, "consentCopy");
        Intrinsics.checkNotNullParameter(obConsentType, "obConsentType");
        this.eszJ2B0a = z10;
        this.aXYSYCVY = z11;
        this.eLbhX59K = consentCopy;
        this.zDWsfFRp = z12;
        this.ivfTYNl = z13;
        this.osx7Pl0E = obConsentType;
    }

    public static /* synthetic */ O5Z56VT6 aXYSYCVY(O5Z56VT6 o5z56vt6, boolean z10, boolean z11, String str, boolean z12, boolean z13, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = o5z56vt6.eszJ2B0a;
        }
        if ((i10 & 2) != 0) {
            z11 = o5z56vt6.aXYSYCVY;
        }
        if ((i10 & 4) != 0) {
            str = o5z56vt6.eLbhX59K;
        }
        if ((i10 & 8) != 0) {
            z12 = o5z56vt6.zDWsfFRp;
        }
        if ((i10 & 16) != 0) {
            z13 = o5z56vt6.ivfTYNl;
        }
        if ((i10 & 32) != 0) {
            str2 = o5z56vt6.osx7Pl0E;
        }
        boolean z14 = z13;
        String str3 = str2;
        return o5z56vt6.eszJ2B0a(z10, z11, str, z12, z14, str3);
    }

    public final boolean dUI84() {
        return this.zDWsfFRp;
    }

    public final String eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O5Z56VT6)) {
            return false;
        }
        O5Z56VT6 o5z56vt6 = (O5Z56VT6) obj;
        return this.eszJ2B0a == o5z56vt6.eszJ2B0a && this.aXYSYCVY == o5z56vt6.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, o5z56vt6.eLbhX59K) && this.zDWsfFRp == o5z56vt6.zDWsfFRp && this.ivfTYNl == o5z56vt6.ivfTYNl && Intrinsics.areEqual(this.osx7Pl0E, o5z56vt6.osx7Pl0E);
    }

    public final O5Z56VT6 eszJ2B0a(boolean z10, boolean z11, String consentCopy, boolean z12, boolean z13, String obConsentType) {
        Intrinsics.checkNotNullParameter(consentCopy, "consentCopy");
        Intrinsics.checkNotNullParameter(obConsentType, "obConsentType");
        return new O5Z56VT6(z10, z11, consentCopy, z12, z13, obConsentType);
    }

    public int hashCode() {
        return (((((((((Boolean.hashCode(this.eszJ2B0a) * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + this.eLbhX59K.hashCode()) * 31) + Boolean.hashCode(this.zDWsfFRp)) * 31) + Boolean.hashCode(this.ivfTYNl)) * 31) + this.osx7Pl0E.hashCode();
    }

    public final String ivfTYNl() {
        return this.osx7Pl0E;
    }

    public final boolean osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return "UserConsentUIModel(isSilentDebEnabled=" + this.eszJ2B0a + ", consentValue=" + this.aXYSYCVY + ", consentCopy=" + this.eLbhX59K + ", isVisible=" + this.zDWsfFRp + ", isConsentBlocking=" + this.ivfTYNl + ", obConsentType=" + this.osx7Pl0E + ")";
    }

    public final boolean zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public /* synthetic */ O5Z56VT6(boolean z10, boolean z11, String str, boolean z12, boolean z13, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, (i10 & 2) != 0 ? false : z11, str, (i10 & 8) != 0 ? true : z12, (i10 & 16) != 0 ? false : z13, (i10 & 32) != 0 ? "" : str2);
    }
}
