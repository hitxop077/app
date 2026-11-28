package Z9;

import android.content.Context;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Params;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class IvVqPzQ extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ Rule zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IvVqPzQ(Rule rule, Continuation continuation) {
        super(2, continuation);
        this.zhrt = rule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new IvVqPzQ(this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new IvVqPzQ(this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v9, types: [T, java.lang.Object, java.lang.String] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ANa7XE.n84TFkA9.clear();
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = "";
                List<Params> addparmsList = this.zhrt.getAddparmsList();
                Intrinsics.checkNotNull(addparmsList);
                Iterator<T> it2 = addparmsList.iterator();
                while (it2.hasNext()) {
                    ?? addpar1 = ((Params) it2.next()).getAddpar1();
                    Intrinsics.checkNotNull(addpar1);
                    objectRef.element = addpar1;
                }
                ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
                String str = (String) objectRef.element;
                if (str != null && !StringsKt.isBlank(str)) {
                    try {
                        try {
                            new JSONObject(str);
                        } catch (JSONException unused) {
                        }
                    } catch (JSONException unused2) {
                        new JSONArray(str);
                    }
                    ANa7XE aNa7XE2 = ANa7XE.eszJ2B0a;
                    NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                    Context contextYDLVZ = NVYHbAY.yDLVZ();
                    String str2 = (String) objectRef.element;
                    Rule rule = this.zhrt;
                    this.ihueSqAL = 1;
                    if (aNa7XE2.mTWLV(contextYDLVZ, str2, rule, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            ANa7XE aNa7XE3 = ANa7XE.eszJ2B0a;
            LogUtil.error$default(logUtil, "ScanCore", e10.toString(), null, 4, null);
        }
        return Unit.INSTANCE;
    }
}
