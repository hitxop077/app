package com.paytm.android.chat.usecase.channel;

import java.util.List;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import net.one97.paytm.common.entity.chat.content.model.EPCChannelFishnetOptions;
import net.one97.paytm.common.entity.chat.content.model.EPCChannelFishnetResult;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class W7Cnq5 implements XbU7b {
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public final com.paytm.android.chat.data.MY3jR aXYSYCVY;
    public final com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR eLbhX59K;
    public final com.paytm.android.chat.data.repository.RFQ3AA8 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[EPCChannelFishnetOptions.values().length];
            try {
                iArr[EPCChannelFishnetOptions.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EPCChannelFishnetOptions.EXISTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EPCChannelFishnetOptions.ALL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ ChatPayeeUser $receiver;
        final /* synthetic */ ChatPayeeUser $sender;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(ChatPayeeUser chatPayeeUser, ChatPayeeUser chatPayeeUser2, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$sender = chatPayeeUser;
            this.$receiver = chatPayeeUser2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return W7Cnq5.this.new LNd998w(this.$sender, this.$receiver, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            p672w2.U080F u080f;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    u080f = (p672w2.U080F) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                u080f.myMyVU();
                return EPCChannelFishnetResult.SUCCESS;
            }
            ResultKt.throwOnFailure(obj);
            com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = W7Cnq5.this.eszJ2B0a;
            ChatPayeeUser chatPayeeUser = this.$sender;
            ChatPayeeUser chatPayeeUser2 = this.$receiver;
            this.label = 1;
            obj = rfq3aa8.egsKh(chatPayeeUser, chatPayeeUser2, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
            p672w2.U080F u080f2 = (p672w2.U080F) obj;
            if (u080f2 == null) {
                return EPCChannelFishnetResult.NO_EXISTING_CHANNEL;
            }
            u080f2.myMyVU();
            com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa9 = W7Cnq5.this.eszJ2B0a;
            List listListOf = CollectionsKt.listOf(u080f2.myMyVU());
            Integer limit = W7Cnq5.this.aXYSYCVY.zgyCN88q().getLimit();
            int iIntValue = limit != null ? limit.intValue() : 2;
            this.L$0 = u080f2;
            this.label = 2;
            if (rfq3aa9.hOK23P5(listListOf, null, iIntValue, this) != coroutine_suspended) {
                u080f = u080f2;
                u080f.myMyVU();
                return EPCChannelFishnetResult.SUCCESS;
            }
            return coroutine_suspended;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super EPCChannelFishnetResult> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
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
    /* JADX INFO: loaded from: classes9.dex */
    public static final class RFQ3AA8 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return W7Cnq5.this.eszJ2B0a(null, null, false, this);
        }
    }

    public W7Cnq5(com.paytm.android.chat.data.repository.RFQ3AA8 repository, com.paytm.android.chat.data.MY3jR configStore, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR prefs) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        this.eszJ2B0a = repository;
        this.aXYSYCVY = configStore;
        this.eLbhX59K = prefs;
    }

    @Override // com.paytm.android.chat.usecase.channel.XbU7b
    public Object aXYSYCVY(ChatPayeeUser chatPayeeUser, ChatPayeeUser chatPayeeUser2, Continuation continuation) {
        Objects.toString(chatPayeeUser);
        Objects.toString(chatPayeeUser2);
        return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new LNd998w(chatPayeeUser, chatPayeeUser2, null), continuation);
    }

    @Override // com.paytm.android.chat.usecase.channel.XbU7b
    public Object eLbhX59K(Continuation continuation) {
        com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = this.eszJ2B0a;
        Integer limit = this.aXYSYCVY.zgyCN88q().getLimit();
        Object objF4bPf = rfq3aa8.f4bPf(limit != null ? limit.intValue() : 2, com.paytm.android.chat.utils.SFMiYa.eszJ2B0a(), continuation);
        return objF4bPf == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objF4bPf : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00ba, code lost:
    
        if (r11.hOK23P5(r10, r12, r13, r0) == r1) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00ef, code lost:
    
        if (r11.hOK23P5(r10, r12, r4, r0) == r1) goto L54;
     */
    @Override // com.paytm.android.chat.usecase.channel.XbU7b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object eszJ2B0a(p672w2.U080F r10, net.one97.paytm.common.entity.chat.content.model.EPCChannelFishnetOptions r11, boolean r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instruction units count: 251
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.usecase.channel.W7Cnq5.eszJ2B0a(w2.U080F, net.one97.paytm.common.entity.chat.content.model.EPCChannelFishnetOptions, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
