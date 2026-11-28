package net.one97.paytm.postpaymentsdk.mandate;

import X7.bmQ.LXsi;
import Yk.MandateBridgeData;
import Yk.MandateBridgePayload;
import Yk.MandatePayeeDetails;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.paytm.postpaymentsdk.util.O5Z56VT6;
import org.json.JSONObject;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst {
    public static final MY3jR qLLw0g = new MY3jR(null);
    public final String aXYSYCVY;
    public final String dUI84;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final boolean ivfTYNl;
    public final String oZ7qYn;
    public final String osx7Pl0E;
    public final String rjljd6i;
    public final String zDWsfFRp;
    public final String zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final AAnYcst aXYSYCVY(String str, MandateBridgePayload mandateBridgePayload) {
            MandatePayeeDetails payeeDetails;
            MandateBridgeData data = mandateBridgePayload != null ? mandateBridgePayload.getData() : null;
            Map mapZDWsfFRp = zDWsfFRp(str);
            String[] strArr = new String[4];
            strArr[0] = mapZDWsfFRp.get("accRef");
            strArr[1] = mapZDWsfFRp.get(HicDZW.KEY_ACC_REF_ID);
            strArr[2] = mandateBridgePayload != null ? mandateBridgePayload.getAccRef() : null;
            strArr[3] = mandateBridgePayload != null ? mandateBridgePayload.getAccRefId() : null;
            String strEszJ2B0a = eszJ2B0a(strArr);
            String[] strArr2 = new String[3];
            strArr2[0] = data != null ? data.getMandateSubType() : null;
            strArr2[1] = mandateBridgePayload != null ? mandateBridgePayload.getMandateSubType() : null;
            strArr2[2] = mapZDWsfFRp.get("mandateSubType");
            String strEszJ2B0a2 = eszJ2B0a(strArr2);
            boolean zES7gMnr = O5Z56VT6.eszJ2B0a.eS7gMnr(data != null ? data.getMandateType() : null, strEszJ2B0a2);
            String[] strArr3 = new String[3];
            strArr3[0] = mapZDWsfFRp.get("pspName");
            strArr3[1] = mandateBridgePayload != null ? mandateBridgePayload.getPspName() : null;
            strArr3[2] = data != null ? data.getPsp() : null;
            String strEszJ2B0a3 = eszJ2B0a(strArr3);
            String[] strArr4 = new String[5];
            strArr4[0] = (data == null || (payeeDetails = data.getPayeeDetails()) == null) ? null : payeeDetails.getVpa();
            strArr4[1] = mapZDWsfFRp.get(SDKConstants.PAYEE_VPA);
            strArr4[2] = mapZDWsfFRp.get("payeeVPA");
            strArr4[3] = mandateBridgePayload != null ? mandateBridgePayload.getPayeeVpa() : null;
            strArr4[4] = mandateBridgePayload != null ? mandateBridgePayload.getPayeeVPA() : null;
            String strEszJ2B0a4 = eszJ2B0a(strArr4);
            String[] strArr5 = new String[2];
            strArr5[0] = mandateBridgePayload != null ? mandateBridgePayload.getType() : null;
            strArr5[1] = mapZDWsfFRp.get("type");
            String strEszJ2B0a5 = eszJ2B0a(strArr5);
            String mandateType = data != null ? data.getMandateType() : null;
            String[] strArr6 = new String[3];
            strArr6[0] = data != null ? data.getEventCategory() : null;
            strArr6[1] = mandateBridgePayload != null ? mandateBridgePayload.getEventCategory() : null;
            strArr6[2] = mapZDWsfFRp.get(TxnTagBottomSheetV3.EVENT_CATEGORY);
            return new AAnYcst(strEszJ2B0a, strEszJ2B0a3, strEszJ2B0a4, strEszJ2B0a2, zES7gMnr, strEszJ2B0a5, mandateType, eszJ2B0a(strArr6), data != null ? data.getAmount() : null, eszJ2B0a(data != null ? data.getRespCode() : null, data != null ? data.getRc() : null));
        }

        public final AAnYcst eLbhX59K(AAnYcst aAnYcst, AAnYcst incoming) {
            Intrinsics.checkNotNullParameter(incoming, "incoming");
            if (aAnYcst == null) {
                return incoming;
            }
            return new AAnYcst(eszJ2B0a(incoming.eszJ2B0a(), aAnYcst.eszJ2B0a()), eszJ2B0a(incoming.oZ7qYn(), aAnYcst.oZ7qYn()), eszJ2B0a(incoming.dUI84(), aAnYcst.dUI84()), eszJ2B0a(incoming.ivfTYNl(), aAnYcst.ivfTYNl()), incoming.zPJpxWz() || aAnYcst.zPJpxWz(), eszJ2B0a(incoming.rjljd6i(), aAnYcst.rjljd6i()), eszJ2B0a(incoming.osx7Pl0E(), aAnYcst.osx7Pl0E()), eszJ2B0a(incoming.zDWsfFRp(), aAnYcst.zDWsfFRp()), eszJ2B0a(incoming.aXYSYCVY(), aAnYcst.aXYSYCVY()), eszJ2B0a(incoming.eLbhX59K(), aAnYcst.eLbhX59K()));
        }

        public final String eszJ2B0a(String... values) {
            Intrinsics.checkNotNullParameter(values, "values");
            int length = values.length;
            for (int i10 = 0; i10 < length; i10++) {
                String str = values[i10];
                if (!(str == null || StringsKt.isBlank(str))) {
                    return str;
                }
            }
            return null;
        }

        public final Map zDWsfFRp(String str) {
            if (str == null || StringsKt.isBlank(str)) {
                return MapsKt.emptyMap();
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("redirectToPps")) {
                    jSONObject = jSONObject.getJSONObject("redirectToPps");
                }
                String strOptString = jSONObject.optString("accRef");
                Intrinsics.checkNotNull(strOptString);
                if (StringsKt.isBlank(strOptString)) {
                    strOptString = null;
                }
                Pair pair = TuplesKt.to("accRef", strOptString);
                String strOptString2 = jSONObject.optString(HicDZW.KEY_ACC_REF_ID);
                Intrinsics.checkNotNull(strOptString2);
                if (StringsKt.isBlank(strOptString2)) {
                    strOptString2 = null;
                }
                Pair pair2 = TuplesKt.to(HicDZW.KEY_ACC_REF_ID, strOptString2);
                String strOptString3 = jSONObject.optString("pspName");
                Intrinsics.checkNotNull(strOptString3);
                if (StringsKt.isBlank(strOptString3)) {
                    strOptString3 = null;
                }
                Pair pair3 = TuplesKt.to("pspName", strOptString3);
                String strOptString4 = jSONObject.optString(SDKConstants.PAYEE_VPA);
                Intrinsics.checkNotNull(strOptString4);
                if (StringsKt.isBlank(strOptString4)) {
                    strOptString4 = null;
                }
                Pair pair4 = TuplesKt.to(SDKConstants.PAYEE_VPA, strOptString4);
                String strOptString5 = jSONObject.optString("payeeVPA");
                Intrinsics.checkNotNull(strOptString5);
                if (StringsKt.isBlank(strOptString5)) {
                    strOptString5 = null;
                }
                Pair pair5 = TuplesKt.to("payeeVPA", strOptString5);
                String strOptString6 = jSONObject.optString("mandateSubType");
                Intrinsics.checkNotNull(strOptString6);
                if (StringsKt.isBlank(strOptString6)) {
                    strOptString6 = null;
                }
                Pair pair6 = TuplesKt.to("mandateSubType", strOptString6);
                String strOptString7 = jSONObject.optString("type");
                Intrinsics.checkNotNull(strOptString7);
                if (StringsKt.isBlank(strOptString7)) {
                    strOptString7 = null;
                }
                Pair pair7 = TuplesKt.to("type", strOptString7);
                String strOptString8 = jSONObject.optString(TxnTagBottomSheetV3.EVENT_CATEGORY);
                Intrinsics.checkNotNull(strOptString8);
                return MapsKt.mapOf(pair, pair2, pair3, pair4, pair5, pair6, pair7, TuplesKt.to(TxnTagBottomSheetV3.EVENT_CATEGORY, StringsKt.isBlank(strOptString8) ? null : strOptString8));
            } catch (Exception unused) {
                return MapsKt.emptyMap();
            }
        }

        public MY3jR() {
        }
    }

    public AAnYcst(String str, String str2, String str3, String str4, boolean z10, String str5, String str6, String str7, String str8, String str9) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.eLbhX59K = str3;
        this.zDWsfFRp = str4;
        this.ivfTYNl = z10;
        this.osx7Pl0E = str5;
        this.dUI84 = str6;
        this.oZ7qYn = str7;
        this.rjljd6i = str8;
        this.zPJpxWz = str9;
    }

    public final String aXYSYCVY() {
        return this.rjljd6i;
    }

    public final String dUI84() {
        return this.eLbhX59K;
    }

    public final String eLbhX59K() {
        return this.zPJpxWz;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, aAnYcst.zDWsfFRp) && this.ivfTYNl == aAnYcst.ivfTYNl && Intrinsics.areEqual(this.osx7Pl0E, aAnYcst.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, aAnYcst.dUI84) && Intrinsics.areEqual(this.oZ7qYn, aAnYcst.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, aAnYcst.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, aAnYcst.zPJpxWz);
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        String str = this.eszJ2B0a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.eLbhX59K;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.zDWsfFRp;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + Boolean.hashCode(this.ivfTYNl)) * 31;
        String str5 = this.osx7Pl0E;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.dUI84;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.oZ7qYn;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.rjljd6i;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.zPJpxWz;
        return iHashCode8 + (str9 != null ? str9.hashCode() : 0);
    }

    public final String ivfTYNl() {
        return this.zDWsfFRp;
    }

    public final String oZ7qYn() {
        return this.aXYSYCVY;
    }

    public final String osx7Pl0E() {
        return this.dUI84;
    }

    public final String rjljd6i() {
        return this.osx7Pl0E;
    }

    public final String zDWsfFRp() {
        return this.oZ7qYn;
    }

    public final boolean zPJpxWz() {
        return this.ivfTYNl;
    }

    public String toString() {
        return "MandatePpsSessionContext(accRefId=" + this.eszJ2B0a + LXsi.LvhPIOqfCwsHjD + this.aXYSYCVY + ", payeeVpa=" + this.eLbhX59K + ", mandateSubType=" + this.zDWsfFRp + ", isLiteAutoPay=" + this.ivfTYNl + ", type=" + this.osx7Pl0E + ", mandateType=" + this.dUI84 + ", eventCategory=" + this.oZ7qYn + ", amount=" + this.rjljd6i + ", errorCode=" + this.zPJpxWz + ")";
    }
}
