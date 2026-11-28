package net.one97.paytm.phoenix.provider;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.Toast;
import com.aa.AnumatiStartActivity;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.textscanner.TextScannerWithScannerXActivity;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.GAUtil;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001b\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0016Je\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0002\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0017\u001a\u00020\tH\u0016J\u0017\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0017\u001a\u00020\tH\u0016¢\u0006\u0002\u0010\u001a¨\u0006\u001d"}, d2 = {"Lnet/one97/paytm/phoenix/provider/TextScannerProviderImpl;", "Lnet/one97/paytm/phoenix/provider/TextScannerProvider;", "<init>", "()V", "getTextScannerActivityClassName", "", "isTextScannerAvailable", "", "createTextScannerIntent", "Landroid/content/Intent;", "activity", "Landroid/app/Activity;", "scannerType", "title", "length", "", "regex", "helpImageUrl", "helpTitle", "helpSubtitle", "helpLink", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", "extractScannedText", AnumatiStartActivity.RESULT_INTENT, "getConfidenceScore", "", "(Landroid/content/Intent;)Ljava/lang/Double;", "Companion", "SampleTextScannerJCommImpl", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TextScannerProviderImpl implements TextScannerProvider {
    public static final int $stable = 0;
    private static final String EXTRA_CONFIG_JSON = "config_json";
    private static final String EXTRA_RESULT_LENGTH = "result_length";
    private static final String EXTRA_RESULT_TEXT = "result_text";
    private static final String EXTRA_SCANNED_TEXT = "extra_scanned_text";
    private static final String EXTRA_VALIDATION_METHOD = "validation_method";
    private static final int TEXT_SCANNER_REQUEST_CODE = 2001;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011Jk\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00062\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ7\u0010 \u001a\u00020\n2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001e0\u001a2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u001aH\u0016¢\u0006\u0004\b \u0010!¨\u0006\""}, d2 = {"Lnet/one97/paytm/phoenix/provider/TextScannerProviderImpl$SampleTextScannerJCommImpl;", "LKn/N1vNRFSd;", "<init>", "()V", "Landroid/content/Context;", "context", "", p497q7.SFMiYa.DEEP_LINK_URL, "Landroid/os/Bundle;", ScanNPayPaymentsConstants.KEY_BUNDLE, "", "openDeeplink", "(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;)V", "Landroid/widget/ImageView;", "imageView", p497q7.SFMiYa.KEY_CONTACT_IMAGEURL, "loadImage", "(Landroid/content/Context;Landroid/widget/ImageView;Ljava/lang/String;)V", "category", "action", "label", "label2", "label3", "value", "screenName", p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "", "secondaryMap", "logSigEvent", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "", Item.CTA_URL_TYPE_MAP, "logHEEvent", "(Ljava/util/Map;Ljava/util/Map;)V", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class SampleTextScannerJCommImpl implements Kn.N1vNRFSd {
        @Override // Kn.N1vNRFSd
        public void loadImage(Context context, ImageView imageView, String imageUrl) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context context2 = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context2), imageUrl, null, 2, null), imageView, null, 2, null);
        }

        @Override // Kn.N1vNRFSd
        public void logHEEvent(Map<String, ? extends Object> map, Map<String, String> secondaryMap) {
            Intrinsics.checkNotNullParameter(map, "map");
            Intrinsics.checkNotNullParameter(secondaryMap, "secondaryMap");
            Objects.toString(map);
        }

        @Override // Kn.N1vNRFSd
        public void logSigEvent(Context context, String category, String action, String label, String label2, String label3, String value, String screenName, String verticalId, Map<String, String> secondaryMap) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(category, "category");
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(label2, "label2");
            Intrinsics.checkNotNullParameter(label3, "label3");
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(screenName, "screenName");
            Intrinsics.checkNotNullParameter(verticalId, "verticalId");
            Intrinsics.checkNotNullParameter(secondaryMap, "secondaryMap");
            try {
                Pair pair = TuplesKt.to("event_category", category);
                Pair pair2 = TuplesKt.to("event_action", action);
                Pair pair3 = TuplesKt.to("event_label", label);
                Pair pair4 = TuplesKt.to("event_label2", label2);
                Pair pair5 = TuplesKt.to("event_label3", label3);
                Pair pair6 = TuplesKt.to("event_value", value);
                Pair pair7 = TuplesKt.to(Ac.RFQ3AA8.GTM_EVENT_ACTION_TRANSACTION_ID, value);
                Pair pair8 = TuplesKt.to("screenName", screenName);
                String lowerCase = "VERTICAL_NAME".toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                net.one97.paytm.gtm.LNd998w.g6RGH0(MapsKt.hashMapOf(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, TuplesKt.to(lowerCase, "TSC"), TuplesKt.to(GAUtil.EVENT, "custom_event")), "custom_event", false, true, false);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }

        @Override // Kn.N1vNRFSd
        public void openDeeplink(Context context, String deepLinkUrl, Bundle bundle) {
            Context context2;
            Objects.toString(bundle);
            if (context == null) {
                return;
            }
            try {
                net.one97.paytm.deeplink.Gyx10a.MY3jR mY3jR = net.one97.paytm.deeplink.Gyx10a.eszJ2B0a;
                if (deepLinkUrl == null) {
                    deepLinkUrl = "";
                }
                String str = deepLinkUrl;
                if (bundle == null) {
                    bundle = new Bundle();
                }
                context2 = context;
                try {
                    net.one97.paytm.deeplink.Gyx10a.MY3jR.qLLw0g(mY3jR, context2, str, bundle, null, 8, null);
                } catch (Exception unused) {
                    Toast.makeText(context2, "Unable to open link", 0).show();
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Exception unused2) {
                context2 = context;
            }
        }
    }

    @Override // net.one97.paytm.phoenix.provider.TextScannerProvider
    public Intent createTextScannerIntent(Activity activity, String scannerType, String title, Integer length, String regex, String helpImageUrl, String helpTitle, String helpSubtitle, String helpLink) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(scannerType, "scannerType");
        try {
            Kn.W7Cnq5.eszJ2B0a.aXYSYCVY(new SampleTextScannerJCommImpl());
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("scannerType", scannerType);
            if (length != null) {
                jSONObject.put("length", String.valueOf(length.intValue()));
            }
            if (title != null) {
                jSONObject.put("title", title);
            }
            if (title != null) {
                jSONObject.put("subTitle", title);
            }
            jSONObject.put("confidenceLevel", GTMLoader.pGHyP().kHUok5hr("confidenceLevel", "0.30"));
            jSONObject.put("processingIntervalMs", GTMLoader.pGHyP().kHUok5hr("processingIntervalMs", "100"));
            jSONObject.put("minSampleCount", GTMLoader.pGHyP().kHUok5hr("minSampleCount", "5"));
            jSONObject.put("maxSampleCount", GTMLoader.pGHyP().kHUok5hr("maxSampleCount", "10"));
            jSONObject.put("frequencyAnalysisTimeoutMs", GTMLoader.pGHyP().kHUok5hr("frequencyAnalysisTimeoutMs", "4000"));
            if ((helpImageUrl != null && helpImageUrl.length() != 0) || ((helpTitle != null && helpTitle.length() != 0) || ((helpSubtitle != null && helpSubtitle.length() != 0) || (helpLink != null && helpLink.length() != 0)))) {
                JSONObject jSONObject2 = new JSONObject();
                if (helpImageUrl != null) {
                    jSONObject2.put("image_url", helpImageUrl);
                }
                if (helpTitle != null) {
                    jSONObject2.put("title", helpTitle);
                }
                if (helpSubtitle != null) {
                    jSONObject2.put("subtitle", helpSubtitle);
                }
                if (helpLink != null) {
                    jSONObject2.put("knowmorelink", helpLink);
                }
                jSONObject.put("help", jSONObject2);
            }
            jSONObject.toString();
            Intent intent = new Intent();
            intent.setClassName(activity.getPackageName(), TextScannerWithScannerXActivity.class.getName());
            intent.putExtra(EXTRA_CONFIG_JSON, jSONObject.toString());
            return intent;
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    @Override // net.one97.paytm.phoenix.provider.TextScannerProvider
    public String extractScannedText(Intent resultIntent) {
        Intrinsics.checkNotNullParameter(resultIntent, "resultIntent");
        try {
            Objects.toString(resultIntent);
            Objects.toString(resultIntent.getExtras());
            Bundle extras = resultIntent.getExtras();
            if (extras != null) {
                extras.size();
                Iterator<String> it2 = extras.keySet().iterator();
                while (it2.hasNext()) {
                    Objects.toString(extras.get(it2.next()));
                }
            }
            String stringExtra = resultIntent.getStringExtra("scanned_text");
            resultIntent.getStringExtra(EXTRA_SCANNED_TEXT);
            resultIntent.getStringExtra(EXTRA_RESULT_TEXT);
            resultIntent.getStringExtra("SCANNED_TEXT");
            resultIntent.getStringExtra("text");
            return stringExtra;
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    @Override // net.one97.paytm.phoenix.provider.TextScannerProvider
    public Double getConfidenceScore(Intent resultIntent) {
        Intrinsics.checkNotNullParameter(resultIntent, "resultIntent");
        try {
            double doubleExtra = resultIntent.getDoubleExtra("CONFIDENCE_SCORE", -1.0d);
            if (doubleExtra >= 0.0d) {
                return Double.valueOf(doubleExtra);
            }
            float floatExtra = resultIntent.getFloatExtra("confidence", -1.0f);
            if (floatExtra >= 0.0f) {
                return Double.valueOf(floatExtra);
            }
            int intExtra = resultIntent.getIntExtra("CONFIDENCE", -1);
            if (intExtra >= 0) {
                return Double.valueOf(intExtra);
            }
            return null;
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    @Override // net.one97.paytm.phoenix.provider.TextScannerProvider
    public String getTextScannerActivityClassName() {
        return "net.one97.paytm.textscanner.TextScannerWithScannerXActivity";
    }

    @Override // net.one97.paytm.phoenix.provider.TextScannerProvider
    public boolean isTextScannerAvailable() {
        return Q6.LNd998w.oZ7qYn(CJRJarvisApplication.INSTANCE.aXYSYCVY());
    }
}
