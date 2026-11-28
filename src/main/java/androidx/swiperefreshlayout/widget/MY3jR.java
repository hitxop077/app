package androidx.swiperefreshlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.view.animation.Animation;
import android.widget.ImageView;
import androidx.core.view.B7egvu;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class MY3jR extends ImageView {
    public int gmzPK;
    public Animation.AnimationListener njNibPNp;
    public int vo5p9AUA;

    /* JADX INFO: renamed from: androidx.swiperefreshlayout.widget.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C0716MY3jR extends OvalShape {
        public MY3jR gmzPK;
        public Paint njNibPNp = new Paint();
        public int vo5p9AUA;

        public C0716MY3jR(MY3jR mY3jR, int i10) {
            this.gmzPK = mY3jR;
            this.vo5p9AUA = i10;
            eszJ2B0a((int) rect().width());
        }

        @Override // android.graphics.drawable.shapes.OvalShape, android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        public void draw(Canvas canvas, Paint paint) {
            int width = this.gmzPK.getWidth() / 2;
            float f10 = width;
            float height = this.gmzPK.getHeight() / 2;
            canvas.drawCircle(f10, height, f10, this.njNibPNp);
            canvas.drawCircle(f10, height, width - this.vo5p9AUA, paint);
        }

        public final void eszJ2B0a(int i10) {
            float f10 = i10 / 2;
            this.njNibPNp.setShader(new RadialGradient(f10, f10, this.vo5p9AUA, new int[]{1023410176, 0}, (float[]) null, Shader.TileMode.CLAMP));
        }

        @Override // android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        public void onResize(float f10, float f11) {
            super.onResize(f10, f11);
            eszJ2B0a((int) f10);
        }
    }

    public MY3jR(Context context) {
        ShapeDrawable shapeDrawable;
        super(context);
        float f10 = getContext().getResources().getDisplayMetrics().density;
        int i10 = (int) (1.75f * f10);
        int i11 = (int) (0.0f * f10);
        this.vo5p9AUA = (int) (3.5f * f10);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(hao5dbd.MY3jR.SwipeRefreshLayout);
        this.gmzPK = typedArrayObtainStyledAttributes.getColor(hao5dbd.MY3jR.SwipeRefreshLayout_swipeRefreshLayoutProgressSpinnerBackgroundColor, -328966);
        typedArrayObtainStyledAttributes.recycle();
        if (eszJ2B0a()) {
            shapeDrawable = new ShapeDrawable(new OvalShape());
            B7egvu.cNOKsX(this, f10 * 4.0f);
        } else {
            ShapeDrawable shapeDrawable2 = new ShapeDrawable(new C0716MY3jR(this, this.vo5p9AUA));
            setLayerType(1, shapeDrawable2.getPaint());
            shapeDrawable2.getPaint().setShadowLayer(this.vo5p9AUA, i11, i10, 503316480);
            int i12 = this.vo5p9AUA;
            setPadding(i12, i12, i12, i12);
            shapeDrawable = shapeDrawable2;
        }
        shapeDrawable.getPaint().setColor(this.gmzPK);
        B7egvu.ax4dV(this, shapeDrawable);
    }

    public void aXYSYCVY(Animation.AnimationListener animationListener) {
        this.njNibPNp = animationListener;
    }

    public final boolean eszJ2B0a() {
        return true;
    }

    @Override // android.view.View
    public void onAnimationEnd() {
        super.onAnimationEnd();
        Animation.AnimationListener animationListener = this.njNibPNp;
        if (animationListener != null) {
            animationListener.onAnimationEnd(getAnimation());
        }
    }

    @Override // android.view.View
    public void onAnimationStart() {
        super.onAnimationStart();
        Animation.AnimationListener animationListener = this.njNibPNp;
        if (animationListener != null) {
            animationListener.onAnimationStart(getAnimation());
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (eszJ2B0a()) {
            return;
        }
        setMeasuredDimension(getMeasuredWidth() + (this.vo5p9AUA * 2), getMeasuredHeight() + (this.vo5p9AUA * 2));
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        if (getBackground() instanceof ShapeDrawable) {
            ((ShapeDrawable) getBackground()).getPaint().setColor(i10);
            this.gmzPK = i10;
        }
    }
}
