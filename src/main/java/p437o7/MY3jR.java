package p437o7;

import androidx.work.N1vNRFSd;
import androidx.work.XbU7b;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR {
    public N1vNRFSd aXYSYCVY;
    public Set eLbhX59K;
    public Class eszJ2B0a;
    public XbU7b ivfTYNl;
    public boolean zDWsfFRp;

    /* JADX INFO: renamed from: o7.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2138MY3jR {
        public N1vNRFSd aXYSYCVY;
        public androidx.work.MY3jR dUI84;
        public Set eLbhX59K;
        public Class eszJ2B0a;
        public long ivfTYNl;
        public long oZ7qYn;
        public boolean osx7Pl0E;
        public boolean rjljd6i;
        public XbU7b zDWsfFRp;

        public C2138MY3jR(Class jobName) {
            Intrinsics.checkNotNullParameter(jobName, "jobName");
            this.eszJ2B0a = jobName;
            this.aXYSYCVY = N1vNRFSd.qLLw0g;
            this.eLbhX59K = new HashSet();
            this.zDWsfFRp = XbU7b.eLbhX59K;
        }

        public final C2138MY3jR aXYSYCVY() {
            new MY3jR(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.rjljd6i, this.zDWsfFRp);
            return this;
        }

        public final boolean dUI84() {
            return this.rjljd6i;
        }

        public final boolean eLbhX59K() {
            return this.osx7Pl0E;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C2138MY3jR) && Intrinsics.areEqual(this.eszJ2B0a, ((C2138MY3jR) obj).eszJ2B0a);
        }

        public final C2138MY3jR eszJ2B0a(String tag) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            this.eLbhX59K = SetsKt.plus((Set<? extends String>) this.eLbhX59K, tag);
            return this;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public final androidx.work.MY3jR ivfTYNl() {
            androidx.work.MY3jR mY3jR = this.dUI84;
            if (mY3jR != null) {
                return mY3jR;
            }
            Intrinsics.throwUninitializedPropertyAccessException("backoffPolicy");
            return null;
        }

        public final C2138MY3jR mTWLV(long j10, TimeUnit timeUnit) {
            Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
            this.ivfTYNl = timeUnit.toMillis(j10);
            return this;
        }

        public final long oZ7qYn() {
            return this.ivfTYNl;
        }

        public final N1vNRFSd osx7Pl0E() {
            return this.aXYSYCVY;
        }

        public final C2138MY3jR q1ORKN(androidx.work.MY3jR backoffPolicy, long j10, TimeUnit timeUnit) {
            Intrinsics.checkNotNullParameter(backoffPolicy, "backoffPolicy");
            Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
            this.osx7Pl0E = true;
            uTIfLNK0(backoffPolicy);
            this.oZ7qYn = timeUnit.toMillis(j10);
            return this;
        }

        public final Set qLLw0g() {
            return this.eLbhX59K;
        }

        public final C2138MY3jR rJCQt16(XbU7b inputData) {
            Intrinsics.checkNotNullParameter(inputData, "inputData");
            this.zDWsfFRp = inputData;
            return this;
        }

        public final XbU7b rjljd6i() {
            return this.zDWsfFRp;
        }

        public String toString() {
            return "Builder(jobName=" + this.eszJ2B0a + ")";
        }

        public final void uTIfLNK0(androidx.work.MY3jR mY3jR) {
            Intrinsics.checkNotNullParameter(mY3jR, "<set-?>");
            this.dUI84 = mY3jR;
        }

        public final C2138MY3jR uYRSwDm(N1vNRFSd constraint) {
            Intrinsics.checkNotNullParameter(constraint, "constraint");
            this.aXYSYCVY = constraint;
            return this;
        }

        public final void yxejkub(boolean z10) {
            this.rjljd6i = z10;
        }

        public final long zDWsfFRp() {
            return this.oZ7qYn;
        }

        public final Class zPJpxWz() {
            return this.eszJ2B0a;
        }
    }

    public MY3jR(Class jobName, N1vNRFSd constraints, Set tag, boolean z10, XbU7b inputData) {
        Intrinsics.checkNotNullParameter(jobName, "jobName");
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        this.eszJ2B0a = jobName;
        this.aXYSYCVY = constraints;
        this.eLbhX59K = tag;
        this.zDWsfFRp = z10;
        this.ivfTYNl = inputData;
    }
}
