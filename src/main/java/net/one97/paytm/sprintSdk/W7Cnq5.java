package net.one97.paytm.sprintSdk;

import com.paytm.sprint.sdk.color.SprintColorDelegate;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.app.CJRJarvisApplication;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class W7Cnq5 implements SprintColorDelegate {
    @Override // com.paytm.sprint.sdk.color.SprintColorDelegate
    public boolean isDarkMode() {
        return CJRJarvisApplication.INSTANCE.ivfTYNl();
    }

    @Override // com.paytm.sprint.sdk.color.SprintColorDelegate
    public Object resolveColorToken(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        return GU39Hcg.eszJ2B0a.eszJ2B0a(token, isDarkMode());
    }
}
