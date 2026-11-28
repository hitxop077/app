package com.paytm.android.ebd.view;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.deeplink.DeepLinkData;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0003J\u001b\u0010\u0018\u001a\u00020\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0018\u0010\u0010J%\u0010\u001b\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u0003R\"\u0010$\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0018\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006*"}, d2 = {"Lcom/paytm/android/ebd/view/EBDActivity;", "Lcom/paytm/android/ebd/view/EBDBaseActivity;", "<init>", "()V", "", "message", "", "i2VlO", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "onNewIntent", "(Landroid/content/Intent;)V", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onBackPressed", "njNibPNp", "Lnet/one97/paytm/deeplink/DeepLinkData;", "deepLinkData", "gmzPK", "(Lnet/one97/paytm/deeplink/DeepLinkData;Landroid/content/Intent;)V", "fdmP9GD", "Lt3/MY3jR;", "Lt3/MY3jR;", "xINpNt2d", "()Lt3/MY3jR;", "setEbdRepository", "(Lt3/MY3jR;)V", "ebdRepository", "Landroidx/fragment/app/Fragment;", "vo5p9AUA", "Landroidx/fragment/app/Fragment;", "currentFragment", "MY3jR", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EBDActivity extends EBDBaseActivity {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int zYD7SXW6 = 8;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public p583t3.MY3jR ebdRepository;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public Fragment currentFragment;

    /* JADX INFO: renamed from: com.paytm.android.ebd.view.EBDActivity$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void aXYSYCVY(Companion companion, String str, Context context, p553s3.MY3jR mY3jR, String str2, String str3, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                mY3jR = null;
            }
            if ((i10 & 8) != 0) {
                str2 = null;
            }
            if ((i10 & 16) != 0) {
                str3 = null;
            }
            companion.eszJ2B0a(str, context, mY3jR, str2, str3);
        }

        public final void eszJ2B0a(String featureType, Context context, p553s3.MY3jR mY3jR, String str, String str2) {
            Intrinsics.checkNotNullParameter(featureType, "featureType");
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) EBDActivity.class);
            p761z4.MY3jR.eszJ2B0a(intent, context);
            intent.putExtra("EXTRA_DEEP_LINK_FLAG", true);
            intent.putExtra("accountNumber", str);
            intent.putExtra("ifsc_code", str2);
            intent.putExtra("account_provider", mY3jR);
            DeepLinkData deepLinkData = new DeepLinkData();
            deepLinkData.setMFeatureType(featureType);
            intent.putExtra("EXTRA_DEEP_LINK_DATA", deepLinkData);
            context.startActivity(intent);
        }

        public Companion() {
        }
    }

    public static /* synthetic */ void vo5p9AUA(EBDActivity eBDActivity, Intent intent, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            intent = null;
        }
        eBDActivity.njNibPNp(intent);
    }

    public final void fdmP9GD() {
        if (getIntent() == null || !getIntent().getBooleanExtra("EXTRA_DEEP_LINK_FLAG", false)) {
            vo5p9AUA(this, null, 1, null);
        } else {
            gmzPK((DeepLinkData) getIntent().getParcelableExtra("EXTRA_DEEP_LINK_DATA"), getIntent());
        }
    }

    public final void gmzPK(DeepLinkData deepLinkData, Intent intent) {
        String mFeatureType;
        if (deepLinkData != null) {
            try {
                mFeatureType = deepLinkData.getMFeatureType();
            } catch (Exception e10) {
                e10.getMessage();
                return;
            }
        } else {
            mFeatureType = null;
        }
        if (mFeatureType != null) {
            String mFeatureType2 = deepLinkData.getMFeatureType();
            if (Intrinsics.areEqual(mFeatureType2, "money_transfer_enter_bankaccount")) {
                njNibPNp(intent);
            } else if (Intrinsics.areEqual(mFeatureType2, "money_transfer_bankaccount")) {
                njNibPNp(intent);
            }
        }
    }

    public final void njNibPNp(Intent intent) {
        i2VlO("starting -> New <- EBD flow");
        Ctz0A ctz0A = new Ctz0A();
        this.currentFragment = ctz0A;
        i2VlO("setting intent data to fragment");
        Bundle bundle = new Bundle();
        i2VlO("CAME_FROM_SELF_ACC -> true");
        bundle.putBoolean("came_from_self_acc", true);
        i2VlO("Account Number -> " + (intent != null ? intent.getStringExtra("accountNumber") : null));
        bundle.putString("accountNumber", intent != null ? intent.getStringExtra("accountNumber") : null);
        i2VlO("IFSC code -> " + (intent != null ? intent.getStringExtra("accountNumber") : null));
        bundle.putString("ifsc_code", intent != null ? intent.getStringExtra("ifsc_code") : null);
        i2VlO("Account provider -> " + (intent != null ? xINpNt2d().dUI84(intent) : null));
        bundle.putSerializable("account_provider", intent != null ? xINpNt2d().dUI84(intent) : null);
        ctz0A.setArguments(bundle);
        i2VlO("adding fragment to activity");
        Fragment fragment = this.currentFragment;
        if (fragment != null) {
            androidx.fragment.app.UvR31Td uvR31TdRtsRj = getSupportFragmentManager().rtsRj();
            Fragment fragmentIQPti = getSupportFragmentManager().iQPti("EBD_ACTIVITY");
            if (fragmentIQPti != null) {
                uvR31TdRtsRj = uvR31TdRtsRj.rtsRj(fragmentIQPti);
            }
            uvR31TdRtsRj.eLbhX59K(R.id.content, fragment, "EBD_ACTIVITY").zPJpxWz();
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        int intExtra = (data == null || !data.hasExtra("status")) ? -1 : data.getIntExtra("status", -1);
        if (requestCode == 1008 && resultCode == -1) {
            Companion.aXYSYCVY(INSTANCE, "money_transfer_enter_bankaccount", this, data != null ? xINpNt2d().dUI84(data) : null, null, null, 24, null);
            return;
        }
        if (requestCode == 1008 && resultCode == 0) {
            if (intExtra != 2) {
                finish();
            } else {
                p463p3.MY3jR.eszJ2B0a(this, "mt_p2p_new_v99", "skip_clicked", "/to_bank_lap_landing_new", "", "", "");
                Companion.aXYSYCVY(INSTANCE, "money_transfer_enter_bankaccount", this, data != null ? xINpNt2d().dUI84(data) : null, null, null, 24, null);
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Fragment fragment = this.currentFragment;
        if (fragment != null && (fragment instanceof Ctz0A)) {
            ((Ctz0A) fragment).hRM5qm3(false);
        }
        super.onBackPressed();
        finish();
    }

    @Override // com.paytm.android.ebd.view.EBDBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        p760z3.RFQ3AA8.eszJ2B0a().rtsRj(this);
        fdmP9GD();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        njNibPNp(intent);
    }

    public final p583t3.MY3jR xINpNt2d() {
        p583t3.MY3jR mY3jR = this.ebdRepository;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ebdRepository");
        return null;
    }

    private final void i2VlO(String message) {
    }
}
