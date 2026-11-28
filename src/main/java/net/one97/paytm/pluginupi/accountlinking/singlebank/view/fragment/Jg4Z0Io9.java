package net.one97.paytm.pluginupi.accountlinking.singlebank.view.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.upiplugin.databinding.FragmentUpiPluginAutolinkingConsentBinding;
import net.one97.storefront.utils.SFConstants;
import p746yj.EY5bX;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001c\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u001a\u001a\u00020\u00138\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001e"}, d2 = {"Lnet/one97/paytm/pluginupi/accountlinking/singlebank/view/fragment/Jg4Z0Io9;", "Lsd/W7Cnq5;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onActivityCreated", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lnet/one97/paytm/pluginupi/accountlinking/singlebank/view/fragment/Jg4Z0Io9$MY3jR;", "njNibPNp", "Lnet/one97/paytm/pluginupi/accountlinking/singlebank/view/fragment/Jg4Z0Io9$MY3jR;", "wPmIc", "()Lnet/one97/paytm/pluginupi/accountlinking/singlebank/view/fragment/Jg4Z0Io9$MY3jR;", "oXxpXY", "(Lnet/one97/paytm/pluginupi/accountlinking/singlebank/view/fragment/Jg4Z0Io9$MY3jR;)V", "mListener", "vo5p9AUA", "MY3jR", "AAnYcst", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Jg4Z0Io9 extends p562sd.W7Cnq5 {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public MY3jR mListener;
    public static final int gmzPK = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void supclA();
    }

    public static final void dxmdhl6(Jg4Z0Io9 jg4Z0Io9, View view) {
        jg4Z0Io9.wPmIc().supclA();
        FragmentActivity activity = jg4Z0Io9.getActivity();
        if (activity != null) {
            EY5bX.eszJ2B0a.eszJ2B0a(activity, "mt_onb_new_v1_onb", "automatic_bank_link_done_clicked", "/automatic_bank_linking_popup", "", "", "");
        }
    }

    public final void oXxpXY(MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(mY3jR, "<set-?>");
        this.mListener = mY3jR;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            EY5bX.eszJ2B0a.eszJ2B0a(activity, "mt_onb_new_v1_onb", "link_bank_automatically_clicked", "/bank_account_not_found", "", "", "");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        String string;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentUpiPluginAutolinkingConsentBinding fragmentUpiPluginAutolinkingConsentBindingInflate = FragmentUpiPluginAutolinkingConsentBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(fragmentUpiPluginAutolinkingConsentBindingInflate, "inflate(...)");
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("bank_name")) == null) {
            string = "";
        }
        fragmentUpiPluginAutolinkingConsentBindingInflate.tvDone.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.pluginupi.accountlinking.singlebank.view.fragment.JmXmcSi
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Jg4Z0Io9.dxmdhl6(this.njNibPNp, view);
            }
        });
        fragmentUpiPluginAutolinkingConsentBindingInflate.title.setText(getString(p363lp.GU39Hcg.upi_auto_link_consent_title, string));
        net.one97.paytm.pluginupi.common.utils.Gyx10a gyx10a = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        String string2 = getString(p363lp.GU39Hcg.upi_auto_link_consent_message, string);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        fragmentUpiPluginAutolinkingConsentBindingInflate.message.setText(gyx10a.eTQUrp(contextRequireContext, string2, "#FF9D00"));
        View root = fragmentUpiPluginAutolinkingConsentBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        if (getActivity() instanceof MY3jR) {
            fc6oya3h.XbU7b activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.pluginupi.accountlinking.singlebank.view.fragment.UpiPluginConsentBottomSheet.AutoLinkingConsentBottomSheetListener");
            oXxpXY((MY3jR) activity);
        }
    }

    public final MY3jR wPmIc() {
        MY3jR mY3jR = this.mListener;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mListener");
        return null;
    }
}
