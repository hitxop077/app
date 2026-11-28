package net.one97.paytm.pluginupi.common.model;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class XbU7b implements IJRDataModel {
    public static final int $stable = 0;
    private final String definition;
    private final Double lowerLimit;
    private final String range;
    private final Double upperLimit;

    public XbU7b(String range, Double d10, Double d11, String definition) {
        Intrinsics.checkNotNullParameter(range, "range");
        Intrinsics.checkNotNullParameter(definition, "definition");
        this.range = range;
        this.lowerLimit = d10;
        this.upperLimit = d11;
        this.definition = definition;
    }

    public static /* synthetic */ XbU7b copy$default(XbU7b xbU7b, String str, Double d10, Double d11, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = xbU7b.range;
        }
        if ((i10 & 2) != 0) {
            d10 = xbU7b.lowerLimit;
        }
        if ((i10 & 4) != 0) {
            d11 = xbU7b.upperLimit;
        }
        if ((i10 & 8) != 0) {
            str2 = xbU7b.definition;
        }
        return xbU7b.copy(str, d10, d11, str2);
    }

    public final String component1() {
        return this.range;
    }

    public final Double component2() {
        return this.lowerLimit;
    }

    public final Double component3() {
        return this.upperLimit;
    }

    public final String component4() {
        return this.definition;
    }

    public final XbU7b copy(String range, Double d10, Double d11, String definition) {
        Intrinsics.checkNotNullParameter(range, "range");
        Intrinsics.checkNotNullParameter(definition, "definition");
        return new XbU7b(range, d10, d11, definition);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XbU7b)) {
            return false;
        }
        XbU7b xbU7b = (XbU7b) obj;
        return Intrinsics.areEqual(this.range, xbU7b.range) && Intrinsics.areEqual((Object) this.lowerLimit, (Object) xbU7b.lowerLimit) && Intrinsics.areEqual((Object) this.upperLimit, (Object) xbU7b.upperLimit) && Intrinsics.areEqual(this.definition, xbU7b.definition);
    }

    public final String getDefinition() {
        return this.definition;
    }

    public final Double getLowerLimit() {
        return this.lowerLimit;
    }

    public final String getRange() {
        return this.range;
    }

    public final Double getUpperLimit() {
        return this.upperLimit;
    }

    public int hashCode() {
        int iHashCode = this.range.hashCode() * 31;
        Double d10 = this.lowerLimit;
        int iHashCode2 = (iHashCode + (d10 == null ? 0 : d10.hashCode())) * 31;
        Double d11 = this.upperLimit;
        return ((iHashCode2 + (d11 != null ? d11.hashCode() : 0)) * 31) + this.definition.hashCode();
    }

    public String toString() {
        return "RangeDefinition(range=" + this.range + ", lowerLimit=" + this.lowerLimit + ", upperLimit=" + this.upperLimit + ", definition=" + this.definition + ")";
    }

    public /* synthetic */ XbU7b(String str, Double d10, Double d11, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, d10, d11, (i10 & 8) != 0 ? "" : str2);
    }
}
