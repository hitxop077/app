package com.paytmbank.walletnew;

import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class ZKBAd {
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public final Object aXYSYCVY;
    public final NrKtFct eLbhX59K;
    public final RHy3ULm eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ZKBAd aXYSYCVY(Object obj) {
            return new ZKBAd(RHy3ULm.SUCCESS, obj, null);
        }

        public final ZKBAd eszJ2B0a(int i10, Object obj, PBNetworkCustomError networkCustomError) {
            Intrinsics.checkNotNullParameter(networkCustomError, "networkCustomError");
            return new ZKBAd(RHy3ULm.ERROR, null, new NrKtFct(i10, obj, networkCustomError));
        }

        public MY3jR() {
        }
    }

    public ZKBAd(RHy3ULm status, Object obj, NrKtFct nrKtFct) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.eszJ2B0a = status;
        this.aXYSYCVY = obj;
        this.eLbhX59K = nrKtFct;
    }

    public final Object aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZKBAd)) {
            return false;
        }
        ZKBAd zKBAd = (ZKBAd) obj;
        return this.eszJ2B0a == zKBAd.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, zKBAd.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, zKBAd.eLbhX59K);
    }

    public final RHy3ULm eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        Object obj = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        NrKtFct nrKtFct = this.eLbhX59K;
        return iHashCode2 + (nrKtFct != null ? nrKtFct.hashCode() : 0);
    }

    public String toString() {
        return "NetworkResource(status=" + this.eszJ2B0a + ", data=" + this.aXYSYCVY + ", error=" + this.eLbhX59K + ")";
    }
}
