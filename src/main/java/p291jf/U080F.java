package p291jf;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class U080F {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final VI3TfJlk eszJ2B0a;
    public final String zDWsfFRp;

    public U080F(VI3TfJlk instrumentUIStyle, String instrumentUIStateLabel, String str, String str2) {
        Intrinsics.checkNotNullParameter(instrumentUIStyle, "instrumentUIStyle");
        Intrinsics.checkNotNullParameter(instrumentUIStateLabel, "instrumentUIStateLabel");
        this.eszJ2B0a = instrumentUIStyle;
        this.aXYSYCVY = instrumentUIStateLabel;
        this.eLbhX59K = str;
        this.zDWsfFRp = str2;
    }

    public static /* synthetic */ U080F aXYSYCVY(U080F u080f, VI3TfJlk vI3TfJlk, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            vI3TfJlk = u080f.eszJ2B0a;
        }
        if ((i10 & 2) != 0) {
            str = u080f.aXYSYCVY;
        }
        if ((i10 & 4) != 0) {
            str2 = u080f.eLbhX59K;
        }
        if ((i10 & 8) != 0) {
            str3 = u080f.zDWsfFRp;
        }
        return u080f.eszJ2B0a(vI3TfJlk, str, str2, str3);
    }

    public final String eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U080F)) {
            return false;
        }
        U080F u080f = (U080F) obj;
        return this.eszJ2B0a == u080f.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, u080f.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, u080f.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, u080f.zDWsfFRp);
    }

    public final U080F eszJ2B0a(VI3TfJlk instrumentUIStyle, String instrumentUIStateLabel, String str, String str2) {
        Intrinsics.checkNotNullParameter(instrumentUIStyle, "instrumentUIStyle");
        Intrinsics.checkNotNullParameter(instrumentUIStateLabel, "instrumentUIStateLabel");
        return new U080F(instrumentUIStyle, instrumentUIStateLabel, str, str2);
    }

    public int hashCode() {
        int iHashCode = ((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31;
        String str = this.eLbhX59K;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.zDWsfFRp;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String ivfTYNl() {
        return this.zDWsfFRp;
    }

    public final VI3TfJlk osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return "InstrumentUIState(instrumentUIStyle=" + this.eszJ2B0a + ", instrumentUIStateLabel=" + this.aXYSYCVY + ", instrumentUIStateLabelPrefix=" + this.eLbhX59K + ", instrumentUIStateType=" + this.zDWsfFRp + ")";
    }

    public final String zDWsfFRp() {
        return this.eLbhX59K;
    }

    public /* synthetic */ U080F(VI3TfJlk vI3TfJlk, String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(vI3TfJlk, str, (i10 & 4) != 0 ? null : str2, str3);
    }
}
