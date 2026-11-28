package net.one97.storefront.utils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lnet/one97/storefront/utils/SmartGrid2XNSanitizer;", "", "<init>", "()V", "isValidAndApply", "", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmartGrid2XNSanitizer {
    public static final int $stable = 0;
    public static final SmartGrid2XNSanitizer INSTANCE = new SmartGrid2XNSanitizer();

    private SmartGrid2XNSanitizer() {
    }

    @JvmStatic
    public static final boolean isValidAndApply(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ArrayList<View> subViews = view.getSubViews();
        int i10 = 0;
        if (subViews == null || subViews.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<View> it2 = subViews.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            View next = it2.next();
            if (next != null && ViewHolderFactory.TYPE_SUBVIEW_SMART_CARD_TI.equals(next.getType())) {
                List<Item> items = next.getItems();
                List<Item> list = items;
                if (list != null && !list.isEmpty() && items.size() >= 2) {
                    arrayList.add(new SmartGrid2XNCardRow(next, CollectionsKt.take(items, 2)));
                }
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        if (arrayList.size() % 2 != 0) {
            arrayList = new ArrayList(CollectionsKt.dropLast(arrayList, 1));
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it3 = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
        while (it3.hasNext()) {
            Object next2 = it3.next();
            Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
            SmartGrid2XNCardRow smartGrid2XNCardRow = (SmartGrid2XNCardRow) next2;
            smartGrid2XNCardRow.getSubView().setItems(new ArrayList(smartGrid2XNCardRow.getItems()));
        }
        for (Object obj : arrayList) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            for (Item item : ((SmartGrid2XNCardRow) obj).getItems()) {
                HashMap<Object, Object> stateMap = item.getStateMap();
                Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
                stateMap.put(SFConstants.COMBO_SUBVIEW_INDEX, Integer.valueOf(i10));
                item.setItemListSize(2);
            }
            i10 = i11;
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            arrayList2.add(((SmartGrid2XNCardRow) it4.next()).getSubView());
        }
        view.setSubViews(new ArrayList<>(arrayList2));
        HashMap<Object, Object> stateMap2 = view.getStateMap();
        Intrinsics.checkNotNullExpressionValue(stateMap2, "getStateMap(...)");
        stateMap2.put(SFConstants.SMART_GRID_2XN_CARDS, new ArrayList(arrayList));
        return true;
    }
}
