package com.paytm.android.chat.managers.connectivity;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import androidx.lifecycle.VI3TfJlk;
import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
import com.paytm.android.chat.usecase.channel.Gyx10a;
import com.paytm.android.chat.usecase.channel.QChIE25g;
import com.paytm.android.chat.usecase.channel.UvR31Td;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.NetworkCustomError;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.channels.JmXmcSi;
import kotlinx.coroutines.channels.O5Z56VT6;
import kotlinx.coroutines.flow.AliKj1I;
import kotlinx.coroutines.flow.Jg4Z0Io9;
import kotlinx.coroutines.flow.RNKsLmd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class LNd998w implements com.paytm.android.chat.managers.connectivity.HicDZW {
    public final S2.MY3jR aXYSYCVY;
    public final com.paytm.android.chat.utils.coroutine.MY3jR bsO5Vo;
    public final UvR31Td dUI84;
    public final Context eLbhX59K;
    public final com.paytm.android.chat.data.repository.RFQ3AA8 eszJ2B0a;
    public final com.paytm.android.chat.AAnYcst ivfTYNl;
    public final AliKj1I jAM6dcNA;
    public final QLaNltKD mTWLV;
    public final long n84TFkA9;
    public final Gyx10a oZ7qYn;
    public final com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR osx7Pl0E;
    public final kotlinx.coroutines.flow.HicDZW oyaOvpOs;
    public final p644v3.MY3jR q1ORKN;
    public final com.paytm.android.chat.usecase.messaging.MY3jR qLLw0g;
    public final AliKj1I rJCQt16;
    public final com.paytm.android.chat.usecase.channel.VVpVRy rjljd6i;
    public IDClkQ0 rtsRj;
    public final p126e3.LNd998w uTIfLNK0;
    public final CPCLoginListener uYRSwDm;
    public final com.paytm.android.chat.managers.connectivity.JQAVH yxejkub;
    public final R2.N1vNRFSd zDWsfFRp;
    public final UjGBKKw zPJpxWz;
    public static final XbU7b sMxPLer = new XbU7b(null);
    public static final int c1pvtY = 8;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.paytm.android.chat.managers.connectivity.LNd998w$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0970AAnYcst implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ LNd998w njNibPNp;

            public C0970AAnYcst(LNd998w lNd998w) {
                this.njNibPNp = lNd998w;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(com.paytm.android.chat.managers.connectivity.SFMiYa sFMiYa, Continuation continuation) {
                Objects.toString(sFMiYa);
                Object objEmit = this.njNibPNp.jAM6dcNA.emit(sFMiYa, continuation);
                return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function3 {
            /* synthetic */ Object L$0;
            int label;

            public MY3jR(Continuation<? super MY3jR> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Throwable th2, Continuation<? super Unit> continuation) {
                MY3jR mY3jR = new MY3jR(continuation);
                mY3jR.L$0 = th2;
                return mY3jR.invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 implements kotlinx.coroutines.flow.HicDZW {
            public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;
            public final /* synthetic */ LNd998w vo5p9AUA;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;
                public final /* synthetic */ LNd998w vo5p9AUA;

                /* JADX INFO: renamed from: com.paytm.android.chat.managers.connectivity.LNd998w$AAnYcst$RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: loaded from: classes9.dex */
                public static final class C0971MY3jR extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public C0971MY3jR(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return MY3jR.this.emit(null, this);
                    }
                }

                public MY3jR(kotlinx.coroutines.flow.JQAVH jqavh, LNd998w lNd998w) {
                    this.njNibPNp = jqavh;
                    this.vo5p9AUA = lNd998w;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.JQAVH
                public final Object emit(Object obj, Continuation continuation) {
                    C0971MY3jR c0971MY3jR;
                    if (continuation instanceof C0971MY3jR) {
                        c0971MY3jR = (C0971MY3jR) continuation;
                        int i10 = c0971MY3jR.label;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c0971MY3jR.label = i10 - Integer.MIN_VALUE;
                        } else {
                            c0971MY3jR = new C0971MY3jR(continuation);
                        }
                    } else {
                        c0971MY3jR = new C0971MY3jR(continuation);
                    }
                    Object obj2 = c0971MY3jR.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i11 = c0971MY3jR.label;
                    if (i11 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                        p702x3.MY3jR mY3jR = (p702x3.MY3jR) obj;
                        Objects.toString(mY3jR);
                        com.paytm.android.chat.managers.connectivity.SFMiYa sFMiYaSVizei = this.vo5p9AUA.sVizei(mY3jR);
                        c0971MY3jR.label = 1;
                        if (jqavh.emit(sFMiYaSVizei, c0971MY3jR) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            public RFQ3AA8(kotlinx.coroutines.flow.HicDZW hicDZW, LNd998w lNd998w) {
                this.njNibPNp = hicDZW;
                this.vo5p9AUA = lNd998w;
            }

            @Override // kotlinx.coroutines.flow.HicDZW
            public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
                Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh, this.vo5p9AUA), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LNd998w.this.new AAnYcst(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWDUI84 = kotlinx.coroutines.flow.Lx1jI.dUI84(Jg4Z0Io9.osx7Pl0E(kotlinx.coroutines.flow.Lx1jI.sVizei(LNd998w.this.d3penA(), new RFQ3AA8(LNd998w.this.q1ORKN.ivfTYNl(), LNd998w.this)), 0L, null, 3, null), new MY3jR(null));
                C0970AAnYcst c0970AAnYcst = new C0970AAnYcst(LNd998w.this);
                this.label = 1;
                if (hicDZWDUI84.collect(c0970AAnYcst, this) == coroutine_suspended) {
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
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class Bv3FS extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public Bv3FS(Continuation<? super Bv3FS> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LNd998w.this.sgXstV(false, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static final class GU39Hcg extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public GU39Hcg(Continuation<? super GU39Hcg> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LNd998w.this.gA0EO(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ LNd998w this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(LNd998w lNd998w, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = lNd998w;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.this$0, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                try {
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        LNd998w lNd998w = this.this$0;
                        Result.Companion companion = Result.INSTANCE;
                        p644v3.MY3jR mY3jR = lNd998w.q1ORKN;
                        this.label = 1;
                        if (mY3jR.osx7Pl0E(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    Result.m429constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m429constructorimpl(ResultKt.createFailure(th2));
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public HicDZW(Continuation<? super HicDZW> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            HicDZW hicDZW = LNd998w.this.new HicDZW(continuation);
            hicDZW.L$0 = obj;
            return hicDZW;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.Lx1jI.zDWsfFRp((QLaNltKD) this.L$0, null, null, new MY3jR(LNd998w.this, null), 3, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        int label;

        public JQAVH(Continuation<? super JQAVH> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LNd998w.this.new JQAVH(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x001e  */
        /* JADX WARN: Code duplicated, block: B:14:0x0029  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x003b -> B:11:0x001e). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L1b
            Lf:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L17:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L29
            L1b:
                kotlin.ResultKt.throwOnFailure(r7)
            L1e:
                com.paytm.android.chat.managers.connectivity.LNd998w r7 = com.paytm.android.chat.managers.connectivity.LNd998w.this
                r6.label = r3
                java.lang.Object r7 = com.paytm.android.chat.managers.connectivity.LNd998w.eImdmIyv(r7, r6)
                if (r7 != r0) goto L29
                goto L3d
            L29:
                java.util.concurrent.TimeUnit r7 = java.util.concurrent.TimeUnit.SECONDS
                com.paytm.android.chat.managers.connectivity.LNd998w r1 = com.paytm.android.chat.managers.connectivity.LNd998w.this
                long r4 = com.paytm.android.chat.managers.connectivity.LNd998w.bsO5Vo(r1)
                long r4 = r7.toMillis(r4)
                r6.label = r2
                java.lang.Object r7 = kotlinx.coroutines.VX4rr.aXYSYCVY(r4, r6)
                if (r7 != r0) goto L1e
            L3d:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.managers.connectivity.LNd998w.JQAVH.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((JQAVH) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.chat.managers.connectivity.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static final class C0972LNd998w extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.paytm.android.chat.managers.connectivity.LNd998w$LNd998w$AAnYcst */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ LNd998w njNibPNp;

            public AAnYcst(LNd998w lNd998w) {
                this.njNibPNp = lNd998w;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(com.paytm.android.chat.managers.connectivity.SFMiYa sFMiYa, Continuation continuation) {
                this.njNibPNp.f4bPf();
                Objects.toString(sFMiYa);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.paytm.android.chat.managers.connectivity.LNd998w$LNd998w$MY3jR */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function3 {
            /* synthetic */ Object L$0;
            int label;

            public MY3jR(Continuation<? super MY3jR> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Throwable th2, Continuation<? super Unit> continuation) {
                MY3jR mY3jR = new MY3jR(continuation);
                mY3jR.L$0 = th2;
                return mY3jR.invokeSuspend(Unit.INSTANCE);
            }
        }

        public C0972LNd998w(Continuation<? super C0972LNd998w> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LNd998w.this.new C0972LNd998w(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWDUI84 = kotlinx.coroutines.flow.Lx1jI.dUI84(Jg4Z0Io9.osx7Pl0E(kotlinx.coroutines.flow.U080F.aXYSYCVY(LNd998w.this.jAM6dcNA, 0, kotlinx.coroutines.channels.MY3jR.DROP_OLDEST, 1, null), 0L, null, 3, null), new MY3jR(null));
                AAnYcst aAnYcst = new AAnYcst(LNd998w.this);
                this.label = 1;
                if (hicDZWDUI84.collect(aAnYcst, this) == coroutine_suspended) {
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
            return ((C0972LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static final class Lx1jI extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends ConnectivityManager.NetworkCallback {
            public final /* synthetic */ JmXmcSi eszJ2B0a;

            public MY3jR(JmXmcSi jmXmcSi) {
                this.eszJ2B0a = jmXmcSi;
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) {
                Intrinsics.checkNotNullParameter(network, "network");
                super.onAvailable(network);
                this.eszJ2B0a.eLbhX59K(com.paytm.android.chat.managers.connectivity.SFMiYa.N1vNRFSd.eszJ2B0a);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(Network network) {
                Intrinsics.checkNotNullParameter(network, "network");
                super.onLost(network);
                this.eszJ2B0a.eLbhX59K(com.paytm.android.chat.managers.connectivity.SFMiYa.XbU7b.eszJ2B0a);
            }
        }

        public Lx1jI(Continuation<? super Lx1jI> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(ConnectivityManager connectivityManager, MY3jR mY3jR) {
            if (connectivityManager != null) {
                connectivityManager.unregisterNetworkCallback(mY3jR);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Lx1jI lx1jI = LNd998w.this.new Lx1jI(continuation);
            lx1jI.L$0 = obj;
            return lx1jI;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                JmXmcSi jmXmcSi = (JmXmcSi) this.L$0;
                Object systemService = LNd998w.this.eLbhX59K.getSystemService("connectivity");
                final ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
                if (connectivityManager == null) {
                    YcaGN.ivfTYNl(jmXmcSi, "Couldn't get ConnectivityManager", null, 2, null);
                }
                final MY3jR mY3jR = new MY3jR(jmXmcSi);
                if (connectivityManager != null) {
                    connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().build(), mY3jR);
                }
                Function0 function0 = new Function0() { // from class: com.paytm.android.chat.managers.connectivity.N1vNRFSd
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LNd998w.Lx1jI.invokeSuspend$lambda$0(connectivityManager, mY3jR);
                    }
                };
                this.label = 1;
                if (O5Z56VT6.aXYSYCVY(jmXmcSi, function0, this) == coroutine_suspended) {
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
        public final Object invoke(JmXmcSi jmXmcSi, Continuation<? super Unit> continuation) {
            return ((Lx1jI) create(jmXmcSi, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.paytm.android.chat.managers.connectivity.LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0973MY3jR extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ LNd998w this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0973MY3jR(LNd998w lNd998w, Continuation<? super C0973MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = lNd998w;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0973MY3jR c0973MY3jR = new C0973MY3jR(this.this$0, continuation);
                c0973MY3jR.L$0 = obj;
                return c0973MY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(VI3TfJlk.MY3jR mY3jR, Continuation<? super Unit> continuation) {
                return ((C0973MY3jR) create(mY3jR, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                VI3TfJlk.MY3jR mY3jR = (VI3TfJlk.MY3jR) this.L$0;
                Objects.toString(mY3jR);
                if (mY3jR == VI3TfJlk.MY3jR.ON_RESUME) {
                    this.this$0.z3luKc();
                }
                if (mY3jR == VI3TfJlk.MY3jR.ON_STOP) {
                    this.this$0.fIz14cTt();
                }
                return Unit.INSTANCE;
            }
        }

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LNd998w.this.new MY3jR(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZW = LNd998w.this.oyaOvpOs;
                C0973MY3jR c0973MY3jR = new C0973MY3jR(LNd998w.this, null);
                this.label = 1;
                if (kotlinx.coroutines.flow.Lx1jI.qLLw0g(hicDZW, c0973MY3jR, this) == coroutine_suspended) {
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

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements kotlinx.coroutines.flow.HicDZW {
            public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;

                /* JADX INFO: renamed from: com.paytm.android.chat.managers.connectivity.LNd998w$N1vNRFSd$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
                public static final class C0974MY3jR extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public C0974MY3jR(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return MY3jR.this.emit(null, this);
                    }
                }

                public MY3jR(kotlinx.coroutines.flow.JQAVH jqavh) {
                    this.njNibPNp = jqavh;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.JQAVH
                public final Object emit(Object obj, Continuation continuation) {
                    C0974MY3jR c0974MY3jR;
                    if (continuation instanceof C0974MY3jR) {
                        c0974MY3jR = (C0974MY3jR) continuation;
                        int i10 = c0974MY3jR.label;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c0974MY3jR.label = i10 - Integer.MIN_VALUE;
                        } else {
                            c0974MY3jR = new C0974MY3jR(continuation);
                        }
                    } else {
                        c0974MY3jR = new C0974MY3jR(continuation);
                    }
                    Object obj2 = c0974MY3jR.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i11 = c0974MY3jR.label;
                    if (i11 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                        QChIE25g qChIE25g = (QChIE25g) obj;
                        if (!qChIE25g.rjljd6i() && qChIE25g.zDWsfFRp() && qChIE25g.eLbhX59K()) {
                            c0974MY3jR.label = 1;
                            if (jqavh.emit(obj, c0974MY3jR) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            public AAnYcst(kotlinx.coroutines.flow.HicDZW hicDZW) {
                this.njNibPNp = hicDZW;
            }

            @Override // kotlinx.coroutines.flow.HicDZW
            public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
                Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ LNd998w njNibPNp;

            public MY3jR(LNd998w lNd998w) {
                this.njNibPNp = lNd998w;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(QChIE25g qChIE25g, Continuation continuation) {
                Set setAXYSYCVY = this.njNibPNp.oZ7qYn.aXYSYCVY();
                if (setAXYSYCVY.isEmpty()) {
                    return Unit.INSTANCE;
                }
                Object objEszJ2B0a = this.njNibPNp.rjljd6i.eszJ2B0a(CollectionsKt.toList(setAXYSYCVY), continuation);
                return objEszJ2B0a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEszJ2B0a : Unit.INSTANCE;
            }
        }

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LNd998w.this.new N1vNRFSd(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                AAnYcst aAnYcst = new AAnYcst(LNd998w.this.dUI84.aXYSYCVY());
                MY3jR mY3jR = new MY3jR(LNd998w.this);
                this.label = 1;
                if (aAnYcst.collect(mY3jR, this) == coroutine_suspended) {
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

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function3 {
            /* synthetic */ Object L$0;
            int label;

            public AAnYcst(Continuation<? super AAnYcst> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Throwable th2, Continuation<? super Unit> continuation) {
                AAnYcst aAnYcst = new AAnYcst(continuation);
                aAnYcst.L$0 = th2;
                return aAnYcst.invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ QLaNltKD $$this$launch;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ LNd998w this$0;

            /* JADX INFO: renamed from: com.paytm.android.chat.managers.connectivity.LNd998w$RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0975MY3jR extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ LNd998w this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0975MY3jR(LNd998w lNd998w, Continuation<? super C0975MY3jR> continuation) {
                    super(2, continuation);
                    this.this$0 = lNd998w;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0975MY3jR(this.this$0, continuation);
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
                    LNd998w lNd998w = this.this$0;
                    this.label = 1;
                    Object objJdF33N = lNd998w.jdF33N(this);
                    return objJdF33N == coroutine_suspended ? coroutine_suspended : objJdF33N;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super com.paytm.android.chat.managers.connectivity.W7Cnq5> continuation) {
                    return ((C0975MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(QLaNltKD qLaNltKD, LNd998w lNd998w, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$$this$launch = qLaNltKD;
                this.this$0 = lNd998w;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.$$this$launch, this.this$0, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(com.paytm.android.chat.managers.connectivity.GU39Hcg gU39Hcg, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(gU39Hcg, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code restructure failed: missing block: B:26:0x0074, code lost:
            
                if (r1.emit((com.paytm.android.chat.managers.connectivity.W7Cnq5) r9, r8) == r0) goto L27;
             */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v1 */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                /*
                    r8 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r8.label
                    r2 = 0
                    r3 = 2
                    r4 = 1
                    if (r1 == 0) goto L25
                    if (r1 == r4) goto L1b
                    if (r1 != r3) goto L13
                    kotlin.ResultKt.throwOnFailure(r9)
                    goto L77
                L13:
                    java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r9.<init>(r0)
                    throw r9
                L1b:
                    java.lang.Object r1 = r8.L$0
                    com.paytm.android.chat.managers.connectivity.GU39Hcg r1 = (com.paytm.android.chat.managers.connectivity.GU39Hcg) r1
                    kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L23
                    goto L4c
                L23:
                    r9 = move-exception
                    goto L53
                L25:
                    kotlin.ResultKt.throwOnFailure(r9)
                    java.lang.Object r9 = r8.L$0
                    r1 = r9
                    com.paytm.android.chat.managers.connectivity.GU39Hcg r1 = (com.paytm.android.chat.managers.connectivity.GU39Hcg) r1
                    r1.aXYSYCVY()
                    com.paytm.android.chat.managers.connectivity.LNd998w r9 = r8.this$0
                    kotlin.Result$Companion r5 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L23
                    java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.SECONDS     // Catch: java.lang.Throwable -> L23
                    r6 = 10
                    long r5 = r5.toMillis(r6)     // Catch: java.lang.Throwable -> L23
                    com.paytm.android.chat.managers.connectivity.LNd998w$RFQ3AA8$MY3jR$MY3jR r7 = new com.paytm.android.chat.managers.connectivity.LNd998w$RFQ3AA8$MY3jR$MY3jR     // Catch: java.lang.Throwable -> L23
                    r7.<init>(r9, r2)     // Catch: java.lang.Throwable -> L23
                    r8.L$0 = r1     // Catch: java.lang.Throwable -> L23
                    r8.label = r4     // Catch: java.lang.Throwable -> L23
                    java.lang.Object r9 = kotlinx.coroutines.PxxW8Q1.eLbhX59K(r5, r7, r8)     // Catch: java.lang.Throwable -> L23
                    if (r9 != r0) goto L4c
                    goto L76
                L4c:
                    com.paytm.android.chat.managers.connectivity.W7Cnq5 r9 = (com.paytm.android.chat.managers.connectivity.W7Cnq5) r9     // Catch: java.lang.Throwable -> L23
                    java.lang.Object r9 = kotlin.Result.m429constructorimpl(r9)     // Catch: java.lang.Throwable -> L23
                    goto L5d
                L53:
                    kotlin.Result$Companion r4 = kotlin.Result.INSTANCE
                    java.lang.Object r9 = kotlin.ResultKt.createFailure(r9)
                    java.lang.Object r9 = kotlin.Result.m429constructorimpl(r9)
                L5d:
                    java.lang.Throwable r4 = kotlin.Result.m432exceptionOrNullimpl(r9)
                    if (r4 != 0) goto L64
                    goto L66
                L64:
                    com.paytm.android.chat.managers.connectivity.W7Cnq5$AAnYcst r9 = com.paytm.android.chat.managers.connectivity.W7Cnq5.AAnYcst.eszJ2B0a
                L66:
                    com.paytm.android.chat.managers.connectivity.W7Cnq5 r9 = (com.paytm.android.chat.managers.connectivity.W7Cnq5) r9
                    kotlinx.coroutines.flow.AliKj1I r1 = r1.eszJ2B0a()
                    r8.L$0 = r2
                    r8.label = r3
                    java.lang.Object r9 = r1.emit(r9, r8)
                    if (r9 != r0) goto L77
                L76:
                    return r0
                L77:
                    kotlin.Unit r9 = kotlin.Unit.INSTANCE
                    return r9
                */
                throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.managers.connectivity.LNd998w.RFQ3AA8.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX INFO: renamed from: com.paytm.android.chat.managers.connectivity.LNd998w$RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0976RFQ3AA8 implements kotlinx.coroutines.flow.JQAVH {
            public static final C0976RFQ3AA8 njNibPNp = new C0976RFQ3AA8();

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(com.paytm.android.chat.managers.connectivity.GU39Hcg gU39Hcg, Continuation continuation) {
                gU39Hcg.aXYSYCVY();
                return Unit.INSTANCE;
            }
        }

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            RFQ3AA8 rfq3aa8 = LNd998w.this.new RFQ3AA8(continuation);
            rfq3aa8.L$0 = obj;
            return rfq3aa8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWDUI84 = kotlinx.coroutines.flow.Lx1jI.dUI84(Jg4Z0Io9.osx7Pl0E(kotlinx.coroutines.flow.Lx1jI.rrOpSI(kotlinx.coroutines.flow.U080F.aXYSYCVY(LNd998w.this.rJCQt16, 0, null, 3, null), new MY3jR((QLaNltKD) this.L$0, LNd998w.this, null)), 0L, null, 3, null), new AAnYcst(null));
                C0976RFQ3AA8 c0976rfq3aa8 = C0976RFQ3AA8.njNibPNp;
                this.label = 1;
                if (hicDZWDUI84.collect(c0976rfq3aa8, this) == coroutine_suspended) {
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

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static final class VVpVRy extends SuspendLambda implements Function2 {
        final /* synthetic */ String $source;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ String $source;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(String str, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.$source = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AAnYcst aAnYcst = new AAnYcst(this.$source, continuation);
                aAnYcst.L$0 = obj;
                return aAnYcst;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(com.paytm.android.chat.managers.connectivity.W7Cnq5 w7Cnq5, Continuation<? super Unit> continuation) {
                return ((AAnYcst) create(w7Cnq5, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Objects.toString((com.paytm.android.chat.managers.connectivity.W7Cnq5) this.L$0);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ AliKj1I $responsePublisher;
            final /* synthetic */ String $source;
            int label;
            final /* synthetic */ LNd998w this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(LNd998w lNd998w, String str, AliKj1I aliKj1I, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = lNd998w;
                this.$source = str;
                this.$responsePublisher = aliKj1I;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$source, this.$responsePublisher, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    AliKj1I aliKj1I = this.this$0.rJCQt16;
                    com.paytm.android.chat.managers.connectivity.GU39Hcg gU39Hcg = new com.paytm.android.chat.managers.connectivity.GU39Hcg(this.$source, this.$responsePublisher);
                    this.label = 1;
                    if (aliKj1I.emit(gU39Hcg, this) == coroutine_suspended) {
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
            public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends SuspendLambda implements Function3 {
            final /* synthetic */ String $source;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RFQ3AA8(String str, Continuation<? super RFQ3AA8> continuation) {
                super(3, continuation);
                this.$source = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Objects.toString((Throwable) this.L$0);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Throwable th2, Continuation<? super Unit> continuation) {
                RFQ3AA8 rfq3aa8 = new RFQ3AA8(this.$source, continuation);
                rfq3aa8.L$0 = th2;
                return rfq3aa8.invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VVpVRy(String str, Continuation<? super VVpVRy> continuation) {
            super(2, continuation);
            this.$source = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LNd998w.this.new VVpVRy(this.$source, continuation);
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
            AliKj1I aliKj1IAXYSYCVY = RNKsLmd.aXYSYCVY(1, 0, null, 6, null);
            kotlinx.coroutines.flow.HicDZW hicDZWSgXstV = kotlinx.coroutines.flow.Lx1jI.sgXstV(kotlinx.coroutines.flow.Lx1jI.dUI84(kotlinx.coroutines.flow.Lx1jI.rrOpSI(kotlinx.coroutines.flow.Lx1jI.yiLiUsMh(aliKj1IAXYSYCVY, new MY3jR(LNd998w.this, this.$source, aliKj1IAXYSYCVY, null)), new AAnYcst(this.$source, null)), new RFQ3AA8(this.$source, null)), LNd998w.this.zPJpxWz);
            this.label = 1;
            Object objMK94T = kotlinx.coroutines.flow.Lx1jI.mK94T(hicDZWSgXstV, this);
            return objMK94T == coroutine_suspended ? coroutine_suspended : objMK94T;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super com.paytm.android.chat.managers.connectivity.W7Cnq5> continuation) {
            return ((VVpVRy) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        int label;

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LNd998w.this.new W7Cnq5(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                LNd998w lNd998w = LNd998w.this;
                this.label = 1;
                obj = lNd998w.gA0EO(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            com.paytm.android.chat.managers.connectivity.SFMiYa sFMiYa = (com.paytm.android.chat.managers.connectivity.SFMiYa) obj;
            if (sFMiYa instanceof com.paytm.android.chat.managers.connectivity.SFMiYa.MY3jR) {
                return com.paytm.android.chat.managers.connectivity.W7Cnq5.MY3jR.eszJ2B0a;
            }
            return sFMiYa instanceof com.paytm.android.chat.managers.connectivity.SFMiYa.AAnYcst ? com.paytm.android.chat.managers.connectivity.W7Cnq5.MY3jR.eszJ2B0a : com.paytm.android.chat.managers.connectivity.W7Cnq5.AAnYcst.eszJ2B0a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super com.paytm.android.chat.managers.connectivity.W7Cnq5> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static final class XbU7b {
        public /* synthetic */ XbU7b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public XbU7b() {
        }
    }

    public LNd998w(com.paytm.android.chat.data.repository.RFQ3AA8 repository, S2.MY3jR sessionManager, Context context, R2.N1vNRFSd analyticsManager, com.paytm.android.chat.data.MY3jR configStore, com.paytm.android.chat.AAnYcst chatCommunicator, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR sharedPrefs, UvR31Td refreshChannelUseCase, Gyx10a pinUnPinUseCase, com.paytm.android.chat.usecase.channel.VVpVRy pinRemoteChannelsInBulkUseCase, UjGBKKw ioDispatcher, com.paytm.android.chat.usecase.messaging.MY3jR daakRolloutUseCase, p644v3.MY3jR emqx, p126e3.LNd998w utils, CPCLoginListener loginListener, com.paytm.android.chat.managers.connectivity.JQAVH processLifecycleOwner) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(sessionManager, "sessionManager");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(analyticsManager, "analyticsManager");
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        Intrinsics.checkNotNullParameter(chatCommunicator, "chatCommunicator");
        Intrinsics.checkNotNullParameter(sharedPrefs, "sharedPrefs");
        Intrinsics.checkNotNullParameter(refreshChannelUseCase, "refreshChannelUseCase");
        Intrinsics.checkNotNullParameter(pinUnPinUseCase, "pinUnPinUseCase");
        Intrinsics.checkNotNullParameter(pinRemoteChannelsInBulkUseCase, "pinRemoteChannelsInBulkUseCase");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(daakRolloutUseCase, "daakRolloutUseCase");
        Intrinsics.checkNotNullParameter(emqx, "emqx");
        Intrinsics.checkNotNullParameter(utils, "utils");
        Intrinsics.checkNotNullParameter(loginListener, "loginListener");
        Intrinsics.checkNotNullParameter(processLifecycleOwner, "processLifecycleOwner");
        this.eszJ2B0a = repository;
        this.aXYSYCVY = sessionManager;
        this.eLbhX59K = context;
        this.zDWsfFRp = analyticsManager;
        this.ivfTYNl = chatCommunicator;
        this.osx7Pl0E = sharedPrefs;
        this.dUI84 = refreshChannelUseCase;
        this.oZ7qYn = pinUnPinUseCase;
        this.rjljd6i = pinRemoteChannelsInBulkUseCase;
        this.zPJpxWz = ioDispatcher;
        this.qLLw0g = daakRolloutUseCase;
        this.q1ORKN = emqx;
        this.uTIfLNK0 = utils;
        this.uYRSwDm = loginListener;
        this.yxejkub = processLifecycleOwner;
        QLaNltKD qLaNltKDEszJ2B0a = YcaGN.eszJ2B0a(ioDispatcher.plus(new SFMiYa(kotlinx.coroutines.QChIE25g.mK94T)));
        this.mTWLV = qLaNltKDEszJ2B0a;
        this.rJCQt16 = RNKsLmd.aXYSYCVY(1, 0, null, 6, null);
        this.jAM6dcNA = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this.oyaOvpOs = processLifecycleOwner.aXYSYCVY();
        loginListener.eszJ2B0a(new Function0() { // from class: com.paytm.android.chat.managers.connectivity.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LNd998w.rjljd6i(this.njNibPNp);
            }
        });
        kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKDEszJ2B0a, null, null, new MY3jR(null), 3, null);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKDEszJ2B0a, null, null, new AAnYcst(null), 3, null);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKDEszJ2B0a, null, null, new RFQ3AA8(null), 3, null);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKDEszJ2B0a, null, null, new C0972LNd998w(null), 3, null);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKDEszJ2B0a, null, null, new N1vNRFSd(null), 3, null);
        Long lOG3PNj = configStore.oG3PNj();
        this.n84TFkA9 = lOG3PNj != null ? lOG3PNj.longValue() : 5L;
        this.bsO5Vo = new com.paytm.android.chat.utils.coroutine.MY3jR();
    }

    public static final Unit rjljd6i(LNd998w lNd998w) {
        lNd998w.z3luKc();
        return Unit.INSTANCE;
    }

    public static final Unit ydGaB1bU(LNd998w lNd998w) {
        lNd998w.osx7Pl0E.bsO5Vo("last_regist_for_app_ver", lNd998w.ivfTYNl.f4bPf());
        return Unit.INSTANCE;
    }

    public boolean aNB31q() {
        return StringsKt.equals(this.osx7Pl0E.getString("last_regist_for_app_ver", ""), this.ivfTYNl.f4bPf(), true);
    }

    @Override // com.paytm.android.chat.managers.connectivity.HicDZW
    public void aXYSYCVY() {
        fIz14cTt();
    }

    public final long ceTXybVl() {
        return this.q1ORKN.qLLw0g();
    }

    public final kotlinx.coroutines.flow.HicDZW d3penA() {
        return kotlinx.coroutines.flow.U080F.aXYSYCVY(kotlinx.coroutines.flow.Lx1jI.ivfTYNl(new Lx1jI(null)), 0, kotlinx.coroutines.channels.MY3jR.DROP_OLDEST, 1, null);
    }

    @Override // com.paytm.android.chat.managers.connectivity.HicDZW
    public Object eLbhX59K(String str, Continuation continuation) {
        return this.bsO5Vo.osx7Pl0E(new VVpVRy(str, null), continuation);
    }

    public boolean egsKh() {
        return this.uTIfLNK0.aXYSYCVY();
    }

    @Override // com.paytm.android.chat.managers.connectivity.HicDZW
    public boolean eszJ2B0a() {
        return this.uTIfLNK0.eszJ2B0a();
    }

    public final void f4bPf() {
        this.q1ORKN.dUI84();
    }

    public final void fIz14cTt() {
        try {
            IDClkQ0 iDClkQ0 = this.rtsRj;
            if (iDClkQ0 != null) {
                IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
            }
            fk0tr("Looper");
        } catch (Exception unused) {
        }
    }

    public void fk0tr(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.mTWLV, null, null, new HicDZW(null), 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object gA0EO(Continuation continuation) {
        GU39Hcg gU39Hcg;
        LNd998w lNd998w;
        com.paytm.android.chat.managers.connectivity.SFMiYa sFMiYa;
        LNd998w lNd998w2;
        if (continuation instanceof GU39Hcg) {
            gU39Hcg = (GU39Hcg) continuation;
            int i10 = gU39Hcg.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gU39Hcg.label = i10 - Integer.MIN_VALUE;
            } else {
                gU39Hcg = new GU39Hcg(continuation);
            }
        } else {
            gU39Hcg = new GU39Hcg(continuation);
        }
        Object objSgXstV = gU39Hcg.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = gU39Hcg.label;
        if (i11 != 0) {
            if (i11 == 1) {
                lNd998w = (LNd998w) gU39Hcg.L$0;
                ResultKt.throwOnFailure(objSgXstV);
                return lNd998w.sVizei((p702x3.MY3jR) objSgXstV);
            }
            if (i11 == 2) {
                ResultKt.throwOnFailure(objSgXstV);
                sFMiYa = (com.paytm.android.chat.managers.connectivity.SFMiYa) objSgXstV;
                if (sFMiYa instanceof com.paytm.android.chat.managers.connectivity.SFMiYa.GU39Hcg) {
                    return sFMiYa;
                }
                p644v3.MY3jR mY3jR = this.q1ORKN;
                gU39Hcg.L$0 = this;
                gU39Hcg.label = 3;
                objSgXstV = mY3jR.zDWsfFRp(gU39Hcg);
                if (objSgXstV != coroutine_suspended) {
                    lNd998w2 = this;
                }
                return coroutine_suspended;
            }
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            lNd998w2 = (LNd998w) gU39Hcg.L$0;
            ResultKt.throwOnFailure(objSgXstV);
            return lNd998w2.sVizei((p702x3.MY3jR) objSgXstV);
        }
        ResultKt.throwOnFailure(objSgXstV);
        if (!eszJ2B0a()) {
            return com.paytm.android.chat.managers.connectivity.SFMiYa.XbU7b.eszJ2B0a;
        }
        boolean z10 = this.osx7Pl0E.q1ORKN() && aNB31q();
        if (this.q1ORKN.dUI84()) {
            return com.paytm.android.chat.managers.connectivity.SFMiYa.MY3jR.eszJ2B0a;
        }
        if (z10) {
            p644v3.MY3jR mY3jR2 = this.q1ORKN;
            gU39Hcg.L$0 = this;
            gU39Hcg.label = 1;
            objSgXstV = mY3jR2.zDWsfFRp(gU39Hcg);
            if (objSgXstV != coroutine_suspended) {
                lNd998w = this;
                return lNd998w.sVizei((p702x3.MY3jR) objSgXstV);
            }
        } else {
            if (!egsKh()) {
                return com.paytm.android.chat.managers.connectivity.SFMiYa.HicDZW.eszJ2B0a;
            }
            this.osx7Pl0E.rJCQt16(this.eLbhX59K.getApplicationContext());
            this.osx7Pl0E.uYRSwDm();
            boolean zQ1ORKN = this.osx7Pl0E.q1ORKN();
            gU39Hcg.label = 2;
            objSgXstV = sgXstV(zQ1ORKN, gU39Hcg);
            if (objSgXstV != coroutine_suspended) {
                sFMiYa = (com.paytm.android.chat.managers.connectivity.SFMiYa) objSgXstV;
                if (sFMiYa instanceof com.paytm.android.chat.managers.connectivity.SFMiYa.GU39Hcg) {
                    return sFMiYa;
                }
                p644v3.MY3jR mY3jR3 = this.q1ORKN;
                gU39Hcg.L$0 = this;
                gU39Hcg.label = 3;
                objSgXstV = mY3jR3.zDWsfFRp(gU39Hcg);
                if (objSgXstV != coroutine_suspended) {
                    lNd998w2 = this;
                    return lNd998w2.sVizei((p702x3.MY3jR) objSgXstV);
                }
            }
        }
        return coroutine_suspended;
    }

    @Override // com.paytm.android.chat.managers.connectivity.HicDZW
    public kotlinx.coroutines.flow.HicDZW ivfTYNl() {
        return kotlinx.coroutines.flow.U080F.aXYSYCVY(this.jAM6dcNA, 0, kotlinx.coroutines.channels.MY3jR.DROP_OLDEST, 1, null);
    }

    public final Object jdF33N(Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(this.zPJpxWz, new W7Cnq5(null), continuation);
    }

    public final Object myMyVU(Continuation continuation) {
        if (!AppUtilKt.f4bPf()) {
            fIz14cTt();
        } else if (osx7Pl0E()) {
            Object objWtGiK9b = wtGiK9b(continuation);
            return objWtGiK9b == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWtGiK9b : Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    @Override // com.paytm.android.chat.managers.connectivity.HicDZW
    public boolean osx7Pl0E() {
        return !zDWsfFRp();
    }

    public final com.paytm.android.chat.managers.connectivity.SFMiYa sVizei(p702x3.MY3jR mY3jR) {
        if (mY3jR instanceof p702x3.MY3jR.C2328MY3jR) {
            return new com.paytm.android.chat.managers.connectivity.SFMiYa.AAnYcst(((p702x3.MY3jR.C2328MY3jR) mY3jR).eszJ2B0a(), U080F.EMQX);
        }
        if (Intrinsics.areEqual(mY3jR, x3.MY3jR.RFQ3AA8.eszJ2B0a)) {
            return new com.paytm.android.chat.managers.connectivity.SFMiYa.LNd998w(U080F.EMQX);
        }
        if (mY3jR instanceof x3.MY3jR.AAnYcst) {
            return new com.paytm.android.chat.managers.connectivity.SFMiYa.RFQ3AA8(((x3.MY3jR.AAnYcst) mY3jR).eszJ2B0a(), U080F.EMQX);
        }
        throw new NoWhenBranchMatchedException();
    }

    public final Object wtGiK9b(Continuation continuation) {
        if (!eszJ2B0a() || !osx7Pl0E()) {
            return Unit.INSTANCE;
        }
        Object objELbhX59K = eLbhX59K("NexusManager", continuation);
        return objELbhX59K == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objELbhX59K : Unit.INSTANCE;
    }

    public final void z3luKc() {
        IDClkQ0 iDClkQ0 = this.rtsRj;
        if (iDClkQ0 == null || !iDClkQ0.isActive()) {
            if (this.uTIfLNK0.aXYSYCVY()) {
                this.rtsRj = kotlinx.coroutines.Lx1jI.zDWsfFRp(this.mTWLV, null, null, new JQAVH(null), 3, null);
            } else {
                aXYSYCVY();
            }
        }
    }

    @Override // com.paytm.android.chat.managers.connectivity.HicDZW
    public boolean zDWsfFRp() {
        return this.q1ORKN.dUI84();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object sgXstV(boolean z10, Continuation continuation) {
        Bv3FS bv3FS;
        int errorCode;
        U2.MY3jR mY3jR;
        com.paytm.android.chat.managers.connectivity.SFMiYa.GU39Hcg gU39Hcg;
        if (continuation instanceof Bv3FS) {
            bv3FS = (Bv3FS) continuation;
            int i10 = bv3FS.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bv3FS.label = i10 - Integer.MIN_VALUE;
            } else {
                bv3FS = new Bv3FS(continuation);
            }
        } else {
            bv3FS = new Bv3FS(continuation);
        }
        Bv3FS bv3FS2 = bv3FS;
        Object objSgCXktTD = bv3FS2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = bv3FS2.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objSgCXktTD);
                bv3FS2.label = 1;
                objSgCXktTD = this.eszJ2B0a.sgCXktTD(CJRCommonNetworkCall.UserFacing.SILENT, "ChatBackground", !z10, bv3FS2);
                if (objSgCXktTD == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i11 == 1) {
                ResultKt.throwOnFailure(objSgCXktTD);
            } else {
                if (i11 != 2) {
                    if (i11 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mY3jR = (U2.MY3jR) bv3FS2.L$0;
                    ResultKt.throwOnFailure(objSgCXktTD);
                    return new com.paytm.android.chat.managers.connectivity.SFMiYa.W7Cnq5(mY3jR);
                }
                gU39Hcg = (com.paytm.android.chat.managers.connectivity.SFMiYa.GU39Hcg) bv3FS2.L$0;
                ResultKt.throwOnFailure(objSgCXktTD);
            }
            return gU39Hcg;
            V2.VVpVRy vVpVRy = (V2.VVpVRy) objSgCXktTD;
            if (vVpVRy.getUserId() == null) {
                throw new Exception("User id is null in response");
            }
            this.osx7Pl0E.n84TFkA9(vVpVRy.getUserId());
            this.osx7Pl0E.bsO5Vo("sb_token", vVpVRy.getAccessToken());
            V2.VVpVRy.MY3jR data = vVpVRy.getData();
            if (data != null) {
                if (data.getSiteIdFilter() != null) {
                    com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR mY3jR2 = this.osx7Pl0E;
                    V2.VVpVRy.MY3jR data2 = vVpVRy.getData();
                    mY3jR2.bsO5Vo("siteIdFilter", data2 != null ? data2.getSiteIdFilter() : null);
                }
                String userName = data.getUserName();
                if (userName != null && !StringsKt.isBlank(userName)) {
                    this.osx7Pl0E.rjljd6i(data.getUserName());
                }
                if (data.isFirstTimeUser()) {
                    this.aXYSYCVY.uYRSwDm(true);
                    R2.N1vNRFSd n1vNRFSd = this.zDWsfFRp;
                    R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.NEW_USER_REGISTERED;
                    String userType = data.getUserType();
                    if (userType == null) {
                        userType = lLImZ.JoRSodphXZONx;
                    }
                    n1vNRFSd.rjljd6i("chat-home-screen", w7Cnq5, userType);
                }
            }
            this.osx7Pl0E.jAM6dcNA(true);
            AppUtilKt.kOOHmYh("saving in pref LAST_REGISTER_CALLED_FOR_VERSION", new Function0() { // from class: com.paytm.android.chat.managers.connectivity.RFQ3AA8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return LNd998w.ydGaB1bU(this.njNibPNp);
                }
            });
            this.oZ7qYn.aXYSYCVY().clear();
            List<V2.VVpVRy.AAnYcst> pinnedChannels = vVpVRy.getPinnedChannels();
            List<V2.VVpVRy.AAnYcst> list = pinnedChannels;
            if (list != null && !list.isEmpty()) {
                this.oZ7qYn.aXYSYCVY().addAll(pinnedChannels);
            }
            gU39Hcg = com.paytm.android.chat.managers.connectivity.SFMiYa.GU39Hcg.eszJ2B0a;
            AliKj1I aliKj1I = this.jAM6dcNA;
            bv3FS2.L$0 = gU39Hcg;
            bv3FS2.label = 2;
            if (aliKj1I.emit(gU39Hcg, bv3FS2) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return gU39Hcg;
        } catch (Throwable th2) {
            String str = "UNKNOWN";
            if (th2 instanceof U2.MY3jR) {
                U2.MY3jR mY3jR3 = th2;
                NetworkCustomError error = mY3jR3.getError();
                String message = error != null ? error.getMessage() : null;
                str = message != null ? message : "UNKNOWN";
                errorCode = mY3jR3.getErrorCode();
            } else {
                errorCode = -666;
            }
            U2.MY3jR mY3jR4 = new U2.MY3jR(errorCode, null, new NetworkCustomError(str), null, null, 24, null);
            AliKj1I aliKj1I2 = this.jAM6dcNA;
            com.paytm.android.chat.managers.connectivity.SFMiYa.W7Cnq5 w7Cnq6 = new com.paytm.android.chat.managers.connectivity.SFMiYa.W7Cnq5(mY3jR4);
            bv3FS2.L$0 = mY3jR4;
            bv3FS2.label = 3;
            if (aliKj1I2.emit(w7Cnq6, bv3FS2) != coroutine_suspended) {
                mY3jR = mY3jR4;
            }
            return coroutine_suspended;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static final class SFMiYa extends AbstractCoroutineContextElement implements kotlinx.coroutines.QChIE25g {
        public SFMiYa(kotlinx.coroutines.QChIE25g.MY3jR mY3jR) {
            super(mY3jR);
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) {
        }
    }
}
