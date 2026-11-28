package p478pj;

import android.content.Context;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.repository.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR implements p448oj.MY3jR {
    public static final C2189MY3jR aXYSYCVY = new C2189MY3jR(null);
    public static final int eLbhX59K = 8;
    public final Context eszJ2B0a;

    /* JADX INFO: renamed from: pj.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2189MY3jR {
        public /* synthetic */ C2189MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MY3jR eszJ2B0a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new MY3jR(context, null);
        }

        public C2189MY3jR() {
        }
    }

    public /* synthetic */ MY3jR(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    @Override // p448oj.RFQ3AA8
    public void eszJ2B0a(JQAVH callback, String onboardPsp, String ifscList, boolean z10, String screenName) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(onboardPsp, "onboardPsp");
        Intrinsics.checkNotNullParameter(ifscList, "ifscList");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
    }

    public MY3jR(Context context) {
        this.eszJ2B0a = context;
    }
}
