package com.google.android.material.textfield;

import android.R;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Filterable;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import androidx.appcompat.widget.ListPopupWindow;
import androidx.core.view.B7egvu;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MaterialAutoCompleteTextView extends AppCompatAutoCompleteTextView {
    public ColorStateList ca3iT;
    public final float dNE3s;
    public final AccessibilityManager fdmP9GD;
    public ColorStateList i2VlO;
    public final int pz7TsV;
    public final Rect vskcqLTQ;
    public final ListPopupWindow xINpNt2d;
    public int zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends ArrayAdapter {
        public ColorStateList njNibPNp;
        public ColorStateList vo5p9AUA;

        public AAnYcst(Context context, int i10, String[] strArr) {
            super(context, i10, strArr);
            osx7Pl0E();
        }

        public final Drawable aXYSYCVY() {
            if (!eLbhX59K()) {
                return null;
            }
            ColorDrawable colorDrawable = new ColorDrawable(MaterialAutoCompleteTextView.this.zigsCJW);
            if (this.vo5p9AUA == null) {
                return colorDrawable;
            }
            kvnq9ju.MY3jR.yxejkub(colorDrawable, this.njNibPNp);
            return new RippleDrawable(this.vo5p9AUA, colorDrawable, null);
        }

        public final boolean eLbhX59K() {
            return MaterialAutoCompleteTextView.this.zigsCJW != 0;
        }

        public final ColorStateList eszJ2B0a() {
            if (!eLbhX59K() || !zDWsfFRp()) {
                return null;
            }
            int[] iArr = {R.attr.state_hovered, -16842919};
            int[] iArr2 = {R.attr.state_selected, -16842919};
            int colorForState = MaterialAutoCompleteTextView.this.ca3iT.getColorForState(iArr2, 0);
            int colorForState2 = MaterialAutoCompleteTextView.this.ca3iT.getColorForState(iArr, 0);
            return new ColorStateList(new int[][]{iArr2, iArr, new int[0]}, new int[]{rhrh7l5.MY3jR.rjljd6i(MaterialAutoCompleteTextView.this.zigsCJW, colorForState), rhrh7l5.MY3jR.rjljd6i(MaterialAutoCompleteTextView.this.zigsCJW, colorForState2), MaterialAutoCompleteTextView.this.zigsCJW});
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            View view2 = super.getView(i10, view, viewGroup);
            if (view2 instanceof TextView) {
                TextView textView = (TextView) view2;
                B7egvu.ax4dV(textView, MaterialAutoCompleteTextView.this.getText().toString().contentEquals(textView.getText()) ? aXYSYCVY() : null);
            }
            return view2;
        }

        public final ColorStateList ivfTYNl() {
            if (!zDWsfFRp()) {
                return null;
            }
            int[] iArr = {R.attr.state_pressed};
            return new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{MaterialAutoCompleteTextView.this.ca3iT.getColorForState(iArr, 0), 0});
        }

        public void osx7Pl0E() {
            this.vo5p9AUA = ivfTYNl();
            this.njNibPNp = eszJ2B0a();
        }

        public final boolean zDWsfFRp() {
            return MaterialAutoCompleteTextView.this.ca3iT != null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements AdapterView.OnItemClickListener {
        public MY3jR() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
            MaterialAutoCompleteTextView materialAutoCompleteTextView = MaterialAutoCompleteTextView.this;
            MaterialAutoCompleteTextView.this.q1ORKN(i10 < 0 ? materialAutoCompleteTextView.xINpNt2d.n84TFkA9() : materialAutoCompleteTextView.getAdapter().getItem(i10));
            AdapterView.OnItemClickListener onItemClickListener = MaterialAutoCompleteTextView.this.getOnItemClickListener();
            if (onItemClickListener != null) {
                if (view == null || i10 < 0) {
                    view = MaterialAutoCompleteTextView.this.xINpNt2d.c1pvtY();
                    i10 = MaterialAutoCompleteTextView.this.xINpNt2d.sMxPLer();
                    j10 = MaterialAutoCompleteTextView.this.xINpNt2d.bsO5Vo();
                }
                onItemClickListener.onItemClick(MaterialAutoCompleteTextView.this.xINpNt2d.zPJpxWz(), view, i10, j10);
            }
            MaterialAutoCompleteTextView.this.xINpNt2d.dismiss();
        }
    }

    public MaterialAutoCompleteTextView(Context context) {
        this(context, null);
    }

    public final boolean dUI84() {
        return rjljd6i() || oZ7qYn();
    }

    @Override // android.widget.AutoCompleteTextView
    public void dismissDropDown() {
        if (dUI84()) {
            this.xINpNt2d.dismiss();
        } else {
            super.dismissDropDown();
        }
    }

    public ColorStateList getDropDownBackgroundTintList() {
        return this.i2VlO;
    }

    @Override // android.widget.TextView
    public CharSequence getHint() {
        TextInputLayout textInputLayoutOsx7Pl0E = osx7Pl0E();
        return (textInputLayoutOsx7Pl0E == null || !textInputLayoutOsx7Pl0E.yiLiUsMh()) ? super.getHint() : textInputLayoutOsx7Pl0E.getHint();
    }

    public float getPopupElevation() {
        return this.dNE3s;
    }

    public int getSimpleItemSelectedColor() {
        return this.zigsCJW;
    }

    public ColorStateList getSimpleItemSelectedRippleColor() {
        return this.ca3iT;
    }

    public final boolean oZ7qYn() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        AccessibilityManager accessibilityManager = this.fdmP9GD;
        if (accessibilityManager != null && accessibilityManager.isEnabled() && (enabledAccessibilityServiceList = this.fdmP9GD.getEnabledAccessibilityServiceList(16)) != null) {
            for (AccessibilityServiceInfo accessibilityServiceInfo : enabledAccessibilityServiceList) {
                if (accessibilityServiceInfo.getSettingsActivityName() != null && accessibilityServiceInfo.getSettingsActivityName().contains("SwitchAccess")) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout textInputLayoutOsx7Pl0E = osx7Pl0E();
        if (textInputLayoutOsx7Pl0E != null && textInputLayoutOsx7Pl0E.yiLiUsMh() && super.getHint() == null && com.google.android.material.internal.HicDZW.zDWsfFRp()) {
            setHint("");
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.xINpNt2d.dismiss();
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (View.MeasureSpec.getMode(i10) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), zPJpxWz()), View.MeasureSpec.getSize(i10)), getMeasuredHeight());
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public void onWindowFocusChanged(boolean z10) {
        if (dUI84()) {
            return;
        }
        super.onWindowFocusChanged(z10);
    }

    public final TextInputLayout osx7Pl0E() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    public final void q1ORKN(Object obj) {
        setText(convertSelectionToString(obj), false);
    }

    public final void qLLw0g() {
        TextInputLayout textInputLayoutOsx7Pl0E = osx7Pl0E();
        if (textInputLayoutOsx7Pl0E != null) {
            textInputLayoutOsx7Pl0E.zgyCN88q();
        }
    }

    public final boolean rjljd6i() {
        AccessibilityManager accessibilityManager = this.fdmP9GD;
        return accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled();
    }

    @Override // android.widget.AutoCompleteTextView
    public <T extends ListAdapter & Filterable> void setAdapter(T t10) {
        super.setAdapter(t10);
        this.xINpNt2d.yxejkub(getAdapter());
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundDrawable(Drawable drawable) {
        super.setDropDownBackgroundDrawable(drawable);
        ListPopupWindow listPopupWindow = this.xINpNt2d;
        if (listPopupWindow != null) {
            listPopupWindow.eszJ2B0a(drawable);
        }
    }

    public void setDropDownBackgroundTint(int i10) {
        setDropDownBackgroundTintList(ColorStateList.valueOf(i10));
    }

    public void setDropDownBackgroundTintList(ColorStateList colorStateList) {
        this.i2VlO = colorStateList;
        Drawable dropDownBackground = getDropDownBackground();
        if (dropDownBackground instanceof q2br1ibc.HicDZW) {
            ((q2br1ibc.HicDZW) dropDownBackground).oqgjooY(this.i2VlO);
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        super.setOnItemSelectedListener(onItemSelectedListener);
        this.xINpNt2d.myMyVU(getOnItemSelectedListener());
    }

    @Override // android.widget.TextView
    public void setRawInputType(int i10) {
        super.setRawInputType(i10);
        qLLw0g();
    }

    public void setSimpleItemSelectedColor(int i10) {
        this.zigsCJW = i10;
        if (getAdapter() instanceof AAnYcst) {
            ((AAnYcst) getAdapter()).osx7Pl0E();
        }
    }

    public void setSimpleItemSelectedRippleColor(ColorStateList colorStateList) {
        this.ca3iT = colorStateList;
        if (getAdapter() instanceof AAnYcst) {
            ((AAnYcst) getAdapter()).osx7Pl0E();
        }
    }

    public void setSimpleItems(int i10) {
        setSimpleItems(getResources().getStringArray(i10));
    }

    @Override // android.widget.AutoCompleteTextView
    public void showDropDown() {
        if (dUI84()) {
            this.xINpNt2d.show();
        } else {
            super.showDropDown();
        }
    }

    public final int zPJpxWz() {
        ListAdapter adapter = getAdapter();
        TextInputLayout textInputLayoutOsx7Pl0E = osx7Pl0E();
        int i10 = 0;
        if (adapter == null || textInputLayoutOsx7Pl0E == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMin = Math.min(adapter.getCount(), Math.max(0, this.xINpNt2d.sMxPLer()) + 15);
        View view = null;
        int iMax = 0;
        for (int iMax2 = Math.max(0, iMin - 15); iMax2 < iMin; iMax2++) {
            int itemViewType = adapter.getItemViewType(iMax2);
            if (itemViewType != i10) {
                view = null;
                i10 = itemViewType;
            }
            view = adapter.getView(iMax2, view, textInputLayoutOsx7Pl0E);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax = Math.max(iMax, view.getMeasuredWidth());
        }
        Drawable drawableZDWsfFRp = this.xINpNt2d.zDWsfFRp();
        if (drawableZDWsfFRp != null) {
            drawableZDWsfFRp.getPadding(this.vskcqLTQ);
            Rect rect = this.vskcqLTQ;
            iMax += rect.left + rect.right;
        }
        return iMax + textInputLayoutOsx7Pl0E.getEndIconView().getMeasuredWidth();
    }

    public MaterialAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, g13xi.RFQ3AA8.autoCompleteTextViewStyle);
    }

    public void setSimpleItems(String[] strArr) {
        setAdapter(new AAnYcst(getContext(), this.pz7TsV, strArr));
    }

    public MaterialAutoCompleteTextView(Context context, AttributeSet attributeSet, int i10) {
        super(v8wlk89.MY3jR.eLbhX59K(context, attributeSet, i10, 0), attributeSet, i10);
        this.vskcqLTQ = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayRjljd6i = com.google.android.material.internal.IMpOqqn.rjljd6i(context2, attributeSet, g13xi.VVpVRy.MaterialAutoCompleteTextView, i10, g13xi.Bv3FS.Widget_AppCompat_AutoCompleteTextView, new int[0]);
        int i11 = g13xi.VVpVRy.MaterialAutoCompleteTextView_android_inputType;
        if (typedArrayRjljd6i.hasValue(i11) && typedArrayRjljd6i.getInt(i11, 0) == 0) {
            setKeyListener(null);
        }
        this.pz7TsV = typedArrayRjljd6i.getResourceId(g13xi.VVpVRy.MaterialAutoCompleteTextView_simpleItemLayout, g13xi.HicDZW.mtrl_auto_complete_simple_item);
        this.dNE3s = typedArrayRjljd6i.getDimensionPixelOffset(g13xi.VVpVRy.MaterialAutoCompleteTextView_android_popupElevation, g13xi.N1vNRFSd.mtrl_exposed_dropdown_menu_popup_elevation);
        int i12 = g13xi.VVpVRy.MaterialAutoCompleteTextView_dropDownBackgroundTint;
        if (typedArrayRjljd6i.hasValue(i12)) {
            this.i2VlO = ColorStateList.valueOf(typedArrayRjljd6i.getColor(i12, 0));
        }
        this.zigsCJW = typedArrayRjljd6i.getColor(g13xi.VVpVRy.MaterialAutoCompleteTextView_simpleItemSelectedColor, 0);
        this.ca3iT = qphrm.RFQ3AA8.eszJ2B0a(context2, typedArrayRjljd6i, g13xi.VVpVRy.MaterialAutoCompleteTextView_simpleItemSelectedRippleColor);
        this.fdmP9GD = (AccessibilityManager) context2.getSystemService("accessibility");
        ListPopupWindow listPopupWindow = new ListPopupWindow(context2);
        this.xINpNt2d = listPopupWindow;
        listPopupWindow.ceTXybVl(true);
        listPopupWindow.wtGiK9b(this);
        listPopupWindow.egsKh(2);
        listPopupWindow.yxejkub(getAdapter());
        listPopupWindow.f4bPf(new MY3jR());
        int i13 = g13xi.VVpVRy.MaterialAutoCompleteTextView_simpleItems;
        if (typedArrayRjljd6i.hasValue(i13)) {
            setSimpleItems(typedArrayRjljd6i.getResourceId(i13, 0));
        }
        typedArrayRjljd6i.recycle();
    }
}
