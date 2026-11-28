package com.google.android.material.badge;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.B7egvu;
import com.google.android.material.internal.H8UuVVi;
import com.google.android.material.internal.IMpOqqn;
import g13xi.Bv3FS;
import g13xi.Lx1jI;
import g13xi.RFQ3AA8;
import g13xi.W7Cnq5;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import ku.XbU7b;
import q2br1ibc.HicDZW;
import q2br1ibc.SFMiYa;
import qphrm.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MY3jR extends Drawable implements H8UuVVi.AAnYcst {
    public WeakReference bBHqyf;
    public WeakReference ca3iT;
    public float dNE3s;
    public float fdmP9GD;
    public final H8UuVVi gmzPK;
    public float i2VlO;
    public final WeakReference njNibPNp;
    public int pz7TsV;
    public final HicDZW vo5p9AUA;
    public float vskcqLTQ;
    public final BadgeState xINpNt2d;
    public final Rect zYD7SXW6;
    public float zigsCJW;
    public static final int xnFvJEz = Bv3FS.Widget_MaterialComponents_Badge;
    public static final int cOkM2 = RFQ3AA8.badgeStyle;

    /* JADX INFO: renamed from: com.google.android.material.badge.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class RunnableC0850MY3jR implements Runnable {
        public final /* synthetic */ View njNibPNp;
        public final /* synthetic */ FrameLayout vo5p9AUA;

        public RunnableC0850MY3jR(View view, FrameLayout frameLayout) {
            this.njNibPNp = view;
            this.vo5p9AUA = frameLayout;
        }

        @Override // java.lang.Runnable
        public void run() {
            MY3jR.this.sVizei(this.njNibPNp, this.vo5p9AUA);
        }
    }

    public MY3jR(Context context, int i10, int i11, int i12, BadgeState.State state) {
        this.njNibPNp = new WeakReference(context);
        IMpOqqn.eLbhX59K(context);
        this.zYD7SXW6 = new Rect();
        H8UuVVi h8UuVVi = new H8UuVVi(this);
        this.gmzPK = h8UuVVi;
        h8UuVVi.dUI84().setTextAlign(Paint.Align.CENTER);
        BadgeState badgeState = new BadgeState(context, i10, i11, i12, state);
        this.xINpNt2d = badgeState;
        this.vo5p9AUA = new HicDZW(SFMiYa.aXYSYCVY(context, eTQUrp() ? badgeState.uTIfLNK0() : badgeState.rjljd6i(), eTQUrp() ? badgeState.q1ORKN() : badgeState.oZ7qYn()).uTIfLNK0());
        ydGaB1bU();
    }

    public static void fIz14cTt(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
    }

    public static MY3jR ivfTYNl(Context context, BadgeState.State state) {
        return new MY3jR(context, 0, cOkM2, xnFvJEz, state);
    }

    public static MY3jR zDWsfFRp(Context context) {
        return new MY3jR(context, 0, cOkM2, xnFvJEz, null);
    }

    public final void aNB31q(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup == null || viewGroup.getId() != W7Cnq5.mtrl_anchor_parent) {
            WeakReference weakReference = this.bBHqyf;
            if (weakReference == null || weakReference.get() != viewGroup) {
                fIz14cTt(view);
                FrameLayout frameLayout = new FrameLayout(view.getContext());
                frameLayout.setId(W7Cnq5.mtrl_anchor_parent);
                frameLayout.setClipChildren(false);
                frameLayout.setClipToPadding(false);
                frameLayout.setLayoutParams(view.getLayoutParams());
                frameLayout.setMinimumWidth(view.getWidth());
                frameLayout.setMinimumHeight(view.getHeight());
                int iIndexOfChild = viewGroup.indexOfChild(view);
                viewGroup.removeViewAt(iIndexOfChild);
                view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                frameLayout.addView(view);
                viewGroup.addView(frameLayout, iIndexOfChild);
                this.bBHqyf = new WeakReference(frameLayout);
                frameLayout.post(new RunnableC0850MY3jR(view, frameLayout));
            }
        }
    }

    public final void aXYSYCVY(View view) {
        float y10;
        float x10;
        View viewZPJpxWz = zPJpxWz();
        if (viewZPJpxWz == null) {
            if (!(view.getParent() instanceof View)) {
                return;
            }
            float y11 = view.getY();
            x10 = view.getX();
            viewZPJpxWz = (View) view.getParent();
            y10 = y11;
        } else if (!jdF33N()) {
            y10 = 0.0f;
            x10 = 0.0f;
        } else {
            if (!(viewZPJpxWz.getParent() instanceof View)) {
                return;
            }
            y10 = viewZPJpxWz.getY();
            x10 = viewZPJpxWz.getX();
            viewZPJpxWz = (View) viewZPJpxWz.getParent();
        }
        float fC1pvtY = c1pvtY(viewZPJpxWz, y10);
        float fUTIfLNK0 = uTIfLNK0(viewZPJpxWz, x10);
        float fOZ7qYn = oZ7qYn(viewZPJpxWz, y10);
        float fRtsRj = rtsRj(viewZPJpxWz, x10);
        if (fC1pvtY < 0.0f) {
            this.vskcqLTQ += Math.abs(fC1pvtY);
        }
        if (fUTIfLNK0 < 0.0f) {
            this.fdmP9GD += Math.abs(fUTIfLNK0);
        }
        if (fOZ7qYn > 0.0f) {
            this.vskcqLTQ -= Math.abs(fOZ7qYn);
        }
        if (fRtsRj > 0.0f) {
            this.fdmP9GD -= Math.abs(fRtsRj);
        }
    }

    public final String bsO5Vo() {
        String strN84TFkA9 = n84TFkA9();
        int iUYRSwDm = uYRSwDm();
        if (iUYRSwDm == -2 || strN84TFkA9 == null || strN84TFkA9.length() <= iUYRSwDm) {
            return strN84TFkA9;
        }
        Context context = (Context) this.njNibPNp.get();
        if (context == null) {
            return "";
        }
        return String.format(context.getString(Lx1jI.m3_exceed_max_badge_text_suffix), strN84TFkA9.substring(0, iUYRSwDm - 1), "…");
    }

    public final float c1pvtY(View view, float f10) {
        return (this.vskcqLTQ - this.zigsCJW) + view.getY() + f10;
    }

    public final void ceTXybVl() {
        Context context = (Context) this.njNibPNp.get();
        if (context == null) {
            return;
        }
        this.vo5p9AUA.setShapeAppearanceModel(SFMiYa.aXYSYCVY(context, eTQUrp() ? this.xINpNt2d.uTIfLNK0() : this.xINpNt2d.rjljd6i(), eTQUrp() ? this.xINpNt2d.q1ORKN() : this.xINpNt2d.oZ7qYn()).uTIfLNK0());
        invalidateSelf();
    }

    public final void d3penA() {
        LNd998w lNd998w;
        Context context = (Context) this.njNibPNp.get();
        if (context == null || this.gmzPK.ivfTYNl() == (lNd998w = new LNd998w(context, this.xINpNt2d.eTQUrp()))) {
            return;
        }
        this.gmzPK.qLLw0g(lNd998w, context);
        f4bPf();
        m7KrVcu();
        invalidateSelf();
    }

    public final String dUI84() {
        if (wtGiK9b()) {
            return bsO5Vo();
        }
        if (nyeBEo()) {
            return rJCQt16();
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (getBounds().isEmpty() || getAlpha() == 0 || !isVisible()) {
            return;
        }
        this.vo5p9AUA.draw(canvas);
        if (eTQUrp()) {
            osx7Pl0E(canvas);
        }
    }

    public final int eImdmIyv() {
        int iJAM6dcNA = eTQUrp() ? this.xINpNt2d.jAM6dcNA() : this.xINpNt2d.rtsRj();
        if (this.xINpNt2d.qLLw0g == 1) {
            iJAM6dcNA += eTQUrp() ? this.xINpNt2d.zPJpxWz : this.xINpNt2d.rjljd6i;
        }
        return iJAM6dcNA + this.xINpNt2d.aXYSYCVY();
    }

    public final void eLbhX59K(Rect rect, View view) {
        float f10 = eTQUrp() ? this.xINpNt2d.zDWsfFRp : this.xINpNt2d.eLbhX59K;
        this.dNE3s = f10;
        if (f10 != -1.0f) {
            this.i2VlO = f10;
            this.zigsCJW = f10;
        } else {
            this.i2VlO = Math.round((eTQUrp() ? this.xINpNt2d.dUI84 : this.xINpNt2d.ivfTYNl) / 2.0f);
            this.zigsCJW = Math.round((eTQUrp() ? this.xINpNt2d.oZ7qYn : this.xINpNt2d.osx7Pl0E) / 2.0f);
        }
        if (eTQUrp()) {
            String strDUI84 = dUI84();
            this.i2VlO = Math.max(this.i2VlO, (this.gmzPK.oZ7qYn(strDUI84) / 2.0f) + this.xINpNt2d.dUI84());
            float fMax = Math.max(this.zigsCJW, (this.gmzPK.osx7Pl0E(strDUI84) / 2.0f) + this.xINpNt2d.qLLw0g());
            this.zigsCJW = fMax;
            this.i2VlO = Math.max(this.i2VlO, fMax);
        }
        int iMK94T = mK94T();
        int iOsx7Pl0E = this.xINpNt2d.osx7Pl0E();
        if (iOsx7Pl0E == 8388691 || iOsx7Pl0E == 8388693) {
            this.vskcqLTQ = rect.bottom - iMK94T;
        } else {
            this.vskcqLTQ = rect.top + iMK94T;
        }
        int iEImdmIyv = eImdmIyv();
        int iOsx7Pl0E2 = this.xINpNt2d.osx7Pl0E();
        if (iOsx7Pl0E2 == 8388659 || iOsx7Pl0E2 == 8388691) {
            this.fdmP9GD = B7egvu.mK94T(view) == 0 ? (rect.left - this.i2VlO) + iEImdmIyv : (rect.right + this.i2VlO) - iEImdmIyv;
        } else {
            this.fdmP9GD = B7egvu.mK94T(view) == 0 ? (rect.right + this.i2VlO) - iEImdmIyv : (rect.left - this.i2VlO) + iEImdmIyv;
        }
        if (this.xINpNt2d.fk0tr()) {
            aXYSYCVY(view);
        }
    }

    public final boolean eTQUrp() {
        return wtGiK9b() || nyeBEo();
    }

    public final void egsKh() {
        WeakReference weakReference = this.ca3iT;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        View view = (View) this.ca3iT.get();
        WeakReference weakReference2 = this.bBHqyf;
        sVizei(view, weakReference2 != null ? (FrameLayout) weakReference2.get() : null);
    }

    @Override // com.google.android.material.internal.H8UuVVi.AAnYcst
    public void eszJ2B0a() {
        invalidateSelf();
    }

    public final void f4bPf() {
        this.gmzPK.dUI84().setColor(this.xINpNt2d.zPJpxWz());
        invalidateSelf();
    }

    public final void fk0tr() {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(this.xINpNt2d.ivfTYNl());
        if (this.vo5p9AUA.c1pvtY() != colorStateListValueOf) {
            this.vo5p9AUA.oqgjooY(colorStateListValueOf);
            invalidateSelf();
        }
    }

    public final void gA0EO() {
        this.gmzPK.dUI84().setAlpha(getAlpha());
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.xINpNt2d.zDWsfFRp();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.zYD7SXW6.height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.zYD7SXW6.width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return false;
    }

    public final String jAM6dcNA() {
        Context context;
        if (this.xINpNt2d.rJCQt16() == 0 || (context = (Context) this.njNibPNp.get()) == null) {
            return null;
        }
        return (this.pz7TsV == -2 || mTWLV() <= this.pz7TsV) ? context.getResources().getQuantityString(this.xINpNt2d.rJCQt16(), mTWLV(), Integer.valueOf(mTWLV())) : context.getString(this.xINpNt2d.uYRSwDm(), Integer.valueOf(this.pz7TsV));
    }

    public final boolean jdF33N() {
        FrameLayout frameLayoutZPJpxWz = zPJpxWz();
        return frameLayoutZPJpxWz != null && frameLayoutZPJpxWz.getId() == W7Cnq5.mtrl_anchor_parent;
    }

    public final void m7KrVcu() {
        Context context = (Context) this.njNibPNp.get();
        WeakReference weakReference = this.ca3iT;
        View view = weakReference != null ? (View) weakReference.get() : null;
        if (context == null || view == null) {
            return;
        }
        Rect rect = new Rect();
        rect.set(this.zYD7SXW6);
        Rect rect2 = new Rect();
        view.getDrawingRect(rect2);
        WeakReference weakReference2 = this.bBHqyf;
        ViewGroup viewGroup = weakReference2 != null ? (ViewGroup) weakReference2.get() : null;
        if (viewGroup != null || AAnYcst.eszJ2B0a) {
            if (viewGroup == null) {
                viewGroup = (ViewGroup) view.getParent();
            }
            viewGroup.offsetDescendantRectToMyCoords(view, rect2);
        }
        eLbhX59K(rect2, view);
        AAnYcst.osx7Pl0E(this.zYD7SXW6, this.fdmP9GD, this.vskcqLTQ, this.i2VlO, this.zigsCJW);
        float f10 = this.dNE3s;
        if (f10 != -1.0f) {
            this.vo5p9AUA.kOOHmYh(f10);
        }
        if (rect.equals(this.zYD7SXW6)) {
            return;
        }
        this.vo5p9AUA.setBounds(this.zYD7SXW6);
    }

    public final int mK94T() {
        int iWtGiK9b = this.xINpNt2d.wtGiK9b();
        if (eTQUrp()) {
            iWtGiK9b = this.xINpNt2d.nyeBEo();
            Context context = (Context) this.njNibPNp.get();
            if (context != null) {
                iWtGiK9b = dkax3h0.MY3jR.eLbhX59K(iWtGiK9b, iWtGiK9b - this.xINpNt2d.oyaOvpOs(), dkax3h0.MY3jR.aXYSYCVY(0.0f, 1.0f, 0.3f, 1.0f, qphrm.RFQ3AA8.osx7Pl0E(context) - 1.0f));
            }
        }
        if (this.xINpNt2d.qLLw0g == 0) {
            iWtGiK9b -= Math.round(this.zigsCJW);
        }
        return iWtGiK9b + this.xINpNt2d.eLbhX59K();
    }

    public int mTWLV() {
        if (this.xINpNt2d.jdF33N()) {
            return this.xINpNt2d.sMxPLer();
        }
        return 0;
    }

    public final void myMyVU() {
        rrOpSI();
        this.gmzPK.q1ORKN(true);
        m7KrVcu();
        invalidateSelf();
    }

    public String n84TFkA9() {
        return this.xINpNt2d.mK94T();
    }

    public boolean nyeBEo() {
        return !this.xINpNt2d.gA0EO() && this.xINpNt2d.jdF33N();
    }

    public final float oZ7qYn(View view, float f10) {
        if (!(view.getParent() instanceof View)) {
            return 0.0f;
        }
        return ((this.vskcqLTQ + this.zigsCJW) - (((View) view.getParent()).getHeight() - view.getY())) + f10;
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.H8UuVVi.AAnYcst
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    public final void osx7Pl0E(Canvas canvas) {
        String strDUI84 = dUI84();
        if (strDUI84 != null) {
            Rect rect = new Rect();
            this.gmzPK.dUI84().getTextBounds(strDUI84, 0, strDUI84.length(), rect);
            float fExactCenterY = this.vskcqLTQ - rect.exactCenterY();
            canvas.drawText(strDUI84, this.fdmP9GD, rect.bottom <= 0 ? (int) fExactCenterY : Math.round(fExactCenterY), this.gmzPK.dUI84());
        }
    }

    public BadgeState.State oyaOvpOs() {
        return this.xINpNt2d.eImdmIyv();
    }

    public int q1ORKN() {
        return this.xINpNt2d.rtsRj();
    }

    public final CharSequence qLLw0g() {
        return this.xINpNt2d.mTWLV();
    }

    public final String rJCQt16() {
        if (this.pz7TsV == -2 || mTWLV() <= this.pz7TsV) {
            return NumberFormat.getInstance(this.xINpNt2d.c1pvtY()).format(mTWLV());
        }
        Context context = (Context) this.njNibPNp.get();
        return context == null ? "" : String.format(this.xINpNt2d.c1pvtY(), context.getString(Lx1jI.mtrl_exceed_max_badge_number_suffix), Integer.valueOf(this.pz7TsV), XbU7b.ANY_NON_NULL_MARKER);
    }

    public CharSequence rjljd6i() {
        if (!isVisible()) {
            return null;
        }
        if (wtGiK9b()) {
            return sMxPLer();
        }
        return nyeBEo() ? jAM6dcNA() : qLLw0g();
    }

    public final void rrOpSI() {
        if (uYRSwDm() != -2) {
            this.pz7TsV = ((int) Math.pow(10.0d, ((double) uYRSwDm()) - 1.0d)) - 1;
        } else {
            this.pz7TsV = yxejkub();
        }
    }

    public final float rtsRj(View view, float f10) {
        if (!(view.getParent() instanceof View)) {
            return 0.0f;
        }
        return ((this.fdmP9GD + this.i2VlO) - (((View) view.getParent()).getWidth() - view.getX())) + f10;
    }

    public final CharSequence sMxPLer() {
        CharSequence charSequenceYxejkub = this.xINpNt2d.yxejkub();
        return charSequenceYxejkub != null ? charSequenceYxejkub : n84TFkA9();
    }

    public void sVizei(View view, FrameLayout frameLayout) {
        this.ca3iT = new WeakReference(view);
        boolean z10 = AAnYcst.eszJ2B0a;
        if (z10 && frameLayout == null) {
            aNB31q(view);
        } else {
            this.bBHqyf = new WeakReference(frameLayout);
        }
        if (!z10) {
            fIz14cTt(view);
        }
        m7KrVcu();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.xINpNt2d.ceTXybVl(i10);
        gA0EO();
    }

    public final void sgXstV() {
        boolean zZ3luKc = this.xINpNt2d.z3luKc();
        setVisible(zZ3luKc, false);
        if (!AAnYcst.eszJ2B0a || zPJpxWz() == null || zZ3luKc) {
            return;
        }
        ((ViewGroup) zPJpxWz().getParent()).invalidate();
    }

    public final float uTIfLNK0(View view, float f10) {
        return (this.fdmP9GD - this.i2VlO) + view.getX() + f10;
    }

    public int uYRSwDm() {
        return this.xINpNt2d.n84TFkA9();
    }

    public boolean wtGiK9b() {
        return this.xINpNt2d.gA0EO();
    }

    public final void ydGaB1bU() {
        ceTXybVl();
        d3penA();
        myMyVU();
        z3luKc();
        gA0EO();
        fk0tr();
        f4bPf();
        egsKh();
        m7KrVcu();
        sgXstV();
    }

    public int yxejkub() {
        return this.xINpNt2d.bsO5Vo();
    }

    public final void z3luKc() {
        this.gmzPK.q1ORKN(true);
        ceTXybVl();
        m7KrVcu();
        invalidateSelf();
    }

    public FrameLayout zPJpxWz() {
        WeakReference weakReference = this.bBHqyf;
        if (weakReference != null) {
            return (FrameLayout) weakReference.get();
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
