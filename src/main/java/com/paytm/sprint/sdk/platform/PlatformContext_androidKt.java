package com.paytm.sprint.sdk.platform;

import android.content.Context;
import com.paytm.sprint.sdk.SprintConfig;
import com.paytm.sprint.sdk.SprintSDK;
import com.paytm.sprint.sdk.sdui.actions.PlatformActionExecutor;
import com.paytm.sprint.sdk.sdui.platform.PlatformJsonLoader;
import com.paytm.sprint.sdk.sdui.platform.UrlPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0001\u001a\u001a\u0010\u0006\u001a\u00020\u0004*\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\t\u001a\f\u0010\n\u001a\u0004\u0018\u00010\u0002*\u00020\u0007\u001a\n\u0010\u000b\u001a\u00020\u0002*\u00020\u0007¨\u0006\f"}, d2 = {"toPlatformContext", "Lcom/paytm/sprint/sdk/platform/PlatformContext;", "Landroid/content/Context;", "initializePlatformComponents", "", "context", "init", "Lcom/paytm/sprint/sdk/SprintSDK;", "config", "Lcom/paytm/sprint/sdk/SprintConfig;", "getAndroidContext", "requireAndroidContext", "sprint-sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PlatformContext_androidKt {
    public static final Context getAndroidContext(SprintSDK sprintSDK) {
        Intrinsics.checkNotNullParameter(sprintSDK, "<this>");
        PlatformContext context = PlatformContextHolder.INSTANCE.getContext();
        if (context != null) {
            return context.getApplicationContext();
        }
        return null;
    }

    public static final void init(SprintSDK sprintSDK, Context context, SprintConfig config) {
        Intrinsics.checkNotNullParameter(sprintSDK, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        sprintSDK.init(toPlatformContext(context), config);
    }

    public static final void initializePlatformComponents(PlatformContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        PlatformJsonLoader.INSTANCE.initialize(applicationContext);
        UrlPreferences.INSTANCE.initialize(applicationContext);
        PlatformActionExecutor.INSTANCE.initialize(applicationContext);
    }

    public static final Context requireAndroidContext(SprintSDK sprintSDK) {
        Intrinsics.checkNotNullParameter(sprintSDK, "<this>");
        return PlatformContextHolder.INSTANCE.requireContext().getApplicationContext();
    }

    public static final PlatformContext toPlatformContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return new PlatformContext(context);
    }
}
