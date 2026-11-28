package com.paytmbank.walletnew;

import android.content.Context;
import android.content.DialogInterface;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00060\u0001j\u0002`\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u0005R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/paytmbank/walletnew/LShAu;", "Lcom/paytmbank/walletnew/W8ZYB;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankFragment;", "Lcom/paytmbank/walletnew/TEvGqa;", "<init>", "()V", "Landroid/content/DialogInterface$OnClickListener;", "positiveClickListener", "cancelListener", "", "showNetworkDialog", "(Landroid/content/DialogInterface$OnClickListener;Landroid/content/DialogInterface$OnClickListener;)V", "onDestroyView", "Landroidx/appcompat/app/AAnYcst;", "alertDialog", "Landroidx/appcompat/app/AAnYcst;", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class LShAu extends W8ZYB implements TEvGqa {
    private androidx.appcompat.app.AAnYcst alertDialog;

    public static /* synthetic */ void showNetworkDialog$default(LShAu lShAu, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showNetworkDialog");
        }
        if ((i10 & 2) != 0) {
            onClickListener2 = null;
        }
        lShAu.showNetworkDialog(onClickListener, onClickListener2);
    }

    public boolean isAlertDialogVisible(androidx.appcompat.app.AAnYcst aAnYcst) {
        return TEvGqa.MY3jR.osx7Pl0E(this, aAnYcst);
    }

    public boolean isLoaderShowing(LottieAnimationView lottieAnimationView) {
        return TEvGqa.MY3jR.dUI84(this, lottieAnimationView);
    }

    public Object logout(String str, Context context, Continuation<? super DztMZac> continuation) {
        return TEvGqa.MY3jR.aXYSYCVY(this, str, context, continuation);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.alertDialog = null;
    }

    public void showLoader(LottieAnimationView lottieAnimationView, Boolean bool) {
        TEvGqa.MY3jR.ivfTYNl(this, lottieAnimationView, bool);
    }

    public androidx.appcompat.app.AAnYcst showNetworkDialog(Context context, androidx.appcompat.app.AAnYcst aAnYcst, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2) {
        return TEvGqa.MY3jR.eszJ2B0a(this, context, aAnYcst, onClickListener, onClickListener2);
    }

    public final void showNetworkDialog(DialogInterface.OnClickListener positiveClickListener, DialogInterface.OnClickListener cancelListener) {
        Intrinsics.checkNotNullParameter(positiveClickListener, "positiveClickListener");
        Context context = getContext();
        if (context != null) {
            showNetworkDialog(context, this.alertDialog, positiveClickListener, cancelListener);
        }
    }
}
