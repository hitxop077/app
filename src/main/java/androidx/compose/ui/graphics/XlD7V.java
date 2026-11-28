package androidx.compose.ui.graphics;

import android.graphics.RenderEffect;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XlD7V {
    public static final XlD7V eszJ2B0a = new XlD7V();

    public final RenderEffect aXYSYCVY(IeqQhX ieqQhX, long j10) {
        return ieqQhX == null ? RenderEffect.createOffsetEffect(fu36n3.W7Cnq5.uTIfLNK0(j10), fu36n3.W7Cnq5.uYRSwDm(j10)) : RenderEffect.createOffsetEffect(fu36n3.W7Cnq5.uTIfLNK0(j10), fu36n3.W7Cnq5.uYRSwDm(j10), ieqQhX.eszJ2B0a());
    }

    public final RenderEffect eszJ2B0a(IeqQhX ieqQhX, float f10, float f11, int i10) {
        return ieqQhX == null ? RenderEffect.createBlurEffect(f10, f11, DrXCNOo9.eszJ2B0a(i10)) : RenderEffect.createBlurEffect(f10, f11, ieqQhX.eszJ2B0a(), DrXCNOo9.eszJ2B0a(i10));
    }
}
