package net.one97.storefront.utils;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.view.viewholder.SmartCard2XNV3VH;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0007H\u0002J\u0016\u0010\u0016\u001a\u00020\u00072\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002J$\u0010\u001a\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001b2\u0006\u0010\u0014\u001a\u00020\u0011H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00070\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lnet/one97/storefront/utils/SmartCarouselCard2XNSanitizer;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "REQUIRED_COLUMN_COUNT", "", "ALLOWED_COLUMN_WEIGHTS", "", "MIN_CAROUSEL_ITEM_COUNT", "MAX_CAROUSEL_ITEM_COUNT", "VALID_ITEM_TYPES", "", "isValidAndApply", "", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "logColumnRejection", "", "subView", "index", "columnItemWeightSum", "items", "", "Lnet/one97/storefront/modal/sfcommon/Item;", "validColumnItems", "Lkotlin/Pair;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmartCarouselCard2XNSanitizer {
    private static final int MAX_CAROUSEL_ITEM_COUNT = 4;
    private static final int MIN_CAROUSEL_ITEM_COUNT = 3;
    private static final int REQUIRED_COLUMN_COUNT = 2;
    private static final String TAG = "SmartCarouselCard2XNSanitizer";
    public static final SmartCarouselCard2XNSanitizer INSTANCE = new SmartCarouselCard2XNSanitizer();
    private static final Set<Integer> ALLOWED_COLUMN_WEIGHTS = SetsKt.setOf((Object[]) new Integer[]{2, 3});
    private static final Map<String, Integer> VALID_ITEM_TYPES = SmartCard2XNV3VH.INSTANCE.getVIEWTYPE_MAP();
    public static final int $stable = 8;

    private SmartCarouselCard2XNSanitizer() {
    }

    private final int columnItemWeightSum(List<? extends Item> items) {
        Iterator<T> it2 = items.iterator();
        int iIntValue = 0;
        while (it2.hasNext()) {
            Integer num = VALID_ITEM_TYPES.get(((Item) it2.next()).getItemType());
            iIntValue += num != null ? num.intValue() : 0;
        }
        return iIntValue;
    }

    @JvmStatic
    public static final boolean isValidAndApply(View view) {
        ArrayList<View> subViews;
        Intrinsics.checkNotNullParameter(view, "view");
        List<Item> items = view.getItems();
        List<Item> list = items;
        if (list != null && !list.isEmpty() && items.size() >= 3 && (subViews = view.getSubViews()) != null && !subViews.isEmpty() && subViews.size() >= 2) {
            View view2 = subViews.get(0);
            View view3 = subViews.get(1);
            if (view2 != null && view3 != null) {
                SmartCarouselCard2XNSanitizer smartCarouselCard2XNSanitizer = INSTANCE;
                Pair<List<Item>, Integer> pairValidColumnItems = smartCarouselCard2XNSanitizer.validColumnItems(view2);
                if (pairValidColumnItems == null) {
                    smartCarouselCard2XNSanitizer.logColumnRejection(view2, 0);
                    return false;
                }
                Pair<List<Item>, Integer> pairValidColumnItems2 = smartCarouselCard2XNSanitizer.validColumnItems(view3);
                if (pairValidColumnItems2 == null) {
                    smartCarouselCard2XNSanitizer.logColumnRejection(view3, 1);
                    return false;
                }
                List<Item> listComponent1 = pairValidColumnItems.component1();
                int iIntValue = pairValidColumnItems.component2().intValue();
                List<Item> listComponent2 = pairValidColumnItems2.component1();
                if (iIntValue != pairValidColumnItems2.component2().intValue()) {
                    return false;
                }
                if (items.size() > 4) {
                    view.setItems(new ArrayList(CollectionsKt.take(items, 4)));
                }
                view2.setItems(new ArrayList(listComponent1));
                view3.setItems(new ArrayList(listComponent2));
                view.setSubViews(CollectionsKt.arrayListOf(view2, view3));
                return true;
            }
        }
        return false;
    }

    private final void logColumnRejection(View subView, int index) {
        if (StringsKt.equals(ViewHolderFactory.TYPE_CARD_2XN_SUBVIEW, subView.getType(), true)) {
            Objects.toString(ALLOWED_COLUMN_WEIGHTS);
        } else {
            subView.getType();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Pair<List<Item>, Integer> validColumnItems(View subView) {
        List<? extends Item> listEmptyList;
        if (!StringsKt.equals(ViewHolderFactory.TYPE_CARD_2XN_SUBVIEW, subView.getType(), true)) {
            return null;
        }
        List<Item> items = subView.getItems();
        if (items != null) {
            listEmptyList = new ArrayList<>();
            for (Object obj : items) {
                if (VALID_ITEM_TYPES.containsKey(((Item) obj).getItemType())) {
                    listEmptyList.add(obj);
                }
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        int iColumnItemWeightSum = columnItemWeightSum(listEmptyList);
        if (listEmptyList.isEmpty() || !ALLOWED_COLUMN_WEIGHTS.contains(Integer.valueOf(iColumnItemWeightSum))) {
            return null;
        }
        return TuplesKt.to(listEmptyList, Integer.valueOf(iColumnItemWeightSum));
    }
}
