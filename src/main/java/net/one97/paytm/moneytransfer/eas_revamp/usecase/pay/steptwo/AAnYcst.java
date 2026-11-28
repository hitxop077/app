package net.one97.paytm.moneytransfer.eas_revamp.usecase.pay.steptwo;

import android.content.Context;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.NavigableMap;
import java.util.Objects;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import net.one97.paytm.moneytransfer.eas_revamp.usecase.pay.stepone.N1vNRFSd;
import net.one97.paytm.pluginupi.common.model.transaction.PromoOfferInfo;
import net.one97.paytm.upi.transaction.common.models.payment.InstrumentData;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentData;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentInstrumentItem;
import net.one97.paytm.upi.transaction.common.models.payment.collectpayment.CollectPaymentModelClass;
import p199gf.Lx1jI;
import p199gf.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst {
    public final Context aXYSYCVY;
    public final String eLbhX59K;
    public final N1vNRFSd eszJ2B0a;
    public long zDWsfFRp;

    public AAnYcst(N1vNRFSd validateAmountUseCase, Context context) {
        Intrinsics.checkNotNullParameter(validateAmountUseCase, "validateAmountUseCase");
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = validateAmountUseCase;
        this.aXYSYCVY = context;
        this.eLbhX59K = "EAS_REVAMP";
    }

    public final boolean aXYSYCVY(PaymentInstrumentItem paymentInstrumentItem, LinkedHashMap linkedHashMap) {
        ArrayList<String> offers;
        if (linkedHashMap != null && (offers = paymentInstrumentItem.getOffers()) != null && !offers.isEmpty()) {
            Iterator<T> it2 = offers.iterator();
            while (it2.hasNext()) {
                PromoOfferInfo promoOfferInfo = (PromoOfferInfo) linkedHashMap.get((String) it2.next());
                String type = promoOfferInfo != null ? promoOfferInfo.getType() : null;
                Ae.AAnYcst aAnYcst = Ae.AAnYcst.eszJ2B0a;
                if (Intrinsics.areEqual(type, aAnYcst.ivfTYNl()) || Intrinsics.areEqual(type, aAnYcst.zDWsfFRp())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0145  */
    public final VI3TfJlk eLbhX59K(boolean z10, boolean z11, boolean z12, PaymentBaseClass paymentBaseClass, boolean z13, double d10, boolean z14, String str, double d11, double d12, boolean z15, boolean z16, boolean z17, double d13, String str2, NavigableMap suffixes) {
        PaymentInstrumentItem selectedSenderInstrument;
        boolean z18;
        Boolean isVerifiedMerchant;
        Intrinsics.checkNotNullParameter(paymentBaseClass, "paymentBaseClass");
        Intrinsics.checkNotNullParameter(suffixes, "suffixes");
        Fe.AAnYcst aAnYcst = Fe.AAnYcst.eszJ2B0a;
        aAnYcst.aXYSYCVY(this.eLbhX59K, "proceed_to_pay_invoked", TuplesKt.to("enteredAmount", Double.valueOf(d10)), TuplesKt.to("isDeeplink", Boolean.valueOf(z15)), TuplesKt.to("isVerifiedMerchant", Boolean.valueOf(z17)));
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j10 = this.zDWsfFRp;
        if (jElapsedRealtime - j10 < 1000) {
            aAnYcst.dUI84(this.eLbhX59K, "proceed_click_too_fast", TuplesKt.to("lastClickTime", Long.valueOf(j10)));
            return VI3TfJlk.RFQ3AA8.eszJ2B0a;
        }
        this.zDWsfFRp = jElapsedRealtime;
        VI3TfJlk.AAnYcst aAnYcstAXYSYCVY = this.eszJ2B0a.aXYSYCVY(2, str, d10, d11, d12, z15, z16, z17, d13, str2, suffixes, true);
        if (aAnYcstAXYSYCVY instanceof VI3TfJlk.AAnYcst.MY3jR) {
            String str3 = this.eLbhX59K;
            Pair pair = TuplesKt.to("validationType", Reflection.getOrCreateKotlinClass(aAnYcstAXYSYCVY.getClass()).getSimpleName());
            VI3TfJlk.AAnYcst.MY3jR mY3jR = aAnYcstAXYSYCVY != null ? (VI3TfJlk.AAnYcst.MY3jR) aAnYcstAXYSYCVY : null;
            aAnYcst.dUI84(str3, "proceed_amount_validation_failed", pair, TuplesKt.to("errorCode", mY3jR != null ? mY3jR.eszJ2B0a() : null));
            VI3TfJlk.AAnYcst.MY3jR mY3jR2 = (VI3TfJlk.AAnYcst.MY3jR) aAnYcstAXYSYCVY;
            if (!(mY3jR2 instanceof VI3TfJlk.AAnYcst.MY3jR.C1380MY3jR) && !(mY3jR2 instanceof VI3TfJlk.AAnYcst.MY3jR.C1379AAnYcst)) {
                boolean z19 = mY3jR2 instanceof VI3TfJlk.AAnYcst.MY3jR.RFQ3AA8;
            }
            return new VI3TfJlk.MY3jR(mY3jR2.aXYSYCVY(), mY3jR2.eszJ2B0a());
        }
        if (z14 && (paymentBaseClass instanceof CollectPaymentModelClass) && (isVerifiedMerchant = ((CollectPaymentModelClass) paymentBaseClass).getIsVerifiedMerchant()) != null && (!isVerifiedMerchant.booleanValue())) {
            return VI3TfJlk.JQAVH.eszJ2B0a;
        }
        if (z10 && z11 && !z12) {
            return VI3TfJlk.N1vNRFSd.eszJ2B0a;
        }
        if (!paymentBaseClass.d3penA()) {
            return VI3TfJlk.W7Cnq5.eszJ2B0a;
        }
        InstrumentData instrumentData = paymentBaseClass.getInstrumentData();
        if (instrumentData == null || (selectedSenderInstrument = instrumentData.getSelectedSenderInstrument()) == null) {
            return VI3TfJlk.GU39Hcg.eszJ2B0a;
        }
        HashMap combinationMatrix = paymentBaseClass.getCombinationMatrix();
        if (combinationMatrix != null) {
            Pair selectedCombination = paymentBaseClass.getSelectedCombination();
            List list = (List) combinationMatrix.getOrDefault(selectedCombination != null ? (String) selectedCombination.getFirst() : null, CollectionsKt.emptyList());
            if (list != null) {
                List list2 = list;
                Pair selectedCombination2 = paymentBaseClass.getSelectedCombination();
                z18 = CollectionsKt.contains(list2, selectedCombination2 != null ? (String) selectedCombination2.getSecond() : null);
            }
        }
        boolean zAreEqual = Intrinsics.areEqual(selectedSenderInstrument.getPaymentInstrumentStatus(), "ENABLED");
        HashMap combinationMatrix2 = paymentBaseClass.getCombinationMatrix();
        Pair selectedCombination3 = paymentBaseClass.getSelectedCombination();
        if (selectedCombination3 != null) {
        }
        Pair selectedCombination4 = paymentBaseClass.getSelectedCombination();
        if (selectedCombination4 != null) {
        }
        Objects.toString(combinationMatrix2);
        if (!z18 || !zAreEqual) {
            if (paymentBaseClass.getDisableStepTwo()) {
                aAnYcst.dUI84(this.eLbhX59K, "proceed_disable_step_two", new Pair[0]);
                return VI3TfJlk.LNd998w.eszJ2B0a;
            }
            aAnYcst.dUI84(this.eLbhX59K, "proceed_invalid_instrument_combination", TuplesKt.to("isCombinationValid", Boolean.valueOf(z18)), TuplesKt.to("isSenderInstrumentEnabled", Boolean.valueOf(zAreEqual)));
            return VI3TfJlk.XbU7b.eszJ2B0a;
        }
        if (eszJ2B0a(paymentBaseClass, z13, d10) instanceof Lx1jI.W7Cnq5) {
            return VI3TfJlk.Lx1jI.eszJ2B0a;
        }
        if (!zDWsfFRp(selectedSenderInstrument, paymentBaseClass, d10)) {
            return VI3TfJlk.VVpVRy.eszJ2B0a;
        }
        aAnYcst.aXYSYCVY(this.eLbhX59K, "proceed_bio_auth_activation_intercept", new Pair[0]);
        return VI3TfJlk.HicDZW.eszJ2B0a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:89:0x011c  */
    /*  JADX ERROR: UnsupportedOperationException in pass: SwitchBreakVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1092)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor$BaseSwitchRegionVisitor.leaveRegion(SwitchBreakVisitor.java:210)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor$IterativeSwitchRegionVisitor.leaveRegion(SwitchBreakVisitor.java:177)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor.runSwitchTraverse(SwitchBreakVisitor.java:52)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor.visit(SwitchBreakVisitor.java:45)
        */
    public final p199gf.Lx1jI eszJ2B0a(net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass r6, boolean r7, double r8) {
        /*
            Method dump skipped, instruction units count: 350
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.moneytransfer.eas_revamp.usecase.pay.steptwo.AAnYcst.eszJ2B0a(net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass, boolean, double):gf.Lx1jI");
    }

    public final boolean zDWsfFRp(PaymentInstrumentItem paymentInstrumentItem, PaymentBaseClass paymentBaseClass, double d10) {
        if (!paymentInstrumentItem.isBioAuthDarkPatternEligible() || p168ff.AAnYcst.zDWsfFRp(p168ff.AAnYcst.eszJ2B0a, this.aXYSYCVY, 0L, 2, null) || !net.one97.paytm.pluginupi.common.utils.MY3jR.eszJ2B0a.qLLw0g(this.aXYSYCVY, d10)) {
            return false;
        }
        PaymentData paymentData = paymentBaseClass.getPaymentData();
        return !aXYSYCVY(paymentInstrumentItem, paymentData != null ? paymentData.getPromoOfferInfo() : null);
    }
}
