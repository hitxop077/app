package net.one97.paytm.upi.onboarding.registration.view;

import Yc.XbU7b;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import fc6oya3h.RFQ3AA8;
import hby71.NwCF.cGjUweLtXwkulA;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import net.one97.paytm.homepage.fragment.CP.aOrlEQzSQza;
import net.one97.paytm.pluginupi.common.utils.QLaNltKD;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.upi.Bv3FS;
import net.one97.paytm.upi.Gyx10a;
import net.one97.paytm.upi.HicDZW;
import net.one97.paytm.upi.Lx1jI;
import net.one97.paytm.upi.W7Cnq5;
import net.one97.paytm.upi.databinding.LksRT6;
import net.one97.paytm.upi.onboarding.registration.view.MY3jR;
import net.one97.paytm.upi.transaction.common.SmoothTextView;
import net.one97.storefront.utils.SFConstants;
import p562sd.GU39Hcg;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001>B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\u0003J\u001f\u0010\u0010\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J#\u0010%\u001a\u00020\u00042\b\b\u0002\u0010\"\u001a\u00020!2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u00042\u0006\u0010'\u001a\u00020!H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0004H\u0002¢\u0006\u0004\b*\u0010\u0003J\u0017\u0010,\u001a\u00020\u00042\u0006\u0010+\u001a\u00020!H\u0002¢\u0006\u0004\b,\u0010)R\u0016\u0010/\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00101\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010.R\u0016\u00103\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010.R\u0016\u00106\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u0010:\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010=\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006?"}, d2 = {"Lnet/one97/paytm/upi/onboarding/registration/view/MY3jR;", "Lsd/GU39Hcg;", "<init>", "()V", "", "initViews", "oBgel", "Lnet/one97/paytm/upi/onboarding/registration/view/MY3jR$MY3jR;", "listener", "zECWbFJ", "(Lnet/one97/paytm/upi/onboarding/registration/view/MY3jR$MY3jR;)V", "onStart", "Landroid/app/Dialog;", "dialog", "", "style", "setupDialog", "(Landroid/app/Dialog;I)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", "onDismiss", "(Landroid/content/DialogInterface;)V", "", "apply", "", "name", "tGEOvI2", "(ZLjava/lang/String;)V", "isChecked", "mEx3H", "(Z)V", "wPmIc", "checked", "lF33E", "njNibPNp", "Z", "isFromScanPay", "vo5p9AUA", "isMidScan", "gmzPK", "isFromCollect", "zYD7SXW6", "Ljava/lang/String;", "collectVpa", "Lnet/one97/paytm/upi/databinding/LksRT6;", "xINpNt2d", "Lnet/one97/paytm/upi/databinding/LksRT6;", "dialogUpiSecurityBinding", "fdmP9GD", "Lnet/one97/paytm/upi/onboarding/registration/view/MY3jR$MY3jR;", "callbackListener", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MY3jR extends GU39Hcg {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public InterfaceC2062MY3jR callbackListener;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public boolean isFromCollect;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public boolean isFromScanPay;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public boolean isMidScan;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public LksRT6 dialogUpiSecurityBinding;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String collectVpa = "";

    /* JADX INFO: renamed from: net.one97.paytm.upi.onboarding.registration.view.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC2062MY3jR {
        void onDismiss();
    }

    public static final void dxmdhl6(MY3jR mY3jR, View view) {
        Context applicationContext;
        Context applicationContext2;
        LksRT6 lksRT6 = mY3jR.dialogUpiSecurityBinding;
        if (lksRT6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogUpiSecurityBinding");
            lksRT6 = null;
        }
        boolean z10 = false;
        if (lksRT6.gmzPK.isChecked()) {
            if (mY3jR.isFromScanPay) {
                Context context = mY3jR.getContext();
                if (context != null && (applicationContext = context.getApplicationContext()) != null) {
                    QLaNltKD.eszJ2B0a.aXYSYCVY(applicationContext).eImdmIyv("upi_scan_pay_popup", false, false);
                }
            } else {
                Context context2 = mY3jR.getContext();
                if (context2 != null && (applicationContext2 = context2.getApplicationContext()) != null) {
                    QLaNltKD.eszJ2B0a.aXYSYCVY(applicationContext2).eImdmIyv("upi_security_popup", false, false);
                }
            }
            z10 = true;
        }
        mY3jR.lF33E(z10);
        InterfaceC2062MY3jR interfaceC2062MY3jR = mY3jR.callbackListener;
        if (interfaceC2062MY3jR != null) {
            interfaceC2062MY3jR.onDismiss();
        }
        mY3jR.dismissAllowingStateLoss();
    }

    private final void initViews() {
        String string;
        Context applicationContext;
        LksRT6 lksRT6 = null;
        if (this.isFromScanPay) {
            Context context = getContext();
            if (context != null && (applicationContext = context.getApplicationContext()) != null) {
                String strBsO5Vo = QLaNltKD.eszJ2B0a.aXYSYCVY(applicationContext).bsO5Vo("userName", "", true);
                if (TextUtils.isEmpty(strBsO5Vo)) {
                    LksRT6 lksRT7 = this.dialogUpiSecurityBinding;
                    if (lksRT7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dialogUpiSecurityBinding");
                        lksRT7 = null;
                    }
                    lksRT7.pz7TsV.setText(getString(Gyx10a.upi_scan_pay_empty_header));
                } else {
                    LksRT6 lksRT8 = this.dialogUpiSecurityBinding;
                    if (lksRT8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dialogUpiSecurityBinding");
                        lksRT8 = null;
                    }
                    TextView textView = lksRT8.pz7TsV;
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String string2 = getString(Gyx10a.upi_scan_pay_header);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    String str = String.format(string2, Arrays.copyOf(new Object[]{ZKBAd.dUI84(strBsO5Vo)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    textView.setText(str);
                }
            }
            LksRT6 lksRT9 = this.dialogUpiSecurityBinding;
            if (lksRT9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialogUpiSecurityBinding");
                lksRT9 = null;
            }
            lksRT9.vo5p9AUA.getBackground().setColorFilter(Color.parseColor("#e6faff"), PorterDuff.Mode.SRC_ATOP);
            LksRT6 lksRT10 = this.dialogUpiSecurityBinding;
            if (lksRT10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialogUpiSecurityBinding");
                lksRT10 = null;
            }
            ImageView imageView = lksRT10.xINpNt2d;
            LksRT6 lksRT11 = this.dialogUpiSecurityBinding;
            if (lksRT11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialogUpiSecurityBinding");
                lksRT11 = null;
            }
            imageView.setImageDrawable(RFQ3AA8.osx7Pl0E(lksRT11.xINpNt2d.getContext(), Lx1jI.ic_scan_and_pay_popup_bg));
            Bundle arguments = getArguments();
            if (arguments == null || (string = arguments.getString("name")) == null) {
                string = "";
            }
            String str2 = TextUtils.isEmpty(string) ? "" : string;
            LksRT6 lksRT12 = this.dialogUpiSecurityBinding;
            if (lksRT12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialogUpiSecurityBinding");
                lksRT12 = null;
            }
            SmoothTextView smoothTextView = lksRT12.dNE3s;
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String string3 = getString(Gyx10a.upi_scan_pay_dialog_info_header);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            String str3 = String.format(string3, Arrays.copyOf(new Object[]{ZKBAd.dUI84(str2)}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            smoothTextView.setText(str3);
            LksRT6 lksRT13 = this.dialogUpiSecurityBinding;
            if (lksRT13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialogUpiSecurityBinding");
                lksRT13 = null;
            }
            lksRT13.fdmP9GD.setText(getString(Gyx10a.upi_gallery_scan_alert_info));
            LksRT6 lksRT14 = this.dialogUpiSecurityBinding;
            if (lksRT14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialogUpiSecurityBinding");
                lksRT14 = null;
            }
            TextView textView2 = lksRT14.fdmP9GD;
            XbU7b xbU7b = XbU7b.eszJ2B0a;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            int i10 = W7Cnq5.textNeutralStrong;
            Resources resources = getResources();
            int i11 = HicDZW.color_popup_text;
            Context context2 = getContext();
            textView2.setTextColor(xbU7b.eszJ2B0a(contextRequireContext, i10, resources.getColor(i11, context2 != null ? context2.getTheme() : null)));
        } else {
            Bundle arguments2 = getArguments();
            if (arguments2 == null || !arguments2.getBoolean("from_upi_landing")) {
                LksRT6 lksRT15 = this.dialogUpiSecurityBinding;
                if (lksRT15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dialogUpiSecurityBinding");
                    lksRT15 = null;
                }
                lksRT15.vskcqLTQ.setText(getString(Gyx10a.upi_proceed_to_pay));
                LksRT6 lksRT16 = this.dialogUpiSecurityBinding;
                if (lksRT16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dialogUpiSecurityBinding");
                    lksRT16 = null;
                }
                lksRT16.zYD7SXW6.setVisibility(0);
                LksRT6 lksRT17 = this.dialogUpiSecurityBinding;
                if (lksRT17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dialogUpiSecurityBinding");
                    lksRT17 = null;
                }
                lksRT17.fdmP9GD.setGravity(17);
            } else {
                LksRT6 lksRT18 = this.dialogUpiSecurityBinding;
                if (lksRT18 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dialogUpiSecurityBinding");
                    lksRT18 = null;
                }
                lksRT18.fdmP9GD.setGravity(17);
                setCancelable(false);
            }
        }
        LksRT6 lksRT19 = this.dialogUpiSecurityBinding;
        if (lksRT19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogUpiSecurityBinding");
            lksRT19 = null;
        }
        lksRT19.vskcqLTQ.setOnClickListener(new View.OnClickListener() { // from class: ho.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                net.one97.paytm.upi.onboarding.registration.view.MY3jR.dxmdhl6(this.njNibPNp, view);
            }
        });
        LksRT6 lksRT20 = this.dialogUpiSecurityBinding;
        if (lksRT20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogUpiSecurityBinding");
            lksRT20 = null;
        }
        lksRT20.zYD7SXW6.setOnClickListener(new View.OnClickListener() { // from class: ho.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MY3jR.oXxpXY(this.njNibPNp, view);
            }
        });
        if (!this.isFromScanPay) {
            wPmIc();
        }
        if (this.isFromCollect) {
            Qq2TyU2J.zDWsfFRp(requireContext(), "upi_collect_pay_v1", "security_pop_up_shown", "", "", "", this.collectVpa, "", "/mt_enter_amt_screen-security-pop-up", "TPAP_UPI");
            LksRT6 lksRT21 = this.dialogUpiSecurityBinding;
            if (lksRT21 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialogUpiSecurityBinding");
            } else {
                lksRT6 = lksRT21;
            }
            lksRT6.gmzPK.setChecked(true);
        }
    }

    private final void oBgel() {
        String string;
        Bundle arguments = getArguments();
        this.isFromScanPay = arguments != null ? arguments.getBoolean("from_scan_pay") : false;
        Bundle arguments2 = getArguments();
        this.isMidScan = arguments2 != null ? arguments2.getBoolean("mid_scan_pay") : false;
        Bundle arguments3 = getArguments();
        this.isFromCollect = arguments3 != null ? arguments3.getBoolean("IS_FROM_COLLECT", false) : false;
        Bundle arguments4 = getArguments();
        if (arguments4 == null || (string = arguments4.getString("collect_vpa")) == null) {
            string = "";
        }
        this.collectVpa = string;
    }

    public static final void oXxpXY(MY3jR mY3jR, View view) {
        mY3jR.dismissAllowingStateLoss();
    }

    public static /* synthetic */ void zQo6G(MY3jR mY3jR, boolean z10, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            str = "";
        }
        mY3jR.tGEOvI2(z10, str);
    }

    public final void mEx3H(boolean isChecked) {
        Qq2TyU2J.eszJ2B0a(getActivity(), "bhim_upi", "upi_security_pop_not_show_again", String.valueOf(isChecked), "", "", "TPAP_UPI");
        if (this.isFromCollect) {
            Qq2TyU2J.zDWsfFRp(requireContext(), "upi_collect_pay_v1", "security_pop_checked_box_not_show_again", String.valueOf(isChecked), "", "", this.collectVpa, "", "/mt_enter_amt_screen-security-pop-up", "TPAP_UPI");
        }
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        CheckBox checkBox;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        if (this.isFromScanPay) {
            return;
        }
        View view = getView();
        if (view == null || (checkBox = (CheckBox) view.findViewById(Bv3FS.checkbox)) == null || !checkBox.isChecked()) {
            mEx3H(false);
        } else {
            mEx3H(true);
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onStart() {
        FragmentActivity activity;
        Window window;
        if (!isAdded() || (activity = getActivity()) == null || activity.isFinishing()) {
            return;
        }
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout(-1, -2);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        oBgel();
        initViews();
    }

    @Override // androidx.fragment.app.VVpVRy
    public void setupDialog(Dialog dialog, int style) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(HicDZW.transparent);
        }
    }

    public final void tGEOvI2(boolean apply, String name) {
        if (!apply || this.dialogUpiSecurityBinding == null || name == null || name.length() == 0) {
            return;
        }
        LksRT6 lksRT6 = this.dialogUpiSecurityBinding;
        if (lksRT6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogUpiSecurityBinding");
            lksRT6 = null;
        }
        SmoothTextView smoothTextView = lksRT6.dNE3s;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = getString(Gyx10a.upi_scan_pay_dialog_info_header);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{ZKBAd.dUI84(name)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        smoothTextView.setText(str);
    }

    public final void wPmIc() {
        Qq2TyU2J.eszJ2B0a(getActivity(), "bhim_upi", "upi_security_pop_show", "", "", "", "TPAP_UPI");
    }

    public final void zECWbFJ(InterfaceC2062MY3jR listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.callbackListener = listener;
    }

    public final void lF33E(boolean checked) {
        if (!checked || !this.isFromScanPay) {
            Qq2TyU2J.zDWsfFRp(getContext(), "upi_collect_pay_v1", "security_pop_up_proceed_clicked", "", "", "", this.collectVpa, String.valueOf(checked), "/mt_enter_amt_screen-security-pop-up", "TPAP_UPI");
        } else if (this.isMidScan) {
            Qq2TyU2J.eszJ2B0a(getContext(), "mt_p2p_new_v99", aOrlEQzSQza.BEjEnfxLPny, "flow_through_scan_icon", "", "/mt_enter_amt_screen-security-pop-up", "TPAP_UPI");
        } else {
            Qq2TyU2J.eszJ2B0a(getContext(), "mt_p2p_new_v99", aOrlEQzSQza.BEjEnfxLPny, "flow_through_pay_icon", "", "/mt_enter_amt_screen-security-pop-up", "TPAP_UPI");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LksRT6 lksRT6ELbhX59K = LksRT6.eLbhX59K(inflater);
        this.dialogUpiSecurityBinding = lksRT6ELbhX59K;
        if (lksRT6ELbhX59K == null) {
            Intrinsics.throwUninitializedPropertyAccessException(cGjUweLtXwkulA.MDa);
            lksRT6ELbhX59K = null;
        }
        RelativeLayout root = lksRT6ELbhX59K.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }
}
