package net.one97.paytm.pluginupi.common.model.transaction;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class GU39Hcg extends net.one97.paytm.pluginupi.common.model.SFMiYa {
    public static final int $stable = 0;
    private final String action;
    private final String feature;

    public GU39Hcg(String feature, String action) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        Intrinsics.checkNotNullParameter(action, "action");
        this.feature = feature;
        this.action = action;
    }

    public static /* synthetic */ GU39Hcg copy$default(GU39Hcg gU39Hcg, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = gU39Hcg.feature;
        }
        if ((i10 & 2) != 0) {
            str2 = gU39Hcg.action;
        }
        return gU39Hcg.copy(str, str2);
    }

    public final String component1() {
        return this.feature;
    }

    public final String component2() {
        return this.action;
    }

    public final GU39Hcg copy(String feature, String action) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        Intrinsics.checkNotNullParameter(action, "action");
        return new GU39Hcg(feature, action);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GU39Hcg)) {
            return false;
        }
        GU39Hcg gU39Hcg = (GU39Hcg) obj;
        return Intrinsics.areEqual(this.feature, gU39Hcg.feature) && Intrinsics.areEqual(this.action, gU39Hcg.action);
    }

    public final String getAction() {
        return this.action;
    }

    public final String getFeature() {
        return this.feature;
    }

    public int hashCode() {
        return (this.feature.hashCode() * 31) + this.action.hashCode();
    }

    public String toString() {
        return "FeatureActionMapping(feature=" + this.feature + ", action=" + this.action + ")";
    }
}
