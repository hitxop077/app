package com.paytm.android.chat.usecase.channel;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p176fn.XDu.zkhTrzmEWKTQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class RNKsLmd implements Qq2TyU2J {
    public final com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR aXYSYCVY;
    public final S2.MY3jR eLbhX59K;
    public final com.paytm.android.chat.data.repository.RFQ3AA8 eszJ2B0a;
    public final Lazy ivfTYNl;
    public final com.paytm.android.chat.usecase.messaging.MY3jR zDWsfFRp;
    public static final MY3jR osx7Pl0E = new MY3jR(null);
    public static final int dUI84 = 8;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class AAnYcst extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RNKsLmd.this.dUI84(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public RNKsLmd(com.paytm.android.chat.data.repository.RFQ3AA8 repo, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR prefs, S2.MY3jR sessionManager, com.paytm.android.chat.usecase.messaging.MY3jR daakRolloutUseCase) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        Intrinsics.checkNotNullParameter(sessionManager, "sessionManager");
        Intrinsics.checkNotNullParameter(daakRolloutUseCase, "daakRolloutUseCase");
        this.eszJ2B0a = repo;
        this.aXYSYCVY = prefs;
        this.eLbhX59K = sessionManager;
        this.zDWsfFRp = daakRolloutUseCase;
        this.ivfTYNl = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.usecase.channel.AfGFIA
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(RNKsLmd.qLLw0g(this.njNibPNp));
            }
        });
    }

    public static final boolean qLLw0g(RNKsLmd rNKsLmd) {
        return rNKsLmd.zDWsfFRp.eLbhX59K();
    }

    @Override // com.paytm.android.chat.usecase.channel.Qq2TyU2J
    public kotlinx.coroutines.flow.HicDZW aXYSYCVY() {
        return this.eszJ2B0a.ydGaB1bU();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.android.chat.usecase.channel.Qq2TyU2J
    public Object dUI84(String str, Continuation continuation) {
        AAnYcst aAnYcst;
        if (continuation instanceof AAnYcst) {
            aAnYcst = (AAnYcst) continuation;
            int i10 = aAnYcst.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aAnYcst.label = i10 - Integer.MIN_VALUE;
            } else {
                aAnYcst = new AAnYcst(continuation);
            }
        } else {
            aAnYcst = new AAnYcst(continuation);
        }
        Object objIvfTYNl = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objIvfTYNl);
                com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = this.eszJ2B0a;
                aAnYcst.label = 1;
                objIvfTYNl = rfq3aa8.ivfTYNl(str, aAnYcst);
                if (objIvfTYNl == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objIvfTYNl);
            }
            return (p672w2.U080F) objIvfTYNl;
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    @Override // com.paytm.android.chat.usecase.channel.Qq2TyU2J
    public void eLbhX59K() {
        q1ORKN("");
        uTIfLNK0("");
        this.aXYSYCVY.remove("last_refresh_channel_time");
    }

    @Override // com.paytm.android.chat.usecase.channel.Qq2TyU2J
    public void eszJ2B0a(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        q1ORKN(token);
    }

    @Override // com.paytm.android.chat.usecase.channel.Qq2TyU2J
    public Object ivfTYNl(Continuation continuation) {
        Object objWZvYQ = this.eszJ2B0a.wZvYQ(continuation);
        return objWZvYQ == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWZvYQ : Unit.INSTANCE;
    }

    @Override // com.paytm.android.chat.usecase.channel.Qq2TyU2J
    public Object oZ7qYn(String str, Continuation continuation) {
        return this.eszJ2B0a.ajI4U(str, continuation);
    }

    @Override // com.paytm.android.chat.usecase.channel.Qq2TyU2J
    public String osx7Pl0E() {
        return zPJpxWz();
    }

    @Override // com.paytm.android.chat.usecase.channel.Qq2TyU2J
    public Object pXVfQS(Continuation continuation) {
        return this.eszJ2B0a.pXVfQS(continuation);
    }

    public final void q1ORKN(String str) {
        this.aXYSYCVY.bsO5Vo("LAST_DAAK_CHANNEL_CHANGE_LOG_TOKEN", str);
    }

    public final void uTIfLNK0(String str) {
        this.aXYSYCVY.bsO5Vo("LAST_CHANNEL_CHANGE_LOG_TOKEN", str);
    }

    @Override // com.paytm.android.chat.usecase.channel.Qq2TyU2J
    public Object zDWsfFRp(Long l10, Continuation continuation) {
        return this.eszJ2B0a.gA0EO(l10, continuation);
    }

    public final String zPJpxWz() {
        return this.aXYSYCVY.getString(zkhTrzmEWKTQ.QDf, "");
    }
}
