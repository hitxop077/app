package net.one97.paytm.oauth.fragment;

import Z1.RXa.UMYqOM;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.compose.foundation.lazy.mVyI.YXAkFhvmrjl;
import com.paytm.network.utils.ErrorUtility;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.oauth.OauthModule;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 .2\u00020\u00012\u00020\u0002:\u0002/0B\u0007¢\u0006\u0004\b\u0003\u0010\u0004B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0003\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0018\u0010\u0010J\u0019\u0010\u001a\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001c\u0010\u0004R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010\"\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010$\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010#R\u0016\u0010%\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010#R\u0016\u0010&\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010#R\u0016\u0010'\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010#R\u0018\u0010)\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010+\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010!R\u0016\u0010,\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010#R\u0016\u0010-\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010#¨\u00061"}, d2 = {"Lnet/one97/paytm/oauth/fragment/CancelLoginProcessDialogFragment;", "Lsd/GU39Hcg;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "Lnet/one97/paytm/oauth/fragment/CancelLoginProcessDialogFragment$AAnYcst;", "listener", "(Lnet/one97/paytm/oauth/fragment/CancelLoginProcessDialogFragment$AAnYcst;)V", "", "action", "", "sendGAEvent", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", SFConstants.VIEW, "onClick", "(Landroid/view/View;)V", "onDestroyView", "cancelLoginListener", "Lnet/one97/paytm/oauth/fragment/CancelLoginProcessDialogFragment$AAnYcst;", "", "isSignup", "Z", "debServiceVerticalFlowName", "Ljava/lang/String;", "verticalName", "countryCode", "screenName", "category", "Lmg/HicDZW;", "binding", "Lmg/HicDZW;", "isCancellationViaPhoneUpdateFlow", "prevScreenName", "verificationType", "Companion", "MY3jR", "AAnYcst", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CancelLoginProcessDialogFragment extends p562sd.GU39Hcg implements View.OnClickListener {
    private p385mg.HicDZW binding;
    private AAnYcst cancelLoginListener;
    private String category;
    private String countryCode;
    private String debServiceVerticalFlowName;
    private boolean isCancellationViaPhoneUpdateFlow;
    private boolean isSignup;
    private String prevScreenName;
    private String screenName;
    private String verificationType;
    private String verticalName;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
    }

    /* JADX INFO: renamed from: net.one97.paytm.oauth.fragment.CancelLoginProcessDialogFragment$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final CancelLoginProcessDialogFragment eszJ2B0a(Bundle bundle, AAnYcst cancelListener) {
            Intrinsics.checkNotNullParameter(bundle, YXAkFhvmrjl.KHbxxNzcyhOGc);
            Intrinsics.checkNotNullParameter(cancelListener, "cancelListener");
            CancelLoginProcessDialogFragment cancelLoginProcessDialogFragment = new CancelLoginProcessDialogFragment(cancelListener);
            cancelLoginProcessDialogFragment.setArguments(bundle);
            return cancelLoginProcessDialogFragment;
        }
    }

    public CancelLoginProcessDialogFragment() {
        this.debServiceVerticalFlowName = "login";
        this.verticalName = "";
        this.countryCode = "91";
        this.screenName = "/login_signup";
        this.category = "login_signup";
        this.prevScreenName = "";
        this.verificationType = "";
    }

    @JvmStatic
    public static final CancelLoginProcessDialogFragment newInstance(Bundle bundle, AAnYcst aAnYcst) {
        return INSTANCE.eszJ2B0a(bundle, aAnYcst);
    }

    private final void sendGAEvent(String action) {
        String string;
        ArrayList arrayList = new ArrayList();
        if (this.isCancellationViaPhoneUpdateFlow) {
            arrayList.addAll(CollectionsKt.arrayListOf(this.prevScreenName, this.verificationType, "", "", "", ""));
            p261ig.N1vNRFSd.aXYSYCVY(OauthModule.uTIfLNK0(), OauthModule.uTIfLNK0().getApplicationContext(), this.category, action, arrayList, this.isSignup ? "signup" : "login", "/cancel_popup_phone_update", "oauth", null, 128, null);
            return;
        }
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("timer")) == null) {
            string = "";
        }
        String str = string;
        arrayList.addAll(CollectionsKt.arrayListOf(str, "", "", "", "", this.verticalName + "_" + this.debServiceVerticalFlowName));
        p261ig.N1vNRFSd.aXYSYCVY(OauthModule.uTIfLNK0(), OauthModule.uTIfLNK0().getApplicationContext(), this.category, action, arrayList, this.isSignup ? "signup" : "login", this.screenName, "oauth", null, 128, null);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i10 = p261ig.VI3TfJlk.tvYes;
        if (numValueOf != null && numValueOf.intValue() == i10) {
            if (this.isCancellationViaPhoneUpdateFlow) {
                sendGAEvent("cancel_popup_yes_clicked");
            } else {
                sendGAEvent("close_confirm_yes_clicked");
            }
            dismissAllowingStateLoss();
            return;
        }
        int i11 = p261ig.VI3TfJlk.tvNo;
        if (numValueOf != null && numValueOf.intValue() == i11) {
            if (this.isCancellationViaPhoneUpdateFlow) {
                sendGAEvent("cancel_popup_continue_clicked");
            } else {
                net.one97.paytm.oauth.utils.helper.N1vNRFSd.n84TFkA9();
                sendGAEvent("close_confirm_no_clicked");
            }
            dismissAllowingStateLoss();
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(1, p261ig.O5Z56VT6.DialogFragmentStyle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Window window;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        p385mg.HicDZW hicDZWELbhX59K = p385mg.HicDZW.eLbhX59K(inflater, container, false);
        this.binding = hicDZWELbhX59K;
        if (hicDZWELbhX59K != null) {
            return hicDZWELbhX59K.getRoot();
        }
        return null;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        boolean z10;
        String string;
        String string2;
        String string3;
        String string4;
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        AppCompatTextView appCompatTextView3;
        String string5;
        String string6;
        AppCompatTextView appCompatTextView4;
        AppCompatTextView appCompatTextView5;
        String string7;
        super.onActivityCreated(savedInstanceState);
        Bundle arguments = getArguments();
        boolean z11 = false;
        if (arguments != null) {
            z10 = arguments.getBoolean("showCancelDialogViaPhoneUpdateFlow");
        } else {
            z10 = false;
        }
        this.isCancellationViaPhoneUpdateFlow = z10;
        if (z10) {
            Bundle arguments2 = getArguments();
            String str = "";
            if (arguments2 == null || (string5 = arguments2.getString("previous_screen")) == null) {
                string5 = "";
            }
            this.prevScreenName = string5;
            Bundle arguments3 = getArguments();
            if (arguments3 == null || (string6 = arguments3.getString("verificationType")) == null) {
                string6 = "";
            }
            this.verificationType = string6;
            Bundle arguments4 = getArguments();
            if (arguments4 != null && (string7 = arguments4.getString("gaCategory")) != null) {
                str = string7;
            }
            this.category = str;
            p385mg.HicDZW hicDZW = this.binding;
            if (hicDZW != null && (appCompatTextView5 = hicDZW.vo5p9AUA) != null) {
                appCompatTextView5.setText(getString(p261ig.NUIvmoc.lbl_sure_you_want_to_cancel_phone_update_process));
            }
            p385mg.HicDZW hicDZW2 = this.binding;
            if (hicDZW2 != null && (appCompatTextView4 = hicDZW2.gmzPK) != null) {
                appCompatTextView4.setText(getString(p261ig.NUIvmoc.dialog_continue));
            }
            sendGAEvent("cancel_popup_loaded");
        } else {
            Bundle arguments5 = getArguments();
            if (arguments5 != null) {
                z11 = arguments5.getBoolean("is_new_signup");
            }
            this.isSignup = z11;
            Bundle arguments6 = getArguments();
            if (arguments6 == null || (string = arguments6.getString("screen_name")) == null) {
                string = "/login_signup";
            }
            this.screenName = string;
            Bundle arguments7 = getArguments();
            if (arguments7 == null || (string2 = arguments7.getString("country_isd_code")) == null) {
                string2 = UMYqOM.DEQohXjQqqQH;
            }
            this.countryCode = string2;
            Bundle arguments8 = getArguments();
            if (arguments8 == null || (string3 = arguments8.getString("deb_service_vertical_flow_name")) == null) {
                string3 = "login";
            }
            this.debServiceVerticalFlowName = string3;
            Bundle arguments9 = getArguments();
            if (arguments9 == null || (string4 = arguments9.getString("vertical_name")) == null) {
                string4 = ErrorUtility.AUTH;
            }
            this.verticalName = string4;
            if (!StringsKt.equals(string4, ErrorUtility.AUTH, true)) {
                this.category = "deb_service";
                p385mg.HicDZW hicDZW3 = this.binding;
                if (hicDZW3 != null && (appCompatTextView = hicDZW3.vo5p9AUA) != null) {
                    appCompatTextView.setText(getString(p261ig.NUIvmoc.lbl_sure_you_want_to_cancel_deb_process));
                }
            }
            sendGAEvent("close_confirm_popup_loaded");
        }
        p385mg.HicDZW hicDZW4 = this.binding;
        if (hicDZW4 != null && (appCompatTextView3 = hicDZW4.zYD7SXW6) != null) {
            appCompatTextView3.setOnClickListener(this);
        }
        p385mg.HicDZW hicDZW5 = this.binding;
        if (hicDZW5 != null && (appCompatTextView2 = hicDZW5.gmzPK) != null) {
            appCompatTextView2.setOnClickListener(this);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CancelLoginProcessDialogFragment(AAnYcst listener) {
        this();
        Intrinsics.checkNotNullParameter(listener, "listener");
    }
}
