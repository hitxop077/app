package com.paytm.android.chat.data.repository.datastores.local;

import androidx.paging.CWlPQz9u;
import androidx.paging.ECK8f;
import androidx.paging.Kuh1mAB7;
import androidx.paging.YcaGN;
import com.paytm.android.chat.bean.BehaviourType;
import com.paytm.android.chat.bean.ChannelMetaData;
import com.paytm.android.chat.data.db.room.dao.DuA2vx;
import com.paytm.android.chat.data.db.room.dao.FOuNY;
import com.paytm.android.chat.data.db.room.dao.HTDmd;
import com.paytm.android.chat.data.db.room.dao.IJQvNt;
import com.paytm.android.chat.data.db.room.dao.KeEzd6Yp;
import com.paytm.android.chat.data.db.room.dao.PNhZ1c;
import com.paytm.android.chat.data.db.room.dao.SiyNFU;
import com.paytm.android.chat.data.db.room.entry.DBUserEntry;
import com.paytm.android.chat.data.db.room.entry.MarkAsReadUpdateState;
import com.paytm.android.chat.data.mapper.MessageMapper;
import com.paytm.android.chat.data.models.messages.ChatMessageDataModel;
import com.paytm.android.chat.data.models.sync.base.CPCSyncState;
import com.paytm.android.chat.data.models.users.payments.MobileNumberChatPayeeUser;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.common.entity.chat.moneytransfer.BankChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.CustomerChatPayeeUser;
import p217h2.ChannelPayStatusFilter;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst implements com.paytm.android.chat.data.repository.datastores.local.N1vNRFSd {
    public final PNhZ1c aXYSYCVY;
    public final Map bsO5Vo;
    public final HTDmd dUI84;
    public final KeEzd6Yp eLbhX59K;
    public final FOuNY eszJ2B0a;
    public final com.paytm.android.chat.data.db.room.dao.Gyx10a ivfTYNl;
    public final p217h2.GMtmhHQ jAM6dcNA;
    public final String mTWLV;
    public final boolean n84TFkA9;
    public final SiyNFU oZ7qYn;
    public final com.paytm.android.chat.data.db.room.dao.MY3jR osx7Pl0E;
    public final boolean oyaOvpOs;
    public final MessageMapper.MY3jR q1ORKN;
    public final com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR qLLw0g;
    public final ChannelPayStatusFilter rJCQt16;
    public final IJQvNt rjljd6i;
    public final boolean rtsRj;
    public final boolean sMxPLer;
    public final com.paytm.android.chat.data.MY3jR uTIfLNK0;
    public final kotlinx.coroutines.UjGBKKw uYRSwDm;
    public final kotlinx.coroutines.UjGBKKw yxejkub;
    public final DuA2vx zDWsfFRp;
    public final R2.N1vNRFSd zPJpxWz;

    /* JADX INFO: renamed from: com.paytm.android.chat.data.repository.datastores.local.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class C0952AAnYcst extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C0952AAnYcst(Continuation<? super C0952AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.oqgjooY(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class AXWzg4r extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AXWzg4r(Continuation<? super AXWzg4r> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.z3luKc(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class AfGFIA extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AfGFIA(Continuation<? super AfGFIA> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.baBvqf(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class AliKj1I extends SuspendLambda implements Function2 {
        final /* synthetic */ List $channelCustomTypes$inlined;
        final /* synthetic */ Ref.BooleanRef $firstEmission;
        final /* synthetic */ int $limit$inlined;
        final /* synthetic */ String $query$inlined;
        final /* synthetic */ Ref.LongRef $startTime;
        final /* synthetic */ CJRCommonNetworkCall.VerticalId $verticalId$inlined;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ AAnYcst this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AliKj1I(Ref.BooleanRef booleanRef, Ref.LongRef longRef, Continuation continuation, int i10, AAnYcst aAnYcst, CJRCommonNetworkCall.VerticalId verticalId, String str, List list) {
            super(2, continuation);
            this.$firstEmission = booleanRef;
            this.$startTime = longRef;
            this.$limit$inlined = i10;
            this.this$0 = aAnYcst;
            this.$verticalId$inlined = verticalId;
            this.$query$inlined = str;
            this.$channelCustomTypes$inlined = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AliKj1I aliKj1I = new AliKj1I(this.$firstEmission, this.$startTime, continuation, this.$limit$inlined, this.this$0, this.$verticalId$inlined, this.$query$inlined, this.$channelCustomTypes$inlined);
            aliKj1I.L$0 = obj;
            return aliKj1I;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke((List<? extends p613u2.MY3jR>) obj, (Continuation<? super Unit>) obj2);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Object obj2 = this.L$0;
            Ref.BooleanRef booleanRef = this.$firstEmission;
            if (booleanRef.element) {
                booleanRef.element = false;
                com.paytm.android.chat.utils.SFMiYa.eszJ2B0a();
                long j10 = this.$startTime.element;
                T2.MY3jR mY3jR = T2.MY3jR.eszJ2B0a;
                mY3jR.ydGaB1bU(this.$limit$inlined);
                this.this$0.qLLw0g();
                mY3jR.zPJpxWz(this.$verticalId$inlined, this.$limit$inlined, this.$query$inlined.length(), this.$channelCustomTypes$inlined.size());
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(List<? extends p613u2.MY3jR> list, Continuation<? super Unit> continuation) {
            return ((AliKj1I) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class Bv3FS extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public Bv3FS(Continuation<? super Bv3FS> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.m7KrVcu(0L, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class EY5bX extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public EY5bX(Continuation<? super EY5bX> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.gOqrBax(0L, false, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class GMtmhHQ extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public GMtmhHQ(Continuation<? super GMtmhHQ> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            GMtmhHQ gMtmhHQ = new GMtmhHQ(continuation);
            gMtmhHQ.L$0 = obj;
            return gMtmhHQ;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return p672w2.U080F.pXVfQS.aXYSYCVY((p613u2.MY3jR) this.L$0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(p613u2.MY3jR mY3jR, Continuation<? super p672w2.U080F> continuation) {
            return ((GMtmhHQ) create(mY3jR, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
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
            return AAnYcst.this.aB0u11(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class Gyx10a extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public Gyx10a(Continuation<? super Gyx10a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.q1ORKN(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class H8UuVVi implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;
        public final /* synthetic */ AAnYcst vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;
            public final /* synthetic */ AAnYcst vo5p9AUA;

            /* JADX INFO: renamed from: com.paytm.android.chat.data.repository.datastores.local.AAnYcst$H8UuVVi$MY3jR$MY3jR, reason: collision with other inner class name */
            public static final class C0953MY3jR extends ContinuationImpl {
                Object L$0;
                int label;
                /* synthetic */ Object result;

                public C0953MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return MY3jR.this.emit(null, this);
                }
            }

            public MY3jR(kotlinx.coroutines.flow.JQAVH jqavh, AAnYcst aAnYcst) {
                this.njNibPNp = jqavh;
                this.vo5p9AUA = aAnYcst;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Code restructure failed: missing block: B:24:0x006b, code lost:
            
                if (r8.emit(r7, r0) == r1) goto L25;
             */
            @Override // kotlinx.coroutines.flow.JQAVH
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                /*
                    r6 = this;
                    boolean r0 = r8 instanceof com.paytm.android.chat.data.repository.datastores.local.AAnYcst.H8UuVVi.MY3jR.C0953MY3jR
                    if (r0 == 0) goto L13
                    r0 = r8
                    com.paytm.android.chat.data.repository.datastores.local.AAnYcst$H8UuVVi$MY3jR$MY3jR r0 = (com.paytm.android.chat.data.repository.datastores.local.AAnYcst.H8UuVVi.MY3jR.C0953MY3jR) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.label = r1
                    goto L18
                L13:
                    com.paytm.android.chat.data.repository.datastores.local.AAnYcst$H8UuVVi$MY3jR$MY3jR r0 = new com.paytm.android.chat.data.repository.datastores.local.AAnYcst$H8UuVVi$MY3jR$MY3jR
                    r0.<init>(r8)
                L18:
                    java.lang.Object r8 = r0.result
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r0.label
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L3c
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    kotlin.ResultKt.throwOnFailure(r8)
                    goto L6e
                L2c:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L34:
                    java.lang.Object r7 = r0.L$0
                    kotlinx.coroutines.flow.JQAVH r7 = (kotlinx.coroutines.flow.JQAVH) r7
                    kotlin.ResultKt.throwOnFailure(r8)
                    goto L5f
                L3c:
                    kotlin.ResultKt.throwOnFailure(r8)
                    kotlinx.coroutines.flow.JQAVH r8 = r6.njNibPNp
                    u2.MY3jR r7 = (p613u2.MY3jR) r7
                    w2.U080F$AAnYcst r2 = p672w2.U080F.pXVfQS
                    w2.U080F r7 = r2.aXYSYCVY(r7)
                    boolean r2 = r7.oZuW0()
                    if (r2 != 0) goto L62
                    com.paytm.android.chat.data.repository.datastores.local.AAnYcst r2 = r6.vo5p9AUA
                    r0.L$0 = r8
                    r0.label = r4
                    java.lang.Object r7 = com.paytm.android.chat.data.repository.datastores.local.AAnYcst.ivfTYNl(r2, r7, r0)
                    if (r7 != r1) goto L5c
                    goto L6d
                L5c:
                    r5 = r8
                    r8 = r7
                    r7 = r5
                L5f:
                    r5 = r8
                    r8 = r7
                    r7 = r5
                L62:
                    r2 = 0
                    r0.L$0 = r2
                    r0.label = r3
                    java.lang.Object r7 = r8.emit(r7, r0)
                    if (r7 != r1) goto L6e
                L6d:
                    return r1
                L6e:
                    kotlin.Unit r7 = kotlin.Unit.INSTANCE
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.data.repository.datastores.local.AAnYcst.H8UuVVi.MY3jR.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public H8UuVVi(kotlinx.coroutines.flow.HicDZW hicDZW, AAnYcst aAnYcst) {
            this.njNibPNp = hicDZW;
            this.vo5p9AUA = aAnYcst;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh, this.vo5p9AUA), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class HicDZW extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public HicDZW(Continuation<? super HicDZW> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.zlPyDfl(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class I1KGSb0S extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public I1KGSb0S(Continuation<? super I1KGSb0S> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.rrOpSI(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class IMpOqqn implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;

            /* JADX INFO: renamed from: com.paytm.android.chat.data.repository.datastores.local.AAnYcst$IMpOqqn$MY3jR$MY3jR, reason: collision with other inner class name */
            public static final class C0954MY3jR extends ContinuationImpl {
                Object L$0;
                int label;
                /* synthetic */ Object result;

                public C0954MY3jR(Continuation continuation) {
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
                C0954MY3jR c0954MY3jR;
                if (continuation instanceof C0954MY3jR) {
                    c0954MY3jR = (C0954MY3jR) continuation;
                    int i10 = c0954MY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0954MY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        c0954MY3jR = new C0954MY3jR(continuation);
                    }
                } else {
                    c0954MY3jR = new C0954MY3jR(continuation);
                }
                Object obj2 = c0954MY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = c0954MY3jR.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                    List list = (List) obj;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(p672w2.U080F.pXVfQS.aXYSYCVY((p613u2.MY3jR) it2.next()));
                    }
                    c0954MY3jR.label = 1;
                    if (jqavh.emit(arrayList, c0954MY3jR) == coroutine_suspended) {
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

        public IMpOqqn(kotlinx.coroutines.flow.HicDZW hicDZW) {
            this.njNibPNp = hicDZW;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class ItX6BnZf implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;

            /* JADX INFO: renamed from: com.paytm.android.chat.data.repository.datastores.local.AAnYcst$ItX6BnZf$MY3jR$MY3jR, reason: collision with other inner class name */
            public static final class C0955MY3jR extends ContinuationImpl {
                Object L$0;
                int label;
                /* synthetic */ Object result;

                public C0955MY3jR(Continuation continuation) {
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
                C0955MY3jR c0955MY3jR;
                if (continuation instanceof C0955MY3jR) {
                    c0955MY3jR = (C0955MY3jR) continuation;
                    int i10 = c0955MY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0955MY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        c0955MY3jR = new C0955MY3jR(continuation);
                    }
                } else {
                    c0955MY3jR = new C0955MY3jR(continuation);
                }
                Object obj2 = c0955MY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = c0955MY3jR.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                    CWlPQz9u cWlPQz9uZDWsfFRp = Kuh1mAB7.zDWsfFRp((CWlPQz9u) obj, new GMtmhHQ(null));
                    c0955MY3jR.label = 1;
                    if (jqavh.emit(cWlPQz9uZDWsfFRp, c0955MY3jR) == coroutine_suspended) {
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

        public ItX6BnZf(kotlinx.coroutines.flow.HicDZW hicDZW) {
            this.njNibPNp = hicDZW;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class JQAVH extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public JQAVH(Continuation<? super JQAVH> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.oyaOvpOs(0L, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class Jg4Z0Io9 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public Jg4Z0Io9(Continuation<? super Jg4Z0Io9> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.dhljW(0L, false, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class JmXmcSi extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public JmXmcSi(Continuation<? super JmXmcSi> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.egsKh(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class LNd998w extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.k1RnCK1W(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class LksRT6 implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;
        public final /* synthetic */ AAnYcst vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;
            public final /* synthetic */ AAnYcst vo5p9AUA;

            /* JADX INFO: renamed from: com.paytm.android.chat.data.repository.datastores.local.AAnYcst$LksRT6$MY3jR$MY3jR, reason: collision with other inner class name */
            public static final class C0956MY3jR extends ContinuationImpl {
                Object L$0;
                int label;
                /* synthetic */ Object result;

                public C0956MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return MY3jR.this.emit(null, this);
                }
            }

            public MY3jR(kotlinx.coroutines.flow.JQAVH jqavh, AAnYcst aAnYcst) {
                this.njNibPNp = jqavh;
                this.vo5p9AUA = aAnYcst;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Code restructure failed: missing block: B:24:0x006b, code lost:
            
                if (r8.emit(r7, r0) == r1) goto L25;
             */
            @Override // kotlinx.coroutines.flow.JQAVH
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                /*
                    r6 = this;
                    boolean r0 = r8 instanceof com.paytm.android.chat.data.repository.datastores.local.AAnYcst.LksRT6.MY3jR.C0956MY3jR
                    if (r0 == 0) goto L13
                    r0 = r8
                    com.paytm.android.chat.data.repository.datastores.local.AAnYcst$LksRT6$MY3jR$MY3jR r0 = (com.paytm.android.chat.data.repository.datastores.local.AAnYcst.LksRT6.MY3jR.C0956MY3jR) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.label = r1
                    goto L18
                L13:
                    com.paytm.android.chat.data.repository.datastores.local.AAnYcst$LksRT6$MY3jR$MY3jR r0 = new com.paytm.android.chat.data.repository.datastores.local.AAnYcst$LksRT6$MY3jR$MY3jR
                    r0.<init>(r8)
                L18:
                    java.lang.Object r8 = r0.result
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r0.label
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L3c
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    kotlin.ResultKt.throwOnFailure(r8)
                    goto L6e
                L2c:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L34:
                    java.lang.Object r7 = r0.L$0
                    kotlinx.coroutines.flow.JQAVH r7 = (kotlinx.coroutines.flow.JQAVH) r7
                    kotlin.ResultKt.throwOnFailure(r8)
                    goto L5f
                L3c:
                    kotlin.ResultKt.throwOnFailure(r8)
                    kotlinx.coroutines.flow.JQAVH r8 = r6.njNibPNp
                    u2.MY3jR r7 = (p613u2.MY3jR) r7
                    w2.U080F$AAnYcst r2 = p672w2.U080F.pXVfQS
                    w2.U080F r7 = r2.aXYSYCVY(r7)
                    boolean r2 = r7.oZuW0()
                    if (r2 != 0) goto L62
                    com.paytm.android.chat.data.repository.datastores.local.AAnYcst r2 = r6.vo5p9AUA
                    r0.L$0 = r8
                    r0.label = r4
                    java.lang.Object r7 = com.paytm.android.chat.data.repository.datastores.local.AAnYcst.ivfTYNl(r2, r7, r0)
                    if (r7 != r1) goto L5c
                    goto L6d
                L5c:
                    r5 = r8
                    r8 = r7
                    r7 = r5
                L5f:
                    r5 = r8
                    r8 = r7
                    r7 = r5
                L62:
                    r2 = 0
                    r0.L$0 = r2
                    r0.label = r3
                    java.lang.Object r7 = r8.emit(r7, r0)
                    if (r7 != r1) goto L6e
                L6d:
                    return r1
                L6e:
                    kotlin.Unit r7 = kotlin.Unit.INSTANCE
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.data.repository.datastores.local.AAnYcst.LksRT6.MY3jR.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public LksRT6(kotlinx.coroutines.flow.HicDZW hicDZW, AAnYcst aAnYcst) {
            this.njNibPNp = hicDZW;
            this.vo5p9AUA = aAnYcst;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh, this.vo5p9AUA), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class Lx1jI implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;

            /* JADX INFO: renamed from: com.paytm.android.chat.data.repository.datastores.local.AAnYcst$Lx1jI$MY3jR$MY3jR, reason: collision with other inner class name */
            public static final class C0957MY3jR extends ContinuationImpl {
                Object L$0;
                int label;
                /* synthetic */ Object result;

                public C0957MY3jR(Continuation continuation) {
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
                C0957MY3jR c0957MY3jR;
                if (continuation instanceof C0957MY3jR) {
                    c0957MY3jR = (C0957MY3jR) continuation;
                    int i10 = c0957MY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0957MY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        c0957MY3jR = new C0957MY3jR(continuation);
                    }
                } else {
                    c0957MY3jR = new C0957MY3jR(continuation);
                }
                Object obj2 = c0957MY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = c0957MY3jR.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                    List listELbhX59K = com.paytm.android.chat.data.mapper.MY3jR.eszJ2B0a.eLbhX59K((List) obj);
                    c0957MY3jR.label = 1;
                    if (jqavh.emit(listELbhX59K, c0957MY3jR) == coroutine_suspended) {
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

        public Lx1jI(kotlinx.coroutines.flow.HicDZW hicDZW) {
            this.njNibPNp = hicDZW;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.rjljd6i(null, this);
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
            return AAnYcst.this.fk0tr(0L, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class NUIvmoc extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public NUIvmoc(Continuation<? super NUIvmoc> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.uTIfLNK0(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class O5Z56VT6 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public O5Z56VT6(Continuation<? super O5Z56VT6> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.uYRSwDm(0L, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class PGzD6265 extends SuspendLambda implements Function2 {
        final /* synthetic */ List $channelCustomTypes$inlined;
        final /* synthetic */ int $limit$inlined;
        final /* synthetic */ String $query$inlined;
        final /* synthetic */ Ref.LongRef $startTime;
        final /* synthetic */ CJRCommonNetworkCall.VerticalId $verticalId$inlined;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PGzD6265(Ref.LongRef longRef, Continuation continuation, CJRCommonNetworkCall.VerticalId verticalId, int i10, String str, List list) {
            super(2, continuation);
            this.$startTime = longRef;
            this.$verticalId$inlined = verticalId;
            this.$limit$inlined = i10;
            this.$query$inlined = str;
            this.$channelCustomTypes$inlined = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new PGzD6265(this.$startTime, continuation, this.$verticalId$inlined, this.$limit$inlined, this.$query$inlined, this.$channelCustomTypes$inlined);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$startTime.element = com.paytm.android.chat.utils.SFMiYa.eszJ2B0a();
            T2.MY3jR.eszJ2B0a.rjljd6i(this.$verticalId$inlined, this.$limit$inlined, this.$query$inlined.length(), this.$channelCustomTypes$inlined.size());
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((PGzD6265) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class Qq2TyU2J extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public Qq2TyU2J(Continuation<? super Qq2TyU2J> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.pXVfQS(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.wtGiK9b(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class RNKsLmd extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public RNKsLmd(Continuation<? super RNKsLmd> continuation) {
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
    /* JADX INFO: loaded from: classes9.dex */
    public static final class RkdvoZ extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public RkdvoZ(Continuation<? super RkdvoZ> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.yxejkub(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class SFMiYa implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;
        public final /* synthetic */ MessageMapper vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;
            public final /* synthetic */ MessageMapper vo5p9AUA;

            /* JADX INFO: renamed from: com.paytm.android.chat.data.repository.datastores.local.AAnYcst$SFMiYa$MY3jR$MY3jR, reason: collision with other inner class name */
            public static final class C0958MY3jR extends ContinuationImpl {
                Object L$0;
                int label;
                /* synthetic */ Object result;

                public C0958MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return MY3jR.this.emit(null, this);
                }
            }

            public MY3jR(kotlinx.coroutines.flow.JQAVH jqavh, MessageMapper messageMapper) {
                this.njNibPNp = jqavh;
                this.vo5p9AUA = messageMapper;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.JQAVH
            public final Object emit(Object obj, Continuation continuation) {
                C0958MY3jR c0958MY3jR;
                if (continuation instanceof C0958MY3jR) {
                    c0958MY3jR = (C0958MY3jR) continuation;
                    int i10 = c0958MY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0958MY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        c0958MY3jR = new C0958MY3jR(continuation);
                    }
                } else {
                    c0958MY3jR = new C0958MY3jR(continuation);
                }
                Object obj2 = c0958MY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = c0958MY3jR.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                    List list = (List) obj;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(this.vo5p9AUA.uTIfLNK0((p552s2.MY3jR) it2.next()));
                    }
                    c0958MY3jR.label = 1;
                    if (jqavh.emit(arrayList, c0958MY3jR) == coroutine_suspended) {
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

        public SFMiYa(kotlinx.coroutines.flow.HicDZW hicDZW, MessageMapper messageMapper) {
            this.njNibPNp = hicDZW;
            this.vo5p9AUA = messageMapper;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh, this.vo5p9AUA), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class U080F extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public U080F(Continuation<? super U080F> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.pGHyP(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class UjGBKKw extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public UjGBKKw(Continuation<? super UjGBKKw> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.d3penA(0L, false, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class VI3TfJlk extends SuspendLambda implements Function2 {
        final /* synthetic */ MessageMapper $messageMapper;
        final /* synthetic */ List<p552s2.MY3jR> $result;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VI3TfJlk(List<p552s2.MY3jR> list, MessageMapper messageMapper, Continuation<? super VI3TfJlk> continuation) {
            super(2, continuation);
            this.$result = list;
            this.$messageMapper = messageMapper;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new VI3TfJlk(this.$result, this.$messageMapper, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List<p552s2.MY3jR> list = this.$result;
            MessageMapper messageMapper = this.$messageMapper;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(messageMapper.uTIfLNK0((p552s2.MY3jR) it2.next()));
            }
            return arrayList;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super List<com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst>> continuation) {
            return ((VI3TfJlk) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class VVpVRy extends SuspendLambda implements Function2 {
        final /* synthetic */ List<p552s2.MY3jR> $result;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VVpVRy(List<p552s2.MY3jR> list, Continuation<? super VVpVRy> continuation) {
            super(2, continuation);
            this.$result = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new VVpVRy(this.$result, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List<p552s2.MY3jR> list = this.$result;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                ChatMessageDataModel chatMessageDataModelAXYSYCVY = com.paytm.android.chat.data.mapper.MY3jR.eszJ2B0a.aXYSYCVY((p552s2.MY3jR) it2.next(), true);
                if (chatMessageDataModelAXYSYCVY != null) {
                    arrayList.add(chatMessageDataModelAXYSYCVY);
                }
            }
            return arrayList;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super List<? extends ChatMessageDataModel>> continuation) {
            return ((VVpVRy) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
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
            return AAnYcst.this.cn2fu(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class XR9Xco extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public XR9Xco(Continuation<? super XR9Xco> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.zgyCN88q(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class XbU7b implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;
        public final /* synthetic */ AAnYcst vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;
            public final /* synthetic */ AAnYcst vo5p9AUA;

            /* JADX INFO: renamed from: com.paytm.android.chat.data.repository.datastores.local.AAnYcst$XbU7b$MY3jR$MY3jR, reason: collision with other inner class name */
            public static final class C0959MY3jR extends ContinuationImpl {
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int label;
                /* synthetic */ Object result;

                public C0959MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return MY3jR.this.emit(null, this);
                }
            }

            public MY3jR(kotlinx.coroutines.flow.JQAVH jqavh, AAnYcst aAnYcst) {
                this.njNibPNp = jqavh;
                this.vo5p9AUA = aAnYcst;
            }

            /* JADX WARN: Code duplicated, block: B:19:0x006b  */
            /* JADX WARN: Code duplicated, block: B:22:0x008a  */
            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x008a -> B:23:0x008b). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // kotlinx.coroutines.flow.JQAVH
            public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
                /*
                    r7 = this;
                    boolean r0 = r9 instanceof com.paytm.android.chat.data.repository.datastores.local.AAnYcst.XbU7b.MY3jR.C0959MY3jR
                    if (r0 == 0) goto L13
                    r0 = r9
                    com.paytm.android.chat.data.repository.datastores.local.AAnYcst$XbU7b$MY3jR$MY3jR r0 = (com.paytm.android.chat.data.repository.datastores.local.AAnYcst.XbU7b.MY3jR.C0959MY3jR) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.label = r1
                    goto L18
                L13:
                    com.paytm.android.chat.data.repository.datastores.local.AAnYcst$XbU7b$MY3jR$MY3jR r0 = new com.paytm.android.chat.data.repository.datastores.local.AAnYcst$XbU7b$MY3jR$MY3jR
                    r0.<init>(r9)
                L18:
                    java.lang.Object r9 = r0.result
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r0.label
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L49
                    if (r2 == r4) goto L35
                    if (r2 != r3) goto L2d
                    kotlin.ResultKt.throwOnFailure(r9)
                    goto Lac
                L2d:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r9)
                    throw r8
                L35:
                    java.lang.Object r8 = r0.L$3
                    java.util.Collection r8 = (java.util.Collection) r8
                    java.lang.Object r2 = r0.L$2
                    java.util.Iterator r2 = (java.util.Iterator) r2
                    java.lang.Object r5 = r0.L$1
                    java.util.Collection r5 = (java.util.Collection) r5
                    java.lang.Object r6 = r0.L$0
                    kotlinx.coroutines.flow.JQAVH r6 = (kotlinx.coroutines.flow.JQAVH) r6
                    kotlin.ResultKt.throwOnFailure(r9)
                    goto L8b
                L49:
                    kotlin.ResultKt.throwOnFailure(r9)
                    kotlinx.coroutines.flow.JQAVH r9 = r7.njNibPNp
                    java.util.List r8 = (java.util.List) r8
                    java.lang.Iterable r8 = (java.lang.Iterable) r8
                    java.util.ArrayList r2 = new java.util.ArrayList
                    r5 = 10
                    int r5 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r8, r5)
                    r2.<init>(r5)
                    java.util.Iterator r8 = r8.iterator()
                    r6 = r2
                    r2 = r8
                    r8 = r6
                    r6 = r9
                L65:
                    boolean r9 = r2.hasNext()
                    if (r9 == 0) goto L92
                    java.lang.Object r9 = r2.next()
                    u2.MY3jR r9 = (p613u2.MY3jR) r9
                    w2.U080F$AAnYcst r5 = p672w2.U080F.pXVfQS
                    w2.U080F r9 = r5.aXYSYCVY(r9)
                    com.paytm.android.chat.data.repository.datastores.local.AAnYcst r5 = r7.vo5p9AUA
                    r0.L$0 = r6
                    r0.L$1 = r8
                    r0.L$2 = r2
                    r0.L$3 = r8
                    r0.label = r4
                    java.lang.Object r9 = com.paytm.android.chat.data.repository.datastores.local.AAnYcst.ivfTYNl(r5, r9, r0)
                    if (r9 != r1) goto L8a
                    goto Lab
                L8a:
                    r5 = r8
                L8b:
                    w2.U080F r9 = (p672w2.U080F) r9
                    r8.add(r9)
                    r8 = r5
                    goto L65
                L92:
                    java.util.List r8 = (java.util.List) r8
                    java.lang.Iterable r8 = (java.lang.Iterable) r8
                    java.util.List r8 = kotlin.collections.CollectionsKt.toList(r8)
                    r9 = 0
                    r0.L$0 = r9
                    r0.L$1 = r9
                    r0.L$2 = r9
                    r0.L$3 = r9
                    r0.label = r3
                    java.lang.Object r8 = r6.emit(r8, r0)
                    if (r8 != r1) goto Lac
                Lab:
                    return r1
                Lac:
                    kotlin.Unit r8 = kotlin.Unit.INSTANCE
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.data.repository.datastores.local.AAnYcst.XbU7b.MY3jR.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public XbU7b(kotlinx.coroutines.flow.HicDZW hicDZW, AAnYcst aAnYcst) {
            this.njNibPNp = hicDZW;
            this.vo5p9AUA = aAnYcst;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh, this.vo5p9AUA), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class ZKBAd extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public ZKBAd(Continuation<? super ZKBAd> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.rJCQt16(null, this);
        }
    }

    public AAnYcst(FOuNY chatUserDao, PNhZ1c chatMessageDao, KeEzd6Yp userRoleDao, DuA2vx memberStateDao, com.paytm.android.chat.data.db.room.dao.Gyx10a chatChannelDao, com.paytm.android.chat.data.db.room.dao.MY3jR crudDao, HTDmd chatMessageHistoryDao, SiyNFU notificationDao, IJQvNt mentionUserDao, R2.N1vNRFSd analyticsManager, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR prefs, MessageMapper.MY3jR mapperFactory, com.paytm.android.chat.data.MY3jR configStore, kotlinx.coroutines.UjGBKKw ioDispatcher, kotlinx.coroutines.UjGBKKw defaultDispatcher) {
        Intrinsics.checkNotNullParameter(chatUserDao, "chatUserDao");
        Intrinsics.checkNotNullParameter(chatMessageDao, "chatMessageDao");
        Intrinsics.checkNotNullParameter(userRoleDao, "userRoleDao");
        Intrinsics.checkNotNullParameter(memberStateDao, "memberStateDao");
        Intrinsics.checkNotNullParameter(chatChannelDao, "chatChannelDao");
        Intrinsics.checkNotNullParameter(crudDao, "crudDao");
        Intrinsics.checkNotNullParameter(chatMessageHistoryDao, "chatMessageHistoryDao");
        Intrinsics.checkNotNullParameter(notificationDao, "notificationDao");
        Intrinsics.checkNotNullParameter(mentionUserDao, "mentionUserDao");
        Intrinsics.checkNotNullParameter(analyticsManager, "analyticsManager");
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        Intrinsics.checkNotNullParameter(mapperFactory, "mapperFactory");
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(defaultDispatcher, "defaultDispatcher");
        this.eszJ2B0a = chatUserDao;
        this.aXYSYCVY = chatMessageDao;
        this.eLbhX59K = userRoleDao;
        this.zDWsfFRp = memberStateDao;
        this.ivfTYNl = chatChannelDao;
        this.osx7Pl0E = crudDao;
        this.dUI84 = chatMessageHistoryDao;
        this.oZ7qYn = notificationDao;
        this.rjljd6i = mentionUserDao;
        this.zPJpxWz = analyticsManager;
        this.qLLw0g = prefs;
        this.q1ORKN = mapperFactory;
        this.uTIfLNK0 = configStore;
        this.uYRSwDm = ioDispatcher;
        this.yxejkub = defaultDispatcher;
        this.mTWLV = "ChatLocalDataStore";
        this.rJCQt16 = configStore.r5PETn();
        this.jAM6dcNA = configStore.cSo0B();
        this.rtsRj = configStore.egsKh();
        this.oyaOvpOs = configStore.bJd1xA();
        this.n84TFkA9 = configStore.aXYSYCVY();
        this.bsO5Vo = configStore.jNLC3lHE();
        this.sMxPLer = configStore.jwHWK();
    }

    public static final ECK8f mTWLV(String str, AAnYcst aAnYcst, List list, int i10, boolean z10, long j10, boolean z11, boolean z12, Map map, boolean z13) {
        String string = StringsKt.trim((CharSequence) str).toString();
        if (StringsKt.isBlank(string)) {
            com.paytm.android.chat.data.db.room.dao.Gyx10a gyx10a = aAnYcst.ivfTYNl;
            List<String> excludedCustomTypes = aAnYcst.rJCQt16.getExcludedCustomTypes();
            List<Integer> filterPayStatus = aAnYcst.rJCQt16.getFilterPayStatus();
            if (filterPayStatus == null) {
                filterPayStatus = CollectionsKt.emptyList();
            }
            return gyx10a.dUI84(list, excludedCustomTypes, i10, z10, filterPayStatus, j10, z11, aAnYcst.rtsRj, aAnYcst.bsO5Vo, map, z13);
        }
        com.paytm.android.chat.data.db.room.dao.Gyx10a gyx10a2 = aAnYcst.ivfTYNl;
        String str2 = Ac.RFQ3AA8.GTM_LABEL_PERCENTAGE + string + Ac.RFQ3AA8.GTM_LABEL_PERCENTAGE;
        String strZPJpxWz = aAnYcst.zPJpxWz(string);
        List<String> excludedCustomTypes2 = aAnYcst.rJCQt16.getExcludedCustomTypes();
        List<Integer> filterPayStatus2 = aAnYcst.rJCQt16.getFilterPayStatus();
        if (filterPayStatus2 == null) {
            filterPayStatus2 = CollectionsKt.emptyList();
        }
        return gyx10a2.ceTXybVl(list, excludedCustomTypes2, str2, strZPJpxWz, i10, z10, filterPayStatus2, j10, z11, aAnYcst.rtsRj, aAnYcst.oyaOvpOs, aAnYcst.bsO5Vo, z12, map, aAnYcst.uTIfLNK0.eImdmIyv(), z13, aAnYcst.n84TFkA9);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // J2.MY3jR
    public Object aB0u11(BehaviourType behaviourType, Continuation continuation) {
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
        Object objRJCQt16 = gU39Hcg.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = gU39Hcg.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objRJCQt16);
            com.paytm.android.chat.data.db.room.dao.Gyx10a gyx10a = this.ivfTYNl;
            gU39Hcg.label = 1;
            objRJCQt16 = gyx10a.rJCQt16(behaviourType, gU39Hcg);
            if (objRJCQt16 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objRJCQt16);
        }
        Iterable iterable = (Iterable) objRJCQt16;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        Iterator it2 = iterable.iterator();
        while (it2.hasNext()) {
            arrayList.add(p672w2.U080F.pXVfQS.aXYSYCVY((p613u2.MY3jR) it2.next()));
        }
        return arrayList;
    }

    @Override // L2.AAnYcst
    public kotlinx.coroutines.flow.HicDZW aNB31q() {
        return this.eszJ2B0a.aXYSYCVY();
    }

    @Override // K2.MY3jR
    public kotlinx.coroutines.flow.HicDZW ajI4U(String messageUid) {
        Intrinsics.checkNotNullParameter(messageUid, "messageUid");
        return kotlinx.coroutines.flow.Lx1jI.eImdmIyv(this.aXYSYCVY.yxejkub(messageUid));
    }

    @Override // com.paytm.android.chat.data.repository.datastores.local.LNd998w
    public Object akPTh9t(Continuation continuation) {
        Object objELbhX59K = this.oZ7qYn.eLbhX59K(continuation);
        return objELbhX59K == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objELbhX59K : Unit.INSTANCE;
    }

    @Override // L2.AAnYcst
    public Object asrpyB(List list, Continuation continuation) {
        Object objZPJpxWz = this.eszJ2B0a.zPJpxWz(list, com.paytm.android.chat.utils.SFMiYa.eszJ2B0a(), continuation);
        return objZPJpxWz == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZPJpxWz : Unit.INSTANCE;
    }

    @Override // J2.MY3jR
    public Object ax4dV(List list, List list2, Continuation continuation) {
        Object objRjljd6i = this.osx7Pl0E.rjljd6i(list, list2, continuation);
        return objRjljd6i == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRjljd6i : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // J2.MY3jR
    public Object baBvqf(List list, Continuation continuation) {
        AfGFIA afGFIA;
        if (continuation instanceof AfGFIA) {
            afGFIA = (AfGFIA) continuation;
            int i10 = afGFIA.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                afGFIA.label = i10 - Integer.MIN_VALUE;
            } else {
                afGFIA = new AfGFIA(continuation);
            }
        } else {
            afGFIA = new AfGFIA(continuation);
        }
        Object obj = afGFIA.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = afGFIA.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                if (!list.isEmpty()) {
                    afGFIA.label = 1;
                    if (nyeBEo(list, afGFIA) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } catch (Exception unused) {
        }
        return Unit.INSTANCE;
    }

    @Override // com.paytm.android.chat.data.repository.datastores.local.LNd998w
    public Object bsO5Vo(Continuation continuation) {
        return this.oZ7qYn.eszJ2B0a(continuation);
    }

    @Override // J2.MY3jR
    public kotlinx.coroutines.flow.HicDZW bzHsCEa(final String query, final List channelCustomTypes, final int i10, int i11, boolean z10, final boolean z11, final long j10, final boolean z12, final boolean z13, final Map customTypeWithWeights, final boolean z14) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(channelCustomTypes, "channelCustomTypes");
        Intrinsics.checkNotNullParameter(customTypeWithWeights, "customTypeWithWeights");
        return new ItX6BnZf(new androidx.paging.QLaNltKD(new YcaGN(i11, 0, z10, 0, 0, 0, 58, null), null, new Function0() { // from class: com.paytm.android.chat.data.repository.datastores.local.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AAnYcst.mTWLV(query, this, channelCustomTypes, i10, z11, j10, z12, z13, customTypeWithWeights, z14);
            }
        }, 2, null).eszJ2B0a());
    }

    @Override // K2.MY3jR
    public Object c1pvtY(String str, Continuation continuation) {
        return this.aXYSYCVY.oZ7qYn(str, continuation);
    }

    @Override // J2.MY3jR
    public Object cNOKsX(Continuation continuation) {
        return this.ivfTYNl.bsO5Vo(continuation);
    }

    @Override // K2.MY3jR
    public Object ceTXybVl(long j10, int i10, Continuation continuation) {
        Object objRtsRj = this.aXYSYCVY.rtsRj(j10, i10, continuation);
        return objRtsRj == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRtsRj : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005c, code lost:
    
        if (r7 == r1) goto L25;
     */
    @Override // J2.MY3jR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object cn2fu(java.lang.String r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.paytm.android.chat.data.repository.datastores.local.AAnYcst.W7Cnq5
            if (r0 == 0) goto L13
            r0 = r7
            com.paytm.android.chat.data.repository.datastores.local.AAnYcst$W7Cnq5 r0 = (com.paytm.android.chat.data.repository.datastores.local.AAnYcst.W7Cnq5) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.paytm.android.chat.data.repository.datastores.local.AAnYcst$W7Cnq5 r0 = new com.paytm.android.chat.data.repository.datastores.local.AAnYcst$W7Cnq5
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r7)
            goto L5f
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L46
        L38:
            kotlin.ResultKt.throwOnFailure(r7)
            com.paytm.android.chat.data.db.room.dao.Gyx10a r7 = r5.ivfTYNl
            r0.label = r4
            java.lang.Object r7 = r7.mTWLV(r6, r0)
            if (r7 != r1) goto L46
            goto L5e
        L46:
            u2.MY3jR r7 = (p613u2.MY3jR) r7
            if (r7 == 0) goto L63
            w2.U080F$AAnYcst r6 = p672w2.U080F.pXVfQS
            w2.U080F r6 = r6.aXYSYCVY(r7)
            boolean r7 = r6.oZuW0()
            if (r7 != 0) goto L62
            r0.label = r3
            java.lang.Object r7 = r5.rjljd6i(r6, r0)
            if (r7 != r1) goto L5f
        L5e:
            return r1
        L5f:
            w2.U080F r7 = (p672w2.U080F) r7
            return r7
        L62:
            return r6
        L63:
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.data.repository.datastores.local.AAnYcst.cn2fu(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // K2.MY3jR
    public Object d3penA(long j10, boolean z10, Continuation continuation) {
        UjGBKKw ujGBKKw;
        if (continuation instanceof UjGBKKw) {
            ujGBKKw = (UjGBKKw) continuation;
            int i10 = ujGBKKw.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                ujGBKKw.label = i10 - Integer.MIN_VALUE;
            } else {
                ujGBKKw = new UjGBKKw(continuation);
            }
        } else {
            ujGBKKw = new UjGBKKw(continuation);
        }
        Object obj = ujGBKKw.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = ujGBKKw.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                PNhZ1c pNhZ1c = this.aXYSYCVY;
                ujGBKKw.label = 1;
                if (pNhZ1c.n84TFkA9(j10, z10, ujGBKKw) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception unused) {
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // K2.MY3jR
    public Object dhljW(long j10, boolean z10, Continuation continuation) {
        Jg4Z0Io9 jg4Z0Io9;
        if (continuation instanceof Jg4Z0Io9) {
            jg4Z0Io9 = (Jg4Z0Io9) continuation;
            int i10 = jg4Z0Io9.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jg4Z0Io9.label = i10 - Integer.MIN_VALUE;
            } else {
                jg4Z0Io9 = new Jg4Z0Io9(continuation);
            }
        } else {
            jg4Z0Io9 = new Jg4Z0Io9(continuation);
        }
        Object obj = jg4Z0Io9.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = jg4Z0Io9.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                PNhZ1c pNhZ1c = this.aXYSYCVY;
                jg4Z0Io9.label = 1;
                if (pNhZ1c.uYRSwDm(j10, z10, jg4Z0Io9) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception unused) {
        }
        return Unit.INSTANCE;
    }

    @Override // J2.MY3jR
    public Object e13FQ6(p672w2.U080F u080f, Continuation continuation) {
        Object objBaBvqf = baBvqf(CollectionsKt.listOf(u080f), continuation);
        return objBaBvqf == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objBaBvqf : Unit.INSTANCE;
    }

    @Override // J2.MY3jR
    public Object eImdmIyv(String str, Continuation continuation) {
        return KeEzd6Yp.MY3jR.eszJ2B0a(this.eLbhX59K, str, null, continuation, 2, null);
    }

    @Override // L2.MY3jR
    public Object eLbhX59K(String str, Continuation continuation) {
        return this.rjljd6i.eLbhX59K(str, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.datastores.local.LNd998w
    public Object eTQUrp(String str, String str2, String str3, long j10, Continuation continuation) {
        p552s2.N1vNRFSd n1vNRFSd = new p552s2.N1vNRFSd();
        n1vNRFSd.osx7Pl0E(str);
        n1vNRFSd.ivfTYNl(str2);
        n1vNRFSd.dUI84(str3);
        n1vNRFSd.oZ7qYn(Boxing.boxLong(j10));
        Object objAXYSYCVY = this.oZ7qYn.aXYSYCVY(n1vNRFSd, continuation);
        return objAXYSYCVY == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAXYSYCVY : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:41:0x0100  */
    /* JADX WARN: Code duplicated, block: B:43:0x010e  */
    /* JADX WARN: Code duplicated, block: B:46:0x011d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0121 A[PHI: r2 r12
  0x0121: PHI (r2v9 java.lang.String) = (r2v8 java.lang.String), (r2v8 java.lang.String), (r2v10 java.lang.String) binds: [B:40:0x00fe, B:42:0x010c, B:47:0x011e] A[DONT_GENERATE, DONT_INLINE]
  0x0121: PHI (r12v11 kotlin.jvm.internal.Ref$ObjectRef) = 
  (r12v10 kotlin.jvm.internal.Ref$ObjectRef)
  (r12v10 kotlin.jvm.internal.Ref$ObjectRef)
  (r12v14 kotlin.jvm.internal.Ref$ObjectRef)
 binds: [B:40:0x00fe, B:42:0x010c, B:47:0x011e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:50:0x012a  */
    /* JADX WARN: Code duplicated, block: B:53:0x013b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0142  */
    /* JADX WARN: Code duplicated, block: B:58:0x0150  */
    /* JADX WARN: Code duplicated, block: B:61:0x015f  */
    /* JADX WARN: Code duplicated, block: B:66:0x016e  */
    /* JADX WARN: Code duplicated, block: B:68:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v6, types: [T, w2.U080F] */
    /* JADX WARN: Type inference failed for: r14v20, types: [T, w2.U080F] */
    /* JADX WARN: Type inference failed for: r2v2, types: [G2.VI3TfJlk, T] */
    /* JADX WARN: Type inference failed for: r2v7, types: [G2.VI3TfJlk, T] */
    @Override // J2.MY3jR
    public Object egsKh(ChatPayeeUser chatPayeeUser, ChatPayeeUser chatPayeeUser2, Continuation continuation) {
        JmXmcSi jmXmcSi;
        G2.VI3TfJlk vI3TfJlkELbhX59K;
        Ref.ObjectRef objectRef;
        Object obj;
        G2.VI3TfJlk vI3TfJlk;
        Ref.ObjectRef objectRef2;
        String strZDWsfFRp;
        Ref.ObjectRef objectRef3;
        Object objUTIfLNK0;
        String str;
        Ref.ObjectRef objectRef4;
        Object obj2;
        p613u2.MY3jR mY3jR;
        ?? AXYSYCVY;
        Object objRjljd6i;
        Ref.ObjectRef objectRef5;
        Ref.ObjectRef objectRef6;
        Object objUTIfLNK1;
        Ref.ObjectRef objectRef7;
        Ref.ObjectRef objectRef8;
        T t10;
        Object obj3;
        p613u2.MY3jR mY3jR2;
        ?? AXYSYCVY2;
        Object objRjljd6i2;
        Ref.ObjectRef objectRef9;
        p672w2.U080F u080f;
        T t11;
        if (continuation instanceof JmXmcSi) {
            jmXmcSi = (JmXmcSi) continuation;
            int i10 = jmXmcSi.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jmXmcSi.label = i10 - Integer.MIN_VALUE;
            } else {
                jmXmcSi = new JmXmcSi(continuation);
            }
        } else {
            jmXmcSi = new JmXmcSi(continuation);
        }
        Object obj4 = jmXmcSi.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = jmXmcSi.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj4);
            boolean z10 = chatPayeeUser2 instanceof MobileNumberChatPayeeUser;
            if (z10) {
                return null;
            }
            G2.VI3TfJlk.MY3jR mY3jR3 = G2.VI3TfJlk.sVizei;
            vI3TfJlkELbhX59K = mY3jR3.eLbhX59K(chatPayeeUser);
            vI3TfJlkELbhX59K.pfHToxF(true);
            objectRef = new Ref.ObjectRef();
            objectRef.element = mY3jR3.eLbhX59K(chatPayeeUser2);
            if (z10) {
                String identifier = chatPayeeUser2.getIdentifier();
                jmXmcSi.L$0 = chatPayeeUser2;
                jmXmcSi.L$1 = vI3TfJlkELbhX59K;
                jmXmcSi.L$2 = objectRef;
                jmXmcSi.label = 1;
                Object objUTIfLNK2 = uTIfLNK0(identifier, jmXmcSi);
                if (objUTIfLNK2 != coroutine_suspended) {
                    obj = objUTIfLNK2;
                    vI3TfJlk = vI3TfJlkELbhX59K;
                    objectRef2 = objectRef;
                }
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(vI3TfJlkELbhX59K);
                arrayList.add(objectRef.element);
                String strAXYSYCVY = com.paytm.android.chat.Bv3FS.aXYSYCVY(chatPayeeUser2);
                w2.U080F.AAnYcst aAnYcst = p672w2.U080F.pXVfQS;
                String strZDWsfFRp2 = aAnYcst.zDWsfFRp(1, arrayList, strAXYSYCVY);
                strZDWsfFRp = aAnYcst.zDWsfFRp(2, arrayList, strAXYSYCVY);
                objectRef3 = new Ref.ObjectRef();
                com.paytm.android.chat.data.db.room.dao.Gyx10a gyx10a = this.ivfTYNl;
                jmXmcSi.L$0 = strZDWsfFRp;
                jmXmcSi.L$1 = objectRef3;
                jmXmcSi.L$2 = null;
                jmXmcSi.label = 2;
                objUTIfLNK0 = gyx10a.uTIfLNK0(strZDWsfFRp2, jmXmcSi);
                if (objUTIfLNK0 != coroutine_suspended) {
                    str = strZDWsfFRp;
                    objectRef4 = objectRef3;
                    obj2 = objUTIfLNK0;
                    mY3jR = (p613u2.MY3jR) obj2;
                    if (mY3jR != null) {
                        AXYSYCVY = p672w2.U080F.pXVfQS.aXYSYCVY(mY3jR);
                        objectRef4.element = AXYSYCVY;
                        if (AXYSYCVY.oZuW0()) {
                            objectRef6 = new Ref.ObjectRef();
                            if (objectRef4.element == 0) {
                                com.paytm.android.chat.data.db.room.dao.Gyx10a gyx10a2 = this.ivfTYNl;
                                jmXmcSi.L$0 = objectRef4;
                                jmXmcSi.L$1 = objectRef6;
                                jmXmcSi.L$2 = null;
                                jmXmcSi.label = 4;
                                objUTIfLNK1 = gyx10a2.uTIfLNK0(str, jmXmcSi);
                                if (objUTIfLNK1 != coroutine_suspended) {
                                    objectRef7 = objectRef4;
                                    objectRef8 = objectRef6;
                                    obj3 = objUTIfLNK1;
                                    mY3jR2 = (p613u2.MY3jR) obj3;
                                    if (mY3jR2 != null) {
                                        AXYSYCVY2 = p672w2.U080F.pXVfQS.aXYSYCVY(mY3jR2);
                                        objectRef8.element = AXYSYCVY2;
                                        if (!AXYSYCVY2.oZuW0()) {
                                            jmXmcSi.L$0 = objectRef7;
                                            jmXmcSi.L$1 = objectRef8;
                                            jmXmcSi.L$2 = objectRef8;
                                            jmXmcSi.label = 5;
                                            objRjljd6i2 = rjljd6i(AXYSYCVY2, jmXmcSi);
                                            if (objRjljd6i2 != coroutine_suspended) {
                                                objectRef9 = objectRef7;
                                                objectRef6 = objectRef8;
                                                t11 = objRjljd6i2;
                                                objectRef8.element = t11;
                                                objectRef4 = objectRef9;
                                            }
                                        }
                                    }
                                    Ref.ObjectRef objectRef10 = objectRef7;
                                    objectRef6 = objectRef8;
                                    objectRef4 = objectRef10;
                                }
                            }
                        } else {
                            jmXmcSi.L$0 = str;
                            jmXmcSi.L$1 = objectRef4;
                            jmXmcSi.L$2 = objectRef4;
                            jmXmcSi.label = 3;
                            objRjljd6i = rjljd6i(AXYSYCVY, jmXmcSi);
                            if (objRjljd6i != coroutine_suspended) {
                                objectRef5 = objectRef4;
                                t10 = objRjljd6i;
                                objectRef4.element = t10;
                                objectRef4 = objectRef5;
                                objectRef6 = new Ref.ObjectRef();
                                if (objectRef4.element == 0) {
                                    com.paytm.android.chat.data.db.room.dao.Gyx10a gyx10a3 = this.ivfTYNl;
                                    jmXmcSi.L$0 = objectRef4;
                                    jmXmcSi.L$1 = objectRef6;
                                    jmXmcSi.L$2 = null;
                                    jmXmcSi.label = 4;
                                    objUTIfLNK1 = gyx10a3.uTIfLNK0(str, jmXmcSi);
                                    if (objUTIfLNK1 != coroutine_suspended) {
                                        objectRef7 = objectRef4;
                                        objectRef8 = objectRef6;
                                        obj3 = objUTIfLNK1;
                                        mY3jR2 = (p613u2.MY3jR) obj3;
                                        if (mY3jR2 != null) {
                                            AXYSYCVY2 = p672w2.U080F.pXVfQS.aXYSYCVY(mY3jR2);
                                            objectRef8.element = AXYSYCVY2;
                                            if (!AXYSYCVY2.oZuW0()) {
                                                jmXmcSi.L$0 = objectRef7;
                                                jmXmcSi.L$1 = objectRef8;
                                                jmXmcSi.L$2 = objectRef8;
                                                jmXmcSi.label = 5;
                                                objRjljd6i2 = rjljd6i(AXYSYCVY2, jmXmcSi);
                                                if (objRjljd6i2 != coroutine_suspended) {
                                                    objectRef9 = objectRef7;
                                                    objectRef6 = objectRef8;
                                                    t11 = objRjljd6i2;
                                                    objectRef8.element = t11;
                                                    objectRef4 = objectRef9;
                                                }
                                            }
                                        }
                                        Ref.ObjectRef objectRef11 = objectRef7;
                                        objectRef6 = objectRef8;
                                        objectRef4 = objectRef11;
                                    }
                                }
                            }
                        }
                    } else {
                        objectRef6 = new Ref.ObjectRef();
                        if (objectRef4.element == 0) {
                            com.paytm.android.chat.data.db.room.dao.Gyx10a gyx10a4 = this.ivfTYNl;
                            jmXmcSi.L$0 = objectRef4;
                            jmXmcSi.L$1 = objectRef6;
                            jmXmcSi.L$2 = null;
                            jmXmcSi.label = 4;
                            objUTIfLNK1 = gyx10a4.uTIfLNK0(str, jmXmcSi);
                            if (objUTIfLNK1 != coroutine_suspended) {
                                objectRef7 = objectRef4;
                                objectRef8 = objectRef6;
                                obj3 = objUTIfLNK1;
                                mY3jR2 = (p613u2.MY3jR) obj3;
                                if (mY3jR2 != null) {
                                    AXYSYCVY2 = p672w2.U080F.pXVfQS.aXYSYCVY(mY3jR2);
                                    objectRef8.element = AXYSYCVY2;
                                    if (!AXYSYCVY2.oZuW0()) {
                                        jmXmcSi.L$0 = objectRef7;
                                        jmXmcSi.L$1 = objectRef8;
                                        jmXmcSi.L$2 = objectRef8;
                                        jmXmcSi.label = 5;
                                        objRjljd6i2 = rjljd6i(AXYSYCVY2, jmXmcSi);
                                        if (objRjljd6i2 != coroutine_suspended) {
                                            objectRef9 = objectRef7;
                                            objectRef6 = objectRef8;
                                            t11 = objRjljd6i2;
                                            objectRef8.element = t11;
                                            objectRef4 = objectRef9;
                                        }
                                    }
                                }
                                Ref.ObjectRef objectRef12 = objectRef7;
                                objectRef6 = objectRef8;
                                objectRef4 = objectRef12;
                            }
                        }
                    }
                    u080f = (p672w2.U080F) objectRef4.element;
                    if (u080f == null) {
                        return (p672w2.U080F) objectRef6.element;
                    }
                    return u080f;
                }
            }
            return coroutine_suspended;
        }
        if (i11 == 1) {
            objectRef2 = (Ref.ObjectRef) jmXmcSi.L$2;
            G2.VI3TfJlk vI3TfJlk2 = (G2.VI3TfJlk) jmXmcSi.L$1;
            ChatPayeeUser chatPayeeUser3 = (ChatPayeeUser) jmXmcSi.L$0;
            ResultKt.throwOnFailure(obj4);
            vI3TfJlk = vI3TfJlk2;
            chatPayeeUser2 = chatPayeeUser3;
            obj = obj4;
        } else {
            if (i11 == 2) {
                objectRef4 = (Ref.ObjectRef) jmXmcSi.L$1;
                String str2 = (String) jmXmcSi.L$0;
                ResultKt.throwOnFailure(obj4);
                str = str2;
                obj2 = obj4;
                mY3jR = (p613u2.MY3jR) obj2;
                if (mY3jR != null) {
                    AXYSYCVY = p672w2.U080F.pXVfQS.aXYSYCVY(mY3jR);
                    objectRef4.element = AXYSYCVY;
                    if (AXYSYCVY.oZuW0()) {
                        jmXmcSi.L$0 = str;
                        jmXmcSi.L$1 = objectRef4;
                        jmXmcSi.L$2 = objectRef4;
                        jmXmcSi.label = 3;
                        objRjljd6i = rjljd6i(AXYSYCVY, jmXmcSi);
                        if (objRjljd6i != coroutine_suspended) {
                            objectRef5 = objectRef4;
                            t10 = objRjljd6i;
                            objectRef4.element = t10;
                            objectRef4 = objectRef5;
                            objectRef6 = new Ref.ObjectRef();
                            if (objectRef4.element == 0) {
                                com.paytm.android.chat.data.db.room.dao.Gyx10a gyx10a5 = this.ivfTYNl;
                                jmXmcSi.L$0 = objectRef4;
                                jmXmcSi.L$1 = objectRef6;
                                jmXmcSi.L$2 = null;
                                jmXmcSi.label = 4;
                                objUTIfLNK1 = gyx10a5.uTIfLNK0(str, jmXmcSi);
                                if (objUTIfLNK1 != coroutine_suspended) {
                                    objectRef7 = objectRef4;
                                    objectRef8 = objectRef6;
                                    obj3 = objUTIfLNK1;
                                    mY3jR2 = (p613u2.MY3jR) obj3;
                                    if (mY3jR2 != null) {
                                        AXYSYCVY2 = p672w2.U080F.pXVfQS.aXYSYCVY(mY3jR2);
                                        objectRef8.element = AXYSYCVY2;
                                        if (!AXYSYCVY2.oZuW0()) {
                                            jmXmcSi.L$0 = objectRef7;
                                            jmXmcSi.L$1 = objectRef8;
                                            jmXmcSi.L$2 = objectRef8;
                                            jmXmcSi.label = 5;
                                            objRjljd6i2 = rjljd6i(AXYSYCVY2, jmXmcSi);
                                            if (objRjljd6i2 != coroutine_suspended) {
                                                objectRef9 = objectRef7;
                                                objectRef6 = objectRef8;
                                                t11 = objRjljd6i2;
                                            }
                                        }
                                    }
                                    Ref.ObjectRef objectRef13 = objectRef7;
                                    objectRef6 = objectRef8;
                                    objectRef4 = objectRef13;
                                }
                            }
                        }
                    } else {
                        objectRef6 = new Ref.ObjectRef();
                        if (objectRef4.element == 0) {
                            com.paytm.android.chat.data.db.room.dao.Gyx10a gyx10a6 = this.ivfTYNl;
                            jmXmcSi.L$0 = objectRef4;
                            jmXmcSi.L$1 = objectRef6;
                            jmXmcSi.L$2 = null;
                            jmXmcSi.label = 4;
                            objUTIfLNK1 = gyx10a6.uTIfLNK0(str, jmXmcSi);
                            if (objUTIfLNK1 != coroutine_suspended) {
                                objectRef7 = objectRef4;
                                objectRef8 = objectRef6;
                                obj3 = objUTIfLNK1;
                                mY3jR2 = (p613u2.MY3jR) obj3;
                                if (mY3jR2 != null) {
                                    AXYSYCVY2 = p672w2.U080F.pXVfQS.aXYSYCVY(mY3jR2);
                                    objectRef8.element = AXYSYCVY2;
                                    if (!AXYSYCVY2.oZuW0()) {
                                        jmXmcSi.L$0 = objectRef7;
                                        jmXmcSi.L$1 = objectRef8;
                                        jmXmcSi.L$2 = objectRef8;
                                        jmXmcSi.label = 5;
                                        objRjljd6i2 = rjljd6i(AXYSYCVY2, jmXmcSi);
                                        if (objRjljd6i2 != coroutine_suspended) {
                                            objectRef9 = objectRef7;
                                            objectRef6 = objectRef8;
                                            t11 = objRjljd6i2;
                                        }
                                    }
                                }
                                Ref.ObjectRef objectRef14 = objectRef7;
                                objectRef6 = objectRef8;
                                objectRef4 = objectRef14;
                            }
                        }
                    }
                    return coroutine_suspended;
                }
                objectRef6 = new Ref.ObjectRef();
                if (objectRef4.element == 0) {
                    com.paytm.android.chat.data.db.room.dao.Gyx10a gyx10a7 = this.ivfTYNl;
                    jmXmcSi.L$0 = objectRef4;
                    jmXmcSi.L$1 = objectRef6;
                    jmXmcSi.L$2 = null;
                    jmXmcSi.label = 4;
                    objUTIfLNK1 = gyx10a7.uTIfLNK0(str, jmXmcSi);
                    if (objUTIfLNK1 != coroutine_suspended) {
                        objectRef7 = objectRef4;
                        objectRef8 = objectRef6;
                        obj3 = objUTIfLNK1;
                        mY3jR2 = (p613u2.MY3jR) obj3;
                        if (mY3jR2 != null) {
                            AXYSYCVY2 = p672w2.U080F.pXVfQS.aXYSYCVY(mY3jR2);
                            objectRef8.element = AXYSYCVY2;
                            if (!AXYSYCVY2.oZuW0()) {
                                jmXmcSi.L$0 = objectRef7;
                                jmXmcSi.L$1 = objectRef8;
                                jmXmcSi.L$2 = objectRef8;
                                jmXmcSi.label = 5;
                                objRjljd6i2 = rjljd6i(AXYSYCVY2, jmXmcSi);
                                if (objRjljd6i2 != coroutine_suspended) {
                                    objectRef9 = objectRef7;
                                    objectRef6 = objectRef8;
                                    t11 = objRjljd6i2;
                                }
                            }
                        }
                        Ref.ObjectRef objectRef15 = objectRef7;
                        objectRef6 = objectRef8;
                        objectRef4 = objectRef15;
                    }
                    return coroutine_suspended;
                }
                u080f = (p672w2.U080F) objectRef4.element;
                if (u080f == null) {
                    return (p672w2.U080F) objectRef6.element;
                }
                return u080f;
            }
            if (i11 == 3) {
                objectRef4 = (Ref.ObjectRef) jmXmcSi.L$2;
                objectRef5 = (Ref.ObjectRef) jmXmcSi.L$1;
                str = (String) jmXmcSi.L$0;
                ResultKt.throwOnFailure(obj4);
                t10 = obj4;
                objectRef4.element = t10;
                objectRef4 = objectRef5;
                objectRef6 = new Ref.ObjectRef();
                if (objectRef4.element == 0) {
                    com.paytm.android.chat.data.db.room.dao.Gyx10a gyx10a8 = this.ivfTYNl;
                    jmXmcSi.L$0 = objectRef4;
                    jmXmcSi.L$1 = objectRef6;
                    jmXmcSi.L$2 = null;
                    jmXmcSi.label = 4;
                    objUTIfLNK1 = gyx10a8.uTIfLNK0(str, jmXmcSi);
                    if (objUTIfLNK1 != coroutine_suspended) {
                        objectRef7 = objectRef4;
                        objectRef8 = objectRef6;
                        obj3 = objUTIfLNK1;
                        mY3jR2 = (p613u2.MY3jR) obj3;
                        if (mY3jR2 != null) {
                            AXYSYCVY2 = p672w2.U080F.pXVfQS.aXYSYCVY(mY3jR2);
                            objectRef8.element = AXYSYCVY2;
                            if (!AXYSYCVY2.oZuW0()) {
                                jmXmcSi.L$0 = objectRef7;
                                jmXmcSi.L$1 = objectRef8;
                                jmXmcSi.L$2 = objectRef8;
                                jmXmcSi.label = 5;
                                objRjljd6i2 = rjljd6i(AXYSYCVY2, jmXmcSi);
                                if (objRjljd6i2 != coroutine_suspended) {
                                    objectRef9 = objectRef7;
                                    objectRef6 = objectRef8;
                                    t11 = objRjljd6i2;
                                }
                            }
                        }
                        Ref.ObjectRef objectRef16 = objectRef7;
                        objectRef6 = objectRef8;
                        objectRef4 = objectRef16;
                    }
                    return coroutine_suspended;
                }
                u080f = (p672w2.U080F) objectRef4.element;
                if (u080f == null) {
                    return (p672w2.U080F) objectRef6.element;
                }
                return u080f;
            }
            if (i11 == 4) {
                objectRef8 = (Ref.ObjectRef) jmXmcSi.L$1;
                objectRef7 = (Ref.ObjectRef) jmXmcSi.L$0;
                ResultKt.throwOnFailure(obj4);
                obj3 = obj4;
                mY3jR2 = (p613u2.MY3jR) obj3;
                if (mY3jR2 != null) {
                    AXYSYCVY2 = p672w2.U080F.pXVfQS.aXYSYCVY(mY3jR2);
                    objectRef8.element = AXYSYCVY2;
                    if (!AXYSYCVY2.oZuW0()) {
                        jmXmcSi.L$0 = objectRef7;
                        jmXmcSi.L$1 = objectRef8;
                        jmXmcSi.L$2 = objectRef8;
                        jmXmcSi.label = 5;
                        objRjljd6i2 = rjljd6i(AXYSYCVY2, jmXmcSi);
                        if (objRjljd6i2 != coroutine_suspended) {
                            objectRef9 = objectRef7;
                            objectRef6 = objectRef8;
                            t11 = objRjljd6i2;
                        }
                        return coroutine_suspended;
                    }
                    u080f = (p672w2.U080F) objectRef4.element;
                    if (u080f == null) {
                        return (p672w2.U080F) objectRef6.element;
                    }
                    return u080f;
                }
                Ref.ObjectRef objectRef17 = objectRef7;
                objectRef6 = objectRef8;
                objectRef4 = objectRef17;
                u080f = (p672w2.U080F) objectRef4.element;
                if (u080f == null) {
                    return (p672w2.U080F) objectRef6.element;
                }
                return u080f;
            }
            if (i11 != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef8 = (Ref.ObjectRef) jmXmcSi.L$2;
            objectRef6 = (Ref.ObjectRef) jmXmcSi.L$1;
            objectRef9 = (Ref.ObjectRef) jmXmcSi.L$0;
            ResultKt.throwOnFailure(obj4);
            t11 = obj4;
        }
        objectRef8.element = t11;
        objectRef4 = objectRef9;
        u080f = (p672w2.U080F) objectRef4.element;
        if (u080f == null) {
            return (p672w2.U080F) objectRef6.element;
        }
        return u080f;
        ?? r10 = (G2.VI3TfJlk) obj;
        if (r10 != 0) {
            objectRef2.element = r10;
        }
        objectRef = objectRef2;
        vI3TfJlkELbhX59K = vI3TfJlk;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(vI3TfJlkELbhX59K);
        arrayList2.add(objectRef.element);
        String strAXYSYCVY2 = com.paytm.android.chat.Bv3FS.aXYSYCVY(chatPayeeUser2);
        w2.U080F.AAnYcst aAnYcst2 = p672w2.U080F.pXVfQS;
        String strZDWsfFRp3 = aAnYcst2.zDWsfFRp(1, arrayList2, strAXYSYCVY2);
        strZDWsfFRp = aAnYcst2.zDWsfFRp(2, arrayList2, strAXYSYCVY2);
        objectRef3 = new Ref.ObjectRef();
        com.paytm.android.chat.data.db.room.dao.Gyx10a gyx10a9 = this.ivfTYNl;
        jmXmcSi.L$0 = strZDWsfFRp;
        jmXmcSi.L$1 = objectRef3;
        jmXmcSi.L$2 = null;
        jmXmcSi.label = 2;
        objUTIfLNK0 = gyx10a9.uTIfLNK0(strZDWsfFRp3, jmXmcSi);
        if (objUTIfLNK0 != coroutine_suspended) {
            str = strZDWsfFRp;
            objectRef4 = objectRef3;
            obj2 = objUTIfLNK0;
            mY3jR = (p613u2.MY3jR) obj2;
            if (mY3jR != null) {
                AXYSYCVY = p672w2.U080F.pXVfQS.aXYSYCVY(mY3jR);
                objectRef4.element = AXYSYCVY;
                if (AXYSYCVY.oZuW0()) {
                    jmXmcSi.L$0 = str;
                    jmXmcSi.L$1 = objectRef4;
                    jmXmcSi.L$2 = objectRef4;
                    jmXmcSi.label = 3;
                    objRjljd6i = rjljd6i(AXYSYCVY, jmXmcSi);
                    if (objRjljd6i != coroutine_suspended) {
                        objectRef5 = objectRef4;
                        t10 = objRjljd6i;
                        objectRef4.element = t10;
                        objectRef4 = objectRef5;
                        objectRef6 = new Ref.ObjectRef();
                        if (objectRef4.element == 0) {
                            com.paytm.android.chat.data.db.room.dao.Gyx10a gyx10a10 = this.ivfTYNl;
                            jmXmcSi.L$0 = objectRef4;
                            jmXmcSi.L$1 = objectRef6;
                            jmXmcSi.L$2 = null;
                            jmXmcSi.label = 4;
                            objUTIfLNK1 = gyx10a10.uTIfLNK0(str, jmXmcSi);
                            if (objUTIfLNK1 != coroutine_suspended) {
                                objectRef7 = objectRef4;
                                objectRef8 = objectRef6;
                                obj3 = objUTIfLNK1;
                                mY3jR2 = (p613u2.MY3jR) obj3;
                                if (mY3jR2 != null) {
                                    AXYSYCVY2 = p672w2.U080F.pXVfQS.aXYSYCVY(mY3jR2);
                                    objectRef8.element = AXYSYCVY2;
                                    if (!AXYSYCVY2.oZuW0()) {
                                        jmXmcSi.L$0 = objectRef7;
                                        jmXmcSi.L$1 = objectRef8;
                                        jmXmcSi.L$2 = objectRef8;
                                        jmXmcSi.label = 5;
                                        objRjljd6i2 = rjljd6i(AXYSYCVY2, jmXmcSi);
                                        if (objRjljd6i2 != coroutine_suspended) {
                                            objectRef9 = objectRef7;
                                            objectRef6 = objectRef8;
                                            t11 = objRjljd6i2;
                                            objectRef8.element = t11;
                                            objectRef4 = objectRef9;
                                        }
                                    }
                                }
                                Ref.ObjectRef objectRef18 = objectRef7;
                                objectRef6 = objectRef8;
                                objectRef4 = objectRef18;
                            }
                        }
                    }
                } else {
                    objectRef6 = new Ref.ObjectRef();
                    if (objectRef4.element == 0) {
                        com.paytm.android.chat.data.db.room.dao.Gyx10a gyx10a11 = this.ivfTYNl;
                        jmXmcSi.L$0 = objectRef4;
                        jmXmcSi.L$1 = objectRef6;
                        jmXmcSi.L$2 = null;
                        jmXmcSi.label = 4;
                        objUTIfLNK1 = gyx10a11.uTIfLNK0(str, jmXmcSi);
                        if (objUTIfLNK1 != coroutine_suspended) {
                            objectRef7 = objectRef4;
                            objectRef8 = objectRef6;
                            obj3 = objUTIfLNK1;
                            mY3jR2 = (p613u2.MY3jR) obj3;
                            if (mY3jR2 != null) {
                                AXYSYCVY2 = p672w2.U080F.pXVfQS.aXYSYCVY(mY3jR2);
                                objectRef8.element = AXYSYCVY2;
                                if (!AXYSYCVY2.oZuW0()) {
                                    jmXmcSi.L$0 = objectRef7;
                                    jmXmcSi.L$1 = objectRef8;
                                    jmXmcSi.L$2 = objectRef8;
                                    jmXmcSi.label = 5;
                                    objRjljd6i2 = rjljd6i(AXYSYCVY2, jmXmcSi);
                                    if (objRjljd6i2 != coroutine_suspended) {
                                        objectRef9 = objectRef7;
                                        objectRef6 = objectRef8;
                                        t11 = objRjljd6i2;
                                        objectRef8.element = t11;
                                        objectRef4 = objectRef9;
                                    }
                                }
                            }
                            Ref.ObjectRef objectRef19 = objectRef7;
                            objectRef6 = objectRef8;
                            objectRef4 = objectRef19;
                        }
                    }
                }
            } else {
                objectRef6 = new Ref.ObjectRef();
                if (objectRef4.element == 0) {
                    com.paytm.android.chat.data.db.room.dao.Gyx10a gyx10a12 = this.ivfTYNl;
                    jmXmcSi.L$0 = objectRef4;
                    jmXmcSi.L$1 = objectRef6;
                    jmXmcSi.L$2 = null;
                    jmXmcSi.label = 4;
                    objUTIfLNK1 = gyx10a12.uTIfLNK0(str, jmXmcSi);
                    if (objUTIfLNK1 != coroutine_suspended) {
                        objectRef7 = objectRef4;
                        objectRef8 = objectRef6;
                        obj3 = objUTIfLNK1;
                        mY3jR2 = (p613u2.MY3jR) obj3;
                        if (mY3jR2 != null) {
                            AXYSYCVY2 = p672w2.U080F.pXVfQS.aXYSYCVY(mY3jR2);
                            objectRef8.element = AXYSYCVY2;
                            if (!AXYSYCVY2.oZuW0()) {
                                jmXmcSi.L$0 = objectRef7;
                                jmXmcSi.L$1 = objectRef8;
                                jmXmcSi.L$2 = objectRef8;
                                jmXmcSi.label = 5;
                                objRjljd6i2 = rjljd6i(AXYSYCVY2, jmXmcSi);
                                if (objRjljd6i2 != coroutine_suspended) {
                                    objectRef9 = objectRef7;
                                    objectRef6 = objectRef8;
                                    t11 = objRjljd6i2;
                                    objectRef8.element = t11;
                                    objectRef4 = objectRef9;
                                }
                            }
                        }
                        Ref.ObjectRef objectRef110 = objectRef7;
                        objectRef6 = objectRef8;
                        objectRef4 = objectRef110;
                    }
                }
            }
            u080f = (p672w2.U080F) objectRef4.element;
            if (u080f == null) {
                return (p672w2.U080F) objectRef6.element;
            }
            return u080f;
        }
        return coroutine_suspended;
    }

    @Override // J2.MY3jR
    public Object eszJ2B0a(List list, Continuation continuation) {
        return this.ivfTYNl.uYRSwDm(list, continuation);
    }

    @Override // J2.MY3jR
    public Object f4bPf(int i10, long j10, Continuation continuation) {
        Object objF4bPf = this.ivfTYNl.f4bPf(i10, Boxing.boxLong(j10), continuation);
        return objF4bPf == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objF4bPf : Unit.INSTANCE;
    }

    @Override // J2.MY3jR
    public kotlinx.coroutines.flow.HicDZW fIz14cTt() {
        return this.eszJ2B0a.eLbhX59K();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // K2.MY3jR
    public Object fk0tr(long j10, Continuation continuation) {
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
                PNhZ1c pNhZ1c = this.aXYSYCVY;
                n1vNRFSd.label = 1;
                if (pNhZ1c.eLbhX59K(j10, n1vNRFSd) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception unused) {
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // K2.MY3jR
    public Object gOqrBax(long j10, boolean z10, Continuation continuation) {
        EY5bX eY5bX;
        if (continuation instanceof EY5bX) {
            eY5bX = (EY5bX) continuation;
            int i10 = eY5bX.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eY5bX.label = i10 - Integer.MIN_VALUE;
            } else {
                eY5bX = new EY5bX(continuation);
            }
        } else {
            eY5bX = new EY5bX(continuation);
        }
        Object obj = eY5bX.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = eY5bX.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                PNhZ1c pNhZ1c = this.aXYSYCVY;
                eY5bX.label = 1;
                if (pNhZ1c.rJCQt16(j10, z10, eY5bX) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception unused) {
        }
        return Unit.INSTANCE;
    }

    @Override // K2.MY3jR
    public ECK8f gbFHS2(String channelUrl, String str) {
        Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
        return this.aXYSYCVY.zPJpxWz(channelUrl, str);
    }

    @Override // J2.MY3jR
    public Object hOK23P5(List list, Long l10, int i10, Continuation continuation) {
        Object objFIz14cTt = this.ivfTYNl.fIz14cTt(list, l10, i10, continuation);
        return objFIz14cTt == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFIz14cTt : Unit.INSTANCE;
    }

    @Override // K2.MY3jR
    public Object htsFy(List list, Continuation continuation) {
        return this.aXYSYCVY.ivfTYNl(list, continuation);
    }

    @Override // J2.MY3jR
    public kotlinx.coroutines.flow.HicDZW iQPti(String str) {
        return kotlinx.coroutines.flow.Lx1jI.sgXstV(new H8UuVVi(kotlinx.coroutines.flow.Lx1jI.eImdmIyv(this.ivfTYNl.jdF33N(str)), this), this.uYRSwDm);
    }

    @Override // com.paytm.android.chat.data.repository.datastores.local.N1vNRFSd
    public Object jAM6dcNA(Continuation continuation) {
        Object objEszJ2B0a = this.osx7Pl0E.eszJ2B0a(continuation);
        return objEszJ2B0a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEszJ2B0a : Unit.INSTANCE;
    }

    @Override // J2.MY3jR
    public kotlinx.coroutines.flow.HicDZW jNLC3lHE() {
        return kotlinx.coroutines.flow.Lx1jI.rJCQt16(new XbU7b(this.ivfTYNl.rjljd6i(CPCSyncState.UNSYNCED), this));
    }

    @Override // J2.MY3jR
    public Object jdF33N(Continuation continuation) {
        return this.ivfTYNl.c1pvtY(continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // J2.MY3jR
    public Object k1RnCK1W(List list, Continuation continuation) {
        LNd998w lNd998w;
        if (continuation instanceof LNd998w) {
            lNd998w = (LNd998w) continuation;
            int i10 = lNd998w.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lNd998w.label = i10 - Integer.MIN_VALUE;
            } else {
                lNd998w = new LNd998w(continuation);
            }
        } else {
            lNd998w = new LNd998w(continuation);
        }
        Object obj = lNd998w.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lNd998w.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                list.size();
                Result.Companion companion = Result.INSTANCE;
                com.paytm.android.chat.data.db.room.dao.MY3jR mY3jR = this.osx7Pl0E;
                boolean z10 = this.sMxPLer;
                lNd998w.label = 1;
                if (mY3jR.eLbhX59K(list, z10, lNd998w) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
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

    @Override // J2.MY3jR
    public ECK8f kOOHmYh(List channelCustomTypes, int i10, int i11, boolean z10, boolean z11, long j10, boolean z12, boolean z13, boolean z14) {
        Intrinsics.checkNotNullParameter(channelCustomTypes, "channelCustomTypes");
        com.paytm.android.chat.data.db.room.dao.Gyx10a gyx10a = this.ivfTYNl;
        List<String> excludedCustomTypes = this.rJCQt16.getExcludedCustomTypes();
        List<Integer> filterPayStatus = this.rJCQt16.getFilterPayStatus();
        if (filterPayStatus == null) {
            filterPayStatus = CollectionsKt.emptyList();
        }
        return gyx10a.dUI84(channelCustomTypes, excludedCustomTypes, i10, z11, filterPayStatus, j10, z12, this.rtsRj, this.bsO5Vo, MapsKt.emptyMap(), z14);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // K2.MY3jR
    public Object m7KrVcu(long j10, Continuation continuation) {
        Bv3FS bv3FS;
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
        Object objQLLw0g = bv3FS.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = bv3FS.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objQLLw0g);
            PNhZ1c pNhZ1c = this.aXYSYCVY;
            bv3FS.label = 1;
            objQLLw0g = pNhZ1c.qLLw0g(j10, bv3FS);
            if (objQLLw0g != coroutine_suspended) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objQLLw0g);
            return objQLLw0g;
        }
        ResultKt.throwOnFailure(objQLLw0g);
        kotlinx.coroutines.UjGBKKw ujGBKKw = this.yxejkub;
        VVpVRy vVpVRy = new VVpVRy((List) objQLLw0g, null);
        bv3FS.label = 2;
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKw, vVpVRy, bv3FS);
        return objDUI84 == coroutine_suspended ? coroutine_suspended : objDUI84;
    }

    @Override // J2.MY3jR
    public Object mK94T(List list, Continuation continuation) {
        Object objRrOpSI = this.ivfTYNl.rrOpSI(list, continuation);
        return objRrOpSI == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRrOpSI : Unit.INSTANCE;
    }

    @Override // K2.MY3jR
    public Object myMyVU(List list, Continuation continuation) {
        Object objMTWLV = this.aXYSYCVY.mTWLV(list, continuation);
        return objMTWLV == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMTWLV : Unit.INSTANCE;
    }

    @Override // J2.MY3jR
    public Object n84TFkA9(Continuation continuation) {
        return this.ivfTYNl.eImdmIyv(continuation);
    }

    @Override // K2.MY3jR
    public Object nZaGFW(p552s2.MY3jR mY3jR, Continuation continuation) {
        Object objUTIfLNK0 = this.aXYSYCVY.uTIfLNK0(mY3jR, continuation);
        return objUTIfLNK0 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUTIfLNK0 : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object nyeBEo(List list, Continuation continuation) {
        RNKsLmd rNKsLmd;
        List list2;
        if (continuation instanceof RNKsLmd) {
            rNKsLmd = (RNKsLmd) continuation;
            int i10 = rNKsLmd.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rNKsLmd.label = i10 - Integer.MIN_VALUE;
            } else {
                rNKsLmd = new RNKsLmd(continuation);
            }
        } else {
            rNKsLmd = new RNKsLmd(continuation);
        }
        RNKsLmd rNKsLmd2 = rNKsLmd;
        Object obj = rNKsLmd2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rNKsLmd2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!list.isEmpty()) {
                T2.MY3jR.eszJ2B0a.d3penA();
                list.size();
            }
            com.paytm.android.chat.data.db.room.dao.MY3jR mY3jR = this.osx7Pl0E;
            boolean z10 = this.sMxPLer;
            rNKsLmd2.L$0 = list;
            rNKsLmd2.label = 1;
            if (com.paytm.android.chat.data.db.room.dao.MY3jR.q1ORKN(mY3jR, list, false, z10, rNKsLmd2, 2, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
            list2 = list;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list2 = (List) rNKsLmd2.L$0;
            ResultKt.throwOnFailure(obj);
        }
        if (!list2.isEmpty()) {
            T2.MY3jR.eszJ2B0a.pGHyP(list2.size());
        }
        return Unit.INSTANCE;
    }

    @Override // K2.MY3jR
    public kotlinx.coroutines.flow.HicDZW oFBLnx7(p672w2.U080F channel, String str) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        return new SFMiYa(this.aXYSYCVY.rjljd6i(channel.myMyVU(), str), this.q1ORKN.eszJ2B0a(channel));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // K2.MY3jR
    public Object oqgjooY(List list, Continuation continuation) {
        C0952AAnYcst c0952AAnYcst;
        if (continuation instanceof C0952AAnYcst) {
            c0952AAnYcst = (C0952AAnYcst) continuation;
            int i10 = c0952AAnYcst.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0952AAnYcst.label = i10 - Integer.MIN_VALUE;
            } else {
                c0952AAnYcst = new C0952AAnYcst(continuation);
            }
        } else {
            c0952AAnYcst = new C0952AAnYcst(continuation);
        }
        Object obj = c0952AAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c0952AAnYcst.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                PNhZ1c pNhZ1c = this.aXYSYCVY;
                c0952AAnYcst.label = 1;
                if (pNhZ1c.eszJ2B0a(list, c0952AAnYcst) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception unused) {
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004e, code lost:
    
        if (r8 == r1) goto L21;
     */
    @Override // J2.MY3jR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object oyaOvpOs(long r6, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.paytm.android.chat.data.repository.datastores.local.AAnYcst.JQAVH
            if (r0 == 0) goto L13
            r0 = r8
            com.paytm.android.chat.data.repository.datastores.local.AAnYcst$JQAVH r0 = (com.paytm.android.chat.data.repository.datastores.local.AAnYcst.JQAVH) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.paytm.android.chat.data.repository.datastores.local.AAnYcst$JQAVH r0 = new com.paytm.android.chat.data.repository.datastores.local.AAnYcst$JQAVH
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r8)
            goto L51
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L46
        L38:
            kotlin.ResultKt.throwOnFailure(r8)
            com.paytm.android.chat.data.db.room.dao.Gyx10a r8 = r5.ivfTYNl
            r0.label = r4
            java.lang.Object r8 = r8.jAM6dcNA(r6, r0)
            if (r8 != r1) goto L46
            goto L50
        L46:
            java.util.List r8 = (java.util.List) r8
            r0.label = r3
            java.lang.Object r8 = r5.rJCQt16(r8, r0)
            if (r8 != r1) goto L51
        L50:
            return r1
        L51:
            java.util.List r8 = (java.util.List) r8
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.data.repository.datastores.local.AAnYcst.oyaOvpOs(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // K2.MY3jR
    public Object pGHyP(String str, p672w2.U080F u080f, Continuation continuation) {
        U080F u080f2;
        MessageMapper messageMapper;
        if (continuation instanceof U080F) {
            u080f2 = (U080F) continuation;
            int i10 = u080f2.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                u080f2.label = i10 - Integer.MIN_VALUE;
            } else {
                u080f2 = new U080F(continuation);
            }
        } else {
            u080f2 = new U080F(continuation);
        }
        Object obj = u080f2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = u080f2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            MessageMapper messageMapperEszJ2B0a = this.q1ORKN.eszJ2B0a(u080f);
            PNhZ1c pNhZ1c = this.aXYSYCVY;
            String strMyMyVU = u080f.myMyVU();
            u080f2.L$0 = messageMapperEszJ2B0a;
            u080f2.label = 1;
            Object objQ1ORKN = pNhZ1c.q1ORKN(strMyMyVU, 15, u080f2);
            if (objQ1ORKN != coroutine_suspended) {
                obj = objQ1ORKN;
                messageMapper = messageMapperEszJ2B0a;
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        messageMapper = (MessageMapper) u080f2.L$0;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.UjGBKKw ujGBKKw = this.yxejkub;
        VI3TfJlk vI3TfJlk = new VI3TfJlk((List) obj, messageMapper, null);
        u080f2.L$0 = null;
        u080f2.label = 2;
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKw, vI3TfJlk, u080f2);
        return objDUI84 == coroutine_suspended ? coroutine_suspended : objDUI84;
    }

    @Override // J2.MY3jR
    public Object pIeOLUO0(List list, MarkAsReadUpdateState markAsReadUpdateState, Continuation continuation) {
        Object objWtGiK9b = this.ivfTYNl.wtGiK9b(list, markAsReadUpdateState, continuation);
        return objWtGiK9b == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWtGiK9b : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // J2.MY3jR
    public Object pXVfQS(ChatPayeeUser chatPayeeUser, ChatPayeeUser chatPayeeUser2, p672w2.U080F u080f, Map map, Boolean bool, Continuation continuation) {
        Qq2TyU2J qq2TyU2J;
        if (continuation instanceof Qq2TyU2J) {
            qq2TyU2J = (Qq2TyU2J) continuation;
            int i10 = qq2TyU2J.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                qq2TyU2J.label = i10 - Integer.MIN_VALUE;
            } else {
                qq2TyU2J = new Qq2TyU2J(continuation);
            }
        } else {
            qq2TyU2J = new Qq2TyU2J(continuation);
        }
        Qq2TyU2J qq2TyU2J2 = qq2TyU2J;
        Object obj = qq2TyU2J2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = qq2TyU2J2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            qq2TyU2J2.L$0 = u080f;
            qq2TyU2J2.label = 1;
            return yxejkub(chatPayeeUser, chatPayeeUser2, map, u080f, bool, qq2TyU2J2) == coroutine_suspended ? coroutine_suspended : u080f;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        p672w2.U080F u080f2 = (p672w2.U080F) qq2TyU2J2.L$0;
        ResultKt.throwOnFailure(obj);
        return u080f2;
    }

    @Override // L2.AAnYcst
    public Object pv6OM(List list, Continuation continuation) {
        Object objMTWLV = this.eszJ2B0a.mTWLV(list, continuation);
        return objMTWLV == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMTWLV : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object q1ORKN(String str, Continuation continuation) {
        Gyx10a gyx10a;
        if (continuation instanceof Gyx10a) {
            gyx10a = (Gyx10a) continuation;
            int i10 = gyx10a.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gyx10a.label = i10 - Integer.MIN_VALUE;
            } else {
                gyx10a = new Gyx10a(continuation);
            }
        } else {
            gyx10a = new Gyx10a(continuation);
        }
        Object objDUI84 = gyx10a.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = gyx10a.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objDUI84);
            String strAXYSYCVY = p492q2.AAnYcst.aXYSYCVY(p492q2.AAnYcst.eszJ2B0a(str));
            FOuNY fOuNY = this.eszJ2B0a;
            gyx10a.label = 1;
            objDUI84 = fOuNY.dUI84(null, strAXYSYCVY, gyx10a);
            if (objDUI84 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objDUI84);
        }
        DBUserEntry dBUserEntry = (DBUserEntry) objDUI84;
        if (dBUserEntry != null) {
            return G2.VI3TfJlk.sVizei.aXYSYCVY(dBUserEntry);
        }
        return null;
    }

    @Override // J2.MY3jR
    public kotlinx.coroutines.flow.HicDZW qCP0O(List customTypes) {
        Intrinsics.checkNotNullParameter(customTypes, "customTypes");
        return this.ivfTYNl.mK94T(customTypes);
    }

    public final String qLLw0g() {
        return this.mTWLV;
    }

    @Override // L2.AAnYcst
    public Object rCZ0V(Map map, boolean z10, Continuation continuation) {
        Object objUYRSwDm = this.eszJ2B0a.uYRSwDm(map, z10, continuation);
        return objUYRSwDm == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUYRSwDm : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0058  */
    /* JADX WARN: Code duplicated, block: B:19:0x006c  */
    /* JADX WARN: Code duplicated, block: B:21:0x0078  */
    /* JADX WARN: Code duplicated, block: B:22:0x007f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0093 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x00aa A[PHI: r2 r5 r9
  0x00aa: PHI (r2v2 java.util.Collection) = (r2v3 java.util.Collection), (r2v6 java.util.Collection), (r2v6 java.util.Collection) binds: [B:18:0x006a, B:29:0x00a2, B:31:0x00a8] A[DONT_GENERATE, DONT_INLINE]
  0x00aa: PHI (r5v1 java.util.HashSet) = (r5v2 java.util.HashSet), (r5v4 java.util.HashSet), (r5v4 java.util.HashSet) binds: [B:18:0x006a, B:29:0x00a2, B:31:0x00a8] A[DONT_GENERATE, DONT_INLINE]
  0x00aa: PHI (r9v3 java.util.Iterator) = (r9v4 java.util.Iterator), (r9v6 java.util.Iterator), (r9v6 java.util.Iterator) binds: [B:18:0x006a, B:29:0x00a2, B:31:0x00a8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x006a -> B:32:0x00aa). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0078 -> B:33:0x00ab). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0091 -> B:25:0x0094). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object rJCQt16(java.util.List r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.paytm.android.chat.data.repository.datastores.local.AAnYcst.ZKBAd
            if (r0 == 0) goto L13
            r0 = r10
            com.paytm.android.chat.data.repository.datastores.local.AAnYcst$ZKBAd r0 = (com.paytm.android.chat.data.repository.datastores.local.AAnYcst.ZKBAd) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.paytm.android.chat.data.repository.datastores.local.AAnYcst$ZKBAd r0 = new com.paytm.android.chat.data.repository.datastores.local.AAnYcst$ZKBAd
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 != r4) goto L36
            java.lang.Object r9 = r0.L$2
            java.util.Iterator r9 = (java.util.Iterator) r9
            java.lang.Object r2 = r0.L$1
            java.util.Collection r2 = (java.util.Collection) r2
            java.lang.Object r5 = r0.L$0
            java.util.HashSet r5 = (java.util.HashSet) r5
            kotlin.ResultKt.throwOnFailure(r10)
            goto L94
        L36:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3e:
            kotlin.ResultKt.throwOnFailure(r10)
            java.util.HashSet r10 = new java.util.HashSet
            r10.<init>()
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r9 = r9.iterator()
            r5 = r10
        L52:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto Lb1
            java.lang.Object r10 = r9.next()
            u2.MY3jR r10 = (p613u2.MY3jR) r10
            t2.MY3jR r6 = r10.eszJ2B0a()
            java.lang.String r6 = r6.egsKh()
            boolean r6 = r5.add(r6)
            if (r6 == 0) goto Laa
            t2.MY3jR r6 = r10.eszJ2B0a()
            com.paytm.android.chat.data.models.sync.base.CPCSyncState r6 = r6.z3luKc()
            com.paytm.android.chat.data.models.sync.base.CPCSyncState r7 = com.paytm.android.chat.data.models.sync.base.CPCSyncState.SYNCED
            if (r6 != r7) goto L7f
            w2.U080F$AAnYcst r6 = p672w2.U080F.pXVfQS
            w2.U080F r10 = r6.aXYSYCVY(r10)
            goto Lab
        L7f:
            w2.U080F$AAnYcst r6 = p672w2.U080F.pXVfQS
            w2.U080F r10 = r6.aXYSYCVY(r10)
            r0.L$0 = r5
            r0.L$1 = r2
            r0.L$2 = r9
            r0.label = r4
            java.lang.Object r10 = r8.rjljd6i(r10, r0)
            if (r10 != r1) goto L94
            return r1
        L94:
            w2.U080F r10 = (p672w2.U080F) r10
            com.paytm.android.chat.data.models.messages.MPCMessagePreview r6 = r10.yiLiUsMh()
            if (r6 == 0) goto La1
            java.lang.String r6 = r6.getPreviewText()
            goto La2
        La1:
            r6 = r3
        La2:
            if (r6 == 0) goto Laa
            boolean r6 = kotlin.text.StringsKt.isBlank(r6)
            if (r6 == 0) goto Lab
        Laa:
            r10 = r3
        Lab:
            if (r10 == 0) goto L52
            r2.add(r10)
            goto L52
        Lb1:
            java.util.List r2 = (java.util.List) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.data.repository.datastores.local.AAnYcst.rJCQt16(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:33:0x008d A[Catch: all -> 0x00b4, TRY_LEAVE, TryCatch #1 {all -> 0x00b4, blocks: (B:31:0x0087, B:33:0x008d, B:43:0x00b6, B:44:0x00cd, B:46:0x00d3, B:47:0x00e1), top: B:58:0x0087 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:39:0x00af A[Catch: all -> 0x003d, TRY_LEAVE, TryCatch #3 {all -> 0x003d, blocks: (B:13:0x0038, B:37:0x00ab, B:39:0x00af), top: B:62:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00a8 -> B:37:0x00ab). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object rjljd6i(p672w2.U080F r9, kotlin.coroutines.Continuation r10) {
        /*
            Method dump skipped, instruction units count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.data.repository.datastores.local.AAnYcst.rjljd6i(w2.U080F, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // J2.MY3jR
    public Object rrOpSI(Map map, p672w2.U080F u080f, Continuation continuation) {
        I1KGSb0S i1KGSb0S;
        if (continuation instanceof I1KGSb0S) {
            i1KGSb0S = (I1KGSb0S) continuation;
            int i10 = i1KGSb0S.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                i1KGSb0S.label = i10 - Integer.MIN_VALUE;
            } else {
                i1KGSb0S = new I1KGSb0S(continuation);
            }
        } else {
            i1KGSb0S = new I1KGSb0S(continuation);
        }
        Object obj = i1KGSb0S.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = i1KGSb0S.label;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p672w2.U080F u080f2 = (p672w2.U080F) i1KGSb0S.L$0;
            ResultKt.throwOnFailure(obj);
            return u080f2;
        }
        ResultKt.throwOnFailure(obj);
        Iterator it2 = u080f.oqgjooY().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            G2.VI3TfJlk vI3TfJlk = (G2.VI3TfJlk) it2.next();
            com.paytm.android.chat.bean.jsonbean.U080F u080f3 = (com.paytm.android.chat.bean.jsonbean.U080F) map.get(vI3TfJlk.aXYSYCVY());
            if (u080f3 != null) {
                ChannelMetaData channelMetaDataPXVfQS = u080f.pXVfQS();
                vI3TfJlk.jdF33N(u080f3, channelMetaDataPXVfQS != null ? channelMetaDataPXVfQS.getUserPhoneHash() : null);
            }
        }
        if (!u080f.gGesuy64()) {
            G2.VI3TfJlk vI3TfJlkGbFHS2 = u080f.gbFHS2();
            u080f.hFmLjv(vI3TfJlkGbFHS2 != null ? vI3TfJlkGbFHS2.egsKh() : null);
        }
        i1KGSb0S.L$0 = u080f;
        i1KGSb0S.label = 1;
        return e13FQ6(u080f, i1KGSb0S) == coroutine_suspended ? coroutine_suspended : u080f;
    }

    @Override // J2.MY3jR
    public List rtsRj(List customTypes) {
        Intrinsics.checkNotNullParameter(customTypes, "customTypes");
        return this.ivfTYNl.oyaOvpOs(customTypes);
    }

    @Override // K2.MY3jR
    public Object sMxPLer(Continuation continuation) {
        return this.aXYSYCVY.dUI84(continuation);
    }

    @Override // K2.MY3jR
    public Object sVizei(long j10, Long l10, Continuation continuation) {
        Object objJAM6dcNA = this.aXYSYCVY.jAM6dcNA(j10, l10, continuation);
        return objJAM6dcNA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objJAM6dcNA : Unit.INSTANCE;
    }

    @Override // J2.MY3jR
    public Object sgCXktTD(List list, Continuation continuation) {
        return this.ivfTYNl.yxejkub(list, continuation);
    }

    @Override // J2.MY3jR
    public kotlinx.coroutines.flow.HicDZW sgXstV(CJRCommonNetworkCall.VerticalId verticalId, String query, List channelCustomTypes, int i10, boolean z10, long j10, boolean z11, boolean z12, Map customTypeWithWeights, boolean z13, boolean z14) {
        kotlinx.coroutines.flow.HicDZW hicDZWIvfTYNl;
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(channelCustomTypes, "channelCustomTypes");
        Intrinsics.checkNotNullParameter(customTypeWithWeights, "customTypeWithWeights");
        String string = StringsKt.trim((CharSequence) query).toString();
        if (z13) {
            hicDZWIvfTYNl = this.ivfTYNl.sMxPLer(channelCustomTypes, i10);
        } else if (StringsKt.isBlank(string)) {
            com.paytm.android.chat.data.db.room.dao.Gyx10a gyx10a = this.ivfTYNl;
            List<String> excludedCustomTypes = this.rJCQt16.getExcludedCustomTypes();
            List<Integer> filterPayStatus = this.rJCQt16.getFilterPayStatus();
            if (filterPayStatus == null) {
                filterPayStatus = CollectionsKt.emptyList();
            }
            hicDZWIvfTYNl = gyx10a.ivfTYNl(channelCustomTypes, excludedCustomTypes, i10, z10, filterPayStatus, j10, z11, this.rtsRj, this.bsO5Vo, customTypeWithWeights, z14);
        } else {
            com.paytm.android.chat.data.db.room.dao.Gyx10a gyx10a2 = this.ivfTYNl;
            String str = Ac.RFQ3AA8.GTM_LABEL_PERCENTAGE + string + Ac.RFQ3AA8.GTM_LABEL_PERCENTAGE;
            String strZPJpxWz = zPJpxWz(string);
            List<String> excludedCustomTypes2 = this.rJCQt16.getExcludedCustomTypes();
            List<Integer> filterPayStatus2 = this.rJCQt16.getFilterPayStatus();
            if (filterPayStatus2 == null) {
                filterPayStatus2 = CollectionsKt.emptyList();
            }
            hicDZWIvfTYNl = gyx10a2.z3luKc(channelCustomTypes, excludedCustomTypes2, str, strZPJpxWz, i10, z10, filterPayStatus2, j10, z11, this.rtsRj, this.oyaOvpOs, this.bsO5Vo, z12, customTypeWithWeights, this.uTIfLNK0.eImdmIyv(), z14, this.n84TFkA9);
        }
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        Ref.LongRef longRef = new Ref.LongRef();
        return new IMpOqqn(kotlinx.coroutines.flow.Lx1jI.rrOpSI(kotlinx.coroutines.flow.Lx1jI.hOK23P5(hicDZWIvfTYNl, new PGzD6265(longRef, null, verticalId, i10, query, channelCustomTypes)), new AliKj1I(booleanRef, longRef, null, i10, this, verticalId, query, channelCustomTypes)));
    }

    @Override // K2.MY3jR
    public kotlinx.coroutines.flow.HicDZW supclA(String channelUrl, int i10) {
        Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
        return new Lx1jI(this.aXYSYCVY.osx7Pl0E(channelUrl, i10));
    }

    @Override // J2.MY3jR
    public kotlinx.coroutines.flow.HicDZW u4hrVG5i(String uniqueIdentifier) {
        Intrinsics.checkNotNullParameter(uniqueIdentifier, "uniqueIdentifier");
        return kotlinx.coroutines.flow.Lx1jI.sgXstV(new LksRT6(kotlinx.coroutines.flow.Lx1jI.eImdmIyv(this.ivfTYNl.gA0EO(uniqueIdentifier)), this), this.uYRSwDm);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v6, types: [G2.VI3TfJlk, T] */
    public Object uTIfLNK0(String str, Continuation continuation) {
        NUIvmoc nUIvmoc;
        if (continuation instanceof NUIvmoc) {
            nUIvmoc = (NUIvmoc) continuation;
            int i10 = nUIvmoc.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                nUIvmoc.label = i10 - Integer.MIN_VALUE;
            } else {
                nUIvmoc = new NUIvmoc(continuation);
            }
        } else {
            nUIvmoc = new NUIvmoc(continuation);
        }
        Object objIvfTYNl = nUIvmoc.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = nUIvmoc.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objIvfTYNl);
            FOuNY fOuNY = this.eszJ2B0a;
            nUIvmoc.label = 1;
            objIvfTYNl = fOuNY.ivfTYNl(str, nUIvmoc);
            if (objIvfTYNl == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objIvfTYNl);
        }
        DBUserEntry dBUserEntry = (DBUserEntry) objIvfTYNl;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (dBUserEntry != null) {
            objectRef.element = G2.VI3TfJlk.sVizei.aXYSYCVY(dBUserEntry);
        }
        return objectRef.element;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object uYRSwDm(long j10, Continuation continuation) {
        O5Z56VT6 o5z56vt6;
        if (continuation instanceof O5Z56VT6) {
            o5z56vt6 = (O5Z56VT6) continuation;
            int i10 = o5z56vt6.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                o5z56vt6.label = i10 - Integer.MIN_VALUE;
            } else {
                o5z56vt6 = new O5Z56VT6(continuation);
            }
        } else {
            o5z56vt6 = new O5Z56VT6(continuation);
        }
        Object objOsx7Pl0E = o5z56vt6.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = o5z56vt6.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objOsx7Pl0E);
            FOuNY fOuNY = this.eszJ2B0a;
            o5z56vt6.label = 1;
            objOsx7Pl0E = fOuNY.osx7Pl0E(j10, o5z56vt6);
            if (objOsx7Pl0E == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objOsx7Pl0E);
        }
        DBUserEntry dBUserEntry = (DBUserEntry) objOsx7Pl0E;
        if (dBUserEntry != null) {
            return G2.VI3TfJlk.sVizei.aXYSYCVY(dBUserEntry);
        }
        return null;
    }

    @Override // com.paytm.android.chat.data.repository.datastores.local.N1vNRFSd
    public Object wZvYQ(Continuation continuation) {
        Object objDUI84 = this.osx7Pl0E.dUI84(continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:42:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f8 A[PHI: r9 r10 r11
  0x00f8: PHI (r9v8 net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser) = 
  (r9v5 net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser)
  (r9v12 net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser)
 binds: [B:35:0x00d2, B:45:0x00f6] A[DONT_GENERATE, DONT_INLINE]
  0x00f8: PHI (r10v4 java.util.List) = (r10v2 java.util.List), (r10v7 java.util.List) binds: [B:35:0x00d2, B:45:0x00f6] A[DONT_GENERATE, DONT_INLINE]
  0x00f8: PHI (r11v10 kotlin.jvm.internal.Ref$ObjectRef) = (r11v7 kotlin.jvm.internal.Ref$ObjectRef), (r11v16 kotlin.jvm.internal.Ref$ObjectRef) binds: [B:35:0x00d2, B:45:0x00f6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:49:0x0131 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v15, types: [G2.VI3TfJlk, T] */
    /* JADX WARN: Type inference failed for: r2v12, types: [G2.VI3TfJlk, T] */
    /* JADX WARN: Type inference failed for: r2v5, types: [G2.VI3TfJlk, T] */
    /* JADX WARN: Type inference failed for: r9v1, types: [G2.VI3TfJlk, H2.MY3jR, T] */
    @Override // J2.MY3jR
    public Object wtGiK9b(ChatPayeeUser chatPayeeUser, ChatPayeeUser chatPayeeUser2, Continuation continuation) {
        RFQ3AA8 rfq3aa8;
        List arrayList;
        Ref.ObjectRef objectRef;
        Object obj;
        Ref.ObjectRef objectRef2;
        ChatPayeeUser chatPayeeUser3;
        List list;
        Ref.ObjectRef objectRef3;
        ?? ELbhX59K;
        String strEszJ2B0a;
        Object objQ1ORKN;
        ChatPayeeUser chatPayeeUser4;
        Ref.ObjectRef objectRef4;
        p672w2.U080F u080fELbhX59K;
        List listListOf;
        ?? r11;
        if (continuation instanceof RFQ3AA8) {
            rfq3aa8 = (RFQ3AA8) continuation;
            int i10 = rfq3aa8.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rfq3aa8.label = i10 - Integer.MIN_VALUE;
            } else {
                rfq3aa8 = new RFQ3AA8(continuation);
            }
        } else {
            rfq3aa8 = new RFQ3AA8(continuation);
        }
        Object obj2 = rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa8.label;
        if (i11 != 0) {
            if (i11 == 1) {
                objectRef2 = (Ref.ObjectRef) rfq3aa8.L$2;
                List list2 = (List) rfq3aa8.L$1;
                ChatPayeeUser chatPayeeUser5 = (ChatPayeeUser) rfq3aa8.L$0;
                ResultKt.throwOnFailure(obj2);
                arrayList = list2;
                chatPayeeUser2 = chatPayeeUser5;
                obj = obj2;
            } else {
                if (i11 != 2) {
                    if (i11 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p672w2.U080F u080f = (p672w2.U080F) rfq3aa8.L$0;
                    ResultKt.throwOnFailure(obj2);
                    return u080f;
                }
                objectRef4 = (Ref.ObjectRef) rfq3aa8.L$2;
                list = (List) rfq3aa8.L$1;
                chatPayeeUser4 = (ChatPayeeUser) rfq3aa8.L$0;
                ResultKt.throwOnFailure(obj2);
            }
            r11 = (G2.VI3TfJlk) obj2;
            if (r11 != 0) {
                r11.tV9jQB5((G2.VI3TfJlk) objectRef4.element);
            }
            if (r11 != 0) {
                objectRef4.element = r11;
            }
            objectRef3 = objectRef4;
            chatPayeeUser3 = chatPayeeUser4;
            ((G2.VI3TfJlk) objectRef3.element).bJd1xA(false);
            ((G2.VI3TfJlk) objectRef3.element).gGesuy64(false);
            ((G2.VI3TfJlk) objectRef3.element).jwHWK(false);
            list.add(objectRef3.element);
            u080fELbhX59K = p672w2.U080F.pXVfQS.eLbhX59K(list, com.paytm.android.chat.Bv3FS.aXYSYCVY(chatPayeeUser3));
            listListOf = CollectionsKt.listOf(u080fELbhX59K);
            rfq3aa8.L$0 = u080fELbhX59K;
            rfq3aa8.L$1 = null;
            rfq3aa8.L$2 = null;
            rfq3aa8.label = 3;
            if (baBvqf(listListOf, rfq3aa8) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return u080fELbhX59K;
        }
        ResultKt.throwOnFailure(obj2);
        arrayList = new ArrayList();
        objectRef = new Ref.ObjectRef();
        ?? ELbhX59K2 = G2.VI3TfJlk.sVizei.eLbhX59K(chatPayeeUser);
        objectRef.element = ELbhX59K2;
        String strEszJ2B0a2 = ELbhX59K2.eszJ2B0a();
        if (strEszJ2B0a2 != null) {
            rfq3aa8.L$0 = chatPayeeUser2;
            rfq3aa8.L$1 = arrayList;
            rfq3aa8.L$2 = objectRef;
            rfq3aa8.label = 1;
            Object objQ1ORKN2 = q1ORKN(strEszJ2B0a2, rfq3aa8);
            if (objQ1ORKN2 != coroutine_suspended) {
                obj = objQ1ORKN2;
                objectRef2 = objectRef;
            }
        } else {
            chatPayeeUser3 = chatPayeeUser2;
            list = arrayList;
            ((G2.VI3TfJlk) objectRef.element).pfHToxF(true);
            list.add(objectRef.element);
            objectRef3 = new Ref.ObjectRef();
            ELbhX59K = G2.VI3TfJlk.sVizei.eLbhX59K(chatPayeeUser3);
            objectRef3.element = ELbhX59K;
            if (chatPayeeUser3 instanceof BankChatPayeeUser) {
                ELbhX59K.oG3PNj(Boxing.boxInt(w2.U080F.MY3jR.NEW_ACCREFID.getStatusCode()));
            }
            strEszJ2B0a = ((G2.VI3TfJlk) objectRef3.element).eszJ2B0a();
            if (strEszJ2B0a != null) {
                rfq3aa8.L$0 = chatPayeeUser3;
                rfq3aa8.L$1 = list;
                rfq3aa8.L$2 = objectRef3;
                rfq3aa8.label = 2;
                objQ1ORKN = q1ORKN(strEszJ2B0a, rfq3aa8);
                if (objQ1ORKN != coroutine_suspended) {
                    chatPayeeUser4 = chatPayeeUser3;
                    objectRef4 = objectRef3;
                    obj2 = objQ1ORKN;
                    r11 = (G2.VI3TfJlk) obj2;
                    if (r11 != 0) {
                        r11.tV9jQB5((G2.VI3TfJlk) objectRef4.element);
                    }
                    if (r11 != 0) {
                        objectRef4.element = r11;
                    }
                    objectRef3 = objectRef4;
                    chatPayeeUser3 = chatPayeeUser4;
                    ((G2.VI3TfJlk) objectRef3.element).bJd1xA(false);
                    ((G2.VI3TfJlk) objectRef3.element).gGesuy64(false);
                    ((G2.VI3TfJlk) objectRef3.element).jwHWK(false);
                    list.add(objectRef3.element);
                    u080fELbhX59K = p672w2.U080F.pXVfQS.eLbhX59K(list, com.paytm.android.chat.Bv3FS.aXYSYCVY(chatPayeeUser3));
                    listListOf = CollectionsKt.listOf(u080fELbhX59K);
                    rfq3aa8.L$0 = u080fELbhX59K;
                    rfq3aa8.L$1 = null;
                    rfq3aa8.L$2 = null;
                    rfq3aa8.label = 3;
                    if (baBvqf(listListOf, rfq3aa8) == coroutine_suspended) {
                        return u080fELbhX59K;
                    }
                }
            } else {
                ((G2.VI3TfJlk) objectRef3.element).bJd1xA(false);
                ((G2.VI3TfJlk) objectRef3.element).gGesuy64(false);
                ((G2.VI3TfJlk) objectRef3.element).jwHWK(false);
                list.add(objectRef3.element);
                u080fELbhX59K = p672w2.U080F.pXVfQS.eLbhX59K(list, com.paytm.android.chat.Bv3FS.aXYSYCVY(chatPayeeUser3));
                listListOf = CollectionsKt.listOf(u080fELbhX59K);
                rfq3aa8.L$0 = u080fELbhX59K;
                rfq3aa8.L$1 = null;
                rfq3aa8.L$2 = null;
                rfq3aa8.label = 3;
                if (baBvqf(listListOf, rfq3aa8) == coroutine_suspended) {
                    return u080fELbhX59K;
                }
            }
        }
        return coroutine_suspended;
        ?? r10 = (G2.VI3TfJlk) obj;
        if (r10 != 0) {
            r10.tV9jQB5((G2.VI3TfJlk) objectRef2.element);
        }
        if (r10 != 0) {
            objectRef2.element = r10;
        }
        objectRef = objectRef2;
        chatPayeeUser3 = chatPayeeUser2;
        list = arrayList;
        ((G2.VI3TfJlk) objectRef.element).pfHToxF(true);
        list.add(objectRef.element);
        objectRef3 = new Ref.ObjectRef();
        ELbhX59K = G2.VI3TfJlk.sVizei.eLbhX59K(chatPayeeUser3);
        objectRef3.element = ELbhX59K;
        if (chatPayeeUser3 instanceof BankChatPayeeUser) {
            ELbhX59K.oG3PNj(Boxing.boxInt(w2.U080F.MY3jR.NEW_ACCREFID.getStatusCode()));
        }
        strEszJ2B0a = ((G2.VI3TfJlk) objectRef3.element).eszJ2B0a();
        if (strEszJ2B0a != null) {
            rfq3aa8.L$0 = chatPayeeUser3;
            rfq3aa8.L$1 = list;
            rfq3aa8.L$2 = objectRef3;
            rfq3aa8.label = 2;
            objQ1ORKN = q1ORKN(strEszJ2B0a, rfq3aa8);
            if (objQ1ORKN != coroutine_suspended) {
                chatPayeeUser4 = chatPayeeUser3;
                objectRef4 = objectRef3;
                obj2 = objQ1ORKN;
                r11 = (G2.VI3TfJlk) obj2;
                if (r11 != 0) {
                    r11.tV9jQB5((G2.VI3TfJlk) objectRef4.element);
                }
                if (r11 != 0) {
                    objectRef4.element = r11;
                }
                objectRef3 = objectRef4;
                chatPayeeUser3 = chatPayeeUser4;
                ((G2.VI3TfJlk) objectRef3.element).bJd1xA(false);
                ((G2.VI3TfJlk) objectRef3.element).gGesuy64(false);
                ((G2.VI3TfJlk) objectRef3.element).jwHWK(false);
                list.add(objectRef3.element);
                u080fELbhX59K = p672w2.U080F.pXVfQS.eLbhX59K(list, com.paytm.android.chat.Bv3FS.aXYSYCVY(chatPayeeUser3));
                listListOf = CollectionsKt.listOf(u080fELbhX59K);
                rfq3aa8.L$0 = u080fELbhX59K;
                rfq3aa8.L$1 = null;
                rfq3aa8.L$2 = null;
                rfq3aa8.label = 3;
                if (baBvqf(listListOf, rfq3aa8) == coroutine_suspended) {
                    return u080fELbhX59K;
                }
            }
        } else {
            ((G2.VI3TfJlk) objectRef3.element).bJd1xA(false);
            ((G2.VI3TfJlk) objectRef3.element).gGesuy64(false);
            ((G2.VI3TfJlk) objectRef3.element).jwHWK(false);
            list.add(objectRef3.element);
            u080fELbhX59K = p672w2.U080F.pXVfQS.eLbhX59K(list, com.paytm.android.chat.Bv3FS.aXYSYCVY(chatPayeeUser3));
            listListOf = CollectionsKt.listOf(u080fELbhX59K);
            rfq3aa8.L$0 = u080fELbhX59K;
            rfq3aa8.L$1 = null;
            rfq3aa8.L$2 = null;
            rfq3aa8.label = 3;
            if (baBvqf(listListOf, rfq3aa8) == coroutine_suspended) {
                return u080fELbhX59K;
            }
        }
        return coroutine_suspended;
    }

    @Override // J2.MY3jR
    public kotlinx.coroutines.flow.HicDZW yRhi0ouT(List customTypes) {
        Intrinsics.checkNotNullParameter(customTypes, "customTypes");
        return this.ivfTYNl.rtsRj(customTypes);
    }

    @Override // K2.MY3jR
    public Object yiLiUsMh(long j10, String str, Continuation continuation) {
        Object objOyaOvpOs = this.aXYSYCVY.oyaOvpOs(j10, str, continuation);
        return objOyaOvpOs == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOyaOvpOs : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object yxejkub(ChatPayeeUser chatPayeeUser, ChatPayeeUser chatPayeeUser2, Map map, p672w2.U080F u080f, Boolean bool, Continuation continuation) {
        RkdvoZ rkdvoZ;
        List list;
        if (continuation instanceof RkdvoZ) {
            rkdvoZ = (RkdvoZ) continuation;
            int i10 = rkdvoZ.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rkdvoZ.label = i10 - Integer.MIN_VALUE;
            } else {
                rkdvoZ = new RkdvoZ(continuation);
            }
        } else {
            rkdvoZ = new RkdvoZ(continuation);
        }
        Object obj = rkdvoZ.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rkdvoZ.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            List<G2.VI3TfJlk> arrayList = new ArrayList();
            for (G2.VI3TfJlk vI3TfJlk : u080f.oqgjooY()) {
                com.paytm.android.chat.bean.jsonbean.U080F u080f2 = (com.paytm.android.chat.bean.jsonbean.U080F) map.get(vI3TfJlk.aXYSYCVY());
                if (u080f2 != null) {
                    vI3TfJlk.jdF33N(u080f2, null);
                }
                arrayList.add(vI3TfJlk);
            }
            String userId = this.qLLw0g.getUserId();
            for (G2.VI3TfJlk vI3TfJlk2 : arrayList) {
                if (Intrinsics.areEqual(userId, vI3TfJlk2.aXYSYCVY())) {
                    vI3TfJlk2.gA0EO(chatPayeeUser);
                } else if (Intrinsics.areEqual(chatPayeeUser2.getIdentifier(), vI3TfJlk2.eszJ2B0a())) {
                    vI3TfJlk2.gA0EO(chatPayeeUser2);
                    vI3TfJlk2.rD35B(bool);
                } else if (chatPayeeUser2 instanceof BankChatPayeeUser) {
                    BankChatPayeeUser bankChatPayeeUser = (BankChatPayeeUser) chatPayeeUser2;
                    if (bankChatPayeeUser.getMobileNo() != null && Intrinsics.areEqual(bankChatPayeeUser.getMobileNo(), vI3TfJlk2.e13FQ6())) {
                        vI3TfJlk2.gA0EO(chatPayeeUser2);
                        vI3TfJlk2.rD35B(bool);
                    }
                } else if (chatPayeeUser2 instanceof CustomerChatPayeeUser) {
                    CustomerChatPayeeUser customerChatPayeeUser = (CustomerChatPayeeUser) chatPayeeUser2;
                    if (customerChatPayeeUser.getMobileNo() != null && Intrinsics.areEqual(customerChatPayeeUser.getMobileNo(), vI3TfJlk2.e13FQ6())) {
                        vI3TfJlk2.gA0EO(chatPayeeUser2);
                        vI3TfJlk2.rD35B(bool);
                    }
                }
            }
            rkdvoZ.L$0 = u080f;
            rkdvoZ.L$1 = arrayList;
            rkdvoZ.label = 1;
            if (pv6OM(arrayList, rkdvoZ) == coroutine_suspended) {
                return coroutine_suspended;
            }
            list = arrayList;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) rkdvoZ.L$1;
            u080f = (p672w2.U080F) rkdvoZ.L$0;
            ResultKt.throwOnFailure(obj);
        }
        u080f.pjLCAo(list);
        if (!u080f.gGesuy64()) {
            G2.VI3TfJlk vI3TfJlkGbFHS2 = u080f.gbFHS2();
            u080f.hFmLjv(vI3TfJlkGbFHS2 != null ? vI3TfJlkGbFHS2.egsKh() : null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // L2.AAnYcst
    public Object z3luKc(String str, Continuation continuation) {
        AXWzg4r aXWzg4r;
        if (continuation instanceof AXWzg4r) {
            aXWzg4r = (AXWzg4r) continuation;
            int i10 = aXWzg4r.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aXWzg4r.label = i10 - Integer.MIN_VALUE;
            } else {
                aXWzg4r = new AXWzg4r(continuation);
            }
        } else {
            aXWzg4r = new AXWzg4r(continuation);
        }
        Object objDUI84 = aXWzg4r.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aXWzg4r.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objDUI84);
            String strAXYSYCVY = p492q2.AAnYcst.aXYSYCVY(p492q2.AAnYcst.eszJ2B0a(str));
            FOuNY fOuNY = this.eszJ2B0a;
            aXWzg4r.label = 1;
            objDUI84 = fOuNY.dUI84(strAXYSYCVY, null, aXWzg4r);
            if (objDUI84 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objDUI84);
        }
        DBUserEntry dBUserEntry = (DBUserEntry) objDUI84;
        if (dBUserEntry != null) {
            return G2.VI3TfJlk.sVizei.aXYSYCVY(dBUserEntry);
        }
        return null;
    }

    @Override // J2.MY3jR
    public Object zDWsfFRp(String str, Continuation continuation) {
        return this.zDWsfFRp.zDWsfFRp(str, continuation);
    }

    public final String zPJpxWz(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (CollectionsKt.listOf((Object[]) new String[]{"upi", "bank"}).contains(lowerCase)) {
            return lowerCase;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:54:0x0110  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    @Override // J2.MY3jR
    public Object zgyCN88q(ChatPayeeUser chatPayeeUser, ChatPayeeUser chatPayeeUser2, Map map, p672w2.U080F u080f, p672w2.U080F u080f2, Continuation continuation) {
        XR9Xco xR9Xco;
        Map map2;
        ChatPayeeUser chatPayeeUser3;
        ChatPayeeUser chatPayeeUser4;
        p672w2.U080F u080f3;
        p672w2.U080F u080f4;
        p613u2.MY3jR mY3jR;
        p672w2.U080F u080f5;
        p672w2.U080F u080fAXYSYCVY;
        String strMyMyVU;
        com.paytm.android.chat.data.db.room.dao.Gyx10a gyx10a;
        AAnYcst aAnYcst;
        p672w2.U080F u080f6;
        com.paytm.android.chat.data.db.room.dao.MY3jR mY3jR2;
        List listListOf;
        boolean z10;
        Object objM429constructorimpl;
        p672w2.U080F u080f7 = u080f2;
        if (continuation instanceof XR9Xco) {
            xR9Xco = (XR9Xco) continuation;
            int i10 = xR9Xco.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                xR9Xco.label = i10 - Integer.MIN_VALUE;
            } else {
                xR9Xco = new XR9Xco(continuation);
            }
        } else {
            xR9Xco = new XR9Xco(continuation);
        }
        XR9Xco xR9Xco2 = xR9Xco;
        Object objUTIfLNK0 = xR9Xco2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = xR9Xco2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objUTIfLNK0);
            com.paytm.android.chat.data.db.room.dao.Gyx10a gyx10a2 = this.ivfTYNl;
            String strNZaGFW = u080f7 != null ? u080f7.nZaGFW() : null;
            xR9Xco2.L$0 = chatPayeeUser;
            xR9Xco2.L$1 = chatPayeeUser2;
            map2 = map;
            xR9Xco2.L$2 = map2;
            xR9Xco2.L$3 = u080f;
            xR9Xco2.L$4 = u080f7;
            xR9Xco2.label = 1;
            objUTIfLNK0 = gyx10a2.uTIfLNK0(strNZaGFW, xR9Xco2);
            if (objUTIfLNK0 != coroutine_suspended) {
                chatPayeeUser3 = chatPayeeUser;
                chatPayeeUser4 = chatPayeeUser2;
                u080f3 = u080f;
            }
            return coroutine_suspended;
        }
        if (i11 == 1) {
            u080f7 = (p672w2.U080F) xR9Xco2.L$4;
            p672w2.U080F u080f8 = (p672w2.U080F) xR9Xco2.L$3;
            Map map3 = (Map) xR9Xco2.L$2;
            ChatPayeeUser chatPayeeUser5 = (ChatPayeeUser) xR9Xco2.L$1;
            ChatPayeeUser chatPayeeUser6 = (ChatPayeeUser) xR9Xco2.L$0;
            ResultKt.throwOnFailure(objUTIfLNK0);
            map2 = map3;
            chatPayeeUser4 = chatPayeeUser5;
            chatPayeeUser3 = chatPayeeUser6;
            u080f3 = u080f8;
        } else {
            if (i11 == 2) {
                mY3jR = (p613u2.MY3jR) xR9Xco2.L$2;
                u080f4 = (p672w2.U080F) xR9Xco2.L$1;
                u080f5 = (p672w2.U080F) xR9Xco2.L$0;
                ResultKt.throwOnFailure(objUTIfLNK0);
                u080fAXYSYCVY = p672w2.U080F.pXVfQS.aXYSYCVY(u080f5.h50zL1N(mY3jR));
                if (u080f4 != null && (strMyMyVU = u080f4.myMyVU()) != null) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        gyx10a = this.ivfTYNl;
                        xR9Xco2.L$0 = u080fAXYSYCVY;
                        xR9Xco2.L$1 = this;
                        xR9Xco2.L$2 = null;
                        xR9Xco2.label = 3;
                        if (gyx10a.eLbhX59K(strMyMyVU, xR9Xco2) == coroutine_suspended) {
                            aAnYcst = this;
                            mY3jR2 = aAnYcst.osx7Pl0E;
                            listListOf = CollectionsKt.listOf(u080fAXYSYCVY);
                            z10 = aAnYcst.sMxPLer;
                            xR9Xco2.L$0 = u080fAXYSYCVY;
                            xR9Xco2.L$1 = null;
                            xR9Xco2.label = 4;
                            if (com.paytm.android.chat.data.db.room.dao.MY3jR.q1ORKN(mY3jR2, listListOf, false, z10, xR9Xco2, 2, null) != coroutine_suspended) {
                                u080f6 = u080fAXYSYCVY;
                                objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
                                u080fAXYSYCVY = u080f6;
                                Result.m428boximpl(objM429constructorimpl);
                            }
                        }
                        return coroutine_suspended;
                    } catch (Throwable th2) {
                        th = th2;
                        u080f6 = u080fAXYSYCVY;
                        Result.Companion companion2 = Result.INSTANCE;
                        objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th));
                    }
                }
                return u080fAXYSYCVY;
            }
            if (i11 != 3) {
                if (i11 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                u080f6 = (p672w2.U080F) xR9Xco2.L$0;
                try {
                    ResultKt.throwOnFailure(objUTIfLNK0);
                    objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
                } catch (Throwable th3) {
                    th = th3;
                    Result.Companion companion3 = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th));
                }
                u080fAXYSYCVY = u080f6;
                Result.m428boximpl(objM429constructorimpl);
                return u080fAXYSYCVY;
            }
            aAnYcst = (AAnYcst) xR9Xco2.L$1;
            p672w2.U080F u080f9 = (p672w2.U080F) xR9Xco2.L$0;
            try {
                ResultKt.throwOnFailure(objUTIfLNK0);
                u080fAXYSYCVY = u080f9;
                mY3jR2 = aAnYcst.osx7Pl0E;
                listListOf = CollectionsKt.listOf(u080fAXYSYCVY);
                z10 = aAnYcst.sMxPLer;
                xR9Xco2.L$0 = u080fAXYSYCVY;
                xR9Xco2.L$1 = null;
                xR9Xco2.label = 4;
                if (com.paytm.android.chat.data.db.room.dao.MY3jR.q1ORKN(mY3jR2, listListOf, false, z10, xR9Xco2, 2, null) != coroutine_suspended) {
                    u080f6 = u080fAXYSYCVY;
                    objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
                    u080fAXYSYCVY = u080f6;
                    Result.m428boximpl(objM429constructorimpl);
                    return u080fAXYSYCVY;
                }
                return coroutine_suspended;
            } catch (Throwable th4) {
                th = th4;
                u080f6 = u080f9;
                Result.Companion companion4 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th));
            }
        }
        p613u2.MY3jR mY3jR3 = (p613u2.MY3jR) objUTIfLNK0;
        if (mY3jR3 == null) {
            return null;
        }
        xR9Xco2.L$0 = u080f3;
        xR9Xco2.L$1 = u080f7;
        xR9Xco2.L$2 = mY3jR3;
        xR9Xco2.L$3 = null;
        xR9Xco2.L$4 = null;
        xR9Xco2.label = 2;
        if (yxejkub(chatPayeeUser3, chatPayeeUser4, map2, u080f3, null, xR9Xco2) != coroutine_suspended) {
            u080f4 = u080f7;
            mY3jR = mY3jR3;
            u080f5 = u080f3;
            u080fAXYSYCVY = p672w2.U080F.pXVfQS.aXYSYCVY(u080f5.h50zL1N(mY3jR));
            if (u080f4 != null) {
                Result.Companion companion5 = Result.INSTANCE;
                gyx10a = this.ivfTYNl;
                xR9Xco2.L$0 = u080fAXYSYCVY;
                xR9Xco2.L$1 = this;
                xR9Xco2.L$2 = null;
                xR9Xco2.label = 3;
                if (gyx10a.eLbhX59K(strMyMyVU, xR9Xco2) == coroutine_suspended) {
                    aAnYcst = this;
                    mY3jR2 = aAnYcst.osx7Pl0E;
                    listListOf = CollectionsKt.listOf(u080fAXYSYCVY);
                    z10 = aAnYcst.sMxPLer;
                    xR9Xco2.L$0 = u080fAXYSYCVY;
                    xR9Xco2.L$1 = null;
                    xR9Xco2.label = 4;
                    if (com.paytm.android.chat.data.db.room.dao.MY3jR.q1ORKN(mY3jR2, listListOf, false, z10, xR9Xco2, 2, null) != coroutine_suspended) {
                        u080f6 = u080fAXYSYCVY;
                        objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
                        u080fAXYSYCVY = u080f6;
                        Result.m428boximpl(objM429constructorimpl);
                    }
                }
            }
            return u080fAXYSYCVY;
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0071  */
    /* JADX WARN: Code duplicated, block: B:24:0x0083  */
    /* JADX WARN: Code duplicated, block: B:27:0x0092  */
    /* JADX WARN: Code duplicated, block: B:29:0x0096  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0092 -> B:28:0x0093). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0096 -> B:30:0x0097). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // J2.MY3jR
    public java.lang.Object zlPyDfl(java.util.List r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.paytm.android.chat.data.repository.datastores.local.AAnYcst.HicDZW
            if (r0 == 0) goto L13
            r0 = r7
            com.paytm.android.chat.data.repository.datastores.local.AAnYcst$HicDZW r0 = (com.paytm.android.chat.data.repository.datastores.local.AAnYcst.HicDZW) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.paytm.android.chat.data.repository.datastores.local.AAnYcst$HicDZW r0 = new com.paytm.android.chat.data.repository.datastores.local.AAnYcst$HicDZW
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L44
            if (r2 == r4) goto L40
            if (r2 != r3) goto L38
            java.lang.Object r6 = r0.L$2
            java.util.Collection r6 = (java.util.Collection) r6
            java.lang.Object r2 = r0.L$1
            java.util.Iterator r2 = (java.util.Iterator) r2
            java.lang.Object r4 = r0.L$0
            java.util.Collection r4 = (java.util.Collection) r4
            kotlin.ResultKt.throwOnFailure(r7)
            goto L93
        L38:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L40:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L52
        L44:
            kotlin.ResultKt.throwOnFailure(r7)
            com.paytm.android.chat.data.db.room.dao.Gyx10a r7 = r5.ivfTYNl
            r0.label = r4
            java.lang.Object r7 = r7.n84TFkA9(r6, r0)
            if (r7 != r1) goto L52
            goto L91
        L52:
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.List r6 = kotlin.collections.CollectionsKt.filterNotNull(r7)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r7 = new java.util.ArrayList
            r2 = 10
            int r2 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r6, r2)
            r7.<init>(r2)
            java.util.Iterator r6 = r6.iterator()
            r2 = r6
            r6 = r7
        L6b:
            boolean r7 = r2.hasNext()
            if (r7 == 0) goto L9c
            java.lang.Object r7 = r2.next()
            u2.MY3jR r7 = (p613u2.MY3jR) r7
            w2.U080F$AAnYcst r4 = p672w2.U080F.pXVfQS
            w2.U080F r7 = r4.aXYSYCVY(r7)
            boolean r4 = r7.oZuW0()
            if (r4 != 0) goto L96
            r0.L$0 = r6
            r0.L$1 = r2
            r0.L$2 = r6
            r0.label = r3
            java.lang.Object r7 = r5.rjljd6i(r7, r0)
            if (r7 != r1) goto L92
        L91:
            return r1
        L92:
            r4 = r6
        L93:
            w2.U080F r7 = (p672w2.U080F) r7
            goto L97
        L96:
            r4 = r6
        L97:
            r6.add(r7)
            r6 = r4
            goto L6b
        L9c:
            java.util.List r6 = (java.util.List) r6
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.data.repository.datastores.local.AAnYcst.zlPyDfl(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
