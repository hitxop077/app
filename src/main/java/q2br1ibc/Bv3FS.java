package q2br1ibc;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Bv3FS implements LNd998w {
    public final float eszJ2B0a;

    public Bv3FS(float f10) {
        this.eszJ2B0a = f10;
    }

    private static float aXYSYCVY(RectF rectF) {
        return Math.min(rectF.width(), rectF.height());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Bv3FS) && this.eszJ2B0a == ((Bv3FS) obj).eszJ2B0a;
    }

    @Override // q2br1ibc.LNd998w
    public float eszJ2B0a(RectF rectF) {
        return this.eszJ2B0a * aXYSYCVY(rectF);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.eszJ2B0a)});
    }
}
