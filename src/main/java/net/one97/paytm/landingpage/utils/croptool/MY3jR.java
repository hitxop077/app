package net.one97.paytm.landingpage.utils.croptool;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR extends AsyncTask {
    public final Bitmap aXYSYCVY;
    public final int dUI84;
    public final Uri eLbhX59K;
    public final WeakReference eszJ2B0a;
    public final float[] ivfTYNl;
    public final Bitmap.CompressFormat jAM6dcNA;
    public final CropImageView.JQAVH mTWLV;
    public final int oZ7qYn;
    public final int osx7Pl0E;
    public final int q1ORKN;
    public final int qLLw0g;
    public final Uri rJCQt16;
    public final boolean rjljd6i;
    public final int rtsRj;
    public final int uTIfLNK0;
    public final boolean uYRSwDm;
    public final boolean yxejkub;
    public final WeakReference zDWsfFRp;
    public final int zPJpxWz;

    public MY3jR(CropImageView cropImageView, Bitmap bitmap, float[] fArr, int i10, boolean z10, int i11, int i12, int i13, int i14, boolean z11, boolean z12, CropImageView.JQAVH jqavh, Uri uri, Bitmap.CompressFormat compressFormat, int i15) {
        this.eszJ2B0a = new WeakReference(cropImageView);
        this.zDWsfFRp = new WeakReference(cropImageView.getContext().getApplicationContext());
        this.aXYSYCVY = bitmap;
        this.ivfTYNl = fArr;
        this.eLbhX59K = null;
        this.osx7Pl0E = i10;
        this.rjljd6i = z10;
        this.zPJpxWz = i11;
        this.qLLw0g = i12;
        this.q1ORKN = i13;
        this.uTIfLNK0 = i14;
        this.uYRSwDm = z11;
        this.yxejkub = z12;
        this.mTWLV = jqavh;
        this.rJCQt16 = uri;
        this.jAM6dcNA = compressFormat;
        this.rtsRj = i15;
        this.dUI84 = 0;
        this.oZ7qYn = 0;
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(C1645MY3jR c1645MY3jR) {
        CropImageView cropImageView;
        if (c1645MY3jR != null) {
            if (!isCancelled() && (cropImageView = (CropImageView) this.eszJ2B0a.get()) != null) {
                cropImageView.uTIfLNK0(c1645MY3jR);
                return;
            }
            Bitmap bitmap = c1645MY3jR.eszJ2B0a;
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public C1645MY3jR doInBackground(Void... voidArr) {
        RFQ3AA8.MY3jR mY3jRDUI84;
        try {
            if (isCancelled()) {
                return null;
            }
            if (this.eLbhX59K != null) {
                mY3jRDUI84 = RFQ3AA8.zDWsfFRp((Context) this.zDWsfFRp.get(), this.eLbhX59K, this.ivfTYNl, this.osx7Pl0E, this.dUI84, this.oZ7qYn, this.rjljd6i, this.zPJpxWz, this.qLLw0g, this.q1ORKN, this.uTIfLNK0, this.uYRSwDm, this.yxejkub);
            } else {
                Bitmap bitmap = this.aXYSYCVY;
                if (bitmap == null) {
                    return new C1645MY3jR((Bitmap) null, 1);
                }
                mY3jRDUI84 = RFQ3AA8.dUI84(bitmap, this.ivfTYNl, this.osx7Pl0E, this.rjljd6i, this.zPJpxWz, this.qLLw0g, this.uYRSwDm, this.yxejkub);
            }
            Bitmap bitmapMK94T = RFQ3AA8.mK94T(mY3jRDUI84.eszJ2B0a, this.q1ORKN, this.uTIfLNK0, this.mTWLV);
            if (this.rJCQt16 == null) {
                return new C1645MY3jR(bitmapMK94T, mY3jRDUI84.aXYSYCVY);
            }
            RFQ3AA8.jdF33N((Context) this.zDWsfFRp.get(), bitmapMK94T, this.rJCQt16, this.jAM6dcNA, this.rtsRj);
            if (bitmapMK94T != null) {
                bitmapMK94T.recycle();
            }
            return new C1645MY3jR(this.rJCQt16, mY3jRDUI84.aXYSYCVY);
        } catch (Exception e10) {
            return new C1645MY3jR(e10, this.rJCQt16 != null);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.landingpage.utils.croptool.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1645MY3jR {
        public final Uri aXYSYCVY;
        public final Exception eLbhX59K;
        public final Bitmap eszJ2B0a;
        public final int ivfTYNl;
        public final boolean zDWsfFRp;

        public C1645MY3jR(Bitmap bitmap, int i10) {
            this.eszJ2B0a = bitmap;
            this.aXYSYCVY = null;
            this.eLbhX59K = null;
            this.zDWsfFRp = false;
            this.ivfTYNl = i10;
        }

        public C1645MY3jR(Uri uri, int i10) {
            this.eszJ2B0a = null;
            this.aXYSYCVY = uri;
            this.eLbhX59K = null;
            this.zDWsfFRp = true;
            this.ivfTYNl = i10;
        }

        public C1645MY3jR(Exception exc, boolean z10) {
            this.eszJ2B0a = null;
            this.aXYSYCVY = null;
            this.eLbhX59K = exc;
            this.zDWsfFRp = z10;
            this.ivfTYNl = 1;
        }
    }

    public MY3jR(CropImageView cropImageView, Uri uri, float[] fArr, int i10, int i11, int i12, boolean z10, int i13, int i14, int i15, int i16, boolean z11, boolean z12, CropImageView.JQAVH jqavh, Uri uri2, Bitmap.CompressFormat compressFormat, int i17) {
        this.eszJ2B0a = new WeakReference(cropImageView);
        this.zDWsfFRp = new WeakReference(cropImageView.getContext().getApplicationContext());
        this.eLbhX59K = uri;
        this.ivfTYNl = fArr;
        this.osx7Pl0E = i10;
        this.rjljd6i = z10;
        this.zPJpxWz = i13;
        this.qLLw0g = i14;
        this.dUI84 = i11;
        this.oZ7qYn = i12;
        this.q1ORKN = i15;
        this.uTIfLNK0 = i16;
        this.uYRSwDm = z11;
        this.yxejkub = z12;
        this.mTWLV = jqavh;
        this.rJCQt16 = uri2;
        this.jAM6dcNA = compressFormat;
        this.rtsRj = i17;
        this.aXYSYCVY = null;
    }
}
