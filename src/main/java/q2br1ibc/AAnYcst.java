package q2br1ibc;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst implements LNd998w {
    public final float aXYSYCVY;
    public final LNd998w eszJ2B0a;

    public AAnYcst(float f10, LNd998w lNd998w) {
        while (lNd998w instanceof AAnYcst) {
            lNd998w = ((AAnYcst) lNd998w).eszJ2B0a;
            f10 += ((AAnYcst) lNd998w).aXYSYCVY;
        }
        this.eszJ2B0a = lNd998w;
        this.aXYSYCVY = f10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return this.eszJ2B0a.equals(aAnYcst.eszJ2B0a) && this.aXYSYCVY == aAnYcst.aXYSYCVY;
    }

    @Override // q2br1ibc.LNd998w
    public float eszJ2B0a(RectF rectF) {
        return Math.max(0.0f, this.eszJ2B0a.eszJ2B0a(rectF) + this.aXYSYCVY);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.eszJ2B0a, Float.valueOf(this.aXYSYCVY)});
    }
}
