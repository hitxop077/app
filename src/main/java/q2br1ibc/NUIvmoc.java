package q2br1ibc;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class NUIvmoc {
    public SFMiYa eLbhX59K;
    public boolean eszJ2B0a = false;
    public boolean aXYSYCVY = false;
    public RectF zDWsfFRp = new RectF();
    public final Path ivfTYNl = new Path();

    public static NUIvmoc eszJ2B0a(View view) {
        return Build.VERSION.SDK_INT >= 33 ? new AXWzg4r(view) : new O5Z56VT6(view);
    }

    public abstract void aXYSYCVY(View view);

    public void dUI84(View view, SFMiYa sFMiYa) {
        this.eLbhX59K = sFMiYa;
        qLLw0g();
        aXYSYCVY(view);
    }

    public boolean eLbhX59K() {
        return this.eszJ2B0a;
    }

    public void ivfTYNl(Canvas canvas, wbuavrfk.MY3jR.InterfaceC2314MY3jR interfaceC2314MY3jR) {
        if (!zPJpxWz() || this.ivfTYNl.isEmpty()) {
            interfaceC2314MY3jR.eszJ2B0a(canvas);
            return;
        }
        canvas.save();
        canvas.clipPath(this.ivfTYNl);
        interfaceC2314MY3jR.eszJ2B0a(canvas);
        canvas.restore();
    }

    public void oZ7qYn(View view, boolean z10) {
        if (z10 != this.eszJ2B0a) {
            this.eszJ2B0a = z10;
            aXYSYCVY(view);
        }
    }

    public void osx7Pl0E(View view, RectF rectF) {
        this.zDWsfFRp = rectF;
        qLLw0g();
        aXYSYCVY(view);
    }

    public final void qLLw0g() {
        if (!zDWsfFRp() || this.eLbhX59K == null) {
            return;
        }
        U080F.qLLw0g().zDWsfFRp(this.eLbhX59K, 1.0f, this.zDWsfFRp, this.ivfTYNl);
    }

    public void rjljd6i(View view, boolean z10) {
        this.aXYSYCVY = z10;
        aXYSYCVY(view);
    }

    public final boolean zDWsfFRp() {
        RectF rectF = this.zDWsfFRp;
        return rectF.left <= rectF.right && rectF.top <= rectF.bottom;
    }

    public abstract boolean zPJpxWz();
}
