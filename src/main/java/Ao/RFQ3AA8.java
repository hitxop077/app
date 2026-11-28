package Ao;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextPaint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.core.view.PxxW8Q1;
import androidx.core.view.ZIAa4n;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.RkdvoZ;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.utils.VVpVRy;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.upi.Gyx10a;
import net.one97.paytm.upi.SFMiYa;
import net.one97.paytm.upi.databinding.CancelPaymentBottomSheetBinding;
import net.one97.storefront.utils.SFConstants;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\u0005J+\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\u0005J\u000f\u0010\u001d\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u0005J\u001a\u0010 \u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0096\u0001¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0006H\u0002¢\u0006\u0004\b&\u0010\u0005R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\u001a\u00100\u001a\u00020+8\u0006X\u0086D¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0018\u00103\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u00064"}, d2 = {"LAo/RFQ3AA8;", "LDo/AAnYcst;", "LAo/MY3jR;", "", "<init>", "()V", "", "zECWbFJ", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "onStart", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "wPmIc", "()I", "z8FYmQ", "pShAnnp", "Landroid/app/Activity;", "activity", "tGEOvI2", "(Landroid/app/Activity;)V", "Landroid/view/Window;", "window", "yhZm6", "(Landroid/view/Window;)V", "oBgel", "Lnet/one97/paytm/upi/databinding/CancelPaymentBottomSheetBinding;", "vo5p9AUA", "Lnet/one97/paytm/upi/databinding/CancelPaymentBottomSheetBinding;", "binding", "", "gmzPK", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", RkpDetection.RKP_TAG, "zYD7SXW6", "LAo/MY3jR;", "cancelPaymentClickListener", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RFQ3AA8 extends Do.AAnYcst implements MY3jR {

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public CancelPaymentBottomSheetBinding binding;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public MY3jR cancelPaymentClickListener;
    public final /* synthetic */ Qn.MY3jR njNibPNp = new Qn.MY3jR();

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final String TAG = "CancelPaymentConfirmationFragment";

    private final void zECWbFJ() {
        if (getActivity() != null) {
            FragmentActivity activity = getActivity();
            Boolean boolValueOf = activity != null ? Boolean.valueOf(activity.isFinishing()) : null;
            Intrinsics.checkNotNull(boolValueOf);
            if (boolValueOf.booleanValue()) {
                return;
            }
            dismissAllowingStateLoss();
        }
    }

    public static final void zQo6G(RFQ3AA8 rfq3aa8) {
        CancelPaymentBottomSheetBinding cancelPaymentBottomSheetBinding = rfq3aa8.binding;
        CancelPaymentBottomSheetBinding cancelPaymentBottomSheetBinding2 = null;
        if (cancelPaymentBottomSheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            cancelPaymentBottomSheetBinding = null;
        }
        TextPaint paint = cancelPaymentBottomSheetBinding.pay.getPaint();
        CancelPaymentBottomSheetBinding cancelPaymentBottomSheetBinding3 = rfq3aa8.binding;
        if (cancelPaymentBottomSheetBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            cancelPaymentBottomSheetBinding3 = null;
        }
        int iMeasureText = (int) paint.measureText(cancelPaymentBottomSheetBinding3.pay.getText().toString());
        CancelPaymentBottomSheetBinding cancelPaymentBottomSheetBinding4 = rfq3aa8.binding;
        if (cancelPaymentBottomSheetBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            cancelPaymentBottomSheetBinding4 = null;
        }
        View underline = cancelPaymentBottomSheetBinding4.underline;
        Intrinsics.checkNotNullExpressionValue(underline, "underline");
        ZKBAd.osx7Pl0E(underline);
        CancelPaymentBottomSheetBinding cancelPaymentBottomSheetBinding5 = rfq3aa8.binding;
        if (cancelPaymentBottomSheetBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            cancelPaymentBottomSheetBinding5 = null;
        }
        cancelPaymentBottomSheetBinding5.underline.getLayoutParams().width = iMeasureText;
        CancelPaymentBottomSheetBinding cancelPaymentBottomSheetBinding6 = rfq3aa8.binding;
        if (cancelPaymentBottomSheetBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            cancelPaymentBottomSheetBinding2 = cancelPaymentBottomSheetBinding6;
        }
        cancelPaymentBottomSheetBinding2.underline.requestLayout();
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final void oBgel() {
        zECWbFJ();
        tGEOvI2(getActivity());
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        RkdvoZ parentFragment = getParentFragment();
        this.cancelPaymentClickListener = parentFragment instanceof MY3jR ? (MY3jR) parentFragment : null;
    }

    @Override // Do.AAnYcst, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Boolean boolAkPTh9t = p497q7.LNd998w.akPTh9t();
            Intrinsics.checkNotNullExpressionValue(boolAkPTh9t, "isDarkModeEnabled(...)");
            Uc.AAnYcst.qLLw0g(activity, boolAkPTh9t.booleanValue());
        }
        CancelPaymentBottomSheetBinding cancelPaymentBottomSheetBindingInflate = CancelPaymentBottomSheetBinding.inflate(getLayoutInflater(), container, false);
        this.binding = cancelPaymentBottomSheetBindingInflate;
        CancelPaymentBottomSheetBinding cancelPaymentBottomSheetBinding = null;
        if (cancelPaymentBottomSheetBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            cancelPaymentBottomSheetBindingInflate = null;
        }
        cancelPaymentBottomSheetBindingInflate.setListener(this);
        CancelPaymentBottomSheetBinding cancelPaymentBottomSheetBinding2 = this.binding;
        if (cancelPaymentBottomSheetBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            cancelPaymentBottomSheetBinding = cancelPaymentBottomSheetBinding2;
        }
        View root = cancelPaymentBottomSheetBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        yhZm6(window);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        CancelPaymentBottomSheetBinding cancelPaymentBottomSheetBinding = null;
        String string = arguments != null ? arguments.getString("amount") : null;
        if (string == null || string.length() == 0) {
            CancelPaymentBottomSheetBinding cancelPaymentBottomSheetBinding2 = this.binding;
            if (cancelPaymentBottomSheetBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                cancelPaymentBottomSheetBinding2 = null;
            }
            View underline = cancelPaymentBottomSheetBinding2.underline;
            Intrinsics.checkNotNullExpressionValue(underline, "underline");
            ZKBAd.eszJ2B0a(underline);
            CancelPaymentBottomSheetBinding cancelPaymentBottomSheetBinding3 = this.binding;
            if (cancelPaymentBottomSheetBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                cancelPaymentBottomSheetBinding = cancelPaymentBottomSheetBinding3;
            }
            TextView pay = cancelPaymentBottomSheetBinding.pay;
            Intrinsics.checkNotNullExpressionValue(pay, "pay");
            ZKBAd.eszJ2B0a(pay);
            return;
        }
        String string2 = getString(Gyx10a.pay_intent, VVpVRy.ceTXybVl(string));
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        CancelPaymentBottomSheetBinding cancelPaymentBottomSheetBinding4 = this.binding;
        if (cancelPaymentBottomSheetBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            cancelPaymentBottomSheetBinding4 = null;
        }
        cancelPaymentBottomSheetBinding4.pay.setText(string2);
        CancelPaymentBottomSheetBinding cancelPaymentBottomSheetBinding5 = this.binding;
        if (cancelPaymentBottomSheetBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            cancelPaymentBottomSheetBinding5 = null;
        }
        TextView pay2 = cancelPaymentBottomSheetBinding5.pay;
        Intrinsics.checkNotNullExpressionValue(pay2, "pay");
        ZKBAd.osx7Pl0E(pay2);
        CancelPaymentBottomSheetBinding cancelPaymentBottomSheetBinding6 = this.binding;
        if (cancelPaymentBottomSheetBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            cancelPaymentBottomSheetBinding = cancelPaymentBottomSheetBinding6;
        }
        cancelPaymentBottomSheetBinding.pay.post(new Runnable() { // from class: Ao.AAnYcst
            @Override // java.lang.Runnable
            public final void run() {
                RFQ3AA8.zQo6G(this.njNibPNp);
            }
        });
    }

    @Override // Ao.MY3jR
    public void pShAnnp() {
        MY3jR mY3jR = this.cancelPaymentClickListener;
        if (mY3jR != null) {
            mY3jR.pShAnnp();
        }
        dismiss();
    }

    public void tGEOvI2(Activity activity) {
        this.njNibPNp.eLbhX59K(activity);
    }

    @Override // Do.AAnYcst
    public int wPmIc() {
        return SFMiYa.cancel_payment_bottom_sheet;
    }

    public final void yhZm6(Window window) {
        ZIAa4n.eLbhX59K(window, false);
        PxxW8Q1 pxxW8Q1AXYSYCVY = ZIAa4n.aXYSYCVY(window, window.getDecorView());
        Intrinsics.checkNotNullExpressionValue(pxxW8Q1AXYSYCVY, "getInsetsController(...)");
        pxxW8Q1AXYSYCVY.zDWsfFRp(!p497q7.LNd998w.akPTh9t().booleanValue());
    }

    @Override // Ao.MY3jR
    public void z8FYmQ() {
        MY3jR mY3jR = this.cancelPaymentClickListener;
        if (mY3jR != null) {
            mY3jR.z8FYmQ();
        }
        oBgel();
    }
}
