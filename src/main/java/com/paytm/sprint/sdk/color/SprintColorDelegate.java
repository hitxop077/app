package com.paytm.sprint.sdk.color;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.auth.OAuthDataProviderImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/paytm/sprint/sdk/color/SprintColorDelegate;", "", OAuthDataProviderImpl.IS_DARK_MODE, "", "resolveColorToken", "token", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SprintColorDelegate {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static Object resolveColorToken(SprintColorDelegate sprintColorDelegate, String token) {
            Intrinsics.checkNotNullParameter(token, "token");
            return null;
        }
    }

    boolean isDarkMode();

    Object resolveColorToken(String token);
}
