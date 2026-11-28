package com.paytm.sprint.sdk;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"MODAL_HEIGHT_LOG_TAG", "", "logModalHeight", "", "message", "sprint-sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SprintModalHeightCacheKt {
    public static final String MODAL_HEIGHT_LOG_TAG = "SprintModalHeight";

    public static final void logModalHeight(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        SprintConfig config = SprintSDK.INSTANCE.getConfig();
        if (config != null) {
            config.getEnableLogging();
        }
    }
}
