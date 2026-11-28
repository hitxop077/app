package D2;

import G2.VI3TfJlk;
import android.text.SpannableString;
import com.google.gson.Gson;
import com.paytm.android.chat.bean.jsonbean.TxNotifyData;
import com.paytm.android.chat.data.models.messages.Bv3FS;
import com.paytm.android.chat.data.models.messages.ChatMessageDataModel;
import com.paytm.android.chat.data.models.sync.base.CPCSyncState;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.android.chat.utils.ChatMessageState;
import com.paytm.android.chat.utils.GU39Hcg;
import com.paytm.android.chat.utils.SFMiYa;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.wallet.chatintegration.MTSDKPostPaymentResponse;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.database.PaytmDbTables$ContactLogColumns;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import org.json.JSONException;
import org.json.JSONObject;
import p672w2.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AAnYcst {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final MTSDKPostPaymentResponse eszJ2B0a;
    public final String ivfTYNl;
    public final String zDWsfFRp;
    public static final MY3jR osx7Pl0E = new MY3jR(null);
    public static final int dUI84 = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String aXYSYCVY(boolean z10) {
            return z10 ? "PG" : "FALLBACK";
        }

        /* JADX WARN: Failed to calculate best type for var: r0v4 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v4 ??, new type: java.lang.Long
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException
         */
        /* JADX WARN: Failed to calculate best type for var: r0v5 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v5 ??, new type: long
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException
         */
        /* JADX WARN: Failed to calculate best type for var: r0v8 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v8 ??, new type: long
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException
         */
        /* JADX WARN: Failed to calculate best type for var: r10v4 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v4 ??, new type: long
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException
         */
        /* JADX WARN: Failed to calculate best type for var: r49v0 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r49v0 ??, new type: long
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
         */
        /* JADX WARN: Failed to calculate best type for var: r49v0 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r49v0 ??, new type: long
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException
         */
        /* JADX WARN: Failed to calculate best type for var: r49v1 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r49v1 ??, new type: long
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException
         */
        /* JADX WARN: Failed to calculate best type for var: r49v2 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r49v2 ??, new type: long
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException
         */
        /* JADX WARN: Failed to calculate best type for var: r7v8 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v8 ??, new type: java.lang.Long
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
         */
        /* JADX WARN: Failed to calculate best type for var: r7v8 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v8 ??, new type: java.lang.Long
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException
         */
        /* JADX WARN: Failed to calculate best type for var: r81v0 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r81v0 ??, new type: long
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException
         */
        /* JADX WARN: Failed to calculate best type for var: r84v0 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r84v0 ??, new type: s2.MY3jR
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException
         */
        /* JADX WARN: Failed to set immutable type for var: r84v0 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r84v0 ??, new type: s2.MY3jR
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException
         */
        /*  JADX ERROR: Types fix failed
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r49v0 ??, new type: long
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
            Caused by: java.lang.NullPointerException
            */
        public final com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst eLbhX59K(p552s2.MY3jR r84) {
            /*
                Method dump skipped, instruction units count: 947
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: D2.AAnYcst.MY3jR.eLbhX59K(s2.MY3jR):com.paytm.android.chat.data.models.messages.HicDZW$AAnYcst");
        }

        public final Map eszJ2B0a(String flowType, boolean z10) {
            Intrinsics.checkNotNullParameter(flowType, "flowType");
            if (Intrinsics.areEqual(flowType, "P2P")) {
                return MapsKt.mapOf(TuplesKt.to("IMPS_NEFT", "PPBL"), TuplesKt.to("WALLET", "WALLET"), TuplesKt.to("BALANCE", "WALLET"), TuplesKt.to("UPI", "UPI"));
            }
            if (Intrinsics.areEqual(flowType, SDKConstants.P2M)) {
                return MapsKt.mapOf(TuplesKt.to("BALANCE", z10 ? "PG" : "WALLET"), TuplesKt.to("WALLET", z10 ? "PG" : "WALLET"), TuplesKt.to("IMPS_NEFT", aXYSYCVY(z10)), TuplesKt.to("PAYTM_DIGITAL_CREDIT", aXYSYCVY(z10)), TuplesKt.to("UPI", z10 ? "PG" : "UPI"), TuplesKt.to("PPBL", aXYSYCVY(z10)), TuplesKt.to(AddMoneyConstants.ADD_MONEY_DESTINATION_GV, aXYSYCVY(z10)), TuplesKt.to("DEBIT_CARD", aXYSYCVY(z10)), TuplesKt.to("CREDIT_CARD", aXYSYCVY(z10)), TuplesKt.to("NET_BANKING", aXYSYCVY(z10)), TuplesKt.to("EMI", aXYSYCVY(z10)), TuplesKt.to("GOLD", aXYSYCVY(z10)));
            }
            return MapsKt.emptyMap();
        }

        public final Bv3FS zDWsfFRp(p552s2.MY3jR entity) {
            Intrinsics.checkNotNullParameter(entity, "entity");
            Bv3FS bv3FS = new Bv3FS();
            bv3FS.syncState = CPCSyncState.UNSYNCED;
            bv3FS.bean = (p433o2.MY3jR) new Gson().fromJson(entity.getData(), p433o2.MY3jR.class);
            bv3FS.messageId = String.valueOf(entity.getMessageId());
            bv3FS.requestId = entity.getRequestId();
            bv3FS.sendId = entity.getSenderId();
            bv3FS.customType = entity.getCustomType();
            bv3FS.createdAt = entity.getCreatedAt();
            bv3FS.updatedAt = entity.getUpdatedAt();
            bv3FS.messageState = ChatMessageState.SENT;
            bv3FS.message = SpannableString.valueOf(entity.getMessageContent());
            bv3FS.customType = "TRANSFER";
            bv3FS.uniqueKey = entity.getUniqueKey();
            bv3FS.uniqueIdentifier = entity.getUniqueIdentifier();
            Long createdAt = entity.getCreatedAt();
            Intrinsics.checkNotNull(createdAt);
            bv3FS.time = createdAt.longValue();
            bv3FS.messageType = PaytmDbTables$ContactLogColumns.USER;
            bv3FS.viewType = bv3FS.bean.getStatus() == 1 ? 23 : 21;
            return bv3FS;
        }

        public MY3jR() {
        }
    }

    public AAnYcst(MTSDKPostPaymentResponse paymentResponse, String localTransactionDeeplinkUrl, String localSenderPreview) {
        Intrinsics.checkNotNullParameter(paymentResponse, "paymentResponse");
        Intrinsics.checkNotNullParameter(localTransactionDeeplinkUrl, "localTransactionDeeplinkUrl");
        Intrinsics.checkNotNullParameter(localSenderPreview, "localSenderPreview");
        this.eszJ2B0a = paymentResponse;
        this.aXYSYCVY = localTransactionDeeplinkUrl;
        this.eLbhX59K = localSenderPreview;
        this.zDWsfFRp = "paytmmp://cash_wallet?featuretype=cash_ledger&tab=payment_history&id={{id}}&streamSource={{source}}&openSource=Chat";
        this.ivfTYNl = "You paid ₹{replace}";
    }

    public static final String eLbhX59K(Map map, String id2, int i10) {
        Intrinsics.checkNotNullParameter(id2, "id");
        String str = (String) map.get(id2);
        return str == null ? "" : str;
    }

    public final String aXYSYCVY(String str) throws JSONException {
        String str2;
        String pgTxnId;
        JSONObject jSONObject = new JSONObject();
        TxNotifyData txNotifyDataELbhX59K = TxNotifyData.INSTANCE.eLbhX59K(str, this.eszJ2B0a);
        if (!Intrinsics.areEqual(this.eszJ2B0a.getFlowType(), SDKConstants.P2M) || (pgTxnId = this.eszJ2B0a.getPgTxnId()) == null || pgTxnId.length() == 0) {
            str2 = this.eszJ2B0a.getUniqueKey() + ":tDate:" + this.eszJ2B0a.getTransactionTime();
        } else {
            str2 = this.eszJ2B0a.getPgTxnId() + ":tDate:" + this.eszJ2B0a.getTransactionTime();
        }
        MY3jR mY3jR = osx7Pl0E;
        String flowType = this.eszJ2B0a.getFlowType();
        String pgTxnId2 = this.eszJ2B0a.getPgTxnId();
        Map mapEszJ2B0a = mY3jR.eszJ2B0a(flowType, !(pgTxnId2 == null || pgTxnId2.length() == 0));
        String paymentMode = this.eszJ2B0a.getPaymentMode();
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String upperCase = paymentMode.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        String str3 = (String) mapEszJ2B0a.get(upperCase);
        final Map mapMapOf = MapsKt.mapOf(TuplesKt.to("id", str2), TuplesKt.to("source", str3));
        this.eszJ2B0a.getFlowType();
        this.eszJ2B0a.getPaymentMode();
        Objects.toString(mapMapOf);
        String strYxejkub = (StringsKt.equals(this.eszJ2B0a.getPaymentMode(), "IMPS_NEFT", true) || Intrinsics.areEqual(str3, "FALLBACK")) ? "" : GU39Hcg.yxejkub(this.aXYSYCVY, "\\{\\{(.*?)\\}\\}", new Function2() { // from class: D2.MY3jR
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AAnYcst.eLbhX59K(mapMapOf, (String) obj, ((Integer) obj2).intValue());
            }
        });
        jSONObject.put("note", txNotifyDataELbhX59K.getNote());
        jSONObject.put("amount", txNotifyDataELbhX59K.getAmount());
        jSONObject.put(ScanNPayPaymentsConstants.PAYMENT_MODE, txNotifyDataELbhX59K.getPaymentMode());
        GU39Hcg gU39Hcg = GU39Hcg.eszJ2B0a;
        String str4 = this.eLbhX59K;
        String strOZ7qYn = AppUtilKt.oZ7qYn(this.eszJ2B0a.getAmount());
        if (strOZ7qYn == null) {
            strOZ7qYn = this.eszJ2B0a.getAmount();
        }
        jSONObject.put("sender_preview_text", gU39Hcg.jAM6dcNA(str4, strOZ7qYn));
        jSONObject.put("uniqueKey", this.eszJ2B0a.getUniqueKey());
        jSONObject.put("deeplinkUrl", strYxejkub);
        jSONObject.put("msgStatus", com.paytm.android.chat.Bv3FS.rjljd6i(this.eszJ2B0a));
        jSONObject.put("rrn", this.eszJ2B0a.getReferenceNumber());
        jSONObject.put("displayAmount", AppUtilKt.oZ7qYn(txNotifyDataELbhX59K.getAmount()));
        jSONObject.put("messageTimestamp", this.eszJ2B0a.getTransactionTime());
        jSONObject.put("status", zDWsfFRp());
        jSONObject.put("txnId", txNotifyDataELbhX59K.getTxnId());
        jSONObject.put("themeData", this.eszJ2B0a.getThemeData());
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final p552s2.MY3jR ivfTYNl(Bv3FS messageDataModel, U080F channel) {
        String strIQPti;
        Intrinsics.checkNotNullParameter(messageDataModel, "messageDataModel");
        Intrinsics.checkNotNullParameter(channel, "channel");
        VI3TfJlk vI3TfJlkKOOHmYh = channel.kOOHmYh();
        p552s2.MY3jR mY3jR = new p552s2.MY3jR();
        mY3jR.setSyncState(CPCSyncState.UNSYNCED);
        mY3jR.setData(aXYSYCVY(channel.myMyVU()));
        String messageId = messageDataModel.messageId;
        Intrinsics.checkNotNullExpressionValue(messageId, "messageId");
        Long longOrNull = StringsKt.toLongOrNull(messageId);
        mY3jR.setMessageId(longOrNull != null ? longOrNull.longValue() : SFMiYa.eszJ2B0a());
        String requestId = messageDataModel.requestId;
        Intrinsics.checkNotNullExpressionValue(requestId, "requestId");
        mY3jR.setRequestId(requestId);
        mY3jR.setChannelUrl(channel.myMyVU());
        mY3jR.setSenderId(vI3TfJlkKOOHmYh != null ? vI3TfJlkKOOHmYh.aXYSYCVY() : null);
        if (vI3TfJlkKOOHmYh == null || (strIQPti = vI3TfJlkKOOHmYh.iQPti()) == null) {
            strIQPti = "";
        }
        mY3jR.setSenderName(strIQPti);
        mY3jR.setMessageCustomType(messageDataModel.customType);
        mY3jR.setCreatedAt(messageDataModel.createdAt);
        mY3jR.setUpdatedAt(messageDataModel.updatedAt);
        mY3jR.setMessageState(0);
        mY3jR.setMessageContent(messageDataModel.message.toString());
        mY3jR.setCustomType("TRANSFER");
        mY3jR.setUniqueKey(messageDataModel.uniqueKey);
        mY3jR.setDHash(channel.sVizei());
        mY3jR.setUniqueIdentifier(messageDataModel.uniqueIdentifier);
        mY3jR.setMessageType(PaytmDbTables$ContactLogColumns.USER);
        mY3jR.setPaymentStatus(Integer.valueOf(zDWsfFRp()));
        return mY3jR;
    }

    public final Bv3FS osx7Pl0E(U080F channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Bv3FS bv3FS = new Bv3FS();
        bv3FS.bean = (p433o2.MY3jR) new Gson().fromJson(aXYSYCVY(channel.myMyVU()), p433o2.MY3jR.class);
        bv3FS.messageType = PaytmDbTables$ContactLogColumns.USER;
        bv3FS.sendId = N2.MY3jR.eszJ2B0a().mK94T().getUserId();
        bv3FS.requestId = String.valueOf(SFMiYa.eszJ2B0a());
        bv3FS.messageId = String.valueOf(SFMiYa.eszJ2B0a());
        bv3FS.time = SFMiYa.eszJ2B0a();
        bv3FS.createdAt = Long.valueOf(SFMiYa.eszJ2B0a());
        bv3FS.updatedAt = Long.valueOf(SFMiYa.eszJ2B0a());
        bv3FS.state = ChatMessageDataModel.MY3jR.SUCCEEDED;
        bv3FS.message = SpannableString.valueOf(bv3FS.bean.getSender_preview_text());
        bv3FS.uniqueKey = this.eszJ2B0a.getUniqueKey();
        bv3FS.customType = "TRANSFER";
        bv3FS.uniqueIdentifier = this.eszJ2B0a.getUniqueKey();
        return bv3FS;
    }

    public final int zDWsfFRp() {
        String strRjljd6i = com.paytm.android.chat.Bv3FS.rjljd6i(this.eszJ2B0a);
        switch (strRjljd6i.hashCode()) {
            case -1882253182:
                return !strRjljd6i.equals(TxNotifyData.PAYMENT_STATUS_TXN_PENDING) ? -1 : 2;
            case -1149187101:
                return !strRjljd6i.equals("SUCCESS") ? -1 : 0;
            case -368591510:
                return !strRjljd6i.equals("FAILURE") ? -1 : 1;
            case 35394935:
                return !strRjljd6i.equals("PENDING") ? -1 : 2;
            case 1228132078:
                return !strRjljd6i.equals("TXN_SUCCESS") ? -1 : 0;
            case 2008727669:
                return !strRjljd6i.equals("TXN_FAILURE") ? -1 : 1;
            default:
                return -1;
        }
    }
}
