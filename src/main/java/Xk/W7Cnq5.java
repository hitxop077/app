package Xk;

import Yk.MandateBridgeData;
import Yk.MandateBridgePayload;
import Yk.MandatePayeeDetails;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.paytm.network.utils.RedirectTrail;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.SetsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import org.json.JSONException;
import org.json.JSONObject;
import p012a8.QSF.unxpZGuGQEiNMG;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class W7Cnq5 {
    public static final W7Cnq5 eszJ2B0a = new W7Cnq5();
    public static final Set aXYSYCVY = SetsKt.setOf((Object[]) new String[]{"txnId", "type", "screenName", "flowType", "flowName", "mandateSubType", "subTitle", "receiverProfileImage", "profileBgColor", "profileTextColor", "accRef", p524r4.HicDZW.KEY_ACC_REF_ID, "pspName", SDKConstants.PAYEE_VPA, "payeeVPA", TxnTagBottomSheetV3.EVENT_CATEGORY, "eventLabelPaymentType"});
    public static final Lazy eLbhX59K = LazyKt.lazy(new Function0() { // from class: Xk.XbU7b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return W7Cnq5.zDWsfFRp();
        }
    });
    public static final Set zDWsfFRp = SetsKt.setOf((Object[]) new String[]{"payeeDetails", "payerDetails", "mandateInfo", "messageList", "ctaList", "fallbackData", "timerPhases", "timeLineHeaders", "timeline", "bottomSheet", "bottomSheetList", "txnMetaInfo", "shareReceipt", "paymentSummaryCard", "paymentBreakupCard"});
    public static final Set ivfTYNl = SetsKt.setOf((Object[]) new String[]{"displayNewScreen", "referralFlag"});
    public static final int osx7Pl0E = 8;

    public static final Gson zDWsfFRp() {
        return new Gson();
    }

    public final void dUI84(JSONObject jSONObject) throws JSONException {
        Object objOpt = jSONObject.opt("data");
        if (!(objOpt instanceof String) || StringsKt.isBlank((CharSequence) objOpt)) {
            return;
        }
        jSONObject.put("data", new JSONObject((String) objOpt));
    }

    public final Gson eLbhX59K() {
        return (Gson) eLbhX59K.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0014 A[PHI: r1
  0x0014: PHI (r1v5 java.lang.String) = (r1v1 java.lang.String), (r1v7 java.lang.String) binds: [B:20:0x0026, B:10:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:13:0x0016  */
    /* JADX WARN: Code duplicated, block: B:19:0x0025  */
    /* JADX WARN: Code duplicated, block: B:21:0x0028  */
    /* JADX WARN: Code duplicated, block: B:25:0x0031  */
    public final MandatePayeeDetails ivfTYNl(MandatePayeeDetails mandatePayeeDetails, String str) {
        String logo;
        String imageUrl;
        if (mandatePayeeDetails == null || (logo = mandatePayeeDetails.getImageUrl()) == null) {
            if (mandatePayeeDetails != null || (logo = mandatePayeeDetails.getLogo()) == null || StringsKt.isBlank(logo)) {
                logo = null;
            }
            if (logo == null) {
                str = logo;
            } else if (str != null || StringsKt.isBlank(str)) {
                str = null;
            }
        } else {
            if (StringsKt.isBlank(logo)) {
                logo = null;
            }
            if (logo == null) {
                if (mandatePayeeDetails != null) {
                    logo = null;
                } else {
                    logo = null;
                }
                if (logo == null) {
                    str = logo;
                } else if (str != null) {
                    str = null;
                } else {
                    str = null;
                }
            } else {
                str = logo;
            }
        }
        if (str == null && mandatePayeeDetails == null) {
            return null;
        }
        MandatePayeeDetails mandatePayeeDetails2 = mandatePayeeDetails == null ? new MandatePayeeDetails(null, null, null, null, null, 31, null) : mandatePayeeDetails;
        if (str == null) {
            imageUrl = mandatePayeeDetails != null ? mandatePayeeDetails.getImageUrl() : null;
        } else {
            imageUrl = str;
        }
        return MandatePayeeDetails.aXYSYCVY(mandatePayeeDetails2, null, null, imageUrl, null, null, 27, null);
    }

    public final MandateBridgePayload oZ7qYn(String str) {
        if (str != null && !StringsKt.isBlank(str)) {
            try {
                JSONObject jSONObjectZPJpxWz = zPJpxWz(rjljd6i(new JSONObject(str)));
                dUI84(jSONObjectZPJpxWz);
                JsonObject asJsonObject = JsonParser.parseString(jSONObjectZPJpxWz.toString()).getAsJsonObject();
                Intrinsics.checkNotNull(asJsonObject);
                aXYSYCVY(asJsonObject);
                MandateBridgePayload mandateBridgePayload = (MandateBridgePayload) eLbhX59K().fromJson((JsonElement) asJsonObject, MandateBridgePayload.class);
                if (mandateBridgePayload == null) {
                    return null;
                }
                return osx7Pl0E(mandateBridgePayload);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
        return null;
    }

    public final MandateBridgePayload osx7Pl0E(MandateBridgePayload mandateBridgePayload) {
        String subHeader;
        MandateBridgeData data = mandateBridgePayload.getData();
        if (data == null) {
            return mandateBridgePayload;
        }
        MandatePayeeDetails mandatePayeeDetailsIvfTYNl = ivfTYNl(data.getPayeeDetails(), mandateBridgePayload.getReceiverProfileImage());
        String mandateSubType = data.getMandateSubType();
        if (mandateSubType == null) {
            mandateSubType = mandateBridgePayload.getMandateSubType();
        }
        String str = mandateSubType;
        String subTitle = data.getSubTitle();
        if (subTitle == null) {
            subTitle = mandateBridgePayload.getSubTitle();
        }
        String str2 = subTitle;
        String subHeader2 = data.getSubHeader();
        String str3 = (subHeader2 != null || ((subHeader2 = mandateBridgePayload.getSubTitle()) != null && ((subHeader = data.getSubHeader()) == null || StringsKt.isBlank(subHeader)))) ? subHeader2 : null;
        String profileBgColor = data.getProfileBgColor();
        if (profileBgColor == null) {
            profileBgColor = mandateBridgePayload.getProfileBgColor();
        }
        String str4 = profileBgColor;
        String profileTextColor = data.getProfileTextColor();
        if (profileTextColor == null) {
            profileTextColor = mandateBridgePayload.getProfileTextColor();
        }
        String str5 = profileTextColor;
        String eventCategory = data.getEventCategory();
        if (eventCategory == null) {
            eventCategory = mandateBridgePayload.getEventCategory();
        }
        String str6 = eventCategory;
        String eventLabelPaymentType = data.getEventLabelPaymentType();
        if (eventLabelPaymentType == null) {
            eventLabelPaymentType = mandateBridgePayload.getEventLabelPaymentType();
        }
        return MandateBridgePayload.aXYSYCVY(mandateBridgePayload, null, null, data.eszJ2B0a((2147426239 & 1) != 0 ? data.txnStatus : null, (2147426239 & 2) != 0 ? data.status : null, (2147426239 & 4) != 0 ? data.respCode : null, (2147426239 & 8) != 0 ? data.rc : null, (2147426239 & 16) != 0 ? data.respMessage : null, (2147426239 & 32) != 0 ? data.amount : null, (2147426239 & 64) != 0 ? data.payeeDetails : mandatePayeeDetailsIvfTYNl, (2147426239 & 128) != 0 ? data.payerDetails : null, (2147426239 & 256) != 0 ? data.psp : null, (2147426239 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? data.powerByLogo : null, (2147426239 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? data.poweredByLogo : null, (2147426239 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? data.type : null, (2147426239 & 4096) != 0 ? data.mandateType : null, (2147426239 & 8192) != 0 ? data.mandateSubType : str, (2147426239 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? data.subTitle : str2, (2147426239 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? data.subHeader : str3, (2147426239 & 65536) != 0 ? data.header : null, (2147426239 & 131072) != 0 ? data.txnHeader : null, (2147426239 & 262144) != 0 ? data.headerLogo : null, (2147426239 & 524288) != 0 ? data.iconImageUrl : null, (2147426239 & 1048576) != 0 ? data.profileLogo : null, (2147426239 & 2097152) != 0 ? data.mandateInfo : null, (2147426239 & 4194304) != 0 ? data.messageList : null, (2147426239 & 8388608) != 0 ? data.ctaList : null, (2147426239 & 16777216) != 0 ? data.umn : null, (2147426239 & 33554432) != 0 ? data.rrn : null, (2147426239 & 67108864) != 0 ? data.refRrn : null, (2147426239 & 134217728) != 0 ? data.txnId : null, (2147426239 & 268435456) != 0 ? data.referralFlag : null, (2147426239 & 536870912) != 0 ? data.txnDate : null, (2147426239 & 1073741824) != 0 ? data.timestamp : null, (2147426239 & Integer.MIN_VALUE) != 0 ? data.profileBgColor : str4, (1048574 & 1) != 0 ? data.profileTextColor : str5, (1048574 & 2) != 0 ? data.fallbackData : null, (1048574 & 4) != 0 ? data.showTimerAfterSec : null, (1048574 & 8) != 0 ? data.totalTimerDurationSec : null, (1048574 & 16) != 0 ? data.timerPhases : null, (1048574 & 32) != 0 ? data.timeLineHeaders : null, (1048574 & 64) != 0 ? data.timeline : null, (1048574 & 128) != 0 ? data.displayNewScreen : null, (1048574 & 256) != 0 ? data.bottomSheet : null, (1048574 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? data.bottomSheetList : null, (1048574 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? data.txnMetaInfo : null, (1048574 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? data.blntIdentifier : null, (1048574 & 4096) != 0 ? data.shareReceipt : null, (1048574 & 8192) != 0 ? data.paymentSummaryCard : null, (1048574 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? data.paymentBreakupCard : null, (1048574 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? data.payerLogoUrl : null, (1048574 & 65536) != 0 ? data.requestId : null, (1048574 & 131072) != 0 ? data.seqNo : null, (1048574 & 262144) != 0 ? data.orderId : null, (1048574 & 524288) != 0 ? data.mid : null, (1048574 & 1048576) != 0 ? data.eventCategory : str6, (1048574 & 2097152) != 0 ? data.eventLabelPaymentType : eventLabelPaymentType), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 262139, null);
    }

    public final JSONObject rjljd6i(JSONObject jSONObject) throws JSONException {
        if (!jSONObject.has("redirectToPps")) {
            return jSONObject;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("redirectToPps");
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "getJSONObject(...)");
        return jSONObject2;
    }

    public final JSONObject zPJpxWz(JSONObject jSONObject) throws JSONException {
        if (jSONObject.has("data") || (!jSONObject.has("txnStatus") && !jSONObject.has("status"))) {
            return jSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = jSONObject.get(next);
            if (aXYSYCVY.contains(next)) {
                jSONObject2.put(next, obj);
            } else {
                jSONObject3.put(next, obj);
            }
        }
        jSONObject2.put("data", jSONObject3);
        return jSONObject2;
    }

    public final void aXYSYCVY(JsonObject jsonObject) {
        JsonObject asJsonObject = jsonObject.getAsJsonObject(unxpZGuGQEiNMG.eOA);
        if (asJsonObject == null) {
            return;
        }
        for (String str : SetsKt.plus(zDWsfFRp, (Iterable) ivfTYNl)) {
            JsonElement jsonElement = asJsonObject.get(str);
            if (jsonElement != null && jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().isString()) {
                String asString = jsonElement.getAsString();
                Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
                if (StringsKt.isBlank(asString)) {
                    asJsonObject.add(str, JsonNull.INSTANCE);
                }
            }
        }
    }
}
