package Ac;

import android.app.Activity;
import android.app.Dialog;
import kotlin.jvm.internal.Intrinsics;
import p497q7.FtRxP0tp;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class N1vNRFSd {
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();

    public static final void eLbhX59K(Activity activity, int i10) {
        try {
            Dialog dialogYxejkub = uchv3v.N1vNRFSd.jAM6dcNA().yxejkub(activity, i10, 0);
            if (dialogYxejkub != null) {
                dialogYxejkub.show();
            }
            FtRxP0tp.eLbhX59K().ivfTYNl(activity, "PlayServicesStatus:false", "Google PlayServices not available :" + i10 + " ", "GooglePlayServices");
        } catch (Exception unused) {
        }
    }

    public final void aXYSYCVY(final Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        final int iRjljd6i = uchv3v.N1vNRFSd.jAM6dcNA().rjljd6i(activity);
        if (iRjljd6i != 0) {
            if (uchv3v.N1vNRFSd.jAM6dcNA().uTIfLNK0(iRjljd6i)) {
                activity.runOnUiThread(new Thread(new Runnable() { // from class: Ac.LNd998w
                    @Override // java.lang.Runnable
                    public final void run() {
                        N1vNRFSd.eLbhX59K(activity, iRjljd6i);
                    }
                }));
                return;
            }
            FtRxP0tp.eLbhX59K().ivfTYNl(activity, "PlayServicesStatus:false", "Google PlayServices not available :" + iRjljd6i + " ", "GooglePlayServices");
        }
    }
}
