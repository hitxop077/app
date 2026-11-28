package szvhyr;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.B7egvu;
import androidx.core.view.FjjWA4N;
import androidx.core.view.HTDmd;
import androidx.core.view.RNKsLmd;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class N1vNRFSd {
    public final ArrayList aXYSYCVY = new ArrayList();
    public xg1i86h.N1vNRFSd eLbhX59K;
    public final View eszJ2B0a;
    public int ivfTYNl;
    public xg1i86h.N1vNRFSd zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends FjjWA4N.AAnYcst {
        public final HashMap gmzPK;

        public AAnYcst(int i10) {
            super(i10);
            this.gmzPK = new HashMap();
        }

        @Override // androidx.core.view.FjjWA4N.AAnYcst
        public void aXYSYCVY(FjjWA4N fjjWA4N) {
            if (osx7Pl0E(fjjWA4N)) {
                this.gmzPK.remove(fjjWA4N);
                for (int size = N1vNRFSd.this.aXYSYCVY.size() - 1; size >= 0; size--) {
                    ((RFQ3AA8) N1vNRFSd.this.aXYSYCVY.get(size)).eszJ2B0a();
                }
            }
        }

        @Override // androidx.core.view.FjjWA4N.AAnYcst
        public void eLbhX59K(FjjWA4N fjjWA4N) {
            if (osx7Pl0E(fjjWA4N)) {
                for (int size = N1vNRFSd.this.aXYSYCVY.size() - 1; size >= 0; size--) {
                    ((RFQ3AA8) N1vNRFSd.this.aXYSYCVY.get(size)).eLbhX59K();
                }
            }
        }

        @Override // androidx.core.view.FjjWA4N.AAnYcst
        public FjjWA4N.MY3jR ivfTYNl(FjjWA4N fjjWA4N, FjjWA4N.MY3jR mY3jR) {
            if (!osx7Pl0E(fjjWA4N)) {
                return mY3jR;
            }
            xg1i86h.N1vNRFSd n1vNRFSdAXYSYCVY = mY3jR.aXYSYCVY();
            xg1i86h.N1vNRFSd n1vNRFSdEszJ2B0a = mY3jR.eszJ2B0a();
            int i10 = n1vNRFSdAXYSYCVY.eszJ2B0a != n1vNRFSdEszJ2B0a.eszJ2B0a ? 1 : 0;
            if (n1vNRFSdAXYSYCVY.aXYSYCVY != n1vNRFSdEszJ2B0a.aXYSYCVY) {
                i10 |= 2;
            }
            if (n1vNRFSdAXYSYCVY.eLbhX59K != n1vNRFSdEszJ2B0a.eLbhX59K) {
                i10 |= 4;
            }
            if (n1vNRFSdAXYSYCVY.zDWsfFRp != n1vNRFSdEszJ2B0a.zDWsfFRp) {
                i10 |= 8;
            }
            this.gmzPK.put(fjjWA4N, Integer.valueOf(i10));
            return mY3jR;
        }

        public final boolean osx7Pl0E(FjjWA4N fjjWA4N) {
            return (fjjWA4N.zDWsfFRp() & HTDmd.VI3TfJlk.oZ7qYn()) != 0;
        }

        @Override // androidx.core.view.FjjWA4N.AAnYcst
        public HTDmd zDWsfFRp(HTDmd hTDmd, List list) {
            RectF rectF = new RectF(1.0f, 1.0f, 1.0f, 1.0f);
            int i10 = 0;
            for (int size = list.size() - 1; size >= 0; size--) {
                FjjWA4N fjjWA4N = (FjjWA4N) list.get(size);
                Integer num = (Integer) this.gmzPK.get(fjjWA4N);
                if (num != null) {
                    int iIntValue = num.intValue();
                    float fEszJ2B0a = fjjWA4N.eszJ2B0a();
                    if ((iIntValue & 1) != 0) {
                        rectF.left = fEszJ2B0a;
                    }
                    if ((iIntValue & 2) != 0) {
                        rectF.top = fEszJ2B0a;
                    }
                    if ((iIntValue & 4) != 0) {
                        rectF.right = fEszJ2B0a;
                    }
                    if ((iIntValue & 8) != 0) {
                        rectF.bottom = fEszJ2B0a;
                    }
                    i10 |= iIntValue;
                }
            }
            xg1i86h.N1vNRFSd n1vNRFSdRjljd6i = N1vNRFSd.this.rjljd6i(hTDmd);
            for (int size2 = N1vNRFSd.this.aXYSYCVY.size() - 1; size2 >= 0; size2--) {
                ((RFQ3AA8) N1vNRFSd.this.aXYSYCVY.get(size2)).zDWsfFRp(i10, n1vNRFSdRjljd6i, rectF);
            }
            return hTDmd;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends View {
        public final /* synthetic */ ViewGroup njNibPNp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Context context, ViewGroup viewGroup) {
            super(context);
            this.njNibPNp = viewGroup;
        }

        @Override // android.view.View
        public void onConfigurationChanged(Configuration configuration) {
            Drawable background = this.njNibPNp.getBackground();
            int color = background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : 0;
            if (N1vNRFSd.this.ivfTYNl != color) {
                N1vNRFSd.this.ivfTYNl = color;
                for (int size = N1vNRFSd.this.aXYSYCVY.size() - 1; size >= 0; size--) {
                    ((RFQ3AA8) N1vNRFSd.this.aXYSYCVY.get(size)).ivfTYNl(color);
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        void aXYSYCVY(xg1i86h.N1vNRFSd n1vNRFSd, xg1i86h.N1vNRFSd n1vNRFSd2);

        void eLbhX59K();

        void eszJ2B0a();

        void ivfTYNl(int i10);

        void zDWsfFRp(int i10, xg1i86h.N1vNRFSd n1vNRFSd, RectF rectF);
    }

    public N1vNRFSd(ViewGroup viewGroup) {
        xg1i86h.N1vNRFSd n1vNRFSd = xg1i86h.N1vNRFSd.ivfTYNl;
        this.eLbhX59K = n1vNRFSd;
        this.zDWsfFRp = n1vNRFSd;
        Drawable background = viewGroup.getBackground();
        this.ivfTYNl = background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : 0;
        MY3jR mY3jR = new MY3jR(viewGroup.getContext(), viewGroup);
        this.eszJ2B0a = mY3jR;
        mY3jR.setWillNotDraw(true);
        B7egvu.oG3PNj(mY3jR, new RNKsLmd() { // from class: szvhyr.RFQ3AA8
            @Override // androidx.core.view.RNKsLmd
            public final HTDmd onApplyWindowInsets(View view, HTDmd hTDmd) {
                return N1vNRFSd.aXYSYCVY(this.njNibPNp, view, hTDmd);
            }
        });
        B7egvu.oZuW0(mY3jR, new AAnYcst(0));
        viewGroup.addView(mY3jR, 0);
    }

    public static /* synthetic */ HTDmd aXYSYCVY(N1vNRFSd n1vNRFSd, View view, HTDmd hTDmd) {
        xg1i86h.N1vNRFSd n1vNRFSdRjljd6i = n1vNRFSd.rjljd6i(hTDmd);
        xg1i86h.N1vNRFSd n1vNRFSdZPJpxWz = n1vNRFSd.zPJpxWz(hTDmd);
        if (!n1vNRFSdRjljd6i.equals(n1vNRFSd.eLbhX59K) || !n1vNRFSdZPJpxWz.equals(n1vNRFSd.zDWsfFRp)) {
            n1vNRFSd.eLbhX59K = n1vNRFSdRjljd6i;
            n1vNRFSd.zDWsfFRp = n1vNRFSdZPJpxWz;
            for (int size = n1vNRFSd.aXYSYCVY.size() - 1; size >= 0; size--) {
                ((RFQ3AA8) n1vNRFSd.aXYSYCVY.get(size)).aXYSYCVY(n1vNRFSdRjljd6i, n1vNRFSdZPJpxWz);
            }
        }
        return hTDmd;
    }

    public static /* synthetic */ void eszJ2B0a(N1vNRFSd n1vNRFSd) {
        ViewParent parent = n1vNRFSd.eszJ2B0a.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(n1vNRFSd.eszJ2B0a);
        }
    }

    public void dUI84(RFQ3AA8 rfq3aa8) {
        if (this.aXYSYCVY.contains(rfq3aa8)) {
            return;
        }
        this.aXYSYCVY.add(rfq3aa8);
        rfq3aa8.aXYSYCVY(this.eLbhX59K, this.zDWsfFRp);
        rfq3aa8.ivfTYNl(this.ivfTYNl);
    }

    public void oZ7qYn() {
        this.eszJ2B0a.post(new Runnable() { // from class: szvhyr.LNd998w
            @Override // java.lang.Runnable
            public final void run() {
                N1vNRFSd.eszJ2B0a(this.njNibPNp);
            }
        });
    }

    public void q1ORKN(RFQ3AA8 rfq3aa8) {
        this.aXYSYCVY.remove(rfq3aa8);
    }

    public boolean qLLw0g() {
        return !this.aXYSYCVY.isEmpty();
    }

    public final xg1i86h.N1vNRFSd rjljd6i(HTDmd hTDmd) {
        return xg1i86h.N1vNRFSd.aXYSYCVY(hTDmd.osx7Pl0E(HTDmd.VI3TfJlk.oZ7qYn()), hTDmd.osx7Pl0E(HTDmd.VI3TfJlk.zPJpxWz()));
    }

    public final xg1i86h.N1vNRFSd zPJpxWz(HTDmd hTDmd) {
        return xg1i86h.N1vNRFSd.aXYSYCVY(hTDmd.dUI84(HTDmd.VI3TfJlk.oZ7qYn()), hTDmd.dUI84(HTDmd.VI3TfJlk.zPJpxWz()));
    }
}
