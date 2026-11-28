package com.paytm.android.emqx.service;

import com.paytm.network.model.NetworkCustomError;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.ZTkvew3;
import kotlinx.coroutines.flow.AliKj1I;
import kotlinx.coroutines.flow.RNKsLmd;
import p346l8.IjfY.LwAUqfUpxBRxY;
import p673w3.EMQXConnConfig;
import p731y3.EMQXAuthData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class AAnYcst implements com.paytm.android.emqx.service.MY3jR {
    public static final C1075AAnYcst uYRSwDm = new C1075AAnYcst(null);
    public static final int yxejkub = 8;
    public final p731y3.RFQ3AA8 aXYSYCVY;
    public final p644v3.N1vNRFSd dUI84;
    public final com.paytm.android.emqx.cache.MY3jR eLbhX59K;
    public final QLaNltKD eszJ2B0a;
    public final p644v3.LNd998w ivfTYNl;
    public final UjGBKKw oZ7qYn;
    public final com.paytm.android.emqx.provider.MY3jR osx7Pl0E;
    public ZTkvew3 q1ORKN;
    public final AliKj1I qLLw0g;
    public final UjGBKKw rjljd6i;
    public EMQXAuthData uTIfLNK0;
    public final p673w3.MY3jR zDWsfFRp;
    public final AliKj1I zPJpxWz;

    /* JADX INFO: renamed from: com.paytm.android.emqx.service.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static final class C1075AAnYcst {
        public /* synthetic */ C1075AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C1075AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class Bv3FS extends SuspendLambda implements Function2 {
        int label;

        public Bv3FS(Continuation<? super Bv3FS> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new Bv3FS(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x005d, code lost:
        
            if (r6.aXYSYCVY(r5) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 1
                r3 = 2
                r4 = 0
                if (r1 == 0) goto L29
                if (r1 == r2) goto L20
                if (r1 != r3) goto L18
                kotlin.ResultKt.throwOnFailure(r6)
                kotlin.Result r6 = (kotlin.Result) r6
                r6.getValue()
                goto L60
            L18:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L20:
                kotlin.ResultKt.throwOnFailure(r6)
                kotlin.Result r6 = (kotlin.Result) r6
                r6.getValue()
                goto L3e
            L29:
                kotlin.ResultKt.throwOnFailure(r6)
                com.paytm.android.emqx.service.AAnYcst r6 = com.paytm.android.emqx.service.AAnYcst.this
                java.lang.String r1 = "logout emqx"
                com.paytm.android.emqx.service.AAnYcst.jdF33N(r6, r1, r4, r3, r4)
                com.paytm.android.emqx.service.AAnYcst r6 = com.paytm.android.emqx.service.AAnYcst.this
                r5.label = r2
                java.lang.Object r6 = com.paytm.android.emqx.service.AAnYcst.oZ7qYn(r6, r5)
                if (r6 != r0) goto L3e
                goto L5f
            L3e:
                com.paytm.android.emqx.service.AAnYcst r6 = com.paytm.android.emqx.service.AAnYcst.this
                java.lang.String r1 = "clearing emqx in memory auth data"
                com.paytm.android.emqx.service.AAnYcst.jdF33N(r6, r1, r4, r3, r4)
                com.paytm.android.emqx.service.AAnYcst r6 = com.paytm.android.emqx.service.AAnYcst.this
                com.paytm.android.emqx.service.AAnYcst.oyaOvpOs(r6, r4)
                com.paytm.android.emqx.service.AAnYcst r6 = com.paytm.android.emqx.service.AAnYcst.this
                java.lang.String r1 = "clearing emqx cached auth data"
                com.paytm.android.emqx.service.AAnYcst.jdF33N(r6, r1, r4, r3, r4)
                com.paytm.android.emqx.service.AAnYcst r6 = com.paytm.android.emqx.service.AAnYcst.this
                com.paytm.android.emqx.cache.MY3jR r6 = com.paytm.android.emqx.service.AAnYcst.rjljd6i(r6)
                r5.label = r3
                java.lang.Object r6 = r6.aXYSYCVY(r5)
                if (r6 != r0) goto L60
            L5f:
                return r0
            L60:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.emqx.service.AAnYcst.Bv3FS.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Bv3FS) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static final class GU39Hcg extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public GU39Hcg(Continuation<? super GU39Hcg> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objEImdmIyv = AAnYcst.this.eImdmIyv(this);
            return objEImdmIyv == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEImdmIyv : Result.m428boximpl(objEImdmIyv);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        public HicDZW(Continuation<? super HicDZW> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            HicDZW hicDZW = AAnYcst.this.new HicDZW(continuation);
            hicDZW.L$0 = obj;
            return hicDZW;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM429constructorimpl;
            AAnYcst aAnYcst;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    AAnYcst.jdF33N(AAnYcst.this, "Disconnecting", null, 2, null);
                    AAnYcst aAnYcst2 = AAnYcst.this;
                    Result.Companion companion = Result.INSTANCE;
                    com.paytm.android.emqx.provider.MY3jR mY3jR = aAnYcst2.osx7Pl0E;
                    this.L$0 = aAnYcst2;
                    this.label = 1;
                    if (mY3jR.eLbhX59K(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    aAnYcst = aAnYcst2;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aAnYcst = (AAnYcst) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                AAnYcst.jdF33N(aAnYcst, "Disconnected", null, 2, null);
                objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            AAnYcst aAnYcst3 = AAnYcst.this;
            Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
            if (thM432exceptionOrNullimpl != null) {
                aAnYcst3.wtGiK9b("Failed to Disconnect", thM432exceptionOrNullimpl);
            }
            return Result.m428boximpl(objM429constructorimpl);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Result<Unit>> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public JQAVH(Continuation<? super JQAVH> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            JQAVH jqavh = AAnYcst.this.new JQAVH(continuation);
            jqavh.L$0 = obj;
            return jqavh;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM429constructorimpl;
            QLaNltKD qLaNltKD;
            EMQXAuthData eMQXAuthData;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    qLaNltKD = (QLaNltKD) this.L$0;
                    p731y3.RFQ3AA8 rfq3aa8 = AAnYcst.this.aXYSYCVY;
                    this.L$0 = qLaNltKD;
                    this.label = 1;
                    obj = rfq3aa8.eszJ2B0a(this);
                    if (obj == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i10 == 1) {
                    qLaNltKD = (QLaNltKD) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    eMQXAuthData = (EMQXAuthData) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    ((Result) obj).getValue();
                }
                return new RFQ3AA8.C1078RFQ3AA8(eMQXAuthData);
                EMQXAuthData data = ((p731y3.AAnYcst) obj).getData();
                if (data == null) {
                    AAnYcst.jdF33N(AAnYcst.this, "Api Success, data not available", null, 2, null);
                    return RFQ3AA8.C1077AAnYcst.eszJ2B0a;
                }
                String mqttToken = data.getMqttToken();
                if (mqttToken != null && com.paytm.android.chat.Bv3FS.gA0EO(mqttToken) != null) {
                    List<EMQXAuthData.AllowedTopic> mqttAllowedTopics = data.getMqttAllowedTopics();
                    if (mqttAllowedTopics != null && !mqttAllowedTopics.isEmpty()) {
                        AAnYcst.jdF33N(AAnYcst.this, "Saving Token Data from Remote " + data, null, 2, null);
                        AAnYcst.this.uTIfLNK0 = data;
                        com.paytm.android.emqx.cache.MY3jR mY3jR = AAnYcst.this.eLbhX59K;
                        this.L$0 = qLaNltKD;
                        this.L$1 = data;
                        this.label = 2;
                        if (mY3jR.eszJ2B0a(data, this) != coroutine_suspended) {
                            eMQXAuthData = data;
                            return new RFQ3AA8.C1078RFQ3AA8(eMQXAuthData);
                        }
                        return coroutine_suspended;
                    }
                    AAnYcst.jdF33N(AAnYcst.this, "Api Success, allowed topics are not available", null, 2, null);
                    return RFQ3AA8.C1077AAnYcst.eszJ2B0a;
                }
                AAnYcst.jdF33N(AAnYcst.this, "Api Success, mqtt token is not available", null, 2, null);
                return RFQ3AA8.C1077AAnYcst.eszJ2B0a;
            } catch (Exception e10) {
                if (e10 instanceof NetworkCustomError) {
                    NetworkCustomError networkCustomError = (NetworkCustomError) e10;
                    int statusCode = networkCustomError.getStatusCode();
                    NetworkCustomError.ErrorType errorType = networkCustomError.getErrorType();
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        byte[] data2 = ((NetworkCustomError) e10).networkResponse.data;
                        Intrinsics.checkNotNullExpressionValue(data2, "data");
                        objM429constructorimpl = Result.m429constructorimpl(new String(data2, Charsets.UTF_8));
                    } catch (Throwable th2) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
                    }
                    String message = (String) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
                    if (message == null) {
                        message = e10.getMessage();
                    }
                    AAnYcst.this.wtGiK9b("Failed to get token data from remote, errorType " + errorType + ", statusCode " + statusCode + ", message " + message, e10);
                } else {
                    AAnYcst.this.wtGiK9b("Failed to get token data from remote", e10);
                }
                return RFQ3AA8.MY3jR.eszJ2B0a;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super RFQ3AA8> continuation) {
            return ((JQAVH) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        int label;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new LNd998w(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0083  */
        /* JADX WARN: Code duplicated, block: B:25:0x008e  */
        /* JADX WARN: Code duplicated, block: B:26:0x0093  */
        /* JADX WARN: Code duplicated, block: B:29:0x009d  */
        /* JADX WARN: Code duplicated, block: B:34:0x00b6  */
        /* JADX WARN: Code duplicated, block: B:43:0x00d2  */
        /* JADX WARN: Code duplicated, block: B:44:0x00db  */
        /* JADX WARN: Code duplicated, block: B:57:0x010a  */
        /* JADX WARN: Code duplicated, block: B:58:0x010f  */
        /* JADX WARN: Code duplicated, block: B:60:0x0112  */
        /* JADX WARN: Code duplicated, block: B:61:0x0117  */
        /* JADX WARN: Code duplicated, block: B:64:0x0138 A[ADDED_TO_REGION] */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0063, code lost:
        
            if (r10 == r0) goto L69;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x00a8, code lost:
        
            if (r10 == r0) goto L69;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x00e6, code lost:
        
            if (r10 == r0) goto L69;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                Method dump skipped, instruction units count: 399
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.emqx.service.AAnYcst.LNd998w.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<Object> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class Lx1jI extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public Lx1jI(Continuation<? super Lx1jI> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.nyeBEo(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.paytm.android.emqx.service.AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1076MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ AAnYcst njNibPNp;

            public C1076MY3jR(AAnYcst aAnYcst) {
                this.njNibPNp = aAnYcst;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(com.paytm.android.emqx.provider.AAnYcst aAnYcst, Continuation continuation) {
                Object objNyeBEo = this.njNibPNp.nyeBEo(aAnYcst, continuation);
                return objNyeBEo == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objNyeBEo : Unit.INSTANCE;
            }
        }

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new MY3jR(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWQLLw0g = AAnYcst.this.osx7Pl0E.qLLw0g();
                C1076MY3jR c1076MY3jR = new C1076MY3jR(AAnYcst.this);
                this.label = 1;
                if (hicDZWQLLw0g.collect(c1076MY3jR, this) == coroutine_suspended) {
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
    /* JADX INFO: loaded from: classes9.dex */
    public static final class N1vNRFSd extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.ivfTYNl(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public interface RFQ3AA8 {

        /* JADX INFO: renamed from: com.paytm.android.emqx.service.AAnYcst$RFQ3AA8$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1077AAnYcst implements RFQ3AA8 {
            public static final C1077AAnYcst eszJ2B0a = new C1077AAnYcst();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof C1077AAnYcst);
            }

            public int hashCode() {
                return 544292242;
            }

            public String toString() {
                return "NoData";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements RFQ3AA8 {
            public static final MY3jR eszJ2B0a = new MY3jR();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof MY3jR);
            }

            public int hashCode() {
                return -129167199;
            }

            public String toString() {
                return "Error";
            }
        }

        /* JADX INFO: renamed from: com.paytm.android.emqx.service.AAnYcst$RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1078RFQ3AA8 implements RFQ3AA8 {
            public final EMQXAuthData eszJ2B0a;

            public C1078RFQ3AA8(EMQXAuthData data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.eszJ2B0a = data;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C1078RFQ3AA8) && Intrinsics.areEqual(this.eszJ2B0a, ((C1078RFQ3AA8) obj).eszJ2B0a);
            }

            public final EMQXAuthData eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return this.eszJ2B0a.hashCode();
            }

            public String toString() {
                return "TokenData(data=" + this.eszJ2B0a + ")";
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class SFMiYa extends SuspendLambda implements Function2 {
        final /* synthetic */ List<EMQXAuthData.AllowedTopic> $topics;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SFMiYa(List<EMQXAuthData.AllowedTopic> list, Continuation<? super SFMiYa> continuation) {
            super(2, continuation);
            this.$topics = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            SFMiYa sFMiYa = AAnYcst.this.new SFMiYa(this.$topics, continuation);
            sFMiYa.L$0 = obj;
            return sFMiYa;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM429constructorimpl;
            AAnYcst aAnYcst;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    AAnYcst aAnYcst2 = AAnYcst.this;
                    List<EMQXAuthData.AllowedTopic> list = this.$topics;
                    Result.Companion companion = Result.INSTANCE;
                    AAnYcst.jdF33N(aAnYcst2, "[Subscribe Topics] Attempting to subscribe to topics " + list, null, 2, null);
                    ArrayList arrayList = new ArrayList();
                    for (EMQXAuthData.AllowedTopic allowedTopic : list) {
                        String topic = allowedTopic.getTopic();
                        Integer qos = allowedTopic.getQos();
                        p702x3.LNd998w lNd998w = (topic == null || qos == null) ? null : new p702x3.LNd998w(topic, qos.intValue());
                        if (lNd998w != null) {
                            arrayList.add(lNd998w);
                        }
                    }
                    com.paytm.android.emqx.provider.MY3jR mY3jR = aAnYcst2.osx7Pl0E;
                    this.L$0 = aAnYcst2;
                    this.label = 1;
                    if (mY3jR.zPJpxWz(arrayList, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    aAnYcst = aAnYcst2;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aAnYcst = (AAnYcst) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                aAnYcst.ivfTYNl.eLbhX59K(null);
                AAnYcst.jdF33N(aAnYcst, "[Subscribe Topics] Subscribed Successfully", null, 2, null);
                objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            AAnYcst aAnYcst3 = AAnYcst.this;
            Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
            if (thM432exceptionOrNullimpl != null) {
                aAnYcst3.wtGiK9b("[Subscribe Topics] Error in Subscribing to topics", thM432exceptionOrNullimpl);
                aAnYcst3.ivfTYNl.eLbhX59K(thM432exceptionOrNullimpl);
            }
            return Result.m428boximpl(objM429constructorimpl);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Result<Unit>> continuation) {
            return ((SFMiYa) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class VVpVRy extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public VVpVRy(Continuation<? super VVpVRy> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objGA0EO = AAnYcst.this.gA0EO(null, this);
            return objGA0EO == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objGA0EO : Result.m428boximpl(objGA0EO);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static final class W7Cnq5 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.eLbhX59K(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ p702x3.AAnYcst $connectionOption;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ p702x3.AAnYcst $connectionOption;
            int label;
            final /* synthetic */ AAnYcst this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(AAnYcst aAnYcst, p702x3.AAnYcst aAnYcst2, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = aAnYcst;
                this.$connectionOption = aAnYcst2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$connectionOption, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.ivfTYNl.aXYSYCVY();
                    com.paytm.android.emqx.provider.MY3jR mY3jR = this.this$0.osx7Pl0E;
                    p702x3.AAnYcst aAnYcst = this.$connectionOption;
                    this.label = 1;
                    if (mY3jR.dUI84(aAnYcst, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                if (this.this$0.osx7Pl0E.eszJ2B0a()) {
                    AAnYcst.jdF33N(this.this$0, "Connected", null, 2, null);
                } else {
                    AAnYcst.jdF33N(this.this$0, "Not Connected", null, 2, null);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(p702x3.AAnYcst aAnYcst, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$connectionOption = aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            XbU7b xbU7b = AAnYcst.this.new XbU7b(this.$connectionOption, continuation);
            xbU7b.L$0 = obj;
            return xbU7b;
        }

        /* JADX WARN: Code duplicated, block: B:36:0x009e  */
        /* JADX WARN: Code duplicated, block: B:37:0x00a6  */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00d7, code lost:
        
            if (r12.rjljd6i(r11) == r0) goto L41;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v12 */
        /* JADX WARN: Type inference failed for: r1v8, types: [com.paytm.android.emqx.service.AAnYcst] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instruction units count: 274
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.emqx.service.AAnYcst.XbU7b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Boolean> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public AAnYcst(QLaNltKD scope, p731y3.RFQ3AA8 networkClient, com.paytm.android.emqx.cache.MY3jR cache, p673w3.MY3jR configStore, p644v3.LNd998w traces, com.paytm.android.emqx.provider.MY3jR provider, p644v3.N1vNRFSd util, UjGBKKw defaultDispatcher, UjGBKKw ioDispatcher) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        Intrinsics.checkNotNullParameter(cache, "cache");
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        Intrinsics.checkNotNullParameter(traces, "traces");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(util, "util");
        Intrinsics.checkNotNullParameter(defaultDispatcher, "defaultDispatcher");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.eszJ2B0a = scope;
        this.aXYSYCVY = networkClient;
        this.eLbhX59K = cache;
        this.zDWsfFRp = configStore;
        this.ivfTYNl = traces;
        this.osx7Pl0E = provider;
        this.dUI84 = util;
        this.oZ7qYn = defaultDispatcher;
        this.rjljd6i = ioDispatcher;
        this.zPJpxWz = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this.qLLw0g = RNKsLmd.aXYSYCVY(0, 10, null, 5, null);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(scope, defaultDispatcher, null, new MY3jR(null), 2, null);
    }

    public static /* synthetic */ void jdF33N(AAnYcst aAnYcst, String str, Throwable th2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            th2 = null;
        }
        aAnYcst.wtGiK9b(str, th2);
    }

    @Override // com.paytm.android.emqx.service.MY3jR
    public void aXYSYCVY() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.eszJ2B0a, null, null, new Bv3FS(null), 3, null);
    }

    public final Object c1pvtY(p702x3.AAnYcst aAnYcst, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(this.rjljd6i, new XbU7b(aAnYcst, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.android.emqx.service.MY3jR
    public Object eLbhX59K(Continuation continuation) {
        W7Cnq5 w7Cnq5;
        if (continuation instanceof W7Cnq5) {
            w7Cnq5 = (W7Cnq5) continuation;
            int i10 = w7Cnq5.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                w7Cnq5.label = i10 - Integer.MIN_VALUE;
            } else {
                w7Cnq5 = new W7Cnq5(continuation);
            }
        } else {
            w7Cnq5 = new W7Cnq5(continuation);
        }
        Object obj = w7Cnq5.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = w7Cnq5.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            w7Cnq5.label = 1;
            if (eImdmIyv(w7Cnq5) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ((Result) obj).getValue();
        }
        return Unit.INSTANCE;
    }

    public final Object eTQUrp(Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(this.rjljd6i, new JQAVH(null), continuation);
    }

    @Override // com.paytm.android.emqx.service.MY3jR
    public boolean eszJ2B0a() {
        return this.osx7Pl0E.eszJ2B0a();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object gA0EO(List list, Continuation continuation) {
        VVpVRy vVpVRy;
        if (continuation instanceof VVpVRy) {
            vVpVRy = (VVpVRy) continuation;
            int i10 = vVpVRy.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                vVpVRy.label = i10 - Integer.MIN_VALUE;
            } else {
                vVpVRy = new VVpVRy(continuation);
            }
        } else {
            vVpVRy = new VVpVRy(continuation);
        }
        Object objDUI84 = vVpVRy.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = vVpVRy.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objDUI84);
            UjGBKKw ujGBKKw = this.rjljd6i;
            SFMiYa sFMiYa = new SFMiYa(list, null);
            vVpVRy.label = 1;
            objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKw, sFMiYa, vVpVRy);
            if (objDUI84 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objDUI84);
        }
        return ((Result) objDUI84).getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.android.emqx.service.MY3jR
    public Object ivfTYNl(Continuation continuation) {
        N1vNRFSd n1vNRFSd;
        if (continuation instanceof N1vNRFSd) {
            n1vNRFSd = (N1vNRFSd) continuation;
            int i10 = n1vNRFSd.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                n1vNRFSd.label = i10 - Integer.MIN_VALUE;
            } else {
                n1vNRFSd = new N1vNRFSd(continuation);
            }
        } else {
            n1vNRFSd = new N1vNRFSd(continuation);
        }
        Object obj = n1vNRFSd.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = n1vNRFSd.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                jdF33N(this, "[EMQX Looper] MQTT Not Connected, attempting connection", null, 2, null);
                n1vNRFSd.label = 1;
                if (sMxPLer(n1vNRFSd) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return this.osx7Pl0E.eszJ2B0a() ? new p702x3.MY3jR.C2328MY3jR(false) : x3.MY3jR.RFQ3AA8.eszJ2B0a;
        } catch (Exception e10) {
            wtGiK9b("[EMQX Looper] checkTokenAndConnect failed", e10);
            return new x3.MY3jR.AAnYcst(e10);
        }
    }

    public final p702x3.AAnYcst mK94T(String str, String str2) {
        EMQXConnConfig eMQXConnConfigAXYSYCVY = this.zDWsfFRp.aXYSYCVY();
        return new p702x3.AAnYcst(str, str2, eMQXConnConfigAXYSYCVY != null ? eMQXConnConfigAXYSYCVY.getAutomaticReconnect() : null, eMQXConnConfigAXYSYCVY != null ? eMQXConnConfigAXYSYCVY.getCleanStart() : null, eMQXConnConfigAXYSYCVY != null ? eMQXConnConfigAXYSYCVY.getAutomaticReconnectMinDelaySec() : null, eMQXConnConfigAXYSYCVY != null ? eMQXConnConfigAXYSYCVY.getAutomaticReconnectMaxDelaySec() : null, eMQXConnConfigAXYSYCVY != null ? eMQXConnConfigAXYSYCVY.getKeepAliveIntervalSec() : null, eMQXConnConfigAXYSYCVY != null ? eMQXConnConfigAXYSYCVY.getConnectionTimeoutSec() : null, eMQXConnConfigAXYSYCVY != null ? eMQXConnConfigAXYSYCVY.getMaxReconnectDelayMillis() : null, eMQXConnConfigAXYSYCVY != null ? eMQXConnConfigAXYSYCVY.getSessionExpiryIntervalSec() : null, eMQXConnConfigAXYSYCVY != null ? eMQXConnConfigAXYSYCVY.getReceiveMaximum() : null, eMQXConnConfigAXYSYCVY != null ? eMQXConnConfigAXYSYCVY.getMaximumPacketSize() : null, eMQXConnConfigAXYSYCVY != null ? eMQXConnConfigAXYSYCVY.getCustomWebSocketHeaders() : null);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00d3 A[PHI: r9
  0x00d3: PHI (r9v7 com.paytm.android.emqx.provider.AAnYcst) = 
  (r9v5 com.paytm.android.emqx.provider.AAnYcst)
  (r9v5 com.paytm.android.emqx.provider.AAnYcst)
  (r9v16 com.paytm.android.emqx.provider.AAnYcst)
 binds: [B:40:0x00c6, B:42:0x00d0, B:22:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a5, code lost:
    
        if (r10 == r1) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00e8, code lost:
    
        if (r10.emit(r2, r0) == r1) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0100, code lost:
    
        if (r10.emit(r9, r0) == r1) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object nyeBEo(com.paytm.android.emqx.provider.AAnYcst r9, kotlin.coroutines.Continuation r10) {
        /*
            Method dump skipped, instruction units count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.emqx.service.AAnYcst.nyeBEo(com.paytm.android.emqx.provider.AAnYcst, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.paytm.android.emqx.service.MY3jR
    public kotlinx.coroutines.flow.HicDZW osx7Pl0E() {
        return kotlinx.coroutines.flow.Lx1jI.eszJ2B0a(this.zPJpxWz);
    }

    public final Object sMxPLer(Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(this.rjljd6i, new LNd998w(null), continuation);
    }

    public final void wtGiK9b(String str, Throwable th2) {
        p644v3.RFQ3AA8.eszJ2B0a.eszJ2B0a("EMQXService", str, th2);
    }

    @Override // com.paytm.android.emqx.service.MY3jR
    public kotlinx.coroutines.flow.HicDZW zDWsfFRp() {
        return kotlinx.coroutines.flow.Lx1jI.eszJ2B0a(this.qLLw0g);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object eImdmIyv(Continuation continuation) {
        GU39Hcg gU39Hcg;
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
        Object objDUI84 = gU39Hcg.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = gU39Hcg.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objDUI84);
            UjGBKKw ujGBKKw = this.rjljd6i;
            HicDZW hicDZW = new HicDZW(null);
            gU39Hcg.label = 1;
            objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKw, hicDZW, gU39Hcg);
            if (objDUI84 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException(LwAUqfUpxBRxY.zCUL);
            }
            ResultKt.throwOnFailure(objDUI84);
        }
        return ((Result) objDUI84).getValue();
    }
}
