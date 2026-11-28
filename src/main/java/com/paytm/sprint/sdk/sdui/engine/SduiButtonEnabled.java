package com.paytm.sprint.sdk.sdui.engine;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/SduiButtonEnabled;", "", "<init>", "()V", "fromResolved", "", "resolved", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SduiButtonEnabled {
    public static final int $stable = 0;
    public static final SduiButtonEnabled INSTANCE = new SduiButtonEnabled();

    private SduiButtonEnabled() {
    }

    public final boolean fromResolved(String resolved) {
        Intrinsics.checkNotNullParameter(resolved, "resolved");
        String string = StringsKt.trim((CharSequence) resolved).toString();
        return (string.length() == 0 || StringsKt.equals(string, SDKConstants.FALSE, true)) ? false : true;
    }
}
