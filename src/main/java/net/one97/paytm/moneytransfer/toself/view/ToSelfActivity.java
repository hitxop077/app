package net.one97.paytm.moneytransfer.toself.view;

import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.deeplink.DeepLinkData;
import net.one97.paytm.moneytransfer.base.view.MTBaseActivityV3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0003R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lnet/one97/paytm/moneytransfer/toself/view/ToSelfActivity;", "Lnet/one97/paytm/moneytransfer/base/view/MTBaseActivityV3;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "nimiGA", "Lnet/one97/paytm/deeplink/DeepLinkData;", "kbvYIwF", "()Lnet/one97/paytm/deeplink/DeepLinkData;", "deepLinkData", "z4RQA", "(Lnet/one97/paytm/deeplink/DeepLinkData;)V", "ldrPnFf5", "Lnet/one97/paytm/moneytransfer/databinding/Lx1jI;", "njNibPNp", "Lnet/one97/paytm/moneytransfer/databinding/Lx1jI;", "mtContainerLayoutBinding", "vo5p9AUA", "MY3jR", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ToSelfActivity extends MTBaseActivityV3 {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public net.one97.paytm.moneytransfer.databinding.Lx1jI mtContainerLayoutBinding;
    public static final int gmzPK = 8;

    public final DeepLinkData kbvYIwF() {
        DeepLinkData deepLinkData = new DeepLinkData();
        deepLinkData.setMUrlType("cash_wallet");
        deepLinkData.setMDeepLinkUrl("paytmmp://cash_wallet?featuretype=money_transfer_bankaccount");
        deepLinkData.setMFeatureType("money_transfer_bankaccount");
        getIntent().putExtra("EXTRA_DEEP_LINK_FLAG", true);
        return deepLinkData;
    }

    public final void ldrPnFf5() {
        Je.GU39Hcg.eTQUrp(net.one97.paytm.moneytransfer.O5Z56VT6.container, Jg4Z0Io9.INSTANCE.eszJ2B0a(), "ToSelfFragment", getSupportFragmentManager());
    }

    public final void nimiGA() {
        if (getIntent() != null && getIntent().getBooleanExtra("EXTRA_DEEP_LINK_FLAG", false)) {
            z4RQA((DeepLinkData) getIntent().getParcelableExtra("EXTRA_DEEP_LINK_DATA"));
        } else if (getIntent() != null && getIntent().hasExtra("From") && getIntent().getIntExtra("From", -1) == 100) {
            z4RQA(kbvYIwF());
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        p497q7.Lx1jI.mO2eijT(this);
        finish();
    }

    @Override // net.one97.paytm.moneytransfer.base.view.MTBaseActivityV3, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        net.one97.paytm.moneytransfer.databinding.Lx1jI lx1jIELbhX59K = net.one97.paytm.moneytransfer.databinding.Lx1jI.eLbhX59K(getLayoutInflater());
        this.mtContainerLayoutBinding = lx1jIELbhX59K;
        if (lx1jIELbhX59K == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mtContainerLayoutBinding");
            lx1jIELbhX59K = null;
        }
        setContentView(lx1jIELbhX59K.getRoot());
        nimiGA();
        net.one97.paytm.pluginupi.common.utils.filedownload.JQAVH.eszJ2B0a.uTIfLNK0(getApplicationContext());
    }

    public final void z4RQA(DeepLinkData deepLinkData) {
        if (deepLinkData != null) {
            try {
                if (StringsKt.equals("money_transfer_self", deepLinkData.getMFeatureType(), true)) {
                    ldrPnFf5();
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }
}
