package com.paytmbank.walletnew;

import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class L6ItbIS {
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public Object aXYSYCVY;
    public PBNetworkCustomError eLbhX59K;
    public BhxfkcI eszJ2B0a;
    public boolean zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ L6ItbIS aXYSYCVY(MY3jR mY3jR, PBNetworkCustomError pBNetworkCustomError, boolean z10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            return mY3jR.eszJ2B0a(pBNetworkCustomError, z10);
        }

        public static /* synthetic */ L6ItbIS eLbhX59K(MY3jR mY3jR, Object obj, boolean z10, int i10, Object obj2) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            return mY3jR.ivfTYNl(obj, z10);
        }

        public static /* synthetic */ L6ItbIS zDWsfFRp(MY3jR mY3jR, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return mY3jR.osx7Pl0E(z10);
        }

        public final L6ItbIS eszJ2B0a(PBNetworkCustomError pBNetworkCustomError, boolean z10) {
            return new L6ItbIS(BhxfkcI.ERROR, null, pBNetworkCustomError, z10, 2, null);
        }

        public final L6ItbIS ivfTYNl(Object obj, boolean z10) {
            return new L6ItbIS(BhxfkcI.SUCCESS, obj, null, z10, 4, null);
        }

        public final L6ItbIS osx7Pl0E(boolean z10) {
            return new L6ItbIS(BhxfkcI.LOADING, null, null, z10, 6, null);
        }

        public MY3jR() {
        }
    }

    public L6ItbIS(BhxfkcI status, Object obj, PBNetworkCustomError pBNetworkCustomError, boolean z10) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.eszJ2B0a = status;
        this.aXYSYCVY = obj;
        this.eLbhX59K = pBNetworkCustomError;
        this.zDWsfFRp = z10;
    }

    public final PBNetworkCustomError aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final BhxfkcI eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof L6ItbIS)) {
            return false;
        }
        L6ItbIS l6ItbIS = (L6ItbIS) obj;
        return this.eszJ2B0a == l6ItbIS.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, l6ItbIS.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, l6ItbIS.eLbhX59K) && this.zDWsfFRp == l6ItbIS.zDWsfFRp;
    }

    public final Object eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        Object obj = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        PBNetworkCustomError pBNetworkCustomError = this.eLbhX59K;
        return ((iHashCode2 + (pBNetworkCustomError != null ? pBNetworkCustomError.hashCode() : 0)) * 31) + Boolean.hashCode(this.zDWsfFRp);
    }

    public String toString() {
        return "P2BResource(status=" + this.eszJ2B0a + ", data=" + this.aXYSYCVY + ", error=" + this.eLbhX59K + ", isPaginatedLoading=" + this.zDWsfFRp + ")";
    }

    public /* synthetic */ L6ItbIS(BhxfkcI bhxfkcI, Object obj, PBNetworkCustomError pBNetworkCustomError, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(bhxfkcI, (i10 & 2) != 0 ? null : obj, (i10 & 4) != 0 ? null : pBNetworkCustomError, (i10 & 8) != 0 ? false : z10);
    }
}
