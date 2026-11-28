package Lc;

import Kc.JQAVH;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Looper;
import android.view.View;
import android.view.WindowManager;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class N1vNRFSd {
    public static AAnYcst aXYSYCVY;
    public static boolean eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void onOkClick();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public final /* synthetic */ XbU7b njNibPNp;

        public MY3jR(XbU7b xbU7b) {
            this.njNibPNp = xbU7b;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (N1vNRFSd.aXYSYCVY != null) {
                N1vNRFSd.aXYSYCVY.onOkClick();
                N1vNRFSd.aXYSYCVY = null;
            }
            this.njNibPNp.cancel();
            N1vNRFSd.eszJ2B0a = false;
        }
    }

    public static void dUI84(Context context, String str, String str2) {
        oZ7qYn(context, str, str2, false);
    }

    public static WindowManager.LayoutParams ivfTYNl(Dialog dialog) {
        WindowManager.LayoutParams layoutParams = null;
        try {
            WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams();
            try {
                layoutParams2.copyFrom(dialog.getWindow().getAttributes());
                layoutParams2.width = -1;
                layoutParams2.height = -2;
                return layoutParams2;
            } catch (Exception e10) {
                e = e10;
                layoutParams = layoutParams2;
                e.getMessage();
                return layoutParams;
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    public static void oZ7qYn(Context context, String str, String str2, boolean z10) {
        rjljd6i(context, str, str2, z10, false);
    }

    public static void osx7Pl0E(AAnYcst aAnYcst) {
        aXYSYCVY = aAnYcst;
    }

    public static void rjljd6i(Context context, String str, String str2, boolean z10, boolean z11) {
        if (context == null || str2 == null || Looper.myLooper() != Looper.getMainLooper()) {
            Objects.toString(Thread.currentThread());
            return;
        }
        boolean z12 = context instanceof Activity;
        if (z12 && !eszJ2B0a && z12) {
            Activity activity = (Activity) context;
            if (activity.isFinishing() || activity.isDestroyed()) {
                return;
            }
            XbU7b xbU7b = new XbU7b(context);
            xbU7b.zDWsfFRp(z11);
            xbU7b.setTitle(str);
            xbU7b.eLbhX59K(str2);
            xbU7b.setCancelable(z10);
            WindowManager.LayoutParams layoutParamsIvfTYNl = ivfTYNl(xbU7b);
            xbU7b.aXYSYCVY(-3, context.getString(JQAVH.ok_text), new MY3jR(xbU7b));
            if (!z12 || activity.isFinishing() || activity.isDestroyed()) {
                return;
            }
            xbU7b.show();
            if (layoutParamsIvfTYNl != null && xbU7b.getWindow() != null) {
                xbU7b.getWindow().setAttributes(layoutParamsIvfTYNl);
            }
            eszJ2B0a = true;
            xbU7b.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: Lc.LNd998w
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    N1vNRFSd.eszJ2B0a = false;
                }
            });
        }
    }
}
