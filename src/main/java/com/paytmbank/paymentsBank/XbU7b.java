package com.paytmbank.paymentsBank;

import G8.FtzTzIH2;
import G8.H8UuVVi;
import G8.O0DWnU;
import G8.QLaNltKD;
import android.R;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.KpPYc30;
import com.paytmbank.bankCommon.prefs.BankSharedPrefs;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import com.paytmbank.paymentsBank.utils.PaymentsBankHelper;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000  2\u00060\u0001j\u0002`\u00022\u00020\u0003:\u0001!B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001a\u0010\u0005J\u000f\u0010\u001b\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001b\u0010\u0005J\u000f\u0010\u0019\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u0005R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lcom/paytmbank/paymentsBank/XbU7b;", "Lsd/GU39Hcg;", "Lcom/paytmbank/paymentsBank/pblibalias/BankBaseDialogFragment;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "v", "onClick", "(Landroid/view/View;)V", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "c", "b", "Lcom/paytmbank/paymentsBank/E;", "njNibPNp", "Lcom/paytmbank/paymentsBank/E;", "mBioMetricViewModel", "vo5p9AUA", "MY3jR", "paymentsbank_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class XbU7b extends p562sd.GU39Hcg implements View.OnClickListener {

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public E mBioMetricViewModel;

    /* JADX INFO: renamed from: com.paytmbank.paymentsBank.XbU7b$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final XbU7b eszJ2B0a(String xCode) {
            Intrinsics.checkNotNullParameter(xCode, "xCode");
            Bundle bundle = new Bundle();
            bundle.putString(PaymentBankConstants.BIOMETRIC_XCODE, xCode);
            XbU7b xbU7b = new XbU7b();
            xbU7b.setArguments(bundle);
            return xbU7b;
        }

        public Companion() {
        }
    }

    public final void a(View view) {
        ((TextView) view.findViewById(O0DWnU.btn_enable)).setOnClickListener(this);
        ((TextView) view.findViewById(O0DWnU.tv_do_it_later)).setOnClickListener(this);
    }

    public final void b() {
        Context applicationContext = PaymentsBankHelper.getImplListener().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        BankSharedPrefs.updateBiometricSettings(applicationContext, PaymentBankConstants.BIOMETRIC_SETTING_WILL_DO_IT_LATER);
        if (getActivity() == null) {
            return;
        }
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.mBioMetricViewModel = (E) new KpPYc30(activity).eszJ2B0a(E.class);
    }

    public final void c() {
        String string;
        if (!isAdded() || getActivity() == null) {
            return;
        }
        FragmentActivity activity = getActivity();
        Boolean boolValueOf = activity != null ? Boolean.valueOf(activity.isFinishing()) : null;
        Intrinsics.checkNotNull(boolValueOf);
        if (boolValueOf.booleanValue()) {
            return;
        }
        FragmentActivity activity2 = getActivity();
        Boolean boolValueOf2 = activity2 != null ? Boolean.valueOf(activity2.isDestroyed()) : null;
        Intrinsics.checkNotNull(boolValueOf2);
        if (boolValueOf2.booleanValue()) {
            return;
        }
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString(PaymentBankConstants.BIOMETRIC_XCODE)) != null) {
            G8.MY3jR mY3jR = new G8.MY3jR(string, "Proceed FingerPrint");
            E e10 = this.mBioMetricViewModel;
            if (e10 != null) {
                e10.q621agW(mY3jR);
            }
        }
        H8UuVVi.eszJ2B0a(getActivity(), "biometric_first_setup", "intent_yes", "", "", "/bank/biometric_first_setup", Ac.RFQ3AA8.GTM_VERTICAL_BANK_SAVINGS_ACCOUNT);
        dismiss();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        Integer numValueOf = v10 != null ? Integer.valueOf(v10.getId()) : null;
        int i10 = O0DWnU.tv_do_it_later;
        if (numValueOf != null && numValueOf.intValue() == i10) {
            FtzTzIH2.eszJ2B0a(getActivity(), "biometric_do_it_later ", "biometric passcode", "", "", CJRConstants.APP);
            a();
            return;
        }
        int i11 = O0DWnU.btn_enable;
        if (numValueOf != null && numValueOf.intValue() == i11) {
            FtzTzIH2.eszJ2B0a(getActivity(), "biometric_click_enable ", "biometric passcode", "", "", CJRConstants.APP);
            c();
        }
    }

    @Override // androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        Dialog dialog = new Dialog(activity);
        dialog.requestWindowFeature(1);
        setStyle(1, R.style.Theme.Holo.Dialog.MinWidth);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        dialog.setCanceledOnTouchOutside(false);
        dialog.setCancelable(false);
        return dialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FtzTzIH2.eszJ2B0a(getActivity(), "biometric_popup_load_successful ", "biometric passcode", "", "", CJRConstants.APP);
        return inflater.inflate(QLaNltKD.pb_ask_for_fingerprint_fragment, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        b();
        a(view);
    }

    public final void a() {
        if (!isAdded() || getActivity() == null) {
            return;
        }
        FragmentActivity activity = getActivity();
        Boolean boolValueOf = activity != null ? Boolean.valueOf(activity.isFinishing()) : null;
        Intrinsics.checkNotNull(boolValueOf);
        if (boolValueOf.booleanValue()) {
            return;
        }
        FragmentActivity activity2 = getActivity();
        Boolean boolValueOf2 = activity2 != null ? Boolean.valueOf(activity2.isDestroyed()) : null;
        Intrinsics.checkNotNull(boolValueOf2);
        if (boolValueOf2.booleanValue()) {
            return;
        }
        G8.MY3jR mY3jR = new G8.MY3jR(null, "Will do it later");
        E e10 = this.mBioMetricViewModel;
        if (e10 != null) {
            e10.q621agW(mY3jR);
        }
        H8UuVVi.eszJ2B0a(getActivity(), "biometric_first_setup", "intent_no", "", "", "/bank/biometric_first_setup", Ac.RFQ3AA8.GTM_VERTICAL_BANK_SAVINGS_ACCOUNT);
        dismiss();
    }
}
