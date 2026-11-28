package com.google.firebase.sessions;

import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class ItX6BnZf implements AliKj1I {
    public static final MY3jR dUI84 = new MY3jR(null);
    public static final double oZ7qYn = Math.random();
    public final p183g.W7Cnq5 aXYSYCVY;
    public final R.GU39Hcg eLbhX59K;
    public final GU39Hcg ivfTYNl;
    public final CoroutineContext osx7Pl0E;
    public final com.google.firebase.sessions.settings.XbU7b zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ RkdvoZ $sessionDetails;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(RkdvoZ rkdvoZ, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$sessionDetails = rkdvoZ;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ItX6BnZf.this.new AAnYcst(this.$sessionDetails, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:24:0x0096  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            O5Z56VT6 o5z56vt6;
            ItX6BnZf itX6BnZf;
            PGzD6265 pGzD6265;
            p183g.W7Cnq5 w7Cnq5;
            RkdvoZ rkdvoZ;
            com.google.firebase.sessions.settings.XbU7b xbU7b;
            Object objELbhX59K;
            p183g.W7Cnq5 w7Cnq6;
            RkdvoZ rkdvoZ2;
            PGzD6265 pGzD6266;
            com.google.firebase.sessions.settings.XbU7b xbU7b2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ItX6BnZf itX6BnZf2 = ItX6BnZf.this;
                this.label = 1;
                obj = itX6BnZf2.rjljd6i(this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i10 == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i10 == 2) {
                    ResultKt.throwOnFailure(obj);
                    o5z56vt6 = (O5Z56VT6) obj;
                    itX6BnZf = ItX6BnZf.this;
                    pGzD6265 = PGzD6265.eszJ2B0a;
                    w7Cnq5 = itX6BnZf.aXYSYCVY;
                    rkdvoZ = this.$sessionDetails;
                    xbU7b = ItX6BnZf.this.zDWsfFRp;
                    com.google.firebase.sessions.api.MY3jR mY3jR = com.google.firebase.sessions.api.MY3jR.eszJ2B0a;
                    this.L$0 = o5z56vt6;
                    this.L$1 = itX6BnZf;
                    this.L$2 = pGzD6265;
                    this.L$3 = w7Cnq5;
                    this.L$4 = rkdvoZ;
                    this.L$5 = xbU7b;
                    this.label = 3;
                    objELbhX59K = mY3jR.eLbhX59K(this);
                    if (objELbhX59K != coroutine_suspended) {
                        w7Cnq6 = w7Cnq5;
                        obj = objELbhX59K;
                        rkdvoZ2 = rkdvoZ;
                        pGzD6266 = pGzD6265;
                        xbU7b2 = xbU7b;
                    }
                    return coroutine_suspended;
                }
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                com.google.firebase.sessions.settings.XbU7b xbU7b3 = (com.google.firebase.sessions.settings.XbU7b) this.L$5;
                RkdvoZ rkdvoZ3 = (RkdvoZ) this.L$4;
                p183g.W7Cnq5 w7Cnq7 = (p183g.W7Cnq5) this.L$3;
                PGzD6265 pGzD6267 = (PGzD6265) this.L$2;
                itX6BnZf = (ItX6BnZf) this.L$1;
                o5z56vt6 = (O5Z56VT6) this.L$0;
                ResultKt.throwOnFailure(obj);
                xbU7b2 = xbU7b3;
                pGzD6266 = pGzD6267;
                rkdvoZ2 = rkdvoZ3;
                w7Cnq6 = w7Cnq7;
            }
            ItX6BnZf itX6BnZf3 = itX6BnZf;
            Map map = (Map) obj;
            O5Z56VT6 o5z56vt7 = o5z56vt6;
            itX6BnZf3.dUI84(pGzD6266.eszJ2B0a(w7Cnq6, rkdvoZ2, xbU7b2, map, o5z56vt7.aXYSYCVY(), o5z56vt7.eszJ2B0a()));
            return Unit.INSTANCE;
            if (((Boolean) obj).booleanValue()) {
                O5Z56VT6.MY3jR mY3jR2 = O5Z56VT6.eLbhX59K;
                R.GU39Hcg gU39Hcg = ItX6BnZf.this.eLbhX59K;
                this.label = 2;
                obj = mY3jR2.eszJ2B0a(gU39Hcg, this);
                if (obj != coroutine_suspended) {
                    o5z56vt6 = (O5Z56VT6) obj;
                    itX6BnZf = ItX6BnZf.this;
                    pGzD6265 = PGzD6265.eszJ2B0a;
                    w7Cnq5 = itX6BnZf.aXYSYCVY;
                    rkdvoZ = this.$sessionDetails;
                    xbU7b = ItX6BnZf.this.zDWsfFRp;
                    com.google.firebase.sessions.api.MY3jR mY3jR3 = com.google.firebase.sessions.api.MY3jR.eszJ2B0a;
                    this.L$0 = o5z56vt6;
                    this.L$1 = itX6BnZf;
                    this.L$2 = pGzD6265;
                    this.L$3 = w7Cnq5;
                    this.L$4 = rkdvoZ;
                    this.L$5 = xbU7b;
                    this.label = 3;
                    objELbhX59K = mY3jR3.eLbhX59K(this);
                    if (objELbhX59K != coroutine_suspended) {
                        w7Cnq6 = w7Cnq5;
                        obj = objELbhX59K;
                        rkdvoZ2 = rkdvoZ;
                        pGzD6266 = pGzD6265;
                        xbU7b2 = xbU7b;
                        ItX6BnZf itX6BnZf4 = itX6BnZf;
                        Map map2 = (Map) obj;
                        O5Z56VT6 o5z56vt8 = o5z56vt6;
                        itX6BnZf4.dUI84(pGzD6266.eszJ2B0a(w7Cnq6, rkdvoZ2, xbU7b2, map2, o5z56vt8.aXYSYCVY(), o5z56vt8.eszJ2B0a()));
                    }
                }
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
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
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ItX6BnZf.this.rjljd6i(this);
        }
    }

    public ItX6BnZf(p183g.W7Cnq5 firebaseApp, R.GU39Hcg firebaseInstallations, com.google.firebase.sessions.settings.XbU7b sessionSettings, GU39Hcg eventGDTLogger, CoroutineContext backgroundDispatcher) {
        Intrinsics.checkNotNullParameter(firebaseApp, "firebaseApp");
        Intrinsics.checkNotNullParameter(firebaseInstallations, "firebaseInstallations");
        Intrinsics.checkNotNullParameter(sessionSettings, "sessionSettings");
        Intrinsics.checkNotNullParameter(eventGDTLogger, "eventGDTLogger");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        this.aXYSYCVY = firebaseApp;
        this.eLbhX59K = firebaseInstallations;
        this.zDWsfFRp = sessionSettings;
        this.ivfTYNl = eventGDTLogger;
        this.osx7Pl0E = backgroundDispatcher;
    }

    public final void dUI84(IMpOqqn iMpOqqn) {
        try {
            this.ivfTYNl.eszJ2B0a(iMpOqqn);
            iMpOqqn.eLbhX59K().osx7Pl0E();
        } catch (RuntimeException unused) {
        }
    }

    @Override // com.google.firebase.sessions.AliKj1I
    public void eszJ2B0a(RkdvoZ sessionDetails) {
        Intrinsics.checkNotNullParameter(sessionDetails, "sessionDetails");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(this.osx7Pl0E), null, null, new AAnYcst(sessionDetails, null), 3, null);
    }

    public final boolean oZ7qYn() {
        return oZ7qYn <= this.zDWsfFRp.aXYSYCVY();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object rjljd6i(Continuation continuation) {
        RFQ3AA8 rfq3aa8;
        ItX6BnZf itX6BnZf;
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
        Object obj = rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa8.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            com.google.firebase.sessions.settings.XbU7b xbU7b = this.zDWsfFRp;
            rfq3aa8.L$0 = this;
            rfq3aa8.label = 1;
            if (xbU7b.dUI84(rfq3aa8) == coroutine_suspended) {
                return coroutine_suspended;
            }
            itX6BnZf = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            itX6BnZf = (ItX6BnZf) rfq3aa8.L$0;
            ResultKt.throwOnFailure(obj);
        }
        if (itX6BnZf.zDWsfFRp.zDWsfFRp()) {
            return !itX6BnZf.oZ7qYn() ? Boxing.boxBoolean(false) : Boxing.boxBoolean(true);
        }
        return Boxing.boxBoolean(false);
    }
}
