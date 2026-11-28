package fe722t;

import android.content.Context;
import app.metrics.analytics.NativeCrypto;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Wl27nX2 extends SuspendLambda implements Function2 {
    public int IIO011l0l1;
    public final /* synthetic */ RNKsLmd IIllllIO;
    public String O010OlO1O1;
    public String OI0Ol00lIIll;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Wl27nX2(RNKsLmd rNKsLmd, Continuation continuation) {
        super(2, continuation);
        this.IIllllIO = rNKsLmd;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Wl27nX2(this.IIllllIO, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new Wl27nX2(this.IIllllIO, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.IIO011l0l1;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            str = this.IIllllIO.dUI84;
            String str3 = this.IIllllIO.osx7Pl0E;
            if (str != null && str.length() != 0 && str3 != null && str3.length() != 0) {
                return Boxing.boxBoolean(true);
            }
            JyjRhy jyjRhy = JyjRhy.eszJ2B0a;
            Context context = this.IIllllIO.aXYSYCVY;
            List listListOf = CollectionsKt.listOf((Object[]) new String[]{(String) NativeCrypto.oqgjooY.getValue(), (String) NativeCrypto.akPTh9t.getValue()});
            this.OI0Ol00lIIll = str;
            this.O010OlO1O1 = str3;
            this.IIO011l0l1 = 1;
            Object objQLLw0g = jyjRhy.qLLw0g(context, listListOf, this);
            if (objQLLw0g == coroutine_suspended) {
                return coroutine_suspended;
            }
            str2 = str3;
            obj = objQLLw0g;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = this.O010OlO1O1;
            str = this.OI0Ol00lIIll;
            ResultKt.throwOnFailure(obj);
        }
        Map map = (Map) obj;
        if (str == null) {
            str = (String) map.get((String) NativeCrypto.oqgjooY.getValue());
            if (str != null) {
                this.IIllllIO.dUI84 = str;
            } else {
                str = null;
            }
        }
        if (str2 == null) {
            str2 = (String) map.get((String) NativeCrypto.akPTh9t.getValue());
            if (str2 != null) {
                this.IIllllIO.osx7Pl0E = str2;
            } else {
                str2 = null;
            }
        }
        return Boxing.boxBoolean((str == null || str.length() == 0 || str2 == null || str2.length() == 0) ? false : true);
    }
}
