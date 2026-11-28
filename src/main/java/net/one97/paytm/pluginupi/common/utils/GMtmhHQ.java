package net.one97.paytm.pluginupi.common.utils;

import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class GMtmhHQ {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends GMtmhHQ {
        public static final MY3jR eLbhX59K = new MY3jR(null);
        public static final GMtmhHQ zDWsfFRp = new AAnYcst(Unit.INSTANCE);
        public final boolean aXYSYCVY;
        public final Object eszJ2B0a;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public MY3jR() {
            }
        }

        public AAnYcst(Object obj) {
            super(null);
            this.eszJ2B0a = obj;
            this.aXYSYCVY = true;
        }

        @Override // net.one97.paytm.pluginupi.common.utils.GMtmhHQ
        public boolean aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final Object eLbhX59K() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AAnYcst) && Intrinsics.areEqual(this.eszJ2B0a, ((AAnYcst) obj).eszJ2B0a);
        }

        public int hashCode() {
            Object obj = this.eszJ2B0a;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        public String toString() {
            return "Either.Success(" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends GMtmhHQ {
        public final boolean aXYSYCVY;
        public final boolean eLbhX59K;
        public final Object eszJ2B0a;
        public static final C1875MY3jR zDWsfFRp = new C1875MY3jR(null);
        public static final GMtmhHQ ivfTYNl = new MY3jR(Unit.INSTANCE);

        /* JADX INFO: renamed from: net.one97.paytm.pluginupi.common.utils.GMtmhHQ$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1875MY3jR {
            public /* synthetic */ C1875MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public C1875MY3jR() {
            }
        }

        public MY3jR(Object obj) {
            super(null);
            this.eszJ2B0a = obj;
            this.aXYSYCVY = true;
        }

        @Override // net.one97.paytm.pluginupi.common.utils.GMtmhHQ
        public boolean aXYSYCVY() {
            return this.eLbhX59K;
        }

        public final Object eLbhX59K() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MY3jR) && Intrinsics.areEqual(this.eszJ2B0a, ((MY3jR) obj).eszJ2B0a);
        }

        public int hashCode() {
            Object obj = this.eszJ2B0a;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        public String toString() {
            return "Either.Failure(" + this.eszJ2B0a + ")";
        }
    }

    public /* synthetic */ GMtmhHQ(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract boolean aXYSYCVY();

    public final boolean eszJ2B0a() {
        return aXYSYCVY();
    }

    public GMtmhHQ() {
    }
}
