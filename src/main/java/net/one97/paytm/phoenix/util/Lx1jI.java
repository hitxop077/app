package net.one97.paytm.phoenix.util;

import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import net.one97.paytm.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Lx1jI implements View.OnKeyListener {
    public final EditText njNibPNp;
    public final EditText vo5p9AUA;

    public Lx1jI(EditText editText, EditText editText2) {
        this.njNibPNp = editText;
        this.vo5p9AUA = editText2;
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i10, KeyEvent keyEvent) {
        if (keyEvent == null || keyEvent.getAction() != 0 || i10 != 67) {
            return false;
        }
        EditText editText = this.njNibPNp;
        if (editText != null && editText.getId() == R.id.etOtp1) {
            return false;
        }
        EditText editText2 = this.vo5p9AUA;
        if (editText2 != null) {
            editText2.setText((CharSequence) null);
        }
        EditText editText3 = this.njNibPNp;
        if (editText3 != null) {
            editText3.setText((CharSequence) null);
        }
        EditText editText4 = this.vo5p9AUA;
        if (editText4 == null) {
            return true;
        }
        editText4.requestFocus();
        return true;
    }
}
