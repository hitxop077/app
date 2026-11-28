package Ek;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

    public static final int ivfTYNl(String str, net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR, net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR2) {
        String str2;
        String str3;
        Integer numValueOf = null;
        if (c1889MY3jR != null && (str2 = c1889MY3jR.accountProvider) != null) {
            Locale locale = Locale.ROOT;
            String lowerCase = str2.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase != null) {
                String lowerCase2 = str.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                int iIndexOf$default = StringsKt.indexOf$default((CharSequence) lowerCase, lowerCase2, 0, false, 6, (Object) null);
                if (c1889MY3jR2 != null && (str3 = c1889MY3jR2.accountProvider) != null) {
                    String lowerCase3 = str3.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                    if (lowerCase3 != null) {
                        String lowerCase4 = str.toLowerCase(locale);
                        Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                        numValueOf = Integer.valueOf(StringsKt.indexOf$default((CharSequence) lowerCase3, lowerCase4, 0, false, 6, (Object) null));
                    }
                }
                Intrinsics.checkNotNull(numValueOf);
                numValueOf = Integer.valueOf(iIndexOf$default - numValueOf.intValue());
            }
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    public static final int osx7Pl0E(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    public final boolean eLbhX59K(String ifsc) {
        Intrinsics.checkNotNullParameter(ifsc, "ifsc");
        if (ifsc.length() <= 4) {
            return new Regex("^[A-Z]*").matches(ifsc);
        }
        if (ifsc.length() < 11) {
            return new Regex("^[A-Z]{4}[0][A-Z0-9]*$").matches(ifsc);
        }
        if (ifsc.length() == 11) {
            return new Regex("^[A-Z]{4}[0][A-Z0-9]{6}$").matches(ifsc);
        }
        return false;
    }

    public final void zDWsfFRp(ArrayList allBanks, final String searchedText, ArrayList filteredBanks) {
        Intrinsics.checkNotNullParameter(allBanks, "allBanks");
        Intrinsics.checkNotNullParameter(searchedText, "searchedText");
        Intrinsics.checkNotNullParameter(filteredBanks, "filteredBanks");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = allBanks.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR = (net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) next;
            List<String> searchKeywords = c1889MY3jR.getSearchKeywords();
            if (searchKeywords != null) {
                Iterator<String> it3 = searchKeywords.iterator();
                while (it3.hasNext()) {
                    if (StringsKt.startsWith(it3.next(), searchedText, true) && !filteredBanks.contains(c1889MY3jR)) {
                        filteredBanks.add(c1889MY3jR);
                    }
                }
            }
            String str = c1889MY3jR.accountProvider;
            if (str != null) {
                Locale locale = Locale.ROOT;
                String lowerCase = str.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                String lowerCase2 = searchedText.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) lowerCase2, false, 2, (Object) null)) {
                    arrayList.add(c1889MY3jR);
                }
            }
        }
        final Function2 function2 = new Function2() { // from class: Ek.MY3jR
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(RFQ3AA8.ivfTYNl(searchedText, (net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) obj, (net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) obj2));
            }
        };
        CollectionsKt.sortWith(arrayList, new Comparator() { // from class: Ek.AAnYcst
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return RFQ3AA8.osx7Pl0E(function2, obj, obj2);
            }
        });
        Iterator it4 = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
        while (it4.hasNext()) {
            Object next2 = it4.next();
            Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
            net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR2 = (net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) next2;
            if (!filteredBanks.contains(c1889MY3jR2)) {
                filteredBanks.add(c1889MY3jR2);
            }
        }
    }
}
