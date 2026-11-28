package p473pe;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.ImageView;
import net.one97.paytm.landingpage.utils.croptool.CropOverlayView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst extends Animation implements Animation.AnimationListener {
    public final ImageView njNibPNp;
    public final CropOverlayView vo5p9AUA;
    public final float[] gmzPK = new float[8];
    public final float[] zYD7SXW6 = new float[8];
    public final RectF xINpNt2d = new RectF();
    public final RectF fdmP9GD = new RectF();
    public final float[] vskcqLTQ = new float[9];
    public final float[] pz7TsV = new float[9];
    public final RectF dNE3s = new RectF();
    public final float[] i2VlO = new float[8];
    public final float[] zigsCJW = new float[9];

    public AAnYcst(ImageView imageView, CropOverlayView cropOverlayView) {
        this.njNibPNp = imageView;
        this.vo5p9AUA = cropOverlayView;
        setDuration(300L);
        setFillAfter(true);
        setInterpolator(new AccelerateDecelerateInterpolator());
        setAnimationListener(this);
    }

    public void aXYSYCVY(float[] fArr, Matrix matrix) {
        reset();
        System.arraycopy(fArr, 0, this.gmzPK, 0, 8);
        this.xINpNt2d.set(this.vo5p9AUA.getCropWindowRect());
        matrix.getValues(this.vskcqLTQ);
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f10, Transformation transformation) {
        float[] fArr;
        RectF rectF = this.dNE3s;
        RectF rectF2 = this.xINpNt2d;
        float f11 = rectF2.left;
        RectF rectF3 = this.fdmP9GD;
        rectF.left = f11 + ((rectF3.left - f11) * f10);
        float f12 = rectF2.top;
        rectF.top = f12 + ((rectF3.top - f12) * f10);
        float f13 = rectF2.right;
        rectF.right = f13 + ((rectF3.right - f13) * f10);
        float f14 = rectF2.bottom;
        rectF.bottom = f14 + ((rectF3.bottom - f14) * f10);
        this.vo5p9AUA.setCropWindowRect(rectF);
        int i10 = 0;
        int i11 = 0;
        while (true) {
            fArr = this.i2VlO;
            if (i11 >= fArr.length) {
                break;
            }
            float f15 = this.gmzPK[i11];
            fArr[i11] = f15 + ((this.zYD7SXW6[i11] - f15) * f10);
            i11++;
        }
        this.vo5p9AUA.setBounds(fArr, this.njNibPNp.getWidth(), this.njNibPNp.getHeight());
        while (true) {
            float[] fArr2 = this.zigsCJW;
            if (i10 >= fArr2.length) {
                Matrix imageMatrix = this.njNibPNp.getImageMatrix();
                imageMatrix.setValues(this.zigsCJW);
                this.njNibPNp.setImageMatrix(imageMatrix);
                this.njNibPNp.invalidate();
                this.vo5p9AUA.invalidate();
                return;
            }
            float f16 = this.vskcqLTQ[i10];
            fArr2[i10] = f16 + ((this.pz7TsV[i10] - f16) * f10);
            i10++;
        }
    }

    public void eszJ2B0a(float[] fArr, Matrix matrix) {
        System.arraycopy(fArr, 0, this.zYD7SXW6, 0, 8);
        this.fdmP9GD.set(this.vo5p9AUA.getCropWindowRect());
        matrix.getValues(this.pz7TsV);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        this.njNibPNp.clearAnimation();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
