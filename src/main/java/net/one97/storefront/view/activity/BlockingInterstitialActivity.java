package net.one97.storefront.view.activity;

import android.content.Intent;
import android.os.Bundle;
import kotlin.Metadata;
import net.one97.storefront.client.internal.BISFluxActions;
import net.one97.storefront.client.internal.InterstitialFluxManager;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0014J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\nH\u0014J\b\u0010\u0010\u001a\u00020\nH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lnet/one97/storefront/view/activity/BlockingInterstitialActivity;", "Lnet/one97/storefront/view/activity/InterstetialActivity;", "Lnet/one97/storefront/client/internal/BISFluxActions;", "<init>", "()V", "fluxManager", "Lnet/one97/storefront/client/internal/InterstitialFluxManager;", SFConstants.IS_POPUP_TYPE, "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "isDismissible", "", "onDestroy", "securityShieldEnabled", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BlockingInterstitialActivity extends InterstetialActivity implements BISFluxActions {
    public static final int $stable = 8;
    private final InterstitialFluxManager fluxManager = new InterstitialFluxManager(this);
    private String popupType;

    @Override // net.one97.storefront.view.activity.InterstetialActivity, net.one97.storefront.view.activity.BaseInterstitialActivity
    public boolean isDismissible() {
        return false;
    }

    @Override // net.one97.storefront.view.activity.InterstetialActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        String str = (String) (intent != null ? intent.getSerializableExtra(SFConstants.IS_POPUP_TYPE) : null);
        this.popupType = str;
        if (str != null && str.equals("security_shield")) {
            this.fluxManager.subscribe();
        }
        getBinding().ivClose.setVisibility(8);
    }

    @Override // net.one97.storefront.view.activity.InterstetialActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        String str = this.popupType;
        if (str != null && str.equals("security_shield")) {
            this.fluxManager.stopSubscribe();
        }
        M7.U080F.eszJ2B0a.n84TFkA9();
        super.onDestroy();
    }

    @Override // net.one97.storefront.client.internal.BISFluxActions
    public void securityShieldEnabled() {
        String str = this.popupType;
        if (str == null || !str.equals("security_shield")) {
            return;
        }
        finish();
    }
}
