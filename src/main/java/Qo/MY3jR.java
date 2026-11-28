package Qo;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class MY3jR {
    public Object eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends MY3jR {
        public Object aXYSYCVY;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Object progressBarData) {
            super(progressBarData, null);
            Intrinsics.checkNotNullParameter(progressBarData, "progressBarData");
            this.aXYSYCVY = progressBarData;
        }
    }

    /* JADX INFO: renamed from: Qo.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0172MY3jR extends MY3jR {
        public Object aXYSYCVY;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0172MY3jR(Object emptyStateModel) {
            super(emptyStateModel, null);
            Intrinsics.checkNotNullParameter(emptyStateModel, "emptyStateModel");
            this.aXYSYCVY = emptyStateModel;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends MY3jR {
        public Object aXYSYCVY;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Object networkErrorData) {
            super(networkErrorData, null);
            Intrinsics.checkNotNullParameter(networkErrorData, "networkErrorData");
            this.aXYSYCVY = networkErrorData;
        }
    }

    public /* synthetic */ MY3jR(Object obj, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj);
    }

    public final Object eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public MY3jR(Object obj) {
        this.eszJ2B0a = obj;
    }
}
