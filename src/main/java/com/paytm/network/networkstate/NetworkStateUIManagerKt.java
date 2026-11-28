package com.paytm.network.networkstate;

import java.util.HashSet;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\"!\u0010\u0000\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"slowNetUIShownScreens", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "getSlowNetUIShownScreens", "()Ljava/util/HashSet;", "networkmodule_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class NetworkStateUIManagerKt {
    private static final HashSet<String> slowNetUIShownScreens = new HashSet<>(5);

    public static final HashSet<String> getSlowNetUIShownScreens() {
        return slowNetUIShownScreens;
    }
}
