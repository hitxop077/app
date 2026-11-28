package Gb;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.InstalledAppMetaData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class NUIvmoc extends SuspendLambda implements Function2 {
    public final /* synthetic */ HicDZW ihueSqAL;
    public final /* synthetic */ List zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NUIvmoc(HicDZW hicDZW, List list, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = hicDZW;
        this.zhrt = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new NUIvmoc(this.ihueSqAL, this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new NUIvmoc(this.ihueSqAL, this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            this.ihueSqAL.eszJ2B0a.getClass();
            Set setEszJ2B0a = O5Z56VT6.eszJ2B0a(vu.U080F.aXYSYCVY("", "app_protectt_i4c_good_apps").toString());
            this.ihueSqAL.aXYSYCVY.getClass();
            Set setEszJ2B0a2 = O5Z56VT6.eszJ2B0a(vu.U080F.aXYSYCVY("", "app_protectt_i4c_bad_pkg_names").toString());
            if (setEszJ2B0a.isEmpty() && setEszJ2B0a2.isEmpty()) {
                return this.zhrt;
            }
            List list = this.zhrt;
            HicDZW hicDZW = this.ihueSqAL;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                InstalledAppMetaData installedAppMetaData = (InstalledAppMetaData) obj2;
                hicDZW.getClass();
                if (!setEszJ2B0a.contains(HicDZW.eszJ2B0a(installedAppMetaData)) && !setEszJ2B0a2.contains(installedAppMetaData.getPackageName())) {
                    arrayList.add(obj2);
                }
            }
            return arrayList;
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception e11) {
            LogUtil.INSTANCE.error("ScanCache", "Filter failed", e11);
            return this.zhrt;
        }
    }
}
