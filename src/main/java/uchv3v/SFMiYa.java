package uchv3v;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import net.one97.paytm.homepage.helper.LE.lqJkkIVotwJU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class SFMiYa extends androidx.fragment.app.VVpVRy {
    public Dialog gmzPK;
    public Dialog njNibPNp;
    public DialogInterface.OnCancelListener vo5p9AUA;

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.vo5p9AUA;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = this.njNibPNp;
        if (dialog != null) {
            return dialog;
        }
        setShowsDialog(false);
        if (this.gmzPK == null) {
            this.gmzPK = new AlertDialog.Builder((Context) f5zilcb.VVpVRy.uTIfLNK0(getContext())).create();
        }
        return this.gmzPK;
    }

    @Override // androidx.fragment.app.VVpVRy
    public void show(FragmentManager fragmentManager, String str) {
        super.show(fragmentManager, str);
    }

    public static SFMiYa fNlKEW8(Dialog dialog, DialogInterface.OnCancelListener onCancelListener) {
        SFMiYa sFMiYa = new SFMiYa();
        Dialog dialog2 = (Dialog) f5zilcb.VVpVRy.uYRSwDm(dialog, lqJkkIVotwJU.tyEWXnVFtzsNSYw);
        dialog2.setOnCancelListener(null);
        dialog2.setOnDismissListener(null);
        sFMiYa.njNibPNp = dialog2;
        if (onCancelListener != null) {
            sFMiYa.vo5p9AUA = onCancelListener;
        }
        return sFMiYa;
    }
}
