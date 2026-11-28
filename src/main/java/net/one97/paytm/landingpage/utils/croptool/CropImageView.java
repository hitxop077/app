package net.one97.paytm.landingpage.utils.croptool;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import java.lang.ref.WeakReference;
import java.util.UUID;
import net.one97.paytm.NkLCk;
import net.one97.paytm.R;
import net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.uA.lkIInf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CropImageView extends FrameLayout {
    public HicDZW aunfN;
    public boolean bBHqyf;
    public Uri c7YX1WU9;
    public int cOkM2;
    public boolean ca3iT;
    public Bitmap dNE3s;
    public float egwiL;
    public final float[] fdmP9GD;
    public WeakReference gWHlGdCk;
    public final Matrix gmzPK;
    public int gzG2nSGx;
    public float hPPIn;
    public int i2VlO;
    public float jac3rpKK;
    public boolean kEFka3;
    public boolean lw3QOa;
    public N1vNRFSd lxTJQA;
    public WeakReference mmRtg;
    public boolean nhkrxQ;
    public final ImageView njNibPNp;
    public p473pe.AAnYcst pz7TsV;
    public boolean qLTwSRg;
    public Uri rNBr2J6;
    public int sRtu3PUY;
    public RectF tEbMphw;
    public boolean tsE7SX;
    public int unpHX;
    public final CropOverlayView vo5p9AUA;
    public final float[] vskcqLTQ;
    public int vzUOf;
    public final ProgressBar xINpNt2d;
    public int xnFvJEz;
    public Lx1jI ytgMq;
    public final Matrix zYD7SXW6;
    public int zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public final int dNE3s;
        public final float[] fdmP9GD;
        public final Bitmap gmzPK;
        public final int i2VlO;
        public final Bitmap njNibPNp;
        public final Rect pz7TsV;
        public final Uri vo5p9AUA;
        public final Rect vskcqLTQ;
        public final Exception xINpNt2d;
        public final Uri zYD7SXW6;

        public AAnYcst(Bitmap bitmap, Uri uri, Bitmap bitmap2, Uri uri2, Exception exc, float[] fArr, Rect rect, Rect rect2, int i10, int i11) {
            this.njNibPNp = bitmap;
            this.vo5p9AUA = uri;
            this.gmzPK = bitmap2;
            this.zYD7SXW6 = uri2;
            this.xINpNt2d = exc;
            this.fdmP9GD = fArr;
            this.vskcqLTQ = rect;
            this.pz7TsV = rect2;
            this.dNE3s = i10;
            this.i2VlO = i11;
        }

        public Rect aXYSYCVY() {
            return this.vskcqLTQ;
        }

        public Uri dUI84() {
            return this.zYD7SXW6;
        }

        public Exception eLbhX59K() {
            return this.xINpNt2d;
        }

        public float[] eszJ2B0a() {
            return this.fdmP9GD;
        }

        public int ivfTYNl() {
            return this.dNE3s;
        }

        public Rect oZ7qYn() {
            return this.pz7TsV;
        }

        public int osx7Pl0E() {
            return this.i2VlO;
        }

        public Uri zDWsfFRp() {
            return this.vo5p9AUA;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface GU39Hcg {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface HicDZW {
        void ygu2r(CropImageView cropImageView, Uri uri, Exception exc);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum JQAVH {
        NONE,
        SAMPLING,
        RESIZE_INSIDE,
        RESIZE_FIT,
        RESIZE_EXACT
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum LNd998w {
        OFF,
        ON_TOUCH,
        ON
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum Lx1jI {
        FIT_CENTER,
        CENTER,
        CENTER_CROP,
        CENTER_INSIDE
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements CropOverlayView.MY3jR {
        public MY3jR() {
        }

        @Override // net.one97.paytm.landingpage.utils.croptool.CropOverlayView.MY3jR
        public void eszJ2B0a(boolean z10) {
            CropImageView.this.qLLw0g(z10, true);
            CropImageView.eszJ2B0a(CropImageView.this);
            CropImageView.aXYSYCVY(CropImageView.this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface N1vNRFSd {
        void h50zL1N(CropImageView cropImageView, AAnYcst aAnYcst);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum RFQ3AA8 {
        RECTANGLE,
        OVAL
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface W7Cnq5 {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface XbU7b {
    }

    public CropImageView(Context context) {
        this(context, null);
    }

    public static /* bridge */ /* synthetic */ XbU7b aXYSYCVY(CropImageView cropImageView) {
        cropImageView.getClass();
        return null;
    }

    public static /* bridge */ /* synthetic */ W7Cnq5 eszJ2B0a(CropImageView cropImageView) {
        cropImageView.getClass();
        return null;
    }

    public static int zPJpxWz(int i10, int i11, int i12) {
        if (i10 == 1073741824) {
            return i11;
        }
        return i10 == Integer.MIN_VALUE ? Math.min(i12, i11) : i12;
    }

    public void dUI84() {
        this.bBHqyf = !this.bBHqyf;
        zDWsfFRp(getWidth(), getHeight(), true, false);
    }

    public Pair<Integer, Integer> getAspectRatio() {
        return new Pair<>(Integer.valueOf(this.vo5p9AUA.getAspectRatioX()), Integer.valueOf(this.vo5p9AUA.getAspectRatioY()));
    }

    public float[] getCropPoints() {
        RectF cropWindowRect = this.vo5p9AUA.getCropWindowRect();
        float[] fArr = new float[8];
        float f10 = cropWindowRect.left;
        fArr[0] = f10;
        float f11 = cropWindowRect.top;
        fArr[1] = f11;
        float f12 = cropWindowRect.right;
        fArr[2] = f12;
        fArr[3] = f11;
        fArr[4] = f12;
        float f13 = cropWindowRect.bottom;
        fArr[5] = f13;
        fArr[6] = f10;
        fArr[7] = f13;
        this.gmzPK.invert(this.zYD7SXW6);
        this.zYD7SXW6.mapPoints(fArr);
        for (int i10 = 0; i10 < 8; i10++) {
            fArr[i10] = fArr[i10] * this.unpHX;
        }
        return fArr;
    }

    public Rect getCropRect() {
        int i10 = this.unpHX;
        Bitmap bitmap = this.dNE3s;
        if (bitmap == null) {
            return null;
        }
        return net.one97.paytm.landingpage.utils.croptool.RFQ3AA8.oyaOvpOs(getCropPoints(), bitmap.getWidth() * i10, bitmap.getHeight() * i10, this.vo5p9AUA.uTIfLNK0(), this.vo5p9AUA.getAspectRatioX(), this.vo5p9AUA.getAspectRatioY());
    }

    public RFQ3AA8 getCropShape() {
        return this.vo5p9AUA.getCropShape();
    }

    public RectF getCropWindowRect() {
        CropOverlayView cropOverlayView = this.vo5p9AUA;
        if (cropOverlayView == null) {
            return null;
        }
        return cropOverlayView.getCropWindowRect();
    }

    public Bitmap getCroppedImage() {
        return oZ7qYn(0, 0, JQAVH.NONE);
    }

    public void getCroppedImageAsync() {
        rjljd6i(0, 0, JQAVH.NONE);
    }

    public LNd998w getGuidelines() {
        return this.vo5p9AUA.getGuidelines();
    }

    public int getImageResource() {
        return this.sRtu3PUY;
    }

    public Uri getImageUri() {
        return this.c7YX1WU9;
    }

    public int getMaxZoom() {
        return this.gzG2nSGx;
    }

    public int getRotatedDegrees() {
        return this.zigsCJW;
    }

    public Lx1jI getScaleType() {
        return this.ytgMq;
    }

    public Rect getWholeImageRect() {
        int i10 = this.unpHX;
        Bitmap bitmap = this.dNE3s;
        if (bitmap == null) {
            return null;
        }
        return new Rect(0, 0, bitmap.getWidth() * i10, bitmap.getHeight() * i10);
    }

    public final void ivfTYNl() {
        Bitmap bitmap = this.dNE3s;
        if (bitmap != null && (this.sRtu3PUY > 0 || this.c7YX1WU9 != null)) {
            bitmap.recycle();
        }
        this.dNE3s = null;
        this.sRtu3PUY = 0;
        this.c7YX1WU9 = null;
        this.unpHX = 1;
        this.zigsCJW = 0;
        this.jac3rpKK = 1.0f;
        this.egwiL = 0.0f;
        this.hPPIn = 0.0f;
        this.gmzPK.reset();
        this.rNBr2J6 = null;
        this.njNibPNp.setImageBitmap(null);
        jAM6dcNA();
    }

    public final void jAM6dcNA() {
        CropOverlayView cropOverlayView = this.vo5p9AUA;
        if (cropOverlayView != null) {
            cropOverlayView.setVisibility((!this.qLTwSRg || this.dNE3s == null) ? 4 : 0);
        }
    }

    public void mTWLV(Uri uri, Bitmap.CompressFormat compressFormat, int i10, int i11, int i12, JQAVH jqavh) {
        if (this.lxTJQA == null) {
            throw new IllegalArgumentException("mOnCropImageCompleteListener is not set");
        }
        oyaOvpOs(i11, i12, jqavh, uri, compressFormat, i10);
    }

    public final void n84TFkA9(boolean z10) {
        if (this.dNE3s != null && !z10) {
            this.vo5p9AUA.setCropWindowLimits(getWidth(), getHeight(), (this.unpHX * 100.0f) / net.one97.paytm.landingpage.utils.croptool.RFQ3AA8.eImdmIyv(this.vskcqLTQ), (this.unpHX * 100.0f) / net.one97.paytm.landingpage.utils.croptool.RFQ3AA8.n84TFkA9(this.vskcqLTQ));
        }
        this.vo5p9AUA.setBounds(z10 ? null : this.fdmP9GD, getWidth(), getHeight());
    }

    public Bitmap oZ7qYn(int i10, int i11, JQAVH jqavh) {
        Bitmap bitmap;
        if (this.dNE3s == null) {
            return null;
        }
        this.njNibPNp.clearAnimation();
        JQAVH jqavh2 = JQAVH.NONE;
        int i12 = jqavh != jqavh2 ? i10 : 0;
        int i13 = jqavh != jqavh2 ? i11 : 0;
        if (this.c7YX1WU9 == null || (this.unpHX <= 1 && jqavh != JQAVH.SAMPLING)) {
            bitmap = net.one97.paytm.landingpage.utils.croptool.RFQ3AA8.dUI84(this.dNE3s, getCropPoints(), this.zigsCJW, this.vo5p9AUA.uTIfLNK0(), this.vo5p9AUA.getAspectRatioX(), this.vo5p9AUA.getAspectRatioY(), this.ca3iT, this.bBHqyf).eszJ2B0a;
        } else {
            bitmap = net.one97.paytm.landingpage.utils.croptool.RFQ3AA8.zDWsfFRp(getContext(), this.c7YX1WU9, getCropPoints(), this.zigsCJW, this.dNE3s.getWidth() * this.unpHX, this.dNE3s.getHeight() * this.unpHX, this.vo5p9AUA.uTIfLNK0(), this.vo5p9AUA.getAspectRatioX(), this.vo5p9AUA.getAspectRatioY(), i12, i13, this.ca3iT, this.bBHqyf).eszJ2B0a;
        }
        return net.one97.paytm.landingpage.utils.croptool.RFQ3AA8.mK94T(bitmap, i12, i13, jqavh);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (this.xnFvJEz <= 0 || this.cOkM2 <= 0) {
            n84TFkA9(true);
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.width = this.xnFvJEz;
        layoutParams.height = this.cOkM2;
        setLayoutParams(layoutParams);
        if (this.dNE3s == null) {
            n84TFkA9(true);
            return;
        }
        float f10 = i12 - i10;
        float f11 = i13 - i11;
        zDWsfFRp(f10, f11, true, false);
        if (this.tEbMphw == null) {
            if (this.tsE7SX) {
                this.tsE7SX = false;
                qLLw0g(false, false);
                return;
            }
            return;
        }
        int i14 = this.vzUOf;
        if (i14 != this.i2VlO) {
            this.zigsCJW = i14;
            zDWsfFRp(f10, f11, true, false);
        }
        this.gmzPK.mapRect(this.tEbMphw);
        this.vo5p9AUA.setCropWindowRect(this.tEbMphw);
        qLLw0g(false, false);
        this.vo5p9AUA.rjljd6i();
        this.tEbMphw = null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        int width;
        int height;
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        Bitmap bitmap = this.dNE3s;
        if (bitmap == null) {
            setMeasuredDimension(size, size2);
            return;
        }
        if (size2 == 0) {
            size2 = bitmap.getHeight();
        }
        double width2 = size < this.dNE3s.getWidth() ? ((double) size) / ((double) this.dNE3s.getWidth()) : Double.POSITIVE_INFINITY;
        double height2 = size2 < this.dNE3s.getHeight() ? ((double) size2) / ((double) this.dNE3s.getHeight()) : Double.POSITIVE_INFINITY;
        if (width2 == Double.POSITIVE_INFINITY && height2 == Double.POSITIVE_INFINITY) {
            width = this.dNE3s.getWidth();
            height = this.dNE3s.getHeight();
        } else if (width2 <= height2) {
            height = (int) (((double) this.dNE3s.getHeight()) * width2);
            width = size;
        } else {
            width = (int) (((double) this.dNE3s.getWidth()) * height2);
            height = size2;
        }
        int iZPJpxWz = zPJpxWz(mode, size, width);
        int iZPJpxWz2 = zPJpxWz(mode2, size2, height);
        this.xnFvJEz = iZPJpxWz;
        this.cOkM2 = iZPJpxWz2;
        setMeasuredDimension(iZPJpxWz, iZPJpxWz2);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005e  */
    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        CropImageView cropImageView;
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        if (this.gWHlGdCk == null && this.c7YX1WU9 == null && this.dNE3s == null && this.sRtu3PUY == 0) {
            Uri uri = (Uri) bundle.getParcelable("LOADED_IMAGE_URI");
            if (uri != null) {
                String string = bundle.getString("LOADED_IMAGE_STATE_BITMAP_KEY");
                if (string == null) {
                    cropImageView = this;
                } else {
                    Pair pair = net.one97.paytm.landingpage.utils.croptool.RFQ3AA8.dUI84;
                    Bitmap bitmap = (pair == null || !((String) pair.first).equals(string)) ? null : (Bitmap) ((WeakReference) net.one97.paytm.landingpage.utils.croptool.RFQ3AA8.dUI84.second).get();
                    net.one97.paytm.landingpage.utils.croptool.RFQ3AA8.dUI84 = null;
                    if (bitmap == null || bitmap.isRecycled()) {
                        cropImageView = this;
                    } else {
                        cropImageView = this;
                        cropImageView.rJCQt16(bitmap, 0, uri, bundle.getInt("LOADED_SAMPLE_SIZE"), 0);
                    }
                }
                if (cropImageView.c7YX1WU9 == null) {
                    setImageUriAsync(uri);
                }
            } else {
                cropImageView = this;
                int i10 = bundle.getInt("LOADED_IMAGE_RESOURCE");
                if (i10 > 0) {
                    setImageResource(i10);
                } else {
                    Uri uri2 = (Uri) bundle.getParcelable("LOADING_IMAGE_URI");
                    if (uri2 != null) {
                        setImageUriAsync(uri2);
                    }
                }
            }
            int i11 = bundle.getInt("DEGREES_ROTATED");
            cropImageView.vzUOf = i11;
            cropImageView.zigsCJW = i11;
            Rect rect = (Rect) bundle.getParcelable("INITIAL_CROP_RECT");
            if (rect != null && (rect.width() > 0 || rect.height() > 0)) {
                cropImageView.vo5p9AUA.setInitialCropWindowRect(rect);
            }
            RectF rectF = (RectF) bundle.getParcelable("CROP_WINDOW_RECT");
            if (rectF != null && (rectF.width() > 0.0f || rectF.height() > 0.0f)) {
                cropImageView.tEbMphw = rectF;
            }
            cropImageView.vo5p9AUA.setCropShape(RFQ3AA8.valueOf(bundle.getString("CROP_SHAPE")));
            cropImageView.nhkrxQ = bundle.getBoolean("CROP_AUTO_ZOOM_ENABLED");
            cropImageView.gzG2nSGx = bundle.getInt("CROP_MAX_ZOOM");
            cropImageView.ca3iT = bundle.getBoolean("CROP_FLIP_HORIZONTALLY");
            cropImageView.bBHqyf = bundle.getBoolean("CROP_FLIP_VERTICALLY");
        }
        super.onRestoreInstanceState(bundle.getParcelable("instanceState"));
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.tsE7SX = i12 > 0 && i13 > 0;
    }

    public void osx7Pl0E() {
        this.ca3iT = !this.ca3iT;
        zDWsfFRp(getWidth(), getHeight(), true, false);
    }

    public void oyaOvpOs(int i10, int i11, JQAVH jqavh, Uri uri, Bitmap.CompressFormat compressFormat, int i12) {
        Bitmap bitmap = this.dNE3s;
        if (bitmap != null) {
            this.njNibPNp.clearAnimation();
            WeakReference weakReference = this.mmRtg;
            net.one97.paytm.landingpage.utils.croptool.MY3jR mY3jR = weakReference != null ? (net.one97.paytm.landingpage.utils.croptool.MY3jR) weakReference.get() : null;
            if (mY3jR != null) {
                mY3jR.cancel(true);
            }
            JQAVH jqavh2 = JQAVH.NONE;
            int i13 = jqavh != jqavh2 ? i10 : 0;
            int i14 = jqavh != jqavh2 ? i11 : 0;
            int width = this.unpHX * bitmap.getWidth();
            int height = bitmap.getHeight();
            int i15 = this.unpHX;
            int i16 = height * i15;
            if (this.c7YX1WU9 == null || (i15 <= 1 && jqavh != JQAVH.SAMPLING)) {
                this.mmRtg = new WeakReference(new net.one97.paytm.landingpage.utils.croptool.MY3jR(this, bitmap, getCropPoints(), this.zigsCJW, this.vo5p9AUA.uTIfLNK0(), this.vo5p9AUA.getAspectRatioX(), this.vo5p9AUA.getAspectRatioY(), i13, i14, this.ca3iT, this.bBHqyf, jqavh, uri, compressFormat, i12));
            } else {
                this.mmRtg = new WeakReference(new net.one97.paytm.landingpage.utils.croptool.MY3jR(this, this.c7YX1WU9, getCropPoints(), this.zigsCJW, width, i16, this.vo5p9AUA.uTIfLNK0(), this.vo5p9AUA.getAspectRatioX(), this.vo5p9AUA.getAspectRatioY(), i13, i14, this.ca3iT, this.bBHqyf, jqavh, uri, compressFormat, i12));
            }
            ((net.one97.paytm.landingpage.utils.croptool.MY3jR) this.mmRtg.get()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
            rtsRj();
        }
    }

    public final void q1ORKN() {
        float[] fArr = this.fdmP9GD;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = this.dNE3s.getWidth();
        float[] fArr2 = this.fdmP9GD;
        fArr2[3] = 0.0f;
        fArr2[4] = this.dNE3s.getWidth();
        this.fdmP9GD[5] = this.dNE3s.getHeight();
        float[] fArr3 = this.fdmP9GD;
        fArr3[6] = 0.0f;
        fArr3[7] = this.dNE3s.getHeight();
        this.gmzPK.mapPoints(this.fdmP9GD);
        float[] fArr4 = this.vskcqLTQ;
        fArr4[0] = 0.0f;
        fArr4[1] = 0.0f;
        fArr4[2] = 100.0f;
        fArr4[3] = 0.0f;
        fArr4[4] = 100.0f;
        fArr4[5] = 100.0f;
        fArr4[6] = 0.0f;
        fArr4[7] = 100.0f;
        this.gmzPK.mapPoints(fArr4);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0088  */
    public final void qLLw0g(boolean z10, boolean z11) {
        float fMax;
        int width = getWidth();
        int height = getHeight();
        if (this.dNE3s == null || width <= 0 || height <= 0) {
            return;
        }
        RectF cropWindowRect = this.vo5p9AUA.getCropWindowRect();
        if (z10) {
            if (cropWindowRect.left < 0.0f || cropWindowRect.top < 0.0f || cropWindowRect.right > width || cropWindowRect.bottom > height) {
                zDWsfFRp(width, height, false, false);
                return;
            }
            return;
        }
        if (this.nhkrxQ || this.jac3rpKK > 1.0f) {
            if (this.jac3rpKK < this.gzG2nSGx) {
                float f10 = width;
                if (cropWindowRect.width() < f10 * 0.5f) {
                    float f11 = height;
                    if (cropWindowRect.height() < 0.5f * f11) {
                        fMax = Math.min(this.gzG2nSGx, Math.min(f10 / ((cropWindowRect.width() / this.jac3rpKK) / 0.64f), f11 / ((cropWindowRect.height() / this.jac3rpKK) / 0.64f)));
                    } else {
                        fMax = 0.0f;
                    }
                } else {
                    fMax = 0.0f;
                }
            } else {
                fMax = 0.0f;
            }
            if (this.jac3rpKK > 1.0f) {
                float f12 = width;
                if (cropWindowRect.width() > f12 * 0.65f || cropWindowRect.height() > height * 0.65f) {
                    fMax = Math.max(1.0f, Math.min(f12 / ((cropWindowRect.width() / this.jac3rpKK) / 0.51f), height / ((cropWindowRect.height() / this.jac3rpKK) / 0.51f)));
                }
            }
            float f13 = this.nhkrxQ ? fMax : 1.0f;
            if (f13 <= 0.0f || f13 == this.jac3rpKK) {
                return;
            }
            if (z11) {
                if (this.pz7TsV == null) {
                    this.pz7TsV = new p473pe.AAnYcst(this.njNibPNp, this.vo5p9AUA);
                }
                this.pz7TsV.aXYSYCVY(this.fdmP9GD, this.gmzPK);
            }
            this.jac3rpKK = f13;
            zDWsfFRp(width, height, true, z11);
        }
    }

    public final void rJCQt16(Bitmap bitmap, int i10, Uri uri, int i11, int i12) {
        Bitmap bitmap2 = this.dNE3s;
        if (bitmap2 == null || !bitmap2.equals(bitmap)) {
            this.njNibPNp.clearAnimation();
            ivfTYNl();
            this.dNE3s = bitmap;
            this.njNibPNp.setImageBitmap(bitmap);
            this.c7YX1WU9 = uri;
            this.sRtu3PUY = i10;
            this.unpHX = i11;
            this.zigsCJW = i12;
            zDWsfFRp(getWidth(), getHeight(), true, false);
            CropOverlayView cropOverlayView = this.vo5p9AUA;
            if (cropOverlayView != null) {
                cropOverlayView.jAM6dcNA();
                jAM6dcNA();
            }
        }
    }

    public void rjljd6i(int i10, int i11, JQAVH jqavh) {
        if (this.lxTJQA == null) {
            throw new IllegalArgumentException("mOnCropImageCompleteListener is not set");
        }
        oyaOvpOs(i10, i11, jqavh, null, null, 0);
    }

    public final void rtsRj() {
        this.xINpNt2d.setVisibility(this.kEFka3 && ((this.dNE3s == null && this.gWHlGdCk != null) || this.mmRtg != null) ? 0 : 4);
    }

    public void setAspectRatio(int i10, int i11) {
        this.vo5p9AUA.setAspectRatioX(i10);
        this.vo5p9AUA.setAspectRatioY(i11);
        setFixedAspectRatio(true);
    }

    public void setAutoZoomEnabled(boolean z10) {
        if (this.nhkrxQ != z10) {
            this.nhkrxQ = z10;
            qLLw0g(false, false);
            this.vo5p9AUA.invalidate();
        }
    }

    public void setCropRect(Rect rect) {
        this.vo5p9AUA.setInitialCropWindowRect(rect);
    }

    public void setCropShape(RFQ3AA8 rfq3aa8) {
        this.vo5p9AUA.setCropShape(rfq3aa8);
    }

    public void setFixedAspectRatio(boolean z10) {
        this.vo5p9AUA.setFixedAspectRatio(z10);
    }

    public void setFlippedHorizontally(boolean z10) {
        if (this.ca3iT != z10) {
            this.ca3iT = z10;
            zDWsfFRp(getWidth(), getHeight(), true, false);
        }
    }

    public void setFlippedVertically(boolean z10) {
        if (this.bBHqyf != z10) {
            this.bBHqyf = z10;
            zDWsfFRp(getWidth(), getHeight(), true, false);
        }
    }

    public void setGuidelines(LNd998w lNd998w) {
        this.vo5p9AUA.setGuidelines(lNd998w);
    }

    public void setImageBitmap(Bitmap bitmap) {
        this.vo5p9AUA.setInitialCropWindowRect(null);
        rJCQt16(bitmap, 0, null, 1, 0);
    }

    public void setImageResource(int i10) {
        if (i10 != 0) {
            this.vo5p9AUA.setInitialCropWindowRect(null);
            rJCQt16(BitmapFactory.decodeResource(getResources(), i10), i10, null, 1, 0);
        }
    }

    public void setImageUriAsync(Uri uri) {
        if (uri != null) {
            WeakReference weakReference = this.gWHlGdCk;
            net.one97.paytm.landingpage.utils.croptool.AAnYcst aAnYcst = weakReference != null ? (net.one97.paytm.landingpage.utils.croptool.AAnYcst) weakReference.get() : null;
            if (aAnYcst != null) {
                aAnYcst.cancel(true);
            }
            ivfTYNl();
            this.tEbMphw = null;
            this.vzUOf = 0;
            this.vo5p9AUA.setInitialCropWindowRect(null);
            WeakReference weakReference2 = new WeakReference(new net.one97.paytm.landingpage.utils.croptool.AAnYcst(this, uri));
            this.gWHlGdCk = weakReference2;
            ((net.one97.paytm.landingpage.utils.croptool.AAnYcst) weakReference2.get()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
            rtsRj();
        }
    }

    public void setMaxCropResultSize(int i10, int i11) {
        this.vo5p9AUA.setMaxCropResultSize(i10, i11);
    }

    public void setMaxZoom(int i10) {
        if (this.gzG2nSGx == i10 || i10 <= 0) {
            return;
        }
        this.gzG2nSGx = i10;
        qLLw0g(false, false);
        this.vo5p9AUA.invalidate();
    }

    public void setMinCropResultSize(int i10, int i11) {
        this.vo5p9AUA.setMinCropResultSize(i10, i11);
    }

    public void setMultiTouchEnabled(boolean z10) {
        if (this.vo5p9AUA.rtsRj(z10)) {
            qLLw0g(false, false);
            this.vo5p9AUA.invalidate();
        }
    }

    public void setOnCropImageCompleteListener(N1vNRFSd n1vNRFSd) {
        this.lxTJQA = n1vNRFSd;
    }

    public void setOnSetImageUriCompleteListener(HicDZW hicDZW) {
        this.aunfN = hicDZW;
    }

    public void setRotatedDegrees(int i10) {
        int i11 = this.zigsCJW;
        if (i11 != i10) {
            yxejkub(i10 - i11);
        }
    }

    public void setSaveBitmapToInstanceState(boolean z10) {
        this.lw3QOa = z10;
    }

    public void setScaleType(Lx1jI lx1jI) {
        if (lx1jI != this.ytgMq) {
            this.ytgMq = lx1jI;
            this.jac3rpKK = 1.0f;
            this.hPPIn = 0.0f;
            this.egwiL = 0.0f;
            this.vo5p9AUA.jAM6dcNA();
            requestLayout();
        }
    }

    public void setShowCropOverlay(boolean z10) {
        if (this.qLTwSRg != z10) {
            this.qLTwSRg = z10;
            jAM6dcNA();
        }
    }

    public void setShowProgressBar(boolean z10) {
        if (this.kEFka3 != z10) {
            this.kEFka3 = z10;
            rtsRj();
        }
    }

    public void setSnapRadius(float f10) {
        if (f10 >= 0.0f) {
            this.vo5p9AUA.setSnapRadius(f10);
        }
    }

    public void uTIfLNK0(net.one97.paytm.landingpage.utils.croptool.MY3jR.C1645MY3jR c1645MY3jR) {
        this.mmRtg = null;
        rtsRj();
        N1vNRFSd n1vNRFSd = this.lxTJQA;
        if (n1vNRFSd != null) {
            n1vNRFSd.h50zL1N(this, new AAnYcst(this.dNE3s, this.c7YX1WU9, c1645MY3jR.eszJ2B0a, c1645MY3jR.aXYSYCVY, c1645MY3jR.eLbhX59K, getCropPoints(), getCropRect(), getWholeImageRect(), getRotatedDegrees(), c1645MY3jR.ivfTYNl));
        }
    }

    public void uYRSwDm(net.one97.paytm.landingpage.utils.croptool.AAnYcst.MY3jR mY3jR) {
        CropImageView cropImageView;
        this.gWHlGdCk = null;
        rtsRj();
        if (mY3jR.ivfTYNl == null) {
            int i10 = mY3jR.zDWsfFRp;
            this.i2VlO = i10;
            cropImageView = this;
            cropImageView.rJCQt16(mY3jR.aXYSYCVY, 0, mY3jR.eszJ2B0a, mY3jR.eLbhX59K, i10);
        } else {
            cropImageView = this;
        }
        HicDZW hicDZW = cropImageView.aunfN;
        if (hicDZW != null) {
            hicDZW.ygu2r(this, mY3jR.eszJ2B0a, mY3jR.ivfTYNl);
        }
    }

    public void yxejkub(int i10) {
        if (this.dNE3s != null) {
            int i11 = i10 < 0 ? (i10 % 360) + 360 : i10 % 360;
            boolean z10 = !this.vo5p9AUA.uTIfLNK0() && ((i11 > 45 && i11 < 135) || (i11 > 215 && i11 < 305));
            RectF rectF = net.one97.paytm.landingpage.utils.croptool.RFQ3AA8.eLbhX59K;
            rectF.set(this.vo5p9AUA.getCropWindowRect());
            float fHeight = (z10 ? rectF.height() : rectF.width()) / 2.0f;
            float fWidth = (z10 ? rectF.width() : rectF.height()) / 2.0f;
            if (z10) {
                boolean z11 = this.ca3iT;
                this.ca3iT = this.bBHqyf;
                this.bBHqyf = z11;
            }
            this.gmzPK.invert(this.zYD7SXW6);
            float[] fArr = net.one97.paytm.landingpage.utils.croptool.RFQ3AA8.zDWsfFRp;
            fArr[0] = rectF.centerX();
            fArr[1] = rectF.centerY();
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 1.0f;
            fArr[5] = 0.0f;
            this.zYD7SXW6.mapPoints(fArr);
            this.zigsCJW = (this.zigsCJW + i11) % 360;
            zDWsfFRp(getWidth(), getHeight(), true, false);
            Matrix matrix = this.gmzPK;
            float[] fArr2 = net.one97.paytm.landingpage.utils.croptool.RFQ3AA8.ivfTYNl;
            matrix.mapPoints(fArr2, fArr);
            float fSqrt = (float) (((double) this.jac3rpKK) / Math.sqrt(Math.pow(fArr2[4] - fArr2[2], 2.0d) + Math.pow(fArr2[5] - fArr2[3], 2.0d)));
            this.jac3rpKK = fSqrt;
            this.jac3rpKK = Math.max(fSqrt, 1.0f);
            zDWsfFRp(getWidth(), getHeight(), true, false);
            this.gmzPK.mapPoints(fArr2, fArr);
            double dSqrt = Math.sqrt(Math.pow(fArr2[4] - fArr2[2], 2.0d) + Math.pow(fArr2[5] - fArr2[3], 2.0d));
            float f10 = (float) (((double) fHeight) * dSqrt);
            float f11 = (float) (((double) fWidth) * dSqrt);
            float f12 = fArr2[0];
            float f13 = fArr2[1];
            rectF.set(f12 - f10, f13 - f11, f12 + f10, f13 + f11);
            this.vo5p9AUA.jAM6dcNA();
            this.vo5p9AUA.setCropWindowRect(rectF);
            zDWsfFRp(getWidth(), getHeight(), true, false);
            qLLw0g(false, false);
            this.vo5p9AUA.rjljd6i();
        }
    }

    public final void zDWsfFRp(float f10, float f11, boolean z10, boolean z11) {
        if (this.dNE3s != null) {
            if (f10 <= 0.0f || f11 <= 0.0f) {
                return;
            }
            this.gmzPK.invert(this.zYD7SXW6);
            RectF cropWindowRect = this.vo5p9AUA.getCropWindowRect();
            this.zYD7SXW6.mapRect(cropWindowRect);
            this.gmzPK.reset();
            this.gmzPK.postTranslate((f10 - this.dNE3s.getWidth()) / 2.0f, (f11 - this.dNE3s.getHeight()) / 2.0f);
            q1ORKN();
            int i10 = this.zigsCJW;
            if (i10 > 0) {
                this.gmzPK.postRotate(i10, net.one97.paytm.landingpage.utils.croptool.RFQ3AA8.jAM6dcNA(this.fdmP9GD), net.one97.paytm.landingpage.utils.croptool.RFQ3AA8.rtsRj(this.fdmP9GD));
                q1ORKN();
            }
            float fMin = Math.min(f10 / net.one97.paytm.landingpage.utils.croptool.RFQ3AA8.eImdmIyv(this.fdmP9GD), f11 / net.one97.paytm.landingpage.utils.croptool.RFQ3AA8.n84TFkA9(this.fdmP9GD));
            Lx1jI lx1jI = this.ytgMq;
            if (lx1jI == Lx1jI.FIT_CENTER || ((lx1jI == Lx1jI.CENTER_INSIDE && fMin < 1.0f) || (fMin > 1.0f && this.nhkrxQ))) {
                this.gmzPK.postScale(fMin, fMin, net.one97.paytm.landingpage.utils.croptool.RFQ3AA8.jAM6dcNA(this.fdmP9GD), net.one97.paytm.landingpage.utils.croptool.RFQ3AA8.rtsRj(this.fdmP9GD));
                q1ORKN();
            }
            float f12 = this.ca3iT ? -this.jac3rpKK : this.jac3rpKK;
            float f13 = this.bBHqyf ? -this.jac3rpKK : this.jac3rpKK;
            this.gmzPK.postScale(f12, f13, net.one97.paytm.landingpage.utils.croptool.RFQ3AA8.jAM6dcNA(this.fdmP9GD), net.one97.paytm.landingpage.utils.croptool.RFQ3AA8.rtsRj(this.fdmP9GD));
            q1ORKN();
            this.gmzPK.mapRect(cropWindowRect);
            if (z10) {
                this.egwiL = f10 > net.one97.paytm.landingpage.utils.croptool.RFQ3AA8.eImdmIyv(this.fdmP9GD) ? 0.0f : Math.max(Math.min((f10 / 2.0f) - cropWindowRect.centerX(), -net.one97.paytm.landingpage.utils.croptool.RFQ3AA8.bsO5Vo(this.fdmP9GD)), getWidth() - net.one97.paytm.landingpage.utils.croptool.RFQ3AA8.sMxPLer(this.fdmP9GD)) / f12;
                this.hPPIn = f11 <= net.one97.paytm.landingpage.utils.croptool.RFQ3AA8.n84TFkA9(this.fdmP9GD) ? Math.max(Math.min((f11 / 2.0f) - cropWindowRect.centerY(), -net.one97.paytm.landingpage.utils.croptool.RFQ3AA8.c1pvtY(this.fdmP9GD)), getHeight() - net.one97.paytm.landingpage.utils.croptool.RFQ3AA8.rJCQt16(this.fdmP9GD)) / f13 : 0.0f;
            } else {
                this.egwiL = Math.min(Math.max(this.egwiL * f12, -cropWindowRect.left), (-cropWindowRect.right) + f10) / f12;
                this.hPPIn = Math.min(Math.max(this.hPPIn * f13, -cropWindowRect.top), (-cropWindowRect.bottom) + f11) / f13;
            }
            this.gmzPK.postTranslate(this.egwiL * f12, this.hPPIn * f13);
            cropWindowRect.offset(this.egwiL * f12, this.hPPIn * f13);
            this.vo5p9AUA.setCropWindowRect(cropWindowRect);
            q1ORKN();
            this.vo5p9AUA.invalidate();
            if (z11) {
                this.pz7TsV.eszJ2B0a(this.fdmP9GD, this.gmzPK);
                this.njNibPNp.startAnimation(this.pz7TsV);
            } else {
                this.njNibPNp.setImageMatrix(this.gmzPK);
            }
            n84TFkA9(false);
        }
    }

    public CropImageView(Context context, AttributeSet attributeSet) {
        Bundle bundleExtra;
        super(context, attributeSet);
        this.gmzPK = new Matrix();
        this.zYD7SXW6 = new Matrix();
        this.fdmP9GD = new float[8];
        this.vskcqLTQ = new float[8];
        this.lw3QOa = false;
        this.qLTwSRg = true;
        this.kEFka3 = true;
        this.nhkrxQ = true;
        this.unpHX = 1;
        this.jac3rpKK = 1.0f;
        CropImageOptions cropImageOptions = null;
        Intent intent = context instanceof Activity ? ((Activity) context).getIntent() : null;
        if (intent != null && (bundleExtra = intent.getBundleExtra("CROP_IMAGE_EXTRA_BUNDLE")) != null) {
            cropImageOptions = (CropImageOptions) bundleExtra.getParcelable("CROP_IMAGE_EXTRA_OPTIONS");
        }
        if (cropImageOptions == null) {
            cropImageOptions = new CropImageOptions();
            if (attributeSet != null) {
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, NkLCk.CropImageView, 0, 0);
                try {
                    cropImageOptions.ca3iT = typedArrayObtainStyledAttributes.getBoolean(10, cropImageOptions.ca3iT);
                    cropImageOptions.bBHqyf = typedArrayObtainStyledAttributes.getInteger(0, cropImageOptions.bBHqyf);
                    cropImageOptions.xnFvJEz = typedArrayObtainStyledAttributes.getInteger(1, cropImageOptions.xnFvJEz);
                    cropImageOptions.xINpNt2d = Lx1jI.values()[typedArrayObtainStyledAttributes.getInt(26, cropImageOptions.xINpNt2d.ordinal())];
                    cropImageOptions.pz7TsV = typedArrayObtainStyledAttributes.getBoolean(2, cropImageOptions.pz7TsV);
                    cropImageOptions.dNE3s = typedArrayObtainStyledAttributes.getBoolean(24, cropImageOptions.dNE3s);
                    cropImageOptions.i2VlO = typedArrayObtainStyledAttributes.getInteger(19, cropImageOptions.i2VlO);
                    cropImageOptions.njNibPNp = RFQ3AA8.values()[typedArrayObtainStyledAttributes.getInt(27, cropImageOptions.njNibPNp.ordinal())];
                    cropImageOptions.zYD7SXW6 = LNd998w.values()[typedArrayObtainStyledAttributes.getInt(13, cropImageOptions.zYD7SXW6.ordinal())];
                    cropImageOptions.vo5p9AUA = typedArrayObtainStyledAttributes.getDimension(30, cropImageOptions.vo5p9AUA);
                    cropImageOptions.gmzPK = typedArrayObtainStyledAttributes.getDimension(31, cropImageOptions.gmzPK);
                    cropImageOptions.zigsCJW = typedArrayObtainStyledAttributes.getFloat(16, cropImageOptions.zigsCJW);
                    cropImageOptions.cOkM2 = typedArrayObtainStyledAttributes.getDimension(9, cropImageOptions.cOkM2);
                    cropImageOptions.sRtu3PUY = typedArrayObtainStyledAttributes.getInteger(8, cropImageOptions.sRtu3PUY);
                    cropImageOptions.ytgMq = typedArrayObtainStyledAttributes.getDimension(7, cropImageOptions.ytgMq);
                    cropImageOptions.lw3QOa = typedArrayObtainStyledAttributes.getDimension(6, cropImageOptions.lw3QOa);
                    cropImageOptions.qLTwSRg = typedArrayObtainStyledAttributes.getDimension(5, cropImageOptions.qLTwSRg);
                    cropImageOptions.kEFka3 = typedArrayObtainStyledAttributes.getInteger(4, cropImageOptions.kEFka3);
                    cropImageOptions.nhkrxQ = typedArrayObtainStyledAttributes.getDimension(15, cropImageOptions.nhkrxQ);
                    cropImageOptions.gzG2nSGx = typedArrayObtainStyledAttributes.getInteger(14, cropImageOptions.gzG2nSGx);
                    cropImageOptions.aunfN = typedArrayObtainStyledAttributes.getInteger(3, cropImageOptions.aunfN);
                    cropImageOptions.fdmP9GD = typedArrayObtainStyledAttributes.getBoolean(28, this.qLTwSRg);
                    cropImageOptions.vskcqLTQ = typedArrayObtainStyledAttributes.getBoolean(29, this.kEFka3);
                    cropImageOptions.ytgMq = typedArrayObtainStyledAttributes.getDimension(7, cropImageOptions.ytgMq);
                    cropImageOptions.lxTJQA = (int) typedArrayObtainStyledAttributes.getDimension(23, cropImageOptions.lxTJQA);
                    cropImageOptions.c7YX1WU9 = (int) typedArrayObtainStyledAttributes.getDimension(22, cropImageOptions.c7YX1WU9);
                    cropImageOptions.unpHX = (int) typedArrayObtainStyledAttributes.getFloat(21, cropImageOptions.unpHX);
                    cropImageOptions.jac3rpKK = (int) typedArrayObtainStyledAttributes.getFloat(20, cropImageOptions.jac3rpKK);
                    cropImageOptions.egwiL = (int) typedArrayObtainStyledAttributes.getFloat(18, cropImageOptions.egwiL);
                    cropImageOptions.hPPIn = (int) typedArrayObtainStyledAttributes.getFloat(17, cropImageOptions.hPPIn);
                    cropImageOptions.qIFPdAS = typedArrayObtainStyledAttributes.getBoolean(11, cropImageOptions.qIFPdAS);
                    cropImageOptions.rIHX3 = typedArrayObtainStyledAttributes.getBoolean(11, cropImageOptions.rIHX3);
                    this.lw3QOa = typedArrayObtainStyledAttributes.getBoolean(25, this.lw3QOa);
                    if (typedArrayObtainStyledAttributes.hasValue(0) && !typedArrayObtainStyledAttributes.hasValue(10)) {
                        cropImageOptions.ca3iT = true;
                    }
                    typedArrayObtainStyledAttributes.recycle();
                } catch (Throwable th2) {
                    typedArrayObtainStyledAttributes.recycle();
                    throw th2;
                }
            }
        }
        cropImageOptions.eszJ2B0a();
        this.ytgMq = cropImageOptions.xINpNt2d;
        this.nhkrxQ = cropImageOptions.pz7TsV;
        this.gzG2nSGx = cropImageOptions.i2VlO;
        this.qLTwSRg = cropImageOptions.fdmP9GD;
        this.kEFka3 = cropImageOptions.vskcqLTQ;
        this.ca3iT = cropImageOptions.qIFPdAS;
        this.bBHqyf = cropImageOptions.rIHX3;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.crop_image_view, (ViewGroup) this, true);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.ImageView_image);
        this.njNibPNp = imageView;
        imageView.setScaleType(ImageView.ScaleType.MATRIX);
        CropOverlayView cropOverlayView = (CropOverlayView) viewInflate.findViewById(R.id.CropOverlayView);
        this.vo5p9AUA = cropOverlayView;
        cropOverlayView.setCropWindowChangeListener(new MY3jR());
        cropOverlayView.setInitialAttributeValues(cropImageOptions);
        this.xINpNt2d = (ProgressBar) viewInflate.findViewById(R.id.CropProgressBar);
        rtsRj();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        net.one97.paytm.landingpage.utils.croptool.AAnYcst aAnYcst;
        if (this.c7YX1WU9 == null && this.dNE3s == null && this.sRtu3PUY < 1) {
            return super.onSaveInstanceState();
        }
        Bundle bundle = new Bundle();
        Uri uriGA0EO = this.c7YX1WU9;
        if (this.lw3QOa && uriGA0EO == null && this.sRtu3PUY < 1) {
            uriGA0EO = net.one97.paytm.landingpage.utils.croptool.RFQ3AA8.gA0EO(getContext(), this.dNE3s, this.rNBr2J6);
            this.rNBr2J6 = uriGA0EO;
        }
        if (uriGA0EO != null && this.dNE3s != null) {
            String string = UUID.randomUUID().toString();
            net.one97.paytm.landingpage.utils.croptool.RFQ3AA8.dUI84 = new Pair(string, new WeakReference(this.dNE3s));
            bundle.putString("LOADED_IMAGE_STATE_BITMAP_KEY", string);
        }
        WeakReference weakReference = this.gWHlGdCk;
        if (weakReference != null && (aAnYcst = (net.one97.paytm.landingpage.utils.croptool.AAnYcst) weakReference.get()) != null) {
            bundle.putParcelable("LOADING_IMAGE_URI", aAnYcst.aXYSYCVY());
        }
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putParcelable("LOADED_IMAGE_URI", uriGA0EO);
        bundle.putInt("LOADED_IMAGE_RESOURCE", this.sRtu3PUY);
        bundle.putInt("LOADED_SAMPLE_SIZE", this.unpHX);
        bundle.putInt("DEGREES_ROTATED", this.zigsCJW);
        bundle.putParcelable("INITIAL_CROP_RECT", this.vo5p9AUA.getInitialCropWindowRect());
        RectF rectF = net.one97.paytm.landingpage.utils.croptool.RFQ3AA8.eLbhX59K;
        rectF.set(this.vo5p9AUA.getCropWindowRect());
        this.gmzPK.invert(this.zYD7SXW6);
        this.zYD7SXW6.mapRect(rectF);
        bundle.putParcelable(lkIInf.KQyKlfjFTRNplZ, rectF);
        bundle.putString("CROP_SHAPE", this.vo5p9AUA.getCropShape().name());
        bundle.putBoolean("CROP_AUTO_ZOOM_ENABLED", this.nhkrxQ);
        bundle.putInt("CROP_MAX_ZOOM", this.gzG2nSGx);
        bundle.putBoolean("CROP_FLIP_HORIZONTALLY", this.ca3iT);
        bundle.putBoolean("CROP_FLIP_VERTICALLY", this.bBHqyf);
        return bundle;
    }

    public void setImageBitmap(Bitmap bitmap, znre2z.MY3jR mY3jR) {
        Bitmap bitmap2;
        int i10;
        if (bitmap == null || mY3jR == null) {
            bitmap2 = bitmap;
            i10 = 0;
        } else {
            net.one97.paytm.landingpage.utils.croptool.RFQ3AA8.AAnYcst aAnYcstWtGiK9b = net.one97.paytm.landingpage.utils.croptool.RFQ3AA8.wtGiK9b(bitmap, mY3jR);
            Bitmap bitmap3 = aAnYcstWtGiK9b.eszJ2B0a;
            int i11 = aAnYcstWtGiK9b.aXYSYCVY;
            this.i2VlO = i11;
            i10 = i11;
            bitmap2 = bitmap3;
        }
        this.vo5p9AUA.setInitialCropWindowRect(null);
        rJCQt16(bitmap2, 0, null, 1, i10);
    }

    public void setOnCropWindowChangedListener(GU39Hcg gU39Hcg) {
    }

    public void setOnSetCropOverlayMovedListener(XbU7b xbU7b) {
    }

    public void setOnSetCropOverlayReleasedListener(W7Cnq5 w7Cnq5) {
    }
}
