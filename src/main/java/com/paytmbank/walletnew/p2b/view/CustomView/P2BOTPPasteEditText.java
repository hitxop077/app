package com.paytmbank.walletnew.p2b.view.CustomView;

import X7.bmQ.LXsi;
import android.content.ClipboardManager;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.EditText;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class P2BOTPPasteEditText extends EditText {
    public MY3jR njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void a(String str);
    }

    public P2BOTPPasteEditText(Context context) {
        super(context);
    }

    public void setOTPListner(MY3jR mY3jR) {
        this.njNibPNp = mY3jR;
    }

    public P2BOTPPasteEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public P2BOTPPasteEditText(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i10) {
        if (i10 != 16908322 && i10 != 16908337) {
            return super.onTextContextMenuItem(i10);
        }
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService(LXsi.JCQTYPFzZvmkk);
        Objects.toString(clipboardManager.getPrimaryClip());
        if (this.njNibPNp != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() > 0 && clipboardManager.getPrimaryClip().getItemAt(0) != null && !TextUtils.isEmpty(clipboardManager.getPrimaryClip().getItemAt(0).getText()) && clipboardManager.getPrimaryClip().getItemAt(0).getText().length() == 6) {
            this.njNibPNp.a(clipboardManager.getPrimaryClip().getItemAt(0).getText().toString());
            return true;
        }
        return true;
    }
}
