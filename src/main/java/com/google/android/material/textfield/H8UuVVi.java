package com.google.android.material.textfield;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class H8UuVVi extends O5Z56VT6 {
    public final View.OnClickListener dUI84;
    public int ivfTYNl;
    public EditText osx7Pl0E;

    public H8UuVVi(NUIvmoc nUIvmoc, int i10) {
        super(nUIvmoc);
        this.ivfTYNl = g13xi.XbU7b.design_password_eye;
        this.dUI84 = new View.OnClickListener() { // from class: com.google.android.material.textfield.XR9Xco
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                H8UuVVi.bsO5Vo(this.njNibPNp, view);
            }
        };
        if (i10 != 0) {
            this.ivfTYNl = i10;
        }
    }

    public static /* synthetic */ void bsO5Vo(H8UuVVi h8UuVVi, View view) {
        EditText editText = h8UuVVi.osx7Pl0E;
        if (editText == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (h8UuVVi.sMxPLer()) {
            h8UuVVi.osx7Pl0E.setTransformationMethod(null);
        } else {
            h8UuVVi.osx7Pl0E.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
        if (selectionEnd >= 0) {
            h8UuVVi.osx7Pl0E.setSelection(selectionEnd);
        }
        h8UuVVi.jAM6dcNA();
    }

    public static boolean c1pvtY(EditText editText) {
        if (editText != null) {
            return editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224;
        }
        return false;
    }

    @Override // com.google.android.material.textfield.O5Z56VT6
    public void aXYSYCVY(CharSequence charSequence, int i10, int i11, int i12) {
        jAM6dcNA();
    }

    @Override // com.google.android.material.textfield.O5Z56VT6
    public int eLbhX59K() {
        return g13xi.Lx1jI.password_toggle_content_description;
    }

    @Override // com.google.android.material.textfield.O5Z56VT6
    public void n84TFkA9() {
        EditText editText = this.osx7Pl0E;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }

    @Override // com.google.android.material.textfield.O5Z56VT6
    public View.OnClickListener osx7Pl0E() {
        return this.dUI84;
    }

    @Override // com.google.android.material.textfield.O5Z56VT6
    public boolean q1ORKN() {
        return true;
    }

    @Override // com.google.android.material.textfield.O5Z56VT6
    public void rtsRj() {
        if (c1pvtY(this.osx7Pl0E)) {
            this.osx7Pl0E.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }

    public final boolean sMxPLer() {
        EditText editText = this.osx7Pl0E;
        return editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod);
    }

    @Override // com.google.android.material.textfield.O5Z56VT6
    public boolean uTIfLNK0() {
        return !sMxPLer();
    }

    @Override // com.google.android.material.textfield.O5Z56VT6
    public void uYRSwDm(EditText editText) {
        this.osx7Pl0E = editText;
        jAM6dcNA();
    }

    @Override // com.google.android.material.textfield.O5Z56VT6
    public int zDWsfFRp() {
        return this.ivfTYNl;
    }
}
