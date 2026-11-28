package com.paytm.sprint.sdk.platform;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/paytm/sprint/sdk/platform/PlatformContext;", "", "androidContext", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getAndroidContext", "()Landroid/content/Context;", "applicationContext", "getApplicationContext", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlatformContext {
    public static final int $stable = 8;
    private final Context androidContext;

    public PlatformContext(Context androidContext) {
        Intrinsics.checkNotNullParameter(androidContext, "androidContext");
        this.androidContext = androidContext;
    }

    public final Context getAndroidContext() {
        return this.androidContext;
    }

    public final Context getApplicationContext() {
        Context applicationContext = this.androidContext.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return applicationContext;
    }
}
