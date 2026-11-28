package net.one97.paytm.base;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.scannpay.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public interface XbU7b {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static void aXYSYCVY(XbU7b xbU7b, LottieAnimationView loader) {
            Intrinsics.checkNotNullParameter(loader, "loader");
            net.one97.paytm.common.widgets.MY3jR.aXYSYCVY(loader);
        }

        public static void eLbhX59K(XbU7b xbU7b, String str, Function1 callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            if (str == null || str.length() == 0) {
                return;
            }
            callback.invoke(str);
        }

        public static void ivfTYNl(DialogInterface dialogInterface, int i10) {
            if (dialogInterface != null) {
                dialogInterface.dismiss();
            }
        }

        public static void osx7Pl0E(XbU7b xbU7b, LottieAnimationView loader) {
            Intrinsics.checkNotNullParameter(loader, "loader");
            net.one97.paytm.common.widgets.MY3jR.eszJ2B0a(loader);
        }

        public static void zDWsfFRp(XbU7b xbU7b, Context context, String str, String str2, String str3, DialogInterface.OnClickListener onClickListener) {
            Intrinsics.checkNotNullParameter(context, "context");
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setTitle(str);
            builder.setMessage(str2);
            if (str3 != null) {
                builder.setPositiveButton(str3, onClickListener);
            }
            builder.setNegativeButton(context.getString(R.string.cancel), new DialogInterface.OnClickListener() { // from class: net.one97.paytm.base.N1vNRFSd
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    XbU7b.MY3jR.ivfTYNl(dialogInterface, i10);
                }
            });
            builder.show();
        }
    }
}
