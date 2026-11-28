package net.one97.paytm.pluginupi.common.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class W7Cnq5 implements IJRDataModel {
    public static final int $stable = 8;
    private final List<XbU7b> rangeList;

    public W7Cnq5(List<XbU7b> list) {
        this.rangeList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ W7Cnq5 copy$default(W7Cnq5 w7Cnq5, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = w7Cnq5.rangeList;
        }
        return w7Cnq5.copy(list);
    }

    public final List<XbU7b> component1() {
        return this.rangeList;
    }

    public final W7Cnq5 copy(List<XbU7b> list) {
        return new W7Cnq5(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof W7Cnq5) && Intrinsics.areEqual(this.rangeList, ((W7Cnq5) obj).rangeList);
    }

    public final List<XbU7b> getRangeList() {
        return this.rangeList;
    }

    public int hashCode() {
        List<XbU7b> list = this.rangeList;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return "RangeMappings(rangeList=" + this.rangeList + ")";
    }
}
