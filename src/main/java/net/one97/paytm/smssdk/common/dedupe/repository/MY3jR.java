package net.one97.paytm.smssdk.common.dedupe.repository;

import Ac.HicDZW;
import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.smssdk.common.dedupe.db.RealtimeSmsUploadDb;
import p176fn.RealtimeSmsUploadEntity;
import p207gn.SmsDedupeItem;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR {
    public static final C2024MY3jR aXYSYCVY = new C2024MY3jR(null);
    public final String eszJ2B0a = MY3jR.class.getSimpleName();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ SmsDedupeItem $smsData;
        int label;
        final /* synthetic */ MY3jR this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Context context, SmsDedupeItem smsDedupeItem, MY3jR mY3jR, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$smsData = smsDedupeItem;
            this.this$0 = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$context, this.$smsData, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            boolean z10 = true;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    p176fn.MY3jR mY3jRZDWsfFRp = RealtimeSmsUploadDb.INSTANCE.zDWsfFRp(this.$context);
                    RealtimeSmsUploadEntity realtimeSmsUploadEntity = new RealtimeSmsUploadEntity(this.$smsData);
                    this.label = 1;
                    if (mY3jRZDWsfFRp.ivfTYNl(realtimeSmsUploadEntity, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (Exception e10) {
                String unused = this.this$0.eszJ2B0a;
                HicDZW.zDWsfFRp(e10);
                z10 = false;
            }
            return Boxing.boxBoolean(z10);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Boolean> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ HashMap<String, ArrayList<Long>> $resultHashMap;
        int I$0;
        int I$1;
        Object L$0;
        int label;
        final /* synthetic */ MY3jR this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(Context context, MY3jR mY3jR, HashMap<String, ArrayList<Long>> map, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$context = context;
            this.this$0 = mY3jR;
            this.$resultHashMap = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new LNd998w(this.$context, this.this$0, this.$resultHashMap, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0040 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:19:0x0049 A[Catch: Exception -> 0x0017, TryCatch #0 {Exception -> 0x0017, blocks: (B:6:0x0013, B:17:0x0041, B:19:0x0049, B:21:0x004e, B:14:0x0030, B:13:0x0024), top: B:25:0x0007 }] */
        /* JADX WARN: Code duplicated, block: B:21:0x004e A[Catch: Exception -> 0x0017, TRY_LEAVE, TryCatch #0 {Exception -> 0x0017, blocks: (B:6:0x0013, B:17:0x0041, B:19:0x0049, B:21:0x004e, B:14:0x0030, B:13:0x0024), top: B:25:0x0007 }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x003e -> B:17:0x0041). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 1
                if (r1 == 0) goto L21
                if (r1 != r2) goto L19
                int r1 = r7.I$1
                int r3 = r7.I$0
                java.lang.Object r4 = r7.L$0
                fn.MY3jR r4 = (p176fn.MY3jR) r4
                kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> L17
                goto L41
            L17:
                r8 = move-exception
                goto L5c
            L19:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L21:
                kotlin.ResultKt.throwOnFailure(r8)
                net.one97.paytm.smssdk.common.dedupe.db.RealtimeSmsUploadDb$MY3jR r8 = net.one97.paytm.smssdk.common.dedupe.db.RealtimeSmsUploadDb.INSTANCE     // Catch: java.lang.Exception -> L17
                android.content.Context r1 = r7.$context     // Catch: java.lang.Exception -> L17
                fn.MY3jR r8 = r8.zDWsfFRp(r1)     // Catch: java.lang.Exception -> L17
                r1 = 0
                r4 = r8
                r3 = r1
                r1 = r2
            L30:
                r7.L$0 = r4     // Catch: java.lang.Exception -> L17
                r7.I$0 = r3     // Catch: java.lang.Exception -> L17
                r7.I$1 = r1     // Catch: java.lang.Exception -> L17
                r7.label = r2     // Catch: java.lang.Exception -> L17
                r8 = 1000(0x3e8, float:1.401E-42)
                java.lang.Object r8 = r4.eszJ2B0a(r8, r1, r7)     // Catch: java.lang.Exception -> L17
                if (r8 != r0) goto L41
                return r0
            L41:
                java.util.List r8 = (java.util.List) r8     // Catch: java.lang.Exception -> L17
                boolean r5 = r8.isEmpty()     // Catch: java.lang.Exception -> L17
                if (r5 == 0) goto L4e
                java.lang.Integer r8 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r3)     // Catch: java.lang.Exception -> L17
                return r8
            L4e:
                int r1 = r1 + r2
                int r5 = r8.size()     // Catch: java.lang.Exception -> L17
                int r3 = r3 + r5
                net.one97.paytm.smssdk.common.dedupe.repository.MY3jR r5 = r7.this$0     // Catch: java.lang.Exception -> L17
                java.util.HashMap<java.lang.String, java.util.ArrayList<java.lang.Long>> r6 = r7.$resultHashMap     // Catch: java.lang.Exception -> L17
                net.one97.paytm.smssdk.common.dedupe.repository.MY3jR.aXYSYCVY(r5, r8, r6)     // Catch: java.lang.Exception -> L17
                goto L30
            L5c:
                net.one97.paytm.smssdk.common.dedupe.repository.MY3jR r0 = r7.this$0
                net.one97.paytm.smssdk.common.dedupe.repository.MY3jR.eszJ2B0a(r0)
                Ac.HicDZW.zDWsfFRp(r8)
                r8 = -1
                java.lang.Integer r8 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r8)
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.smssdk.common.dedupe.repository.MY3jR.LNd998w.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Integer> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.smssdk.common.dedupe.repository.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2024MY3jR {
        public /* synthetic */ C2024MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C2024MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ Long $deleteBeforeTime;
        int label;
        final /* synthetic */ MY3jR this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Long l10, Context context, MY3jR mY3jR, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$deleteBeforeTime = l10;
            this.$context = context;
            this.this$0 = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$deleteBeforeTime, this.$context, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 != 0) {
                    if (i10 != 1 && i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                if (this.$deleteBeforeTime == null) {
                    p176fn.MY3jR mY3jRZDWsfFRp = RealtimeSmsUploadDb.INSTANCE.zDWsfFRp(this.$context);
                    this.label = 1;
                    Object objOsx7Pl0E = mY3jRZDWsfFRp.osx7Pl0E(this);
                    if (objOsx7Pl0E != coroutine_suspended) {
                        return objOsx7Pl0E;
                    }
                } else {
                    p176fn.MY3jR mY3jRZDWsfFRp2 = RealtimeSmsUploadDb.INSTANCE.zDWsfFRp(this.$context);
                    long jLongValue = this.$deleteBeforeTime.longValue();
                    this.label = 2;
                    Object objELbhX59K = mY3jRZDWsfFRp2.eLbhX59K(jLongValue, this);
                    if (objELbhX59K != coroutine_suspended) {
                        return objELbhX59K;
                    }
                }
                return coroutine_suspended;
            } catch (Exception e10) {
                String unused = this.this$0.eszJ2B0a;
                HicDZW.zDWsfFRp(e10);
                return Boxing.boxInt(-1);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Integer> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final Object eLbhX59K(Context context, SmsDedupeItem smsDedupeItem, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new AAnYcst(context, smsDedupeItem, this, null), continuation);
    }

    public final Object ivfTYNl(Context context, HashMap map, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new LNd998w(context, this, map, null), continuation);
    }

    public final void osx7Pl0E(List list, HashMap map) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            RealtimeSmsUploadEntity realtimeSmsUploadEntity = (RealtimeSmsUploadEntity) it2.next();
            ArrayList arrayList = (ArrayList) map.get(realtimeSmsUploadEntity.getSmsHash());
            if (arrayList == null) {
                arrayList = new ArrayList();
                map.put(realtimeSmsUploadEntity.getSmsHash(), arrayList);
            }
            arrayList.add(Long.valueOf(realtimeSmsUploadEntity.getSmsTimestamp()));
        }
    }

    public final Object zDWsfFRp(Context context, Long l10, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new RFQ3AA8(l10, context, this, null), continuation);
    }
}
