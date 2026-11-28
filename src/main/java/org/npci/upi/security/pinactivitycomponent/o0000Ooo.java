package org.npci.upi.security.pinactivitycomponent;

import android.app.Activity;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.Calendar;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class o0000Ooo implements TextWatcher {
    public final Activity OooO00o;
    public final o0O0O00 OooO0O0;

    public o0000Ooo(o0O0O00 o0o0o00) {
        this.OooO0O0 = o0o0o00;
        this.OooO00o = o0o0o00.getActivity();
    }

    public final boolean OooO00o(String str) {
        int i10;
        int i11;
        int i12 = Calendar.getInstance().get(1);
        int i13 = Calendar.getInstance().get(2) + 1;
        ImageView imageView = (ImageView) this.OooO00o.findViewById(R.id.tick_mark);
        TextView textView = (TextView) this.OooO00o.findViewById(R.id.invalidText);
        try {
            i11 = Integer.parseInt(str.substring(3));
            i10 = Integer.parseInt(str.substring(0, 2));
        } catch (Exception unused) {
            i10 = 0;
            i11 = 0;
        }
        if ((i11 != i12 % 200 || i10 >= i13) && i10 != 0 && i10 <= 12 && i11 >= i12 % 2000) {
            imageView.setImageResource(R.drawable.ic_tick);
            imageView.setVisibility(0);
            textView.setVisibility(4);
            return true;
        }
        imageView.setImageResource(R.drawable.ic_cross);
        imageView.setVisibility(0);
        textView.setVisibility(0);
        return false;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable.length() > 5) {
            return;
        }
        if (editable.length() == 5 && OooO00o(editable.toString())) {
            this.OooO0O0.OooO0O0(true);
            this.OooO0O0.OooO0O0();
        } else {
            this.OooO0O0.OooO0O0(false);
            this.OooO0O0.OooO0O0();
        }
        if (editable.length() == 3 && editable.charAt(2) != '/' && editable.charAt(1) != '/' && editable.charAt(0) != '/') {
            InputFilter[] filters = editable.getFilters();
            editable.setFilters(new InputFilter[0]);
            editable.insert(editable.length() - 1, "/");
            editable.setFilters(filters);
        }
        if (editable.length() != 4 || editable.charAt(3) == '/' || editable.charAt(2) == '/' || editable.charAt(1) == '/' || editable.charAt(0) == '/') {
            return;
        }
        InputFilter[] filters2 = editable.getFilters();
        editable.setFilters(new InputFilter[0]);
        editable.insert(editable.length() - 2, "/");
        editable.setFilters(filters2);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }
}
