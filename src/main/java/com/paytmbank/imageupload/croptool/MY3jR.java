package com.paytmbank.imageupload.croptool;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class MY3jR extends AsyncTask {
    public final Bitmap aXYSYCVY;
    public final int dUI84;
    public final Uri eLbhX59K;
    public final WeakReference eszJ2B0a;
    public final float[] ivfTYNl;
    public final Bitmap.CompressFormat jAM6dcNA;
    public final PBCropImageView.HicDZW mTWLV;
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
    public final Context zDWsfFRp;
    public final int zPJpxWz;

    public MY3jR(PBCropImageView pBCropImageView, Bitmap bitmap, float[] fArr, int i10, boolean z10, int i11, int i12, int i13, int i14, boolean z11, boolean z12, PBCropImageView.HicDZW hicDZW, Uri uri, Bitmap.CompressFormat compressFormat, int i15) {
        this.eszJ2B0a = new WeakReference(pBCropImageView);
        this.zDWsfFRp = pBCropImageView.getContext();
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
        this.mTWLV = hicDZW;
        this.rJCQt16 = uri;
        this.jAM6dcNA = compressFormat;
        this.rtsRj = i15;
        this.dUI84 = 0;
        this.oZ7qYn = 0;
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(C1270MY3jR c1270MY3jR) {
        PBCropImageView pBCropImageView;
        if (c1270MY3jR != null) {
            if (!isCancelled() && (pBCropImageView = (PBCropImageView) this.eszJ2B0a.get()) != null) {
                pBCropImageView.rjljd6i(c1270MY3jR);
                return;
            }
            Bitmap bitmap = c1270MY3jR.eszJ2B0a;
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public C1270MY3jR doInBackground(Void... voidArr) {
        RFQ3AA8.MY3jR mY3jRJAM6dcNA;
        try {
            if (isCancelled()) {
                return null;
            }
            Uri uri = this.eLbhX59K;
            if (uri != null) {
                mY3jRJAM6dcNA = RFQ3AA8.yxejkub(this.zDWsfFRp, uri, this.ivfTYNl, this.osx7Pl0E, this.dUI84, this.oZ7qYn, this.rjljd6i, this.zPJpxWz, this.qLLw0g, this.q1ORKN, this.uTIfLNK0, this.uYRSwDm, this.yxejkub);
            } else {
                Bitmap bitmap = this.aXYSYCVY;
                if (bitmap == null) {
                    return new C1270MY3jR((Bitmap) null, 1);
                }
                mY3jRJAM6dcNA = RFQ3AA8.jAM6dcNA(bitmap, this.ivfTYNl, this.osx7Pl0E, this.rjljd6i, this.zPJpxWz, this.qLLw0g, this.uYRSwDm, this.yxejkub);
            }
            Bitmap bitmapOsx7Pl0E = RFQ3AA8.osx7Pl0E(mY3jRJAM6dcNA.eszJ2B0a, this.q1ORKN, this.uTIfLNK0, this.mTWLV);
            Uri uri2 = this.rJCQt16;
            if (uri2 == null) {
                return new C1270MY3jR(bitmapOsx7Pl0E, mY3jRJAM6dcNA.aXYSYCVY);
            }
            RFQ3AA8.n84TFkA9(this.zDWsfFRp, bitmapOsx7Pl0E, uri2, this.jAM6dcNA, this.rtsRj);
            if (bitmapOsx7Pl0E != null) {
                bitmapOsx7Pl0E.recycle();
            }
            return new C1270MY3jR(this.rJCQt16, mY3jRJAM6dcNA.aXYSYCVY);
        } catch (Exception e10) {
            return new C1270MY3jR(e10, this.rJCQt16 != null);
        }
    }

    /* JADX INFO: renamed from: com.paytmbank.imageupload.croptool.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1270MY3jR {
        public final Uri aXYSYCVY;
        public final Exception eLbhX59K;
        public final Bitmap eszJ2B0a;
        public final int ivfTYNl;
        public final boolean zDWsfFRp;

        public C1270MY3jR(Bitmap bitmap, int i10) {
            this.eszJ2B0a = bitmap;
            this.aXYSYCVY = null;
            this.eLbhX59K = null;
            this.zDWsfFRp = false;
            this.ivfTYNl = i10;
        }

        public C1270MY3jR(Uri uri, int i10) {
            this.eszJ2B0a = null;
            this.aXYSYCVY = uri;
            this.eLbhX59K = null;
            this.zDWsfFRp = true;
            this.ivfTYNl = i10;
        }

        public C1270MY3jR(Exception exc, boolean z10) {
            this.eszJ2B0a = null;
            this.aXYSYCVY = null;
            this.eLbhX59K = exc;
            this.zDWsfFRp = z10;
            this.ivfTYNl = 1;
        }
    }

    public MY3jR(PBCropImageView pBCropImageView, Uri uri, float[] fArr, int i10, int i11, int i12, boolean z10, int i13, int i14, int i15, int i16, boolean z11, boolean z12, PBCropImageView.HicDZW hicDZW, Uri uri2, Bitmap.CompressFormat compressFormat, int i17) {
        this.eszJ2B0a = new WeakReference(pBCropImageView);
        this.zDWsfFRp = pBCropImageView.getContext();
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
        this.mTWLV = hicDZW;
        this.rJCQt16 = uri2;
        this.jAM6dcNA = compressFormat;
        this.rtsRj = i17;
        this.aXYSYCVY = null;
    }
}
