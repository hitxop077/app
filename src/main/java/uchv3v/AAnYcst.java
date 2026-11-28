package uchv3v;

import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.app.FragmentManager;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class AAnYcst extends DialogFragment {
    public Dialog gmzPK;
    public Dialog njNibPNp;
    public DialogInterface.OnCancelListener vo5p9AUA;

    public static AAnYcst eszJ2B0a(Dialog dialog, DialogInterface.OnCancelListener onCancelListener) {
        AAnYcst aAnYcst = new AAnYcst();
        Dialog dialog2 = (Dialog) f5zilcb.VVpVRy.uYRSwDm(dialog, "Cannot display null dialog");
        dialog2.setOnCancelListener(null);
        dialog2.setOnDismissListener(null);
        aAnYcst.njNibPNp = dialog2;
        if (onCancelListener != null) {
            aAnYcst.vo5p9AUA = onCancelListener;
        }
        return aAnYcst;
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.vo5p9AUA;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // android.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = this.njNibPNp;
        if (dialog != null) {
            return dialog;
        }
        setShowsDialog(false);
        if (this.gmzPK == null) {
            this.gmzPK = new AlertDialog.Builder((Context) f5zilcb.VVpVRy.uTIfLNK0(getActivity())).create();
        }
        return this.gmzPK;
    }

    @Override // android.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        super.show(fragmentManager, str);
    }
}
