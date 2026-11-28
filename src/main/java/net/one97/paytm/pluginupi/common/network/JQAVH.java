package net.one97.paytm.pluginupi.common.network;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class JQAVH {
    public final N1vNRFSd aXYSYCVY;
    public final Object eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends JQAVH {
        public AAnYcst(Object obj) {
            super(obj, null, 2, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends JQAVH {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(N1vNRFSd error, Object obj) {
            super(obj, error, null);
            Intrinsics.checkNotNullParameter(error, "error");
        }

        public /* synthetic */ MY3jR(N1vNRFSd n1vNRFSd, Object obj, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(n1vNRFSd, (i10 & 2) != 0 ? null : obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends JQAVH {
        public RFQ3AA8(Object obj) {
            super(obj, null, 2, 0 == true ? 1 : 0);
        }
    }

    public /* synthetic */ JQAVH(Object obj, N1vNRFSd n1vNRFSd, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, n1vNRFSd);
    }

    public final N1vNRFSd aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final Object eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public JQAVH(Object obj, N1vNRFSd n1vNRFSd) {
        this.eszJ2B0a = obj;
        this.aXYSYCVY = n1vNRFSd;
    }

    public /* synthetic */ JQAVH(Object obj, N1vNRFSd n1vNRFSd, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : obj, (i10 & 2) != 0 ? null : n1vNRFSd, null);
    }
}
