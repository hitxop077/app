package androidx.appcompat.app;

import android.app.Dialog;
import android.os.Bundle;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class Gyx10a extends androidx.fragment.app.VVpVRy {
    @Override // androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle bundle) {
        return new VI3TfJlk(getContext(), getTheme());
    }

    @Override // androidx.fragment.app.VVpVRy
    public void setupDialog(Dialog dialog, int i10) {
        if (!(dialog instanceof VI3TfJlk)) {
            super.setupDialog(dialog, i10);
            return;
        }
        VI3TfJlk vI3TfJlk = (VI3TfJlk) dialog;
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                return;
            } else {
                dialog.getWindow().addFlags(24);
            }
        }
        vI3TfJlk.supportRequestWindowFeature(1);
    }
}
