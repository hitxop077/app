package Zg;

import Hg.CtasMap;
import Hg.HicDZW;
import Hg.SecondPartyInfo;
import Mg.PaymentHistoryTransactionItems;
import com.google.gson.Gson;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.caching.db.uthListing.ROakya;
import net.one97.paytm.passbook.caching.db.uthListing.UthInstrumentEntity;
import net.one97.paytm.passbook.utility.BgOcqi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();

    public final ROakya eszJ2B0a(PaymentHistoryTransactionItems txn) {
        String str;
        String str2;
        String json;
        Intrinsics.checkNotNullParameter(txn, "txn");
        Gson gson = new Gson();
        String json2 = gson.toJson(txn.getSecondPartyInfo(), SecondPartyInfo.class);
        HicDZW firstPartyInfo = txn.getFirstPartyInfo();
        if (firstPartyInfo == null) {
            firstPartyInfo = new HicDZW(null, null, 3, null);
        }
        String json3 = gson.toJson(firstPartyInfo, HicDZW.class);
        try {
            CtasMap ctasMap = txn.getCtasMap();
            if (ctasMap == null || (json = gson.toJson(ctasMap)) == null) {
                json = null;
            }
            str = json;
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
            str = null;
        }
        String txnId = txn.getTxnId();
        String sourceTxnId = txn.getSourceTxnId();
        Long txnDate = txn.getTxnDate();
        long jLongValue = txnDate != null ? txnDate.longValue() : 0L;
        Double amount = txn.getAmount();
        Integer txnIndicator = txn.getTxnIndicator();
        SecondPartyInfo secondPartyInfo = txn.getSecondPartyInfo();
        if (secondPartyInfo != null) {
            String reportedCustId = secondPartyInfo.getReportedCustId();
            if (reportedCustId == null) {
                reportedCustId = secondPartyInfo.getIdentifier();
            }
            str2 = reportedCustId;
        } else {
            str2 = null;
        }
        SecondPartyInfo secondPartyInfo2 = txn.getSecondPartyInfo();
        String countryCode = secondPartyInfo2 != null ? secondPartyInfo2.getCountryCode() : null;
        SecondPartyInfo secondPartyInfo3 = txn.getSecondPartyInfo();
        String mobileNumber = secondPartyInfo3 != null ? secondPartyInfo3.getMobileNumber() : null;
        Integer statusKey = txn.getStatusKey();
        String narration = txn.getNarration();
        String streamSource = txn.getStreamSource();
        Boolean maskAmount = txn.getMaskAmount();
        Long docUpdatedDate = txn.getDocUpdatedDate();
        String txnActionLabel = txn.getTxnActionLabel();
        Integer txnCategory = txn.getTxnCategory();
        String json4 = gson.toJson(UthInstrumentEntity.INSTANCE.eszJ2B0a(txn.getUserInstrumentInfo(), txn.getSourceTxnId()));
        int txnMode = txn.getTxnMode();
        String transactionInstrument = txn.getTransactionInstrument();
        String message = txn.getMessage();
        if (message == null) {
            message = "";
        }
        String str3 = message;
        int dedupeCategory = txn.getDedupeCategory();
        Integer localTxnValidity = txn.getLocalTxnValidity();
        String verticalID = txn.getVerticalID();
        if (verticalID == null) {
            verticalID = BgOcqi.eszJ2B0a.ivfTYNl().name();
        }
        String str4 = verticalID;
        Integer instrumentResId = txn.getInstrumentResId();
        String metaData = txn.getMetaData();
        ArrayList<String> searchableString = txn.getSearchableString();
        String strJoinToString$default = searchableString != null ? CollectionsKt.joinToString$default(searchableString, ",", null, null, 0, null, null, 62, null) : null;
        String txnTag = txn.getTxnTag();
        Boolean boolIsHiddenTxn = txn.isHiddenTxn();
        boolean zBooleanValue = boolIsHiddenTxn != null ? boolIsHiddenTxn.booleanValue() : false;
        String remarks = txn.getRemarks();
        String errorCode = txn.getErrorCode();
        String repeatPaymentUrl = txn.getRepeatPaymentUrl();
        Integer txnType = txn.getTxnType();
        Boolean boolIsSelfTransfer = txn.isSelfTransfer();
        return new ROakya(txnId, sourceTxnId, amount, txnIndicator, str2, countryCode, mobileNumber, json2, statusKey, narration, streamSource, txnCategory, maskAmount, docUpdatedDate, jLongValue, str, txnActionLabel, json4, strJoinToString$default, txnTag, Boolean.valueOf(zBooleanValue), remarks, errorCode, repeatPaymentUrl, txnType, Boolean.valueOf(boolIsSelfTransfer != null ? boolIsSelfTransfer.booleanValue() : false), txnMode, dedupeCategory, localTxnValidity, transactionInstrument, json3, str3, str4, metaData, instrumentResId, null, null, null, null, null, null, null, null, null, null, 0, 8184, null);
    }
}
