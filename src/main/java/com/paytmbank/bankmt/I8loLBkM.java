package com.paytmbank.bankmt;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.paytmbank.bankmt.moneytransfer.customview.BankMtCustomWalletAlertDialog;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class I8loLBkM {
    public BankMtCustomWalletAlertDialog eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        void a();
    }

    public static final void dUI84(MY3jR mY3jR, I8loLBkM i8loLBkM, View view) {
        if (mY3jR != null) {
            mY3jR.a();
        }
        BankMtCustomWalletAlertDialog bankMtCustomWalletAlertDialog = i8loLBkM.eszJ2B0a;
        if (bankMtCustomWalletAlertDialog != null) {
            bankMtCustomWalletAlertDialog.dismiss();
        }
    }

    public static /* synthetic */ BankMtCustomWalletAlertDialog eLbhX59K(I8loLBkM i8loLBkM, Context context, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return i8loLBkM.aXYSYCVY(context, z10);
    }

    public static final void ivfTYNl(DialogInterface.OnCancelListener onCancelListener, DialogInterface dialogInterface) {
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    public static final void oZ7qYn(AAnYcst aAnYcst, I8loLBkM i8loLBkM, View view) {
        if (aAnYcst != null) {
            aAnYcst.a();
        }
        BankMtCustomWalletAlertDialog bankMtCustomWalletAlertDialog = i8loLBkM.eszJ2B0a;
        if (bankMtCustomWalletAlertDialog != null) {
            bankMtCustomWalletAlertDialog.dismiss();
        }
    }

    public static final void osx7Pl0E(DialogInterface.OnDismissListener onDismissListener, DialogInterface dialogInterface) {
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }

    public static final void rjljd6i(RFQ3AA8 rfq3aa8, I8loLBkM i8loLBkM, View view) {
        if (rfq3aa8 != null) {
            rfq3aa8.a();
        }
        BankMtCustomWalletAlertDialog bankMtCustomWalletAlertDialog = i8loLBkM.eszJ2B0a;
        if (bankMtCustomWalletAlertDialog != null) {
            bankMtCustomWalletAlertDialog.dismiss();
        }
    }

    public final BankMtCustomWalletAlertDialog aXYSYCVY(Context context, boolean z10) {
        return new BankMtCustomWalletAlertDialog(context, z10);
    }

    public final WindowManager.LayoutParams eszJ2B0a(Dialog dialog) {
        WindowManager.LayoutParams attributes = null;
        try {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            if (dialog != null) {
                try {
                    Window window = dialog.getWindow();
                    if (window != null) {
                        attributes = window.getAttributes();
                    }
                } catch (Exception unused) {
                    return layoutParams;
                }
            }
            layoutParams.copyFrom(attributes);
            layoutParams.width = -1;
            layoutParams.height = -2;
            return layoutParams;
        } catch (Exception unused2) {
            return null;
        }
    }

    public final void zDWsfFRp(Activity activityContext, String str, String str2, boolean z10, boolean z11, String str3, String str4, String str5, final RFQ3AA8 rfq3aa8, final MY3jR mY3jR, final AAnYcst aAnYcst, final DialogInterface.OnCancelListener onCancelListener, final DialogInterface.OnDismissListener onDismissListener) {
        BankMtCustomWalletAlertDialog bankMtCustomWalletAlertDialog;
        Window window;
        BankMtCustomWalletAlertDialog bankMtCustomWalletAlertDialog2;
        Intrinsics.checkNotNullParameter(activityContext, "activityContext");
        if (activityContext.isFinishing()) {
            return;
        }
        BankMtCustomWalletAlertDialog bankMtCustomWalletAlertDialog3 = this.eszJ2B0a;
        if (bankMtCustomWalletAlertDialog3 != null) {
            try {
                bankMtCustomWalletAlertDialog3.dismiss();
            } catch (Exception unused) {
            } finally {
                this.eszJ2B0a = null;
            }
        }
        BankMtCustomWalletAlertDialog bankMtCustomWalletAlertDialogELbhX59K = eLbhX59K(this, activityContext, false, 2, null);
        this.eszJ2B0a = bankMtCustomWalletAlertDialogELbhX59K;
        if (str == null) {
            if (bankMtCustomWalletAlertDialogELbhX59K != null) {
                bankMtCustomWalletAlertDialogELbhX59K.hideTitle();
            }
        } else if (bankMtCustomWalletAlertDialogELbhX59K != null) {
            bankMtCustomWalletAlertDialogELbhX59K.setTitle(str);
        }
        if (str2 != null && (bankMtCustomWalletAlertDialog2 = this.eszJ2B0a) != null) {
            bankMtCustomWalletAlertDialog2.setMessage(str2);
        }
        BankMtCustomWalletAlertDialog bankMtCustomWalletAlertDialog4 = this.eszJ2B0a;
        if (bankMtCustomWalletAlertDialog4 != null) {
            bankMtCustomWalletAlertDialog4.setCancelable(z10);
        }
        BankMtCustomWalletAlertDialog bankMtCustomWalletAlertDialog5 = this.eszJ2B0a;
        if (bankMtCustomWalletAlertDialog5 != null) {
            bankMtCustomWalletAlertDialog5.setCanceledOnTouchOutside(z10);
        }
        BankMtCustomWalletAlertDialog bankMtCustomWalletAlertDialog6 = this.eszJ2B0a;
        if (bankMtCustomWalletAlertDialog6 != null) {
            bankMtCustomWalletAlertDialog6.setTomatoMode(z11);
        }
        BankMtCustomWalletAlertDialog bankMtCustomWalletAlertDialog7 = this.eszJ2B0a;
        if (bankMtCustomWalletAlertDialog7 != null) {
            bankMtCustomWalletAlertDialog7.setOwnerActivity(activityContext);
        }
        WindowManager.LayoutParams layoutParamsEszJ2B0a = eszJ2B0a(this.eszJ2B0a);
        if (str3 != null) {
            StringsKt.isBlank(str3);
            BankMtCustomWalletAlertDialog bankMtCustomWalletAlertDialog8 = this.eszJ2B0a;
            if (bankMtCustomWalletAlertDialog8 != null) {
                bankMtCustomWalletAlertDialog8.setButton(-1, str3, new View.OnClickListener() { // from class: com.paytmbank.bankmt.MHwrO
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        I8loLBkM.rjljd6i(rfq3aa8, this, view);
                    }
                });
            }
        }
        if (str5 != null) {
            StringsKt.isBlank(str5);
            BankMtCustomWalletAlertDialog bankMtCustomWalletAlertDialog9 = this.eszJ2B0a;
            if (bankMtCustomWalletAlertDialog9 != null) {
                bankMtCustomWalletAlertDialog9.setButton(-2, str5, new View.OnClickListener() { // from class: com.paytmbank.bankmt.DuA2vx
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        I8loLBkM.dUI84(mY3jR, this, view);
                    }
                });
            }
        }
        if (str4 != null) {
            StringsKt.isBlank(str4);
            BankMtCustomWalletAlertDialog bankMtCustomWalletAlertDialog10 = this.eszJ2B0a;
            if (bankMtCustomWalletAlertDialog10 != null) {
                bankMtCustomWalletAlertDialog10.setButton(-3, str4, new View.OnClickListener() { // from class: com.paytmbank.bankmt.ArqY6z
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        I8loLBkM.oZ7qYn(aAnYcst, this, view);
                    }
                });
            }
        }
        BankMtCustomWalletAlertDialog bankMtCustomWalletAlertDialog11 = this.eszJ2B0a;
        if (bankMtCustomWalletAlertDialog11 != null) {
            bankMtCustomWalletAlertDialog11.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.paytmbank.bankmt.ANdw3bYe
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    I8loLBkM.ivfTYNl(onCancelListener, dialogInterface);
                }
            });
        }
        BankMtCustomWalletAlertDialog bankMtCustomWalletAlertDialog12 = this.eszJ2B0a;
        if (bankMtCustomWalletAlertDialog12 != null) {
            bankMtCustomWalletAlertDialog12.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.paytmbank.bankmt.EzDLb
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    I8loLBkM.osx7Pl0E(onDismissListener, dialogInterface);
                }
            });
        }
        BankMtCustomWalletAlertDialog bankMtCustomWalletAlertDialog13 = this.eszJ2B0a;
        if (bankMtCustomWalletAlertDialog13 != null) {
            bankMtCustomWalletAlertDialog13.show();
        }
        if (layoutParamsEszJ2B0a == null || (bankMtCustomWalletAlertDialog = this.eszJ2B0a) == null || (window = bankMtCustomWalletAlertDialog.getWindow()) == null) {
            return;
        }
        window.setAttributes(layoutParamsEszJ2B0a);
    }
}
