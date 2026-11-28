package com.paytm.sprint.sdk;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0000\u001a\u001c\u0010\u0003\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0006H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"SHEET_SKIP_HALF_EXPANDED_EXTRA_KEY", "", "SHEET_HEIGHT_EXTRA_KEY", "shouldSkipCollapsedForSwipeDismiss", "", p497q7.SFMiYa.EXTRAS, "", "sprint-sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BottomSheetDismissPolicyKt {
    public static final String SHEET_HEIGHT_EXTRA_KEY = "sheet_height";
    public static final String SHEET_SKIP_HALF_EXPANDED_EXTRA_KEY = "sheet_skip_half_expanded";

    public static final boolean shouldSkipCollapsedForSwipeDismiss(Map<String, String> extras) {
        Intrinsics.checkNotNullParameter(extras, "extras");
        return Intrinsics.areEqual(extras.get(SHEET_SKIP_HALF_EXPANDED_EXTRA_KEY), "true") || Intrinsics.areEqual(extras.get(SHEET_HEIGHT_EXTRA_KEY), "wrap_content");
    }
}
