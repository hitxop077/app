package com.google.android.material.textfield;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.UvR31Td;
import androidx.core.view.B7egvu;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class NUIvmoc extends LinearLayout {
    public final TextInputLayout.XbU7b aunfN;
    public int bBHqyf;
    public View.OnLongClickListener cOkM2;
    public PorterDuff.Mode ca3iT;
    public int dNE3s;
    public View.OnLongClickListener fdmP9GD;
    public final CheckableImageButton gmzPK;
    public final TextWatcher gzG2nSGx;
    public final LinkedHashSet i2VlO;
    public final AccessibilityManager kEFka3;
    public boolean lw3QOa;
    public n61oxo9k.RFQ3AA8.MY3jR nhkrxQ;
    public final TextInputLayout njNibPNp;
    public final LNd998w pz7TsV;
    public EditText qLTwSRg;
    public CharSequence sRtu3PUY;
    public final FrameLayout vo5p9AUA;
    public final CheckableImageButton vskcqLTQ;
    public PorterDuff.Mode xINpNt2d;
    public ImageView.ScaleType xnFvJEz;
    public final TextView ytgMq;
    public ColorStateList zYD7SXW6;
    public ColorStateList zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements TextInputLayout.XbU7b {
        public AAnYcst() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.XbU7b
        public void eszJ2B0a(TextInputLayout textInputLayout) {
            if (NUIvmoc.this.qLTwSRg == textInputLayout.getEditText()) {
                return;
            }
            if (NUIvmoc.this.qLTwSRg != null) {
                NUIvmoc.this.qLTwSRg.removeTextChangedListener(NUIvmoc.this.gzG2nSGx);
                if (NUIvmoc.this.qLTwSRg.getOnFocusChangeListener() == NUIvmoc.this.uTIfLNK0().ivfTYNl()) {
                    NUIvmoc.this.qLTwSRg.setOnFocusChangeListener(null);
                }
            }
            NUIvmoc.this.qLTwSRg = textInputLayout.getEditText();
            if (NUIvmoc.this.qLTwSRg != null) {
                NUIvmoc.this.qLTwSRg.addTextChangedListener(NUIvmoc.this.gzG2nSGx);
            }
            NUIvmoc.this.uTIfLNK0().uYRSwDm(NUIvmoc.this.qLTwSRg);
            NUIvmoc nUIvmoc = NUIvmoc.this;
            nUIvmoc.oFBLnx7(nUIvmoc.uTIfLNK0());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w {
        public final NUIvmoc aXYSYCVY;
        public final int eLbhX59K;
        public final SparseArray eszJ2B0a = new SparseArray();
        public final int zDWsfFRp;

        public LNd998w(NUIvmoc nUIvmoc, UvR31Td uvR31Td) {
            this.aXYSYCVY = nUIvmoc;
            this.eLbhX59K = uvR31Td.uYRSwDm(g13xi.VVpVRy.TextInputLayout_endIconDrawable, 0);
            this.zDWsfFRp = uvR31Td.uYRSwDm(g13xi.VVpVRy.TextInputLayout_passwordToggleDrawable, 0);
        }

        public final O5Z56VT6 aXYSYCVY(int i10) {
            if (i10 == -1) {
                return new W7Cnq5(this.aXYSYCVY);
            }
            if (i10 == 0) {
                return new Jg4Z0Io9(this.aXYSYCVY);
            }
            if (i10 == 1) {
                return new H8UuVVi(this.aXYSYCVY, this.zDWsfFRp);
            }
            if (i10 == 2) {
                return new XbU7b(this.aXYSYCVY);
            }
            if (i10 == 3) {
                return new VI3TfJlk(this.aXYSYCVY);
            }
            throw new IllegalArgumentException("Invalid end icon mode: " + i10);
        }

        public O5Z56VT6 eLbhX59K(int i10) {
            O5Z56VT6 o5z56vt6 = (O5Z56VT6) this.eszJ2B0a.get(i10);
            if (o5z56vt6 != null) {
                return o5z56vt6;
            }
            O5Z56VT6 o5z56vt6AXYSYCVY = aXYSYCVY(i10);
            this.eszJ2B0a.append(i10, o5z56vt6AXYSYCVY);
            return o5z56vt6AXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends com.google.android.material.internal.RkdvoZ {
        public MY3jR() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            NUIvmoc.this.uTIfLNK0().eszJ2B0a(editable);
        }

        @Override // com.google.android.material.internal.RkdvoZ, android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            NUIvmoc.this.uTIfLNK0().aXYSYCVY(charSequence, i10, i11, i12);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements View.OnAttachStateChangeListener {
        public RFQ3AA8() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            NUIvmoc.this.dUI84();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            NUIvmoc.this.sgXstV();
        }
    }

    public NUIvmoc(TextInputLayout textInputLayout, UvR31Td uvR31Td) {
        super(textInputLayout.getContext());
        this.dNE3s = 0;
        this.i2VlO = new LinkedHashSet();
        this.gzG2nSGx = new MY3jR();
        AAnYcst aAnYcst = new AAnYcst();
        this.aunfN = aAnYcst;
        this.kEFka3 = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.njNibPNp = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.vo5p9AUA = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        CheckableImageButton checkableImageButtonRjljd6i = rjljd6i(this, layoutInflaterFrom, g13xi.W7Cnq5.text_input_error_icon);
        this.gmzPK = checkableImageButtonRjljd6i;
        CheckableImageButton checkableImageButtonRjljd6i2 = rjljd6i(frameLayout, layoutInflaterFrom, g13xi.W7Cnq5.text_input_end_icon);
        this.vskcqLTQ = checkableImageButtonRjljd6i2;
        this.pz7TsV = new LNd998w(this, uvR31Td);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.ytgMq = appCompatTextView;
        wtGiK9b(uvR31Td);
        nyeBEo(uvR31Td);
        jdF33N(uvR31Td);
        frameLayout.addView(checkableImageButtonRjljd6i2);
        addView(appCompatTextView);
        addView(frameLayout);
        addView(checkableImageButtonRjljd6i);
        textInputLayout.rjljd6i(aAnYcst);
        addOnAttachStateChangeListener(new RFQ3AA8());
    }

    public void aNB31q(boolean z10) {
        this.vskcqLTQ.setCheckable(z10);
    }

    public void ajI4U(ColorStateList colorStateList) {
        this.zigsCJW = colorStateList;
        AXWzg4r.eszJ2B0a(this.njNibPNp, this.vskcqLTQ, colorStateList, this.ca3iT);
    }

    public void akPTh9t(boolean z10) {
        if (fk0tr() != z10) {
            this.vskcqLTQ.setVisibility(z10 ? 0 : 8);
            k1RnCK1W();
            cNOKsX();
            this.njNibPNp.iQPti();
        }
    }

    public final void asrpyB(boolean z10) {
        if (!z10 || uYRSwDm() == null) {
            AXWzg4r.eszJ2B0a(this.njNibPNp, this.vskcqLTQ, this.zigsCJW, this.ca3iT);
            return;
        }
        Drawable drawableMutate = kvnq9ju.MY3jR.jAM6dcNA(uYRSwDm()).mutate();
        kvnq9ju.MY3jR.uYRSwDm(drawableMutate, this.njNibPNp.getErrorCurrentTextColors());
        this.vskcqLTQ.setImageDrawable(drawableMutate);
    }

    public final void ax4dV(O5Z56VT6 o5z56vt6) {
        sgXstV();
        this.nhkrxQ = null;
        o5z56vt6.n84TFkA9();
    }

    public void baBvqf(ColorStateList colorStateList) {
        if (this.zYD7SXW6 != colorStateList) {
            this.zYD7SXW6 = colorStateList;
            AXWzg4r.eszJ2B0a(this.njNibPNp, this.gmzPK, colorStateList, this.xINpNt2d);
        }
    }

    public Drawable bsO5Vo() {
        return this.vskcqLTQ.getDrawable();
    }

    public void bzHsCEa(View.OnLongClickListener onLongClickListener) {
        this.cOkM2 = onLongClickListener;
        AXWzg4r.rjljd6i(this.vskcqLTQ, onLongClickListener);
    }

    public ColorStateList c1pvtY() {
        return this.ytgMq.getTextColors();
    }

    public void cNOKsX() {
        if (this.njNibPNp.zYD7SXW6 == null) {
            return;
        }
        B7egvu.gGesuy64(this.ytgMq, getContext().getResources().getDimensionPixelSize(g13xi.N1vNRFSd.material_input_text_to_prefix_suffix_padding), this.njNibPNp.zYD7SXW6.getPaddingTop(), (fk0tr() || z3luKc()) ? 0 : B7egvu.jdF33N(this.njNibPNp.zYD7SXW6), this.njNibPNp.zYD7SXW6.getPaddingBottom());
    }

    public void ceTXybVl() {
        pIeOLUO0();
        f4bPf();
        d3penA();
        if (uTIfLNK0().oyaOvpOs()) {
            asrpyB(this.njNibPNp.pXVfQS());
        }
    }

    public void cn2fu(int i10) {
        qCP0O(i10 != 0 ? epklhjf.MY3jR.aXYSYCVY(getContext(), i10) : null);
    }

    public void d3penA() {
        AXWzg4r.zDWsfFRp(this.njNibPNp, this.vskcqLTQ, this.zigsCJW);
    }

    public final void dUI84() {
        if (this.nhkrxQ == null || this.kEFka3 == null || !B7egvu.hOK23P5(this)) {
            return;
        }
        n61oxo9k.RFQ3AA8.eszJ2B0a(this.kEFka3, this.nhkrxQ);
    }

    public void dhljW(View.OnClickListener onClickListener) {
        AXWzg4r.oZ7qYn(this.gmzPK, onClickListener, this.fdmP9GD);
    }

    public void e13FQ6(boolean z10) {
        if (z10 && this.dNE3s != 1) {
            yiLiUsMh(1);
        } else {
            if (z10) {
                return;
            }
            yiLiUsMh(0);
        }
    }

    public int eImdmIyv() {
        return B7egvu.jdF33N(this) + B7egvu.jdF33N(this.ytgMq) + ((fk0tr() || z3luKc()) ? this.vskcqLTQ.getMeasuredWidth() + androidx.core.view.XR9Xco.aXYSYCVY((ViewGroup.MarginLayoutParams) this.vskcqLTQ.getLayoutParams()) : 0);
    }

    public boolean eTQUrp() {
        return this.dNE3s != 0;
    }

    public void egsKh(boolean z10) {
        this.lw3QOa = z10;
        u4hrVG5i();
    }

    public void f4bPf() {
        AXWzg4r.zDWsfFRp(this.njNibPNp, this.gmzPK, this.zYD7SXW6);
    }

    public void fIz14cTt(int i10) {
        sVizei(i10 != 0 ? getResources().getText(i10) : null);
    }

    public boolean fk0tr() {
        return this.vo5p9AUA.getVisibility() == 0 && this.vskcqLTQ.getVisibility() == 0;
    }

    public boolean gA0EO() {
        return eTQUrp() && this.vskcqLTQ.isChecked();
    }

    public void gOqrBax(View.OnClickListener onClickListener) {
        AXWzg4r.oZ7qYn(this.vskcqLTQ, onClickListener, this.cOkM2);
    }

    public void gbFHS2(int i10) {
        supclA(i10 != 0 ? getResources().getText(i10) : null);
    }

    public void hOK23P5(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (i10 != this.bBHqyf) {
            this.bBHqyf = i10;
            AXWzg4r.dUI84(this.vskcqLTQ, i10);
            AXWzg4r.dUI84(this.gmzPK, i10);
        }
    }

    public void htsFy(Drawable drawable) {
        this.gmzPK.setImageDrawable(drawable);
        pIeOLUO0();
        AXWzg4r.eszJ2B0a(this.njNibPNp, this.gmzPK, this.zYD7SXW6, this.xINpNt2d);
    }

    public void iQPti(CharSequence charSequence) {
        this.sRtu3PUY = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.ytgMq.setText(charSequence);
        u4hrVG5i();
    }

    public CheckableImageButton jAM6dcNA() {
        return this.vskcqLTQ;
    }

    public void jNLC3lHE(ImageView.ScaleType scaleType) {
        this.xnFvJEz = scaleType;
        AXWzg4r.zPJpxWz(this.vskcqLTQ, scaleType);
        AXWzg4r.zPJpxWz(this.gmzPK, scaleType);
    }

    public final void jdF33N(UvR31Td uvR31Td) {
        this.ytgMq.setVisibility(8);
        this.ytgMq.setId(g13xi.W7Cnq5.textinput_suffix_text);
        this.ytgMq.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        B7egvu.pGHyP(this.ytgMq, 1);
        rCZ0V(uvR31Td.uYRSwDm(g13xi.VVpVRy.TextInputLayout_suffixTextAppearance, 0));
        int i10 = g13xi.VVpVRy.TextInputLayout_suffixTextColor;
        if (uvR31Td.rtsRj(i10)) {
            pGHyP(uvR31Td.eLbhX59K(i10));
        }
        iQPti(uvR31Td.mTWLV(g13xi.VVpVRy.TextInputLayout_suffixText));
    }

    public final void k1RnCK1W() {
        this.vo5p9AUA.setVisibility((this.vskcqLTQ.getVisibility() != 0 || z3luKc()) ? 8 : 0);
        setVisibility((fk0tr() || z3luKc() || ((this.sRtu3PUY == null || this.lw3QOa) ? '\b' : (char) 0) == 0) ? 0 : 8);
    }

    public void kOOHmYh(ColorStateList colorStateList) {
        if (this.zigsCJW != colorStateList) {
            this.zigsCJW = colorStateList;
            AXWzg4r.eszJ2B0a(this.njNibPNp, this.vskcqLTQ, colorStateList, this.ca3iT);
        }
    }

    public void m7KrVcu(int i10) {
        rrOpSI(i10 != 0 ? epklhjf.MY3jR.aXYSYCVY(getContext(), i10) : null);
    }

    public TextView mK94T() {
        return this.ytgMq;
    }

    public int mTWLV() {
        return this.dNE3s;
    }

    public void myMyVU(boolean z10) {
        boolean z11;
        boolean zIsActivated;
        boolean zIsChecked;
        O5Z56VT6 o5z56vt6UTIfLNK0 = uTIfLNK0();
        boolean z12 = true;
        if (!o5z56vt6UTIfLNK0.q1ORKN() || (zIsChecked = this.vskcqLTQ.isChecked()) == o5z56vt6UTIfLNK0.uTIfLNK0()) {
            z11 = false;
        } else {
            this.vskcqLTQ.setChecked(!zIsChecked);
            z11 = true;
        }
        if (!o5z56vt6UTIfLNK0.zPJpxWz() || (zIsActivated = this.vskcqLTQ.isActivated()) == o5z56vt6UTIfLNK0.qLLw0g()) {
            z12 = z11;
        } else {
            ydGaB1bU(!zIsActivated);
        }
        if (z10 || z12) {
            d3penA();
        }
    }

    public CharSequence n84TFkA9() {
        return this.vskcqLTQ.getContentDescription();
    }

    public final void nyeBEo(UvR31Td uvR31Td) {
        int i10 = g13xi.VVpVRy.TextInputLayout_passwordToggleEnabled;
        if (!uvR31Td.rtsRj(i10)) {
            int i11 = g13xi.VVpVRy.TextInputLayout_endIconTint;
            if (uvR31Td.rtsRj(i11)) {
                this.zigsCJW = qphrm.RFQ3AA8.aXYSYCVY(getContext(), uvR31Td, i11);
            }
            int i12 = g13xi.VVpVRy.TextInputLayout_endIconTintMode;
            if (uvR31Td.rtsRj(i12)) {
                this.ca3iT = com.google.android.material.internal.ZKBAd.mTWLV(uvR31Td.qLLw0g(i12, -1), null);
            }
        }
        int i13 = g13xi.VVpVRy.TextInputLayout_endIconMode;
        if (uvR31Td.rtsRj(i13)) {
            yiLiUsMh(uvR31Td.qLLw0g(i13, 0));
            int i14 = g13xi.VVpVRy.TextInputLayout_endIconContentDescription;
            if (uvR31Td.rtsRj(i14)) {
                sVizei(uvR31Td.mTWLV(i14));
            }
            aNB31q(uvR31Td.eszJ2B0a(g13xi.VVpVRy.TextInputLayout_endIconCheckable, true));
        } else if (uvR31Td.rtsRj(i10)) {
            int i15 = g13xi.VVpVRy.TextInputLayout_passwordToggleTint;
            if (uvR31Td.rtsRj(i15)) {
                this.zigsCJW = qphrm.RFQ3AA8.aXYSYCVY(getContext(), uvR31Td, i15);
            }
            int i16 = g13xi.VVpVRy.TextInputLayout_passwordToggleTintMode;
            if (uvR31Td.rtsRj(i16)) {
                this.ca3iT = com.google.android.material.internal.ZKBAd.mTWLV(uvR31Td.qLLw0g(i16, -1), null);
            }
            yiLiUsMh(uvR31Td.eszJ2B0a(i10, false) ? 1 : 0);
            sVizei(uvR31Td.mTWLV(g13xi.VVpVRy.TextInputLayout_passwordToggleContentDescription));
        }
        hOK23P5(uvR31Td.osx7Pl0E(g13xi.VVpVRy.TextInputLayout_endIconMinSize, getResources().getDimensionPixelSize(g13xi.N1vNRFSd.mtrl_min_touch_target_size)));
        int i17 = g13xi.VVpVRy.TextInputLayout_endIconScaleType;
        if (uvR31Td.rtsRj(i17)) {
            jNLC3lHE(AXWzg4r.aXYSYCVY(uvR31Td.qLLw0g(i17, -1)));
        }
    }

    public final void oFBLnx7(O5Z56VT6 o5z56vt6) {
        if (this.qLTwSRg == null) {
            return;
        }
        if (o5z56vt6.ivfTYNl() != null) {
            this.qLTwSRg.setOnFocusChangeListener(o5z56vt6.ivfTYNl());
        }
        if (o5z56vt6.dUI84() != null) {
            this.vskcqLTQ.setOnFocusChangeListener(o5z56vt6.dUI84());
        }
    }

    public void oZ7qYn() {
        this.vskcqLTQ.performClick();
        this.vskcqLTQ.jumpDrawablesToCurrentState();
    }

    public void oqgjooY(int i10) {
        htsFy(i10 != 0 ? epklhjf.MY3jR.aXYSYCVY(getContext(), i10) : null);
        f4bPf();
    }

    public final int oyaOvpOs(O5Z56VT6 o5z56vt6) {
        int i10 = this.pz7TsV.eLbhX59K;
        return i10 == 0 ? o5z56vt6.zDWsfFRp() : i10;
    }

    public void pGHyP(ColorStateList colorStateList) {
        this.ytgMq.setTextColor(colorStateList);
    }

    public final void pIeOLUO0() {
        this.gmzPK.setVisibility(rtsRj() != null && this.njNibPNp.ydGaB1bU() && this.njNibPNp.pXVfQS() ? 0 : 8);
        k1RnCK1W();
        cNOKsX();
        if (eTQUrp()) {
            return;
        }
        this.njNibPNp.iQPti();
    }

    public void pXVfQS(View.OnLongClickListener onLongClickListener) {
        this.fdmP9GD = onLongClickListener;
        AXWzg4r.rjljd6i(this.gmzPK, onLongClickListener);
    }

    public CharSequence q1ORKN() {
        return this.vskcqLTQ.getContentDescription();
    }

    public void qCP0O(Drawable drawable) {
        this.vskcqLTQ.setImageDrawable(drawable);
    }

    public CheckableImageButton qLLw0g() {
        if (z3luKc()) {
            return this.gmzPK;
        }
        if (eTQUrp() && fk0tr()) {
            return this.vskcqLTQ;
        }
        return null;
    }

    public void rCZ0V(int i10) {
        androidx.core.widget.Lx1jI.mTWLV(this.ytgMq, i10);
    }

    public ImageView.ScaleType rJCQt16() {
        return this.xnFvJEz;
    }

    public final CheckableImageButton rjljd6i(ViewGroup viewGroup, LayoutInflater layoutInflater, int i10) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(g13xi.HicDZW.design_text_input_end_icon, viewGroup, false);
        checkableImageButton.setId(i10);
        AXWzg4r.ivfTYNl(checkableImageButton);
        if (qphrm.RFQ3AA8.zPJpxWz(getContext())) {
            androidx.core.view.XR9Xco.zDWsfFRp((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams(), 0);
        }
        return checkableImageButton;
    }

    public void rrOpSI(Drawable drawable) {
        this.vskcqLTQ.setImageDrawable(drawable);
        if (drawable != null) {
            AXWzg4r.eszJ2B0a(this.njNibPNp, this.vskcqLTQ, this.zigsCJW, this.ca3iT);
            d3penA();
        }
    }

    public Drawable rtsRj() {
        return this.gmzPK.getDrawable();
    }

    public CharSequence sMxPLer() {
        return this.sRtu3PUY;
    }

    public void sVizei(CharSequence charSequence) {
        if (q1ORKN() != charSequence) {
            this.vskcqLTQ.setContentDescription(charSequence);
        }
    }

    public final void sgXstV() {
        AccessibilityManager accessibilityManager;
        n61oxo9k.RFQ3AA8.MY3jR mY3jR = this.nhkrxQ;
        if (mY3jR == null || (accessibilityManager = this.kEFka3) == null) {
            return;
        }
        n61oxo9k.RFQ3AA8.aXYSYCVY(accessibilityManager, mY3jR);
    }

    public void supclA(CharSequence charSequence) {
        this.vskcqLTQ.setContentDescription(charSequence);
    }

    public final void u4hrVG5i() {
        int visibility = this.ytgMq.getVisibility();
        int i10 = (this.sRtu3PUY == null || this.lw3QOa) ? 8 : 0;
        if (visibility != i10) {
            uTIfLNK0().rJCQt16(i10 == 0);
        }
        k1RnCK1W();
        this.ytgMq.setVisibility(i10);
        this.njNibPNp.iQPti();
    }

    public O5Z56VT6 uTIfLNK0() {
        return this.pz7TsV.eLbhX59K(this.dNE3s);
    }

    public Drawable uYRSwDm() {
        return this.vskcqLTQ.getDrawable();
    }

    public void wZvYQ(PorterDuff.Mode mode) {
        if (this.ca3iT != mode) {
            this.ca3iT = mode;
            AXWzg4r.eszJ2B0a(this.njNibPNp, this.vskcqLTQ, this.zigsCJW, mode);
        }
    }

    public final void wtGiK9b(UvR31Td uvR31Td) {
        int i10 = g13xi.VVpVRy.TextInputLayout_errorIconTint;
        if (uvR31Td.rtsRj(i10)) {
            this.zYD7SXW6 = qphrm.RFQ3AA8.aXYSYCVY(getContext(), uvR31Td, i10);
        }
        int i11 = g13xi.VVpVRy.TextInputLayout_errorIconTintMode;
        if (uvR31Td.rtsRj(i11)) {
            this.xINpNt2d = com.google.android.material.internal.ZKBAd.mTWLV(uvR31Td.qLLw0g(i11, -1), null);
        }
        int i12 = g13xi.VVpVRy.TextInputLayout_errorIconDrawable;
        if (uvR31Td.rtsRj(i12)) {
            htsFy(uvR31Td.dUI84(i12));
        }
        this.gmzPK.setContentDescription(getResources().getText(g13xi.Lx1jI.error_icon_content_description));
        B7egvu.aB0u11(this.gmzPK, 2);
        this.gmzPK.setClickable(false);
        this.gmzPK.setPressable(false);
        this.gmzPK.setFocusable(false);
    }

    public void yRhi0ouT(PorterDuff.Mode mode) {
        this.ca3iT = mode;
        AXWzg4r.eszJ2B0a(this.njNibPNp, this.vskcqLTQ, this.zigsCJW, mode);
    }

    public void ydGaB1bU(boolean z10) {
        this.vskcqLTQ.setActivated(z10);
    }

    public void yiLiUsMh(int i10) {
        if (this.dNE3s == i10) {
            return;
        }
        ax4dV(uTIfLNK0());
        int i11 = this.dNE3s;
        this.dNE3s = i10;
        zPJpxWz(i11);
        akPTh9t(i10 != 0);
        O5Z56VT6 o5z56vt6UTIfLNK0 = uTIfLNK0();
        m7KrVcu(oyaOvpOs(o5z56vt6UTIfLNK0));
        fIz14cTt(o5z56vt6UTIfLNK0.eLbhX59K());
        aNB31q(o5z56vt6UTIfLNK0.q1ORKN());
        if (!o5z56vt6UTIfLNK0.rjljd6i(this.njNibPNp.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + this.njNibPNp.getBoxBackgroundMode() + " is not supported by the end icon mode " + i10);
        }
        zgyCN88q(o5z56vt6UTIfLNK0);
        gOqrBax(o5z56vt6UTIfLNK0.osx7Pl0E());
        EditText editText = this.qLTwSRg;
        if (editText != null) {
            o5z56vt6UTIfLNK0.uYRSwDm(editText);
            oFBLnx7(o5z56vt6UTIfLNK0);
        }
        AXWzg4r.eszJ2B0a(this.njNibPNp, this.vskcqLTQ, this.zigsCJW, this.ca3iT);
        myMyVU(true);
    }

    public int yxejkub() {
        return this.bBHqyf;
    }

    public boolean z3luKc() {
        return this.gmzPK.getVisibility() == 0;
    }

    public final void zPJpxWz(int i10) {
        Iterator it2 = this.i2VlO.iterator();
        if (it2.hasNext()) {
            android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
            throw null;
        }
    }

    public final void zgyCN88q(O5Z56VT6 o5z56vt6) {
        o5z56vt6.rtsRj();
        this.nhkrxQ = o5z56vt6.oZ7qYn();
        dUI84();
    }

    public void zlPyDfl(PorterDuff.Mode mode) {
        if (this.xINpNt2d != mode) {
            this.xINpNt2d = mode;
            AXWzg4r.eszJ2B0a(this.njNibPNp, this.gmzPK, this.zYD7SXW6, mode);
        }
    }
}
