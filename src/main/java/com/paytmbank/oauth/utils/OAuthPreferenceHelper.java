package com.paytmbank.oauth.utils;

import B8.MY3jR;
import android.content.Context;
import com.paytmbank.oauth.OauthModule;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0005H\u0002J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\u000e\u0010\u0011\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/paytmbank/oauth/utils/OAuthPreferenceHelper;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "FILE_TAG", "log", "", "setSSOToken", "context", "Landroid/content/Context;", "token", "setDebExist", "value", "", "isDebExist", "clearSessionData", "oauth_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OAuthPreferenceHelper {
    private static final String FILE_TAG = "[OAuthPreferenceHelper]";
    public static final OAuthPreferenceHelper INSTANCE = new OAuthPreferenceHelper();
    private static final String TAG = "OAUTH_DEB";

    private OAuthPreferenceHelper() {
    }

    public final void clearSessionData(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        MY3jR mY3jR = MY3jR.eszJ2B0a;
        mY3jR.eszJ2B0a(context, "sso_token=", true);
        mY3jR.eszJ2B0a(context, "key_bank_token", true);
    }

    public final boolean isDebExist() {
        return MY3jR.eszJ2B0a.aXYSYCVY(OauthModule.getOathDataProvider().getApplicationContext(), "isOauthDebExist", false, true);
    }

    public final void setDebExist(boolean value) {
        MY3jR.eszJ2B0a.eLbhX59K(OauthModule.getOathDataProvider().getApplicationContext(), "isOauthDebExist", value, true);
    }

    public final void setSSOToken(Context context, String token) {
        Intrinsics.checkNotNullParameter(context, "context");
        MY3jR.eszJ2B0a.zDWsfFRp(context, "sso_token=", token, true);
    }

    private final void log(String log) {
    }
}
