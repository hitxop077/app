package Gb;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.YcaGN;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.InstalledAppMetaData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RFQ3AA8 {
    public static final GMtmhHQ dUI84 = new GMtmhHQ();
    public static final int oZ7qYn = RangesKt.coerceAtLeast(Runtime.getRuntime().availableProcessors() * 2, 8);
    public final List aXYSYCVY;
    public final UjGBKKw eLbhX59K;
    public final boolean eszJ2B0a;
    public final Context ivfTYNl;
    public final RkdvoZ osx7Pl0E;
    public final UjGBKKw zDWsfFRp;

    public RFQ3AA8(Context context, boolean z10, List whiteListingInstallerNameList) {
        UjGBKKw ioDispatcher = Q5YIo.aXYSYCVY();
        UjGBKKw computeDispatcher = Q5YIo.eszJ2B0a();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(whiteListingInstallerNameList, "whiteListingInstallerNameList");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(computeDispatcher, "computeDispatcher");
        this.eszJ2B0a = z10;
        this.aXYSYCVY = whiteListingInstallerNameList;
        this.eLbhX59K = ioDispatcher;
        this.zDWsfFRp = computeDispatcher;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.ivfTYNl = applicationContext;
        this.osx7Pl0E = new RkdvoZ(context);
    }

    public static final int eszJ2B0a(RFQ3AA8 rfq3aa8) {
        if (rfq3aa8.eszJ2B0a) {
            return Build.VERSION.SDK_INT >= 28 ? 134217728 : 64;
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object aXYSYCVY(PackageInfo packageInfo, ContinuationImpl continuationImpl) {
        W7Cnq5 w7Cnq5;
        if (continuationImpl instanceof W7Cnq5) {
            w7Cnq5 = (W7Cnq5) continuationImpl;
            int i10 = w7Cnq5.jy5Wq;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                w7Cnq5.jy5Wq = i10 - Integer.MIN_VALUE;
            } else {
                w7Cnq5 = new W7Cnq5(this, continuationImpl);
            }
        } else {
            w7Cnq5 = new W7Cnq5(this, continuationImpl);
        }
        Object objDUI84 = w7Cnq5.zhrt;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = w7Cnq5.jy5Wq;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objDUI84);
                w7Cnq5.ihueSqAL = packageInfo;
                w7Cnq5.jy5Wq = 1;
                objDUI84 = YcaGN.dUI84(new Lx1jI(packageInfo, this, null), w7Cnq5);
                if (objDUI84 == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                packageInfo = w7Cnq5.ihueSqAL;
                ResultKt.throwOnFailure(objDUI84);
            }
            return (InstalledAppMetaData) objDUI84;
        } catch (CancellationException e10) {
            throw e10;
        } catch (Throwable th2) {
            LogUtil logUtil = LogUtil.INSTANCE;
            String str = packageInfo.packageName;
            th2.getMessage();
            logUtil.getClass();
            return null;
        }
    }
}
