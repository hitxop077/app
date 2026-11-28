package com.paytm.android.ebd.view;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Toast;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H$¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0012\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010,\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lcom/paytm/android/ebd/view/XbU7b;", "Lsd/HicDZW;", "<init>", "()V", "", "inject", "Landroid/content/Context;", "baseContext", "onAttach", "(Landroid/content/Context;)V", "Lcom/paytm/android/ebd/utils/MY3jR;", AddMoneyConstants.THIRD_PARTY_ERROR, "lF33E", "(Lcom/paytm/android/ebd/utils/MY3jR;)V", "context", "", "title", "message", "wPmIc", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/app/Dialog;", "dialog", "Landroid/view/WindowManager$LayoutParams;", "k1LND7E1", "(Landroid/app/Dialog;)Landroid/view/WindowManager$LayoutParams;", "", "njNibPNp", "Z", "isDialogShowing", "Landroidx/lifecycle/KpPYc30$RFQ3AA8;", "vo5p9AUA", "Landroidx/lifecycle/KpPYc30$RFQ3AA8;", "mEx3H", "()Landroidx/lifecycle/KpPYc30$RFQ3AA8;", "setViewModelFactory", "(Landroidx/lifecycle/KpPYc30$RFQ3AA8;)V", "viewModelFactory", "LO3/RFQ3AA8;", "gmzPK", "LO3/RFQ3AA8;", "fNlKEW8", "()LO3/RFQ3AA8;", "setCommunicator", "(LO3/RFQ3AA8;)V", "communicator", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class XbU7b extends p562sd.HicDZW {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public O3.RFQ3AA8 communicator;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public boolean isDialogShowing;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public androidx.lifecycle.KpPYc30.RFQ3AA8 viewModelFactory;

    public static final void dxmdhl6(XbU7b xbU7b, Lc.XbU7b xbU7b2, View view) {
        xbU7b.getClass();
        xbU7b2.cancel();
        xbU7b.isDialogShowing = false;
    }

    public static final void oXxpXY(XbU7b xbU7b, DialogInterface dialogInterface) {
        xbU7b.isDialogShowing = false;
    }

    public final O3.RFQ3AA8 fNlKEW8() {
        O3.RFQ3AA8 rfq3aa8 = this.communicator;
        if (rfq3aa8 != null) {
            return rfq3aa8;
        }
        Intrinsics.throwUninitializedPropertyAccessException("communicator");
        return null;
    }

    public abstract void inject();

    public final WindowManager.LayoutParams k1LND7E1(Dialog dialog) {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            Window window = dialog.getWindow();
            layoutParams.copyFrom(window != null ? window.getAttributes() : null);
            layoutParams.width = -1;
            layoutParams.height = -2;
            objM429constructorimpl = Result.m429constructorimpl(layoutParams);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        return (WindowManager.LayoutParams) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
    }

    public void lF33E(com.paytm.android.ebd.utils.MY3jR error) {
        String str;
        if (error == null || (str = error.getmErrorCode()) == null) {
            str = "";
        }
        if (TextUtils.isEmpty(str) || !Intrinsics.areEqual(p497q7.SFMiYa.NETWORK_ERROR_CODE, str)) {
            Toast.makeText(getContext(), p760z3.VI3TfJlk.upi_some_went_wrong, 1).show();
        } else {
            wPmIc(getContext(), getResources().getString(p760z3.VI3TfJlk.no_connection), getResources().getString(p760z3.VI3TfJlk.no_internet));
        }
    }

    public final androidx.lifecycle.KpPYc30.RFQ3AA8 mEx3H() {
        androidx.lifecycle.KpPYc30.RFQ3AA8 rfq3aa8 = this.viewModelFactory;
        if (rfq3aa8 != null) {
            return rfq3aa8;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context baseContext) {
        Intrinsics.checkNotNullParameter(baseContext, "baseContext");
        try {
            baseContext = p760z3.RFQ3AA8.eszJ2B0a().oyaOvpOs().zPJpxWz(baseContext);
        } catch (Exception unused) {
        }
        super.onAttach(baseContext);
        p760z3.AAnYcst.zDWsfFRp.eLbhX59K(baseContext);
        inject();
    }

    public final void wPmIc(Context context, String title, String message) {
        Window window;
        if (!(context instanceof Activity) || this.isDialogShowing) {
            return;
        }
        Activity activity = (Activity) context;
        if (activity.isFinishing()) {
            return;
        }
        final Lc.XbU7b xbU7b = new Lc.XbU7b(context);
        xbU7b.zDWsfFRp(false);
        xbU7b.setTitle(title);
        xbU7b.eLbhX59K(message);
        xbU7b.setCancelable(false);
        xbU7b.setOwnerActivity(activity);
        WindowManager.LayoutParams layoutParamsK1LND7E1 = k1LND7E1(xbU7b);
        xbU7b.aXYSYCVY(-3, activity.getString(p760z3.VI3TfJlk.f4195ok), new View.OnClickListener() { // from class: com.paytm.android.ebd.view.LNd998w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                XbU7b.dxmdhl6(this.njNibPNp, xbU7b, view);
            }
        });
        xbU7b.show();
        if (layoutParamsK1LND7E1 != null && xbU7b.getWindow() != null && (window = xbU7b.getWindow()) != null) {
            window.setAttributes(layoutParamsK1LND7E1);
        }
        this.isDialogShowing = true;
        xbU7b.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.paytm.android.ebd.view.N1vNRFSd
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                XbU7b.oXxpXY(this.njNibPNp, dialogInterface);
            }
        });
    }
}
