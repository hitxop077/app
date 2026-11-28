package p678w8;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.VVpVRy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;
import p498q8.JQAVH;
import p498q8.Lx1jI;
import p619u8.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 $2\u00020\u0001:\u0002%&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0003R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006'"}, d2 = {"Lw8/VI3TfJlk;", "Landroidx/fragment/app/VVpVRy;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "initViews", "setListeners", "k1LND7E1", "Lu8/XbU7b;", "njNibPNp", "Lu8/XbU7b;", "binding", "", "vo5p9AUA", "Ljava/lang/String;", "extraDescription", "gmzPK", "state", "Lw8/VI3TfJlk$AAnYcst;", "zYD7SXW6", "Lw8/VI3TfJlk$AAnYcst;", "mlistener", "xINpNt2d", "MY3jR", "AAnYcst", "oauth_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VI3TfJlk extends VVpVRy {

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public String state;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public XbU7b binding;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public String extraDescription;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public AAnYcst mlistener;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void aXYSYCVY();

        void eszJ2B0a();
    }

    /* JADX INFO: renamed from: w8.VI3TfJlk$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final VI3TfJlk eszJ2B0a(AAnYcst listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            VI3TfJlk vI3TfJlk = new VI3TfJlk();
            vI3TfJlk.mlistener = listener;
            return vI3TfJlk;
        }

        public Companion() {
        }
    }

    public static final void lF33E(VI3TfJlk vI3TfJlk, XbU7b xbU7b, View view) {
        vI3TfJlk.k1LND7E1();
        AAnYcst aAnYcst = vI3TfJlk.mlistener;
        if (aAnYcst != null) {
            aAnYcst.aXYSYCVY();
        }
    }

    public static final void mEx3H(VI3TfJlk vI3TfJlk, XbU7b xbU7b, View view) {
        vI3TfJlk.k1LND7E1();
        AAnYcst aAnYcst = vI3TfJlk.mlistener;
        if (aAnYcst != null) {
            aAnYcst.eszJ2B0a();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void initViews() {
        XbU7b xbU7b = this.binding;
        if (xbU7b == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xbU7b = null;
        }
        String str = this.state;
        if (str != null) {
            switch (str.hashCode()) {
                case -707913088:
                    if (str.equals("phone_state")) {
                        xbU7b.fdmP9GD.setText(getString(JQAVH.grant_phone_permission));
                        xbU7b.zYD7SXW6.setText(getString(JQAVH.phone_state_permission_body));
                        xbU7b.xINpNt2d.setText(getString(JQAVH.lbl_protect_account_from_unauthorized_access));
                        break;
                    }
                    break;
                case 1102167595:
                    if (str.equals("sms_state")) {
                        xbU7b.fdmP9GD.setText(getString(JQAVH.grant_sms_permission));
                        xbU7b.zYD7SXW6.setText(getString(JQAVH.sms_state_permission_body));
                        AppCompatTextView tvDescription1 = xbU7b.xINpNt2d;
                        Intrinsics.checkNotNullExpressionValue(tvDescription1, "tvDescription1");
                        C8.AAnYcst.ivfTYNl(tvDescription1);
                        break;
                    }
                    break;
                case 1377433734:
                    if (str.equals("otp_error_state")) {
                        xbU7b.fdmP9GD.setText(getString(JQAVH.lbl_security_alert));
                        AppCompatTextView appCompatTextView = xbU7b.zYD7SXW6;
                        String str2 = this.extraDescription;
                        appCompatTextView.setText((str2 == null || str2.length() == 0) ? getString(JQAVH.lbl_otp_limit_breached) : this.extraDescription);
                        xbU7b.vo5p9AUA.setButtonText(getString(JQAVH.lbl_got_it));
                        AppCompatTextView tvDescription2 = xbU7b.xINpNt2d;
                        Intrinsics.checkNotNullExpressionValue(tvDescription2, "tvDescription1");
                        C8.AAnYcst.ivfTYNl(tvDescription2);
                        AppCompatTextView tvCancel = xbU7b.gmzPK;
                        Intrinsics.checkNotNullExpressionValue(tvCancel, "tvCancel");
                        C8.AAnYcst.ivfTYNl(tvCancel);
                        break;
                    }
                    break;
                case 1604551077:
                    if (str.equals("login_group_permission")) {
                        xbU7b.fdmP9GD.setText(getString(JQAVH.grant_mandatory_permissions));
                        xbU7b.zYD7SXW6.setText(getString(JQAVH.multiple_permission_state_deny_body));
                        xbU7b.xINpNt2d.setText(getString(JQAVH.lbl_protect_account_from_unauthorized_access));
                        break;
                    }
                    break;
                case 1901043637:
                    if (str.equals("location")) {
                        xbU7b.fdmP9GD.setText(getString(JQAVH.header_grant_location_permission));
                        xbU7b.zYD7SXW6.setText(getString(JQAVH.desc_one_location_permission));
                        xbU7b.xINpNt2d.setText(getString(JQAVH.desc_two_location_permission));
                        break;
                    }
                    break;
            }
        }
    }

    public final void k1LND7E1() {
        if (!isAdded() || requireActivity().isFinishing()) {
            return;
        }
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(1, Lx1jI.PermissionDialogFragmentStyle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        XbU7b xbU7bELbhX59K = XbU7b.eLbhX59K(inflater, container, false);
        this.binding = xbU7bELbhX59K;
        if (xbU7bELbhX59K == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xbU7bELbhX59K = null;
        }
        ScrollView root = xbU7bELbhX59K.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setListeners();
        Bundle arguments = getArguments();
        this.state = arguments != null ? arguments.getString("permissionstate") : null;
        Bundle arguments2 = getArguments();
        this.extraDescription = arguments2 != null ? arguments2.getString("otpErrorDescription") : null;
        initViews();
    }

    public final void setListeners() {
        final XbU7b xbU7b = this.binding;
        if (xbU7b == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xbU7b = null;
        }
        xbU7b.vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: w8.SFMiYa
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VI3TfJlk.mEx3H(this.njNibPNp, xbU7b, view);
            }
        });
        xbU7b.gmzPK.setOnClickListener(new View.OnClickListener() { // from class: w8.U080F
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VI3TfJlk.lF33E(this.njNibPNp, xbU7b, view);
            }
        });
    }
}
