package com.paytmbank.imageupload.croptool;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.DisplayMetrics;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class AAnYcst extends AsyncTask {
    public final Uri aXYSYCVY;
    public final Context eLbhX59K;
    public final WeakReference eszJ2B0a;
    public final int ivfTYNl;
    public final int zDWsfFRp;

    public AAnYcst(PBCropImageView pBCropImageView, Uri uri) {
        this.aXYSYCVY = uri;
        this.eszJ2B0a = new WeakReference(pBCropImageView);
        this.eLbhX59K = pBCropImageView.getContext();
        DisplayMetrics displayMetrics = pBCropImageView.getResources().getDisplayMetrics();
        float f10 = displayMetrics.density;
        double d10 = f10 > 1.0f ? 1.0f / f10 : 1.0d;
        this.zDWsfFRp = (int) (((double) displayMetrics.widthPixels) * d10);
        this.ivfTYNl = (int) (((double) displayMetrics.heightPixels) * d10);
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public MY3jR doInBackground(Void... voidArr) throws Throwable {
        try {
            if (isCancelled()) {
                return null;
            }
            RFQ3AA8.MY3jR mY3jRUTIfLNK0 = RFQ3AA8.uTIfLNK0(this.eLbhX59K, this.aXYSYCVY, this.zDWsfFRp, this.ivfTYNl);
            if (isCancelled()) {
                return null;
            }
            RFQ3AA8.rtsRj(mY3jRUTIfLNK0.eszJ2B0a, this.eLbhX59K, this.aXYSYCVY);
            return new MY3jR(this.aXYSYCVY, mY3jRUTIfLNK0.eszJ2B0a, mY3jRUTIfLNK0.aXYSYCVY, 90);
        } catch (Exception e10) {
            return new MY3jR(this.aXYSYCVY, e10);
        }
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(MY3jR mY3jR) {
        PBCropImageView pBCropImageView;
        if (mY3jR != null) {
            if (!isCancelled() && (pBCropImageView = (PBCropImageView) this.eszJ2B0a.get()) != null) {
                pBCropImageView.zPJpxWz(mY3jR);
                return;
            }
            Bitmap bitmap = mY3jR.aXYSYCVY;
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }

    public Uri eszJ2B0a() {
        return this.aXYSYCVY;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final Bitmap aXYSYCVY;
        public final int eLbhX59K;
        public final Uri eszJ2B0a;
        public final Exception ivfTYNl;
        public final int zDWsfFRp;

        public MY3jR(Uri uri, Bitmap bitmap, int i10, int i11) {
            this.eszJ2B0a = uri;
            this.aXYSYCVY = bitmap;
            this.eLbhX59K = i10;
            this.zDWsfFRp = i11;
            this.ivfTYNl = null;
        }

        public MY3jR(Uri uri, Exception exc) {
            this.eszJ2B0a = uri;
            this.aXYSYCVY = null;
            this.eLbhX59K = 0;
            this.zDWsfFRp = 0;
            this.ivfTYNl = exc;
        }
    }
}
