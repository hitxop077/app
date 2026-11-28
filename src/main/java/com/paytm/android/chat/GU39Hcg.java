package com.paytm.android.chat;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.paytm.android.chat.activity.APCChat;
import com.paytm.android.chat.activity.APCProfile;
import com.paytm.android.chat.activity.PaytmChatMainActivity;
import com.paytm.android.chat.bean.jsonbean.TxNotifyData;
import com.paytm.android.chat.data.models.users.payments.MobileNumberChatPayeeUser;
import com.paytm.android.chat.usecase.channel.YcaGN;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.List;
import java.util.Objects;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QChIE25g;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.UjGBKKw;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.chat.ChatLaunchOption;
import net.one97.paytm.common.entity.chat.content.model.EPCChannelFishnetOptions;
import net.one97.paytm.common.entity.chat.content.model.EPCChannelFishnetResult;
import net.one97.paytm.common.entity.chat.content.model.MPCChatChannel;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatBankBeneficiary;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatMobileUser;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatUserType;
import net.one97.paytm.common.entity.chat.moneytransfer.CustomerChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.SubTitleDetails;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.common.entity.chat.split.SplitLaunchDetail;
import net.one97.paytm.common.entity.wallet.chatintegration.MTSDKPostPaymentResponse;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p217h2.ZQB7k;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class GU39Hcg {
    public final com.paytm.android.chat.data.repository.RFQ3AA8 aXYSYCVY;
    public final com.paytm.android.chat.usecase.mapper.MY3jR dUI84;
    public final com.paytm.android.chat.connectivity.MY3jR eLbhX59K;
    public final S2.MY3jR eszJ2B0a;
    public final com.paytm.android.chat.usecase.prefetch.MY3jR ivfTYNl;
    public final QChIE25g jAM6dcNA;
    public final UjGBKKw mTWLV;
    public IDClkQ0 n84TFkA9;
    public final com.paytm.android.chat.usecase.N1vNRFSd oZ7qYn;
    public final YcaGN osx7Pl0E;
    public IDClkQ0 oyaOvpOs;
    public final com.paytm.android.chat.AAnYcst q1ORKN;
    public final com.paytm.android.chat.usecase.messaging.JQAVH qLLw0g;
    public final UjGBKKw rJCQt16;
    public final com.paytm.android.chat.usecase.channel.XbU7b rjljd6i;
    public final QLaNltKD rtsRj;
    public final com.paytm.android.chat.usecase.messaging.MY3jR uTIfLNK0;
    public final com.paytm.android.chat.data.MY3jR uYRSwDm;
    public final com.paytm.android.chat.usecase.messaging.LNd998w yxejkub;
    public final R2.N1vNRFSd zDWsfFRp;
    public final com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR zPJpxWz;
    public static final MY3jR bsO5Vo = new MY3jR(null);
    public static final int sMxPLer = 8;
    public static final String c1pvtY = "PC_INVOKER";

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[ChatUserType.values().length];
            try {
                iArr[ChatUserType.MOBILE_NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ChatUserType.MERCHANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ChatUserType.CUSTOMER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ChatUserType.BANK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ChatUserType.VPA.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AXWzg4r extends AbstractCoroutineContextElement implements QChIE25g {
        public AXWzg4r(QChIE25g.MY3jR mY3jR) {
            super(mY3jR);
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) {
            RuntimeException runtimeException = new RuntimeException("Failed in GenericChatInteractionHelper due to " + th2.getMessage(), th2);
            String unused = GU39Hcg.c1pvtY;
            Ac.HicDZW.zDWsfFRp(runtimeException);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends SuspendLambda implements Function2 {
        int label;

        public Bv3FS(Continuation<? super Bv3FS> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GU39Hcg.this.new Bv3FS(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                com.paytm.android.chat.connectivity.MY3jR mY3jR = GU39Hcg.this.eLbhX59K;
                this.label = 1;
                if (mY3jR.zDWsfFRp(this) == coroutine_suspended) {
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
            return ((Bv3FS) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.chat.GU39Hcg$GU39Hcg, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class C0907GU39Hcg extends SuspendLambda implements Function2 {
        final /* synthetic */ ChatPayeeUser $receiver;
        final /* synthetic */ ChatPayeeUser $sender;
        final /* synthetic */ MTSDKPostPaymentResponse $txDetail;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0907GU39Hcg(ChatPayeeUser chatPayeeUser, ChatPayeeUser chatPayeeUser2, MTSDKPostPaymentResponse mTSDKPostPaymentResponse, Continuation<? super C0907GU39Hcg> continuation) {
            super(2, continuation);
            this.$sender = chatPayeeUser;
            this.$receiver = chatPayeeUser2;
            this.$txDetail = mTSDKPostPaymentResponse;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GU39Hcg.this.new C0907GU39Hcg(this.$sender, this.$receiver, this.$txDetail, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0057, code lost:
        
            if (r7 == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0070, code lost:
        
            if (r1.eszJ2B0a(r7, r3, r6) == r0) goto L24;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L25
                if (r1 == r4) goto L21
                if (r1 == r3) goto L1d
                if (r1 != r2) goto L15
                kotlin.ResultKt.throwOnFailure(r7)
                goto L73
            L15:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1d:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L5a
            L21:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L3b
            L25:
                kotlin.ResultKt.throwOnFailure(r7)
                com.paytm.android.chat.GU39Hcg r7 = com.paytm.android.chat.GU39Hcg.this
                com.paytm.android.chat.data.repository.RFQ3AA8 r7 = com.paytm.android.chat.GU39Hcg.qLLw0g(r7)
                net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser r1 = r6.$sender
                net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser r5 = r6.$receiver
                r6.label = r4
                java.lang.Object r7 = r7.egsKh(r1, r5, r6)
                if (r7 != r0) goto L3b
                goto L72
            L3b:
                w2.U080F r7 = (p672w2.U080F) r7
                if (r7 != 0) goto L5d
                com.paytm.android.chat.GU39Hcg$MY3jR r7 = com.paytm.android.chat.GU39Hcg.bsO5Vo
                r7.eszJ2B0a()
                r7.eszJ2B0a()
                com.paytm.android.chat.GU39Hcg r7 = com.paytm.android.chat.GU39Hcg.this
                com.paytm.android.chat.data.repository.RFQ3AA8 r7 = com.paytm.android.chat.GU39Hcg.qLLw0g(r7)
                net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser r1 = r6.$sender
                net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser r4 = r6.$receiver
                r6.label = r3
                java.lang.Object r7 = r7.wtGiK9b(r1, r4, r6)
                if (r7 != r0) goto L5a
                goto L72
            L5a:
                w2.U080F r7 = (p672w2.U080F) r7
                goto L62
            L5d:
                com.paytm.android.chat.GU39Hcg$MY3jR r1 = com.paytm.android.chat.GU39Hcg.bsO5Vo
                r1.eszJ2B0a()
            L62:
                com.paytm.android.chat.GU39Hcg r1 = com.paytm.android.chat.GU39Hcg.this
                com.paytm.android.chat.usecase.messaging.LNd998w r1 = com.paytm.android.chat.GU39Hcg.osx7Pl0E(r1)
                net.one97.paytm.common.entity.wallet.chatintegration.MTSDKPostPaymentResponse r3 = r6.$txDetail
                r6.label = r2
                java.lang.Object r7 = r1.eszJ2B0a(r7, r3, r6)
                if (r7 != r0) goto L73
            L72:
                return r0
            L73:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.GU39Hcg.C0907GU39Hcg.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C0907GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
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
            Object objOqgjooY = GU39Hcg.this.oqgjooY(null, null, this);
            return objOqgjooY == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOqgjooY : Result.m428boximpl(objOqgjooY);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        final /* synthetic */ String[] $eventValueArr;
        final /* synthetic */ MPCChatSourceTracker $sourceTracker;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(MPCChatSourceTracker mPCChatSourceTracker, String[] strArr, Continuation<? super HicDZW> continuation) {
            super(2, continuation);
            this.$sourceTracker = mPCChatSourceTracker;
            this.$eventValueArr = strArr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GU39Hcg.this.new HicDZW(this.$sourceTracker, this.$eventValueArr, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            R2.N1vNRFSd.uTIfLNK0(GU39Hcg.this.zDWsfFRp, "main-chat-screen", R2.W7Cnq5.CHAT_PRE_LAUNCH, new String[]{"", com.paytm.android.chat.Bv3FS.oZ7qYn(this.$sourceTracker)}, this.$eventValueArr, null, 16, null);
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
        final /* synthetic */ ChatPayeeUser $receiver;
        final /* synthetic */ ChatPayeeUser $sender;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JQAVH(ChatPayeeUser chatPayeeUser, ChatPayeeUser chatPayeeUser2, Continuation<? super JQAVH> continuation) {
            super(2, continuation);
            this.$sender = chatPayeeUser;
            this.$receiver = chatPayeeUser2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GU39Hcg.this.new JQAVH(this.$sender, this.$receiver, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = GU39Hcg.this.aXYSYCVY;
                ChatPayeeUser chatPayeeUser = this.$sender;
                ChatPayeeUser chatPayeeUser2 = this.$receiver;
                this.label = 1;
                if (rfq3aa8.yRhi0ouT(chatPayeeUser, chatPayeeUser2, this) == coroutine_suspended) {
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
            return ((JQAVH) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class Jg4Z0Io9 extends SuspendLambda implements Function2 {
        final /* synthetic */ com.paytm.android.chat.usecase.Bv3FS $mobileMapperSeedingStatus;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Jg4Z0Io9(com.paytm.android.chat.usecase.Bv3FS bv3FS, Continuation<? super Jg4Z0Io9> continuation) {
            super(2, continuation);
            this.$mobileMapperSeedingStatus = bv3FS;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GU39Hcg.this.new Jg4Z0Io9(this.$mobileMapperSeedingStatus, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x003e, code lost:
        
            if (r5.eszJ2B0a(r4) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r5)
                goto L41
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1a:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L32
            L1e:
                kotlin.ResultKt.throwOnFailure(r5)
                com.paytm.android.chat.GU39Hcg r5 = com.paytm.android.chat.GU39Hcg.this
                com.paytm.android.chat.usecase.N1vNRFSd r5 = com.paytm.android.chat.GU39Hcg.oZ7qYn(r5)
                com.paytm.android.chat.usecase.Bv3FS r1 = r4.$mobileMapperSeedingStatus
                r4.label = r3
                java.lang.Object r5 = r5.aXYSYCVY(r1, r4)
                if (r5 != r0) goto L32
                goto L40
            L32:
                com.paytm.android.chat.GU39Hcg r5 = com.paytm.android.chat.GU39Hcg.this
                com.paytm.android.chat.usecase.mapper.MY3jR r5 = com.paytm.android.chat.GU39Hcg.dUI84(r5)
                r4.label = r2
                java.lang.Object r5 = r5.eszJ2B0a(r4)
                if (r5 != r0) goto L41
            L40:
                return r0
            L41:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.GU39Hcg.Jg4Z0Io9.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Jg4Z0Io9) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class JmXmcSi extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> $onNoSelfTransferChannel;
        final /* synthetic */ MPCChatSourceTracker $source;
        final /* synthetic */ String $sourceMethod;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public JmXmcSi(Context context, MPCChatSourceTracker mPCChatSourceTracker, String str, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super JmXmcSi> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$source = mPCChatSourceTracker;
            this.$sourceMethod = str;
            this.$onNoSelfTransferChannel = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GU39Hcg.this.new JmXmcSi(this.$context, this.$source, this.$sourceMethod, this.$onNoSelfTransferChannel, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x004f, code lost:
        
            if (r14.invoke(r13) == r0) goto L18;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                r13 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r13.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r14)
                goto L52
            L12:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r0)
                throw r14
            L1a:
                kotlin.ResultKt.throwOnFailure(r14)
                goto L30
            L1e:
                kotlin.ResultKt.throwOnFailure(r14)
                com.paytm.android.chat.GU39Hcg r14 = com.paytm.android.chat.GU39Hcg.this
                com.paytm.android.chat.data.repository.RFQ3AA8 r14 = com.paytm.android.chat.GU39Hcg.qLLw0g(r14)
                r13.label = r3
                java.lang.Object r14 = r14.n84TFkA9(r13)
                if (r14 != r0) goto L30
                goto L51
            L30:
                r5 = r14
                java.lang.String r5 = (java.lang.String) r5
                if (r5 == 0) goto L47
                com.paytm.android.chat.GU39Hcg r3 = com.paytm.android.chat.GU39Hcg.this
                android.content.Context r4 = r13.$context
                net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker r8 = r13.$source
                java.lang.String r9 = r13.$sourceMethod
                r11 = 76
                r12 = 0
                r6 = 0
                r7 = 0
                r10 = 0
                com.paytm.android.chat.GU39Hcg.egsKh(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
                goto L52
            L47:
                kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r14 = r13.$onNoSelfTransferChannel
                r13.label = r2
                java.lang.Object r14 = r14.invoke(r13)
                if (r14 != r0) goto L52
            L51:
                return r0
            L52:
                kotlin.Unit r14 = kotlin.Unit.INSTANCE
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.GU39Hcg.JmXmcSi.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((JmXmcSi) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ ChatPayeeUser $receiver;
        final /* synthetic */ ChatPayeeUser $sender;
        final /* synthetic */ MTSDKPostPaymentResponse $txDetail;
        int label;
        final /* synthetic */ GU39Hcg this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(ChatPayeeUser chatPayeeUser, ChatPayeeUser chatPayeeUser2, MTSDKPostPaymentResponse mTSDKPostPaymentResponse, GU39Hcg gU39Hcg, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$sender = chatPayeeUser;
            this.$receiver = chatPayeeUser2;
            this.$txDetail = mTSDKPostPaymentResponse;
            this.this$0 = gU39Hcg;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new LNd998w(this.$sender, this.$receiver, this.$txDetail, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                GU39Hcg gU39Hcg = this.this$0;
                ChatPayeeUser chatPayeeUser = this.$sender;
                ChatPayeeUser chatPayeeUser2 = this.$receiver;
                MTSDKPostPaymentResponse mTSDKPostPaymentResponse = this.$txDetail;
                this.label = 1;
                if (GU39Hcg.sMxPLer(gU39Hcg, chatPayeeUser, chatPayeeUser2, mTSDKPostPaymentResponse, this) == coroutine_suspended) {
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

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class Lx1jI extends SuspendLambda implements Function2 {
        int label;

        public Lx1jI(Continuation<? super Lx1jI> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GU39Hcg.this.new Lx1jI(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                com.paytm.android.chat.usecase.N1vNRFSd n1vNRFSd = GU39Hcg.this.oZ7qYn;
                this.label = 1;
                if (n1vNRFSd.eszJ2B0a(this) == coroutine_suspended) {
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
            return ((Lx1jI) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String eszJ2B0a() {
            return GU39Hcg.c1pvtY;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ ChatPayeeUser $receiver;
        final /* synthetic */ ChatPayeeUser $sender;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(ChatPayeeUser chatPayeeUser, ChatPayeeUser chatPayeeUser2, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$sender = chatPayeeUser;
            this.$receiver = chatPayeeUser2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GU39Hcg.this.new N1vNRFSd(this.$sender, this.$receiver, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                com.paytm.android.chat.usecase.channel.XbU7b xbU7b = GU39Hcg.this.rjljd6i;
                ChatPayeeUser chatPayeeUser = this.$sender;
                ChatPayeeUser chatPayeeUser2 = this.$receiver;
                this.label = 1;
                if (xbU7b.aXYSYCVY(chatPayeeUser, chatPayeeUser2, this) == coroutine_suspended) {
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
            Object objHtsFy = GU39Hcg.this.htsFy(null, null, this);
            return objHtsFy == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objHtsFy : Result.m428boximpl(objHtsFy);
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
            Object objDhljW = GU39Hcg.this.dhljW(null, null, null, this);
            return objDhljW == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDhljW : Result.m428boximpl(objDhljW);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ EPCChannelFishnetOptions $fishnetOptions;
        final /* synthetic */ ChatPayeeUser $receiver;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(ChatPayeeUser chatPayeeUser, EPCChannelFishnetOptions ePCChannelFishnetOptions, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$receiver = chatPayeeUser;
            this.$fishnetOptions = ePCChannelFishnetOptions;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GU39Hcg.this.new RFQ3AA8(this.$receiver, this.$fishnetOptions, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = GU39Hcg.this.aXYSYCVY;
                CustomerChatPayeeUser customerChatPayeeUser = new CustomerChatPayeeUser(GU39Hcg.this.zPJpxWz.eImdmIyv(), GU39Hcg.this.zPJpxWz.sMxPLer(), GU39Hcg.this.zPJpxWz.getMobileNumber(), null, null);
                ChatPayeeUser chatPayeeUser = this.$receiver;
                this.label = 1;
                obj = rfq3aa8.egsKh(customerChatPayeeUser, chatPayeeUser, this);
                if (obj != coroutine_suspended) {
                }
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            com.paytm.android.chat.usecase.channel.XbU7b xbU7b = GU39Hcg.this.rjljd6i;
            EPCChannelFishnetOptions ePCChannelFishnetOptions = this.$fishnetOptions;
            this.label = 2;
            Object objEszJ2B0a = xbU7b.eszJ2B0a((p672w2.U080F) obj, ePCChannelFishnetOptions, false, this);
            return objEszJ2B0a == coroutine_suspended ? coroutine_suspended : objEszJ2B0a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super EPCChannelFishnetResult> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class SFMiYa extends SuspendLambda implements Function2 {
        final /* synthetic */ List<String> $txnIdList;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SFMiYa(List<String> list, Continuation<? super SFMiYa> continuation) {
            super(2, continuation);
            this.$txnIdList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GU39Hcg.this.new SFMiYa(this.$txnIdList, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                com.paytm.android.chat.usecase.messaging.JQAVH jqavh = GU39Hcg.this.qLLw0g;
                List<String> list = this.$txnIdList;
                this.label = 1;
                if (jqavh.eszJ2B0a(list, this) == coroutine_suspended) {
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
            return ((SFMiYa) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class U080F extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public U080F(Continuation<? super U080F> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objWZvYQ = GU39Hcg.this.wZvYQ(null, null, this);
            return objWZvYQ == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWZvYQ : Result.m428boximpl(objWZvYQ);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class VI3TfJlk extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public VI3TfJlk(Continuation<? super VI3TfJlk> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objAkPTh9t = GU39Hcg.this.akPTh9t(null, null, this);
            return objAkPTh9t == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAkPTh9t : Result.m428boximpl(objAkPTh9t);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy extends SuspendLambda implements Function2 {
        int label;

        public VVpVRy(Continuation<? super VVpVRy> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GU39Hcg.this.new VVpVRy(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (GU39Hcg.this.uTIfLNK0.eLbhX59K()) {
                    GU39Hcg.bsO5Vo.eszJ2B0a();
                    com.paytm.android.chat.connectivity.MY3jR mY3jR = GU39Hcg.this.eLbhX59K;
                    this.label = 1;
                    if (mY3jR.ivfTYNl(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    GU39Hcg.bsO5Vo.eszJ2B0a();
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
            return ((VVpVRy) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ ChatPayeeUser $receiver;
        final /* synthetic */ ChatPayeeUser $sender;
        final /* synthetic */ String $sourceMethod;
        final /* synthetic */ MPCChatSourceTracker $sourceTracker;
        final /* synthetic */ MTSDKPostPaymentResponse $txDetail;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(ChatPayeeUser chatPayeeUser, ChatPayeeUser chatPayeeUser2, MTSDKPostPaymentResponse mTSDKPostPaymentResponse, MPCChatSourceTracker mPCChatSourceTracker, String str, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$sender = chatPayeeUser;
            this.$receiver = chatPayeeUser2;
            this.$txDetail = mTSDKPostPaymentResponse;
            this.$sourceTracker = mPCChatSourceTracker;
            this.$sourceMethod = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(GU39Hcg gU39Hcg, ChatPayeeUser chatPayeeUser, MTSDKPostPaymentResponse mTSDKPostPaymentResponse, p672w2.U080F u080f) {
            R2.N1vNRFSd n1vNRFSd = gU39Hcg.zDWsfFRp;
            R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.MT_PAYMENT_SUCCESS;
            String strName = chatPayeeUser.getType().name();
            String paymentMode = mTSDKPostPaymentResponse.getPaymentMode();
            String strFIz14cTt = u080f.fIz14cTt();
            if (strFIz14cTt == null) {
                strFIz14cTt = "N/A";
            }
            n1vNRFSd.rjljd6i("main-chat-screen", w7Cnq5, strName, paymentMode, strFIz14cTt);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(GU39Hcg gU39Hcg, ChatPayeeUser chatPayeeUser, MTSDKPostPaymentResponse mTSDKPostPaymentResponse) {
            gU39Hcg.zDWsfFRp.rjljd6i("main-chat-screen", R2.W7Cnq5.MT_PAYMENT_SUCCESS, chatPayeeUser.getType().name(), mTSDKPostPaymentResponse.getPaymentMode(), "N/A");
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GU39Hcg.this.new W7Cnq5(this.$sender, this.$receiver, this.$txDetail, this.$sourceTracker, this.$sourceMethod, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = GU39Hcg.this.aXYSYCVY;
                ChatPayeeUser chatPayeeUser = this.$sender;
                final ChatPayeeUser chatPayeeUser2 = this.$receiver;
                final MTSDKPostPaymentResponse mTSDKPostPaymentResponse = this.$txDetail;
                final GU39Hcg gU39Hcg = GU39Hcg.this;
                Function1 function1 = new Function1() { // from class: com.paytm.android.chat.HicDZW
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return GU39Hcg.W7Cnq5.invokeSuspend$lambda$0(gU39Hcg, chatPayeeUser2, mTSDKPostPaymentResponse, (p672w2.U080F) obj2);
                    }
                };
                final GU39Hcg gU39Hcg2 = GU39Hcg.this;
                final ChatPayeeUser chatPayeeUser3 = this.$receiver;
                final MTSDKPostPaymentResponse mTSDKPostPaymentResponse2 = this.$txDetail;
                Function0 function0 = new Function0() { // from class: com.paytm.android.chat.JQAVH
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return GU39Hcg.W7Cnq5.invokeSuspend$lambda$1(gU39Hcg2, chatPayeeUser3, mTSDKPostPaymentResponse2);
                    }
                };
                String strOZ7qYn = com.paytm.android.chat.Bv3FS.oZ7qYn(this.$sourceTracker);
                String str = this.$sourceMethod;
                this.label = 1;
                if (rfq3aa8.pGHyP(chatPayeeUser, chatPayeeUser2, mTSDKPostPaymentResponse, function1, function0, strOZ7qYn, str, this) == coroutine_suspended) {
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
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class XR9Xco extends SuspendLambda implements Function2 {
        final /* synthetic */ long $messageId;
        final /* synthetic */ boolean $status;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XR9Xco(long j10, boolean z10, Continuation<? super XR9Xco> continuation) {
            super(2, continuation);
            this.$messageId = j10;
            this.$status = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GU39Hcg.this.new XR9Xco(this.$messageId, this.$status, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = GU39Hcg.this.aXYSYCVY;
                long j10 = this.$messageId;
                boolean z10 = this.$status;
                this.label = 1;
                if (rfq3aa8.d3penA(j10, z10, this) == coroutine_suspended) {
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
            return ((XR9Xco) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ ChatPayeeUser $receiver;
        final /* synthetic */ ChatPayeeUser $sender;
        final /* synthetic */ String $sourceMethod;
        final /* synthetic */ MPCChatSourceTracker $sourceTracker;
        final /* synthetic */ MTSDKPostPaymentResponse $txDetail;
        int label;
        final /* synthetic */ GU39Hcg this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(MTSDKPostPaymentResponse mTSDKPostPaymentResponse, ChatPayeeUser chatPayeeUser, ChatPayeeUser chatPayeeUser2, GU39Hcg gU39Hcg, MPCChatSourceTracker mPCChatSourceTracker, String str, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$txDetail = mTSDKPostPaymentResponse;
            this.$sender = chatPayeeUser;
            this.$receiver = chatPayeeUser2;
            this.this$0 = gU39Hcg;
            this.$sourceTracker = mPCChatSourceTracker;
            this.$sourceMethod = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new XbU7b(this.$txDetail, this.$sender, this.$receiver, this.this$0, this.$sourceTracker, this.$sourceMethod, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MTSDKPostPaymentResponse mTSDKPostPaymentResponse = this.$txDetail;
            if (!(mTSDKPostPaymentResponse != null ? Intrinsics.areEqual(mTSDKPostPaymentResponse.isChatNavigationEnabled(), Boxing.boxBoolean(true)) : false) && this.this$0.q1ORKN.aXYSYCVY("cNoRNPPS")) {
                GU39Hcg.bsO5Vo.eszJ2B0a();
            } else {
                GU39Hcg.bsO5Vo.eszJ2B0a();
                GU39Hcg.n84TFkA9(this.this$0, this.$sourceTracker, this.$sourceMethod, this.$sender, this.$receiver, this.$txDetail);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public GU39Hcg(S2.MY3jR sessionManager, com.paytm.android.chat.data.repository.RFQ3AA8 repository, com.paytm.android.chat.connectivity.MY3jR chatConnectionHandler, R2.N1vNRFSd analyticsManager, com.paytm.android.chat.usecase.prefetch.MY3jR channelAndMessagePrefetchUseCase, YcaGN resolveChannelByDeeplinkUseCase, com.paytm.android.chat.usecase.mapper.MY3jR mapperSeedingManager, com.paytm.android.chat.usecase.N1vNRFSd mapperSeedingMessageUsecase, com.paytm.android.chat.usecase.channel.XbU7b fishnetChannelUseCase, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR prefs, com.paytm.android.chat.usecase.messaging.JQAVH removeLocalTxns, com.paytm.android.chat.AAnYcst communicator, com.paytm.android.chat.usecase.messaging.MY3jR daakRolloutUseCase, com.paytm.android.chat.data.MY3jR chatConfigStore, com.paytm.android.chat.usecase.messaging.LNd998w localTransferMessageUseCase, UjGBKKw defaultDispatcher, UjGBKKw ioDispatcher) {
        Intrinsics.checkNotNullParameter(sessionManager, "sessionManager");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(chatConnectionHandler, "chatConnectionHandler");
        Intrinsics.checkNotNullParameter(analyticsManager, "analyticsManager");
        Intrinsics.checkNotNullParameter(channelAndMessagePrefetchUseCase, "channelAndMessagePrefetchUseCase");
        Intrinsics.checkNotNullParameter(resolveChannelByDeeplinkUseCase, "resolveChannelByDeeplinkUseCase");
        Intrinsics.checkNotNullParameter(mapperSeedingManager, "mapperSeedingManager");
        Intrinsics.checkNotNullParameter(mapperSeedingMessageUsecase, "mapperSeedingMessageUsecase");
        Intrinsics.checkNotNullParameter(fishnetChannelUseCase, "fishnetChannelUseCase");
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        Intrinsics.checkNotNullParameter(removeLocalTxns, "removeLocalTxns");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        Intrinsics.checkNotNullParameter(daakRolloutUseCase, "daakRolloutUseCase");
        Intrinsics.checkNotNullParameter(chatConfigStore, "chatConfigStore");
        Intrinsics.checkNotNullParameter(localTransferMessageUseCase, "localTransferMessageUseCase");
        Intrinsics.checkNotNullParameter(defaultDispatcher, "defaultDispatcher");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.eszJ2B0a = sessionManager;
        this.aXYSYCVY = repository;
        this.eLbhX59K = chatConnectionHandler;
        this.zDWsfFRp = analyticsManager;
        this.ivfTYNl = channelAndMessagePrefetchUseCase;
        this.osx7Pl0E = resolveChannelByDeeplinkUseCase;
        this.dUI84 = mapperSeedingManager;
        this.oZ7qYn = mapperSeedingMessageUsecase;
        this.rjljd6i = fishnetChannelUseCase;
        this.zPJpxWz = prefs;
        this.qLLw0g = removeLocalTxns;
        this.q1ORKN = communicator;
        this.uTIfLNK0 = daakRolloutUseCase;
        this.uYRSwDm = chatConfigStore;
        this.yxejkub = localTransferMessageUseCase;
        this.mTWLV = defaultDispatcher;
        this.rJCQt16 = ioDispatcher;
        AXWzg4r aXWzg4r = new AXWzg4r(QChIE25g.mK94T);
        this.jAM6dcNA = aXWzg4r;
        this.rtsRj = kotlinx.coroutines.YcaGN.eszJ2B0a(ioDispatcher.plus(aXWzg4r).plus(S104V.aXYSYCVY(null, 1, null)));
    }

    public static final void bsO5Vo(GU39Hcg gU39Hcg, MTSDKPostPaymentResponse mTSDKPostPaymentResponse, Pair pair) {
        if (mTSDKPostPaymentResponse == null || !Intrinsics.areEqual("SUCCESS", TxNotifyData.INSTANCE.eLbhX59K((String) pair.getFirst(), mTSDKPostPaymentResponse).getStatus())) {
            return;
        }
        gU39Hcg.oFBLnx7(Long.parseLong((String) pair.getSecond()), true);
    }

    public static final void c1pvtY(GU39Hcg gU39Hcg, MTSDKPostPaymentResponse mTSDKPostPaymentResponse, ChatLaunchOption chatLaunchOption, String str, MPCChatSourceTracker mPCChatSourceTracker, String str2, ChatPayeeUser chatPayeeUser, ChatPayeeUser chatPayeeUser2, Context context) {
        Pair pair;
        p217h2.MY3jR mY3jR;
        MTSDKPostPaymentResponse mTSDKPostPaymentResponse2;
        Pair pairRtsRj = gU39Hcg.rtsRj(mTSDKPostPaymentResponse != null ? mTSDKPostPaymentResponse.getComment() : null);
        if (pairRtsRj != null) {
            mTSDKPostPaymentResponse2 = mTSDKPostPaymentResponse;
            pair = pairRtsRj;
            mY3jR = new p217h2.MY3jR((String) pairRtsRj.getFirst(), null, null, null, null, chatLaunchOption, null, null, mTSDKPostPaymentResponse2, null, false, false, false, false, false, false, null, Boolean.TRUE, null, (String) pairRtsRj.getSecond(), str, null, null, null, null, null, false, false, mPCChatSourceTracker, null, str2, false, null, false, -1343881506, 3, null);
        } else {
            pair = pairRtsRj;
            mTSDKPostPaymentResponse2 = mTSDKPostPaymentResponse;
            mY3jR = new p217h2.MY3jR(null, null, null, null, null, chatLaunchOption, chatPayeeUser, chatPayeeUser2, mTSDKPostPaymentResponse2, null, false, false, false, false, true, false, null, null, null, null, str, null, null, null, null, null, false, false, mPCChatSourceTracker, null, str2, false, null, false, -1343242721, 3, null);
        }
        if (pair != null) {
            bsO5Vo(gU39Hcg, mTSDKPostPaymentResponse2, pair);
        }
        gU39Hcg.eImdmIyv(context, mY3jR);
    }

    public static /* synthetic */ void egsKh(GU39Hcg gU39Hcg, Context context, String str, String str2, boolean z10, MPCChatSourceTracker mPCChatSourceTracker, String str3, boolean z11, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        if ((i10 & 16) != 0) {
            mPCChatSourceTracker = null;
        }
        if ((i10 & 32) != 0) {
            str3 = "interface";
        }
        if ((i10 & 64) != 0) {
            z11 = false;
        }
        gU39Hcg.z3luKc(context, str, str2, z10, mPCChatSourceTracker, str3, z11);
    }

    public static final void n84TFkA9(GU39Hcg gU39Hcg, MPCChatSourceTracker mPCChatSourceTracker, String str, ChatPayeeUser chatPayeeUser, ChatPayeeUser chatPayeeUser2, MTSDKPostPaymentResponse mTSDKPostPaymentResponse) {
        if (mTSDKPostPaymentResponse != null) {
            S2.MY3jR.AbstractC0177MY3jR.C0178MY3jR c0178MY3jR = new S2.MY3jR.AbstractC0177MY3jR.C0178MY3jR(mTSDKPostPaymentResponse.getUniqueKey(), mTSDKPostPaymentResponse.getTransactionStatus());
            if (gU39Hcg.eszJ2B0a.oZ7qYn(c0178MY3jR)) {
                mTSDKPostPaymentResponse.toString();
                gU39Hcg.zDWsfFRp.rjljd6i("main-chat-screen", R2.W7Cnq5.MT_PAYMENT_SUCCESS, chatPayeeUser2.getType().name(), mTSDKPostPaymentResponse.getPaymentMode(), "N/A");
            } else {
                gU39Hcg.eszJ2B0a.rJCQt16(c0178MY3jR);
                mTSDKPostPaymentResponse.toString();
                kotlinx.coroutines.Lx1jI.zDWsfFRp(gU39Hcg.rtsRj, null, null, gU39Hcg.new W7Cnq5(chatPayeeUser, chatPayeeUser2, mTSDKPostPaymentResponse, mPCChatSourceTracker, str, null), 3, null);
            }
        }
    }

    public static /* synthetic */ void nyeBEo(GU39Hcg gU39Hcg, Context context, String str, String str2, String str3, boolean z10, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            z10 = false;
        }
        gU39Hcg.eTQUrp(context, str, str2, str3, z10);
    }

    public static final Object sMxPLer(GU39Hcg gU39Hcg, ChatPayeeUser chatPayeeUser, ChatPayeeUser chatPayeeUser2, MTSDKPostPaymentResponse mTSDKPostPaymentResponse, Continuation continuation) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(gU39Hcg.rJCQt16, gU39Hcg.new C0907GU39Hcg(chatPayeeUser, chatPayeeUser2, mTSDKPostPaymentResponse, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public final void aNB31q(Context context, ChatPayeeUser chatPayeeUser, CJRCommonNetworkCall.VerticalId verticalId, Boolean bool, MPCChatSourceTracker mPCChatSourceTracker, String str, String str2) {
        String strOZ7qYn;
        Objects.toString(mPCChatSourceTracker != null ? mPCChatSourceTracker : str);
        Objects.toString(chatPayeeUser);
        Objects.toString(verticalId);
        boolean zAreEqual = Intrinsics.areEqual(str2, "deeplink");
        if (zAreEqual) {
            strOZ7qYn = str;
        } else {
            strOZ7qYn = mPCChatSourceTracker != null ? com.paytm.android.chat.Bv3FS.oZ7qYn(mPCChatSourceTracker) : null;
        }
        if (strOZ7qYn == null) {
            strOZ7qYn = "ChatProfileScreen";
        }
        APCProfile.INSTANCE.eszJ2B0a(context, new p217h2.MY3jR(null, null, null, null, null, null, null, chatPayeeUser, null, null, zAreEqual, false, false, false, false, false, null, null, null, null, null, null, null, null, null, null, false, false, mPCChatSourceTracker, str, str2, false, null, false, -1879049345, 3, null), strOZ7qYn);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object akPTh9t(ChatPayeeUser chatPayeeUser, String str, Continuation continuation) {
        VI3TfJlk vI3TfJlk;
        if (continuation instanceof VI3TfJlk) {
            vI3TfJlk = (VI3TfJlk) continuation;
            int i10 = vI3TfJlk.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                vI3TfJlk.label = i10 - Integer.MIN_VALUE;
            } else {
                vI3TfJlk = new VI3TfJlk(continuation);
            }
        } else {
            vI3TfJlk = new VI3TfJlk(continuation);
        }
        Object obj = vI3TfJlk.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = vI3TfJlk.label;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return ((Result) obj).getValue();
        }
        ResultKt.throwOnFailure(obj);
        YcaGN ycaGN = this.osx7Pl0E;
        vI3TfJlk.label = 1;
        Object objIvfTYNl = ycaGN.ivfTYNl(chatPayeeUser, str, vI3TfJlk);
        return objIvfTYNl == coroutine_suspended ? coroutine_suspended : objIvfTYNl;
    }

    public final void baBvqf(Context context, MPCChatSourceTracker source, String sourceMethod, Function1 onNoSelfTransferChannel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sourceMethod, "sourceMethod");
        Intrinsics.checkNotNullParameter(onNoSelfTransferChannel, "onNoSelfTransferChannel");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.rtsRj, null, null, new JmXmcSi(context, source, sourceMethod, onNoSelfTransferChannel, null), 3, null);
    }

    public final void bzHsCEa() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.rtsRj, this.mTWLV, null, new Bv3FS(null), 2, null);
    }

    public final void ceTXybVl(Context context, ChatPayeeUser chatPayeeUser, String str, MPCChatSourceTracker sourceTracker, String sourceMethod) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sourceTracker, "sourceTracker");
        Intrinsics.checkNotNullParameter(sourceMethod, "sourceMethod");
        Objects.toString(sourceTracker);
        Objects.toString(chatPayeeUser);
        eImdmIyv(context, new p217h2.MY3jR(null, null, null, null, null, null, null, chatPayeeUser, null, null, false, false, false, false, false, false, null, null, null, null, null, str, null, null, null, null, false, false, sourceTracker, null, sourceMethod, false, null, false, -1344274561, 3, null));
    }

    public final void d3penA(Context context, String str, ZQB7k splitData, MPCChatSourceTracker mPCChatSourceTracker) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(splitData, "splitData");
        if (mPCChatSourceTracker != null) {
            mPCChatSourceTracker.toString();
        }
        eImdmIyv(context, new p217h2.MY3jR(str, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, null, null, null, null, null, null, false, false, mPCChatSourceTracker, null, null, false, splitData, false, -268435458, 2, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object dhljW(String str, String str2, String str3, Continuation continuation) {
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
        Object obj = o5z56vt6.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = o5z56vt6.label;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return ((Result) obj).getValue();
        }
        ResultKt.throwOnFailure(obj);
        YcaGN ycaGN = this.osx7Pl0E;
        o5z56vt6.label = 1;
        Object objJAM6dcNA = ycaGN.jAM6dcNA(str, str2, str3, o5z56vt6);
        return objJAM6dcNA == coroutine_suspended ? coroutine_suspended : objJAM6dcNA;
    }

    public final void eImdmIyv(Context context, p217h2.MY3jR launchParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(launchParams, "launchParams");
        Objects.toString(launchParams);
        APCChat.Companion.aXYSYCVY(APCChat.INSTANCE, context, launchParams, this.ivfTYNl, null, 8, null);
        String[] strArr = {"compose-mlp"};
        MPCChatSourceTracker source = launchParams.getSource();
        if (source == null) {
            String dlSource = launchParams.getDlSource();
            if (dlSource == null) {
                dlSource = "chatHomeScreen";
            }
            source = new MPCChatSourceTracker(dlSource, CJRCommonNetworkCall.VerticalId.CHAT, null, null, 12, null);
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.rtsRj, null, null, new HicDZW(source, strArr, null), 3, null);
    }

    public final void eTQUrp(Context context, String str, String phoneNumber, String str2, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        if (StringsKt.isBlank(phoneNumber)) {
            return;
        }
        eImdmIyv(context, new p217h2.MY3jR(null, phoneNumber, str, str2, null, null, null, new MobileNumberChatPayeeUser(phoneNumber, str, str, str2), null, null, false, false, false, true, false, false, null, null, null, null, null, null, null, null, null, null, false, z10, null, null, null, false, null, false, -134226063, 3, null));
    }

    public final void f4bPf(Context context, String str) {
        String aid = this.uYRSwDm.qLLw0g().getAid();
        if (aid != null) {
            Bundle bundle = new Bundle();
            bundle.putBundle("sParams", com.paytm.android.chat.utils.PGzD6265.aXYSYCVY(this.uYRSwDm.fIz14cTt()));
            this.q1ORKN.bsO5Vo(context, aid, str, bundle, false);
        }
    }

    public final void fIz14cTt(Context context, ChatPayeeUser chatPayeeUser, String str, String source, MPCChatSourceTracker sourceTracker, String sourceMethod) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sourceTracker, "sourceTracker");
        Intrinsics.checkNotNullParameter(sourceMethod, "sourceMethod");
        Objects.toString(sourceTracker);
        Objects.toString(chatPayeeUser);
        APCProfile.INSTANCE.eszJ2B0a(context, new p217h2.MY3jR(null, null, null, null, null, null, null, chatPayeeUser, null, null, false, false, false, false, false, false, null, null, null, null, null, str, null, null, null, null, false, false, null, null, null, false, null, false, -2097281, 3, null), source);
    }

    public final void fk0tr(Context context, String str, String str2, String str3, String str4, String str5, boolean z10, boolean z11, String str6, String str7, boolean z12, String dlSource, String sourceMethod) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dlSource, "dlSource");
        Intrinsics.checkNotNullParameter(sourceMethod, "sourceMethod");
        if (z10) {
            T2.MY3jR.eszJ2B0a.jAM6dcNA();
        } else {
            T2.MY3jR.eszJ2B0a.rJCQt16();
        }
        this.zDWsfFRp.rjljd6i("chat-notification", z10 ? R2.W7Cnq5.PUSH_NOTIFICATION_CLICK : R2.W7Cnq5.IN_APP_NOTIFICATION_CLICK, str6 == null ? "N/A" : str6, str7 != null ? str7 : "N/A");
        eImdmIyv(context, new p217h2.MY3jR(str, str3, str2, null, str4, (str5 == null || StringsKt.isBlank(str5)) ? new ChatLaunchOption.LaunchChat() : new ChatLaunchOption.LaunchChatWithMessage(str5, z12), null, null, null, null, true, z10, z11, false, false, false, null, null, null, null, null, null, null, null, null, null, false, false, null, dlSource, sourceMethod, false, null, false, -1610619960, 3, null));
    }

    public final void gA0EO(Context context, ChatPayeeUser chatPayeeUser, ChatPayeeUser chatPayeeUser2, IJRDataModel iJRDataModel, String str, Boolean bool, SubTitleDetails subTitleDetails, MPCChatSourceTracker source, String sourceMethod, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sourceMethod, "sourceMethod");
        Objects.toString(source);
        Objects.toString(chatPayeeUser);
        Objects.toString(chatPayeeUser2);
        Objects.toString(iJRDataModel);
        Objects.toString(subTitleDetails);
        pXVfQS(chatPayeeUser2 != null ? chatPayeeUser2.getType() : null);
        eImdmIyv(context, new p217h2.MY3jR(null, null, null, null, null, null, chatPayeeUser, chatPayeeUser2, null, iJRDataModel, false, false, false, false, z10, z10, null, null, bool, null, str, null, null, null, subTitleDetails, null, false, false, source, null, sourceMethod, false, null, z11, -1360315073, 1, null));
    }

    public final Object gOqrBax(ChatBankBeneficiary chatBankBeneficiary, MPCChatSourceTracker mPCChatSourceTracker, Continuation continuation) {
        return this.aXYSYCVY.osx7Pl0E(chatBankBeneficiary, "registerBeneficiary", continuation);
    }

    public final void hOK23P5(ChatPayeeUser sender, ChatPayeeUser receiver) {
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.rtsRj, null, null, new JQAVH(sender, receiver, null), 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object htsFy(ChatPayeeUser chatPayeeUser, String str, Continuation continuation) {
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
        Object obj = nUIvmoc.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = nUIvmoc.label;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return ((Result) obj).getValue();
        }
        ResultKt.throwOnFailure(obj);
        YcaGN ycaGN = this.osx7Pl0E;
        nUIvmoc.label = 1;
        Object objRtsRj = ycaGN.rtsRj(chatPayeeUser, str, nUIvmoc);
        return objRtsRj == coroutine_suspended ? coroutine_suspended : objRtsRj;
    }

    public final void jAM6dcNA(Context context, ChatPayeeUser chatPayeeUser, ChatPayeeUser chatPayeeUser2, ChatLaunchOption chatLaunchOption, String str, boolean z10, com.paytm.android.chat.managers.channel.MY3jR.RFQ3AA8 rfq3aa8, com.paytm.android.chat.managers.channel.MY3jR.LNd998w lNd998w, MPCChatSourceTracker mPCChatSourceTracker, String str2, String str3) {
        Objects.toString(mPCChatSourceTracker != null ? mPCChatSourceTracker : str2);
        Objects.toString(chatPayeeUser);
        Objects.toString(chatPayeeUser2);
        Objects.toString(chatLaunchOption);
        Objects.toString(rfq3aa8);
        Objects.toString(lNd998w);
        if (chatLaunchOption instanceof ChatLaunchOption.None) {
            hOK23P5(chatPayeeUser, chatPayeeUser2);
            return;
        }
        if (chatLaunchOption instanceof ChatLaunchOption.LaunchChat) {
            if (z10) {
                T2.MY3jR.eszJ2B0a.rJCQt16();
            }
            eImdmIyv(context, new p217h2.MY3jR(str, null, null, null, null, (ChatLaunchOption.LaunchChat) chatLaunchOption, chatPayeeUser, chatPayeeUser2, null, null, z10, false, false, false, false, false, null, null, null, null, null, null, rfq3aa8, lNd998w, null, null, false, false, mPCChatSourceTracker, str2, str3, false, null, false, -1891632354, 3, null));
        } else if (chatLaunchOption instanceof ChatLaunchOption.LaunchChatWithMessage) {
            if (z10) {
                T2.MY3jR.eszJ2B0a.rJCQt16();
            }
            eImdmIyv(context, new p217h2.MY3jR(str, null, null, null, null, (ChatLaunchOption.LaunchChatWithMessage) chatLaunchOption, chatPayeeUser, chatPayeeUser2, null, null, z10, false, false, false, false, false, null, null, null, null, null, null, rfq3aa8, lNd998w, null, null, false, false, mPCChatSourceTracker, str2, str3, false, null, false, -1891632354, 3, null));
        } else {
            if (!(chatLaunchOption instanceof ChatLaunchOption.SendMessageInBackground)) {
                throw new NoWhenBranchMatchedException();
            }
            ((ChatLaunchOption.SendMessageInBackground) chatLaunchOption).getMessage();
        }
    }

    public final void jNLC3lHE() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.rtsRj, this.rJCQt16, null, new VVpVRy(null), 2, null);
    }

    public final void jdF33N(Context context, ChatPayeeUser chatPayeeUser, ChatMobileUser chatMobileUser, IJRDataModel iJRDataModel, String str, Boolean bool, SubTitleDetails subTitleDetails, MPCChatSourceTracker source, String sourceMethod, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sourceMethod, "sourceMethod");
        Objects.toString(source);
        Objects.toString(chatPayeeUser);
        Objects.toString(chatMobileUser);
        Objects.toString(iJRDataModel);
        Objects.toString(subTitleDetails);
        MobileNumberChatPayeeUser mobileNumberChatPayeeUser = chatMobileUser != null ? new MobileNumberChatPayeeUser(chatMobileUser.getMobileNumber(), chatMobileUser.getDisplayName(), chatMobileUser.getDisplayName(), chatMobileUser.getDisplayPicture()) : null;
        pXVfQS(ChatUserType.MOBILE_NUMBER);
        eImdmIyv(context, new p217h2.MY3jR(null, null, null, null, null, null, chatPayeeUser, mobileNumberChatPayeeUser, null, iJRDataModel, false, false, false, false, z10, z10, null, null, bool, null, str, null, null, null, subTitleDetails, null, false, false, source, null, sourceMethod, false, null, z11, -1360315073, 1, null));
    }

    public final void kOOHmYh(List txnIdList) {
        Intrinsics.checkNotNullParameter(txnIdList, "txnIdList");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.rtsRj, null, null, new SFMiYa(txnIdList, null), 3, null);
    }

    public final void m7KrVcu(Context context, Double d10, String str, String source) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(source, "source");
        String createSplitUrl = this.uYRSwDm.qLLw0g().getCreateSplitUrl();
        if (createSplitUrl == null) {
            return;
        }
        Uri.Builder builderAppendQueryParameter = Uri.parse(createSplitUrl).buildUpon().appendQueryParameter("splitDesc", str);
        if (d10 != null) {
            builderAppendQueryParameter.appendQueryParameter("amount", String.valueOf(d10.doubleValue()));
        }
        String string = builderAppendQueryParameter.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        f4bPf(context, string);
    }

    public final void mK94T(Context context, CJRCommonNetworkCall.VerticalId verticalId, MPCChatChannel channel, String str, MPCChatSourceTracker source, String sourceMethod, boolean z10, boolean z11, boolean z12) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sourceMethod, "sourceMethod");
        Objects.toString(source);
        Objects.toString(channel);
        Objects.toString(verticalId);
        eImdmIyv(context, new p217h2.MY3jR(channel.channelUrl, null, null, null, null, null, null, null, null, null, false, false, false, false, z10, z10, null, null, Boolean.valueOf(z12), null, str, null, null, null, null, null, channel.lastMessage != null, false, source, null, sourceMethod, false, null, z11, -1410646018, 1, null));
    }

    public final void mTWLV(Context context, ChatPayeeUser sender, ChatPayeeUser receiver, ChatLaunchOption launchOption, String str, boolean z10, com.paytm.android.chat.managers.channel.MY3jR.RFQ3AA8 rfq3aa8, com.paytm.android.chat.managers.channel.MY3jR.LNd998w lNd998w, String source, String sourceMethod) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Intrinsics.checkNotNullParameter(launchOption, "launchOption");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sourceMethod, "sourceMethod");
        jAM6dcNA(context, sender, receiver, launchOption, str, z10, rfq3aa8, lNd998w, null, source, sourceMethod);
    }

    public final void myMyVU(Context context, String channelUrl, String source, String sourceMethod) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sourceMethod, "sourceMethod");
        APCProfile.INSTANCE.aXYSYCVY(context, channelUrl, new p217h2.MY3jR(channelUrl, null, null, null, null, null, null, null, null, null, Intrinsics.areEqual(sourceMethod, "deeplink"), false, false, false, false, false, null, null, null, null, null, null, null, null, null, null, false, false, null, source, sourceMethod, false, null, false, -1610613762, 3, null), source);
    }

    public final void oFBLnx7(long j10, boolean z10) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.rtsRj, null, null, new XR9Xco(j10, z10, null), 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object oqgjooY(String str, String str2, Continuation continuation) {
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
        Object obj = gyx10a.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = gyx10a.label;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return ((Result) obj).getValue();
        }
        ResultKt.throwOnFailure(obj);
        YcaGN ycaGN = this.osx7Pl0E;
        gyx10a.label = 1;
        Object objMTWLV = ycaGN.mTWLV(str, str2, gyx10a);
        return objMTWLV == coroutine_suspended ? coroutine_suspended : objMTWLV;
    }

    public final void oyaOvpOs(Context context, ChatPayeeUser sender, ChatPayeeUser receiver, MTSDKPostPaymentResponse mTSDKPostPaymentResponse, ChatLaunchOption chatLaunchOption, String str, MPCChatSourceTracker sourceTracker, String sourceMethod) {
        ChatPayeeUser chatPayeeUser;
        ChatPayeeUser chatPayeeUser2;
        GU39Hcg gU39Hcg = this;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Intrinsics.checkNotNullParameter(sourceTracker, "sourceTracker");
        Intrinsics.checkNotNullParameter(sourceMethod, "sourceMethod");
        Objects.toString(sourceTracker);
        Objects.toString(sender);
        Objects.toString(receiver);
        Objects.toString(chatLaunchOption);
        Objects.toString(mTSDKPostPaymentResponse);
        if (mTSDKPostPaymentResponse != null) {
            chatPayeeUser = sender;
            chatPayeeUser2 = receiver;
            gU39Hcg = this;
            kotlinx.coroutines.Lx1jI.zDWsfFRp(gU39Hcg.rtsRj, null, null, new LNd998w(chatPayeeUser, receiver, mTSDKPostPaymentResponse, this, null), 3, null);
        } else {
            chatPayeeUser = sender;
            chatPayeeUser2 = receiver;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(gU39Hcg.rtsRj, null, null, gU39Hcg.new N1vNRFSd(chatPayeeUser, chatPayeeUser2, null), 3, null);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(gU39Hcg.rtsRj, null, null, new XbU7b(mTSDKPostPaymentResponse, chatPayeeUser, chatPayeeUser2, gU39Hcg, sourceTracker, sourceMethod, null), 3, null);
        if (chatLaunchOption instanceof ChatLaunchOption.None) {
            return;
        }
        if (chatLaunchOption instanceof ChatLaunchOption.LaunchChat) {
            T2.MY3jR.eszJ2B0a.c1pvtY();
            c1pvtY(this, mTSDKPostPaymentResponse, chatLaunchOption, str, sourceTracker, sourceMethod, sender, receiver, context);
        } else if (chatLaunchOption instanceof ChatLaunchOption.LaunchChatWithMessage) {
            T2.MY3jR.eszJ2B0a.c1pvtY();
            c1pvtY(this, mTSDKPostPaymentResponse, chatLaunchOption, str, sourceTracker, sourceMethod, sender, receiver, context);
        } else if (chatLaunchOption instanceof ChatLaunchOption.SendMessageInBackground) {
            ((ChatLaunchOption.SendMessageInBackground) chatLaunchOption).getMessage();
        }
    }

    public final void pXVfQS(ChatUserType chatUserType) {
        int i10 = chatUserType == null ? -1 : AAnYcst.eszJ2B0a[chatUserType.ordinal()];
        if (i10 == 1) {
            T2.MY3jR.eszJ2B0a.oyaOvpOs();
            return;
        }
        if (i10 == 2) {
            T2.MY3jR.eszJ2B0a.n84TFkA9("MID");
            return;
        }
        if (i10 == 3) {
            T2.MY3jR.eszJ2B0a.n84TFkA9("CUSTID");
        } else if (i10 == 4) {
            T2.MY3jR.eszJ2B0a.n84TFkA9(SDKConstants.TYPE_BANK);
        } else {
            if (i10 != 5) {
                return;
            }
            T2.MY3jR.eszJ2B0a.n84TFkA9("VPA");
        }
    }

    public final void rJCQt16(Context context, ChatPayeeUser sender, ChatPayeeUser receiver, ChatLaunchOption launchOption, String str, boolean z10, com.paytm.android.chat.managers.channel.MY3jR.RFQ3AA8 rfq3aa8, com.paytm.android.chat.managers.channel.MY3jR.LNd998w lNd998w, MPCChatSourceTracker source, String sourceMethod) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Intrinsics.checkNotNullParameter(launchOption, "launchOption");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sourceMethod, "sourceMethod");
        jAM6dcNA(context, sender, receiver, launchOption, str, z10, rfq3aa8, lNd998w, source, null, sourceMethod);
    }

    public final void rrOpSI(Context context, SplitLaunchDetail splitDetail) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(splitDetail, "splitDetail");
        Objects.toString(splitDetail);
        String createSplitUrl = this.uYRSwDm.qLLw0g().getCreateSplitUrl();
        if (createSplitUrl == null) {
            return;
        }
        String string = Uri.parse(createSplitUrl).buildUpon().appendQueryParameter("amount", String.valueOf(splitDetail.getAmount())).appendQueryParameter("splitName", splitDetail.getSplitName()).appendQueryParameter("splitDesc", splitDetail.getSplitDesc()).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        f4bPf(context, string);
    }

    public final Pair rtsRj(String str) {
        return this.eszJ2B0a.aXYSYCVY(com.paytm.android.chat.utils.GU39Hcg.eszJ2B0a.zPJpxWz(str));
    }

    public final void sVizei(Context context, String messageId, String channelUrl, String source) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
        Intrinsics.checkNotNullParameter(source, "source");
        String splitDetailsUrl = this.uYRSwDm.qLLw0g().getSplitDetailsUrl();
        if (splitDetailsUrl == null) {
            return;
        }
        String string = Uri.parse(splitDetailsUrl).buildUpon().appendQueryParameter("messageId", messageId).appendQueryParameter(p524r4.HicDZW.KEY_CHANNEL_URL, channelUrl).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        f4bPf(context, string);
    }

    public final void sgXstV(Context context, ChatPayeeUser receiver, CJRCommonNetworkCall.VerticalId verticalId, Boolean bool, String source, String sourceMethod) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sourceMethod, "sourceMethod");
        aNB31q(context, receiver, verticalId, bool, null, source, sourceMethod);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object wZvYQ(String str, String str2, Continuation continuation) {
        U080F u080f;
        if (continuation instanceof U080F) {
            u080f = (U080F) continuation;
            int i10 = u080f.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                u080f.label = i10 - Integer.MIN_VALUE;
            } else {
                u080f = new U080F(continuation);
            }
        } else {
            u080f = new U080F(continuation);
        }
        Object obj = u080f.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = u080f.label;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return ((Result) obj).getValue();
        }
        ResultKt.throwOnFailure(obj);
        YcaGN ycaGN = this.osx7Pl0E;
        u080f.label = 1;
        Object objRJCQt16 = ycaGN.rJCQt16(str, str2, u080f);
        return objRJCQt16 == coroutine_suspended ? coroutine_suspended : objRJCQt16;
    }

    public final void wtGiK9b(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intent intent = new Intent(context, (Class<?>) PaytmChatMainActivity.class);
        intent.putExtra("invite_via_link_uri", uri.toString());
        intent.setFlags(268435456);
        context.startActivity(intent);
    }

    public final void ydGaB1bU(Context context, ChatPayeeUser receiver, CJRCommonNetworkCall.VerticalId verticalId, Boolean bool, MPCChatSourceTracker source, String sourceMethod) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sourceMethod, "sourceMethod");
        aNB31q(context, receiver, verticalId, bool, source, null, sourceMethod);
    }

    public final void yiLiUsMh() {
        IDClkQ0 iDClkQ0 = this.n84TFkA9;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.n84TFkA9 = kotlinx.coroutines.Lx1jI.zDWsfFRp(this.rtsRj, null, null, new Lx1jI(null), 3, null);
    }

    public final Object yxejkub(ChatPayeeUser chatPayeeUser, EPCChannelFishnetOptions ePCChannelFishnetOptions, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(this.rJCQt16, new RFQ3AA8(chatPayeeUser, ePCChannelFishnetOptions, null), continuation);
    }

    public final void z3luKc(Context context, String channelUrl, String str, boolean z10, MPCChatSourceTracker mPCChatSourceTracker, String sourceMethod, boolean z11) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
        Intrinsics.checkNotNullParameter(sourceMethod, "sourceMethod");
        if (mPCChatSourceTracker != null) {
            mPCChatSourceTracker.toString();
        }
        eImdmIyv(context, new p217h2.MY3jR(channelUrl, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, str, null, null, null, null, null, null, false, z10, mPCChatSourceTracker, null, sourceMethod, z11, null, false, 670564350, 3, null));
    }

    public final void zlPyDfl(com.paytm.android.chat.usecase.Bv3FS bv3FS) {
        IDClkQ0 iDClkQ0 = this.oyaOvpOs;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.oyaOvpOs = kotlinx.coroutines.Lx1jI.zDWsfFRp(this.rtsRj, null, null, new Jg4Z0Io9(bv3FS, null), 3, null);
    }
}
