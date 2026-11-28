package net.one97.paytm.home;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.pd.SuggestedPayeeData;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONObject;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class W7Cnq5 {
    public static final W7Cnq5 eszJ2B0a = new W7Cnq5();

    public static final int eLbhX59K(View view) {
        Object objOpt;
        Integer numValueOf;
        Object externalConfig = view != null ? view.getExternalConfig() : null;
        if (externalConfig instanceof Map) {
            objOpt = ((Map) externalConfig).get("max_items");
        } else {
            objOpt = externalConfig instanceof JSONObject ? ((JSONObject) externalConfig).opt("max_items") : null;
        }
        if (objOpt == null) {
            return 4;
        }
        if (objOpt instanceof Number) {
            numValueOf = Integer.valueOf(((Number) objOpt).intValue());
        } else {
            Double doubleOrNull = StringsKt.toDoubleOrNull(objOpt.toString());
            numValueOf = doubleOrNull != null ? Integer.valueOf((int) doubleOrNull.doubleValue()) : null;
        }
        if (numValueOf != null) {
            Integer num = numValueOf.intValue() >= 1 ? numValueOf : null;
            if (num != null) {
                return num.intValue();
            }
        }
        return 4;
    }

    public static final String zDWsfFRp(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return String.valueOf((Math.abs(name.hashCode()) % 900000) + 100000);
    }

    public final List aXYSYCVY(List payees) {
        Intrinsics.checkNotNullParameter(payees, "payees");
        List list = payees;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(eszJ2B0a((SuggestedPayeeData) it2.next()));
        }
        return arrayList;
    }

    public final Item eszJ2B0a(SuggestedPayeeData suggestedPayeeData) {
        Item item = new Item();
        item.setmId(zDWsfFRp(suggestedPayeeData.getName()));
        item.setmName(suggestedPayeeData.getName());
        item.setmTitle(suggestedPayeeData.getName());
        item.setmUrl(suggestedPayeeData.getDeeplink());
        item.setmSource("suggested_payee");
        String photo = suggestedPayeeData.getPhoto();
        if (photo == null || photo.length() == 0) {
            Pair pairELbhX59K = Yc.W7Cnq5.eLbhX59K(suggestedPayeeData.getName());
            String str = (String) pairELbhX59K.component1();
            item.setNameIntial(Lx1jI.yeAakhkZ(suggestedPayeeData.getName()));
            item.setImageBgColor(str);
        } else {
            item.setmImageUrl(suggestedPayeeData.getPhoto());
        }
        item.getStateMap().put(SFConstants.IS_CIRCULAR, Boolean.TRUE);
        return item;
    }
}
