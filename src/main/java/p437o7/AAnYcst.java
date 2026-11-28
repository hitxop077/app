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
public final class AAnYcst {
    public N1vNRFSd aXYSYCVY;
    public Set eLbhX59K;
    public Class eszJ2B0a;
    public long ivfTYNl;
    public XbU7b osx7Pl0E;
    public long zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public long aXYSYCVY;
        public boolean dUI84;
        public N1vNRFSd eLbhX59K;
        public Class eszJ2B0a;
        public XbU7b ivfTYNl;
        public androidx.work.MY3jR oZ7qYn;
        public long osx7Pl0E;
        public long rjljd6i;
        public Set zDWsfFRp;
        public long zPJpxWz;

        public MY3jR(Class jobName, long j10) {
            Intrinsics.checkNotNullParameter(jobName, "jobName");
            this.eszJ2B0a = jobName;
            this.aXYSYCVY = j10;
            this.eLbhX59K = N1vNRFSd.qLLw0g;
            this.zDWsfFRp = new HashSet();
            this.ivfTYNl = XbU7b.eLbhX59K;
        }

        public final MY3jR aXYSYCVY() {
            new AAnYcst(this.eszJ2B0a, this.eLbhX59K, this.zDWsfFRp, this.aXYSYCVY, this.zPJpxWz, this.ivfTYNl);
            return this;
        }

        public final long dUI84() {
            return this.zPJpxWz;
        }

        public final boolean eLbhX59K() {
            return this.dUI84;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && this.aXYSYCVY == mY3jR.aXYSYCVY;
        }

        public final MY3jR eszJ2B0a(String tag) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            this.zDWsfFRp = SetsKt.plus((Set<? extends String>) this.zDWsfFRp, tag);
            return this;
        }

        public int hashCode() {
            return (this.eszJ2B0a.hashCode() * 31) + Long.hashCode(this.aXYSYCVY);
        }

        public final androidx.work.MY3jR ivfTYNl() {
            androidx.work.MY3jR mY3jR = this.oZ7qYn;
            if (mY3jR != null) {
                return mY3jR;
            }
            Intrinsics.throwUninitializedPropertyAccessException("backoffPolicy");
            return null;
        }

        public final MY3jR mTWLV(long j10, TimeUnit timeUnit) {
            Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
            this.osx7Pl0E = timeUnit.toMillis(j10);
            return this;
        }

        public final long oZ7qYn() {
            return this.aXYSYCVY;
        }

        public final N1vNRFSd osx7Pl0E() {
            return this.eLbhX59K;
        }

        public final Set q1ORKN() {
            return this.zDWsfFRp;
        }

        public final Class qLLw0g() {
            return this.eszJ2B0a;
        }

        public final MY3jR rJCQt16(XbU7b inputData) {
            Intrinsics.checkNotNullParameter(inputData, "inputData");
            this.ivfTYNl = inputData;
            return this;
        }

        public final long rjljd6i() {
            return this.osx7Pl0E;
        }

        public String toString() {
            return "Builder(jobName=" + this.eszJ2B0a + ", frequencyInMinutes=" + this.aXYSYCVY + ")";
        }

        public final MY3jR uTIfLNK0(androidx.work.MY3jR backoffPolicy, long j10, TimeUnit timeUnit) {
            Intrinsics.checkNotNullParameter(backoffPolicy, "backoffPolicy");
            Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
            this.dUI84 = true;
            uYRSwDm(backoffPolicy);
            this.rjljd6i = timeUnit.toMillis(j10);
            return this;
        }

        public final void uYRSwDm(androidx.work.MY3jR mY3jR) {
            Intrinsics.checkNotNullParameter(mY3jR, "<set-?>");
            this.oZ7qYn = mY3jR;
        }

        public final MY3jR yxejkub(N1vNRFSd constraints) {
            Intrinsics.checkNotNullParameter(constraints, "constraints");
            this.eLbhX59K = constraints;
            return this;
        }

        public final long zDWsfFRp() {
            return this.rjljd6i;
        }

        public final XbU7b zPJpxWz() {
            return this.ivfTYNl;
        }
    }

    public AAnYcst(Class jobName, N1vNRFSd constraint, Set tag, long j10, long j11, XbU7b inputData) {
        Intrinsics.checkNotNullParameter(jobName, "jobName");
        Intrinsics.checkNotNullParameter(constraint, "constraint");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        this.eszJ2B0a = jobName;
        this.aXYSYCVY = constraint;
        this.eLbhX59K = tag;
        this.zDWsfFRp = j10;
        this.ivfTYNl = j11;
        this.osx7Pl0E = inputData;
    }
}
