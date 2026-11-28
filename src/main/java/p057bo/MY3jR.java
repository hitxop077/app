package p057bo;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class MY3jR {
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final int eszJ2B0a;
    public final AAnYcst ivfTYNl;
    public final String osx7Pl0E;
    public boolean zDWsfFRp;

    public MY3jR(int i10, int i11, int i12, boolean z10, AAnYcst type, String selectedBank) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(selectedBank, "selectedBank");
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        this.eLbhX59K = i12;
        this.zDWsfFRp = z10;
        this.ivfTYNl = type;
        this.osx7Pl0E = selectedBank;
    }

    public final int aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final void dUI84(boolean z10) {
        this.zDWsfFRp = z10;
    }

    public final int eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return this.eszJ2B0a == mY3jR.eszJ2B0a && this.aXYSYCVY == mY3jR.aXYSYCVY && this.eLbhX59K == mY3jR.eLbhX59K && this.zDWsfFRp == mY3jR.zDWsfFRp && this.ivfTYNl == mY3jR.ivfTYNl && Intrinsics.areEqual(this.osx7Pl0E, mY3jR.osx7Pl0E);
    }

    public final int eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.eszJ2B0a) * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + Integer.hashCode(this.eLbhX59K)) * 31) + Boolean.hashCode(this.zDWsfFRp)) * 31) + this.ivfTYNl.hashCode()) * 31) + this.osx7Pl0E.hashCode();
    }

    public final String ivfTYNl() {
        return this.osx7Pl0E;
    }

    public final AAnYcst osx7Pl0E() {
        return this.ivfTYNl;
    }

    public String toString() {
        return "OptionData(optionTitle=" + this.eszJ2B0a + ", description=" + this.aXYSYCVY + ", image=" + this.eLbhX59K + ", selected=" + this.zDWsfFRp + ", type=" + this.ivfTYNl + ", selectedBank=" + this.osx7Pl0E + ")";
    }

    public final boolean zDWsfFRp() {
        return this.zDWsfFRp;
    }

    public /* synthetic */ MY3jR(int i10, int i11, int i12, boolean z10, AAnYcst aAnYcst, String str, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, i12, (i13 & 8) != 0 ? false : z10, aAnYcst, str);
    }
}
