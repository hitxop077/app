package K6;

import D0.RFQ3AA8;
import M6.LNd998w;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.scannerx.usecase.JQAVH;
import java.util.concurrent.Executor;
import kotlin.NoWhenBranchMatchedException;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedRange;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst implements K6.MY3jR {
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public final LNd998w.AAnYcst aXYSYCVY;
    public final Function0 eLbhX59K;
    public final Executor eszJ2B0a;
    public final Function0 zDWsfFRp;

    /* JADX INFO: renamed from: K6.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class C0103AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[LNd998w.RFQ3AA8.values().length];
            try {
                iArr[LNd998w.RFQ3AA8.BARCODE_1D.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LNd998w.RFQ3AA8.BARCODE_2D.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LNd998w.RFQ3AA8.QR_CODE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LNd998w.RFQ3AA8.TYPE_TEXT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LNd998w.RFQ3AA8.ALL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public AAnYcst(Executor executor, LNd998w.AAnYcst autoZoomFeatureConfig, Function0 zoomCallbackProvider, Function0 getMinMaxZoomRatioUseCaseProvider) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(autoZoomFeatureConfig, "autoZoomFeatureConfig");
        Intrinsics.checkNotNullParameter(zoomCallbackProvider, "zoomCallbackProvider");
        Intrinsics.checkNotNullParameter(getMinMaxZoomRatioUseCaseProvider, "getMinMaxZoomRatioUseCaseProvider");
        this.eszJ2B0a = executor;
        this.aXYSYCVY = autoZoomFeatureConfig;
        this.eLbhX59K = zoomCallbackProvider;
        this.zDWsfFRp = getMinMaxZoomRatioUseCaseProvider;
    }

    public final D0.AAnYcst.MY3jR aXYSYCVY(D0.AAnYcst.MY3jR mY3jR) {
        ClosedRange closedRangeInvoke;
        if (((Boolean) this.aXYSYCVY.eszJ2B0a().getValue()).booleanValue()) {
            Float f10 = null;
            if (this.aXYSYCVY.aXYSYCVY() && (closedRangeInvoke = ((JQAVH) this.zDWsfFRp.invoke()).invoke()) != null) {
                f10 = (Float) closedRangeInvoke.getEndInclusive();
            }
            D0.LNd998w.MY3jR mY3jR2 = new D0.LNd998w.MY3jR((D0.LNd998w.AAnYcst) this.eLbhX59K.invoke());
            if (f10 != null) {
                mY3jR2.aXYSYCVY(f10.floatValue());
            }
            mY3jR.zDWsfFRp(mY3jR2.eszJ2B0a());
        }
        return mY3jR;
    }

    public final D0.AAnYcst.MY3jR eLbhX59K(D0.AAnYcst.MY3jR mY3jR, LNd998w.RFQ3AA8 rfq3aa8) {
        int i10 = C0103AAnYcst.eszJ2B0a[rfq3aa8.ordinal()];
        if (i10 == 1) {
            mY3jR.aXYSYCVY(8, 2, 4, 1, 64, 32, 128, ConstantsKt.MINIMUM_BLOCK_SIZE, RedirectTrail.MAX_SERIALIZED_LEN);
            return mY3jR;
        }
        if (i10 == 2) {
            mY3jR.aXYSYCVY(256, 4096, EmiUtil.EMI_PLAN_REQUEST_CODE, 16);
            return mY3jR;
        }
        if (i10 == 3) {
            mY3jR.aXYSYCVY(256, new int[0]);
            return mY3jR;
        }
        if (i10 == 4) {
            mY3jR.aXYSYCVY(0, new int[0]);
            return mY3jR;
        }
        if (i10 != 5) {
            throw new NoWhenBranchMatchedException();
        }
        mY3jR.aXYSYCVY(0, new int[0]);
        return mY3jR;
    }

    @Override // K6.MY3jR
    public D0.MY3jR eszJ2B0a(LNd998w.RFQ3AA8 scanFormat) {
        Intrinsics.checkNotNullParameter(scanFormat, "scanFormat");
        D0.AAnYcst.MY3jR mY3jRELbhX59K = new D0.AAnYcst.MY3jR().eLbhX59K(this.eszJ2B0a);
        Intrinsics.checkNotNullExpressionValue(mY3jRELbhX59K, "setExecutor(...)");
        D0.MY3jR mY3jREszJ2B0a = RFQ3AA8.eszJ2B0a(aXYSYCVY(eLbhX59K(mY3jRELbhX59K, scanFormat)).eszJ2B0a());
        Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a, "getClient(...)");
        return mY3jREszJ2B0a;
    }
}
