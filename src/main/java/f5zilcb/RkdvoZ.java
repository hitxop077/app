package f5zilcb;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class RkdvoZ implements DialogInterface.OnClickListener {
    public static RkdvoZ aXYSYCVY(Activity activity, Intent intent, int i10) {
        return new H8UuVVi(intent, activity, i10);
    }

    public static RkdvoZ eLbhX59K(jcwfs78.JQAVH jqavh, Intent intent, int i10) {
        return new LksRT6(intent, jqavh, 2);
    }

    public abstract void eszJ2B0a();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        try {
            try {
                eszJ2B0a();
            } catch (ActivityNotFoundException unused) {
                Build.FINGERPRINT.contains(p497q7.SFMiYa.URL_TYPE_GENERIC);
            }
        } finally {
            dialogInterface.dismiss();
        }
    }
}
