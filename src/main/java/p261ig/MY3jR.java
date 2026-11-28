package p261ig;

import android.content.Intent;
import android.webkit.URLUtil;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import com.paytm.network.utils.CJRAppUtility;
import defpackage.RFQ3AA8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.one97.paytm.kmpSharedOauth.ui.activity.GoogleSignInActivity;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.activity.OauthWebViewActivity;
import net.one97.paytm.oauth.utils.QLaNltKD;
import p475pg.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR implements p167fe.MY3jR {

    /* JADX INFO: renamed from: ig.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class C1412MY3jR implements PaytmCommonApiListener {
        public final /* synthetic */ p107de.MY3jR njNibPNp;
        public final /* synthetic */ Map vo5p9AUA;

        public C1412MY3jR(p107de.MY3jR mY3jR, Map map) {
            this.njNibPNp = mY3jR;
            this.vo5p9AUA = map;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            NetworkResponse networkResponse;
            byte[] bArr;
            String str = (networkCustomError == null || (networkResponse = networkCustomError.networkResponse) == null || (bArr = networkResponse.data) == null) ? null : new String(bArr, Charsets.UTF_8);
            p107de.MY3jR mY3jR = this.njNibPNp;
            if (str == null) {
                str = "";
            }
            mY3jR.onFailure(str);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            NetworkResponse networkResponse;
            byte[] bArr;
            String str = (iJRPaytmDataModel == null || (networkResponse = iJRPaytmDataModel.getNetworkResponse()) == null || (bArr = networkResponse.data) == null) ? null : new String(bArr, Charsets.UTF_8);
            p107de.MY3jR mY3jR = this.njNibPNp;
            if (str == null) {
                str = "";
            }
            mY3jR.eszJ2B0a(str, this.vo5p9AUA.toString());
        }
    }

    @Override // p167fe.MY3jR
    public void aXYSYCVY(String eventValue) {
        Intrinsics.checkNotNullParameter(eventValue, "eventValue");
        OauthModule.uTIfLNK0().publishEventFluxJson(eventValue);
    }

    @Override // p167fe.MY3jR
    public void dUI84(String key, int i10) {
        Intrinsics.checkNotNullParameter(key, "key");
        QLaNltKD.eszJ2B0a.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext()).eTQUrp(key, i10, true);
    }

    @Override // p167fe.MY3jR
    public void eLbhX59K(String action, ArrayList arrayList, String str, String str2) {
        Intrinsics.checkNotNullParameter(action, "action");
        N1vNRFSd.aXYSYCVY(OauthModule.uTIfLNK0(), OauthModule.uTIfLNK0().getApplicationContext(), RFQ3AA8.eszJ2B0a.eszJ2B0a(), action, arrayList, str, str2, "OAUTH", null, 128, null);
    }

    @Override // p167fe.MY3jR
    public void eszJ2B0a(String link, String title) {
        Intrinsics.checkNotNullParameter(link, "link");
        Intrinsics.checkNotNullParameter(title, "title");
        Intent intent = new Intent(OauthModule.uTIfLNK0().getApplicationContext(), (Class<?>) OauthWebViewActivity.class);
        intent.putExtra("webview_url", link);
        intent.putExtra("webview_title", title);
        intent.addFlags(268435456);
        fc6oya3h.RFQ3AA8.rJCQt16(OauthModule.uTIfLNK0().getApplicationContext(), intent, null);
    }

    @Override // p167fe.MY3jR
    public String getUserId() {
        String userId = OauthModule.uTIfLNK0().getUserId();
        return userId == null ? "" : userId;
    }

    @Override // p167fe.MY3jR
    public boolean isStaging() {
        return OauthModule.q1ORKN().bsO5Vo();
    }

    @Override // p167fe.MY3jR
    public String ivfTYNl() {
        String sSOToken = OauthModule.uTIfLNK0().getSSOToken();
        return sSOToken == null ? "" : sSOToken;
    }

    @Override // p167fe.MY3jR
    public String oZ7qYn(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String stringFromGTM = OauthModule.uTIfLNK0().getStringFromGTM(key);
        return stringFromGTM == null ? "" : stringFromGTM;
    }

    @Override // p167fe.MY3jR
    public int osx7Pl0E(String key, int i10) {
        Intrinsics.checkNotNullParameter(key, "key");
        return QLaNltKD.eszJ2B0a.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext()).rJCQt16(key, i10, true);
    }

    @Override // p167fe.MY3jR
    public String q1ORKN(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String strBsO5Vo = QLaNltKD.eszJ2B0a.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext()).bsO5Vo(key, "", true);
        return strBsO5Vo == null ? "" : strBsO5Vo;
    }

    @Override // p167fe.MY3jR
    public int qLLw0g(String key, int i10) {
        Intrinsics.checkNotNullParameter(key, "key");
        return OauthModule.uTIfLNK0().getIntFromGTM(key, i10);
    }

    @Override // p167fe.MY3jR
    public void rjljd6i(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        QLaNltKD.eszJ2B0a.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext()).wtGiK9b(key, value, true);
    }

    @Override // p167fe.MY3jR
    public void uTIfLNK0() {
        Intent intent = new Intent(OauthModule.uTIfLNK0().getApplicationContext(), (Class<?>) GoogleSignInActivity.class);
        intent.addFlags(268435456);
        fc6oya3h.RFQ3AA8.rJCQt16(OauthModule.uTIfLNK0().getApplicationContext(), intent, null);
    }

    @Override // p167fe.MY3jR
    public void uYRSwDm(String requestBody, Map headers, String params, String url, String method, p107de.MY3jR listener) {
        Intrinsics.checkNotNullParameter(requestBody, "requestBody");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(listener, "listener");
        CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.POST;
        if (!StringsKt.equals(method, "POST", false)) {
            if (StringsKt.equals(method, "GET", false)) {
                methodType = CJRCommonNetworkCall.MethodType.GET;
            } else if (StringsKt.equals(method, "PUT", false)) {
                methodType = CJRCommonNetworkCall.MethodType.PUT;
            }
        }
        if (URLUtil.isValidUrl(url)) {
            String str = url + params;
            ArrayList arrayList = new ArrayList(headers.size());
            for (Map.Entry entry : headers.entrySet()) {
                arrayList.add(TuplesKt.to((String) entry.getKey(), (String) entry.getValue()));
            }
            CJRCommonNetworkCall cJRCommonNetworkCallBuild = AAnYcst.aXYSYCVY("KMP_OAUTH").setUserFacing(CJRCommonNetworkCall.UserFacing.USER_FACING).setType(methodType).setUrl(str).setRequestHeaders((HashMap) MapsKt.toMap(arrayList, new HashMap())).setPaytmCommonApiListener(new C1412MY3jR(listener, headers)).setRequestBody(requestBody).setModel(new SFMiYa()).build();
            cJRCommonNetworkCallBuild.setShouldSkipCache(true);
            if (CJRAppUtility.isNetworkAvailable(OauthModule.uTIfLNK0().getApplicationContext())) {
                cJRCommonNetworkCallBuild.performNetworkRequest();
            } else {
                listener.onFailure("-1");
            }
        }
    }

    @Override // p167fe.MY3jR
    public String zDWsfFRp(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return OauthModule.uTIfLNK0().getLocalizedString(key);
    }

    @Override // p167fe.MY3jR
    public void zPJpxWz(String tag, String value) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(value, "value");
    }
}
