package net.one97.paytm.sprintSdk;

import android.os.Bundle;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.sprint.sdk.navigation.NavigationCallback;
import com.paytm.sprint.sdk.navigation.SprintNavigationDelegateCallback;
import com.paytm.sprint.sdk.platform.PlatformContext;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class SFMiYa extends SprintNavigationDelegateCallback {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class MY3jR implements net.one97.paytm.deeplink.Jg4Z0Io9 {
        public final /* synthetic */ NavigationCallback eszJ2B0a;

        public MY3jR(NavigationCallback navigationCallback) {
            this.eszJ2B0a = navigationCallback;
        }

        @Override // net.one97.paytm.deeplink.Jg4Z0Io9
        public void eszJ2B0a(String str, Bundle bundle, net.one97.paytm.deeplink.JmXmcSi deeplinkResult, CJRCommonNetworkCall.VerticalId verticalId) {
            Intrinsics.checkNotNullParameter(deeplinkResult, "deeplinkResult");
            Intrinsics.checkNotNullParameter(verticalId, "verticalId");
            if (deeplinkResult instanceof net.one97.paytm.deeplink.JmXmcSi.AAnYcst) {
                this.eszJ2B0a.onSuccess(true);
            } else {
                this.eszJ2B0a.onError(new RuntimeException(deeplinkResult.eszJ2B0a()));
            }
        }
    }

    @Override // com.paytm.sprint.sdk.navigation.SprintNavigationDelegateCallback
    public void handleDeeplink(PlatformContext context, String url, NavigationCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Objects.toString(context.getAndroidContext());
        net.one97.paytm.deeplink.Gyx10a.eszJ2B0a.zPJpxWz(context.getAndroidContext(), url, null, new MY3jR(callback));
    }
}
