package androidx.work;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class IMpOqqn extends CWlPQz9u {
    public static final AAnYcst ivfTYNl = new AAnYcst(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final IMpOqqn eszJ2B0a(Class workerClass) {
            Intrinsics.checkNotNullParameter(workerClass, "workerClass");
            return (IMpOqqn) new MY3jR(workerClass).aXYSYCVY();
        }

        public AAnYcst() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMpOqqn(MY3jR builder) {
        super(builder.ivfTYNl(), builder.oZ7qYn(), builder.osx7Pl0E());
        Intrinsics.checkNotNullParameter(builder, "builder");
    }

    public static final IMpOqqn ivfTYNl(Class cls) {
        return ivfTYNl.eszJ2B0a(cls);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends CWlPQz9u.MY3jR {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Class workerClass) {
            super(workerClass);
            Intrinsics.checkNotNullParameter(workerClass, "workerClass");
        }

        @Override // androidx.work.CWlPQz9u.MY3jR
        /* JADX INFO: renamed from: yxejkub, reason: merged with bridge method [inline-methods] */
        public IMpOqqn eLbhX59K() {
            if (zDWsfFRp() && oZ7qYn().zPJpxWz.zPJpxWz()) {
                throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
            }
            return new IMpOqqn(this);
        }

        @Override // androidx.work.CWlPQz9u.MY3jR
        /* JADX INFO: renamed from: mTWLV, reason: merged with bridge method [inline-methods] */
        public MY3jR dUI84() {
            return this;
        }
    }
}
