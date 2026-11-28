package Y2;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class H8UuVVi implements com.paytm.android.chat.base.JQAVH {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends H8UuVVi {
        public final p759z2.MY3jR eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(p759z2.MY3jR status) {
            super(null);
            Intrinsics.checkNotNullParameter(status, "status");
            this.eszJ2B0a = status;
        }

        public final p759z2.MY3jR eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends H8UuVVi {
        public final List eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(List chatModelList) {
            super(null);
            Intrinsics.checkNotNullParameter(chatModelList, "chatModelList");
            this.eszJ2B0a = chatModelList;
        }

        public final List eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends H8UuVVi {
        public final List aXYSYCVY;
        public final boolean eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(boolean z10, List messages) {
            super(null);
            Intrinsics.checkNotNullParameter(messages, "messages");
            this.eszJ2B0a = z10;
            this.aXYSYCVY = messages;
        }

        public final List aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final boolean eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends H8UuVVi {
        public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

        public RFQ3AA8() {
            super(null);
        }
    }

    public /* synthetic */ H8UuVVi(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public H8UuVVi() {
    }
}
