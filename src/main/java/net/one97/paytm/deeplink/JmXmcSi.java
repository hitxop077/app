package net.one97.paytm.deeplink;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class JmXmcSi {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends JmXmcSi {
        public static final AAnYcst eszJ2B0a = new AAnYcst();

        public AAnYcst() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends JmXmcSi {
        public final String eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String message) {
            super(null);
            Intrinsics.checkNotNullParameter(message, "message");
            this.eszJ2B0a = message;
        }

        public final String eLbhX59K() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MY3jR) && Intrinsics.areEqual(this.eszJ2B0a, ((MY3jR) obj).eszJ2B0a);
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "Error(message=" + this.eszJ2B0a + ")";
        }
    }

    public /* synthetic */ JmXmcSi(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final boolean aXYSYCVY() {
        return this instanceof AAnYcst;
    }

    public final String eszJ2B0a() {
        MY3jR mY3jR = this instanceof MY3jR ? (MY3jR) this : null;
        if (mY3jR != null) {
            return mY3jR.eLbhX59K();
        }
        return null;
    }

    public JmXmcSi() {
    }
}
