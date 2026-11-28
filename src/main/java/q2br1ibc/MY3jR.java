package q2br1ibc;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR implements LNd998w {
    public final float eszJ2B0a;

    public MY3jR(float f10) {
        this.eszJ2B0a = f10;
    }

    public float aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MY3jR) && this.eszJ2B0a == ((MY3jR) obj).eszJ2B0a;
    }

    @Override // q2br1ibc.LNd998w
    public float eszJ2B0a(RectF rectF) {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.eszJ2B0a)});
    }
}
