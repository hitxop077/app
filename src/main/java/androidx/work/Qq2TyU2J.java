package androidx.work;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Qq2TyU2J extends CWlPQz9u {
    public static final AAnYcst ivfTYNl = new AAnYcst(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Qq2TyU2J(MY3jR builder) {
        super(builder.ivfTYNl(), builder.oZ7qYn(), builder.osx7Pl0E());
        Intrinsics.checkNotNullParameter(builder, "builder");
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends CWlPQz9u.MY3jR {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Class workerClass, long j10, TimeUnit repeatIntervalTimeUnit) {
            super(workerClass);
            Intrinsics.checkNotNullParameter(workerClass, "workerClass");
            Intrinsics.checkNotNullParameter(repeatIntervalTimeUnit, "repeatIntervalTimeUnit");
            oZ7qYn().jAM6dcNA(repeatIntervalTimeUnit.toMillis(j10));
        }

        @Override // androidx.work.CWlPQz9u.MY3jR
        /* JADX INFO: renamed from: yxejkub, reason: merged with bridge method [inline-methods] */
        public Qq2TyU2J eLbhX59K() {
            if (zDWsfFRp() && oZ7qYn().zPJpxWz.zPJpxWz()) {
                throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
            }
            if (oZ7qYn().rJCQt16) {
                throw new IllegalArgumentException("PeriodicWorkRequests cannot be expedited");
            }
            return new Qq2TyU2J(this);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Class workerClass, long j10, TimeUnit repeatIntervalTimeUnit, long j11, TimeUnit flexIntervalTimeUnit) {
            super(workerClass);
            Intrinsics.checkNotNullParameter(workerClass, "workerClass");
            Intrinsics.checkNotNullParameter(repeatIntervalTimeUnit, "repeatIntervalTimeUnit");
            Intrinsics.checkNotNullParameter(flexIntervalTimeUnit, "flexIntervalTimeUnit");
            oZ7qYn().rtsRj(repeatIntervalTimeUnit.toMillis(j10), flexIntervalTimeUnit.toMillis(j11));
        }

        @Override // androidx.work.CWlPQz9u.MY3jR
        /* JADX INFO: renamed from: mTWLV, reason: merged with bridge method [inline-methods] */
        public MY3jR dUI84() {
            return this;
        }
    }
}
