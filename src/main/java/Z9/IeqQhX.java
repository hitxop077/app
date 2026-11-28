package Z9;

import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.YEvqLi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class IeqQhX {
    public final String aXYSYCVY;
    public final long eLbhX59K;
    public final String eszJ2B0a;

    public IeqQhX(String method, String symbol, long j10) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(symbol, "symbol");
        this.eszJ2B0a = method;
        this.aXYSYCVY = symbol;
        this.eLbhX59K = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IeqQhX)) {
            return false;
        }
        IeqQhX ieqQhX = (IeqQhX) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, ieqQhX.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, ieqQhX.aXYSYCVY) && this.eLbhX59K == ieqQhX.eLbhX59K;
    }

    public final int hashCode() {
        return Long.hashCode(this.eLbhX59K) + YEvqLi.ihueSqAL(this.aXYSYCVY, this.eszJ2B0a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "SymbolHit(method=" + this.eszJ2B0a + ", symbol=" + this.aXYSYCVY + ", address=" + this.eLbhX59K + ")";
    }
}
