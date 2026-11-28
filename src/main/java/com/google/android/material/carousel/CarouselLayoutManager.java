package com.google.android.material.carousel;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.U080F;
import com.google.android.material.carousel.CarouselLayoutManager;
import g13xi.VVpVRy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.IntCompanionObject;
import wodoxfe.HicDZW;
import y5za1.JQAVH;
import y5za1.N1vNRFSd;
import y5za1.W7Cnq5;
import y5za1.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class CarouselLayoutManager extends RecyclerView.VI3TfJlk implements y5za1.AAnYcst, RecyclerView.RkdvoZ.AAnYcst {
    public int bBHqyf;
    public int cOkM2;
    public final View.OnLayoutChangeListener ca3iT;
    public int dNE3s;
    public XbU7b fdmP9GD;
    public int gmzPK;
    public Map i2VlO;
    public int njNibPNp;
    public com.google.android.material.carousel.AAnYcst pz7TsV;
    public int vo5p9AUA;
    public com.google.android.material.carousel.RFQ3AA8 vskcqLTQ;
    public final RFQ3AA8 xINpNt2d;
    public int xnFvJEz;
    public boolean zYD7SXW6;
    public N1vNRFSd zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final float aXYSYCVY;
        public final float eLbhX59K;
        public final View eszJ2B0a;
        public final LNd998w zDWsfFRp;

        public AAnYcst(View view, float f10, float f11, LNd998w lNd998w) {
            this.eszJ2B0a = view;
            this.aXYSYCVY = f10;
            this.eLbhX59K = f11;
            this.zDWsfFRp = lNd998w;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w {
        public final com.google.android.material.carousel.AAnYcst.RFQ3AA8 aXYSYCVY;
        public final com.google.android.material.carousel.AAnYcst.RFQ3AA8 eszJ2B0a;

        public LNd998w(com.google.android.material.carousel.AAnYcst.RFQ3AA8 rfq3aa8, com.google.android.material.carousel.AAnYcst.RFQ3AA8 rfq3aa9) {
            HicDZW.eszJ2B0a(rfq3aa8.eszJ2B0a <= rfq3aa9.eszJ2B0a);
            this.eszJ2B0a = rfq3aa8;
            this.aXYSYCVY = rfq3aa9;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends U080F {
        public MY3jR(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.U080F
        public int calculateDxToMakeVisible(View view, int i10) {
            if (CarouselLayoutManager.this.vskcqLTQ == null || !CarouselLayoutManager.this.zDWsfFRp()) {
                return 0;
            }
            CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
            return carouselLayoutManager.f4bPf(carouselLayoutManager.getPosition(view));
        }

        @Override // androidx.recyclerview.widget.U080F
        public int calculateDyToMakeVisible(View view, int i10) {
            if (CarouselLayoutManager.this.vskcqLTQ == null || CarouselLayoutManager.this.zDWsfFRp()) {
                return 0;
            }
            CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
            return carouselLayoutManager.f4bPf(carouselLayoutManager.getPosition(view));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.RkdvoZ
        public PointF computeScrollVectorForPosition(int i10) {
            return CarouselLayoutManager.this.computeScrollVectorForPosition(i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 extends RecyclerView.U080F {
        public final Paint njNibPNp;
        public List vo5p9AUA;

        public RFQ3AA8() {
            Paint paint = new Paint();
            this.njNibPNp = paint;
            this.vo5p9AUA = Collections.unmodifiableList(new ArrayList());
            paint.setStrokeWidth(5.0f);
            paint.setColor(-65281);
        }

        public void eszJ2B0a(List list) {
            this.vo5p9AUA = Collections.unmodifiableList(list);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.U080F
        public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.IMpOqqn iMpOqqn) {
            super.onDrawOver(canvas, recyclerView, iMpOqqn);
            this.njNibPNp.setStrokeWidth(recyclerView.getResources().getDimension(g13xi.N1vNRFSd.m3_carousel_debug_keyline_width));
            for (com.google.android.material.carousel.AAnYcst.RFQ3AA8 rfq3aa8 : this.vo5p9AUA) {
                this.njNibPNp.setColor(xg1i86h.LNd998w.zDWsfFRp(-65281, -16776961, rfq3aa8.eLbhX59K));
                if (((CarouselLayoutManager) recyclerView.getLayoutManager()).zDWsfFRp()) {
                    canvas.drawLine(rfq3aa8.aXYSYCVY, ((CarouselLayoutManager) recyclerView.getLayoutManager()).htsFy(), rfq3aa8.aXYSYCVY, ((CarouselLayoutManager) recyclerView.getLayoutManager()).jNLC3lHE(), this.njNibPNp);
                } else {
                    canvas.drawLine(((CarouselLayoutManager) recyclerView.getLayoutManager()).wZvYQ(), rfq3aa8.aXYSYCVY, ((CarouselLayoutManager) recyclerView.getLayoutManager()).akPTh9t(), rfq3aa8.aXYSYCVY, this.njNibPNp);
                }
            }
        }
    }

    public CarouselLayoutManager() {
        this(new JQAVH());
    }

    public static /* synthetic */ void bsO5Vo(final CarouselLayoutManager carouselLayoutManager, View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        carouselLayoutManager.getClass();
        if (i10 == i14 && i11 == i15 && i12 == i16 && i13 == i17) {
            return;
        }
        view.post(new Runnable() { // from class: y5za1.LNd998w
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.yRhi0ouT();
            }
        });
    }

    private int convertFocusDirectionToLayoutDirection(int i10) {
        int orientation = getOrientation();
        if (i10 == 1) {
            return -1;
        }
        if (i10 == 2) {
            return 1;
        }
        if (i10 == 17) {
            if (orientation == 0) {
                return oFBLnx7() ? 1 : -1;
            }
            return Integer.MIN_VALUE;
        }
        if (i10 == 33) {
            return orientation == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i10 != 66) {
            return (i10 == 130 && orientation == 1) ? 1 : Integer.MIN_VALUE;
        }
        if (orientation == 0) {
            return oFBLnx7() ? -1 : 1;
        }
        return Integer.MIN_VALUE;
    }

    public static int myMyVU(int i10, int i11, int i12, int i13) {
        int i14 = i11 + i10;
        if (i14 < i12) {
            return i12 - i11;
        }
        return i14 > i13 ? i13 - i11 : i10;
    }

    private int scrollBy(int i10, RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn) {
        if (getChildCount() == 0 || i10 == 0) {
            return 0;
        }
        if (this.vskcqLTQ == null) {
            ajI4U(jg4Z0Io9);
        }
        int iMyMyVU = myMyVU(i10, this.njNibPNp, this.vo5p9AUA, this.gmzPK);
        this.njNibPNp += iMyMyVU;
        k1RnCK1W(this.vskcqLTQ);
        float fOsx7Pl0E = this.pz7TsV.osx7Pl0E() / 2.0f;
        float fCeTXybVl = ceTXybVl(getPosition(getChildAt(0)));
        Rect rect = new Rect();
        float f10 = oFBLnx7() ? this.pz7TsV.oZ7qYn().aXYSYCVY : this.pz7TsV.eszJ2B0a().aXYSYCVY;
        float f11 = Float.MAX_VALUE;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            float fAbs = Math.abs(f10 - e13FQ6(childAt, fCeTXybVl, fOsx7Pl0E, rect));
            if (childAt != null && fAbs < f11) {
                this.xnFvJEz = getPosition(childAt);
                f11 = fAbs;
            }
            fCeTXybVl = wtGiK9b(fCeTXybVl, this.pz7TsV.osx7Pl0E());
        }
        ydGaB1bU(jg4Z0Io9, iMpOqqn);
        return iMyMyVU;
    }

    public static LNd998w zlPyDfl(List list, float f10, boolean z10) {
        float f11 = Float.MAX_VALUE;
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        float f12 = -3.4028235E38f;
        float f13 = Float.MAX_VALUE;
        float f14 = Float.MAX_VALUE;
        for (int i14 = 0; i14 < list.size(); i14++) {
            com.google.android.material.carousel.AAnYcst.RFQ3AA8 rfq3aa8 = (com.google.android.material.carousel.AAnYcst.RFQ3AA8) list.get(i14);
            float f15 = z10 ? rfq3aa8.aXYSYCVY : rfq3aa8.eszJ2B0a;
            float fAbs = Math.abs(f15 - f10);
            if (f15 <= f10 && fAbs <= f11) {
                i10 = i14;
                f11 = fAbs;
            }
            if (f15 > f10 && fAbs <= f13) {
                i12 = i14;
                f13 = fAbs;
            }
            if (f15 <= f14) {
                i11 = i14;
                f14 = f15;
            }
            if (f15 > f12) {
                i13 = i14;
                f12 = f15;
            }
        }
        if (i10 == -1) {
            i10 = i11;
        }
        if (i12 == -1) {
            i12 = i13;
        }
        return new LNd998w((com.google.android.material.carousel.AAnYcst.RFQ3AA8) list.get(i10), (com.google.android.material.carousel.AAnYcst.RFQ3AA8) list.get(i12));
    }

    public final View aNB31q() {
        return getChildAt(oFBLnx7() ? 0 : getChildCount() - 1);
    }

    public final void ajI4U(RecyclerView.Jg4Z0Io9 jg4Z0Io9) {
        View viewYxejkub = jg4Z0Io9.yxejkub(0);
        measureChildWithMargins(viewYxejkub, 0, 0);
        com.google.android.material.carousel.AAnYcst aAnYcstDUI84 = this.fdmP9GD.dUI84(this, viewYxejkub);
        if (oFBLnx7()) {
            aAnYcstDUI84 = com.google.android.material.carousel.AAnYcst.uYRSwDm(aAnYcstDUI84, sVizei());
        }
        this.vskcqLTQ = com.google.android.material.carousel.RFQ3AA8.osx7Pl0E(this, aAnYcstDUI84, rrOpSI(), yiLiUsMh(), dhljW());
    }

    public final int akPTh9t() {
        return this.zigsCJW.zPJpxWz();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void asrpyB(View view, float f10, LNd998w lNd998w) {
        if (view instanceof W7Cnq5) {
            com.google.android.material.carousel.AAnYcst.RFQ3AA8 rfq3aa8 = lNd998w.eszJ2B0a;
            float f11 = rfq3aa8.eLbhX59K;
            com.google.android.material.carousel.AAnYcst.RFQ3AA8 rfq3aa9 = lNd998w.aXYSYCVY;
            float fAXYSYCVY = dkax3h0.MY3jR.aXYSYCVY(f11, rfq3aa9.eLbhX59K, rfq3aa8.eszJ2B0a, rfq3aa9.eszJ2B0a, f10);
            float height = view.getHeight();
            float width = view.getWidth();
            RectF rectFOsx7Pl0E = this.zigsCJW.osx7Pl0E(height, width, dkax3h0.MY3jR.aXYSYCVY(0.0f, height / 2.0f, 0.0f, 1.0f, fAXYSYCVY), dkax3h0.MY3jR.aXYSYCVY(0.0f, width / 2.0f, 0.0f, 1.0f, fAXYSYCVY));
            float fEgsKh = egsKh(view, f10, lNd998w);
            RectF rectF = new RectF(fEgsKh - (rectFOsx7Pl0E.width() / 2.0f), fEgsKh - (rectFOsx7Pl0E.height() / 2.0f), fEgsKh + (rectFOsx7Pl0E.width() / 2.0f), (rectFOsx7Pl0E.height() / 2.0f) + fEgsKh);
            RectF rectF2 = new RectF(wZvYQ(), htsFy(), akPTh9t(), jNLC3lHE());
            if (this.fdmP9GD.osx7Pl0E()) {
                this.zigsCJW.eszJ2B0a(rectFOsx7Pl0E, rectF, rectF2);
            }
            this.zigsCJW.uYRSwDm(rectFOsx7Pl0E, rectF, rectF2);
            ((W7Cnq5) view).setMaskRectF(rectFOsx7Pl0E);
        }
    }

    public void ax4dV(XbU7b xbU7b) {
        this.fdmP9GD = xbU7b;
        yRhi0ouT();
    }

    public final int baBvqf(int i10, com.google.android.material.carousel.AAnYcst aAnYcst) {
        int i11 = IntCompanionObject.MAX_VALUE;
        for (com.google.android.material.carousel.AAnYcst.RFQ3AA8 rfq3aa8 : aAnYcst.ivfTYNl()) {
            float fOsx7Pl0E = (i10 * aAnYcst.osx7Pl0E()) + (aAnYcst.osx7Pl0E() / 2.0f);
            int iSVizei = (oFBLnx7() ? (int) ((sVizei() - rfq3aa8.eszJ2B0a) - fOsx7Pl0E) : (int) (fOsx7Pl0E - rfq3aa8.eszJ2B0a)) - this.njNibPNp;
            if (Math.abs(i11) > Math.abs(iSVizei)) {
                i11 = iSVizei;
            }
        }
        return i11;
    }

    public int bzHsCEa(int i10, com.google.android.material.carousel.AAnYcst aAnYcst) {
        return pXVfQS(i10, aAnYcst) - this.njNibPNp;
    }

    public final void cNOKsX() {
        if (!this.zYD7SXW6 || getChildCount() < 1) {
            return;
        }
        int i10 = 0;
        while (i10 < getChildCount() - 1) {
            int position = getPosition(getChildAt(i10));
            int i11 = i10 + 1;
            int position2 = getPosition(getChildAt(i11));
            if (position > position2) {
                cn2fu();
                throw new IllegalStateException("Detected invalid child order. Child at index [" + i10 + "] had adapter position [" + position + "] and child at index [" + i11 + "] had adapter position [" + position2 + "].");
            }
            i10 = i11;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public boolean canScrollHorizontally() {
        return zDWsfFRp();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public boolean canScrollVertically() {
        return !zDWsfFRp();
    }

    public final float ceTXybVl(int i10) {
        return wtGiK9b(oqgjooY() - this.njNibPNp, this.pz7TsV.osx7Pl0E() * i10);
    }

    public final void cn2fu() {
        if (this.zYD7SXW6 && Log.isLoggable("CarouselLayoutManager", 3)) {
            for (int i10 = 0; i10 < getChildCount(); i10++) {
                View childAt = getChildAt(i10);
                m7KrVcu(childAt);
                getPosition(childAt);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public int computeHorizontalScrollExtent(RecyclerView.IMpOqqn iMpOqqn) {
        if (getChildCount() == 0 || this.vskcqLTQ == null || getItemCount() <= 1) {
            return 0;
        }
        return (int) (getWidth() * (this.vskcqLTQ.dUI84().osx7Pl0E() / computeHorizontalScrollRange(iMpOqqn)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public int computeHorizontalScrollOffset(RecyclerView.IMpOqqn iMpOqqn) {
        return this.njNibPNp;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public int computeHorizontalScrollRange(RecyclerView.IMpOqqn iMpOqqn) {
        return this.gmzPK - this.vo5p9AUA;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.RkdvoZ.AAnYcst
    public PointF computeScrollVectorForPosition(int i10) {
        if (this.vskcqLTQ == null) {
            return null;
        }
        int iBzHsCEa = bzHsCEa(i10, hOK23P5(i10));
        return zDWsfFRp() ? new PointF(iBzHsCEa, 0.0f) : new PointF(0.0f, iBzHsCEa);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public int computeVerticalScrollExtent(RecyclerView.IMpOqqn iMpOqqn) {
        if (getChildCount() == 0 || this.vskcqLTQ == null || getItemCount() <= 1) {
            return 0;
        }
        return (int) (getHeight() * (this.vskcqLTQ.dUI84().osx7Pl0E() / computeVerticalScrollRange(iMpOqqn)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public int computeVerticalScrollOffset(RecyclerView.IMpOqqn iMpOqqn) {
        return this.njNibPNp;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public int computeVerticalScrollRange(RecyclerView.IMpOqqn iMpOqqn) {
        return this.gmzPK - this.vo5p9AUA;
    }

    public final int d3penA(RecyclerView.IMpOqqn iMpOqqn, com.google.android.material.carousel.RFQ3AA8 rfq3aa8) {
        boolean zOFBLnx7 = oFBLnx7();
        com.google.android.material.carousel.AAnYcst aAnYcstQ1ORKN = zOFBLnx7 ? rfq3aa8.q1ORKN() : rfq3aa8.oZ7qYn();
        com.google.android.material.carousel.AAnYcst.RFQ3AA8 rfq3aa8EszJ2B0a = zOFBLnx7 ? aAnYcstQ1ORKN.eszJ2B0a() : aAnYcstQ1ORKN.oZ7qYn();
        int iAXYSYCVY = (int) (((((iMpOqqn.aXYSYCVY() - 1) * aAnYcstQ1ORKN.osx7Pl0E()) * (zOFBLnx7 ? -1.0f : 1.0f)) - (rfq3aa8EszJ2B0a.eszJ2B0a - oqgjooY())) + (kOOHmYh() - rfq3aa8EszJ2B0a.eszJ2B0a) + (zOFBLnx7 ? -rfq3aa8EszJ2B0a.dUI84 : rfq3aa8EszJ2B0a.oZ7qYn));
        return zOFBLnx7 ? Math.min(0, iAXYSYCVY) : Math.max(0, iAXYSYCVY);
    }

    public final int dhljW() {
        if (getClipToPadding() || !this.fdmP9GD.osx7Pl0E()) {
            return 0;
        }
        return getOrientation() == 1 ? getPaddingBottom() : getPaddingRight();
    }

    public final float e13FQ6(View view, float f10, float f11, Rect rect) {
        float fWtGiK9b = wtGiK9b(f10, f11);
        LNd998w lNd998wZlPyDfl = zlPyDfl(this.pz7TsV.dUI84(), fWtGiK9b, false);
        float fEgsKh = egsKh(view, fWtGiK9b, lNd998wZlPyDfl);
        super.getDecoratedBoundsWithMargins(view, rect);
        asrpyB(view, fWtGiK9b, lNd998wZlPyDfl);
        this.zigsCJW.yxejkub(view, rect, f11, fEgsKh);
        return fEgsKh;
    }

    public final float egsKh(View view, float f10, LNd998w lNd998w) {
        com.google.android.material.carousel.AAnYcst.RFQ3AA8 rfq3aa8 = lNd998w.eszJ2B0a;
        float f11 = rfq3aa8.aXYSYCVY;
        com.google.android.material.carousel.AAnYcst.RFQ3AA8 rfq3aa9 = lNd998w.aXYSYCVY;
        float fAXYSYCVY = dkax3h0.MY3jR.aXYSYCVY(f11, rfq3aa9.aXYSYCVY, rfq3aa8.eszJ2B0a, rfq3aa9.eszJ2B0a, f10);
        if (lNd998w.aXYSYCVY != this.pz7TsV.eLbhX59K() && lNd998w.eszJ2B0a != this.pz7TsV.zPJpxWz()) {
            return fAXYSYCVY;
        }
        float fIvfTYNl = this.zigsCJW.ivfTYNl((RecyclerView.LayoutParams) view.getLayoutParams()) / this.pz7TsV.osx7Pl0E();
        com.google.android.material.carousel.AAnYcst.RFQ3AA8 rfq3aa10 = lNd998w.aXYSYCVY;
        return fAXYSYCVY + ((f10 - rfq3aa10.eszJ2B0a) * ((1.0f - rfq3aa10.eLbhX59K) + fIvfTYNl));
    }

    @Override // y5za1.AAnYcst
    public int eszJ2B0a() {
        return getHeight();
    }

    public int f4bPf(int i10) {
        return (int) (this.njNibPNp - pXVfQS(i10, hOK23P5(i10)));
    }

    public final View fIz14cTt() {
        return getChildAt(oFBLnx7() ? getChildCount() - 1 : 0);
    }

    public final void fk0tr(RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn, int i10) {
        float fCeTXybVl = ceTXybVl(i10);
        while (i10 < iMpOqqn.aXYSYCVY()) {
            AAnYcst aAnYcstQCP0O = qCP0O(jg4Z0Io9, fCeTXybVl, i10);
            if (gbFHS2(aAnYcstQCP0O.eLbhX59K, aAnYcstQCP0O.zDWsfFRp)) {
                return;
            }
            fCeTXybVl = wtGiK9b(fCeTXybVl, this.pz7TsV.osx7Pl0E());
            if (!supclA(aAnYcstQCP0O.eLbhX59K, aAnYcstQCP0O.zDWsfFRp)) {
                nyeBEo(aAnYcstQCP0O.eszJ2B0a, -1, aAnYcstQCP0O);
            }
            i10++;
        }
    }

    public final void gA0EO(RecyclerView.Jg4Z0Io9 jg4Z0Io9, int i10, int i11) {
        if (i10 < 0 || i10 >= getItemCount()) {
            return;
        }
        AAnYcst aAnYcstQCP0O = qCP0O(jg4Z0Io9, ceTXybVl(i10), i10);
        nyeBEo(aAnYcstQCP0O.eszJ2B0a, i11, aAnYcstQCP0O);
    }

    public final float gOqrBax(float f10, LNd998w lNd998w) {
        com.google.android.material.carousel.AAnYcst.RFQ3AA8 rfq3aa8 = lNd998w.eszJ2B0a;
        float f11 = rfq3aa8.zDWsfFRp;
        com.google.android.material.carousel.AAnYcst.RFQ3AA8 rfq3aa9 = lNd998w.aXYSYCVY;
        return dkax3h0.MY3jR.aXYSYCVY(f11, rfq3aa9.zDWsfFRp, rfq3aa8.aXYSYCVY, rfq3aa9.aXYSYCVY, f10);
    }

    public final boolean gbFHS2(float f10, LNd998w lNd998w) {
        float fJdF33N = jdF33N(f10, gOqrBax(f10, lNd998w) / 2.0f);
        if (oFBLnx7()) {
            return fJdF33N < 0.0f;
        }
        return fJdF33N > ((float) sVizei());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void getDecoratedBoundsWithMargins(View view, Rect rect) {
        super.getDecoratedBoundsWithMargins(view, rect);
        float fCenterY = rect.centerY();
        if (zDWsfFRp()) {
            fCenterY = rect.centerX();
        }
        float fGOqrBax = gOqrBax(fCenterY, zlPyDfl(this.pz7TsV.dUI84(), fCenterY, true));
        float fWidth = zDWsfFRp() ? (rect.width() - fGOqrBax) / 2.0f : 0.0f;
        float fHeight = zDWsfFRp() ? 0.0f : (rect.height() - fGOqrBax) / 2.0f;
        rect.set((int) (rect.left + fWidth), (int) (rect.top + fHeight), (int) (rect.right - fWidth), (int) (rect.bottom - fHeight));
    }

    public int getOrientation() {
        return this.zigsCJW.eszJ2B0a;
    }

    public final com.google.android.material.carousel.AAnYcst hOK23P5(int i10) {
        com.google.android.material.carousel.AAnYcst aAnYcst;
        Map map = this.i2VlO;
        return (map == null || (aAnYcst = (com.google.android.material.carousel.AAnYcst) map.get(Integer.valueOf(znp7wap.MY3jR.eLbhX59K(i10, 0, Math.max(0, getItemCount() + (-1)))))) == null) ? this.vskcqLTQ.dUI84() : aAnYcst;
    }

    public final int htsFy() {
        return this.zigsCJW.q1ORKN();
    }

    public final void iQPti(RecyclerView.Jg4Z0Io9 jg4Z0Io9) {
        while (getChildCount() > 0) {
            View childAt = getChildAt(0);
            float fM7KrVcu = m7KrVcu(childAt);
            if (!supclA(fM7KrVcu, zlPyDfl(this.pz7TsV.dUI84(), fM7KrVcu, true))) {
                break;
            } else {
                removeAndRecycleView(childAt, jg4Z0Io9);
            }
        }
        while (getChildCount() - 1 >= 0) {
            View childAt2 = getChildAt(getChildCount() - 1);
            float fM7KrVcu2 = m7KrVcu(childAt2);
            if (!gbFHS2(fM7KrVcu2, zlPyDfl(this.pz7TsV.dUI84(), fM7KrVcu2, true))) {
                return;
            } else {
                removeAndRecycleView(childAt2, jg4Z0Io9);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public boolean isAutoMeasureEnabled() {
        return true;
    }

    public final int jNLC3lHE() {
        return this.zigsCJW.dUI84();
    }

    public final float jdF33N(float f10, float f11) {
        return oFBLnx7() ? f10 + f11 : f10 - f11;
    }

    public final void k1RnCK1W(com.google.android.material.carousel.RFQ3AA8 rfq3aa8) {
        int i10 = this.gmzPK;
        int i11 = this.vo5p9AUA;
        if (i10 <= i11) {
            this.pz7TsV = oFBLnx7() ? rfq3aa8.oZ7qYn() : rfq3aa8.q1ORKN();
        } else {
            this.pz7TsV = rfq3aa8.zPJpxWz(this.njNibPNp, i11, i10);
        }
        this.xINpNt2d.eszJ2B0a(this.pz7TsV.dUI84());
    }

    public final int kOOHmYh() {
        return this.zigsCJW.oZ7qYn();
    }

    public final float m7KrVcu(View view) {
        Rect rect = new Rect();
        super.getDecoratedBoundsWithMargins(view, rect);
        return zDWsfFRp() ? rect.centerX() : rect.centerY();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void measureChildWithMargins(View view, int i10, int i11) {
        if (!(view instanceof W7Cnq5)) {
            throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        Rect rect = new Rect();
        calculateItemDecorationsForChild(view, rect);
        int i12 = i10 + rect.left + rect.right;
        int i13 = i11 + rect.top + rect.bottom;
        com.google.android.material.carousel.RFQ3AA8 rfq3aa8 = this.vskcqLTQ;
        float fOsx7Pl0E = (rfq3aa8 == null || this.zigsCJW.eszJ2B0a != 0) ? ((ViewGroup.MarginLayoutParams) layoutParams).width : rfq3aa8.dUI84().osx7Pl0E();
        com.google.android.material.carousel.RFQ3AA8 rfq3aa9 = this.vskcqLTQ;
        view.measure(RecyclerView.VI3TfJlk.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + i12, (int) fOsx7Pl0E, canScrollHorizontally()), RecyclerView.VI3TfJlk.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + i13, (int) ((rfq3aa9 == null || this.zigsCJW.eszJ2B0a != 1) ? ((ViewGroup.MarginLayoutParams) layoutParams).height : rfq3aa9.dUI84().osx7Pl0E()), canScrollVertically()));
    }

    public final void nyeBEo(View view, int i10, AAnYcst aAnYcst) {
        float fOsx7Pl0E = this.pz7TsV.osx7Pl0E() / 2.0f;
        addView(view, i10);
        float f10 = aAnYcst.eLbhX59K;
        this.zigsCJW.uTIfLNK0(view, (int) (f10 - fOsx7Pl0E), (int) (f10 + fOsx7Pl0E));
        asrpyB(view, aAnYcst.aXYSYCVY, aAnYcst.zDWsfFRp);
    }

    public boolean oFBLnx7() {
        return zDWsfFRp() && getLayoutDirection() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.fdmP9GD.ivfTYNl(recyclerView.getContext());
        yRhi0ouT();
        recyclerView.addOnLayoutChangeListener(this.ca3iT);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.Jg4Z0Io9 jg4Z0Io9) {
        super.onDetachedFromWindow(recyclerView, jg4Z0Io9);
        recyclerView.removeOnLayoutChangeListener(this.ca3iT);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public View onFocusSearchFailed(View view, int i10, RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn) {
        int iConvertFocusDirectionToLayoutDirection;
        if (getChildCount() == 0 || (iConvertFocusDirectionToLayoutDirection = convertFocusDirectionToLayoutDirection(i10)) == Integer.MIN_VALUE) {
            return null;
        }
        if (iConvertFocusDirectionToLayoutDirection == -1) {
            if (getPosition(view) == 0) {
                return null;
            }
            gA0EO(jg4Z0Io9, getPosition(getChildAt(0)) - 1, 0);
            return fIz14cTt();
        }
        if (getPosition(view) == getItemCount() - 1) {
            return null;
        }
        gA0EO(jg4Z0Io9, getPosition(getChildAt(getChildCount() - 1)) + 1, -1);
        return aNB31q();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            accessibilityEvent.setFromIndex(getPosition(getChildAt(0)));
            accessibilityEvent.setToIndex(getPosition(getChildAt(getChildCount() - 1)));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void onItemsAdded(RecyclerView recyclerView, int i10, int i11) {
        super.onItemsAdded(recyclerView, i10, i11);
        pIeOLUO0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void onItemsRemoved(RecyclerView recyclerView, int i10, int i11) {
        super.onItemsRemoved(recyclerView, i10, i11);
        pIeOLUO0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void onLayoutChildren(RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn) {
        if (iMpOqqn.aXYSYCVY() <= 0 || sVizei() <= 0.0f) {
            removeAndRecycleAllViews(jg4Z0Io9);
            this.dNE3s = 0;
            return;
        }
        boolean zOFBLnx7 = oFBLnx7();
        boolean z10 = this.vskcqLTQ == null;
        if (z10) {
            ajI4U(jg4Z0Io9);
        }
        int iSgXstV = sgXstV(this.vskcqLTQ);
        int iD3penA = d3penA(iMpOqqn, this.vskcqLTQ);
        this.vo5p9AUA = zOFBLnx7 ? iD3penA : iSgXstV;
        if (zOFBLnx7) {
            iD3penA = iSgXstV;
        }
        this.gmzPK = iD3penA;
        if (z10) {
            this.njNibPNp = iSgXstV;
            this.i2VlO = this.vskcqLTQ.rjljd6i(getItemCount(), this.vo5p9AUA, this.gmzPK, oFBLnx7());
            int i10 = this.xnFvJEz;
            if (i10 != -1) {
                this.njNibPNp = pXVfQS(i10, hOK23P5(i10));
            }
        }
        int i11 = this.njNibPNp;
        this.njNibPNp = i11 + myMyVU(0, i11, this.vo5p9AUA, this.gmzPK);
        this.dNE3s = znp7wap.MY3jR.eLbhX59K(this.dNE3s, 0, iMpOqqn.aXYSYCVY());
        k1RnCK1W(this.vskcqLTQ);
        detachAndScrapAttachedViews(jg4Z0Io9);
        ydGaB1bU(jg4Z0Io9, iMpOqqn);
        this.bBHqyf = getItemCount();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void onLayoutCompleted(RecyclerView.IMpOqqn iMpOqqn) {
        super.onLayoutCompleted(iMpOqqn);
        if (getChildCount() == 0) {
            this.dNE3s = 0;
        } else {
            this.dNE3s = getPosition(getChildAt(0));
        }
        cNOKsX();
    }

    public final int oqgjooY() {
        return this.zigsCJW.qLLw0g();
    }

    public void pGHyP(int i10) {
        this.cOkM2 = i10;
        yRhi0ouT();
    }

    public final void pIeOLUO0() {
        int itemCount = getItemCount();
        int i10 = this.bBHqyf;
        if (itemCount == i10 || this.vskcqLTQ == null) {
            return;
        }
        if (this.fdmP9GD.oZ7qYn(this, i10)) {
            yRhi0ouT();
        }
        this.bBHqyf = itemCount;
    }

    public final int pXVfQS(int i10, com.google.android.material.carousel.AAnYcst aAnYcst) {
        return oFBLnx7() ? (int) (((sVizei() - aAnYcst.oZ7qYn().eszJ2B0a) - (i10 * aAnYcst.osx7Pl0E())) - (aAnYcst.osx7Pl0E() / 2.0f)) : (int) (((i10 * aAnYcst.osx7Pl0E()) - aAnYcst.eszJ2B0a().eszJ2B0a) + (aAnYcst.osx7Pl0E() / 2.0f));
    }

    public final AAnYcst qCP0O(RecyclerView.Jg4Z0Io9 jg4Z0Io9, float f10, int i10) {
        View viewYxejkub = jg4Z0Io9.yxejkub(i10);
        measureChildWithMargins(viewYxejkub, 0, 0);
        float fWtGiK9b = wtGiK9b(f10, this.pz7TsV.osx7Pl0E() / 2.0f);
        LNd998w lNd998wZlPyDfl = zlPyDfl(this.pz7TsV.dUI84(), fWtGiK9b, false);
        return new AAnYcst(viewYxejkub, fWtGiK9b, egsKh(viewYxejkub, fWtGiK9b, lNd998wZlPyDfl), lNd998wZlPyDfl);
    }

    @Override // y5za1.AAnYcst
    public int qLLw0g() {
        return this.cOkM2;
    }

    public final void rCZ0V(RecyclerView recyclerView, int i10) {
        if (zDWsfFRp()) {
            recyclerView.scrollBy(i10, 0);
        } else {
            recyclerView.scrollBy(0, i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean z10, boolean z11) {
        int iBaBvqf;
        if (this.vskcqLTQ == null || (iBaBvqf = baBvqf(getPosition(view), hOK23P5(getPosition(view)))) == 0) {
            return false;
        }
        rCZ0V(recyclerView, baBvqf(getPosition(view), this.vskcqLTQ.zPJpxWz(this.njNibPNp + myMyVU(iBaBvqf, this.njNibPNp, this.vo5p9AUA, this.gmzPK), this.vo5p9AUA, this.gmzPK)));
        return true;
    }

    @Override // y5za1.AAnYcst
    public int rjljd6i() {
        return getWidth();
    }

    public final int rrOpSI() {
        int i10;
        int i11;
        if (getChildCount() <= 0) {
            return 0;
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) getChildAt(0).getLayoutParams();
        if (this.zigsCJW.eszJ2B0a == 0) {
            i10 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
            i11 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        } else {
            i10 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
            i11 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        }
        return i10 + i11;
    }

    public final int sVizei() {
        return zDWsfFRp() ? rjljd6i() : eszJ2B0a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public int scrollHorizontallyBy(int i10, RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn) {
        if (canScrollHorizontally()) {
            return scrollBy(i10, jg4Z0Io9, iMpOqqn);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void scrollToPosition(int i10) {
        this.xnFvJEz = i10;
        if (this.vskcqLTQ == null) {
            return;
        }
        this.njNibPNp = pXVfQS(i10, hOK23P5(i10));
        this.dNE3s = znp7wap.MY3jR.eLbhX59K(i10, 0, Math.max(0, getItemCount() - 1));
        k1RnCK1W(this.vskcqLTQ);
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public int scrollVerticallyBy(int i10, RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn) {
        if (canScrollVertically()) {
            return scrollBy(i10, jg4Z0Io9, iMpOqqn);
        }
        return 0;
    }

    public void setOrientation(int i10) {
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i10);
        }
        assertNotInLayoutOrScroll(null);
        N1vNRFSd n1vNRFSd = this.zigsCJW;
        if (n1vNRFSd == null || i10 != n1vNRFSd.eszJ2B0a) {
            this.zigsCJW = N1vNRFSd.eLbhX59K(this, i10);
            yRhi0ouT();
        }
    }

    public final int sgXstV(com.google.android.material.carousel.RFQ3AA8 rfq3aa8) {
        boolean zOFBLnx7 = oFBLnx7();
        com.google.android.material.carousel.AAnYcst aAnYcstOZ7qYn = zOFBLnx7 ? rfq3aa8.oZ7qYn() : rfq3aa8.q1ORKN();
        return (int) (oqgjooY() - jdF33N((zOFBLnx7 ? aAnYcstOZ7qYn.oZ7qYn() : aAnYcstOZ7qYn.eszJ2B0a()).eszJ2B0a, aAnYcstOZ7qYn.osx7Pl0E() / 2.0f));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.IMpOqqn iMpOqqn, int i10) {
        MY3jR mY3jR = new MY3jR(recyclerView.getContext());
        mY3jR.setTargetPosition(i10);
        startSmoothScroll(mY3jR);
    }

    public final boolean supclA(float f10, LNd998w lNd998w) {
        float fWtGiK9b = wtGiK9b(f10, gOqrBax(f10, lNd998w) / 2.0f);
        if (oFBLnx7()) {
            return fWtGiK9b > ((float) sVizei());
        }
        return fWtGiK9b < 0.0f;
    }

    public final int wZvYQ() {
        return this.zigsCJW.rjljd6i();
    }

    public final float wtGiK9b(float f10, float f11) {
        return oFBLnx7() ? f10 - f11 : f10 + f11;
    }

    public final void yRhi0ouT() {
        this.vskcqLTQ = null;
        requestLayout();
    }

    public final void ydGaB1bU(RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn) {
        iQPti(jg4Z0Io9);
        if (getChildCount() == 0) {
            z3luKc(jg4Z0Io9, this.dNE3s - 1);
            fk0tr(jg4Z0Io9, iMpOqqn, this.dNE3s);
        } else {
            int position = getPosition(getChildAt(0));
            int position2 = getPosition(getChildAt(getChildCount() - 1));
            z3luKc(jg4Z0Io9, position - 1);
            fk0tr(jg4Z0Io9, iMpOqqn, position2 + 1);
        }
        cNOKsX();
    }

    public final int yiLiUsMh() {
        if (getClipToPadding() || !this.fdmP9GD.osx7Pl0E()) {
            return 0;
        }
        return getOrientation() == 1 ? getPaddingTop() : getPaddingLeft();
    }

    public final void z3luKc(RecyclerView.Jg4Z0Io9 jg4Z0Io9, int i10) {
        float fCeTXybVl = ceTXybVl(i10);
        while (i10 >= 0) {
            AAnYcst aAnYcstQCP0O = qCP0O(jg4Z0Io9, fCeTXybVl, i10);
            if (supclA(aAnYcstQCP0O.eLbhX59K, aAnYcstQCP0O.zDWsfFRp)) {
                return;
            }
            fCeTXybVl = jdF33N(fCeTXybVl, this.pz7TsV.osx7Pl0E());
            if (!gbFHS2(aAnYcstQCP0O.eLbhX59K, aAnYcstQCP0O.zDWsfFRp)) {
                nyeBEo(aAnYcstQCP0O.eszJ2B0a, 0, aAnYcstQCP0O);
            }
            i10--;
        }
    }

    @Override // y5za1.AAnYcst
    public boolean zDWsfFRp() {
        return this.zigsCJW.eszJ2B0a == 0;
    }

    public final void zgyCN88q(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, VVpVRy.Carousel);
            pGHyP(typedArrayObtainStyledAttributes.getInt(VVpVRy.Carousel_carousel_alignment, 0));
            setOrientation(typedArrayObtainStyledAttributes.getInt(VVpVRy.RecyclerView_android_orientation, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public CarouselLayoutManager(XbU7b xbU7b) {
        this(xbU7b, 0);
    }

    public CarouselLayoutManager(XbU7b xbU7b, int i10) {
        this.zYD7SXW6 = false;
        this.xINpNt2d = new RFQ3AA8();
        this.dNE3s = 0;
        this.ca3iT = new View.OnLayoutChangeListener() { // from class: y5za1.RFQ3AA8
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
                CarouselLayoutManager.bsO5Vo(this.njNibPNp, view, i11, i12, i13, i14, i15, i16, i17, i18);
            }
        };
        this.xnFvJEz = -1;
        this.cOkM2 = 0;
        ax4dV(xbU7b);
        setOrientation(i10);
    }

    public CarouselLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.zYD7SXW6 = false;
        this.xINpNt2d = new RFQ3AA8();
        this.dNE3s = 0;
        this.ca3iT = new View.OnLayoutChangeListener() { // from class: y5za1.RFQ3AA8
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
                CarouselLayoutManager.bsO5Vo(this.njNibPNp, view, i12, i13, i14, i15, i16, i17, i18, i19);
            }
        };
        this.xnFvJEz = -1;
        this.cOkM2 = 0;
        ax4dV(new JQAVH());
        zgyCN88q(context, attributeSet);
    }
}
