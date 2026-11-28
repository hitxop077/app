package org.jetbrains.compose.resources;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.compose.ui.graphics.YcaGN;
import androidx.compose.ui.graphics.ZwLPSrZ;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class GU39Hcg {
    public static final AliKj1I aXYSYCVY(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        throw new IllegalStateException("Android platform doesn't support SVG format.");
    }

    public static final androidx.compose.ui.graphics.painter.LNd998w eLbhX59K(AliKj1I aliKj1I, fxz8mb.LNd998w density) {
        Intrinsics.checkNotNullParameter(aliKj1I, "<this>");
        Intrinsics.checkNotNullParameter(density, "density");
        throw new IllegalStateException("Android platform doesn't support SVG format.");
    }

    public static final ZwLPSrZ eszJ2B0a(byte[] bArr, int i10, int i11) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        BitmapFactory.Options options = new BitmapFactory.Options();
        if (i10 > i11) {
            options.inDensity = i10;
            options.inTargetDensity = i11;
        }
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeByteArray, "decodeByteArray(...)");
        return YcaGN.eLbhX59K(bitmapDecodeByteArray);
    }
}
