package p524r4;

import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class Jg4Z0Io9 implements IJRDataModel {
    public static final int $stable = 8;
    private final GU39Hcg filterType;
    private final JQAVH keyboardState;
    private final Lx1jI keyboardType;
    private final String sfUrl;
    private final String source;
    private final MPCChatSourceTracker sourceTracker;

    public Jg4Z0Io9(String sfUrl, String source, MPCChatSourceTracker sourceTracker, JQAVH keyboardState, Lx1jI keyboardType, GU39Hcg filterType) {
        Intrinsics.checkNotNullParameter(sfUrl, "sfUrl");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sourceTracker, "sourceTracker");
        Intrinsics.checkNotNullParameter(keyboardState, "keyboardState");
        Intrinsics.checkNotNullParameter(keyboardType, "keyboardType");
        Intrinsics.checkNotNullParameter(filterType, "filterType");
        this.sfUrl = sfUrl;
        this.source = source;
        this.sourceTracker = sourceTracker;
        this.keyboardState = keyboardState;
        this.keyboardType = keyboardType;
        this.filterType = filterType;
    }

    public static /* synthetic */ Jg4Z0Io9 copy$default(Jg4Z0Io9 jg4Z0Io9, String str, String str2, MPCChatSourceTracker mPCChatSourceTracker, JQAVH jqavh, Lx1jI lx1jI, GU39Hcg gU39Hcg, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = jg4Z0Io9.sfUrl;
        }
        if ((i10 & 2) != 0) {
            str2 = jg4Z0Io9.source;
        }
        if ((i10 & 4) != 0) {
            mPCChatSourceTracker = jg4Z0Io9.sourceTracker;
        }
        if ((i10 & 8) != 0) {
            jqavh = jg4Z0Io9.keyboardState;
        }
        if ((i10 & 16) != 0) {
            lx1jI = jg4Z0Io9.keyboardType;
        }
        if ((i10 & 32) != 0) {
            gU39Hcg = jg4Z0Io9.filterType;
        }
        Lx1jI lx1jI2 = lx1jI;
        GU39Hcg gU39Hcg2 = gU39Hcg;
        return jg4Z0Io9.copy(str, str2, mPCChatSourceTracker, jqavh, lx1jI2, gU39Hcg2);
    }

    public final String component1() {
        return this.sfUrl;
    }

    public final String component2() {
        return this.source;
    }

    public final MPCChatSourceTracker component3() {
        return this.sourceTracker;
    }

    public final JQAVH component4() {
        return this.keyboardState;
    }

    public final Lx1jI component5() {
        return this.keyboardType;
    }

    public final GU39Hcg component6() {
        return this.filterType;
    }

    public final Jg4Z0Io9 copy(String sfUrl, String source, MPCChatSourceTracker sourceTracker, JQAVH keyboardState, Lx1jI keyboardType, GU39Hcg filterType) {
        Intrinsics.checkNotNullParameter(sfUrl, "sfUrl");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sourceTracker, "sourceTracker");
        Intrinsics.checkNotNullParameter(keyboardState, "keyboardState");
        Intrinsics.checkNotNullParameter(keyboardType, "keyboardType");
        Intrinsics.checkNotNullParameter(filterType, "filterType");
        return new Jg4Z0Io9(sfUrl, source, sourceTracker, keyboardState, keyboardType, filterType);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Jg4Z0Io9)) {
            return false;
        }
        Jg4Z0Io9 jg4Z0Io9 = (Jg4Z0Io9) obj;
        return Intrinsics.areEqual(this.sfUrl, jg4Z0Io9.sfUrl) && Intrinsics.areEqual(this.source, jg4Z0Io9.source) && Intrinsics.areEqual(this.sourceTracker, jg4Z0Io9.sourceTracker) && this.keyboardState == jg4Z0Io9.keyboardState && this.keyboardType == jg4Z0Io9.keyboardType && this.filterType == jg4Z0Io9.filterType;
    }

    public final GU39Hcg getFilterType() {
        return this.filterType;
    }

    public final JQAVH getKeyboardState() {
        return this.keyboardState;
    }

    public final Lx1jI getKeyboardType() {
        return this.keyboardType;
    }

    public final String getSfUrl() {
        return this.sfUrl;
    }

    public final String getSource() {
        return this.source;
    }

    public final MPCChatSourceTracker getSourceTracker() {
        return this.sourceTracker;
    }

    public int hashCode() {
        return (((((((((this.sfUrl.hashCode() * 31) + this.source.hashCode()) * 31) + this.sourceTracker.hashCode()) * 31) + this.keyboardState.hashCode()) * 31) + this.keyboardType.hashCode()) * 31) + this.filterType.hashCode();
    }

    public String toString() {
        return "StandAloneToMobileConfig(sfUrl=" + this.sfUrl + ", source=" + this.source + ", sourceTracker=" + this.sourceTracker + ", keyboardState=" + this.keyboardState + ", keyboardType=" + this.keyboardType + ", filterType=" + this.filterType + ")";
    }
}
