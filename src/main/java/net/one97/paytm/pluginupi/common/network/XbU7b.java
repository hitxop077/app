package net.one97.paytm.pluginupi.common.network;

import Mj.UpiCredsAllowed;
import X7.bmQ.LXsi;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.google.gson.JsonObject;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.io.Serializable;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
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
import r0kc3.RR.HKdYpEQOaC;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class XbU7b {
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
    public static final XbU7b eszJ2B0a = new XbU7b();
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
    public static final String gA0EO = HKdYpEQOaC.yFRlLnkVuwOSEzf;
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

    public static /* synthetic */ JSONObject eLbhX59K(XbU7b xbU7b, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return xbU7b.aXYSYCVY(z10);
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
    /* JADX WARN: Code duplicated, block: B:68:0x0177  */
    public final void dUI84(Context ctxt, String mAmountNPCI, String accountNumber, String va2, String str, String str2, String str3, CLRemoteResultReceiver cLRemoteResultReceiver, ArrayList arrayList, String str4, String str5, String str6, String str7, List list, String str8, ArrayList arrayList2, String str9, boolean z10, boolean z11) throws Throwable {
        ArrayList arrayList3;
        Integer numValueOf;
        ArrayList arrayList4;
        Integer numValueOf2;
        String string;
        ArrayList arrayList5;
        Intrinsics.checkNotNullParameter(ctxt, "ctxt");
        Intrinsics.checkNotNullParameter(mAmountNPCI, "mAmountNPCI");
        Intrinsics.checkNotNullParameter(accountNumber, "accountNumber");
        Intrinsics.checkNotNullParameter(va2, "va");
        O0DWnU.eszJ2B0a("CL_LIB", "getPinFromCommonLib");
        zlPyDfl = rjljd6i();
        rrOpSI = arrayList2;
        m7KrVcu = mAmountNPCI;
        hOK23P5 = accountNumber;
        yiLiUsMh = va2;
        String str10 = "";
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
                String str11 = (String) CollectionsKt.first((List) arrayList8);
                ArrayList arrayList9 = kOOHmYh;
                Intrinsics.checkNotNull(arrayList9);
                String str12 = (String) CollectionsKt.first((List) arrayList9);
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
                    arrayList12.add(str12);
                }
                ArrayList arrayList13 = rrOpSI;
                if (arrayList13 != null) {
                    arrayList13.add(str11);
                }
            }
        }
        p539rk.W7Cnq5 w7Cnq5RJCQt16 = p539rk.W7Cnq5.rJCQt16(ctxt, null);
        JSONObject jSONObjectZPJpxWz = zPJpxWz(ctxt);
        if (jSONObjectZPJpxWz != null && (string = jSONObjectZPJpxWz.toString()) != null) {
            str10 = string;
        }
        String strQLLw0g = qLLw0g(ctxt);
        if (!z11 || !UpiGTMLoader.pv6OM().l7N8t()) {
            w7Cnq5RJCQt16.yxejkub(zDWsfFRp(), uTIfLNK0(ctxt), eLbhX59K(this, false, 1, null).toString(), eszJ2B0a(), str10, osx7Pl0E().toString(), strQLLw0g, ivfTYNl(), cLRemoteResultReceiver);
            return;
        }
        Intent intentMTWLV = w7Cnq5RJCQt16.mTWLV(zDWsfFRp(), uTIfLNK0(ctxt), eLbhX59K(this, false, 1, null).toString(), eszJ2B0a(), str10, osx7Pl0E().toString(), strQLLw0g, ivfTYNl(), cLRemoteResultReceiver);
        if (intentMTWLV != null) {
            ctxt.startActivity(intentMTWLV);
        }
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
                String str = fIz14cTt;
                Boolean boolFJF5ikJ = UpiGTMLoader.pv6OM().fJF5ikJ();
                Intrinsics.checkNotNullExpressionValue(boolFJF5ikJ, "getNPCIConfigIsAuthRequired(...)");
                jSONObject.put(str, boolFJF5ikJ.booleanValue());
                String str2 = sVizei;
                Boolean boolE0iijGfH = UpiGTMLoader.pv6OM().e0iijGfH();
                Intrinsics.checkNotNullExpressionValue(boolE0iijGfH, "getNPCIConfigEnableUserAuth(...)");
                jSONObject.put(str2, boolE0iijGfH.booleanValue());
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

    public final Pair mTWLV(Bundle data, String timestamp) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        try {
            String string = data.getString(AddMoneyConstants.THIRD_PARTY_ERROR);
            if (string != null && string.length() > 0) {
                O0DWnU.aXYSYCVY("CL_LIB", "ARQC Error " + string);
                return new Pair(string, string);
            }
            Serializable serializable = data.getSerializable(aXYSYCVY);
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
            HashMap map = (HashMap) serializable;
            map.remove("clVersion");
            for (Object obj : map.entrySet()) {
                Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
                Object value = entry.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "component2(...)");
                JSONObject jSONObject = new JSONObject((String) value);
                JSONObject jSONObject2 = new JSONObject(jSONObject.getString(jSONObject.keys().next()));
                jSONObject2.put(eLbhX59K, jSONObject.keys().next());
                map.put((String) key, jSONObject2.toString());
            }
            String strYxejkub = null;
            String strUYRSwDm = null;
            for (Object obj2 : map.keySet()) {
                Intrinsics.checkNotNullExpressionValue(obj2, "next(...)");
                String str = (String) obj2;
                JSONObject jSONObject3 = new JSONObject((String) map.get(str));
                if (Intrinsics.areEqual(str, ivfTYNl)) {
                    strUYRSwDm = uYRSwDm(jSONObject3, timestamp);
                } else if (Intrinsics.areEqual(str, zDWsfFRp)) {
                    strYxejkub = yxejkub(jSONObject3);
                }
            }
            O0DWnU.aXYSYCVY("CL_LIB", "ARQC " + string);
            return new Pair(strYxejkub, strUYRSwDm);
        } catch (Exception e10) {
            O0DWnU.aXYSYCVY("CL_LIB", "exception -> " + e10.getMessage());
            return new Pair(null, null);
        }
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
                if (str3.length() > 0) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put(str, fk0tr);
                    jSONObject3.put(str2, bzHsCEa);
                    jSONArray.put(jSONObject3);
                }
            }
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put(str, z3luKc);
            if (TextUtils.isEmpty(htsFy)) {
                String strQ1ORKN = q1ORKN();
                if (strQ1ORKN != null && !StringsKt.isBlank(strQ1ORKN)) {
                    jSONObject4.put(str2, strQ1ORKN);
                }
            } else {
                jSONObject4.put(str2, htsFy);
            }
            jSONArray.put(jSONObject4);
            String str4 = oqgjooY;
            if (str4 != null) {
                Intrinsics.checkNotNull(str4);
                if (str4.length() > 0) {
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

    public final String q1ORKN() {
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

    public final String qLLw0g(Context context) {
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

    public final String rjljd6i() {
        byte[] bArr = new byte[16];
        new SecureRandom().nextBytes(bArr);
        oFBLnx7 = bArr;
        return Base64.encodeToString(bArr, 2);
    }

    public final String uYRSwDm(JSONObject credBlock, String timestamp) {
        Intrinsics.checkNotNullParameter(credBlock, "credBlock");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        try {
            StringBuilder sb2 = new StringBuilder();
            String str = osx7Pl0E;
            sb2.append(credBlock.getJSONObject(str).getString(dUI84));
            sb2.append(",");
            sb2.append(credBlock.getJSONObject(str).getString(oZ7qYn));
            sb2.append(",");
            sb2.append(credBlock.getJSONObject(str).getString(rjljd6i));
            sb2.append(",");
            sb2.append(timestamp);
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            O0DWnU.eszJ2B0a("CL_LIB", "ARQC parsed successfully");
            return string;
        } catch (Exception e10) {
            O0DWnU.eszJ2B0a("CL_LIB", "ARQC -> exception " + e10.getMessage());
            return null;
        }
    }

    public final String yxejkub(JSONObject credBlock) {
        Intrinsics.checkNotNullParameter(credBlock, "credBlock");
        try {
            StringBuilder sb2 = new StringBuilder();
            String str = osx7Pl0E;
            sb2.append(credBlock.getJSONObject(str).getString(dUI84));
            sb2.append(",");
            sb2.append(credBlock.getJSONObject(str).getString(oZ7qYn));
            sb2.append(",");
            sb2.append(credBlock.getJSONObject(str).getString(rjljd6i));
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            O0DWnU.eszJ2B0a("CL_LIB", "MPIN parsed successfully");
            return string;
        } catch (Exception e10) {
            O0DWnU.eszJ2B0a("CL_LIB", "MPIN -> exception " + e10.getMessage());
            return null;
        }
    }

    public final String zDWsfFRp() {
        return "NPCI";
    }

    public final JSONObject zPJpxWz(Context context) {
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

    public final String uTIfLNK0(Context context) {
        Intrinsics.checkNotNullParameter(context, LXsi.QqDAiXyEiGzYBDC);
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        String strBsO5Vo = mY3jR.aXYSYCVY(applicationContext).bsO5Vo("upi_plugin_list_keys_response", "", true);
        return (strBsO5Vo == null || strBsO5Vo.length() == 0) ? "" : strBsO5Vo;
    }
}
