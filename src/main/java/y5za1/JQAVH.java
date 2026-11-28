package y5za1;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JQAVH extends XbU7b {
    public int eLbhX59K = 0;
    public static final int[] zDWsfFRp = {1};
    public static final int[] ivfTYNl = {1, 0};

    @Override // y5za1.XbU7b
    public com.google.android.material.carousel.AAnYcst dUI84(AAnYcst aAnYcst, View view) {
        float fEszJ2B0a = aAnYcst.eszJ2B0a();
        if (aAnYcst.zDWsfFRp()) {
            fEszJ2B0a = aAnYcst.rjljd6i();
        }
        float f10 = fEszJ2B0a;
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        float f11 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        float measuredHeight = view.getMeasuredHeight();
        if (aAnYcst.zDWsfFRp()) {
            f11 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            measuredHeight = view.getMeasuredWidth();
        }
        float f12 = f11;
        float fZDWsfFRp = zDWsfFRp() + f12;
        float fMax = Math.max(eLbhX59K() + f12, fZDWsfFRp);
        float fMin = Math.min(measuredHeight + f12, f10);
        float fAXYSYCVY = znp7wap.MY3jR.aXYSYCVY((measuredHeight / 3.0f) + f12, fZDWsfFRp + f12, fMax + f12);
        float f13 = (fMin + fAXYSYCVY) / 2.0f;
        int[] iArrEszJ2B0a = zDWsfFRp;
        if (f10 < 2.0f * fZDWsfFRp) {
            iArrEszJ2B0a = new int[]{0};
        }
        int[] iArrEszJ2B0a2 = ivfTYNl;
        if (aAnYcst.qLLw0g() == 1) {
            iArrEszJ2B0a = XbU7b.eszJ2B0a(iArrEszJ2B0a);
            iArrEszJ2B0a2 = XbU7b.eszJ2B0a(iArrEszJ2B0a2);
        }
        int[] iArr = iArrEszJ2B0a2;
        int[] iArr2 = iArrEszJ2B0a;
        int iMax = (int) Math.max(1.0d, Math.floor(((f10 - (com.google.android.material.carousel.MY3jR.rjljd6i(iArr) * f13)) - (com.google.android.material.carousel.MY3jR.rjljd6i(iArr2) * fMax)) / fMin));
        int iCeil = (int) Math.ceil(f10 / fMin);
        int i10 = (iCeil - iMax) + 1;
        int[] iArr3 = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            iArr3[i11] = iCeil - i11;
        }
        MY3jR mY3jRELbhX59K = MY3jR.eLbhX59K(f10, fAXYSYCVY, fZDWsfFRp, fMax, iArr2, f13, iArr, fMin, iArr3);
        this.eLbhX59K = mY3jRELbhX59K.ivfTYNl();
        if (rjljd6i(mY3jRELbhX59K, aAnYcst.getItemCount())) {
            mY3jRELbhX59K = MY3jR.eLbhX59K(f10, fAXYSYCVY, fZDWsfFRp, fMax, new int[]{mY3jRELbhX59K.eLbhX59K}, f13, new int[]{mY3jRELbhX59K.zDWsfFRp}, fMin, new int[]{mY3jRELbhX59K.dUI84});
        }
        return com.google.android.material.carousel.MY3jR.zDWsfFRp(view.getContext(), f12, f10, mY3jRELbhX59K, aAnYcst.qLLw0g());
    }

    @Override // y5za1.XbU7b
    public boolean oZ7qYn(AAnYcst aAnYcst, int i10) {
        if (i10 >= this.eLbhX59K || aAnYcst.getItemCount() < this.eLbhX59K) {
            return i10 >= this.eLbhX59K && aAnYcst.getItemCount() < this.eLbhX59K;
        }
        return true;
    }

    public boolean rjljd6i(MY3jR mY3jR, int i10) {
        int iIvfTYNl = mY3jR.ivfTYNl() - i10;
        boolean z10 = iIvfTYNl > 0 && (mY3jR.eLbhX59K > 0 || mY3jR.zDWsfFRp > 1);
        while (iIvfTYNl > 0) {
            int i11 = mY3jR.eLbhX59K;
            if (i11 > 0) {
                mY3jR.eLbhX59K = i11 - 1;
            } else {
                int i12 = mY3jR.zDWsfFRp;
                if (i12 > 1) {
                    mY3jR.zDWsfFRp = i12 - 1;
                }
            }
            iIvfTYNl--;
        }
        return z10;
    }
}
