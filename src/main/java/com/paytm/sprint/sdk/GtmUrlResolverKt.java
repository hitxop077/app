package com.paytm.sprint.sdk;

import com.paytm.sprint.sdk.gtm.SprintGTMDelegate;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a/\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0000¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"resolveUrlFromDirectOrTag", "Lkotlin/Result;", "", "directUrl", "urlTag", "configName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;", "sprint-sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class GtmUrlResolverKt {
    public static final Object resolveUrlFromDirectOrTag(String str, String str2, String configName) {
        Intrinsics.checkNotNullParameter(configName, "configName");
        if (str2 == null || StringsKt.isBlank(str2)) {
            if (str != null && !StringsKt.isBlank(str)) {
                return Result.m429constructorimpl(str);
            }
            Result.Companion companion = Result.INSTANCE;
            return Result.m429constructorimpl(ResultKt.createFailure(new IllegalStateException("Missing URL for " + configName + ". Either direct URL or GTM tag must be provided.")));
        }
        SprintConfig config = SprintSDK.INSTANCE.getConfig();
        SprintGTMDelegate gtmDelegate = config != null ? config.getGtmDelegate() : null;
        if (gtmDelegate == null) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m429constructorimpl(ResultKt.createFailure(new IllegalStateException("GTM delegate not configured. Cannot resolve URL from tag '" + str2 + "' for " + configName + ". Please configure GTM delegate in SprintConfig.")));
        }
        try {
            String string = gtmDelegate.getString(str2, "");
            if (!StringsKt.isBlank(string)) {
                return Result.m429constructorimpl(string);
            }
            Result.Companion companion3 = Result.INSTANCE;
            return Result.m429constructorimpl(ResultKt.createFailure(new IllegalStateException("GTM tag '" + str2 + "' returned empty URL for " + configName + ". Tag may not be configured in GTM.")));
        } catch (Exception e10) {
            Result.Companion companion4 = Result.INSTANCE;
            return Result.m429constructorimpl(ResultKt.createFailure(new IllegalStateException("Failed to fetch URL from GTM for tag '" + str2 + "' (" + configName + "): " + e10.getMessage())));
        }
    }
}
