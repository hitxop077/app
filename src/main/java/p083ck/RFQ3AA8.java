package p083ck;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.model.lite.UpiPluginUPILiteDataModel;
import net.one97.paytm.pluginupi.common.model.transaction.UpiPluginCommonPayRequestModelPlugin;
import net.one97.paytm.pluginupi.common.repository.GU39Hcg;
import p143ek.Gyx10a;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class RFQ3AA8 {
    public static RFQ3AA8 ivfTYNl;
    public Gyx10a aXYSYCVY;
    public p113dk.MY3jR eszJ2B0a;
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public static final int zDWsfFRp = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final synchronized RFQ3AA8 eszJ2B0a(p113dk.MY3jR localDataSource, Gyx10a remoteDataSource) {
            try {
                Intrinsics.checkNotNullParameter(localDataSource, "localDataSource");
                Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
                if (RFQ3AA8.ivfTYNl == null) {
                    RFQ3AA8.ivfTYNl = new RFQ3AA8(localDataSource, remoteDataSource, null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return RFQ3AA8.ivfTYNl;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ RFQ3AA8(p113dk.MY3jR mY3jR, Gyx10a gyx10a, DefaultConstructorMarker defaultConstructorMarker) {
        this(mY3jR, gyx10a);
    }

    public static final synchronized RFQ3AA8 eLbhX59K(p113dk.MY3jR mY3jR, Gyx10a gyx10a) {
        return eLbhX59K.eszJ2B0a(mY3jR, gyx10a);
    }

    public void dUI84(GU39Hcg.MY3jR callback, UpiPluginUPILiteDataModel model) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(model, "model");
        this.aXYSYCVY.jNLC3lHE(callback, model);
    }

    public void ivfTYNl(AAnYcst callback, String requestId) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        this.aXYSYCVY.gOqrBax(callback, requestId);
    }

    public void oZ7qYn(GU39Hcg.MY3jR callback, UpiPluginCommonPayRequestModelPlugin model) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(model, "model");
        this.aXYSYCVY.htsFy(callback, model);
    }

    public void osx7Pl0E(AAnYcst callback, String lrn, String str, String apiTag) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(lrn, "lrn");
        Intrinsics.checkNotNullParameter(apiTag, "apiTag");
        this.aXYSYCVY.bzHsCEa(callback, lrn, str, apiTag);
    }

    public void zDWsfFRp(GU39Hcg.MY3jR callback, String autoPayData) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(autoPayData, "autoPayData");
        this.aXYSYCVY.aNB31q(callback, autoPayData);
    }

    public RFQ3AA8(p113dk.MY3jR mY3jR, Gyx10a gyx10a) {
        this.eszJ2B0a = mY3jR;
        this.aXYSYCVY = gyx10a;
    }
}
