package net.one97.paytm.oauth.activity;

import android.os.Bundle;
import android.view.MenuItem;
import androidx.appcompat.app.ActionBar;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.oauth.OauthModule;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p261ig.N1vNRFSd;
import p261ig.VI3TfJlk;
import p385mg.RFQ3AA8;
import u7rjw8k1.B7egvu;
import u7rjw8k1.EY5bX;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\n\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0003J-\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00130\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lnet/one97/paytm/oauth/activity/ForgotPasswordContainerActivity;", "Lnet/one97/paytm/oauth/activity/OAuthBaseActivity;", "<init>", "()V", "", "initViews", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onPostCreate", "", "onSupportNavigateUp", "()Z", "Landroid/view/MenuItem;", TooltipItemAddressModel.TYPE_ITEM, "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "onBackPressed", "", "screenName", "action", "Ljava/util/ArrayList;", "labels", "njNibPNp", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)V", "Lmg/RFQ3AA8;", "gmzPK", "Lmg/RFQ3AA8;", "binding", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ForgotPasswordContainerActivity extends OAuthBaseActivity {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public RFQ3AA8 binding;

    private final void initViews() {
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.eTQUrp(0.0f);
        }
        ActionBar supportActionBar2 = getSupportActionBar();
        if (supportActionBar2 != null) {
            supportActionBar2.f4bPf("");
        }
        ActionBar supportActionBar3 = getSupportActionBar();
        if (supportActionBar3 != null) {
            supportActionBar3.sMxPLer(true);
        }
    }

    public final void njNibPNp(String screenName, String action, ArrayList labels) {
        N1vNRFSd.aXYSYCVY(OauthModule.uTIfLNK0(), OauthModule.uTIfLNK0().getApplicationContext(), "forgot_password", action, labels, null, screenName, "oauth", null, 128, null);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Fragment fragmentYRhi0ouT = getSupportFragmentManager().yRhi0ouT(VI3TfJlk.navHostFragment);
        Intrinsics.checkNotNull(fragmentYRhi0ouT, "null cannot be cast to non-null type androidx.navigation.fragment.NavHostFragment");
        EY5bX eY5bXEszJ2B0a = NavHostFragment.INSTANCE.eszJ2B0a((NavHostFragment) fragmentYRhi0ouT);
        B7egvu b7egvuJAM6dcNA = eY5bXEszJ2B0a.jAM6dcNA();
        Integer numValueOf = b7egvuJAM6dcNA != null ? Integer.valueOf(b7egvuJAM6dcNA.eImdmIyv()) : null;
        int i10 = VI3TfJlk.enterNumberFragment;
        if (numValueOf != null && numValueOf.intValue() == i10) {
            njNibPNp("/forgot_password_phone_number", "back_button_clicked", CollectionsKt.arrayListOf("forgot_password_phone_number"));
        } else {
            int i11 = VI3TfJlk.enterOtpFragment;
            if (numValueOf != null && numValueOf.intValue() == i11) {
                njNibPNp("/forgot_password_sms", "back_button_clicked", CollectionsKt.arrayListOf("forgot_password_sms"));
            } else {
                int i12 = VI3TfJlk.setNewPwdFragment;
                if (numValueOf != null && numValueOf.intValue() == i12) {
                    eY5bXEszJ2B0a.d3penA();
                    njNibPNp("/forgot_password_set_new", "back_button_clicked", CollectionsKt.arrayListOf("forgot_password_set_new"));
                }
            }
        }
        super.onBackPressed();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        RFQ3AA8 rfq3aa8ELbhX59K = RFQ3AA8.eLbhX59K(getLayoutInflater());
        this.binding = rfq3aa8ELbhX59K;
        if (rfq3aa8ELbhX59K == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rfq3aa8ELbhX59K = null;
        }
        setContentView(rfq3aa8ELbhX59K.getRoot());
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        onBackPressed();
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public void onPostCreate(Bundle savedInstanceState) {
        super.onPostCreate(savedInstanceState);
        initViews();
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        Fragment fragmentYRhi0ouT = getSupportFragmentManager().yRhi0ouT(VI3TfJlk.navHostFragment);
        Intrinsics.checkNotNull(fragmentYRhi0ouT, "null cannot be cast to non-null type androidx.navigation.fragment.NavHostFragment");
        return NavHostFragment.INSTANCE.eszJ2B0a((NavHostFragment) fragmentYRhi0ouT).ceTXybVl();
    }
}
