package net.one97.paytm.moneytransfer.sprint.bioauth;

import com.paytm.sprint.sdk.sdui.actions.DefaultStateProvider;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class W7Cnq5 {
    public static final void aXYSYCVY(DefaultStateProvider defaultStateProvider, Map map) {
        String str = (String) map.get("step");
        if (str != null) {
            defaultStateProvider.setValue("step", str);
        }
        String str2 = (String) map.get("ctaLoading");
        if (str2 != null) {
            defaultStateProvider.setValue("ctaLoading", str2);
        }
        String str3 = (String) map.get("landingTitle");
        if (str3 != null) {
            defaultStateProvider.setValue("landingTitle", str3);
        }
    }
}
