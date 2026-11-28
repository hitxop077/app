package coil.util;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class VVpVRy {
    public static final VVpVRy eszJ2B0a = new VVpVRy();

    public final boolean aXYSYCVY(Bitmap bitmap, Bitmap.Config config) {
        return bitmap.getConfig() == MY3jR.ivfTYNl(config);
    }

    public final boolean eLbhX59K(boolean z10, Bitmap bitmap, l2hxr7s.GU39Hcg gU39Hcg, l2hxr7s.W7Cnq5 w7Cnq5) {
        if (z10) {
            return true;
        }
        return coil.decode.GU39Hcg.eLbhX59K(bitmap.getWidth(), bitmap.getHeight(), l2hxr7s.AAnYcst.eszJ2B0a(gU39Hcg) ? bitmap.getWidth() : Lx1jI.mK94T(gU39Hcg.zDWsfFRp(), w7Cnq5), l2hxr7s.AAnYcst.eszJ2B0a(gU39Hcg) ? bitmap.getHeight() : Lx1jI.mK94T(gU39Hcg.eLbhX59K(), w7Cnq5), w7Cnq5) == 1.0d;
    }

    public final Bitmap eszJ2B0a(Drawable drawable, Bitmap.Config config, l2hxr7s.GU39Hcg gU39Hcg, l2hxr7s.W7Cnq5 w7Cnq5, boolean z10) {
        if (drawable instanceof BitmapDrawable) {
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            if (aXYSYCVY(bitmap, config) && eLbhX59K(z10, bitmap, gU39Hcg, w7Cnq5)) {
                return bitmap;
            }
        }
        Drawable drawableMutate = drawable.mutate();
        int iYxejkub = Lx1jI.yxejkub(drawableMutate);
        int i10 = ConstantsKt.MINIMUM_BLOCK_SIZE;
        if (iYxejkub <= 0) {
            iYxejkub = 512;
        }
        int iRjljd6i = Lx1jI.rjljd6i(drawableMutate);
        if (iRjljd6i > 0) {
            i10 = iRjljd6i;
        }
        double dELbhX59K = coil.decode.GU39Hcg.eLbhX59K(iYxejkub, i10, l2hxr7s.AAnYcst.eszJ2B0a(gU39Hcg) ? iYxejkub : Lx1jI.mK94T(gU39Hcg.zDWsfFRp(), w7Cnq5), l2hxr7s.AAnYcst.eszJ2B0a(gU39Hcg) ? i10 : Lx1jI.mK94T(gU39Hcg.eLbhX59K(), w7Cnq5), w7Cnq5);
        int iRoundToInt = MathKt.roundToInt(((double) iYxejkub) * dELbhX59K);
        int iRoundToInt2 = MathKt.roundToInt(dELbhX59K * ((double) i10));
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iRoundToInt, iRoundToInt2, MY3jR.ivfTYNl(config));
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(width, height, config)");
        Rect bounds = drawableMutate.getBounds();
        int i11 = bounds.left;
        int i12 = bounds.top;
        int i13 = bounds.right;
        int i14 = bounds.bottom;
        drawableMutate.setBounds(0, 0, iRoundToInt, iRoundToInt2);
        drawableMutate.draw(new Canvas(bitmapCreateBitmap));
        drawableMutate.setBounds(i11, i12, i13, i14);
        return bitmapCreateBitmap;
    }
}
