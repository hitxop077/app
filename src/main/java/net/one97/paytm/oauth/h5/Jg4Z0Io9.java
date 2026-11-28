package net.one97.paytm.oauth.h5;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Jg4Z0Io9 {
    public final String aXYSYCVY;
    public final XR9Xco eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public XR9Xco aXYSYCVY;
        public String eszJ2B0a;

        public MY3jR(String actionType, XR9Xco xR9Xco) {
            Intrinsics.checkNotNullParameter(actionType, "actionType");
            this.eszJ2B0a = actionType;
            this.aXYSYCVY = xR9Xco;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY);
        }

        public final Jg4Z0Io9 eszJ2B0a() {
            return new Jg4Z0Io9(this.aXYSYCVY, this.eszJ2B0a);
        }

        public int hashCode() {
            int iHashCode = this.eszJ2B0a.hashCode() * 31;
            XR9Xco xR9Xco = this.aXYSYCVY;
            return iHashCode + (xR9Xco == null ? 0 : xR9Xco.hashCode());
        }

        public String toString() {
            return "Builder(actionType=" + this.eszJ2B0a + ", responseCallback=" + this.aXYSYCVY + ")";
        }
    }

    public Jg4Z0Io9(XR9Xco xR9Xco, String str) {
        this.eszJ2B0a = xR9Xco;
        this.aXYSYCVY = str;
    }

    public final XR9Xco aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final void eLbhX59K(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        XR9Xco xR9Xco = this.eszJ2B0a;
        if (xR9Xco != null) {
            xR9Xco.eszJ2B0a(bundle);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Jg4Z0Io9)) {
            return false;
        }
        Jg4Z0Io9 jg4Z0Io9 = (Jg4Z0Io9) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, jg4Z0Io9.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, jg4Z0Io9.aXYSYCVY);
    }

    public final String eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        XR9Xco xR9Xco = this.eszJ2B0a;
        int iHashCode = (xR9Xco == null ? 0 : xR9Xco.hashCode()) * 31;
        String str = this.aXYSYCVY;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "H5BridgeRequest(responseCallback=" + this.eszJ2B0a + ", actionType=" + this.aXYSYCVY + ")";
    }

    public final void zDWsfFRp(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        XR9Xco xR9Xco = this.eszJ2B0a;
        if (xR9Xco != null) {
            xR9Xco.onSuccess(bundle);
        }
    }
}
