package net.one97.paytm.phoenix.fragmented;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.design.element.PaytmTextView;
import net.one97.paytm.phoenix.provider.PhoenixAnalyticsEventProvider;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0003R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lnet/one97/paytm/phoenix/fragmented/D4KLUvX;", "Lsd/HicDZW;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "fNlKEW8", "LLi/N1vNRFSd;", "njNibPNp", "LLi/N1vNRFSd;", "fragmentPhoenixDialogBinding", "vo5p9AUA", "MY3jR", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class D4KLUvX extends p562sd.HicDZW {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public Li.N1vNRFSd fragmentPhoenixDialogBinding;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int gmzPK = 8;

    /* JADX INFO: renamed from: net.one97.paytm.phoenix.fragmented.D4KLUvX$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final D4KLUvX eszJ2B0a() {
            return new D4KLUvX();
        }

        public Companion() {
        }
    }

    public static final void catQJwg(D4KLUvX d4KLUvX, View view) {
        d4KLUvX.fNlKEW8();
    }

    public final void fNlKEW8() {
        try {
            Intent intent = new Intent("android.settings.MANAGE_ALL_APPLICATIONS_SETTINGS");
            if (intent.resolveActivity(requireActivity().getPackageManager()) != null) {
                startActivity(intent);
            }
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.aXYSYCVY(Db8eU7XV.INSTANCE.aXYSYCVY(), "Opening intent for all apps settings");
        } catch (Throwable th2) {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eLbhX59K(Db8eU7XV.INSTANCE.aXYSYCVY(), "Error while opening intent for all apps settings", th2);
            PhoenixAnalyticsEventProvider phoenixAnalyticsEventProvider = (PhoenixAnalyticsEventProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixAnalyticsEventProvider.class.getName());
            if (phoenixAnalyticsEventProvider != null) {
                phoenixAnalyticsEventProvider.paytmCrashlyticsLogException(th2);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Li.N1vNRFSd n1vNRFSdELbhX59K = Li.N1vNRFSd.eLbhX59K(inflater.cloneInContext(net.one97.paytm.phoenix.util.AL02fFI.eszJ2B0a(contextRequireContext, false)), container, false);
        this.fragmentPhoenixDialogBinding = n1vNRFSdELbhX59K;
        if (n1vNRFSdELbhX59K != null) {
            return n1vNRFSdELbhX59K.getRoot();
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        PaytmTextView paytmTextView;
        PaytmTextView paytmTextView2;
        PaytmTextView paytmTextView3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Li.N1vNRFSd n1vNRFSd = this.fragmentPhoenixDialogBinding;
        if (n1vNRFSd != null && (paytmTextView3 = n1vNRFSd.gmzPK) != null) {
            paytmTextView3.setText(getString(net.one97.paytm.phoenix.XR9Xco.android_system_webview_dialog_text));
        }
        Li.N1vNRFSd n1vNRFSd2 = this.fragmentPhoenixDialogBinding;
        if (n1vNRFSd2 != null && (paytmTextView2 = n1vNRFSd2.xINpNt2d) != null) {
            paytmTextView2.setText(getString(net.one97.paytm.phoenix.XR9Xco.f3991ok));
        }
        Li.N1vNRFSd n1vNRFSd3 = this.fragmentPhoenixDialogBinding;
        if (n1vNRFSd3 == null || (paytmTextView = n1vNRFSd3.xINpNt2d) == null) {
            return;
        }
        paytmTextView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.phoenix.fragmented.IJQvNt
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                D4KLUvX.catQJwg(this.njNibPNp, view2);
            }
        });
    }
}
