package com.paytmbank.oauth.login;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.paytmbank.oauth.activity.PPBLOauthBaseActivity;
import com.paytmbank.oauth.deb.DeviceBindingHandler;
import com.paytmbank.oauth.login.LogoutActivity;
import com.paytmbank.oauth.utils.OAuthPreferenceHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p619u8.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003R\u0016\u0010\r\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\n\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/paytmbank/oauth/login/LogoutActivity;", "Lcom/paytmbank/oauth/activity/PPBLOauthBaseActivity;", "<init>", "()V", "", "init", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "vo5p9AUA", "Lu8/RFQ3AA8;", "Lu8/RFQ3AA8;", "binding", "gmzPK", "MY3jR", "oauth_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LogoutActivity extends PPBLOauthBaseActivity {

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public RFQ3AA8 binding;

    private final void init() {
        RFQ3AA8 rfq3aa8 = this.binding;
        if (rfq3aa8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rfq3aa8 = null;
        }
        rfq3aa8.xINpNt2d.setOnClickListener(new View.OnClickListener() { // from class: y8.SFMiYa
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LogoutActivity.ldrPnFf5(this.njNibPNp, view);
            }
        });
        rfq3aa8.zYD7SXW6.setOnClickListener(new View.OnClickListener() { // from class: y8.U080F
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LogoutActivity.njNibPNp(this.njNibPNp, view);
            }
        });
    }

    public static final void ldrPnFf5(LogoutActivity logoutActivity, View view) {
        if (DeviceBindingHandler.INSTANCE.isDebExist()) {
            return;
        }
        OAuthPreferenceHelper.INSTANCE.clearSessionData(logoutActivity);
        logoutActivity.vo5p9AUA();
    }

    public static final void njNibPNp(LogoutActivity logoutActivity, View view) {
        logoutActivity.finishAffinity();
    }

    @Override // com.paytmbank.oauth.activity.PPBLOauthBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        RFQ3AA8 rfq3aa8ELbhX59K = RFQ3AA8.eLbhX59K(getLayoutInflater());
        this.binding = rfq3aa8ELbhX59K;
        if (rfq3aa8ELbhX59K == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rfq3aa8ELbhX59K = null;
        }
        setContentView(rfq3aa8ELbhX59K.getRoot());
        init();
    }

    public final void vo5p9AUA() {
        Intent intent = new Intent(this, (Class<?>) LoginActivity.class);
        intent.setFlags(268468224);
        startActivity(intent);
        finish();
    }
}
