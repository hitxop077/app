package androidx.privacysandbox.ads.adservices.java.measurement;

import android.content.Context;
import android.net.Uri;
import android.view.InputEvent;
import kh5243.N1vNRFSd;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import x5f8mmu.SFMiYa;
import x5f8mmu.U080F;
import x5f8mmu.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MY3jR {
    public static final AAnYcst eszJ2B0a = new AAnYcst(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MY3jR eszJ2B0a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            SFMiYa sFMiYaEszJ2B0a = SFMiYa.eszJ2B0a.eszJ2B0a(context);
            if (sFMiYaEszJ2B0a != null) {
                return new C0675MY3jR(sFMiYaEszJ2B0a);
            }
            return null;
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: renamed from: androidx.privacysandbox.ads.adservices.java.measurement.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0675MY3jR extends MY3jR {
        public final SFMiYa aXYSYCVY;

        /* JADX INFO: renamed from: androidx.privacysandbox.ads.adservices.java.measurement.MY3jR$MY3jR$AAnYcst */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            int label;

            public AAnYcst(Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return C0675MY3jR.this.new AAnYcst(continuation);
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
                SFMiYa sFMiYa = C0675MY3jR.this.aXYSYCVY;
                this.label = 1;
                Object objAXYSYCVY = sFMiYa.aXYSYCVY(this);
                return objAXYSYCVY == coroutine_suspended ? coroutine_suspended : objAXYSYCVY;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Integer> continuation) {
                return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: androidx.privacysandbox.ads.adservices.java.measurement.MY3jR$MY3jR$LNd998w */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w extends SuspendLambda implements Function2 {
            final /* synthetic */ Uri $trigger;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LNd998w(Uri uri, Continuation<? super LNd998w> continuation) {
                super(2, continuation);
                this.$trigger = uri;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return C0675MY3jR.this.new LNd998w(this.$trigger, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    SFMiYa sFMiYa = C0675MY3jR.this.aXYSYCVY;
                    Uri uri = this.$trigger;
                    this.label = 1;
                    if (sFMiYa.zDWsfFRp(uri, this) == coroutine_suspended) {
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
                return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: androidx.privacysandbox.ads.adservices.java.measurement.MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0676MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ x5f8mmu.MY3jR $deletionRequest;
            int label;

            public C0676MY3jR(x5f8mmu.MY3jR mY3jR, Continuation<? super C0676MY3jR> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return C0675MY3jR.this.new C0676MY3jR(null, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    SFMiYa sFMiYa = C0675MY3jR.this.aXYSYCVY;
                    this.label = 1;
                    if (sFMiYa.eszJ2B0a(null, this) == coroutine_suspended) {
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
                return ((C0676MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: androidx.privacysandbox.ads.adservices.java.measurement.MY3jR$MY3jR$N1vNRFSd */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class N1vNRFSd extends SuspendLambda implements Function2 {
            final /* synthetic */ U080F $request;
            int label;

            public N1vNRFSd(U080F u080f, Continuation<? super N1vNRFSd> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return C0675MY3jR.this.new N1vNRFSd(null, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    SFMiYa sFMiYa = C0675MY3jR.this.aXYSYCVY;
                    this.label = 1;
                    if (sFMiYa.ivfTYNl(null, this) == coroutine_suspended) {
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
                return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: androidx.privacysandbox.ads.adservices.java.measurement.MY3jR$MY3jR$RFQ3AA8 */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
            final /* synthetic */ Uri $attributionSource;
            final /* synthetic */ InputEvent $inputEvent;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RFQ3AA8(Uri uri, InputEvent inputEvent, Continuation<? super RFQ3AA8> continuation) {
                super(2, continuation);
                this.$attributionSource = uri;
                this.$inputEvent = inputEvent;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return C0675MY3jR.this.new RFQ3AA8(this.$attributionSource, this.$inputEvent, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    SFMiYa sFMiYa = C0675MY3jR.this.aXYSYCVY;
                    Uri uri = this.$attributionSource;
                    InputEvent inputEvent = this.$inputEvent;
                    this.label = 1;
                    if (sFMiYa.eLbhX59K(uri, inputEvent, this) == coroutine_suspended) {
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
                return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: androidx.privacysandbox.ads.adservices.java.measurement.MY3jR$MY3jR$XbU7b */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class XbU7b extends SuspendLambda implements Function2 {
            final /* synthetic */ VI3TfJlk $request;
            int label;

            public XbU7b(VI3TfJlk vI3TfJlk, Continuation<? super XbU7b> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return C0675MY3jR.this.new XbU7b(null, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    SFMiYa sFMiYa = C0675MY3jR.this.aXYSYCVY;
                    this.label = 1;
                    if (sFMiYa.osx7Pl0E(null, this) == coroutine_suspended) {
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
                return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public C0675MY3jR(SFMiYa mMeasurementManager) {
            Intrinsics.checkNotNullParameter(mMeasurementManager, "mMeasurementManager");
            this.aXYSYCVY = mMeasurementManager;
        }

        @Override // androidx.privacysandbox.ads.adservices.java.measurement.MY3jR
        public kh5243.N1vNRFSd aXYSYCVY() {
            return androidx.privacysandbox.ads.adservices.java.internal.AAnYcst.eLbhX59K(Lx1jI.aXYSYCVY(YcaGN.eszJ2B0a(Q5YIo.eszJ2B0a()), null, null, new AAnYcst(null), 3, null), null, 1, null);
        }

        public kh5243.N1vNRFSd dUI84(U080F request) {
            Intrinsics.checkNotNullParameter(request, "request");
            return androidx.privacysandbox.ads.adservices.java.internal.AAnYcst.eLbhX59K(Lx1jI.aXYSYCVY(YcaGN.eszJ2B0a(Q5YIo.eszJ2B0a()), null, null, new N1vNRFSd(request, null), 3, null), null, 1, null);
        }

        @Override // androidx.privacysandbox.ads.adservices.java.measurement.MY3jR
        public kh5243.N1vNRFSd eLbhX59K(Uri trigger) {
            Intrinsics.checkNotNullParameter(trigger, "trigger");
            return androidx.privacysandbox.ads.adservices.java.internal.AAnYcst.eLbhX59K(Lx1jI.aXYSYCVY(YcaGN.eszJ2B0a(Q5YIo.eszJ2B0a()), null, null, new LNd998w(trigger, null), 3, null), null, 1, null);
        }

        public kh5243.N1vNRFSd ivfTYNl(x5f8mmu.MY3jR deletionRequest) {
            Intrinsics.checkNotNullParameter(deletionRequest, "deletionRequest");
            return androidx.privacysandbox.ads.adservices.java.internal.AAnYcst.eLbhX59K(Lx1jI.aXYSYCVY(YcaGN.eszJ2B0a(Q5YIo.eszJ2B0a()), null, null, new C0676MY3jR(deletionRequest, null), 3, null), null, 1, null);
        }

        public kh5243.N1vNRFSd oZ7qYn(VI3TfJlk request) {
            Intrinsics.checkNotNullParameter(request, "request");
            return androidx.privacysandbox.ads.adservices.java.internal.AAnYcst.eLbhX59K(Lx1jI.aXYSYCVY(YcaGN.eszJ2B0a(Q5YIo.eszJ2B0a()), null, null, new XbU7b(request, null), 3, null), null, 1, null);
        }

        public kh5243.N1vNRFSd osx7Pl0E(Uri attributionSource, InputEvent inputEvent) {
            Intrinsics.checkNotNullParameter(attributionSource, "attributionSource");
            return androidx.privacysandbox.ads.adservices.java.internal.AAnYcst.eLbhX59K(Lx1jI.aXYSYCVY(YcaGN.eszJ2B0a(Q5YIo.eszJ2B0a()), null, null, new RFQ3AA8(attributionSource, inputEvent, null), 3, null), null, 1, null);
        }
    }

    public static final MY3jR eszJ2B0a(Context context) {
        return eszJ2B0a.eszJ2B0a(context);
    }

    public abstract N1vNRFSd aXYSYCVY();

    public abstract N1vNRFSd eLbhX59K(Uri uri);
}
