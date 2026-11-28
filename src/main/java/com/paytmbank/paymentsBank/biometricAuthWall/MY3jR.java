package com.paytmbank.paymentsBank.biometricAuthWall;

import G8.O0DWnU;
import G8.QLaNltKD;
import G8.YcaGN;
import android.R;
import android.app.Dialog;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;
import p562sd.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u00152\u00060\u0001j\u0002`\u0002:\u0001\u0016B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ-\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/paytmbank/paymentsBank/biometricAuthWall/MY3jR;", "Lsd/GU39Hcg;", "Lcom/paytmbank/paymentsBank/pblibalias/BankBaseDialogFragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "njNibPNp", "MY3jR", "paymentsbank_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MY3jR extends GU39Hcg {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.paytmbank.paymentsBank.biometricAuthWall.MY3jR$MY3jR, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MY3jR eszJ2B0a() {
            return new MY3jR();
        }

        public Companion() {
        }
    }

    public static final void fNlKEW8(MY3jR mY3jR, View view) {
        if (!mY3jR.isAdded() || mY3jR.getActivity() == null) {
            return;
        }
        FragmentActivity activity = mY3jR.getActivity();
        Boolean boolValueOf = activity != null ? Boolean.valueOf(activity.isFinishing()) : null;
        Intrinsics.checkNotNull(boolValueOf);
        if (boolValueOf.booleanValue()) {
            return;
        }
        FragmentActivity activity2 = mY3jR.getActivity();
        Boolean boolValueOf2 = activity2 != null ? Boolean.valueOf(activity2.isDestroyed()) : null;
        Intrinsics.checkNotNull(boolValueOf2);
        if (boolValueOf2.booleanValue()) {
            return;
        }
        mY3jR.startActivity(new Intent("android.settings.SECURITY_SETTINGS"));
        mY3jR.dismiss();
    }

    public static final void k1LND7E1(MY3jR mY3jR, View view) {
        if (!mY3jR.isAdded() || mY3jR.getActivity() == null) {
            return;
        }
        FragmentActivity activity = mY3jR.getActivity();
        Boolean boolValueOf = activity != null ? Boolean.valueOf(activity.isFinishing()) : null;
        Intrinsics.checkNotNull(boolValueOf);
        if (boolValueOf.booleanValue()) {
            return;
        }
        FragmentActivity activity2 = mY3jR.getActivity();
        Boolean boolValueOf2 = activity2 != null ? Boolean.valueOf(activity2.isDestroyed()) : null;
        Intrinsics.checkNotNull(boolValueOf2);
        if (boolValueOf2.booleanValue()) {
            return;
        }
        mY3jR.dismiss();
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
        return inflater.inflate(QLaNltKD.pb_ask_for_fingerprint_fragment, container, true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ((ImageView) view.findViewById(O0DWnU.iv_finger)).setVisibility(8);
        ((TextView) view.findViewById(O0DWnU.tv1)).setText(getString(YcaGN.pb_paytm_bank_authentication));
        ((TextView) view.findViewById(O0DWnU.tv2)).setText(getString(YcaGN.pb_please_enable_fingerprint_in));
        TextView textView = (TextView) view.findViewById(O0DWnU.btn_enable);
        textView.setText(getString(YcaGN.pb_go_to_settings));
        textView.setOnClickListener(new View.OnClickListener() { // from class: I8.XbU7b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                com.paytmbank.paymentsBank.biometricAuthWall.MY3jR.fNlKEW8(this.njNibPNp, view2);
            }
        });
        ((TextView) view.findViewById(O0DWnU.tv_do_it_later)).setOnClickListener(new View.OnClickListener() { // from class: I8.W7Cnq5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                com.paytmbank.paymentsBank.biometricAuthWall.MY3jR.k1LND7E1(this.njNibPNp, view2);
            }
        });
    }
}
