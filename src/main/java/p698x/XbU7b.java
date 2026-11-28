package p698x;

import android.os.Looper;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import p579t.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b {
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public static boolean osx7Pl0E;
    public final N1vNRFSd aXYSYCVY;
    public final N1vNRFSd eLbhX59K;
    public final N1vNRFSd eszJ2B0a;
    public final N1vNRFSd zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends Lambda implements Function0 {
            public static final AAnYcst INSTANCE = new AAnYcst();

            public AAnYcst() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "Must be called on a background thread, was called on " + XbU7b.ivfTYNl.zPJpxWz() + '.';
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w extends Lambda implements Function0 {
            public static final LNd998w INSTANCE = new LNd998w();

            public LNd998w() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "Must be called on a blocking thread, was called on " + XbU7b.ivfTYNl.zPJpxWz() + '.';
            }
        }

        /* JADX INFO: renamed from: x.XbU7b$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class C2325MY3jR extends FunctionReferenceImpl implements Function0 {
            public C2325MY3jR(Object obj) {
                super(0, obj, MY3jR.class, "isBackgroundThread", "isBackgroundThread()Z", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(((MY3jR) this.receiver).qLLw0g());
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class N1vNRFSd extends FunctionReferenceImpl implements Function0 {
            public N1vNRFSd(Object obj) {
                super(0, obj, MY3jR.class, "isNotMainThread", "isNotMainThread()Z", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(((MY3jR) this.receiver).uTIfLNK0());
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class RFQ3AA8 extends FunctionReferenceImpl implements Function0 {
            public RFQ3AA8(Object obj) {
                super(0, obj, MY3jR.class, "isBlockingThread", "isBlockingThread()Z", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(((MY3jR) this.receiver).q1ORKN());
            }
        }

        /* JADX INFO: renamed from: x.XbU7b$MY3jR$XbU7b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2326XbU7b extends Lambda implements Function0 {
            public static final C2326XbU7b INSTANCE = new C2326XbU7b();

            public C2326XbU7b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "Must not be called on a main thread, was called on " + XbU7b.ivfTYNl.zPJpxWz() + '.';
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void dUI84() {
            oZ7qYn(new N1vNRFSd(this), C2326XbU7b.INSTANCE);
        }

        public final void ivfTYNl() {
            oZ7qYn(new C2325MY3jR(this), AAnYcst.INSTANCE);
        }

        public final void oZ7qYn(Function0 function0, Function0 function1) {
            if (((Boolean) function0.invoke()).booleanValue()) {
                return;
            }
            W7Cnq5.osx7Pl0E().aXYSYCVY((String) function1.invoke());
            rjljd6i();
        }

        public final void osx7Pl0E() {
            oZ7qYn(new RFQ3AA8(this), LNd998w.INSTANCE);
        }

        public final boolean q1ORKN() {
            String threadName = zPJpxWz();
            Intrinsics.checkNotNullExpressionValue(threadName, "threadName");
            return StringsKt.contains$default((CharSequence) threadName, (CharSequence) "Firebase Blocking Thread #", false, 2, (Object) null);
        }

        public final boolean qLLw0g() {
            String threadName = zPJpxWz();
            Intrinsics.checkNotNullExpressionValue(threadName, "threadName");
            return StringsKt.contains$default((CharSequence) threadName, (CharSequence) "Firebase Background Thread #", false, 2, (Object) null);
        }

        public final boolean rjljd6i() {
            return XbU7b.osx7Pl0E;
        }

        public final boolean uTIfLNK0() {
            return !Looper.getMainLooper().isCurrentThread();
        }

        public final void uYRSwDm(boolean z10) {
            XbU7b.osx7Pl0E = z10;
        }

        public final String zPJpxWz() {
            return Thread.currentThread().getName();
        }

        public MY3jR() {
        }
    }

    public XbU7b(ExecutorService backgroundExecutorService, ExecutorService blockingExecutorService) {
        Intrinsics.checkNotNullParameter(backgroundExecutorService, "backgroundExecutorService");
        Intrinsics.checkNotNullParameter(blockingExecutorService, "blockingExecutorService");
        this.eszJ2B0a = new N1vNRFSd(backgroundExecutorService);
        this.aXYSYCVY = new N1vNRFSd(backgroundExecutorService);
        this.eLbhX59K = new N1vNRFSd(backgroundExecutorService);
        this.zDWsfFRp = new N1vNRFSd(blockingExecutorService);
    }

    public static final void eLbhX59K() {
        ivfTYNl.ivfTYNl();
    }

    public static final void ivfTYNl() {
        ivfTYNl.dUI84();
    }

    public static final void osx7Pl0E(boolean z10) {
        ivfTYNl.uYRSwDm(z10);
    }

    public static final void zDWsfFRp() {
        ivfTYNl.osx7Pl0E();
    }
}
