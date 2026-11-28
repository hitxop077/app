package com.paytmbank.oauth;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p105dc.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005J\b\u0010\r\u001a\u00020\tH\u0007J\b\u0010\u000e\u001a\u00020\u0005H\u0007J\b\u0010\u000f\u001a\u00020\u000bH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/paytmbank/oauth/OauthModule;", "", "<init>", "()V", "_oauthDataProvider", "Lcom/paytmbank/oauth/OauthDataProvider;", RkpDetection.RKP_TAG, "", "oauthModuleConfigs", "Lcom/paytmbank/oauth/OauthModuleConfigs;", "init", "", "oauthDataProvider", "getConfig", "getOathDataProvider", "initializeDataProvider", "oauth_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OauthModule {
    public static final OauthModule INSTANCE = new OauthModule();
    public static final String TAG = "OAuthModule";
    private static OauthDataProvider _oauthDataProvider;
    private static OauthModuleConfigs oauthModuleConfigs;

    private OauthModule() {
    }

    @JvmStatic
    public static final OauthModuleConfigs getConfig() {
        if (oauthModuleConfigs == null) {
            OauthDataProvider oauthDataProvider = _oauthDataProvider;
            oauthModuleConfigs = oauthDataProvider != null ? oauthDataProvider.provideOathModuleConfig() : null;
        }
        OauthModuleConfigs oauthModuleConfigs2 = oauthModuleConfigs;
        Intrinsics.checkNotNull(oauthModuleConfigs2);
        return oauthModuleConfigs2;
    }

    @JvmStatic
    public static final OauthDataProvider getOathDataProvider() {
        if (_oauthDataProvider == null) {
            INSTANCE.initializeDataProvider();
        }
        OauthDataProvider oauthDataProvider = _oauthDataProvider;
        Intrinsics.checkNotNull(oauthDataProvider);
        return oauthDataProvider;
    }

    private final void initializeDataProvider() {
        try {
            MY3jR.C1315MY3jR c1315MY3jR = MY3jR.eszJ2B0a;
            MY3jR.class.getMethod("initOAuthModule", null).invoke(null, null);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void init(OauthDataProvider oauthDataProvider) {
        Intrinsics.checkNotNullParameter(oauthDataProvider, "oauthDataProvider");
        _oauthDataProvider = oauthDataProvider;
    }
}
