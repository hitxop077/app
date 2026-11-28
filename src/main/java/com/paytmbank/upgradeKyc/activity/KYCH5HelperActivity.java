package com.paytmbank.upgradeKyc.activity;

import S8.Bv3FS;
import S8.HicDZW;
import S8.ItX6BnZf;
import S8.U080F;
import android.content.Intent;
import android.os.Bundle;
import com.paytmbank.kych5.utils.KycH5FlowUtil;
import fc6oya3h.RFQ3AA8;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.deeplink.DeepLinkData;
import org.json.JSONException;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \u00102\u00060\u0001j\u0002`\u0002:\u0001\u0011B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0004R\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/paytmbank/upgradeKyc/activity/KYCH5HelperActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "Lcom/paytmbank/upgradeKyc/kyclibalias/KYCBaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onStop", SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "", "njNibPNp", "Z", "isH5Launched", "vo5p9AUA", "MY3jR", "kyc_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class KYCH5HelperActivity extends PaytmActivity {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public boolean isH5Launched;

    public final void a() throws JSONException {
        KYCH5HelperActivity kYCH5HelperActivity;
        if (getIntent() == null || !getIntent().hasExtra(KYCConstants.EXTRA_DEEPLINK_DATA)) {
            finish();
            return;
        }
        String stringExtra = getIntent().hasExtra("key") ? getIntent().getStringExtra("key") : null;
        String stringExtra2 = getIntent().hasExtra("value") ? getIntent().getStringExtra("value") : null;
        boolean booleanExtra = getIntent().getBooleanExtra("isOpenAsBottomSheet", false);
        Intent intent = getIntent();
        DeepLinkData deepLinkData = intent != null ? (DeepLinkData) ItX6BnZf.eszJ2B0a(intent, KYCConstants.EXTRA_DEEPLINK_DATA, DeepLinkData.class) : null;
        if (stringExtra == null || !Intrinsics.areEqual(stringExtra, "vkycinternalH5Url")) {
            if (StringsKt.equals$default(deepLinkData != null ? deepLinkData.getMFeatureType() : null, "common", false, 2, null)) {
                kYCH5HelperActivity = this;
                KycH5FlowUtil.INSTANCE.loadH5CommonUrl(kYCH5HelperActivity, deepLinkData, stringExtra, stringExtra2, booleanExtra);
            } else {
                kYCH5HelperActivity = this;
                KycH5FlowUtil.INSTANCE.loadH5CommonMiniAppUrl(kYCH5HelperActivity, deepLinkData, stringExtra, stringExtra2, booleanExtra);
            }
        } else {
            KycH5FlowUtil.INSTANCE.loadVideokycInternal(this, stringExtra2);
            kYCH5HelperActivity = this;
        }
        if (booleanExtra) {
            finish();
        } else {
            kYCH5HelperActivity.isH5Launched = true;
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws JSONException {
        super.onCreate(savedInstanceState);
        setContentView(U080F.activity_kyc_flow);
        HicDZW.eszJ2B0a.aXYSYCVY(this, RFQ3AA8.eLbhX59K(this, Bv3FS.app_theme_color), true);
        a();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        if (this.isH5Launched) {
            finish();
        }
    }
}
