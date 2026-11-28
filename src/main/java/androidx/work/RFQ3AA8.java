package androidx.work;

import java.util.concurrent.Executor;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Ctz0A;
import kotlinx.coroutines.Q5YIo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 {
    public static final AAnYcst n84TFkA9 = new AAnYcst(null);
    public final CoroutineContext aXYSYCVY;
    public final I1KGSb0S dUI84;
    public final Executor eLbhX59K;
    public final Executor eszJ2B0a;
    public final FsJiNjAN ivfTYNl;
    public final boolean jAM6dcNA;
    public final int mTWLV;
    public final wodoxfe.MY3jR oZ7qYn;
    public final U080F osx7Pl0E;
    public final QChIE25g oyaOvpOs;
    public final String q1ORKN;
    public final wodoxfe.MY3jR qLLw0g;
    public final int rJCQt16;
    public final wodoxfe.MY3jR rjljd6i;
    public final boolean rtsRj;
    public final int uTIfLNK0;
    public final int uYRSwDm;
    public final int yxejkub;
    public final androidx.work.AAnYcst zDWsfFRp;
    public final wodoxfe.MY3jR zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public CoroutineContext aXYSYCVY;
        public I1KGSb0S dUI84;
        public FsJiNjAN eLbhX59K;
        public Executor eszJ2B0a;
        public Executor ivfTYNl;
        public wodoxfe.MY3jR oZ7qYn;
        public androidx.work.AAnYcst osx7Pl0E;
        public String q1ORKN;
        public wodoxfe.MY3jR qLLw0g;
        public wodoxfe.MY3jR rjljd6i;
        public QChIE25g rtsRj;
        public int uYRSwDm;
        public U080F zDWsfFRp;
        public wodoxfe.MY3jR zPJpxWz;
        public int uTIfLNK0 = 4;
        public int yxejkub = IntCompanionObject.MAX_VALUE;
        public int mTWLV = 20;
        public int rJCQt16 = 8;
        public boolean jAM6dcNA = true;

        public final androidx.work.AAnYcst aXYSYCVY() {
            return this.osx7Pl0E;
        }

        public final U080F dUI84() {
            return this.zDWsfFRp;
        }

        public final int eLbhX59K() {
            return this.rJCQt16;
        }

        public final RFQ3AA8 eszJ2B0a() {
            return new RFQ3AA8(this);
        }

        public final Executor ivfTYNl() {
            return this.eszJ2B0a;
        }

        public final wodoxfe.MY3jR jAM6dcNA() {
            return this.qLLw0g;
        }

        public final QChIE25g mTWLV() {
            return this.rtsRj;
        }

        public final int oZ7qYn() {
            return this.uTIfLNK0;
        }

        public final wodoxfe.MY3jR osx7Pl0E() {
            return this.oZ7qYn;
        }

        public final wodoxfe.MY3jR oyaOvpOs() {
            return this.zPJpxWz;
        }

        public final int q1ORKN() {
            return this.uYRSwDm;
        }

        public final int qLLw0g() {
            return this.mTWLV;
        }

        public final CoroutineContext rJCQt16() {
            return this.aXYSYCVY;
        }

        public final boolean rjljd6i() {
            return this.jAM6dcNA;
        }

        public final FsJiNjAN rtsRj() {
            return this.eLbhX59K;
        }

        public final I1KGSb0S uTIfLNK0() {
            return this.dUI84;
        }

        public final wodoxfe.MY3jR uYRSwDm() {
            return this.rjljd6i;
        }

        public final Executor yxejkub() {
            return this.ivfTYNl;
        }

        public final String zDWsfFRp() {
            return this.q1ORKN;
        }

        public final int zPJpxWz() {
            return this.yxejkub;
        }
    }

    public RFQ3AA8(MY3jR builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        CoroutineContext coroutineContextRJCQt16 = builder.rJCQt16();
        Executor executorIvfTYNl = builder.ivfTYNl();
        if (executorIvfTYNl == null) {
            executorIvfTYNl = coroutineContextRJCQt16 != null ? LNd998w.zDWsfFRp(coroutineContextRJCQt16) : null;
            if (executorIvfTYNl == null) {
                executorIvfTYNl = LNd998w.ivfTYNl(false);
            }
        }
        this.eszJ2B0a = executorIvfTYNl;
        if (coroutineContextRJCQt16 == null) {
            coroutineContextRJCQt16 = builder.ivfTYNl() != null ? Ctz0A.aXYSYCVY(executorIvfTYNl) : Q5YIo.eszJ2B0a();
        }
        this.aXYSYCVY = coroutineContextRJCQt16;
        this.jAM6dcNA = builder.yxejkub() == null;
        Executor executorYxejkub = builder.yxejkub();
        this.eLbhX59K = executorYxejkub == null ? LNd998w.ivfTYNl(true) : executorYxejkub;
        androidx.work.AAnYcst aAnYcstAXYSYCVY = builder.aXYSYCVY();
        this.zDWsfFRp = aAnYcstAXYSYCVY == null ? new UjGBKKw() : aAnYcstAXYSYCVY;
        FsJiNjAN fsJiNjANRtsRj = builder.rtsRj();
        this.ivfTYNl = fsJiNjANRtsRj == null ? GU39Hcg.eszJ2B0a : fsJiNjANRtsRj;
        U080F u080fDUI84 = builder.dUI84();
        this.osx7Pl0E = u080fDUI84 == null ? RkdvoZ.eszJ2B0a : u080fDUI84;
        I1KGSb0S i1KGSb0SUTIfLNK0 = builder.uTIfLNK0();
        this.dUI84 = i1KGSb0SUTIfLNK0 == null ? new androidx.work.impl.N1vNRFSd() : i1KGSb0SUTIfLNK0;
        this.uTIfLNK0 = builder.oZ7qYn();
        this.uYRSwDm = builder.q1ORKN();
        this.yxejkub = builder.zPJpxWz();
        this.rJCQt16 = builder.qLLw0g();
        this.oZ7qYn = builder.osx7Pl0E();
        this.rjljd6i = builder.uYRSwDm();
        this.zPJpxWz = builder.oyaOvpOs();
        this.qLLw0g = builder.jAM6dcNA();
        this.q1ORKN = builder.zDWsfFRp();
        this.mTWLV = builder.eLbhX59K();
        this.rtsRj = builder.rjljd6i();
        QChIE25g qChIE25gMTWLV = builder.mTWLV();
        this.oyaOvpOs = qChIE25gMTWLV == null ? LNd998w.osx7Pl0E() : qChIE25gMTWLV;
    }

    public final int aXYSYCVY() {
        return this.mTWLV;
    }

    public final int dUI84() {
        return this.yxejkub;
    }

    public final String eLbhX59K() {
        return this.q1ORKN;
    }

    public final androidx.work.AAnYcst eszJ2B0a() {
        return this.zDWsfFRp;
    }

    public final wodoxfe.MY3jR ivfTYNl() {
        return this.oZ7qYn;
    }

    public final wodoxfe.MY3jR jAM6dcNA() {
        return this.zPJpxWz;
    }

    public final wodoxfe.MY3jR mTWLV() {
        return this.qLLw0g;
    }

    public final int oZ7qYn() {
        return this.rJCQt16;
    }

    public final U080F osx7Pl0E() {
        return this.osx7Pl0E;
    }

    public final wodoxfe.MY3jR q1ORKN() {
        return this.rjljd6i;
    }

    public final I1KGSb0S qLLw0g() {
        return this.dUI84;
    }

    public final FsJiNjAN rJCQt16() {
        return this.ivfTYNl;
    }

    public final int rjljd6i() {
        return this.uYRSwDm;
    }

    public final boolean rtsRj() {
        return this.rtsRj;
    }

    public final Executor uTIfLNK0() {
        return this.eLbhX59K;
    }

    public final QChIE25g uYRSwDm() {
        return this.oyaOvpOs;
    }

    public final CoroutineContext yxejkub() {
        return this.aXYSYCVY;
    }

    public final Executor zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public final int zPJpxWz() {
        return this.uTIfLNK0;
    }
}
