package net.one97.paytm.landingpage.utils.croptool;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.DisplayMetrics;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst extends AsyncTask {
    public final Uri aXYSYCVY;
    public final WeakReference eLbhX59K;
    public final WeakReference eszJ2B0a;
    public final int ivfTYNl;
    public final int zDWsfFRp;

    public AAnYcst(CropImageView cropImageView, Uri uri) {
        this.aXYSYCVY = uri;
        this.eszJ2B0a = new WeakReference(cropImageView);
        this.eLbhX59K = new WeakReference(cropImageView.getContext().getApplicationContext());
        DisplayMetrics displayMetrics = cropImageView.getResources().getDisplayMetrics();
        float f10 = displayMetrics.density;
        double d10 = f10 > 1.0f ? 1.0f / f10 : 1.0d;
        this.zDWsfFRp = (int) (((double) displayMetrics.widthPixels) * d10);
        this.ivfTYNl = (int) (((double) displayMetrics.heightPixels) * d10);
    }

    public Uri aXYSYCVY() {
        return this.aXYSYCVY;
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(MY3jR mY3jR) {
        CropImageView cropImageView;
        if (mY3jR != null) {
            if (!isCancelled() && (cropImageView = (CropImageView) this.eszJ2B0a.get()) != null) {
                cropImageView.uYRSwDm(mY3jR);
                return;
            }
            Bitmap bitmap = mY3jR.aXYSYCVY;
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public MY3jR doInBackground(Void... voidArr) throws Throwable {
        try {
            if (isCancelled()) {
                return null;
            }
            RFQ3AA8.MY3jR mY3jRQ1ORKN = RFQ3AA8.q1ORKN((Context) this.eLbhX59K.get(), this.aXYSYCVY, this.zDWsfFRp, this.ivfTYNl);
            if (isCancelled()) {
                return null;
            }
            RFQ3AA8.AAnYcst aAnYcstNyeBEo = RFQ3AA8.nyeBEo(mY3jRQ1ORKN.eszJ2B0a, (Context) this.eLbhX59K.get(), this.aXYSYCVY);
            return new MY3jR(this.aXYSYCVY, aAnYcstNyeBEo.eszJ2B0a, mY3jRQ1ORKN.aXYSYCVY, aAnYcstNyeBEo.aXYSYCVY);
        } catch (Exception e10) {
            return new MY3jR(this.aXYSYCVY, e10);
        }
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
