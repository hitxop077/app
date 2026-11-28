package net.one97.paytm.oauth.utils;

import android.content.Context;
import android.text.TextUtils;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import net.one97.paytm.common.entity.CJRPGToken;
import net.one97.paytm.common.entity.CJRPGTokenList;
import net.one97.paytm.oauth.OauthModule;
import org.json.JSONException;
import org.json.JSONObject;
import p475pg.ApiErrorResModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class UjGBKKw {
    public static final CJRPGTokenList aXYSYCVY(String str, Long l10) {
        CJRPGTokenList cJRPGTokenList = new CJRPGTokenList();
        cJRPGTokenList.setPGTokenList(new ArrayList<>());
        CJRPGToken cJRPGToken = new CJRPGToken();
        cJRPGToken.setScopes("wallet");
        cJRPGToken.setToken(str);
        cJRPGToken.setExpires(l10 != null ? l10.longValue() : 0L);
        cJRPGToken.setResourceOwnerId(OauthModule.uTIfLNK0().getUserId());
        cJRPGTokenList.getPGTokenList().add(cJRPGToken);
        return cJRPGTokenList;
    }

    public static /* synthetic */ String dUI84(Context context, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            context = null;
        }
        return osx7Pl0E(context);
    }

    public static final String eLbhX59K() {
        return ivfTYNl(null, 1, null);
    }

    public static final CJRPGTokenList eszJ2B0a(p475pg.ZKBAd tokenV3ResModel) {
        Intrinsics.checkNotNullParameter(tokenV3ResModel, "tokenV3ResModel");
        CJRPGTokenList cJRPGTokenList = new CJRPGTokenList();
        cJRPGTokenList.setNetworkResponse(tokenV3ResModel.getNetworkResponse());
        cJRPGTokenList.setPGTokenList(new ArrayList<>());
        Iterator<p475pg.GMtmhHQ> it2 = tokenV3ResModel.getTokens().iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            p475pg.GMtmhHQ next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            p475pg.GMtmhHQ gMtmhHQ = next;
            if (Intrinsics.areEqual("wallet", gMtmhHQ.getScope())) {
                CJRPGToken cJRPGToken = new CJRPGToken();
                cJRPGToken.setScopes(gMtmhHQ.getScope());
                cJRPGToken.setToken(gMtmhHQ.getAccessToken());
                Long expiresIn = gMtmhHQ.getExpiresIn();
                cJRPGToken.setExpires(expiresIn != null ? expiresIn.longValue() : 0L);
                cJRPGToken.setResourceOwnerId(OauthModule.uTIfLNK0().getUserId());
                cJRPGTokenList.getPGTokenList().add(cJRPGToken);
                break;
            }
        }
        return cJRPGTokenList;
    }

    public static /* synthetic */ String ivfTYNl(Context context, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            context = null;
        }
        return zDWsfFRp(context);
    }

    public static final boolean oZ7qYn(p475pg.U080F u080f) {
        if (u080f != null) {
            int status = u080f.getStatus();
            if (status == -1) {
                NetworkCustomError customError = u080f.getCustomError();
                if ((customError != null ? customError.getErrorType() : null) != NetworkCustomError.ErrorType.NoConnectionError) {
                    NetworkCustomError customError2 = u080f.getCustomError();
                    if ((customError2 != null ? customError2.getUrl() : null) == null) {
                        return false;
                    }
                }
                return true;
            }
            Integer num = QChIE25g.uYRSwDm;
            if (num != null && status == num.intValue()) {
                return true;
            }
        }
        return false;
    }

    public static final String osx7Pl0E(Context context) {
        if (context == null) {
            context = OauthModule.uTIfLNK0().getApplicationContext();
        }
        String strQ621agW = p497q7.Lx1jI.q621agW(context, null);
        Intrinsics.checkNotNullExpressionValue(strQ621agW, "getUniqueDeviceId(...)");
        return strQ621agW;
    }

    public static final String q1ORKN(p475pg.ZKBAd tokenV3ResModel) {
        Intrinsics.checkNotNullParameter(tokenV3ResModel, "tokenV3ResModel");
        Iterator<p475pg.GMtmhHQ> it2 = tokenV3ResModel.getTokens().iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        String accessToken = "";
        while (it2.hasNext()) {
            p475pg.GMtmhHQ next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            p475pg.GMtmhHQ gMtmhHQ = next;
            String scope = gMtmhHQ.getScope();
            if (Intrinsics.areEqual(scope, "paytm")) {
                accessToken = gMtmhHQ.getAccessToken();
                if (accessToken == null) {
                    accessToken = "";
                }
                OauthModule.uTIfLNK0().saveSSOToken(accessToken);
                OAuthPreferenceHelper oAuthPreferenceHelper = OAuthPreferenceHelper.eszJ2B0a;
                oAuthPreferenceHelper.e13FQ6(accessToken);
                if (!TextUtils.isEmpty(gMtmhHQ.getRefreshToken())) {
                    oAuthPreferenceHelper.ajI4U(gMtmhHQ.getRefreshToken());
                }
                Long expiresIn = gMtmhHQ.getExpiresIn();
                oAuthPreferenceHelper.yRhi0ouT(expiresIn != null ? expiresIn.longValue() : 0L);
            } else if (Intrinsics.areEqual(scope, "wallet")) {
                p261ig.N1vNRFSd n1vNRFSdUTIfLNK0 = OauthModule.uTIfLNK0();
                String scope2 = gMtmhHQ.getScope();
                String accessToken2 = gMtmhHQ.getAccessToken();
                Long expiresIn2 = gMtmhHQ.getExpiresIn();
                n1vNRFSdUTIfLNK0.saveWalletScopeToken(scope2, accessToken2, expiresIn2 != null ? expiresIn2.longValue() : 0L);
                if (!TextUtils.isEmpty(gMtmhHQ.getRefreshToken())) {
                    OAuthPreferenceHelper.eszJ2B0a.pv6OM(gMtmhHQ.getRefreshToken());
                }
            }
        }
        return accessToken;
    }

    public static final ApiErrorResModel qLLw0g(p475pg.U080F u080f) {
        NetworkCustomError customError;
        NetworkResponse networkResponse;
        byte[] bArr;
        String strOptString;
        String strOptString2;
        if (u080f == null || (customError = u080f.getCustomError()) == null || (networkResponse = customError.getNetworkResponse()) == null || (bArr = networkResponse.data) == null) {
            return null;
        }
        String str = new String(bArr, Charsets.UTF_8);
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString3 = jSONObject.optString("responseCode");
            String strOptString4 = jSONObject.optString("message");
            Intrinsics.checkNotNull(strOptString3);
            if (strOptString3.length() == 0) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("statusInfo");
                if (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString("statusCode")) == null) {
                    strOptString = "";
                }
                if (jSONObjectOptJSONObject == null || (strOptString2 = jSONObjectOptJSONObject.optString("statusMessage")) == null) {
                    strOptString2 = "";
                }
                strOptString3 = strOptString;
                strOptString4 = strOptString2;
            }
            return new ApiErrorResModel(strOptString3, strOptString4);
        } catch (JSONException e10) {
            e10.getMessage();
            return null;
        }
    }

    public static final void rjljd6i(int i10, NetworkCustomError networkCustomError, CJRCommonNetworkCall.VerticalId verticalId) {
        String string;
        byte[] bytes;
        String url;
        NetworkResponse networkResponse;
        NetworkCustomError.ErrorType errorType;
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        if (i10 != -1) {
            string = "No response";
        } else if (networkCustomError == null || (errorType = networkCustomError.getErrorType()) == null || (string = errorType.name()) == null) {
            string = OauthModule.uTIfLNK0().getApplicationContext().getString(p261ig.NUIvmoc.no_connection);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        if (networkCustomError == null || (networkResponse = networkCustomError.networkResponse) == null || (bytes = networkResponse.data) == null) {
            bytes = string.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        }
        String str = new String(bytes, Charsets.UTF_8);
        String strName = verticalId.name();
        if (networkCustomError == null || (url = networkCustomError.getUrl()) == null) {
            url = "";
        }
        OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("OAuth", strName, "", str, url, i10, (String) null, 64, (DefaultConstructorMarker) null));
    }

    public static final String zDWsfFRp(Context context) {
        if (context == null) {
            context = OauthModule.uTIfLNK0().getApplicationContext();
        }
        String strBaBvqf = p497q7.Lx1jI.baBvqf(context, null);
        Intrinsics.checkNotNullExpressionValue(strBaBvqf, "getDeviceIdentifier(...)");
        return strBaBvqf;
    }

    public static /* synthetic */ void zPJpxWz(int i10, NetworkCustomError networkCustomError, CJRCommonNetworkCall.VerticalId verticalId, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            verticalId = CJRCommonNetworkCall.VerticalId.AUTH;
        }
        rjljd6i(i10, networkCustomError, verticalId);
    }
}
