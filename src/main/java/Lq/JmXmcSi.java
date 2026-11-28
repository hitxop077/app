package Lq;

import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Address;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface JmXmcSi {

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        U080F aXYSYCVY();

        void cancel();

        MY3jR dUI84();

        boolean eszJ2B0a();

        MY3jR ivfTYNl();

        AAnYcst retry();
    }

    static /* synthetic */ boolean ivfTYNl(JmXmcSi jmXmcSi, U080F u080f, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: hasNext");
        }
        if ((i10 & 1) != 0) {
            u080f = null;
        }
        return jmXmcSi.eszJ2B0a(u080f);
    }

    ArrayDeque aXYSYCVY();

    boolean eLbhX59K(HttpUrl httpUrl);

    boolean eszJ2B0a(U080F u080f);

    boolean isCanceled();

    AAnYcst osx7Pl0E();

    Address zDWsfFRp();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final AAnYcst aXYSYCVY;
        public final Throwable eLbhX59K;
        public final AAnYcst eszJ2B0a;

        public MY3jR(AAnYcst plan, AAnYcst aAnYcst, Throwable th2) {
            Intrinsics.checkNotNullParameter(plan, "plan");
            this.eszJ2B0a = plan;
            this.aXYSYCVY = aAnYcst;
            this.eLbhX59K = th2;
        }

        public final Throwable aXYSYCVY() {
            return this.eLbhX59K;
        }

        public final AAnYcst eLbhX59K() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K);
        }

        public final AAnYcst eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            int iHashCode = this.eszJ2B0a.hashCode() * 31;
            AAnYcst aAnYcst = this.aXYSYCVY;
            int iHashCode2 = (iHashCode + (aAnYcst == null ? 0 : aAnYcst.hashCode())) * 31;
            Throwable th2 = this.eLbhX59K;
            return iHashCode2 + (th2 != null ? th2.hashCode() : 0);
        }

        public final Throwable ivfTYNl() {
            return this.eLbhX59K;
        }

        public final boolean osx7Pl0E() {
            return this.aXYSYCVY == null && this.eLbhX59K == null;
        }

        public String toString() {
            return "ConnectResult(plan=" + this.eszJ2B0a + ", nextPlan=" + this.aXYSYCVY + ", throwable=" + this.eLbhX59K + ')';
        }

        public final AAnYcst zDWsfFRp() {
            return this.eszJ2B0a;
        }

        public /* synthetic */ MY3jR(AAnYcst aAnYcst, AAnYcst aAnYcst2, Throwable th2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(aAnYcst, (i10 & 2) != 0 ? null : aAnYcst2, (i10 & 4) != 0 ? null : th2);
        }
    }
}
