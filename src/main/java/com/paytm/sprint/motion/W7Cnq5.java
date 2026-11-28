package com.paytm.sprint.motion;

import android.os.Process;
import android.os.SystemClock;
import androidx.compose.runtime.ANdw3bYe;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.AjKBk;
import androidx.compose.runtime.CWlPQz9u;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.OTtpwH;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.motion.SprintComposeLottieDelegate;
import com.paytm.sprint.sdk.motion.SprintLottieAssetResolverRegistry;
import com.paytm.sprint.sdk.motion.SprintLottieEvent;
import com.paytm.sprint.sdk.motion.SprintLottieParams;
import com.paytm.sprint.sdk.motion.SprintLottieUrlFetcher;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class W7Cnq5 implements SprintComposeLottieDelegate {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ AjKBk $candidateIndex$delegate;
        final /* synthetic */ com.airbnb.lottie.compose.Lx1jI $compositionResult;
        final /* synthetic */ long $loadStartMs;
        final /* synthetic */ List<String> $localCandidates;
        final /* synthetic */ Function1<SprintLottieEvent, Unit> $onEvent;
        final /* synthetic */ String $spec;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(com.airbnb.lottie.compose.Lx1jI lx1jI, List<String> list, Function1<? super SprintLottieEvent, Unit> function1, String str, long j10, AjKBk ajKBk, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$compositionResult = lx1jI;
            this.$localCandidates = list;
            this.$onEvent = function1;
            this.$spec = str;
            this.$loadStartMs = j10;
            this.$candidateIndex$delegate = ajKBk;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$compositionResult, this.$localCandidates, this.$onEvent, this.$spec, this.$loadStartMs, this.$candidateIndex$delegate, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String message;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!this.$compositionResult.rtsRj()) {
                return Unit.INSTANCE;
            }
            Gyx10a gyx10a = Gyx10a.eszJ2B0a;
            List<String> list = this.$localCandidates;
            long j10 = this.$loadStartMs;
            com.airbnb.lottie.compose.Lx1jI lx1jI = this.$compositionResult;
            AjKBk ajKBk = this.$candidateIndex$delegate;
            if (gyx10a.aXYSYCVY()) {
                Function1 function1ELbhX59K = gyx10a.eLbhX59K();
                int iOZ7qYn = W7Cnq5.oZ7qYn(ajKBk);
                String str = list.get(W7Cnq5.oZ7qYn(ajKBk));
                function1ELbhX59K.invoke("[lottie] " + ((Object) ("load FAILED candidate[" + iOZ7qYn + "]='" + ((Object) str) + "' +" + (SystemClock.uptimeMillis() - j10) + "ms: " + lx1jI.aXYSYCVY())));
            }
            if (W7Cnq5.oZ7qYn(this.$candidateIndex$delegate) < CollectionsKt.getLastIndex(this.$localCandidates)) {
                int iOZ7qYn2 = W7Cnq5.oZ7qYn(this.$candidateIndex$delegate);
                W7Cnq5.rjljd6i(this.$candidateIndex$delegate, iOZ7qYn2 + 1);
                Boxing.boxInt(iOZ7qYn2);
            } else {
                Function1<SprintLottieEvent, Unit> function1 = this.$onEvent;
                Throwable thAXYSYCVY = this.$compositionResult.aXYSYCVY();
                if (thAXYSYCVY == null || (message = thAXYSYCVY.getMessage()) == null) {
                    message = "Lottie load failed: " + com.airbnb.lottie.compose.VVpVRy.MY3jR.ivfTYNl(this.$spec);
                }
                function1.invoke(new SprintLottieEvent.LoadFailed(message));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<SprintLottieEvent, Unit> $onEvent;
        final /* synthetic */ SprintLottieParams $params;
        final /* synthetic */ com.airbnb.lottie.compose.GU39Hcg $progress$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public LNd998w(SprintLottieParams sprintLottieParams, Function1<? super SprintLottieEvent, Unit> function1, com.airbnb.lottie.compose.GU39Hcg gU39Hcg, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$params = sprintLottieParams;
            this.$onEvent = function1;
            this.$progress$delegate = gU39Hcg;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new LNd998w(this.$params, this.$onEvent, this.$progress$delegate, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!this.$params.getLoop() && W7Cnq5.q1ORKN(this.$progress$delegate) == 1.0f) {
                this.$onEvent.invoke(SprintLottieEvent.Finish.INSTANCE);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ AjKBk $candidateIndex$delegate;
        final /* synthetic */ long $loadStartMs;
        final /* synthetic */ List<String> $localCandidates;
        final /* synthetic */ SprintLottieParams $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(SprintLottieParams sprintLottieParams, List<String> list, long j10, AjKBk ajKBk, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$params = sprintLottieParams;
            this.$localCandidates = list;
            this.$loadStartMs = j10;
            this.$candidateIndex$delegate = ajKBk;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$params, this.$localCandidates, this.$loadStartMs, this.$candidateIndex$delegate, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Gyx10a gyx10a = Gyx10a.eszJ2B0a;
            SprintLottieParams sprintLottieParams = this.$params;
            List<String> list = this.$localCandidates;
            long j10 = this.$loadStartMs;
            AjKBk ajKBk = this.$candidateIndex$delegate;
            if (gyx10a.aXYSYCVY()) {
                Function1 function1ELbhX59K = gyx10a.eLbhX59K();
                String src = sprintLottieParams.getSrc();
                int iOZ7qYn = W7Cnq5.oZ7qYn(ajKBk);
                String str = list.get(W7Cnq5.oZ7qYn(ajKBk));
                function1ELbhX59K.invoke("[lottie] " + ((Object) ("composition READY src='" + src + "' candidate[" + iOZ7qYn + "]='" + ((Object) str) + "' total=" + (SystemClock.uptimeMillis() - j10) + "ms source=sprint-prewarm-cache pid=" + Process.myPid())));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ FjjWA4N $composition$delegate;
        final /* synthetic */ long $loadStartMs;
        final /* synthetic */ Function1<SprintLottieEvent, Unit> $onEvent;
        final /* synthetic */ SprintLottieParams $params;
        final /* synthetic */ FjjWA4N $remoteUrl$delegate;
        long J$0;
        Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ FjjWA4N $remoteUrl$delegate;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(FjjWA4N fjjWA4N, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.$remoteUrl$delegate = fjjWA4N;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AAnYcst(this.$remoteUrl$delegate, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                SprintLottieUrlFetcher sprintLottieUrlFetcher = SprintLottieUrlFetcher.INSTANCE;
                String strMTWLV = W7Cnq5.mTWLV(this.$remoteUrl$delegate);
                this.label = 1;
                Object objFetchUrlBytes = sprintLottieUrlFetcher.fetchUrlBytes(strMTWLV, this);
                return objFetchUrlBytes == coroutine_suspended ? coroutine_suspended : objFetchUrlBytes;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super byte[]> continuation) {
                return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ byte[] $bytes;
            final /* synthetic */ FjjWA4N $remoteUrl$delegate;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(byte[] bArr, FjjWA4N fjjWA4N, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$bytes = bArr;
                this.$remoteUrl$delegate = fjjWA4N;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$bytes, this.$remoteUrl$delegate, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return com.paytm.sprint.motion.MY3jR.eszJ2B0a.eszJ2B0a(this.$bytes, W7Cnq5.mTWLV(this.$remoteUrl$delegate));
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super com.airbnb.lottie.HicDZW> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public N1vNRFSd(SprintLottieParams sprintLottieParams, Function1<? super SprintLottieEvent, Unit> function1, FjjWA4N fjjWA4N, long j10, FjjWA4N fjjWA4N2, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$params = sprintLottieParams;
            this.$onEvent = function1;
            this.$composition$delegate = fjjWA4N;
            this.$loadStartMs = j10;
            this.$remoteUrl$delegate = fjjWA4N2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new N1vNRFSd(this.$params, this.$onEvent, this.$composition$delegate, this.$loadStartMs, this.$remoteUrl$delegate, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:32:0x011d A[Catch: all -> 0x0024, TRY_LEAVE, TryCatch #0 {all -> 0x0024, blocks: (B:7:0x001d, B:30:0x010c, B:32:0x011d, B:14:0x0031, B:23:0x009e, B:25:0x00ae, B:26:0x00ef, B:17:0x003f, B:19:0x004b, B:20:0x0084), top: B:47:0x0011 }] */
        /* JADX WARN: Instruction removed from duplicated block: B:32:0x011d, please report this as an issue */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            long jUptimeMillis;
            Object objDUI84;
            Object objDUI85;
            FjjWA4N fjjWA4N;
            long j10;
            Gyx10a gyx10a;
            long j11;
            FjjWA4N fjjWA4N2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    W7Cnq5.rtsRj(this.$composition$delegate, null);
                    Gyx10a gyx10a2 = Gyx10a.eszJ2B0a;
                    long j12 = this.$loadStartMs;
                    FjjWA4N fjjWA4N3 = this.$remoteUrl$delegate;
                    if (gyx10a2.aXYSYCVY()) {
                        gyx10a2.eLbhX59K().invoke("[lottie] " + ((Object) ("remote fetch start url='" + W7Cnq5.mTWLV(fjjWA4N3) + "' +" + (SystemClock.uptimeMillis() - j12) + "ms")));
                    }
                    jUptimeMillis = SystemClock.uptimeMillis();
                    UjGBKKw ujGBKKwAXYSYCVY = Q5YIo.aXYSYCVY();
                    AAnYcst aAnYcst = new AAnYcst(this.$remoteUrl$delegate, null);
                    this.J$0 = jUptimeMillis;
                    this.label = 1;
                    objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKwAXYSYCVY, aAnYcst, this);
                    if (objDUI84 == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i10 == 1) {
                    jUptimeMillis = this.J$0;
                    ResultKt.throwOnFailure(obj);
                    objDUI84 = obj;
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j10 = this.J$0;
                    fjjWA4N = (FjjWA4N) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objDUI85 = obj;
                }
                W7Cnq5.rtsRj(fjjWA4N, (com.airbnb.lottie.HicDZW) objDUI85);
                gyx10a = Gyx10a.eszJ2B0a;
                j11 = this.$loadStartMs;
                fjjWA4N2 = this.$remoteUrl$delegate;
                if (gyx10a.aXYSYCVY()) {
                    Function1 function1ELbhX59K = gyx10a.eLbhX59K();
                    long jUptimeMillis2 = SystemClock.uptimeMillis();
                    function1ELbhX59K.invoke("[lottie] " + ((Object) ("composition READY url='" + W7Cnq5.mTWLV(fjjWA4N2) + "' parse=" + (jUptimeMillis2 - j10) + "ms total=" + (jUptimeMillis2 - j11) + "ms")));
                }
                return Unit.INSTANCE;
                byte[] bArr = (byte[]) objDUI84;
                long jUptimeMillis3 = SystemClock.uptimeMillis();
                Gyx10a gyx10a3 = Gyx10a.eszJ2B0a;
                FjjWA4N fjjWA4N4 = this.$remoteUrl$delegate;
                if (gyx10a3.aXYSYCVY()) {
                    gyx10a3.eLbhX59K().invoke("[lottie] " + ((Object) ("remote fetch done url='" + W7Cnq5.mTWLV(fjjWA4N4) + "' bytes=" + bArr.length + " fetch=" + (jUptimeMillis3 - jUptimeMillis) + "ms")));
                }
                FjjWA4N fjjWA4N5 = this.$composition$delegate;
                UjGBKKw ujGBKKwEszJ2B0a = Q5YIo.eszJ2B0a();
                MY3jR mY3jR = new MY3jR(bArr, this.$remoteUrl$delegate, null);
                this.L$0 = fjjWA4N5;
                this.J$0 = jUptimeMillis3;
                this.label = 2;
                objDUI85 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKwEszJ2B0a, mY3jR, this);
                if (objDUI85 != coroutine_suspended) {
                    fjjWA4N = fjjWA4N5;
                    j10 = jUptimeMillis3;
                    W7Cnq5.rtsRj(fjjWA4N, (com.airbnb.lottie.HicDZW) objDUI85);
                    gyx10a = Gyx10a.eszJ2B0a;
                    j11 = this.$loadStartMs;
                    fjjWA4N2 = this.$remoteUrl$delegate;
                    if (gyx10a.aXYSYCVY()) {
                        Function1 function1ELbhX59K2 = gyx10a.eLbhX59K();
                        long jUptimeMillis4 = SystemClock.uptimeMillis();
                        function1ELbhX59K2.invoke("[lottie] " + ((Object) ("composition READY url='" + W7Cnq5.mTWLV(fjjWA4N2) + "' parse=" + (jUptimeMillis4 - j10) + "ms total=" + (jUptimeMillis4 - j11) + "ms")));
                    }
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            } catch (Throwable th2) {
                Gyx10a gyx10a4 = Gyx10a.eszJ2B0a;
                long j13 = this.$loadStartMs;
                FjjWA4N fjjWA4N6 = this.$remoteUrl$delegate;
                if (gyx10a4.aXYSYCVY()) {
                    gyx10a4.eLbhX59K().invoke("[lottie] " + ((Object) ("remote load FAILED url='" + W7Cnq5.mTWLV(fjjWA4N6) + "' +" + (SystemClock.uptimeMillis() - j13) + "ms: " + th2)));
                }
                String strCrossExtensionUrlAlternate = SprintLottieAssetResolverRegistry.INSTANCE.crossExtensionUrlAlternate(this.$params.getSrc());
                if (!Intrinsics.areEqual(W7Cnq5.mTWLV(this.$remoteUrl$delegate), this.$params.getSrc()) || strCrossExtensionUrlAlternate == null) {
                    Function1<SprintLottieEvent, Unit> function1 = this.$onEvent;
                    String message = th2.getMessage();
                    if (message == null) {
                        message = "Lottie URL load failed: " + W7Cnq5.mTWLV(this.$remoteUrl$delegate);
                    }
                    function1.invoke(new SprintLottieEvent.LoadFailed(message));
                } else {
                    W7Cnq5.rJCQt16(this.$remoteUrl$delegate, strCrossExtensionUrlAlternate);
                }
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ AjKBk $candidateIndex$delegate;
        final /* synthetic */ com.airbnb.lottie.compose.Lx1jI $compositionResult;
        final /* synthetic */ long $loadStartMs;
        final /* synthetic */ List<String> $localCandidates;
        final /* synthetic */ SprintLottieParams $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(com.airbnb.lottie.compose.Lx1jI lx1jI, SprintLottieParams sprintLottieParams, List<String> list, long j10, AjKBk ajKBk, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$compositionResult = lx1jI;
            this.$params = sprintLottieParams;
            this.$localCandidates = list;
            this.$loadStartMs = j10;
            this.$candidateIndex$delegate = ajKBk;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$compositionResult, this.$params, this.$localCandidates, this.$loadStartMs, this.$candidateIndex$delegate, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            com.airbnb.lottie.HicDZW value = this.$compositionResult.getValue();
            if (value == null) {
                return Unit.INSTANCE;
            }
            Gyx10a gyx10a = Gyx10a.eszJ2B0a;
            SprintLottieParams sprintLottieParams = this.$params;
            List<String> list = this.$localCandidates;
            long j10 = this.$loadStartMs;
            AjKBk ajKBk = this.$candidateIndex$delegate;
            if (gyx10a.aXYSYCVY()) {
                Function1 function1ELbhX59K = gyx10a.eLbhX59K();
                String src = sprintLottieParams.getSrc();
                int iOZ7qYn = W7Cnq5.oZ7qYn(ajKBk);
                String str = list.get(W7Cnq5.oZ7qYn(ajKBk));
                function1ELbhX59K.invoke("[lottie] " + ((Object) ("composition READY src='" + src + "' candidate[" + iOZ7qYn + "]='" + ((Object) str) + "' total=" + (SystemClock.uptimeMillis() - j10) + "ms animDuration=" + ((int) value.zDWsfFRp()) + "ms warnings=" + value.rJCQt16().size())));
            }
            ArrayList arrayListRJCQt16 = value.rJCQt16();
            Intrinsics.checkNotNullExpressionValue(arrayListRJCQt16, "getWarnings(...)");
            List<String> listTake = CollectionsKt.take(arrayListRJCQt16, 3);
            SprintLottieParams sprintLottieParams2 = this.$params;
            for (String str2 : listTake) {
                Gyx10a gyx10a2 = Gyx10a.eszJ2B0a;
                if (gyx10a2.aXYSYCVY()) {
                    gyx10a2.eLbhX59K().invoke("[lottie] " + ((Object) ("composition warning src='" + sprintLottieParams2.getSrc() + "': " + str2)));
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final Unit dUI84(W7Cnq5 w7Cnq5, androidx.compose.ui.JQAVH jqavh, SprintLottieParams sprintLottieParams, Function1 function1, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        w7Cnq5.osx7Pl0E(jqavh, sprintLottieParams, function1, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final com.airbnb.lottie.HicDZW jAM6dcNA(FjjWA4N fjjWA4N) {
        return (com.airbnb.lottie.HicDZW) fjjWA4N.getValue();
    }

    public static final String mTWLV(FjjWA4N fjjWA4N) {
        return (String) fjjWA4N.getValue();
    }

    public static final int oZ7qYn(AjKBk ajKBk) {
        return ajKBk.zDWsfFRp();
    }

    public static final Unit oyaOvpOs(W7Cnq5 w7Cnq5, androidx.compose.ui.JQAVH jqavh, SprintLottieParams sprintLottieParams, Function1 function1, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        w7Cnq5.yxejkub(jqavh, sprintLottieParams, function1, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final float q1ORKN(com.airbnb.lottie.compose.GU39Hcg gU39Hcg) {
        return ((Number) gU39Hcg.getValue()).floatValue();
    }

    public static final void rJCQt16(FjjWA4N fjjWA4N, String str) {
        fjjWA4N.setValue(str);
    }

    public static final void rjljd6i(AjKBk ajKBk, int i10) {
        ajKBk.dUI84(i10);
    }

    public static final void rtsRj(FjjWA4N fjjWA4N, com.airbnb.lottie.HicDZW hicDZW) {
        fjjWA4N.setValue(hicDZW);
    }

    public static final float uTIfLNK0(com.airbnb.lottie.compose.GU39Hcg gU39Hcg) {
        return q1ORKN(gU39Hcg);
    }

    public static final Unit uYRSwDm(W7Cnq5 w7Cnq5, androidx.compose.ui.JQAVH jqavh, com.airbnb.lottie.HicDZW hicDZW, SprintLottieParams sprintLottieParams, Function1 function1, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        w7Cnq5.qLLw0g(jqavh, hicDZW, sprintLottieParams, function1, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit zPJpxWz(W7Cnq5 w7Cnq5, androidx.compose.ui.JQAVH jqavh, SprintLottieParams sprintLottieParams, Function1 function1, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        w7Cnq5.osx7Pl0E(jqavh, sprintLottieParams, function1, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    @Override // com.paytm.sprint.sdk.motion.SprintComposeLottieDelegate
    public void Render(androidx.compose.ui.JQAVH modifier, SprintLottieParams params, String str, Function1 onEvent, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(onEvent, "onEvent");
        sFMiYa.rJCQt16(205434408);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(205434408, i10, -1, "com.paytm.sprint.motion.LottieDefaultDelegate.Render (LottieDefaultDelegate.kt:49)");
        }
        if (StringsKt.startsWith$default(params.getSrc(), "http://", false, 2, (Object) null) || StringsKt.startsWith$default(params.getSrc(), "https://", false, 2, (Object) null)) {
            sFMiYa.rJCQt16(394069855);
            int i11 = (i10 & 14) | (SprintLottieParams.$stable << 3) | (i10 & 112);
            int i12 = i10 >> 3;
            yxejkub(modifier, params, onEvent, sFMiYa, (i12 & 7168) | i11 | (i12 & 896));
            sFMiYa.uYRSwDm();
        } else {
            sFMiYa.rJCQt16(394147200);
            int i13 = (i10 & 14) | (SprintLottieParams.$stable << 3) | (i10 & 112);
            int i14 = i10 >> 3;
            osx7Pl0E(modifier, params, onEvent, sFMiYa, i13 | (i14 & 896) | (i14 & 7168));
            sFMiYa.uYRSwDm();
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
    }

    public final void osx7Pl0E(final androidx.compose.ui.JQAVH jqavh, final SprintLottieParams sprintLottieParams, final Function1 function1, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        com.airbnb.lottie.compose.Lx1jI lx1jI;
        List list;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-335163743);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(jqavh) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? sFMiYaMK94T.mTWLV(sprintLottieParams) : sFMiYaMK94T.aNB31q(sprintLottieParams) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function1) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(this) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        int i12 = i11;
        if ((i12 & 1171) == 1170 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-335163743, i12, -1, "com.paytm.sprint.motion.LottieDefaultDelegate.LocalLottieAnimation (LottieDefaultDelegate.kt:64)");
            }
            Object src = sprintLottieParams.getSrc();
            sFMiYaMK94T.rJCQt16(-1531043203);
            boolean zMTWLV = sFMiYaMK94T.mTWLV(src);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = Long.valueOf(SystemClock.uptimeMillis());
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            long jLongValue = ((Number) objSgXstV).longValue();
            sFMiYaMK94T.uYRSwDm();
            Object src2 = sprintLottieParams.getSrc();
            sFMiYaMK94T.rJCQt16(-1531040040);
            boolean zMTWLV2 = sFMiYaMK94T.mTWLV(src2);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zMTWLV2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = SprintLottieAssetResolverRegistry.INSTANCE.localAssetPathCandidates(sprintLottieParams.getSrc());
                Gyx10a gyx10a = Gyx10a.eszJ2B0a;
                if (gyx10a.aXYSYCVY()) {
                    gyx10a.eLbhX59K().invoke("[lottie] " + ((Object) ("local src='" + sprintLottieParams.getSrc() + "' candidates=" + objSgXstV2)));
                }
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            List list2 = (List) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            Object src3 = sprintLottieParams.getSrc();
            sFMiYaMK94T.rJCQt16(-1531031284);
            boolean zMTWLV3 = sFMiYaMK94T.mTWLV(src3);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (zMTWLV3 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV3 = ANdw3bYe.eszJ2B0a(0);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            AjKBk ajKBk = (AjKBk) objSgXstV3;
            sFMiYaMK94T.uYRSwDm();
            Object src4 = sprintLottieParams.getSrc();
            int iOZ7qYn = oZ7qYn(ajKBk);
            sFMiYaMK94T.rJCQt16(-1531023143);
            boolean zMTWLV4 = sFMiYaMK94T.mTWLV(src4) | sFMiYaMK94T.n84TFkA9(iOZ7qYn);
            Object objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (zMTWLV4 || objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV4 = VVpVRy.eszJ2B0a.eszJ2B0a((String) list2.get(oZ7qYn(ajKBk)));
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            com.airbnb.lottie.HicDZW hicDZW = (com.airbnb.lottie.HicDZW) objSgXstV4;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1531018398);
            if (hicDZW != null) {
                String src5 = sprintLottieParams.getSrc();
                sFMiYaMK94T.rJCQt16(-1531016639);
                boolean zMTWLV5 = ((i12 & 112) == 32 || ((i12 & 64) != 0 && sFMiYaMK94T.aNB31q(sprintLottieParams))) | sFMiYaMK94T.mTWLV(ajKBk) | sFMiYaMK94T.aNB31q(list2) | sFMiYaMK94T.bsO5Vo(jLongValue);
                Object objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (zMTWLV5 || objSgXstV5 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    Object mY3jR = new MY3jR(sprintLottieParams, list2, jLongValue, ajKBk, null);
                    sFMiYaMK94T.z3luKc(mY3jR);
                    objSgXstV5 = mY3jR;
                }
                sFMiYaMK94T.uYRSwDm();
                CWlPQz9u.dUI84(src5, (Function2) objSgXstV5, sFMiYaMK94T, 0);
                int i13 = i12 << 3;
                qLLw0g(jqavh, hicDZW, sprintLottieParams, function1, sFMiYaMK94T, (i12 & 14) | (SprintLottieParams.$stable << 6) | (i13 & 896) | (i13 & 7168) | (i13 & 57344));
                sFMiYaMK94T.uYRSwDm();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.sprint.motion.RFQ3AA8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return W7Cnq5.zPJpxWz(this.njNibPNp, jqavh, sprintLottieParams, function1, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            long j10 = jLongValue;
            sFMiYaMK94T.uYRSwDm();
            Object src6 = sprintLottieParams.getSrc();
            int iOZ7qYn2 = oZ7qYn(ajKBk);
            sFMiYaMK94T.rJCQt16(-1530995843);
            boolean zMTWLV6 = sFMiYaMK94T.mTWLV(src6) | sFMiYaMK94T.n84TFkA9(iOZ7qYn2);
            Object objSgXstV6 = sFMiYaMK94T.sgXstV();
            if (zMTWLV6 || objSgXstV6 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                Gyx10a gyx10a2 = Gyx10a.eszJ2B0a;
                if (gyx10a2.aXYSYCVY()) {
                    Function1 function1ELbhX59K = gyx10a2.eLbhX59K();
                    h7sblt.W7Cnq5 w7Cnq5ELbhX59K = h7sblt.W7Cnq5.eLbhX59K();
                    Object obj = list2.get(oZ7qYn(ajKBk));
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("asset_");
                    sb2.append(obj);
                    boolean z10 = w7Cnq5ELbhX59K.aXYSYCVY(sb2.toString()) != null;
                    function1ELbhX59K.invoke("[lottie] " + ((Object) ("load start candidate[" + oZ7qYn(ajKBk) + "]='" + list2.get(oZ7qYn(ajKBk)) + "' +" + (SystemClock.uptimeMillis() - j10) + "ms pid=" + Process.myPid() + " lottieCache=" + (z10 ? "HIT" : "MISS") + " sprintCache=MISS")));
                }
                objSgXstV6 = com.airbnb.lottie.compose.VVpVRy.MY3jR.eszJ2B0a(com.airbnb.lottie.compose.VVpVRy.MY3jR.aXYSYCVY((String) list2.get(oZ7qYn(ajKBk))));
                sFMiYaMK94T.z3luKc(objSgXstV6);
            }
            String strOsx7Pl0E = ((com.airbnb.lottie.compose.VVpVRy.MY3jR) objSgXstV6).osx7Pl0E();
            sFMiYaMK94T.uYRSwDm();
            com.airbnb.lottie.compose.Lx1jI lx1jIJAM6dcNA = com.airbnb.lottie.compose.U080F.jAM6dcNA(com.airbnb.lottie.compose.VVpVRy.MY3jR.eszJ2B0a(strOsx7Pl0E), null, null, null, null, null, sFMiYaMK94T, 0, 62);
            Boolean boolValueOf = Boolean.valueOf(lx1jIJAM6dcNA.rtsRj());
            com.airbnb.lottie.compose.VVpVRy.MY3jR mY3jREszJ2B0a = com.airbnb.lottie.compose.VVpVRy.MY3jR.eszJ2B0a(strOsx7Pl0E);
            sFMiYaMK94T.rJCQt16(-1530961472);
            boolean zMTWLV7 = sFMiYaMK94T.mTWLV(lx1jIJAM6dcNA) | sFMiYaMK94T.mTWLV(ajKBk) | sFMiYaMK94T.aNB31q(list2) | sFMiYaMK94T.bsO5Vo(j10) | ((i12 & 896) == 256) | sFMiYaMK94T.mTWLV(strOsx7Pl0E);
            Object objSgXstV7 = sFMiYaMK94T.sgXstV();
            if (zMTWLV7 || objSgXstV7 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                lx1jI = lx1jIJAM6dcNA;
                Object aAnYcst = new AAnYcst(lx1jI, list2, function1, strOsx7Pl0E, j10, ajKBk, null);
                list = list2;
                j10 = j10;
                sFMiYaMK94T.z3luKc(aAnYcst);
                objSgXstV7 = aAnYcst;
            } else {
                lx1jI = lx1jIJAM6dcNA;
                list = list2;
            }
            sFMiYaMK94T.uYRSwDm();
            CWlPQz9u.osx7Pl0E(boolValueOf, mY3jREszJ2B0a, (Function2) objSgXstV7, sFMiYaMK94T, 0);
            com.airbnb.lottie.HicDZW value = lx1jI.getValue();
            sFMiYaMK94T.rJCQt16(-1530938272);
            boolean zMTWLV8 = sFMiYaMK94T.mTWLV(lx1jI) | ((i12 & 112) == 32 || ((i12 & 64) != 0 && sFMiYaMK94T.aNB31q(sprintLottieParams))) | sFMiYaMK94T.mTWLV(ajKBk) | sFMiYaMK94T.aNB31q(list) | sFMiYaMK94T.bsO5Vo(j10);
            Object objSgXstV8 = sFMiYaMK94T.sgXstV();
            if (zMTWLV8 || objSgXstV8 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                Object rfq3aa8 = new RFQ3AA8(lx1jI, sprintLottieParams, list, j10, ajKBk, null);
                sFMiYaMK94T.z3luKc(rfq3aa8);
                objSgXstV8 = rfq3aa8;
            }
            sFMiYaMK94T.uYRSwDm();
            CWlPQz9u.dUI84(value, (Function2) objSgXstV8, sFMiYaMK94T, 0);
            int i14 = i12 << 3;
            sFMiYa2 = sFMiYaMK94T;
            qLLw0g(jqavh, lx1jI.getValue(), sprintLottieParams, function1, sFMiYa2, (i12 & 14) | (SprintLottieParams.$stable << 6) | (i14 & 896) | (i14 & 7168) | (i14 & 57344));
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo2 = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo2 != null) {
            oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: com.paytm.sprint.motion.LNd998w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return W7Cnq5.dUI84(this.njNibPNp, jqavh, sprintLottieParams, function1, i10, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:91:0x016e  */
    /* JADX WARN: Code duplicated, block: B:95:0x017e  */
    /* JADX WARN: Code duplicated, block: B:96:0x0185  */
    public final void qLLw0g(final androidx.compose.ui.JQAVH jqavh, final com.airbnb.lottie.HicDZW hicDZW, final SprintLottieParams sprintLottieParams, final Function1 function1, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        androidx.compose.ui.JQAVH jqavh2;
        int i11;
        com.airbnb.lottie.HicDZW hicDZW2;
        androidx.compose.ui.layout.Lx1jI lx1jIIvfTYNl;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1977990790);
        if ((i10 & 6) == 0) {
            jqavh2 = jqavh;
            i11 = (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2) | i10;
        } else {
            jqavh2 = jqavh;
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            hicDZW2 = hicDZW;
            i11 |= sFMiYaMK94T.aNB31q(hicDZW2) ? 32 : 16;
        } else {
            hicDZW2 = hicDZW;
        }
        if ((i10 & 384) == 0) {
            i11 |= (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) == 0 ? sFMiYaMK94T.mTWLV(sprintLottieParams) : sFMiYaMK94T.aNB31q(sprintLottieParams) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function1) ? 2048 : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 1171) == 1170 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1977990790, i11, -1, "com.paytm.sprint.motion.LottieDefaultDelegate.LottieAnimationContent (LottieDefaultDelegate.kt:213)");
            }
            int i12 = (i11 >> 3) & 14;
            final com.airbnb.lottie.compose.GU39Hcg gU39HcgELbhX59K = com.airbnb.lottie.compose.MY3jR.eLbhX59K(hicDZW2, sprintLottieParams.getAutoplay(), true, false, null, sprintLottieParams.getSpeed(), sprintLottieParams.getLoop() ? Integer.MAX_VALUE : 1, null, false, false, sFMiYaMK94T, i12 | 384, 920);
            Float fValueOf = Float.valueOf(q1ORKN(gU39HcgELbhX59K));
            Boolean boolValueOf = Boolean.valueOf(sprintLottieParams.getLoop());
            sFMiYaMK94T.rJCQt16(373770102);
            boolean zMTWLV = ((i11 & 896) == 256 || ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 && sFMiYaMK94T.aNB31q(sprintLottieParams))) | sFMiYaMK94T.mTWLV(gU39HcgELbhX59K) | ((i11 & 7168) == 2048);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            String lowerCase = null;
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new LNd998w(sprintLottieParams, function1, gU39HcgELbhX59K, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            CWlPQz9u.osx7Pl0E(fValueOf, boolValueOf, (Function2) objSgXstV, sFMiYaMK94T, 0);
            String fit = sprintLottieParams.getFit();
            if (fit != null) {
                lowerCase = fit.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            }
            if (lowerCase != null) {
                switch (lowerCase) {
                    case "fit_height":
                        lx1jIIvfTYNl = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eLbhX59K();
                        break;
                    case "fitwidth":
                        lx1jIIvfTYNl = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.zDWsfFRp();
                        break;
                    case "fill":
                        lx1jIIvfTYNl = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.aXYSYCVY();
                        break;
                    case "cover":
                        lx1jIIvfTYNl = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eszJ2B0a();
                        break;
                    case "fit_width":
                        lx1jIIvfTYNl = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.zDWsfFRp();
                        break;
                    case "fitheight":
                        lx1jIIvfTYNl = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eLbhX59K();
                        break;
                    default:
                        lx1jIIvfTYNl = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl();
                        break;
                }
            } else {
                lx1jIIvfTYNl = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl();
            }
            androidx.compose.ui.layout.Lx1jI lx1jI = lx1jIIvfTYNl;
            sFMiYaMK94T.rJCQt16(373791461);
            boolean zMTWLV2 = sFMiYaMK94T.mTWLV(gU39HcgELbhX59K);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zMTWLV2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = new Function0() { // from class: com.paytm.sprint.motion.N1vNRFSd
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Float.valueOf(W7Cnq5.uTIfLNK0(gU39HcgELbhX59K));
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            com.airbnb.lottie.compose.N1vNRFSd.aXYSYCVY(hicDZW, (Function0) objSgXstV2, jqavh2, false, false, false, null, false, null, null, lx1jI, false, false, null, null, false, sFMiYaMK94T, i12 | ((i11 << 6) & 896), 0, 64504);
            sFMiYa2 = sFMiYaMK94T;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.sprint.motion.XbU7b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return W7Cnq5.uYRSwDm(this.njNibPNp, jqavh, hicDZW, sprintLottieParams, function1, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void yxejkub(final androidx.compose.ui.JQAVH jqavh, final SprintLottieParams sprintLottieParams, final Function1 function1, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        FjjWA4N fjjWA4N;
        int i12;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1489780840);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(jqavh) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? sFMiYaMK94T.mTWLV(sprintLottieParams) : sFMiYaMK94T.aNB31q(sprintLottieParams) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function1) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(this) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        int i13 = i11;
        if ((i13 & 1171) == 1170 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1489780840, i13, -1, "com.paytm.sprint.motion.LottieDefaultDelegate.RemoteLottieAnimation (LottieDefaultDelegate.kt:156)");
            }
            Object src = sprintLottieParams.getSrc();
            sFMiYaMK94T.rJCQt16(-1748858792);
            boolean zMTWLV = sFMiYaMK94T.mTWLV(src);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = Long.valueOf(SystemClock.uptimeMillis());
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            long jLongValue = ((Number) objSgXstV).longValue();
            sFMiYaMK94T.uYRSwDm();
            Object src2 = sprintLottieParams.getSrc();
            sFMiYaMK94T.rJCQt16(-1748855987);
            boolean zMTWLV2 = sFMiYaMK94T.mTWLV(src2);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zMTWLV2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = AWBQ0Hz.ivfTYNl(sprintLottieParams.getSrc(), null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            FjjWA4N fjjWA4N2 = (FjjWA4N) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            Object src3 = sprintLottieParams.getSrc();
            sFMiYaMK94T.rJCQt16(-1748853427);
            boolean zMTWLV3 = sFMiYaMK94T.mTWLV(src3);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (zMTWLV3 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV3 = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            FjjWA4N fjjWA4N3 = (FjjWA4N) objSgXstV3;
            sFMiYaMK94T.uYRSwDm();
            String src4 = sprintLottieParams.getSrc();
            String strMTWLV = mTWLV(fjjWA4N2);
            sFMiYaMK94T.rJCQt16(-1748847485);
            boolean zMTWLV4 = sFMiYaMK94T.mTWLV(fjjWA4N3) | sFMiYaMK94T.mTWLV(fjjWA4N2) | sFMiYaMK94T.bsO5Vo(jLongValue) | ((i13 & 112) == 32 || ((i13 & 64) != 0 && sFMiYaMK94T.aNB31q(sprintLottieParams))) | ((i13 & 896) == 256);
            Object objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (zMTWLV4 || objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                fjjWA4N = fjjWA4N3;
                i12 = 0;
                Object n1vNRFSd = new N1vNRFSd(sprintLottieParams, function1, fjjWA4N, jLongValue, fjjWA4N2, null);
                sFMiYaMK94T.z3luKc(n1vNRFSd);
                objSgXstV4 = n1vNRFSd;
            } else {
                fjjWA4N = fjjWA4N3;
                i12 = 0;
            }
            sFMiYaMK94T.uYRSwDm();
            CWlPQz9u.osx7Pl0E(src4, strMTWLV, (Function2) objSgXstV4, sFMiYaMK94T, i12);
            int i14 = i13 << 3;
            sFMiYa2 = sFMiYaMK94T;
            qLLw0g(jqavh, jAM6dcNA(fjjWA4N), sprintLottieParams, function1, sFMiYa2, (i13 & 14) | (SprintLottieParams.$stable << 6) | (i14 & 896) | (i14 & 7168) | (i14 & 57344));
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.sprint.motion.AAnYcst
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return W7Cnq5.oyaOvpOs(this.njNibPNp, jqavh, sprintLottieParams, function1, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
