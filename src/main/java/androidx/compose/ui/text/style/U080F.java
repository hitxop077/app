package androidx.compose.ui.text.style;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class U080F {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public static final U080F zDWsfFRp = new U080F(1.0f, 0.0f);
    public final float aXYSYCVY;
    public final float eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final U080F eszJ2B0a() {
            return U080F.zDWsfFRp;
        }

        public MY3jR() {
        }
    }

    public U080F(float f10, float f11) {
        this.eszJ2B0a = f10;
        this.aXYSYCVY = f11;
    }

    public final float aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final float eLbhX59K() {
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
        return this.eszJ2B0a == u080f.eszJ2B0a && this.aXYSYCVY == u080f.aXYSYCVY;
    }

    public int hashCode() {
        return (Float.hashCode(this.eszJ2B0a) * 31) + Float.hashCode(this.aXYSYCVY);
    }

    public String toString() {
        return "TextGeometricTransform(scaleX=" + this.eszJ2B0a + ", skewX=" + this.aXYSYCVY + ')';
    }
}
