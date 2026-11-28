package p078cf;

import Ac.RFQ3AA8;
import Mj.UpiCredsAllowed;
import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.moneytransfer.XR9Xco;
import net.one97.paytm.moneytransfer.base.helper.SvaBAkIt;
import net.one97.paytm.moneytransfer.base.helper.UhFXwfhx;
import net.one97.paytm.moneytransfer.eas.combination.PCRepository;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.model.LksRT6;
import net.one97.paytm.pluginupi.common.model.transaction.CredsAllowed;
import net.one97.paytm.pluginupi.common.model.transaction.DestinationPayment;
import net.one97.paytm.pluginupi.common.model.transaction.ExtraDataPlugin;
import net.one97.paytm.pluginupi.common.model.transaction.InstrumentDetailsDTO;
import net.one97.paytm.pluginupi.common.model.transaction.Limits;
import net.one97.paytm.pluginupi.common.model.transaction.MetaDetails;
import net.one97.paytm.pluginupi.common.model.transaction.PaymentCombinationAPIResponse;
import net.one97.paytm.pluginupi.common.model.transaction.ReceiverInfo;
import net.one97.paytm.pluginupi.common.model.transaction.SenderInfo;
import net.one97.paytm.pluginupi.common.model.transaction.SourcePayment;
import net.one97.paytm.pluginupi.common.model.transaction.SubHeaderDTO;
import net.one97.paytm.pluginupi.common.model.transaction.TransactionMatrixNode;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.upi.transaction.common.models.payment.InstrumentData;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentData;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentInstrumentItem;
import net.one97.paytm.upi.transaction.common.models.payment.ReceiverData;
import net.one97.paytm.upi.transaction.common.models.payment.intentpayment.IntentPaymentModelClass;
import p497q7.SFMiYa;
import p604to.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class XbU7b {
    public static final XbU7b eszJ2B0a = new XbU7b();

    public static final ArrayList q1ORKN(Function2 function2, Object obj, Object obj2) {
        return (ArrayList) function2.invoke(obj, obj2);
    }

    public static final ArrayList qLLw0g(List list, String str, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        if (arrayList == null || arrayList.isEmpty()) {
            return CollectionsKt.arrayListOf("S" + list.size());
        }
        arrayList.add("S" + list.size());
        return arrayList;
    }

    public static final ArrayList rjljd6i(int i10, String str, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        if (arrayList == null || arrayList.isEmpty()) {
            return CollectionsKt.arrayListOf("S" + (i10 + 1));
        }
        arrayList.add("S" + (i10 + 1));
        return arrayList;
    }

    public static final ArrayList zPJpxWz(Function2 function2, Object obj, Object obj2) {
        return (ArrayList) function2.invoke(obj, obj2);
    }

    public final IntentPaymentModelClass dUI84(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        IntentPaymentModelClass intentPaymentModelClass = new IntentPaymentModelClass();
        intentPaymentModelClass.oqgjooY(new ReceiverData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 67108863, null));
        ReceiverData receiverData = intentPaymentModelClass.getReceiverData();
        if (receiverData != null) {
            receiverData.wtGiK9b(bundle.getString("username"));
        }
        ReceiverData receiverData2 = intentPaymentModelClass.getReceiverData();
        if (receiverData2 != null) {
            receiverData2.eImdmIyv(bundle.getString(SFMiYa.KEY_PICTURE));
        }
        ReceiverData receiverData3 = intentPaymentModelClass.getReceiverData();
        if (receiverData3 != null) {
            receiverData3.rtsRj(bundle.getString("bankname"));
        }
        intentPaymentModelClass.bzHsCEa(new PaymentData(null, null, null, null, null, null, null, null, null, null, null, 0L, 0L, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, 134217727, null));
        PaymentData paymentData = intentPaymentModelClass.getPaymentData();
        if (paymentData != null) {
            paymentData.nyeBEo(bundle.getString("amount"));
        }
        PaymentData paymentData2 = intentPaymentModelClass.getPaymentData();
        if (paymentData2 != null) {
            paymentData2.rrOpSI(bundle.getString(SFMiYa.TYPE_DIGITAL_GOLD_KEY_TXN_ID));
        }
        PaymentData paymentData3 = intentPaymentModelClass.getPaymentData();
        if (paymentData3 != null) {
            paymentData3.f4bPf(bundle.getString("extra_key_mcc"));
        }
        PaymentData paymentData4 = intentPaymentModelClass.getPaymentData();
        if (paymentData4 != null) {
            paymentData4.myMyVU(bundle.getString("extra_key_comments"));
        }
        intentPaymentModelClass.yiLiUsMh(new InstrumentData(null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, 32767, null));
        String string = bundle.getString("extra_key_ref_id");
        if (string == null) {
            string = "";
        }
        intentPaymentModelClass.kuaYnerb(string);
        InstrumentData instrumentData = intentPaymentModelClass.getInstrumentData();
        if (instrumentData != null) {
            instrumentData.nyeBEo(bundle.getString("ifsc"));
        }
        String string2 = bundle.getString("vpa", null);
        if (string2 != null) {
            if (StringsKt.contains$default((CharSequence) string2, (CharSequence) "@", false, 2, (Object) null)) {
                InstrumentData instrumentData2 = intentPaymentModelClass.getInstrumentData();
                if (instrumentData2 != null) {
                    instrumentData2.gA0EO(string2);
                }
            } else {
                InstrumentData instrumentData3 = intentPaymentModelClass.getInstrumentData();
                if (instrumentData3 != null) {
                    instrumentData3.c1pvtY(string2);
                }
            }
        }
        InstrumentData instrumentData4 = intentPaymentModelClass.getInstrumentData();
        if (instrumentData4 != null) {
            instrumentData4.ceTXybVl(bundle.getString(ScanNPayPaymentsConstants.EXTRA_PAYER_VPA));
        }
        return intentPaymentModelClass;
    }

    public final InstrumentDetailsDTO ivfTYNl(Context context, net.one97.paytm.moneytransfer.eas.model.XbU7b xbU7b, String str) {
        String title = xbU7b.getTitle();
        if (title == null || StringsKt.isBlank(title)) {
            title = null;
        }
        if (str == null) {
            str = "";
        }
        return new InstrumentDetailsDTO(title == null ? str : title, null, title == null ? str : title, null, null, osx7Pl0E(context, xbU7b.getAccountType(), xbU7b.getPaymentMode().name(), xbU7b.getDisplayAccountNumber()), 26, null);
    }

    /* JADX WARN: Code duplicated, block: B:151:0x0329  */
    public final PaymentCombinationAPIResponse oZ7qYn(Context context, List sourcePaymentInstrumentList, PaymentBaseClass oldPaymentBaseClass, SourcePayment sourcePayment, boolean z10) {
        String receiverIfsc;
        String bankName;
        Object obj;
        ExtraDataPlugin extraDataPlugin;
        String strValueOf;
        ArrayList arrayList;
        String str;
        String str2;
        double dGWHlGdCk;
        Double doubleOrNull;
        Double doubleOrNull2;
        String split;
        List listSplit$default;
        Map destinationInstruments;
        Collection collectionValues;
        PaymentInstrumentItem paymentInstrumentItem;
        Map destinationInstruments2;
        Collection collectionValues2;
        PaymentInstrumentItem paymentInstrumentItem2;
        InstrumentData instrumentData;
        InstrumentData instrumentData2;
        Map destinationInstruments3;
        Collection collectionValues3;
        Context context2 = context;
        Intrinsics.checkNotNullParameter(context2, "context");
        Intrinsics.checkNotNullParameter(sourcePaymentInstrumentList, "sourcePaymentInstrumentList");
        Intrinsics.checkNotNullParameter(oldPaymentBaseClass, "oldPaymentBaseClass");
        InstrumentData instrumentData3 = oldPaymentBaseClass.getInstrumentData();
        String receiverVPA = instrumentData3 != null ? instrumentData3.getReceiverVPA() : null;
        InstrumentData instrumentData4 = oldPaymentBaseClass.getInstrumentData();
        String receiverAccountNumber = instrumentData4 != null ? instrumentData4.getReceiverAccountNumber() : null;
        InstrumentData instrumentData5 = oldPaymentBaseClass.getInstrumentData();
        if (instrumentData5 == null || (receiverIfsc = instrumentData5.getReceiverIfsc()) == null) {
            receiverIfsc = "";
        }
        String str3 = receiverIfsc;
        InstrumentData instrumentData6 = oldPaymentBaseClass.getInstrumentData();
        if (instrumentData6 == null || (bankName = instrumentData6.getReceiverBankName()) == null) {
            ExtraDataPlugin extraDataPlugin2 = oldPaymentBaseClass.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
            bankName = extraDataPlugin2 != null ? extraDataPlugin2.getBankName() : null;
        }
        String strMK94T = ZTkvew3.mK94T(SvaBAkIt.aXYSYCVY.eLbhX59K().getApplicationContext(), bankName, ZTkvew3.wZvYQ(receiverAccountNumber), ZTkvew3.MY3jR.BANK_ACC_NO);
        ReceiverData receiverData = oldPaymentBaseClass.getReceiverData();
        String name = receiverData != null ? receiverData.getName() : null;
        boolean z11 = receiverVPA == null || StringsKt.isBlank(receiverVPA);
        PaymentInstrumentItem paymentInstrumentItem3 = (!oldPaymentBaseClass.ceTXybVl() || (instrumentData2 = oldPaymentBaseClass.getInstrumentData()) == null || (destinationInstruments3 = instrumentData2.getDestinationInstruments()) == null || (collectionValues3 = destinationInstruments3.values()) == null) ? null : (PaymentInstrumentItem) CollectionsKt.firstOrNull(collectionValues3);
        String str4 = !z11 ? null : receiverAccountNumber;
        String str5 = (z11 || paymentInstrumentItem3 != null || ((instrumentData = oldPaymentBaseClass.getInstrumentData()) != null && instrumentData.oyaOvpOs())) ? null : receiverVPA;
        InstrumentData instrumentData7 = oldPaymentBaseClass.getInstrumentData();
        String pspName = (instrumentData7 == null || (destinationInstruments2 = instrumentData7.getDestinationInstruments()) == null || (collectionValues2 = destinationInstruments2.values()) == null || (paymentInstrumentItem2 = (PaymentInstrumentItem) CollectionsKt.firstOrNull(collectionValues2)) == null) ? null : paymentInstrumentItem2.getPspName();
        InstrumentData instrumentData8 = oldPaymentBaseClass.getInstrumentData();
        String bankLogoUrl = (instrumentData8 == null || (destinationInstruments = instrumentData8.getDestinationInstruments()) == null || (collectionValues = destinationInstruments.values()) == null || (paymentInstrumentItem = (PaymentInstrumentItem) CollectionsKt.firstOrNull(collectionValues)) == null) ? null : paymentInstrumentItem.getBankLogoUrl();
        if (z11) {
            receiverVPA = null;
        }
        String str6 = receiverVPA;
        int i10 = 0;
        DestinationPayment destinationPayment = new DestinationPayment(null, null, str5, str4, str3, null, bankName, "UPI", null, pspName, str6, z11 ? new InstrumentDetailsDTO(strMK94T, null, strMK94T, null, null, null, 58, null) : paymentInstrumentItem3 != null ? new InstrumentDetailsDTO(paymentInstrumentItem3.getHeading(), null, paymentInstrumentItem3.getTitle(), null, null, null, 58, null) : null, null, "D1", null, bankLogoUrl, null, null, 86307, null);
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        final ArrayList arrayList2 = new ArrayList();
        boolean z12 = oldPaymentBaseClass instanceof IntentPaymentModelClass;
        IntentPaymentModelClass intentPaymentModelClass = z12 ? (IntentPaymentModelClass) oldPaymentBaseClass : null;
        if (intentPaymentModelClass == null || (split = intentPaymentModelClass.getSplit()) == null || (listSplit$default = StringsKt.split$default((CharSequence) split, new String[]{"|"}, false, 0, 6, (Object) null)) == null) {
            obj = null;
        } else {
            Iterator it2 = listSplit$default.iterator();
            obj = null;
            while (it2.hasNext()) {
                List listSplit$default2 = StringsKt.split$default((CharSequence) it2.next(), new String[]{SFMiYa.COLON}, false, 0, 6, (Object) null);
                if (Intrinsics.areEqual(listSplit$default2.get(i10), "CCONFEE")) {
                    obj = listSplit$default2.get(1);
                }
                i10 = 0;
            }
            Unit unit = Unit.INSTANCE;
        }
        Iterator it3 = sourcePaymentInstrumentList.iterator();
        final int i11 = 0;
        while (it3.hasNext()) {
            Object next = it3.next();
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            net.one97.paytm.moneytransfer.eas.model.XbU7b xbU7b = (net.one97.paytm.moneytransfer.eas.model.XbU7b) next;
            Iterator it4 = it3;
            String bank = xbU7b.getBank();
            ArrayList<UpiCredsAllowed> upiCredsAllowed = xbU7b.getUpiCredsAllowed();
            String str7 = receiverAccountNumber;
            if (upiCredsAllowed != null) {
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(upiCredsAllowed, 10));
                for (Iterator it5 = upiCredsAllowed.iterator(); it5.hasNext(); it5 = it5) {
                    UpiCredsAllowed upiCredsAllowed2 = (UpiCredsAllowed) it5.next();
                    CredsAllowed credsAllowed = new CredsAllowed(null, null, null, null, null, 31, null);
                    credsAllowed.setCredsAllowedDLength(upiCredsAllowed2.getCredsAllowedDLength());
                    credsAllowed.setCredsAllowedDType(upiCredsAllowed2.getCredsAllowedDType());
                    credsAllowed.setCredsAllowedSubType(upiCredsAllowed2.getCredsAllowedSubtype());
                    credsAllowed.setCredsAllowedType(upiCredsAllowed2.getCredsAllowedType());
                    arrayList3.add(credsAllowed);
                }
                arrayList = new ArrayList(arrayList3);
            } else {
                arrayList = null;
            }
            boolean zEquals = xbU7b.getPaymentMode().name().equals(SDKConstants.KEY_UPI_CIRCLE);
            String accountType = xbU7b.getAccountType();
            String str8 = (((accountType == null || !StringsKt.equals(accountType, "CREDIT", true)) && !Intrinsics.areEqual(Boolean.TRUE, xbU7b.isUpiCreditLine())) || !xbU7b.isLoading()) ? "UPI" : "CC_SHIMMER";
            String vpa = zEquals ? xbU7b.getVpa() : xbU7b.getPrefferedVpa();
            String maskedAccountNumber = xbU7b.getMaskedAccountNumber();
            String prefferedAccRefId = xbU7b.getPrefferedAccRefId();
            String ifsc = xbU7b.getIfsc();
            String pspName2 = xbU7b.getPspName();
            String accountType2 = xbU7b.getAccountType();
            String mpinSet = xbU7b.getMpinSet();
            String strName = zEquals ? SDKConstants.KEY_UPI_CIRCLE : xbU7b.getPaymentMode().name();
            InstrumentDetailsDTO instrumentDetailsDTOIvfTYNl = eszJ2B0a.ivfTYNl(context2, xbU7b, bank);
            Boolean boolIsUpiCreditLine = xbU7b.isUpiCreditLine();
            String lrn = xbU7b.getLrn();
            UhFXwfhx.MY3jR mY3jR = UhFXwfhx.pOWyalWZ;
            if (mY3jR.q1ORKN().gTWZq6s()) {
                String accountType3 = xbU7b.getAccountType();
                if (accountType3 == null || true != StringsKt.equals(accountType3, "CREDIT", true)) {
                    String accountType4 = xbU7b.getAccountType();
                    if (accountType4 != null) {
                        str = bank;
                        if (true == StringsKt.equals(accountType4, "CREDITLINE", true)) {
                        }
                    } else {
                        str = bank;
                    }
                } else {
                    str = bank;
                }
                str2 = z12 ? (String) obj : null;
            } else {
                str = bank;
            }
            String bioAuthRef = mY3jR.q1ORKN().dq5uT66() ? xbU7b.getBioAuthRef() : null;
            String primaryVpaId = xbU7b.getPrimaryVpaId();
            Integer circleId = xbU7b.getCircleId();
            Integer circleLimit = xbU7b.getCircleLimit();
            String purposeCode = xbU7b.getPurposeCode();
            String umn = xbU7b.getUmn();
            Boolean boolIsPostpaidUser = xbU7b.isPostpaidUser();
            Boolean bool = Boolean.TRUE;
            Boolean bool2 = Intrinsics.areEqual(boolIsPostpaidUser, bool) ? bool : null;
            String accountType5 = xbU7b.getAccountType();
            arrayList2.add(new SourcePayment(null, vpa, null, maskedAccountNumber, prefferedAccRefId, pspName2, ifsc, str, str8, null, accountType2, null, null, "ENABLED", mpinSet, null, null, xbU7b.getBalance(), strName, null, instrumentDetailsDTOIvfTYNl, null, "S" + i12, new MetaDetails(lrn, null, null, boolIsUpiCreditLine, null, null, null, str2, bool2, bioAuthRef, null, null, null, primaryVpaId, circleId, null, null, circleLimit, purposeCode, umn, (accountType5 == null || !StringsKt.equals(accountType5, "CREDIT", true)) ? null : xbU7b.getBin(), 105590, null), xbU7b.getLogoUrl(), arrayList, null, Integer.valueOf(i11), null, null, null, 1948883460, null));
            String destinationPaymentIdentifier = destinationPayment.getDestinationPaymentIdentifier();
            Intrinsics.checkNotNull(destinationPaymentIdentifier);
            map.put("S" + i12, CollectionsKt.arrayListOf(destinationPaymentIdentifier));
            String str9 = "S" + i12;
            String destinationPaymentIdentifier2 = destinationPayment.getDestinationPaymentIdentifier();
            Intrinsics.checkNotNull(destinationPaymentIdentifier2);
            if (xbU7b.getPaymentMode() == LksRT6.MY3jR.UPI_LITE) {
                String perTxnLimit = xbU7b.getPerTxnLimit();
                dGWHlGdCk = (perTxnLimit == null || (doubleOrNull2 = StringsKt.toDoubleOrNull(perTxnLimit)) == null) ? ZTkvew3.aNB31q(context) : doubleOrNull2.doubleValue();
            } else if (zEquals) {
                String perTxnLimit2 = xbU7b.getPerTxnLimit();
                dGWHlGdCk = (perTxnLimit2 == null || (doubleOrNull = StringsKt.toDoubleOrNull(perTxnLimit2)) == null) ? ZTkvew3.ydGaB1bU(context) : doubleOrNull.doubleValue();
            } else {
                dGWHlGdCk = z10 ? mY3jR.q1ORKN().gWHlGdCk() : ZTkvew3.jdF33N(context);
            }
            Double dValueOf = Double.valueOf(dGWHlGdCk);
            String bioAuthLimit = xbU7b.getBioAuthLimit();
            map2.put(str9, CollectionsKt.arrayListOf(new TransactionMatrixNode(destinationPaymentIdentifier2, null, new Limits(null, null, dValueOf, null, null, null, bioAuthLimit != null ? StringsKt.toDoubleOrNull(bioAuthLimit) : null, 59, null), null, null, 26, null)));
            String destinationPaymentIdentifier3 = destinationPayment.getDestinationPaymentIdentifier();
            Intrinsics.checkNotNull(destinationPaymentIdentifier3);
            final Function2 function2 = new Function2() { // from class: cf.AAnYcst
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return XbU7b.rjljd6i(i11, (String) obj2, (ArrayList) obj3);
                }
            };
            map.compute(destinationPaymentIdentifier3, new BiFunction() { // from class: cf.RFQ3AA8
                @Override // java.util.function.BiFunction
                public final Object apply(Object obj2, Object obj3) {
                    return XbU7b.zPJpxWz(function2, obj2, obj3);
                }
            });
            context2 = context;
            it3 = it4;
            i11 = i12;
            receiverAccountNumber = str7;
            z12 = z12;
        }
        String str10 = receiverAccountNumber;
        if (sourcePayment != null) {
            sourcePayment.setSourcePaymentIdentifier("S" + (arrayList2.size() + 1));
            arrayList2.add(sourcePayment);
        }
        String destinationPaymentIdentifier4 = destinationPayment.getDestinationPaymentIdentifier();
        Intrinsics.checkNotNull(destinationPaymentIdentifier4);
        final Function2 function3 = new Function2() { // from class: cf.LNd998w
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                return XbU7b.qLLw0g(arrayList2, (String) obj2, (ArrayList) obj3);
            }
        };
        map.compute(destinationPaymentIdentifier4, new BiFunction() { // from class: cf.N1vNRFSd
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj2, Object obj3) {
                return XbU7b.q1ORKN(function3, obj2, obj3);
            }
        });
        ExtraDataPlugin extraDataPlugin3 = oldPaymentBaseClass.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
        if (extraDataPlugin3 != null) {
            extraDataPlugin3.setVpa(null);
            extraDataPlugin = extraDataPlugin3;
        } else {
            extraDataPlugin = null;
        }
        InstrumentData instrumentData9 = oldPaymentBaseClass.getInstrumentData();
        String receiverCustId = instrumentData9 != null ? instrumentData9.getReceiverCustId() : null;
        String str11 = !z11 ? null : str10;
        String str12 = !z11 ? null : str3;
        InstrumentData instrumentData10 = oldPaymentBaseClass.getInstrumentData();
        String receiverMid = instrumentData10 != null ? instrumentData10.getReceiverMid() : null;
        if (z10) {
            strValueOf = String.valueOf(UhFXwfhx.pOWyalWZ.q1ORKN().gWHlGdCk());
        } else {
            ReceiverData receiverData2 = oldPaymentBaseClass.getReceiverData();
            if (receiverData2 == null || (strValueOf = receiverData2.getReceiverMaxLimit()) == null) {
                strValueOf = String.valueOf(ZTkvew3.jdF33N(context));
            }
        }
        String str13 = name;
        ReceiverInfo receiverInfo = new ReceiverInfo(str13, null, null, null, str11, str12, receiverCustId, null, null, null, null, str13, null, null, strValueOf, null, null, null, receiverMid, null, 767886, null);
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair("combinationRequestId", PCRepository.eszJ2B0a.c1pvtY()), new Pair("fallback", "true"));
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(destinationPayment);
        return new PaymentCombinationAPIResponse(new SenderInfo(null, null, null, null, null, null, null, null, Boolean.valueOf(oldPaymentBaseClass.ceTXybVl()), null, null, 1791, null), null, receiverInfo, null, null, null, null, null, null, null, null, "SUCCESS", null, null, null, null, extraDataPlugin, null, arrayList2, arrayList4, map, map2, mapHashMapOf, null, null, null, null, false, null, 528676858, null);
    }

    public final SubHeaderDTO osx7Pl0E(Context context, String str, String str2, String str3) {
        int i10;
        String strRemovePrefix = StringsKt.removePrefix(uYRSwDm(str3), (CharSequence) RFQ3AA8.GTM_CONSTANTS_SEPERATER);
        if (strRemovePrefix.length() != 0 && str != null && !StringsKt.isBlank(str) && !CollectionsKt.contains(CollectionsKt.listOf((Object[]) new String[]{"UPI_LITE", SDKConstants.KEY_UPI_CIRCLE}), str2)) {
            if (StringsKt.equals(str, SDKConstants.SAVINGS, true)) {
                i10 = XR9Xco.mt_fallback_savings_subheader2;
            } else if (StringsKt.equals(str, SDKConstants.CURRENT, true)) {
                i10 = XR9Xco.mt_fallback_current_subheader2;
            } else if (StringsKt.equals(str, "CREDIT", true)) {
                i10 = XR9Xco.mt_fallback_credit_subheader2;
            }
            return new SubHeaderDTO(context.getString(i10, strRemovePrefix), null, str, 2, null);
        }
        return null;
    }

    public final void uTIfLNK0(PaymentBaseClass paymentBaseClass, double d10) {
        Map sourceInstruments;
        PaymentInstrumentItem paymentInstrumentItem;
        Intrinsics.checkNotNullParameter(paymentBaseClass, "<this>");
        HashMap transactionMatrix = paymentBaseClass.getTransactionMatrix();
        if (transactionMatrix != null) {
            for (Map.Entry entry : transactionMatrix.entrySet()) {
                String str = (String) entry.getKey();
                ArrayList arrayList = (ArrayList) entry.getValue();
                InstrumentData instrumentData = paymentBaseClass.getInstrumentData();
                if (!Intrinsics.areEqual((instrumentData == null || (sourceInstruments = instrumentData.getSourceInstruments()) == null || (paymentInstrumentItem = (PaymentInstrumentItem) sourceInstruments.get(str)) == null) ? null : paymentInstrumentItem.getPaymentMode(), "UPI_LITE")) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        p604to.RFQ3AA8 limits = ((LNd998w) it2.next()).getLimits();
                        if (limits != null) {
                            limits.setUpiMaxLimit(Double.valueOf(d10));
                        }
                    }
                }
            }
        }
        ReceiverData receiverData = paymentBaseClass.getReceiverData();
        if (receiverData != null) {
            receiverData.z3luKc(String.valueOf(d10));
        }
    }

    public final String uYRSwDm(String str) {
        return (str == null || StringsKt.equals(str, SFMiYa.ORDER_SUMMARY_STATUS_NULL, true)) ? "" : str;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v1 net.one97.paytm.moneytransfer.eas.model.XbU7b, still in use, count: 2, list:
          (r1v1 net.one97.paytm.moneytransfer.eas.model.XbU7b) from 0x00cb: MOVE (r23v0 net.one97.paytm.moneytransfer.eas.model.XbU7b) = (r1v1 net.one97.paytm.moneytransfer.eas.model.XbU7b) (LINE:204)
          (r1v1 net.one97.paytm.moneytransfer.eas.model.XbU7b) from 0x00af: MOVE (r23v4 net.one97.paytm.moneytransfer.eas.model.XbU7b) = (r1v1 net.one97.paytm.moneytransfer.eas.model.XbU7b) (LINE:176)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:59)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:463)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:97)
        */
    public final net.one97.paytm.moneytransfer.eas.model.XbU7b yxejkub(Mj.UpiSinglePspBankAccount r37) {
        /*
            Method dump skipped, instruction units count: 301
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p078cf.XbU7b.yxejkub(Mj.AXWzg4r):net.one97.paytm.moneytransfer.eas.model.XbU7b");
    }
}
