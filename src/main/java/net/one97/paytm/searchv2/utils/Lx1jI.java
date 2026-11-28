package net.one97.paytm.searchv2.utils;

import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.NetworkCustomError;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class Lx1jI {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lx1jI {
        public AAnYcst() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lx1jI {
        public LNd998w() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lx1jI {
        public final NetworkCustomError aXYSYCVY;
        public final int eLbhX59K;
        public final Object eszJ2B0a;
        public final CJRCommonNetworkCall zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Object result, NetworkCustomError networkCustomError, int i10, CJRCommonNetworkCall cJRCommonNetworkCall) {
            super(null);
            Intrinsics.checkNotNullParameter(result, "result");
            this.eszJ2B0a = result;
            this.aXYSYCVY = networkCustomError;
            this.eLbhX59K = i10;
            this.zDWsfFRp = cJRCommonNetworkCall;
        }

        public final NetworkCustomError aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final CJRCommonNetworkCall eszJ2B0a() {
            return this.zDWsfFRp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lx1jI {
        public N1vNRFSd() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lx1jI {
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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lx1jI {
        public final Object eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(Object result) {
            super(null);
            Intrinsics.checkNotNullParameter(result, "result");
            this.eszJ2B0a = result;
        }

        public final Object eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    public /* synthetic */ Lx1jI(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public Lx1jI() {
    }
}
