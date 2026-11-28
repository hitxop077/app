package Mg;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class N1vNRFSd extends JmXmcSi {
    public static final int $stable = 0;
    private final String message;
    private final boolean show;

    public N1vNRFSd(boolean z10, String str) {
        this.show = z10;
        this.message = str;
    }

    public static /* synthetic */ N1vNRFSd copy$default(N1vNRFSd n1vNRFSd, boolean z10, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = n1vNRFSd.show;
        }
        if ((i10 & 2) != 0) {
            str = n1vNRFSd.message;
        }
        return n1vNRFSd.copy(z10, str);
    }

    @Override // Mg.JmXmcSi
    public Object clone() {
        return super.clone();
    }

    public final boolean component1() {
        return this.show;
    }

    public final String component2() {
        return this.message;
    }

    public final N1vNRFSd copy(boolean z10, String str) {
        return new N1vNRFSd(z10, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N1vNRFSd)) {
            return false;
        }
        N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
        return this.show == n1vNRFSd.show && Intrinsics.areEqual(this.message, n1vNRFSd.message);
    }

    public final String getMessage() {
        return this.message;
    }

    public final boolean getShow() {
        return this.show;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.show) * 31;
        String str = this.message;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "NoDataItem(show=" + this.show + ", message=" + this.message + ")";
    }

    public /* synthetic */ N1vNRFSd(boolean z10, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, (i10 & 2) != 0 ? null : str);
    }
}
