package org.npci.upi.security.pinactivitycomponent;

import android.text.Editable;
import android.text.TextWatcher;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class o000OOo implements TextWatcher {
    public final o0O0O00 OooO00o;

    public o000OOo(o0O0O00 o0o0o00) {
        this.OooO00o = o0o0o00;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable.length() > 6) {
            return;
        }
        if (editable.length() == 6) {
            this.OooO00o.OooO00o(true);
            this.OooO00o.OooO0O0();
        } else {
            this.OooO00o.OooO00o(false);
            this.OooO00o.OooO0O0();
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }
}
