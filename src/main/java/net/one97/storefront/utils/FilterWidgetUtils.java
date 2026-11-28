package net.one97.storefront.utils;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import net.one97.storefront.R;
import net.one97.storefront.modal.grid.CJRFilterItem;
import net.one97.storefront.modal.grid.CJRFilterValue;
import net.one97.storefront.modal.grid.CJRFrontEndFilter;
import net.one97.storefront.modal.grid.CJRSortingKeys;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class FilterWidgetUtils {
    private static final String CATEGORY_FILTER_TITLE = "Category";
    private static final String SORT_FILTER_TITLE = "Sort";
    public static final List<CJRFilterItem> VALID_FILTER_ITEMS;

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CJRFilterItem("linear-rectangular"));
        arrayList.add(new CJRFilterItem("range-slider"));
        arrayList.add(new CJRFilterItem(SFConstants.RADIO_BUTTON));
        VALID_FILTER_ITEMS = arrayList;
    }

    private FilterWidgetUtils() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List, java.util.List<net.one97.storefront.modal.grid.CJRFilterItem>] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
    public static void appendCategory(List<CJRFrontEndFilter> list, List<CJRFilterItem> list2, String str) {
        if (isCategoryAppendRequired(list, list2)) {
            CJRFilterItem cJRFilterItem = new CJRFilterItem();
            cJRFilterItem.setTitle(CATEGORY_FILTER_TITLE);
            cJRFilterItem.setType(p497q7.SFMiYa.FILTER_TYPE_TREE);
            cJRFilterItem.setDisplayValue(str);
            ArrayList arrayList = new ArrayList();
            if (list2 == 0 || list2.isEmpty() || !((CJRFilterItem) list2.get(0)).getTitle().equals(SORT_FILTER_TITLE)) {
                arrayList.add(0, cJRFilterItem);
            } else {
                arrayList.add((CJRFilterItem) list2.get(0));
                list2.remove(0);
                arrayList.add(1, cJRFilterItem);
            }
            if (list2 == 0) {
                list2 = new ArrayList<>();
            }
            arrayList.addAll(list2);
            list2.clear();
            list2.addAll(arrayList);
        }
    }

    public static void appendSortFilter(List<CJRFilterItem> list, List<CJRSortingKeys> list2) {
        if (list2 == null || list2.size() <= 0 || list == null) {
            return;
        }
        if (list.isEmpty() || !list.get(0).getTitle().equals(SORT_FILTER_TITLE)) {
            CJRFilterItem cJRFilterItem = new CJRFilterItem();
            cJRFilterItem.setTitle(SORT_FILTER_TITLE);
            list.add(0, cJRFilterItem);
        }
    }

    public static List<CJRFilterItem> filterToggle(int i10, List<CJRFilterItem> list) {
        int i11 = 0;
        while (i11 < list.size()) {
            list.get(i11).setToggleChecked(i11 == i10);
            i11++;
        }
        return list;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003f  */
    public static String getCategoryDisplayName(Context context, List<CJRFrontEndFilter> list) {
        String string = context.getResources().getString(R.string.filter_fixed_value);
        if (list != null) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                List<CJRFilterValue> appliedFrontEndFiltersList = list.get(i10).getAppliedFrontEndFiltersList();
                if (appliedFrontEndFiltersList != null && appliedFrontEndFiltersList.size() > 0) {
                    int size = appliedFrontEndFiltersList.size();
                    if (size <= 2) {
                        int i11 = size - 1;
                        if (appliedFrontEndFiltersList.get(i11) != null) {
                            string = appliedFrontEndFiltersList.get(i11).getName();
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("(");
                            sb2.append(size - 1);
                            sb2.append(")");
                            string = sb2.toString();
                        }
                    } else {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("(");
                        sb3.append(size - 1);
                        sb3.append(")");
                        string = sb3.toString();
                    }
                }
            }
        }
        return string;
    }

    private static boolean isCategoryAppendRequired(List<CJRFrontEndFilter> list, List<CJRFilterItem> list2) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        if (list2 != null && !list2.isEmpty()) {
            int iMin = Math.min(1, list2.size() - 1);
            for (int i10 = 0; i10 <= iMin; i10++) {
                if (CATEGORY_FILTER_TITLE.equalsIgnoreCase(list2.get(i10).getTitle())) {
                    return false;
                }
            }
        }
        return true;
    }

    private static boolean isFaultyFilter(CJRFilterItem cJRFilterItem) {
        return cJRFilterItem == null || cJRFilterItem.getFilterValues() == null || cJRFilterItem.getFilterValues().size() == 0;
    }

    public static void sanitizeFilterUtils(List<CJRFilterItem> list) {
        int size = list != null ? list.size() : 0;
        if (list != null) {
            for (int i10 = size - 1; i10 >= 0; i10--) {
                if (isFaultyFilter(list.get(i10))) {
                    list.remove(i10);
                }
            }
        }
    }
}
