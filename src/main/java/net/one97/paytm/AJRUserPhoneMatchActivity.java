package net.one97.paytm;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.android.volley.DefaultRetryPolicy;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.google.gson.Gson;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.nativesdk.NetworkHandler.VolleyPostRequest;
import net.one97.paytm.nativesdk.NetworkHandler.VolleyRequestQueue;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\b\u0007\b\u0007\u0018\u0000 )2\u00020\u0001:\u0001*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0011\u0010\u0003J!\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0016\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0019\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u0018J!\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010\"\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\t2\b\b\u0002\u0010!\u001a\u00020\tH\u0002¢\u0006\u0004\b\"\u0010#R\"\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010%R\u0016\u0010(\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010'¨\u0006+"}, d2 = {"Lnet/one97/paytm/AJRUserPhoneMatchActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "", "booleanResult", "", "njNibPNp", "(Z)V", "", "packageName", "ytgMq", "(Ljava/lang/String;)Z", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "mobileHashFromMerchant", "oldStrategy", "xnFvJEz", "(Ljava/lang/String;Z)V", "inputString", "nimiGA", "(Ljava/lang/String;)Ljava/lang/String;", "userMobileNumber", "ldrPnFf5", "key", "", "value", "i2VlO", "(Ljava/lang/String;Ljava/lang/Object;)V", "currentStep", "message", "vo5p9AUA", "(Ljava/lang/String;Ljava/lang/String;)V", "", "Ljava/util/Map;", "eventMap", "Z", "logInSent", "gmzPK", "MY3jR", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AJRUserPhoneMatchActivity extends PaytmActivity {
    public static final int zYD7SXW6 = 8;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Map eventMap = new LinkedHashMap();

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public boolean logInSent;

    public static final void fdmP9GD(VolleyError volleyError) {
        Objects.toString(volleyError);
    }

    public static /* synthetic */ void gmzPK(AJRUserPhoneMatchActivity aJRUserPhoneMatchActivity, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        aJRUserPhoneMatchActivity.vo5p9AUA(str, str2);
    }

    private final void njNibPNp(boolean booleanResult) {
        i2VlO("user_compare_result", Boolean.valueOf(booleanResult));
        gmzPK(this, "Check Done", null, 2, null);
        Intent intent = new Intent();
        intent.putExtra("IF_USER_MATCHES", booleanResult);
        setResult(-1, intent);
        finish();
    }

    public static /* synthetic */ void sRtu3PUY(AJRUserPhoneMatchActivity aJRUserPhoneMatchActivity, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        aJRUserPhoneMatchActivity.xnFvJEz(str, z10);
    }

    public static final void xINpNt2d(Object obj) {
        Objects.toString(obj);
    }

    private final boolean ytgMq(String packageName) {
        if (TextUtils.isEmpty(packageName)) {
            return false;
        }
        if (!GTMLoader.pGHyP().mK94T("verification_enabled_for_all_apps", false)) {
            return true;
        }
        String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("verification_allowed_packages", " ");
        if (TextUtils.isEmpty(strKHUok5hr)) {
            return false;
        }
        Intrinsics.checkNotNull(strKHUok5hr);
        List listSplit$default = StringsKt.split$default((CharSequence) StringsKt.replace$default(StringsKt.trim((CharSequence) strKHUok5hr).toString(), " ", "", false, 4, (Object) null), new String[]{","}, false, 0, 6, (Object) null);
        Objects.toString(listSplit$default);
        return CollectionsKt.contains(listSplit$default, packageName != null ? StringsKt.trim((CharSequence) packageName).toString() : null);
    }

    public final void i2VlO(String key, Object value) {
        try {
            this.eventMap.put(key, String.valueOf(value));
        } catch (Exception unused) {
        }
    }

    public final String ldrPnFf5(String userMobileNumber) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.reset();
            Charset UTF_8 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
            byte[] bytes = userMobileNumber.getBytes(UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            byte[] bArrDigest = messageDigest.digest(bytes);
            StringBuilder sb2 = new StringBuilder();
            for (byte b10 : bArrDigest) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                sb2.append(str);
            }
            return sb2.toString();
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    public final String nimiGA(String inputString) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.reset();
            Charset charset = Charsets.UTF_8;
            byte[] bytes = inputString.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            byte[] bArrDigest = messageDigest.digest(bytes);
            Intrinsics.checkNotNull(bArrDigest);
            return new String(bArrDigest, charset);
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        try {
            Map map = this.eventMap;
            map.put("env", "paytm_app_user_login_check_release");
            map.put("eventType", "logged_in_user_compare_event");
            map.put("paytm_app_version", p497q7.Lx1jI.aNB31q(this));
            map.put("device_model", p497q7.LNd998w.oyaOvpOs() + " " + p497q7.LNd998w.rtsRj());
            map.put("device_os", String.valueOf(p497q7.Lx1jI.wzitIAJ8()));
            map.put("timestamp", String.valueOf(System.currentTimeMillis()));
        } catch (Exception unused) {
        }
        setTheme(2132083414);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_phone_match);
        setRequestedOrientation(Build.VERSION.SDK_INT == 26 ? -1 : 1);
        if (savedInstanceState != null) {
            finish();
            return;
        }
        boolean zYtgMq = ytgMq(getCallingPackage());
        i2VlO("merchant_app_id", getCallingPackage());
        if (!zYtgMq) {
            vo5p9AUA("Package name validity check", "Package Name in INVALID");
            finish();
            return;
        }
        if (!p497q7.LNd998w.iQPti(this)) {
            i2VlO("login_check_message", "User is Logged out");
            njNibPNp(false);
            return;
        }
        String stringExtra = getIntent().hasExtra("USER_MOBILE_HASH_2") ? getIntent().getStringExtra("USER_MOBILE_HASH_2") : null;
        if (stringExtra != null && !StringsKt.isBlank(stringExtra)) {
            xnFvJEz(stringExtra, false);
            return;
        }
        String stringExtra2 = getIntent().hasExtra("USER_MOBILE_HASH") ? getIntent().getStringExtra("USER_MOBILE_HASH") : null;
        if (stringExtra2 != null && !StringsKt.isBlank(stringExtra2)) {
            sRtu3PUY(this, stringExtra2, false, 2, null);
        } else {
            i2VlO("login_check_message", "Hash from Merchant is Null");
            njNibPNp(false);
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.logInSent) {
            return;
        }
        vo5p9AUA("ON DESTROY", "Activity Destroyed Unexpectedly");
    }

    public final void vo5p9AUA(String currentStep, String message) {
        if (this.logInSent) {
            return;
        }
        this.logInSent = true;
        try {
            this.eventMap.put("login_check_current_step", currentStep);
            if (message.length() > 0) {
                this.eventMap.put("login_check_message", message);
            }
            VolleyPostRequest volleyPostRequest = new VolleyPostRequest(1, "https://securegw.paytm.in/ui/logger", null, null, new Gson().toJson(this.eventMap), new Response.Listener() { // from class: net.one97.paytm.QLaNltKD
                @Override // com.android.volley.Response.Listener
                public final void onResponse(Object obj) {
                    AJRUserPhoneMatchActivity.xINpNt2d(obj);
                }
            }, new Response.ErrorListener() { // from class: net.one97.paytm.YcaGN
                @Override // com.android.volley.Response.ErrorListener
                public final void onErrorResponse(VolleyError volleyError) {
                    AJRUserPhoneMatchActivity.fdmP9GD(volleyError);
                }
            }, String.class);
            volleyPostRequest.setRequestPriority(Request.Priority.LOW);
            volleyPostRequest.setRetryPolicy(new DefaultRetryPolicy(2500, 2, 1.0f));
            VolleyRequestQueue.getInstance(getApplicationContext()).addToRequestQueue(volleyPostRequest);
        } catch (Exception unused) {
        }
    }

    public final void xnFvJEz(String mobileHashFromMerchant, boolean oldStrategy) {
        String strNimiGA;
        i2VlO("merchant_hash", mobileHashFromMerchant);
        String strJQ1un5PA = p497q7.Lx1jI.jQ1un5PA(this);
        if (strJQ1un5PA != null) {
            i2VlO("paytm_user_mobile", strJQ1un5PA);
            strNimiGA = oldStrategy ? nimiGA(strJQ1un5PA) : ldrPnFf5(strJQ1un5PA);
            i2VlO("paytm_user_hash", strNimiGA);
        } else {
            strNimiGA = null;
        }
        if (strNimiGA != null) {
            njNibPNp(strNimiGA.equals(mobileHashFromMerchant));
        } else {
            i2VlO("login_check_message", "Paytm user hash is null");
            njNibPNp(false);
        }
    }
}
