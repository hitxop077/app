package p444of;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.moneytransfer.eas.model.XbU7b;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.model.LksRT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class LNd998w {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {

        /* JADX INFO: renamed from: of.LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class C2141MY3jR {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[LksRT6.MY3jR.values().length];
                try {
                    iArr[LksRT6.MY3jR.UPICIRCLE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[LksRT6.MY3jR.UPI_CC.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[LksRT6.MY3jR.UPI_LITE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[LksRT6.MY3jR.UPI.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[LksRT6.MY3jR.UPI_MPIN.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                eszJ2B0a = iArr;
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String aXYSYCVY(XbU7b instrument) {
            Intrinsics.checkNotNullParameter(instrument, "instrument");
            Boolean boolIsUpiCreditLine = instrument.isUpiCreditLine();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(boolIsUpiCreditLine, bool)) {
                return Intrinsics.areEqual(instrument.isPostpaidUser(), bool) ? SDKConstants.AI_KEY_POSTPAID : SDKConstants.CREDIT_LINE_SUB;
            }
            int i10 = C2141MY3jR.eszJ2B0a[instrument.getPaymentMode().ordinal()];
            if (i10 == 1) {
                return SDKConstants.KEY_UPI_CIRCLE;
            }
            if (i10 == 2) {
                return "UPI_CC";
            }
            if (i10 != 3) {
                return (i10 == 4 || i10 == 5) ? "UPI" : "OTHERS";
            }
            return "UPI_LITE";
        }

        public final String eszJ2B0a(String raw) {
            Intrinsics.checkNotNullParameter(raw, "raw");
            String upperCase = StringsKt.trim((CharSequence) raw).toString().toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            return Intrinsics.areEqual(upperCase, "UPI_CIRCLE") ? SDKConstants.KEY_UPI_CIRCLE : upperCase;
        }

        public MY3jR() {
        }
    }

    public final List eszJ2B0a(List list, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (arrayList == null || arrayList.isEmpty()) {
            return list;
        }
        ArrayList arrayList2 = new ArrayList();
        List mutableList = CollectionsKt.toMutableList((Collection) list);
        Iterator it2 = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            String strEszJ2B0a = eszJ2B0a.eszJ2B0a((String) next);
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : mutableList) {
                if (Intrinsics.areEqual(eszJ2B0a.aXYSYCVY((XbU7b) obj), strEszJ2B0a)) {
                    arrayList3.add(obj);
                }
            }
            arrayList2.addAll(arrayList3);
            mutableList.removeAll(arrayList3);
        }
        arrayList2.addAll(mutableList);
        return arrayList2;
    }
}
