package net.one97.paytm.smssdk;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.nativesdk.ExtensionsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class U080F {
    public static final U080F eszJ2B0a = new U080F();
    public static final String aXYSYCVY = "SmsSdkUtils";
    public static final Context eLbhX59K = JQAVH.eszJ2B0a.oyaOvpOs().getContext();
    public static final int zDWsfFRp = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ p116dn.RFQ3AA8 $source;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(p116dn.RFQ3AA8 rfq3aa8, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$source = rfq3aa8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$source, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.smssdk.common.arch.taskamanager.AAnYcst aAnYcst = new net.one97.paytm.smssdk.common.arch.taskamanager.AAnYcst(this.$source);
                this.label = 1;
                if (aAnYcst.mTWLV(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void aXYSYCVY(p116dn.RFQ3AA8 source) {
        Intrinsics.checkNotNullParameter(source, "source");
        source.eLbhX59K(MapsKt.hashMapOf(TuplesKt.to("isRealTime", Boolean.FALSE), TuplesKt.to("fromLaunch", Boolean.TRUE), TuplesKt.to("flowName", "sms_sdk_coroutine_upload")));
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.eszJ2B0a()), null, null, new MY3jR(source, null), 3, null);
    }

    public final ArrayList eszJ2B0a(String str) {
        List listSplit$default;
        ArrayList arrayList = new ArrayList();
        if (ExtensionsKt.isNotNullNotBlank(str) && str != null && (listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null)) != null) {
            Iterator it2 = listSplit$default.iterator();
            while (it2.hasNext()) {
                arrayList.add((String) it2.next());
            }
        }
        return arrayList;
    }
}
