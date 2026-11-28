package p021ai.protectt.app.security.main;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.XbU7b;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Y0c5LQM extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ N5ObrQe jy5Wq;
    public final /* synthetic */ List yDLVZ;
    public /* synthetic */ Object zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y0c5LQM(N5ObrQe n5ObrQe, List list, Continuation continuation) {
        super(2, continuation);
        this.yDLVZ = list;
        this.jy5Wq = n5ObrQe;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        Y0c5LQM y0c5LQM = new Y0c5LQM(this.jy5Wq, this.yDLVZ, continuation);
        y0c5LQM.zhrt = obj;
        return y0c5LQM;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Y0c5LQM) create((QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0094 A[PHI: r0 r11
  0x0094: PHI (r0v7 java.util.concurrent.CopyOnWriteArrayList) = (r0v6 java.util.concurrent.CopyOnWriteArrayList), (r0v9 java.util.concurrent.CopyOnWriteArrayList) binds: [B:26:0x0092, B:22:0x0073] A[DONT_GENERATE, DONT_INLINE]
  0x0094: PHI (r11v5 ai.protectt.app.security.main.AppProtecttInteractorContract$VulnerabilityCallBack) = 
  (r11v4 ai.protectt.app.security.main.AppProtecttInteractorContract$VulnerabilityCallBack)
  (r11v12 ai.protectt.app.security.main.AppProtecttInteractorContract$VulnerabilityCallBack)
 binds: [B:26:0x0092, B:22:0x0073] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        AppProtecttInteractorContract.VulnerabilityCallBack vulnerabilityCallBack;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        try {
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    QLaNltKD qLaNltKD = (QLaNltKD) this.zhrt;
                    List list = this.yDLVZ;
                    N5ObrQe n5ObrQe = this.jy5Wq;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(Lx1jI.aXYSYCVY(qLaNltKD, null, null, new AObltwY7(n5ObrQe, (Rule) it2.next(), null), 3, null));
                    }
                    this.ihueSqAL = 1;
                    if (XbU7b.eszJ2B0a(arrayList, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                LogUtil logUtil = LogUtil.INSTANCE;
                N5ObrQe n5ObrQe2 = this.jy5Wq;
                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                n5ObrQe2.getClass();
                copyOnWriteArrayList = N5ObrQe.jN7PT;
                Objects.toString(copyOnWriteArrayList);
                logUtil.getClass();
                vulnerabilityCallBack = N5ObrQe.geak;
                if (vulnerabilityCallBack != null) {
                    vulnerabilityCallBack.onVulnerabilityReceive(copyOnWriteArrayList);
                }
            } catch (Exception e10) {
                LogUtil logUtil2 = LogUtil.INSTANCE;
                N5ObrQe n5ObrQe3 = this.jy5Wq;
                NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
                n5ObrQe3.getClass();
                logUtil2.error("AppProtecttInteractor", "filterMethodBeforeCallingDexLoader failed", e10);
                this.jy5Wq.getClass();
                copyOnWriteArrayList = N5ObrQe.jN7PT;
                Objects.toString(copyOnWriteArrayList);
                vulnerabilityCallBack = N5ObrQe.geak;
                if (vulnerabilityCallBack != null) {
                    vulnerabilityCallBack.onVulnerabilityReceive(copyOnWriteArrayList);
                }
            }
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            LogUtil logUtil3 = LogUtil.INSTANCE;
            N5ObrQe n5ObrQe4 = this.jy5Wq;
            NVYHbAY nVYHbAY3 = N5ObrQe.zhrt;
            n5ObrQe4.getClass();
            CopyOnWriteArrayList copyOnWriteArrayList2 = N5ObrQe.jN7PT;
            Objects.toString(copyOnWriteArrayList2);
            logUtil3.getClass();
            AppProtecttInteractorContract.VulnerabilityCallBack vulnerabilityCallBack2 = N5ObrQe.geak;
            if (vulnerabilityCallBack2 == null) {
                throw th2;
            }
            vulnerabilityCallBack2.onVulnerabilityReceive(copyOnWriteArrayList2);
            throw th2;
        }
    }
}
