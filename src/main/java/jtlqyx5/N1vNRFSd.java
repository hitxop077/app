package jtlqyx5;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import com.google.android.material.progressindicator.CircularProgressIndicatorSpec;
import com.google.android.material.progressindicator.LinearProgressIndicatorSpec;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd extends XbU7b {
    public static final l6kxhbx.RFQ3AA8 nhkrxQ = new MY3jR("indicatorLevel");
    public boolean kEFka3;
    public final l6kxhbx.N1vNRFSd lw3QOa;
    public final W7Cnq5.MY3jR qLTwSRg;
    public W7Cnq5 sRtu3PUY;
    public final l6kxhbx.XbU7b ytgMq;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends l6kxhbx.RFQ3AA8 {
        public MY3jR(String str) {
            super(str);
        }

        @Override // l6kxhbx.RFQ3AA8
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public float eszJ2B0a(N1vNRFSd n1vNRFSd) {
            return n1vNRFSd.eImdmIyv() * 10000.0f;
        }

        @Override // l6kxhbx.RFQ3AA8
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public void aXYSYCVY(N1vNRFSd n1vNRFSd, float f10) {
            n1vNRFSd.eTQUrp(f10 / 10000.0f);
        }
    }

    public N1vNRFSd(Context context, AAnYcst aAnYcst, W7Cnq5 w7Cnq5) {
        super(context, aAnYcst);
        this.kEFka3 = false;
        mK94T(w7Cnq5);
        this.qLTwSRg = new W7Cnq5.MY3jR();
        l6kxhbx.XbU7b xbU7b = new l6kxhbx.XbU7b();
        this.ytgMq = xbU7b;
        xbU7b.zDWsfFRp(1.0f);
        xbU7b.osx7Pl0E(50.0f);
        l6kxhbx.N1vNRFSd n1vNRFSd = new l6kxhbx.N1vNRFSd(this, nhkrxQ);
        this.lw3QOa = n1vNRFSd;
        n1vNRFSd.sMxPLer(xbU7b);
        uYRSwDm(1.0f);
    }

    public static N1vNRFSd bsO5Vo(Context context, CircularProgressIndicatorSpec circularProgressIndicatorSpec, RFQ3AA8 rfq3aa8) {
        return new N1vNRFSd(context, circularProgressIndicatorSpec, rfq3aa8);
    }

    public static N1vNRFSd sMxPLer(Context context, LinearProgressIndicatorSpec linearProgressIndicatorSpec, JQAVH jqavh) {
        return new N1vNRFSd(context, linearProgressIndicatorSpec, jqavh);
    }

    public W7Cnq5 c1pvtY() {
        return this.sRtu3PUY;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect rect = new Rect();
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            canvas.save();
            this.sRtu3PUY.dUI84(canvas, getBounds(), oZ7qYn(), qLLw0g(), zPJpxWz());
            this.bBHqyf.setStyle(Paint.Style.FILL);
            this.bBHqyf.setAntiAlias(true);
            W7Cnq5.MY3jR mY3jR = this.qLTwSRg;
            AAnYcst aAnYcst = this.vo5p9AUA;
            mY3jR.eLbhX59K = aAnYcst.eLbhX59K[0];
            int iAXYSYCVY = aAnYcst.dUI84;
            if (iAXYSYCVY > 0) {
                if (!(this.sRtu3PUY instanceof JQAVH)) {
                    iAXYSYCVY = (int) ((iAXYSYCVY * znp7wap.MY3jR.aXYSYCVY(eImdmIyv(), 0.0f, 0.01f)) / 0.01f);
                }
                this.sRtu3PUY.zDWsfFRp(canvas, this.bBHqyf, eImdmIyv(), 1.0f, this.vo5p9AUA.zDWsfFRp, getAlpha(), iAXYSYCVY);
            } else {
                this.sRtu3PUY.zDWsfFRp(canvas, this.bBHqyf, 0.0f, 1.0f, aAnYcst.zDWsfFRp, getAlpha(), 0);
            }
            this.sRtu3PUY.eLbhX59K(canvas, this.bBHqyf, this.qLTwSRg, getAlpha());
            this.sRtu3PUY.aXYSYCVY(canvas, this.bBHqyf, this.vo5p9AUA.eLbhX59K[0], getAlpha());
            canvas.restore();
        }
    }

    public final float eImdmIyv() {
        return this.qLTwSRg.aXYSYCVY;
    }

    public final void eTQUrp(float f10) {
        this.qLTwSRg.aXYSYCVY = f10;
        invalidateSelf();
    }

    @Override // jtlqyx5.XbU7b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.sRtu3PUY.ivfTYNl();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.sRtu3PUY.osx7Pl0E();
    }

    @Override // jtlqyx5.XbU7b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getOpacity() {
        return super.getOpacity();
    }

    @Override // jtlqyx5.XbU7b, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ boolean isRunning() {
        return super.isRunning();
    }

    @Override // jtlqyx5.XbU7b
    public boolean jAM6dcNA(boolean z10, boolean z11, boolean z12) {
        boolean zJAM6dcNA = super.jAM6dcNA(z10, z11, z12);
        float fEszJ2B0a = this.gmzPK.eszJ2B0a(this.njNibPNp.getContentResolver());
        if (fEszJ2B0a == 0.0f) {
            this.kEFka3 = true;
            return zJAM6dcNA;
        }
        this.kEFka3 = false;
        this.ytgMq.osx7Pl0E(50.0f / fEszJ2B0a);
        return zJAM6dcNA;
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.lw3QOa.c1pvtY();
        eTQUrp(getLevel() / 10000.0f);
    }

    public void mK94T(W7Cnq5 w7Cnq5) {
        this.sRtu3PUY = w7Cnq5;
    }

    public void nyeBEo(float f10) {
        setLevel((int) (f10 * 10000.0f));
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i10) {
        if (this.kEFka3) {
            this.lw3QOa.c1pvtY();
            eTQUrp(i10 / 10000.0f);
            return true;
        }
        this.lw3QOa.uTIfLNK0(eImdmIyv() * 10000.0f);
        this.lw3QOa.rtsRj(i10);
        return true;
    }

    @Override // jtlqyx5.XbU7b
    public /* bridge */ /* synthetic */ boolean qLLw0g() {
        return super.qLLw0g();
    }

    @Override // jtlqyx5.XbU7b
    public /* bridge */ /* synthetic */ boolean rJCQt16(boolean z10, boolean z11, boolean z12) {
        return super.rJCQt16(z10, z11, z12);
    }

    @Override // jtlqyx5.XbU7b
    public /* bridge */ /* synthetic */ boolean rjljd6i() {
        return super.rjljd6i();
    }

    @Override // jtlqyx5.XbU7b
    public /* bridge */ /* synthetic */ boolean rtsRj(j7p73.AAnYcst aAnYcst) {
        return super.rtsRj(aAnYcst);
    }

    @Override // jtlqyx5.XbU7b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAlpha(int i10) {
        super.setAlpha(i10);
    }

    @Override // jtlqyx5.XbU7b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    @Override // jtlqyx5.XbU7b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setVisible(boolean z10, boolean z11) {
        return super.setVisible(z10, z11);
    }

    @Override // jtlqyx5.XbU7b, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void start() {
        super.start();
    }

    @Override // jtlqyx5.XbU7b, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void stop() {
        super.stop();
    }

    @Override // jtlqyx5.XbU7b
    public /* bridge */ /* synthetic */ void uTIfLNK0(j7p73.AAnYcst aAnYcst) {
        super.uTIfLNK0(aAnYcst);
    }

    @Override // jtlqyx5.XbU7b
    public /* bridge */ /* synthetic */ boolean zPJpxWz() {
        return super.zPJpxWz();
    }
}
