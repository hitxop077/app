package p751yo;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.pluginupi.common.model.transaction.BalanceDetails;
import net.one97.paytm.pluginupi.common.model.transaction.SourcePayment;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.upi.transaction.common.models.payment.BalanceData;
import q202qs6s.PH.pJAFbdR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class W7Cnq5 {
    public static final BalanceData eszJ2B0a(SourcePayment sourcePayment) {
        String strOZ7qYn;
        Double doubleOrNull;
        Intrinsics.checkNotNullParameter(sourcePayment, pJAFbdR.qPzOCVOZmj);
        String totalBalance = sourcePayment.getTotalBalance();
        ArrayList arrayList = null;
        Double doubleOrNull2 = totalBalance != null ? StringsKt.toDoubleOrNull(totalBalance) : null;
        String totalBalance2 = sourcePayment.getTotalBalance();
        String string = (totalBalance2 == null || (doubleOrNull = StringsKt.toDoubleOrNull(totalBalance2)) == null) ? null : doubleOrNull.toString();
        String totalBalanceNarration = sourcePayment.getTotalBalanceNarration();
        if (totalBalanceNarration != null) {
            String totalBalance3 = sourcePayment.getTotalBalance();
            strOZ7qYn = ZKBAd.oZ7qYn(totalBalanceNarration, totalBalance3 != null ? StringsKt.toDoubleOrNull(totalBalance3) : null);
        } else {
            strOZ7qYn = null;
        }
        String totalBalancePreExpansionDescription = sourcePayment.getTotalBalancePreExpansionDescription();
        String totalBalance4 = sourcePayment.getTotalBalance();
        List<BalanceDetails> totalBalanceDetails = sourcePayment.getTotalBalanceDetails();
        if (totalBalanceDetails != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : totalBalanceDetails) {
                String balanceNarration = ((BalanceDetails) obj).getBalanceNarration();
                if (!(balanceNarration == null || StringsKt.isBlank(balanceNarration))) {
                    arrayList2.add(obj);
                }
            }
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                String balanceNarration2 = ((BalanceDetails) it2.next()).getBalanceNarration();
                if (balanceNarration2 == null) {
                    balanceNarration2 = "";
                }
                arrayList.add(balanceNarration2);
            }
        }
        return new BalanceData(string, doubleOrNull2, strOZ7qYn, null, totalBalance4, totalBalancePreExpansionDescription, arrayList, 8, null);
    }
}
