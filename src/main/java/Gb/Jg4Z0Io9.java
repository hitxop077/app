package Gb;

import android.content.pm.PackageInfo;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.FtzTzIH2;
import kotlinx.coroutines.QLaNltKD;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.InstalledAppMetaData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Jg4Z0Io9 extends SuspendLambda implements Function2 {
    public final /* synthetic */ PackageInfo g7XfShe;
    public RFQ3AA8 ihueSqAL;
    public /* synthetic */ Object jy5Wq;
    public final /* synthetic */ RFQ3AA8 qrcgs;
    public final /* synthetic */ p349lb.GU39Hcg xqdx76rP;
    public int yDLVZ;
    public PackageInfo zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Jg4Z0Io9(p349lb.GU39Hcg gU39Hcg, RFQ3AA8 rfq3aa8, PackageInfo packageInfo, Continuation continuation) {
        super(2, continuation);
        this.xqdx76rP = gU39Hcg;
        this.qrcgs = rfq3aa8;
        this.g7XfShe = packageInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        Jg4Z0Io9 jg4Z0Io9 = new Jg4Z0Io9(this.xqdx76rP, this.qrcgs, this.g7XfShe, continuation);
        jg4Z0Io9.jy5Wq = obj;
        return jg4Z0Io9;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Jg4Z0Io9) create((QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        p349lb.GU39Hcg gU39Hcg;
        RFQ3AA8 rfq3aa8;
        PackageInfo packageInfo;
        p349lb.GU39Hcg gU39Hcg2;
        Throwable th2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.yDLVZ;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                FtzTzIH2.uTIfLNK0(((QLaNltKD) this.jy5Wq).getCoroutineContext());
                gU39Hcg = this.xqdx76rP;
                RFQ3AA8 rfq3aa9 = this.qrcgs;
                PackageInfo packageInfo2 = this.g7XfShe;
                this.jy5Wq = gU39Hcg;
                this.ihueSqAL = rfq3aa9;
                this.zhrt = packageInfo2;
                this.yDLVZ = 1;
                if (gU39Hcg.eLbhX59K(this) != coroutine_suspended) {
                    rfq3aa8 = rfq3aa9;
                    packageInfo = packageInfo2;
                }
                return coroutine_suspended;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                gU39Hcg2 = (p349lb.GU39Hcg) this.jy5Wq;
                try {
                    ResultKt.throwOnFailure(obj);
                    InstalledAppMetaData installedAppMetaData = (InstalledAppMetaData) obj;
                    gU39Hcg2.release();
                    return installedAppMetaData;
                } catch (Throwable th3) {
                    th2 = th3;
                    gU39Hcg2.release();
                    throw th2;
                }
            }
            packageInfo = this.zhrt;
            rfq3aa8 = this.ihueSqAL;
            p349lb.GU39Hcg gU39Hcg3 = (p349lb.GU39Hcg) this.jy5Wq;
            ResultKt.throwOnFailure(obj);
            gU39Hcg = gU39Hcg3;
            this.jy5Wq = gU39Hcg;
            this.ihueSqAL = null;
            this.zhrt = null;
            this.yDLVZ = 2;
            GMtmhHQ gMtmhHQ = RFQ3AA8.dUI84;
            Object objAXYSYCVY = rfq3aa8.aXYSYCVY(packageInfo, this);
            if (objAXYSYCVY != coroutine_suspended) {
                gU39Hcg2 = gU39Hcg;
                obj = objAXYSYCVY;
                InstalledAppMetaData installedAppMetaData2 = (InstalledAppMetaData) obj;
                gU39Hcg2.release();
                return installedAppMetaData2;
            }
            return coroutine_suspended;
        } catch (Throwable th4) {
            gU39Hcg2 = gU39Hcg;
            th2 = th4;
            gU39Hcg2.release();
            throw th2;
        }
    }
}
