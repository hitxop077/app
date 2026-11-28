package net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.network.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AAnYcst {
    public final N1vNRFSd aXYSYCVY;
    public final Object eszJ2B0a;

    /* JADX INFO: renamed from: net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2054AAnYcst extends AAnYcst {
        /* JADX WARN: Illegal instructions before constructor call */
        public C2054AAnYcst(N1vNRFSd error) {
            Intrinsics.checkNotNullParameter(error, "error");
            DefaultConstructorMarker defaultConstructorMarker = null;
            super(defaultConstructorMarker, error, 1, defaultConstructorMarker);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AAnYcst {
        /* JADX WARN: Illegal instructions before constructor call */
        public MY3jR(N1vNRFSd error) {
            Intrinsics.checkNotNullParameter(error, "error");
            DefaultConstructorMarker defaultConstructorMarker = null;
            super(defaultConstructorMarker, error, 1, defaultConstructorMarker);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends AAnYcst {
        public RFQ3AA8(Object obj) {
            super(obj, null, 2, 0 == true ? 1 : 0);
        }
    }

    public /* synthetic */ AAnYcst(Object obj, N1vNRFSd n1vNRFSd, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, n1vNRFSd);
    }

    public final N1vNRFSd aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final Object eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public AAnYcst(Object obj, N1vNRFSd n1vNRFSd) {
        this.eszJ2B0a = obj;
        this.aXYSYCVY = n1vNRFSd;
    }

    public /* synthetic */ AAnYcst(Object obj, N1vNRFSd n1vNRFSd, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : obj, (i10 & 2) != 0 ? null : n1vNRFSd, null);
    }
}
