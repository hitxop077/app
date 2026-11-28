package net.one97.paytm.moneytransfer.sprint.bioauth;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.paytm.sprint.sdk.ResponseResult;
import com.paytm.sprint.sdk.delegates.SprintCustomActionables;
import com.paytm.sprint.sdk.platform.PlatformContext;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.transcation.viewmodel.DirectFormItemType;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class U080F implements SprintCustomActionables {
    public final String aXYSYCVY;
    public final Map eLbhX59K;
    public final BioActivationSheetViewModel eszJ2B0a;
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public static final int ivfTYNl = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(PlatformContext platformContext, Map<String, String> map, Continuation<? super ResponseResult<? extends Object>> continuation) {
            AAnYcst aAnYcst = U080F.this.new AAnYcst(continuation);
            aAnYcst.L$0 = platformContext;
            return aAnYcst.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PlatformContext platformContext = (PlatformContext) this.L$0;
            Context androidContext = platformContext != null ? platformContext.getAndroidContext() : null;
            U080F.this.eszJ2B0a.mO2eijT(androidContext instanceof FragmentActivity ? (FragmentActivity) androidContext : null);
            return ResponseResult.INSTANCE.success(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        int label;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(PlatformContext platformContext, Map<String, String> map, Continuation<? super ResponseResult<? extends Object>> continuation) {
            LNd998w lNd998w = U080F.this.new LNd998w(continuation);
            lNd998w.L$0 = platformContext;
            return lNd998w.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PlatformContext platformContext = (PlatformContext) this.L$0;
            U080F.this.eszJ2B0a.kYt7w();
            U080F.this.eszJ2B0a.eGN7m5();
            VI3TfJlk.eLbhX59K(platformContext, "continue_with_upi_pin");
            return ResponseResult.INSTANCE.success(Unit.INSTANCE);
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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        int label;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(PlatformContext platformContext, Map<String, String> map, Continuation<? super ResponseResult<? extends Object>> continuation) {
            N1vNRFSd n1vNRFSd = U080F.this.new N1vNRFSd(continuation);
            n1vNRFSd.L$0 = platformContext;
            return n1vNRFSd.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PlatformContext platformContext = (PlatformContext) this.L$0;
            if (U080F.this.eszJ2B0a.rGuJugJ()) {
                U080F.this.eszJ2B0a.hOufK();
            }
            U080F.this.eszJ2B0a.eGN7m5();
            VI3TfJlk.eLbhX59K(platformContext, VI3TfJlk.osx7Pl0E(U080F.this.eszJ2B0a.getSheetVariant()));
            return ResponseResult.INSTANCE.success(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function3 {
        int label;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(PlatformContext platformContext, Map<String, String> map, Continuation<? super ResponseResult<? extends Object>> continuation) {
            return U080F.this.new RFQ3AA8(continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            U080F.this.eszJ2B0a.m8rcW6();
            U080F.this.eszJ2B0a.mbqfW();
            return ResponseResult.INSTANCE.success(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(PlatformContext platformContext, Map<String, String> map, Continuation<? super ResponseResult<? extends Object>> continuation) {
            W7Cnq5 w7Cnq5 = new W7Cnq5(continuation);
            w7Cnq5.L$0 = platformContext;
            w7Cnq5.L$1 = map;
            return w7Cnq5.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PlatformContext platformContext = (PlatformContext) this.L$0;
            String strZDWsfFRp = VI3TfJlk.zDWsfFRp((Map) this.L$1);
            if (!StringsKt.isBlank(strZDWsfFRp)) {
                Mf.LNd998w.eszJ2B0a.eszJ2B0a(strZDWsfFRp, Mf.RFQ3AA8.MY3jR.eszJ2B0a);
            }
            Mf.AAnYcst.eLbhX59K(platformContext);
            return ResponseResult.INSTANCE.success(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(PlatformContext platformContext, Map<String, String> map, Continuation<? super ResponseResult<? extends Object>> continuation) {
            XbU7b xbU7b = new XbU7b(continuation);
            xbU7b.L$0 = platformContext;
            xbU7b.L$1 = map;
            return xbU7b.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PlatformContext platformContext = (PlatformContext) this.L$0;
            Map map = (Map) this.L$1;
            String strZDWsfFRp = VI3TfJlk.zDWsfFRp(map);
            if (StringsKt.isBlank(strZDWsfFRp)) {
                return ResponseResult.INSTANCE.failure(new IllegalArgumentException("Missing sheet request key"));
            }
            Mf.LNd998w.eszJ2B0a.eszJ2B0a(strZDWsfFRp, VI3TfJlk.ivfTYNl(map));
            Mf.AAnYcst.eLbhX59K(platformContext);
            return ResponseResult.INSTANCE.success(Unit.INSTANCE);
        }
    }

    public U080F(BioActivationSheetViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.eszJ2B0a = viewModel;
        this.aXYSYCVY = "mt_bioauth";
        this.eLbhX59K = MapsKt.mapOf(TuplesKt.to("activateAndPay", new AAnYcst(null)), TuplesKt.to("tryAgain", new RFQ3AA8(null)), TuplesKt.to("continueWithUpiPin", new LNd998w(null)), TuplesKt.to("continueWithPayment", new N1vNRFSd(null)), TuplesKt.to("complete", new XbU7b(null)), TuplesKt.to(DirectFormItemType.CANCEL, new W7Cnq5(null)));
    }

    @Override // com.paytm.sprint.sdk.delegates.SprintCustomActionables
    public String getDelegateKey() {
        return this.aXYSYCVY;
    }

    @Override // com.paytm.sprint.sdk.delegates.SprintCustomActionables
    public Map getMethodHandlers() {
        return this.eLbhX59K;
    }
}
