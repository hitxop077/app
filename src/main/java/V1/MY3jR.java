package V1;

import android.content.Context;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR {
    public static final AAnYcst aXYSYCVY = new AAnYcst(null);
    public static volatile MY3jR eLbhX59K;
    public final V1.LNd998w eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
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
                    mY3jR = new MY3jR(context, null);
                    MY3jR.eLbhX59K = mY3jR;
                }
            }
            return mY3jR;
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w {
        void eszJ2B0a(String str, String str2);
    }

    /* JADX INFO: renamed from: V1.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC0206MY3jR {
        void eLbhX59K(RFQ3AA8 rfq3aa8);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum RFQ3AA8 {
        BANNER,
        VIDEO_IMPRESSION,
        VIDEO_FIRST_QUARTILE,
        VIDEO_SECOND_QUARTILE,
        VIDEO_THIRD_QUARTILE,
        VIDEO_FOURTH_QUARTILE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<RFQ3AA8> getEntries() {
            return $ENTRIES;
        }
    }

    public /* synthetic */ MY3jR(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    public final void eLbhX59K(W1.MY3jR adInstance) {
        Intrinsics.checkNotNullParameter(adInstance, "adInstance");
        V1.LNd998w lNd998w = this.eszJ2B0a;
        if (lNd998w != null) {
            lNd998w.ivfTYNl(adInstance);
        }
    }

    public MY3jR(Context context) {
        this.eszJ2B0a = V1.LNd998w.uTIfLNK0.eLbhX59K(context);
    }
}
