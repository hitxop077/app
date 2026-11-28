package q2br1ibc;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 implements LNd998w {
    public final float eszJ2B0a;

    public RFQ3AA8(float f10) {
        this.eszJ2B0a = f10;
    }

    public static RFQ3AA8 aXYSYCVY(MY3jR mY3jR) {
        return new RFQ3AA8(mY3jR.aXYSYCVY());
    }

    public static float eLbhX59K(RectF rectF) {
        return Math.min(rectF.width() / 2.0f, rectF.height() / 2.0f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RFQ3AA8) && this.eszJ2B0a == ((RFQ3AA8) obj).eszJ2B0a;
    }

    @Override // q2br1ibc.LNd998w
    public float eszJ2B0a(RectF rectF) {
        return Math.min(this.eszJ2B0a, eLbhX59K(rectF));
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.eszJ2B0a)});
    }
}
