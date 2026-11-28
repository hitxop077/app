package net.one97.paytm.common.widgets;

import Z1.RXa.UMYqOM;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CustomAutoCompleteTextView extends AppCompatAutoCompleteTextView {
    public RFQ3AA8 dNE3s;
    public boolean fdmP9GD;
    public Drawable i2VlO;
    public RFQ3AA8 pz7TsV;
    public boolean vskcqLTQ;
    public Context xINpNt2d;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements View.OnTouchListener {
        public AAnYcst() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            CustomAutoCompleteTextView customAutoCompleteTextView = CustomAutoCompleteTextView.this;
            if (customAutoCompleteTextView.getCompoundDrawables()[2] != null && motionEvent.getAction() == 1 && motionEvent.getX() > (customAutoCompleteTextView.getWidth() - customAutoCompleteTextView.getPaddingRight()) - CustomAutoCompleteTextView.this.i2VlO.getIntrinsicWidth()) {
                CustomAutoCompleteTextView.this.dNE3s.eszJ2B0a();
                CustomAutoCompleteTextView.this.vskcqLTQ = true;
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements RFQ3AA8 {
        public MY3jR() {
        }

        @Override // net.one97.paytm.common.widgets.CustomAutoCompleteTextView.RFQ3AA8
        public void eszJ2B0a() {
            CustomAutoCompleteTextView.this.setText(UMYqOM.lXfbZLLNTwRb);
            CustomAutoCompleteTextView.this.eLbhX59K();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        void eszJ2B0a();
    }

    public CustomAutoCompleteTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.vskcqLTQ = false;
        MY3jR mY3jR = new MY3jR();
        this.pz7TsV = mY3jR;
        this.dNE3s = mY3jR;
        this.i2VlO = getResources().getDrawable(Gyx10a.cross_grey);
        this.xINpNt2d = context;
        osx7Pl0E(context, attributeSet);
        zDWsfFRp();
    }

    public void eLbhX59K() {
        setCompoundDrawables(null, null, null, null);
    }

    @Override // android.widget.AutoCompleteTextView
    public boolean enoughToFilter() {
        return true;
    }

    public int getRowHeight() {
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(VI3TfJlk.auto_complete_list_item_padding);
        new TypedValue();
        new DisplayMetrics();
        return (dimensionPixelSize * 2) + getContext().getResources().getDimensionPixelSize(VI3TfJlk.auto_complete_preferred_item_height);
    }

    public void ivfTYNl() {
        try {
            int i10 = 0;
            String strReplaceAll = ((ClipboardManager) this.xINpNt2d.getSystemService("clipboard")).getPrimaryClip().getItemAt(0).getText().toString().replaceAll(" ", "").replaceAll(Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, "");
            if (this.fdmP9GD) {
                if (strReplaceAll.startsWith(this.xINpNt2d.getString(JmXmcSi.mobile_number_prefix_91))) {
                    i10 = 3;
                } else if (strReplaceAll.startsWith(this.xINpNt2d.getString(JmXmcSi.mobile_number_prefix_0))) {
                    i10 = 1;
                }
            }
            setText(strReplaceAll.substring(i10, strReplaceAll.length()).trim());
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public void onFocusChanged(boolean z10, int i10, Rect rect) {
        int count;
        super.onFocusChanged(z10, i10, rect);
        if (!z10 || getFilter() == null || (count = getAdapter().getCount()) <= 0) {
            return;
        }
        setDropDownHeight(count >= 3 ? getRowHeight() * 3 : -2);
        showDropDown();
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i10) {
        boolean zOnTextContextMenuItem = super.onTextContextMenuItem(i10);
        if (i10 != 16908322) {
            return zOnTextContextMenuItem;
        }
        ivfTYNl();
        return zOnTextContextMenuItem;
    }

    public final void osx7Pl0E(Context context, AttributeSet attributeSet) {
        try {
            this.fdmP9GD = context.obtainStyledAttributes(attributeSet, Jg4Z0Io9.CustomAutoCompleteTextView).getBoolean(Jg4Z0Io9.CustomAutoCompleteTextView_isMobile, false);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public void setOnClearListener(RFQ3AA8 rfq3aa8) {
        this.dNE3s = rfq3aa8;
    }

    public void zDWsfFRp() {
        setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, this.i2VlO, (Drawable) null);
        setOnTouchListener(new AAnYcst());
        eLbhX59K();
    }

    public CustomAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.vskcqLTQ = false;
        MY3jR mY3jR = new MY3jR();
        this.pz7TsV = mY3jR;
        this.dNE3s = mY3jR;
        this.i2VlO = getResources().getDrawable(Gyx10a.cross_grey);
        this.xINpNt2d = context;
        osx7Pl0E(context, attributeSet);
        zDWsfFRp();
    }

    public CustomAutoCompleteTextView(Context context) {
        super(context);
        this.vskcqLTQ = false;
        MY3jR mY3jR = new MY3jR();
        this.pz7TsV = mY3jR;
        this.dNE3s = mY3jR;
        this.i2VlO = getResources().getDrawable(Gyx10a.cross_grey);
        this.xINpNt2d = context;
        zDWsfFRp();
    }
}
