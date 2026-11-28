package androidx.compose.ui.platform;

import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class O0DWnU implements MNBnd, kotlinx.coroutines.QLaNltKD {
    public final kotlinx.coroutines.QLaNltKD gmzPK;
    public final View njNibPNp;
    public final androidx.compose.ui.text.input.FsJiNjAN vo5p9AUA;
    public final AtomicReference zYD7SXW6 = androidx.compose.ui.Gyx10a.eszJ2B0a();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ GJpNs6 $request;
        final /* synthetic */ O0DWnU this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function0 {
            final /* synthetic */ O0DWnU this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(O0DWnU o0DWnU) {
                super(0);
                this.this$0 = o0DWnU;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m239invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m239invoke() {
                kotlinx.coroutines.YcaGN.osx7Pl0E(this.this$0.gmzPK, null, 1, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(GJpNs6 gJpNs6, O0DWnU o0DWnU) {
            super(1);
            this.$request = gJpNs6;
            this.this$0 = o0DWnU;
        }

        @Override // kotlin.jvm.functions.Function1
        public final ZIAa4n invoke(kotlinx.coroutines.QLaNltKD qLaNltKD) {
            return new ZIAa4n(this.$request, new MY3jR(this.this$0));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return O0DWnU.this.eszJ2B0a(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function1 {
            final /* synthetic */ ZIAa4n $methodSession;
            final /* synthetic */ O0DWnU this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(ZIAa4n zIAa4n, O0DWnU o0DWnU) {
                super(1);
                this.$methodSession = zIAa4n;
                this.this$0 = o0DWnU;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Throwable th2) {
                this.$methodSession.zDWsfFRp();
                this.this$0.vo5p9AUA.osx7Pl0E();
            }
        }

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            RFQ3AA8 rfq3aa8 = O0DWnU.this.new RFQ3AA8(continuation);
            rfq3aa8.L$0 = obj;
            return rfq3aa8;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ZIAa4n zIAa4n, Continuation<?> continuation) {
            return ((RFQ3AA8) create(zIAa4n, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ZIAa4n zIAa4n = (ZIAa4n) this.L$0;
                O0DWnU o0DWnU = O0DWnU.this;
                this.L$0 = zIAa4n;
                this.L$1 = o0DWnU;
                this.label = 1;
                kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(this), 1);
                vI3TfJlk.z3luKc();
                o0DWnU.vo5p9AUA.ivfTYNl();
                vI3TfJlk.wtGiK9b(new MY3jR(zIAa4n, o0DWnU));
                Object objSMxPLer = vI3TfJlk.sMxPLer();
                if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (objSMxPLer == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    public O0DWnU(View view, androidx.compose.ui.text.input.FsJiNjAN fsJiNjAN, kotlinx.coroutines.QLaNltKD qLaNltKD) {
        this.njNibPNp = view;
        this.vo5p9AUA = fsJiNjAN;
        this.gmzPK = qLaNltKD;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.ui.platform.C7hy1o
    public Object eszJ2B0a(GJpNs6 gJpNs6, Continuation continuation) {
        MY3jR mY3jR;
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
        Object obj = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            AtomicReference atomicReference = this.zYD7SXW6;
            AAnYcst aAnYcst = new AAnYcst(gJpNs6, this);
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(null);
            mY3jR.label = 1;
            if (androidx.compose.ui.Gyx10a.zDWsfFRp(atomicReference, aAnYcst, rfq3aa8, mY3jR) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.coroutines.QLaNltKD
    public CoroutineContext getCoroutineContext() {
        return this.gmzPK.getCoroutineContext();
    }

    @Override // androidx.compose.ui.platform.C7hy1o
    public View getView() {
        return this.njNibPNp;
    }

    public final boolean ivfTYNl() {
        ZIAa4n zIAa4n = (ZIAa4n) androidx.compose.ui.Gyx10a.eLbhX59K(this.zYD7SXW6);
        return zIAa4n != null && zIAa4n.ivfTYNl();
    }

    public final InputConnection zDWsfFRp(EditorInfo editorInfo) {
        ZIAa4n zIAa4n = (ZIAa4n) androidx.compose.ui.Gyx10a.eLbhX59K(this.zYD7SXW6);
        if (zIAa4n != null) {
            return zIAa4n.eLbhX59K(editorInfo);
        }
        return null;
    }
}
