package cyb88c;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import hirp4pk.AliKj1I;
import vtiwnr1.Lx1jI;
import vtiwnr1.VI3TfJlk;
import y2bg43qq.Gyx10a;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class LNd998w implements XbU7b {
    public static W7Cnq5 mTWLV = new W7Cnq5();
    public final int aXYSYCVY;
    public final int dUI84;
    public final int eLbhX59K;
    public final Activity eszJ2B0a;
    public final Matrix ivfTYNl;
    public Bitmap oZ7qYn;
    public final String osx7Pl0E;
    public boolean q1ORKN = false;
    public boolean qLLw0g;
    public N1vNRFSd rjljd6i;
    public Runnable uTIfLNK0;
    public boolean uYRSwDm;
    public MY3jR yxejkub;
    public final ImageView.ScaleType zDWsfFRp;
    public String zPJpxWz;

    public LNd998w(Activity activity, int i10, int i11, ImageView.ScaleType scaleType, Matrix matrix, int i12, String str, boolean z10) {
        this.aXYSYCVY = i10;
        this.eLbhX59K = i11;
        this.zDWsfFRp = scaleType;
        this.ivfTYNl = matrix;
        this.eszJ2B0a = activity;
        this.osx7Pl0E = str;
        this.dUI84 = i12;
        this.uYRSwDm = z10;
    }

    public static /* synthetic */ void eLbhX59K(LNd998w lNd998w, Runnable runnable) {
        lNd998w.getClass();
        runnable.run();
        lNd998w.eszJ2B0a.overridePendingTransition(0, 0);
    }

    @Override // cyb88c.XbU7b
    public void aXYSYCVY(final Gyx10a gyx10a, final Lx1jI lx1jI, final Runnable runnable) {
        if (!this.qLLw0g || this.oZ7qYn == null) {
            runnable.run();
        } else {
            if (TextUtils.isEmpty(this.osx7Pl0E)) {
                runnable.run();
                return;
            }
            N1vNRFSd n1vNRFSd = new N1vNRFSd(this.eszJ2B0a, this.oZ7qYn, this.osx7Pl0E, lx1jI, this.zPJpxWz);
            this.rjljd6i = n1vNRFSd;
            n1vNRFSd.oZ7qYn(new N1vNRFSd.AAnYcst() { // from class: cyb88c.AAnYcst
                @Override // cyb88c.N1vNRFSd.AAnYcst
                public final void eszJ2B0a(boolean z10) {
                    this.eszJ2B0a.rjljd6i(gyx10a, z10, runnable, lx1jI);
                }
            });
        }
    }

    public final Bundle dUI84() {
        Bundle bundle = new Bundle();
        bundle.putString("androidx.browser.trusted.KEY_SPLASH_SCREEN_VERSION", "androidx.browser.trusted.category.TrustedWebActivitySplashScreensV1");
        bundle.putInt("androidx.browser.trusted.KEY_SPLASH_SCREEN_FADE_OUT_DURATION", this.dUI84);
        bundle.putInt("androidx.browser.trusted.trusted.KEY_SPLASH_SCREEN_BACKGROUND_COLOR", this.eLbhX59K);
        bundle.putInt("androidx.browser.trusted.KEY_SPLASH_SCREEN_SCALE_TYPE", this.zDWsfFRp.ordinal());
        Matrix matrix = this.ivfTYNl;
        if (matrix != null) {
            float[] fArr = new float[9];
            matrix.getValues(fArr);
            bundle.putFloatArray("androidx.browser.trusted.KEY_SPLASH_SCREEN_TRANSFORMATION_MATRIX", fArr);
        }
        return bundle;
    }

    @Override // cyb88c.XbU7b
    public void eszJ2B0a(String str, Gyx10a gyx10a) {
        this.zPJpxWz = str;
        boolean zEszJ2B0a = VI3TfJlk.eszJ2B0a(this.eszJ2B0a, str, "androidx.browser.trusted.category.TrustedWebActivitySplashScreensV1");
        this.qLLw0g = zEszJ2B0a;
        if (zEszJ2B0a) {
            this.yxejkub = new MY3jR(this.eszJ2B0a, this.eLbhX59K);
            qLLw0g();
            if (this.oZ7qYn != null) {
                ivfTYNl(str, gyx10a);
            }
        }
    }

    public final void ivfTYNl(String str, Gyx10a gyx10a) {
        Integer numAXYSYCVY = mTWLV.aXYSYCVY(this.eszJ2B0a, str, gyx10a);
        if (numAXYSYCVY != null) {
            this.yxejkub.eLbhX59K(numAXYSYCVY.intValue());
        }
        Integer numELbhX59K = mTWLV.eLbhX59K(this.eszJ2B0a, str, gyx10a);
        if (numELbhX59K != null) {
            this.yxejkub.zDWsfFRp(numELbhX59K.intValue());
        }
    }

    public void oZ7qYn() {
        this.q1ORKN = true;
        Runnable runnable = this.uTIfLNK0;
        if (runnable != null) {
            runnable.run();
            this.uTIfLNK0 = null;
        }
    }

    public void osx7Pl0E() {
        N1vNRFSd n1vNRFSd = this.rjljd6i;
        if (n1vNRFSd != null) {
            n1vNRFSd.dUI84();
        }
    }

    public final void qLLw0g() {
        Bitmap bitmapEszJ2B0a = AliKj1I.eszJ2B0a(this.eszJ2B0a, this.aXYSYCVY);
        this.oZ7qYn = bitmapEszJ2B0a;
        if (bitmapEszJ2B0a == null) {
            return;
        }
        ImageView imageView = new ImageView(this.eszJ2B0a);
        imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        imageView.setImageBitmap(this.oZ7qYn);
        imageView.setBackgroundColor(this.eLbhX59K);
        imageView.setScaleType(this.zDWsfFRp);
        if (this.zDWsfFRp == ImageView.ScaleType.MATRIX) {
            imageView.setImageMatrix(this.ivfTYNl);
        }
        this.yxejkub.eszJ2B0a(imageView);
        this.eszJ2B0a.setContentView(this.yxejkub.aXYSYCVY());
    }

    public final void rjljd6i(Gyx10a gyx10a, boolean z10, final Runnable runnable, Lx1jI lx1jI) {
        if (!z10) {
            runnable.run();
            return;
        }
        gyx10a.yxejkub(dUI84());
        Runnable runnable2 = new Runnable() { // from class: cyb88c.RFQ3AA8
            @Override // java.lang.Runnable
            public final void run() {
                LNd998w.eLbhX59K(this.njNibPNp, runnable);
            }
        };
        if (this.uYRSwDm) {
            runnable2.run();
        } else {
            zPJpxWz(runnable2, lx1jI, gyx10a.eLbhX59K());
        }
    }

    public final void zPJpxWz(Runnable runnable, Lx1jI lx1jI, Uri uri) {
        if (this.q1ORKN) {
            runnable.run();
        } else {
            this.uTIfLNK0 = runnable;
            lx1jI.osx7Pl0E(uri, null, null);
        }
    }
}
