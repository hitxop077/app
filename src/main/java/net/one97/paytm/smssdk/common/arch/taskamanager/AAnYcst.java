package net.one97.paytm.smssdk.common.arch.taskamanager;

import android.content.Context;
import android.database.Cursor;
import androidx.work.XR9Xco;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.ZIAa4n;
import kotlinx.coroutines.flow.HicDZW;
import kotlinx.coroutines.flow.JQAVH;
import p086cn.TaskSummaryEventModel;
import p482pn.Payload;
import p482pn.SmsRegexV2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AAnYcst extends net.one97.paytm.smssdk.common.arch.taskamanager.N1vNRFSd {
    public static final /* synthetic */ KProperty[] ivfTYNl = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(AAnYcst.class, "taskManagerRepo", "getTaskManagerRepo$smssdk_release()Lnet/one97/paytm/smssdk/common/arch/taskamanager/SmsDeferredTaskRepository;", 0))};
    public final String eLbhX59K;
    public final p086cn.MY3jR zDWsfFRp;

    /* JADX INFO: renamed from: net.one97.paytm.smssdk.common.arch.taskamanager.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class C2018AAnYcst extends ContinuationImpl {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C2018AAnYcst(Continuation<? super C2018AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.uTIfLNK0(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ p116dn.MY3jR $task;
        Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: net.one97.paytm.smssdk.common.arch.taskamanager.AAnYcst$LNd998w$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2019AAnYcst extends SuspendLambda implements Function3 {
            final /* synthetic */ Cursor $cursor;
            final /* synthetic */ List<Payload> $smsList;
            final /* synthetic */ p086cn.LNd998w $smsTaskAnalytics;
            final /* synthetic */ p116dn.MY3jR $task;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ AAnYcst this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C2019AAnYcst(AAnYcst aAnYcst, p116dn.MY3jR mY3jR, List<Payload> list, p086cn.LNd998w lNd998w, Cursor cursor, Continuation<? super C2019AAnYcst> continuation) {
                super(3, continuation);
                this.this$0 = aAnYcst;
                this.$task = mY3jR;
                this.$smsList = list;
                this.$smsTaskAnalytics = lNd998w;
                this.$cursor = cursor;
            }

            /* JADX WARN: Code restructure failed: missing block: B:13:0x003c, code lost:
            
                if (r6.q1ORKN(r1, r2, r4, r5) == r0) goto L17;
             */
            /* JADX WARN: Code restructure failed: missing block: B:16:0x0057, code lost:
            
                if (r1.eszJ2B0a(r6, r5) == r0) goto L17;
             */
            /* JADX WARN: Code restructure failed: missing block: B:17:0x0059, code lost:
            
                return r0;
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
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1b
                    if (r1 == r3) goto L17
                    if (r1 != r2) goto Lf
                    goto L17
                Lf:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r0)
                    throw r6
                L17:
                    kotlin.ResultKt.throwOnFailure(r6)
                    goto L5a
                L1b:
                    kotlin.ResultKt.throwOnFailure(r6)
                    java.lang.Object r6 = r5.L$0
                    java.lang.Throwable r6 = (java.lang.Throwable) r6
                    if (r6 != 0) goto L3f
                    net.one97.paytm.smssdk.common.arch.taskamanager.AAnYcst r6 = r5.this$0
                    r6.osx7Pl0E()
                    dn.MY3jR r6 = r5.$task
                    r6.getName()
                    net.one97.paytm.smssdk.common.arch.taskamanager.AAnYcst r6 = r5.this$0
                    dn.MY3jR r1 = r5.$task
                    java.util.List<pn.HicDZW> r2 = r5.$smsList
                    cn.LNd998w r4 = r5.$smsTaskAnalytics
                    r5.label = r3
                    java.lang.Object r6 = r6.q1ORKN(r1, r2, r4, r5)
                    if (r6 != r0) goto L5a
                    goto L59
                L3f:
                    net.one97.paytm.smssdk.common.arch.taskamanager.AAnYcst r1 = r5.this$0
                    r1.osx7Pl0E()
                    dn.MY3jR r1 = r5.$task
                    r1.getName()
                    r6.getMessage()
                    Ac.HicDZW.zDWsfFRp(r6)
                    dn.MY3jR r1 = r5.$task
                    r5.label = r2
                    java.lang.Object r6 = r1.eszJ2B0a(r6, r5)
                    if (r6 != r0) goto L5a
                L59:
                    return r0
                L5a:
                    android.database.Cursor r6 = r5.$cursor
                    if (r6 == 0) goto L61
                    r6.close()
                L61:
                    kotlin.Unit r6 = kotlin.Unit.INSTANCE
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.smssdk.common.arch.taskamanager.AAnYcst.LNd998w.C2019AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(JQAVH jqavh, Throwable th2, Continuation<? super Unit> continuation) {
                C2019AAnYcst c2019AAnYcst = new C2019AAnYcst(this.this$0, this.$task, this.$smsList, this.$smsTaskAnalytics, this.$cursor, continuation);
                c2019AAnYcst.L$0 = th2;
                return c2019AAnYcst.invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.smssdk.common.arch.taskamanager.AAnYcst$LNd998w$LNd998w, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2020LNd998w implements JQAVH {
            public final /* synthetic */ List njNibPNp;

            public C2020LNd998w(List list) {
                this.njNibPNp = list;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Payload payload, Continuation continuation) {
                this.njNibPNp.add(payload);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ p116dn.MY3jR $task;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(p116dn.MY3jR mY3jR, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$task = mY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$task, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    p116dn.MY3jR mY3jR = this.$task;
                    this.label = 1;
                    if (mY3jR.eLbhX59K(this) == coroutine_suspended) {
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
        public static final class N1vNRFSd implements HicDZW {
            public final /* synthetic */ p116dn.MY3jR gmzPK;
            public final /* synthetic */ HicDZW njNibPNp;
            public final /* synthetic */ AAnYcst vo5p9AUA;
            public final /* synthetic */ p086cn.LNd998w zYD7SXW6;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR implements JQAVH {
                public final /* synthetic */ p116dn.MY3jR gmzPK;
                public final /* synthetic */ JQAVH njNibPNp;
                public final /* synthetic */ AAnYcst vo5p9AUA;
                public final /* synthetic */ p086cn.LNd998w zYD7SXW6;

                /* JADX INFO: renamed from: net.one97.paytm.smssdk.common.arch.taskamanager.AAnYcst$LNd998w$N1vNRFSd$MY3jR$MY3jR, reason: collision with other inner class name */
                public static final class C2021MY3jR extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public C2021MY3jR(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return MY3jR.this.emit(null, this);
                    }
                }

                public MY3jR(JQAVH jqavh, AAnYcst aAnYcst, p116dn.MY3jR mY3jR, p086cn.LNd998w lNd998w) {
                    this.njNibPNp = jqavh;
                    this.vo5p9AUA = aAnYcst;
                    this.gmzPK = mY3jR;
                    this.zYD7SXW6 = lNd998w;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                /* JADX WARN: Code restructure failed: missing block: B:23:0x0070, code lost:
                
                    if (r10.emit(r2, r0) == r1) goto L24;
                 */
                @Override // kotlinx.coroutines.flow.JQAVH
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object emit(java.lang.Object r10, kotlin.coroutines.Continuation r11) {
                    /*
                        r9 = this;
                        boolean r0 = r11 instanceof net.one97.paytm.smssdk.common.arch.taskamanager.AAnYcst.LNd998w.N1vNRFSd.MY3jR.C2021MY3jR
                        if (r0 == 0) goto L13
                        r0 = r11
                        net.one97.paytm.smssdk.common.arch.taskamanager.AAnYcst$LNd998w$N1vNRFSd$MY3jR$MY3jR r0 = (net.one97.paytm.smssdk.common.arch.taskamanager.AAnYcst.LNd998w.N1vNRFSd.MY3jR.C2021MY3jR) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        net.one97.paytm.smssdk.common.arch.taskamanager.AAnYcst$LNd998w$N1vNRFSd$MY3jR$MY3jR r0 = new net.one97.paytm.smssdk.common.arch.taskamanager.AAnYcst$LNd998w$N1vNRFSd$MY3jR$MY3jR
                        r0.<init>(r11)
                    L18:
                        java.lang.Object r11 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        r3 = 2
                        r4 = 1
                        if (r2 == 0) goto L3e
                        if (r2 == r4) goto L34
                        if (r2 != r3) goto L2c
                        kotlin.ResultKt.throwOnFailure(r11)
                        goto L73
                    L2c:
                        java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                        java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                        r10.<init>(r11)
                        throw r10
                    L34:
                        java.lang.Object r10 = r0.L$1
                        kotlinx.coroutines.flow.JQAVH r10 = (kotlinx.coroutines.flow.JQAVH) r10
                        java.lang.Object r2 = r0.L$0
                        kotlin.ResultKt.throwOnFailure(r11)
                        goto L5d
                    L3e:
                        kotlin.ResultKt.throwOnFailure(r11)
                        kotlinx.coroutines.flow.JQAVH r11 = r9.njNibPNp
                        r2 = r10
                        pn.HicDZW r2 = (p482pn.Payload) r2
                        net.one97.paytm.smssdk.common.arch.taskamanager.AAnYcst r5 = r9.vo5p9AUA
                        dn.MY3jR r6 = r9.gmzPK
                        cn.LNd998w r7 = r9.zYD7SXW6
                        r0.L$0 = r10
                        r0.L$1 = r11
                        r0.label = r4
                        java.lang.Object r2 = r5.uTIfLNK0(r6, r2, r7, r0)
                        if (r2 != r1) goto L59
                        goto L72
                    L59:
                        r8 = r2
                        r2 = r10
                        r10 = r11
                        r11 = r8
                    L5d:
                        java.lang.Boolean r11 = (java.lang.Boolean) r11
                        boolean r11 = r11.booleanValue()
                        if (r11 == 0) goto L73
                        r11 = 0
                        r0.L$0 = r11
                        r0.L$1 = r11
                        r0.label = r3
                        java.lang.Object r10 = r10.emit(r2, r0)
                        if (r10 != r1) goto L73
                    L72:
                        return r1
                    L73:
                        kotlin.Unit r10 = kotlin.Unit.INSTANCE
                        return r10
                    */
                    throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.smssdk.common.arch.taskamanager.AAnYcst.LNd998w.N1vNRFSd.MY3jR.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public N1vNRFSd(HicDZW hicDZW, AAnYcst aAnYcst, p116dn.MY3jR mY3jR, p086cn.LNd998w lNd998w) {
                this.njNibPNp = hicDZW;
                this.vo5p9AUA = aAnYcst;
                this.gmzPK = mY3jR;
                this.zYD7SXW6 = lNd998w;
            }

            @Override // kotlinx.coroutines.flow.HicDZW
            public Object collect(JQAVH jqavh, Continuation continuation) {
                Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends SuspendLambda implements Function3 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ AAnYcst this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RFQ3AA8(AAnYcst aAnYcst, Continuation<? super RFQ3AA8> continuation) {
                super(3, continuation);
                this.this$0 = aAnYcst;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Throwable th2 = (Throwable) this.L$0;
                this.this$0.osx7Pl0E();
                th2.getMessage();
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(JQAVH jqavh, Throwable th2, Continuation<? super Unit> continuation) {
                RFQ3AA8 rfq3aa8 = new RFQ3AA8(this.this$0, continuation);
                rfq3aa8.L$0 = th2;
                return rfq3aa8.invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class XbU7b extends SuspendLambda implements Function2 {
            final /* synthetic */ p116dn.MY3jR $task;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public XbU7b(p116dn.MY3jR mY3jR, Continuation<? super XbU7b> continuation) {
                super(2, continuation);
                this.$task = mY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new XbU7b(this.$task, continuation);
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
                p116dn.MY3jR mY3jR = this.$task;
                this.label = 1;
                Object objDUI84 = mY3jR.dUI84(this);
                return objDUI84 == coroutine_suspended ? coroutine_suspended : objDUI84;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super SmsRegexV2> continuation) {
                return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(p116dn.MY3jR mY3jR, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$task = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new LNd998w(this.$task, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:33:0x00bc  */
        /* JADX WARN: Code duplicated, block: B:38:0x00f6  */
        /* JADX WARN: Code duplicated, block: B:40:0x00fe  */
        /* JADX WARN: Code duplicated, block: B:44:0x0106  */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x00ef, code lost:
        
            if (r0.eszJ2B0a(r3, r16) == r2) goto L52;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x0187, code lost:
        
            if (r0.collect(r4, r16) == r2) goto L52;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x019c, code lost:
        
            if (r3.eszJ2B0a(r0, r16) == r2) goto L52;
         */
        /* JADX WARN: Instruction removed from duplicated block: B:33:0x00bc, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:38:0x00f6, please report this as an issue */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r17) {
            /*
                Method dump skipped, instruction units count: 418
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.smssdk.common.arch.taskamanager.AAnYcst.LNd998w.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class MY3jR extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.q1ORKN(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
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
            return AAnYcst.this.mTWLV(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $failureReason;
        final /* synthetic */ p116dn.MY3jR $task;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(p116dn.MY3jR mY3jR, String str, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$task = mY3jR;
            this.$failureReason = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$task, this.$failureReason, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$task.osx7Pl0E(this.$failureReason);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class W7Cnq5 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.rJCQt16(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ long $tasksStartTime;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(long j10, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$tasksStartTime = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new XbU7b(this.$tasksStartTime, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0057, code lost:
        
            if (r1.qLLw0g(r6, r5) == r0) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x006f, code lost:
        
            if (r6.rJCQt16(r5) == r0) goto L27;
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
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L25
                if (r1 == r4) goto L21
                if (r1 == r3) goto L1d
                if (r1 != r2) goto L15
                kotlin.ResultKt.throwOnFailure(r6)
                goto L72
            L15:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1d:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L5a
            L21:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L37
            L25:
                kotlin.ResultKt.throwOnFailure(r6)
                net.one97.paytm.smssdk.common.arch.taskamanager.AAnYcst r6 = net.one97.paytm.smssdk.common.arch.taskamanager.AAnYcst.this
                android.content.Context r1 = r6.eLbhX59K()
                r5.label = r4
                java.lang.Object r6 = r6.zDWsfFRp(r1, r5)
                if (r6 != r0) goto L37
                goto L71
            L37:
                cn.RFQ3AA8 r6 = (p086cn.RFQ3AA8) r6
                boolean r1 = r6.eszJ2B0a()
                if (r1 != 0) goto L67
                net.one97.paytm.smssdk.common.arch.taskamanager.AAnYcst r1 = net.one97.paytm.smssdk.common.arch.taskamanager.AAnYcst.this
                r1.osx7Pl0E()
                r6.aXYSYCVY()
                net.one97.paytm.smssdk.common.arch.taskamanager.AAnYcst r1 = net.one97.paytm.smssdk.common.arch.taskamanager.AAnYcst.this
                java.lang.String r6 = r6.aXYSYCVY()
                if (r6 != 0) goto L51
                java.lang.String r6 = ""
            L51:
                r5.label = r3
                java.lang.Object r6 = r1.qLLw0g(r6, r5)
                if (r6 != r0) goto L5a
                goto L71
            L5a:
                net.one97.paytm.smssdk.common.arch.taskamanager.AAnYcst r6 = net.one97.paytm.smssdk.common.arch.taskamanager.AAnYcst.this
                r6.osx7Pl0E()
                java.lang.System.currentTimeMillis()
                androidx.work.XR9Xco$MY3jR r6 = androidx.work.XR9Xco.MY3jR.eLbhX59K()
                return r6
            L67:
                net.one97.paytm.smssdk.common.arch.taskamanager.AAnYcst r6 = net.one97.paytm.smssdk.common.arch.taskamanager.AAnYcst.this
                r5.label = r2
                java.lang.Object r6 = r6.rJCQt16(r5)
                if (r6 != r0) goto L72
            L71:
                return r0
            L72:
                net.one97.paytm.smssdk.common.arch.taskamanager.AAnYcst r6 = net.one97.paytm.smssdk.common.arch.taskamanager.AAnYcst.this
                net.one97.paytm.smssdk.common.arch.taskamanager.RFQ3AA8 r6 = r6.oZ7qYn()
                long r0 = r5.$tasksStartTime
                r6.aXYSYCVY(r0)
                androidx.work.XR9Xco$MY3jR r6 = androidx.work.XR9Xco.MY3jR.eLbhX59K()
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.smssdk.common.arch.taskamanager.AAnYcst.XbU7b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super XR9Xco.MY3jR> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AAnYcst(final p116dn.RFQ3AA8 source) {
        super(source);
        Intrinsics.checkNotNullParameter(source, "source");
        this.eLbhX59K = "SmsDeferredTaskManager";
        this.zDWsfFRp = new p086cn.MY3jR(new Function0() { // from class: net.one97.paytm.smssdk.common.arch.taskamanager.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AAnYcst.jAM6dcNA(this.njNibPNp, source);
            }
        });
    }

    public static final net.one97.paytm.smssdk.common.arch.taskamanager.RFQ3AA8 jAM6dcNA(AAnYcst aAnYcst, p116dn.RFQ3AA8 rfq3aa8) {
        Context applicationContext = aAnYcst.eLbhX59K().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return new net.one97.paytm.smssdk.common.arch.taskamanager.RFQ3AA8(applicationContext, rfq3aa8);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object mTWLV(Continuation continuation) {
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
        Object objDUI84 = n1vNRFSd.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = n1vNRFSd.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objDUI84);
            osx7Pl0E();
            long jCurrentTimeMillis = System.currentTimeMillis();
            ZIAa4n zIAa4nIvfTYNl = net.one97.paytm.smssdk.fraud.work.AAnYcst.eszJ2B0a.ivfTYNl();
            XbU7b xbU7b = new XbU7b(jCurrentTimeMillis, null);
            n1vNRFSd.label = 1;
            objDUI84 = kotlinx.coroutines.HicDZW.dUI84(zIAa4nIvfTYNl, xbU7b, n1vNRFSd);
            if (objDUI84 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objDUI84);
        }
        Intrinsics.checkNotNullExpressionValue(objDUI84, "withContext(...)");
        return objDUI84;
    }

    public final net.one97.paytm.smssdk.common.arch.taskamanager.RFQ3AA8 oZ7qYn() {
        return (net.one97.paytm.smssdk.common.arch.taskamanager.RFQ3AA8) this.zDWsfFRp.getValue(this, ivfTYNl[0]);
    }

    @Override // net.one97.paytm.smssdk.common.arch.taskamanager.N1vNRFSd
    public String osx7Pl0E() {
        return this.eLbhX59K;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0091, code lost:
    
        if (r2.zDWsfFRp(r8, r0) == r1) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object q1ORKN(p116dn.MY3jR r8, java.util.List r9, p086cn.LNd998w r10, kotlin.coroutines.Continuation r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof net.one97.paytm.smssdk.common.arch.taskamanager.AAnYcst.MY3jR
            if (r0 == 0) goto L13
            r0 = r11
            net.one97.paytm.smssdk.common.arch.taskamanager.AAnYcst$MY3jR r0 = (net.one97.paytm.smssdk.common.arch.taskamanager.AAnYcst.MY3jR) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            net.one97.paytm.smssdk.common.arch.taskamanager.AAnYcst$MY3jR r0 = new net.one97.paytm.smssdk.common.arch.taskamanager.AAnYcst$MY3jR
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L46
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r11)
            goto L94
        L2c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L34:
            long r8 = r0.J$0
            java.lang.Object r10 = r0.L$2
            cn.LNd998w r10 = (p086cn.LNd998w) r10
            java.lang.Object r2 = r0.L$1
            dn.MY3jR r2 = (p116dn.MY3jR) r2
            java.lang.Object r4 = r0.L$0
            net.one97.paytm.smssdk.common.arch.taskamanager.AAnYcst r4 = (net.one97.paytm.smssdk.common.arch.taskamanager.AAnYcst) r4
            kotlin.ResultKt.throwOnFailure(r11)
            goto L6f
        L46:
            kotlin.ResultKt.throwOnFailure(r11)
            r7.osx7Pl0E()
            r8.getName()
            r9.size()
            long r5 = java.lang.System.nanoTime()
            cn.N1vNRFSd r11 = new cn.N1vNRFSd
            r11.<init>(r9, r10)
            r0.L$0 = r7
            r0.L$1 = r8
            r0.L$2 = r10
            r0.J$0 = r5
            r0.label = r4
            java.lang.Object r9 = r8.oZ7qYn(r11, r0)
            if (r9 != r1) goto L6c
            goto L93
        L6c:
            r4 = r7
            r2 = r8
            r8 = r5
        L6f:
            long r5 = java.lang.System.nanoTime()
            long r5 = r5 - r8
            r10.n84TFkA9(r5)
            r10.eszJ2B0a()
            r4.osx7Pl0E()
            r10.toString()
            cn.XbU7b r8 = r4.rjljd6i(r10)
            r9 = 0
            r0.L$0 = r9
            r0.L$1 = r9
            r0.L$2 = r9
            r0.label = r3
            java.lang.Object r8 = r2.zDWsfFRp(r8, r0)
            if (r8 != r1) goto L94
        L93:
            return r1
        L94:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.smssdk.common.arch.taskamanager.AAnYcst.q1ORKN(dn.MY3jR, java.util.List, cn.LNd998w, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public Object qLLw0g(String str, Continuation continuation) {
        List listZPJpxWz = zPJpxWz();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listZPJpxWz, 10));
        Iterator it2 = listZPJpxWz.iterator();
        while (it2.hasNext()) {
            arrayList.add(uYRSwDm((p116dn.MY3jR) it2.next(), str));
        }
        osx7Pl0E();
        arrayList.size();
        Object objELbhX59K = kotlinx.coroutines.XbU7b.eLbhX59K(arrayList, continuation);
        return objELbhX59K == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objELbhX59K : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object rJCQt16(Continuation continuation) {
        W7Cnq5 w7Cnq5;
        AAnYcst aAnYcst;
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
            try {
                List listZPJpxWz = zPJpxWz();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listZPJpxWz) {
                    if (((p116dn.MY3jR) obj2).rjljd6i()) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(yxejkub((p116dn.MY3jR) it2.next()));
                }
                osx7Pl0E();
                arrayList2.size();
                w7Cnq5.L$0 = this;
                w7Cnq5.label = 1;
                if (kotlinx.coroutines.XbU7b.eLbhX59K(arrayList2, w7Cnq5) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                aAnYcst = this;
            } catch (Exception e10) {
                e = e10;
                aAnYcst = this;
                aAnYcst.osx7Pl0E();
                e.getMessage();
                Ac.HicDZW.zDWsfFRp(e);
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aAnYcst = (AAnYcst) w7Cnq5.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Exception e11) {
                e = e11;
                aAnYcst.osx7Pl0E();
                e.getMessage();
                Ac.HicDZW.zDWsfFRp(e);
            }
        }
        aAnYcst.osx7Pl0E();
        return Unit.INSTANCE;
    }

    public final TaskSummaryEventModel rjljd6i(p086cn.LNd998w smsTaskAnalytics) {
        Intrinsics.checkNotNullParameter(smsTaskAnalytics, "smsTaskAnalytics");
        String str = "Summary-" + smsTaskAnalytics.uYRSwDm();
        String strRjljd6i = smsTaskAnalytics.rjljd6i();
        int iRJCQt16 = smsTaskAnalytics.rJCQt16();
        return new TaskSummaryEventModel(smsTaskAnalytics.oZ7qYn(), smsTaskAnalytics.dUI84(), 0, null, Integer.valueOf(iRJCQt16), strRjljd6i, Long.valueOf(smsTaskAnalytics.ivfTYNl()), Long.valueOf(smsTaskAnalytics.zDWsfFRp()), null, str, null, smsTaskAnalytics.qLLw0g(), Long.valueOf(smsTaskAnalytics.osx7Pl0E()), Integer.valueOf(smsTaskAnalytics.q1ORKN() - smsTaskAnalytics.uTIfLNK0()), Long.valueOf(smsTaskAnalytics.zPJpxWz()), Long.valueOf(smsTaskAnalytics.aXYSYCVY()), Long.valueOf(smsTaskAnalytics.eLbhX59K()), null, null, null, null, 1967372, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object uTIfLNK0(p116dn.MY3jR mY3jR, Payload payload, p086cn.LNd998w lNd998w, Continuation continuation) {
        C2018AAnYcst c2018AAnYcst;
        long j10;
        if (continuation instanceof C2018AAnYcst) {
            c2018AAnYcst = (C2018AAnYcst) continuation;
            int i10 = c2018AAnYcst.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2018AAnYcst.label = i10 - Integer.MIN_VALUE;
            } else {
                c2018AAnYcst = new C2018AAnYcst(continuation);
            }
        } else {
            c2018AAnYcst = new C2018AAnYcst(continuation);
        }
        Object objIvfTYNl = c2018AAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c2018AAnYcst.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objIvfTYNl);
            lNd998w.sMxPLer(lNd998w.q1ORKN() + 1);
            long jNanoTime = System.nanoTime();
            c2018AAnYcst.L$0 = lNd998w;
            c2018AAnYcst.J$0 = jNanoTime;
            c2018AAnYcst.label = 1;
            objIvfTYNl = mY3jR.ivfTYNl(payload, c2018AAnYcst);
            if (objIvfTYNl == coroutine_suspended) {
                return coroutine_suspended;
            }
            j10 = jNanoTime;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = c2018AAnYcst.J$0;
            lNd998w = (p086cn.LNd998w) c2018AAnYcst.L$0;
            ResultKt.throwOnFailure(objIvfTYNl);
        }
        boolean zBooleanValue = ((Boolean) objIvfTYNl).booleanValue();
        long jNanoTime2 = System.nanoTime() - j10;
        if (zBooleanValue) {
            lNd998w.c1pvtY(lNd998w.uTIfLNK0() + 1);
        }
        lNd998w.nyeBEo(lNd998w.jAM6dcNA().copy(Boxing.boxLong(((Number) lNd998w.jAM6dcNA().getFirst()).longValue() + jNanoTime2), Boxing.boxLong(((Number) lNd998w.jAM6dcNA().getSecond()).longValue() + 1)));
        return Boxing.boxBoolean(zBooleanValue);
    }

    public final IDClkQ0 uYRSwDm(p116dn.MY3jR task, String failureReason) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(failureReason, "failureReason");
        return Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.eszJ2B0a()), null, null, new RFQ3AA8(task, failureReason, null), 3, null);
    }

    public final IDClkQ0 yxejkub(p116dn.MY3jR task) {
        Intrinsics.checkNotNullParameter(task, "task");
        return Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.eszJ2B0a()), null, null, new LNd998w(task, null), 3, null);
    }

    public List zPJpxWz() {
        return oZ7qYn().eszJ2B0a();
    }
}
