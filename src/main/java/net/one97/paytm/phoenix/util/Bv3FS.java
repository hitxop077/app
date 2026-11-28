package net.one97.paytm.phoenix.util;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Bv3FS implements TextWatcher {
    public final TextView gmzPK;
    public final EditText njNibPNp;
    public final EditText vo5p9AUA;

    public Bv3FS(EditText editText, EditText editText2, TextView textView) {
        this.njNibPNp = editText;
        this.vo5p9AUA = editText2;
        this.gmzPK = textView;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        Intrinsics.checkNotNullParameter(editable, "editable");
        editable.toString();
        EditText editText = this.njNibPNp;
        if (editText != null) {
            editText.requestFocus();
        }
        TextView textView = this.gmzPK;
        if (textView != null) {
            textView.setVisibility(4);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence arg0, int i10, int i11, int i12) {
        Intrinsics.checkNotNullParameter(arg0, "arg0");
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence arg0, int i10, int i11, int i12) {
        Intrinsics.checkNotNullParameter(arg0, "arg0");
    }
}
