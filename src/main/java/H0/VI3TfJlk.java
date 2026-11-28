package H0;

import android.graphics.Point;
import android.graphics.Rect;
import com.google.android.gms.internal.mlkit_vision_barcode.zzu;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VI3TfJlk implements G0.MY3jR {
    public final zzu eszJ2B0a;

    public VI3TfJlk(zzu zzuVar) {
        this.eszJ2B0a = zzuVar;
    }

    @Override // G0.MY3jR
    public final Rect aXYSYCVY() {
        zzu zzuVar = this.eszJ2B0a;
        if (zzuVar.xINpNt2d == null) {
            return null;
        }
        int i10 = 0;
        int iMax = Integer.MIN_VALUE;
        int iMin = Integer.MAX_VALUE;
        int iMin2 = Integer.MAX_VALUE;
        int iMax2 = Integer.MIN_VALUE;
        while (true) {
            Point[] pointArr = zzuVar.xINpNt2d;
            if (i10 >= pointArr.length) {
                return new Rect(iMin, iMin2, iMax, iMax2);
            }
            Point point = pointArr[i10];
            iMin = Math.min(iMin, point.x);
            iMax = Math.max(iMax, point.x);
            iMin2 = Math.min(iMin2, point.y);
            iMax2 = Math.max(iMax2, point.y);
            i10++;
        }
    }

    @Override // G0.MY3jR
    public final String eLbhX59K() {
        return this.eszJ2B0a.vo5p9AUA;
    }

    @Override // G0.MY3jR
    public final int eszJ2B0a() {
        return this.eszJ2B0a.zYD7SXW6;
    }

    @Override // G0.MY3jR
    public final int getFormat() {
        return this.eszJ2B0a.njNibPNp;
    }

    @Override // G0.MY3jR
    public final Point[] zDWsfFRp() {
        return this.eszJ2B0a.xINpNt2d;
    }
}
