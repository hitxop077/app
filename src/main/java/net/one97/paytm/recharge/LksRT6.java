package net.one97.paytm.recharge;

import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.gtm.GTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class LksRT6 implements Pl.LNd998w {
    @Override // Pl.LNd998w
    public boolean getBoolean(String key, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        return GTMLoader.pGHyP().mK94T(key, z10);
    }

    @Override // Pl.LNd998w
    public boolean getBooleanFromContainer4(String key, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        return GTMLoader.pGHyP().mK94T(key, z10);
    }

    @Override // Pl.LNd998w
    public int getInteger(String key, int i10) {
        Intrinsics.checkNotNullParameter(key, "key");
        return GTMLoader.pGHyP().pIeOLUO0(key, i10);
    }

    @Override // Pl.LNd998w
    public String getString(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return GTMLoader.pGHyP().mO2eijT(key);
    }

    @Override // Pl.LNd998w
    public String getStringFromContainer2(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return GTMLoader.pGHyP().zY0gbzI(key);
    }

    @Override // Pl.LNd998w
    public String getStringFromContainer4(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return GTMLoader.pGHyP().mO2eijT(key);
    }

    @Override // Pl.LNd998w
    public boolean isGTMContainerInitialized() {
        return true;
    }

    @Override // Pl.LNd998w
    public Integer getInteger(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return Integer.valueOf(GTMLoader.pGHyP().k1RnCK1W(key));
    }

    @Override // Pl.LNd998w
    public String getString(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr(key, value);
        Intrinsics.checkNotNullExpressionValue(strKHUok5hr, "getString(...)");
        return strKHUok5hr;
    }
}
