package fe722t;

import app.metrics.analytics.NativeCrypto;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LV4CzgpJ extends SuspendLambda implements Function2 {
    public final /* synthetic */ String IIO011l0l1;
    public final /* synthetic */ String IIllllIO;
    public final /* synthetic */ RNKsLmd O010OlO1O1;
    public int OI0Ol00lIIll;
    public final /* synthetic */ String OIII1llI0;
    public final /* synthetic */ String l01OO00l11l1;
    public final /* synthetic */ String l1IIOI011llI;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LV4CzgpJ(RNKsLmd rNKsLmd, String str, String str2, String str3, String str4, String str5, Continuation continuation) {
        super(2, continuation);
        this.O010OlO1O1 = rNKsLmd;
        this.IIO011l0l1 = str;
        this.IIllllIO = str2;
        this.OIII1llI0 = str3;
        this.l01OO00l11l1 = str4;
        this.l1IIOI011llI = str5;
    }

    public static final String OI0Ol00lIIll(String str, String str2, String str3, String str4, String str5, String str6, KPH7ZX6 kph7zx6) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put((String) NativeCrypto.mK94T.getValue(), str6);
        jSONObject.put((String) NativeCrypto.eTQUrp.getValue(), str);
        jSONObject.put((String) NativeCrypto.nyeBEo.getValue(), str2);
        jSONObject.put((String) NativeCrypto.wtGiK9b.getValue(), str3);
        jSONObject.put((String) NativeCrypto.jdF33N.getValue(), str4);
        jSONObject.put((String) NativeCrypto.gA0EO.getValue(), str5);
        jSONObject.put((String) NativeCrypto.aNB31q.getValue(), kph7zx6.OI0Ol00lIIll);
        return jSONObject.toString();
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LV4CzgpJ(this.O010OlO1O1, this.IIO011l0l1, this.IIllllIO, this.OIII1llI0, this.l01OO00l11l1, this.l1IIOI011llI, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LV4CzgpJ) create((kotlinx.coroutines.QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.OI0Ol00lIIll;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            RNKsLmd rNKsLmd = this.O010OlO1O1;
            final String str = this.IIO011l0l1;
            final String str2 = this.IIllllIO;
            final String str3 = this.OIII1llI0;
            final String str4 = this.l01OO00l11l1;
            final String str5 = this.l1IIOI011llI;
            Function2 function2 = new Function2() { // from class: fe722t.SiyNFU
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return LV4CzgpJ.OI0Ol00lIIll(str, str2, str3, str4, str5, (String) obj2, (KPH7ZX6) obj3);
                }
            };
            this.OI0Ol00lIIll = 1;
            obj = RNKsLmd.qLLw0g(rNKsLmd, function2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return (String) obj;
    }
}
