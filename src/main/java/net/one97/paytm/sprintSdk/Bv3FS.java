package net.one97.paytm.sprintSdk;

import com.paytm.sprint.sdk.gtm.SprintGTMDelegate;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.gtm.GTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Bv3FS implements SprintGTMDelegate {
    @Override // com.paytm.sprint.sdk.gtm.SprintGTMDelegate
    public boolean getBoolean(String key, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        return GTMLoader.pGHyP().mK94T(key, z10);
    }

    @Override // com.paytm.sprint.sdk.gtm.SprintGTMDelegate
    public int getInt(String key, int i10) {
        Intrinsics.checkNotNullParameter(key, "key");
        return GTMLoader.pGHyP().pIeOLUO0(key, i10);
    }

    @Override // com.paytm.sprint.sdk.gtm.SprintGTMDelegate
    public String getString(String key, String defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr(key, defaultValue);
        return strKHUok5hr == null ? defaultValue : strKHUok5hr;
    }
}
