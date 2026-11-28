package com.google.android.material.datepicker;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import com.google.android.material.internal.RkdvoZ;
import com.google.android.material.textfield.TextInputLayout;
import java.text.DateFormat;
import java.text.ParseException;
import java.util.Date;
import java.util.Locale;
import kotlin.text.Typography;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class N1vNRFSd extends RkdvoZ {
    public final Runnable fdmP9GD;
    public final DateFormat gmzPK;
    public final TextInputLayout njNibPNp;
    public int pz7TsV = 0;
    public final String vo5p9AUA;
    public Runnable vskcqLTQ;
    public final String xINpNt2d;
    public final CalendarConstraints zYD7SXW6;

    public N1vNRFSd(final String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints) {
        this.vo5p9AUA = str;
        this.gmzPK = dateFormat;
        this.njNibPNp = textInputLayout;
        this.zYD7SXW6 = calendarConstraints;
        this.xINpNt2d = textInputLayout.getContext().getString(g13xi.Lx1jI.mtrl_picker_out_of_range);
        this.fdmP9GD = new Runnable() { // from class: com.google.android.material.datepicker.RFQ3AA8
            @Override // java.lang.Runnable
            public final void run() {
                N1vNRFSd.aXYSYCVY(this.njNibPNp, str);
            }
        };
    }

    public static /* synthetic */ void aXYSYCVY(N1vNRFSd n1vNRFSd, String str) {
        TextInputLayout textInputLayout = n1vNRFSd.njNibPNp;
        DateFormat dateFormat = n1vNRFSd.gmzPK;
        Context context = textInputLayout.getContext();
        textInputLayout.setError(context.getString(g13xi.Lx1jI.mtrl_picker_invalid_format) + "\n" + String.format(context.getString(g13xi.Lx1jI.mtrl_picker_invalid_format_use), n1vNRFSd.dUI84(str)) + "\n" + String.format(context.getString(g13xi.Lx1jI.mtrl_picker_invalid_format_example), n1vNRFSd.dUI84(dateFormat.format(new Date(AXWzg4r.qLLw0g().getTimeInMillis())))));
        n1vNRFSd.zDWsfFRp();
    }

    public static /* synthetic */ void eszJ2B0a(N1vNRFSd n1vNRFSd, long j10) {
        n1vNRFSd.getClass();
        n1vNRFSd.njNibPNp.setError(String.format(n1vNRFSd.xINpNt2d, n1vNRFSd.dUI84(GU39Hcg.eLbhX59K(j10))));
        n1vNRFSd.zDWsfFRp();
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (!Locale.getDefault().getLanguage().equals(Locale.KOREAN.getLanguage()) && editable.length() != 0 && editable.length() < this.vo5p9AUA.length() && editable.length() >= this.pz7TsV) {
            char cCharAt = this.vo5p9AUA.charAt(editable.length());
            if (Character.isLetterOrDigit(cCharAt)) {
                return;
            }
            editable.append(cCharAt);
        }
    }

    @Override // com.google.android.material.internal.RkdvoZ, android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        this.pz7TsV = charSequence.length();
    }

    public final String dUI84(String str) {
        return str.replace(' ', Typography.nbsp);
    }

    public final Runnable eLbhX59K(final long j10) {
        return new Runnable() { // from class: com.google.android.material.datepicker.LNd998w
            @Override // java.lang.Runnable
            public final void run() {
                N1vNRFSd.eszJ2B0a(this.njNibPNp, j10);
            }
        };
    }

    public abstract void ivfTYNl(Long l10);

    @Override // com.google.android.material.internal.RkdvoZ, android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        this.njNibPNp.removeCallbacks(this.fdmP9GD);
        this.njNibPNp.removeCallbacks(this.vskcqLTQ);
        this.njNibPNp.setError(null);
        ivfTYNl(null);
        if (TextUtils.isEmpty(charSequence) || charSequence.length() < this.vo5p9AUA.length()) {
            return;
        }
        try {
            Date date = this.gmzPK.parse(charSequence.toString());
            this.njNibPNp.setError(null);
            long time = date.getTime();
            if (this.zYD7SXW6.dUI84().qCP0O(time) && this.zYD7SXW6.uYRSwDm(time)) {
                ivfTYNl(Long.valueOf(date.getTime()));
                return;
            }
            Runnable runnableELbhX59K = eLbhX59K(time);
            this.vskcqLTQ = runnableELbhX59K;
            osx7Pl0E(this.njNibPNp, runnableELbhX59K);
        } catch (ParseException unused) {
            osx7Pl0E(this.njNibPNp, this.fdmP9GD);
        }
    }

    public void osx7Pl0E(View view, Runnable runnable) {
        view.post(runnable);
    }

    public abstract void zDWsfFRp();
}
