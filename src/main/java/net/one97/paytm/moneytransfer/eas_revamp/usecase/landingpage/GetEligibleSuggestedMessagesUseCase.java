package net.one97.paytm.moneytransfer.eas_revamp.usecase.landingpage;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.pluginupi.common.model.transaction.SuggestedTagApiModel;
import net.one97.paytm.upi.transaction.common.models.payment.SuggestedTagModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class GetEligibleSuggestedMessagesUseCase {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            List<Double> eligibleAmounts = ((SuggestedTagModel) obj).getEligibleAmounts();
            boolean z10 = true;
            Boolean boolValueOf = Boolean.valueOf(eligibleAmounts == null || eligibleAmounts.isEmpty());
            List<Double> eligibleAmounts2 = ((SuggestedTagModel) obj2).getEligibleAmounts();
            if (eligibleAmounts2 != null && !eligibleAmounts2.isEmpty()) {
                z10 = false;
            }
            return ComparisonsKt.compareValues(boolValueOf, Boolean.valueOf(z10));
        }
    }

    public final List aXYSYCVY(List list, String str) {
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        if (str == null) {
            str = "";
        }
        List listELbhX59K = eLbhX59K(str);
        if (listELbhX59K == null) {
            listELbhX59K = CollectionsKt.emptyList();
        }
        List listPlus = CollectionsKt.plus((Collection) list, (Iterable) listELbhX59K);
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listPlus) {
            if (hashSet.add(((SuggestedTagModel) obj).getNote())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final List eLbhX59K(String gtmJson) {
        SuggestedTagModel suggestedTagModel;
        Intrinsics.checkNotNullParameter(gtmJson, "gtmJson");
        try {
            if (StringsKt.isBlank(gtmJson)) {
                return null;
            }
            List<SuggestedTagApiModel> list = (List) new Gson().fromJson(gtmJson, new TypeToken<List<? extends SuggestedTagApiModel>>() { // from class: net.one97.paytm.moneytransfer.eas_revamp.usecase.landingpage.GetEligibleSuggestedMessagesUseCase$parseGtmSuggestedTags$listType$1
            }.getType());
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (SuggestedTagApiModel suggestedTagApiModel : list) {
                String note = suggestedTagApiModel.getNote();
                String tag = suggestedTagApiModel.getTag();
                if (note == null || StringsKt.isBlank(note)) {
                    suggestedTagModel = null;
                } else {
                    if (tag == null) {
                        tag = "";
                    }
                    suggestedTagModel = new SuggestedTagModel(note, tag, suggestedTagApiModel.getAmount());
                }
                if (suggestedTagModel != null) {
                    arrayList.add(suggestedTagModel);
                }
            }
            return arrayList;
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public final List eszJ2B0a(List list, String str, double d10, String gtmSuggestedTagsJson, boolean z10) {
        List<Double> eligibleAmounts;
        Intrinsics.checkNotNullParameter(gtmSuggestedTagsJson, "gtmSuggestedTagsJson");
        if (!z10) {
            return null;
        }
        List listELbhX59K = eLbhX59K(gtmSuggestedTagsJson);
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        List list2 = list;
        if (listELbhX59K == null) {
            listELbhX59K = CollectionsKt.emptyList();
        }
        List listPlus = CollectionsKt.plus((Collection) list2, (Iterable) listELbhX59K);
        if (listPlus.isEmpty()) {
            listPlus = null;
        }
        if (listPlus != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listPlus) {
                SuggestedTagModel suggestedTagModel = (SuggestedTagModel) obj;
                List<Double> eligibleAmounts2 = suggestedTagModel.getEligibleAmounts();
                if (eligibleAmounts2 == null || eligibleAmounts2.isEmpty() || (((eligibleAmounts = suggestedTagModel.getEligibleAmounts()) != null && eligibleAmounts.contains(Double.valueOf(d10))) || Intrinsics.areEqual(suggestedTagModel.getNote(), str))) {
                    arrayList.add(obj);
                }
            }
            List listSortedWith = CollectionsKt.sortedWith(arrayList, new MY3jR());
            if (listSortedWith != null) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : listSortedWith) {
                    if (hashSet.add(((SuggestedTagModel) obj2).getNote())) {
                        arrayList2.add(obj2);
                    }
                }
                return arrayList2;
            }
        }
        return null;
    }
}
