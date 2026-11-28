package net.one97.paytm.pluginupi.common.network;

import Mj.UpiCredsAllowed;
import Mj.UpiSinglePspBankAccount;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import com.google.android.gms.common.data.kSd.tqdchUKWAvwgVj;
import com.google.gson.JsonObject;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.utils.FsJiNjAN;
import net.one97.paytm.pluginupi.common.utils.NUIvmoc;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.QLaNltKD;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.pluginupi.lite.UpiPluginUPILiteInteractor;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.npci.upi.security.services.CLRemoteResultReceiver;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class W7Cnq5 {
    public static String bzHsCEa;
    public static byte[] gOqrBax;
    public static final W7Cnq5 eszJ2B0a = new W7Cnq5();
    public static final String aXYSYCVY = "payerBankName";
    public static final String eLbhX59K = "backgroundColor";
    public static final String zDWsfFRp = "resendOTPFeature";
    public static final String ivfTYNl = "internationalFlow";
    public static final String osx7Pl0E = "forgotUpiPINEnabled";
    public static final String dUI84 = "verifiedMerchant";
    public static final String oZ7qYn = "isAuthRequired";
    public static final String rjljd6i = "enableUserAuth";
    public static final String zPJpxWz = PostPaymentConstants.SF_CACHE_KEY_IS_P2P;
    public static final String qLLw0g = PostPaymentConstants.SF_CACHE_KEY_IS_P2M;
    public static final String q1ORKN = "encryptedBase64String";
    public static final String uTIfLNK0 = "CredAllowed";
    public static final String uYRSwDm = "txnId";
    public static final String yxejkub = "txnAmount";
    public static final String mTWLV = "appId";
    public static final String rJCQt16 = tqdchUKWAvwgVj.TXG;
    public static final String jAM6dcNA = "payerLiteAccNumber";
    public static final String rtsRj = "txnTimestamp";
    public static final String oyaOvpOs = "accountRef";
    public static final String n84TFkA9 = "PIN";
    public static final String bsO5Vo = "BIOAUTH";
    public static final String sMxPLer = "ARQC";
    public static final String c1pvtY = "NUM";
    public static final String eImdmIyv = CJRPGTransactionRequestUtils.PAYER_UPI_MPIN;
    public static final String mK94T = "INITIAL";
    public static final String eTQUrp = "ROTATE";
    public static final String nyeBEo = "DS";
    public static final String wtGiK9b = "mobileNumber";
    public static final String jdF33N = "payeeAddr";
    public static final String gA0EO = "payerAddr";
    public static final String fk0tr = "random";
    public static final String z3luKc = "type";
    public static final String egsKh = "subtype";
    public static final String ceTXybVl = "dType";
    public static final String d3penA = "dLength";
    public static final String f4bPf = "credBlocks";
    public static final String myMyVU = "credType";
    public static final String sgXstV = "name";
    public static final String ydGaB1bU = "value";
    public static final String aNB31q = "payeeName";
    public static final String fIz14cTt = "mandateSubType";
    public static final String sVizei = "account";
    public static final String m7KrVcu = "note";
    public static final String rrOpSI = "refId";
    public static final String hOK23P5 = "refUrl";
    public static final String yiLiUsMh = "createMandatePayAmount";
    public static final int jNLC3lHE = 8;

    public static /* synthetic */ JSONObject ivfTYNl(W7Cnq5 w7Cnq5, net.one97.paytm.pluginupi.common.model.LNd998w lNd998w, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            lNd998w = null;
        }
        return w7Cnq5.zDWsfFRp(lNd998w);
    }

    public static /* synthetic */ JSONObject oZ7qYn(W7Cnq5 w7Cnq5, boolean z10, boolean z11, ArrayList arrayList, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        return w7Cnq5.dUI84(z10, z11, arrayList);
    }

    public final Intent aXYSYCVY(Context context, String token, String amount, String payeeVPA, String payerVPA, String payeeName, String accRefNo, String lrnNo, CLRemoteResultReceiver cLRemoteResultReceiver, ArrayList txnIds, ArrayList credTypes, ArrayList credBlock, String timestamp) {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(payeeVPA, "payeeVPA");
        Intrinsics.checkNotNullParameter(payerVPA, "payerVPA");
        Intrinsics.checkNotNullParameter(payeeName, "payeeName");
        Intrinsics.checkNotNullParameter(accRefNo, "accRefNo");
        Intrinsics.checkNotNullParameter(lrnNo, "lrnNo");
        Intrinsics.checkNotNullParameter(txnIds, "txnIds");
        Intrinsics.checkNotNullParameter(credTypes, "credTypes");
        Intrinsics.checkNotNullParameter(credBlock, "credBlock");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        bzHsCEa = jAM6dcNA();
        p539rk.W7Cnq5 w7Cnq5RJCQt16 = p539rk.W7Cnq5.rJCQt16(context, null);
        String strN84TFkA9 = n84TFkA9(context);
        String string2 = oZ7qYn(this, true, false, credBlock, 2, null).toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        JSONObject jSONObjectIvfTYNl = ivfTYNl(this, null, 1, null);
        Locale ENGLISH = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        String lowerCase = payerVPA.toLowerCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        String lowerCase2 = payeeVPA.toLowerCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        JSONObject jSONObjectRtsRj = rtsRj(context, txnIds, credTypes, lowerCase, lowerCase2, amount, timestamp, lrnNo, accRefNo);
        if (jSONObjectRtsRj == null || (string = jSONObjectRtsRj.toString()) == null) {
            string = "";
        }
        String str = string;
        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        String lowerCase3 = payerVPA.toLowerCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        String lowerCase4 = payeeVPA.toLowerCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
        String strOyaOvpOs = oyaOvpOs(context, txnIds, credTypes, lowerCase3, lowerCase4, amount, token, accRefNo, timestamp, lrnNo);
        JSONArray jSONArrayQ1ORKN = q1ORKN(amount, new net.one97.paytm.pluginupi.common.model.LNd998w(payeeName, null, null, null, null, null, false, false, null, null, null, false, false, null, 16382, null));
        Zj.N1vNRFSd.eszJ2B0a.eszJ2B0a("timestamp passed for salt -> " + timestamp);
        Intent intentMTWLV = w7Cnq5RJCQt16.mTWLV(zPJpxWz(), strN84TFkA9, string2, String.valueOf(jSONObjectIvfTYNl), str, jSONArrayQ1ORKN.toString(), strOyaOvpOs, qLLw0g(), cLRemoteResultReceiver);
        Intrinsics.checkNotNullExpressionValue(intentMTWLV, "getCredentialIntent(...)");
        return intentMTWLV;
    }

    public final JSONObject dUI84(boolean z10, boolean z11, ArrayList credBlock) throws JSONException {
        boolean z12;
        boolean z13;
        Intrinsics.checkNotNullParameter(credBlock, "credBlock");
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        UpiCredsAllowed upiCredsAllowed = null;
        try {
            if (z11) {
                Iterator it2 = credBlock.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                UpiCredsAllowed upiCredsAllowed2 = null;
                boolean z14 = false;
                while (true) {
                    if (!it2.hasNext()) {
                        z12 = false;
                        z13 = false;
                        break;
                    }
                    Object next = it2.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    UpiCredsAllowed upiCredsAllowed3 = (UpiCredsAllowed) next;
                    String str = bsO5Vo;
                    if (!StringsKt.equals(str, upiCredsAllowed3.getCredsAllowedType(), true) || !StringsKt.equals(eTQUrp, upiCredsAllowed3.getCredsAllowedSubtype(), true)) {
                        if (!z14 && upiCredsAllowed == null && StringsKt.equals(str, upiCredsAllowed3.getCredsAllowedType(), true) && StringsKt.equals(mK94T, upiCredsAllowed3.getCredsAllowedSubtype(), true)) {
                            z14 = true;
                            upiCredsAllowed = upiCredsAllowed3;
                        }
                        if (upiCredsAllowed2 == null && StringsKt.equals(upiCredsAllowed3.getCredsAllowedType(), n84TFkA9, true) && StringsKt.equals(eImdmIyv, upiCredsAllowed3.getCredsAllowedSubtype(), true)) {
                            upiCredsAllowed2 = upiCredsAllowed3;
                        }
                        if (!z14 && StringsKt.equals(upiCredsAllowed3.getCredsAllowedType(), str, true) && StringsKt.equals(nyeBEo, upiCredsAllowed3.getCredsAllowedSubtype(), true)) {
                            jSONArray.put(eszJ2B0a.osx7Pl0E(upiCredsAllowed3, true));
                            z12 = false;
                            z13 = true;
                            break;
                        }
                    } else {
                        jSONArray.put(eszJ2B0a.osx7Pl0E(upiCredsAllowed3, true));
                        z13 = false;
                        z12 = true;
                        break;
                    }
                }
                if (!z12 && !z13 && z14 && upiCredsAllowed != null && upiCredsAllowed2 != null) {
                    W7Cnq5 w7Cnq5 = eszJ2B0a;
                    jSONArray.put(w7Cnq5.osx7Pl0E(upiCredsAllowed, true));
                    jSONArray.put(w7Cnq5.osx7Pl0E(upiCredsAllowed2, false));
                }
            } else {
                Iterator it3 = credBlock.iterator();
                Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                while (it3.hasNext()) {
                    Object next2 = it3.next();
                    Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                    UpiCredsAllowed upiCredsAllowed4 = (UpiCredsAllowed) next2;
                    String credsAllowedType = upiCredsAllowed4.getCredsAllowedType();
                    String str2 = n84TFkA9;
                    if ((StringsKt.equals(credsAllowedType, str2, true) && StringsKt.equals$default(upiCredsAllowed4.getCredsAllowedSubtype(), eImdmIyv, false, 2, null)) || StringsKt.equals(upiCredsAllowed4.getCredsAllowedType(), sMxPLer, true)) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put(z3luKc, upiCredsAllowed4.getCredsAllowedType());
                        jSONObject2.put(egsKh, upiCredsAllowed4.getCredsAllowedSubtype());
                        if (StringsKt.equals(upiCredsAllowed4.getCredsAllowedType(), str2, true)) {
                            jSONObject2.put(ceTXybVl, c1pvtY);
                        } else if (StringsKt.equals(upiCredsAllowed4.getCredsAllowedType(), sMxPLer, true)) {
                            jSONObject2.put(ceTXybVl, z10 ? upiCredsAllowed4.getCredsAllowedDTypeForAlpha() : eszJ2B0a.rjljd6i(upiCredsAllowed4.getCredsAllowedDType()));
                        }
                        jSONObject2.put(d3penA, upiCredsAllowed4.getCredsAllowedDLength());
                        jSONArray.put(jSONObject2);
                    }
                }
            }
        } catch (JSONException e10) {
            ZKBAd.zDWsfFRp(e10);
        }
        if (jSONArray.length() == 0) {
            O0DWnU.eszJ2B0a("UpiPluginGetMpin", "credAllowedArray is empty - no credentials were added. forLite: " + z10 + ", forBioAuth: " + z11 + "\n credBlock: " + credBlock);
        } else {
            O0DWnU.eszJ2B0a("UpiPluginGetMpin", "Cred block generated ->  forLite: " + z10 + ", forBioAuth: " + z11 + " \n, credBlock: " + credBlock);
        }
        jSONObject.put(uTIfLNK0, jSONArray);
        return jSONObject;
    }

    public final String eLbhX59K() {
        return bsO5Vo;
    }

    public final void eszJ2B0a(Context context, String token, String amount, String payeeVPA, String payerVPA, String payeeName, String accRefNo, String lrnNo, CLRemoteResultReceiver cLRemoteResultReceiver, ArrayList txnIds, ArrayList credTypes, String timestamp, ArrayList credBlock) {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(payeeVPA, "payeeVPA");
        Intrinsics.checkNotNullParameter(payerVPA, "payerVPA");
        Intrinsics.checkNotNullParameter(payeeName, "payeeName");
        Intrinsics.checkNotNullParameter(accRefNo, "accRefNo");
        Intrinsics.checkNotNullParameter(lrnNo, "lrnNo");
        Intrinsics.checkNotNullParameter(txnIds, "txnIds");
        Intrinsics.checkNotNullParameter(credTypes, "credTypes");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(credBlock, "credBlock");
        bzHsCEa = jAM6dcNA();
        p539rk.W7Cnq5 w7Cnq5RJCQt16 = p539rk.W7Cnq5.rJCQt16(context, null);
        String strN84TFkA9 = n84TFkA9(context);
        String string2 = oZ7qYn(this, true, false, credBlock, 2, null).toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        JSONObject jSONObjectZDWsfFRp = zDWsfFRp(null);
        JSONObject jSONObjectRtsRj = rtsRj(context, txnIds, credTypes, payerVPA, payeeVPA, amount, timestamp, lrnNo, accRefNo);
        if (jSONObjectRtsRj == null || (string = jSONObjectRtsRj.toString()) == null) {
            string = "";
        }
        w7Cnq5RJCQt16.yxejkub(zPJpxWz(), strN84TFkA9, string2, String.valueOf(jSONObjectZDWsfFRp), string, q1ORKN(amount, null).toString(), oyaOvpOs(context, txnIds, credTypes, payerVPA, payeeVPA, amount, token, accRefNo, timestamp, lrnNo), qLLw0g(), cLRemoteResultReceiver);
    }

    public final String jAM6dcNA() {
        byte[] bArr = new byte[16];
        new SecureRandom().nextBytes(bArr);
        gOqrBax = bArr;
        return Base64.encodeToString(bArr, 2);
    }

    public final String n84TFkA9(Context mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = mContext.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        String strBsO5Vo = mY3jR.aXYSYCVY(applicationContext).bsO5Vo("upi_plugin_list_keys_response", "", true);
        return (strBsO5Vo == null || strBsO5Vo.length() == 0) ? "" : strBsO5Vo;
    }

    public final JSONObject osx7Pl0E(UpiCredsAllowed upiCredsAllowed, boolean z10) {
        Intrinsics.checkNotNullParameter(upiCredsAllowed, "upiCredsAllowed");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(z3luKc, upiCredsAllowed.getCredsAllowedType());
            jSONObject.put(egsKh, upiCredsAllowed.getCredsAllowedSubtype());
            jSONObject.put(ceTXybVl, z10 ? upiCredsAllowed.getCredsAllowedDTypeForAlpha() : upiCredsAllowed.getCredsAllowedDType());
            jSONObject.put(d3penA, upiCredsAllowed.getCredsAllowedDLength());
            return jSONObject;
        } catch (JSONException e10) {
            ZKBAd.zDWsfFRp(e10);
            return jSONObject;
        }
    }

    public final String oyaOvpOs(Context context, ArrayList arrayList, ArrayList credType, String payerVPA, String payeeVPA, String amount, String token, String accref, String timestamp, String lrn) {
        ArrayList txnIds = arrayList;
        Intrinsics.checkNotNullParameter(txnIds, "txnIds");
        Intrinsics.checkNotNullParameter(credType, "credType");
        Intrinsics.checkNotNullParameter(payerVPA, "payerVPA");
        Intrinsics.checkNotNullParameter(payeeVPA, "payeeVPA");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(accref, "accref");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(lrn, "lrn");
        try {
            JsonObject jsonObject = new JsonObject();
            int i10 = 0;
            for (Object obj : credType) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String str = (String) obj;
                jsonObject.addProperty(str, FsJiNjAN.eszJ2B0a(str + "|" + ((String) txnIds.get(i10)) + "|" + ZTkvew3.yxejkub(context) + "|" + ZTkvew3.fk0tr(context, Boolean.TRUE) + "|" + ZTkvew3.c1pvtY(context) + "|" + payerVPA + "|" + payeeVPA + "|" + amount + "|" + accref + "|" + lrn + "|" + timestamp, token, bzHsCEa, str, gOqrBax));
                txnIds = arrayList;
                i10 = i11;
            }
            return jsonObject.toString();
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
            return null;
        }
    }

    public final JSONArray q1ORKN(String str, net.one97.paytm.pluginupi.common.model.LNd998w lNd998w) {
        JSONArray jSONArray = new JSONArray();
        try {
            JSONObject jSONObject = new JSONObject();
            String payeeName = lNd998w != null ? lNd998w.getPayeeName() : null;
            if (payeeName != null && !StringsKt.isBlank(payeeName)) {
                jSONObject.put(sgXstV, aNB31q);
                jSONObject.put(ydGaB1bU, lNd998w != null ? lNd998w.getPayeeName() : null);
                jSONArray.put(jSONObject);
            }
            JSONObject jSONObject2 = new JSONObject();
            String str2 = sgXstV;
            jSONObject2.put(str2, yxejkub);
            String str3 = ydGaB1bU;
            jSONObject2.put(str3, str);
            jSONArray.put(jSONObject2);
            String mandateSubType = lNd998w != null ? lNd998w.getMandateSubType() : null;
            if (mandateSubType != null && !StringsKt.isBlank(mandateSubType)) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(str2, fIz14cTt);
                jSONObject3.put(str3, lNd998w != null ? lNd998w.getMandateSubType() : null);
                jSONArray.put(jSONObject3);
            }
            String payerAccount = lNd998w != null ? lNd998w.getPayerAccount() : null;
            if (payerAccount != null && !StringsKt.isBlank(payerAccount)) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put(str2, sVizei);
                jSONObject4.put(str3, lNd998w != null ? lNd998w.getPayerAccount() : null);
                jSONArray.put(jSONObject4);
            }
            String note = lNd998w != null ? lNd998w.getNote() : null;
            if (note != null && !StringsKt.isBlank(note)) {
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put(str2, m7KrVcu);
                jSONObject5.put(str3, lNd998w != null ? lNd998w.getNote() : null);
                jSONArray.put(jSONObject5);
            }
            String refId = lNd998w != null ? lNd998w.getRefId() : null;
            if (refId != null && !StringsKt.isBlank(refId)) {
                JSONObject jSONObject6 = new JSONObject();
                jSONObject6.put(str2, rrOpSI);
                jSONObject6.put(str3, lNd998w != null ? lNd998w.getRefId() : null);
                jSONArray.put(jSONObject6);
            }
            String refUrl = lNd998w != null ? lNd998w.getRefUrl() : null;
            if (refUrl != null && !StringsKt.isBlank(refUrl)) {
                JSONObject jSONObject7 = new JSONObject();
                jSONObject7.put(str2, hOK23P5);
                jSONObject7.put(str3, lNd998w != null ? lNd998w.getRefUrl() : null);
                jSONArray.put(jSONObject7);
            }
            String createMandatePayAmount = lNd998w != null ? lNd998w.getCreateMandatePayAmount() : null;
            if (createMandatePayAmount != null && !StringsKt.isBlank(createMandatePayAmount)) {
                JSONObject jSONObject8 = new JSONObject();
                jSONObject8.put(str2, yiLiUsMh);
                jSONObject8.put(str3, lNd998w != null ? lNd998w.getCreateMandatePayAmount() : null);
                jSONArray.put(jSONObject8);
            }
            return jSONArray;
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
            return jSONArray;
        }
    }

    public final String qLLw0g() {
        return "en_US";
    }

    public final void rJCQt16(Context context, String amount, String payerVPA, String payeeVPA, UpiSinglePspBankAccount upiSinglePspBankAccount, ArrayList txnIds, String str, String str2, boolean z10, boolean z11, String token, String str3, int i10, NUIvmoc upiPluginCredType, CLRemoteResultReceiver cLRemoteResultReceiver) {
        String strIvfTYNl;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(payerVPA, "payerVPA");
        Intrinsics.checkNotNullParameter(payeeVPA, "payeeVPA");
        Intrinsics.checkNotNullParameter(upiSinglePspBankAccount, "upiSinglePspBankAccount");
        Intrinsics.checkNotNullParameter(txnIds, "txnIds");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(upiPluginCredType, "upiPluginCredType");
        bzHsCEa = jAM6dcNA();
        p539rk.W7Cnq5 w7Cnq5RJCQt16 = p539rk.W7Cnq5.rJCQt16(context, null);
        String strN84TFkA9 = n84TFkA9(context);
        if (i10 != 1) {
            strIvfTYNl = i10 != 3 ? Bv3FS.oZ7qYn(upiSinglePspBankAccount) : Bv3FS.rjljd6i(upiSinglePspBankAccount);
        } else {
            strIvfTYNl = Bv3FS.ivfTYNl(upiSinglePspBankAccount);
        }
        net.one97.paytm.pluginupi.common.model.LNd998w lNd998w = new net.one97.paytm.pluginupi.common.model.LNd998w(str3, null, null, str2, str, upiSinglePspBankAccount.getMaskedAccountNumber(), z10, false, null, null, null, false, false, null, 16262, null);
        String str4 = strIvfTYNl;
        JSONObject jSONObjectZDWsfFRp = zDWsfFRp(lNd998w);
        MY3jR mY3jR = new MY3jR(MY3jR.AAnYcst.MPIN);
        JSONArray jSONArray = new JSONArray();
        Iterator it2 = txnIds.iterator();
        while (it2.hasNext()) {
            jSONArray.put((String) it2.next());
            w7Cnq5RJCQt16 = w7Cnq5RJCQt16;
        }
        p539rk.W7Cnq5 w7Cnq5 = w7Cnq5RJCQt16;
        Unit unit = Unit.INSTANCE;
        MY3jR mY3jREszJ2B0a = mY3jR.eszJ2B0a("txnId", jSONArray).eszJ2B0a("txnAmount", amount).eszJ2B0a("appId", ZTkvew3.yxejkub(context)).eszJ2B0a("deviceId", ZTkvew3.c1pvtY(context));
        Boolean bool = Boolean.TRUE;
        MY3jR mY3jREszJ2B0a2 = mY3jREszJ2B0a.eszJ2B0a("mobileNumber", ZTkvew3.fk0tr(context, bool)).eszJ2B0a("payerAddr", payerVPA).eszJ2B0a("payeeAddr", payeeVPA);
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put(upiPluginCredType.getType());
        Pair pairELbhX59K = mY3jREszJ2B0a2.eszJ2B0a("credType", jSONArray2).eszJ2B0a("random", bzHsCEa).eLbhX59K();
        String str5 = (String) pairELbhX59K.component1();
        Pair pairAXYSYCVY = new AAnYcst(AAnYcst.EnumC1870AAnYcst.MPIN).eszJ2B0a("context", context).eszJ2B0a("txnIds", txnIds).eszJ2B0a("credType", CollectionsKt.arrayListOf(upiPluginCredType.getType())).eszJ2B0a("payerVPA", payerVPA).eszJ2B0a("payeeVPA", payeeVPA).eszJ2B0a("amount", amount).eszJ2B0a("token", token).eszJ2B0a("randomBytes", gOqrBax).eszJ2B0a("random", bzHsCEa).eszJ2B0a("appId", ZTkvew3.yxejkub(context)).eszJ2B0a("mobile", ZTkvew3.fk0tr(context, bool)).eszJ2B0a("deviceId", ZTkvew3.c1pvtY(context)).aXYSYCVY("-- Trust MPIN --");
        String str6 = (String) pairAXYSYCVY.component1();
        String strOyaOvpOs = txnIds.size() > 0 ? Bv3FS.oyaOvpOs((String) txnIds.get(0), lNd998w.getPayerAccount()) : Bv3FS.oyaOvpOs("", lNd998w.getPayerAccount());
        if (!z11) {
            w7Cnq5.yxejkub(zPJpxWz(), strN84TFkA9, str4, String.valueOf(jSONObjectZDWsfFRp), str5 == null ? "" : str5, strOyaOvpOs.toString(), str6, qLLw0g(), cLRemoteResultReceiver);
        } else {
            Intent intentMTWLV = w7Cnq5.mTWLV(zPJpxWz(), strN84TFkA9, str4, String.valueOf(jSONObjectZDWsfFRp), str5 == null ? "" : str5, strOyaOvpOs.toString(), str6, qLLw0g(), cLRemoteResultReceiver);
            if (intentMTWLV != null) {
                context.startActivity(intentMTWLV);
            }
        }
    }

    public final String rjljd6i(String str) {
        return StringsKt.equals("Numeric", str, true) ? "NUM" : "NUM | ALPH";
    }

    public final JSONObject rtsRj(Context context, ArrayList arrayList, ArrayList arrayList2, String str, String str2, String str3, String str4, String str5, String str6) {
        JSONObject jSONObject = null;
        try {
            JSONObject jSONObject2 = new JSONObject();
            try {
                String str7 = uYRSwDm;
                JSONArray jSONArray = new JSONArray();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    jSONArray.put((String) it2.next());
                }
                Unit unit = Unit.INSTANCE;
                jSONObject2.put(str7, jSONArray);
                jSONObject2.put(yxejkub, str3);
                jSONObject2.put(mTWLV, ZTkvew3.yxejkub(context));
                jSONObject2.put(rJCQt16, ZTkvew3.c1pvtY(context));
                jSONObject2.put(jAM6dcNA, str5);
                jSONObject2.put(rtsRj, str4);
                jSONObject2.put(oyaOvpOs, str6);
                jSONObject2.put(wtGiK9b, ZTkvew3.fk0tr(context, Boolean.TRUE));
                String str8 = myMyVU;
                JSONArray jSONArray2 = new JSONArray();
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    jSONArray2.put((String) it3.next());
                }
                Unit unit2 = Unit.INSTANCE;
                jSONObject2.put(str8, jSONArray2);
                jSONObject2.put(jdF33N, str2);
                jSONObject2.put(gA0EO, str);
                jSONObject2.put(fk0tr, bzHsCEa);
                O0DWnU.eszJ2B0a("CL_LIB", "-- salt --\n" + jSONObject2);
                return jSONObject2;
            } catch (JSONException e10) {
                e = e10;
                jSONObject = jSONObject2;
                ZKBAd.zDWsfFRp(e);
                return jSONObject;
            }
        } catch (JSONException e11) {
            e = e11;
        }
    }

    public final void uTIfLNK0(Context context, String amount, String payeeVPA, String payerVPA, String lrn, ArrayList txnIds, String liteAccref, String token, ArrayList credTypes, String timestamp, ArrayList credBlock, net.one97.paytm.pluginupi.common.model.LNd998w lNd998w, Double d10, boolean z10, String str, Map map, CLRemoteResultReceiver remoteResultReceiver) {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(payeeVPA, "payeeVPA");
        Intrinsics.checkNotNullParameter(payerVPA, "payerVPA");
        Intrinsics.checkNotNullParameter(lrn, "lrn");
        Intrinsics.checkNotNullParameter(txnIds, "txnIds");
        Intrinsics.checkNotNullParameter(liteAccref, "liteAccref");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(credTypes, "credTypes");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(credBlock, "credBlock");
        Intrinsics.checkNotNullParameter(remoteResultReceiver, "remoteResultReceiver");
        bzHsCEa = jAM6dcNA();
        MY3jR.AAnYcst aAnYcst = MY3jR.AAnYcst.MPIN;
        AAnYcst.EnumC1870AAnYcst enumC1870AAnYcst = AAnYcst.EnumC1870AAnYcst.MPIN;
        p539rk.W7Cnq5 w7Cnq5RJCQt16 = p539rk.W7Cnq5.rJCQt16(context, null);
        String strN84TFkA9 = n84TFkA9(context);
        String string2 = dUI84(true, false, credBlock).toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        JSONObject jSONObjectZDWsfFRp = zDWsfFRp(lNd998w);
        JSONObject jSONObjectRtsRj = rtsRj(context, txnIds, credTypes, payerVPA, payeeVPA, amount, timestamp, lrn, liteAccref);
        if (jSONObjectRtsRj == null || (string = jSONObjectRtsRj.toString()) == null) {
            string = "";
        }
        String str2 = string;
        String strOyaOvpOs = oyaOvpOs(context, txnIds, credTypes, payerVPA, payeeVPA, amount, token, liteAccref, timestamp, lrn);
        JSONArray jSONArrayQ1ORKN = q1ORKN(amount, lNd998w);
        UpiPluginUPILiteInteractor.eszJ2B0a.fxjjp3L(str2, strOyaOvpOs);
        w7Cnq5RJCQt16.yxejkub(zPJpxWz(), strN84TFkA9, string2, String.valueOf(jSONObjectZDWsfFRp), str2, jSONArrayQ1ORKN.toString(), strOyaOvpOs, qLLw0g(), remoteResultReceiver);
    }

    public final void yxejkub(Context context, String amount, String payerVPA, String payeeVPA, ArrayList credBlock, ArrayList txnIds, ArrayList credTypes, String token, net.one97.paytm.pluginupi.common.model.LNd998w lNd998w, CLRemoteResultReceiver cLRemoteResultReceiver, boolean z10, String str, Map map, String str2) {
        String str3;
        String str4;
        W7Cnq5 w7Cnq5;
        net.one97.paytm.pluginupi.common.model.LNd998w lNd998w2;
        String string;
        String strOyaOvpOs;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(payerVPA, "payerVPA");
        Intrinsics.checkNotNullParameter(payeeVPA, "payeeVPA");
        Intrinsics.checkNotNullParameter(credBlock, "credBlock");
        Intrinsics.checkNotNullParameter(txnIds, "txnIds");
        Intrinsics.checkNotNullParameter(credTypes, "credTypes");
        String str5 = "token";
        Intrinsics.checkNotNullParameter(token, "token");
        bzHsCEa = jAM6dcNA();
        AAnYcst.EnumC1870AAnYcst enumC1870AAnYcst = z10 ? AAnYcst.EnumC1870AAnYcst.BIOMETRIC : AAnYcst.EnumC1870AAnYcst.MPIN;
        MY3jR.AAnYcst aAnYcst = z10 ? MY3jR.AAnYcst.BIOMETRIC : MY3jR.AAnYcst.MPIN;
        Iterator it2 = credTypes.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        String str6 = payerVPA;
        String str7 = payeeVPA;
        while (it2.hasNext()) {
            Object next = it2.next();
            it2 = it2;
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            String lowerCase = ((String) next).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String str8 = str7;
            String str9 = str5;
            if (StringsKt.equals(lowerCase, "Pay", true)) {
                Locale ENGLISH = Locale.ENGLISH;
                Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
                String lowerCase2 = payeeVPA.toLowerCase(ENGLISH);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
                String lowerCase3 = payerVPA.toLowerCase(ENGLISH);
                Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                str6 = lowerCase3;
                str7 = lowerCase2;
            } else {
                str7 = str8;
            }
            str5 = str9;
        }
        String str10 = str7;
        String str11 = str5;
        p539rk.W7Cnq5 w7Cnq5RJCQt16 = p539rk.W7Cnq5.rJCQt16(context, null);
        String strN84TFkA9 = n84TFkA9(context);
        String string2 = oZ7qYn(this, false, z10, credBlock, 1, null).toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        JSONObject jSONObjectZDWsfFRp = zDWsfFRp(lNd998w);
        MY3jR mY3jR = new MY3jR(aAnYcst);
        JSONArray jSONArray = new JSONArray();
        Iterator it3 = txnIds.iterator();
        while (it3.hasNext()) {
            jSONArray.put((String) it3.next());
            string2 = string2;
        }
        String str12 = string2;
        Unit unit = Unit.INSTANCE;
        MY3jR mY3jREszJ2B0a = mY3jR.eszJ2B0a("txnId", jSONArray).eszJ2B0a("txnAmount", amount).eszJ2B0a("appId", ZTkvew3.yxejkub(context)).eszJ2B0a("deviceId", ZTkvew3.c1pvtY(context)).eszJ2B0a("mobileNumber", ZTkvew3.fk0tr(context, Boolean.TRUE));
        String str13 = str6;
        MY3jR mY3jREszJ2B0a2 = mY3jREszJ2B0a.eszJ2B0a("payerAddr", str13).eszJ2B0a("payeeAddr", str10);
        JSONArray jSONArray2 = new JSONArray();
        Iterator it4 = credTypes.iterator();
        while (it4.hasNext()) {
            jSONArray2.put((String) it4.next());
        }
        Unit unit2 = Unit.INSTANCE;
        MY3jR mY3jREszJ2B0a3 = mY3jREszJ2B0a2.eszJ2B0a("credType", jSONArray2);
        if (str2 == null) {
            str4 = "";
            str3 = str4;
        } else {
            str3 = str2;
            str4 = "";
        }
        Pair pairELbhX59K = mY3jREszJ2B0a3.eszJ2B0a("txnTimestamp", str3).eszJ2B0a(SDKConstants.PG_BIO_AUTH_REF, str).eszJ2B0a("random", bzHsCEa).eLbhX59K();
        String str14 = (String) pairELbhX59K.component1();
        String str15 = str14 == null ? str4 : str14;
        Pair pairAXYSYCVY = new AAnYcst(enumC1870AAnYcst).eszJ2B0a("context", context).eszJ2B0a("txnIds", txnIds).eszJ2B0a("credType", credTypes).eszJ2B0a("payerVPA", str13).eszJ2B0a("payeeVPA", str10).eszJ2B0a("amount", amount).eszJ2B0a(str11, token).eszJ2B0a("randomBytes", gOqrBax).eszJ2B0a("random", bzHsCEa).eszJ2B0a(SDKConstants.PG_BIO_AUTH_REF, str).eszJ2B0a("timestamp", str2 == null ? str4 : str2).eszJ2B0a("appId", ZTkvew3.yxejkub(context)).eszJ2B0a("mobile", ZTkvew3.fk0tr(context, Boolean.TRUE)).eszJ2B0a("deviceId", ZTkvew3.c1pvtY(context)).aXYSYCVY("--getTrust " + enumC1870AAnYcst.name() + " --");
        String str16 = (String) pairAXYSYCVY.component1();
        if (credTypes.contains(NUIvmoc.ReqBalEnq.getType())) {
            if (txnIds.size() > 0) {
                strOyaOvpOs = Bv3FS.oyaOvpOs((String) txnIds.get(0), lNd998w != null ? lNd998w.getPayerAccount() : null);
            } else {
                strOyaOvpOs = Bv3FS.oyaOvpOs(str4, lNd998w != null ? lNd998w.getPayerAccount() : null);
            }
            lNd998w2 = lNd998w;
            string = strOyaOvpOs;
            w7Cnq5 = this;
        } else {
            w7Cnq5 = this;
            lNd998w2 = lNd998w;
            string = w7Cnq5.q1ORKN(amount, lNd998w2).toString();
        }
        if (lNd998w2 != null && lNd998w2.getExplicitIntent()) {
            Intent intentMTWLV = w7Cnq5RJCQt16.mTWLV(w7Cnq5.zPJpxWz(), strN84TFkA9, str12, String.valueOf(jSONObjectZDWsfFRp), str15, string, str16, w7Cnq5.qLLw0g(), cLRemoteResultReceiver);
            if (intentMTWLV != null) {
                if (UpiGTMLoader.pv6OM().zYD7SXW6()) {
                    intentMTWLV.setFlags(536870912);
                }
                context.startActivity(intentMTWLV);
                return;
            }
            return;
        }
        if (!UpiGTMLoader.pv6OM().zYD7SXW6()) {
            w7Cnq5RJCQt16.yxejkub(w7Cnq5.zPJpxWz(), strN84TFkA9, str12, String.valueOf(jSONObjectZDWsfFRp), str15, string, str16, w7Cnq5.qLLw0g(), cLRemoteResultReceiver);
            return;
        }
        Intent intentMTWLV2 = w7Cnq5RJCQt16.mTWLV(w7Cnq5.zPJpxWz(), strN84TFkA9, str12, String.valueOf(jSONObjectZDWsfFRp), str15, string, str16, w7Cnq5.qLLw0g(), cLRemoteResultReceiver);
        if (intentMTWLV2 != null) {
            intentMTWLV2.setFlags(536870912);
            context.startActivity(intentMTWLV2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [org.json.JSONObject] */
    public final JSONObject zDWsfFRp(net.one97.paytm.pluginupi.common.model.LNd998w lNd998w) {
        String payerBankName;
        Object obj = null;
        try {
            JSONObject jSONObject = new JSONObject();
            if (lNd998w != null) {
                try {
                    payerBankName = lNd998w.getPayerBankName();
                } catch (JSONException e10) {
                    e = e10;
                    obj = jSONObject;
                    ZKBAd.zDWsfFRp(e);
                    return obj;
                }
            } else {
                payerBankName = null;
            }
            if (payerBankName != null && payerBankName.length() != 0) {
                String payerAccount = lNd998w.getPayerAccount();
                if (payerAccount == null || payerAccount.length() == 0) {
                    jSONObject.put(aXYSYCVY, lNd998w.getPayerBankName());
                } else {
                    try {
                        String str = aXYSYCVY;
                        String payerBankName2 = lNd998w.getPayerBankName();
                        String payerAccount2 = lNd998w.getPayerAccount();
                        Intrinsics.checkNotNull(payerAccount2);
                        String payerAccount3 = lNd998w.getPayerAccount();
                        Intrinsics.checkNotNull(payerAccount3);
                        int length = payerAccount3.length() - 4;
                        String payerAccount4 = lNd998w.getPayerAccount();
                        Intrinsics.checkNotNull(payerAccount4);
                        String strSubstring = payerAccount2.substring(length, payerAccount4.length());
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        jSONObject.put(str, payerBankName2 + " - " + strSubstring);
                    } catch (Exception unused) {
                        jSONObject.put(aXYSYCVY, lNd998w.getPayerBankName());
                    }
                }
            }
            jSONObject.put(eLbhX59K, "#FFFFFF");
            jSONObject.put(zDWsfFRp, true);
            jSONObject.put(ivfTYNl, lNd998w != null ? lNd998w.getInternationalFlowType() : null);
            jSONObject.put(osx7Pl0E, UpiGTMLoader.pv6OM().k3b39g5());
            jSONObject.put(dUI84, lNd998w != null ? Boolean.valueOf(lNd998w.isVerifiedMerchant()) : null);
            String str2 = rjljd6i;
            Boolean boolE0iijGfH = UpiGTMLoader.pv6OM().e0iijGfH();
            Intrinsics.checkNotNullExpressionValue(boolE0iijGfH, "getNPCIConfigEnableUserAuth(...)");
            jSONObject.put(str2, boolE0iijGfH.booleanValue());
            jSONObject.put(zPJpxWz, String.valueOf(lNd998w != null ? Boolean.valueOf(lNd998w.isP2P()) : null));
            jSONObject.put(qLLw0g, String.valueOf(lNd998w != null ? Boolean.valueOf(lNd998w.isP2M()) : null));
            return jSONObject;
        } catch (JSONException e11) {
            e = e11;
        }
    }

    public final String zPJpxWz() {
        return "NPCI";
    }
}
