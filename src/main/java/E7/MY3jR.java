package E7;

import G7.W7Cnq5;
import android.app.Activity;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class MY3jR {
    public static final AAnYcst eszJ2B0a = new AAnYcst(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C0034MY3jR eszJ2B0a() {
            return new C0034MY3jR();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: renamed from: E7.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0034MY3jR {
        public H7.MY3jR aXYSYCVY;
        public boolean eLbhX59K = true;
        public Activity eszJ2B0a;

        public final C0034MY3jR aXYSYCVY(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.eszJ2B0a = activity;
            return this;
        }

        public final C0034MY3jR eLbhX59K(boolean z10) {
            this.eLbhX59K = z10;
            return this;
        }

        public final MY3jR eszJ2B0a() {
            if (this.eszJ2B0a == null) {
                throw new IllegalStateException("Activity must be provided");
            }
            if (this.aXYSYCVY == null) {
                throw new IllegalStateException("JankStatsListener must be provided");
            }
            Activity activity = this.eszJ2B0a;
            Intrinsics.checkNotNull(activity);
            H7.MY3jR mY3jR = this.aXYSYCVY;
            Intrinsics.checkNotNull(mY3jR);
            return new W7Cnq5(activity, mY3jR, this.eLbhX59K);
        }

        public final C0034MY3jR zDWsfFRp(H7.MY3jR listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.aXYSYCVY = listener;
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class RFQ3AA8 {
        public abstract void aXYSYCVY();

        public abstract void eszJ2B0a();
    }

    public abstract RFQ3AA8 aXYSYCVY(String str);

    public abstract void eszJ2B0a();
}
