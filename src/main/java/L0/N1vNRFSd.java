package L0;

import android.graphics.Point;
import android.graphics.Rect;
import com.google.android.gms.internal.mlkit_vision_text_common.zzf;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class N1vNRFSd {
    public static List aXYSYCVY(zzf zzfVar) {
        double dSin = Math.sin(Math.toRadians(zzfVar.xINpNt2d));
        double dCos = Math.cos(Math.toRadians(zzfVar.xINpNt2d));
        double d10 = zzfVar.njNibPNp;
        double d11 = zzfVar.gmzPK;
        Point point = new Point((int) (d10 + (d11 * dCos)), (int) (((double) zzfVar.vo5p9AUA) + (d11 * dSin)));
        double d12 = point.x;
        int i10 = zzfVar.zYD7SXW6;
        double d13 = ((double) i10) * dSin;
        double d14 = ((double) pointArr[1].y) + (((double) i10) * dCos);
        Point point2 = pointArr[0];
        int i11 = point2.x;
        Point point3 = pointArr[2];
        int i12 = point3.x;
        Point point4 = pointArr[1];
        Point[] pointArr = {new Point(zzfVar.njNibPNp, zzfVar.vo5p9AUA), point, new Point((int) (d12 - d13), (int) d14), new Point(i11 + (i12 - point4.x), point2.y + (point3.y - point4.y))};
        return Arrays.asList(pointArr);
    }

    public static Rect eszJ2B0a(List list) {
        Iterator it2 = list.iterator();
        int iMax = Integer.MIN_VALUE;
        int iMin = Integer.MAX_VALUE;
        int iMin2 = Integer.MAX_VALUE;
        int iMax2 = Integer.MIN_VALUE;
        while (it2.hasNext()) {
            Point point = (Point) it2.next();
            iMin = Math.min(iMin, point.x);
            iMax = Math.max(iMax, point.x);
            iMin2 = Math.min(iMin2, point.y);
            iMax2 = Math.max(iMax2, point.y);
        }
        return new Rect(iMin, iMin2, iMax, iMax2);
    }
}
