package androidx.compose.ui.graphics.colorspace;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class RFQ3AA8 {
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public final long aXYSYCVY;
    public final int eLbhX59K;
    public final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ RFQ3AA8(String str, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j10, i10);
    }

    public final int aXYSYCVY() {
        return this.eLbhX59K;
    }

    public boolean dUI84() {
        return false;
    }

    public abstract float eLbhX59K(int i10);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
        if (this.eLbhX59K == rfq3aa8.eLbhX59K && Intrinsics.areEqual(this.eszJ2B0a, rfq3aa8.eszJ2B0a)) {
            return AAnYcst.ivfTYNl(this.aXYSYCVY, rfq3aa8.aXYSYCVY);
        }
        return false;
    }

    public final int eszJ2B0a() {
        return AAnYcst.osx7Pl0E(this.aXYSYCVY);
    }

    public int hashCode() {
        return (((this.eszJ2B0a.hashCode() * 31) + AAnYcst.dUI84(this.aXYSYCVY)) * 31) + this.eLbhX59K;
    }

    public final long ivfTYNl() {
        return this.aXYSYCVY;
    }

    public abstract long oZ7qYn(float f10, float f11, float f12);

    public final String osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public abstract float rjljd6i(float f10, float f11, float f12);

    public String toString() {
        return this.eszJ2B0a + " (id=" + this.eLbhX59K + ", model=" + ((Object) AAnYcst.oZ7qYn(this.aXYSYCVY)) + ')';
    }

    public abstract float zDWsfFRp(int i10);

    public abstract long zPJpxWz(float f10, float f11, float f12, float f13, RFQ3AA8 rfq3aa8);

    public RFQ3AA8(String str, long j10, int i10) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = j10;
        this.eLbhX59K = i10;
        if (str.length() == 0) {
            throw new IllegalArgumentException("The name of a color space cannot be null and must contain at least 1 character");
        }
        if (i10 < -1 || i10 > 63) {
            throw new IllegalArgumentException("The id must be between -1 and 63");
        }
    }
}
