package net.one97.paytm.vipcashback.utils;

import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.Calendar;
import java.util.concurrent.TimeUnit;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.vipcashback.CashbackPreferenceUtility;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class Qq2TyU2J {
    public final C6.AAnYcst aXYSYCVY;
    public final C6.AAnYcst eLbhX59K;
    public final Context eszJ2B0a;
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public static final int ivfTYNl = 8;
    public static final TimeUnit osx7Pl0E = TimeUnit.HOURS;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Qq2TyU2J.this.aXYSYCVY(null, 0, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public Qq2TyU2J(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
        this.aXYSYCVY = C6.AAnYcst.aXYSYCVY.osx7Pl0E(context, CJRCommonNetworkCall.VerticalId.CASHBACK);
        this.eLbhX59K = CashbackPreferenceUtility.INSTANCE.getHomeLaunchPreference(context);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object aXYSYCVY(String str, int i10, Function1 function1, Continuation continuation) {
        AAnYcst aAnYcst;
        long jIvfTYNl;
        Qq2TyU2J qq2TyU2J;
        if (continuation instanceof AAnYcst) {
            aAnYcst = (AAnYcst) continuation;
            int i11 = aAnYcst.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                aAnYcst.label = i11 - Integer.MIN_VALUE;
            } else {
                aAnYcst = new AAnYcst(continuation);
            }
        } else {
            aAnYcst = new AAnYcst(continuation);
        }
        Object obj = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = aAnYcst.label;
        if (i12 == 0) {
            ResultKt.throwOnFailure(obj);
            jIvfTYNl = p497q7.ZQB7k.eszJ2B0a.ivfTYNl();
            if (jIvfTYNl - ivfTYNl(str) < osx7Pl0E.toMillis(i10)) {
                return Boxing.boxBoolean(false);
            }
            aAnYcst.L$0 = this;
            aAnYcst.L$1 = str;
            aAnYcst.J$0 = jIvfTYNl;
            aAnYcst.label = 1;
            if (function1.invoke(aAnYcst) == coroutine_suspended) {
                return coroutine_suspended;
            }
            qq2TyU2J = this;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j10 = aAnYcst.J$0;
            String str2 = (String) aAnYcst.L$1;
            qq2TyU2J = (Qq2TyU2J) aAnYcst.L$0;
            ResultKt.throwOnFailure(obj);
            jIvfTYNl = j10;
            str = str2;
        }
        qq2TyU2J.oZ7qYn(str, jIvfTYNl);
        return Boxing.boxBoolean(true);
    }

    public final void dUI84(String functionKey) {
        Intrinsics.checkNotNullParameter(functionKey, "functionKey");
        this.eLbhX59K.nyeBEo(functionKey, 0L, false);
    }

    public final boolean eLbhX59K(String key, int i10, Function0 function) {
        int iRJCQt16;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(function, "function");
        if (i10 <= 0) {
            return false;
        }
        int iZDWsfFRp = zDWsfFRp();
        if (this.aXYSYCVY.rJCQt16(key + "_impression_day", -1, false) != iZDWsfFRp) {
            iRJCQt16 = 0;
        } else {
            iRJCQt16 = this.aXYSYCVY.rJCQt16(key + "_impression_count", 0, false);
        }
        if (iRJCQt16 >= i10) {
            return false;
        }
        function.invoke();
        this.aXYSYCVY.eTQUrp(key + "_impression_count", iRJCQt16 + 1, false);
        this.aXYSYCVY.eTQUrp(key + "_impression_day", iZDWsfFRp, false);
        return true;
    }

    public final boolean eszJ2B0a(String key, int i10) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (i10 <= 0) {
            return false;
        }
        if (this.aXYSYCVY.rJCQt16(key + "_impression_day", -1, false) != zDWsfFRp()) {
            return true;
        }
        C6.AAnYcst aAnYcst = this.aXYSYCVY;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(key);
        sb2.append("_impression_count");
        return aAnYcst.rJCQt16(sb2.toString(), 0, false) < i10;
    }

    public final long ivfTYNl(String str) {
        return this.eLbhX59K.rtsRj(str, 0L, false);
    }

    public final void oZ7qYn(String str, long j10) {
        this.eLbhX59K.nyeBEo(str, j10, false);
    }

    public final int osx7Pl0E(String key, int i10) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.aXYSYCVY.rJCQt16(key, i10, false);
    }

    public final void rjljd6i(String key, int i10) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.aXYSYCVY.eTQUrp(key, i10, false);
    }

    public final int zDWsfFRp() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(p497q7.ZQB7k.eszJ2B0a.ivfTYNl());
        return (calendar.get(1) * 1000) + calendar.get(6);
    }
}
