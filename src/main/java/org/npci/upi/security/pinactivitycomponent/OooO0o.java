package org.npci.upi.security.pinactivitycomponent;

import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class OooO0o implements TextWatcher {
    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable.length() < 5) {
            return;
        }
        if ((editable.length() != 5 || editable.charAt(4) == ' ') && (editable.length() != 10 || editable.charAt(9) == ' ')) {
            return;
        }
        InputFilter[] filters = editable.getFilters();
        editable.setFilters(new InputFilter[0]);
        editable.insert(editable.length() - 1, " ");
        editable.setFilters(filters);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }
}
