package net.one97.paytm.v2.features.offerdetail.ui;

import android.content.Intent;
import android.os.Bundle;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.utils.XaeRKn;
import net.one97.paytm.vipcashback.activity.AJRCashBackBaseActivity;
import net.one97.paytm.vipcashback.utils.CommonMethods;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\u0003J\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001e¨\u0006 "}, d2 = {"Lnet/one97/paytm/v2/features/offerdetail/ui/CashbackCompaignGameDetail;", "Lnet/one97/paytm/vipcashback/activity/AJRCashBackBaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lnet/one97/paytm/utils/XaeRKn;", "getSystemBarInsetMode", "()Lnet/one97/paytm/utils/XaeRKn;", "onBackPressed", "", "show", "showLoader", "(Z)V", "fdmP9GD", "Landroid/content/Intent;", "gameIntent", "i2VlO", "(Landroid/content/Intent;)V", "", "xINpNt2d", "Ljava/lang/String;", "getClassName", "()Ljava/lang/String;", "setClassName", "(Ljava/lang/String;)V", "className", "Z", "showCashbackHomeBackScreen", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CashbackCompaignGameDetail extends AJRCashBackBaseActivity {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public boolean showCashbackHomeBackScreen;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public String className = "";

    public final void fdmP9GD() {
        if (getIntent() != null) {
            if (getIntent().hasExtra("showHomeOnBack")) {
                this.showCashbackHomeBackScreen = getIntent().getBooleanExtra("showHomeOnBack", true);
            }
            if (getIntent().hasExtra("activityName")) {
                String stringExtra = getIntent().getStringExtra("activityName");
                if (stringExtra == null) {
                    stringExtra = "";
                }
                this.className = stringExtra;
            }
            Intent intent = getIntent();
            Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
            i2VlO(intent);
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity
    public XaeRKn getSystemBarInsetMode() {
        return XaeRKn.NAVIGATION_BAR;
    }

    public final void i2VlO(Intent gameIntent) {
        getSupportFragmentManager().rtsRj().n84TFkA9(Mp.W7Cnq5.container, AliKj1I.INSTANCE.eszJ2B0a(gameIntent), "gameCampaignDetail").oZ7qYn(null).zPJpxWz();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        if (!getIntent().hasExtra("isActivated") || !getIntent().getBooleanExtra("isActivated", false)) {
            if (this.showCashbackHomeBackScreen) {
                CommonMethods.eszJ2B0a.cNOKsX(this);
                return;
            } else {
                finish();
                return;
            }
        }
        if (this.className.length() <= 0 || !(this.className.equals("net.one97.paytm.vipcashback.activity.AJRVIPCashBackActivity") || this.className.equals("net.one97.paytm.v2.features.offerdetail.ui.CashBackOfferDetailActivity") || this.className.equals("net.one97.paytm.v2.features.cashbackoffers.ui.OfferListActivity"))) {
            setResult(-1, getIntent());
            finish();
        } else {
            finish();
            CommonMethods.eszJ2B0a.e0iijGfH(this.className, this);
        }
    }

    @Override // net.one97.paytm.vipcashback.activity.AJRCashBackBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        net.one97.paytm.vipcashback.helper.HicDZW hicDZWELbhX59K = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K();
        Uc.AAnYcst.qLLw0g(this, hicDZWELbhX59K != null ? hicDZWELbhX59K.isDarkModeEnabled() : false);
        super.onCreate(savedInstanceState);
        nimiGA(Kc.RFQ3AA8.color_002d90);
        setContentView(Mp.GU39Hcg.activity_cashback_compaign_game_detail);
        showLoader(true);
        fdmP9GD();
    }

    public final void showLoader(boolean show) {
        if (show) {
            net.one97.paytm.common.widgets.MY3jR.eszJ2B0a((LottieAnimationView) findViewById(Mp.W7Cnq5.loadMore));
        } else {
            net.one97.paytm.common.widgets.MY3jR.aXYSYCVY((LottieAnimationView) findViewById(Mp.W7Cnq5.loadMore));
        }
    }
}
