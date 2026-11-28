package androidx.paging;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class O5Z56VT6 {
    public final AAnYcst eszJ2B0a = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst {
        public final MY3jR aXYSYCVY;
        public ROakya.MY3jR eLbhX59K;
        public final MY3jR eszJ2B0a;
        public final ReentrantLock zDWsfFRp = new ReentrantLock();

        public AAnYcst() {
            this.eszJ2B0a = O5Z56VT6.this.new MY3jR();
            this.aXYSYCVY = O5Z56VT6.this.new MY3jR();
        }

        public final ROakya.MY3jR aXYSYCVY() {
            return this.eLbhX59K;
        }

        public final kotlinx.coroutines.flow.HicDZW eLbhX59K() {
            return this.eszJ2B0a.eszJ2B0a();
        }

        public final kotlinx.coroutines.flow.HicDZW eszJ2B0a() {
            return this.aXYSYCVY.eszJ2B0a();
        }

        public final void zDWsfFRp(ROakya.MY3jR mY3jR, Function2 block) {
            Intrinsics.checkNotNullParameter(block, "block");
            ReentrantLock reentrantLock = this.zDWsfFRp;
            reentrantLock.lock();
            if (mY3jR != null) {
                try {
                    this.eLbhX59K = mY3jR;
                } finally {
                    reentrantLock.unlock();
                }
            }
            block.invoke(this.eszJ2B0a, this.aXYSYCVY);
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function2 {
        final /* synthetic */ RkdvoZ $loadType;
        final /* synthetic */ ROakya $viewportHint;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(RkdvoZ rkdvoZ, ROakya rOakya) {
            super(2);
            this.$loadType = rkdvoZ;
            this.$viewportHint = rOakya;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((MY3jR) obj, (MY3jR) obj2);
            return Unit.INSTANCE;
        }

        public final void invoke(MY3jR prependHint, MY3jR appendHint) {
            Intrinsics.checkNotNullParameter(prependHint, "prependHint");
            Intrinsics.checkNotNullParameter(appendHint, "appendHint");
            if (this.$loadType == RkdvoZ.PREPEND) {
                prependHint.eLbhX59K(this.$viewportHint);
            } else {
                appendHint.eLbhX59K(this.$viewportHint);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR {
        public final kotlinx.coroutines.flow.AliKj1I aXYSYCVY = kotlinx.coroutines.flow.RNKsLmd.aXYSYCVY(1, 0, kotlinx.coroutines.channels.MY3jR.DROP_OLDEST, 2, null);
        public ROakya eszJ2B0a;

        public MY3jR() {
        }

        public final ROakya aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public final void eLbhX59K(ROakya rOakya) {
            this.eszJ2B0a = rOakya;
            if (rOakya != null) {
                this.aXYSYCVY.eLbhX59K(rOakya);
            }
        }

        public final kotlinx.coroutines.flow.HicDZW eszJ2B0a() {
            return this.aXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function2 {
        final /* synthetic */ ROakya $viewportHint;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(ROakya rOakya) {
            super(2);
            this.$viewportHint = rOakya;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((MY3jR) obj, (MY3jR) obj2);
            return Unit.INSTANCE;
        }

        public final void invoke(MY3jR prependHint, MY3jR appendHint) {
            Intrinsics.checkNotNullParameter(prependHint, "prependHint");
            Intrinsics.checkNotNullParameter(appendHint, "appendHint");
            if (AXWzg4r.eszJ2B0a(this.$viewportHint, prependHint.aXYSYCVY(), RkdvoZ.PREPEND)) {
                prependHint.eLbhX59K(this.$viewportHint);
            }
            if (AXWzg4r.eszJ2B0a(this.$viewportHint, appendHint.aXYSYCVY(), RkdvoZ.APPEND)) {
                appendHint.eLbhX59K(this.$viewportHint);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class RFQ3AA8 {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[RkdvoZ.values().length];
            try {
                iArr[RkdvoZ.PREPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RkdvoZ.APPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    public final ROakya.MY3jR aXYSYCVY() {
        return this.eszJ2B0a.aXYSYCVY();
    }

    public final kotlinx.coroutines.flow.HicDZW eLbhX59K(RkdvoZ loadType) {
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        int i10 = RFQ3AA8.eszJ2B0a[loadType.ordinal()];
        if (i10 == 1) {
            return this.eszJ2B0a.eLbhX59K();
        }
        if (i10 == 2) {
            return this.eszJ2B0a.eszJ2B0a();
        }
        throw new IllegalArgumentException("invalid load type for hints");
    }

    public final void eszJ2B0a(RkdvoZ loadType, ROakya viewportHint) {
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        Intrinsics.checkNotNullParameter(viewportHint, "viewportHint");
        if (loadType == RkdvoZ.PREPEND || loadType == RkdvoZ.APPEND) {
            this.eszJ2B0a.zDWsfFRp(null, new LNd998w(loadType, viewportHint));
            return;
        }
        throw new IllegalArgumentException(("invalid load type for reset: " + loadType).toString());
    }

    public final void zDWsfFRp(ROakya viewportHint) {
        Intrinsics.checkNotNullParameter(viewportHint, "viewportHint");
        this.eszJ2B0a.zDWsfFRp(viewportHint instanceof ROakya.MY3jR ? (ROakya.MY3jR) viewportHint : null, new N1vNRFSd(viewportHint));
    }
}
