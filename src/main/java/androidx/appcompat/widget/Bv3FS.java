package androidx.appcompat.widget;

import android.R;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.graphics.drawable.shapes.Shape;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class Bv3FS {
    public static final int[] eLbhX59K = {R.attr.indeterminateDrawable, R.attr.progressDrawable};
    public Bitmap aXYSYCVY;
    public final ProgressBar eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class MY3jR {
        public static void eszJ2B0a(LayerDrawable layerDrawable, LayerDrawable layerDrawable2, int i10) {
            layerDrawable2.setLayerGravity(i10, layerDrawable.getLayerGravity(i10));
            layerDrawable2.setLayerWidth(i10, layerDrawable.getLayerWidth(i10));
            layerDrawable2.setLayerHeight(i10, layerDrawable.getLayerHeight(i10));
            layerDrawable2.setLayerInsetLeft(i10, layerDrawable.getLayerInsetLeft(i10));
            layerDrawable2.setLayerInsetRight(i10, layerDrawable.getLayerInsetRight(i10));
            layerDrawable2.setLayerInsetTop(i10, layerDrawable.getLayerInsetTop(i10));
            layerDrawable2.setLayerInsetBottom(i10, layerDrawable.getLayerInsetBottom(i10));
            layerDrawable2.setLayerInsetStart(i10, layerDrawable.getLayerInsetStart(i10));
            layerDrawable2.setLayerInsetEnd(i10, layerDrawable.getLayerInsetEnd(i10));
        }
    }

    public Bv3FS(ProgressBar progressBar) {
        this.eszJ2B0a = progressBar;
    }

    public Bitmap aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public void eLbhX59K(AttributeSet attributeSet, int i10) {
        UvR31Td uvR31TdBsO5Vo = UvR31Td.bsO5Vo(this.eszJ2B0a.getContext(), attributeSet, eLbhX59K, i10, 0);
        Drawable drawableOZ7qYn = uvR31TdBsO5Vo.oZ7qYn(0);
        if (drawableOZ7qYn != null) {
            this.eszJ2B0a.setIndeterminateDrawable(ivfTYNl(drawableOZ7qYn));
        }
        Drawable drawableOZ7qYn2 = uvR31TdBsO5Vo.oZ7qYn(1);
        if (drawableOZ7qYn2 != null) {
            this.eszJ2B0a.setProgressDrawable(zDWsfFRp(drawableOZ7qYn2, false));
        }
        uvR31TdBsO5Vo.c1pvtY();
    }

    public final Shape eszJ2B0a() {
        return new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null);
    }

    public final Drawable ivfTYNl(Drawable drawable) {
        if (!(drawable instanceof AnimationDrawable)) {
            return drawable;
        }
        AnimationDrawable animationDrawable = (AnimationDrawable) drawable;
        int numberOfFrames = animationDrawable.getNumberOfFrames();
        AnimationDrawable animationDrawable2 = new AnimationDrawable();
        animationDrawable2.setOneShot(animationDrawable.isOneShot());
        for (int i10 = 0; i10 < numberOfFrames; i10++) {
            Drawable drawableZDWsfFRp = zDWsfFRp(animationDrawable.getFrame(i10), true);
            drawableZDWsfFRp.setLevel(ModuleDescriptor.MODULE_VERSION);
            animationDrawable2.addFrame(drawableZDWsfFRp, animationDrawable.getDuration(i10));
        }
        animationDrawable2.setLevel(ModuleDescriptor.MODULE_VERSION);
        return animationDrawable2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Drawable zDWsfFRp(Drawable drawable, boolean z10) {
        if (drawable instanceof kvnq9ju.XbU7b) {
            kvnq9ju.XbU7b xbU7b = (kvnq9ju.XbU7b) drawable;
            Drawable drawableAXYSYCVY = xbU7b.aXYSYCVY();
            if (drawableAXYSYCVY != null) {
                xbU7b.eszJ2B0a(zDWsfFRp(drawableAXYSYCVY, z10));
                return drawable;
            }
        } else {
            if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                Drawable[] drawableArr = new Drawable[numberOfLayers];
                for (int i10 = 0; i10 < numberOfLayers; i10++) {
                    int id2 = layerDrawable.getId(i10);
                    drawableArr[i10] = zDWsfFRp(layerDrawable.getDrawable(i10), id2 == 16908301 || id2 == 16908303);
                }
                LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
                for (int i11 = 0; i11 < numberOfLayers; i11++) {
                    layerDrawable2.setId(i11, layerDrawable.getId(i11));
                    MY3jR.eszJ2B0a(layerDrawable, layerDrawable2, i11);
                }
                return layerDrawable2;
            }
            if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                Bitmap bitmap = bitmapDrawable.getBitmap();
                if (this.aXYSYCVY == null) {
                    this.aXYSYCVY = bitmap;
                }
                ShapeDrawable shapeDrawable = new ShapeDrawable(eszJ2B0a());
                shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
                shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
                return z10 ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
            }
        }
        return drawable;
    }
}
