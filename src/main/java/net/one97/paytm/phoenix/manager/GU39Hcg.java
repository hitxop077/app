package net.one97.paytm.phoenix.manager;

import Fi.JQAVH;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class GU39Hcg implements JQAVH {
    public final ConcurrentHashMap eszJ2B0a = new ConcurrentHashMap();

    @Override // Fi.JQAVH
    public void aXYSYCVY(String providerName, Object providerClass) {
        Intrinsics.checkNotNullParameter(providerName, "providerName");
        Intrinsics.checkNotNullParameter(providerClass, "providerClass");
        if (!this.eszJ2B0a.containsKey(providerName)) {
            this.eszJ2B0a.put(providerName, providerClass);
            return;
        }
        PhoenixCommonUtils.eszJ2B0a.rD35B("Provider with name " + providerName + " already exists. \nDuplicate provider class: " + providerClass);
    }

    @Override // Fi.JQAVH
    public boolean eLbhX59K(String providerName) {
        Intrinsics.checkNotNullParameter(providerName, "providerName");
        return this.eszJ2B0a.remove(providerName) != null;
    }

    @Override // Fi.JQAVH
    public Object eszJ2B0a(String providerName) {
        Intrinsics.checkNotNullParameter(providerName, "providerName");
        return this.eszJ2B0a.get(providerName);
    }
}
