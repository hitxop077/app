package com.paytm.android.chat.activity;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.paytm.android.chat.base.BaseActivity;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.auth.OAuthDataProviderImpl;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u00014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0014¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\tH\u0014¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u0003J)\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001e\u001a\u00060\u001bR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\"\u0010%\u001a\u00020\u001f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\u001c\u0010\"\"\u0004\b#\u0010$R\"\u0010-\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0016\u0010/\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010.R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u00065"}, d2 = {"Lcom/paytm/android/chat/activity/PaytmChatMainActivity;", "Lcom/paytm/android/chat/base/BaseActivity;", "<init>", "()V", "Lnet/one97/paytm/utils/XaeRKn;", "getSystemBarInsetMode", "()Lnet/one97/paytm/utils/XaeRKn;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "onResume", "onBackPressed", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "fdmP9GD", "", OAuthDataProviderImpl.IS_DARK_MODE, "i2VlO", "(Z)V", "Lcom/paytm/android/chat/activity/PaytmChatMainActivity$FinishBrocastReceiver;", "gmzPK", "Lcom/paytm/android/chat/activity/PaytmChatMainActivity$FinishBrocastReceiver;", "finishBrocastReceiver", "Lcom/paytm/android/chat/managers/syncing/MY3jR;", "zYD7SXW6", "Lcom/paytm/android/chat/managers/syncing/MY3jR;", "()Lcom/paytm/android/chat/managers/syncing/MY3jR;", "setSyncManager", "(Lcom/paytm/android/chat/managers/syncing/MY3jR;)V", "syncManager", "Lcom/paytm/android/chat/data/repository/datastores/sharedPreference/MY3jR;", "xINpNt2d", "Lcom/paytm/android/chat/data/repository/datastores/sharedPreference/MY3jR;", "vo5p9AUA", "()Lcom/paytm/android/chat/data/repository/datastores/sharedPreference/MY3jR;", "setSharedPrefs", "(Lcom/paytm/android/chat/data/repository/datastores/sharedPreference/MY3jR;)V", "sharedPrefs", "Z", "showSnackBarIfChannelNA", "", "vskcqLTQ", "Ljava/lang/String;", "inviteViaLinkUri", "FinishBrocastReceiver", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmChatMainActivity extends BaseActivity {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public boolean showSnackBarIfChannelNA;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final FinishBrocastReceiver finishBrocastReceiver = new FinishBrocastReceiver();

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public String inviteViaLinkUri = "";

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR sharedPrefs;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public com.paytm.android.chat.managers.syncing.MY3jR syncManager;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"Lcom/paytm/android/chat/activity/PaytmChatMainActivity$FinishBrocastReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "(Lcom/paytm/android/chat/activity/PaytmChatMainActivity;)V", "onReceive", "", "context", "Landroid/content/Context;", SDKConstants.PUSH_FROM_INTENT, "Landroid/content/Intent;", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class FinishBrocastReceiver extends BroadcastReceiver {
        public FinishBrocastReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            PaytmChatMainActivity.this.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.core.view.HTDmd xINpNt2d(View view, androidx.core.view.HTDmd insets) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(insets, "insets");
        int iAXYSYCVY = androidx.core.view.HTDmd.VI3TfJlk.aXYSYCVY() | androidx.core.view.HTDmd.VI3TfJlk.oZ7qYn();
        view.setPadding(view.getPaddingLeft(), insets.osx7Pl0E(iAXYSYCVY).aXYSYCVY, view.getPaddingRight(), insets.osx7Pl0E(iAXYSYCVY).zDWsfFRp);
        return insets;
    }

    public final void fdmP9GD() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.paytm.android.chat.finish");
        aedbszp.MY3jR.aXYSYCVY(this).eLbhX59K(this.finishBrocastReceiver, intentFilter);
    }

    @Override // net.one97.paytm.activity.PaytmActivity
    public net.one97.paytm.utils.XaeRKn getSystemBarInsetMode() {
        return net.one97.paytm.utils.XaeRKn.NONE;
    }

    public final com.paytm.android.chat.managers.syncing.MY3jR gmzPK() {
        com.paytm.android.chat.managers.syncing.MY3jR mY3jR = this.syncManager;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("syncManager");
        return null;
    }

    public final void i2VlO(boolean isDarkMode) {
        androidx.core.view.ZIAa4n.aXYSYCVY(getWindow(), getWindow().getDecorView()).ivfTYNl(!isDarkMode);
        getWindow().setStatusBarColor(com.paytm.android.chat.Bv3FS.z3luKc(this, Kc.AAnYcst.backgroundNeutralInverse));
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1 && requestCode == 3) {
            vo5p9AUA().rJCQt16(this);
            androidx.fragment.app.UvR31Td uvR31TdRtsRj = getSupportFragmentManager().rtsRj();
            Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "beginTransaction(...)");
            uvR31TdRtsRj.oyaOvpOs(com.paytm.android.chat.JmXmcSi.fl_main_container, com.paytm.android.chat.fragment.Gyx10a.INSTANCE.aXYSYCVY(this.showSnackBarIfChannelNA));
            uvR31TdRtsRj.qLLw0g();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Fragment fragmentYRhi0ouT = getSupportFragmentManager().yRhi0ouT(com.paytm.android.chat.JmXmcSi.fl_main_container);
        com.paytm.android.chat.fragment.Gyx10a gyx10a = fragmentYRhi0ouT instanceof com.paytm.android.chat.fragment.Gyx10a ? (com.paytm.android.chat.fragment.Gyx10a) fragmentYRhi0ouT : null;
        if (gyx10a == null || !gyx10a.hTBFqFPh()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.paytm.android.chat.base.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        String stringExtra;
        super.onCreate(savedInstanceState);
        Boolean boolAkPTh9t = p497q7.LNd998w.akPTh9t();
        Intrinsics.checkNotNullExpressionValue(boolAkPTh9t, "isDarkModeEnabled(...)");
        Uc.AAnYcst.qLLw0g(this, boolAkPTh9t.booleanValue());
        Boolean boolAkPTh9t2 = p497q7.LNd998w.akPTh9t();
        Intrinsics.checkNotNullExpressionValue(boolAkPTh9t2, "isDarkModeEnabled(...)");
        i2VlO(boolAkPTh9t2.booleanValue());
        setContentView(com.paytm.android.chat.Jg4Z0Io9.chat_activity_paytm_main);
        int i10 = com.paytm.android.chat.JmXmcSi.fl_main_container;
        androidx.core.view.B7egvu.oG3PNj(findViewById(i10), new androidx.core.view.RNKsLmd() { // from class: com.paytm.android.chat.activity.I8loLBkM
            @Override // androidx.core.view.RNKsLmd
            public final androidx.core.view.HTDmd onApplyWindowInsets(View view, androidx.core.view.HTDmd hTDmd) {
                return PaytmChatMainActivity.xINpNt2d(view, hTDmd);
            }
        });
        Intent intent = getIntent();
        this.showSnackBarIfChannelNA = intent != null ? intent.getBooleanExtra("showSnackBarIfChannelNA", false) : false;
        Intent intent2 = getIntent();
        if (intent2 == null || (stringExtra = intent2.getStringExtra("invite_via_link_uri")) == null) {
            stringExtra = "";
        }
        this.inviteViaLinkUri = stringExtra;
        N2.MY3jR.eszJ2B0a().zDWsfFRp(this);
        z4RQA(gmzPK());
        androidx.fragment.app.UvR31Td uvR31TdRtsRj = getSupportFragmentManager().rtsRj();
        Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "beginTransaction(...)");
        uvR31TdRtsRj.aXYSYCVY(i10, !StringsKt.isBlank(this.inviteViaLinkUri) ? com.paytm.android.chat.fragment.Gyx10a.INSTANCE.eszJ2B0a(this.inviteViaLinkUri) : com.paytm.android.chat.fragment.Gyx10a.INSTANCE.aXYSYCVY(this.showSnackBarIfChannelNA));
        uvR31TdRtsRj.qLLw0g();
        fdmP9GD();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        aedbszp.MY3jR.aXYSYCVY(this).osx7Pl0E(this.finishBrocastReceiver);
    }

    @Override // com.paytm.android.chat.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        Boolean boolAkPTh9t = p497q7.LNd998w.akPTh9t();
        Intrinsics.checkNotNullExpressionValue(boolAkPTh9t, "isDarkModeEnabled(...)");
        i2VlO(boolAkPTh9t.booleanValue());
    }

    public final com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR vo5p9AUA() {
        com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR mY3jR = this.sharedPrefs;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedPrefs");
        return null;
    }
}
