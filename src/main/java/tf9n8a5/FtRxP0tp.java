package tf9n8a5;

import java.util.ArrayList;
import java.util.List;
import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class FtRxP0tp extends SuspendLambda implements Function2 {
    public final /* synthetic */ List ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FtRxP0tp(List list, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FtRxP0tp(this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new FtRxP0tp(this.ihueSqAL, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            String strStr308 = NativeInteractor.INSTANCE.str308();
            List list = this.ihueSqAL;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (Intrinsics.areEqual(((Rule) obj2).getRuleaction(), strStr308)) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj3 = arrayList.get(i10);
                i10++;
                arrayList2.add(Boxing.boxInt(((Rule) obj3).getRuleid()));
            }
            int[] intArray = CollectionsKt.toIntArray(arrayList2);
            if (intArray.length != 0) {
                NativeInteractor.INSTANCE.hn52wq(intArray);
            }
        } catch (Throwable th2) {
            LogUtil logUtil = LogUtil.INSTANCE;
            th2.toString();
            logUtil.getClass();
        }
        return Unit.INSTANCE;
    }
}
