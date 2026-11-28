package net.one97.paytm.oauth.h5;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class AAnYcst {
    public final net.one97.paytm.oauth.h5.MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public net.one97.paytm.oauth.h5.MY3jR eszJ2B0a;

        public MY3jR(net.one97.paytm.oauth.h5.MY3jR applockCallback) {
            Intrinsics.checkNotNullParameter(applockCallback, "applockCallback");
            this.eszJ2B0a = applockCallback;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MY3jR) && Intrinsics.areEqual(this.eszJ2B0a, ((MY3jR) obj).eszJ2B0a);
        }

        public final AAnYcst eszJ2B0a() {
            return new AAnYcst(this.eszJ2B0a);
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "Builder(applockCallback=" + this.eszJ2B0a + ")";
        }
    }

    public AAnYcst(net.one97.paytm.oauth.h5.MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AAnYcst) && Intrinsics.areEqual(this.eszJ2B0a, ((AAnYcst) obj).eszJ2B0a);
    }

    public final net.one97.paytm.oauth.h5.MY3jR eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        net.one97.paytm.oauth.h5.MY3jR mY3jR = this.eszJ2B0a;
        if (mY3jR == null) {
            return 0;
        }
        return mY3jR.hashCode();
    }

    public String toString() {
        return "AppLockRequest(applockCallback=" + this.eszJ2B0a + ")";
    }
}
