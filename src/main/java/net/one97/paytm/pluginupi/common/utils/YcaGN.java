package net.one97.paytm.pluginupi.common.utils;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class YcaGN {
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public static final int osx7Pl0E = 8;
    public Object aXYSYCVY;
    public net.one97.paytm.pluginupi.common.network.N1vNRFSd eLbhX59K;
    public net.one97.paytm.pluginupi.common.model.VI3TfJlk eszJ2B0a;
    public boolean zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ YcaGN aXYSYCVY(MY3jR mY3jR, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, boolean z10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            return mY3jR.eszJ2B0a(n1vNRFSd, z10);
        }

        public static /* synthetic */ YcaGN osx7Pl0E(MY3jR mY3jR, Object obj, boolean z10, int i10, Object obj2) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            return mY3jR.ivfTYNl(obj, z10);
        }

        public static /* synthetic */ YcaGN zDWsfFRp(MY3jR mY3jR, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return mY3jR.eLbhX59K(z10);
        }

        public final YcaGN eLbhX59K(boolean z10) {
            return new YcaGN(net.one97.paytm.pluginupi.common.model.VI3TfJlk.LOADING, null, null, z10, 6, null);
        }

        public final YcaGN eszJ2B0a(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, boolean z10) {
            return new YcaGN(net.one97.paytm.pluginupi.common.model.VI3TfJlk.ERROR, null, n1vNRFSd, z10, 2, null);
        }

        public final YcaGN ivfTYNl(Object obj, boolean z10) {
            return new YcaGN(net.one97.paytm.pluginupi.common.model.VI3TfJlk.SUCCESS, obj, null, z10, 4, null);
        }

        public MY3jR() {
        }
    }

    public YcaGN(net.one97.paytm.pluginupi.common.model.VI3TfJlk status, Object obj, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, boolean z10) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.eszJ2B0a = status;
        this.aXYSYCVY = obj;
        this.eLbhX59K = n1vNRFSd;
        this.zDWsfFRp = z10;
    }

    public final net.one97.paytm.pluginupi.common.network.N1vNRFSd aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final net.one97.paytm.pluginupi.common.model.VI3TfJlk eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YcaGN)) {
            return false;
        }
        YcaGN ycaGN = (YcaGN) obj;
        return this.eszJ2B0a == ycaGN.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, ycaGN.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, ycaGN.eLbhX59K) && this.zDWsfFRp == ycaGN.zDWsfFRp;
    }

    public final Object eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        Object obj = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = this.eLbhX59K;
        return ((iHashCode2 + (n1vNRFSd != null ? n1vNRFSd.hashCode() : 0)) * 31) + Boolean.hashCode(this.zDWsfFRp);
    }

    public String toString() {
        return "UpiPluginResource(status=" + this.eszJ2B0a + ", data=" + this.aXYSYCVY + ", error=" + this.eLbhX59K + ", isPaginatedLoading=" + this.zDWsfFRp + ")";
    }

    public /* synthetic */ YcaGN(net.one97.paytm.pluginupi.common.model.VI3TfJlk vI3TfJlk, Object obj, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(vI3TfJlk, (i10 & 2) != 0 ? null : obj, (i10 & 4) != 0 ? null : n1vNRFSd, (i10 & 8) != 0 ? false : z10);
    }
}
