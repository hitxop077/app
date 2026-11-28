package com.paytm.android.pd.scanner.ui;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class ItX6BnZf {
    public final boolean aXYSYCVY;
    public final Function0 dUI84;
    public final Function0 eLbhX59K;
    public final boolean eszJ2B0a;
    public final kotlinx.coroutines.UjGBKKw ivfTYNl;
    public kotlinx.coroutines.IDClkQ0 jAM6dcNA;
    public boolean mTWLV;
    public final long oZ7qYn;
    public final Function0 osx7Pl0E;
    public com.paytm.android.pd.scanner.ui.MY3jR q1ORKN;
    public final Function0 qLLw0g;
    public int rJCQt16;
    public final Function0 rjljd6i;
    public Boolean uTIfLNK0;
    public Boolean uYRSwDm;
    public boolean yxejkub;
    public final kotlinx.coroutines.QLaNltKD zDWsfFRp;
    public final Object zPJpxWz;
    public static final MY3jR rtsRj = new MY3jR(null);
    public static final int oyaOvpOs = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ int $id;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(int i10, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$id = i10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ItX6BnZf.this.new AAnYcst(this.$id, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                long j10 = ItX6BnZf.this.oZ7qYn;
                this.label = 1;
                if (kotlinx.coroutines.VX4rr.aXYSYCVY(j10, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (ItX6BnZf.this.rJCQt16 == this.$id) {
                ItX6BnZf.this.rJCQt16 = 0;
                ItX6BnZf.this.dUI84.invoke();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final int dUI84(AudioManager audioManager) {
            if (audioManager != null) {
                return audioManager.getRingerMode();
            }
            return 0;
        }

        public static final boolean oZ7qYn(AudioManager audioManager, AudioFocusRequest audioFocusRequest) {
            int iRequestAudioFocus;
            if (audioManager == null) {
                iRequestAudioFocus = 0;
            } else {
                iRequestAudioFocus = (audioFocusRequest == null || Build.VERSION.SDK_INT < 26) ? audioManager.requestAudioFocus(null, 3, 3) : audioManager.requestAudioFocus(audioFocusRequest);
            }
            return iRequestAudioFocus == 1;
        }

        public static final Unit rjljd6i(AudioFocusRequest audioFocusRequest, AudioManager audioManager) {
            MY3jR mY3jR = ItX6BnZf.rtsRj;
            try {
                Result.Companion companion = Result.INSTANCE;
                Integer numValueOf = null;
                if (audioFocusRequest == null || Build.VERSION.SDK_INT < 26) {
                    if (audioManager != null) {
                        numValueOf = Integer.valueOf(audioManager.abandonAudioFocus(null));
                    }
                } else if (audioManager != null) {
                    numValueOf = Integer.valueOf(audioManager.abandonAudioFocusRequest(audioFocusRequest));
                }
                Result.m429constructorimpl(numValueOf);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            return Unit.INSTANCE;
        }

        public static final com.paytm.android.pd.scanner.ui.MY3jR zPJpxWz(Context context, AudioAttributes audioAttributes) {
            Intrinsics.checkNotNull(context);
            return new DuA2vx(context, audioAttributes);
        }

        public final AudioAttributes ivfTYNl() {
            AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setUsage(1).setContentType(4).build();
            Intrinsics.checkNotNullExpressionValue(audioAttributesBuild, "build(...)");
            return audioAttributesBuild;
        }

        public final ItX6BnZf osx7Pl0E(Context context, boolean z10, boolean z11, kotlinx.coroutines.QLaNltKD scope, kotlinx.coroutines.UjGBKKw ioDispatcher, Function0 isMuted) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(scope, "scope");
            Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
            Intrinsics.checkNotNullParameter(isMuted, "isMuted");
            final Context applicationContext = context.getApplicationContext();
            final AudioAttributes audioAttributesIvfTYNl = ivfTYNl();
            Object systemService = applicationContext.getSystemService("audio");
            final AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
            final AudioFocusRequest audioFocusRequestBuild = Build.VERSION.SDK_INT >= 26 ? com.google.android.exoplayer2.HicDZW.eszJ2B0a(3).setAudioAttributes(audioAttributesIvfTYNl).build() : null;
            return new ItX6BnZf(z10, z11, new Function0() { // from class: com.paytm.android.pd.scanner.ui.RkdvoZ
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Integer.valueOf(ItX6BnZf.MY3jR.dUI84(audioManager));
                }
            }, scope, ioDispatcher, isMuted, new Function0() { // from class: com.paytm.android.pd.scanner.ui.IMpOqqn
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(ItX6BnZf.MY3jR.oZ7qYn(audioManager, audioFocusRequestBuild));
                }
            }, new Function0() { // from class: com.paytm.android.pd.scanner.ui.PGzD6265
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ItX6BnZf.MY3jR.rjljd6i(audioFocusRequestBuild, audioManager);
                }
            }, 0L, new Function0() { // from class: com.paytm.android.pd.scanner.ui.AliKj1I
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ItX6BnZf.MY3jR.zPJpxWz(applicationContext, audioAttributesIvfTYNl);
                }
            }, 256, null);
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            RFQ3AA8 rfq3aa8 = ItX6BnZf.this.new RFQ3AA8(continuation);
            rfq3aa8.L$0 = obj;
            return rfq3aa8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM429constructorimpl;
            Object objM429constructorimpl2;
            boolean z10;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ItX6BnZf itX6BnZf = ItX6BnZf.this;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(Boxing.boxBoolean(((Boolean) itX6BnZf.qLLw0g.invoke()).booleanValue()));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            Boolean boolBoxBoolean = Boxing.boxBoolean(false);
            if (Result.m435isFailureimpl(objM429constructorimpl)) {
                objM429constructorimpl = boolBoxBoolean;
            }
            boolean zBooleanValue = ((Boolean) objM429constructorimpl).booleanValue();
            try {
                objM429constructorimpl2 = Result.m429constructorimpl((com.paytm.android.pd.scanner.ui.MY3jR) ItX6BnZf.this.rjljd6i.invoke());
            } catch (Throwable th3) {
                Result.Companion companion3 = Result.INSTANCE;
                objM429constructorimpl2 = Result.m429constructorimpl(ResultKt.createFailure(th3));
            }
            if (Result.m435isFailureimpl(objM429constructorimpl2)) {
                objM429constructorimpl2 = null;
            }
            com.paytm.android.pd.scanner.ui.MY3jR mY3jR = (com.paytm.android.pd.scanner.ui.MY3jR) objM429constructorimpl2;
            Object obj2 = ItX6BnZf.this.zPJpxWz;
            ItX6BnZf itX6BnZf2 = ItX6BnZf.this;
            synchronized (obj2) {
                try {
                    itX6BnZf2.uTIfLNK0 = Boxing.boxBoolean(zBooleanValue);
                    if (!itX6BnZf2.yxejkub) {
                        itX6BnZf2.q1ORKN = mY3jR;
                    }
                    z10 = itX6BnZf2.yxejkub;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            if (z10 && mY3jR != null) {
                try {
                    mY3jR.release();
                    Result.m429constructorimpl(Unit.INSTANCE);
                } catch (Throwable th5) {
                    Result.Companion companion4 = Result.INSTANCE;
                    Result.m429constructorimpl(ResultKt.createFailure(th5));
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public ItX6BnZf(boolean z10, boolean z11, Function0 ringerMode, kotlinx.coroutines.QLaNltKD scope, kotlinx.coroutines.UjGBKKw ioDispatcher, Function0 isMuted, Function0 requestFocus, Function0 abandonFocus, long j10, Function0 loadClip) {
        Intrinsics.checkNotNullParameter(ringerMode, "ringerMode");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(isMuted, "isMuted");
        Intrinsics.checkNotNullParameter(requestFocus, "requestFocus");
        Intrinsics.checkNotNullParameter(abandonFocus, "abandonFocus");
        Intrinsics.checkNotNullParameter(loadClip, "loadClip");
        this.eszJ2B0a = z10;
        this.aXYSYCVY = z11;
        this.eLbhX59K = ringerMode;
        this.zDWsfFRp = scope;
        this.ivfTYNl = ioDispatcher;
        this.osx7Pl0E = requestFocus;
        this.dUI84 = abandonFocus;
        this.oZ7qYn = j10;
        this.rjljd6i = loadClip;
        this.zPJpxWz = new Object();
        this.qLLw0g = isMuted;
    }

    public static final boolean ivfTYNl() {
        return true;
    }

    public static final Unit osx7Pl0E() {
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void sMxPLer(ItX6BnZf itX6BnZf, com.paytm.android.pd.scanner.ui.MY3jR mY3jR, int i10, Object obj) {
        com.paytm.android.pd.scanner.ui.MY3jR mY3jR2;
        if ((i10 & 1) != 0) {
            synchronized (itX6BnZf.zPJpxWz) {
                mY3jR2 = itX6BnZf.q1ORKN;
            }
            mY3jR = mY3jR2;
        }
        itX6BnZf.bsO5Vo(mY3jR);
    }

    public static final boolean zDWsfFRp() {
        return false;
    }

    public final void bsO5Vo(com.paytm.android.pd.scanner.ui.MY3jR mY3jR) {
        Object objM429constructorimpl;
        int i10 = this.rJCQt16;
        if (i10 == 0) {
            return;
        }
        this.rJCQt16 = 0;
        kotlinx.coroutines.IDClkQ0 iDClkQ0 = this.jAM6dcNA;
        if (iDClkQ0 != null) {
            kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.jAM6dcNA = null;
        if (mY3jR != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                mY3jR.eszJ2B0a(i10);
                objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            Result.m428boximpl(objM429constructorimpl);
        }
        this.dUI84.invoke();
    }

    public final void jAM6dcNA() {
        if (this.eszJ2B0a && this.aXYSYCVY) {
            synchronized (this.zPJpxWz) {
                if (!this.yxejkub && !this.mTWLV) {
                    this.mTWLV = true;
                    Unit unit = Unit.INSTANCE;
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(this.zDWsfFRp, this.ivfTYNl, null, new RFQ3AA8(null), 2, null);
                }
            }
        }
    }

    public final boolean n84TFkA9() {
        Object objM429constructorimpl;
        if (this.eszJ2B0a && this.aXYSYCVY) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(Integer.valueOf(((Number) this.eLbhX59K.invoke()).intValue()));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m435isFailureimpl(objM429constructorimpl)) {
                objM429constructorimpl = null;
            }
            Integer num = (Integer) objM429constructorimpl;
            if (num != null && num.intValue() == 2) {
                return true;
            }
        }
        return false;
    }

    public final void oyaOvpOs(boolean z10) {
        this.uYRSwDm = Boolean.valueOf(z10);
        if (z10) {
            sMxPLer(this, null, 1, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    public final void rJCQt16() {
        com.paytm.android.pd.scanner.ui.MY3jR mY3jR;
        Object objM429constructorimpl;
        Object objM429constructorimpl2;
        if (n84TFkA9()) {
            synchronized (this.zPJpxWz) {
                try {
                    Boolean bool = this.uYRSwDm;
                    boolean zBooleanValue = (bool == null && (bool = this.uTIfLNK0) == null) ? true : bool.booleanValue();
                    if (this.yxejkub || zBooleanValue || (mY3jR = this.q1ORKN) == null) {
                        mY3jR = null;
                    } else {
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            objM429constructorimpl2 = Result.m429constructorimpl(Boolean.valueOf(mY3jR.aXYSYCVY()));
                        } catch (Throwable th2) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM429constructorimpl2 = Result.m429constructorimpl(ResultKt.createFailure(th2));
                        }
                        Boolean bool2 = Boolean.FALSE;
                        if (Result.m435isFailureimpl(objM429constructorimpl2)) {
                            objM429constructorimpl2 = bool2;
                        }
                        if (!((Boolean) objM429constructorimpl2).booleanValue()) {
                            mY3jR = null;
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            if (mY3jR == null) {
                return;
            }
            sMxPLer(this, null, 1, null);
            if (((Boolean) this.osx7Pl0E.invoke()).booleanValue()) {
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(Integer.valueOf(mY3jR.zDWsfFRp()));
                } catch (Throwable th4) {
                    Result.Companion companion4 = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th4));
                }
                if (Result.m435isFailureimpl(objM429constructorimpl)) {
                    objM429constructorimpl = 0;
                }
                int iIntValue = ((Number) objM429constructorimpl).intValue();
                if (iIntValue == 0) {
                    this.dUI84.invoke();
                } else {
                    this.rJCQt16 = iIntValue;
                    this.jAM6dcNA = kotlinx.coroutines.Lx1jI.zDWsfFRp(this.zDWsfFRp, null, null, new AAnYcst(iIntValue, null), 3, null);
                }
            }
        }
    }

    public final void rtsRj() {
        com.paytm.android.pd.scanner.ui.MY3jR mY3jR;
        Object objM429constructorimpl;
        synchronized (this.zPJpxWz) {
            this.yxejkub = true;
            mY3jR = this.q1ORKN;
            this.q1ORKN = null;
        }
        bsO5Vo(mY3jR);
        if (mY3jR != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                mY3jR.release();
                objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            Result.m428boximpl(objM429constructorimpl);
        }
    }

    public /* synthetic */ ItX6BnZf(boolean z10, boolean z11, Function0 function0, kotlinx.coroutines.QLaNltKD qLaNltKD, kotlinx.coroutines.UjGBKKw ujGBKKw, Function0 function1, Function0 function2, Function0 function3, long j10, Function0 function4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, z11, function0, qLaNltKD, ujGBKKw, (i10 & 32) != 0 ? new Function0() { // from class: com.paytm.android.pd.scanner.ui.XR9Xco
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(ItX6BnZf.zDWsfFRp());
            }
        } : function1, (i10 & 64) != 0 ? new Function0() { // from class: com.paytm.android.pd.scanner.ui.H8UuVVi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(ItX6BnZf.ivfTYNl());
            }
        } : function2, (i10 & 128) != 0 ? new Function0() { // from class: com.paytm.android.pd.scanner.ui.LksRT6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ItX6BnZf.osx7Pl0E();
            }
        } : function3, (i10 & 256) != 0 ? 2700L : j10, function4);
    }
}
