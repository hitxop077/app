package M1;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import com.jackpocket.scratchoff.paths.ScratchPathPoint;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MY3jR implements AAnYcst {
    public Path[] njNibPNp = new Path[10];
    public int[] vo5p9AUA = new int[10];
    public final ArrayList gmzPK = new ArrayList();
    public float zYD7SXW6 = 1.0f;

    public static Paint eLbhX59K(int i10) {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(i10 * 2);
        return paint;
    }

    public void aXYSYCVY() {
        synchronized (this.gmzPK) {
            this.njNibPNp = new Path[10];
            this.vo5p9AUA = new int[10];
            this.gmzPK.clear();
        }
    }

    public void dUI84(int i10, float f10, float f11) {
        zDWsfFRp(i10, f10, f11);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x002a A[Catch: all -> 0x0028, TryCatch #0 {all -> 0x0028, blocks: (B:7:0x000a, B:17:0x001a, B:21:0x0037, B:22:0x003f, B:20:0x002a), top: B:26:0x000a }] */
    public void eszJ2B0a(ScratchPathPoint scratchPathPoint) {
        if (10 <= scratchPathPoint.njNibPNp) {
            return;
        }
        synchronized (this.gmzPK) {
            try {
                int i10 = scratchPathPoint.zYD7SXW6;
                if (i10 == 0) {
                    int i11 = scratchPathPoint.njNibPNp;
                    float f10 = scratchPathPoint.vo5p9AUA;
                    float f11 = this.zYD7SXW6;
                    dUI84(i11, f10 * f11, scratchPathPoint.gmzPK * f11);
                } else if (i10 != 1 && i10 != 3) {
                    if (i10 == 5) {
                        int i12 = scratchPathPoint.njNibPNp;
                        float f12 = scratchPathPoint.vo5p9AUA;
                        float f13 = this.zYD7SXW6;
                        dUI84(i12, f12 * f13, scratchPathPoint.gmzPK * f13);
                    } else if (i10 != 6) {
                        int i13 = scratchPathPoint.njNibPNp;
                        float f14 = scratchPathPoint.vo5p9AUA;
                        float f15 = this.zYD7SXW6;
                        oZ7qYn(i13, f14 * f15, scratchPathPoint.gmzPK * f15);
                    }
                }
                this.vo5p9AUA[scratchPathPoint.njNibPNp] = scratchPathPoint.zYD7SXW6;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // M1.AAnYcst
    public void ivfTYNl(Collection collection) {
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            eszJ2B0a((ScratchPathPoint) it2.next());
        }
    }

    public void oZ7qYn(int i10, float f10, float f11) {
        if (6 == this.vo5p9AUA[i10]) {
            zDWsfFRp(i10, f10, f11);
        }
        Path path = this.njNibPNp[i10];
        if (path.isEmpty()) {
            path.moveTo(f10, f11);
        }
        path.lineTo(f10, f11);
    }

    public void osx7Pl0E(Canvas canvas, Paint paint) {
        synchronized (this.gmzPK) {
            try {
                for (Path path : this.gmzPK) {
                    canvas.drawPath(path, paint);
                    path.reset();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public MY3jR rjljd6i(float f10) {
        this.zYD7SXW6 = f10;
        return this;
    }

    public void zDWsfFRp(int i10, float f10, float f11) {
        Path path = new Path();
        path.moveTo(f10, f11);
        this.njNibPNp[i10] = path;
        this.gmzPK.add(path);
    }
}
