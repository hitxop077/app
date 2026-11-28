package u0o4ehiy;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.renderscript.Allocation;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class VI3TfJlk {
    public static final mo6arccs.AAnYcst eszJ2B0a = new mo6arccs.AAnYcst("WidgetUtil");

    public static Drawable aXYSYCVY(Context context, int i10, int i11) {
        return eLbhX59K(context, i10, i11, 0, R.color.white);
    }

    public static Drawable eLbhX59K(Context context, int i10, int i11, int i12, int i13) {
        int iELbhX59K;
        ColorStateList colorStateList;
        Drawable drawableJAM6dcNA = kvnq9ju.MY3jR.jAM6dcNA(context.getResources().getDrawable(i11).mutate());
        kvnq9ju.MY3jR.mTWLV(drawableJAM6dcNA, PorterDuff.Mode.SRC_IN);
        if (i10 != 0) {
            colorStateList = fc6oya3h.RFQ3AA8.zDWsfFRp(context, i10);
        } else {
            if (i12 != 0) {
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{i12});
                iELbhX59K = typedArrayObtainStyledAttributes.getColor(0, 0);
                typedArrayObtainStyledAttributes.recycle();
            } else {
                iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(context, i13);
            }
            colorStateList = new ColorStateList(new int[][]{new int[]{R.attr.state_enabled}, new int[]{-16842910}}, new int[]{iELbhX59K, xg1i86h.LNd998w.mTWLV(iELbhX59K, 128)});
        }
        kvnq9ju.MY3jR.yxejkub(drawableJAM6dcNA, colorStateList);
        return drawableJAM6dcNA;
    }

    public static Bitmap eszJ2B0a(Context context, Bitmap bitmap, float f10, float f11) {
        mo6arccs.AAnYcst aAnYcst = eszJ2B0a;
        aAnYcst.eszJ2B0a("Begin blurring bitmap %s, original width = %d, original height = %d.", bitmap, Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()));
        int iRound = Math.round(bitmap.getWidth() * 0.25f);
        int iRound2 = Math.round(bitmap.getHeight() * 0.25f);
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, iRound, iRound2, false);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iRound, iRound2, bitmapCreateScaledBitmap.getConfig());
        RenderScript renderScriptCreate = RenderScript.create(context);
        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateScaledBitmap);
        Allocation allocationCreateTyped = Allocation.createTyped(renderScriptCreate, allocationCreateFromBitmap.getType());
        ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, allocationCreateFromBitmap.getElement());
        scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
        scriptIntrinsicBlurCreate.setRadius(7.5f);
        scriptIntrinsicBlurCreate.forEach(allocationCreateTyped);
        allocationCreateTyped.copyTo(bitmapCreateBitmap);
        renderScriptCreate.destroy();
        aAnYcst.eszJ2B0a("End blurring bitmap %s, original width = %d, original height = %d.", bitmapCreateScaledBitmap, Integer.valueOf(iRound), Integer.valueOf(iRound2));
        return bitmapCreateBitmap;
    }
}
