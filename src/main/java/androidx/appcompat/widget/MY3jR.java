package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.B7egvu;
import androidx.core.view.CPitRVD;
import androidx.core.view.ROakya;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MY3jR extends ViewGroup {
    public ROakya fdmP9GD;
    public ActionMenuView gmzPK;
    public final C0289MY3jR njNibPNp;
    public boolean pz7TsV;
    public final Context vo5p9AUA;
    public boolean vskcqLTQ;
    public int xINpNt2d;
    public ActionMenuPresenter zYD7SXW6;

    /* JADX INFO: renamed from: androidx.appcompat.widget.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C0289MY3jR implements CPitRVD {
        public int aXYSYCVY;
        public boolean eszJ2B0a = false;

        public C0289MY3jR() {
        }

        @Override // androidx.core.view.CPitRVD
        public void aXYSYCVY(View view) {
            if (this.eszJ2B0a) {
                return;
            }
            MY3jR mY3jR = MY3jR.this;
            mY3jR.fdmP9GD = null;
            MY3jR.super.setVisibility(this.aXYSYCVY);
        }

        @Override // androidx.core.view.CPitRVD
        public void eLbhX59K(View view) {
            MY3jR.super.setVisibility(0);
            this.eszJ2B0a = false;
        }

        @Override // androidx.core.view.CPitRVD
        public void eszJ2B0a(View view) {
            this.eszJ2B0a = true;
        }

        public C0289MY3jR zDWsfFRp(ROakya rOakya, int i10) {
            MY3jR.this.fdmP9GD = rOakya;
            this.aXYSYCVY = i10;
            return this;
        }
    }

    public MY3jR(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.njNibPNp = new C0289MY3jR();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(phbrmr.MY3jR.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.vo5p9AUA = context;
        } else {
            this.vo5p9AUA = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }

    public static int zDWsfFRp(int i10, int i11, boolean z10) {
        return z10 ? i10 - i11 : i10 + i11;
    }

    public int eLbhX59K(View view, int i10, int i11, int i12) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i10, Integer.MIN_VALUE), i11);
        return Math.max(0, (i10 - view.getMeasuredWidth()) - i12);
    }

    public int getAnimatedVisibility() {
        return this.fdmP9GD != null ? this.njNibPNp.aXYSYCVY : getVisibility();
    }

    public int getContentHeight() {
        return this.xINpNt2d;
    }

    public int ivfTYNl(View view, int i10, int i11, int i12, boolean z10) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i13 = i11 + ((i12 - measuredHeight) / 2);
        if (z10) {
            view.layout(i10 - measuredWidth, i13, i10, measuredHeight + i13);
        } else {
            view.layout(i10, i13, i10 + measuredWidth, measuredHeight + i13);
        }
        return z10 ? -measuredWidth : measuredWidth;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, phbrmr.JQAVH.ActionBar, phbrmr.MY3jR.actionBarStyle, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(phbrmr.JQAVH.ActionBar_height, 0));
        typedArrayObtainStyledAttributes.recycle();
        ActionMenuPresenter actionMenuPresenter = this.zYD7SXW6;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.ceTXybVl(configuration);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.pz7TsV = false;
        }
        if (!this.pz7TsV) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.pz7TsV = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.pz7TsV = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.vskcqLTQ = false;
        }
        if (!this.vskcqLTQ) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.vskcqLTQ = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.vskcqLTQ = false;
        }
        return true;
    }

    public ROakya osx7Pl0E(int i10, long j10) {
        ROakya rOakya = this.fdmP9GD;
        if (rOakya != null) {
            rOakya.eLbhX59K();
        }
        if (i10 != 0) {
            ROakya rOakyaAXYSYCVY = B7egvu.ivfTYNl(this).aXYSYCVY(0.0f);
            rOakyaAXYSYCVY.ivfTYNl(j10);
            rOakyaAXYSYCVY.dUI84(this.njNibPNp.zDWsfFRp(rOakyaAXYSYCVY, i10));
            return rOakyaAXYSYCVY;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        ROakya rOakyaAXYSYCVY2 = B7egvu.ivfTYNl(this).aXYSYCVY(1.0f);
        rOakyaAXYSYCVY2.ivfTYNl(j10);
        rOakyaAXYSYCVY2.dUI84(this.njNibPNp.zDWsfFRp(rOakyaAXYSYCVY2, i10));
        return rOakyaAXYSYCVY2;
    }

    public abstract void setContentHeight(int i10);

    @Override // android.view.View
    public void setVisibility(int i10) {
        if (i10 != getVisibility()) {
            ROakya rOakya = this.fdmP9GD;
            if (rOakya != null) {
                rOakya.eLbhX59K();
            }
            super.setVisibility(i10);
        }
    }
}
