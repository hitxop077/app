package Gb;

import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.InstalledAppMetaData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR extends SuspendLambda implements Function2 {
    public final /* synthetic */ List ihueSqAL;
    public final /* synthetic */ LNd998w zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MY3jR(List list, LNd998w lNd998w, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = list;
        this.zhrt = lNd998w;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MY3jR(this.ihueSqAL, this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new MY3jR(this.ihueSqAL, this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        if (this.ihueSqAL.isEmpty()) {
            return Unit.INSTANCE;
        }
        try {
            this.zhrt.getClass();
            Set values = CollectionsKt.toMutableSet(O5Z56VT6.eszJ2B0a(vu.U080F.aXYSYCVY("", "app_protectt_i4c_good_apps").toString()));
            List<InstalledAppMetaData> list = this.ihueSqAL;
            LNd998w lNd998w = this.zhrt;
            for (InstalledAppMetaData installedAppMetaData : list) {
                lNd998w.getClass();
                values.add(LNd998w.eszJ2B0a(installedAppMetaData));
            }
            O5Z56VT6 o5z56vt6 = this.zhrt.eszJ2B0a;
            Intrinsics.checkNotNullParameter(values, "values");
            JSONArray jSONArray = new JSONArray();
            Iterator it2 = values.iterator();
            while (it2.hasNext()) {
                jSONArray.put((String) it2.next());
            }
            String json = jSONArray.toString();
            Intrinsics.checkNotNullExpressionValue(json, "toString(...)");
            Intrinsics.checkNotNullParameter(json, "json");
            vu.U080F.uTIfLNK0(json, "app_protectt_i4c_good_apps");
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("ScanCache", "markAsGood failed", e10);
        }
        return Unit.INSTANCE;
    }
}
