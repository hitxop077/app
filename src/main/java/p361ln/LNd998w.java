package p361ln;

import M7.U080F;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.bottomsheet.RFQ3AA8;
import com.paytm.utility.imagelib.VVpVRy;
import java.io.Serializable;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.smssdk.W7Cnq5;
import net.one97.paytm.smssdk.XbU7b;
import net.one97.paytm.smssdk.common.SmsSdkUtils;
import p320kd.AAnYcst;
import p482pn.ConsentMetaData;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class LNd998w extends RFQ3AA8 implements View.OnClickListener {
    public AppCompatImageView dNE3s;
    public AppCompatButton fdmP9GD;
    public int gmzPK;
    public ConsentMetaData i2VlO;
    public final net.one97.paytm.smssdk.consent.LNd998w njNibPNp;
    public AppCompatTextView pz7TsV;
    public final String vo5p9AUA;
    public AppCompatImageView vskcqLTQ;
    public LottieAnimationView xINpNt2d;
    public AppCompatTextView zYD7SXW6;

    public LNd998w(net.one97.paytm.smssdk.consent.LNd998w listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.njNibPNp = listener;
        this.vo5p9AUA = N1vNRFSd.class.getName();
        this.gmzPK = 5001;
    }

    private final void setData() {
        if (getContext() != null) {
            AppCompatTextView appCompatTextView = this.zYD7SXW6;
            if (appCompatTextView != null) {
                appCompatTextView.setText(zECWbFJ().getSeekTitle());
            }
            AppCompatTextView appCompatTextView2 = this.pz7TsV;
            if (appCompatTextView2 != null) {
                appCompatTextView2.setText(zECWbFJ().getSeekDescription());
            }
            AppCompatButton appCompatButton = this.fdmP9GD;
            if (appCompatButton != null) {
                appCompatButton.setText(zECWbFJ().getSeekButtonText());
            }
            AppCompatImageView appCompatImageView = this.dNE3s;
            if (appCompatImageView != null) {
                VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(contextRequireContext), zECWbFJ().getSeekImageUrl(), null, 2, null).oZ7qYn(), appCompatImageView, null, 2, null);
            }
        }
    }

    private final void xdu68() {
        AppCompatButton appCompatButton = this.fdmP9GD;
        if (appCompatButton != null) {
            appCompatButton.setOnClickListener(this);
        }
        AppCompatImageView appCompatImageView = this.vskcqLTQ;
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(this);
        }
    }

    public final void bPMWP() {
        dxmdhl6();
    }

    public final void cHqesYC() {
        AppCompatButton appCompatButton = this.fdmP9GD;
        if (appCompatButton != null) {
            appCompatButton.setEnabled(false);
        }
        try {
            y2LsG(this.xINpNt2d);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.fragment.app.VVpVRy
    public void dismiss() {
        super.dismiss();
    }

    public final void dxmdhl6() {
        if (getContext() != null) {
            SmsSdkUtils.Companion companion = SmsSdkUtils.eszJ2B0a;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            if (companion.eLbhX59K(fragmentActivityRequireActivity, "android.permission.READ_SMS")) {
                oTNo2();
                return;
            }
            if (shouldShowRequestPermissionRationale("android.permission.READ_SMS")) {
                requestPermissions(new String[]{"android.permission.READ_SMS"}, this.gmzPK);
                return;
            }
            net.one97.paytm.smssdk.common.MY3jR.C2013MY3jR c2013MY3jR = net.one97.paytm.smssdk.common.MY3jR.eszJ2B0a;
            FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
            if (!c2013MY3jR.eszJ2B0a(fragmentActivityRequireActivity2).qLLw0g("sms_permission_never_ask", false, false)) {
                requestPermissions(new String[]{"android.permission.READ_SMS"}, this.gmzPK);
                return;
            }
            FragmentActivity fragmentActivityRequireActivity3 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity3, "requireActivity(...)");
            companion.osx7Pl0E(fragmentActivityRequireActivity3);
        }
    }

    public void eKMa02P(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.fdmP9GD = (AppCompatButton) view.findViewById(net.one97.paytm.smssdk.LNd998w.enable_reminder_bt);
        this.zYD7SXW6 = (AppCompatTextView) view.findViewById(net.one97.paytm.smssdk.LNd998w.title_tv);
        this.pz7TsV = (AppCompatTextView) view.findViewById(net.one97.paytm.smssdk.LNd998w.description_tv);
        this.vskcqLTQ = (AppCompatImageView) view.findViewById(net.one97.paytm.smssdk.LNd998w.dialog_cancel_iv);
        this.xINpNt2d = (LottieAnimationView) view.findViewById(net.one97.paytm.smssdk.LNd998w.loading_three_dots_view);
        this.dNE3s = (AppCompatImageView) view.findViewById(net.one97.paytm.smssdk.LNd998w.consent_type_iv);
    }

    public final void eYV4OT(ConsentMetaData consentMetaData) {
        Intrinsics.checkNotNullParameter(consentMetaData, "<set-?>");
        this.i2VlO = consentMetaData;
    }

    @Override // androidx.fragment.app.VVpVRy
    public int getTheme() {
        return W7Cnq5.CommonConsentDialogBottomSheet;
    }

    public final void k5jtefQd(LottieAnimationView lottieAnimationView) {
        if (lottieAnimationView != null) {
            lottieAnimationView.cancelAnimation();
            lottieAnimationView.setVisibility(8);
        }
    }

    public final void kizXFy() {
        for (Object obj : CollectionsKt.listOf(this.fdmP9GD, this.zYD7SXW6, this.pz7TsV, this.dNE3s)) {
            if (obj instanceof View) {
                SmsSdkUtils.eszJ2B0a.mK94T((View) obj);
            }
        }
    }

    public final void nZA6mbkU() {
        this.njNibPNp.aXYSYCVY(false, -2, "FAILURE", null, null);
    }

    public void ncaY0ovd() {
        FragmentActivity activity;
        dismiss();
        if (!zECWbFJ().getAckDisplay() || (activity = getActivity()) == null) {
            return;
        }
        p361ln.MY3jR.INSTANCE.eszJ2B0a(activity, zECWbFJ());
    }

    public final AppCompatButton oBgel() {
        return this.fdmP9GD;
    }

    public void oTNo2() {
        Context context = getContext();
        if (context != null) {
            if (!Lx1jI.eGN7m5(getContext())) {
                Toast.makeText(getContext(), XbU7b.text_consent_no_internet_desc, 0).show();
                return;
            }
            Objects.toString(Thread.currentThread());
            cHqesYC();
            String consentKey = zECWbFJ().getConsentKey();
            if (consentKey != null) {
                net.one97.paytm.smssdk.consent.RFQ3AA8.eszJ2B0a.rtsRj(context, true, consentKey, true, tGEOvI2());
            }
        }
    }

    public final AppCompatImageView oXxpXY() {
        return this.vskcqLTQ;
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        nZA6mbkU();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i10 = net.one97.paytm.smssdk.LNd998w.enable_reminder_bt;
        if (numValueOf == null || numValueOf.intValue() != i10) {
            int i11 = net.one97.paytm.smssdk.LNd998w.dialog_cancel_iv;
            if (numValueOf != null && numValueOf.intValue() == i11) {
                sxFvHXY();
                dismiss();
                nZA6mbkU();
                return;
            }
            return;
        }
        Context context = getContext();
        if (context != null) {
            SmsSdkUtils.eszJ2B0a.eLbhX59K(context, "android.permission.READ_SMS");
            zECWbFJ().getConsentKey();
            net.one97.paytm.smssdk.consent.RFQ3AA8 rfq3aa8 = net.one97.paytm.smssdk.consent.RFQ3AA8.eszJ2B0a;
            String consentKey = zECWbFJ().getConsentKey();
            if (consentKey == null) {
                consentKey = "";
            }
            rfq3aa8.eLbhX59K(consentKey);
            bPMWP();
        }
        awwDYus();
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            Serializable serializable = arguments.getSerializable("key_extra_sms_consent_meta");
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type net.one97.paytm.smssdk.model.ConsentMetaData");
            eYV4OT((ConsentMetaData) serializable);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(yhZm6(), viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        p056bn.RFQ3AA8.njNibPNp.eszJ2B0a(EventType.SMS_CONSENT_DISMISS, new AAnYcst(net.one97.paytm.smssdk.consent.RFQ3AA8.eszJ2B0a.eLbhX59K("ocl.permission.universal.sms_read_consent")));
        U080F.eszJ2B0a.n84TFkA9();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i10, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        if (i10 == this.gmzPK) {
            if (!(grantResults.length == 0) && grantResults[0] == 0) {
                oTNo2();
                return;
            }
            if (!shouldShowRequestPermissionRationale("android.permission.READ_SMS")) {
                net.one97.paytm.smssdk.common.MY3jR.C2013MY3jR c2013MY3jR = net.one97.paytm.smssdk.common.MY3jR.eszJ2B0a;
                FragmentActivity fragmentActivityRequireActivity = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                c2013MY3jR.eszJ2B0a(fragmentActivityRequireActivity).eImdmIyv("sms_permission_never_ask", true, false);
            }
            dismiss();
            nZA6mbkU();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        eKMa02P(view);
        xdu68();
        setData();
        Dialog dialog = getDialog();
        if (dialog != null) {
            SmsSdkUtils.eszJ2B0a.oZ7qYn(dialog);
        }
    }

    public final void rVUZ0kT() {
        AppCompatButton appCompatButton = this.fdmP9GD;
        if (appCompatButton != null) {
            appCompatButton.setEnabled(true);
        }
        try {
            k5jtefQd(this.xINpNt2d);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public net.one97.paytm.smssdk.consent.LNd998w tGEOvI2() {
        return new MY3jR();
    }

    public final void y2LsG(LottieAnimationView lottieAnimationView) {
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.setAnimation("Payments-Loader.json");
            lottieAnimationView.loop(true);
            lottieAnimationView.playAnimation();
        }
    }

    public abstract int yhZm6();

    public final ConsentMetaData zECWbFJ() {
        ConsentMetaData consentMetaData = this.i2VlO;
        if (consentMetaData != null) {
            return consentMetaData;
        }
        Intrinsics.throwUninitializedPropertyAccessException("consentMetaData");
        return null;
    }

    public final AppCompatTextView zQo6G() {
        return this.pz7TsV;
    }

    public void awwDYus() {
    }

    public void sxFvHXY() {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements net.one97.paytm.smssdk.consent.LNd998w {
        public MY3jR() {
        }

        @Override // net.one97.paytm.smssdk.consent.LNd998w
        public void aXYSYCVY(boolean z10, int i10, String str, String str2, String str3) {
            String unused = LNd998w.this.vo5p9AUA;
            if (LNd998w.this.getContext() == null || !LNd998w.this.isVisible()) {
                return;
            }
            LNd998w.this.rVUZ0kT();
            String unused2 = LNd998w.this.vo5p9AUA;
            LNd998w.this.njNibPNp.aXYSYCVY(z10, i10, str, str2, str3);
            if (z10) {
                LNd998w.this.ncaY0ovd();
            } else {
                Toast.makeText(LNd998w.this.getActivity(), XbU7b.common_consent_something_went_wrong, 0).show();
            }
        }

        @Override // net.one97.paytm.smssdk.consent.LNd998w
        public void eszJ2B0a(Map map, int i10, String str, String str2, String str3) {
        }
    }
}
