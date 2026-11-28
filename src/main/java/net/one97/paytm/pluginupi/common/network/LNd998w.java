package net.one97.paytm.pluginupi.common.network;

import Mj.UpiBankPspDetail;
import Mj.UpiSinglePspBankAccount;
import android.content.Context;
import android.net.Uri;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.google.firebase.remoteconfig.ktx.rt.DxFIWmn;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.HashMap;
import java.util.Map;
import kotlin.concurrent.internal.IXFl.pdEt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.phoenix.viewmodel.pHS.gVZkz;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.ItX6BnZf;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.ZQB7k;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class LNd998w {
    public static final LNd998w eszJ2B0a = new LNd998w();
    public static final String aXYSYCVY = net.one97.paytm.pluginupi.common.utils.Gyx10a.yxejkub();
    public static final String eLbhX59K = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.mTWLV();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public static final AAnYcst eszJ2B0a = new AAnYcst();

        public static final String aXYSYCVY() {
            String strRJCQt16 = UpiGTMLoader.pv6OM().rJCQt16();
            Intrinsics.checkNotNullExpressionValue(strRJCQt16, "getAddBankAccountSuccessUrl(...)");
            return strRJCQt16;
        }

        public static final Map eszJ2B0a() {
            String client;
            HashMap map = new HashMap();
            net.one97.paytm.pluginupi.common.model.JmXmcSi jmXmcSiZDWsfFRp = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.zDWsfFRp();
            if (jmXmcSiZDWsfFRp == null || (client = jmXmcSiZDWsfFRp.getClient()) == null) {
                client = "";
            }
            map.put("client", client);
            return map;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AXWzg4r {
        public static final AXWzg4r eszJ2B0a = new AXWzg4r();

        public static final String aXYSYCVY(Context context) {
            return UpiGTMLoader.pv6OM().cSo0B() + "?requestId=" + net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.z3luKc() + "&requestTimestamp=" + System.currentTimeMillis();
        }

        public static final String dUI84(boolean z10, boolean z11, boolean z12, boolean z13) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(UpiGTMLoader.pv6OM().tsmgBj0M());
            sb2.append("?requestId=" + net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.z3luKc());
            sb2.append("&requestTimestamp=" + System.currentTimeMillis());
            sb2.append("&multiLanguage=" + z10);
            sb2.append("&modifyCtaPlacement=" + z11);
            if (z12) {
                sb2.append("&isShareReceipt=true");
            }
            if (z13) {
                sb2.append("&paymentSummaryCard=true");
            }
            return sb2.toString();
        }

        public static final String eLbhX59K(Context context) {
            return UpiGTMLoader.pv6OM().hFmLjv() + "?requestId=" + net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.z3luKc() + "&requestTimestamp=" + System.currentTimeMillis();
        }

        public static final Map eszJ2B0a(Context context, String str) {
            Intrinsics.checkNotNullParameter(context, "context");
            HashMap map = new HashMap();
            map.putAll(LNd998w.eLbhX59K(context));
            map.put("deviceId", net.one97.paytm.pluginupi.common.utils.Gyx10a.rtsRj(context));
            net.one97.paytm.pluginupi.common.utils.Gyx10a gyx10a = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a;
            map.put("mobile", gyx10a.eImdmIyv(context));
            map.put("requestId", gyx10a.z3luKc());
            map.put("channelCode", LNd998w.eszJ2B0a.zPJpxWz());
            map.put("txnId", str);
            map.put("requestTimestamp", String.valueOf(System.currentTimeMillis()));
            map.toString();
            return map;
        }

        public static final Map ivfTYNl(Context context, String str) {
            Intrinsics.checkNotNullParameter(context, "context");
            HashMap map = new HashMap();
            map.putAll(LNd998w.eLbhX59K(context));
            map.put("device-id", net.one97.paytm.pluginupi.common.utils.Gyx10a.rtsRj(context));
            net.one97.paytm.pluginupi.common.utils.Gyx10a gyx10a = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a;
            map.put("mobile", gyx10a.eImdmIyv(context));
            map.put("seq-no", gyx10a.z3luKc());
            map.put("channel-code", LNd998w.eszJ2B0a.zPJpxWz());
            map.put("txn-id", str);
            map.toString();
            return map;
        }

        public static /* synthetic */ String oZ7qYn(boolean z10, boolean z11, boolean z12, boolean z13, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                z12 = false;
            }
            if ((i10 & 8) != 0) {
                z13 = false;
            }
            return dUI84(z10, z11, z12, z13);
        }

        public static final String osx7Pl0E(boolean z10, boolean z11) {
            return oZ7qYn(z10, z11, false, false, 12, null);
        }

        public final String zDWsfFRp(Context context) {
            String strPjLCAo = UpiGTMLoader.pv6OM().pjLCAo();
            Intrinsics.checkNotNullExpressionValue(strPjLCAo, "getMandateTransactionStatus(...)");
            return strPjLCAo;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS {
        public static final Bv3FS eszJ2B0a = new Bv3FS();

        public static final String aXYSYCVY() {
            String strVvJ24K = UpiGTMLoader.pv6OM().vvJ24K();
            Intrinsics.checkNotNullExpressionValue(strVvJ24K, "getUpiPluginBlockUserUrl(...)");
            return strVvJ24K;
        }

        public static final Map eLbhX59K(Context context) {
            HashMap map = new HashMap();
            map.put("channel-token", p497q7.LNd998w.d3penA(context));
            String strZPJpxWz = LNd998w.eszJ2B0a.zPJpxWz();
            if (strZPJpxWz == null) {
                strZPJpxWz = "";
            }
            map.put("channel", strZPJpxWz);
            net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.ivfTYNl(map);
            map.toString();
            return map;
        }

        public static final String eszJ2B0a() {
            return UpiGTMLoader.pv6OM().bJqVw() + "?requestId=" + net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.z3luKc() + "&timestamp=" + System.currentTimeMillis();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg {
        public static final GU39Hcg eszJ2B0a = new GU39Hcg();

        public static final Map aXYSYCVY(Context context, boolean z10) {
            Intrinsics.checkNotNullParameter(context, "context");
            HashMap map = new HashMap();
            map.putAll(LNd998w.eLbhX59K(context));
            map.put("device-id", net.one97.paytm.pluginupi.common.utils.Gyx10a.rtsRj(context));
            net.one97.paytm.pluginupi.common.utils.Gyx10a gyx10a = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a;
            map.put("mobile", gyx10a.eImdmIyv(context));
            map.put("seq-no", gyx10a.z3luKc());
            map.put("channel-code", LNd998w.eszJ2B0a.zPJpxWz());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(z10);
            map.put("deleteBankAccount", sb2.toString());
            map.put("reason", "dummy reason");
            map.toString();
            return map;
        }

        public static final String eszJ2B0a() {
            String strSisiEl = UpiGTMLoader.pv6OM().sisiEl();
            Intrinsics.checkNotNullExpressionValue(strSisiEl, "getUpiPluginDeregisterProfile(...)");
            return strSisiEl;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Gyx10a {
        public static final Gyx10a eszJ2B0a = new Gyx10a();

        public static final String aXYSYCVY() {
            String strRoOlr = UpiGTMLoader.pv6OM().roOlr();
            Intrinsics.checkNotNullExpressionValue(strRoOlr, "getUpiGetTokenUrl(...)");
            return strRoOlr;
        }

        public static final String eLbhX59K(Context context, String str, String str2, String str3, String str4) {
            JSONObject jSONObject = new JSONObject();
            if (context != null) {
                try {
                    jSONObject.put("deviceId", net.one97.paytm.pluginupi.common.utils.Gyx10a.rtsRj(context));
                } catch (JSONException e10) {
                    ZKBAd.zDWsfFRp(e10);
                }
            }
            if (context != null) {
                jSONObject.put("mobile", net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.eImdmIyv(context));
            }
            jSONObject.put(SDKConstants.SEQUENCE_NUMBER, str4);
            jSONObject.put("channel-code", LNd998w.eszJ2B0a.zPJpxWz());
            jSONObject.put("subType", str);
            jSONObject.put("challenge", str2);
            if (context != null) {
                jSONObject.put("appId", net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.q1ORKN(context));
            }
            if (context != null) {
                jSONObject.put("mobile", net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.eImdmIyv(context));
            }
            jSONObject.put(p524r4.HicDZW.KEY_ACC_REF_ID, str3);
            jSONObject.put("requestId", str4);
            jSONObject.toString();
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        public static final String eszJ2B0a() {
            String strYFlnvGrD = UpiGTMLoader.pv6OM().yFlnvGrD();
            Intrinsics.checkNotNullExpressionValue(strYFlnvGrD, "getUpiGetTokenStatusUrl(...)");
            return strYFlnvGrD;
        }

        public static final String zDWsfFRp(Context context, String str, String str2, String str3) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("deviceId", net.one97.paytm.pluginupi.common.utils.Gyx10a.rtsRj(context));
                jSONObject.put("mobile", context != null ? net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.eImdmIyv(context) : null);
                jSONObject.put(SDKConstants.SEQUENCE_NUMBER, str3);
                jSONObject.put("channelCode", LNd998w.eszJ2B0a.zPJpxWz());
                jSONObject.put("subType", str);
                jSONObject.put("challenge", str2);
                jSONObject.put("appId", net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.q1ORKN(context));
                jSONObject.put("requestId", str3);
            } catch (JSONException e10) {
                ZKBAd.zDWsfFRp(e10);
            }
            jSONObject.toString();
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW {
        public static final HicDZW eszJ2B0a = new HicDZW();

        public static final String aXYSYCVY() {
            String strMK94T = UpiGTMLoader.pv6OM().mK94T();
            Intrinsics.checkNotNullExpressionValue(strMK94T, "getBankIfscDetailsCompleteUrl(...)");
            return strMK94T;
        }

        public static final Map eszJ2B0a(Context context) {
            HashMap map = new HashMap();
            map.put("sso-token", p497q7.LNd998w.d3penA(context));
            map.put(SDKConstants.content_type, "application/json");
            map.toString();
            return map;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH {
        public static final JQAVH eszJ2B0a = new JQAVH();

        public static final String aXYSYCVY() {
            String strETQUrp = UpiGTMLoader.pv6OM().eTQUrp();
            Intrinsics.checkNotNullExpressionValue(strETQUrp, "getBankIfscDetailsCompleteUrlV2(...)");
            return strETQUrp;
        }

        public static final Map eszJ2B0a(Context context) {
            HashMap map = new HashMap();
            map.put(AddMoneyConstants.USER_TOKEN, p497q7.LNd998w.d3penA(context));
            map.put("requestId", ZTkvew3.fIz14cTt());
            map.put("userId", p497q7.LNd998w.gOqrBax(context));
            map.put(SDKConstants.content_type, "application/json");
            map.toString();
            return map;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Jg4Z0Io9 {
        public static final Jg4Z0Io9 eszJ2B0a = new Jg4Z0Io9();

        public static final String aXYSYCVY(Context context) {
            String strVZVj6pRS = UpiGTMLoader.pv6OM().vZVj6pRS();
            Intrinsics.checkNotNullExpressionValue(strVZVj6pRS, "getUpiValidateAddressV2(...)");
            return strVZVj6pRS;
        }

        public static final Map eszJ2B0a(Context context, String str, String str2) {
            Intrinsics.checkNotNullParameter(context, "context");
            HashMap map = new HashMap();
            map.putAll(LNd998w.eLbhX59K(context));
            map.put("device-id", net.one97.paytm.pluginupi.common.utils.Gyx10a.rtsRj(context));
            net.one97.paytm.pluginupi.common.utils.Gyx10a gyx10a = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a;
            map.put("mobile", gyx10a.eImdmIyv(context));
            map.put("seq-no", gyx10a.z3luKc());
            map.put("model", "SYNC");
            if (str2 != null) {
                try {
                    if (!TextUtils.isEmpty(Uri.parse(str2).getQueryParameter("tr"))) {
                        map.put("tr", Uri.parse(str2).getQueryParameter("tr"));
                    }
                } catch (Exception e10) {
                    ZKBAd.zDWsfFRp(e10);
                }
            }
            map.put("channelCode", LNd998w.eszJ2B0a.zPJpxWz());
            map.put("virtualAddress", str);
            if (!TextUtils.isEmpty(str2)) {
                map.put("data", str2);
            }
            map.toString();
            return map;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JmXmcSi {
        public static final JmXmcSi eszJ2B0a = new JmXmcSi();

        public static final String aXYSYCVY(Context context) {
            return UpiGTMLoader.pv6OM().nyeBEo() + UpiGTMLoader.pv6OM().yTRok27e();
        }

        public static final Map eszJ2B0a(Context context, String str, String str2) {
            Intrinsics.checkNotNullParameter(context, "context");
            HashMap map = new HashMap();
            map.putAll(LNd998w.eLbhX59K(context));
            map.put("device-id", net.one97.paytm.pluginupi.common.utils.Gyx10a.rtsRj(context));
            net.one97.paytm.pluginupi.common.utils.Gyx10a gyx10a = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a;
            map.put("mobile", gyx10a.eImdmIyv(context));
            map.put("seq-no", gyx10a.z3luKc());
            map.put("channel-code", LNd998w.eszJ2B0a.zPJpxWz());
            map.put("virtual-address", str);
            if (!TextUtils.isEmpty(str2)) {
                map.put("payee-name", str2);
            }
            map.toString();
            return map;
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.pluginupi.common.network.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1871LNd998w {
        public static final C1871LNd998w eszJ2B0a = new C1871LNd998w();

        public final Map aXYSYCVY(Context context, String str, String payeeVa, String payerVa, String requestedAmount, String str2, String approvedAmount, String upiTranLogId, String action, String preApproved, String str3) {
            Intrinsics.checkNotNullParameter(payeeVa, "payeeVa");
            Intrinsics.checkNotNullParameter(payerVa, "payerVa");
            Intrinsics.checkNotNullParameter(requestedAmount, "requestedAmount");
            Intrinsics.checkNotNullParameter(approvedAmount, "approvedAmount");
            Intrinsics.checkNotNullParameter(upiTranLogId, "upiTranLogId");
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(preApproved, "preApproved");
            HashMap map = new HashMap();
            Map mapAXYSYCVY = net.one97.paytm.pluginupi.common.network.VVpVRy.aXYSYCVY(context);
            Intrinsics.checkNotNullExpressionValue(mapAXYSYCVY, "getCommonDeviceParams(...)");
            map.putAll(mapAXYSYCVY);
            map.put("device-id", ZTkvew3.c1pvtY(context));
            map.put("mobile", ZTkvew3.fk0tr(context, Boolean.FALSE));
            map.put("seq-no", ZTkvew3.fIz14cTt());
            String strZPJpxWz = LNd998w.eszJ2B0a.zPJpxWz();
            Intrinsics.checkNotNull(strZPJpxWz);
            map.put("channel-code", strZPJpxWz);
            if (StringsKt.equals("M", preApproved, true) && str != null && str.length() != 0) {
                map.put("mpin", str);
            }
            map.put("payee-va", payeeVa);
            map.put("payer-va", payerVa);
            map.put("requested-amount", requestedAmount);
            if (str2 != null && str2.length() != 0) {
                map.put("note", str2);
            }
            map.put("approved-amount", approvedAmount);
            map.put("upi-tranlog-id", upiTranLogId);
            map.put("action", action);
            net.one97.paytm.pluginupi.MY3jR mY3jR = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
            if (mY3jR.osx7Pl0E() != null) {
                Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = mY3jR.osx7Pl0E();
                Intrinsics.checkNotNull(rfq3aa8Osx7Pl0E);
                map.put(rfq3aa8Osx7Pl0E.egsKh(), preApproved);
            }
            if (str3 != null) {
                map.put("payerAccRefId", str3);
            }
            map.toString();
            return map;
        }

        public final String eszJ2B0a(Context context) {
            String strXtQACAHT = UpiGTMLoader.pv6OM().xtQACAHT();
            Intrinsics.checkNotNullExpressionValue(strXtQACAHT, "getUpiCollectAuth(...)");
            return strXtQACAHT;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI {
        public static final Lx1jI eszJ2B0a = new Lx1jI();

        public static final String aXYSYCVY() {
            String strDSqtT = UpiGTMLoader.pv6OM().dSqtT();
            Intrinsics.checkNotNullExpressionValue(strDSqtT, "getOtpUrlV3(...)");
            return strDSqtT;
        }

        public static final String eszJ2B0a() {
            String strOwktvLvb = UpiGTMLoader.pv6OM().owktvLvb();
            Intrinsics.checkNotNullExpressionValue(strOwktvLvb, "getOtpV3Status(...)");
            return strOwktvLvb;
        }

        public final JSONObject eLbhX59K(ItX6BnZf userUpiDetails, Context context) {
            Intrinsics.checkNotNullParameter(userUpiDetails, "userUpiDetails");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("deviceId", net.one97.paytm.pluginupi.common.utils.Gyx10a.rtsRj(context));
                if (context != null) {
                    jSONObject.put("mobile", net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.eImdmIyv(context));
                    return jSONObject;
                }
            } catch (Exception e10) {
                ZKBAd.zDWsfFRp(e10);
            }
            return jSONObject;
        }

        public final Map zDWsfFRp(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            HashMap map = new HashMap();
            try {
                map.put("mobileNo", net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.eImdmIyv(context));
                map.putAll(LNd998w.eLbhX59K(context));
                return map;
            } catch (Exception e10) {
                ZKBAd.zDWsfFRp(e10);
                return map;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final MY3jR eszJ2B0a = new MY3jR();

        public static final String eszJ2B0a(Context context) {
            String strAVvcBYIN = UpiGTMLoader.pv6OM().aVvcBYIN();
            Intrinsics.checkNotNullExpressionValue(strAVvcBYIN, "getUpiPluginListAccountProviderUrl(...)");
            return strAVvcBYIN;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd {
        public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();

        public static final Map aXYSYCVY(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            HashMap map = new HashMap();
            map.putAll(LNd998w.eLbhX59K(context));
            map.put("requestId", net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.z3luKc());
            map.toString();
            return map;
        }

        public static final String eszJ2B0a(Context context) {
            return UpiGTMLoader.pv6OM().nyeBEo() + UpiGTMLoader.pv6OM().j7Fl83();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class NUIvmoc {
        public static final NUIvmoc eszJ2B0a = new NUIvmoc();

        public static final Map aXYSYCVY(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            HashMap map = new HashMap();
            map.putAll(LNd998w.eLbhX59K(context));
            net.one97.paytm.pluginupi.common.utils.Gyx10a gyx10a = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a;
            map.put("mobile", gyx10a.eImdmIyv(context));
            map.put("requestId", gyx10a.z3luKc());
            map.toString();
            return map;
        }

        public static final String eszJ2B0a() {
            String strWbdsoq = UpiGTMLoader.pv6OM().wbdsoq();
            Intrinsics.checkNotNullExpressionValue(strWbdsoq, "getUpiListKeys(...)");
            return strWbdsoq;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class O5Z56VT6 {
        public static final O5Z56VT6 eszJ2B0a = new O5Z56VT6();

        public static final HashMap aXYSYCVY(Context context, String str, String str2, String str3, String str4, String str5, boolean z10) {
            Intrinsics.checkNotNullParameter(context, "context");
            HashMap map = new HashMap();
            map.putAll(LNd998w.eLbhX59K(context));
            map.put("device-id", net.one97.paytm.pluginupi.common.utils.Gyx10a.rtsRj(context));
            net.one97.paytm.pluginupi.common.utils.Gyx10a gyx10a = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a;
            map.put("mobile", gyx10a.eImdmIyv(context));
            map.put("seq-no", (!z10 || str5 == null || str5.length() == 0) ? gyx10a.z3luKc() : str5);
            map.put("channel-code", LNd998w.eszJ2B0a.zPJpxWz());
            map.put("payee-va", str2);
            map.put("payer-va", str3);
            map.put("payee-name", str4);
            map.put("operation", str);
            if (z10 && str5 != null && str5.length() != 0) {
                map.put("txnId", str5);
            }
            map.put("requestId", gyx10a.z3luKc());
            map.put("requestType", "TRANSACTION");
            map.put("reason", "mark as spam");
            map.toString();
            return map;
        }

        public static final String eszJ2B0a(Context context) {
            String strMVdmkF = UpiGTMLoader.pv6OM().mVdmkF();
            Intrinsics.checkNotNullExpressionValue(strMVdmkF, "getUpiMarkSpamUrl(...)");
            return strMVdmkF;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

        public static final Map aXYSYCVY(String txnId) {
            Intrinsics.checkNotNullParameter(txnId, "txnId");
            HashMap map = new HashMap();
            map.put(SDKConstants.SEQUENCE_NUMBER, txnId);
            map.put("requestId", txnId);
            map.put("timestamp", String.valueOf(System.currentTimeMillis()));
            return map;
        }

        public static final String eLbhX59K() {
            String strYgu2r = UpiGTMLoader.pv6OM().ygu2r();
            Intrinsics.checkNotNullExpressionValue(strYgu2r, "getUpiChangeMpin(...)");
            return strYgu2r;
        }

        public static final String eszJ2B0a(Context context, ItX6BnZf itX6BnZf, Ej.N1vNRFSd userMpinDetails) {
            String ifsc;
            String vpa;
            String derivedAccRefId;
            UpiBankPspDetail pspLinkedAccount;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(userMpinDetails, "userMpinDetails");
            HashMap map = new HashMap();
            map.putAll(LNd998w.eLbhX59K(context));
            map.put("deviceId", net.one97.paytm.pluginupi.common.utils.Gyx10a.rtsRj(context));
            map.put("mobile", net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.eImdmIyv(context));
            String strZPJpxWz = LNd998w.eszJ2B0a.zPJpxWz();
            if (strZPJpxWz == null) {
                strZPJpxWz = "";
            }
            map.put("channel-code", strZPJpxWz);
            UpiSinglePspBankAccount selectedBankAccount = itX6BnZf != null ? itX6BnZf.getSelectedBankAccount() : null;
            if (selectedBankAccount == null || (ifsc = selectedBankAccount.getIfsc()) == null) {
                ifsc = "";
            }
            map.put("ifsc", ifsc);
            if (selectedBankAccount == null || (pspLinkedAccount = selectedBankAccount.getPspLinkedAccount()) == null || (vpa = pspLinkedAccount.getVpa()) == null) {
                vpa = "";
            }
            map.put("vpa", vpa);
            if (selectedBankAccount == null || (derivedAccRefId = selectedBankAccount.getDerivedAccRefId()) == null) {
                derivedAccRefId = "";
            }
            map.put(p524r4.HicDZW.KEY_ACC_REF_ID, derivedAccRefId);
            String oldMpin = userMpinDetails.getOldMpin();
            if (oldMpin == null) {
                oldMpin = "";
            }
            map.put("oldMpin", oldMpin);
            String newMpin = userMpinDetails.getNewMpin();
            map.put("newMpin", newMpin != null ? newMpin : "");
            JSONObject jSONObject = new JSONObject(map);
            map.toString();
            return String.valueOf(jSONObject);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa {
        public static final SFMiYa eszJ2B0a = new SFMiYa();

        public static final Map aXYSYCVY(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            HashMap map = new HashMap();
            try {
                net.one97.paytm.pluginupi.common.utils.Gyx10a gyx10a = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a;
                map.put("mobileNo", gyx10a.eImdmIyv(context));
                map.put("requestId", gyx10a.z3luKc());
                map.put("flowName", "quick_mapper_interstitial");
                map.putAll(LNd998w.eLbhX59K(context));
                return map;
            } catch (Exception e10) {
                ZKBAd.zDWsfFRp(e10);
                return map;
            }
        }

        public static final String eLbhX59K() {
            String strHOK23P5 = UpiGTMLoader.pv6OM().hOK23P5();
            Intrinsics.checkNotNullExpressionValue(strHOK23P5, "getCreateMapperStatusUrl(...)");
            return strHOK23P5;
        }

        public static final String eszJ2B0a(String str, String str2, String str3, String str4) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("cmId", str);
                jSONObject.put("cmIdType", str2);
                jSONObject.put("operationType", str3);
                jSONObject.put("vpa", str4);
            } catch (Exception e10) {
                ZKBAd.zDWsfFRp(e10);
            }
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        public static final String zDWsfFRp() {
            String strYiLiUsMh = UpiGTMLoader.pv6OM().yiLiUsMh();
            Intrinsics.checkNotNullExpressionValue(strYiLiUsMh, "getCreateMapperUrl(...)");
            return strYiLiUsMh;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F {
        public static final U080F eszJ2B0a = new U080F();

        public static final String aXYSYCVY(String str) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(PayUtility.LRN, str);
            } catch (JSONException e10) {
                ZKBAd.zDWsfFRp(e10);
            }
            jSONObject.toString();
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        public static final Map eszJ2B0a(Context context) {
            String client;
            HashMap map = new HashMap();
            map.put("requestId", net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.z3luKc());
            map.put("timestamp", String.valueOf(System.currentTimeMillis()));
            net.one97.paytm.pluginupi.common.model.JmXmcSi jmXmcSiZDWsfFRp = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.zDWsfFRp();
            if (jmXmcSiZDWsfFRp == null || (client = jmXmcSiZDWsfFRp.getClient()) == null) {
                client = "";
            }
            map.put("client", client);
            map.put(SDKConstants.LATITUDE, p497q7.LNd998w.mK94T(context));
            map.put("long", p497q7.LNd998w.gA0EO(context));
            map.toString();
            return map;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VI3TfJlk {
        public static final VI3TfJlk eszJ2B0a = new VI3TfJlk();

        public static final Map aXYSYCVY(Context context, String str) {
            Intrinsics.checkNotNullParameter(context, "context");
            HashMap map = new HashMap();
            map.putAll(LNd998w.eLbhX59K(context));
            map.put("device-id", net.one97.paytm.pluginupi.common.utils.Gyx10a.rtsRj(context));
            net.one97.paytm.pluginupi.common.utils.Gyx10a gyx10a = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a;
            map.put("mobile", gyx10a.eImdmIyv(context));
            map.put("seq-no", gyx10a.z3luKc());
            map.put("channel-code", LNd998w.eszJ2B0a.zPJpxWz());
            map.put("rrn", str);
            map.toString();
            return map;
        }

        public static final String eLbhX59K(Context context) {
            return UpiGTMLoader.pv6OM().dPwO8aR() + UpiGTMLoader.pv6OM().xh7Miikf();
        }

        public static final Map eszJ2B0a(Context context, int i10) {
            Intrinsics.checkNotNullParameter(context, "context");
            HashMap map = new HashMap();
            map.putAll(LNd998w.eLbhX59K(context));
            map.put("device-id", net.one97.paytm.pluginupi.common.utils.Gyx10a.rtsRj(context));
            net.one97.paytm.pluginupi.common.utils.Gyx10a gyx10a = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a;
            map.put(DxFIWmn.fQjgPl, gyx10a.eImdmIyv(context));
            map.put("seq-no", gyx10a.z3luKc());
            map.put("channel-code", LNd998w.eszJ2B0a.zPJpxWz());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i10);
            map.put("page-no", sb2.toString());
            map.toString();
            return map;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy {
        public static final VVpVRy eszJ2B0a = new VVpVRy();

        public static final String aXYSYCVY() {
            String strIxFdeR = UpiGTMLoader.pv6OM().ixFdeR();
            Intrinsics.checkNotNullExpressionValue(strIxFdeR, "getMapperSeedingUrl(...)");
            return strIxFdeR;
        }

        public static final String eLbhX59K() {
            String strYeAakhkZ = UpiGTMLoader.pv6OM().yeAakhkZ();
            Intrinsics.checkNotNullExpressionValue(strYeAakhkZ, "getMapperSeedingUrlStatus(...)");
            return strYeAakhkZ;
        }

        public static final Map eszJ2B0a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            HashMap map = new HashMap();
            try {
                net.one97.paytm.pluginupi.common.utils.Gyx10a gyx10a = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a;
                map.put("mobileNo", gyx10a.eImdmIyv(context));
                map.put("requestId", gyx10a.z3luKc());
                map.putAll(LNd998w.eLbhX59K(context));
                return map;
            } catch (Exception e10) {
                ZKBAd.zDWsfFRp(e10);
                return map;
            }
        }

        public static final String zDWsfFRp(String str, String str2, String str3) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("cmId", str);
                jSONObject.put("cmIdType", str2);
                jSONObject.put("operationType", str3);
            } catch (Exception e10) {
                ZKBAd.zDWsfFRp(e10);
            }
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 {
        public static final W7Cnq5 eszJ2B0a = new W7Cnq5();

        public static final Map aXYSYCVY(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            HashMap map = new HashMap();
            map.putAll(LNd998w.eLbhX59K(context));
            map.put("requestId", ZTkvew3.fIz14cTt());
            map.put("timestamp", String.valueOf(System.currentTimeMillis()));
            map.toString();
            return map;
        }

        public static final String eszJ2B0a(Context context) {
            String strAhGz5t = UpiGTMLoader.pv6OM().ahGz5t();
            Intrinsics.checkNotNullExpressionValue(strAhGz5t, "getUpiPluginDeleteBankAccount(...)");
            return strAhGz5t;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b {
        public static final XbU7b eszJ2B0a = new XbU7b();

        public static final Map aXYSYCVY(Context context, String str) {
            Intrinsics.checkNotNullParameter(context, "context");
            HashMap map = new HashMap();
            map.putAll(LNd998w.eLbhX59K(context));
            net.one97.paytm.pluginupi.common.utils.Gyx10a gyx10a = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a;
            map.put("mobile", gyx10a.eImdmIyv(context));
            map.put(SDKConstants.SEQUENCE_NUMBER, gyx10a.z3luKc());
            map.put("data", str);
            map.toString();
            return map;
        }

        public static final String eszJ2B0a(Context context) {
            return UpiGTMLoader.pv6OM().nyeBEo() + UpiGTMLoader.pv6OM().kOOHmYh();
        }
    }

    public static final Map aXYSYCVY(Context context) {
        HashMap map = new HashMap();
        if (context != null) {
            map.put("device-id", net.one97.paytm.pluginupi.common.utils.Gyx10a.rtsRj(context));
        }
        map.put("seq-no", net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.z3luKc());
        return map;
    }

    public static final Map dUI84(Context context) {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        String strD3penA = p497q7.LNd998w.d3penA(context);
        if (strD3penA == null) {
            strD3penA = "";
        }
        map.put("channel-token", strD3penA);
        String str = aXYSYCVY;
        Intrinsics.checkNotNull(str, "null cannot be cast to non-null type kotlin.String");
        map.put("channel", str);
        net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.ivfTYNl(map);
        map.toString();
        return map;
    }

    public static final HashMap eszJ2B0a(HashMap params, String str) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (str == null) {
            str = "NA";
        }
        params.put("x-psp-name", str);
        return params;
    }

    public static final Map ivfTYNl(Context context) {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/x-www-form-urlencoded");
        String strD3penA = p497q7.LNd998w.d3penA(context);
        if (strD3penA == null) {
            strD3penA = "";
        }
        map.put(p497q7.SFMiYa.SESSION_UN_TOKEN, strD3penA);
        String str = aXYSYCVY;
        Intrinsics.checkNotNull(str, "null cannot be cast to non-null type kotlin.String");
        map.put("channel", str);
        net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.ivfTYNl(map);
        map.toString();
        return map;
    }

    public static final Map osx7Pl0E(Context context, String str) {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        String strD3penA = p497q7.LNd998w.d3penA(context);
        if (strD3penA == null) {
            strD3penA = "";
        }
        map.put(p497q7.SFMiYa.SESSION_UN_TOKEN, strD3penA);
        String str2 = aXYSYCVY;
        Intrinsics.checkNotNull(str2, "null cannot be cast to non-null type kotlin.String");
        map.put("channel", str2);
        if (str == null) {
            str = "";
        }
        map.put("x-psp-name", str);
        net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.ivfTYNl(map);
        map.toString();
        return map;
    }

    public static final String q1ORKN(String url, Context context) {
        Intrinsics.checkNotNullParameter(url, "url");
        return p497q7.Lx1jI.oZ7qYn(context, url + net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.uTIfLNK0(context)) + "&child_site_id=" + p497q7.LNd998w.uYRSwDm() + "&site_id=" + p497q7.LNd998w.fIz14cTt();
    }

    public static final Map qLLw0g(Context context) {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        String strD3penA = p497q7.LNd998w.d3penA(context);
        if (strD3penA == null) {
            strD3penA = "";
        }
        map.put("channel-token", strD3penA);
        String str = aXYSYCVY;
        Intrinsics.checkNotNull(str, "null cannot be cast to non-null type kotlin.String");
        map.put("channel", str);
        net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.ivfTYNl(map);
        map.toString();
        return map;
    }

    public static final Map rjljd6i(Context context, String str) {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        String strD3penA = p497q7.LNd998w.d3penA(context);
        if (strD3penA == null) {
            strD3penA = "";
        }
        map.put(p497q7.SFMiYa.SESSION_UN_TOKEN, strD3penA);
        String str2 = aXYSYCVY;
        Intrinsics.checkNotNull(str2, "null cannot be cast to non-null type kotlin.String");
        map.put("channel", str2);
        if (str == null) {
            str = "NA";
        }
        map.put("x-psp-name", str);
        net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.ivfTYNl(map);
        map.toString();
        return map;
    }

    public static final HashMap uTIfLNK0(HashMap params, String channelCode) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(channelCode, "channelCode");
        params.put("channel", channelCode);
        return params;
    }

    public static final Map zDWsfFRp(Context context) {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        String strD3penA = p497q7.LNd998w.d3penA(context);
        if (strD3penA == null) {
            strD3penA = "";
        }
        map.put("channel-token", strD3penA);
        String strD3penA2 = p497q7.LNd998w.d3penA(context);
        map.put("Authorization", strD3penA2 != null ? strD3penA2 : "");
        String str = aXYSYCVY;
        Intrinsics.checkNotNull(str, "null cannot be cast to non-null type kotlin.String");
        map.put("channel", str);
        net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.ivfTYNl(map);
        map.toString();
        return map;
    }

    public final String zPJpxWz() {
        return aXYSYCVY;
    }

    public static final Map eLbhX59K(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        HashMap map = new HashMap();
        String strJAM6dcNA = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.jAM6dcNA(context);
        if (!TextUtils.isEmpty(strJAM6dcNA)) {
            Intrinsics.checkNotNull(strJAM6dcNA, "null cannot be cast to non-null type kotlin.String");
            map.put("deviceId", strJAM6dcNA);
        }
        Object systemService = context.getSystemService(p524r4.HicDZW.KEY_PHONE);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        map.put("risk-device-id", p497q7.LNd998w.mTWLV(context, (TelephonyManager) systemService));
        String strMK94T = p497q7.LNd998w.mK94T(context);
        if (!TextUtils.isEmpty(strMK94T)) {
            map.put(gVZkz.LljzyFljZF, strMK94T);
        }
        String strGA0EO = p497q7.LNd998w.gA0EO(context);
        if (!TextUtils.isEmpty(strGA0EO)) {
            map.put("longitude", strGA0EO);
        }
        String strValueOf = String.valueOf(ZQB7k.eszJ2B0a.ivfTYNl());
        if (!TextUtils.isEmpty(strValueOf)) {
            map.put("timestamp", strValueOf);
        }
        return map;
    }

    public static final Map oZ7qYn(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        HashMap map = new HashMap();
        map.put("Content-Type", pdEt.kZlOXbDWuQPYbNq);
        String strD3penA = p497q7.LNd998w.d3penA(context);
        if (strD3penA == null) {
            strD3penA = "";
        }
        map.put("channel-token", strD3penA);
        String strD3penA2 = p497q7.LNd998w.d3penA(context);
        map.put(p497q7.SFMiYa.SESSION_UN_TOKEN, strD3penA2 != null ? strD3penA2 : "");
        String str = aXYSYCVY;
        if (str == null) {
            str = "paytm";
        }
        map.put("channel", str);
        net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.ivfTYNl(map);
        map.toString();
        return map;
    }
}
