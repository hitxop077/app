package p199gf;

import Mj.UpiCredsAllowed;
import Mj.UpiLrnDetails;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.pluginupi.common.utils.NUIvmoc;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.upi.transaction.common.models.InstrumentConditions;
import net.one97.paytm.upi.transaction.common.models.InstrumentConditionsMeta;
import net.one97.paytm.upi.transaction.common.models.InstrumentMetaDetails;
import net.one97.paytm.upi.transaction.common.models.payment.InstrumentData;
import net.one97.paytm.upi.transaction.common.models.payment.MTCredsAllowed;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentData;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentInstrumentItem;
import net.one97.paytm.upi.transaction.common.models.payment.ReceiverData;
import net.one97.paytm.upi.transaction.common.models.payment.collectpayment.CollectPaymentModelClass;
import p078cf.GU39Hcg;
import p138ef.LNd998w;
import p604to.MY3jR;
import p604to.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();

    public final InstrumentConditionsMeta aXYSYCVY(double d10, ArrayList arrayList, LNd998w lNd998w) {
        Iterator it2 = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            InstrumentConditions instrumentConditions = (InstrumentConditions) next;
            if (UpiUtilsKT.eszJ2B0a.oZ7qYn(instrumentConditions.getMeta().getVpaId(), instrumentConditions.getMeta().getPspName(), instrumentConditions.getMeta().getAccRefId()) && GU39Hcg.eszJ2B0a.rJCQt16(d10, instrumentConditions.getValue(), instrumentConditions.getOp())) {
                eLbhX59K(lNd998w, d10, instrumentConditions);
                return instrumentConditions.getMeta();
            }
        }
        return null;
    }

    public final void eLbhX59K(LNd998w lNd998w, double d10, InstrumentConditions instrumentConditions) {
        List listSplit$default;
        String str;
        if (lNd998w == null) {
            return;
        }
        List listSplit$default2 = StringsKt.split$default((CharSequence) instrumentConditions.getValue(), new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default2, 10));
        Iterator it2 = listSplit$default2.iterator();
        while (it2.hasNext()) {
            arrayList.add(StringsKt.toDoubleOrNull((String) it2.next()));
        }
        Double d11 = (Double) CollectionsKt.getOrNull(arrayList, 0);
        Double d12 = (Double) CollectionsKt.getOrNull(arrayList, 1);
        String vpaId = instrumentConditions.getMeta().getVpaId();
        if (vpaId == null || (listSplit$default = StringsKt.split$default((CharSequence) vpaId, new String[]{"@"}, false, 0, 6, (Object) null)) == null || (str = (String) CollectionsKt.getOrNull(listSplit$default, 1)) == null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder(instrumentConditions.getOp());
        if (d11 != null) {
            sb2.append("_" + d11);
        }
        if (d12 != null && Intrinsics.areEqual(instrumentConditions.getOp(), "BETWEEN")) {
            sb2.append("_" + d12);
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        lNd998w.zPJpxWz(String.valueOf(d10), str, string);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00e0 A[PHI: r5
  0x00e0: PHI (r5v31 java.lang.String) = (r5v9 java.lang.String), (r5v32 java.lang.String) binds: [B:62:0x00f4, B:53:0x00dd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:68:0x0100 A[PHI: r5
  0x0100: PHI (r5v29 java.lang.String) = (r5v14 java.lang.String), (r5v30 java.lang.String) binds: [B:75:0x0114, B:66:0x00fd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:81:0x0120 A[PHI: r5
  0x0120: PHI (r5v27 java.lang.String) = (r5v19 java.lang.String), (r5v28 java.lang.String) binds: [B:88:0x0134, B:79:0x011d] A[DONT_GENERATE, DONT_INLINE]] */
    public final MY3jR eszJ2B0a(PaymentBaseClass paymentBaseClass, double d10, LNd998w lNd998w) {
        PaymentInstrumentItem selectedSenderInstrument;
        String vpaId;
        String string;
        String lowerCase;
        List listEmptyList;
        String strDUI84;
        String str;
        String name;
        String accRefId;
        String str2;
        PaymentInstrumentItem selectedSenderInstrument2;
        String pspName;
        String str3;
        PaymentInstrumentItem selectedSenderInstrument3;
        Double d11;
        PaymentInstrumentItem selectedSenderInstrument4;
        String paymentItemIdentifier;
        PaymentInstrumentItem selectedSenderInstrument5;
        InstrumentMetaDetails metaDetails;
        PaymentInstrumentItem selectedSenderInstrument6;
        PaymentInstrumentItem selectedSenderInstrument7;
        PaymentInstrumentItem selectedSenderInstrument8;
        JsonObject metaDataJson;
        String strEszJ2B0a;
        PaymentInstrumentItem selectedSenderInstrument9;
        String vpaId2;
        String txnId;
        String receiverVPA;
        PaymentInstrumentItem selectedSenderInstrument10;
        ArrayList<InstrumentConditions> instrumentConditions;
        PaymentInstrumentItem selectedSenderInstrument11;
        ArrayList<MTCredsAllowed> credsAllowed;
        Intrinsics.checkNotNullParameter(paymentBaseClass, "paymentBaseClass");
        String bioAuthRef = null;
        if (paymentBaseClass instanceof CollectPaymentModelClass) {
            InstrumentData instrumentData = paymentBaseClass.getInstrumentData();
            if (instrumentData != null) {
                lowerCase = instrumentData.getSenderVPA();
            } else {
                lowerCase = null;
            }
        } else {
            InstrumentData instrumentData2 = paymentBaseClass.getInstrumentData();
            if (instrumentData2 == null || (selectedSenderInstrument = instrumentData2.getSelectedSenderInstrument()) == null || (vpaId = selectedSenderInstrument.getVpaId()) == null || (string = vpaId.toString()) == null) {
                lowerCase = null;
            } else {
                lowerCase = string.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            }
        }
        InstrumentData instrumentData3 = paymentBaseClass.getInstrumentData();
        if (instrumentData3 == null || (selectedSenderInstrument11 = instrumentData3.getSelectedSenderInstrument()) == null || (credsAllowed = selectedSenderInstrument11.getCredsAllowed()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(credsAllowed, 10));
            for (MTCredsAllowed mTCredsAllowed : credsAllowed) {
                listEmptyList.add(new UpiCredsAllowed(mTCredsAllowed.getCredsAllowedType(), mTCredsAllowed.getCredsAllowedSubType(), mTCredsAllowed.getCredsAllowedDType(), mTCredsAllowed.getCredsAllowedDLength(), null, 16, null));
            }
        }
        ArrayList<UpiCredsAllowed> arrayList = new ArrayList<>((Collection<? extends UpiCredsAllowed>) listEmptyList);
        InstrumentData instrumentData4 = paymentBaseClass.getInstrumentData();
        InstrumentConditionsMeta instrumentConditionsMetaAXYSYCVY = (instrumentData4 == null || (selectedSenderInstrument10 = instrumentData4.getSelectedSenderInstrument()) == null || (instrumentConditions = selectedSenderInstrument10.getInstrumentConditions()) == null) ? null : eszJ2B0a.aXYSYCVY(d10, instrumentConditions, lNd998w);
        InstrumentData instrumentData5 = paymentBaseClass.getInstrumentData();
        String str4 = (instrumentData5 == null || (receiverVPA = instrumentData5.getReceiverVPA()) == null) ? "" : receiverVPA;
        PaymentData paymentData = paymentBaseClass.getPaymentData();
        String str5 = (paymentData == null || (txnId = paymentData.getTxnId()) == null) ? "" : txnId;
        ReceiverData receiverData = paymentBaseClass.getReceiverData();
        if (receiverData == null || (strDUI84 = receiverData.getUserVerifiedName()) == null) {
            ReceiverData receiverData2 = paymentBaseClass.getReceiverData();
            strDUI84 = (receiverData2 == null || (name = receiverData2.getName()) == null) ? null : ZKBAd.dUI84(name);
            if (strDUI84 == null) {
                str = "";
            } else {
                str = strDUI84;
            }
        } else {
            str = strDUI84;
        }
        if (instrumentConditionsMetaAXYSYCVY == null || (accRefId = instrumentConditionsMetaAXYSYCVY.getAccRefId()) == null) {
            InstrumentData instrumentData6 = paymentBaseClass.getInstrumentData();
            accRefId = (instrumentData6 == null || (selectedSenderInstrument2 = instrumentData6.getSelectedSenderInstrument()) == null) ? null : selectedSenderInstrument2.getAccRefId();
            if (accRefId == null) {
                str2 = "";
            } else {
                str2 = accRefId;
            }
        } else {
            str2 = accRefId;
        }
        if (instrumentConditionsMetaAXYSYCVY == null || (pspName = instrumentConditionsMetaAXYSYCVY.getPspName()) == null) {
            InstrumentData instrumentData7 = paymentBaseClass.getInstrumentData();
            pspName = (instrumentData7 == null || (selectedSenderInstrument3 = instrumentData7.getSelectedSenderInstrument()) == null) ? null : selectedSenderInstrument3.getPspName();
            if (pspName == null) {
                str3 = "";
            } else {
                str3 = pspName;
            }
        } else {
            str3 = pspName;
        }
        String str6 = (instrumentConditionsMetaAXYSYCVY == null || (vpaId2 = instrumentConditionsMetaAXYSYCVY.getVpaId()) == null) ? lowerCase == null ? "" : lowerCase : vpaId2;
        NUIvmoc nUIvmoc = paymentBaseClass instanceof CollectPaymentModelClass ? NUIvmoc.Collect : NUIvmoc.Pay;
        UpiLrnDetails upiLrnDetails = new UpiLrnDetails(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
        upiLrnDetails.setUpiCredsAllowed(arrayList);
        InstrumentData instrumentData8 = paymentBaseClass.getInstrumentData();
        upiLrnDetails.setLrn((instrumentData8 == null || (selectedSenderInstrument9 = instrumentData8.getSelectedSenderInstrument()) == null) ? null : selectedSenderInstrument9.getLrn());
        upiLrnDetails.setAccRefId(str2);
        upiLrnDetails.setVpa(str6);
        InstrumentData instrumentData9 = paymentBaseClass.getInstrumentData();
        if (instrumentData9 == null || (selectedSenderInstrument8 = instrumentData9.getSelectedSenderInstrument()) == null || (metaDataJson = selectedSenderInstrument8.getMetaDataJson()) == null || (strEszJ2B0a = MY3jR.eszJ2B0a(metaDataJson, Hj.NUIvmoc.eszJ2B0a.n84TFkA9(), null)) == null || (upiBioAuthMax = StringsKt.toDoubleOrNull(strEszJ2B0a)) == null) {
            InstrumentData instrumentData10 = paymentBaseClass.getInstrumentData();
            if (instrumentData10 == null || (selectedSenderInstrument4 = instrumentData10.getSelectedSenderInstrument()) == null || (paymentItemIdentifier = selectedSenderInstrument4.getPaymentItemIdentifier()) == null) {
                d11 = null;
            } else {
                RFQ3AA8 rfq3aa8JAM6dcNA = paymentBaseClass.jAM6dcNA(paymentItemIdentifier);
                Double upiBioAuthMax = rfq3aa8JAM6dcNA != null ? rfq3aa8JAM6dcNA.getUpiBioAuthMax() : null;
                d11 = upiBioAuthMax;
            }
        } else {
            d11 = upiBioAuthMax;
        }
        InstrumentData instrumentData11 = paymentBaseClass.getInstrumentData();
        String bioAuthRef2 = (instrumentData11 == null || (selectedSenderInstrument7 = instrumentData11.getSelectedSenderInstrument()) == null) ? null : selectedSenderInstrument7.getBioAuthRef();
        InstrumentData instrumentData12 = paymentBaseClass.getInstrumentData();
        if (!Intrinsics.areEqual((instrumentData12 == null || (selectedSenderInstrument6 = instrumentData12.getSelectedSenderInstrument()) == null) ? null : selectedSenderInstrument6.getPaymentMode(), "UPI_LITE") && lNd998w != null) {
            boolean z10 = bioAuthRef2 != null;
            InstrumentData instrumentData13 = paymentBaseClass.getInstrumentData();
            if (instrumentData13 != null && (selectedSenderInstrument5 = instrumentData13.getSelectedSenderInstrument()) != null && (metaDetails = selectedSenderInstrument5.getMetaDetails()) != null) {
                bioAuthRef = metaDetails.getBioAuthRef();
            }
            lNd998w.ivfTYNl(z10, !Intrinsics.areEqual(bioAuthRef2, bioAuthRef));
        }
        return new MY3jR(upiLrnDetails, str6, str3, str2, str4, str5, str, instrumentConditionsMetaAXYSYCVY, nUIvmoc, d11, bioAuthRef2);
    }
}
