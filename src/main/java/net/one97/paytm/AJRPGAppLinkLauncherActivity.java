package net.one97.paytm;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.landingpage.activity.AJRMainActivity;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import org.json.JSONObject;
import tggxc6x.FzJ.qYkcJkCHDCbfS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0014\u001a\u00020\u00062\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010¢\u0006\u0004\b\u0014\u0010\u0015JA\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u0003R\u0014\u0010 \u001a\u00020\u00118\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010!\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010#¨\u0006'"}, d2 = {"Lnet/one97/paytm/AJRPGAppLinkLauncherActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "", "", "", "eventMap", "xINpNt2d", "(Ljava/util/Map;)V", "eventAction", "eventLabel1", "eventLabel2", "eventLabel3", "nimiGA", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "vo5p9AUA", "gmzPK", "njNibPNp", "Ljava/lang/String;", "mWebAppInvokeOrderId", "appLink", "Landroid/net/Uri;", "Landroid/net/Uri;", "applinkUri", "zYD7SXW6", "MY3jR", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AJRPGAppLinkLauncherActivity extends PaytmActivity {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public Uri applinkUri;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final String mWebAppInvokeOrderId = "mWebAppInvokeOrderId";

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public String appLink;
    public static final int xINpNt2d = 8;

    public static final Unit njNibPNp(Map map, String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        map.put("event_label3", it2);
        return Unit.INSTANCE;
    }

    public final void gmzPK() {
        Uri uri = this.applinkUri;
        if (uri == null) {
            vo5p9AUA();
            return;
        }
        String path = uri.getPath();
        if (path == null || !StringsKt.contains((CharSequence) path, (CharSequence) "v1", true)) {
            String path2 = uri.getPath();
            if (path2 != null && StringsKt.contains((CharSequence) path2, (CharSequence) "v2", true)) {
                xINpNt2d(nimiGA("applink_type", uri.getQueryParameter("orderId"), "v2", uri.getQueryParameter("mid")));
            }
        } else {
            xINpNt2d(nimiGA("applink_type", uri.getQueryParameter("orderId"), "v1", uri.getQueryParameter("mid")));
        }
        net.one97.paytm.deeplink.BgOcqi.eszJ2B0a.oZ7qYn(this, uri, true);
    }

    public final Map nimiGA(String eventAction, String eventLabel1, String eventLabel2, String eventLabel3) {
        final Map mutableMap = MapsKt.toMutableMap(AnalyticsEventUtils.getAllInOneEventParams(eventAction, eventLabel2));
        ExtensionsKt.isNotNullNotBlank(eventLabel1, new Function1() { // from class: net.one97.paytm.PGzD6265
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AJRPGAppLinkLauncherActivity.ldrPnFf5(mutableMap, (String) obj);
            }
        });
        ExtensionsKt.isNotNullNotBlank(eventLabel3, new Function1() { // from class: net.one97.paytm.AliKj1I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AJRPGAppLinkLauncherActivity.njNibPNp(mutableMap, (String) obj);
            }
        });
        return mutableMap;
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        String stringExtra;
        String stringExtra2;
        String str = SDKConstants.KEY_REDIRECTION_SUCCESS;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 112) {
            try {
                Uri uri = this.applinkUri;
                if (uri != null && !TextUtils.isEmpty(uri.getQueryParameter("sourceUrl"))) {
                    Uri.Builder builderBuildUpon = Uri.parse(uri.getQueryParameter("sourceUrl")).buildUpon();
                    builderBuildUpon.appendQueryParameter("txnToken", uri.getQueryParameter("txnToken"));
                    builderBuildUpon.appendQueryParameter("orderId", uri.getQueryParameter("orderId"));
                    builderBuildUpon.appendQueryParameter("mid", uri.getQueryParameter("mid"));
                    builderBuildUpon.appendQueryParameter("amount", uri.getQueryParameter("amount"));
                    builderBuildUpon.appendQueryParameter("isAppInvoke", "true");
                    if (data != null) {
                        builderBuildUpon.appendQueryParameter("isCancel", String.valueOf(resultCode == 0));
                    }
                    if (data != null && (stringExtra2 = data.getStringExtra(SDKConstants.RESPONSE)) != null) {
                        try {
                            String string = new JSONObject(stringExtra2).getString("STATUS");
                            if (string != null) {
                                xINpNt2d(MapsKt.toMutableMap(AnalyticsEventUtils.getAllInOneEventParams("transaction_status", string)));
                            } else {
                                xINpNt2d(MapsKt.toMutableMap(AnalyticsEventUtils.getAllInOneEventParams("transaction_status", SDKConstants.UNKNOWN)));
                            }
                        } catch (Exception e10) {
                            e10.getMessage();
                            xINpNt2d(MapsKt.toMutableMap(AnalyticsEventUtils.getAllInOneEventParams("transaction_status", SDKConstants.UNKNOWN)));
                        }
                    }
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(builderBuildUpon.build());
                    intent.addFlags(268435456);
                    String queryParameter = uri.getQueryParameter("sourceName");
                    try {
                        if (StringsKt.equals("googlechrome", queryParameter, true)) {
                            intent.setPackage("com.android.chrome");
                        } else if (StringsKt.equals("firefox", queryParameter, true)) {
                            intent.setPackage("org.mozilla.firefox");
                        } else if (StringsKt.equals("edge", queryParameter, true)) {
                            intent.setPackage("com.microsoft.emmx");
                        } else if (StringsKt.equals("opera", queryParameter, true)) {
                            intent.setPackage("com.opera.browser");
                        } else if (StringsKt.equals("uc", queryParameter, true)) {
                            intent.setPackage("com.UCMobile.intl");
                        } else if (StringsKt.equals("mi", queryParameter, true)) {
                            intent.setPackage("com.technicalnext.mibrowser");
                        } else if (StringsKt.equals("samsung", queryParameter, true)) {
                            intent.setPackage("com.sec.android.app.sbrowser");
                        } else {
                            intent.setPackage(null);
                        }
                        startActivity(intent);
                        xINpNt2d(MapsKt.toMutableMap(AnalyticsEventUtils.getAllInOneEventParams("callback_sent", queryParameter)));
                    } catch (ActivityNotFoundException unused) {
                        intent.setPackage(null);
                        startActivity(intent);
                        xINpNt2d(MapsKt.toMutableMap(AnalyticsEventUtils.getAllInOneEventParams("callback_sent_error", queryParameter)));
                    }
                } else if (data != null && (stringExtra = data.getStringExtra(SDKConstants.RESPONSE)) != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(stringExtra);
                        if (!jSONObject.has(SDKConstants.KEY_REDIRECTION_SUCCESS)) {
                            str = SDKConstants.KEY_REDIRECTION_FAILURE;
                        }
                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(jSONObject.getString(str)));
                        intent2.addFlags(268435456);
                        startActivity(intent2);
                    } catch (Exception e11) {
                        e11.getMessage();
                    }
                }
                finishAndRemoveTask();
            } catch (Exception e12) {
                e12.getMessage();
                xINpNt2d(MapsKt.toMutableMap(AnalyticsEventUtils.getAllInOneEventParams("callback_sent_error", "Redirection Failed")));
                Intent intent3 = new Intent();
                String str2 = SDKConstants.RESPONSE;
                intent3.putExtra(str2, data != null ? data.getStringExtra(str2) : null);
                intent3.putExtra(p497q7.SFMiYa.NATIVE_SDK_FOR_MERCHANT_Message, data != null ? data.getStringExtra(p497q7.SFMiYa.NATIVE_SDK_FOR_MERCHANT_Message) : null);
                setResult(resultCode, intent3);
                finish();
            }
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.appLink = getIntent().getStringExtra("applink_intent_data");
        int i10 = Build.VERSION.SDK_INT;
        this.applinkUri = i10 >= 33 ? (Uri) getIntent().getParcelableExtra("applink_uri_data", Uri.class) : (Uri) getIntent().getParcelableExtra("applink_uri_data");
        setRequestedOrientation(i10 == 26 ? -1 : 1);
        if (this.applinkUri != null) {
            gmzPK();
        } else {
            vo5p9AUA();
        }
    }

    public final void vo5p9AUA() {
        Intent intent = new Intent(this, (Class<?>) AJRMainActivity.class);
        intent.addFlags(335544320);
        startActivity(intent);
        finish();
    }

    public final void xINpNt2d(Map eventMap) {
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        try {
            String strMdZSo = p497q7.Lx1jI.mdZSo(getApplicationContext());
            Intrinsics.checkNotNullExpressionValue(strMdZSo, "getUserId(...)");
            eventMap.put("user_id", strMdZSo);
            net.one97.paytm.gtm.LNd998w.jwHWK("custom_event", eventMap, this);
        } catch (Exception unused) {
        }
    }

    public static final Unit ldrPnFf5(Map map, String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        map.put(qYkcJkCHDCbfS.EsCEuSPnguEyJxD, it2);
        return Unit.INSTANCE;
    }
}
