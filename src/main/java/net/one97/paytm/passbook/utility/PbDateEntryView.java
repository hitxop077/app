package net.one97.paytm.passbook.utility;

import android.R;
import android.app.DatePickerDialog;
import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001:\u0001IB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0019\u001a\u00020\f*\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u001b\u0010\u0017J\r\u0010\u001c\u001a\u00020\f¢\u0006\u0004\b\u001c\u0010\u000eJ\r\u0010\u001d\u001a\u00020\f¢\u0006\u0004\b\u001d\u0010\u000eJ\r\u0010\u001e\u001a\u00020\f¢\u0006\u0004\b\u001e\u0010\u000eJ\r\u0010\u001f\u001a\u00020\f¢\u0006\u0004\b\u001f\u0010\u000eJ\u0017\u0010\"\u001a\u00020\f2\b\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b\"\u0010#R$\u0010+\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u00103\u001a\u00020,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u0016\u00107\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010:\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010=\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R$\u0010B\u001a\u00020\u00142\u0006\u0010>\u001a\u00020\u00148F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b?\u0010@\"\u0004\bA\u0010\u0017R$\u0010E\u001a\u00020\u00142\u0006\u0010>\u001a\u00020\u00148F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bC\u0010@\"\u0004\bD\u0010\u0017R$\u0010H\u001a\u00020\u00142\u0006\u0010>\u001a\u00020\u00148F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bF\u0010@\"\u0004\bG\u0010\u0017¨\u0006J"}, d2 = {"Lnet/one97/paytm/passbook/utility/PbDateEntryView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "bsO5Vo", "()V", "monthOfYear", "dayOfMonth", "year", "n84TFkA9", "(III)V", "", AddMoneyConstants.THIRD_PARTY_ERROR, "eTQUrp", "(Ljava/lang/String;)V", "Landroidx/appcompat/widget/AppCompatEditText;", "rJCQt16", "(Landroidx/appcompat/widget/AppCompatEditText;)V", "rtsRj", "jAM6dcNA", "oyaOvpOs", "nyeBEo", "eImdmIyv", "Lnet/one97/paytm/passbook/utility/PbDateEntryView$MY3jR;", "listener", "c1pvtY", "(Lnet/one97/paytm/passbook/utility/PbDateEntryView$MY3jR;)V", "", "njNibPNp", "Ljava/lang/Long;", "getMCalendarMinDate", "()Ljava/lang/Long;", "setMCalendarMinDate", "(Ljava/lang/Long;)V", "mCalendarMinDate", "Lkh/HicDZW;", "vo5p9AUA", "Lkh/HicDZW;", "getMBinding", "()Lkh/HicDZW;", "setMBinding", "(Lkh/HicDZW;)V", "mBinding", "", "gmzPK", "Z", "isTextChangedByUser", "zYD7SXW6", "Ljava/lang/String;", "mWorking", "xINpNt2d", "Lnet/one97/paytm/passbook/utility/PbDateEntryView$MY3jR;", "mListener", "value", "getMDateText", "()Ljava/lang/String;", "setMDateText", "mDateText", "getMDateFloatingText", "setMDateFloatingText", "mDateFloatingText", "getMDateHint", "setMDateHint", "mDateHint", "MY3jR", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PbDateEntryView extends ConstraintLayout {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public boolean isTextChangedByUser;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public Long mCalendarMinDate;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public p324kh.HicDZW mBinding;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public MY3jR mListener;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String mWorking;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends View.AccessibilityDelegate {
        public final /* synthetic */ AppCompatEditText eszJ2B0a;

        public AAnYcst(AppCompatEditText appCompatEditText) {
            this.eszJ2B0a = appCompatEditText;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEvent(View host, int i10) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(host, "host");
            super.sendAccessibilityEvent(host, i10);
            if (i10 == 8192) {
                Editable text = this.eszJ2B0a.getText();
                int length = text != null ? text.length() : 0;
                if (this.eszJ2B0a.getSelectionStart() < length) {
                    if (length <= 10) {
                        Editable text2 = this.eszJ2B0a.getText();
                        numValueOf = text2 != null ? Integer.valueOf(text2.length()) : null;
                    } else {
                        numValueOf = 0;
                    }
                    if (numValueOf != null) {
                        try {
                            this.eszJ2B0a.setSelection(numValueOf.intValue());
                        } catch (Exception e10) {
                            Ac.HicDZW.zDWsfFRp(e10);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void eszJ2B0a(String str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PbDateEntryView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        p324kh.HicDZW hicDZWELbhX59K = p324kh.HicDZW.eLbhX59K(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(hicDZWELbhX59K, "inflate(...)");
        this.mBinding = hicDZWELbhX59K;
        this.isTextChangedByUser = true;
        this.mWorking = "";
        bsO5Vo();
    }

    public static final void mK94T(PbDateEntryView pbDateEntryView, DatePicker datePicker, int i10, int i11, int i12) {
        pbDateEntryView.n84TFkA9(i11, i12, i10);
    }

    public static final void sMxPLer(PbDateEntryView pbDateEntryView, View view) {
        pbDateEntryView.eImdmIyv();
    }

    public final void bsO5Vo() {
        p324kh.HicDZW hicDZW = this.mBinding;
        hicDZW.zYD7SXW6.addTextChangedListener(new RFQ3AA8());
        AppCompatEditText textInputEt = hicDZW.zYD7SXW6;
        Intrinsics.checkNotNullExpressionValue(textInputEt, "textInputEt");
        rJCQt16(textInputEt);
        hicDZW.gmzPK.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.passbook.utility.ZTkvew3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PbDateEntryView.sMxPLer(this.njNibPNp, view);
            }
        });
    }

    public final void c1pvtY(MY3jR listener) {
        this.mListener = listener;
    }

    public final void eImdmIyv() {
        Calendar calendar = Calendar.getInstance();
        BgOcqi bgOcqi = BgOcqi.eszJ2B0a;
        calendar.setTimeInMillis(bgOcqi.eszJ2B0a());
        Editable text = this.mBinding.zYD7SXW6.getText();
        if (text != null && text.length() != 0) {
            RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
            if (rNKsLmd.mK94T(String.valueOf(this.mBinding.zYD7SXW6.getText()))) {
                calendar.setTimeInMillis(rNKsLmd.zlPyDfl(((Object) this.mBinding.zYD7SXW6.getText()) + " 23:59:59"));
            }
        }
        int i10 = calendar.get(1);
        int i11 = calendar.get(2);
        int i12 = calendar.get(5);
        long jEszJ2B0a = bgOcqi.eszJ2B0a();
        Long l10 = this.mCalendarMinDate;
        if (jEszJ2B0a <= (l10 != null ? l10.longValue() : jEszJ2B0a)) {
            this.mCalendarMinDate = null;
        }
        DatePickerDialog datePickerDialog = new DatePickerDialog(new ContextThemeWrapper(getContext(), R.style.Theme.Material.Dialog), new DatePickerDialog.OnDateSetListener() { // from class: net.one97.paytm.passbook.utility.ZQB7k
            @Override // android.app.DatePickerDialog.OnDateSetListener
            public final void onDateSet(DatePicker datePicker, int i13, int i14, int i15) {
                PbDateEntryView.mK94T(this.njNibPNp, datePicker, i13, i14, i15);
            }
        }, i10, i11, i12);
        Long l11 = this.mCalendarMinDate;
        if (l11 != null) {
            datePickerDialog.getDatePicker().setMinDate(l11.longValue());
        }
        datePickerDialog.getDatePicker().setMaxDate(jEszJ2B0a);
        datePickerDialog.show();
        Button button = datePickerDialog.getButton(-1);
        Context context = datePickerDialog.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int i13 = net.one97.paytm.passbook.Bv3FS.textUniversalStrong;
        button.setTextColor(UvR31Td.dUI84(context, i13));
        Button button2 = datePickerDialog.getButton(-2);
        Context context2 = datePickerDialog.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        button2.setTextColor(UvR31Td.dUI84(context2, i13));
    }

    public final void eTQUrp(String error) {
        this.mBinding.fdmP9GD.setVisibility(0);
        if (error != null) {
            this.mBinding.fdmP9GD.setText(error);
        } else {
            AppCompatTextView appCompatTextView = this.mBinding.fdmP9GD;
            appCompatTextView.setText(appCompatTextView.getContext().getString(net.one97.paytm.passbook.Gyx10a.passbook_error_date_filter));
        }
    }

    public final p324kh.HicDZW getMBinding() {
        return this.mBinding;
    }

    public final Long getMCalendarMinDate() {
        return this.mCalendarMinDate;
    }

    public final String getMDateFloatingText() {
        return this.mBinding.vo5p9AUA.getText().toString();
    }

    public final String getMDateHint() {
        return this.mBinding.xINpNt2d.getText().toString();
    }

    public final String getMDateText() {
        return String.valueOf(this.mBinding.zYD7SXW6.getText());
    }

    public final void jAM6dcNA() {
        this.mBinding.fdmP9GD.setVisibility(4);
    }

    public final void n84TFkA9(int monthOfYear, int dayOfMonth, int year) {
        int i10 = monthOfYear + 1;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i10);
        String string = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        sb3.append(dayOfMonth);
        String string2 = sb3.toString();
        if (i10 < 10) {
            string = "0" + i10;
        }
        if (dayOfMonth < 10) {
            string2 = "0" + dayOfMonth;
        }
        this.mBinding.zYD7SXW6.setText(string2 + "/" + string + "/" + year);
    }

    public final void nyeBEo() {
        jAM6dcNA();
        this.mBinding.xINpNt2d.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), net.one97.paytm.passbook.SFMiYa.gray_rounded_border_date));
        AppCompatTextView appCompatTextView = this.mBinding.vo5p9AUA;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        appCompatTextView.setTextColor(UvR31Td.dUI84(context, net.one97.paytm.passbook.Bv3FS.textNeutralMedium));
    }

    public final void oyaOvpOs() {
        nyeBEo();
    }

    public final void rJCQt16(AppCompatEditText appCompatEditText) {
        appCompatEditText.setAccessibilityDelegate(new AAnYcst(appCompatEditText));
    }

    public final void rtsRj(String error) {
        eTQUrp(error);
        this.mBinding.xINpNt2d.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), net.one97.paytm.passbook.SFMiYa.pb_red_rounded_border_date));
        AppCompatTextView appCompatTextView = this.mBinding.vo5p9AUA;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        appCompatTextView.setTextColor(UvR31Td.dUI84(context, net.one97.paytm.passbook.Bv3FS.textNegativeStrong));
    }

    public final void setMBinding(p324kh.HicDZW hicDZW) {
        Intrinsics.checkNotNullParameter(hicDZW, "<set-?>");
        this.mBinding = hicDZW;
    }

    public final void setMCalendarMinDate(Long l10) {
        this.mCalendarMinDate = l10;
    }

    public final void setMDateFloatingText(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.mBinding.vo5p9AUA.setText(value);
    }

    public final void setMDateHint(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.mBinding.xINpNt2d.setText(value);
    }

    public final void setMDateText(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.mBinding.zYD7SXW6.setText(value);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PbDateEntryView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        p324kh.HicDZW hicDZWELbhX59K = p324kh.HicDZW.eLbhX59K(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(hicDZWELbhX59K, "inflate(...)");
        this.mBinding = hicDZWELbhX59K;
        this.isTextChangedByUser = true;
        this.mWorking = "";
        bsO5Vo();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PbDateEntryView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        p324kh.HicDZW hicDZWELbhX59K = p324kh.HicDZW.eLbhX59K(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(hicDZWELbhX59K, "inflate(...)");
        this.mBinding = hicDZWELbhX59K;
        this.isTextChangedByUser = true;
        this.mWorking = "";
        bsO5Vo();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements TextWatcher {
        public boolean njNibPNp;
        public final String vo5p9AUA = "/";

        public RFQ3AA8() {
        }

        public final String aXYSYCVY(String str, int i10, int i11, int i12) {
            if (str.length() != i10) {
                return str;
            }
            if (i12 > i10 || i11 >= i10) {
                return StringsKt.dropLast(str, 1);
            }
            return str + this.vo5p9AUA;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (PbDateEntryView.this.mWorking.length() == 0 && PbDateEntryView.this.isTextChangedByUser) {
                PbDateEntryView.this.nyeBEo();
            }
            MY3jR mY3jR = PbDateEntryView.this.mListener;
            if (mY3jR != null) {
                mY3jR.eszJ2B0a(PbDateEntryView.this.mWorking);
            }
        }

        public final String eszJ2B0a() {
            Editable text = PbDateEntryView.this.getMBinding().zYD7SXW6.getText();
            if (text == null || text.length() == 0) {
                PbDateEntryView.this.mWorking = "";
                return PbDateEntryView.this.mWorking;
            }
            Editable text2 = PbDateEntryView.this.getMBinding().zYD7SXW6.getText();
            if (text2 != null) {
                PbDateEntryView pbDateEntryView = PbDateEntryView.this;
                if (text2.length() > 0) {
                    try {
                        if (!Character.isDigit(text2.charAt(0)) || (Character.isDigit(text2.charAt(0)) && CharsKt.digitToInt(text2.charAt(0)) > 3)) {
                            pbDateEntryView.getMBinding().zYD7SXW6.setText((Editable) StringsKt.removeSuffix(text2, String.valueOf(text2.charAt(0))));
                        }
                        if (text2.length() > 1) {
                            if (!Character.isDigit(text2.charAt(1)) || ((Character.isDigit(text2.charAt(1)) && CharsKt.digitToInt(text2.charAt(0)) == 3 && CharsKt.digitToInt(text2.charAt(1)) > 1) || (Character.isDigit(text2.charAt(1)) && CharsKt.digitToInt(text2.charAt(0)) == 0 && CharsKt.digitToInt(text2.charAt(1)) == 0))) {
                                pbDateEntryView.getMBinding().zYD7SXW6.setText((Editable) StringsKt.removeSuffix(text2, String.valueOf(text2.charAt(1))));
                            }
                            if (text2.length() > 3) {
                                if (!Character.isDigit(text2.charAt(3)) || (Character.isDigit(text2.charAt(3)) && CharsKt.digitToInt(text2.charAt(3)) > 1)) {
                                    pbDateEntryView.getMBinding().zYD7SXW6.setText((Editable) StringsKt.removeSuffix(text2, String.valueOf(text2.charAt(3))));
                                }
                                if (text2.length() > 4) {
                                    if (!Character.isDigit(text2.charAt(4)) || ((Character.isDigit(text2.charAt(4)) && CharsKt.digitToInt(text2.charAt(3)) == 1 && CharsKt.digitToInt(text2.charAt(4)) > 2) || (Character.isDigit(text2.charAt(4)) && CharsKt.digitToInt(text2.charAt(3)) == 0 && CharsKt.digitToInt(text2.charAt(4)) == 0))) {
                                        pbDateEntryView.getMBinding().zYD7SXW6.setText((Editable) StringsKt.removeSuffix(text2, String.valueOf(text2.charAt(4))));
                                    }
                                    if (text2.length() > 9 && (!Character.isDigit(text2.charAt(9)) || (Character.isDigit(text2.charAt(9)) && CharsKt.digitToInt(text2.charAt(9)) == 0 && CharsKt.digitToInt(text2.charAt(8)) == 0 && CharsKt.digitToInt(text2.charAt(7)) == 0 && CharsKt.digitToInt(text2.charAt(6)) == 0))) {
                                        pbDateEntryView.getMBinding().zYD7SXW6.setText((Editable) StringsKt.removeSuffix(text2, String.valueOf(text2.charAt(9))));
                                    }
                                }
                            }
                        }
                    } catch (Exception e10) {
                        Ac.HicDZW.zDWsfFRp(e10);
                    }
                }
            } else {
                text2 = null;
            }
            if ((text2 != null ? text2.length() : 0) < 10 || String.valueOf(PbDateEntryView.this.getMBinding().zYD7SXW6.getText()).length() < 10) {
                return String.valueOf(PbDateEntryView.this.getMBinding().zYD7SXW6.getText());
            }
            String strSubstring = String.valueOf(PbDateEntryView.this.getMBinding().zYD7SXW6.getText()).substring(0, 10);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence p10, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            if (this.njNibPNp) {
                this.njNibPNp = false;
                return;
            }
            if (PbDateEntryView.this.isTextChangedByUser) {
                PbDateEntryView.this.isTextChangedByUser = false;
                PbDateEntryView.this.mWorking = eszJ2B0a();
                PbDateEntryView pbDateEntryView = PbDateEntryView.this;
                pbDateEntryView.mWorking = aXYSYCVY(pbDateEntryView.mWorking, 2, i10, i11);
                PbDateEntryView pbDateEntryView2 = PbDateEntryView.this;
                pbDateEntryView2.mWorking = aXYSYCVY(pbDateEntryView2.mWorking, 5, i10, i11);
                this.njNibPNp = true;
                PbDateEntryView.this.getMBinding().zYD7SXW6.setText(PbDateEntryView.this.mWorking);
                PbDateEntryView.this.getMBinding().zYD7SXW6.setSelection(PbDateEntryView.this.mWorking.length());
                PbDateEntryView.this.isTextChangedByUser = true;
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
