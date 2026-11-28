package net.one97.paytm.phoenix.plugin;

import Ef.CommonPayResponseModel;
import Ef.LitePayResponseModel;
import Mj.UpiBankPspDetail;
import Mj.UpiCredsAllowed;
import Mj.UpiSinglePspBankAccount;
import Yk.MandateBridgePayload;
import android.app.Activity;
import android.content.Intent;
import androidx.activity.ComponentActivity;
import com.android.volley.NetworkResponse;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.paytm.integrity.securitymonitor.DeviceIntegrityObserver;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.moneytransfer.MoneyTransferImplProvider;
import net.one97.paytm.moneytransfer.base.helper.MTSDKInteractor;
import net.one97.paytm.moneytransfer.postpayment.model.PPSMandateDataModel;
import net.one97.paytm.moneytransfer.postpayment.view.MTPostTxnV2;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.postpaymentsdk.mandate.MandateLiteAutoPayH5Notifier;
import net.one97.paytm.postpaymentsdk.mandate.MandateLiteAutoPayH5NotifierHolder;
import net.one97.paytm.postpaymentsdk.mandate.MandatePpsSessionManager;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;
import net.one97.paytm.upi.ppsmapper.CommonPayDataModel;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p483po.MandateResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class PaytmPhoenixMoneyTransferPlugin extends net.one97.paytm.phoenix.core.AAnYcst {
    public static WeakReference gmzPK;
    public static final AAnYcst njNibPNp = new AAnYcst(null);
    public static final WeakReference vo5p9AUA = new WeakReference(null);
    public static WeakReference zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final JsonObject aXYSYCVY(Map map) {
            if (map != null) {
                try {
                    if (map.isEmpty()) {
                        map = null;
                    }
                    if (map != null) {
                        return new Gson().toJsonTree(map).getAsJsonObject();
                    }
                } catch (Exception e10) {
                    e10.getMessage();
                }
            }
            return null;
        }

        public final JSONObject eszJ2B0a(Map map) {
            if (map != null) {
                try {
                    if (map.isEmpty()) {
                        map = null;
                    }
                    if (map != null) {
                        return new JSONObject(new Gson().toJson(map));
                    }
                } catch (Exception e10) {
                    e10.getMessage();
                }
            }
            return null;
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.phoenix.plugin.PaytmPhoenixMoneyTransferPlugin$LNd998w, reason: from toString */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0013\u001a\u0004\b\u001c\u0010\u000b¨\u0006\u001d"}, d2 = {"Lnet/one97/paytm/phoenix/plugin/PaytmPhoenixMoneyTransferPlugin$LNd998w;", "", "", "mpin", "bioInitial", "", "success", "bioAuthCred", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "Ljava/lang/String;", "getMpin", "aXYSYCVY", "getBioInitial", "eLbhX59K", "Z", "getSuccess", "()Z", "zDWsfFRp", "getBioAuthCred", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Success {

        /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata and from toString */
        @SerializedName("bioInitial")
        private final String bioInitial;

        /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata and from toString */
        @SerializedName("success")
        private final boolean success;

        /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
        @SerializedName("mpin")
        private final String mpin;

        /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata and from toString */
        @SerializedName("bioAuthCred")
        private final String bioAuthCred;

        public Success(String str, String str2, boolean z10, String str3) {
            this.mpin = str;
            this.bioInitial = str2;
            this.success = z10;
            this.bioAuthCred = str3;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success) other;
            return Intrinsics.areEqual(this.mpin, success.mpin) && Intrinsics.areEqual(this.bioInitial, success.bioInitial) && this.success == success.success && Intrinsics.areEqual(this.bioAuthCred, success.bioAuthCred);
        }

        public int hashCode() {
            String str = this.mpin;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.bioInitial;
            int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.success)) * 31;
            String str3 = this.bioAuthCred;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            return "Success(mpin=" + this.mpin + ", bioInitial=" + this.bioInitial + ", success=" + this.success + ", bioAuthCred=" + this.bioAuthCred + ")";
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.phoenix.plugin.PaytmPhoenixMoneyTransferPlugin$MY3jR, reason: from toString */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0015\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\t¨\u0006\u0018"}, d2 = {"Lnet/one97/paytm/phoenix/plugin/PaytmPhoenixMoneyTransferPlugin$MY3jR;", "", "", "status", "data", AddMoneyConstants.THIRD_PARTY_ERROR, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "Ljava/lang/String;", "getStatus", "aXYSYCVY", "getData", "eLbhX59K", "getError", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AutoPayResponse {

        /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata and from toString */
        @SerializedName("data")
        private final String data;

        /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata and from toString */
        @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
        private final String error;

        /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
        @SerializedName("status")
        private final String status;

        public AutoPayResponse(String status, String str, String str2) {
            Intrinsics.checkNotNullParameter(status, "status");
            this.status = status;
            this.data = str;
            this.error = str2;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AutoPayResponse)) {
                return false;
            }
            AutoPayResponse autoPayResponse = (AutoPayResponse) other;
            return Intrinsics.areEqual(this.status, autoPayResponse.status) && Intrinsics.areEqual(this.data, autoPayResponse.data) && Intrinsics.areEqual(this.error, autoPayResponse.error);
        }

        public int hashCode() {
            int iHashCode = this.status.hashCode() * 31;
            String str = this.data;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.error;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "AutoPayResponse(status=" + this.status + ", data=" + this.data + ", error=" + this.error + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class N1vNRFSd implements He.AAnYcst {
        public final /* synthetic */ H5Event aXYSYCVY;
        public final /* synthetic */ String eLbhX59K;

        public N1vNRFSd(H5Event h5Event, String str) {
            this.aXYSYCVY = h5Event;
            this.eLbhX59K = str;
        }

        @Override // He.AAnYcst
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u.MY3jR mY3jR, String str) throws JSONException {
            PaytmPhoenixMoneyTransferPlugin.this.wtGiK9b(this.aXYSYCVY, this.eLbhX59K, mY3jR, str);
        }

        @Override // He.AAnYcst
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) throws JSONException {
            if (n1vNRFSd != null) {
                n1vNRFSd.getmErrorCode();
            }
            PaytmPhoenixMoneyTransferPlugin.m7KrVcu(PaytmPhoenixMoneyTransferPlugin.this, this.aXYSYCVY, null, null, n1vNRFSd, false, null, null, 102, null);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.phoenix.plugin.PaytmPhoenixMoneyTransferPlugin$RFQ3AA8, reason: from toString */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012&\u0010\u0005\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0004¢\u0006\u0004\b\u0006\u0010\u0007J0\u0010\b\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0004HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ:\u0010\n\u001a\u00020\u00002(\b\u0002\u0010\u0005\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0004HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R:\u0010\u0005\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\t¨\u0006\u0018"}, d2 = {"Lnet/one97/paytm/phoenix/plugin/PaytmPhoenixMoneyTransferPlugin$RFQ3AA8;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "paymentDetails", "<init>", "(Ljava/util/HashMap;)V", "component1", "()Ljava/util/HashMap;", "copy", "(Ljava/util/HashMap;)Lnet/one97/paytm/phoenix/plugin/PaytmPhoenixMoneyTransferPlugin$RFQ3AA8;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/util/HashMap;", "getPaymentDetails", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class IntentMandateModel implements IJRDataModel {
        public static final int $stable = 8;

        @SerializedName("paymentDetails")
        private final HashMap<String, String> paymentDetails;

        public IntentMandateModel(HashMap<String, String> map) {
            this.paymentDetails = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ IntentMandateModel copy$default(IntentMandateModel intentMandateModel, HashMap map, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                map = intentMandateModel.paymentDetails;
            }
            return intentMandateModel.copy(map);
        }

        public final HashMap<String, String> component1() {
            return this.paymentDetails;
        }

        public final IntentMandateModel copy(HashMap<String, String> paymentDetails) {
            return new IntentMandateModel(paymentDetails);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof IntentMandateModel) && Intrinsics.areEqual(this.paymentDetails, ((IntentMandateModel) other).paymentDetails);
        }

        public final HashMap<String, String> getPaymentDetails() {
            return this.paymentDetails;
        }

        public int hashCode() {
            HashMap<String, String> map = this.paymentDetails;
            if (map == null) {
                return 0;
            }
            return map.hashCode();
        }

        public String toString() {
            return "IntentMandateModel(paymentDetails=" + this.paymentDetails + ")";
        }
    }

    public PaytmPhoenixMoneyTransferPlugin() {
        super("paytmMandateOpenMpin", "paytmMandateOpenPps", "redirectToPps", "mtMandateIntentCallback", "liteAutoPayTopup", "callCommonPay", "callCheckStatus", "callCheckStatusPolling");
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [T, com.paytm.integrity.securitymonitor.DeviceIntegrityObserver] */
    public static final void f4bPf(Ref.ObjectRef objectRef, Activity activity) {
        objectRef.element = DeviceIntegrityObserver.INSTANCE.init((ComponentActivity) activity, net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.sMxPLer(activity));
    }

    public static final void fIz14cTt(PaytmPhoenixMoneyTransferPlugin paytmPhoenixMoneyTransferPlugin, boolean z10, String status, String str, String str2) {
        H5Event h5Event;
        Intrinsics.checkNotNullParameter(status, "status");
        WeakReference weakReference = gmzPK;
        if (weakReference == null || (h5Event = (H5Event) weakReference.get()) == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject(new Gson().toJson(new AutoPayResponse(status, str, str2)));
        if (!z10) {
            paytmPhoenixMoneyTransferPlugin.sendError(h5Event, jSONObject);
        } else {
            WeakReference weakReference2 = zYD7SXW6;
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(paytmPhoenixMoneyTransferPlugin, h5Event, weakReference2 != null ? (Fi.RFQ3AA8) weakReference2.get() : null, false, 4, null);
        }
    }

    public static final Unit fk0tr() {
        return Unit.INSTANCE;
    }

    public static final void gOqrBax(PaytmPhoenixMoneyTransferPlugin paytmPhoenixMoneyTransferPlugin, H5Event h5Event, boolean z10, String status, String str, String str2) {
        Intrinsics.checkNotNullParameter(status, "status");
        String strCeTXybVl = paytmPhoenixMoneyTransferPlugin.ceTXybVl(new AutoPayResponse(status, str, str2));
        if (z10) {
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(paytmPhoenixMoneyTransferPlugin, h5Event, new JSONObject(strCeTXybVl), false, 4, null);
        } else {
            paytmPhoenixMoneyTransferPlugin.sendError(h5Event, new JSONObject(strCeTXybVl));
        }
    }

    public static final void hOK23P5(net.one97.paytm.utils.PI2oT3rO.N1vNRFSd n1vNRFSd, Activity activity) {
        net.one97.paytm.utils.PI2oT3rO.qLLw0g(n1vNRFSd, net.one97.paytm.utils.PI2oT3rO.RFQ3AA8.LocalError.stringValue, activity.getApplicationContext());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void jNLC3lHE(final Activity activity, String str, String str2, String str3, String str4, String str5, String str6, String str7, Ref.ObjectRef objectRef, String str8, String str9, String str10, String str11, net.one97.paytm.pluginupi.common.utils.NUIvmoc nUIvmoc, ArrayList arrayList, String str12, final JsonObject jsonObject, final Gson gson, final String str13, final Be.RFQ3AA8 rfq3aa8, final PaytmPhoenixMoneyTransferPlugin paytmPhoenixMoneyTransferPlugin, final H5Event h5Event) {
        MTSDKInteractor.eszJ2B0a.myMyVU(activity, null, str8, str9, str10, "", str11, nUIvmoc, arrayList, str12, (p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : new net.one97.paytm.pluginupi.common.model.LNd998w(str, str2, str3, str4, str5, str6, false, false, str7, null, (String) objectRef.element, false, false, null, 15040, null), CJRCommonNetworkCall.VerticalId.f809H5, (p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE & 4096) != 0 ? null : activity instanceof PaytmActivity ? DeviceIntegrityObserver.INSTANCE.init((ComponentActivity) activity, net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.sMxPLer(activity)) : null, (p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE & 8192) != 0 ? null : null, (p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : null, (p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : null, new Function7() { // from class: net.one97.paytm.phoenix.plugin.Db8eU7XV
            @Override // kotlin.jvm.functions.Function7
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
                return PaytmPhoenixMoneyTransferPlugin.kOOHmYh(jsonObject, activity, gson, str13, rfq3aa8, paytmPhoenixMoneyTransferPlugin, h5Event, ((Boolean) obj).booleanValue(), (String) obj2, ((Boolean) obj3).booleanValue(), (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj4, ((Boolean) obj5).booleanValue(), (Map) obj6, (String) obj7);
            }
        });
    }

    public static final Unit kOOHmYh(JsonObject jsonObject, Activity activity, Gson gson, String str, Be.RFQ3AA8 rfq3aa8, PaytmPhoenixMoneyTransferPlugin paytmPhoenixMoneyTransferPlugin, H5Event h5Event, boolean z10, String str2, boolean z11, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, boolean z12, Map map, String str3) throws JSONException {
        if (!z10 || str2 == null || StringsKt.isBlank(str2)) {
            m7KrVcu(paytmPhoenixMoneyTransferPlugin, h5Event, String.valueOf(n1vNRFSd != null ? n1vNRFSd.getAlertMessage() : null), null, n1vNRFSd, z12, "FAILED", map, 4, null);
        } else {
            jsonObject.addProperty("mpin", str2);
            JsonObject jsonObjectAXYSYCVY = njNibPNp.aXYSYCVY(map);
            if (jsonObjectAXYSYCVY != null) {
                jsonObject.add("additionalMetadata", jsonObjectAXYSYCVY);
            }
            MoneyTransferImplProvider moneyTransferImplProviderEszJ2B0a = MoneyTransferImplProvider.INSTANCE.eszJ2B0a();
            if (moneyTransferImplProviderEszJ2B0a != null) {
                String json = gson.toJson((JsonElement) jsonObject);
                Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                moneyTransferImplProviderEszJ2B0a.ajI4U(activity, json, str, rfq3aa8);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void m7KrVcu(PaytmPhoenixMoneyTransferPlugin paytmPhoenixMoneyTransferPlugin, H5Event h5Event, String str, String str2, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, boolean z10, String str3, Map map, int i10, Object obj) throws JSONException {
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        if ((i10 & 8) != 0) {
            n1vNRFSd = null;
        }
        if ((i10 & 16) != 0) {
            z10 = false;
        }
        if ((i10 & 32) != 0) {
            str3 = null;
        }
        if ((i10 & 64) != 0) {
            map = null;
        }
        paytmPhoenixMoneyTransferPlugin.sVizei(h5Event, str, str2, n1vNRFSd, z10, str3, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit myMyVU(String str, String str2, net.one97.paytm.pluginupi.common.utils.NUIvmoc nUIvmoc, ArrayList arrayList, String str3, String str4, String str5, String str6, String str7, String str8, boolean z10, boolean z11, String str9, Ref.ObjectRef objectRef, Activity activity, String str10, String str11, String str12, String str13, final PaytmPhoenixMoneyTransferPlugin paytmPhoenixMoneyTransferPlugin, final H5Event h5Event, net.one97.paytm.pluginupi.common.utils.GMtmhHQ it2) {
        ArrayList<UpiCredsAllowed> arrayList2;
        ArrayList arrayList3;
        String pspName;
        Intrinsics.checkNotNullParameter(it2, "it");
        if (it2 instanceof net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst) {
            UpiSinglePspBankAccount upiSinglePspBankAccount = (UpiSinglePspBankAccount) ((net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst) it2).eLbhX59K();
            MTSDKInteractor mTSDKInteractor = MTSDKInteractor.eszJ2B0a;
            Intrinsics.checkNotNull(str);
            Intrinsics.checkNotNull(str2);
            if (nUIvmoc == net.one97.paytm.pluginupi.common.utils.NUIvmoc.BioAuth) {
                arrayList3 = arrayList;
            } else {
                UpiBankPspDetail pspLinkedAccount = upiSinglePspBankAccount.getPspLinkedAccount();
                if (pspLinkedAccount == null || (arrayList2 = pspLinkedAccount.getUpiCredsAllowed()) == null) {
                    arrayList2 = new ArrayList<>();
                }
                arrayList3 = arrayList2;
            }
            net.one97.paytm.pluginupi.common.model.LNd998w lNd998w = new net.one97.paytm.pluginupi.common.model.LNd998w(str3, str4, str5, str6, upiSinglePspBankAccount.getBank(), upiSinglePspBankAccount.getMaskedAccountNumber(), false, false, str7, null, str8, z10, z11, str9, 704, null);
            UpiBankPspDetail pspLinkedAccount2 = upiSinglePspBankAccount.getPspLinkedAccount();
            if (pspLinkedAccount2 == null || (pspName = pspLinkedAccount2.getPspName()) == null) {
                pspName = "";
            }
            mTSDKInteractor.myMyVU(activity, null, str, str10, str2, str11, str12, nUIvmoc, arrayList3, pspName, (p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : lNd998w, CJRCommonNetworkCall.VerticalId.f809H5, (p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE & 4096) != 0 ? null : (DeviceIntegrityObserver) objectRef.element, (p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE & 8192) != 0 ? null : null, (p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str13, (p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : null, new Function7() { // from class: net.one97.paytm.phoenix.plugin.Q5YIo
                @Override // kotlin.jvm.functions.Function7
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
                    return PaytmPhoenixMoneyTransferPlugin.sgXstV(this.njNibPNp, h5Event, ((Boolean) obj).booleanValue(), (String) obj2, ((Boolean) obj3).booleanValue(), (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj4, ((Boolean) obj5).booleanValue(), (Map) obj6, (String) obj7);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static final Unit sgXstV(PaytmPhoenixMoneyTransferPlugin paytmPhoenixMoneyTransferPlugin, H5Event h5Event, boolean z10, String str, boolean z11, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, boolean z12, Map map, String str2) throws JSONException {
        Object obj;
        if (!z10 || str == null || StringsKt.isBlank(str)) {
            m7KrVcu(paytmPhoenixMoneyTransferPlugin, h5Event, null, null, n1vNRFSd, z12, null, map, 38, null);
        } else {
            String str3 = null;
            if (map == null || (obj = map.get(Ae.AAnYcst.EnumC0002AAnYcst.INITIAL.getType())) == null) {
                obj = null;
            }
            if ((obj instanceof String) && !StringsKt.isBlank((CharSequence) obj)) {
                str3 = (String) obj;
            }
            JSONObject jSONObject = new JSONObject(paytmPhoenixMoneyTransferPlugin.ceTXybVl(new Success(str, str3, true, str2)));
            JSONObject jSONObjectEszJ2B0a = njNibPNp.eszJ2B0a(map);
            if (jSONObjectEszJ2B0a != null) {
                jSONObject.put("additionalMetadata", jSONObjectEszJ2B0a);
            }
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(paytmPhoenixMoneyTransferPlugin, h5Event, jSONObject, false, 4, null);
        }
        return Unit.INSTANCE;
    }

    public final void aNB31q(String str, Fi.RFQ3AA8 rfq3aa8, H5Event h5Event) {
        MandateBridgePayload mandateBridgePayloadOZ7qYn = Xk.W7Cnq5.eszJ2B0a.oZ7qYn(str);
        if (mandateBridgePayloadOZ7qYn != null && net.one97.paytm.postpaymentsdk.mandate.AAnYcst.qLLw0g.aXYSYCVY(str, mandateBridgePayloadOZ7qYn).zPJpxWz()) {
            gmzPK = new WeakReference(h5Event);
            zYD7SXW6 = new WeakReference(rfq3aa8);
            MandateLiteAutoPayH5NotifierHolder.INSTANCE.setNotifier(new MandateLiteAutoPayH5Notifier() { // from class: net.one97.paytm.phoenix.plugin.CuakH3s9
                @Override // net.one97.paytm.postpaymentsdk.mandate.MandateLiteAutoPayH5Notifier
                public final void notifyResult(boolean z10, String str2, String str3, String str4) {
                    PaytmPhoenixMoneyTransferPlugin.fIz14cTt(this.eszJ2B0a, z10, str2, str3, str4);
                }
            });
        }
    }

    public final String ceTXybVl(Object obj) {
        String json = new GsonBuilder().disableHtmlEscaping().create().toJson(obj);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public final void d3penA(final Activity activity, Fi.RFQ3AA8 rfq3aa8, final H5Event h5Event) throws JSONException {
        String strOptString;
        net.one97.paytm.pluginupi.common.utils.NUIvmoc nUIvmoc;
        net.one97.paytm.pluginupi.common.utils.NUIvmoc nUIvmoc2;
        ArrayList arrayList;
        String strOptString2;
        String strOptString3;
        try {
            JSONObject params = h5Event.getParams();
            String str = "";
            if (params == null || (strOptString = params.optString(p524r4.HicDZW.KEY_ACC_REF_ID)) == null) {
                strOptString = "";
            }
            final String str2 = (params == null || (strOptString3 = params.optString("txnId")) == null) ? "" : strOptString3;
            if (params != null && (strOptString2 = params.optString("meta")) != null) {
                str = strOptString2;
            }
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            if (activity instanceof PaytmActivity) {
                activity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.phoenix.plugin.VX4rr
                    @Override // java.lang.Runnable
                    public final void run() {
                        PaytmPhoenixMoneyTransferPlugin.f4bPf(objectRef, activity);
                    }
                });
            }
            if (params != null) {
                params.toString();
            }
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.toString();
            final String string = jSONObject.getString("amount");
            final String string2 = jSONObject.getString("payeevpa");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            final String string3 = jSONObject.getString("payeeName");
            final String strOZ7qYn = Si.MY3jR.oZ7qYn(jSONObject, "note");
            final String strOZ7qYn2 = Si.MY3jR.oZ7qYn(jSONObject, "refId");
            final String strOZ7qYn3 = Si.MY3jR.oZ7qYn(jSONObject, "refUrl");
            String string4 = jSONObject.getString("credType");
            final String string5 = jSONObject.getString("payervpa");
            final String strOZ7qYn4 = Si.MY3jR.oZ7qYn(jSONObject, "internationalFlow");
            final String strOZ7qYn5 = Si.MY3jR.oZ7qYn(jSONObject, "payerAccRefId");
            final String strOZ7qYn6 = Si.MY3jR.oZ7qYn(jSONObject, SDKConstants.PG_BIO_AUTH_REF);
            final String string6 = jSONObject.getString("mandateSubType");
            final String strOZ7qYn7 = Si.MY3jR.oZ7qYn(jSONObject, "createMandatePayAmount");
            if (StringsKt.equals(string4, "mandate", true)) {
                nUIvmoc = net.one97.paytm.pluginupi.common.utils.NUIvmoc.Mandate;
            } else if (StringsKt.equals(string4, "setBioAuth", true)) {
                nUIvmoc = net.one97.paytm.pluginupi.common.utils.NUIvmoc.BioAuth;
            } else {
                nUIvmoc = StringsKt.equals(string4, "setInternationalFlow", true) ? net.one97.paytm.pluginupi.common.utils.NUIvmoc.InternationalFlow : net.one97.paytm.pluginupi.common.utils.NUIvmoc.Pay;
            }
            final boolean zOptBoolean = jSONObject.optBoolean(PostPaymentConstants.SF_CACHE_KEY_IS_P2P);
            final boolean zOptBoolean2 = jSONObject.optBoolean(PostPaymentConstants.SF_CACHE_KEY_IS_P2M);
            String str3 = strOptString;
            if (nUIvmoc == net.one97.paytm.pluginupi.common.utils.NUIvmoc.BioAuth) {
                try {
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(CJRPGTransactionRequestUtils.PAYER_CREDS_ALLOWED);
                    try {
                        if (jSONArrayOptJSONArray != null) {
                            nUIvmoc2 = nUIvmoc;
                            arrayList = (ArrayList) new Gson().fromJson(jSONArrayOptJSONArray.toString(), new TypeToken<List<? extends UpiCredsAllowed>>() { // from class: net.one97.paytm.phoenix.plugin.PaytmPhoenixMoneyTransferPlugin$openMpinFromAccRefId$bioAuthOBCredAllowedList$type$1
                            }.getType());
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                        } else {
                            nUIvmoc2 = nUIvmoc;
                            arrayList = new ArrayList();
                        }
                    } catch (Exception e10) {
                        e = e10;
                        e.getMessage();
                        arrayList = new ArrayList();
                    }
                } catch (Exception e11) {
                    e = e11;
                    nUIvmoc2 = nUIvmoc;
                }
            } else {
                nUIvmoc2 = nUIvmoc;
                arrayList = new ArrayList();
            }
            final ArrayList arrayList2 = arrayList;
            final net.one97.paytm.pluginupi.common.utils.NUIvmoc nUIvmoc3 = nUIvmoc2;
            net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a.yxejkub(activity, str3, null, new Function1() { // from class: net.one97.paytm.phoenix.plugin.ZnYtB8l
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PaytmPhoenixMoneyTransferPlugin.myMyVU(string, string5, nUIvmoc3, arrayList2, string3, strOZ7qYn, strOZ7qYn2, string6, strOZ7qYn3, strOZ7qYn7, zOptBoolean, zOptBoolean2, strOZ7qYn4, objectRef, activity, string2, strOZ7qYn5, str2, strOZ7qYn6, this, h5Event, (net.one97.paytm.pluginupi.common.utils.GMtmhHQ) obj);
                }
            });
        } catch (Exception e12) {
            m7KrVcu(this, h5Event, "Data Parsing error exception " + e12.getMessage(), null, null, false, null, null, 108, null);
        }
    }

    public final void eTQUrp(Activity activity, Fi.RFQ3AA8 rfq3aa8, H5Event h5Event) throws JSONException {
        Exception exc;
        String strOptString;
        String strOZ7qYn;
        JSONObject jSONObjectOptJSONObject;
        try {
            try {
                if (!GTMLoader.pGHyP().mK94T("mandate_redirect_enable", false)) {
                    rrOpSI(activity, h5Event);
                    return;
                }
                JSONObject params = h5Event.getParams();
                if (params == null || (strOptString = params.optString("txnId")) == null) {
                    strOptString = "";
                }
                if (StringsKt.isBlank(strOptString)) {
                    sendCustomErrorMessage(h5Event, Fi.AAnYcst.INVALID_PARAM, "txnId is missing");
                    return;
                }
                if (params == null || (jSONObjectOptJSONObject = params.optJSONObject("rawPayload")) == null || (strOZ7qYn = jSONObjectOptJSONObject.toString()) == null) {
                    strOZ7qYn = params != null ? Si.MY3jR.oZ7qYn(params, "rawPayload") : null;
                }
                try {
                    if (strOZ7qYn == null || StringsKt.isBlank(strOZ7qYn)) {
                        sendCustomErrorMessage(h5Event, Fi.AAnYcst.INVALID_PARAM, "rawPayload is missing");
                        return;
                    }
                    String strOZ7qYn2 = params != null ? Si.MY3jR.oZ7qYn(params, "screenName") : null;
                    aNB31q(strOZ7qYn, rfq3aa8, h5Event);
                    JQAVH jqavh = JQAVH.eszJ2B0a;
                    if (strOZ7qYn2 == null) {
                        strOZ7qYn2 = "H5";
                    }
                    jqavh.oyaOvpOs(activity, new JQAVH.MY3jR(strOZ7qYn, strOptString, strOZ7qYn2));
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("success", true);
                    jSONObject.put("txnId", strOptString);
                    net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, jSONObject, false, 4, null);
                    return;
                } catch (Exception e10) {
                    e = e10;
                }
            } catch (Exception e11) {
                exc = e11;
            }
        } catch (Exception e12) {
            e = e12;
        }
        exc = e;
        sendCustomErrorMessage(h5Event, Fi.AAnYcst.INVALID_PARAM, "checkStatusPolling data is invalid " + exc.getLocalizedMessage());
        exc.getMessage();
    }

    public final void egsKh(Activity activity, Fi.RFQ3AA8 rfq3aa8, H5Event h5Event) throws JSONException {
        H5Event h5Event2;
        Exception exc;
        String string;
        if (!GTMLoader.pGHyP().mK94T("mandate_redirect_enable", false)) {
            rrOpSI(activity, h5Event);
            return;
        }
        try {
            JSONObject params = h5Event.getParams();
            if (params != null) {
                try {
                    string = params.toString();
                } catch (Exception e10) {
                    exc = e10;
                    h5Event2 = h5Event;
                }
            } else {
                string = null;
            }
            if (string == null) {
                string = "";
            }
            String str = string;
            if (StringsKt.isBlank(str)) {
                sendCustomErrorMessage(h5Event, Fi.AAnYcst.INVALID_PARAM, "redirectToPps params are empty");
                return;
            }
            aNB31q(str, rfq3aa8, h5Event);
            MandatePpsSessionManager.openOrUpdate$default(MandatePpsSessionManager.INSTANCE, activity, str, null, 4, null);
            h5Event2 = h5Event;
            try {
                net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event2, rfq3aa8, false, 4, null);
                return;
            } catch (Exception e11) {
                e = e11;
            }
        } catch (Exception e12) {
            e = e12;
            h5Event2 = h5Event;
        }
        exc = e;
        exc.getMessage();
        sendCustomErrorMessage(h5Event2, Fi.AAnYcst.INVALID_PARAM, "redirectToPps failed: " + exc.getLocalizedMessage());
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        event.getBridgeName();
        Activity activity = event.getActivity();
        if (activity == null) {
            new Function0() { // from class: net.one97.paytm.phoenix.plugin.AL02fFI
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PaytmPhoenixMoneyTransferPlugin.fk0tr();
                }
            };
            return true;
        }
        String bridgeName = event.getBridgeName();
        if (bridgeName == null) {
            return true;
        }
        switch (bridgeName.hashCode()) {
            case -1472163294:
                if (bridgeName.equals("paytmMandateOpenPps")) {
                    ydGaB1bU(activity, bridgeContext, event);
                    break;
                }
                break;
            case -1146096190:
                if (bridgeName.equals("mtMandateIntentCallback")) {
                    z3luKc(activity, bridgeContext, event);
                    break;
                }
                break;
            case -1001496100:
                if (bridgeName.equals("callCheckStatus")) {
                    mK94T(activity, event);
                    break;
                }
                break;
            case -952768123:
                if (bridgeName.equals("liteAutoPayTopup")) {
                    JSONObject params = event.getParams();
                    yiLiUsMh(activity, params != null ? params.optString("autoPayMandateData") : null, event);
                    break;
                }
                break;
            case -587008132:
                if (bridgeName.equals("redirectToPps")) {
                    egsKh(activity, bridgeContext, event);
                    break;
                }
                break;
            case 626307583:
                if (bridgeName.equals("callCommonPay")) {
                    nyeBEo(activity, event);
                    break;
                }
                break;
            case 1257642567:
                if (bridgeName.equals("callCheckStatusPolling")) {
                    eTQUrp(activity, bridgeContext, event);
                    break;
                }
                break;
            case 1607488569:
                if (bridgeName.equals("paytmMandateOpenMpin")) {
                    d3penA(activity, bridgeContext, event);
                    break;
                }
                break;
        }
        return true;
    }

    public final void jdF33N(Activity activity) {
        activity.finishAndRemoveTask();
    }

    public final void mK94T(Activity activity, H5Event h5Event) throws JSONException {
        String strOptString;
        try {
            JSONObject params = h5Event.getParams();
            if (params == null || (strOptString = params.optString("txnId")) == null) {
                strOptString = "";
            }
            String str = strOptString;
            if (StringsKt.isBlank(str)) {
                sendCustomErrorMessage(h5Event, Fi.AAnYcst.INVALID_PARAM, "txnId is missing");
                return;
            }
            String strOZ7qYn = params != null ? Si.MY3jR.oZ7qYn(params, "screenName") : null;
            N1vNRFSd n1vNRFSd = new N1vNRFSd(h5Event, str);
            if (strOZ7qYn == null) {
                strOZ7qYn = "H5";
            }
            MTSDKInteractor.rtsRj(activity, str, n1vNRFSd, strOZ7qYn, false, 16, null);
        } catch (Exception e10) {
            sendCustomErrorMessage(h5Event, Fi.AAnYcst.INVALID_PARAM, "checkStatus data is invalid " + e10.getLocalizedMessage());
            e10.getMessage();
        }
    }

    public final void nyeBEo(Activity activity, H5Event h5Event) throws JSONException {
        JSONObject jSONObject;
        try {
            JSONObject params = h5Event.getParams();
            if (params == null || (jSONObject = params.optJSONObject("payRequest")) == null) {
                JSONObject params2 = h5Event.getParams();
                String strOptString = params2 != null ? params2.optString("payRequest") : null;
                if (strOptString == null) {
                    strOptString = "";
                }
                if (StringsKt.isBlank(strOptString)) {
                    strOptString = "{}";
                }
                jSONObject = new JSONObject(strOptString);
            }
            String strOptString2 = jSONObject.optString("txnId");
            Intrinsics.checkNotNull(strOptString2);
            if (StringsKt.isBlank(strOptString2)) {
                sendCustomErrorMessage(h5Event, Fi.AAnYcst.INVALID_PARAM, "payRequest.txnId is missing");
                return;
            }
            CommonPayDataModel commonPayDataModel = (CommonPayDataModel) new Gson().fromJson(jSONObject.toString(), CommonPayDataModel.class);
            if (commonPayDataModel == null) {
                throw new IllegalArgumentException("Unable to parse payRequest");
            }
            MTSDKInteractor.eszJ2B0a.n84TFkA9(activity, commonPayDataModel, new XbU7b(h5Event), CJRCommonNetworkCall.VerticalId.f809H5);
        } catch (Exception e10) {
            sendCustomErrorMessage(h5Event, Fi.AAnYcst.INVALID_PARAM, "commonPay data is invalid " + e10.getLocalizedMessage());
            e10.getMessage();
        }
    }

    public final void rrOpSI(final Activity activity, H5Event h5Event) {
        try {
            JSONObject params = h5Event.getParams();
            String strOptString = params != null ? params.optString("txnId") : null;
            if (strOptString == null) {
                strOptString = "";
            }
            final net.one97.paytm.utils.PI2oT3rO.N1vNRFSd n1vNRFSd = new net.one97.paytm.utils.PI2oT3rO.N1vNRFSd();
            n1vNRFSd.vBYu1(CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER.value);
            n1vNRFSd.qTUhfZ("PaytmPhoenixMoneyTransferPlugin.handleRedirectToPps");
            n1vNRFSd.tV9jQB5("redirectToPps");
            n1vNRFSd.pIeOLUO0("mandate_redirect_enable=false|action=no-op");
            if (strOptString.length() > 0) {
                n1vNRFSd.cNOKsX(strOptString);
            }
            n1vNRFSd.pfHToxF("handleRedirectToPps: gate off, no-op");
            n1vNRFSd.xAepMXB(net.one97.paytm.utils.PI2oT3rO.RFQ3AA8.LocalError.stringValue);
            net.one97.paytm.utils.PNhZ1c.eszJ2B0a.execute(new Runnable() { // from class: net.one97.paytm.phoenix.plugin.TPlO3
                @Override // java.lang.Runnable
                public final void run() {
                    PaytmPhoenixMoneyTransferPlugin.hOK23P5(n1vNRFSd, activity);
                }
            });
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void sVizei(H5Event h5Event, String str, String str2, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, boolean z10, String str3, Map map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (str == null) {
            str = n1vNRFSd != null ? n1vNRFSd.getMessage() : null;
            if (str == null) {
                str = n1vNRFSd != null ? n1vNRFSd.getAlertMessage() : null;
                if (str == null) {
                    str = "Something went wrong";
                }
            }
        }
        if (str2 == null) {
            str2 = n1vNRFSd != null ? n1vNRFSd.getmErrorCode() : null;
            if (str2 == null) {
                str2 = "UPL-DEF";
            }
        }
        jSONObject.put("success", false);
        jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, str);
        jSONObject.put("errorCode", str2);
        jSONObject.put("status", str3);
        jSONObject.put("suppressError", z10);
        jSONObject.put("data", n1vNRFSd != null ? n1vNRFSd.getmErrorCode() : null);
        JSONObject jSONObjectEszJ2B0a = njNibPNp.eszJ2B0a(map);
        if (jSONObjectEszJ2B0a != null) {
            jSONObject.put("additionalMetadata", jSONObjectEszJ2B0a);
        }
        h5Event.getBridgeName();
        jSONObject.toString();
        sendError(h5Event, jSONObject);
    }

    public final void wtGiK9b(H5Event h5Event, String str, net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u.MY3jR mY3jR, String str2) throws JSONException {
        Object objM429constructorimpl;
        String status = mY3jR != null ? mY3jR.getStatus() : null;
        try {
            Result.Companion companion = Result.INSTANCE;
            if (str2 == null) {
                str2 = "";
            }
            objM429constructorimpl = Result.m429constructorimpl(new JSONObject(str2));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (thM432exceptionOrNullimpl != null) {
            thM432exceptionOrNullimpl.getMessage();
            objM429constructorimpl = new JSONObject();
        }
        JSONObject jSONObject = (JSONObject) objM429constructorimpl;
        jSONObject.put("success", StringsKt.equals(status, net.one97.paytm.upi.transaction.common.models.VVpVRy.SUCCESS.getValue(), true));
        jSONObject.put("txnId", str);
        jSONObject.toString();
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, jSONObject, false, 4, null);
    }

    public final void ydGaB1bU(Activity activity, Fi.RFQ3AA8 rfq3aa8, H5Event h5Event) throws JSONException {
        String strOptString;
        String status;
        Boolean retryableTxn;
        String rc2;
        String requestId;
        String message;
        String rrn;
        String orderId;
        String mid;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        String strOptString6;
        String strOptString7;
        String strOptString8;
        String strOptString9;
        String strOptString10;
        JSONObject params = h5Event.getParams();
        String str = (params == null || (strOptString10 = params.optString("accRef")) == null) ? "" : strOptString10;
        if (params == null || (strOptString = params.optString("data")) == null) {
            strOptString = "";
        }
        String str2 = (params == null || (strOptString9 = params.optString("txnId")) == null) ? "" : strOptString9;
        String str3 = (params == null || (strOptString8 = params.optString("mandateSubType")) == null) ? "" : strOptString8;
        String str4 = (params == null || (strOptString7 = params.optString(TxnTagBottomSheetV3.EVENT_CATEGORY)) == null) ? "" : strOptString7;
        String str5 = (params == null || (strOptString6 = params.optString("subTitle")) == null) ? "" : strOptString6;
        String str6 = (params == null || (strOptString5 = params.optString("payeeVPA")) == null) ? "" : strOptString5;
        String str7 = (params == null || (strOptString4 = params.optString("payeeImageUrl")) == null) ? "" : strOptString4;
        String str8 = (params == null || (strOptString3 = params.optString("eventLabelPaymentType")) == null) ? "" : strOptString3;
        String str9 = (params == null || (strOptString2 = params.optString("pspName")) == null) ? "" : strOptString2;
        String strOptString11 = params != null ? params.optString("profileBgColor") : null;
        String strOptString12 = params != null ? params.optString("profileTextColor") : null;
        if (params != null) {
            params.toString();
        }
        try {
            JSONObject jSONObject = new JSONObject(strOptString);
            String strOZ7qYn = Si.MY3jR.oZ7qYn(jSONObject, "amount");
            if (strOZ7qYn != null && !StringsKt.isBlank(strOZ7qYn)) {
                String strGOqrBax = p497q7.Lx1jI.gOqrBax(strOZ7qYn);
                Intrinsics.checkNotNullExpressionValue(strGOqrBax, "getCleanString(...)");
                jSONObject.put("amount", strGOqrBax);
            }
            net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u.MY3jR mY3jR = (net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u.MY3jR) new Gson().fromJson(jSONObject.toString(), net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u.MY3jR.class);
            net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst = new net.one97.paytm.pluginupi.common.model.AAnYcst();
            net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u cWlPQz9u = new net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u();
            cWlPQz9u.setmDetails(mY3jR);
            aAnYcst.setMobileAppData(cWlPQz9u);
            if (mY3jR != null && (mid = mY3jR.getMid()) != null) {
                aAnYcst.setMid(mid);
            }
            if (mY3jR != null && (orderId = mY3jR.getOrderId()) != null) {
                aAnYcst.setOrderId(orderId);
            }
            if (mY3jR != null && (rrn = mY3jR.getRrn()) != null) {
                aAnYcst.setBankRRN(rrn);
            }
            if (mY3jR != null && (message = mY3jR.getMessage()) != null) {
                aAnYcst.setMessage(message);
            }
            if (mY3jR != null && (requestId = mY3jR.getRequestId()) != null) {
                aAnYcst.setSeqNo(requestId);
            }
            if (mY3jR != null && (rc2 = mY3jR.getRc()) != null) {
                aAnYcst.setResponse(rc2);
            }
            if (mY3jR != null && (retryableTxn = mY3jR.getRetryableTxn()) != null) {
                aAnYcst.setRetryableTxn(retryableTxn);
            }
            boolean z10 = false;
            aAnYcst.setCommonPayApi(false);
            if (mY3jR == null || (status = mY3jR.getStatus()) == null || !StringsKt.equals(status, net.one97.paytm.upi.transaction.common.models.VVpVRy.FAILURE.getValue(), true)) {
                z10 = true;
            }
            aAnYcst.setSuccess(z10);
            activity.startActivity(MTPostTxnV2.INSTANCE.zDWsfFRp(activity, new PPSMandateDataModel(str, str2, str6, str3, str4, str8, str5, str7, aAnYcst, str9, strOptString11, strOptString12)));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", "true");
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, jSONObject2, false, 4, null);
        } catch (Exception e10) {
            sendCustomErrorMessage(h5Event, Fi.AAnYcst.INVALID_PARAM, "checks status Data is Invalid " + e10.getLocalizedMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:151:0x0225 A[Catch: Exception -> 0x0216, TRY_LEAVE, TryCatch #6 {Exception -> 0x0216, blocks: (B:144:0x0212, B:151:0x0225), top: B:175:0x0199 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v67 */
    /* JADX WARN: Type inference failed for: r0v68, types: [T] */
    /* JADX WARN: Type inference failed for: r0v84 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [net.one97.paytm.pluginupi.common.utils.NUIvmoc] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17, types: [Be.RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [Be.RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r1v9 */
    public final void yiLiUsMh(final Activity activity, String str, final H5Event h5Event) {
        String str2;
        ?? r10;
        boolean z10;
        String asString;
        String str3;
        final String asString2;
        String str4;
        final Be.RFQ3AA8 rfq3aa8 = new Be.RFQ3AA8() { // from class: net.one97.paytm.phoenix.plugin.DrXCNOo9
            @Override // Be.RFQ3AA8
            public final void eszJ2B0a(boolean z11, String str5, String str6, String str7) {
                PaytmPhoenixMoneyTransferPlugin.gOqrBax(this.eszJ2B0a, h5Event, z11, str5, str6, str7);
            }
        };
        if (str == null || str.length() == 0) {
            rfq3aa8.eszJ2B0a(false, "FAILED", net.one97.paytm.pluginupi.lite.XVd5q.eszJ2B0a.ajI4U(), "Data is h5 is null or empty");
            return;
        }
        try {
            final Gson gson = new Gson();
            final JsonObject jsonObject = (JsonObject) gson.fromJson(str, JsonObject.class);
            JsonElement jsonElement = jsonObject.get("txnId");
            final String asString3 = null;
            final String asString4 = jsonElement != null ? jsonElement.getAsString() : null;
            JsonElement jsonElement2 = jsonObject.get("amount");
            final String asString5 = jsonElement2 != null ? jsonElement2.getAsString() : null;
            JsonElement jsonElement3 = jsonObject.get("flowName");
            if (jsonElement3 == null || (asString = jsonElement3.getAsString()) == null) {
                asString = "";
            }
            final String str5 = asString;
            JsonElement jsonElement4 = jsonObject.get(SDKConstants.PAYEE_VPA);
            final String asString6 = jsonElement4 != null ? jsonElement4.getAsString() : null;
            JsonElement jsonElement5 = jsonObject.get("payeeName");
            final String asString7 = jsonElement5 != null ? jsonElement5.getAsString() : null;
            JsonElement jsonElement6 = jsonObject.get("note");
            final String asString8 = jsonElement6 != null ? jsonElement6.getAsString() : null;
            JsonElement jsonElement7 = jsonObject.get("refId");
            final String asString9 = jsonElement7 != null ? jsonElement7.getAsString() : null;
            try {
                JsonElement jsonElement8 = jsonObject.get("refUrl");
                if (jsonElement8 != null) {
                    asString3 = jsonElement8.getAsString();
                }
                JsonElement jsonElement9 = jsonObject.get("credType");
                String asString10 = jsonElement9 != null ? jsonElement9.getAsString() : asString3;
                JsonElement jsonElement10 = jsonObject.get(SDKConstants.PAYER_VPA);
                if (jsonElement10 != null) {
                    asString3 = jsonElement10.getAsString();
                }
                JsonElement jsonElement11 = jsonObject.get("payerAccount");
                String asString11 = jsonElement11 != null ? jsonElement11.getAsString() : asString3;
                JsonElement jsonElement12 = jsonObject.get("payerBankName");
                String asString12 = jsonElement12 != null ? jsonElement12.getAsString() : asString3;
                JsonElement jsonElement13 = jsonObject.get("pspName");
                final String asString13 = jsonElement13 != null ? jsonElement13.getAsString() : asString3;
                Object objFromJson = gson.fromJson(jsonObject.getAsJsonArray("credBlock"), new TypeToken<List<? extends UpiCredsAllowed>>() { // from class: net.one97.paytm.phoenix.plugin.PaytmPhoenixMoneyTransferPlugin$startLiteAutoPay$type$1
                }.getType());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                final ArrayList arrayList = (ArrayList) objFromJson;
                JsonElement jsonElement14 = jsonObject.get("mandateSubType");
                if (jsonElement14 != null) {
                    str3 = null;
                    asString2 = jsonElement14.getAsString();
                } else {
                    str3 = asString3;
                    asString2 = str3;
                }
                try {
                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    try {
                        JsonElement jsonElement15 = jsonObject.get("createMandatePayAmount");
                        objectRef.element = jsonElement15 != null ? jsonElement15.getAsString() : str3;
                    } catch (Exception e10) {
                        net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
                    }
                    try {
                        final ?? r14 = StringsKt.equals(asString10, "mandate", true) ? net.one97.paytm.pluginupi.common.utils.NUIvmoc.Mandate : str3;
                        JsonElement jsonElement16 = jsonObject.get("balanceThreshold");
                        String asString14 = jsonElement16 != null ? jsonElement16.getAsString() : str3;
                        JsonElement jsonElement17 = jsonObject.get("topupAmount");
                        ?? asString15 = jsonElement17 != null ? jsonElement17.getAsString() : str3;
                        try {
                            if (asString5 != null) {
                                try {
                                    if (asString5.length() == 0 || asString6 == null || asString6.length() == 0 || asString3 == null || asString3.length() == 0 || arrayList.isEmpty() || r14 == 0 || asString4 == null || asString4.length() == 0 || asString12 == null || asString12.length() == 0 || asString13 == null || asString13.length() == 0 || asString14 == null || asString14.length() == 0 || asString15 == 0 || asString15.length() == 0 || asString2 == null || asString2.length() == 0) {
                                        str4 = "FAILED";
                                        r10 = rfq3aa8;
                                        str2 = str4;
                                        z10 = false;
                                        try {
                                            r10.eszJ2B0a(false, str2, net.one97.paytm.pluginupi.lite.XVd5q.eszJ2B0a.ajI4U(), "Mandatory data to open mpin is null or empty");
                                            asString15 = r10;
                                        } catch (Exception e11) {
                                            e = e11;
                                            r10.eszJ2B0a(z10, str2, net.one97.paytm.pluginupi.lite.XVd5q.eszJ2B0a.ajI4U(), "Exception in parsing data : " + e.getMessage());
                                        }
                                    } else {
                                        final String str6 = asString11;
                                        final String str7 = asString12;
                                        str4 = "FAILED";
                                        try {
                                            Runnable runnable = new Runnable() { // from class: net.one97.paytm.phoenix.plugin.B7egvu
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    PaytmPhoenixMoneyTransferPlugin.jNLC3lHE(activity, asString7, asString8, asString9, asString2, str7, str6, asString3, objectRef, asString5, asString6, asString3, asString4, r14, arrayList, asString13, jsonObject, gson, str5, rfq3aa8, this, h5Event);
                                                }
                                            };
                                            asString15 = rfq3aa8;
                                            activity.runOnUiThread(runnable);
                                        } catch (Exception e12) {
                                            e = e12;
                                            asString15 = rfq3aa8;
                                            str2 = str4;
                                            r10 = asString15;
                                            z10 = false;
                                            r10.eszJ2B0a(z10, str2, net.one97.paytm.pluginupi.lite.XVd5q.eszJ2B0a.ajI4U(), "Exception in parsing data : " + e.getMessage());
                                        }
                                    }
                                } catch (Exception e13) {
                                    e = e13;
                                    str4 = "FAILED";
                                    asString15 = rfq3aa8;
                                }
                            } else {
                                str4 = "FAILED";
                                r10 = rfq3aa8;
                                str2 = str4;
                                z10 = false;
                                r10.eszJ2B0a(false, str2, net.one97.paytm.pluginupi.lite.XVd5q.eszJ2B0a.ajI4U(), "Mandatory data to open mpin is null or empty");
                                asString15 = r10;
                            }
                        } catch (Exception e14) {
                            e = e14;
                        }
                    } catch (Exception e15) {
                        e = e15;
                        str2 = "FAILED";
                        r10 = rfq3aa8;
                    }
                } catch (Exception e16) {
                    e = e16;
                    str2 = "FAILED";
                    r10 = rfq3aa8;
                }
            } catch (Exception e17) {
                e = e17;
                r10 = rfq3aa8;
            }
        } catch (Exception e18) {
            e = e18;
            str2 = "FAILED";
            r10 = rfq3aa8;
        }
    }

    public final void z3luKc(Activity activity, Fi.RFQ3AA8 rfq3aa8, H5Event h5Event) throws JSONException {
        H5Event h5Event2;
        String strOptString;
        try {
            JSONObject params = h5Event.getParams();
            if (params == null || (strOptString = params.optString("intentResponse")) == null) {
                strOptString = "";
            }
            IntentMandateModel intentMandateModel = (IntentMandateModel) new Gson().fromJson(strOptString, IntentMandateModel.class);
            if (intentMandateModel.getPaymentDetails() != null) {
                StringBuilder sb2 = new StringBuilder("");
                Intent intent = new Intent();
                HashMap<String, String> paymentDetails = intentMandateModel.getPaymentDetails();
                if (paymentDetails != null) {
                    for (Map.Entry<String, String> entry : paymentDetails.entrySet()) {
                        String key = entry.getKey();
                        String value = entry.getValue();
                        intent.putExtra(key, value);
                        sb2.append(key + p497q7.SFMiYa.EQUAL_TO + value);
                        sb2.append("&");
                    }
                }
                intent.putExtra("response", StringsKt.removeSuffix(sb2, "&").toString());
                intent.setFlags(33554432);
                if (params != null) {
                    params.toString();
                }
                intent.toString();
                activity.setResult(-1, intent);
                jdF33N(activity);
                return;
            }
            h5Event2 = h5Event;
            try {
                m7KrVcu(this, h5Event2, "IntentMandate HasMap Data is empty or Null", null, null, false, null, null, 108, null);
                activity.setResult(0, null);
                jdF33N(activity);
                return;
            } catch (Exception e10) {
                e = e10;
            }
        } catch (Exception e11) {
            e = e11;
            h5Event2 = h5Event;
        }
        sendCustomErrorMessage(h5Event2, Fi.AAnYcst.INVALID_PARAM, "IntentMandate HasMap  Data is Invalid " + e.getLocalizedMessage());
        e.getLocalizedMessage();
        e.getMessage();
        activity.setResult(0, null);
        jdF33N(activity);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class XbU7b implements Df.AAnYcst {
        public final /* synthetic */ H5Event aXYSYCVY;

        public XbU7b(H5Event h5Event) {
            this.aXYSYCVY = h5Event;
        }

        /* JADX WARN: Code duplicated, block: B:12:0x001a  */
        @Override // Df.AAnYcst
        public void onError(NetworkResponse networkResponse) throws JSONException {
            String str;
            byte[] bArr;
            if (networkResponse == null || (bArr = networkResponse.data) == null) {
                str = "CommonPay request failed";
            } else {
                str = new String(bArr, Charsets.UTF_8);
                if (StringsKt.isBlank(str)) {
                    str = null;
                }
                if (str == null) {
                    str = "CommonPay request failed";
                }
            }
            PaytmPhoenixMoneyTransferPlugin.m7KrVcu(PaytmPhoenixMoneyTransferPlugin.this, this.aXYSYCVY, str, "COMMON_PAY_FAILED", null, false, null, null, 104, null);
        }

        @Override // Df.AAnYcst
        public void onSuccess(CommonPayResponseModel commonPayResponseModel) throws JSONException {
            if (commonPayResponseModel == null) {
                PaytmPhoenixMoneyTransferPlugin.m7KrVcu(PaytmPhoenixMoneyTransferPlugin.this, this.aXYSYCVY, "CommonPay returned no response", "COMMON_PAY_FAILED", null, false, null, null, 120, null);
                return;
            }
            JSONObject jSONObject = new JSONObject(PaytmPhoenixMoneyTransferPlugin.this.ceTXybVl(commonPayResponseModel));
            jSONObject.toString();
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(PaytmPhoenixMoneyTransferPlugin.this, this.aXYSYCVY, jSONObject, false, 4, null);
        }

        @Override // Df.AAnYcst
        public void onSuccess(LitePayResponseModel litePayResponseModel) {
        }

        @Override // Df.AAnYcst
        public void onSuccess(MandateResponse mandateResponse) {
        }
    }
}
