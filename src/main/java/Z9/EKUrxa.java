package Z9;

import android.content.Context;
import android.content.pm.PackageInfo;
import java.util.ArrayList;
import java.util.List;
import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class EKUrxa extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ Rule zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EKUrxa(Rule rule, Continuation continuation) {
        super(2, continuation);
        this.zhrt = rule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new EKUrxa(this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new EKUrxa(this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ANa7XE.oZ7qYn.clear();
                tf9n8a5.O4Wup9pT o4Wup9pT = tf9n8a5.O4Wup9pT.eszJ2B0a;
                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                Context contextYDLVZ = NVYHbAY.yDLVZ();
                this.ihueSqAL = 1;
                obj = o4Wup9pT.aXYSYCVY(contextYDLVZ, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            List list = (List) obj;
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                PackageInfo packageInfo = (PackageInfo) list.get(i11);
                for (String str : NativeInteractor.INSTANCE.knownUnsecuredAppsPackages()) {
                    if (Intrinsics.areEqual(str, packageInfo.packageName)) {
                        ArrayList arrayList = ANa7XE.oZ7qYn;
                        if (!arrayList.contains(str)) {
                            arrayList.add(str);
                        }
                    }
                }
            }
            ArrayList arrayList2 = ANa7XE.oZ7qYn;
            if (arrayList2.isEmpty()) {
                arrayList2.clear();
                if (ANa7XE.pGHyP()) {
                    ArrayList arrayList3 = V9.CuakH3s9.eLbhX59K;
                }
                Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                Ncz6mJ.oyaOvpOs(this.zhrt.getRuleid(), this.zhrt);
            } else {
                if (ANa7XE.hOK23P5()) {
                    Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
                    Ncz6mJ.aB0u11(this.zhrt.getRuleid(), arrayList2);
                }
                if (ANa7XE.pGHyP()) {
                    ArrayList arrayList4 = V9.CuakH3s9.eLbhX59K;
                } else {
                    Ic4QO ic4QO = N5ObrQe.b21f;
                    Intrinsics.checkNotNull(ic4QO);
                    ic4QO.getClass();
                }
                Ncz6mJ ncz6mJ3 = Ncz6mJ.eszJ2B0a;
                Rule rule = this.zhrt;
                String string = arrayList2.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                Ncz6mJ.xAepMXB(rule, string);
            }
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
            logUtil.error("ScanCore", String.valueOf(e10.getMessage()), e10);
        }
        return Unit.INSTANCE;
    }
}
