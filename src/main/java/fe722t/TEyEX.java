package fe722t;

import app.metrics.analytics.NativeSignal;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class TEyEX extends SuspendLambda implements Function2 {
    public final /* synthetic */ String IIO011l0l1;
    public final /* synthetic */ HashMap IIllllIO;
    public final /* synthetic */ String O010OlO1O1;
    public final /* synthetic */ String OI0Ol00lIIll;
    public final /* synthetic */ UhFXwfhx OIII1llI0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TEyEX(String str, String str2, String str3, HashMap map, UhFXwfhx uhFXwfhx, Continuation continuation) {
        super(2, continuation);
        this.OI0Ol00lIIll = str;
        this.O010OlO1O1 = str2;
        this.IIO011l0l1 = str3;
        this.IIllllIO = map;
        this.OIII1llI0 = uhFXwfhx;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TEyEX(this.OI0Ol00lIIll, this.O010OlO1O1, this.IIO011l0l1, this.IIllllIO, this.OIII1llI0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TEyEX) create((kotlinx.coroutines.QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int[] intArray;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            NativeSignal nativeSignal = NativeSignal.eszJ2B0a;
            String str = this.OI0Ol00lIIll;
            String str2 = this.O010OlO1O1;
            String str3 = this.IIO011l0l1;
            HashMap<String, String> map = this.IIllllIO;
            UhFXwfhx uhFXwfhx = this.OIII1llI0;
            synchronized (uhFXwfhx.osx7Pl0E) {
                intArray = CollectionsKt.toIntArray(uhFXwfhx.zDWsfFRp);
            }
            return UhFXwfhx.zDWsfFRp(this.OIII1llI0, nativeSignal.vbxk(str, str2, str3, map, intArray, this.OIII1llI0.ivfTYNl()));
        } catch (Exception unused) {
            return "";
        }
    }
}
