package Gf;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class RFQ3AA8 implements IJRDataModel {
    public static final int $stable = 8;
    private final AAnYcst defaultConfig;
    private final Map<String, List<String>> errorGroups;
    private final Map<String, AAnYcst> sharedConfigs;

    /* JADX WARN: Multi-variable type inference failed */
    public RFQ3AA8(AAnYcst defaultConfig, Map<String, AAnYcst> map, Map<String, ? extends List<String>> map2) {
        Intrinsics.checkNotNullParameter(defaultConfig, "defaultConfig");
        this.defaultConfig = defaultConfig;
        this.sharedConfigs = map;
        this.errorGroups = map2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RFQ3AA8 copy$default(RFQ3AA8 rfq3aa8, AAnYcst aAnYcst, Map map, Map map2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aAnYcst = rfq3aa8.defaultConfig;
        }
        if ((i10 & 2) != 0) {
            map = rfq3aa8.sharedConfigs;
        }
        if ((i10 & 4) != 0) {
            map2 = rfq3aa8.errorGroups;
        }
        return rfq3aa8.copy(aAnYcst, map, map2);
    }

    public final AAnYcst component1() {
        return this.defaultConfig;
    }

    public final Map<String, AAnYcst> component2() {
        return this.sharedConfigs;
    }

    public final Map<String, List<String>> component3() {
        return this.errorGroups;
    }

    public final RFQ3AA8 copy(AAnYcst defaultConfig, Map<String, AAnYcst> map, Map<String, ? extends List<String>> map2) {
        Intrinsics.checkNotNullParameter(defaultConfig, "defaultConfig");
        return new RFQ3AA8(defaultConfig, map, map2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RFQ3AA8)) {
            return false;
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
        return Intrinsics.areEqual(this.defaultConfig, rfq3aa8.defaultConfig) && Intrinsics.areEqual(this.sharedConfigs, rfq3aa8.sharedConfigs) && Intrinsics.areEqual(this.errorGroups, rfq3aa8.errorGroups);
    }

    public final AAnYcst getDefaultConfig() {
        return this.defaultConfig;
    }

    public final Map<String, List<String>> getErrorGroups() {
        return this.errorGroups;
    }

    public final Map<String, AAnYcst> getSharedConfigs() {
        return this.sharedConfigs;
    }

    public int hashCode() {
        int iHashCode = this.defaultConfig.hashCode() * 31;
        Map<String, AAnYcst> map = this.sharedConfigs;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, List<String>> map2 = this.errorGroups;
        return iHashCode2 + (map2 != null ? map2.hashCode() : 0);
    }

    public String toString() {
        return "ErrorConfigContainer(defaultConfig=" + this.defaultConfig + ", sharedConfigs=" + this.sharedConfigs + ", errorGroups=" + this.errorGroups + ")";
    }

    public /* synthetic */ RFQ3AA8(AAnYcst aAnYcst, Map map, Map map2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(aAnYcst, (i10 & 2) != 0 ? null : map, (i10 & 4) != 0 ? null : map2);
    }
}
