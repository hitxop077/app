package p113dk;

import android.content.Context;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR {
    public static final C1319MY3jR aXYSYCVY = new C1319MY3jR(null);
    public static final int eLbhX59K = 8;
    public static MY3jR zDWsfFRp;
    public Context eszJ2B0a;

    /* JADX INFO: renamed from: dk.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1319MY3jR {
        public /* synthetic */ C1319MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final synchronized MY3jR eszJ2B0a(Context context) {
            MY3jR mY3jR;
            try {
                Intrinsics.checkNotNullParameter(context, "context");
                mY3jR = null;
                byte b10 = 0;
                if (MY3jR.zDWsfFRp == null) {
                    MY3jR.zDWsfFRp = new MY3jR(context, b10 == true ? 1 : 0);
                }
                MY3jR mY3jR2 = MY3jR.zDWsfFRp;
                if (mY3jR2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("INSTANCE");
                } else {
                    mY3jR = mY3jR2;
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return mY3jR;
        }

        public C1319MY3jR() {
        }
    }

    public /* synthetic */ MY3jR(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    public static final synchronized MY3jR eLbhX59K(Context context) {
        return aXYSYCVY.eszJ2B0a(context);
    }

    public MY3jR(Context context) {
        this.eszJ2B0a = context;
    }
}
