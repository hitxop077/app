package p524r4;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class O5Z56VT6 implements IJRDataModel {
    public static final int $stable = 8;
    private final p554s4.O5Z56VT6 searchSelectionType;
    private final String source;

    public O5Z56VT6(String source, p554s4.O5Z56VT6 o5z56vt6) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.source = source;
        this.searchSelectionType = o5z56vt6;
    }

    public static /* synthetic */ O5Z56VT6 copy$default(O5Z56VT6 o5z56vt6, String str, p554s4.O5Z56VT6 o5z56vt7, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = o5z56vt6.source;
        }
        if ((i10 & 2) != 0) {
            o5z56vt7 = o5z56vt6.searchSelectionType;
        }
        return o5z56vt6.copy(str, o5z56vt7);
    }

    public final String component1() {
        return this.source;
    }

    public final p554s4.O5Z56VT6 component2() {
        return this.searchSelectionType;
    }

    public final O5Z56VT6 copy(String source, p554s4.O5Z56VT6 o5z56vt6) {
        Intrinsics.checkNotNullParameter(source, "source");
        return new O5Z56VT6(source, o5z56vt6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O5Z56VT6)) {
            return false;
        }
        O5Z56VT6 o5z56vt6 = (O5Z56VT6) obj;
        return Intrinsics.areEqual(this.source, o5z56vt6.source) && Intrinsics.areEqual(this.searchSelectionType, o5z56vt6.searchSelectionType);
    }

    public final p554s4.O5Z56VT6 getSearchSelectionType() {
        return this.searchSelectionType;
    }

    public final String getSource() {
        return this.source;
    }

    public int hashCode() {
        int iHashCode = this.source.hashCode() * 31;
        p554s4.O5Z56VT6 o5z56vt6 = this.searchSelectionType;
        return iHashCode + (o5z56vt6 == null ? 0 : o5z56vt6.hashCode());
    }

    public String toString() {
        return "ReminderActivityConfig(source=" + this.source + ", searchSelectionType=" + this.searchSelectionType + ")";
    }

    public /* synthetic */ O5Z56VT6(String str, p554s4.O5Z56VT6 o5z56vt6, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? null : o5z56vt6);
    }
}
