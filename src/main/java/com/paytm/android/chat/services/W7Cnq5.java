package com.paytm.android.chat.services;

import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class W7Cnq5 implements com.paytm.android.chat.services.MY3jR, AudioManager.OnAudioFocusChangeListener {
    public final QLaNltKD aXYSYCVY;
    public String dUI84;
    public final UjGBKKw eLbhX59K;
    public final AudioManager eszJ2B0a;
    public boolean ivfTYNl;
    public IDClkQ0 oZ7qYn;
    public String osx7Pl0E;
    public GU39Hcg q1ORKN;
    public HicDZW qLLw0g;
    public Runnable rjljd6i;
    public final Object uTIfLNK0;
    public final Handler uYRSwDm;
    public final Lazy yxejkub;
    public final UjGBKKw zDWsfFRp;
    public MediaPlayer zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ W7Cnq5 this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(W7Cnq5 w7Cnq5, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = w7Cnq5;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                HicDZW hicDZWJAM6dcNA;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    MediaPlayer mediaPlayerMTWLV = this.this$0.mTWLV();
                    if (mediaPlayerMTWLV != null && mediaPlayerMTWLV.isPlaying() && (hicDZWJAM6dcNA = this.this$0.jAM6dcNA()) != null) {
                        String str = this.this$0.dUI84;
                        MediaPlayer mediaPlayerMTWLV2 = this.this$0.mTWLV();
                        int currentPosition = mediaPlayerMTWLV2 != null ? mediaPlayerMTWLV2.getCurrentPosition() : 0;
                        MediaPlayer mediaPlayerMTWLV3 = this.this$0.mTWLV();
                        int duration = mediaPlayerMTWLV3 != null ? mediaPlayerMTWLV3.getDuration() : 0;
                        this.label = 1;
                        if (hicDZWJAM6dcNA.aXYSYCVY(str, currentPosition, duration, true, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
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

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return W7Cnq5.this.new AAnYcst(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x001e  */
        /* JADX WARN: Code duplicated, block: B:14:0x0035  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x003d -> B:11:0x001e). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L1b
            Lf:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L17:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L35
            L1b:
                kotlin.ResultKt.throwOnFailure(r7)
            L1e:
                com.paytm.android.chat.services.W7Cnq5 r7 = com.paytm.android.chat.services.W7Cnq5.this
                kotlinx.coroutines.UjGBKKw r7 = com.paytm.android.chat.services.W7Cnq5.zPJpxWz(r7)
                com.paytm.android.chat.services.W7Cnq5$AAnYcst$MY3jR r1 = new com.paytm.android.chat.services.W7Cnq5$AAnYcst$MY3jR
                com.paytm.android.chat.services.W7Cnq5 r4 = com.paytm.android.chat.services.W7Cnq5.this
                r5 = 0
                r1.<init>(r4, r5)
                r6.label = r3
                java.lang.Object r7 = kotlinx.coroutines.HicDZW.dUI84(r7, r1, r6)
                if (r7 != r0) goto L35
                goto L3f
            L35:
                r6.label = r2
                r4 = 100
                java.lang.Object r7 = kotlinx.coroutines.VX4rr.aXYSYCVY(r4, r6)
                if (r7 != r0) goto L1e
            L3f:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.services.W7Cnq5.AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        int label;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return W7Cnq5.this.new MY3jR(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x005a  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MY3jR mY3jR;
            IDClkQ0 iDClkQ0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                HicDZW hicDZWJAM6dcNA = W7Cnq5.this.jAM6dcNA();
                if (hicDZWJAM6dcNA != null) {
                    String str = W7Cnq5.this.dUI84;
                    MediaPlayer mediaPlayerMTWLV = W7Cnq5.this.mTWLV();
                    int currentPosition = mediaPlayerMTWLV != null ? mediaPlayerMTWLV.getCurrentPosition() : 0;
                    MediaPlayer mediaPlayerMTWLV2 = W7Cnq5.this.mTWLV();
                    int duration = mediaPlayerMTWLV2 != null ? mediaPlayerMTWLV2.getDuration() : 0;
                    this.label = 1;
                    mY3jR = this;
                    if (hicDZWJAM6dcNA.aXYSYCVY(str, currentPosition, duration, false, mY3jR) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                iDClkQ0 = W7Cnq5.this.oZ7qYn;
                if (iDClkQ0 != null) {
                    IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
                }
                W7Cnq5.this.oZ7qYn = null;
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            mY3jR = this;
            iDClkQ0 = W7Cnq5.this.oZ7qYn;
            if (iDClkQ0 != null) {
                IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
            }
            W7Cnq5.this.oZ7qYn = null;
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return W7Cnq5.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                HicDZW hicDZWJAM6dcNA = W7Cnq5.this.jAM6dcNA();
                if (hicDZWJAM6dcNA != null) {
                    String str = W7Cnq5.this.dUI84;
                    this.label = 1;
                    if (hicDZWJAM6dcNA.eszJ2B0a(str, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            IDClkQ0 iDClkQ0 = W7Cnq5.this.oZ7qYn;
            if (iDClkQ0 != null) {
                IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
            }
            W7Cnq5.this.oZ7qYn = null;
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public W7Cnq5(AudioManager audioManager, QLaNltKD coroutineScope, UjGBKKw ioDispatcher, UjGBKKw mainDispatcher) {
        Intrinsics.checkNotNullParameter(audioManager, "audioManager");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        this.eszJ2B0a = audioManager;
        this.aXYSYCVY = coroutineScope;
        this.eLbhX59K = ioDispatcher;
        this.zDWsfFRp = mainDispatcher;
        this.rjljd6i = new Runnable() { // from class: com.paytm.android.chat.services.N1vNRFSd
            @Override // java.lang.Runnable
            public final void run() {
                W7Cnq5.uTIfLNK0(this.njNibPNp);
            }
        };
        this.uTIfLNK0 = new Object();
        this.uYRSwDm = new Handler(Looper.getMainLooper());
        this.yxejkub = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.services.XbU7b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return W7Cnq5.uYRSwDm(this.njNibPNp);
            }
        });
    }

    public static final void uTIfLNK0(W7Cnq5 w7Cnq5) {
        w7Cnq5.release();
    }

    public static final AudioFocusRequest uYRSwDm(W7Cnq5 w7Cnq5) {
        AudioFocusRequest.Builder builderEszJ2B0a = com.google.android.exoplayer2.HicDZW.eszJ2B0a(1);
        AudioAttributes.Builder builder = new AudioAttributes.Builder();
        builder.setUsage(1);
        builder.setContentType(2);
        builderEszJ2B0a.setAudioAttributes(builder.build());
        builderEszJ2B0a.setAcceptsDelayedFocusGain(true);
        builderEszJ2B0a.setOnAudioFocusChangeListener(w7Cnq5, w7Cnq5.uYRSwDm);
        return builderEszJ2B0a.build();
    }

    @Override // com.paytm.android.chat.services.MY3jR
    public void aXYSYCVY() {
        sMxPLer();
    }

    public final int bsO5Vo() {
        return Build.VERSION.SDK_INT >= 26 ? this.eszJ2B0a.requestAudioFocus(yxejkub()) : this.eszJ2B0a.requestAudioFocus(this, 3, 1);
    }

    public final void c1pvtY() {
        IDClkQ0 iDClkQ0 = this.oZ7qYn;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.oZ7qYn = Lx1jI.zDWsfFRp(this.aXYSYCVY, this.eLbhX59K, null, new AAnYcst(null), 2, null);
    }

    public final void eImdmIyv() {
        Lx1jI.zDWsfFRp(this.aXYSYCVY, null, null, new RFQ3AA8(null), 3, null);
    }

    @Override // com.paytm.android.chat.services.MY3jR
    public void eLbhX59K(MediaPlayer mediaPlayer) {
        this.zPJpxWz = mediaPlayer;
    }

    @Override // com.paytm.android.chat.services.MY3jR
    public void eszJ2B0a() {
        n84TFkA9();
        MediaPlayer mediaPlayerMTWLV = mTWLV();
        if (mediaPlayerMTWLV != null) {
            mediaPlayerMTWLV.pause();
        }
        rtsRj();
    }

    @Override // com.paytm.android.chat.services.MY3jR
    public void ivfTYNl(String str, String str2) {
        if (!Intrinsics.areEqual(str2, this.dUI84) || !Intrinsics.areEqual(str, this.osx7Pl0E)) {
            eImdmIyv();
            MediaPlayer mediaPlayerMTWLV = mTWLV();
            if (mediaPlayerMTWLV != null) {
                mediaPlayerMTWLV.stop();
            }
            MediaPlayer mediaPlayerMTWLV2 = mTWLV();
            if (mediaPlayerMTWLV2 != null) {
                mediaPlayerMTWLV2.reset();
            }
            try {
                MediaPlayer mediaPlayerMTWLV3 = mTWLV();
                if (mediaPlayerMTWLV3 != null) {
                    mediaPlayerMTWLV3.setDataSource(str);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
                release();
                return;
            }
        }
        int iBsO5Vo = bsO5Vo();
        synchronized (this.uTIfLNK0) {
            try {
                if (iBsO5Vo == 1) {
                    oyaOvpOs(str, str2);
                } else if (iBsO5Vo == 2) {
                    this.ivfTYNl = true;
                    this.osx7Pl0E = str;
                    this.dUI84 = str2;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public HicDZW jAM6dcNA() {
        return this.qLLw0g;
    }

    public MediaPlayer mTWLV() {
        return this.zPJpxWz;
    }

    public final void n84TFkA9() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.eszJ2B0a.abandonAudioFocusRequest(yxejkub());
        } else {
            this.eszJ2B0a.abandonAudioFocus(this);
        }
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public void onAudioFocusChange(int i10) {
        if (i10 == -2) {
            MediaPlayer mediaPlayerMTWLV = mTWLV();
            if (mediaPlayerMTWLV == null || !mediaPlayerMTWLV.isPlaying()) {
                return;
            }
            eszJ2B0a();
            return;
        }
        if (i10 == -1) {
            eszJ2B0a();
            this.uYRSwDm.postDelayed(this.rjljd6i, TimeUnit.MILLISECONDS.toMillis(100L));
        } else if (i10 == 1 && this.ivfTYNl) {
            oyaOvpOs(this.osx7Pl0E, this.dUI84);
        }
    }

    @Override // com.paytm.android.chat.services.MY3jR
    public void osx7Pl0E(HicDZW hicDZW) {
        this.qLLw0g = hicDZW;
    }

    public final void oyaOvpOs(String str, String str2) {
        if (Intrinsics.areEqual(str2, this.dUI84) && !this.ivfTYNl) {
            sMxPLer();
            return;
        }
        this.osx7Pl0E = str;
        this.dUI84 = str2;
        this.ivfTYNl = false;
        MediaPlayer mediaPlayerMTWLV = mTWLV();
        if (mediaPlayerMTWLV != null) {
            mediaPlayerMTWLV.prepareAsync();
        }
    }

    public GU39Hcg rJCQt16() {
        return this.q1ORKN;
    }

    @Override // com.paytm.android.chat.services.MY3jR
    public void release() {
        MediaPlayer mediaPlayerMTWLV = mTWLV();
        if (mediaPlayerMTWLV != null) {
            mediaPlayerMTWLV.release();
        }
        eLbhX59K(null);
        GU39Hcg gU39HcgRJCQt16 = rJCQt16();
        if (gU39HcgRJCQt16 != null) {
            gU39HcgRJCQt16.eszJ2B0a();
        }
        n84TFkA9();
        eImdmIyv();
        this.osx7Pl0E = null;
        this.dUI84 = null;
    }

    public final void rtsRj() {
        Lx1jI.zDWsfFRp(this.aXYSYCVY, null, null, new MY3jR(null), 3, null);
    }

    public final void sMxPLer() {
        MediaPlayer mediaPlayerMTWLV = mTWLV();
        if (mediaPlayerMTWLV != null) {
            mediaPlayerMTWLV.start();
        }
        c1pvtY();
    }

    public final AudioFocusRequest yxejkub() {
        return com.paytm.android.chat.services.AAnYcst.eszJ2B0a(this.yxejkub.getValue());
    }

    @Override // com.paytm.android.chat.services.MY3jR
    public void zDWsfFRp(GU39Hcg gU39Hcg) {
        this.q1ORKN = gU39Hcg;
    }

    public /* synthetic */ W7Cnq5(AudioManager audioManager, QLaNltKD qLaNltKD, UjGBKKw ujGBKKw, UjGBKKw ujGBKKw2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(audioManager, qLaNltKD, (i10 & 4) != 0 ? p310k3.MY3jR.aXYSYCVY() : ujGBKKw, (i10 & 8) != 0 ? p310k3.MY3jR.eLbhX59K() : ujGBKKw2);
    }
}
