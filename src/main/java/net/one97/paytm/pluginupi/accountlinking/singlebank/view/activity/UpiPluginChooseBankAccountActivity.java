package net.one97.paytm.pluginupi.accountlinking.singlebank.view.activity;

import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.accountlinking.singlebank.view.fragment.AXWzg4r;
import net.one97.paytm.pluginupi.common.model.ItX6BnZf;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import p363lp.GU39Hcg;
import p363lp.N1vNRFSd;
import p363lp.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000f\u0010\rJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0003R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0016R$\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00188\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR(\u0010!\u001a\u0004\u0018\u00010\u00102\b\u0010\u0019\u001a\u0004\u0018\u00010\u00108\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0012R\u0018\u0010#\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u001fR\u0011\u0010'\u001a\u00020$8F¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006)"}, d2 = {"Lnet/one97/paytm/pluginupi/accountlinking/singlebank/view/activity/UpiPluginChooseBankAccountActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "", "vo5p9AUA", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "", "lxTJQA", "()Ljava/lang/String;", "xINpNt2d", "njNibPNp", "Lnet/one97/paytm/pluginupi/common/model/ItX6BnZf;", "Lnet/one97/paytm/pluginupi/common/model/ItX6BnZf;", "mUserUpiDetails", "", "value", "Z", "ldrPnFf5", "()Z", "isAddDefaultBank", "gmzPK", "Ljava/lang/String;", "nimiGA", "redirectUrl", "zYD7SXW6", "invocationSource", "", "kbvYIwF", "()I", "onBoardingSource", "MY3jR", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiPluginChooseBankAccountActivity extends PaytmActivity {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public String redirectUrl;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public ItX6BnZf mUserUpiDetails;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public boolean isAddDefaultBank;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String invocationSource;
    public static final int fdmP9GD = 8;

    public static final void gmzPK(UpiPluginChooseBankAccountActivity upiPluginChooseBankAccountActivity, View view) {
        upiPluginChooseBankAccountActivity.finish();
    }

    private final void vo5p9AUA() {
        View viewFindViewById = findViewById(N1vNRFSd.toolbar);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type androidx.appcompat.widget.Toolbar");
        Toolbar toolbar = (Toolbar) viewFindViewById;
        setSupportActionBar(toolbar);
        View viewFindViewById2 = toolbar.findViewById(N1vNRFSd.tv_toolbar_title);
        Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) viewFindViewById2).setText(GU39Hcg.upi_link_bank_account);
        toolbar.findViewById(N1vNRFSd.iv_back_arrow).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.pluginupi.accountlinking.singlebank.view.activity.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UpiPluginChooseBankAccountActivity.gmzPK(this.njNibPNp, view);
            }
        });
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        ContextWrapper contextWrapperIvfTYNl;
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        net.one97.paytm.pluginupi.MY3jR mY3jR = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
        if (mY3jR.osx7Pl0E() == null) {
            super.attachBaseContext(newBase);
        }
        if (mY3jR.osx7Pl0E() != null) {
            Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = mY3jR.osx7Pl0E();
            Intrinsics.checkNotNull(rfq3aa8Osx7Pl0E);
            contextWrapperIvfTYNl = rfq3aa8Osx7Pl0E.ivfTYNl(newBase);
        } else {
            contextWrapperIvfTYNl = null;
        }
        if (contextWrapperIvfTYNl != null) {
            super.attachBaseContext(contextWrapperIvfTYNl);
        } else {
            super.attachBaseContext(newBase);
        }
    }

    public final int kbvYIwF() {
        return getIntent().getIntExtra("on_boarding_flow", 0);
    }

    /* JADX INFO: renamed from: ldrPnFf5, reason: from getter */
    public final boolean getIsAddDefaultBank() {
        return this.isAddDefaultBank;
    }

    public final String lxTJQA() {
        String str = this.invocationSource;
        return str == null ? "NA" : str;
    }

    /* JADX INFO: renamed from: nimiGA, reason: from getter */
    public final String getRedirectUrl() {
        return this.redirectUrl;
    }

    public final void njNibPNp() {
        if (getIntent() != null) {
            this.mUserUpiDetails = (ItX6BnZf) getIntent().getSerializableExtra(SDKConstants.NATIVESDK_USER_UPI_DETAILS);
            this.isAddDefaultBank = getIntent().getBooleanExtra("add_bank_default", false);
            this.redirectUrl = getIntent().getStringExtra("redirect_url");
            this.invocationSource = getIntent().getStringExtra("upi_bank_linking_source");
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(XbU7b.activity_upi_plugin_container_toolbar);
        vo5p9AUA();
        if (savedInstanceState != null) {
            this.mUserUpiDetails = (ItX6BnZf) savedInstanceState.getSerializable(SDKConstants.NATIVESDK_USER_UPI_DETAILS);
        } else {
            njNibPNp();
        }
        xINpNt2d();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putSerializable(SDKConstants.NATIVESDK_USER_UPI_DETAILS, this.mUserUpiDetails);
    }

    public final void xINpNt2d() {
        if (((AXWzg4r) getSupportFragmentManager().iQPti(AXWzg4r.class.getSimpleName())) == null) {
            Gyx10a.zDWsfFRp(getSupportFragmentManager(), AXWzg4r.INSTANCE.eszJ2B0a(), N1vNRFSd.fragment_container);
        }
    }
}
