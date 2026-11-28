package com.paytm.sprint.sdk.sdui.engine;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u001e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003\u001a,\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\u00010\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r¨\u0006\u000e"}, d2 = {"shouldLoadMore", "", "lastVisibleIndex", "", "totalCount", "prefetchDistance", "readInitialPaginationState", "Lkotlin/Pair;", "", "bindValue", "Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "storeAtWrapperPath", "pagination", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$PaginationConfig;", "sprint-sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ListPaginationControllerKt {
    public static final Pair<String, Boolean> readInitialPaginationState(BindsValue bindValue, String storeAtWrapperPath, LayoutComponent.PaginationConfig pagination) {
        Intrinsics.checkNotNullParameter(bindValue, "bindValue");
        Intrinsics.checkNotNullParameter(storeAtWrapperPath, "storeAtWrapperPath");
        Intrinsics.checkNotNullParameter(pagination, "pagination");
        String string = StringsKt.trim((CharSequence) bindValue.resolveString("{" + storeAtWrapperPath + "." + pagination.getNextCursorField() + "}")).toString();
        if (StringsKt.isBlank(string)) {
            string = null;
        }
        String string2 = StringsKt.trim((CharSequence) bindValue.resolveString("{" + storeAtWrapperPath + "." + pagination.getHasMoreField() + "}")).toString();
        boolean z10 = true;
        if (StringsKt.equals(string2, SDKConstants.FALSE, true) || (!StringsKt.equals(string2, "true", true) && string == null)) {
            z10 = false;
        }
        return TuplesKt.to(string, Boolean.valueOf(z10));
    }

    public static final boolean shouldLoadMore(int i10, int i11, int i12) {
        if (i11 > 0 && i10 >= 0) {
            if (i12 < 0) {
                i12 = 0;
            }
            if (i10 >= (i11 - 1) - i12) {
                return true;
            }
        }
        return false;
    }
}
