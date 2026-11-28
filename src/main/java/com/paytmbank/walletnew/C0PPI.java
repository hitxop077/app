package com.paytmbank.walletnew;

import android.view.View;
import androidx.viewpager.widget.ViewPager;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class C0PPI implements ViewPager.JQAVH {
    public final float njNibPNp = 0.85f;
    public final float vo5p9AUA = 0.5f;

    @Override // androidx.viewpager.widget.ViewPager.JQAVH
    public void transformPage(View view, float f10) {
        Intrinsics.checkNotNullParameter(view, "view");
        int width = view.getWidth();
        int height = view.getHeight();
        if (f10 < -1.0f) {
            view.setAlpha(0.0f);
            return;
        }
        if (f10 > 1.0f) {
            view.setAlpha(0.0f);
            return;
        }
        float f11 = 1;
        float fMax = Math.max(this.njNibPNp, f11 - Math.abs(f10));
        float f12 = f11 - fMax;
        float f13 = 2;
        float f14 = (height * f12) / f13;
        float f15 = (width * f12) / f13;
        if (f10 < 0.0f) {
            view.setTranslationX(f15 - (f14 / f13));
        } else {
            view.setTranslationX((-f15) + (f14 / f13));
        }
        view.setScaleX(fMax);
        view.setScaleY(fMax);
        float f16 = this.vo5p9AUA;
        float f17 = this.njNibPNp;
        view.setAlpha(f16 + (((fMax - f17) / (f11 - f17)) * (f11 - f16)));
    }
}
