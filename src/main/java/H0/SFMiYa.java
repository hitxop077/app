package H0;

import android.graphics.Point;
import android.graphics.Rect;
import com.google.android.gms.internal.mlkit_vision_barcode.zzyb;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class SFMiYa implements G0.MY3jR {
    public final zzyb eszJ2B0a;

    public SFMiYa(zzyb zzybVar) {
        this.eszJ2B0a = zzybVar;
    }

    @Override // G0.MY3jR
    public final Rect aXYSYCVY() {
        Point[] pointArrEgsKh = this.eszJ2B0a.egsKh();
        if (pointArrEgsKh == null) {
            return null;
        }
        int iMax = Integer.MIN_VALUE;
        int iMin = Integer.MAX_VALUE;
        int iMin2 = Integer.MAX_VALUE;
        int iMax2 = Integer.MIN_VALUE;
        for (Point point : pointArrEgsKh) {
            iMin = Math.min(iMin, point.x);
            iMax = Math.max(iMax, point.x);
            iMin2 = Math.min(iMin2, point.y);
            iMax2 = Math.max(iMax2, point.y);
        }
        return new Rect(iMin, iMin2, iMax, iMax2);
    }

    @Override // G0.MY3jR
    public final String eLbhX59K() {
        return this.eszJ2B0a.yxejkub();
    }

    @Override // G0.MY3jR
    public final int eszJ2B0a() {
        return this.eszJ2B0a.q1ORKN();
    }

    @Override // G0.MY3jR
    public final int getFormat() {
        return this.eszJ2B0a.qLLw0g();
    }

    @Override // G0.MY3jR
    public final Point[] zDWsfFRp() {
        return this.eszJ2B0a.egsKh();
    }
}
