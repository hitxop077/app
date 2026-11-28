package net.one97.paytm.phoenix.plugin;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.sprint.sdk.analytics.SprintAnalyticsParams;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Observable;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.R;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.common.entity.PSPInfo;
import net.one97.paytm.common.entity.shopping.CJRUrlUtmData;
import net.one97.paytm.oauth.fragment.AppLockBottomSheetFragment;
import net.one97.paytm.oauth.utils.OAuthUtils;
import net.one97.paytm.phoenix.api.H5Event;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class PaytmInvokeAuthSDK extends net.one97.paytm.phoenix.core.AAnYcst {
    public Fi.RFQ3AA8 njNibPNp;
    public final String vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class AXWzg4r implements net.one97.paytm.oauth.h5.XR9Xco {
        public final /* synthetic */ Fi.RFQ3AA8 aXYSYCVY;
        public final /* synthetic */ H5Event eLbhX59K;

        public AXWzg4r(Fi.RFQ3AA8 rfq3aa8, H5Event h5Event) {
            this.aXYSYCVY = rfq3aa8;
            this.eLbhX59K = h5Event;
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void eszJ2B0a(Bundle bundle) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("data", PaytmInvokeAuthSDK.this.bsO5Vo(bundle, false));
            this.aXYSYCVY.zDWsfFRp(this.eLbhX59K, jSONObject);
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void onSuccess(Bundle bundle) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("data", PaytmInvokeAuthSDK.this.bsO5Vo(bundle, true));
            this.aXYSYCVY.zDWsfFRp(this.eLbhX59K, jSONObject);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class AliKj1I implements net.one97.paytm.oauth.h5.XR9Xco {
        public final /* synthetic */ H5Event aXYSYCVY;
        public final /* synthetic */ Fi.RFQ3AA8 eszJ2B0a;

        public AliKj1I(Fi.RFQ3AA8 rfq3aa8, H5Event h5Event) {
            this.eszJ2B0a = rfq3aa8;
            this.aXYSYCVY = h5Event;
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void eszJ2B0a(Bundle bundle) throws JSONException {
            String string;
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", false);
            int i10 = bundle != null ? bundle.getInt("failure") : 0;
            if (bundle == null || (string = bundle.getString("reason")) == null) {
                string = "";
            }
            jSONObject2.put("errorMsg", string);
            jSONObject2.put("failureState", i10);
            jSONObject.put("data", jSONObject2);
            this.eszJ2B0a.zDWsfFRp(this.aXYSYCVY, jSONObject);
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void onSuccess(Bundle bundle) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", true);
            jSONObject.put("data", jSONObject2);
            this.eszJ2B0a.zDWsfFRp(this.aXYSYCVY, jSONObject);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class Bv3FS implements net.one97.paytm.oauth.h5.XR9Xco {
        public final /* synthetic */ H5Event aXYSYCVY;
        public final /* synthetic */ Fi.RFQ3AA8 eszJ2B0a;

        public Bv3FS(Fi.RFQ3AA8 rfq3aa8, H5Event h5Event) {
            this.eszJ2B0a = rfq3aa8;
            this.aXYSYCVY = h5Event;
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void eszJ2B0a(Bundle bundle) throws JSONException {
            String string;
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", false);
            int i10 = bundle != null ? bundle.getInt("failure") : 0;
            if (bundle == null || (string = bundle.getString("reason")) == null) {
                string = "";
            }
            jSONObject2.put("errorMsg", string);
            jSONObject2.put("failureState", i10);
            jSONObject.put("data", jSONObject2);
            this.eszJ2B0a.zDWsfFRp(this.aXYSYCVY, jSONObject);
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void onSuccess(Bundle bundle) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", true);
            jSONObject.put("data", jSONObject2);
            this.eszJ2B0a.zDWsfFRp(this.aXYSYCVY, jSONObject);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class GU39Hcg implements net.one97.paytm.oauth.h5.XR9Xco {
        public final /* synthetic */ H5Event aXYSYCVY;
        public final /* synthetic */ Fi.RFQ3AA8 eszJ2B0a;

        public GU39Hcg(Fi.RFQ3AA8 rfq3aa8, H5Event h5Event) {
            this.eszJ2B0a = rfq3aa8;
            this.aXYSYCVY = h5Event;
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void eszJ2B0a(Bundle bundle) throws JSONException {
            String string;
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", false);
            int i10 = bundle != null ? bundle.getInt("failure") : 0;
            if (bundle == null || (string = bundle.getString("reason")) == null) {
                string = "";
            }
            jSONObject2.put("errorMsg", string);
            jSONObject2.put("failureState", i10);
            jSONObject.put("data", jSONObject2);
            this.eszJ2B0a.zDWsfFRp(this.aXYSYCVY, jSONObject);
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void onSuccess(Bundle bundle) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", bundle != null ? Boolean.valueOf(bundle.getBoolean("airplane_mode")) : null);
            jSONObject.put("data", jSONObject2);
            this.eszJ2B0a.zDWsfFRp(this.aXYSYCVY, jSONObject);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class Gyx10a implements net.one97.paytm.oauth.h5.XR9Xco {
        public final /* synthetic */ H5Event aXYSYCVY;
        public final /* synthetic */ Fi.RFQ3AA8 eszJ2B0a;

        public Gyx10a(Fi.RFQ3AA8 rfq3aa8, H5Event h5Event) {
            this.eszJ2B0a = rfq3aa8;
            this.aXYSYCVY = h5Event;
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void eszJ2B0a(Bundle bundle) throws JSONException {
            String string;
            String string2;
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", false);
            int i10 = bundle != null ? bundle.getInt("failure") : 0;
            String str = "";
            if (bundle == null || (string = bundle.getString("reason")) == null) {
                string = "";
            }
            jSONObject2.put("errorMsg", string);
            if (bundle != null && (string2 = bundle.getString("sms_data", "")) != null) {
                str = string2;
            }
            jSONObject2.put("sms_data", str);
            jSONObject2.put("failureState", i10);
            jSONObject.put("data", jSONObject2);
            this.eszJ2B0a.zDWsfFRp(this.aXYSYCVY, jSONObject);
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void onSuccess(Bundle bundle) throws JSONException {
            String string;
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", true);
            String str = "";
            if (bundle != null && (string = bundle.getString("sms_data", "")) != null) {
                str = string;
            }
            jSONObject2.put("sms_data", str);
            jSONObject.put("data", jSONObject2);
            this.eszJ2B0a.zDWsfFRp(this.aXYSYCVY, jSONObject);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class H8UuVVi implements net.one97.paytm.oauth.h5.XR9Xco {
        public final /* synthetic */ H5Event aXYSYCVY;
        public final /* synthetic */ PaytmInvokeAuthSDK eLbhX59K;
        public final /* synthetic */ Fi.RFQ3AA8 eszJ2B0a;

        public H8UuVVi(Fi.RFQ3AA8 rfq3aa8, H5Event h5Event, PaytmInvokeAuthSDK paytmInvokeAuthSDK) {
            this.eszJ2B0a = rfq3aa8;
            this.aXYSYCVY = h5Event;
            this.eLbhX59K = paytmInvokeAuthSDK;
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void eszJ2B0a(Bundle bundle) throws JSONException {
            String string;
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", false);
            jSONObject2.put("public_key", (Object) null);
            int i10 = bundle != null ? bundle.getInt("failure") : 0;
            if (bundle == null || (string = bundle.getString("reason")) == null) {
                string = "";
            }
            jSONObject2.put("errorMsg", string);
            jSONObject2.put("failureState", i10);
            jSONObject.put("data", jSONObject2);
            this.eszJ2B0a.zDWsfFRp(this.aXYSYCVY, jSONObject);
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void onSuccess(Bundle bundle) throws JSONException {
            String unused = this.eLbhX59K.vo5p9AUA;
            String string = bundle != null ? bundle.getString("public_key") : null;
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", true);
            jSONObject2.put("public_key", string);
            jSONObject.put("data", jSONObject2);
            this.eszJ2B0a.zDWsfFRp(this.aXYSYCVY, jSONObject);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW implements net.one97.paytm.oauth.h5.XR9Xco {
        public final /* synthetic */ H5Event aXYSYCVY;
        public final /* synthetic */ Fi.RFQ3AA8 eszJ2B0a;

        public HicDZW(Fi.RFQ3AA8 rfq3aa8, H5Event h5Event) {
            this.eszJ2B0a = rfq3aa8;
            this.aXYSYCVY = h5Event;
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void eszJ2B0a(Bundle bundle) throws JSONException {
            String string;
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", false);
            int i10 = bundle != null ? bundle.getInt("failure") : 0;
            if (bundle == null || (string = bundle.getString("reason")) == null) {
                string = "";
            }
            jSONObject2.put("errorMsg", string);
            jSONObject2.put("failureState", i10);
            jSONObject.put("data", jSONObject2);
            this.eszJ2B0a.zDWsfFRp(this.aXYSYCVY, jSONObject);
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void onSuccess(Bundle bundle) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            String string = bundle != null ? bundle.getString("country_iso_details") : null;
            jSONObject2.put("success", true);
            jSONObject2.put("sim_network_iso_details", string);
            jSONObject.put("data", jSONObject2);
            this.eszJ2B0a.zDWsfFRp(this.aXYSYCVY, jSONObject);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class IMpOqqn implements net.one97.paytm.oauth.h5.XR9Xco {
        public final /* synthetic */ H5Event aXYSYCVY;
        public final /* synthetic */ Fi.RFQ3AA8 eszJ2B0a;

        public IMpOqqn(Fi.RFQ3AA8 rfq3aa8, H5Event h5Event) {
            this.eszJ2B0a = rfq3aa8;
            this.aXYSYCVY = h5Event;
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void eszJ2B0a(Bundle bundle) throws JSONException {
            String string;
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", false);
            int i10 = bundle != null ? bundle.getInt("failure") : 0;
            if (bundle == null || (string = bundle.getString("reason")) == null) {
                string = "";
            }
            jSONObject2.put("errorMsg", string);
            jSONObject2.put("failureState", i10);
            jSONObject.put("data", jSONObject2);
            this.eszJ2B0a.zDWsfFRp(this.aXYSYCVY, jSONObject);
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void onSuccess(Bundle bundle) throws JSONException {
            String string;
            String string2;
            String string3;
            String string4;
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", true);
            String str = "";
            if (bundle == null || (string = bundle.getString("otp")) == null) {
                string = "";
            }
            jSONObject2.put("otp", string);
            if (bundle == null || (string2 = bundle.getString("otp_read_type")) == null) {
                string2 = "";
            }
            jSONObject2.put("otp_read_type", string2);
            if (bundle == null || (string3 = bundle.getString("otp_message")) == null) {
                string3 = "";
            }
            jSONObject2.put("otp_message", string3);
            if (bundle != null && (string4 = bundle.getString("sms_sender_id")) != null) {
                str = string4;
            }
            jSONObject2.put("sms_sender_id", str);
            jSONObject.put("data", jSONObject2);
            jSONObject.toString();
            this.eszJ2B0a.zDWsfFRp(this.aXYSYCVY, jSONObject);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class ItX6BnZf implements net.one97.paytm.oauth.h5.XR9Xco {
        public final /* synthetic */ H5Event aXYSYCVY;
        public final /* synthetic */ Fi.RFQ3AA8 eszJ2B0a;

        public ItX6BnZf(Fi.RFQ3AA8 rfq3aa8, H5Event h5Event) {
            this.eszJ2B0a = rfq3aa8;
            this.aXYSYCVY = h5Event;
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void eszJ2B0a(Bundle bundle) throws JSONException {
            String string;
            String string2;
            String string3;
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", false);
            String str = "";
            if (bundle == null || (string = bundle.getString("reason")) == null) {
                string = "";
            }
            if (bundle == null || (string2 = bundle.getString(SprintAnalyticsParams.ERROR_TYPE)) == null) {
                string2 = "";
            }
            if (bundle != null && (string3 = bundle.getString("deb_fail_reason")) != null) {
                str = string3;
            }
            if (string.length() <= 0) {
                string = string2;
            }
            jSONObject2.put(SprintAnalyticsParams.ERROR_TYPE, string);
            jSONObject2.put("deb_fail_reason", str);
            jSONObject.put("data", jSONObject2);
            this.eszJ2B0a.zDWsfFRp(this.aXYSYCVY, jSONObject);
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void onSuccess(Bundle bundle) throws JSONException {
            Object serializable;
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", true);
            p475pg.XR9Xco[] xR9XcoArr = null;
            if (bundle != null) {
                net.one97.paytm.oauth.utils.XR9Xco xR9Xco = net.one97.paytm.oauth.utils.XR9Xco.eszJ2B0a;
                if (Build.VERSION.SDK_INT >= 33) {
                    serializable = bundle.getSerializable("psp_info", p475pg.XR9Xco[].class);
                } else {
                    Serializable serializable2 = bundle.getSerializable("psp_info");
                    serializable = (p475pg.XR9Xco[]) (serializable2 instanceof p475pg.XR9Xco[] ? serializable2 : null);
                }
                xR9XcoArr = (p475pg.XR9Xco[]) serializable;
            }
            if (xR9XcoArr != null) {
                if (!(xR9XcoArr.length == 0)) {
                    jSONObject2.put("psp_info", new JSONArray(new Gson().toJson(xR9XcoArr)));
                }
            }
            jSONObject.put("data", jSONObject2);
            this.eszJ2B0a.zDWsfFRp(this.aXYSYCVY, jSONObject);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class JQAVH implements net.one97.paytm.oauth.h5.XR9Xco {
        public final /* synthetic */ H5Event aXYSYCVY;
        public final /* synthetic */ JSONObject eLbhX59K;
        public final /* synthetic */ Fi.RFQ3AA8 eszJ2B0a;

        public JQAVH(Fi.RFQ3AA8 rfq3aa8, H5Event h5Event, JSONObject jSONObject) {
            this.eszJ2B0a = rfq3aa8;
            this.aXYSYCVY = h5Event;
            this.eLbhX59K = jSONObject;
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void eszJ2B0a(Bundle bundle) throws JSONException {
            String string;
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", false);
            int i10 = bundle != null ? bundle.getInt("failure") : 0;
            if (bundle == null || (string = bundle.getString("reason")) == null) {
                string = "";
            }
            jSONObject2.put("errorMsg", string);
            jSONObject2.put("failureState", i10);
            jSONObject.put("data", jSONObject2);
            this.eszJ2B0a.zDWsfFRp(this.aXYSYCVY, jSONObject);
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void onSuccess(Bundle bundle) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", true);
            jSONObject.put("data", this.eLbhX59K);
            this.eszJ2B0a.zDWsfFRp(this.aXYSYCVY, jSONObject);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class Jg4Z0Io9 implements net.one97.paytm.oauth.h5.XR9Xco {
        public final /* synthetic */ Fi.RFQ3AA8 aXYSYCVY;
        public final /* synthetic */ H5Event eLbhX59K;

        public Jg4Z0Io9(Fi.RFQ3AA8 rfq3aa8, H5Event h5Event) {
            this.aXYSYCVY = rfq3aa8;
            this.eLbhX59K = h5Event;
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void eszJ2B0a(Bundle bundle) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("data", PaytmInvokeAuthSDK.this.bsO5Vo(bundle, false));
            this.aXYSYCVY.zDWsfFRp(this.eLbhX59K, jSONObject);
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void onSuccess(Bundle bundle) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("data", PaytmInvokeAuthSDK.this.bsO5Vo(bundle, true));
            this.aXYSYCVY.zDWsfFRp(this.eLbhX59K, jSONObject);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class JmXmcSi implements net.one97.paytm.oauth.h5.XR9Xco {
        public final /* synthetic */ Fi.RFQ3AA8 aXYSYCVY;
        public final /* synthetic */ H5Event eLbhX59K;

        public JmXmcSi(Fi.RFQ3AA8 rfq3aa8, H5Event h5Event) {
            this.aXYSYCVY = rfq3aa8;
            this.eLbhX59K = h5Event;
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void eszJ2B0a(Bundle bundle) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("data", PaytmInvokeAuthSDK.this.bsO5Vo(bundle, false));
            this.aXYSYCVY.zDWsfFRp(this.eLbhX59K, jSONObject);
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void onSuccess(Bundle bundle) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("data", PaytmInvokeAuthSDK.this.bsO5Vo(bundle, true));
            this.aXYSYCVY.zDWsfFRp(this.eLbhX59K, jSONObject);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class LNd998w implements net.one97.paytm.oauth.h5.XR9Xco {
        public final /* synthetic */ H5Event aXYSYCVY;
        public final /* synthetic */ Fi.RFQ3AA8 eszJ2B0a;

        public LNd998w(Fi.RFQ3AA8 rfq3aa8, H5Event h5Event) {
            this.eszJ2B0a = rfq3aa8;
            this.aXYSYCVY = h5Event;
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void eszJ2B0a(Bundle bundle) throws JSONException {
            String string;
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", false);
            int i10 = bundle != null ? bundle.getInt("failure") : 0;
            if (bundle == null || (string = bundle.getString("reason")) == null) {
                string = "";
            }
            jSONObject2.put("errorMsg", string);
            jSONObject2.put("failureState", i10);
            jSONObject.put("data", jSONObject2);
            this.eszJ2B0a.zDWsfFRp(this.aXYSYCVY, jSONObject);
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void onSuccess(Bundle bundle) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", true);
            jSONObject.put("data", jSONObject2);
            this.eszJ2B0a.zDWsfFRp(this.aXYSYCVY, jSONObject);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class LksRT6 implements net.one97.paytm.oauth.h5.XR9Xco {
        public final /* synthetic */ H5Event aXYSYCVY;
        public final /* synthetic */ Fi.RFQ3AA8 eszJ2B0a;

        public LksRT6(Fi.RFQ3AA8 rfq3aa8, H5Event h5Event) {
            this.eszJ2B0a = rfq3aa8;
            this.aXYSYCVY = h5Event;
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void eszJ2B0a(Bundle bundle) throws JSONException {
            String string;
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", false);
            jSONObject2.put("is_public_key_generated", false);
            int i10 = bundle != null ? bundle.getInt("failure") : 0;
            if (bundle == null || (string = bundle.getString("reason")) == null) {
                string = "";
            }
            jSONObject2.put("errorMsg", string);
            jSONObject2.put("failureState", i10);
            jSONObject.put("data", jSONObject2);
            this.eszJ2B0a.zDWsfFRp(this.aXYSYCVY, jSONObject);
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void onSuccess(Bundle bundle) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", true);
            jSONObject2.put("is_public_key_generated", true);
            jSONObject.put("data", jSONObject2);
            this.eszJ2B0a.zDWsfFRp(this.aXYSYCVY, jSONObject);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class Lx1jI implements net.one97.paytm.oauth.h5.XR9Xco {
        public final /* synthetic */ H5Event aXYSYCVY;
        public final /* synthetic */ Fi.RFQ3AA8 eszJ2B0a;

        public Lx1jI(Fi.RFQ3AA8 rfq3aa8, H5Event h5Event) {
            this.eszJ2B0a = rfq3aa8;
            this.aXYSYCVY = h5Event;
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void eszJ2B0a(Bundle bundle) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", false);
            jSONObject2.put("errorMsg", "parent trace null");
            jSONObject.put("data", jSONObject2);
            this.eszJ2B0a.zDWsfFRp(this.aXYSYCVY, jSONObject);
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void onSuccess(Bundle bundle) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", true);
            jSONObject.put("data", jSONObject2);
            this.eszJ2B0a.zDWsfFRp(this.aXYSYCVY, jSONObject);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class MY3jR implements AppLockBottomSheetFragment.MY3jR {
        public final /* synthetic */ Fi.RFQ3AA8 aXYSYCVY;
        public final /* synthetic */ H5Event eLbhX59K;

        public MY3jR(Fi.RFQ3AA8 rfq3aa8, H5Event h5Event) {
            this.aXYSYCVY = rfq3aa8;
            this.eLbhX59K = h5Event;
        }

        @Override // net.one97.paytm.oauth.fragment.AppLockBottomSheetFragment.MY3jR
        public void eszJ2B0a() throws JSONException {
            String unused = PaytmInvokeAuthSDK.this.vo5p9AUA;
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", false);
            jSONObject.put("data", jSONObject2);
            this.aXYSYCVY.zDWsfFRp(this.eLbhX59K, jSONObject);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class N1vNRFSd implements net.one97.paytm.oauth.h5.XR9Xco {
        public final /* synthetic */ H5Event aXYSYCVY;
        public final /* synthetic */ Fi.RFQ3AA8 eszJ2B0a;

        public N1vNRFSd(Fi.RFQ3AA8 rfq3aa8, H5Event h5Event) {
            this.eszJ2B0a = rfq3aa8;
            this.aXYSYCVY = h5Event;
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void eszJ2B0a(Bundle bundle) throws JSONException {
            String string;
            String string2;
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", false);
            String str = "";
            if (bundle == null || (string = bundle.getString("reason")) == null) {
                string = "";
            }
            if (bundle != null && (string2 = bundle.getString(SprintAnalyticsParams.ERROR_TYPE)) != null) {
                str = string2;
            }
            if (string.length() <= 0) {
                string = str;
            }
            jSONObject2.put(SprintAnalyticsParams.ERROR_TYPE, string);
            jSONObject.put("data", jSONObject2);
            this.eszJ2B0a.zDWsfFRp(this.aXYSYCVY, jSONObject);
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void onSuccess(Bundle bundle) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", true);
            jSONObject.put("data", jSONObject2);
            this.eszJ2B0a.zDWsfFRp(this.aXYSYCVY, jSONObject);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class NUIvmoc implements net.one97.paytm.oauth.h5.XR9Xco {
        public final /* synthetic */ H5Event aXYSYCVY;
        public final /* synthetic */ Fi.RFQ3AA8 eszJ2B0a;

        public NUIvmoc(Fi.RFQ3AA8 rfq3aa8, H5Event h5Event) {
            this.eszJ2B0a = rfq3aa8;
            this.aXYSYCVY = h5Event;
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void eszJ2B0a(Bundle bundle) throws JSONException {
            String string;
            String string2;
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", false);
            String str = "";
            Object objValueOf = bundle != null ? Boolean.valueOf(bundle.getBoolean("is_mobile_data_on", false)) : "";
            Object objValueOf2 = bundle != null ? Boolean.valueOf(bundle.getBoolean("mobile_data_enabled_for_sub_id", false)) : "";
            if (bundle == null || (string = bundle.getString("reason")) == null) {
                string = "";
            }
            if (bundle != null && (string2 = bundle.getString(SprintAnalyticsParams.ERROR_TYPE)) != null) {
                str = string2;
            }
            jSONObject2.put("is_mobile_data_on", objValueOf);
            jSONObject2.put("mobile_data_enabled_for_sub_id", objValueOf2);
            if (bundle != null && bundle.containsKey("default_data_subscription_id")) {
                jSONObject2.put("default_data_subscription_id", bundle.getInt("default_data_subscription_id"));
            }
            if (string.length() <= 0) {
                string = str;
            }
            jSONObject2.put(SprintAnalyticsParams.ERROR_TYPE, string);
            jSONObject.put("data", jSONObject2);
            Fi.RFQ3AA8 rfq3aa8 = this.eszJ2B0a;
            if (rfq3aa8 != null) {
                rfq3aa8.zDWsfFRp(this.aXYSYCVY, jSONObject);
            }
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void onSuccess(Bundle bundle) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            Object objValueOf = bundle != null ? Boolean.valueOf(bundle.getBoolean("is_mobile_data_on", false)) : "";
            Object objValueOf2 = bundle != null ? Boolean.valueOf(bundle.getBoolean("mobile_data_enabled_for_sub_id", false)) : "";
            jSONObject2.put("is_mobile_data_on", objValueOf);
            jSONObject2.put("mobile_data_enabled_for_sub_id", objValueOf2);
            if (bundle != null && bundle.containsKey("default_data_subscription_id")) {
                jSONObject2.put("default_data_subscription_id", bundle.getInt("default_data_subscription_id"));
            }
            jSONObject2.put("success", true);
            jSONObject.put("data", jSONObject2);
            Fi.RFQ3AA8 rfq3aa8 = this.eszJ2B0a;
            if (rfq3aa8 != null) {
                rfq3aa8.zDWsfFRp(this.aXYSYCVY, jSONObject);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class O5Z56VT6 implements net.one97.paytm.oauth.h5.XR9Xco {
        public final /* synthetic */ Fi.RFQ3AA8 aXYSYCVY;
        public final /* synthetic */ H5Event eLbhX59K;

        public O5Z56VT6(Fi.RFQ3AA8 rfq3aa8, H5Event h5Event) {
            this.aXYSYCVY = rfq3aa8;
            this.eLbhX59K = h5Event;
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void eszJ2B0a(Bundle bundle) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("data", PaytmInvokeAuthSDK.this.bsO5Vo(bundle, false));
            Fi.RFQ3AA8 rfq3aa8 = this.aXYSYCVY;
            if (rfq3aa8 != null) {
                rfq3aa8.zDWsfFRp(this.eLbhX59K, jSONObject);
            }
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void onSuccess(Bundle bundle) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("data", PaytmInvokeAuthSDK.this.bsO5Vo(bundle, true));
            Fi.RFQ3AA8 rfq3aa8 = this.aXYSYCVY;
            if (rfq3aa8 != null) {
                rfq3aa8.zDWsfFRp(this.eLbhX59K, jSONObject);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class PGzD6265 implements net.one97.paytm.oauth.h5.XR9Xco {
        public final /* synthetic */ H5Event aXYSYCVY;
        public final /* synthetic */ JSONObject eLbhX59K;
        public final /* synthetic */ Fi.RFQ3AA8 eszJ2B0a;

        public PGzD6265(Fi.RFQ3AA8 rfq3aa8, H5Event h5Event, JSONObject jSONObject) {
            this.eszJ2B0a = rfq3aa8;
            this.aXYSYCVY = h5Event;
            this.eLbhX59K = jSONObject;
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void eszJ2B0a(Bundle bundle) throws JSONException {
            String string;
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", false);
            int i10 = bundle != null ? bundle.getInt("failure") : 0;
            if (bundle == null || (string = bundle.getString("reason")) == null) {
                string = "";
            }
            jSONObject2.put("errorMsg", string);
            jSONObject2.put("failureState", i10);
            jSONObject.put("data", jSONObject2);
            this.eszJ2B0a.zDWsfFRp(this.aXYSYCVY, jSONObject);
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void onSuccess(Bundle bundle) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", true);
            jSONObject.put("data", this.eLbhX59K);
            this.eszJ2B0a.zDWsfFRp(this.aXYSYCVY, jSONObject);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class RFQ3AA8 implements net.one97.paytm.oauth.h5.XR9Xco {
        public final /* synthetic */ H5Event aXYSYCVY;

        public RFQ3AA8(H5Event h5Event) {
            this.aXYSYCVY = h5Event;
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void eszJ2B0a(Bundle bundle) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", false);
            boolean z10 = bundle != null ? bundle.getBoolean("is_continue_with_otp_clicked") : false;
            if (z10) {
                jSONObject2.put("is_continue_with_otp_clicked", z10);
                jSONObject.put("data", jSONObject2);
            } else {
                String string = bundle != null ? bundle.getString(SprintAnalyticsParams.ERROR_TYPE) : null;
                Boolean boolValueOf = bundle != null ? Boolean.valueOf(bundle.getBoolean("is_user_canceled")) : null;
                String string2 = bundle != null ? bundle.getString("previous_screen") : null;
                String string3 = bundle != null ? bundle.getString("psp_info", "") : null;
                if (bundle == null || !bundle.containsKey("reason")) {
                    jSONObject2.put(SprintAnalyticsParams.ERROR_TYPE, string);
                } else {
                    jSONObject2.put(SprintAnalyticsParams.ERROR_TYPE, "MANDATORY_PARAMS_MISSING");
                }
                jSONObject2.put("is_user_cancelled", boolValueOf);
                jSONObject2.put("previous_screen", string2);
                if (string3 != null && string3.length() != 0) {
                    jSONObject2.put("psp_info", new JSONArray(string3));
                }
                jSONObject.put("data", jSONObject2);
            }
            Fi.RFQ3AA8 rfq3aa8 = PaytmInvokeAuthSDK.this.njNibPNp;
            if (rfq3aa8 != null) {
                rfq3aa8.zDWsfFRp(this.aXYSYCVY, jSONObject);
            }
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void onSuccess(Bundle bundle) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", true);
            String string = bundle != null ? bundle.getString("psp_info", "") : null;
            if (string != null && string.length() != 0) {
                jSONObject2.put("psp_info", new JSONArray(string));
            }
            jSONObject.put("data", jSONObject2);
            Fi.RFQ3AA8 rfq3aa8 = PaytmInvokeAuthSDK.this.njNibPNp;
            if (rfq3aa8 != null) {
                rfq3aa8.zDWsfFRp(this.aXYSYCVY, jSONObject);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RkdvoZ implements net.one97.paytm.oauth.h5.XR9Xco {
        public final /* synthetic */ H5Event aXYSYCVY;
        public final /* synthetic */ Fi.RFQ3AA8 eszJ2B0a;

        public RkdvoZ(Fi.RFQ3AA8 rfq3aa8, H5Event h5Event) {
            this.eszJ2B0a = rfq3aa8;
            this.aXYSYCVY = h5Event;
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void eszJ2B0a(Bundle bundle) throws JSONException {
            String string;
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", false);
            int i10 = bundle != null ? bundle.getInt("failure") : 0;
            if (bundle == null || (string = bundle.getString("reason")) == null) {
                string = "";
            }
            jSONObject2.put("errorMsg", string);
            jSONObject2.put("failureState", i10);
            jSONObject.put("data", jSONObject2);
            this.eszJ2B0a.zDWsfFRp(this.aXYSYCVY, jSONObject);
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void onSuccess(Bundle bundle) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", true);
            jSONObject.put("data", jSONObject2);
            this.eszJ2B0a.zDWsfFRp(this.aXYSYCVY, jSONObject);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class SFMiYa implements net.one97.paytm.oauth.h5.XR9Xco {
        public final /* synthetic */ H5Event aXYSYCVY;
        public final /* synthetic */ Fi.RFQ3AA8 eszJ2B0a;

        public SFMiYa(Fi.RFQ3AA8 rfq3aa8, H5Event h5Event) {
            this.eszJ2B0a = rfq3aa8;
            this.aXYSYCVY = h5Event;
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void eszJ2B0a(Bundle bundle) throws JSONException {
            String string;
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", false);
            int i10 = bundle != null ? bundle.getInt("failure") : 0;
            if (bundle == null || (string = bundle.getString("reason")) == null) {
                string = "";
            }
            jSONObject2.put("errorMsg", string);
            jSONObject2.put("failureState", i10);
            jSONObject.put("data", jSONObject2);
            this.eszJ2B0a.zDWsfFRp(this.aXYSYCVY, jSONObject);
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void onSuccess(Bundle bundle) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", true);
            jSONObject.put("data", jSONObject2);
            this.eszJ2B0a.zDWsfFRp(this.aXYSYCVY, jSONObject);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class U080F implements net.one97.paytm.oauth.h5.XR9Xco {
        public final /* synthetic */ H5Event aXYSYCVY;
        public final /* synthetic */ Fi.RFQ3AA8 eszJ2B0a;

        public U080F(Fi.RFQ3AA8 rfq3aa8, H5Event h5Event) {
            this.eszJ2B0a = rfq3aa8;
            this.aXYSYCVY = h5Event;
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void eszJ2B0a(Bundle bundle) throws JSONException {
            String string;
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", false);
            int i10 = bundle != null ? bundle.getInt("failure") : 0;
            if (bundle == null || (string = bundle.getString("reason")) == null) {
                string = "";
            }
            jSONObject2.put("errorMsg", string);
            jSONObject2.put("failureState", i10);
            jSONObject.put("data", jSONObject2);
            this.eszJ2B0a.zDWsfFRp(this.aXYSYCVY, jSONObject);
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void onSuccess(Bundle bundle) throws JSONException {
            Serializable serializable;
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            Serializable serializable2 = null;
            if (bundle != null) {
                net.one97.paytm.oauth.utils.XR9Xco xR9Xco = net.one97.paytm.oauth.utils.XR9Xco.eszJ2B0a;
                if (Build.VERSION.SDK_INT >= 33) {
                    serializable = bundle.getSerializable("psp_info", PSPInfo.class);
                } else {
                    Serializable serializable3 = bundle.getSerializable("psp_info");
                    serializable = (PSPInfo) (serializable3 instanceof PSPInfo ? serializable3 : null);
                }
                serializable2 = (PSPInfo) serializable;
            }
            if (serializable2 != null) {
                jSONObject2.put("psp_info", new JSONObject(new Gson().toJson(serializable2)));
            }
            jSONObject2.put("success", true);
            jSONObject.put("data", jSONObject2);
            this.eszJ2B0a.zDWsfFRp(this.aXYSYCVY, jSONObject);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class VI3TfJlk implements net.one97.paytm.oauth.h5.XR9Xco {
        public final /* synthetic */ H5Event aXYSYCVY;
        public final /* synthetic */ Fi.RFQ3AA8 eszJ2B0a;

        public VI3TfJlk(Fi.RFQ3AA8 rfq3aa8, H5Event h5Event) {
            this.eszJ2B0a = rfq3aa8;
            this.aXYSYCVY = h5Event;
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void eszJ2B0a(Bundle bundle) throws JSONException {
            String string;
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", false);
            int i10 = bundle != null ? bundle.getInt("failure") : 0;
            if (bundle == null || (string = bundle.getString("reason")) == null) {
                string = "";
            }
            jSONObject2.put("errorMsg", string);
            jSONObject2.put("failureState", i10);
            jSONObject.put("data", jSONObject2);
            this.eszJ2B0a.zDWsfFRp(this.aXYSYCVY, jSONObject);
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void onSuccess(Bundle bundle) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", true);
            jSONObject.put("data", jSONObject2);
            this.eszJ2B0a.zDWsfFRp(this.aXYSYCVY, jSONObject);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class VVpVRy implements net.one97.paytm.oauth.h5.XR9Xco {
        public final /* synthetic */ Fi.RFQ3AA8 aXYSYCVY;
        public final /* synthetic */ H5Event eLbhX59K;

        public VVpVRy(Fi.RFQ3AA8 rfq3aa8, H5Event h5Event) {
            this.aXYSYCVY = rfq3aa8;
            this.eLbhX59K = h5Event;
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void eszJ2B0a(Bundle bundle) throws JSONException {
            if (bundle != null) {
                bundle.getString("logout_action");
            }
            String string = bundle != null ? bundle.getString("reason") : null;
            if (bundle != null) {
                bundle.getInt("status");
            }
            String unused = PaytmInvokeAuthSDK.this.vo5p9AUA;
            String unused2 = PaytmInvokeAuthSDK.this.vo5p9AUA;
            String unused3 = PaytmInvokeAuthSDK.this.vo5p9AUA;
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", false);
            if (!TextUtils.isEmpty(string)) {
                Intrinsics.checkNotNull(string, "null cannot be cast to non-null type kotlin.String");
                jSONObject2.put("errorMsg", string);
            }
            jSONObject.put("data", jSONObject2);
            this.aXYSYCVY.zDWsfFRp(this.eLbhX59K, jSONObject);
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void onSuccess(Bundle bundle) throws JSONException {
            if (bundle != null) {
                bundle.getString("logout_action");
            }
            String unused = PaytmInvokeAuthSDK.this.vo5p9AUA;
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", true);
            jSONObject.put("data", jSONObject2);
            this.aXYSYCVY.zDWsfFRp(this.eLbhX59K, jSONObject);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class W7Cnq5 implements net.one97.paytm.oauth.h5.XR9Xco {
        public final /* synthetic */ H5Event aXYSYCVY;
        public final /* synthetic */ Fi.RFQ3AA8 eszJ2B0a;

        public W7Cnq5(Fi.RFQ3AA8 rfq3aa8, H5Event h5Event) {
            this.eszJ2B0a = rfq3aa8;
            this.aXYSYCVY = h5Event;
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void eszJ2B0a(Bundle bundle) throws JSONException {
            String string;
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", false);
            int i10 = bundle != null ? bundle.getInt("failure") : 0;
            if (bundle == null || (string = bundle.getString("reason")) == null) {
                string = "";
            }
            jSONObject2.put("errorMsg", string);
            jSONObject2.put("failureState", i10);
            jSONObject.put("data", jSONObject2);
            this.eszJ2B0a.zDWsfFRp(this.aXYSYCVY, jSONObject);
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void onSuccess(Bundle bundle) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", true);
            jSONObject2.put("last_sms_sent_timestamp", bundle != null ? bundle.getLong("last_sms_sent_timestamp") : 0L);
            jSONObject.put("data", jSONObject2);
            this.eszJ2B0a.zDWsfFRp(this.aXYSYCVY, jSONObject);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class XR9Xco implements net.one97.paytm.oauth.h5.XR9Xco {
        public final /* synthetic */ Fi.RFQ3AA8 aXYSYCVY;
        public final /* synthetic */ H5Event eLbhX59K;

        public XR9Xco(Fi.RFQ3AA8 rfq3aa8, H5Event h5Event) {
            this.aXYSYCVY = rfq3aa8;
            this.eLbhX59K = h5Event;
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void eszJ2B0a(Bundle bundle) throws JSONException {
            String unused = PaytmInvokeAuthSDK.this.vo5p9AUA;
            String string = bundle != null ? bundle.getString("reason") : null;
            Object objValueOf = bundle != null ? Integer.valueOf(bundle.getInt("failure")) : "";
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            if (!TextUtils.isEmpty(string)) {
                jSONObject2.put("errorMsg", string);
            }
            jSONObject2.put("failureState", objValueOf);
            jSONObject2.put("success", false);
            jSONObject.put("data", jSONObject2);
            this.aXYSYCVY.zDWsfFRp(this.eLbhX59K, jSONObject);
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void onSuccess(Bundle bundle) throws JSONException {
            String unused = PaytmInvokeAuthSDK.this.vo5p9AUA;
            String string = bundle != null ? bundle.getString("CLIENT_SIGNATURE") : null;
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", true);
            jSONObject2.put("CLIENT_SIGNATURE", string);
            jSONObject.put("data", jSONObject2);
            this.aXYSYCVY.zDWsfFRp(this.eLbhX59K, jSONObject);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class XbU7b implements net.one97.paytm.oauth.h5.XR9Xco {
        public final /* synthetic */ H5Event aXYSYCVY;
        public final /* synthetic */ Fi.RFQ3AA8 eszJ2B0a;

        public XbU7b(Fi.RFQ3AA8 rfq3aa8, H5Event h5Event) {
            this.eszJ2B0a = rfq3aa8;
            this.aXYSYCVY = h5Event;
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void eszJ2B0a(Bundle bundle) throws JSONException {
            String string;
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", false);
            int i10 = bundle != null ? bundle.getInt("failure") : 0;
            if (bundle == null || (string = bundle.getString("reason")) == null) {
                string = "";
            }
            jSONObject2.put("errorMsg", string);
            jSONObject2.put("failureState", i10);
            jSONObject.put("data", jSONObject2);
            this.eszJ2B0a.zDWsfFRp(this.aXYSYCVY, jSONObject);
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void onSuccess(Bundle bundle) throws JSONException {
            String string;
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            if (bundle == null || (string = bundle.getString("sim_card_details")) == null) {
                string = "";
            }
            jSONObject2.put("success", true);
            jSONObject2.put("sim_card_details", string);
            jSONObject.put("data", jSONObject2);
            this.eszJ2B0a.zDWsfFRp(this.aXYSYCVY, jSONObject);
        }
    }

    public PaytmInvokeAuthSDK() {
        super("paytmInvokeAuthSDK");
        this.vo5p9AUA = "PaytmInvokeAuthSDK";
    }

    public static final void eTQUrp(PaytmActivity paytmActivity, PaytmInvokeAuthSDK paytmInvokeAuthSDK, Fi.RFQ3AA8 rfq3aa8, H5Event h5Event) {
        net.one97.paytm.oauth.utils.HicDZW hicDZW = net.one97.paytm.oauth.utils.HicDZW.eszJ2B0a;
        Intrinsics.checkNotNull(paytmActivity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        net.one97.paytm.oauth.utils.HicDZW.n84TFkA9(hicDZW, paytmActivity, 6770, "previousScreen", false, false, false, paytmInvokeAuthSDK.new MY3jR(rfq3aa8, h5Event), true, 48, null);
    }

    public static final void mK94T(PaytmInvokeAuthSDK paytmInvokeAuthSDK, Fi.RFQ3AA8 rfq3aa8, H5Event h5Event, Observable observable, Object obj) throws JSONException {
        Oi.AAnYcst aAnYcstOZ7qYn;
        Observable observableAXYSYCVY;
        String str = paytmInvokeAuthSDK.vo5p9AUA;
        Objects.toString(obj);
        if ((obj instanceof Integer) && Intrinsics.areEqual(obj, (Object) (-1))) {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", true);
            jSONObject.put("data", jSONObject2);
            rfq3aa8.zDWsfFRp(h5Event, jSONObject);
        } else if ((obj instanceof Boolean) && Intrinsics.areEqual(obj, Boolean.FALSE)) {
            JSONObject jSONObject3 = new JSONObject();
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("success", false);
            jSONObject3.put("data", jSONObject4);
            rfq3aa8.zDWsfFRp(h5Event, jSONObject3);
        }
        Pi.MY3jR archServiceProviderImpl = paytmInvokeAuthSDK.getArchServiceProviderImpl();
        if (archServiceProviderImpl == null || (aAnYcstOZ7qYn = archServiceProviderImpl.oZ7qYn()) == null || (observableAXYSYCVY = aAnYcstOZ7qYn.aXYSYCVY()) == null) {
            return;
        }
        observableAXYSYCVY.deleteObservers();
    }

    public static final void nyeBEo(PaytmActivity paytmActivity) {
        OAuthUtils.ydGaB1bU(paytmActivity, null);
    }

    public static final void wtGiK9b(PaytmActivity paytmActivity) {
        OAuthUtils.myMyVU(paytmActivity, paytmActivity.getString(R.string.lbl_select_app_to_view_otp));
    }

    public final JSONObject bsO5Vo(Bundle bundle, boolean z10) throws JSONException {
        String string;
        JSONObject jSONObject = new JSONObject();
        if (bundle != null) {
            z10 = bundle.getBoolean("success", z10);
        }
        jSONObject.put("success", z10);
        if (bundle != null && bundle.containsKey("panel_supported")) {
            jSONObject.put("panel_supported", bundle.getBoolean("panel_supported"));
        }
        if (bundle != null && bundle.containsKey("fallback_required")) {
            jSONObject.put("fallback_required", bundle.getBoolean("fallback_required"));
        }
        if (bundle != null && bundle.containsKey("launch_path")) {
            jSONObject.put("launch_path", bundle.getString("launch_path"));
        }
        if (bundle != null && bundle.containsKey("activity_found")) {
            jSONObject.put("activity_found", bundle.getBoolean("activity_found"));
        }
        if (bundle != null && bundle.containsKey("activity_result_code")) {
            jSONObject.put("activity_result_code", bundle.getInt("activity_result_code"));
        }
        if (bundle != null && bundle.containsKey("is_user_cancelled")) {
            jSONObject.put("is_user_cancelled", bundle.getBoolean("is_user_cancelled"));
        }
        int i10 = bundle != null ? bundle.getInt("failure") : 0;
        if (bundle == null || (string = bundle.getString("reason")) == null) {
            string = "";
        }
        if (i10 != 0) {
            jSONObject.put("failureState", i10);
        }
        if (string.length() > 0) {
            jSONObject.put("errorMsg", string);
        }
        return jSONObject;
    }

    public final Bundle c1pvtY(JSONObject jSONObject, H5Event h5Event, Fi.RFQ3AA8 rfq3aa8) throws JSONException {
        Bundle bundle = new Bundle();
        if (jSONObject != null) {
            if (jSONObject.has("urlWithParams") && jSONObject.has("httpMethod") && jSONObject.has("headers") && jSONObject.has("requestBody")) {
                bundle.putString("urlWithParams", jSONObject.get("urlWithParams").toString());
                bundle.putString("httpMethod", jSONObject.get("httpMethod").toString());
                Object objFromJson = new Gson().fromJson(jSONObject.get("headers").toString(), new TypeToken<HashMap<String, Object>>() { // from class: net.one97.paytm.phoenix.plugin.PaytmInvokeAuthSDK$getClientSignatureParams$1$mapObj$1
                }.getType());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                bundle.putSerializable("headers", (Serializable) ((Map) objFromJson));
                bundle.putString("requestBody", jSONObject.get("requestBody").toString());
                return bundle;
            }
            rfq3aa8.dUI84(h5Event, 2, "Invalid or missing parameters");
        }
        return bundle;
    }

    /* JADX WARN: Code restructure failed: missing block: B:317:0x0767, code lost:
    
        if (r5.equals("normalLogout") == false) goto L677;
     */
    /* JADX WARN: Code restructure failed: missing block: B:336:0x07c8, code lost:
    
        if (r5.equals("softLogout") == false) goto L677;
     */
    /* JADX WARN: Code restructure failed: missing block: B:617:0x0d10, code lost:
    
        if (r5.equals("logoutAllDevices") == false) goto L677;
     */
    /* JADX WARN: Code restructure failed: missing block: B:619:0x0d14, code lost:
    
        r0 = new net.one97.paytm.oauth.h5.Jg4Z0Io9.MY3jR(r5, new net.one97.paytm.phoenix.plugin.PaytmInvokeAuthSDK.VVpVRy(r45, r48, r46)).eszJ2B0a();
        r1 = new android.os.Bundle();
     */
    /* JADX WARN: Code restructure failed: missing block: B:620:0x0d27, code lost:
    
        if (r12 == null) goto L624;
     */
    /* JADX WARN: Code restructure failed: missing block: B:621:0x0d29, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:622:0x0d2e, code lost:
    
        if (r12.has(r44) != true) goto L625;
     */
    /* JADX WARN: Code restructure failed: missing block: B:623:0x0d30, code lost:
    
        r1.putString(p497q7.SFMiYa.COUNTLY_KEY_MOBILE_NUMBER, r12.getString(r44));
     */
    /* JADX WARN: Code restructure failed: missing block: B:624:0x0d38, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:625:0x0d39, code lost:
    
        if (r12 == null) goto L629;
     */
    /* JADX WARN: Code restructure failed: missing block: B:627:0x0d41, code lost:
    
        if (r12.has("deep_link") != r5) goto L629;
     */
    /* JADX WARN: Code restructure failed: missing block: B:628:0x0d43, code lost:
    
        r1.putString("deep_link", r12.getString("deep_link"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:629:0x0d4a, code lost:
    
        net.one97.paytm.oauth.h5.SFMiYa.eszJ2B0a.gA0EO(r47, r0, r1);
        r0 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void eImdmIyv(final net.one97.paytm.phoenix.api.H5Event r46, final net.one97.paytm.activity.PaytmActivity r47, final Fi.RFQ3AA8 r48) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 3816
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.phoenix.plugin.PaytmInvokeAuthSDK.eImdmIyv(net.one97.paytm.phoenix.api.H5Event, net.one97.paytm.activity.PaytmActivity, Fi.RFQ3AA8):void");
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        Oi.MY3jR mY3jRQ1ORKN;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (!isValidParam(event)) {
            return true;
        }
        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
        PaytmActivity paytmActivity = null;
        FragmentActivity containerActivity = (archServiceProviderImpl == null || (mY3jRQ1ORKN = archServiceProviderImpl.q1ORKN()) == null) ? null : mY3jRQ1ORKN.getContainerActivity();
        if (containerActivity != null && (containerActivity instanceof PaytmActivity)) {
            paytmActivity = (PaytmActivity) containerActivity;
        }
        if (paytmActivity == null) {
            return false;
        }
        eImdmIyv(event, paytmActivity, bridgeContext);
        return true;
    }

    public final void jdF33N(String str, String str2, String str3) {
        CJRUrlUtmData cJRUrlUtmData = new CJRUrlUtmData();
        if (str != null && str.length() != 0) {
            cJRUrlUtmData.addToUtmSource(str);
        }
        if (str3 != null && str3.length() != 0) {
            cJRUrlUtmData.setUtmCampaign(str3);
        }
        if (str2 != null && str2.length() != 0) {
            cJRUrlUtmData.setUtmMedium(str2);
        }
        CJRJarvisApplication.INSTANCE.aXYSYCVY().setUtmData(cJRUrlUtmData);
    }

    public final boolean sMxPLer(Context context, H5Event h5Event, Fi.RFQ3AA8 rfq3aa8) throws JSONException {
        if (p497q7.Lx1jI.ywA25jds(context)) {
            return true;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("success", false);
        jSONObject2.put("loggedOut", true);
        jSONObject.put("data", jSONObject2);
        rfq3aa8.zDWsfFRp(h5Event, jSONObject);
        return false;
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class AAnYcst implements PaytmCommonApiListener {
        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
        }
    }
}
