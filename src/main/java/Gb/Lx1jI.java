package Gb;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.ZTkvew3;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.InstalledAppMetaData;
import tf9n8a5.O4Wup9pT;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Lx1jI extends SuspendLambda implements Function2 {
    public final /* synthetic */ PackageInfo g7XfShe;
    public String ihueSqAL;
    public long jy5Wq;
    public /* synthetic */ Object qrcgs;
    public int xqdx76rP;
    public ZTkvew3 yDLVZ;
    public final /* synthetic */ RFQ3AA8 yfQ3r;
    public String zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Lx1jI(PackageInfo packageInfo, RFQ3AA8 rfq3aa8, Continuation continuation) {
        super(2, continuation);
        this.g7XfShe = packageInfo;
        this.yfQ3r = rfq3aa8;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        Lx1jI lx1jI = new Lx1jI(this.g7XfShe, this.yfQ3r, continuation);
        lx1jI.qrcgs = obj;
        return lx1jI;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Lx1jI) create((QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:47:0x012e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        long j10;
        String hash;
        ZTkvew3 zTkvew3AXYSYCVY;
        ZTkvew3 zTkvew3AXYSYCVY2;
        String str2;
        String str3;
        String packageName;
        Object objRjljd6i;
        ZTkvew3 zTkvew3;
        String str4;
        long j11;
        Object objRjljd6i2;
        String str5;
        String str6;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.xqdx76rP;
        if (i10 != 0) {
            if (i10 == 1) {
                j11 = this.jy5Wq;
                zTkvew3 = this.yDLVZ;
                str3 = this.zhrt;
                str2 = this.ihueSqAL;
                str4 = (String) this.qrcgs;
                ResultKt.throwOnFailure(obj);
                objRjljd6i = obj;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str5 = this.zhrt;
                packageName = this.ihueSqAL;
                str6 = (String) this.qrcgs;
                ResultKt.throwOnFailure(obj);
                objRjljd6i2 = obj;
            }
            return new InstalledAppMetaData(str6, packageName, str5, (String) objRjljd6i2);
        }
        ResultKt.throwOnFailure(obj);
        QLaNltKD qLaNltKD = (QLaNltKD) this.qrcgs;
        ApplicationInfo applicationInfo = this.g7XfShe.applicationInfo;
        if (applicationInfo == null || (str = applicationInfo.sourceDir) == null || StringsKt.isBlank(str)) {
            str = null;
        }
        String packageName2 = this.g7XfShe.packageName;
        Intrinsics.checkNotNullExpressionValue(packageName2, "packageName");
        j10 = this.g7XfShe.lastUpdateTime;
        if (applicationInfo == null || str == null) {
            return null;
        }
        O4Wup9pT o4Wup9pT = O4Wup9pT.eszJ2B0a;
        String strZDWsfFRp = O4Wup9pT.zDWsfFRp(this.yfQ3r.ivfTYNl, packageName2, applicationInfo, Boxing.boxLong(j10));
        if (strZDWsfFRp == null) {
            strZDWsfFRp = packageName2;
        }
        RkdvoZ rkdvoZ = this.yfQ3r.osx7Pl0E;
        rkdvoZ.getClass();
        Intrinsics.checkNotNullParameter(packageName2, "packageName");
        String str7 = (String) ((ConcurrentHashMap) rkdvoZ.aXYSYCVY.getValue()).get(RkdvoZ.eszJ2B0a(packageName2, j10));
        if (str7 == null) {
            RFQ3AA8 rfq3aa8 = this.yfQ3r;
            hash = str7;
            zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, rfq3aa8.eLbhX59K, null, new Bv3FS(rfq3aa8, str, null), 2, null);
        } else {
            hash = str7;
            zTkvew3AXYSYCVY = null;
        }
        RFQ3AA8 rfq3aa9 = this.yfQ3r;
        ZTkvew3 zTkvew4 = zTkvew3AXYSYCVY;
        zTkvew3AXYSYCVY2 = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, rfq3aa9.zDWsfFRp, null, new XR9Xco(rfq3aa9, packageName2, null), 2, null);
        if (hash == null) {
            if (zTkvew4 != null) {
                this.qrcgs = packageName2;
                this.ihueSqAL = strZDWsfFRp;
                this.zhrt = hash;
                this.yDLVZ = zTkvew3AXYSYCVY2;
                this.jy5Wq = j10;
                this.xqdx76rP = 1;
                objRjljd6i = zTkvew4.rjljd6i(this);
                if (objRjljd6i != coroutine_suspended) {
                    str2 = strZDWsfFRp;
                    str3 = hash;
                    zTkvew3 = zTkvew3AXYSYCVY2;
                    str4 = packageName2;
                    j11 = j10;
                }
            } else {
                str2 = strZDWsfFRp;
                str3 = hash;
                packageName = packageName2;
                hash = null;
            }
            return coroutine_suspended;
        }
        str2 = strZDWsfFRp;
        str3 = hash;
        packageName = packageName2;
        if (hash == null) {
            IDClkQ0.MY3jR.eszJ2B0a(zTkvew3AXYSYCVY2, null, 1, null);
            return null;
        }
        if (str3 == null) {
            RkdvoZ rkdvoZ2 = this.yfQ3r.osx7Pl0E;
            rkdvoZ2.getClass();
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            Intrinsics.checkNotNullParameter(hash, "hash");
            ((ConcurrentHashMap) rkdvoZ2.aXYSYCVY.getValue()).put(RkdvoZ.eszJ2B0a(packageName, j10), hash);
        }
        this.qrcgs = str2;
        this.ihueSqAL = packageName;
        this.zhrt = hash;
        this.yDLVZ = null;
        this.xqdx76rP = 2;
        objRjljd6i2 = zTkvew3AXYSYCVY2.rjljd6i(this);
        if (objRjljd6i2 != coroutine_suspended) {
            str5 = hash;
            str6 = str2;
            return new InstalledAppMetaData(str6, packageName, str5, (String) objRjljd6i2);
        }
        return coroutine_suspended;
        hash = (String) objRjljd6i;
        j10 = j11;
        zTkvew3AXYSYCVY2 = zTkvew3;
        packageName = str4;
        if (hash == null) {
            IDClkQ0.MY3jR.eszJ2B0a(zTkvew3AXYSYCVY2, null, 1, null);
            return null;
        }
        if (str3 == null) {
            RkdvoZ rkdvoZ3 = this.yfQ3r.osx7Pl0E;
            rkdvoZ3.getClass();
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            Intrinsics.checkNotNullParameter(hash, "hash");
            ((ConcurrentHashMap) rkdvoZ3.aXYSYCVY.getValue()).put(RkdvoZ.eszJ2B0a(packageName, j10), hash);
        }
        this.qrcgs = str2;
        this.ihueSqAL = packageName;
        this.zhrt = hash;
        this.yDLVZ = null;
        this.xqdx76rP = 2;
        objRjljd6i2 = zTkvew3AXYSYCVY2.rjljd6i(this);
        if (objRjljd6i2 != coroutine_suspended) {
            str5 = hash;
            str6 = str2;
            return new InstalledAppMetaData(str6, packageName, str5, (String) objRjljd6i2);
        }
        return coroutine_suspended;
    }
}
