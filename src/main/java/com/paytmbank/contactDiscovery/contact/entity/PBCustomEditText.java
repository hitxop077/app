package com.paytmbank.contactDiscovery.contact.entity;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatEditText;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public class PBCustomEditText extends AppCompatEditText {

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
    }

    public PBCustomEditText(Context context) {
        super(context);
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i10) {
        boolean zOnTextContextMenuItem = super.onTextContextMenuItem(i10);
        switch (i10) {
            case R.id.cut:
                aXYSYCVY();
                break;
            case R.id.copy:
                eszJ2B0a();
                break;
            case R.id.paste:
                eLbhX59K();
                break;
        }
        return zOnTextContextMenuItem;
    }

    public PBCustomEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public PBCustomEditText(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    public void aXYSYCVY() {
    }

    public void eLbhX59K() {
    }

    public void eszJ2B0a() {
    }

    public void setOnCutCopyPasteListener(MY3jR mY3jR) {
    }
}
