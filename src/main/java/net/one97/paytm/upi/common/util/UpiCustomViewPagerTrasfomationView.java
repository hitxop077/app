package net.one97.paytm.upi.common.util;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class UpiCustomViewPagerTrasfomationView extends ViewPager implements ViewPager.JQAVH {
    public boolean gmzPK;
    public float njNibPNp;
    public int vo5p9AUA;
    public float xINpNt2d;
    public boolean zYD7SXW6;

    public UpiCustomViewPagerTrasfomationView(Context context) {
        this(context, null);
    }

    public int dp2px(Resources resources, int i10) {
        return (int) TypedValue.applyDimension(1, i10, resources.getDisplayMetrics());
    }

    public void setAnimationEnabled(boolean z10) {
        this.gmzPK = z10;
    }

    public void setFadeEnabled(boolean z10) {
        this.zYD7SXW6 = z10;
    }

    public void setFadeFactor(float f10) {
        this.xINpNt2d = f10;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setPageMargin(int i10) {
        this.vo5p9AUA = i10;
        setPadding(i10, i10, i10, i10);
    }

    @Override // androidx.viewpager.widget.ViewPager.JQAVH
    public void transformPage(View view, float f10) {
        int i10 = this.vo5p9AUA;
        if (i10 <= 0 || !this.gmzPK) {
            return;
        }
        view.setPadding(i10 / 3, i10 / 3, i10 / 3, i10 / 3);
        if (this.njNibPNp == 0.0f && f10 > 0.0f && f10 < 1.0f) {
            this.njNibPNp = f10;
        }
        float f11 = f10 - this.njNibPNp;
        float fAbs = Math.abs(f11);
        if (f11 <= -1.0f || f11 >= 1.0f) {
            if (this.zYD7SXW6) {
                view.setAlpha(this.xINpNt2d);
            }
        } else if (f11 == 0.0f) {
            view.setScaleX(this.njNibPNp + 1.0f);
            view.setScaleY(this.njNibPNp + 1.0f);
            view.setAlpha(1.0f);
        } else {
            float f12 = 1.0f - fAbs;
            view.setScaleX((this.njNibPNp * f12) + 1.0f);
            view.setScaleY((this.njNibPNp * f12) + 1.0f);
            if (this.zYD7SXW6) {
                view.setAlpha(Math.max(this.xINpNt2d, f12));
            }
        }
    }

    public UpiCustomViewPagerTrasfomationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.njNibPNp = 0.0f;
        this.gmzPK = true;
        this.zYD7SXW6 = false;
        this.xINpNt2d = 0.5f;
        setClipChildren(false);
        setClipToPadding(false);
        setOverScrollMode(2);
        setPageTransformer(false, this);
        setOffscreenPageLimit(3);
        int iDp2px = dp2px(context.getResources(), 25);
        this.vo5p9AUA = iDp2px;
        setPadding(iDp2px, 15, iDp2px, 20);
    }
}
