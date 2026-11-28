package net.one97.paytm.smssdk.common.arch.taskamanager;

import android.content.Context;
import com.paytm.utility.permission.VVpVRy;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.smssdk.JQAVH;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class N1vNRFSd {
    public final Lazy aXYSYCVY;
    public final p116dn.RFQ3AA8 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return N1vNRFSd.this.zDWsfFRp(null, this);
        }
    }

    public N1vNRFSd(p116dn.RFQ3AA8 source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.eszJ2B0a = source;
        this.aXYSYCVY = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.smssdk.common.arch.taskamanager.LNd998w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return N1vNRFSd.aXYSYCVY();
            }
        });
    }

    public static final Context aXYSYCVY() {
        return JQAVH.eszJ2B0a.oyaOvpOs().getContext();
    }

    public final Context eLbhX59K() {
        return (Context) this.aXYSYCVY.getValue();
    }

    public final p116dn.RFQ3AA8 ivfTYNl() {
        return this.eszJ2B0a;
    }

    public abstract String osx7Pl0E();

    /* JADX WARN: Code duplicated, block: B:39:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zDWsfFRp(Context context, Continuation continuation) {
        MY3jR mY3jR;
        String strMK94T;
        if (continuation instanceof MY3jR) {
            mY3jR = (MY3jR) continuation;
            int i10 = mY3jR.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mY3jR.label = i10 - Integer.MIN_VALUE;
            } else {
                mY3jR = new MY3jR(continuation);
            }
        } else {
            mY3jR = new MY3jR(continuation);
        }
        Object objZPJpxWz = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objZPJpxWz);
            JQAVH jqavh = JQAVH.eszJ2B0a;
            if (jqavh.oyaOvpOs().getSSOToken() == null || (strMK94T = jqavh.mK94T()) == null || StringsKt.isBlank(strMK94T)) {
                return new p086cn.RFQ3AA8(false, "User not logged in.");
            }
            if (Lx1jI.j7Fl83(context)) {
                return new p086cn.RFQ3AA8(false, "User session is expired!");
            }
            if (Lx1jI.wzitIAJ8() >= 23 && !VVpVRy.eLbhX59K(context, "android.permission.READ_SMS")) {
                return new p086cn.RFQ3AA8(false, "Read sms permission not given.");
            }
            net.one97.paytm.smssdk.consent.RFQ3AA8 rfq3aa8 = net.one97.paytm.smssdk.consent.RFQ3AA8.eszJ2B0a;
            boolean zUYRSwDm = rfq3aa8.uYRSwDm(context);
            osx7Pl0E();
            if (!zUYRSwDm) {
                List listQLLw0g = jqavh.qLLw0g();
                osx7Pl0E();
                mY3jR.L$0 = context;
                mY3jR.label = 1;
                objZPJpxWz = rfq3aa8.zPJpxWz(context, listQLLw0g, mY3jR);
                if (objZPJpxWz == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return net.one97.paytm.smssdk.consent.RFQ3AA8.eszJ2B0a.dUI84(context, JQAVH.eszJ2B0a.qLLw0g()).isEmpty() ? new p086cn.RFQ3AA8(false, "Sms read consent not available.") : new p086cn.RFQ3AA8(true, null, 2, null);
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        context = (Context) mY3jR.L$0;
        ResultKt.throwOnFailure(objZPJpxWz);
        if (net.one97.paytm.smssdk.consent.RFQ3AA8.eszJ2B0a.dUI84(context, JQAVH.eszJ2B0a.qLLw0g()).isEmpty()) {
        }
    }
}
