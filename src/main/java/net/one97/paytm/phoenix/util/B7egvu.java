package net.one97.paytm.phoenix.util;

import android.app.Activity;
import android.content.DialogInterface;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.data.AlertDialogDetails;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class B7egvu {
    public static final void dUI84(AlertDialogDetails alertDialogDetails, Activity activity, DialogInterface dialogInterface, int i10) {
        alertDialogDetails.getPositiveButtonAction().invoke();
        Si.MY3jR.eLbhX59K(dialogInterface, activity);
    }

    public static final void ivfTYNl(final Activity activity, final AlertDialogDetails alertDialogDetails) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(alertDialogDetails, "alertDialogDetails");
        if (zDWsfFRp(activity)) {
            androidx.appcompat.app.AAnYcst.MY3jR mY3jR = new androidx.appcompat.app.AAnYcst.MY3jR(activity, Uc.AAnYcst.eszJ2B0a(activity));
            mY3jR.osx7Pl0E(alertDialogDetails.getMessage());
            mY3jR.aXYSYCVY(alertDialogDetails.isCancelable());
            mY3jR.rjljd6i(new DialogInterface.OnDismissListener() { // from class: net.one97.paytm.phoenix.util.VX4rr
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    B7egvu.osx7Pl0E(alertDialogDetails, dialogInterface);
                }
            });
            if (alertDialogDetails.getPositiveButtonEnabled()) {
                mY3jR.qLLw0g(alertDialogDetails.getPositiveButtonText(), new DialogInterface.OnClickListener() { // from class: net.one97.paytm.phoenix.util.ZnYtB8l
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i10) {
                        B7egvu.dUI84(alertDialogDetails, activity, dialogInterface, i10);
                    }
                });
            }
            if (alertDialogDetails.getNegativeButtonEnabled()) {
                mY3jR.dUI84(alertDialogDetails.getNegativeButtonText(), new DialogInterface.OnClickListener() { // from class: net.one97.paytm.phoenix.util.DrXCNOo9
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i10) {
                        B7egvu.oZ7qYn(alertDialogDetails, activity, dialogInterface, i10);
                    }
                });
            }
            androidx.appcompat.app.AAnYcst aAnYcstCreate = mY3jR.create();
            Intrinsics.checkNotNullExpressionValue(aAnYcstCreate, "create(...)");
            if (StringsKt.isBlank(alertDialogDetails.getTitle())) {
                aAnYcstCreate.requestWindowFeature(1);
            } else {
                aAnYcstCreate.setTitle(alertDialogDetails.getTitle());
            }
            aAnYcstCreate.show();
        }
    }

    public static final void oZ7qYn(AlertDialogDetails alertDialogDetails, Activity activity, DialogInterface dialogInterface, int i10) {
        alertDialogDetails.getNegativeButtonAction().invoke();
        Si.MY3jR.eLbhX59K(dialogInterface, activity);
    }

    public static final void osx7Pl0E(AlertDialogDetails alertDialogDetails, DialogInterface dialogInterface) {
        alertDialogDetails.getDismissAction().invoke();
    }

    public static final boolean zDWsfFRp(Activity activity) {
        return (activity == null || activity.isFinishing() || activity.isDestroyed()) ? false : true;
    }
}
