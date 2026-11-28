package net.one97.paytm.vipcashback.utils;

import android.app.Dialog;
import android.content.DialogInterface;
import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class LNd998w {
    public static WeakReference aXYSYCVY;
    public static final LNd998w eszJ2B0a = new LNd998w();
    public static final int eLbhX59K = 8;

    public static final void ivfTYNl(View view) {
        view.requestFocus();
        view.sendAccessibilityEvent(8);
    }

    public static final void zDWsfFRp(DialogInterface dialogInterface) {
        final View view;
        WeakReference weakReference = aXYSYCVY;
        if (weakReference != null && (view = (View) weakReference.get()) != null) {
            view.post(new Runnable() { // from class: net.one97.paytm.vipcashback.utils.RFQ3AA8
                @Override // java.lang.Runnable
                public final void run() {
                    LNd998w.ivfTYNl(view);
                }
            });
        }
        aXYSYCVY = null;
    }

    public final void eLbhX59K(Dialog dialog) {
        if (dialog != null) {
            dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: net.one97.paytm.vipcashback.utils.AAnYcst
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    LNd998w.zDWsfFRp(dialogInterface);
                }
            });
        }
    }

    public final void osx7Pl0E(View view) {
        aXYSYCVY = view != null ? new WeakReference(view) : null;
    }
}
