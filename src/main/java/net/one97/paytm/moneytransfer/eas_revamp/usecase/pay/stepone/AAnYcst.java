package net.one97.paytm.moneytransfer.eas_revamp.usecase.pay.stepone;

import Je.JQAVH;
import android.content.Context;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import net.one97.paytm.moneytransfer.XR9Xco;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.model.transaction.ErrorCodeInfo;
import net.one97.paytm.pluginupi.common.model.transaction.Gyx10a;
import net.one97.paytm.pluginupi.common.model.transaction.PromoOfferInfo;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;
import net.one97.paytm.pluginupi.common.utils.VVpVRy;
import net.one97.paytm.pluginupi.lite.UpiPluginUPILiteInteractor;
import net.one97.paytm.upi.transaction.common.models.InstrumentConditions;
import net.one97.paytm.upi.transaction.common.models.InstrumentMetaDetails;
import net.one97.paytm.upi.transaction.common.models.payment.BalanceData;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentInstrumentItem;
import p078cf.GU39Hcg;
import p199gf.NUIvmoc;
import p291jf.HicDZW;
import p291jf.SFMiYa;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst {
    public final Context aXYSYCVY;
    public final p625uf.RFQ3AA8 eLbhX59K;
    public final JQAVH eszJ2B0a;
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public static final int ivfTYNl = 8;

    /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.eas_revamp.usecase.pay.stepone.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class C1669AAnYcst {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[p291jf.W7Cnq5.values().length];
            try {
                iArr[p291jf.W7Cnq5.ENABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p291jf.W7Cnq5.DISABLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p291jf.W7Cnq5.FILTERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[p291jf.W7Cnq5.OTHER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[Gyx10a.values().length];
            try {
                iArr2[Gyx10a.INVITE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[Gyx10a.ACTIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            aXYSYCVY = iArr2;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Comparator {
        public final /* synthetic */ Set gmzPK;
        public final /* synthetic */ Set vo5p9AUA;
        public final /* synthetic */ Map zYD7SXW6;

        public LNd998w(Set set, Set set2, Map map) {
            this.vo5p9AUA = set;
            this.gmzPK = set2;
            this.zYD7SXW6 = map;
        }

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues(Integer.valueOf(AAnYcst.this.zPJpxWz((HicDZW) obj, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6)), Integer.valueOf(AAnYcst.this.zPJpxWz((HicDZW) obj2, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6)));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues(Integer.valueOf(((PaymentInstrumentItem) obj).getOriginalIndexKey()), Integer.valueOf(((PaymentInstrumentItem) obj2).getOriginalIndexKey()));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        double D$0;
        double D$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.zDWsfFRp(null, 0.0d, null, false, null, null, null, false, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.yxejkub(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends ContinuationImpl {
        double D$0;
        double D$1;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$14;
        Object L$15;
        Object L$16;
        Object L$17;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        boolean Z$0;
        boolean Z$1;
        boolean Z$2;
        boolean Z$3;
        int label;
        /* synthetic */ Object result;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.q1ORKN(null, 0.0d, null, false, null, null, null, null, null, null, null, false, false, 0.0d, false, null, this);
        }
    }

    public AAnYcst(JQAVH resourceProvider, Context context) {
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = resourceProvider;
        this.aXYSYCVY = context;
        this.eLbhX59K = new p625uf.RFQ3AA8(resourceProvider, context);
    }

    public final HicDZW dUI84(PaymentInstrumentItem instrument, double d10, LinkedHashMap linkedHashMap, boolean z10, p138ef.LNd998w lNd998w, boolean z11, boolean z12) {
        Intrinsics.checkNotNullParameter(instrument, "instrument");
        HicDZW hicDZWELbhX59K = this.eLbhX59K.eLbhX59K(instrument, ivfTYNl(instrument, d10, linkedHashMap, z10), lNd998w, z11, z12);
        if (hicDZWELbhX59K == null) {
            return null;
        }
        SFMiYa sFMiYaOyaOvpOs = hicDZWELbhX59K.oyaOvpOs();
        if (sFMiYaOyaOvpOs != null) {
            sFMiYaOyaOvpOs.aXYSYCVY(z10);
        }
        return hicDZWELbhX59K;
    }

    public final p291jf.RFQ3AA8 ivfTYNl(PaymentInstrumentItem paymentInstrumentItem, double d10, LinkedHashMap linkedHashMap, boolean z10) {
        PromoOfferInfo promoOfferInfoRjljd6i = linkedHashMap != null ? rjljd6i(paymentInstrumentItem, linkedHashMap) : null;
        return new p291jf.RFQ3AA8(p291jf.JQAVH.ENABLED, p291jf.W7Cnq5.ENABLED, uYRSwDm(promoOfferInfoRjljd6i != null ? osx7Pl0E(promoOfferInfoRjljd6i, d10, z10) : null, paymentInstrumentItem, z10, d10));
    }

    public final p604to.RFQ3AA8 oZ7qYn(String str, HashMap map) {
        p604to.LNd998w lNd998w;
        ArrayList arrayList = (ArrayList) map.get(str);
        if (arrayList == null || (lNd998w = (p604to.LNd998w) arrayList.get(0)) == null) {
            return null;
        }
        return lNd998w.getLimits();
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:42:0x00cb  */
    public final Triple osx7Pl0E(PromoOfferInfo promoOfferInfo, double d10, boolean z10) {
        String displayText;
        if (promoOfferInfo == null) {
            return new Triple(Gyx10a.INELIGIBLE, null, null);
        }
        String type = promoOfferInfo.getType();
        Ae.AAnYcst aAnYcst = Ae.AAnYcst.eszJ2B0a;
        if (Intrinsics.areEqual(type, aAnYcst.ivfTYNl())) {
            return new Triple(Gyx10a.INVITE, promoOfferInfo.getDisplayText(), promoOfferInfo.getId());
        }
        if (Intrinsics.areEqual(type, aAnYcst.zDWsfFRp())) {
            return new Triple(Gyx10a.ACTIVE, promoOfferInfo.getDisplayText(), promoOfferInfo.getId());
        }
        Double mov = promoOfferInfo.getMov();
        if (d10 < (mov != null ? mov.doubleValue() : 0.0d)) {
            return new Triple(Gyx10a.INELIGIBLE, promoOfferInfo.getDisplayText(), promoOfferInfo.getId());
        }
        Double percentage = promoOfferInfo.getPercentage();
        double d11 = 100;
        boolean z11 = Je.LNd998w.oZ7qYn(((percentage != null ? percentage.doubleValue() : 0.0d) * d10) / d11) >= 1;
        String dynamicText = promoOfferInfo.getDynamicText();
        if (dynamicText == null) {
            displayText = promoOfferInfo.getDisplayText();
            if (displayText == null) {
                displayText = "";
            }
        } else {
            Double maxLimit = promoOfferInfo.getMaxLimit();
            double dDoubleValue = maxLimit != null ? maxLimit.doubleValue() : 0.0d;
            Double percentage2 = promoOfferInfo.getPercentage();
            displayText = StringsKt.replace$default(dynamicText, "%bonus", ExtensionsKt.eszJ2B0a(String.valueOf(Je.LNd998w.oZ7qYn(Math.min(dDoubleValue, (d10 * (percentage2 != null ? percentage2.doubleValue() : 0.0d)) / d11))), Intrinsics.areEqual(promoOfferInfo.getType(), "coins")), false, 4, (Object) null);
            if (displayText == null) {
                displayText = promoOfferInfo.getDisplayText();
                if (displayText == null) {
                    displayText = "";
                }
            }
        }
        if (z10) {
            if (promoOfferInfo.getDynamicText() != null) {
                return z11 ? new Triple(Gyx10a.APPLIED, displayText, promoOfferInfo.getId()) : new Triple(Gyx10a.INELIGIBLE, displayText, promoOfferInfo.getId());
            }
            return new Triple(Gyx10a.APPLIED, displayText, promoOfferInfo.getId());
        }
        if (promoOfferInfo.getDynamicText() != null) {
            return z11 ? new Triple(Gyx10a.ELIGIBLE, displayText, promoOfferInfo.getId()) : new Triple(Gyx10a.INELIGIBLE, displayText, promoOfferInfo.getId());
        }
        return new Triple(Gyx10a.ELIGIBLE, displayText, promoOfferInfo.getId());
    }

    /* JADX WARN: Code duplicated, block: B:110:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:112:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:113:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:228:0x01e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x018d  */
    /* JADX WARN: Code duplicated, block: B:35:0x019d  */
    /* JADX WARN: Code duplicated, block: B:37:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:38:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:40:0x01be  */
    /* JADX WARN: Code duplicated, block: B:42:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:43:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:45:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:55:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:63:0x021e  */
    /* JADX WARN: Code duplicated, block: B:66:0x0229  */
    /* JADX WARN: Code duplicated, block: B:68:0x022f  */
    /* JADX WARN: Code duplicated, block: B:71:0x023b  */
    /* JADX WARN: Code duplicated, block: B:73:0x024c  */
    /* JADX WARN: Code duplicated, block: B:74:0x0252  */
    /* JADX WARN: Code duplicated, block: B:77:0x02ed A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:78:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x0330  */
    /* JADX WARN: Code duplicated, block: B:83:0x033e  */
    /* JADX WARN: Code duplicated, block: B:84:0x0359  */
    /* JADX WARN: Code duplicated, block: B:86:0x036c  */
    /* JADX WARN: Code duplicated, block: B:88:0x036f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0372  */
    /* JADX WARN: Code duplicated, block: B:92:0x0375  */
    /* JADX WARN: Code duplicated, block: B:93:0x0379  */
    /* JADX WARN: Code duplicated, block: B:95:0x037f  */
    /* JADX WARN: Code duplicated, block: B:96:0x0383  */
    /* JADX WARN: Code duplicated, block: B:97:0x0387  */
    /* JADX WARN: Code duplicated, block: B:99:0x038c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x02ee -> B:79:0x030e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object q1ORKN(net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass r36, double r37, kotlin.Pair r39, boolean r40, java.lang.String r41, java.util.HashMap r42, java.util.LinkedHashMap r43, java.util.HashMap r44, java.lang.String r45, p138ef.LNd998w r46, p199gf.NUIvmoc r47, boolean r48, boolean r49, double r50, boolean r52, java.util.Map r53, kotlin.coroutines.Continuation r54) {
        /*
            Method dump skipped, instruction units count: 1574
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.moneytransfer.eas_revamp.usecase.pay.stepone.AAnYcst.q1ORKN(net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass, double, kotlin.Pair, boolean, java.lang.String, java.util.HashMap, java.util.LinkedHashMap, java.util.HashMap, java.lang.String, ef.LNd998w, gf.NUIvmoc, boolean, boolean, double, boolean, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final p625uf.RFQ3AA8 qLLw0g() {
        return this.eLbhX59K;
    }

    public final PromoOfferInfo rjljd6i(PaymentInstrumentItem paymentInstrumentItem, LinkedHashMap linkedHashMap) {
        ArrayList<String> offers = paymentInstrumentItem.getOffers();
        Object obj = null;
        if (offers != null) {
            Iterator<String> it2 = offers.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                String next = it2.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                String str = next;
                if (linkedHashMap.containsKey(str)) {
                    obj = linkedHashMap.get(str);
                    break;
                }
            }
        }
        return (PromoOfferInfo) obj;
    }

    public final boolean uTIfLNK0(String str) {
        return str != null && str.length() > 0 && StringsKt.equals(str, "ACTIVE", true);
    }

    public final Triple uYRSwDm(Triple triple, PaymentInstrumentItem paymentInstrumentItem, boolean z10, double d10) {
        Gyx10a gyx10a;
        if (triple != null && (gyx10a = (Gyx10a) triple.getFirst()) != null && (gyx10a == Gyx10a.INVITE || gyx10a == Gyx10a.ACTIVE)) {
            if (!net.one97.paytm.pluginupi.common.utils.MY3jR.eszJ2B0a.qLLw0g(this.aXYSYCVY, d10)) {
                gyx10a.toString();
                return null;
            }
            if (!z10) {
                return null;
            }
            if (C1669AAnYcst.aXYSYCVY[gyx10a.ordinal()] == 1) {
                if (paymentInstrumentItem.isBioAuthDarkPatternEligible() && !p168ff.AAnYcst.zDWsfFRp(p168ff.AAnYcst.eszJ2B0a, this.aXYSYCVY, 0L, 2, null)) {
                    return triple;
                }
                return null;
            }
        }
        return triple;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object yxejkub(PaymentInstrumentItem paymentInstrumentItem, String str, Continuation continuation) {
        W7Cnq5 w7Cnq5;
        AAnYcst aAnYcst;
        PaymentInstrumentItem paymentInstrumentItem2 = paymentInstrumentItem;
        if (continuation instanceof W7Cnq5) {
            w7Cnq5 = (W7Cnq5) continuation;
            int i10 = w7Cnq5.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                w7Cnq5.label = i10 - Integer.MIN_VALUE;
            } else {
                w7Cnq5 = new W7Cnq5(continuation);
            }
        } else {
            w7Cnq5 = new W7Cnq5(continuation);
        }
        Object objE0iijGfH = w7Cnq5.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = w7Cnq5.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objE0iijGfH);
            if (StringsKt.equals$default(paymentInstrumentItem2.getPaymentMode(), "UPI_LITE", false, 2, null)) {
                BalanceData balanceData = paymentInstrumentItem2.getBalanceData();
                String totalBalanceInString = balanceData != null ? balanceData.getTotalBalanceInString() : null;
                if (totalBalanceInString != null && totalBalanceInString.length() != 0) {
                    return Unit.INSTANCE;
                }
                if (str != null && str.length() != 0) {
                    BalanceData balanceData2 = new BalanceData(null, null, null, null, null, null, null, 127, null);
                    balanceData2.setTotalBalanceInString(str);
                    balanceData2.setTotalBalance(str != null ? StringsKt.toDoubleOrNull(str) : null);
                    JQAVH jqavh = this.eszJ2B0a;
                    int i12 = XR9Xco.avail_balance_txt;
                    balanceData2.setTotalBalancePrefix(jqavh.eszJ2B0a(i12, new Object[0]));
                    balanceData2.setTotalBalanceNarration(this.eszJ2B0a.eszJ2B0a(i12, VVpVRy.ceTXybVl(str)));
                    balanceData2.setTotalBalancePreExpansionDescription("");
                    paymentInstrumentItem2.setBalanceData(balanceData2);
                    return Unit.INSTANCE;
                }
                UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = UpiPluginUPILiteInteractor.eszJ2B0a;
                String accRefId = paymentInstrumentItem2.getAccRefId();
                w7Cnq5.L$0 = this;
                w7Cnq5.L$1 = paymentInstrumentItem2;
                w7Cnq5.label = 1;
                objE0iijGfH = upiPluginUPILiteInteractor.e0iijGfH(accRefId, "", w7Cnq5);
                if (objE0iijGfH == coroutine_suspended) {
                    return coroutine_suspended;
                }
                aAnYcst = this;
            }
            return Unit.INSTANCE;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        paymentInstrumentItem2 = (PaymentInstrumentItem) w7Cnq5.L$1;
        aAnYcst = (AAnYcst) w7Cnq5.L$0;
        ResultKt.throwOnFailure(objE0iijGfH);
        String str2 = (String) objE0iijGfH;
        if (str2 != null && str2.length() != 0) {
            if (paymentInstrumentItem2.getBalanceData() == null) {
                paymentInstrumentItem2.setBalanceData(new BalanceData(null, null, null, null, null, null, null, 127, null));
            }
            BalanceData balanceData3 = paymentInstrumentItem2.getBalanceData();
            if (balanceData3 != null) {
                balanceData3.setTotalBalanceInString(str2);
                balanceData3.setTotalBalance(StringsKt.toDoubleOrNull(str2));
                JQAVH jqavh2 = aAnYcst.eszJ2B0a;
                int i13 = XR9Xco.avail_balance_txt;
                balanceData3.setTotalBalancePrefix(jqavh2.eszJ2B0a(i13, new Object[0]));
                balanceData3.setTotalBalanceNarration(aAnYcst.eszJ2B0a.eszJ2B0a(i13, VVpVRy.ceTXybVl(str2)));
                balanceData3.setTotalBalancePreExpansionDescription("");
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:203:0x064a  */
    /* JADX WARN: Code duplicated, block: B:204:0x0651  */
    /* JADX WARN: Code duplicated, block: B:206:0x0654  */
    /* JADX WARN: Code duplicated, block: B:208:0x0665  */
    /* JADX WARN: Code duplicated, block: B:54:0x0163  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    public final Object zDWsfFRp(PaymentInstrumentItem paymentInstrumentItem, double d10, Pair pair, boolean z10, HashMap map, LinkedHashMap linkedHashMap, HashMap map2, boolean z11, String str, NUIvmoc nUIvmoc, p138ef.LNd998w lNd998w, Continuation continuation) {
        RFQ3AA8 rfq3aa8;
        p604to.RFQ3AA8 rfq3aa8OZ7qYn;
        HashMap map3;
        boolean z12;
        AAnYcst aAnYcst;
        PaymentInstrumentItem paymentInstrumentItem2;
        double d11;
        LinkedHashMap linkedHashMap2;
        double d12;
        NUIvmoc nUIvmoc2;
        p138ef.LNd998w lNd998w2;
        boolean z13;
        Double upiMaxLimit;
        LinkedHashMap linkedHashMap3;
        boolean z14;
        String string;
        String errCode;
        ErrorCodeInfo errorCodeInfo;
        double d13;
        Triple triple;
        PromoOfferInfo promoOfferInfoRjljd6i;
        double d14;
        Triple tripleOsx7Pl0E;
        String strEszJ2B0a;
        if (continuation instanceof RFQ3AA8) {
            rfq3aa8 = (RFQ3AA8) continuation;
            int i10 = rfq3aa8.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rfq3aa8.label = i10 - Integer.MIN_VALUE;
            } else {
                rfq3aa8 = new RFQ3AA8(continuation);
            }
        } else {
            rfq3aa8 = new RFQ3AA8(continuation);
        }
        Object obj = rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa8.label;
        String str2 = "combination_api";
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            if (Intrinsics.areEqual(paymentInstrumentItem.getPaymentType(), "UPI_NEW_INSTRUMENT_ADDITION")) {
                return new p291jf.RFQ3AA8(p291jf.JQAVH.ENABLED, p291jf.W7Cnq5.OTHER, null);
            }
            if (Intrinsics.areEqual(paymentInstrumentItem.getApiProvidedPaymentInstrumentStatus(), SDKConstants.UPI_DISABLED)) {
                if (net.one97.paytm.moneytransfer.eas_revamp.usecase.postpaid.LNd998w.ivfTYNl(paymentInstrumentItem)) {
                    net.one97.paytm.moneytransfer.eas_revamp.usecase.postpaid.N1vNRFSd.eszJ2B0a.zPJpxWz(lNd998w, nUIvmoc, paymentInstrumentItem, "combination_api");
                }
                return new p291jf.RFQ3AA8(p291jf.JQAVH.DISABLED, p291jf.W7Cnq5.DISABLED, null);
            }
            rfq3aa8OZ7qYn = oZ7qYn(paymentInstrumentItem.getPaymentItemIdentifier(), map2);
            double dDoubleValue = (rfq3aa8OZ7qYn == null || (upiMaxLimit = rfq3aa8OZ7qYn.getUpiMaxLimit()) == null) ? Intrinsics.areEqual(paymentInstrumentItem.getPaymentMode(), "UPI_LITE") ? ((Number) pair.getFirst()).doubleValue() : ((Number) pair.getSecond()).doubleValue() : upiMaxLimit.doubleValue();
            rfq3aa8.L$0 = this;
            rfq3aa8.L$1 = paymentInstrumentItem;
            map3 = map;
            rfq3aa8.L$2 = map3;
            rfq3aa8.L$3 = linkedHashMap;
            rfq3aa8.L$4 = nUIvmoc;
            rfq3aa8.L$5 = lNd998w;
            rfq3aa8.L$6 = rfq3aa8OZ7qYn;
            rfq3aa8.D$0 = d10;
            rfq3aa8.Z$0 = z10;
            rfq3aa8.Z$1 = z11;
            rfq3aa8.D$1 = dDoubleValue;
            rfq3aa8.label = 1;
            if (yxejkub(paymentInstrumentItem, str, rfq3aa8) == coroutine_suspended) {
                return coroutine_suspended;
            }
            z12 = z10;
            aAnYcst = this;
            paymentInstrumentItem2 = paymentInstrumentItem;
            d11 = dDoubleValue;
            linkedHashMap2 = linkedHashMap;
            d12 = d10;
            nUIvmoc2 = nUIvmoc;
            lNd998w2 = lNd998w;
            z13 = z11;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            double d15 = rfq3aa8.D$1;
            z13 = rfq3aa8.Z$1;
            z12 = rfq3aa8.Z$0;
            d12 = rfq3aa8.D$0;
            rfq3aa8OZ7qYn = (p604to.RFQ3AA8) rfq3aa8.L$6;
            lNd998w2 = (p138ef.LNd998w) rfq3aa8.L$5;
            nUIvmoc2 = (NUIvmoc) rfq3aa8.L$4;
            linkedHashMap2 = (LinkedHashMap) rfq3aa8.L$3;
            HashMap map4 = (HashMap) rfq3aa8.L$2;
            paymentInstrumentItem2 = (PaymentInstrumentItem) rfq3aa8.L$1;
            aAnYcst = (AAnYcst) rfq3aa8.L$0;
            ResultKt.throwOnFailure(obj);
            d11 = d15;
            map3 = map4;
        }
        InstrumentMetaDetails metaDetails = paymentInstrumentItem2.getMetaDetails();
        boolean zIvfTYNl = net.one97.paytm.moneytransfer.eas_revamp.usecase.postpaid.LNd998w.ivfTYNl(paymentInstrumentItem2);
        String str3 = SDKConstants.UPI_SUBHEADER_TYPE_WARNING;
        boolean z15 = z12;
        p604to.RFQ3AA8 rfq3aa9 = rfq3aa8OZ7qYn;
        boolean z16 = z13;
        if (!zIvfTYNl || metaDetails == null) {
            linkedHashMap3 = linkedHashMap2;
        } else {
            linkedHashMap3 = linkedHashMap2;
            if (net.one97.paytm.moneytransfer.eas_revamp.usecase.postpaid.LNd998w.eLbhX59K(metaDetails) && !aAnYcst.uTIfLNK0(metaDetails.getPostpaidAccountStatus())) {
                paymentInstrumentItem2.setPaymentInstrumentStatus(SDKConstants.UPI_DISABLED);
                String postpaidApiMessage = metaDetails.getPostpaidApiMessage();
                if (postpaidApiMessage == null || (strEszJ2B0a = StringsKt.trim((CharSequence) postpaidApiMessage).toString()) == null) {
                    strEszJ2B0a = aAnYcst.eszJ2B0a.eszJ2B0a(XR9Xco.mt_circle_insufficient_limit_for_this_payment, new Object[0]);
                } else {
                    if (strEszJ2B0a.length() <= 0) {
                        strEszJ2B0a = null;
                    }
                    if (strEszJ2B0a == null) {
                        strEszJ2B0a = aAnYcst.eszJ2B0a.eszJ2B0a(XR9Xco.mt_circle_insufficient_limit_for_this_payment, new Object[0]);
                    }
                }
                paymentInstrumentItem2.setErrorSubHeading(strEszJ2B0a);
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str4 = String.format("#%06x", Arrays.copyOf(new Object[]{Boxing.boxInt(GU39Hcg.eszJ2B0a.uTIfLNK0(SDKConstants.UPI_SUBHEADER_TYPE_WARNING, aAnYcst.aXYSYCVY) & 16777215)}, 1));
                Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                paymentInstrumentItem2.setErrorSubHeadingColorCode(str4);
                nUIvmoc2.hOK23P5(true);
                net.one97.paytm.moneytransfer.eas_revamp.usecase.postpaid.N1vNRFSd.eszJ2B0a.zPJpxWz(lNd998w2, nUIvmoc2, paymentInstrumentItem2, "postpaid_api");
                return new p291jf.RFQ3AA8(p291jf.JQAVH.DISABLED, p291jf.W7Cnq5.FILTERED, null);
            }
        }
        String str5 = "ERROR";
        if ((Intrinsics.areEqual(paymentInstrumentItem2.getPaymentMode(), "UPI_LITE") || Intrinsics.areEqual(paymentInstrumentItem2.getPaymentMode(), SDKConstants.KEY_UPI_CIRCLE) || z15) && d11 < d12) {
            String msg = (rfq3aa9 == null || (errCode = rfq3aa9.getErrCode()) == null || map3 == null || (errorCodeInfo = (ErrorCodeInfo) map3.get(errCode)) == null) ? null : errorCodeInfo.getMsg();
            if (!Intrinsics.areEqual(paymentInstrumentItem2.getPaymentMode(), "UPI_LITE")) {
                if (!net.one97.paytm.moneytransfer.eas_revamp.usecase.postpaid.LNd998w.ivfTYNl(paymentInstrumentItem2) || metaDetails == null) {
                    if (msg == null) {
                        msg = aAnYcst.eszJ2B0a.eszJ2B0a(XR9Xco.mt_eas_inline_receiver_max_limit_error, Lx1jI.wtGiK9b(d11));
                    }
                    paymentInstrumentItem2.setErrorSubHeading(msg);
                    StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                    GU39Hcg gU39Hcg = GU39Hcg.eszJ2B0a;
                    if (!Intrinsics.areEqual(paymentInstrumentItem2.getPaymentMode(), SDKConstants.KEY_UPI_CIRCLE)) {
                        str3 = "ERROR";
                    }
                    z14 = true;
                    String str6 = String.format("#%06x", Arrays.copyOf(new Object[]{Boxing.boxInt(gU39Hcg.uTIfLNK0(str3, aAnYcst.aXYSYCVY) & 16777215)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
                    paymentInstrumentItem2.setErrorSubHeadingColorCode(str6);
                } else {
                    Double postpaidUsableLimit = metaDetails.getPostpaidUsableLimit();
                    boolean z17 = postpaidUsableLimit != null && d11 < postpaidUsableLimit.doubleValue();
                    BalanceData balanceData = paymentInstrumentItem2.getBalanceData();
                    Double totalBalance = balanceData != null ? balanceData.getTotalBalance() : null;
                    if (totalBalance != null && d12 > totalBalance.doubleValue()) {
                        msg = aAnYcst.eszJ2B0a.eszJ2B0a(XR9Xco.mt_circle_insufficient_limit_for_this_payment, new Object[0]);
                    } else if (!z17) {
                        String postpaidApiMessage2 = metaDetails.getPostpaidApiMessage();
                        if (postpaidApiMessage2 == null || (string = StringsKt.trim((CharSequence) postpaidApiMessage2).toString()) == null || string.length() <= 0) {
                            string = null;
                        }
                        if (string != null) {
                            str2 = "postpaid_api";
                            msg = string;
                        } else {
                            msg = aAnYcst.eszJ2B0a.eszJ2B0a(XR9Xco.mt_circle_insufficient_limit_for_this_payment, new Object[0]);
                        }
                    } else if (msg == null) {
                        msg = aAnYcst.eszJ2B0a.eszJ2B0a(XR9Xco.mt_eas_inline_receiver_max_limit_error, Lx1jI.wtGiK9b(d11));
                    }
                    paymentInstrumentItem2.setErrorSubHeading(msg);
                    StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
                    String str7 = String.format("#%06x", Arrays.copyOf(new Object[]{Boxing.boxInt(GU39Hcg.eszJ2B0a.uTIfLNK0(SDKConstants.UPI_SUBHEADER_TYPE_WARNING, aAnYcst.aXYSYCVY) & 16777215)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str7, "format(...)");
                    paymentInstrumentItem2.setErrorSubHeadingColorCode(str7);
                    if (!net.one97.paytm.moneytransfer.eas_revamp.usecase.postpaid.LNd998w.eLbhX59K(metaDetails)) {
                        return new p291jf.RFQ3AA8(p291jf.JQAVH.ENABLED, p291jf.W7Cnq5.ENABLED, null);
                    }
                }
                nUIvmoc2.hOK23P5(z14);
                if (net.one97.paytm.moneytransfer.eas_revamp.usecase.postpaid.LNd998w.ivfTYNl(paymentInstrumentItem2) && metaDetails != null && net.one97.paytm.moneytransfer.eas_revamp.usecase.postpaid.LNd998w.eLbhX59K(metaDetails) == z14) {
                    paymentInstrumentItem2.setPaymentInstrumentStatus(SDKConstants.UPI_DISABLED);
                    net.one97.paytm.moneytransfer.eas_revamp.usecase.postpaid.N1vNRFSd.eszJ2B0a.zPJpxWz(lNd998w2, nUIvmoc2, paymentInstrumentItem2, str2);
                }
                return new p291jf.RFQ3AA8(p291jf.JQAVH.DISABLED, p291jf.W7Cnq5.FILTERED, null);
            }
            if (msg == null) {
                msg = aAnYcst.eszJ2B0a.eszJ2B0a(XR9Xco.mt_eas_upi_lite_max_limit_per_txn_validation_message, Boxing.boxDouble(d11));
            }
            paymentInstrumentItem2.setErrorSubHeading(msg);
            StringCompanionObject stringCompanionObject4 = StringCompanionObject.INSTANCE;
            String str8 = String.format("#%06x", Arrays.copyOf(new Object[]{Boxing.boxInt(GU39Hcg.eszJ2B0a.uTIfLNK0(SDKConstants.UPI_SUBHEADER_TYPE_WARNING, aAnYcst.aXYSYCVY) & 16777215)}, 1));
            Intrinsics.checkNotNullExpressionValue(str8, "format(...)");
            paymentInstrumentItem2.setErrorSubHeadingColorCode(str8);
            z14 = true;
            nUIvmoc2.hOK23P5(z14);
            if (net.one97.paytm.moneytransfer.eas_revamp.usecase.postpaid.LNd998w.ivfTYNl(paymentInstrumentItem2)) {
                paymentInstrumentItem2.setPaymentInstrumentStatus(SDKConstants.UPI_DISABLED);
                net.one97.paytm.moneytransfer.eas_revamp.usecase.postpaid.N1vNRFSd.eszJ2B0a.zPJpxWz(lNd998w2, nUIvmoc2, paymentInstrumentItem2, str2);
            }
            return new p291jf.RFQ3AA8(p291jf.JQAVH.DISABLED, p291jf.W7Cnq5.FILTERED, null);
        }
        paymentInstrumentItem2.setErrorSubHeading(null);
        BalanceData balanceData2 = paymentInstrumentItem2.getBalanceData();
        Double totalBalance2 = balanceData2 != null ? balanceData2.getTotalBalance() : null;
        JsonObject metaDataJson = paymentInstrumentItem2.getMetaDataJson();
        if (metaDataJson == null) {
            metaDataJson = new JsonObject();
        }
        List<InstrumentConditions> instrumentConditions = paymentInstrumentItem2.getInstrumentConditions();
        if (instrumentConditions == null) {
            instrumentConditions = CollectionsKt.emptyList();
        }
        for (InstrumentConditions instrumentConditions2 : instrumentConditions) {
            Double d16 = totalBalance2;
            String str9 = str5;
            String str10 = str2;
            boolean zRJCQt16 = GU39Hcg.eszJ2B0a.rJCQt16(d12, instrumentConditions2.getValue(), instrumentConditions2.getOp());
            if (zRJCQt16) {
                Hj.NUIvmoc nUIvmoc3 = Hj.NUIvmoc.eszJ2B0a;
                metaDataJson.addProperty(nUIvmoc3.uYRSwDm(), instrumentConditions2.getMeta().getBioAuthRef());
                metaDataJson.addProperty(nUIvmoc3.n84TFkA9(), instrumentConditions2.getMeta().getUpiBioAuthMax());
                paymentInstrumentItem2.setMetaDataJson(metaDataJson);
            } else {
                Hj.NUIvmoc nUIvmoc4 = Hj.NUIvmoc.eszJ2B0a;
                p604to.MY3jR.aXYSYCVY(metaDataJson, nUIvmoc4.uYRSwDm(), nUIvmoc4.n84TFkA9());
                paymentInstrumentItem2.setMetaDataJson(metaDataJson);
            }
            if (!zRJCQt16 || instrumentConditions2.getMeta().getPaymentInstrumentStatus() == null) {
                p604to.MY3jR.aXYSYCVY(metaDataJson, "expandedSubHeading", "expandedSubHeadingType");
                paymentInstrumentItem2.setMetaDataJson(metaDataJson);
            } else {
                metaDataJson.addProperty("expandedSubHeading", instrumentConditions2.getMeta().getSubHeaderText());
                metaDataJson.addProperty("expandedSubHeadingType", instrumentConditions2.getMeta().getSubHeaderType());
                paymentInstrumentItem2.setMetaDataJson(metaDataJson);
                paymentInstrumentItem2.setPaymentInstrumentStatus(instrumentConditions2.getMeta().getPaymentInstrumentStatus());
                instrumentConditions2.getMeta().setConditionApplied(true);
                if (Intrinsics.areEqual(paymentInstrumentItem2.getPaymentInstrumentStatus(), SDKConstants.UPI_DISABLED)) {
                    return new p291jf.RFQ3AA8(p291jf.JQAVH.DISABLED, p291jf.W7Cnq5.FILTERED, null);
                }
            }
            totalBalance2 = d16;
            str5 = str9;
            str2 = str10;
        }
        Double d17 = totalBalance2;
        String str11 = str2;
        String str12 = str5;
        if (d17 == null && Intrinsics.areEqual(paymentInstrumentItem2.getPaymentInstrumentStatus(), SDKConstants.UPI_DISABLED)) {
            d13 = d12;
            if (Intrinsics.areEqual(paymentInstrumentItem2.getErrorSubHeading(), aAnYcst.eszJ2B0a.eszJ2B0a(XR9Xco.upi_lite_balance_loading_error, new Object[0]))) {
                triple = null;
                paymentInstrumentItem2.setBalanceData(null);
            }
            if (linkedHashMap3 != null) {
                promoOfferInfoRjljd6i = aAnYcst.rjljd6i(paymentInstrumentItem2, linkedHashMap3);
            } else {
                promoOfferInfoRjljd6i = triple;
            }
            if (promoOfferInfoRjljd6i != null) {
                double d18 = d13;
                tripleOsx7Pl0E = aAnYcst.osx7Pl0E(promoOfferInfoRjljd6i, d18, z16);
                d14 = d18;
            } else {
                d14 = d13;
                tripleOsx7Pl0E = triple;
            }
            PaymentInstrumentItem paymentInstrumentItem3 = paymentInstrumentItem2;
            Triple tripleUYRSwDm = aAnYcst.uYRSwDm(tripleOsx7Pl0E, paymentInstrumentItem3, z16, d14);
            paymentInstrumentItem3.setPaymentInstrumentStatus("ENABLED");
            net.one97.paytm.moneytransfer.eas_revamp.usecase.postpaid.N1vNRFSd.eszJ2B0a.eLbhX59K(nUIvmoc2, paymentInstrumentItem3);
            return new p291jf.RFQ3AA8(p291jf.JQAVH.ENABLED, p291jf.W7Cnq5.ENABLED, tripleUYRSwDm);
        }
        d13 = d12;
        if (d17 != null && d13 > d17.doubleValue()) {
            if (Intrinsics.areEqual(paymentInstrumentItem2.getPaymentMode(), "UPI_LITE")) {
                paymentInstrumentItem2.setPaymentInstrumentStatus(SDKConstants.UPI_DISABLED);
                paymentInstrumentItem2.setErrorSubHeading(aAnYcst.eszJ2B0a.eszJ2B0a(XR9Xco.mt_eas_upi_lite_low_balance_validation_message, new Object[0]));
                StringCompanionObject stringCompanionObject5 = StringCompanionObject.INSTANCE;
                String str13 = String.format("#%06x", Arrays.copyOf(new Object[]{Boxing.boxInt(GU39Hcg.eszJ2B0a.uTIfLNK0(SDKConstants.UPI_SUBHEADER_TYPE_WARNING, aAnYcst.aXYSYCVY) & 16777215)}, 1));
                Intrinsics.checkNotNullExpressionValue(str13, "format(...)");
                paymentInstrumentItem2.setErrorSubHeadingColorCode(str13);
                nUIvmoc2.mK94T();
                return new p291jf.RFQ3AA8(p291jf.JQAVH.DISABLED, p291jf.W7Cnq5.FILTERED, null);
            }
            if (StringsKt.equals(paymentInstrumentItem2.getPaymentMode(), SDKConstants.KEY_UPI_CIRCLE, true)) {
                paymentInstrumentItem2.setPaymentInstrumentStatus(SDKConstants.UPI_DISABLED);
                paymentInstrumentItem2.setErrorSubHeading(aAnYcst.eszJ2B0a.eszJ2B0a(XR9Xco.mt_circle_insufficient_limit_for_this_payment, new Object[0]));
                StringCompanionObject stringCompanionObject6 = StringCompanionObject.INSTANCE;
                String str14 = String.format("#%06x", Arrays.copyOf(new Object[]{Boxing.boxInt(GU39Hcg.eszJ2B0a.uTIfLNK0(SDKConstants.UPI_SUBHEADER_TYPE_WARNING, aAnYcst.aXYSYCVY) & 16777215)}, 1));
                Intrinsics.checkNotNullExpressionValue(str14, "format(...)");
                paymentInstrumentItem2.setErrorSubHeadingColorCode(str14);
                nUIvmoc2.hOK23P5(true);
                return new p291jf.RFQ3AA8(p291jf.JQAVH.DISABLED, p291jf.W7Cnq5.FILTERED, null);
            }
            if (Intrinsics.areEqual(paymentInstrumentItem2.getPaymentMode(), "BALANCE") || Intrinsics.areEqual(paymentInstrumentItem2.getPaymentMode(), "GIFTVOUCHER")) {
                paymentInstrumentItem2.setPaymentInstrumentStatus(SDKConstants.UPI_DISABLED);
                paymentInstrumentItem2.setErrorSubHeading(aAnYcst.eszJ2B0a.eszJ2B0a(XR9Xco.mt_eas_upi_lite_low_balance_validation_message, new Object[0]));
                StringCompanionObject stringCompanionObject7 = StringCompanionObject.INSTANCE;
                String str15 = String.format("#%06x", Arrays.copyOf(new Object[]{Boxing.boxInt(GU39Hcg.eszJ2B0a.uTIfLNK0(SDKConstants.UPI_SUBHEADER_TYPE_WARNING, aAnYcst.aXYSYCVY) & 16777215)}, 1));
                Intrinsics.checkNotNullExpressionValue(str15, "format(...)");
                paymentInstrumentItem2.setErrorSubHeadingColorCode(str15);
                nUIvmoc2.mK94T();
                return new p291jf.RFQ3AA8(p291jf.JQAVH.DISABLED, p291jf.W7Cnq5.FILTERED, null);
            }
            if (net.one97.paytm.moneytransfer.eas_revamp.usecase.postpaid.LNd998w.ivfTYNl(paymentInstrumentItem2) && metaDetails != null && net.one97.paytm.moneytransfer.eas_revamp.usecase.postpaid.LNd998w.eLbhX59K(metaDetails)) {
                paymentInstrumentItem2.setPaymentInstrumentStatus(SDKConstants.UPI_DISABLED);
                paymentInstrumentItem2.setErrorSubHeading(aAnYcst.eszJ2B0a.eszJ2B0a(XR9Xco.mt_eas_upi_lite_low_balance_validation_message, new Object[0]));
                StringCompanionObject stringCompanionObject8 = StringCompanionObject.INSTANCE;
                String str16 = String.format("#%06x", Arrays.copyOf(new Object[]{Boxing.boxInt(GU39Hcg.eszJ2B0a.uTIfLNK0(SDKConstants.UPI_SUBHEADER_TYPE_WARNING, aAnYcst.aXYSYCVY) & 16777215)}, 1));
                Intrinsics.checkNotNullExpressionValue(str16, "format(...)");
                paymentInstrumentItem2.setErrorSubHeadingColorCode(str16);
                nUIvmoc2.mK94T();
                net.one97.paytm.moneytransfer.eas_revamp.usecase.postpaid.N1vNRFSd.eszJ2B0a.zPJpxWz(lNd998w2, nUIvmoc2, paymentInstrumentItem2, str11);
                return new p291jf.RFQ3AA8(p291jf.JQAVH.DISABLED, p291jf.W7Cnq5.FILTERED, null);
            }
            if (d13 > d17.doubleValue()) {
                paymentInstrumentItem2.setErrorSubHeading(aAnYcst.eszJ2B0a.eszJ2B0a(XR9Xco.mt_eas_insufficient_balance, new Object[0]));
                StringCompanionObject stringCompanionObject9 = StringCompanionObject.INSTANCE;
                String str17 = String.format("#%06x", Arrays.copyOf(new Object[]{Boxing.boxInt(GU39Hcg.eszJ2B0a.uTIfLNK0(SDKConstants.UPI_SUBHEADER_TYPE_WARNING, aAnYcst.aXYSYCVY) & 16777215)}, 1));
                Intrinsics.checkNotNullExpressionValue(str17, "format(...)");
                paymentInstrumentItem2.setErrorSubHeadingColorCode(str17);
                paymentInstrumentItem2.setPaymentInstrumentStatus("ENABLED");
            }
        } else if (d17 == null && Intrinsics.areEqual(paymentInstrumentItem2.getPaymentMode(), "GIFTVOUCHER")) {
            paymentInstrumentItem2.setPaymentInstrumentStatus(SDKConstants.UPI_DISABLED);
            paymentInstrumentItem2.setErrorSubHeading(aAnYcst.eszJ2B0a.eszJ2B0a(XR9Xco.mt_gv_balance_error, new Object[0]));
            StringCompanionObject stringCompanionObject10 = StringCompanionObject.INSTANCE;
            String str18 = String.format("#%06x", Arrays.copyOf(new Object[]{Boxing.boxInt(GU39Hcg.eszJ2B0a.uTIfLNK0(str12, aAnYcst.aXYSYCVY) & 16777215)}, 1));
            Intrinsics.checkNotNullExpressionValue(str18, "format(...)");
            paymentInstrumentItem2.setErrorSubHeadingColorCode(str18);
            nUIvmoc2.mK94T();
            return new p291jf.RFQ3AA8(p291jf.JQAVH.DISABLED, p291jf.W7Cnq5.FILTERED, null);
        }
        triple = null;
        if (linkedHashMap3 != null) {
            promoOfferInfoRjljd6i = aAnYcst.rjljd6i(paymentInstrumentItem2, linkedHashMap3);
        } else {
            promoOfferInfoRjljd6i = triple;
        }
        if (promoOfferInfoRjljd6i != null) {
            double d19 = d13;
            tripleOsx7Pl0E = aAnYcst.osx7Pl0E(promoOfferInfoRjljd6i, d19, z16);
            d14 = d19;
        } else {
            d14 = d13;
            tripleOsx7Pl0E = triple;
        }
        PaymentInstrumentItem paymentInstrumentItem4 = paymentInstrumentItem2;
        Triple tripleUYRSwDm2 = aAnYcst.uYRSwDm(tripleOsx7Pl0E, paymentInstrumentItem4, z16, d14);
        paymentInstrumentItem4.setPaymentInstrumentStatus("ENABLED");
        net.one97.paytm.moneytransfer.eas_revamp.usecase.postpaid.N1vNRFSd.eszJ2B0a.eLbhX59K(nUIvmoc2, paymentInstrumentItem4);
        return new p291jf.RFQ3AA8(p291jf.JQAVH.ENABLED, p291jf.W7Cnq5.ENABLED, tripleUYRSwDm2);
    }

    public final int zPJpxWz(HicDZW hicDZW, Set set, Set set2, Map map) {
        Integer num;
        Integer num2 = (Integer) map.get("OTHERS");
        int iIntValue = num2 != null ? num2.intValue() : 6;
        if (set2.contains(hicDZW.osx7Pl0E())) {
            Integer num3 = (Integer) map.get(SDKConstants.AI_KEY_POSTPAID);
            if (num3 != null) {
                return num3.intValue();
            }
        } else if (set.contains(hicDZW.osx7Pl0E())) {
            Integer num4 = (Integer) map.get(SDKConstants.CREDIT_LINE_SUB);
            if (num4 != null) {
                return num4.intValue();
            }
        } else if (Intrinsics.areEqual(hicDZW.qLLw0g(), "UPI_CC")) {
            Integer num5 = (Integer) map.get("UPI_CC");
            if (num5 != null) {
                return num5.intValue();
            }
        } else if (Intrinsics.areEqual(hicDZW.qLLw0g(), SDKConstants.KEY_UPI_CIRCLE)) {
            Integer num6 = (Integer) map.get(SDKConstants.KEY_UPI_CIRCLE);
            if (num6 != null) {
                return num6.intValue();
            }
        } else if (Intrinsics.areEqual(hicDZW.qLLw0g(), "UPI_LITE")) {
            Integer num7 = (Integer) map.get("UPI_LITE");
            if (num7 != null) {
                return num7.intValue();
            }
        } else if ((Intrinsics.areEqual(hicDZW.qLLw0g(), "UPI") || Intrinsics.areEqual(hicDZW.qLLw0g(), "UPI_MPIN")) && (num = (Integer) map.get("UPI")) != null) {
            return num.intValue();
        }
        return iIntValue;
    }
}
