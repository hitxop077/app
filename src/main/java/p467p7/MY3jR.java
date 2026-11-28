package p467p7;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR {
    public static final C2159MY3jR aXYSYCVY = new C2159MY3jR(null);
    public static final Object eLbhX59K = new Object();
    public static LinkedBlockingQueue ivfTYNl;
    public static MY3jR zDWsfFRp;
    public final ThreadPoolExecutor eszJ2B0a;

    /* JADX INFO: renamed from: p7.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2159MY3jR {
        public /* synthetic */ C2159MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ThreadPoolExecutor aXYSYCVY(int i10) {
            MY3jR.ivfTYNl = new LinkedBlockingQueue();
            return new ThreadPoolExecutor(i10, i10, 0L, TimeUnit.MILLISECONDS, MY3jR.ivfTYNl, new RFQ3AA8("Pool"));
        }

        public final MY3jR eszJ2B0a() {
            if (MY3jR.zDWsfFRp == null) {
                synchronized (MY3jR.eLbhX59K) {
                    int iAvailableProcessors = (Runtime.getRuntime().availableProcessors() * 2) + 1;
                    U5.MY3jR.eszJ2B0a.eszJ2B0a("poolTest", Intrinsics.stringPlus("Pool size:", Integer.valueOf(iAvailableProcessors)));
                    MY3jR.zDWsfFRp = new MY3jR(MY3jR.aXYSYCVY.aXYSYCVY(iAvailableProcessors), null);
                    Unit unit = Unit.INSTANCE;
                }
            }
            return MY3jR.zDWsfFRp;
        }

        public C2159MY3jR() {
        }
    }

    public /* synthetic */ MY3jR(ThreadPoolExecutor threadPoolExecutor, DefaultConstructorMarker defaultConstructorMarker) {
        this(threadPoolExecutor);
    }

    public final ThreadPoolExecutor osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public MY3jR(ThreadPoolExecutor threadPoolExecutor) {
        this.eszJ2B0a = threadPoolExecutor;
    }
}
