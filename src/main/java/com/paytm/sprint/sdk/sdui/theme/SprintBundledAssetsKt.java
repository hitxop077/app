package com.paytm.sprint.sdk.sdui.theme;

import androidx.compose.foundation.O5Z56VT6;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.SFMiYa;
import com.paytm.sprint.sdk.SprintConfig;
import com.paytm.sprint.sdk.SprintSDK;
import com.paytm.sprint.sdk.asset.SprintAssetResolver;
import com.paytm.sprint.sdk.color.SprintColorDelegate;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.auth.OAuthDataProviderImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u001a?\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00070\u0006H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u000f\u0010\u000b\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"", "name", "", OAuthDataProviderImpl.IS_DARK_MODE, "Lcom/paytm/sprint/sdk/asset/SprintAssetResolver;", "resolver", "Lkotlin/Function1;", "", "lookup", "resolveBundledAsset", "(Ljava/lang/String;ZLcom/paytm/sprint/sdk/asset/SprintAssetResolver;Lkotlin/jvm/functions/Function1;)Ljava/lang/Integer;", "isSprintHostDark", "(Landroidx/compose/runtime/SFMiYa;I)Z", "sprint-sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SprintBundledAssetsKt {
    public static final boolean isSprintHostDark(SFMiYa sFMiYa, int i10) {
        SprintColorDelegate colorDelegate;
        sFMiYa.rJCQt16(-899138493);
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(-899138493, i10, -1, "com.paytm.sprint.sdk.sdui.theme.isSprintHostDark (SprintBundledAssets.kt:34)");
        }
        SprintConfig config = SprintSDK.INSTANCE.getConfig();
        Boolean boolValueOf = (config == null || (colorDelegate = config.getColorDelegate()) == null) ? null : Boolean.valueOf(colorDelegate.isDarkMode());
        boolean zEszJ2B0a = boolValueOf == null ? O5Z56VT6.eszJ2B0a(sFMiYa, 0) : boolValueOf.booleanValue();
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return zEszJ2B0a;
    }

    public static final Integer resolveBundledAsset(String name, boolean z10, SprintAssetResolver sprintAssetResolver, Function1<? super String, Integer> lookup) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(lookup, "lookup");
        Object objResolveAsset = sprintAssetResolver != null ? sprintAssetResolver.resolveAsset(name, z10) : null;
        Integer num = objResolveAsset instanceof Integer ? (Integer) objResolveAsset : null;
        if (num == null || num.intValue() == 0) {
            num = null;
        }
        if (num != null) {
            return num;
        }
        Integer numInvoke = lookup.invoke(name);
        return numInvoke.intValue() != 0 ? numInvoke : null;
    }
}
