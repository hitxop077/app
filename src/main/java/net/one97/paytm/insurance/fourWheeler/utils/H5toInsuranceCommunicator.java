package net.one97.paytm.insurance.fourWheeler.utils;

import android.app.Activity;
import android.app.DownloadManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import android.webkit.URLUtil;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.gson.Gson;
import com.google.gson.JsonParser;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.R;
import net.one97.paytm.common.entity.recharge.CJRRechargePayment;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.modal.sfcommon.Item;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p013aa.MY3jR;
import p017ae.AAnYcst;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0011\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0015\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000e¢\u0006\u0004\b\u0015\u0010\u0012J%\u0010\u0017\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000e¢\u0006\u0004\b\u0017\u0010\u0012J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u0018¢\u0006\u0004\b\u001e\u0010\u001fJ)\u0010%\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 2\b\u0010$\u001a\u0004\u0018\u00010#H\u0014¢\u0006\u0004\b%\u0010&J\u001b\u0010'\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b'\u0010(J\u0019\u0010)\u001a\u00020\u00062\b\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u000eH\u0002¢\u0006\u0004\b,\u0010-¨\u0006."}, d2 = {"Lnet/one97/paytm/insurance/fourWheeler/utils/H5toInsuranceCommunicator;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Activity;", "activity", ScanNPayPaymentsConstants.KEY_BUNDLE, "iu8f9oI", "(Landroid/app/Activity;Landroid/os/Bundle;)V", "", "orderId", "insuranceType", "vX83xAS8", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)V", "mDownloadUrl", "title", "uahdTd", "url", "dalcauvV", "", "o", "dPwO8aR", "(Ljava/lang/Object;)Ljava/lang/Object;", "array", "Lorg/json/JSONArray;", "jeZdGEk", "(Ljava/lang/Object;)Lorg/json/JSONArray;", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "mHsPVeZ1", "(Landroid/os/Bundle;)Ljava/lang/String;", "gQqCm", "(Landroid/content/Intent;)V", "mOrderID", "gSaZIdj", "(Ljava/lang/String;)V", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class H5toInsuranceCommunicator extends AppCompatActivity {
    public final Object dPwO8aR(Object o10) {
        if (o10 == null) {
            return JSONObject.NULL;
        }
        if ((o10 instanceof JSONArray) || (o10 instanceof JSONObject) || Intrinsics.areEqual(o10, JSONObject.NULL)) {
            return o10;
        }
        try {
            if (o10 instanceof Collection) {
                return new JSONArray((Collection) o10);
            }
            if (o10.getClass().isArray()) {
                return jeZdGEk(o10);
            }
            if (o10 instanceof Map) {
                return new JSONObject((Map) o10);
            }
            if ((o10 instanceof Boolean) || (o10 instanceof Byte) || (o10 instanceof Character) || (o10 instanceof Double) || (o10 instanceof Float) || (o10 instanceof Integer) || (o10 instanceof Long) || (o10 instanceof Short) || (o10 instanceof String)) {
                return o10;
            }
            String name = o10.getClass().getPackage().getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (StringsKt.startsWith$default(name, "java.", false, 2, (Object) null)) {
                return o10.toString();
            }
            return null;
        } catch (Exception unused) {
        }
    }

    public final void dalcauvV(Activity activity, String url, String title) {
        Intent intent;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(title, "title");
        HashMap map = new HashMap(2);
        map.put("url", url);
        map.put("title", title);
        String str = (String) map.get("url");
        String str2 = (String) map.get("title");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            intent = new Intent(activity, Class.forName(AAnYcst.aXYSYCVY().getEmbedWebViewClassName()));
        } catch (ClassNotFoundException e10) {
            e10.getLocalizedMessage();
            intent = null;
        }
        if (intent != null) {
            intent.putExtra("url", str);
            intent.putExtra("title", str2);
            activity.startActivity(intent);
        }
    }

    public final void gQqCm(Intent data) {
        if (data != null) {
            String stringExtra = data.getStringExtra("order_id");
            boolean booleanExtra = data.getBooleanExtra(SFMiYa.EXTRA_IS_CANCEL, false);
            if (booleanExtra) {
                finish();
            } else {
                if (booleanExtra) {
                    return;
                }
                finish();
                if (stringExtra != null) {
                    gSaZIdj(stringExtra);
                }
            }
        }
    }

    public final void iu8f9oI(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String string = bundle.getString("target", "");
        if (string != null) {
            switch (string.hashCode()) {
                case -1449401609:
                    if (string.equals("insOpenUrl")) {
                        String asString = new JsonParser().parse(mHsPVeZ1(bundle)).getAsJsonObject().get("url").getAsString();
                        Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
                        String asString2 = new JsonParser().parse(mHsPVeZ1(bundle)).getAsJsonObject().get("title").getAsString();
                        Intrinsics.checkNotNullExpressionValue(asString2, "getAsString(...)");
                        dalcauvV(activity, asString, asString2);
                        finish();
                        return;
                    }
                    return;
                case -1337282948:
                    if (string.equals("insDownloadPDF")) {
                        String asString3 = new JsonParser().parse(mHsPVeZ1(bundle)).getAsJsonObject().get("url").getAsString();
                        Intrinsics.checkNotNullExpressionValue(asString3, "getAsString(...)");
                        String asString4 = new JsonParser().parse(mHsPVeZ1(bundle)).getAsJsonObject().get("title").getAsString();
                        Intrinsics.checkNotNullExpressionValue(asString4, "getAsString(...)");
                        uahdTd(this, asString3, asString4);
                        finish();
                        return;
                    }
                    return;
                case -1334939880:
                    string.equals("insOpenCSTScreen");
                    return;
                case -731041269:
                    if (string.equals("insProceedToPayment")) {
                        CJRRechargePayment cJRRechargePayment = new CJRRechargePayment();
                        cJRRechargePayment.parseJSONObject(new JSONObject(mHsPVeZ1(bundle)).getString("checkout"));
                        if (new JsonParser().parse(mHsPVeZ1(bundle)).getAsJsonObject().get("configuration") == null) {
                            AAnYcst.aXYSYCVY().openPaymentPage(this, cJRRechargePayment);
                            return;
                        } else {
                            MY3jR mY3jR = MY3jR.eszJ2B0a;
                            android.support.v4.media.MY3jR.eszJ2B0a(new Gson().fromJson(new JsonParser().parse(mHsPVeZ1(bundle)).getAsJsonObject().get("configuration").getAsString(), Yd.MY3jR.class));
                            throw null;
                        }
                    }
                    return;
                case -467819670:
                    if (string.equals("insShowErrorToast")) {
                        if (bundle.get("message") != null) {
                            String strValueOf = String.valueOf(bundle.get("message"));
                            if (!TextUtils.isEmpty(strValueOf)) {
                                Toast.makeText(this, strValueOf, 0).show();
                            }
                        }
                        finish();
                        return;
                    }
                    return;
                case 1657675760:
                    if (string.equals("insOpenOrderSummary")) {
                        String asString5 = new JsonParser().parse(mHsPVeZ1(bundle)).getAsJsonObject().get("orderId").getAsString();
                        Intrinsics.checkNotNullExpressionValue(asString5, "getAsString(...)");
                        String asString6 = new JsonParser().parse(mHsPVeZ1(bundle)).getAsJsonObject().get("type").getAsString();
                        Intrinsics.checkNotNullExpressionValue(asString6, "getAsString(...)");
                        vX83xAS8(activity, asString5, asString6);
                        finish();
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }

    public final JSONArray jeZdGEk(Object array) throws JSONException {
        Intrinsics.checkNotNullParameter(array, "array");
        JSONArray jSONArray = new JSONArray();
        if (!array.getClass().isArray()) {
            throw new JSONException("Not a primitive array: " + array.getClass());
        }
        for (Object obj : (Object[]) array) {
            jSONArray.put(dPwO8aR(obj));
        }
        return jSONArray;
    }

    public final String mHsPVeZ1(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        for (String str : bundle.keySet()) {
            bundle.get(str);
            try {
                jSONObject.put(str, dPwO8aR(bundle.get(str)));
            } catch (JSONException e10) {
                e10.getLocalizedMessage();
                Unit unit = Unit.INSTANCE;
            }
        }
        return jSONObject.toString();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 344) {
            gQqCm(data);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_insurance_h5);
        Bundle bundleExtra = getIntent().getBundleExtra("data");
        if (bundleExtra != null) {
            iu8f9oI(this, bundleExtra);
        }
    }

    public final void uahdTd(final Activity activity, String mDownloadUrl, String title) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(mDownloadUrl, "mDownloadUrl");
        Intrinsics.checkNotNullParameter(title, "title");
        if (TextUtils.isEmpty(mDownloadUrl)) {
            return;
        }
        try {
            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(mDownloadUrl));
            request.allowScanningByMediaScanner();
            request.setNotificationVisibility(1);
            String strGuessFileName = URLUtil.guessFileName(mDownloadUrl, null, MimeTypeMap.getFileExtensionFromUrl(mDownloadUrl));
            request.setDestinationInExternalFilesDir(activity, Environment.DIRECTORY_DOWNLOADS, strGuessFileName + ".pdf");
            DownloadManager downloadManager = (DownloadManager) activity.getSystemService(Item.CTA_URL_TYPE_DOWNLOAD);
            activity.registerReceiver(new BroadcastReceiver() { // from class: net.one97.paytm.insurance.fourWheeler.utils.H5toInsuranceCommunicator$downloadPDF$1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(intent, "intent");
                    Toast.makeText(context, "Pdf download complete.", 1).show();
                    activity.finish();
                }
            }, new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"));
            if (downloadManager != null) {
                downloadManager.enqueue(request);
            }
        } catch (Exception unused) {
        }
    }

    public final void vX83xAS8(Activity activity, String orderId, String insuranceType) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(insuranceType, "insuranceType");
        Zd.MY3jR mY3jRAXYSYCVY = AAnYcst.aXYSYCVY();
        long jDoubleValue = (long) Double.valueOf(insuranceType).doubleValue();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(jDoubleValue);
        mY3jRAXYSYCVY.openOrderSummary(activity, sb2.toString(), orderId);
    }

    public final void gSaZIdj(String mOrderID) {
    }
}
