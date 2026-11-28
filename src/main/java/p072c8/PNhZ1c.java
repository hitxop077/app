package p072c8;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.paytmbank.contactDiscovery.utils.BankContactCustomWalletAlertDialog;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class PNhZ1c {
    public BankContactCustomWalletAlertDialog eszJ2B0a;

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

    public static final void dUI84(MY3jR mY3jR, PNhZ1c pNhZ1c, View view) {
        if (mY3jR != null) {
            mY3jR.a();
        }
        BankContactCustomWalletAlertDialog bankContactCustomWalletAlertDialog = pNhZ1c.eszJ2B0a;
        if (bankContactCustomWalletAlertDialog != null) {
            bankContactCustomWalletAlertDialog.dismiss();
        }
    }

    public static /* synthetic */ BankContactCustomWalletAlertDialog eLbhX59K(PNhZ1c pNhZ1c, Context context, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return pNhZ1c.aXYSYCVY(context, z10);
    }

    public static final void ivfTYNl(DialogInterface.OnCancelListener onCancelListener, DialogInterface dialogInterface) {
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    public static final void oZ7qYn(AAnYcst aAnYcst, PNhZ1c pNhZ1c, View view) {
        if (aAnYcst != null) {
            aAnYcst.a();
        }
        BankContactCustomWalletAlertDialog bankContactCustomWalletAlertDialog = pNhZ1c.eszJ2B0a;
        if (bankContactCustomWalletAlertDialog != null) {
            bankContactCustomWalletAlertDialog.dismiss();
        }
    }

    public static final void osx7Pl0E(DialogInterface.OnDismissListener onDismissListener, DialogInterface dialogInterface) {
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }

    public static final void rjljd6i(RFQ3AA8 rfq3aa8, PNhZ1c pNhZ1c, View view) {
        if (rfq3aa8 != null) {
            rfq3aa8.a();
        }
        BankContactCustomWalletAlertDialog bankContactCustomWalletAlertDialog = pNhZ1c.eszJ2B0a;
        if (bankContactCustomWalletAlertDialog != null) {
            bankContactCustomWalletAlertDialog.dismiss();
        }
    }

    public final BankContactCustomWalletAlertDialog aXYSYCVY(Context context, boolean z10) {
        return new BankContactCustomWalletAlertDialog(context, z10);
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
        BankContactCustomWalletAlertDialog bankContactCustomWalletAlertDialog;
        Window window;
        BankContactCustomWalletAlertDialog bankContactCustomWalletAlertDialog2;
        Intrinsics.checkNotNullParameter(activityContext, "activityContext");
        if (activityContext.isFinishing()) {
            return;
        }
        BankContactCustomWalletAlertDialog bankContactCustomWalletAlertDialog3 = this.eszJ2B0a;
        if (bankContactCustomWalletAlertDialog3 != null) {
            try {
                bankContactCustomWalletAlertDialog3.dismiss();
            } catch (Exception unused) {
            } finally {
                this.eszJ2B0a = null;
            }
        }
        BankContactCustomWalletAlertDialog bankContactCustomWalletAlertDialogELbhX59K = eLbhX59K(this, activityContext, false, 2, null);
        this.eszJ2B0a = bankContactCustomWalletAlertDialogELbhX59K;
        if (str == null) {
            if (bankContactCustomWalletAlertDialogELbhX59K != null) {
                bankContactCustomWalletAlertDialogELbhX59K.hideTitle();
            }
        } else if (bankContactCustomWalletAlertDialogELbhX59K != null) {
            bankContactCustomWalletAlertDialogELbhX59K.setTitle(str);
        }
        if (str2 != null && (bankContactCustomWalletAlertDialog2 = this.eszJ2B0a) != null) {
            bankContactCustomWalletAlertDialog2.setMessage(str2);
        }
        BankContactCustomWalletAlertDialog bankContactCustomWalletAlertDialog4 = this.eszJ2B0a;
        if (bankContactCustomWalletAlertDialog4 != null) {
            bankContactCustomWalletAlertDialog4.setCancelable(z10);
        }
        BankContactCustomWalletAlertDialog bankContactCustomWalletAlertDialog5 = this.eszJ2B0a;
        if (bankContactCustomWalletAlertDialog5 != null) {
            bankContactCustomWalletAlertDialog5.setCanceledOnTouchOutside(z10);
        }
        BankContactCustomWalletAlertDialog bankContactCustomWalletAlertDialog6 = this.eszJ2B0a;
        if (bankContactCustomWalletAlertDialog6 != null) {
            bankContactCustomWalletAlertDialog6.setTomatoMode(z11);
        }
        BankContactCustomWalletAlertDialog bankContactCustomWalletAlertDialog7 = this.eszJ2B0a;
        if (bankContactCustomWalletAlertDialog7 != null) {
            bankContactCustomWalletAlertDialog7.setOwnerActivity(activityContext);
        }
        WindowManager.LayoutParams layoutParamsEszJ2B0a = eszJ2B0a(this.eszJ2B0a);
        if (str3 != null) {
            StringsKt.isBlank(str3);
            BankContactCustomWalletAlertDialog bankContactCustomWalletAlertDialog8 = this.eszJ2B0a;
            if (bankContactCustomWalletAlertDialog8 != null) {
                bankContactCustomWalletAlertDialog8.setButton(-1, str3, new View.OnClickListener(rfq3aa8, this) { // from class: c8.CuakH3s9
                    public final /* synthetic */ PNhZ1c njNibPNp;

                    {
                        this.njNibPNp = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        PNhZ1c.rjljd6i(null, this.njNibPNp, view);
                    }
                });
            }
        }
        if (str5 != null) {
            StringsKt.isBlank(str5);
            BankContactCustomWalletAlertDialog bankContactCustomWalletAlertDialog9 = this.eszJ2B0a;
            if (bankContactCustomWalletAlertDialog9 != null) {
                bankContactCustomWalletAlertDialog9.setButton(-2, str5, new View.OnClickListener(mY3jR, this) { // from class: c8.IJQvNt
                    public final /* synthetic */ PNhZ1c njNibPNp;

                    {
                        this.njNibPNp = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        PNhZ1c.dUI84(null, this.njNibPNp, view);
                    }
                });
            }
        }
        if (str4 != null) {
            StringsKt.isBlank(str4);
            BankContactCustomWalletAlertDialog bankContactCustomWalletAlertDialog10 = this.eszJ2B0a;
            if (bankContactCustomWalletAlertDialog10 != null) {
                bankContactCustomWalletAlertDialog10.setButton(-3, str4, new View.OnClickListener(aAnYcst, this) { // from class: c8.D4KLUvX
                    public final /* synthetic */ PNhZ1c njNibPNp;

                    {
                        this.njNibPNp = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        PNhZ1c.oZ7qYn(null, this.njNibPNp, view);
                    }
                });
            }
        }
        BankContactCustomWalletAlertDialog bankContactCustomWalletAlertDialog11 = this.eszJ2B0a;
        if (bankContactCustomWalletAlertDialog11 != null) {
            bankContactCustomWalletAlertDialog11.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: c8.KpPYc30
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    PNhZ1c.ivfTYNl(onCancelListener, dialogInterface);
                }
            });
        }
        BankContactCustomWalletAlertDialog bankContactCustomWalletAlertDialog12 = this.eszJ2B0a;
        if (bankContactCustomWalletAlertDialog12 != null) {
            bankContactCustomWalletAlertDialog12.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: c8.FtRxP0tp
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    PNhZ1c.osx7Pl0E(onDismissListener, dialogInterface);
                }
            });
        }
        BankContactCustomWalletAlertDialog bankContactCustomWalletAlertDialog13 = this.eszJ2B0a;
        if (bankContactCustomWalletAlertDialog13 != null) {
            bankContactCustomWalletAlertDialog13.show();
        }
        if (layoutParamsEszJ2B0a == null || (bankContactCustomWalletAlertDialog = this.eszJ2B0a) == null || (window = bankContactCustomWalletAlertDialog.getWindow()) == null) {
            return;
        }
        window.setAttributes(layoutParamsEszJ2B0a);
    }
}
