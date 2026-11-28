package p479pk;

import Mj.UpiCredsAllowed;
import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.google.gson.JsonObject;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.utils.FsJiNjAN;
import net.one97.paytm.pluginupi.common.utils.NUIvmoc;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.QLaNltKD;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.npci.upi.security.services.CLRemoteResultReceiver;
import p497q7.FtRxP0tp;
import p539rk.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst {
    public static String akPTh9t;
    public static List dhljW;
    public static boolean gbFHS2;
    public static String htsFy;
    public static ArrayList kOOHmYh;
    public static byte[] oFBLnx7;
    public static String oqgjooY;
    public static String pXVfQS;
    public static ArrayList rrOpSI;
    public static String wZvYQ;
    public static String zlPyDfl;
    public static final AAnYcst eszJ2B0a = new AAnYcst();
    public static final String aXYSYCVY = "credBlocks";
    public static final String eLbhX59K = "credType";
    public static final String zDWsfFRp = CJRPGTransactionRequestUtils.PAYER_UPI_MPIN;
    public static final String ivfTYNl = "SIGNATURE";
    public static final String osx7Pl0E = "data";
    public static final String dUI84 = "code";
    public static final String oZ7qYn = "ki";
    public static final String rjljd6i = "encryptedBase64String";
    public static final String zPJpxWz = "CredAllowed";
    public static final String qLLw0g = "txnId";
    public static final String q1ORKN = "txnAmount";
    public static final String uTIfLNK0 = "appId";
    public static final String uYRSwDm = "deviceId";
    public static final String yxejkub = "payerLiteAccNumber";
    public static final String mTWLV = "txnTimestamp";
    public static final String rJCQt16 = "accountRef";
    public static final String jAM6dcNA = "mobileNumber";
    public static final String rtsRj = "payeeAddr";
    public static final String oyaOvpOs = "payerAddr";
    public static final String n84TFkA9 = "random";
    public static final String bsO5Vo = "type";
    public static final String sMxPLer = "subtype";
    public static final String c1pvtY = "dType";
    public static final String eImdmIyv = "dLength";
    public static final String mK94T = "PIN";
    public static final String eTQUrp = "ARQC";
    public static final String nyeBEo = "NUM";
    public static final String wtGiK9b = "name";
    public static final String jdF33N = "value";
    public static final String gA0EO = "payeeName";
    public static final String fk0tr = "note";
    public static final String z3luKc = "refId";
    public static final String egsKh = "refUrl";
    public static final String ceTXybVl = "mandateSubType";
    public static final String d3penA = "account";
    public static final String f4bPf = "payerBankName";
    public static final String myMyVU = "backgroundColor";
    public static final String sgXstV = "resendOTPFeature";
    public static final String ydGaB1bU = "forgotUpiPINEnabled";
    public static final String aNB31q = "verifiedMerchant";
    public static final String fIz14cTt = "isAuthRequired";
    public static final String sVizei = "enableUserAuth";
    public static String m7KrVcu = "0.00";
    public static String hOK23P5 = "";
    public static String yiLiUsMh = "";
    public static String gOqrBax = "";
    public static String bzHsCEa = "";
    public static String jNLC3lHE = "";
    public static String baBvqf = "";
    public static final int supclA = 8;

    public static /* synthetic */ JSONObject eLbhX59K(AAnYcst aAnYcst, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return aAnYcst.aXYSYCVY(z10);
    }

    public final JSONObject aXYSYCVY(boolean z10) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            List<UpiCredsAllowed> list = dhljW;
            if (list != null) {
                for (UpiCredsAllowed upiCredsAllowed : list) {
                    String credsAllowedType = upiCredsAllowed.getCredsAllowedType();
                    String str = mK94T;
                    if (!StringsKt.equals(credsAllowedType, str, true) || !StringsKt.equals$default(upiCredsAllowed.getCredsAllowedSubtype(), zDWsfFRp, false, 2, null)) {
                        if (StringsKt.equals(upiCredsAllowed.getCredsAllowedType(), eTQUrp, true)) {
                        }
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(bsO5Vo, upiCredsAllowed.getCredsAllowedType());
                    jSONObject2.put(sMxPLer, upiCredsAllowed.getCredsAllowedSubtype());
                    if (StringsKt.equals(upiCredsAllowed.getCredsAllowedType(), str, true)) {
                        jSONObject2.put(c1pvtY, nyeBEo);
                    } else if (StringsKt.equals(upiCredsAllowed.getCredsAllowedType(), eTQUrp, true)) {
                        jSONObject2.put(c1pvtY, z10 ? upiCredsAllowed.getCredsAllowedType() : upiCredsAllowed.getCredsAllowedType());
                    }
                    jSONObject2.put(eImdmIyv, upiCredsAllowed.getCredsAllowedDLength());
                    jSONArray.put(jSONObject2);
                }
            }
        } catch (JSONException e10) {
            ZKBAd.zDWsfFRp(e10);
        }
        jSONObject.put(zPJpxWz, jSONArray);
        return jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:71:0x01f1  */
    public final void dUI84(Context ctxt, String amount, String payeeAddress, String payerAddress, String str, String str2, String str3, CLRemoteResultReceiver cLRemoteResultReceiver, ArrayList arrayList, String str4, String str5, String str6, String str7, List list, String str8, ArrayList arrayList2, String str9, boolean z10, String str10) throws Throwable {
        ArrayList arrayList3;
        Integer numValueOf;
        ArrayList arrayList4;
        Integer numValueOf2;
        String string;
        ArrayList arrayList5;
        Intrinsics.checkNotNullParameter(ctxt, "ctxt");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(payeeAddress, "payeeAddress");
        Intrinsics.checkNotNullParameter(payerAddress, "payerAddress");
        O0DWnU.eszJ2B0a("CL_LIB", "getPinFromCommonLib");
        zlPyDfl = oZ7qYn();
        rrOpSI = arrayList2;
        m7KrVcu = amount;
        hOK23P5 = payeeAddress;
        yiLiUsMh = payerAddress;
        String str11 = "";
        gOqrBax = str == null ? "" : str;
        bzHsCEa = str2;
        jNLC3lHE = str3 == null ? "" : str3;
        wZvYQ = str7;
        kOOHmYh = arrayList;
        dhljW = list;
        htsFy = str5;
        oqgjooY = str6;
        akPTh9t = str4;
        pXVfQS = str8;
        baBvqf = str9;
        gbFHS2 = z10;
        if (arrayList2 == null || arrayList2.isEmpty() || (arrayList5 = kOOHmYh) == null || arrayList5.isEmpty()) {
            arrayList3 = rrOpSI;
            if (arrayList3 != null) {
                numValueOf = Integer.valueOf(arrayList3.size());
            } else {
                numValueOf = null;
            }
            arrayList4 = kOOHmYh;
            if (arrayList4 != null) {
                numValueOf2 = Integer.valueOf(arrayList4.size());
            } else {
                numValueOf2 = null;
            }
            if (!Intrinsics.areEqual(numValueOf, numValueOf2)) {
                throw new Throwable("TxnIds and CredTypes must be equal in size");
            }
        } else {
            ArrayList arrayList6 = rrOpSI;
            Integer numValueOf3 = arrayList6 != null ? Integer.valueOf(arrayList6.size()) : null;
            ArrayList arrayList7 = kOOHmYh;
            if (Intrinsics.areEqual(numValueOf3, arrayList7 != null ? Integer.valueOf(arrayList7.size()) : null)) {
                arrayList3 = rrOpSI;
                if (arrayList3 != null) {
                    numValueOf = Integer.valueOf(arrayList3.size());
                } else {
                    numValueOf = null;
                }
                arrayList4 = kOOHmYh;
                if (arrayList4 != null) {
                    numValueOf2 = Integer.valueOf(arrayList4.size());
                } else {
                    numValueOf2 = null;
                }
                if (!Intrinsics.areEqual(numValueOf, numValueOf2)) {
                    throw new Throwable("TxnIds and CredTypes must be equal in size");
                }
            } else {
                ArrayList arrayList8 = rrOpSI;
                Intrinsics.checkNotNull(arrayList8);
                String str12 = (String) CollectionsKt.first((List) arrayList8);
                ArrayList arrayList9 = kOOHmYh;
                Intrinsics.checkNotNull(arrayList9);
                String str13 = (String) CollectionsKt.first((List) arrayList9);
                ArrayList arrayList10 = kOOHmYh;
                if (arrayList10 != null) {
                    arrayList10.clear();
                }
                ArrayList arrayList11 = rrOpSI;
                if (arrayList11 != null) {
                    arrayList11.clear();
                }
                ArrayList arrayList12 = kOOHmYh;
                if (arrayList12 != null) {
                    arrayList12.add(str13);
                }
                ArrayList arrayList13 = rrOpSI;
                if (arrayList13 != null) {
                    arrayList13.add(str12);
                }
            }
        }
        W7Cnq5 w7Cnq5RJCQt16 = W7Cnq5.rJCQt16(ctxt, null);
        JSONObject jSONObjectRjljd6i = rjljd6i(ctxt);
        if (jSONObjectRjljd6i != null && (string = jSONObjectRjljd6i.toString()) != null) {
            str11 = string;
        }
        String strZPJpxWz = zPJpxWz(ctxt);
        if (FtRxP0tp.dUI84()) {
            O0DWnU.eszJ2B0a("CL_LIB", "getPinFromCommonLib: keycode:" + zDWsfFRp());
            O0DWnU.eszJ2B0a("CL_LIB", "getPinFromCommonLib: listKeys:" + (str10 == null ? q1ORKN(ctxt) : str10));
            O0DWnU.eszJ2B0a("CL_LIB", "getPinFromCommonLib: credsAllowed:" + eLbhX59K(this, false, 1, null));
            O0DWnU.eszJ2B0a("CL_LIB", "getPinFromCommonLib: configuration:" + eszJ2B0a());
            O0DWnU.eszJ2B0a("CL_LIB", "getPinFromCommonLib: salt:" + str11);
            O0DWnU.eszJ2B0a("CL_LIB", "getPinFromCommonLib: payInfoArray:" + osx7Pl0E());
            O0DWnU.eszJ2B0a("CL_LIB", "getPinFromCommonLib: trust:" + strZPJpxWz);
            O0DWnU.eszJ2B0a("CL_LIB", "getPinFromCommonLib: languagePref:" + ivfTYNl());
        }
        w7Cnq5RJCQt16.yxejkub(zDWsfFRp(), str10 == null ? q1ORKN(ctxt) : str10, eLbhX59K(this, false, 1, null).toString(), eszJ2B0a(), str11, osx7Pl0E().toString(), strZPJpxWz, ivfTYNl(), cLRemoteResultReceiver);
    }

    public final String eszJ2B0a() {
        JSONObject jSONObject;
        JSONException e10;
        try {
            jSONObject = new JSONObject();
            try {
                if (TextUtils.isEmpty(pXVfQS)) {
                    jSONObject.put(f4bPf, "NA");
                } else {
                    jSONObject.put(f4bPf, pXVfQS);
                }
                jSONObject.put(myMyVU, "#FFFFFF");
                jSONObject.put(sgXstV, true);
                jSONObject.put(ydGaB1bU, UpiGTMLoader.pv6OM().k3b39g5());
                jSONObject.put(aNB31q, gbFHS2);
                String str = sVizei;
                Boolean boolE0iijGfH = UpiGTMLoader.pv6OM().e0iijGfH();
                Intrinsics.checkNotNullExpressionValue(boolE0iijGfH, "getNPCIConfigEnableUserAuth(...)");
                jSONObject.put(str, boolE0iijGfH.booleanValue());
            } catch (JSONException e11) {
                e10 = e11;
                ZKBAd.zDWsfFRp(e10);
            }
        } catch (JSONException e12) {
            jSONObject = null;
            e10 = e12;
        }
        return String.valueOf(jSONObject);
    }

    public final String ivfTYNl() {
        return "en_US";
    }

    public final String oZ7qYn() {
        byte[] bArr = new byte[16];
        new SecureRandom().nextBytes(bArr);
        oFBLnx7 = bArr;
        return Base64.encodeToString(bArr, 2);
    }

    public final JSONArray osx7Pl0E() {
        JSONArray jSONArray = new JSONArray();
        try {
            JSONObject jSONObject = new JSONObject();
            String str = wtGiK9b;
            jSONObject.put(str, gA0EO);
            String str2 = jdF33N;
            jSONObject.put(str2, gOqrBax);
            jSONArray.put(jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(str, q1ORKN);
            jSONObject2.put(str2, m7KrVcu);
            jSONArray.put(jSONObject2);
            String str3 = bzHsCEa;
            if (str3 != null) {
                Intrinsics.checkNotNull(str3);
                if (str3.length() != 0) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put(str, fk0tr);
                    jSONObject3.put(str2, bzHsCEa);
                    jSONArray.put(jSONObject3);
                }
            }
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put(str, z3luKc);
            if (TextUtils.isEmpty(htsFy)) {
                String strQLLw0g = qLLw0g();
                if (strQLLw0g != null && !StringsKt.isBlank(strQLLw0g)) {
                    jSONObject4.put(str2, strQLLw0g);
                }
            } else {
                jSONObject4.put(str2, htsFy);
            }
            jSONArray.put(jSONObject4);
            String str4 = oqgjooY;
            if (str4 != null) {
                Intrinsics.checkNotNull(str4);
                if (str4.length() != 0) {
                    JSONObject jSONObject5 = new JSONObject();
                    jSONObject5.put(str, egsKh);
                    jSONObject5.put(str2, oqgjooY);
                    jSONArray.put(jSONObject5);
                }
            }
            String str5 = baBvqf;
            if (str5 != null && !StringsKt.isBlank(str5)) {
                JSONObject jSONObject6 = new JSONObject();
                jSONObject6.put(str, ceTXybVl);
                jSONObject6.put(str2, baBvqf);
                jSONArray.put(jSONObject6);
            }
            JSONObject jSONObject7 = new JSONObject();
            jSONObject7.put(str, d3penA);
            jSONObject7.put(str2, jNLC3lHE);
            jSONArray.put(jSONObject7);
            return jSONArray;
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
            return jSONArray;
        }
    }

    public final String q1ORKN(Context mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = mContext.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        String strBsO5Vo = mY3jR.aXYSYCVY(applicationContext).bsO5Vo("upi_plugin_list_keys_response", "", true);
        return (strBsO5Vo == null || strBsO5Vo.length() == 0) ? "" : strBsO5Vo;
    }

    public final String qLLw0g() {
        ArrayList arrayList = kOOHmYh;
        if (arrayList != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = rrOpSI;
            if (arrayList2 == null || arrayList2.indexOf(NUIvmoc.Pay.getType()) != -1) {
                ArrayList arrayList3 = kOOHmYh;
                if (arrayList3 == null) {
                    return null;
                }
                ArrayList arrayList4 = rrOpSI;
                return (String) arrayList3.get(arrayList4 != null ? arrayList4.indexOf(NUIvmoc.Pay.getType()) : 0);
            }
            ArrayList arrayList5 = rrOpSI;
            if (arrayList5 == null || arrayList5.indexOf(NUIvmoc.Mandate.getType()) != -1) {
                ArrayList arrayList6 = kOOHmYh;
                if (arrayList6 == null) {
                    return null;
                }
                ArrayList arrayList7 = rrOpSI;
                return (String) arrayList6.get(arrayList7 != null ? arrayList7.indexOf(NUIvmoc.Mandate.getType()) : 0);
            }
        }
        ArrayList arrayList8 = kOOHmYh;
        if (arrayList8 != null) {
            return (String) CollectionsKt.firstOrNull((List) arrayList8);
        }
        return null;
    }

    public final JSONObject rjljd6i(Context context) {
        JSONObject jSONObject = null;
        try {
            JSONObject jSONObject2 = new JSONObject();
            try {
                String str = qLLw0g;
                JSONArray jSONArray = new JSONArray();
                ArrayList arrayList = kOOHmYh;
                if (arrayList != null) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        jSONArray.put((String) it2.next());
                    }
                }
                Unit unit = Unit.INSTANCE;
                jSONObject2.put(str, jSONArray);
                jSONObject2.put(q1ORKN, m7KrVcu);
                jSONObject2.put(uYRSwDm, ZTkvew3.c1pvtY(context));
                jSONObject2.put(uTIfLNK0, ZTkvew3.yxejkub(context));
                jSONObject2.put(jAM6dcNA, ZTkvew3.fk0tr(context, Boolean.TRUE));
                String str2 = eLbhX59K;
                JSONArray jSONArray2 = new JSONArray();
                ArrayList arrayList2 = rrOpSI;
                if (arrayList2 != null) {
                    Iterator it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        jSONArray2.put((String) it3.next());
                    }
                }
                Unit unit2 = Unit.INSTANCE;
                jSONObject2.put(str2, jSONArray2);
                jSONObject2.put(oyaOvpOs, yiLiUsMh);
                jSONObject2.put(rtsRj, hOK23P5);
                jSONObject2.put(n84TFkA9, zlPyDfl);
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

    public final String zDWsfFRp() {
        return "NPCI";
    }

    public final String zPJpxWz(Context context) {
        try {
            JsonObject jsonObject = new JsonObject();
            ArrayList arrayList = rrOpSI;
            if (arrayList != null) {
                int i10 = 0;
                for (Object obj : arrayList) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    String str = (String) obj;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(str);
                    sb2.append("|");
                    ArrayList arrayList2 = kOOHmYh;
                    sb2.append(arrayList2 != null ? (String) arrayList2.get(i10) : null);
                    sb2.append("|");
                    sb2.append(ZTkvew3.yxejkub(context));
                    sb2.append("|");
                    sb2.append(ZTkvew3.fk0tr(context, Boolean.TRUE));
                    sb2.append("|");
                    sb2.append(ZTkvew3.c1pvtY(context));
                    sb2.append("|");
                    sb2.append(yiLiUsMh);
                    sb2.append("|");
                    sb2.append(hOK23P5);
                    sb2.append("|");
                    sb2.append(m7KrVcu);
                    jsonObject.addProperty(str, FsJiNjAN.eszJ2B0a(sb2.toString(), wZvYQ, zlPyDfl, str, oFBLnx7));
                    i10 = i11;
                }
            }
            return jsonObject.toString();
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
            return null;
        }
    }
}
