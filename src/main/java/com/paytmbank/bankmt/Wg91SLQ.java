package com.paytmbank.bankmt;

import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class Wg91SLQ {
    public static final MY3jR dUI84 = new MY3jR(null);
    public Object aXYSYCVY;
    public String eLbhX59K;
    public AM305 eszJ2B0a;
    public PBNetworkCustomError ivfTYNl;
    public boolean osx7Pl0E;
    public String zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Wg91SLQ aXYSYCVY(MY3jR mY3jR, String str, String str2, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                str2 = "";
            }
            return mY3jR.ivfTYNl(str, str2);
        }

        public static /* synthetic */ Wg91SLQ eLbhX59K(MY3jR mY3jR, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return mY3jR.osx7Pl0E(z10);
        }

        public static /* synthetic */ Wg91SLQ eszJ2B0a(MY3jR mY3jR, Object obj, boolean z10, int i10, Object obj2) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            return mY3jR.zDWsfFRp(obj, z10);
        }

        public final Wg91SLQ ivfTYNl(String str, String str2) {
            return new Wg91SLQ(AM305.ERROR, null, str, str2, null, false, 50, null);
        }

        public final Wg91SLQ osx7Pl0E(boolean z10) {
            return new Wg91SLQ(AM305.LOADING, null, null, null, null, z10, 30, null);
        }

        public final Wg91SLQ zDWsfFRp(Object obj, boolean z10) {
            return new Wg91SLQ(AM305.SUCCESS, obj, null, null, null, z10, 28, null);
        }

        public MY3jR() {
        }
    }

    public Wg91SLQ(AM305 status, Object obj, String str, String str2, PBNetworkCustomError pBNetworkCustomError, boolean z10) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.eszJ2B0a = status;
        this.aXYSYCVY = obj;
        this.eLbhX59K = str;
        this.zDWsfFRp = str2;
        this.ivfTYNl = pBNetworkCustomError;
        this.osx7Pl0E = z10;
    }

    public final String aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final AM305 eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Wg91SLQ)) {
            return false;
        }
        Wg91SLQ wg91SLQ = (Wg91SLQ) obj;
        return this.eszJ2B0a == wg91SLQ.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, wg91SLQ.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, wg91SLQ.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, wg91SLQ.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, wg91SLQ.ivfTYNl) && this.osx7Pl0E == wg91SLQ.osx7Pl0E;
    }

    public final Object eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        Object obj = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        String str = this.eLbhX59K;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.zDWsfFRp;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        PBNetworkCustomError pBNetworkCustomError = this.ivfTYNl;
        return ((iHashCode4 + (pBNetworkCustomError != null ? pBNetworkCustomError.hashCode() : 0)) * 31) + Boolean.hashCode(this.osx7Pl0E);
    }

    public String toString() {
        return "BankMtResource(status=" + this.eszJ2B0a + ", data=" + this.aXYSYCVY + ", errorMessage=" + this.eLbhX59K + ", title=" + this.zDWsfFRp + ", error=" + this.ivfTYNl + ", isPaginatedLoading=" + this.osx7Pl0E + ")";
    }

    public /* synthetic */ Wg91SLQ(AM305 am305, Object obj, String str, String str2, PBNetworkCustomError pBNetworkCustomError, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(am305, (i10 & 2) != 0 ? null : obj, (i10 & 4) != 0 ? "" : str, (i10 & 8) != 0 ? null : str2, (i10 & 16) != 0 ? null : pBNetworkCustomError, (i10 & 32) != 0 ? false : z10);
    }
}
