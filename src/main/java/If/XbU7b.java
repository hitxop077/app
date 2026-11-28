package If;

import Hf.OfflineDebitApiGtmResponse;
import Hf.OfflineEventConfigResponse;
import Hj.NUIvmoc;
import android.content.Context;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.passbook.PassbookAccountType;
import net.one97.paytm.moneytransfer.XR9Xco;
import net.one97.paytm.moneytransfer.base.helper.SvaBAkIt;
import net.one97.paytm.moneytransfer.base.helper.UhFXwfhx;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentInstrumentItem;
import p289jd.Bv3FS;
import p289jd.UTHInstrument;
import p289jd.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class XbU7b {
    public static final XbU7b eszJ2B0a = new XbU7b();
    public static final Lazy aXYSYCVY = LazyKt.lazy(new Function0() { // from class: If.AAnYcst
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return XbU7b.oZ7qYn();
        }
    });
    public static final Lazy eLbhX59K = LazyKt.lazy(new Function0() { // from class: If.RFQ3AA8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return XbU7b.dUI84();
        }
    });
    public static final Lazy zDWsfFRp = LazyKt.lazy(new Function0() { // from class: If.LNd998w
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return XbU7b.osx7Pl0E();
        }
    });
    public static final Lazy ivfTYNl = LazyKt.lazy(new Function0() { // from class: If.N1vNRFSd
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return XbU7b.ivfTYNl();
        }
    });
    public static final int osx7Pl0E = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[If.MY3jR.values().length];
            try {
                iArr[If.MY3jR.COMMON_PAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[If.MY3jR.CHECK_STATUS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[If.MY3jR.APP_PAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[If.MY3jR.COLLECT_AUTH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            eszJ2B0a = iArr;
        }
    }

    public static final String dUI84() {
        return "UPI_LITE";
    }

    public static final String ivfTYNl() {
        return "offline_events";
    }

    public static final String oZ7qYn() {
        return "UPI";
    }

    public static final String osx7Pl0E() {
        return "UPI_CC";
    }

    public final void mTWLV(Context context, String str) {
        net.one97.paytm.moneytransfer.base.helper.RFQ3AA8.MY3jR.aXYSYCVY(SvaBAkIt.aXYSYCVY.eLbhX59K(), context, str, "PostTxn", "Offline_Events", null, 16, null);
    }

    public final VI3TfJlk q1ORKN(PaymentInstrumentItem instrumentItem) {
        Intrinsics.checkNotNullParameter(instrumentItem, "instrumentItem");
        String accountType = instrumentItem.getAccountType();
        NUIvmoc.MY3jR mY3jR = NUIvmoc.MY3jR.SAVINGS;
        if (!StringsKt.equals$default(accountType, mY3jR.getType(), false, 2, null) && !StringsKt.equals$default(instrumentItem.getAccountType(), NUIvmoc.MY3jR.CURRENT.getType(), false, 2, null)) {
            if (StringsKt.equals$default(instrumentItem.getAccountType(), NUIvmoc.MY3jR.UPILITE.getType(), false, 2, null)) {
                return VI3TfJlk.N1vNRFSd.eszJ2B0a;
            }
            if (!StringsKt.equals$default(instrumentItem.getAccountType(), NUIvmoc.MY3jR.CREDIT.getType(), false, 2, null)) {
                if (StringsKt.equals(instrumentItem.getPaymentMode(), SDKConstants.KEY_UPI_CIRCLE, true)) {
                    return VI3TfJlk.RFQ3AA8.eszJ2B0a;
                }
                return null;
            }
            String maskedAccountNumber = instrumentItem.getMaskedAccountNumber();
            if (maskedAccountNumber != null && maskedAccountNumber.length() != 0) {
                return new VI3TfJlk.LNd998w(maskedAccountNumber);
            }
            yxejkub("accountNumber.isNullOrEmpty()");
            return null;
        }
        String maskedAccountNumber2 = instrumentItem.getMaskedAccountNumber();
        String strTakeLast = maskedAccountNumber2 != null ? StringsKt.takeLast(maskedAccountNumber2, 4) : null;
        String accountType2 = instrumentItem.getAccountType();
        if (accountType2 == null || !accountType2.equals(mY3jR.getType())) {
            if (strTakeLast == null) {
                strTakeLast = "";
            }
            String ifsc = instrumentItem.getIfsc();
            return new VI3TfJlk.AAnYcst(strTakeLast, ifsc != null ? ifsc : "", PassbookAccountType.CURRENT);
        }
        if (strTakeLast == null) {
            strTakeLast = "";
        }
        String ifsc2 = instrumentItem.getIfsc();
        return new VI3TfJlk.AAnYcst(strTakeLast, ifsc2 != null ? ifsc2 : "", PassbookAccountType.SAVINGS);
    }

    public final String qLLw0g() {
        return (String) ivfTYNl.getValue();
    }

    public final void rJCQt16(Context context, String str, String str2, Bv3FS txnStatus, Hf.RFQ3AA8 offlineEventModel, long j10, If.MY3jR apiEventFlow) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(offlineEventModel, "offlineEventModel");
        Intrinsics.checkNotNullParameter(apiEventFlow, "apiEventFlow");
        if (!uYRSwDm(apiEventFlow)) {
            apiEventFlow.name();
            return;
        }
        JsonObject jsonObjectUYRSwDm = p557s7.XbU7b.eszJ2B0a.uYRSwDm(qLLw0g());
        if (jsonObjectUYRSwDm == null || jsonObjectUYRSwDm.isEmpty() || jsonObjectUYRSwDm.isJsonNull()) {
            jsonObjectUYRSwDm = new JsonObject();
            JsonArray jsonArray = new JsonArray();
            jsonArray.add("1006");
            JsonArray jsonArray2 = new JsonArray();
            jsonArray2.add("401");
            jsonArray2.add("403");
            jsonArray2.add("410");
            jsonObjectUYRSwDm.add("200", jsonArray);
            jsonObjectUYRSwDm.add("Non200", jsonArray2);
        }
        if (zPJpxWz((OfflineEventConfigResponse) new Gson().fromJson((JsonElement) jsonObjectUYRSwDm, OfflineEventConfigResponse.class), str)) {
            return;
        }
        rjljd6i(context, str, str2, txnStatus, offlineEventModel, j10);
    }

    public final void rjljd6i(Context context, String str, String str2, Bv3FS bv3FS, Hf.RFQ3AA8 rfq3aa8, long j10) {
        if (str2 == null || str2.length() == 0) {
            str2 = bv3FS == Bv3FS.SUCCESS ? context.getString(XR9Xco.mt_pps_offline_generic_message_success) : context.getString(XR9Xco.mt_pps_offline_generic_message_failure);
        }
        String str3 = str2;
        Intrinsics.checkNotNull(str3);
        GU39Hcg gU39Hcg = GU39Hcg.eszJ2B0a;
        if (gU39Hcg.ivfTYNl(rfq3aa8, j10, rfq3aa8.getSenderName())) {
            gU39Hcg.dUI84(gU39Hcg.osx7Pl0E(rfq3aa8, j10, rfq3aa8.getSenderName(), bv3FS, str3, uTIfLNK0(str, rfq3aa8.getInstrumentType())));
            return;
        }
        mTWLV(context, "isValidaData:: amount:" + rfq3aa8.getAmount() + ", txnId:" + rfq3aa8.getTxnID() + ", secondPartyName:" + rfq3aa8.getReceiverName() + ", firstPartyName:" + rfq3aa8.getSenderName() + " ,txnTimestamp:" + j10 + "uthInstrumentType:" + rfq3aa8.getInstrumentType());
    }

    public final List uTIfLNK0(String str, VI3TfJlk vI3TfJlk) {
        return vI3TfJlk == null ? CollectionsKt.emptyList() : CollectionsKt.listOf(new UTHInstrument(null, str, vI3TfJlk));
    }

    public final boolean uYRSwDm(If.MY3jR mY3jR) {
        String strZmu1x = UhFXwfhx.pOWyalWZ.q1ORKN().zmu1x();
        mY3jR.name();
        try {
            OfflineDebitApiGtmResponse offlineDebitApiGtmResponse = (OfflineDebitApiGtmResponse) new Gson().fromJson(strZmu1x, OfflineDebitApiGtmResponse.class);
            int i10 = MY3jR.eszJ2B0a[mY3jR.ordinal()];
            if (i10 == 1) {
                return offlineDebitApiGtmResponse.getSendCommonPayEvent();
            }
            if (i10 == 2) {
                return offlineDebitApiGtmResponse.getSendCheckStatusEvent();
            }
            if (i10 == 3) {
                return offlineDebitApiGtmResponse.getSendAppPayEvent();
            }
            if (i10 != 4) {
                return false;
            }
            return offlineDebitApiGtmResponse.getSendCollectAuthEvent();
        } catch (Exception e10) {
            e10.toString();
            return false;
        }
    }

    public final boolean zPJpxWz(OfflineEventConfigResponse offlineEventConfigResponse, String str) {
        List<String> _200;
        List<String> non200 = offlineEventConfigResponse != null ? offlineEventConfigResponse.getNon200() : null;
        List<String> _201 = offlineEventConfigResponse != null ? offlineEventConfigResponse.get_200() : null;
        Objects.toString(non200);
        Objects.toString(_201);
        if (offlineEventConfigResponse != null) {
            try {
                _200 = offlineEventConfigResponse.get_200();
            } catch (Exception e10) {
                ZKBAd.zDWsfFRp(e10);
                return false;
            }
        } else {
            _200 = null;
        }
        List<String> list = _200;
        if (list != null && !list.isEmpty()) {
            List<String> _202 = offlineEventConfigResponse != null ? offlineEventConfigResponse.get_200() : null;
            Intrinsics.checkNotNull(_202);
            Iterator<String> it2 = _202.iterator();
            while (it2.hasNext()) {
                if (StringsKt.equals(it2.next(), str, true)) {
                    return true;
                }
            }
        }
        List<String> non201 = offlineEventConfigResponse != null ? offlineEventConfigResponse.getNon200() : null;
        if (non201 != null && !non201.isEmpty()) {
            List<String> non202 = offlineEventConfigResponse != null ? offlineEventConfigResponse.getNon200() : null;
            Intrinsics.checkNotNull(non202);
            Iterator<String> it3 = non202.iterator();
            while (it3.hasNext()) {
                if (StringsKt.equals(it3.next(), str, true)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public final void yxejkub(String str) {
    }
}
