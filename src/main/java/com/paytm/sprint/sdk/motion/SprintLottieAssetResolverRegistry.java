package com.paytm.sprint.sdk.motion;

import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nJ\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\r2\u0006\u0010\u000b\u001a\u00020\nJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000f\u001a\u00020\nR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/paytm/sprint/sdk/motion/SprintLottieAssetResolverRegistry;", "", "<init>", "()V", "resolver", "Lcom/paytm/sprint/sdk/motion/SprintLottieAssetResolver;", "install", "", "uninstall", "resolveLocalAssetPath", "", SFMiYa.SOURCE_PARAM, "localAssetPathCandidates", "", "crossExtensionUrlAlternate", "url", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SprintLottieAssetResolverRegistry {
    private static SprintLottieAssetResolver resolver;
    public static final SprintLottieAssetResolverRegistry INSTANCE = new SprintLottieAssetResolverRegistry();
    public static final int $stable = 8;

    private SprintLottieAssetResolverRegistry() {
    }

    public final String crossExtensionUrlAlternate(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (StringsKt.endsWith(url, ".json", true)) {
            return StringsKt.dropLast(url, 5) + ".lottie";
        }
        if (!StringsKt.endsWith(url, ".lottie", true)) {
            return null;
        }
        return StringsKt.dropLast(url, 7) + ".json";
    }

    public final void install(SprintLottieAssetResolver resolver2) {
        Intrinsics.checkNotNullParameter(resolver2, "resolver");
        resolver = resolver2;
    }

    public final List<String> localAssetPathCandidates(String src) {
        Intrinsics.checkNotNullParameter(src, "src");
        String strResolveLocalAssetPath = resolveLocalAssetPath(src);
        LinkedHashSet linkedHashSetLinkedSetOf = SetsKt.linkedSetOf(strResolveLocalAssetPath);
        if (StringsKt.endsWith(strResolveLocalAssetPath, ".json", true)) {
            linkedHashSetLinkedSetOf.add(StringsKt.dropLast(strResolveLocalAssetPath, 5) + ".lottie");
        } else if (StringsKt.endsWith(strResolveLocalAssetPath, ".lottie", true)) {
            linkedHashSetLinkedSetOf.add(StringsKt.dropLast(strResolveLocalAssetPath, 7) + ".json");
        } else {
            linkedHashSetLinkedSetOf.add(strResolveLocalAssetPath + ".json");
            linkedHashSetLinkedSetOf.add(strResolveLocalAssetPath + ".lottie");
        }
        return CollectionsKt.toList(linkedHashSetLinkedSetOf);
    }

    public final String resolveLocalAssetPath(String src) {
        String strResolveLocalAssetPath;
        String strRemovePrefix;
        Intrinsics.checkNotNullParameter(src, "src");
        String strRemovePrefix2 = StringsKt.removePrefix(src, (CharSequence) "assets/");
        SprintLottieAssetResolver sprintLottieAssetResolver = resolver;
        return (sprintLottieAssetResolver == null || (strResolveLocalAssetPath = sprintLottieAssetResolver.resolveLocalAssetPath(src)) == null || (strRemovePrefix = StringsKt.removePrefix(strResolveLocalAssetPath, (CharSequence) "assets/")) == null) ? strRemovePrefix2 : strRemovePrefix;
    }

    public final void uninstall() {
        resolver = null;
    }
}
