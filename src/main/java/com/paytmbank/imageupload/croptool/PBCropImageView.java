package com.paytmbank.imageupload.croptool;

import S8.NUIvmoc;
import S8.RkdvoZ;
import S8.SFMiYa;
import S8.U080F;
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

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public class PBCropImageView extends FrameLayout {
    public GU39Hcg aunfN;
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
    public LNd998w lxTJQA;
    public WeakReference mmRtg;
    public boolean nhkrxQ;
    public final ImageView njNibPNp;
    public RkdvoZ pz7TsV;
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
    public JQAVH ytgMq;
    public final Matrix zYD7SXW6;
    public int zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        RECTANGLE,
        OVAL
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface GU39Hcg {
        void fDw2PHn(PBCropImageView pBCropImageView, Uri uri, Exception exc);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum HicDZW {
        NONE,
        SAMPLING,
        RESIZE_INSIDE,
        RESIZE_FIT,
        RESIZE_EXACT
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum JQAVH {
        FIT_CENTER,
        CENTER,
        CENTER_CROP,
        CENTER_INSIDE
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w {
        void iH2Sq1o7(PBCropImageView pBCropImageView, MY3jR mY3jR);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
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

        public MY3jR(Bitmap bitmap, Uri uri, Bitmap bitmap2, Uri uri2, Exception exc, float[] fArr, Rect rect, Rect rect2, int i10, int i11) {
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
    public interface N1vNRFSd {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum RFQ3AA8 {
        OFF,
        ON_TOUCH,
        ON
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface W7Cnq5 {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface XbU7b {
    }

    public PBCropImageView(Context context) {
        this(context, null);
    }

    public static int eszJ2B0a(int i10, int i11, int i12) {
        if (i10 == 1073741824) {
            return i11;
        }
        return i10 == Integer.MIN_VALUE ? Math.min(i12, i11) : i12;
    }

    public Bitmap aXYSYCVY(int i10, int i11, HicDZW hicDZW) {
        Bitmap bitmap;
        if (this.dNE3s == null) {
            return null;
        }
        this.njNibPNp.clearAnimation();
        HicDZW hicDZW2 = HicDZW.NONE;
        int i12 = hicDZW != hicDZW2 ? i10 : 0;
        int i13 = hicDZW != hicDZW2 ? i11 : 0;
        if (this.c7YX1WU9 == null || (this.unpHX <= 1 && hicDZW != HicDZW.SAMPLING)) {
            bitmap = com.paytmbank.imageupload.croptool.RFQ3AA8.jAM6dcNA(this.dNE3s, getCropPoints(), this.zigsCJW, this.vo5p9AUA.mTWLV(), this.vo5p9AUA.getAspectRatioX(), this.vo5p9AUA.getAspectRatioY(), this.ca3iT, this.bBHqyf).eszJ2B0a;
        } else {
            bitmap = com.paytmbank.imageupload.croptool.RFQ3AA8.yxejkub(getContext(), this.c7YX1WU9, getCropPoints(), this.zigsCJW, this.dNE3s.getWidth() * this.unpHX, this.dNE3s.getHeight() * this.unpHX, this.vo5p9AUA.mTWLV(), this.vo5p9AUA.getAspectRatioX(), this.vo5p9AUA.getAspectRatioY(), i12, i13, this.ca3iT, this.bBHqyf).eszJ2B0a;
        }
        return com.paytmbank.imageupload.croptool.RFQ3AA8.osx7Pl0E(bitmap, i12, i13, hicDZW);
    }

    public final void dUI84(Bitmap bitmap, int i10, Uri uri, int i11, int i12) {
        Bitmap bitmap2 = this.dNE3s;
        if (bitmap2 == null || !bitmap2.equals(bitmap)) {
            this.njNibPNp.clearAnimation();
            eLbhX59K();
            this.dNE3s = bitmap;
            this.njNibPNp.setImageBitmap(bitmap);
            this.c7YX1WU9 = uri;
            this.sRtu3PUY = i10;
            this.unpHX = i11;
            this.zigsCJW = i12;
            zDWsfFRp(getWidth(), getHeight(), true, false);
            CropOverlayView cropOverlayView = this.vo5p9AUA;
            if (cropOverlayView != null) {
                cropOverlayView.oyaOvpOs();
                mTWLV();
            }
        }
    }

    public final void eLbhX59K() {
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
        mTWLV();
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
        return com.paytmbank.imageupload.croptool.RFQ3AA8.qLLw0g(getCropPoints(), bitmap.getWidth() * i10, bitmap.getHeight() * i10, this.vo5p9AUA.mTWLV(), this.vo5p9AUA.getAspectRatioX(), this.vo5p9AUA.getAspectRatioY());
    }

    public AAnYcst getCropShape() {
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
        return aXYSYCVY(0, 0, HicDZW.NONE);
    }

    public void getCroppedImageAsync() {
        uYRSwDm(0, 0, HicDZW.NONE);
    }

    public RFQ3AA8 getGuidelines() {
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

    public JQAVH getScaleType() {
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

    public void ivfTYNl(int i10) {
        if (this.dNE3s != null) {
            int i11 = i10 < 0 ? (i10 % 360) + 360 : i10 % 360;
            boolean z10 = !this.vo5p9AUA.mTWLV() && ((i11 > 45 && i11 < 135) || (i11 > 215 && i11 < 305));
            RectF rectF = com.paytmbank.imageupload.croptool.RFQ3AA8.eLbhX59K;
            rectF.set(this.vo5p9AUA.getCropWindowRect());
            float fHeight = (z10 ? rectF.height() : rectF.width()) / 2.0f;
            float fWidth = (z10 ? rectF.width() : rectF.height()) / 2.0f;
            if (z10) {
                boolean z11 = this.ca3iT;
                this.ca3iT = this.bBHqyf;
                this.bBHqyf = z11;
            }
            this.gmzPK.invert(this.zYD7SXW6);
            float[] fArr = com.paytmbank.imageupload.croptool.RFQ3AA8.zDWsfFRp;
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
            float[] fArr2 = com.paytmbank.imageupload.croptool.RFQ3AA8.ivfTYNl;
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
            this.vo5p9AUA.oyaOvpOs();
            this.vo5p9AUA.setCropWindowRect(rectF);
            zDWsfFRp(getWidth(), getHeight(), true, false);
            q1ORKN(false, false);
            this.vo5p9AUA.eLbhX59K();
        }
    }

    public final void mTWLV() {
        CropOverlayView cropOverlayView = this.vo5p9AUA;
        if (cropOverlayView != null) {
            cropOverlayView.setVisibility((!this.qLTwSRg || this.dNE3s == null) ? 4 : 0);
        }
    }

    public void oZ7qYn(Uri uri, Bitmap.CompressFormat compressFormat, int i10, int i11, int i12, HicDZW hicDZW) {
        if (this.lxTJQA == null) {
            throw new IllegalArgumentException("mOnCropImageCompleteListener is not set");
        }
        osx7Pl0E(i11, i12, hicDZW, uri, compressFormat, i10);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (this.xnFvJEz <= 0 || this.cOkM2 <= 0) {
            yxejkub(true);
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.width = this.xnFvJEz;
        layoutParams.height = this.cOkM2;
        setLayoutParams(layoutParams);
        if (this.dNE3s == null) {
            yxejkub(true);
            return;
        }
        float f10 = i12 - i10;
        float f11 = i13 - i11;
        zDWsfFRp(f10, f11, true, false);
        if (this.tEbMphw == null) {
            if (this.tsE7SX) {
                this.tsE7SX = false;
                q1ORKN(false, false);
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
        q1ORKN(false, false);
        this.vo5p9AUA.eLbhX59K();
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
        int iEszJ2B0a = eszJ2B0a(mode, size, width);
        int iEszJ2B0a2 = eszJ2B0a(mode2, size2, height);
        this.xnFvJEz = iEszJ2B0a;
        this.cOkM2 = iEszJ2B0a2;
        setMeasuredDimension(iEszJ2B0a, iEszJ2B0a2);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005e  */
    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        PBCropImageView pBCropImageView;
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
                    pBCropImageView = this;
                } else {
                    Pair pair = com.paytmbank.imageupload.croptool.RFQ3AA8.dUI84;
                    Bitmap bitmap = (pair == null || !((String) pair.first).equals(string)) ? null : (Bitmap) ((WeakReference) com.paytmbank.imageupload.croptool.RFQ3AA8.dUI84.second).get();
                    com.paytmbank.imageupload.croptool.RFQ3AA8.dUI84 = null;
                    if (bitmap == null || bitmap.isRecycled()) {
                        pBCropImageView = this;
                    } else {
                        pBCropImageView = this;
                        pBCropImageView.dUI84(bitmap, 0, uri, bundle.getInt("LOADED_SAMPLE_SIZE"), 0);
                    }
                }
                if (pBCropImageView.c7YX1WU9 == null) {
                    setImageUriAsync(uri);
                }
            } else {
                pBCropImageView = this;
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
            pBCropImageView.vzUOf = i11;
            pBCropImageView.zigsCJW = i11;
            Rect rect = (Rect) bundle.getParcelable("INITIAL_CROP_RECT");
            if (rect != null && (rect.width() > 0 || rect.height() > 0)) {
                pBCropImageView.vo5p9AUA.setInitialCropWindowRect(rect);
            }
            RectF rectF = (RectF) bundle.getParcelable("CROP_WINDOW_RECT");
            if (rectF != null && (rectF.width() > 0.0f || rectF.height() > 0.0f)) {
                pBCropImageView.tEbMphw = rectF;
            }
            pBCropImageView.vo5p9AUA.setCropShape(AAnYcst.valueOf(bundle.getString("CROP_SHAPE")));
            pBCropImageView.nhkrxQ = bundle.getBoolean("CROP_AUTO_ZOOM_ENABLED");
            pBCropImageView.gzG2nSGx = bundle.getInt("CROP_MAX_ZOOM");
            pBCropImageView.ca3iT = bundle.getBoolean("CROP_FLIP_HORIZONTALLY");
            pBCropImageView.bBHqyf = bundle.getBoolean("CROP_FLIP_VERTICALLY");
        }
        super.onRestoreInstanceState(bundle.getParcelable("instanceState"));
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        com.paytmbank.imageupload.croptool.AAnYcst aAnYcst;
        if (this.c7YX1WU9 == null && this.dNE3s == null && this.sRtu3PUY < 1) {
            return super.onSaveInstanceState();
        }
        Bundle bundle = new Bundle();
        Uri uriQ1ORKN = this.c7YX1WU9;
        if (this.lw3QOa && uriQ1ORKN == null && this.sRtu3PUY < 1) {
            uriQ1ORKN = com.paytmbank.imageupload.croptool.RFQ3AA8.q1ORKN(getContext(), this.dNE3s, this.rNBr2J6);
            this.rNBr2J6 = uriQ1ORKN;
        }
        if (uriQ1ORKN != null && this.dNE3s != null) {
            String string = UUID.randomUUID().toString();
            com.paytmbank.imageupload.croptool.RFQ3AA8.dUI84 = new Pair(string, new WeakReference(this.dNE3s));
            bundle.putString("LOADED_IMAGE_STATE_BITMAP_KEY", string);
        }
        WeakReference weakReference = this.gWHlGdCk;
        if (weakReference != null && (aAnYcst = (com.paytmbank.imageupload.croptool.AAnYcst) weakReference.get()) != null) {
            bundle.putParcelable("LOADING_IMAGE_URI", aAnYcst.eszJ2B0a());
        }
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putParcelable("LOADED_IMAGE_URI", uriQ1ORKN);
        bundle.putInt("LOADED_IMAGE_RESOURCE", this.sRtu3PUY);
        bundle.putInt("LOADED_SAMPLE_SIZE", this.unpHX);
        bundle.putInt("DEGREES_ROTATED", this.zigsCJW);
        bundle.putParcelable("INITIAL_CROP_RECT", this.vo5p9AUA.getInitialCropWindowRect());
        RectF rectF = com.paytmbank.imageupload.croptool.RFQ3AA8.eLbhX59K;
        rectF.set(this.vo5p9AUA.getCropWindowRect());
        this.gmzPK.invert(this.zYD7SXW6);
        this.zYD7SXW6.mapRect(rectF);
        bundle.putParcelable("CROP_WINDOW_RECT", rectF);
        bundle.putString("CROP_SHAPE", this.vo5p9AUA.getCropShape().name());
        bundle.putBoolean("CROP_AUTO_ZOOM_ENABLED", this.nhkrxQ);
        bundle.putInt("CROP_MAX_ZOOM", this.gzG2nSGx);
        bundle.putBoolean("CROP_FLIP_HORIZONTALLY", this.ca3iT);
        bundle.putBoolean("CROP_FLIP_VERTICALLY", this.bBHqyf);
        return bundle;
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.tsE7SX = i12 > 0 && i13 > 0;
    }

    public void osx7Pl0E(int i10, int i11, HicDZW hicDZW, Uri uri, Bitmap.CompressFormat compressFormat, int i12) {
        Bitmap bitmap = this.dNE3s;
        if (bitmap != null) {
            this.njNibPNp.clearAnimation();
            WeakReference weakReference = this.mmRtg;
            com.paytmbank.imageupload.croptool.MY3jR mY3jR = weakReference != null ? (com.paytmbank.imageupload.croptool.MY3jR) weakReference.get() : null;
            if (mY3jR != null) {
                mY3jR.cancel(true);
            }
            HicDZW hicDZW2 = HicDZW.NONE;
            int i13 = hicDZW != hicDZW2 ? i10 : 0;
            int i14 = hicDZW != hicDZW2 ? i11 : 0;
            int width = this.unpHX * bitmap.getWidth();
            int height = bitmap.getHeight();
            int i15 = this.unpHX;
            int i16 = height * i15;
            if (this.c7YX1WU9 == null || (i15 <= 1 && hicDZW != HicDZW.SAMPLING)) {
                this.mmRtg = new WeakReference(new com.paytmbank.imageupload.croptool.MY3jR(this, bitmap, getCropPoints(), this.zigsCJW, this.vo5p9AUA.mTWLV(), this.vo5p9AUA.getAspectRatioX(), this.vo5p9AUA.getAspectRatioY(), i13, i14, this.ca3iT, this.bBHqyf, hicDZW, uri, compressFormat, i12));
            } else {
                this.mmRtg = new WeakReference(new com.paytmbank.imageupload.croptool.MY3jR(this, this.c7YX1WU9, getCropPoints(), this.zigsCJW, width, i16, this.vo5p9AUA.mTWLV(), this.vo5p9AUA.getAspectRatioX(), this.vo5p9AUA.getAspectRatioY(), i13, i14, this.ca3iT, this.bBHqyf, hicDZW, uri, compressFormat, i12));
            }
            ((com.paytmbank.imageupload.croptool.MY3jR) this.mmRtg.get()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
            rJCQt16();
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0087  */
    public final void q1ORKN(boolean z10, boolean z11) {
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
                    this.pz7TsV = new RkdvoZ(this.njNibPNp, this.vo5p9AUA);
                }
                this.pz7TsV.aXYSYCVY(this.fdmP9GD, this.gmzPK);
            }
            this.jac3rpKK = f13;
            zDWsfFRp(width, height, true, z11);
        }
    }

    public final /* synthetic */ void qLLw0g(boolean z10) {
        q1ORKN(z10, true);
    }

    public final void rJCQt16() {
        this.xINpNt2d.setVisibility(this.kEFka3 && ((this.dNE3s == null && this.gWHlGdCk != null) || this.mmRtg != null) ? 0 : 4);
    }

    public void rjljd6i(com.paytmbank.imageupload.croptool.MY3jR.C1270MY3jR c1270MY3jR) {
        this.mmRtg = null;
        rJCQt16();
        LNd998w lNd998w = this.lxTJQA;
        if (lNd998w != null) {
            lNd998w.iH2Sq1o7(this, new MY3jR(this.dNE3s, this.c7YX1WU9, c1270MY3jR.eszJ2B0a, c1270MY3jR.aXYSYCVY, c1270MY3jR.eLbhX59K, getCropPoints(), getCropRect(), getWholeImageRect(), getRotatedDegrees(), c1270MY3jR.ivfTYNl));
        }
    }

    public void setAutoZoomEnabled(boolean z10) {
        if (this.nhkrxQ != z10) {
            this.nhkrxQ = z10;
            q1ORKN(false, false);
            this.vo5p9AUA.invalidate();
        }
    }

    public void setCropRect(Rect rect) {
        this.vo5p9AUA.setInitialCropWindowRect(rect);
    }

    public void setCropShape(AAnYcst aAnYcst) {
        this.vo5p9AUA.setCropShape(aAnYcst);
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

    public void setGuidelines(RFQ3AA8 rfq3aa8) {
        this.vo5p9AUA.setGuidelines(rfq3aa8);
    }

    public void setImageBitmap(Bitmap bitmap) {
        this.vo5p9AUA.setInitialCropWindowRect(null);
        dUI84(bitmap, 0, null, 1, 0);
    }

    public void setImageResource(int i10) {
        if (i10 != 0) {
            this.vo5p9AUA.setInitialCropWindowRect(null);
            dUI84(BitmapFactory.decodeResource(getResources(), i10), i10, null, 1, 0);
        }
    }

    public void setImageUriAsync(Uri uri) {
        if (uri != null) {
            WeakReference weakReference = this.gWHlGdCk;
            com.paytmbank.imageupload.croptool.AAnYcst aAnYcst = weakReference != null ? (com.paytmbank.imageupload.croptool.AAnYcst) weakReference.get() : null;
            if (aAnYcst != null) {
                aAnYcst.cancel(true);
            }
            eLbhX59K();
            this.tEbMphw = null;
            this.vzUOf = 0;
            this.vo5p9AUA.setInitialCropWindowRect(null);
            WeakReference weakReference2 = new WeakReference(new com.paytmbank.imageupload.croptool.AAnYcst(this, uri));
            this.gWHlGdCk = weakReference2;
            ((com.paytmbank.imageupload.croptool.AAnYcst) weakReference2.get()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
            rJCQt16();
        }
    }

    public void setMaxZoom(int i10) {
        if (this.gzG2nSGx == i10 || i10 <= 0) {
            return;
        }
        this.gzG2nSGx = i10;
        q1ORKN(false, false);
        this.vo5p9AUA.invalidate();
    }

    public void setMultiTouchEnabled(boolean z10) {
        if (this.vo5p9AUA.uYRSwDm(z10)) {
            q1ORKN(false, false);
            this.vo5p9AUA.invalidate();
        }
    }

    public void setOnCropImageCompleteListener(LNd998w lNd998w) {
        this.lxTJQA = lNd998w;
    }

    public void setOnSetImageUriCompleteListener(GU39Hcg gU39Hcg) {
        this.aunfN = gU39Hcg;
    }

    public void setRotatedDegrees(int i10) {
        int i11 = this.zigsCJW;
        if (i11 != i10) {
            ivfTYNl(i10 - i11);
        }
    }

    public void setSaveBitmapToInstanceState(boolean z10) {
        this.lw3QOa = z10;
    }

    public void setScaleType(JQAVH jqavh) {
        if (jqavh != this.ytgMq) {
            this.ytgMq = jqavh;
            this.jac3rpKK = 1.0f;
            this.hPPIn = 0.0f;
            this.egwiL = 0.0f;
            this.vo5p9AUA.oyaOvpOs();
            requestLayout();
        }
    }

    public void setShowCropOverlay(boolean z10) {
        if (this.qLTwSRg != z10) {
            this.qLTwSRg = z10;
            mTWLV();
        }
    }

    public void setShowProgressBar(boolean z10) {
        if (this.kEFka3 != z10) {
            this.kEFka3 = z10;
            rJCQt16();
        }
    }

    public void setSnapRadius(float f10) {
        if (f10 >= 0.0f) {
            this.vo5p9AUA.setSnapRadius(f10);
        }
    }

    public final void uTIfLNK0() {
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

    public void uYRSwDm(int i10, int i11, HicDZW hicDZW) {
        if (this.lxTJQA == null) {
            throw new IllegalArgumentException("mOnCropImageCompleteListener is not set");
        }
        osx7Pl0E(i10, i11, hicDZW, null, null, 0);
    }

    public final void yxejkub(boolean z10) {
        if (this.dNE3s != null && !z10) {
            this.vo5p9AUA.ivfTYNl(getWidth(), getHeight(), (this.unpHX * 100.0f) / com.paytmbank.imageupload.croptool.RFQ3AA8.jdF33N(this.vskcqLTQ), (this.unpHX * 100.0f) / com.paytmbank.imageupload.croptool.RFQ3AA8.mK94T(this.vskcqLTQ));
        }
        this.vo5p9AUA.oZ7qYn(z10 ? null : this.fdmP9GD, getWidth(), getHeight());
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
            uTIfLNK0();
            int i10 = this.zigsCJW;
            if (i10 > 0) {
                this.gmzPK.postRotate(i10, com.paytmbank.imageupload.croptool.RFQ3AA8.c1pvtY(this.fdmP9GD), com.paytmbank.imageupload.croptool.RFQ3AA8.eImdmIyv(this.fdmP9GD));
                uTIfLNK0();
            }
            float fMin = Math.min(f10 / com.paytmbank.imageupload.croptool.RFQ3AA8.jdF33N(this.fdmP9GD), f11 / com.paytmbank.imageupload.croptool.RFQ3AA8.mK94T(this.fdmP9GD));
            JQAVH jqavh = this.ytgMq;
            if (jqavh == JQAVH.FIT_CENTER || ((jqavh == JQAVH.CENTER_INSIDE && fMin < 1.0f) || (fMin > 1.0f && this.nhkrxQ))) {
                this.gmzPK.postScale(fMin, fMin, com.paytmbank.imageupload.croptool.RFQ3AA8.c1pvtY(this.fdmP9GD), com.paytmbank.imageupload.croptool.RFQ3AA8.eImdmIyv(this.fdmP9GD));
                uTIfLNK0();
            }
            float f12 = this.ca3iT ? -this.jac3rpKK : this.jac3rpKK;
            float f13 = this.bBHqyf ? -this.jac3rpKK : this.jac3rpKK;
            this.gmzPK.postScale(f12, f13, com.paytmbank.imageupload.croptool.RFQ3AA8.c1pvtY(this.fdmP9GD), com.paytmbank.imageupload.croptool.RFQ3AA8.eImdmIyv(this.fdmP9GD));
            uTIfLNK0();
            this.gmzPK.mapRect(cropWindowRect);
            if (z10) {
                this.egwiL = f10 > com.paytmbank.imageupload.croptool.RFQ3AA8.jdF33N(this.fdmP9GD) ? 0.0f : Math.max(Math.min((f10 / 2.0f) - cropWindowRect.centerX(), -com.paytmbank.imageupload.croptool.RFQ3AA8.eTQUrp(this.fdmP9GD)), getWidth() - com.paytmbank.imageupload.croptool.RFQ3AA8.nyeBEo(this.fdmP9GD)) / f12;
                this.hPPIn = f11 <= com.paytmbank.imageupload.croptool.RFQ3AA8.mK94T(this.fdmP9GD) ? Math.max(Math.min((f11 / 2.0f) - cropWindowRect.centerY(), -com.paytmbank.imageupload.croptool.RFQ3AA8.wtGiK9b(this.fdmP9GD)), getHeight() - com.paytmbank.imageupload.croptool.RFQ3AA8.eszJ2B0a(this.fdmP9GD)) / f13 : 0.0f;
            } else {
                this.egwiL = Math.min(Math.max(this.egwiL * f12, -cropWindowRect.left), (-cropWindowRect.right) + f10) / f12;
                this.hPPIn = Math.min(Math.max(this.hPPIn * f13, -cropWindowRect.top), (-cropWindowRect.bottom) + f11) / f13;
            }
            this.gmzPK.postTranslate(this.egwiL * f12, this.hPPIn * f13);
            cropWindowRect.offset(this.egwiL * f12, this.hPPIn * f13);
            this.vo5p9AUA.setCropWindowRect(cropWindowRect);
            uTIfLNK0();
            this.vo5p9AUA.invalidate();
            if (z11) {
                this.pz7TsV.eszJ2B0a(this.fdmP9GD, this.gmzPK);
                this.njNibPNp.startAnimation(this.pz7TsV);
            } else {
                this.njNibPNp.setImageMatrix(this.gmzPK);
            }
            yxejkub(false);
        }
    }

    public void zPJpxWz(com.paytmbank.imageupload.croptool.AAnYcst.MY3jR mY3jR) {
        PBCropImageView pBCropImageView;
        this.gWHlGdCk = null;
        rJCQt16();
        if (mY3jR.ivfTYNl == null) {
            int i10 = mY3jR.zDWsfFRp;
            this.i2VlO = i10;
            pBCropImageView = this;
            pBCropImageView.dUI84(mY3jR.aXYSYCVY, 0, mY3jR.eszJ2B0a, mY3jR.eLbhX59K, i10);
        } else {
            pBCropImageView = this;
        }
        GU39Hcg gU39Hcg = pBCropImageView.aunfN;
        if (gU39Hcg != null) {
            gU39Hcg.fDw2PHn(this, mY3jR.eszJ2B0a, mY3jR.ivfTYNl);
        }
    }

    public PBCropImageView(Context context, AttributeSet attributeSet) {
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
        e eVar = null;
        Intent intent = context instanceof Activity ? ((Activity) context).getIntent() : null;
        if (intent != null && (bundleExtra = intent.getBundleExtra("CROP_IMAGE_EXTRA_BUNDLE")) != null) {
            eVar = (e) bundleExtra.getParcelable("CROP_IMAGE_EXTRA_OPTIONS");
        }
        if (eVar == null) {
            eVar = new e();
            if (attributeSet != null) {
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, NUIvmoc.PBCropImageView, 0, 0);
                try {
                    int i10 = NUIvmoc.PBCropImageView_pbcropFixAspectRatio;
                    eVar.ca3iT = typedArrayObtainStyledAttributes.getBoolean(i10, eVar.ca3iT);
                    int i11 = NUIvmoc.PBCropImageView_pbcropAspectRatioX;
                    eVar.bBHqyf = typedArrayObtainStyledAttributes.getInteger(i11, eVar.bBHqyf);
                    eVar.xnFvJEz = typedArrayObtainStyledAttributes.getInteger(NUIvmoc.PBCropImageView_pbcropAspectRatioY, eVar.xnFvJEz);
                    eVar.xINpNt2d = JQAVH.values()[typedArrayObtainStyledAttributes.getInt(NUIvmoc.PBCropImageView_pbcropScaleType, eVar.xINpNt2d.ordinal())];
                    eVar.pz7TsV = typedArrayObtainStyledAttributes.getBoolean(NUIvmoc.PBCropImageView_pbcropAutoZoomEnabled, eVar.pz7TsV);
                    eVar.dNE3s = typedArrayObtainStyledAttributes.getBoolean(NUIvmoc.PBCropImageView_pbcropMultiTouchEnabled, eVar.dNE3s);
                    eVar.i2VlO = typedArrayObtainStyledAttributes.getInteger(NUIvmoc.PBCropImageView_pbcropMaxZoom, eVar.i2VlO);
                    eVar.njNibPNp = AAnYcst.values()[typedArrayObtainStyledAttributes.getInt(NUIvmoc.PBCropImageView_pbcropShape, eVar.njNibPNp.ordinal())];
                    eVar.zYD7SXW6 = RFQ3AA8.values()[typedArrayObtainStyledAttributes.getInt(NUIvmoc.PBCropImageView_pbcropGuidelines, eVar.zYD7SXW6.ordinal())];
                    eVar.vo5p9AUA = typedArrayObtainStyledAttributes.getDimension(NUIvmoc.PBCropImageView_pbcropSnapRadius, eVar.vo5p9AUA);
                    eVar.gmzPK = typedArrayObtainStyledAttributes.getDimension(NUIvmoc.PBCropImageView_pbcropTouchRadius, eVar.gmzPK);
                    eVar.zigsCJW = typedArrayObtainStyledAttributes.getFloat(NUIvmoc.PBCropImageView_pbcropInitialCropWindowPaddingRatio, eVar.zigsCJW);
                    eVar.cOkM2 = typedArrayObtainStyledAttributes.getDimension(NUIvmoc.PBCropImageView_pbcropBorderLineThickness, eVar.cOkM2);
                    eVar.sRtu3PUY = typedArrayObtainStyledAttributes.getInteger(NUIvmoc.PBCropImageView_pbcropBorderLineColor, eVar.sRtu3PUY);
                    int i12 = NUIvmoc.PBCropImageView_pbcropBorderCornerThickness;
                    eVar.ytgMq = typedArrayObtainStyledAttributes.getDimension(i12, eVar.ytgMq);
                    eVar.lw3QOa = typedArrayObtainStyledAttributes.getDimension(NUIvmoc.PBCropImageView_pbcropBorderCornerOffset, eVar.lw3QOa);
                    eVar.qLTwSRg = typedArrayObtainStyledAttributes.getDimension(NUIvmoc.PBCropImageView_pbcropBorderCornerLength, eVar.qLTwSRg);
                    eVar.kEFka3 = typedArrayObtainStyledAttributes.getInteger(NUIvmoc.PBCropImageView_pbcropBorderCornerColor, eVar.kEFka3);
                    eVar.nhkrxQ = typedArrayObtainStyledAttributes.getDimension(NUIvmoc.PBCropImageView_pbcropGuidelinesThickness, eVar.nhkrxQ);
                    eVar.gzG2nSGx = typedArrayObtainStyledAttributes.getInteger(NUIvmoc.PBCropImageView_pbcropGuidelinesColor, eVar.gzG2nSGx);
                    eVar.aunfN = typedArrayObtainStyledAttributes.getInteger(NUIvmoc.PBCropImageView_pbcropBackgroundColor, eVar.aunfN);
                    eVar.fdmP9GD = typedArrayObtainStyledAttributes.getBoolean(NUIvmoc.PBCropImageView_pbcropShowCropOverlay, this.qLTwSRg);
                    eVar.vskcqLTQ = typedArrayObtainStyledAttributes.getBoolean(NUIvmoc.PBCropImageView_pbcropShowProgressBar, this.kEFka3);
                    eVar.ytgMq = typedArrayObtainStyledAttributes.getDimension(i12, eVar.ytgMq);
                    eVar.lxTJQA = (int) typedArrayObtainStyledAttributes.getDimension(NUIvmoc.PBCropImageView_pbcropMinCropWindowWidth, eVar.lxTJQA);
                    eVar.c7YX1WU9 = (int) typedArrayObtainStyledAttributes.getDimension(NUIvmoc.PBCropImageView_pbcropMinCropWindowHeight, eVar.c7YX1WU9);
                    eVar.unpHX = (int) typedArrayObtainStyledAttributes.getFloat(NUIvmoc.PBCropImageView_pbcropMinCropResultWidthPX, eVar.unpHX);
                    eVar.jac3rpKK = (int) typedArrayObtainStyledAttributes.getFloat(NUIvmoc.PBCropImageView_pbcropMinCropResultHeightPX, eVar.jac3rpKK);
                    eVar.egwiL = (int) typedArrayObtainStyledAttributes.getFloat(NUIvmoc.PBCropImageView_pbcropMaxCropResultWidthPX, eVar.egwiL);
                    eVar.hPPIn = (int) typedArrayObtainStyledAttributes.getFloat(NUIvmoc.PBCropImageView_pbcropMaxCropResultHeightPX, eVar.hPPIn);
                    int i13 = NUIvmoc.PBCropImageView_pbcropFlipHorizontally;
                    eVar.qIFPdAS = typedArrayObtainStyledAttributes.getBoolean(i13, eVar.qIFPdAS);
                    eVar.rIHX3 = typedArrayObtainStyledAttributes.getBoolean(i13, eVar.rIHX3);
                    this.lw3QOa = typedArrayObtainStyledAttributes.getBoolean(NUIvmoc.PBCropImageView_pbcropSaveBitmapToInstanceState, this.lw3QOa);
                    if (typedArrayObtainStyledAttributes.hasValue(i11) && typedArrayObtainStyledAttributes.hasValue(i11) && !typedArrayObtainStyledAttributes.hasValue(i10)) {
                        eVar.ca3iT = true;
                    }
                    typedArrayObtainStyledAttributes.recycle();
                } catch (Throwable th2) {
                    typedArrayObtainStyledAttributes.recycle();
                    throw th2;
                }
            }
        }
        eVar.eszJ2B0a();
        this.ytgMq = eVar.xINpNt2d;
        this.nhkrxQ = eVar.pz7TsV;
        this.gzG2nSGx = eVar.i2VlO;
        this.qLTwSRg = eVar.fdmP9GD;
        this.kEFka3 = eVar.vskcqLTQ;
        this.ca3iT = eVar.qIFPdAS;
        this.bBHqyf = eVar.rIHX3;
        View viewInflate = LayoutInflater.from(context).inflate(U080F.kyc_crop_image_view, (ViewGroup) this, true);
        ImageView imageView = (ImageView) viewInflate.findViewById(SFMiYa.ImageView_image);
        this.njNibPNp = imageView;
        imageView.setScaleType(ImageView.ScaleType.MATRIX);
        CropOverlayView cropOverlayView = (CropOverlayView) viewInflate.findViewById(SFMiYa.CropOverlayView);
        this.vo5p9AUA = cropOverlayView;
        cropOverlayView.setCropWindowChangeListener(new CropOverlayView.MY3jR() { // from class: n8.AAnYcst
            @Override // com.paytmbank.imageupload.croptool.CropOverlayView.MY3jR
            public final void a(boolean z10) {
                this.eszJ2B0a.qLLw0g(z10);
            }
        });
        cropOverlayView.setInitialAttributeValues(eVar);
        this.xINpNt2d = (ProgressBar) viewInflate.findViewById(SFMiYa.CropProgressBar);
        rJCQt16();
    }

    public void setOnCropWindowChangedListener(W7Cnq5 w7Cnq5) {
    }

    public void setOnSetCropOverlayMovedListener(N1vNRFSd n1vNRFSd) {
    }

    public void setOnSetCropOverlayReleasedListener(XbU7b xbU7b) {
    }
}
