package net.one97.paytm.phoenix.plugin;

import android.app.Activity;
import android.provider.Settings;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import hby71.NwCF.cGjUweLtXwkulA;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.R;
import net.one97.paytm.common.utility.UPICheckBalanceWrapper;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.util.PaytmPhoenixCommonUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class ItX6BnZf extends net.one97.paytm.phoenix.core.AAnYcst {
    public H5Event njNibPNp;
    public Fi.RFQ3AA8 vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class AAnYcst implements net.one97.paytm.upi.transaction.mandate.utils.RFQ3AA8.MY3jR {
        public final /* synthetic */ ItX6BnZf aXYSYCVY;
        public final /* synthetic */ Fi.RFQ3AA8 eLbhX59K;
        public final /* synthetic */ Activity eszJ2B0a;

        public AAnYcst(Activity activity, ItX6BnZf itX6BnZf, Fi.RFQ3AA8 rfq3aa8) {
            this.eszJ2B0a = activity;
            this.aXYSYCVY = itX6BnZf;
            this.eLbhX59K = rfq3aa8;
        }

        @Override // net.one97.paytm.upi.transaction.mandate.utils.RFQ3AA8.MY3jR
        public void aXYSYCVY(net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg response) throws JSONException {
            Intrinsics.checkNotNullParameter(response, "response");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", "success");
            jSONObject.put("isFinish", "true");
            PaytmPhoenixCommonUtil.eszJ2B0a.eTQUrp(this.aXYSYCVY.mTWLV(), jSONObject, this.eLbhX59K);
        }

        @Override // net.one97.paytm.upi.transaction.mandate.utils.RFQ3AA8.MY3jR
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.network.N1vNRFSd error) throws JSONException {
            Intrinsics.checkNotNullParameter(error, "error");
            Activity activity = this.eszJ2B0a;
            ItX6BnZf itX6BnZf = this.aXYSYCVY;
            Fi.RFQ3AA8 rfq3aa8 = this.eLbhX59K;
            String message = error.getMessage();
            if (message == null && (message = error.getAlertMessage()) == null) {
                message = activity.getString(R.string.jr_h5_SomethingWentWrong);
                Intrinsics.checkNotNullExpressionValue(message, "getString(...)");
            }
            String str = message;
            PaytmPhoenixCommonUtil.Companion.eImdmIyv(PaytmPhoenixCommonUtil.eszJ2B0a, itX6BnZf.mTWLV(), str, str, rfq3aa8, null, null, 48, null);
            error.getAlertMessage();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class MY3jR implements UPICheckBalanceWrapper.UPICheckBalanceListener {
        public final /* synthetic */ Activity gmzPK;
        public final /* synthetic */ Fi.RFQ3AA8 vo5p9AUA;

        public MY3jR(Fi.RFQ3AA8 rfq3aa8, Activity activity) {
            this.vo5p9AUA = rfq3aa8;
            this.gmzPK = activity;
        }

        @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceListener
        public void onError(UPICheckBalanceWrapper.UPICheckBalanceErrorEnum errorUPI) throws JSONException {
            Intrinsics.checkNotNullParameter(errorUPI, "errorUPI");
            ItX6BnZf itX6BnZf = ItX6BnZf.this;
            Fi.RFQ3AA8 rfq3aa8 = this.vo5p9AUA;
            Activity activity = this.gmzPK;
            itX6BnZf.mTWLV().hashCode();
            rfq3aa8.hashCode();
            errorUPI.getErrorMessage(activity);
            PaytmPhoenixCommonUtil.Companion.eImdmIyv(PaytmPhoenixCommonUtil.eszJ2B0a, itX6BnZf.mTWLV(), errorUPI, errorUPI.getErrorMessage(activity), rfq3aa8, null, null, 48, null);
        }

        @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceListener
        public void onFetchBalanceSuccess(String str, String str2, String accountType) throws JSONException {
            Intrinsics.checkNotNullParameter(accountType, "accountType");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("totalBalance", str);
                jSONObject.put(cGjUweLtXwkulA.pRlaLrRStwuIG, "success");
                jSONObject.put(PayUtility.AVAILABLE_BALANCE, str2);
                jSONObject.put(CJRConstants.PASS_ACCT_TYPE, accountType);
                ItX6BnZf.this.mTWLV().hashCode();
                this.vo5p9AUA.hashCode();
            } catch (Exception e10) {
                e10.getMessage();
            }
            PaytmPhoenixCommonUtil.eszJ2B0a.eTQUrp(ItX6BnZf.this.mTWLV(), jSONObject, this.vo5p9AUA);
        }

        @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceListener
        public void onRequestEnd() {
        }

        @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceListener
        public void onRequestStart() {
        }
    }

    public ItX6BnZf() {
        super("paytmCheckBalance", "paytmMandatePayment", "paytmAndroidId");
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        event.hashCode();
        bridgeContext.hashCode();
        rtsRj(event);
        setBridgeContext(bridgeContext);
        super.handleEvent(mTWLV(), bridgeContext);
        if (!isValidEvent(mTWLV(), bridgeContext)) {
            return true;
        }
        yxejkub(bridgeContext);
        return true;
    }

    public final void jAM6dcNA(Activity activity, Fi.RFQ3AA8 rfq3aa8) throws JSONException {
        JSONObject jSONObject;
        JSONObject params = mTWLV().getParams();
        if (params != null) {
            params.toString();
        }
        JSONObject params2 = mTWLV().getParams();
        if (params2 == null || (jSONObject = params2.getJSONObject("data")) == null) {
            PaytmPhoenixCommonUtil.Companion.eImdmIyv(PaytmPhoenixCommonUtil.eszJ2B0a, mTWLV(), Fi.AAnYcst.UNKNOWN_ERROR, "H5 Invalid Data", rfq3aa8, null, null, 48, null);
            return;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("payment_data");
        String strOptString = jSONObject.optString(p497q7.SFMiYa.COUNTLY_KEY_TRANSACTION_TYPE, "");
        net.one97.paytm.upi.transaction.mandate.utils.RFQ3AA8 rfq3aa9 = net.one97.paytm.upi.transaction.mandate.utils.RFQ3AA8.eszJ2B0a;
        Intrinsics.checkNotNull(jSONObject2);
        rfq3aa9.bsO5Vo(activity, jSONObject2, rfq3aa9.q1ORKN(strOptString), new AAnYcst(activity, this, rfq3aa8));
    }

    public final H5Event mTWLV() {
        H5Event h5Event = this.njNibPNp;
        if (h5Event != null) {
            return h5Event;
        }
        Intrinsics.throwUninitializedPropertyAccessException("h5Event");
        return null;
    }

    public final void rJCQt16(Activity activity, Fi.RFQ3AA8 rfq3aa8) {
        JSONObject jSONObject;
        JSONObject params = mTWLV().getParams();
        if (params == null || (jSONObject = params.getJSONObject("data")) == null) {
            return;
        }
        net.one97.paytm.upi.transaction.mandate.utils.RFQ3AA8.eszJ2B0a.n84TFkA9(activity, jSONObject, new MY3jR(rfq3aa8, activity));
    }

    public final void rtsRj(H5Event h5Event) {
        Intrinsics.checkNotNullParameter(h5Event, "<set-?>");
        this.njNibPNp = h5Event;
    }

    public final void setBridgeContext(Fi.RFQ3AA8 rfq3aa8) {
        Intrinsics.checkNotNullParameter(rfq3aa8, "<set-?>");
        this.vo5p9AUA = rfq3aa8;
    }

    public final void yxejkub(Fi.RFQ3AA8 rfq3aa8) throws JSONException {
        String bridgeName;
        Activity activity = mTWLV().getActivity();
        if (activity == null || (bridgeName = mTWLV().getBridgeName()) == null) {
            return;
        }
        int iHashCode = bridgeName.hashCode();
        if (iHashCode == -995636129) {
            if (bridgeName.equals("paytmMandatePayment")) {
                jAM6dcNA(activity, rfq3aa8);
            }
        } else {
            if (iHashCode != 158433225) {
                if (iHashCode == 327862389 && bridgeName.equals("paytmCheckBalance")) {
                    rJCQt16(activity, rfq3aa8);
                    return;
                }
                return;
            }
            if (bridgeName.equals("paytmAndroidId")) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("androidId", Settings.Secure.getString(activity.getContentResolver(), "android_id"));
                PaytmPhoenixCommonUtil.eszJ2B0a.eTQUrp(mTWLV(), jSONObject, rfq3aa8);
            }
        }
    }
}
