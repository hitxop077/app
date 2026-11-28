package p055bm;

import Ml.JQAVH;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst extends Dl.MY3jR implements RFQ3AA8 {
    public static final MY3jR fdmP9GD = new MY3jR(null);
    public static volatile AAnYcst vskcqLTQ;
    public final RFQ3AA8 xINpNt2d;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AAnYcst eszJ2B0a(Hl.MY3jR rechargeLocalDataSource, RFQ3AA8 rechargeRemoteDataSource) {
            AAnYcst aAnYcst;
            Intrinsics.checkNotNullParameter(rechargeLocalDataSource, "rechargeLocalDataSource");
            Intrinsics.checkNotNullParameter(rechargeRemoteDataSource, "rechargeRemoteDataSource");
            AAnYcst aAnYcst2 = AAnYcst.vskcqLTQ;
            if (aAnYcst2 != null) {
                return aAnYcst2;
            }
            synchronized (this) {
                aAnYcst = new AAnYcst(rechargeLocalDataSource, rechargeRemoteDataSource);
                AAnYcst.vskcqLTQ = aAnYcst;
            }
            return aAnYcst;
        }

        public MY3jR() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AAnYcst(Hl.MY3jR rechargeLocalDataSource, RFQ3AA8 mobileRemoteDataSource) {
        super(rechargeLocalDataSource, mobileRemoteDataSource);
        Intrinsics.checkNotNullParameter(rechargeLocalDataSource, "rechargeLocalDataSource");
        Intrinsics.checkNotNullParameter(mobileRemoteDataSource, "mobileRemoteDataSource");
        this.xINpNt2d = mobileRemoteDataSource;
    }

    @Override // p055bm.RFQ3AA8
    public void aXYSYCVY(String tag, JQAVH onSuccess, String mobileNumber, Object obj) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(mobileNumber, "mobileNumber");
        this.xINpNt2d.aXYSYCVY(tag, onSuccess, mobileNumber, obj);
    }
}
