package net.one97.paytm.vipcashback.helper;

import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.NetworkCustomError;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class XbU7b {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends XbU7b {
        public AAnYcst() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends XbU7b {
        public LNd998w() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends XbU7b {
        public final NetworkCustomError aXYSYCVY;
        public final int eLbhX59K;
        public final Object eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Object result, NetworkCustomError networkCustomError, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(result, "result");
            this.eszJ2B0a = result;
            this.aXYSYCVY = networkCustomError;
            this.eLbhX59K = i10;
        }

        public final Object aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public final NetworkCustomError eszJ2B0a() {
            return this.aXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends XbU7b {
        public final CJRCommonNetworkCall eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(CJRCommonNetworkCall call) {
            super(null);
            Intrinsics.checkNotNullParameter(call, "call");
            this.eszJ2B0a = call;
        }

        public final CJRCommonNetworkCall eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends XbU7b {
        public final Object eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Object result) {
            super(null);
            Intrinsics.checkNotNullParameter(result, "result");
            this.eszJ2B0a = result;
        }

        public final Object eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    public /* synthetic */ XbU7b(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public XbU7b() {
    }
}
