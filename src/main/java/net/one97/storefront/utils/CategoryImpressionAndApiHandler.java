package net.one97.storefront.utils;

import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0016\u001a\u00020\u0017R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0006\"\u0004\b\n\u0010\bR*\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R*\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012¨\u0006\u0018"}, d2 = {"Lnet/one97/storefront/utils/CategoryImpressionAndApiHandler;", "", "<init>", "()V", "isFirstApiCallFromShowMore", "", "()Z", "setFirstApiCallFromShowMore", "(Z)V", "isFirstApiCallFromCategoryPopup", "setFirstApiCallFromCategoryPopup", "showMoreImpressionsData", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "getShowMoreImpressionsData", "()Ljava/util/HashSet;", "setShowMoreImpressionsData", "(Ljava/util/HashSet;)V", "categoryPopupImpressionsData", "getCategoryPopupImpressionsData", "setCategoryPopupImpressionsData", "resetAll", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CategoryImpressionAndApiHandler {
    public static final CategoryImpressionAndApiHandler INSTANCE = new CategoryImpressionAndApiHandler();
    private static boolean isFirstApiCallFromShowMore = true;
    private static boolean isFirstApiCallFromCategoryPopup = true;
    private static HashSet<String> showMoreImpressionsData = new HashSet<>();
    private static HashSet<String> categoryPopupImpressionsData = new HashSet<>();
    public static final int $stable = 8;

    private CategoryImpressionAndApiHandler() {
    }

    public final HashSet<String> getCategoryPopupImpressionsData() {
        return categoryPopupImpressionsData;
    }

    public final HashSet<String> getShowMoreImpressionsData() {
        return showMoreImpressionsData;
    }

    public final boolean isFirstApiCallFromCategoryPopup() {
        return isFirstApiCallFromCategoryPopup;
    }

    public final boolean isFirstApiCallFromShowMore() {
        return isFirstApiCallFromShowMore;
    }

    public final void resetAll() {
        isFirstApiCallFromShowMore = true;
        isFirstApiCallFromCategoryPopup = true;
        showMoreImpressionsData.clear();
        categoryPopupImpressionsData.clear();
    }

    public final void setCategoryPopupImpressionsData(HashSet<String> hashSet) {
        Intrinsics.checkNotNullParameter(hashSet, "<set-?>");
        categoryPopupImpressionsData = hashSet;
    }

    public final void setFirstApiCallFromCategoryPopup(boolean z10) {
        isFirstApiCallFromCategoryPopup = z10;
    }

    public final void setFirstApiCallFromShowMore(boolean z10) {
        isFirstApiCallFromShowMore = z10;
    }

    public final void setShowMoreImpressionsData(HashSet<String> hashSet) {
        Intrinsics.checkNotNullParameter(hashSet, "<set-?>");
        showMoreImpressionsData = hashSet;
    }
}
