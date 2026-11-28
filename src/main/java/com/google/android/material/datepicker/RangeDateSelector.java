package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class RangeDateSelector implements DateSelector<wodoxfe.N1vNRFSd> {
    public static final Parcelable.Creator<RangeDateSelector> CREATOR = new RFQ3AA8();
    public CharSequence njNibPNp;
    public SimpleDateFormat pz7TsV;
    public String vo5p9AUA;
    public final String gmzPK = " ";
    public Long zYD7SXW6 = null;
    public Long xINpNt2d = null;
    public Long fdmP9GD = null;
    public Long vskcqLTQ = null;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends N1vNRFSd {
        public final /* synthetic */ TextInputLayout dNE3s;
        public final /* synthetic */ TextInputLayout i2VlO;
        public final /* synthetic */ VI3TfJlk zigsCJW;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, VI3TfJlk vI3TfJlk) {
            super(str, dateFormat, textInputLayout, calendarConstraints);
            this.dNE3s = textInputLayout2;
            this.i2VlO = textInputLayout3;
            this.zigsCJW = vI3TfJlk;
        }

        @Override // com.google.android.material.datepicker.N1vNRFSd
        public void ivfTYNl(Long l10) {
            RangeDateSelector.this.vskcqLTQ = l10;
            RangeDateSelector.this.qLLw0g(this.dNE3s, this.i2VlO, this.zigsCJW);
        }

        @Override // com.google.android.material.datepicker.N1vNRFSd
        public void zDWsfFRp() {
            RangeDateSelector.this.vskcqLTQ = null;
            RangeDateSelector.this.qLLw0g(this.dNE3s, this.i2VlO, this.zigsCJW);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends N1vNRFSd {
        public final /* synthetic */ TextInputLayout dNE3s;
        public final /* synthetic */ TextInputLayout i2VlO;
        public final /* synthetic */ VI3TfJlk zigsCJW;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, VI3TfJlk vI3TfJlk) {
            super(str, dateFormat, textInputLayout, calendarConstraints);
            this.dNE3s = textInputLayout2;
            this.i2VlO = textInputLayout3;
            this.zigsCJW = vI3TfJlk;
        }

        @Override // com.google.android.material.datepicker.N1vNRFSd
        public void ivfTYNl(Long l10) {
            RangeDateSelector.this.fdmP9GD = l10;
            RangeDateSelector.this.qLLw0g(this.dNE3s, this.i2VlO, this.zigsCJW);
        }

        @Override // com.google.android.material.datepicker.N1vNRFSd
        public void zDWsfFRp() {
            RangeDateSelector.this.fdmP9GD = null;
            RangeDateSelector.this.qLLw0g(this.dNE3s, this.i2VlO, this.zigsCJW);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public RangeDateSelector[] newArray(int i10) {
            return new RangeDateSelector[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public RangeDateSelector createFromParcel(Parcel parcel) {
            RangeDateSelector rangeDateSelector = new RangeDateSelector();
            rangeDateSelector.zYD7SXW6 = (Long) parcel.readValue(Long.class.getClassLoader());
            rangeDateSelector.xINpNt2d = (Long) parcel.readValue(Long.class.getClassLoader());
            return rangeDateSelector;
        }
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public String aaT6EaG(Context context) {
        Resources resources = context.getResources();
        Long l10 = this.zYD7SXW6;
        if (l10 == null && this.xINpNt2d == null) {
            return resources.getString(g13xi.Lx1jI.mtrl_picker_range_header_unselected);
        }
        Long l11 = this.xINpNt2d;
        if (l11 == null) {
            return resources.getString(g13xi.Lx1jI.mtrl_picker_range_header_only_start_selected, GU39Hcg.eLbhX59K(l10.longValue()));
        }
        if (l10 == null) {
            return resources.getString(g13xi.Lx1jI.mtrl_picker_range_header_only_end_selected, GU39Hcg.eLbhX59K(l11.longValue()));
        }
        wodoxfe.N1vNRFSd n1vNRFSdEszJ2B0a = GU39Hcg.eszJ2B0a(l10, l11);
        return resources.getString(g13xi.Lx1jI.mtrl_picker_range_header_selected, n1vNRFSdEszJ2B0a.eszJ2B0a, n1vNRFSdEszJ2B0a.aXYSYCVY);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public int cn2fu(Context context) {
        Resources resources = context.getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        return qphrm.AAnYcst.zDWsfFRp(context, Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels) > resources.getDimensionPixelSize(g13xi.N1vNRFSd.mtrl_calendar_maximum_default_fullscreen_minor_axis) ? g13xi.RFQ3AA8.materialCalendarTheme : g13xi.RFQ3AA8.materialCalendarFullscreenTheme, Bv3FS.class.getCanonicalName());
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
    public wodoxfe.N1vNRFSd xtDvlagA() {
        return new wodoxfe.N1vNRFSd(this.zYD7SXW6, this.xINpNt2d);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public Collection e0iijGfH() {
        ArrayList arrayList = new ArrayList();
        Long l10 = this.zYD7SXW6;
        if (l10 != null) {
            arrayList.add(l10);
        }
        Long l11 = this.xINpNt2d;
        if (l11 != null) {
            arrayList.add(l11);
        }
        return arrayList;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public boolean g6RGH0() {
        Long l10 = this.zYD7SXW6;
        return (l10 == null || this.xINpNt2d == null || !oZ7qYn(l10.longValue(), this.xINpNt2d.longValue())) ? false : true;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public Collection hOufK() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new wodoxfe.N1vNRFSd(this.zYD7SXW6, this.xINpNt2d));
        return arrayList;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public View jQ1un5PA(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, CalendarConstraints calendarConstraints, VI3TfJlk vI3TfJlk) {
        View viewInflate = layoutInflater.inflate(g13xi.HicDZW.mtrl_picker_text_input_date_range, viewGroup, false);
        TextInputLayout textInputLayout = (TextInputLayout) viewInflate.findViewById(g13xi.W7Cnq5.mtrl_picker_text_input_range_start);
        TextInputLayout textInputLayout2 = (TextInputLayout) viewInflate.findViewById(g13xi.W7Cnq5.mtrl_picker_text_input_range_end);
        EditText editText = textInputLayout.getEditText();
        EditText editText2 = textInputLayout2.getEditText();
        if (com.google.android.material.internal.HicDZW.aXYSYCVY()) {
            editText.setInputType(17);
            editText2.setInputType(17);
        }
        this.vo5p9AUA = viewInflate.getResources().getString(g13xi.Lx1jI.mtrl_picker_invalid_range);
        SimpleDateFormat simpleDateFormatOsx7Pl0E = this.pz7TsV;
        boolean z10 = simpleDateFormatOsx7Pl0E != null;
        if (!z10) {
            simpleDateFormatOsx7Pl0E = AXWzg4r.osx7Pl0E();
        }
        SimpleDateFormat simpleDateFormat = simpleDateFormatOsx7Pl0E;
        Long l10 = this.zYD7SXW6;
        if (l10 != null) {
            editText.setText(simpleDateFormat.format(l10));
            this.fdmP9GD = this.zYD7SXW6;
        }
        Long l11 = this.xINpNt2d;
        if (l11 != null) {
            editText2.setText(simpleDateFormat.format(l11));
            this.vskcqLTQ = this.xINpNt2d;
        }
        String pattern = z10 ? simpleDateFormat.toPattern() : AXWzg4r.dUI84(viewInflate.getResources(), simpleDateFormat);
        textInputLayout.setPlaceholderText(pattern);
        textInputLayout2.setPlaceholderText(pattern);
        editText.addTextChangedListener(new MY3jR(pattern, simpleDateFormat, textInputLayout, calendarConstraints, textInputLayout, textInputLayout2, vI3TfJlk));
        editText2.addTextChangedListener(new AAnYcst(pattern, simpleDateFormat, textInputLayout2, calendarConstraints, textInputLayout, textInputLayout2, vI3TfJlk));
        DateSelector.ahxwvx7(editText, editText2);
        return viewInflate;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public String kHUok5hr(Context context) {
        Resources resources = context.getResources();
        wodoxfe.N1vNRFSd n1vNRFSdEszJ2B0a = GU39Hcg.eszJ2B0a(this.zYD7SXW6, this.xINpNt2d);
        Object obj = n1vNRFSdEszJ2B0a.eszJ2B0a;
        String string = obj == null ? resources.getString(g13xi.Lx1jI.mtrl_picker_announce_current_selection_none) : (String) obj;
        Object obj2 = n1vNRFSdEszJ2B0a.aXYSYCVY;
        return resources.getString(g13xi.Lx1jI.mtrl_picker_announce_current_range_selection, string, obj2 == null ? resources.getString(g13xi.Lx1jI.mtrl_picker_announce_current_selection_none) : (String) obj2);
    }

    public final boolean oZ7qYn(long j10, long j11) {
        return j10 <= j11;
    }

    public final void osx7Pl0E(TextInputLayout textInputLayout, TextInputLayout textInputLayout2) {
        if (textInputLayout.getError() != null && this.vo5p9AUA.contentEquals(textInputLayout.getError())) {
            textInputLayout.setError(null);
        }
        if (textInputLayout2.getError() == null || !" ".contentEquals(textInputLayout2.getError())) {
            return;
        }
        textInputLayout2.setError(null);
    }

    public final void qLLw0g(TextInputLayout textInputLayout, TextInputLayout textInputLayout2, VI3TfJlk vI3TfJlk) {
        Long l10 = this.fdmP9GD;
        if (l10 == null || this.vskcqLTQ == null) {
            osx7Pl0E(textInputLayout, textInputLayout2);
            vI3TfJlk.eszJ2B0a();
        } else if (oZ7qYn(l10.longValue(), this.vskcqLTQ.longValue())) {
            this.zYD7SXW6 = this.fdmP9GD;
            this.xINpNt2d = this.vskcqLTQ;
            vI3TfJlk.aXYSYCVY(xtDvlagA());
        } else {
            rjljd6i(textInputLayout, textInputLayout2);
            vI3TfJlk.eszJ2B0a();
        }
        zPJpxWz(textInputLayout, textInputLayout2);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public void r1Qlf(long j10) {
        Long l10 = this.zYD7SXW6;
        if (l10 == null) {
            this.zYD7SXW6 = Long.valueOf(j10);
        } else if (this.xINpNt2d == null && oZ7qYn(l10.longValue(), j10)) {
            this.xINpNt2d = Long.valueOf(j10);
        } else {
            this.xINpNt2d = null;
            this.zYD7SXW6 = Long.valueOf(j10);
        }
    }

    public final void rjljd6i(TextInputLayout textInputLayout, TextInputLayout textInputLayout2) {
        textInputLayout.setError(this.vo5p9AUA);
        textInputLayout2.setError(" ");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeValue(this.zYD7SXW6);
        parcel.writeValue(this.xINpNt2d);
    }

    public final void zPJpxWz(TextInputLayout textInputLayout, TextInputLayout textInputLayout2) {
        if (!TextUtils.isEmpty(textInputLayout.getError())) {
            this.njNibPNp = textInputLayout.getError();
        } else if (TextUtils.isEmpty(textInputLayout2.getError())) {
            this.njNibPNp = null;
        } else {
            this.njNibPNp = textInputLayout2.getError();
        }
    }
}
