package net.one97.paytm.referral.activity;

import Ac.HicDZW;
import Mp.GU39Hcg;
import Mp.W7Cnq5;
import Uc.AAnYcst;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.UvR31Td;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.referral.fragment.ContactReferralLandingFragment;
import net.one97.paytm.utils.XaeRKn;
import net.one97.paytm.v2.utils.StatusBarBaseActivity;
import net.one97.paytm.vipcashback.helper.N1vNRFSd;
import p497q7.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\u0014\u0010\u0003R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lnet/one97/paytm/referral/activity/ContactReferralActivity;", "Lnet/one97/paytm/v2/utils/StatusBarBaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lnet/one97/paytm/utils/XaeRKn;", "getSystemBarInsetMode", "()Lnet/one97/paytm/utils/XaeRKn;", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "onNewIntent", "(Landroid/content/Intent;)V", "onBackPressed", "Lnet/one97/paytm/referral/fragment/ContactReferralLandingFragment;", "gmzPK", "Lnet/one97/paytm/referral/fragment/ContactReferralLandingFragment;", "contactReferralLandingFragment", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ContactReferralActivity extends StatusBarBaseActivity {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public ContactReferralLandingFragment contactReferralLandingFragment;

    @Override // net.one97.paytm.v2.utils.StatusBarBaseActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        ContextWrapper baseContext = N1vNRFSd.eLbhX59K().getBaseContext(newBase);
        Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
        super.attachBaseContext(baseContext);
    }

    @Override // net.one97.paytm.activity.PaytmActivity
    public XaeRKn getSystemBarInsetMode() {
        return XaeRKn.NAVIGATION_BAR;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        ContactReferralLandingFragment contactReferralLandingFragment = this.contactReferralLandingFragment;
        if (contactReferralLandingFragment != null) {
            if (contactReferralLandingFragment == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contactReferralLandingFragment");
                contactReferralLandingFragment = null;
            }
            contactReferralLandingFragment.onBackPressed();
        }
    }

    @Override // net.one97.paytm.v2.utils.StatusBarBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        Bundle bundle;
        Boolean boolE13FQ6 = LNd998w.e13FQ6();
        Intrinsics.checkNotNullExpressionValue(boolE13FQ6, "isUltraModeEnabled(...)");
        AAnYcst.rjljd6i(this, boolE13FQ6.booleanValue());
        super.onCreate(savedInstanceState);
        try {
            kbvYIwF(Mp.LNd998w.color_referral_status_bar);
            setContentView(GU39Hcg.activity_contact_referral_landing);
            this.contactReferralLandingFragment = ContactReferralLandingFragment.INSTANCE.eszJ2B0a();
            Intent intent = getIntent();
            if (intent == null || (bundle = intent.getExtras()) == null) {
                bundle = new Bundle();
            }
            ContactReferralLandingFragment contactReferralLandingFragment = this.contactReferralLandingFragment;
            ContactReferralLandingFragment contactReferralLandingFragment2 = null;
            if (contactReferralLandingFragment == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contactReferralLandingFragment");
                contactReferralLandingFragment = null;
            }
            contactReferralLandingFragment.setArguments(bundle);
            UvR31Td uvR31TdRtsRj = getSupportFragmentManager().rtsRj();
            int i10 = W7Cnq5.contact_referral_landing_frame;
            ContactReferralLandingFragment contactReferralLandingFragment3 = this.contactReferralLandingFragment;
            if (contactReferralLandingFragment3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contactReferralLandingFragment");
            } else {
                contactReferralLandingFragment2 = contactReferralLandingFragment3;
            }
            uvR31TdRtsRj.n84TFkA9(i10, contactReferralLandingFragment2, "contact_referral_fragment").zPJpxWz();
        } catch (Exception e10) {
            HicDZW.zDWsfFRp(new Exception("Error in onCreate ContactReferralActivity " + e10.getMessage()));
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        ContactReferralLandingFragment contactReferralLandingFragment = this.contactReferralLandingFragment;
        if (contactReferralLandingFragment != null) {
            if (contactReferralLandingFragment == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contactReferralLandingFragment");
                contactReferralLandingFragment = null;
            }
            contactReferralLandingFragment.izL1tQ93(intent);
        }
    }
}
