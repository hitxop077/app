package p104db;

import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Params;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AXWzg4r extends SuspendLambda implements Function2 {
    public final /* synthetic */ Rule ihueSqAL;
    public final /* synthetic */ ItX6BnZf zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AXWzg4r(Rule rule, ItX6BnZf itX6BnZf, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = rule;
        this.zhrt = itX6BnZf;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AXWzg4r(this.ihueSqAL, this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new AXWzg4r(this.ihueSqAL, this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            List<Params> addparmsList = this.ihueSqAL.getAddparmsList();
            if (addparmsList != null && !addparmsList.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                List<Params> addparmsList2 = this.ihueSqAL.getAddparmsList();
                Intrinsics.checkNotNull(addparmsList2);
                for (Params params : addparmsList2) {
                    if (!CollectionsKt.contains(arrayList, params.getAddpar1())) {
                        String addpar1 = params.getAddpar1();
                        Intrinsics.checkNotNull(addpar1);
                        arrayList.add(addpar1);
                    }
                    if (!CollectionsKt.contains(arrayList2, params.getAddpar2())) {
                        String addpar2 = params.getAddpar2();
                        Intrinsics.checkNotNull(addpar2);
                        arrayList2.add(addpar2);
                    }
                }
                ItX6BnZf itX6BnZf = ItX6BnZf.zDWsfFRp;
                Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
                ItX6BnZf.rjljd6i = arrayList;
                Intrinsics.checkNotNullParameter(arrayList2, "<set-?>");
                ItX6BnZf.zPJpxWz = arrayList2;
            }
            if (ItX6BnZf.rjljd6i.isEmpty() && ItX6BnZf.zPJpxWz.isEmpty()) {
                LogUtil logUtil = LogUtil.INSTANCE;
                this.zhrt.getClass();
                logUtil.getClass();
            } else {
                LogUtil logUtil2 = LogUtil.INSTANCE;
                this.zhrt.getClass();
                logUtil2.getClass();
                this.zhrt.oZ7qYn(ItX6BnZf.rjljd6i, ItX6BnZf.zPJpxWz, this.ihueSqAL);
            }
        } catch (Exception e10) {
            LogUtil logUtil3 = LogUtil.INSTANCE;
            ItX6BnZf itX6BnZf2 = this.zhrt;
            ItX6BnZf itX6BnZf3 = ItX6BnZf.zDWsfFRp;
            itX6BnZf2.getClass();
            logUtil3.error("AppBlockListing", "Exception :: " + e10.getMessage(), e10);
        }
        return Unit.INSTANCE;
    }
}
