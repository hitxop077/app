package In;

import En.ItemData;
import En.JmXmcSi;
import En.SfUiState;
import Fn.SFMiYa;
import Fn.U080F;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.view.viewholder.SFSmartStatusTi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GU39Hcg {
    public static final GU39Hcg eszJ2B0a = new GU39Hcg();

    public final boolean aXYSYCVY(JmXmcSi view) {
        Intrinsics.checkNotNullParameter(view, "view");
        int i10 = 0;
        if (view.getSubViews().isEmpty()) {
            return false;
        }
        List subViews = view.getSubViews();
        ArrayList<JmXmcSi> arrayList = new ArrayList();
        for (Object obj : subViews) {
            JmXmcSi jmXmcSi = (JmXmcSi) obj;
            if (Intrinsics.areEqual(jmXmcSi.getType(), ViewHolderFactory.TYPE_SUBVIEW_SMART_CARD_TI) && jmXmcSi.getItems().size() >= 2) {
                arrayList.add(obj);
            }
        }
        List arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (JmXmcSi jmXmcSi2 : arrayList) {
            arrayList2.add(TuplesKt.to(jmXmcSi2, CollectionsKt.take(jmXmcSi2.getItems(), 2)));
        }
        if (arrayList2.isEmpty()) {
            return false;
        }
        if (arrayList2.size() % 2 != 0) {
            arrayList2 = CollectionsKt.dropLast(arrayList2, 1);
        }
        if (arrayList2.isEmpty()) {
            return false;
        }
        List list = arrayList2;
        for (Object obj2 : list) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Pair pair = (Pair) obj2;
            JmXmcSi jmXmcSi3 = (JmXmcSi) pair.component1();
            List<ItemData> list2 = (List) pair.component2();
            jmXmcSi3.oyaOvpOs(CollectionsKt.toMutableList((Collection) list2));
            for (ItemData itemData : list2) {
                itemData.getUiState().osx7Pl0E(SFConstants.COMBO_SUBVIEW_INDEX, i10);
                itemData.getUiState().osx7Pl0E("item_list_size", 2);
            }
            i10 = i11;
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList3.add((JmXmcSi) ((Pair) it2.next()).getFirst());
        }
        view.c1pvtY(CollectionsKt.toMutableList((Collection) arrayList3));
        return true;
    }

    public final List dUI84(JmXmcSi jmXmcSi) {
        if (!StringsKt.equals(jmXmcSi.getType(), ViewHolderFactory.TYPE_CARD_2XN_SUBVIEW, true)) {
            return null;
        }
        List items = jmXmcSi.getItems();
        ArrayList arrayList = new ArrayList();
        for (Object obj : items) {
            if (VVpVRy.eszJ2B0a.dUI84().containsKey(((ItemData) obj).getItemType())) {
                arrayList.add(obj);
            }
        }
        Iterator it2 = arrayList.iterator();
        int iIntValue = 0;
        while (it2.hasNext()) {
            Integer num = (Integer) VVpVRy.eszJ2B0a.dUI84().get(((ItemData) it2.next()).getItemType());
            iIntValue += num != null ? num.intValue() : 0;
        }
        if (arrayList.isEmpty() || iIntValue != 3) {
            return null;
        }
        return arrayList;
    }

    public final void eLbhX59K(JmXmcSi view) {
        int i10;
        Intrinsics.checkNotNullParameter(view, "view");
        ArrayList arrayList = new ArrayList();
        String strELbhX59K = SFMiYa.eLbhX59K(view, SFConstants.ROW_LAYOUT);
        int i11 = 0;
        if (strELbhX59K != null) {
            List listSplit$default = StringsKt.split$default((CharSequence) strELbhX59K, new String[]{","}, false, 0, 6, (Object) null);
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = listSplit$default.iterator();
            while (it2.hasNext()) {
                Integer intOrNull = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) it2.next()).toString());
                if (intOrNull != null) {
                    arrayList2.add(intOrNull);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : arrayList2) {
                if (((Number) obj).intValue() != 0) {
                    arrayList3.add(obj);
                }
            }
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                arrayList4.add(Integer.valueOf(Math.min(((Number) it3.next()).intValue(), 4)));
            }
            Iterator it4 = arrayList4.iterator();
            while (it4.hasNext()) {
                int iIntValue = ((Number) it4.next()).intValue();
                if (iIntValue == 1) {
                    i10 = 12;
                } else if (iIntValue != 2) {
                    i10 = iIntValue != 3 ? 3 : 4;
                } else {
                    i10 = 6;
                }
                for (int i12 = 0; i12 < iIntValue; i12++) {
                    arrayList.add(Integer.valueOf(i10));
                }
            }
        }
        for (Object obj2 : view.getItems()) {
            int i13 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            SfUiState uiState = ((ItemData) obj2).getUiState();
            Integer num = (Integer) CollectionsKt.getOrNull(arrayList, i11);
            uiState.osx7Pl0E(SFConstants.SPAN_SIZE, num != null ? num.intValue() : 3);
            i11 = i13;
        }
    }

    public final boolean eszJ2B0a(JmXmcSi view) {
        List listDUI84;
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getItems().isEmpty() || view.getSubViews().size() < 2) {
            return false;
        }
        JmXmcSi jmXmcSi = (JmXmcSi) view.getSubViews().get(0);
        JmXmcSi jmXmcSi2 = (JmXmcSi) view.getSubViews().get(1);
        List listDUI85 = dUI84(jmXmcSi);
        if (listDUI85 == null || (listDUI84 = dUI84(jmXmcSi2)) == null) {
            return false;
        }
        jmXmcSi.oyaOvpOs(CollectionsKt.toMutableList((Collection) listDUI85));
        jmXmcSi2.oyaOvpOs(CollectionsKt.toMutableList((Collection) listDUI84));
        view.c1pvtY(CollectionsKt.mutableListOf(jmXmcSi, jmXmcSi2));
        return true;
    }

    public final List ivfTYNl(String str) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = StringsKt.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null).iterator();
        while (it2.hasNext()) {
            String string = StringsKt.trim((CharSequence) it2.next()).toString();
            if (string.length() != 0) {
                Integer intOrNull = StringsKt.toIntOrNull(string);
                if (intOrNull == null) {
                    return null;
                }
                arrayList.add(intOrNull);
            }
        }
        return arrayList;
    }

    public final U080F osx7Pl0E(JmXmcSi view) {
        Intrinsics.checkNotNullParameter(view, "view");
        JmXmcSi jmXmcSi = (JmXmcSi) CollectionsKt.getOrNull(view.getSubViews(), 0);
        if (jmXmcSi == null) {
            return U080F.MY3jR.eszJ2B0a;
        }
        return !Intrinsics.areEqual(jmXmcSi.getType(), SFSmartStatusTi.TYPE_SUBVIEW_SMART_STATUS_TI) ? new U080F.AAnYcst(jmXmcSi) : new U080F.AAnYcst(view);
    }

    public final boolean zDWsfFRp(JmXmcSi view) {
        List listIvfTYNl;
        Intrinsics.checkNotNullParameter(view, "view");
        String strELbhX59K = SFMiYa.eLbhX59K(view, SFConstants.COLUMN_LAYOUT);
        if (strELbhX59K == null || strELbhX59K.length() == 0 || (listIvfTYNl = ivfTYNl(strELbhX59K)) == null || listIvfTYNl.size() != 2) {
            return false;
        }
        List list = listIvfTYNl;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                int iIntValue = ((Number) it2.next()).intValue();
                if (iIntValue < 1 || iIntValue > 3) {
                    return false;
                }
            }
        }
        Iterable iterableWithIndex = CollectionsKt.withIndex(view.getItems());
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterableWithIndex) {
            if (VVpVRy.eszJ2B0a.dUI84().containsKey(((ItemData) ((IndexedValue) obj).getValue()).getItemType())) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        ArrayList<List> arrayList2 = new ArrayList();
        Iterator it3 = listIvfTYNl.iterator();
        int i10 = 0;
        while (it3.hasNext()) {
            int iMin = Math.min(((Number) it3.next()).intValue() + i10, arrayList.size());
            List<IndexedValue> listSubList = i10 < arrayList.size() ? arrayList.subList(i10, iMin) : CollectionsKt.emptyList();
            ArrayList arrayList3 = new ArrayList();
            int iIntValue2 = 0;
            for (IndexedValue indexedValue : listSubList) {
                Integer num = (Integer) VVpVRy.eszJ2B0a.dUI84().get(((ItemData) indexedValue.getValue()).getItemType());
                iIntValue2 += num != null ? num.intValue() : 0;
                if (iIntValue2 > 3) {
                    break;
                }
                arrayList3.add(Integer.valueOf(indexedValue.getIndex()));
            }
            arrayList2.add(arrayList3);
            i10 = iMin;
        }
        SfUiState uiState = view.getUiState();
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (List list2 : arrayList2) {
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it4 = list2.iterator();
            while (it4.hasNext()) {
                arrayList5.add(Db.JQAVH.aXYSYCVY(Integer.valueOf(((Number) it4.next()).intValue())));
            }
            arrayList4.add(new JsonArray(arrayList5));
        }
        uiState.zPJpxWz(SFConstants.COLUMN_ARRAY, new JsonArray(arrayList4));
        return true;
    }
}
