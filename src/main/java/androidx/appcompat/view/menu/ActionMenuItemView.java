package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.AliKj1I;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.BgOcqi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class ActionMenuItemView extends AppCompatTextView implements JQAVH.MY3jR, View.OnClickListener, ActionMenuView.MY3jR {
    public int dNE3s;
    public AAnYcst fdmP9GD;
    public Drawable gmzPK;
    public int i2VlO;
    public W7Cnq5 njNibPNp;
    public boolean pz7TsV;
    public CharSequence vo5p9AUA;
    public boolean vskcqLTQ;
    public AliKj1I xINpNt2d;
    public N1vNRFSd.AAnYcst zYD7SXW6;
    public int zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst {
        public abstract w21gkqr.XbU7b eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends AliKj1I {
        public MY3jR() {
            super(ActionMenuItemView.this);
        }

        @Override // androidx.appcompat.widget.AliKj1I
        public w21gkqr.XbU7b aXYSYCVY() {
            AAnYcst aAnYcst = ActionMenuItemView.this.fdmP9GD;
            if (aAnYcst != null) {
                return aAnYcst.eszJ2B0a();
            }
            return null;
        }

        @Override // androidx.appcompat.widget.AliKj1I
        public boolean eLbhX59K() {
            w21gkqr.XbU7b xbU7bAXYSYCVY;
            ActionMenuItemView actionMenuItemView = ActionMenuItemView.this;
            N1vNRFSd.AAnYcst aAnYcst = actionMenuItemView.zYD7SXW6;
            return aAnYcst != null && aAnYcst.osx7Pl0E(actionMenuItemView.njNibPNp) && (xbU7bAXYSYCVY = aXYSYCVY()) != null && xbU7bAXYSYCVY.aXYSYCVY();
        }
    }

    public ActionMenuItemView(Context context) {
        this(context, null);
    }

    @Override // androidx.appcompat.widget.ActionMenuView.MY3jR
    public boolean aXYSYCVY() {
        return dUI84() && this.njNibPNp.getIcon() == null;
    }

    public boolean dUI84() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // androidx.appcompat.view.menu.JQAVH.MY3jR
    public boolean eLbhX59K() {
        return true;
    }

    @Override // androidx.appcompat.widget.ActionMenuView.MY3jR
    public boolean eszJ2B0a() {
        return dUI84();
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // androidx.appcompat.view.menu.JQAVH.MY3jR
    public W7Cnq5 getItemData() {
        return this.njNibPNp;
    }

    @Override // androidx.appcompat.view.menu.JQAVH.MY3jR
    public void ivfTYNl(W7Cnq5 w7Cnq5, int i10) {
        this.njNibPNp = w7Cnq5;
        setIcon(w7Cnq5.getIcon());
        setTitle(w7Cnq5.rjljd6i(this));
        setId(w7Cnq5.getItemId());
        setVisibility(w7Cnq5.isVisible() ? 0 : 8);
        setEnabled(w7Cnq5.isEnabled());
        if (w7Cnq5.hasSubMenu() && this.xINpNt2d == null) {
            this.xINpNt2d = new MY3jR();
        }
    }

    public final boolean oZ7qYn() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i10 = configuration.screenWidthDp;
        int i11 = configuration.screenHeightDp;
        if (i10 < 480) {
            return (i10 >= 640 && i11 >= 480) || configuration.orientation == 2;
        }
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        N1vNRFSd.AAnYcst aAnYcst = this.zYD7SXW6;
        if (aAnYcst != null) {
            aAnYcst.osx7Pl0E(this.njNibPNp);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.vskcqLTQ = oZ7qYn();
        rjljd6i();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i10, int i11) {
        int i12;
        boolean zDUI84 = dUI84();
        if (zDUI84 && (i12 = this.i2VlO) >= 0) {
            super.setPadding(i12, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int measuredWidth = getMeasuredWidth();
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, this.dNE3s) : this.dNE3s;
        if (mode != 1073741824 && this.dNE3s > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i11);
        }
        if (zDUI84 || this.gmzPK == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.gmzPK.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        AliKj1I aliKj1I;
        if (this.njNibPNp.hasSubMenu() && (aliKj1I = this.xINpNt2d) != null && aliKj1I.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void rjljd6i() {
        boolean z10 = true;
        boolean z11 = !TextUtils.isEmpty(this.vo5p9AUA);
        if (this.gmzPK != null && (!this.njNibPNp.nyeBEo() || (!this.vskcqLTQ && !this.pz7TsV))) {
            z10 = false;
        }
        boolean z12 = z11 & z10;
        setText(z12 ? this.vo5p9AUA : null);
        CharSequence contentDescription = this.njNibPNp.getContentDescription();
        if (TextUtils.isEmpty(contentDescription)) {
            setContentDescription(z12 ? null : this.njNibPNp.getTitle());
        } else {
            setContentDescription(contentDescription);
        }
        CharSequence tooltipText = this.njNibPNp.getTooltipText();
        if (TextUtils.isEmpty(tooltipText)) {
            BgOcqi.eszJ2B0a(this, z12 ? null : this.njNibPNp.getTitle());
        } else {
            BgOcqi.eszJ2B0a(this, tooltipText);
        }
    }

    public void setExpandedFormat(boolean z10) {
        if (this.pz7TsV != z10) {
            this.pz7TsV = z10;
            W7Cnq5 w7Cnq5 = this.njNibPNp;
            if (w7Cnq5 != null) {
                w7Cnq5.eLbhX59K();
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.gmzPK = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i10 = this.zigsCJW;
            if (intrinsicWidth > i10) {
                intrinsicHeight = (int) (intrinsicHeight * (i10 / intrinsicWidth));
                intrinsicWidth = i10;
            }
            if (intrinsicHeight > i10) {
                intrinsicWidth = (int) (intrinsicWidth * (i10 / intrinsicHeight));
            } else {
                i10 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i10);
        }
        setCompoundDrawables(drawable, null, null, null);
        rjljd6i();
    }

    public void setItemInvoker(N1vNRFSd.AAnYcst aAnYcst) {
        this.zYD7SXW6 = aAnYcst;
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i10, int i11, int i12, int i13) {
        this.i2VlO = i10;
        super.setPadding(i10, i11, i12, i13);
    }

    public void setPopupCallback(AAnYcst aAnYcst) {
        this.fdmP9GD = aAnYcst;
    }

    public void setTitle(CharSequence charSequence) {
        this.vo5p9AUA = charSequence;
        rjljd6i();
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Resources resources = context.getResources();
        this.vskcqLTQ = oZ7qYn();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, phbrmr.JQAVH.ActionMenuItemView, i10, 0);
        this.dNE3s = typedArrayObtainStyledAttributes.getDimensionPixelSize(phbrmr.JQAVH.ActionMenuItemView_android_minWidth, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.zigsCJW = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.i2VlO = -1;
        setSaveEnabled(false);
    }

    public void setCheckable(boolean z10) {
    }

    public void setChecked(boolean z10) {
    }

    public void setShortcut(boolean z10, char c10) {
    }
}
