package com.paytm.android.chat.usecase.moneytransfer;

import android.app.Activity;
import android.content.Context;
import java.util.Map;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.channels.JmXmcSi;
import kotlinx.coroutines.channels.O5Z56VT6;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.common.entity.wallet.chatintegration.MTSDKReceiverDetail;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class GU39Hcg implements W7Cnq5 {
    public static final MY3jR dUI84 = new MY3jR(null);
    public static final int oZ7qYn = 8;
    public final com.paytm.android.chat.usecase.moneytransfer.LNd998w aXYSYCVY;
    public final VI3TfJlk eLbhX59K;
    public final com.paytm.android.chat.usecase.moneytransfer.MY3jR eszJ2B0a;
    public Triple ivfTYNl;
    public AAnYcst osx7Pl0E;
    public final com.paytm.android.chat.AAnYcst zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final Triple aXYSYCVY;
        public final MPCChatSourceTracker eLbhX59K;
        public final String eszJ2B0a;
        public final MTSDKReceiverDetail zDWsfFRp;

        public AAnYcst(String payClickId, Triple refIdDetails, MPCChatSourceTracker source, MTSDKReceiverDetail receiverDetail) {
            Intrinsics.checkNotNullParameter(payClickId, "payClickId");
            Intrinsics.checkNotNullParameter(refIdDetails, "refIdDetails");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(receiverDetail, "receiverDetail");
            this.eszJ2B0a = payClickId;
            this.aXYSYCVY = refIdDetails;
            this.eLbhX59K = source;
            this.zDWsfFRp = receiverDetail;
        }

        public final MTSDKReceiverDetail aXYSYCVY() {
            return this.zDWsfFRp;
        }

        public final Triple eLbhX59K() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, aAnYcst.zDWsfFRp);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return (((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode();
        }

        public String toString() {
            return "PayButtonData(payClickId=" + this.eszJ2B0a + ", refIdDetails=" + this.aXYSYCVY + ", source=" + this.eLbhX59K + ", receiverDetail=" + this.zDWsfFRp + ")";
        }

        public final MPCChatSourceTracker zDWsfFRp() {
            return this.eLbhX59K;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ p672w2.U080F $channel;
        final /* synthetic */ Context $context;
        final /* synthetic */ Map<String, String> $extraInfo;
        final /* synthetic */ boolean $isVpaEntered;
        final /* synthetic */ String $passedRefId;
        final /* synthetic */ String $payClickId;
        final /* synthetic */ QLaNltKD $scope;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ GU39Hcg this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ JmXmcSi $$this$callbackFlow;
            final /* synthetic */ p672w2.U080F $channel;
            final /* synthetic */ Context $context;
            final /* synthetic */ Map<String, String> $extraInfo;
            final /* synthetic */ boolean $isVpaEntered;
            final /* synthetic */ Ref.ObjectRef<IDClkQ0> $job;
            final /* synthetic */ String $passedRefId;
            final /* synthetic */ String $payClickId;
            final /* synthetic */ QLaNltKD $scope;
            private /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            int label;
            final /* synthetic */ GU39Hcg this$0;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class AAnYcst implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ JmXmcSi njNibPNp;
                public final /* synthetic */ Ref.ObjectRef vo5p9AUA;

                /* JADX INFO: renamed from: com.paytm.android.chat.usecase.moneytransfer.GU39Hcg$LNd998w$MY3jR$AAnYcst$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C1019MY3jR extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public C1019MY3jR(Continuation<? super C1019MY3jR> continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AAnYcst.this.emit(null, this);
                    }
                }

                public AAnYcst(JmXmcSi jmXmcSi, Ref.ObjectRef objectRef) {
                    this.njNibPNp = jmXmcSi;
                    this.vo5p9AUA = objectRef;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.JQAVH
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                public final Object emit(Y2.Gyx10a gyx10a, Continuation continuation) {
                    C1019MY3jR c1019MY3jR;
                    IDClkQ0 iDClkQ0;
                    if (continuation instanceof C1019MY3jR) {
                        c1019MY3jR = (C1019MY3jR) continuation;
                        int i10 = c1019MY3jR.label;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c1019MY3jR.label = i10 - Integer.MIN_VALUE;
                        } else {
                            c1019MY3jR = new C1019MY3jR(continuation);
                        }
                    } else {
                        c1019MY3jR = new C1019MY3jR(continuation);
                    }
                    Object obj = c1019MY3jR.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i11 = c1019MY3jR.label;
                    if (i11 == 0) {
                        ResultKt.throwOnFailure(obj);
                        Objects.toString(gyx10a);
                        JmXmcSi jmXmcSi = this.njNibPNp;
                        c1019MY3jR.L$0 = gyx10a;
                        c1019MY3jR.label = 1;
                        if (jmXmcSi.nyeBEo(gyx10a, c1019MY3jR) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        gyx10a = (Y2.Gyx10a) c1019MY3jR.L$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    if (!(gyx10a instanceof Y2.Gyx10a.RFQ3AA8) && (iDClkQ0 = (IDClkQ0) this.vo5p9AUA.element) != null) {
                        IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: com.paytm.android.chat.usecase.moneytransfer.GU39Hcg$LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1020MY3jR extends SuspendLambda implements Function3 {
                /* synthetic */ Object L$0;
                int label;

                public C1020MY3jR(Continuation<? super C1020MY3jR> continuation) {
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
                    C1020MY3jR c1020MY3jR = new C1020MY3jR(continuation);
                    c1020MY3jR.L$0 = th2;
                    return c1020MY3jR.invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: compiled from: Obfuscated */
            public static final class RFQ3AA8 implements kotlinx.coroutines.flow.HicDZW {
                public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;
                public final /* synthetic */ ChatPayeeUser vo5p9AUA;

                /* JADX INFO: renamed from: com.paytm.android.chat.usecase.moneytransfer.GU39Hcg$LNd998w$MY3jR$RFQ3AA8$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C1021MY3jR implements kotlinx.coroutines.flow.JQAVH {
                    public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;
                    public final /* synthetic */ ChatPayeeUser vo5p9AUA;

                    /* JADX INFO: renamed from: com.paytm.android.chat.usecase.moneytransfer.GU39Hcg$LNd998w$MY3jR$RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
                    public static final class C1022MY3jR extends ContinuationImpl {
                        Object L$0;
                        int label;
                        /* synthetic */ Object result;

                        public C1022MY3jR(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return C1021MY3jR.this.emit(null, this);
                        }
                    }

                    public C1021MY3jR(kotlinx.coroutines.flow.JQAVH jqavh, ChatPayeeUser chatPayeeUser) {
                        this.njNibPNp = jqavh;
                        this.vo5p9AUA = chatPayeeUser;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
                    @Override // kotlinx.coroutines.flow.JQAVH
                    public final Object emit(Object obj, Continuation continuation) {
                        C1022MY3jR c1022MY3jR;
                        if (continuation instanceof C1022MY3jR) {
                            c1022MY3jR = (C1022MY3jR) continuation;
                            int i10 = c1022MY3jR.label;
                            if ((i10 & Integer.MIN_VALUE) != 0) {
                                c1022MY3jR.label = i10 - Integer.MIN_VALUE;
                            } else {
                                c1022MY3jR = new C1022MY3jR(continuation);
                            }
                        } else {
                            c1022MY3jR = new C1022MY3jR(continuation);
                        }
                        Object obj2 = c1022MY3jR.result;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i11 = c1022MY3jR.label;
                        if (i11 == 0) {
                            ResultKt.throwOnFailure(obj2);
                            kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                            Object objAXYSYCVY = (Y2.Gyx10a) obj;
                            if (objAXYSYCVY instanceof Y2.Gyx10a.AAnYcst) {
                                objAXYSYCVY = Y2.Gyx10a.AAnYcst.aXYSYCVY((Y2.Gyx10a.AAnYcst) objAXYSYCVY, null, null, null, null, this.vo5p9AUA.getType(), this.vo5p9AUA.getIdentifier(), false, null, null, 463, null);
                            }
                            c1022MY3jR.label = 1;
                            if (jqavh.emit(objAXYSYCVY, c1022MY3jR) == coroutine_suspended) {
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

                public RFQ3AA8(kotlinx.coroutines.flow.HicDZW hicDZW, ChatPayeeUser chatPayeeUser) {
                    this.njNibPNp = hicDZW;
                    this.vo5p9AUA = chatPayeeUser;
                }

                @Override // kotlinx.coroutines.flow.HicDZW
                public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
                    Object objCollect = this.njNibPNp.collect(new C1021MY3jR(jqavh, this.vo5p9AUA), continuation);
                    return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(p672w2.U080F u080f, Ref.ObjectRef<IDClkQ0> objectRef, String str, boolean z10, GU39Hcg gU39Hcg, String str2, JmXmcSi jmXmcSi, Context context, QLaNltKD qLaNltKD, Map<String, String> map, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$channel = u080f;
                this.$job = objectRef;
                this.$passedRefId = str;
                this.$isVpaEntered = z10;
                this.this$0 = gU39Hcg;
                this.$payClickId = str2;
                this.$$this$callbackFlow = jmXmcSi;
                this.$context = context;
                this.$scope = qLaNltKD;
                this.$extraInfo = map;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.$channel, this.$job, this.$passedRefId, this.$isVpaEntered, this.this$0, this.$payClickId, this.$$this$callbackFlow, this.$context, this.$scope, this.$extraInfo, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            /* JADX WARN: Code duplicated, block: B:71:0x0180  */
            /* JADX WARN: Code restructure failed: missing block: B:61:0x015e, code lost:
            
                if (r0.collect(r3, r18) == r2) goto L67;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r19) {
                /*
                    Method dump skipped, instruction units count: 404
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.usecase.moneytransfer.GU39Hcg.LNd998w.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(p672w2.U080F u080f, String str, boolean z10, GU39Hcg gU39Hcg, String str2, Context context, QLaNltKD qLaNltKD, Map<String, String> map, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$channel = u080f;
            this.$passedRefId = str;
            this.$isVpaEntered = z10;
            this.this$0 = gU39Hcg;
            this.$payClickId = str2;
            this.$context = context;
            this.$scope = qLaNltKD;
            this.$extraInfo = map;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(Ref.ObjectRef objectRef) {
            IDClkQ0.MY3jR.eszJ2B0a((IDClkQ0) objectRef.element, null, 1, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            LNd998w lNd998w = new LNd998w(this.$channel, this.$passedRefId, this.$isVpaEntered, this.this$0, this.$payClickId, this.$context, this.$scope, this.$extraInfo, continuation);
            lNd998w.L$0 = obj;
            return lNd998w;
        }

        /* JADX WARN: Type inference failed for: r5v2, types: [T, kotlinx.coroutines.IDClkQ0] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                JmXmcSi jmXmcSi = (JmXmcSi) this.L$0;
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = kotlinx.coroutines.Lx1jI.zDWsfFRp(jmXmcSi, null, null, new MY3jR(this.$channel, objectRef, this.$passedRefId, this.$isVpaEntered, this.this$0, this.$payClickId, jmXmcSi, this.$context, this.$scope, this.$extraInfo, null), 3, null);
                Function0 function0 = new Function0() { // from class: com.paytm.android.chat.usecase.moneytransfer.JQAVH
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return GU39Hcg.LNd998w.invokeSuspend$lambda$0(objectRef);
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
            return ((LNd998w) create(jmXmcSi, continuation)).invokeSuspend(Unit.INSTANCE);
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
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ QLaNltKD $scope;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ JmXmcSi $$this$callbackFlow;
            final /* synthetic */ Activity $activity;
            final /* synthetic */ Ref.ObjectRef<IDClkQ0> $job;
            final /* synthetic */ QLaNltKD $scope;
            Object L$0;
            Object L$1;
            int label;
            final /* synthetic */ GU39Hcg this$0;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class AAnYcst implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ JmXmcSi njNibPNp;
                public final /* synthetic */ Ref.ObjectRef vo5p9AUA;

                /* JADX INFO: renamed from: com.paytm.android.chat.usecase.moneytransfer.GU39Hcg$N1vNRFSd$MY3jR$AAnYcst$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C1023MY3jR extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public C1023MY3jR(Continuation<? super C1023MY3jR> continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AAnYcst.this.emit(null, this);
                    }
                }

                public AAnYcst(JmXmcSi jmXmcSi, Ref.ObjectRef objectRef) {
                    this.njNibPNp = jmXmcSi;
                    this.vo5p9AUA = objectRef;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.JQAVH
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                public final Object emit(Y2.Gyx10a gyx10a, Continuation continuation) {
                    C1023MY3jR c1023MY3jR;
                    IDClkQ0 iDClkQ0;
                    if (continuation instanceof C1023MY3jR) {
                        c1023MY3jR = (C1023MY3jR) continuation;
                        int i10 = c1023MY3jR.label;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c1023MY3jR.label = i10 - Integer.MIN_VALUE;
                        } else {
                            c1023MY3jR = new C1023MY3jR(continuation);
                        }
                    } else {
                        c1023MY3jR = new C1023MY3jR(continuation);
                    }
                    Object obj = c1023MY3jR.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i11 = c1023MY3jR.label;
                    if (i11 == 0) {
                        ResultKt.throwOnFailure(obj);
                        Objects.toString(gyx10a);
                        JmXmcSi jmXmcSi = this.njNibPNp;
                        c1023MY3jR.L$0 = gyx10a;
                        c1023MY3jR.label = 1;
                        if (jmXmcSi.nyeBEo(gyx10a, c1023MY3jR) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        gyx10a = (Y2.Gyx10a) c1023MY3jR.L$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    if (!(gyx10a instanceof Y2.Gyx10a.RFQ3AA8) && (iDClkQ0 = (IDClkQ0) this.vo5p9AUA.element) != null) {
                        IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: com.paytm.android.chat.usecase.moneytransfer.GU39Hcg$N1vNRFSd$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1024MY3jR extends SuspendLambda implements Function3 {
                /* synthetic */ Object L$0;
                int label;

                public C1024MY3jR(Continuation<? super C1024MY3jR> continuation) {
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
                    C1024MY3jR c1024MY3jR = new C1024MY3jR(continuation);
                    c1024MY3jR.L$0 = th2;
                    return c1024MY3jR.invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(GU39Hcg gU39Hcg, Activity activity, QLaNltKD qLaNltKD, JmXmcSi jmXmcSi, Ref.ObjectRef<IDClkQ0> objectRef, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = gU39Hcg;
                this.$activity = activity;
                this.$scope = qLaNltKD;
                this.$$this$callbackFlow = jmXmcSi;
                this.$job = objectRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$activity, this.$scope, this.$$this$callbackFlow, this.$job, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:17:0x007f, code lost:
            
                if (r15.collect(r4, r14) == r0) goto L18;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r15) {
                /*
                    r14 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r14.label
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L28
                    if (r1 == r3) goto L1b
                    if (r1 != r2) goto L13
                    kotlin.ResultKt.throwOnFailure(r15)
                    goto L82
                L13:
                    java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r15.<init>(r0)
                    throw r15
                L1b:
                    java.lang.Object r1 = r14.L$1
                    kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
                    java.lang.Object r3 = r14.L$0
                    kotlinx.coroutines.channels.JmXmcSi r3 = (kotlinx.coroutines.channels.JmXmcSi) r3
                    kotlin.ResultKt.throwOnFailure(r15)
                    r11 = r14
                    goto L64
                L28:
                    kotlin.ResultKt.throwOnFailure(r15)
                    com.paytm.android.chat.usecase.moneytransfer.GU39Hcg r15 = r14.this$0
                    com.paytm.android.chat.usecase.moneytransfer.GU39Hcg$AAnYcst r15 = com.paytm.android.chat.usecase.moneytransfer.GU39Hcg.osx7Pl0E(r15)
                    if (r15 == 0) goto L82
                    com.paytm.android.chat.usecase.moneytransfer.GU39Hcg r1 = r14.this$0
                    android.app.Activity r5 = r14.$activity
                    kotlinx.coroutines.QLaNltKD r6 = r14.$scope
                    kotlinx.coroutines.channels.JmXmcSi r12 = r14.$$this$callbackFlow
                    kotlin.jvm.internal.Ref$ObjectRef<kotlinx.coroutines.IDClkQ0> r13 = r14.$job
                    r15.toString()
                    com.paytm.android.chat.usecase.moneytransfer.VI3TfJlk r4 = com.paytm.android.chat.usecase.moneytransfer.GU39Hcg.oZ7qYn(r1)
                    java.lang.String r7 = r15.eszJ2B0a()
                    net.one97.paytm.common.entity.wallet.chatintegration.MTSDKReceiverDetail r8 = r15.aXYSYCVY()
                    kotlin.Triple r9 = r15.eLbhX59K()
                    net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker r10 = r15.zDWsfFRp()
                    r14.L$0 = r12
                    r14.L$1 = r13
                    r14.label = r3
                    r11 = r14
                    java.lang.Object r15 = r4.eszJ2B0a(r5, r6, r7, r8, r9, r10, r11)
                    if (r15 != r0) goto L62
                    goto L81
                L62:
                    r3 = r12
                    r1 = r13
                L64:
                    kotlinx.coroutines.flow.HicDZW r15 = (kotlinx.coroutines.flow.HicDZW) r15
                    com.paytm.android.chat.usecase.moneytransfer.GU39Hcg$N1vNRFSd$MY3jR$MY3jR r4 = new com.paytm.android.chat.usecase.moneytransfer.GU39Hcg$N1vNRFSd$MY3jR$MY3jR
                    r5 = 0
                    r4.<init>(r5)
                    kotlinx.coroutines.flow.HicDZW r15 = kotlinx.coroutines.flow.Lx1jI.dUI84(r15, r4)
                    com.paytm.android.chat.usecase.moneytransfer.GU39Hcg$N1vNRFSd$MY3jR$AAnYcst r4 = new com.paytm.android.chat.usecase.moneytransfer.GU39Hcg$N1vNRFSd$MY3jR$AAnYcst
                    r4.<init>(r3, r1)
                    r11.L$0 = r5
                    r11.L$1 = r5
                    r11.label = r2
                    java.lang.Object r15 = r15.collect(r4, r14)
                    if (r15 != r0) goto L83
                L81:
                    return r0
                L82:
                    r11 = r14
                L83:
                    kotlin.Unit r15 = kotlin.Unit.INSTANCE
                    return r15
                */
                throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.usecase.moneytransfer.GU39Hcg.N1vNRFSd.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(Activity activity, QLaNltKD qLaNltKD, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$activity = activity;
            this.$scope = qLaNltKD;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(Ref.ObjectRef objectRef) {
            IDClkQ0.MY3jR.eszJ2B0a((IDClkQ0) objectRef.element, null, 1, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            N1vNRFSd n1vNRFSd = GU39Hcg.this.new N1vNRFSd(this.$activity, this.$scope, continuation);
            n1vNRFSd.L$0 = obj;
            return n1vNRFSd;
        }

        /* JADX WARN: Type inference failed for: r1v2, types: [T, kotlinx.coroutines.IDClkQ0] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                JmXmcSi jmXmcSi = (JmXmcSi) this.L$0;
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = kotlinx.coroutines.Lx1jI.zDWsfFRp(jmXmcSi, null, null, new MY3jR(GU39Hcg.this, this.$activity, this.$scope, jmXmcSi, objectRef, null), 3, null);
                Function0 function0 = new Function0() { // from class: com.paytm.android.chat.usecase.moneytransfer.Lx1jI
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return GU39Hcg.N1vNRFSd.invokeSuspend$lambda$0(objectRef);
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
            return ((N1vNRFSd) create(jmXmcSi, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ String $payClickId;
        final /* synthetic */ MTSDKReceiverDetail $receiverDetail;
        final /* synthetic */ QLaNltKD $scope;
        final /* synthetic */ MPCChatSourceTracker $source;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ JmXmcSi $$this$callbackFlow;
            final /* synthetic */ Activity $activity;
            final /* synthetic */ Ref.ObjectRef<IDClkQ0> $job;
            final /* synthetic */ String $payClickId;
            final /* synthetic */ MTSDKReceiverDetail $receiverDetail;
            final /* synthetic */ QLaNltKD $scope;
            final /* synthetic */ MPCChatSourceTracker $source;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ GU39Hcg this$0;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class AAnYcst implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ JmXmcSi njNibPNp;
                public final /* synthetic */ Ref.ObjectRef vo5p9AUA;

                /* JADX INFO: renamed from: com.paytm.android.chat.usecase.moneytransfer.GU39Hcg$RFQ3AA8$MY3jR$AAnYcst$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C1025MY3jR extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public C1025MY3jR(Continuation<? super C1025MY3jR> continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AAnYcst.this.emit(null, this);
                    }
                }

                public AAnYcst(JmXmcSi jmXmcSi, Ref.ObjectRef objectRef) {
                    this.njNibPNp = jmXmcSi;
                    this.vo5p9AUA = objectRef;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.JQAVH
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                public final Object emit(Y2.Gyx10a gyx10a, Continuation continuation) {
                    C1025MY3jR c1025MY3jR;
                    IDClkQ0 iDClkQ0;
                    if (continuation instanceof C1025MY3jR) {
                        c1025MY3jR = (C1025MY3jR) continuation;
                        int i10 = c1025MY3jR.label;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c1025MY3jR.label = i10 - Integer.MIN_VALUE;
                        } else {
                            c1025MY3jR = new C1025MY3jR(continuation);
                        }
                    } else {
                        c1025MY3jR = new C1025MY3jR(continuation);
                    }
                    Object obj = c1025MY3jR.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i11 = c1025MY3jR.label;
                    if (i11 == 0) {
                        ResultKt.throwOnFailure(obj);
                        Objects.toString(gyx10a);
                        JmXmcSi jmXmcSi = this.njNibPNp;
                        c1025MY3jR.L$0 = gyx10a;
                        c1025MY3jR.label = 1;
                        if (jmXmcSi.nyeBEo(gyx10a, c1025MY3jR) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        gyx10a = (Y2.Gyx10a) c1025MY3jR.L$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    if (!(gyx10a instanceof Y2.Gyx10a.RFQ3AA8) && (iDClkQ0 = (IDClkQ0) this.vo5p9AUA.element) != null) {
                        IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: com.paytm.android.chat.usecase.moneytransfer.GU39Hcg$RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1026MY3jR extends SuspendLambda implements Function3 {
                /* synthetic */ Object L$0;
                int label;

                public C1026MY3jR(Continuation<? super C1026MY3jR> continuation) {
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
                    C1026MY3jR c1026MY3jR = new C1026MY3jR(continuation);
                    c1026MY3jR.L$0 = th2;
                    return c1026MY3jR.invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(GU39Hcg gU39Hcg, String str, MPCChatSourceTracker mPCChatSourceTracker, MTSDKReceiverDetail mTSDKReceiverDetail, Activity activity, QLaNltKD qLaNltKD, JmXmcSi jmXmcSi, Ref.ObjectRef<IDClkQ0> objectRef, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = gU39Hcg;
                this.$payClickId = str;
                this.$source = mPCChatSourceTracker;
                this.$receiverDetail = mTSDKReceiverDetail;
                this.$activity = activity;
                this.$scope = qLaNltKD;
                this.$$this$callbackFlow = jmXmcSi;
                this.$job = objectRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.this$0, this.$payClickId, this.$source, this.$receiverDetail, this.$activity, this.$scope, this.$$this$callbackFlow, this.$job, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            /* JADX WARN: Code restructure failed: missing block: B:47:0x00e7, code lost:
            
                if (r15.nyeBEo(r0, r14) == r1) goto L44;
             */
            /* JADX WARN: Code restructure failed: missing block: B:56:0x013d, code lost:
            
                if (r15.collect(r0, r14) == r1) goto L57;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r15) {
                /*
                    Method dump skipped, instruction units count: 323
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.usecase.moneytransfer.GU39Hcg.RFQ3AA8.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(String str, MPCChatSourceTracker mPCChatSourceTracker, MTSDKReceiverDetail mTSDKReceiverDetail, Activity activity, QLaNltKD qLaNltKD, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$payClickId = str;
            this.$source = mPCChatSourceTracker;
            this.$receiverDetail = mTSDKReceiverDetail;
            this.$activity = activity;
            this.$scope = qLaNltKD;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(Ref.ObjectRef objectRef) {
            IDClkQ0.MY3jR.eszJ2B0a((IDClkQ0) objectRef.element, null, 1, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            RFQ3AA8 rfq3aa8 = GU39Hcg.this.new RFQ3AA8(this.$payClickId, this.$source, this.$receiverDetail, this.$activity, this.$scope, continuation);
            rfq3aa8.L$0 = obj;
            return rfq3aa8;
        }

        /* JADX WARN: Type inference failed for: r14v2, types: [T, kotlinx.coroutines.IDClkQ0] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                JmXmcSi jmXmcSi = (JmXmcSi) this.L$0;
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = kotlinx.coroutines.Lx1jI.zDWsfFRp(jmXmcSi, null, null, new MY3jR(GU39Hcg.this, this.$payClickId, this.$source, this.$receiverDetail, this.$activity, this.$scope, jmXmcSi, objectRef, null), 3, null);
                Function0 function0 = new Function0() { // from class: com.paytm.android.chat.usecase.moneytransfer.HicDZW
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return GU39Hcg.RFQ3AA8.invokeSuspend$lambda$0(objectRef);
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
            return ((RFQ3AA8) create(jmXmcSi, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public GU39Hcg(com.paytm.android.chat.usecase.moneytransfer.MY3jR fetchBankName, com.paytm.android.chat.usecase.moneytransfer.LNd998w generateRefId, VI3TfJlk verifyAndNavigateToEAS, com.paytm.android.chat.AAnYcst chatCommunicator) {
        Intrinsics.checkNotNullParameter(fetchBankName, "fetchBankName");
        Intrinsics.checkNotNullParameter(generateRefId, "generateRefId");
        Intrinsics.checkNotNullParameter(verifyAndNavigateToEAS, "verifyAndNavigateToEAS");
        Intrinsics.checkNotNullParameter(chatCommunicator, "chatCommunicator");
        this.eszJ2B0a = fetchBankName;
        this.aXYSYCVY = generateRefId;
        this.eLbhX59K = verifyAndNavigateToEAS;
        this.zDWsfFRp = chatCommunicator;
    }

    @Override // com.paytm.android.chat.usecase.moneytransfer.W7Cnq5
    public kotlinx.coroutines.flow.HicDZW aXYSYCVY(Activity activity, QLaNltKD scope, String payClickId, MTSDKReceiverDetail receiverDetail, MPCChatSourceTracker source) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(payClickId, "payClickId");
        Intrinsics.checkNotNullParameter(receiverDetail, "receiverDetail");
        Intrinsics.checkNotNullParameter(source, "source");
        return kotlinx.coroutines.flow.Lx1jI.ivfTYNl(new RFQ3AA8(payClickId, source, receiverDetail, activity, scope, null));
    }

    @Override // com.paytm.android.chat.usecase.moneytransfer.W7Cnq5
    public kotlinx.coroutines.flow.HicDZW eLbhX59K(Context context, QLaNltKD scope, p672w2.U080F channel, String str, String payClickId, Map map, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(payClickId, "payClickId");
        return kotlinx.coroutines.flow.Lx1jI.ivfTYNl(new LNd998w(channel, str, z10, this, payClickId, context, scope, map, null));
    }

    @Override // com.paytm.android.chat.usecase.moneytransfer.W7Cnq5
    public kotlinx.coroutines.flow.HicDZW eszJ2B0a(Activity activity, QLaNltKD scope) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(scope, "scope");
        return kotlinx.coroutines.flow.Lx1jI.ivfTYNl(new N1vNRFSd(activity, scope, null));
    }
}
