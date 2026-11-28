package Fh;

import Jg.UthFilterValue;
import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.passbook.beans.searchFilterV2.FilterValidation;
import net.one97.paytm.passbook.beans.searchFilterV2.UthFilter;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class Jg4Z0Io9 extends RecyclerView.GMtmhHQ {
    public boolean gmzPK;
    public final p324kh.W7Cnq5 njNibPNp;
    public final H8UuVVi vo5p9AUA;
    public Double xINpNt2d;
    public Double zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR implements InputFilter {
        public final Pattern eszJ2B0a;

        public MY3jR(int i10, int i11) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("[0-9]{0,");
            sb2.append(i10 - 1);
            sb2.append("}+((\\.[0-9]{0,");
            sb2.append(i11 - 1);
            sb2.append("})?)||(\\.)?");
            this.eszJ2B0a = Pattern.compile(sb2.toString());
        }

        @Override // android.text.InputFilter
        public CharSequence filter(CharSequence source, int i10, int i11, Spanned dest, int i12, int i13) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(dest, "dest");
            Matcher matcher = this.eszJ2B0a.matcher(dest);
            Intrinsics.checkNotNullExpressionValue(matcher, "matcher(...)");
            if (matcher.matches()) {
                return null;
            }
            return "";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Jg4Z0Io9(p324kh.W7Cnq5 binding, H8UuVVi listener) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.njNibPNp = binding;
        this.vo5p9AUA = listener;
    }

    public static final void d3penA(Jg4Z0Io9 jg4Z0Io9, UthFilter uthFilter, View view) {
        p324kh.HicDZW etMaxAmount = jg4Z0Io9.njNibPNp.vo5p9AUA;
        Intrinsics.checkNotNullExpressionValue(etMaxAmount, "etMaxAmount");
        jg4Z0Io9.jNLC3lHE(etMaxAmount);
        p324kh.HicDZW etMinAmount = jg4Z0Io9.njNibPNp.gmzPK;
        Intrinsics.checkNotNullExpressionValue(etMinAmount, "etMinAmount");
        jg4Z0Io9.jNLC3lHE(etMinAmount);
        View viewGlobalError = jg4Z0Io9.njNibPNp.zYD7SXW6;
        Intrinsics.checkNotNullExpressionValue(viewGlobalError, "viewGlobalError");
        net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(viewGlobalError);
        jg4Z0Io9.gmzPK = false;
        FilterValidation validation = uthFilter.getValidation();
        if (validation != null) {
            validation.setShowError(false);
        }
    }

    public static final boolean fIz14cTt(Jg4Z0Io9 jg4Z0Io9, TextView textView, int i10, KeyEvent keyEvent) {
        if (i10 != 6) {
            return false;
        }
        jg4Z0Io9.njNibPNp.vo5p9AUA.zYD7SXW6.clearFocus();
        return false;
    }

    public static final Unit hOK23P5(UthFilter uthFilter, Jg4Z0Io9 jg4Z0Io9, Double d10) {
        UthFilterValue uthFilterValue;
        List<UthFilterValue> values = uthFilter.getValues();
        if (values == null || (uthFilterValue = (UthFilterValue) CollectionsKt.getOrNull(values, 0)) == null) {
            return null;
        }
        Integer displayOrder = uthFilterValue.getDisplayOrder();
        if (displayOrder != null && displayOrder.intValue() == 1) {
            uthFilterValue.setAmountValue(d10);
            if ((d10 == null && jg4Z0Io9.xINpNt2d == null && jg4Z0Io9.zYD7SXW6 != null) || (d10 != null && jg4Z0Io9.xINpNt2d == null && jg4Z0Io9.zYD7SXW6 == null)) {
                jg4Z0Io9.vo5p9AUA.bHQIPFRl(uthFilterValue);
            }
            jg4Z0Io9.zYD7SXW6 = d10;
        }
        return Unit.INSTANCE;
    }

    public static final Unit m7KrVcu(UthFilter uthFilter, Jg4Z0Io9 jg4Z0Io9, Double d10) {
        UthFilterValue uthFilterValue;
        List<UthFilterValue> values = uthFilter.getValues();
        if (values == null || (uthFilterValue = (UthFilterValue) CollectionsKt.getOrNull(values, 1)) == null) {
            return null;
        }
        Integer displayOrder = uthFilterValue.getDisplayOrder();
        if (displayOrder != null && displayOrder.intValue() == 2) {
            uthFilterValue.setAmountValue(d10);
            if ((d10 == null && jg4Z0Io9.xINpNt2d != null && jg4Z0Io9.zYD7SXW6 == null) || (d10 != null && jg4Z0Io9.xINpNt2d == null && jg4Z0Io9.zYD7SXW6 == null)) {
                jg4Z0Io9.vo5p9AUA.bHQIPFRl(uthFilterValue);
            }
            jg4Z0Io9.xINpNt2d = d10;
        }
        return Unit.INSTANCE;
    }

    public static final Unit sVizei(UthFilter uthFilter, boolean z10) {
        UthFilterValue uthFilterValue;
        FilterValidation validation;
        List<UthFilterValue> values = uthFilter.getValues();
        if (values == null || (uthFilterValue = (UthFilterValue) CollectionsKt.getOrNull(values, 1)) == null) {
            return null;
        }
        Integer displayOrder = uthFilterValue.getDisplayOrder();
        if (displayOrder != null && displayOrder.intValue() == 2 && (validation = uthFilterValue.getValidation()) != null) {
            validation.setShowError(z10);
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void sgXstV(Jg4Z0Io9 jg4Z0Io9, p324kh.HicDZW hicDZW, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        jg4Z0Io9.myMyVU(hicDZW, str);
    }

    public static final Unit yiLiUsMh(UthFilter uthFilter, boolean z10) {
        UthFilterValue uthFilterValue;
        FilterValidation validation;
        List<UthFilterValue> values = uthFilter.getValues();
        if (values == null || (uthFilterValue = (UthFilterValue) CollectionsKt.getOrNull(values, 0)) == null) {
            return null;
        }
        Integer displayOrder = uthFilterValue.getDisplayOrder();
        if (displayOrder != null && displayOrder.intValue() == 1 && (validation = uthFilterValue.getValidation()) != null) {
            validation.setShowError(z10);
        }
        return Unit.INSTANCE;
    }

    public final void aNB31q(UthFilterValue uthFilterValue, final UthFilter uthFilter) {
        this.njNibPNp.vo5p9AUA.zYD7SXW6.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: Fh.VI3TfJlk
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
                return Jg4Z0Io9.fIz14cTt(this.eszJ2B0a, textView, i10, keyEvent);
            }
        });
        this.xINpNt2d = uthFilterValue != null ? uthFilterValue.getAmountValue() : null;
        p324kh.HicDZW etMaxAmount = this.njNibPNp.vo5p9AUA;
        Intrinsics.checkNotNullExpressionValue(etMaxAmount, "etMaxAmount");
        ydGaB1bU(uthFilterValue, etMaxAmount, new Function1() { // from class: Fh.Gyx10a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Jg4Z0Io9.sVizei(uthFilter, ((Boolean) obj).booleanValue());
            }
        }, new Function1() { // from class: Fh.NUIvmoc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Jg4Z0Io9.m7KrVcu(uthFilter, this, (Double) obj);
            }
        });
    }

    public final void akPTh9t(p324kh.HicDZW hicDZW, CharSequence charSequence, UthFilterValue uthFilterValue) {
        String string;
        Integer displayOrder;
        if (uthFilterValue == null || (string = uthFilterValue.getDisplayName()) == null) {
            string = (uthFilterValue == null || (displayOrder = uthFilterValue.getDisplayOrder()) == null || displayOrder.intValue() != 1) ? hicDZW.xINpNt2d.getContext().getString(net.one97.paytm.passbook.Gyx10a.passbook_max_amount) : hicDZW.xINpNt2d.getContext().getString(net.one97.paytm.passbook.Gyx10a.passbook_min_amount);
            Intrinsics.checkNotNull(string);
        }
        if (charSequence == null || charSequence.length() != 0) {
            AppCompatTextView appCompatTextView = hicDZW.xINpNt2d;
            appCompatTextView.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(appCompatTextView.getContext(), net.one97.paytm.passbook.SFMiYa.pass_bg_blue_border));
            AppCompatTextView floatingHintTV = hicDZW.vo5p9AUA;
            Intrinsics.checkNotNullExpressionValue(floatingHintTV, "floatingHintTV");
            net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(floatingHintTV, false, 1, null);
            hicDZW.xINpNt2d.setText("");
            hicDZW.vo5p9AUA.setText(string);
        } else {
            AppCompatTextView appCompatTextView2 = hicDZW.xINpNt2d;
            appCompatTextView2.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(appCompatTextView2.getContext(), net.one97.paytm.passbook.SFMiYa.gray_rounded_border_date));
            hicDZW.xINpNt2d.setText(string);
            AppCompatTextView floatingHintTV2 = hicDZW.vo5p9AUA;
            Intrinsics.checkNotNullExpressionValue(floatingHintTV2, "floatingHintTV");
            net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(floatingHintTV2);
        }
        net.one97.paytm.passbook.utility.O5Z56VT6.aXYSYCVY(hicDZW, string);
    }

    public final void ceTXybVl(final UthFilter uthFilter) {
        FilterValidation validation = uthFilter.getValidation();
        if (validation == null || !validation.isShowError()) {
            return;
        }
        this.gmzPK = true;
        p324kh.HicDZW etMinAmount = this.njNibPNp.gmzPK;
        Intrinsics.checkNotNullExpressionValue(etMinAmount, "etMinAmount");
        FilterValidation validation2 = uthFilter.getValidation();
        myMyVU(etMinAmount, validation2 != null ? validation2.getMessage() : null);
        p324kh.HicDZW etMaxAmount = this.njNibPNp.vo5p9AUA;
        Intrinsics.checkNotNullExpressionValue(etMaxAmount, "etMaxAmount");
        sgXstV(this, etMaxAmount, null, 2, null);
        Object systemService = this.njNibPNp.vo5p9AUA.zYD7SXW6.getContext().getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(this.njNibPNp.getRoot().getWindowToken(), 0);
        }
        this.njNibPNp.vo5p9AUA.zYD7SXW6.clearFocus();
        this.njNibPNp.gmzPK.zYD7SXW6.clearFocus();
        View viewGlobalError = this.njNibPNp.zYD7SXW6;
        Intrinsics.checkNotNullExpressionValue(viewGlobalError, "viewGlobalError");
        net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(viewGlobalError, false, 1, null);
        this.njNibPNp.zYD7SXW6.setOnClickListener(new View.OnClickListener() { // from class: Fh.O5Z56VT6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Jg4Z0Io9.d3penA(this.njNibPNp, uthFilter, view);
            }
        });
    }

    public final p324kh.W7Cnq5 egsKh() {
        return this.njNibPNp;
    }

    public final void f4bPf(p324kh.HicDZW hicDZW) {
        hicDZW.fdmP9GD.setVisibility(4);
    }

    public final void fk0tr(UthFilter uthFilter) {
        UthFilterValue uthFilterValue;
        Intrinsics.checkNotNullParameter(uthFilter, "uthFilter");
        List<UthFilterValue> values = uthFilter.getValues();
        UthFilterValue uthFilterValue2 = null;
        if (values != null) {
            uthFilterValue = null;
            for (UthFilterValue uthFilterValue3 : values) {
                Integer displayOrder = uthFilterValue3.getDisplayOrder();
                if (displayOrder != null && displayOrder.intValue() == 1) {
                    uthFilterValue2 = uthFilterValue3;
                } else {
                    Integer displayOrder2 = uthFilterValue3.getDisplayOrder();
                    if (displayOrder2 != null && displayOrder2.intValue() == 2) {
                        uthFilterValue = uthFilterValue3;
                    }
                }
            }
        } else {
            uthFilterValue = null;
        }
        rrOpSI(uthFilterValue2, uthFilter);
        aNB31q(uthFilterValue, uthFilter);
        ceTXybVl(uthFilter);
    }

    public final void gOqrBax(p324kh.HicDZW hicDZW, String str) {
        if (str == null) {
            hicDZW.fdmP9GD.setVisibility(8);
            return;
        }
        hicDZW.fdmP9GD.setVisibility(0);
        hicDZW.fdmP9GD.setText(str);
        net.one97.paytm.passbook.utility.O5Z56VT6.eszJ2B0a(hicDZW, str);
    }

    public final void jNLC3lHE(p324kh.HicDZW hicDZW) {
        f4bPf(hicDZW);
        AppCompatTextView appCompatTextView = hicDZW.xINpNt2d;
        appCompatTextView.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(appCompatTextView.getContext(), net.one97.paytm.passbook.SFMiYa.gray_rounded_border_date));
        AppCompatTextView appCompatTextView2 = hicDZW.vo5p9AUA;
        Context context = hicDZW.xINpNt2d.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        appCompatTextView2.setTextColor(net.one97.paytm.passbook.utility.UvR31Td.dUI84(context, net.one97.paytm.passbook.Bv3FS.textNeutralMedium));
    }

    public final boolean kOOHmYh() {
        return this.gmzPK;
    }

    public final void myMyVU(p324kh.HicDZW hicDZW, String str) {
        gOqrBax(hicDZW, str);
        AppCompatTextView appCompatTextView = hicDZW.xINpNt2d;
        appCompatTextView.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(appCompatTextView.getContext(), net.one97.paytm.passbook.SFMiYa.pb_red_rounded_border_date));
        AppCompatTextView appCompatTextView2 = hicDZW.vo5p9AUA;
        Context context = hicDZW.xINpNt2d.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        appCompatTextView2.setTextColor(net.one97.paytm.passbook.utility.UvR31Td.dUI84(context, net.one97.paytm.passbook.Bv3FS.textNegativeStrong));
    }

    public final void rrOpSI(UthFilterValue uthFilterValue, final UthFilter uthFilter) {
        FilterValidation validation = uthFilter.getValidation();
        if (validation != null && !validation.isShowError()) {
            this.njNibPNp.gmzPK.zYD7SXW6.requestFocus();
        }
        this.njNibPNp.gmzPK.zYD7SXW6.setImeOptions(5);
        this.zYD7SXW6 = uthFilterValue != null ? uthFilterValue.getAmountValue() : null;
        p324kh.HicDZW etMinAmount = this.njNibPNp.gmzPK;
        Intrinsics.checkNotNullExpressionValue(etMinAmount, "etMinAmount");
        ydGaB1bU(uthFilterValue, etMinAmount, new Function1() { // from class: Fh.AXWzg4r
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Jg4Z0Io9.yiLiUsMh(uthFilter, ((Boolean) obj).booleanValue());
            }
        }, new Function1() { // from class: Fh.JmXmcSi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Jg4Z0Io9.hOK23P5(uthFilter, this, (Double) obj);
            }
        });
    }

    public final AAnYcst wZvYQ(p324kh.HicDZW hicDZW, p324kh.HicDZW hicDZW2, UthFilterValue uthFilterValue, Function1 function1, Function1 function2) {
        return new AAnYcst(hicDZW2, hicDZW, this, uthFilterValue, function1, function2);
    }

    public final void ydGaB1bU(UthFilterValue uthFilterValue, p324kh.HicDZW hicDZW, Function1 function1, Function1 function2) {
        Double amountValue;
        FilterValidation validation;
        AppCompatImageView ivCalendar = hicDZW.gmzPK;
        Intrinsics.checkNotNullExpressionValue(ivCalendar, "ivCalendar");
        net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(ivCalendar);
        hicDZW.zYD7SXW6.setInputType(8194);
        hicDZW.zYD7SXW6.setFilters(new InputFilter[]{new MY3jR(7, 2)});
        hicDZW.zYD7SXW6.addTextChangedListener(wZvYQ(hicDZW, hicDZW, uthFilterValue, function2, function1));
        if (uthFilterValue != null && (validation = uthFilterValue.getValidation()) != null && validation.isShowError()) {
            if (uthFilterValue.getAmountValue() == null) {
                hicDZW.zYD7SXW6.setText("");
            }
            FilterValidation validation2 = uthFilterValue.getValidation();
            myMyVU(hicDZW, validation2 != null ? validation2.getErrorMessage() : null);
            hicDZW.zYD7SXW6.requestFocus();
        }
        if (uthFilterValue != null && (amountValue = uthFilterValue.getAmountValue()) != null) {
            hicDZW.zYD7SXW6.setText(net.one97.paytm.passbook.utility.NUIvmoc.d3penA(amountValue.doubleValue()));
        }
        AppCompatEditText appCompatEditText = hicDZW.zYD7SXW6;
        Editable text = appCompatEditText.getText();
        appCompatEditText.setSelection(text != null ? text.length() : 0);
        akPTh9t(hicDZW, hicDZW.zYD7SXW6.getText(), uthFilterValue);
    }

    public final void z3luKc(p324kh.HicDZW hicDZW) {
        Editable text = hicDZW.zYD7SXW6.getText();
        if (text == null || text.length() <= 0) {
            AppCompatTextView tvPrefix = hicDZW.vskcqLTQ;
            Intrinsics.checkNotNullExpressionValue(tvPrefix, "tvPrefix");
            net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(tvPrefix);
        } else {
            AppCompatTextView tvPrefix2 = hicDZW.vskcqLTQ;
            Intrinsics.checkNotNullExpressionValue(tvPrefix2, "tvPrefix");
            net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(tvPrefix2, false, 1, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements TextWatcher {
        public final /* synthetic */ Function1 fdmP9GD;
        public final /* synthetic */ Jg4Z0Io9 gmzPK;
        public final /* synthetic */ p324kh.HicDZW njNibPNp;
        public final /* synthetic */ p324kh.HicDZW vo5p9AUA;
        public final /* synthetic */ Function1 xINpNt2d;
        public final /* synthetic */ UthFilterValue zYD7SXW6;

        public AAnYcst(p324kh.HicDZW hicDZW, p324kh.HicDZW hicDZW2, Jg4Z0Io9 jg4Z0Io9, UthFilterValue uthFilterValue, Function1 function1, Function1 function2) {
            this.njNibPNp = hicDZW;
            this.vo5p9AUA = hicDZW2;
            this.gmzPK = jg4Z0Io9;
            this.zYD7SXW6 = uthFilterValue;
            this.xINpNt2d = function1;
            this.fdmP9GD = function2;
        }

        /* JADX WARN: Code duplicated, block: B:25:0x0077  */
        /* JADX WARN: Code duplicated, block: B:50:0x00d5  */
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String value;
            Double doubleOrNull;
            FilterValidation validation;
            String value2;
            Double doubleOrNull2;
            if (this.gmzPK.kOOHmYh()) {
                Jg4Z0Io9 jg4Z0Io9 = this.gmzPK;
                p324kh.HicDZW etMaxAmount = jg4Z0Io9.egsKh().vo5p9AUA;
                Intrinsics.checkNotNullExpressionValue(etMaxAmount, "etMaxAmount");
                jg4Z0Io9.jNLC3lHE(etMaxAmount);
                Jg4Z0Io9 jg4Z0Io10 = this.gmzPK;
                p324kh.HicDZW etMinAmount = jg4Z0Io10.egsKh().gmzPK;
                Intrinsics.checkNotNullExpressionValue(etMinAmount, "etMinAmount");
                jg4Z0Io10.jNLC3lHE(etMinAmount);
            }
            this.gmzPK.z3luKc(this.njNibPNp);
            Double doubleOrNull3 = StringsKt.toDoubleOrNull(String.valueOf(editable));
            if (doubleOrNull3 != null) {
                UthFilterValue uthFilterValue = this.zYD7SXW6;
                Jg4Z0Io9 jg4Z0Io11 = this.gmzPK;
                p324kh.HicDZW hicDZW = this.njNibPNp;
                Function1 function1 = this.xINpNt2d;
                Function1 function2 = this.fdmP9GD;
                double dDoubleValue = doubleOrNull3.doubleValue();
                Integer displayOrder = uthFilterValue != null ? uthFilterValue.getDisplayOrder() : null;
                boolean z10 = false;
                double dDoubleValue2 = 0.0d;
                if (displayOrder != null && displayOrder.intValue() == 1) {
                    FilterValidation validation2 = uthFilterValue.getValidation();
                    if (validation2 != null && (value2 = validation2.getValue()) != null && (doubleOrNull2 = StringsKt.toDoubleOrNull(value2)) != null) {
                        dDoubleValue2 = doubleOrNull2.doubleValue();
                    }
                    if (dDoubleValue2 > dDoubleValue) {
                        z10 = true;
                    }
                } else if (displayOrder != null && displayOrder.intValue() == 2) {
                    FilterValidation validation3 = uthFilterValue.getValidation();
                    if (validation3 != null && (value = validation3.getValue()) != null && (doubleOrNull = StringsKt.toDoubleOrNull(value)) != null) {
                        dDoubleValue2 = doubleOrNull.doubleValue();
                    }
                    if (dDoubleValue2 < dDoubleValue) {
                        z10 = true;
                    }
                } else {
                    z10 = true;
                }
                if (z10) {
                    jg4Z0Io11.myMyVU(hicDZW, (uthFilterValue == null || (validation = uthFilterValue.getValidation()) == null) ? null : validation.getMessage());
                } else {
                    jg4Z0Io11.jNLC3lHE(hicDZW);
                }
                if (((Unit) function2.invoke(Boolean.valueOf(z10))) == null) {
                    Function1 function3 = this.xINpNt2d;
                    Function1 function4 = this.fdmP9GD;
                    Jg4Z0Io9 jg4Z0Io12 = this.gmzPK;
                    p324kh.HicDZW hicDZW2 = this.njNibPNp;
                    function3.invoke(null);
                    function4.invoke(Boolean.FALSE);
                    jg4Z0Io12.jNLC3lHE(hicDZW2);
                }
            } else {
                Function1 function5 = this.xINpNt2d;
                Function1 function6 = this.fdmP9GD;
                Jg4Z0Io9 jg4Z0Io13 = this.gmzPK;
                p324kh.HicDZW hicDZW3 = this.njNibPNp;
                function5.invoke(null);
                function6.invoke(Boolean.FALSE);
                jg4Z0Io13.jNLC3lHE(hicDZW3);
            }
            this.gmzPK.akPTh9t(this.vo5p9AUA, editable, this.zYD7SXW6);
        }

        /* JADX WARN: Code duplicated, block: B:31:0x008e  */
        /* JADX WARN: Code duplicated, block: B:33:0x0098  */
        /* JADX WARN: Code duplicated, block: B:34:0x009d  */
        /* JADX WARN: Code duplicated, block: B:36:0x00a0 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:37:0x00a2  */
        /* JADX WARN: Code duplicated, block: B:38:0x00ab  */
        /* JADX WARN: Code duplicated, block: B:41:0x00b6 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:42:0x00b8  */
        /* JADX WARN: Code duplicated, block: B:43:0x00c1  */
        /* JADX WARN: Code duplicated, block: B:46:0x00cc A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:47:0x00ce  */
        /* JADX WARN: Code duplicated, block: B:48:0x00d9  */
        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            Editable text;
            int length;
            Character chValueOf;
            Character chValueOf2;
            if (i10 > 0) {
                if ((charSequence != null ? charSequence.length() : 0) > 1) {
                    if (Intrinsics.areEqual(String.valueOf(charSequence != null ? Character.valueOf(charSequence.charAt(0)) : null), "0")) {
                        if (Intrinsics.areEqual(String.valueOf(charSequence != null ? Character.valueOf(charSequence.charAt(1)) : null), "0")) {
                            this.njNibPNp.zYD7SXW6.removeTextChangedListener(this);
                            this.njNibPNp.zYD7SXW6.setText("0");
                            this.njNibPNp.zYD7SXW6.addTextChangedListener(this);
                        }
                    }
                }
            }
            if (i10 != 0) {
                text = this.njNibPNp.zYD7SXW6.getText();
                if (text != null) {
                    length = text.length();
                } else {
                    length = 0;
                }
                if (length > 1) {
                    if (charSequence != null) {
                        chValueOf = Character.valueOf(charSequence.charAt(0));
                    } else {
                        chValueOf = null;
                    }
                    if (Intrinsics.areEqual(String.valueOf(chValueOf), "0")) {
                        if (charSequence != null) {
                            chValueOf2 = Character.valueOf(charSequence.charAt(1));
                        } else {
                            chValueOf2 = null;
                        }
                        if (!Intrinsics.areEqual(String.valueOf(chValueOf2), ".")) {
                            if (charSequence != null) {
                                charSequence = StringsKt.trimStart(charSequence, '0');
                            } else {
                                charSequence = null;
                            }
                        }
                    }
                    this.njNibPNp.zYD7SXW6.removeTextChangedListener(this);
                    this.njNibPNp.zYD7SXW6.setText(charSequence);
                    this.njNibPNp.zYD7SXW6.addTextChangedListener(this);
                }
            } else {
                if ((charSequence != null ? charSequence.length() : 0) != 1) {
                    text = this.njNibPNp.zYD7SXW6.getText();
                    if (text != null) {
                        length = text.length();
                    } else {
                        length = 0;
                    }
                    if (length > 1) {
                        if (charSequence != null) {
                            chValueOf = Character.valueOf(charSequence.charAt(0));
                        } else {
                            chValueOf = null;
                        }
                        if (Intrinsics.areEqual(String.valueOf(chValueOf), "0")) {
                            if (charSequence != null) {
                                chValueOf2 = Character.valueOf(charSequence.charAt(1));
                            } else {
                                chValueOf2 = null;
                            }
                            if (!Intrinsics.areEqual(String.valueOf(chValueOf2), ".")) {
                                if (charSequence != null) {
                                    charSequence = StringsKt.trimStart(charSequence, '0');
                                } else {
                                    charSequence = null;
                                }
                            }
                        }
                        this.njNibPNp.zYD7SXW6.removeTextChangedListener(this);
                        this.njNibPNp.zYD7SXW6.setText(charSequence);
                        this.njNibPNp.zYD7SXW6.addTextChangedListener(this);
                    }
                } else {
                    if (Intrinsics.areEqual(String.valueOf(charSequence != null ? Character.valueOf(charSequence.charAt(0)) : null), ".")) {
                        this.njNibPNp.zYD7SXW6.removeTextChangedListener(this);
                        this.njNibPNp.zYD7SXW6.setText("0.");
                        this.njNibPNp.zYD7SXW6.addTextChangedListener(this);
                    } else {
                        text = this.njNibPNp.zYD7SXW6.getText();
                        if (text != null) {
                            length = text.length();
                        } else {
                            length = 0;
                        }
                        if (length > 1) {
                            if (charSequence != null) {
                                chValueOf = Character.valueOf(charSequence.charAt(0));
                            } else {
                                chValueOf = null;
                            }
                            if (Intrinsics.areEqual(String.valueOf(chValueOf), "0")) {
                                if (charSequence != null) {
                                    chValueOf2 = Character.valueOf(charSequence.charAt(1));
                                } else {
                                    chValueOf2 = null;
                                }
                                if (!Intrinsics.areEqual(String.valueOf(chValueOf2), ".")) {
                                    if (charSequence != null) {
                                        charSequence = StringsKt.trimStart(charSequence, '0');
                                    } else {
                                        charSequence = null;
                                    }
                                }
                            }
                            this.njNibPNp.zYD7SXW6.removeTextChangedListener(this);
                            this.njNibPNp.zYD7SXW6.setText(charSequence);
                            this.njNibPNp.zYD7SXW6.addTextChangedListener(this);
                        }
                    }
                }
            }
            AppCompatEditText appCompatEditText = this.njNibPNp.zYD7SXW6;
            Editable text2 = this.vo5p9AUA.zYD7SXW6.getText();
            appCompatEditText.setSelection(text2 != null ? text2.length() : 0);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
