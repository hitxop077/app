package p269io.ktor.http.cio;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.ZTkvew3;
import p269io.ktor.utils.io.LNd998w;
import p591tb.Gyx10a;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class XbU7b {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends XbU7b {
        public final LNd998w aXYSYCVY;
        public final ZTkvew3 eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(ZTkvew3 headers, LNd998w body) {
            super(null);
            Intrinsics.checkNotNullParameter(headers, "headers");
            Intrinsics.checkNotNullParameter(body, "body");
            this.eszJ2B0a = headers;
            this.aXYSYCVY = body;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends XbU7b {
        public final Gyx10a eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Gyx10a body) {
            super(null);
            Intrinsics.checkNotNullParameter(body, "body");
            this.eszJ2B0a = body;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends XbU7b {
        public final Gyx10a eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Gyx10a body) {
            super(null);
            Intrinsics.checkNotNullParameter(body, "body");
            this.eszJ2B0a = body;
        }
    }

    public /* synthetic */ XbU7b(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public XbU7b() {
    }
}
