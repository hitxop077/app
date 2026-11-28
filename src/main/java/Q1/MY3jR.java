package Q1;

import android.content.Context;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR {
    public static final C0165MY3jR aXYSYCVY = new C0165MY3jR(null);
    public static volatile MY3jR eLbhX59K;
    public final Context eszJ2B0a;

    /* JADX INFO: renamed from: Q1.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0165MY3jR {
        public /* synthetic */ C0165MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MY3jR eszJ2B0a(Context context) {
            MY3jR mY3jR;
            Intrinsics.checkNotNullParameter(context, "context");
            MY3jR mY3jR2 = MY3jR.eLbhX59K;
            if (mY3jR2 != null) {
                return mY3jR2;
            }
            synchronized (this) {
                mY3jR = MY3jR.eLbhX59K;
                if (mY3jR == null) {
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    mY3jR = new MY3jR(applicationContext, null);
                    MY3jR.eLbhX59K = mY3jR;
                }
            }
            return mY3jR;
        }

        public C0165MY3jR() {
        }
    }

    public /* synthetic */ MY3jR(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    public final void eLbhX59K(String adId, String str, List list, Map map) {
        Intrinsics.checkNotNullParameter(adId, "adId");
        Intrinsics.checkNotNullParameter(map, "map");
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        Objects.toString(list);
        new X1.MY3jR(this.eszJ2B0a).aXYSYCVY(list, adId, map);
    }

    public MY3jR(Context context) {
        this.eszJ2B0a = context;
    }
}
