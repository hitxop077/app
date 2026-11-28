package Fn;

import En.ItemData;
import En.JmXmcSi;
import Gn.Gyx10a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR implements VVpVRy {
    public static final MY3jR eszJ2B0a = new MY3jR();

    @Override // Fn.VVpVRy
    public boolean aXYSYCVY(JmXmcSi view, ItemData item, boolean z10) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(item, "item");
        return true;
    }

    @Override // Fn.VVpVRy
    public boolean eszJ2B0a(JmXmcSi parent, JmXmcSi sub, Gyx10a verticalData, Gn.SFMiYa reco, long j10, boolean z10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(sub, "sub");
        Intrinsics.checkNotNullParameter(verticalData, "verticalData");
        Intrinsics.checkNotNullParameter(reco, "reco");
        if (!Lx1jI.eszJ2B0a.eszJ2B0a(sub.getPropertiesMap(), verticalData)) {
            return false;
        }
        if (z10 && In.AAnYcst.eszJ2B0a.aXYSYCVY(SFMiYa.eLbhX59K(sub, "expiry"), j10)) {
            return false;
        }
        In.HicDZW hicDZW = In.HicDZW.eszJ2B0a;
        if (hicDZW.aXYSYCVY(sub) || hicDZW.eszJ2B0a(sub)) {
            return true;
        }
        return !sub.getItems().isEmpty();
    }
}
