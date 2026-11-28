package S0;

import android.app.Activity;
import android.content.DialogInterface;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class HicDZW implements DialogInterface.OnClickListener, DialogInterface.OnCancelListener {
    public final Activity njNibPNp;

    public HicDZW(Activity activity) {
        this.njNibPNp = activity;
    }

    public final void eszJ2B0a() {
        this.njNibPNp.finish();
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        eszJ2B0a();
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i10) {
        eszJ2B0a();
    }
}
