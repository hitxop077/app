package com.paytm.sprint.sdk.font;

import com.paytm.sprint.sdk.sdui.theme.FontDefaults;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jm\u0010\t\u001a\u0004\u0018\u0001H\n\"\b\b\u0000\u0010\n*\u00020\u00012\b\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u0001H\n0\r2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u0001H\n0\r2\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\n0\u00102\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\n0\u0010¢\u0006\u0002\u0010\u0012R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/paytm/sprint/sdk/font/SprintFontFamilyResolver;", "", "<init>", "()V", "BUILT_IN_NAMES", "", "", "getBUILT_IN_NAMES", "()Ljava/util/Set;", "resolve", "T", "name", "fromHost", "Lkotlin/Function1;", "builtIn", "hostDefault", "Lkotlin/Function0;", "sdkDefault", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SprintFontFamilyResolver {
    public static final SprintFontFamilyResolver INSTANCE = new SprintFontFamilyResolver();
    private static final Set<String> BUILT_IN_NAMES = SetsKt.setOf((Object[]) new String[]{FontDefaults.DEFAULT_FONT_FAMILY, "default", "system", "sans-serif", "serif", "monospace", "cursive"});
    public static final int $stable = 8;

    private SprintFontFamilyResolver() {
    }

    public final Set<String> getBUILT_IN_NAMES() {
        return BUILT_IN_NAMES;
    }

    public final <T> T resolve(String name, Function1<? super String, ? extends T> fromHost, Function1<? super String, ? extends T> builtIn, Function0<? extends T> hostDefault, Function0<? extends T> sdkDefault) {
        T tInvoke;
        String string;
        Intrinsics.checkNotNullParameter(fromHost, "fromHost");
        Intrinsics.checkNotNullParameter(builtIn, "builtIn");
        Intrinsics.checkNotNullParameter(hostDefault, "hostDefault");
        Intrinsics.checkNotNullParameter(sdkDefault, "sdkDefault");
        String str = null;
        if (name != null && (string = StringsKt.trim((CharSequence) name).toString()) != null && string.length() > 0) {
            str = string;
        }
        if (str != null) {
            T tInvoke2 = fromHost.invoke(str);
            if (tInvoke2 != null) {
                return tInvoke2;
            }
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (BUILT_IN_NAMES.contains(lowerCase) && (tInvoke = builtIn.invoke(lowerCase)) != null) {
                return tInvoke;
            }
        }
        T tInvoke3 = hostDefault.invoke();
        return tInvoke3 == null ? sdkDefault.invoke() : tInvoke3;
    }
}
