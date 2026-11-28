package p128e5;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b implements N1vNRFSd {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static XbU7b eLbhX59K;
    public final Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void aXYSYCVY(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            synchronized (Z4.XbU7b.class) {
                try {
                    if (XbU7b.eLbhX59K == null) {
                        XbU7b.eLbhX59K = new XbU7b(context, null);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public final N1vNRFSd eszJ2B0a() {
            XbU7b xbU7b = XbU7b.eLbhX59K;
            if (xbU7b != null) {
                return xbU7b;
            }
            throw new p159f5.MY3jR("You need to call init() at least once to create the singleton");
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ XbU7b(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    public static final void dUI84(Context context) {
        aXYSYCVY.aXYSYCVY(context);
    }

    public static final N1vNRFSd osx7Pl0E() {
        return aXYSYCVY.eszJ2B0a();
    }

    @Override // p128e5.N1vNRFSd
    public LNd998w aXYSYCVY() {
        return new LNd998w(new Y4.MY3jR(this.eszJ2B0a));
    }

    @Override // p128e5.N1vNRFSd
    public AAnYcst eLbhX59K() {
        return new AAnYcst(new Y4.MY3jR(this.eszJ2B0a));
    }

    @Override // p128e5.N1vNRFSd
    public p128e5.MY3jR eszJ2B0a() {
        return new p128e5.MY3jR(new Y4.MY3jR(this.eszJ2B0a));
    }

    public XbU7b(Context context) {
        this.eszJ2B0a = context;
    }
}
