package Gb;

import java.util.Iterator;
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
import org.json.JSONException;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class JmXmcSi extends SuspendLambda implements Function2 {
    public final /* synthetic */ Set ihueSqAL;
    public final /* synthetic */ H8UuVVi zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JmXmcSi(Set set, H8UuVVi h8UuVVi, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = set;
        this.zhrt = h8UuVVi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new JmXmcSi(this.ihueSqAL, this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new JmXmcSi(this.ihueSqAL, this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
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
            Set values = CollectionsKt.toMutableSet(O5Z56VT6.eszJ2B0a(vu.U080F.aXYSYCVY("", "app_protectt_i4c_bad_pkg_names").toString()));
            values.addAll(this.ihueSqAL);
            this.zhrt.getClass();
            O5Z56VT6 o5z56vt6 = this.zhrt.eszJ2B0a;
            Intrinsics.checkNotNullParameter(values, "values");
            JSONArray jSONArray = new JSONArray();
            Iterator it2 = values.iterator();
            while (it2.hasNext()) {
                jSONArray.put((String) it2.next());
            }
            String string = jSONArray.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            vu.U080F.uYRSwDm(string);
        } catch (IllegalStateException e10) {
            LogUtil.INSTANCE.error("ScanCache", "Invalid state", e10);
        } catch (SecurityException e11) {
            LogUtil.INSTANCE.error("ScanCache", "Security issue", e11);
        } catch (JSONException e12) {
            LogUtil.INSTANCE.error("ScanCache", "JSON error", e12);
        } catch (Exception e13) {
            LogUtil.INSTANCE.error("ScanCache", "Unexpected error", e13);
        }
        return Unit.INSTANCE;
    }
}
