package p481pm;

import Ac.HicDZW;
import Ac.RFQ3AA8;
import android.content.Context;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.paytm.network.utils.RedirectTrail;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import kotlin.collections.CollectionsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.controller.RiskInformationController;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONArray;
import org.json.JSONObject;
import p451om.LNd998w;
import p451om.N1vNRFSd;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst {
    public static p451om.AAnYcst ivfTYNl;
    public static final AAnYcst eszJ2B0a = new AAnYcst();
    public static final DecimalFormat aXYSYCVY = new DecimalFormat("##,##,##,##,###", DecimalFormatSymbols.getInstance(Locale.ENGLISH));
    public static final HashMap eLbhX59K = new MY3jR();
    public static final String zDWsfFRp = "recharge_number";
    public static final String[] osx7Pl0E = {"#2cce86", "#6c7cff", "#ffa400", "#b069ec", "#40cdd8", "#fd5c7f", "#f2c110", "#f36bb4", "#3ab6f4", "#a6b7be"};

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends HashMap {
        public MY3jR() {
            put("cod", "Cash On Delivery");
            put("cc", "Credit Card");
            put("credit_card", "Credit Card");
            put("dc", "Debit Card");
            put(RFQ3AA8.GTM_EVENT_LABEL_PAYMENT_OPTION_DEBIT_CARD, "Debit Card");
            put("nb", SDKConstants.NET_BANKING);
            put(SDKConstants.UPI_NET_BANKING, SDKConstants.NET_BANKING);
            put("escrow", "ESCROW");
            put(ScanNPayPaymentsConstants.EMI, "EMI");
            put("upi", "UPI");
            put(SFMiYa.PPIAbrr, "Paytm Wallet");
            put("paytm cash", "Paytm Wallet");
            put(SFConstants.UPI_LITE_BALANCE, "Paytm Wallet");
            put("paytm_digital_credit", "Paytm Postpaid");
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsKey(Object obj) {
            if (obj instanceof String) {
                return containsKey((String) obj);
            }
            return false;
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsValue(Object obj) {
            if (obj instanceof String) {
                return containsValue((String) obj);
            }
            return false;
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<Map.Entry<String, String>> entrySet() {
            return getEntries();
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object get(Object obj) {
            if (obj instanceof String) {
                return get((String) obj);
            }
            return null;
        }

        public /* bridge */ Set<Map.Entry<String, String>> getEntries() {
            return super.entrySet();
        }

        public /* bridge */ Set<String> getKeys() {
            return super.keySet();
        }

        @Override // java.util.HashMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
            return !(obj instanceof String) ? obj2 : getOrDefault((String) obj, (String) obj2);
        }

        public /* bridge */ int getSize() {
            return super.size();
        }

        public /* bridge */ Collection<String> getValues() {
            return super.values();
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<String> keySet() {
            return getKeys();
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object remove(Object obj) {
            if (obj instanceof String) {
                return remove((String) obj);
            }
            return null;
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ int size() {
            return getSize();
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Collection<String> values() {
            return getValues();
        }

        public /* bridge */ boolean containsKey(String str) {
            return super.containsKey((Object) str);
        }

        public /* bridge */ boolean containsValue(String str) {
            return super.containsValue((Object) str);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ String get(Object obj) {
            if (obj instanceof String) {
                return get((String) obj);
            }
            return null;
        }

        public final /* bridge */ String getOrDefault(Object obj, String str) {
            return !(obj instanceof String) ? str : getOrDefault((String) obj, str);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ String remove(Object obj) {
            if (obj instanceof String) {
                return remove((String) obj);
            }
            return null;
        }

        public /* bridge */ String get(String str) {
            return (String) super.get((Object) str);
        }

        public /* bridge */ String getOrDefault(String str, String str2) {
            return (String) super.getOrDefault((Object) str, str2);
        }

        public /* bridge */ String remove(String str) {
            return (String) super.remove((Object) str);
        }

        @Override // java.util.HashMap, java.util.Map
        public final /* bridge */ boolean remove(Object obj, Object obj2) {
            if ((obj instanceof String) && (obj2 instanceof String)) {
                return remove((String) obj, (String) obj2);
            }
            return false;
        }

        public /* bridge */ boolean remove(String str, String str2) {
            return super.remove((Object) str, (Object) str2);
        }
    }

    public static /* synthetic */ String rJCQt16(AAnYcst aAnYcst, String str, boolean z10, int i10, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = true;
        }
        if ((i11 & 4) != 0) {
            i10 = -1;
        }
        if ((i11 & 8) != 0) {
            z11 = true;
        }
        return aAnYcst.mTWLV(str, z10, i10, z11);
    }

    public final void aXYSYCVY(p451om.AAnYcst aAnYcst, p451om.MY3jR actionType) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        eszJ2B0a(aAnYcst, actionType.name());
    }

    public final String bsO5Vo(Context context, String str, String str2) {
        if (!Lx1jI.nuVNgEgU(str2)) {
            str2 = null;
        }
        RiskInformationController.aXYSYCVY().eszJ2B0a();
        RiskInformationController.aXYSYCVY().oZ7qYn(context, str, str2, false, null, Lx1jI.h50zL1N(context), Lx1jI.sxIF4R1(context));
        return RiskInformationController.aXYSYCVY().eLbhX59K();
    }

    public final void dUI84(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            HicDZW.eLbhX59K(message);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final String eLbhX59K(String str) {
        List listEmptyList;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            Intrinsics.checkNotNull(str);
            List<String> listSplit = new Regex(" ").split(str, 0);
            if (listSplit.isEmpty()) {
                listEmptyList = CollectionsKt.emptyList();
                break;
            }
            ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    listEmptyList = CollectionsKt.emptyList();
                    break;
                }
                if (listIterator.previous().length() != 0) {
                    listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                    break;
                }
            }
            String[] strArr = (String[]) listEmptyList.toArray(new String[0]);
            StringBuilder sb2 = new StringBuilder();
            int length = strArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                sb2.append(Character.toUpperCase(strArr[i10].charAt(0)));
                String strSubstring = strArr[i10].substring(1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                sb2.append(strSubstring);
                if (i10 < strArr.length - 1) {
                    sb2.append(' ');
                }
            }
            return sb2.toString();
        } catch (Exception unused) {
            return str;
        }
    }

    public final void eszJ2B0a(p451om.AAnYcst aAnYcst, String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (aAnYcst == null) {
            aAnYcst = n84TFkA9();
        }
        Stack stack = (Stack) aAnYcst.zDWsfFRp().get(aAnYcst.qLLw0g());
        if (stack == null) {
            stack = new Stack();
            aAnYcst.zDWsfFRp().put(aAnYcst.qLLw0g(), stack);
        }
        if (stack.size() == 30) {
            stack.remove(0);
        }
        if (!stack.isEmpty() && !Intrinsics.areEqual(stack.peek(), action)) {
            stack.push(action);
        } else if (stack.isEmpty()) {
            stack.push(action);
        }
    }

    public final void ivfTYNl(p451om.AAnYcst aAnYcst, p451om.MY3jR actionType) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        zDWsfFRp(aAnYcst, actionType.name());
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0089  */
    public final String jAM6dcNA(String name) {
        StringBuilder sb2;
        Intrinsics.checkNotNullParameter(name, "name");
        try {
            if (TextUtils.isEmpty(name)) {
                sb2 = null;
            } else {
                int length = name.length() - 1;
                int i10 = 0;
                boolean z10 = false;
                while (i10 <= length) {
                    boolean z11 = Intrinsics.compare((int) name.charAt(!z10 ? i10 : length), 32) <= 0;
                    if (z10) {
                        if (!z11) {
                            break;
                        }
                        length--;
                    } else if (z11) {
                        i10++;
                    } else {
                        z10 = true;
                    }
                }
                String string = name.subSequence(i10, length + 1).toString();
                if (TextUtils.isEmpty(string)) {
                    sb2 = null;
                } else {
                    sb2 = new StringBuilder();
                    try {
                        List<String> listSplit = new Regex("\\s+").split(string, 0);
                        int size = listSplit.size();
                        if (size >= 0) {
                            int i11 = 0;
                            while (true) {
                                String str = listSplit.get(i11);
                                if (!TextUtils.isEmpty(str)) {
                                    char cCharAt = str.charAt(0);
                                    if (Character.isLetterOrDigit(cCharAt)) {
                                        sb2.append(Character.toUpperCase(cCharAt));
                                    }
                                }
                                if (sb2.length() == 2 || i11 == size) {
                                    break;
                                }
                                i11++;
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        } catch (Exception unused2) {
        }
        if (sb2 != null) {
            return sb2.toString();
        }
        return null;
    }

    public final String mTWLV(String str, boolean z10, int i10, boolean z11) {
        Intrinsics.checkNotNullParameter(str, "str");
        String strReplace = new Regex("[₹, ]").replace(str, "");
        int length = strReplace.length() - 1;
        int i11 = 0;
        boolean z12 = false;
        while (i11 <= length) {
            boolean z13 = Intrinsics.compare((int) strReplace.charAt(!z12 ? i11 : length), 32) <= 0;
            if (z12) {
                if (!z13) {
                    break;
                }
                length--;
            } else if (z13) {
                i11++;
            } else {
                z12 = true;
            }
        }
        String strReplace2 = new Regex("^\\s+").replace(strReplace.subSequence(i11, length + 1).toString(), "");
        if (z11 && z10) {
            strReplace2 = new Regex("\\.0*$").replace(strReplace2, "");
        }
        try {
            if (!TextUtils.isEmpty(strReplace2)) {
                return StringsKt.contains$default((CharSequence) strReplace2, (CharSequence) ".", false, 2, (Object) null) ? rjljd6i(strReplace2, z10, i10) : zPJpxWz(strReplace2);
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
        return str;
    }

    public final p451om.AAnYcst n84TFkA9() {
        if (ivfTYNl == null) {
            ivfTYNl = new p451om.AAnYcst(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        }
        p451om.AAnYcst aAnYcst = ivfTYNl;
        Intrinsics.checkNotNull(aAnYcst);
        return aAnYcst;
    }

    public final void oZ7qYn(Throwable th2) {
        if (th2 != null) {
            th2.getMessage();
            try {
                HicDZW.zDWsfFRp(th2);
            } catch (Exception unused) {
                th2.getMessage();
            }
        }
    }

    public final String osx7Pl0E(String str) {
        int iIndexOf$default;
        BigDecimal bigDecimal;
        String str2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            BigDecimal bigDecimal2 = new BigDecimal(str);
            String plainString = bigDecimal2.toPlainString();
            Intrinsics.checkNotNullExpressionValue(plainString, "toPlainString(...)");
            int length = 0;
            if (StringsKt.contains$default((CharSequence) plainString, (CharSequence) ".", false, 2, (Object) null)) {
                String plainString2 = bigDecimal2.toPlainString();
                Intrinsics.checkNotNullExpressionValue(plainString2, "toPlainString(...)");
                iIndexOf$default = StringsKt.indexOf$default((CharSequence) plainString2, ".", 0, false, 6, (Object) null);
                if (iIndexOf$default != -1) {
                    String plainString3 = bigDecimal2.toPlainString();
                    Intrinsics.checkNotNullExpressionValue(plainString3, "toPlainString(...)");
                    String strSubstring = plainString3.substring(0, iIndexOf$default);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    length = strSubstring.length();
                }
            } else {
                length = bigDecimal2.toPlainString().length();
                iIndexOf$default = -1;
            }
            if (iIndexOf$default != -1) {
                bigDecimal2 = bigDecimal2.setScale(2, RoundingMode.DOWN);
            }
            if (bigDecimal2 == null) {
                return null;
            }
            if (length < 6) {
                String plainString4 = bigDecimal2.toPlainString();
                Intrinsics.checkNotNullExpressionValue(plainString4, "toPlainString(...)");
                return rJCQt16(this, plainString4, false, 0, false, 14, null);
            }
            if (length == 6 || length == 7) {
                bigDecimal = new BigDecimal(bigDecimal2.doubleValue() / ((double) 100000));
                str2 = "Lac";
            } else {
                bigDecimal = new BigDecimal(bigDecimal2.doubleValue() / ((double) 10000000));
                str2 = "Cr";
            }
            String str3 = str2;
            String string = bigDecimal.setScale(2, RoundingMode.DOWN).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return rJCQt16(this, string, false, 0, false, 14, null) + " " + str3;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0073  */
    public final p451om.AAnYcst oyaOvpOs(p451om.MY3jR mY3jR, N1vNRFSd n1vNRFSd) {
        LNd998w lNd998w;
        StringBuilder sbOsx7Pl0E;
        p451om.AAnYcst aAnYcstN84TFkA9 = n84TFkA9();
        if (aAnYcstN84TFkA9.rjljd6i() == null) {
            aAnYcstN84TFkA9.n84TFkA9(new LNd998w(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048575, null));
        }
        LNd998w lNd998wRjljd6i = aAnYcstN84TFkA9.rjljd6i();
        if (lNd998wRjljd6i != null) {
            LNd998w lNd998wELbhX59K = LNd998w.eLbhX59K(lNd998wRjljd6i, n1vNRFSd != null ? n1vNRFSd.name() : null, mY3jR != null ? mY3jR.name() : null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "", null, null, new StringBuilder(), 409732, null);
            if (lNd998wELbhX59K != null) {
                lNd998w = lNd998wELbhX59K;
            } else {
                lNd998w = new LNd998w(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048575, null);
            }
        } else {
            lNd998w = new LNd998w(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048575, null);
        }
        p451om.AAnYcst aAnYcstAXYSYCVY = aAnYcstN84TFkA9.aXYSYCVY((6977 & 1) != 0 ? aAnYcstN84TFkA9.eszJ2B0a : null, (6977 & 2) != 0 ? aAnYcstN84TFkA9.aXYSYCVY : null, (6977 & 4) != 0 ? aAnYcstN84TFkA9.eLbhX59K : null, (6977 & 8) != 0 ? aAnYcstN84TFkA9.zDWsfFRp : null, (6977 & 16) != 0 ? aAnYcstN84TFkA9.ivfTYNl : null, (6977 & 32) != 0 ? aAnYcstN84TFkA9.osx7Pl0E : null, (6977 & 64) != 0 ? aAnYcstN84TFkA9.dUI84 : null, (6977 & 128) != 0 ? aAnYcstN84TFkA9.oZ7qYn : null, (6977 & 256) != 0 ? aAnYcstN84TFkA9.rjljd6i : null, (6977 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? aAnYcstN84TFkA9.zPJpxWz : null, (6977 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? aAnYcstN84TFkA9.qLLw0g : lNd998w, (6977 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? aAnYcstN84TFkA9.q1ORKN : null, (6977 & 4096) != 0 ? aAnYcstN84TFkA9.uTIfLNK0 : null, (6977 & 8192) != 0 ? aAnYcstN84TFkA9.uYRSwDm : null, (6977 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? aAnYcstN84TFkA9.yxejkub : null);
        LNd998w lNd998wRjljd6i2 = aAnYcstAXYSYCVY.rjljd6i();
        if (lNd998wRjljd6i2 != null && (sbOsx7Pl0E = lNd998wRjljd6i2.osx7Pl0E()) != null) {
            StringsKt.clear(sbOsx7Pl0E);
        }
        return aAnYcstAXYSYCVY;
    }

    public final String q1ORKN(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            Intrinsics.checkNotNull(str);
            String strReplace = new Regex("[₹, ]").replace(str, "");
            int length = strReplace.length() - 1;
            int i10 = 0;
            boolean z10 = false;
            while (i10 <= length) {
                boolean z11 = Intrinsics.compare((int) strReplace.charAt(!z10 ? i10 : length), 32) <= 0;
                if (z10) {
                    if (!z11) {
                        break;
                    }
                    length--;
                } else if (z11) {
                    i10++;
                } else {
                    z10 = true;
                }
            }
            return qLLw0g(Double.valueOf(new BigDecimal(new Regex("\\.0*$").replace(new Regex("^\\s+").replace(strReplace.subSequence(i10, length + 1).toString(), ""), "")).doubleValue()));
        } catch (Exception unused) {
            return str == null ? "" : str;
        }
    }

    public final String qLLw0g(Double d10) {
        double dDoubleValue = 0.0d;
        if (d10 != null && d10.doubleValue() > 0.0d) {
            dDoubleValue = d10.doubleValue() < 1.0d ? 1.0d : d10.doubleValue();
        }
        return rJCQt16(this, String.valueOf(dDoubleValue), false, 2, false, 10, null);
    }

    public final String rjljd6i(String str, boolean z10, int i10) {
        Intrinsics.checkNotNullParameter(str, "str");
        BigDecimal bigDecimal = new BigDecimal(str);
        DecimalFormat decimalFormat = new DecimalFormat("##,##,##,##,###." + yxejkub(str), DecimalFormatSymbols.getInstance(Locale.ENGLISH));
        if (z10) {
            decimalFormat.setMinimumIntegerDigits(1);
        }
        if (i10 != -1) {
            decimalFormat.setMinimumFractionDigits(i10);
        }
        String str2 = decimalFormat.format(bigDecimal);
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    public final p451om.AAnYcst rtsRj() {
        return oyaOvpOs(null, null);
    }

    public final String sMxPLer(JSONObject jSONObject) {
        Object objOpt;
        ArrayList arrayList = new ArrayList(2);
        if (jSONObject != null) {
            try {
                objOpt = jSONObject.opt("cart_items");
            } catch (Exception unused) {
            }
        } else {
            objOpt = null;
        }
        JSONArray jSONArray = objOpt instanceof JSONArray ? (JSONArray) objOpt : null;
        int length = jSONArray != null ? jSONArray.length() : 0;
        for (int i10 = 0; i10 < length; i10++) {
            Intrinsics.checkNotNull(jSONArray);
            Object objOpt2 = jSONArray.opt(i10);
            JSONObject jSONObject2 = objOpt2 instanceof JSONObject ? (JSONObject) objOpt2 : null;
            Object objOpt3 = jSONObject2 != null ? jSONObject2.opt("product_id") : null;
            Object objOpt4 = jSONObject2 != null ? jSONObject2.opt("configuration") : null;
            HashMap map = new HashMap(2);
            map.put("product_id", objOpt3);
            map.put("configuration", objOpt4);
            arrayList.add(map);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Gson().toJson(arrayList);
    }

    public final double uTIfLNK0(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return -1.0d;
            }
            Intrinsics.checkNotNull(str);
            String strReplace = new Regex("[₹, ]").replace(str, "");
            int length = strReplace.length() - 1;
            int i10 = 0;
            boolean z10 = false;
            while (i10 <= length) {
                boolean z11 = Intrinsics.compare((int) strReplace.charAt(!z10 ? i10 : length), 32) <= 0;
                if (z10) {
                    if (!z11) {
                        break;
                    }
                    length--;
                } else if (z11) {
                    i10++;
                } else {
                    z10 = true;
                }
            }
            return new BigDecimal(new Regex("\\.0*$").replace(new Regex("^\\s+").replace(strReplace.subSequence(i10, length + 1).toString(), ""), "")).doubleValue();
        } catch (Exception unused) {
            return -1.0d;
        }
    }

    public final String uYRSwDm(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        return rJCQt16(this, str, false, 2, false, 2, null);
    }

    public final String yxejkub(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        int length = (str.length() - 1) - StringsKt.indexOf$default((CharSequence) str, ".", 0, false, 6, (Object) null);
        String str2 = "";
        for (int i10 = 0; i10 < length && i10 < 2; i10++) {
            str2 = str2 + "0";
        }
        return str2;
    }

    public final void zDWsfFRp(p451om.AAnYcst aAnYcst, String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (aAnYcst == null) {
            aAnYcst = n84TFkA9();
        }
        Stack stack = (Stack) aAnYcst.zDWsfFRp().get(aAnYcst.qLLw0g());
        if (stack != null) {
            boolean z10 = true;
            if (!stack.isEmpty()) {
                while (z10) {
                    if (stack.isEmpty() || !stack.contains(action) || Intrinsics.areEqual(stack.pop(), action)) {
                        z10 = false;
                    }
                }
            }
        }
    }

    public final String zPJpxWz(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        String str2 = aXYSYCVY.format(new BigDecimal(str));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }
}
