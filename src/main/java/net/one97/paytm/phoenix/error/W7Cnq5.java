package net.one97.paytm.phoenix.error;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.paytmbank.upgradeKyc.activity.KYCConstants;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.H8UuVVi;
import net.one97.paytm.phoenix.util.AL02fFI;
import net.one97.paytm.phoenix.util.O0DWnU;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import net.one97.paytm.phoenix.util.YcaGN;
import net.one97.paytm.phoenix.viewmodel.PhoenixViewModel;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 G2\u00020\u0001:\u0001HB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u0003R(\u0010#\u001a\u00020\u001b8\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0004\b\u001c\u0010\u001d\u0012\u0004\b\"\u0010\u0003\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001b\u0010-\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0018\u0010/\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010&R\u0018\u00101\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010&R\u0018\u00103\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010&R\u0018\u00105\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010&R\u0018\u00107\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010&R\u001b\u0010<\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010*\u001a\u0004\b:\u0010;R\u001d\u0010@\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u0010*\u001a\u0004\b>\u0010?R\u001f\u0010F\u001a\u00060AR\u00020B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010*\u001a\u0004\bD\u0010E¨\u0006I"}, d2 = {"Lnet/one97/paytm/phoenix/error/W7Cnq5;", "Lsd/W7Cnq5;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onPause", "onDestroy", "Landroid/content/DialogInterface;", "dialog", "onCancel", "(Landroid/content/DialogInterface;)V", "xdu68", "LLi/GU39Hcg;", "njNibPNp", "LLi/GU39Hcg;", "yhZm6", "()LLi/GU39Hcg;", "eYV4OT", "(LLi/GU39Hcg;)V", "getBinding$phoenix_release$annotations", "binding", "", "vo5p9AUA", "Ljava/lang/String;", "logTag", "Lnet/one97/paytm/phoenix/viewmodel/PhoenixViewModel;", "gmzPK", "Lkotlin/Lazy;", "eKMa02P", "()Lnet/one97/paytm/phoenix/viewmodel/PhoenixViewModel;", "phoenixViewModel", "zYD7SXW6", "appName", "xINpNt2d", "categoryId", "fdmP9GD", "deepLinkUri", "vskcqLTQ", "appId", "pz7TsV", "source", "", "dNE3s", "nZA6mbkU", "()Z", "isContainerOpen", "i2VlO", "ncaY0ovd", "()Landroid/os/Bundle;", ScanNPayPaymentsConstants.KEY_BUNDLE, "LYi/O5Z56VT6$MY3jR;", "LYi/O5Z56VT6;", "zigsCJW", "kizXFy", "()LYi/O5Z56VT6$MY3jR;", "containerData", "ca3iT", "MY3jR", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class W7Cnq5 extends p562sd.W7Cnq5 {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final Lazy isContainerOpen;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public String deepLinkUri;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final Lazy phoenixViewModel;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final Lazy bundle;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public Li.GU39Hcg binding;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public String source;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final String logTag;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public String appId;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public String categoryId;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String appName;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final Lazy containerData;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int bBHqyf = 8;
    public static final String xnFvJEz = "PhoenixErrorBottomSheet";

    /* JADX INFO: renamed from: net.one97.paytm.phoenix.error.W7Cnq5$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final W7Cnq5 aXYSYCVY(boolean z10, Bundle bundle) {
            W7Cnq5 w7Cnq5 = new W7Cnq5();
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("isContainerOpen", z10);
            bundle2.putBundle("errorBottomSheetBundle", bundle);
            w7Cnq5.setArguments(bundle2);
            return w7Cnq5;
        }

        public final String eszJ2B0a() {
            return W7Cnq5.xnFvJEz;
        }

        public Companion() {
        }
    }

    public W7Cnq5() {
        String simpleName = W7Cnq5.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.logTag = simpleName;
        this.phoenixViewModel = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.error.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return W7Cnq5.sxFvHXY(this.njNibPNp);
            }
        });
        this.isContainerOpen = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.error.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(W7Cnq5.awwDYus(this.njNibPNp));
            }
        });
        this.bundle = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.error.LNd998w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return W7Cnq5.tGEOvI2(this.njNibPNp);
            }
        });
        this.containerData = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.error.N1vNRFSd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return W7Cnq5.zQo6G(this.njNibPNp);
            }
        });
    }

    public static final boolean awwDYus(W7Cnq5 w7Cnq5) {
        Bundle arguments = w7Cnq5.getArguments();
        if (arguments != null) {
            return arguments.getBoolean("isContainerOpen");
        }
        return false;
    }

    public static final void cHqesYC(W7Cnq5 w7Cnq5, View view) {
        if (!w7Cnq5.nZA6mbkU()) {
            w7Cnq5.eKMa02P().finishActivity(true);
            return;
        }
        if (!Intrinsics.areEqual(w7Cnq5.kizXFy().zlPyDfl(), "landscape") && !Intrinsics.areEqual(w7Cnq5.kizXFy().zlPyDfl(), "auto")) {
            Dialog dialog = w7Cnq5.getDialog();
            if (dialog != null) {
                Si.MY3jR.aXYSYCVY(dialog, w7Cnq5.getActivity());
                return;
            }
            return;
        }
        FragmentActivity activity = w7Cnq5.getActivity();
        if (activity != null) {
            Si.MY3jR.n84TFkA9(activity, w7Cnq5.kizXFy().zlPyDfl());
        }
        Dialog dialog2 = w7Cnq5.getDialog();
        if (dialog2 != null) {
            Si.MY3jR.aXYSYCVY(dialog2, w7Cnq5.getActivity());
        }
    }

    private final PhoenixViewModel eKMa02P() {
        return (PhoenixViewModel) this.phoenixViewModel.getValue();
    }

    private final Yi.O5Z56VT6.MY3jR kizXFy() {
        return (Yi.O5Z56VT6.MY3jR) this.containerData.getValue();
    }

    public static final PhoenixViewModel sxFvHXY(W7Cnq5 w7Cnq5) {
        return PhoenixViewModel.INSTANCE.getPhoenixViewModel(Si.MY3jR.rjljd6i(w7Cnq5));
    }

    public static final Bundle tGEOvI2(W7Cnq5 w7Cnq5) {
        Bundle arguments = w7Cnq5.getArguments();
        if (arguments != null) {
            return arguments.getBundle("errorBottomSheetBundle");
        }
        return null;
    }

    public static final Yi.O5Z56VT6.MY3jR zQo6G(W7Cnq5 w7Cnq5) {
        return w7Cnq5.eKMa02P().getPhoenixContainerData();
    }

    public final void eYV4OT(Li.GU39Hcg gU39Hcg) {
        Intrinsics.checkNotNullParameter(gU39Hcg, "<set-?>");
        this.binding = gU39Hcg;
    }

    public final boolean nZA6mbkU() {
        return ((Boolean) this.isContainerOpen.getValue()).booleanValue();
    }

    public final Bundle ncaY0ovd() {
        return (Bundle) this.bundle.getValue();
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        YcaGN.eszJ2B0a.eszJ2B0a(this.logTag, "onCancel");
        if (nZA6mbkU()) {
            Si.MY3jR.eLbhX59K(dialog, getActivity());
        } else {
            eKMa02P().finishActivity(true);
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        YcaGN.eszJ2B0a.eszJ2B0a(this.logTag, "onCreate");
        setStyle(0, H8UuVVi.AppBottomSheetDialogTheme);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        YcaGN.eszJ2B0a.eszJ2B0a(this.logTag, "onCreateView");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        eYV4OT(Li.GU39Hcg.eLbhX59K(inflater.cloneInContext(AL02fFI.eszJ2B0a(contextRequireContext, kizXFy().oG3PNj())), container, false));
        return yhZm6().getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        YcaGN.eszJ2B0a.eszJ2B0a(this.logTag, "onDestroy");
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        YcaGN.eszJ2B0a.eszJ2B0a(this.logTag, "onPause");
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        YcaGN.eszJ2B0a.eszJ2B0a(this.logTag, "onResume");
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        String string;
        String string2;
        String string3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a(this.logTag, "onViewCreated");
        Bundle bundleNcaY0ovd = ncaY0ovd();
        String string4 = null;
        ycaGN.eszJ2B0a("PhoenixErrorBottomSheet", "bundle: " + (bundleNcaY0ovd != null ? bundleNcaY0ovd.toString() : null));
        Bundle bundleNcaY0ovd2 = ncaY0ovd();
        ycaGN.eszJ2B0a("PhoenixErrorBottomSheet", "category: " + (bundleNcaY0ovd2 != null ? bundleNcaY0ovd2.getString("category") : null));
        Bundle bundleNcaY0ovd3 = ncaY0ovd();
        ycaGN.eszJ2B0a("PhoenixErrorBottomSheet", "deeplinkUri: " + (bundleNcaY0ovd3 != null ? bundleNcaY0ovd3.getString(KYCConstants.EXTRA_DEEPLINK_DATA) : null));
        Bundle bundleNcaY0ovd4 = ncaY0ovd();
        ycaGN.eszJ2B0a("PhoenixErrorBottomSheet", "appId: " + (bundleNcaY0ovd4 != null ? bundleNcaY0ovd4.getString("aId") : null));
        Bundle bundleNcaY0ovd5 = ncaY0ovd();
        if (TextUtils.isEmpty(bundleNcaY0ovd5 != null ? bundleNcaY0ovd5.getString("appName") : null)) {
            string = kizXFy().wtGiK9b();
        } else {
            Bundle bundleNcaY0ovd6 = ncaY0ovd();
            string = bundleNcaY0ovd6 != null ? bundleNcaY0ovd6.getString("category") : null;
        }
        this.appName = string;
        Bundle bundleNcaY0ovd7 = ncaY0ovd();
        if (TextUtils.isEmpty(bundleNcaY0ovd7 != null ? bundleNcaY0ovd7.getString("category") : null)) {
            string2 = kizXFy().eTQUrp();
        } else {
            Bundle bundleNcaY0ovd8 = ncaY0ovd();
            string2 = bundleNcaY0ovd8 != null ? bundleNcaY0ovd8.getString("category") : null;
        }
        this.categoryId = string2;
        Bundle bundleNcaY0ovd9 = ncaY0ovd();
        if (TextUtils.isEmpty(bundleNcaY0ovd9 != null ? bundleNcaY0ovd9.getString(KYCConstants.EXTRA_DEEPLINK_DATA) : null)) {
            string3 = kizXFy().jNLC3lHE();
        } else {
            Bundle bundleNcaY0ovd10 = ncaY0ovd();
            string3 = bundleNcaY0ovd10 != null ? bundleNcaY0ovd10.getString(KYCConstants.EXTRA_DEEPLINK_DATA) : null;
        }
        this.deepLinkUri = string3;
        Bundle bundleNcaY0ovd11 = ncaY0ovd();
        if (TextUtils.isEmpty(bundleNcaY0ovd11 != null ? bundleNcaY0ovd11.getString("aId") : null)) {
            string4 = kizXFy().fk0tr();
        } else {
            Bundle bundleNcaY0ovd12 = ncaY0ovd();
            if (bundleNcaY0ovd12 != null) {
                string4 = bundleNcaY0ovd12.getString("aId");
            }
        }
        this.appId = string4;
        String strJNLC3lHE = PhoenixCommonUtils.eszJ2B0a.jNLC3lHE(this.deepLinkUri);
        this.source = strJNLC3lHE;
        ycaGN.eszJ2B0a("PhoenixErrorBottomSheet", "source: " + strJNLC3lHE);
        xdu68();
    }

    public final void xdu68() {
        yhZm6().vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.phoenix.error.XbU7b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                W7Cnq5.cHqesYC(this.njNibPNp, view);
            }
        });
        HashMap mapUTIfLNK0 = PhoenixCommonUtils.uTIfLNK0(PhoenixCommonUtils.eszJ2B0a, "Domain inside the app not whitelisted", this.appName, this.categoryId, this.appId, this.deepLinkUri, null, eKMa02P().getPhoenixContainerData().aNB31q(), 32, null);
        if (getActivity() != null) {
            O0DWnU.eszJ2B0a.aXYSYCVY(mapUTIfLNK0);
        }
    }

    public final Li.GU39Hcg yhZm6() {
        Li.GU39Hcg gU39Hcg = this.binding;
        if (gU39Hcg != null) {
            return gU39Hcg;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }
}
