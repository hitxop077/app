package com.paytmbank.paymentsBank.paymentsbankH5.bridge;

import Fi.RFQ3AA8;
import android.app.Activity;
import com.paytmbank.paymentsBank.twofa.DeviceBindingConfig;
import com.paytmbank.paymentsBank.twofa.DeviceBindingManager;
import com.paytmbank.paymentsBank.twofa.PBFailure;
import com.paytmbank.paymentsBank.twofa.PBServiceDelegate;
import com.paytmbank.paymentsBank.twofa.PBSucess;
import com.paytmbank.paymentsBank.utils.PaymentsBankHelper;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.core.AAnYcst;
import net.one97.storefront.utils.GAUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J3\u0010\u000f\u001a\u00020\u000e2\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u00062\n\u0010\n\u001a\u00060\bj\u0002`\t2\n\u0010\r\u001a\u00060\u000bj\u0002`\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0012\u001a\u00020\u00112\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u00062\n\u0010\n\u001a\u00060\bj\u0002`\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/paytmbank/paymentsBank/paymentsbankH5/bridge/PaytmBankDeviceBindingBridge;", "Lnet/one97/paytm/phoenix/core/AAnYcst;", "Lcom/paytmbank/paymentsBank/pblibalias/BankPhoenixBasePlugin;", "<init>", "()V", "Lnet/one97/paytm/phoenix/api/H5Event;", "Lcom/paytmbank/paymentsBank/pblibalias/BankH5Event;", GAUtil.EVENT, "LFi/RFQ3AA8;", "Lcom/paytmbank/paymentsBank/pblibalias/BankH5BridgeContext;", "bridgeContext", "Lnet/one97/paytm/activity/PaytmActivity;", "Lcom/paytmbank/paymentsBank/pblibalias/BankBaseActivity;", "activity", "", "initiateAndCheckDeviceBinding", "(Lnet/one97/paytm/phoenix/api/H5Event;LFi/RFQ3AA8;Lnet/one97/paytm/activity/PaytmActivity;)V", "", "handleEvent", "(Lnet/one97/paytm/phoenix/api/H5Event;LFi/RFQ3AA8;)Z", "paymentsbank_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmBankDeviceBindingBridge extends AAnYcst {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class MY3jR implements PBServiceDelegate {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ JSONObject f2089a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ JSONObject f2090b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ RFQ3AA8 f2091c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ H5Event f2092d;

        public MY3jR(JSONObject jSONObject, JSONObject jSONObject2, RFQ3AA8 rfq3aa8, H5Event h5Event) {
            this.f2089a = jSONObject;
            this.f2090b = jSONObject2;
            this.f2091c = rfq3aa8;
            this.f2092d = h5Event;
        }

        @Override // com.paytmbank.paymentsBank.twofa.PBServiceDelegate
        public void onBankPasscodeBackPressed() {
            PBServiceDelegate.MY3jR.eszJ2B0a(this);
        }

        @Override // com.paytmbank.paymentsBank.twofa.PBServiceDelegate
        public void onError(boolean z10, PBFailure pBFailure) {
            this.f2091c.zDWsfFRp(this.f2092d, this.f2090b);
        }

        @Override // com.paytmbank.paymentsBank.twofa.PBServiceDelegate
        public void onSuccess(PBSucess pBSucess) throws JSONException {
            this.f2089a.put("success", true);
            this.f2090b.put("data", this.f2089a);
            this.f2091c.zDWsfFRp(this.f2092d, this.f2090b);
        }
    }

    public PaytmBankDeviceBindingBridge() {
        super("paytmbankOauthCheckAndInitiateDeviceBinding");
    }

    private final void initiateAndCheckDeviceBinding(H5Event event, RFQ3AA8 bridgeContext, PaytmActivity activity) throws JSONException {
        JSONObject params = event.getParams();
        JSONObject jSONObjectOptJSONObject = params != null ? params.optJSONObject("data") : null;
        String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("vertical_name") : null;
        String strOptString2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("flowName") : null;
        boolean zOptBoolean = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optBoolean("is_force_device_binding") : false;
        DeviceBindingConfig deviceBindingConfig = new DeviceBindingConfig(strOptString2, jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("screen_name") : null, strOptString);
        deviceBindingConfig.setForceDeviceBinding(zOptBoolean);
        DeviceBindingManager deviceBindingManager = new DeviceBindingManager(deviceBindingConfig);
        if (isValidEvent(event, bridgeContext)) {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            if (deviceBindingManager.isBankDeviceBindingExist()) {
                jSONObject2.put("success", true);
                jSONObject.put("data", jSONObject2);
                bridgeContext.zDWsfFRp(event, jSONObject);
            } else {
                try {
                    PaymentsBankHelper.getImplListener().checkAndInitiateDeviceBindingBankAuth(activity, deviceBindingConfig, new MY3jR(jSONObject2, jSONObject, bridgeContext, event));
                    Unit unit = Unit.INSTANCE;
                } catch (Exception unused) {
                    bridgeContext.zDWsfFRp(event, jSONObject);
                }
            }
        }
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, RFQ3AA8 bridgeContext) throws JSONException {
        PaytmActivity paytmActivity;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (!isValidParam(event)) {
            return true;
        }
        if (event.getActivity() == null || !(event.getActivity() instanceof PaytmActivity)) {
            paytmActivity = null;
        } else {
            Activity activity = event.getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.activity.PaytmActivity");
            paytmActivity = (PaytmActivity) activity;
        }
        if (paytmActivity == null) {
            return false;
        }
        initiateAndCheckDeviceBinding(event, bridgeContext, paytmActivity);
        return true;
    }
}
