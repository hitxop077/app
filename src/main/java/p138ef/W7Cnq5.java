package p138ef;

import Ae.AAnYcst;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.moneytransfer.base.helper.UhFXwfhx;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.model.transaction.PromoOfferInfo;
import net.one97.paytm.upi.transaction.common.models.payment.InstrumentData;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentData;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentInstrumentItem;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class W7Cnq5 {

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[p168ff.MY3jR.values().length];
            try {
                iArr[p168ff.MY3jR.DARK_PATTERN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p168ff.MY3jR.INLINE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p168ff.MY3jR.CHECK_BALANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    public static final boolean aXYSYCVY(PaymentInstrumentItem paymentInstrumentItem, LinkedHashMap linkedHashMap) {
        ArrayList<String> offers = paymentInstrumentItem.getOffers();
        if (offers != null && !offers.isEmpty()) {
            Iterator<T> it2 = offers.iterator();
            while (it2.hasNext()) {
                PromoOfferInfo promoOfferInfo = (PromoOfferInfo) linkedHashMap.get((String) it2.next());
                if (Intrinsics.areEqual(promoOfferInfo != null ? promoOfferInfo.getType() : null, AAnYcst.eszJ2B0a.ivfTYNl())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final String eLbhX59K(p168ff.MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(mY3jR, "<this>");
        int i10 = MY3jR.eszJ2B0a[mY3jR.ordinal()];
        if (i10 == 1) {
            return "v1_bottomsheet";
        }
        if (i10 == 2) {
            return "v2_banner";
        }
        if (i10 == 3) {
            return SDKConstants.GA_CHECK_BALANCE_ACTION;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final Set eszJ2B0a() {
        return UhFXwfhx.pOWyalWZ.q1ORKN().vvJ24K();
    }

    public static /* synthetic */ String ivfTYNl(String str, Set set, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            set = eszJ2B0a();
        }
        return zDWsfFRp(str, set);
    }

    public static final String osx7Pl0E(PaymentBaseClass paymentBaseClass) {
        LinkedHashMap promoOfferInfo;
        Map sourceInstruments;
        Intrinsics.checkNotNullParameter(paymentBaseClass, "<this>");
        PaymentData paymentData = paymentBaseClass.getPaymentData();
        if (paymentData != null && (promoOfferInfo = paymentData.getPromoOfferInfo()) != null) {
            InstrumentData instrumentData = paymentBaseClass.getInstrumentData();
            List listValues = (instrumentData == null || (sourceInstruments = instrumentData.getSourceInstruments()) == null) ? null : sourceInstruments.values();
            if (listValues == null) {
                listValues = CollectionsKt.emptyList();
            }
            Collection collection = listValues;
            boolean z10 = collection instanceof Collection;
            if (!z10 || !collection.isEmpty()) {
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    if (aXYSYCVY((PaymentInstrumentItem) it2.next(), promoOfferInfo)) {
                        return "v2_banner";
                    }
                }
            }
            if (!z10 || !collection.isEmpty()) {
                Iterator it3 = collection.iterator();
                while (it3.hasNext()) {
                    if (((PaymentInstrumentItem) it3.next()).isBioAuthDarkPatternEligible()) {
                        return "v1_bottomsheet";
                    }
                }
            }
        }
        return null;
    }

    public static final String zDWsfFRp(String str, Set backendErrorCodes) {
        Intrinsics.checkNotNullParameter(backendErrorCodes, "backendErrorCodes");
        if (str == null) {
            return "frontend_default";
        }
        Set set = backendErrorCodes;
        if ((set instanceof Collection) && set.isEmpty()) {
            return "frontend_default";
        }
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            if (StringsKt.equals(str, (String) it2.next(), true)) {
                return "backend";
            }
        }
        return "frontend_default";
    }
}
