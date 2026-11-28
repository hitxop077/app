package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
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
public class SingleDateSelector implements DateSelector<Long> {
    public static final Parcelable.Creator<SingleDateSelector> CREATOR = new AAnYcst();
    public SimpleDateFormat gmzPK;
    public CharSequence njNibPNp;
    public Long vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public SingleDateSelector[] newArray(int i10) {
            return new SingleDateSelector[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public SingleDateSelector createFromParcel(Parcel parcel) {
            SingleDateSelector singleDateSelector = new SingleDateSelector();
            singleDateSelector.vo5p9AUA = (Long) parcel.readValue(Long.class.getClassLoader());
            return singleDateSelector;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends N1vNRFSd {
        public final /* synthetic */ VI3TfJlk dNE3s;
        public final /* synthetic */ TextInputLayout i2VlO;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, VI3TfJlk vI3TfJlk, TextInputLayout textInputLayout2) {
            super(str, dateFormat, textInputLayout, calendarConstraints);
            this.dNE3s = vI3TfJlk;
            this.i2VlO = textInputLayout2;
        }

        @Override // com.google.android.material.datepicker.N1vNRFSd
        public void ivfTYNl(Long l10) {
            if (l10 == null) {
                SingleDateSelector.this.zDWsfFRp();
            } else {
                SingleDateSelector.this.r1Qlf(l10.longValue());
            }
            SingleDateSelector.this.njNibPNp = null;
            this.dNE3s.aXYSYCVY(SingleDateSelector.this.xtDvlagA());
        }

        @Override // com.google.android.material.datepicker.N1vNRFSd
        public void zDWsfFRp() {
            SingleDateSelector.this.njNibPNp = this.i2VlO.getError();
            this.dNE3s.eszJ2B0a();
        }
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public String aaT6EaG(Context context) {
        Resources resources = context.getResources();
        Long l10 = this.vo5p9AUA;
        if (l10 == null) {
            return resources.getString(g13xi.Lx1jI.mtrl_picker_date_header_unselected);
        }
        return resources.getString(g13xi.Lx1jI.mtrl_picker_date_header_selected, GU39Hcg.uTIfLNK0(l10.longValue()));
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public int cn2fu(Context context) {
        return qphrm.AAnYcst.zDWsfFRp(context, g13xi.RFQ3AA8.materialCalendarTheme, Bv3FS.class.getCanonicalName());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public Collection e0iijGfH() {
        ArrayList arrayList = new ArrayList();
        Long l10 = this.vo5p9AUA;
        if (l10 != null) {
            arrayList.add(l10);
        }
        return arrayList;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public boolean g6RGH0() {
        return this.vo5p9AUA != null;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public Collection hOufK() {
        return new ArrayList();
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
    public Long xtDvlagA() {
        return this.vo5p9AUA;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public View jQ1un5PA(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, CalendarConstraints calendarConstraints, VI3TfJlk vI3TfJlk) {
        View viewInflate = layoutInflater.inflate(g13xi.HicDZW.mtrl_picker_text_input_date, viewGroup, false);
        TextInputLayout textInputLayout = (TextInputLayout) viewInflate.findViewById(g13xi.W7Cnq5.mtrl_picker_text_input_date);
        EditText editText = textInputLayout.getEditText();
        if (com.google.android.material.internal.HicDZW.aXYSYCVY()) {
            editText.setInputType(17);
        }
        SimpleDateFormat simpleDateFormatOsx7Pl0E = this.gmzPK;
        boolean z10 = simpleDateFormatOsx7Pl0E != null;
        if (!z10) {
            simpleDateFormatOsx7Pl0E = AXWzg4r.osx7Pl0E();
        }
        SimpleDateFormat simpleDateFormat = simpleDateFormatOsx7Pl0E;
        String pattern = z10 ? simpleDateFormat.toPattern() : AXWzg4r.dUI84(viewInflate.getResources(), simpleDateFormat);
        textInputLayout.setPlaceholderText(pattern);
        Long l10 = this.vo5p9AUA;
        if (l10 != null) {
            editText.setText(simpleDateFormat.format(l10));
        }
        editText.addTextChangedListener(new MY3jR(pattern, simpleDateFormat, textInputLayout, calendarConstraints, vI3TfJlk, textInputLayout));
        DateSelector.ahxwvx7(editText);
        return viewInflate;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public String kHUok5hr(Context context) {
        Resources resources = context.getResources();
        Long l10 = this.vo5p9AUA;
        return resources.getString(g13xi.Lx1jI.mtrl_picker_announce_current_selection, l10 == null ? resources.getString(g13xi.Lx1jI.mtrl_picker_announce_current_selection_none) : GU39Hcg.uTIfLNK0(l10.longValue()));
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public void r1Qlf(long j10) {
        this.vo5p9AUA = Long.valueOf(j10);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeValue(this.vo5p9AUA);
    }

    public final void zDWsfFRp() {
        this.vo5p9AUA = null;
    }
}
