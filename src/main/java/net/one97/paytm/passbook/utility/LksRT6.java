package net.one97.paytm.passbook.utility;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.HUx1xD;
import kotlinx.coroutines.S104V;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class LksRT6 {
    public final kotlinx.coroutines.QLaNltKD aXYSYCVY;
    public final kotlinx.coroutines.IMpOqqn eLbhX59K;
    public final Map eszJ2B0a;
    public final Map zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ String $appendFileFinderString;
        final /* synthetic */ AudioAttributes.Builder $audioAttributesBuilder;
        final /* synthetic */ Context $context;
        final /* synthetic */ Function1<Jg4Z0Io9, Unit> $onError;
        final /* synthetic */ Function0<Unit> $onPrepare;
        final /* synthetic */ XR9Xco $type;
        final /* synthetic */ String $url;
        int label;
        final /* synthetic */ LksRT6 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(Context context, String str, String str2, LksRT6 lksRT6, XR9Xco xR9Xco, Function1<? super Jg4Z0Io9, Unit> function1, AudioAttributes.Builder builder, Function0<Unit> function0, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$url = str;
            this.$appendFileFinderString = str2;
            this.this$0 = lksRT6;
            this.$type = xR9Xco;
            this.$onError = function1;
            this.$audioAttributesBuilder = builder;
            this.$onPrepare = function0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$lambda$2$lambda$1(Context context, String str, Function1 function1, MediaPlayer mediaPlayer, int i10, int i11) {
            O0DWnU.eszJ2B0a.aXYSYCVY(context, str);
            function1.invoke(Jg4Z0Io9.MY3jR.eszJ2B0a);
            return false;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$context, this.$url, this.$appendFileFinderString, this.this$0, this.$type, this.$onError, this.$audioAttributesBuilder, this.$onPrepare, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Thread.currentThread().getName();
            try {
                O0DWnU o0DWnU = O0DWnU.eszJ2B0a;
                if (o0DWnU.eLbhX59K(this.$context, this.$url, this.$appendFileFinderString)) {
                    String strIvfTYNl = o0DWnU.ivfTYNl(this.$context, this.$url, this.$appendFileFinderString);
                    this.this$0.uYRSwDm(this.$type);
                    this.this$0.zDWsfFRp.put(this.$type, strIvfTYNl);
                    Map map = this.this$0.eszJ2B0a;
                    XR9Xco xR9Xco = this.$type;
                    MediaPlayer mediaPlayer = new MediaPlayer();
                    AudioAttributes.Builder builder = this.$audioAttributesBuilder;
                    final Function0<Unit> function0 = this.$onPrepare;
                    final Context context = this.$context;
                    final String str = this.$appendFileFinderString;
                    final Function1<Jg4Z0Io9, Unit> function1 = this.$onError;
                    mediaPlayer.setAudioAttributes(builder.build());
                    mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: net.one97.paytm.passbook.utility.RkdvoZ
                        @Override // android.media.MediaPlayer.OnPreparedListener
                        public final void onPrepared(MediaPlayer mediaPlayer2) {
                            function0.invoke();
                        }
                    });
                    mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: net.one97.paytm.passbook.utility.IMpOqqn
                        @Override // android.media.MediaPlayer.OnErrorListener
                        public final boolean onError(MediaPlayer mediaPlayer2, int i10, int i11) {
                            return LksRT6.AAnYcst.invokeSuspend$lambda$2$lambda$1(context, str, function1, mediaPlayer2, i10, i11);
                        }
                    });
                    mediaPlayer.setDataSource(strIvfTYNl);
                    mediaPlayer.prepareAsync();
                    map.put(xR9Xco, mediaPlayer);
                } else {
                    o0DWnU.aXYSYCVY(this.$context, this.$appendFileFinderString);
                    this.$onError.invoke(Jg4Z0Io9.AAnYcst.eszJ2B0a);
                }
            } catch (Exception e10) {
                Ac.HicDZW.aXYSYCVY(6, "PassbookMediaPlayer", "Error initializing MediaPlayer " + this.$type + ": " + e10.getMessage());
                O0DWnU.eszJ2B0a.aXYSYCVY(this.$context, this.$appendFileFinderString);
                this.$onError.invoke(Jg4Z0Io9.MY3jR.eszJ2B0a);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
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
            return LksRT6.this.new MY3jR(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                List<XR9Xco> list = CollectionsKt.toList(LksRT6.this.eszJ2B0a.keySet());
                LksRT6 lksRT6 = LksRT6.this;
                for (XR9Xco xR9Xco : list) {
                    xR9Xco.toString();
                    lksRT6.uYRSwDm(xR9Xco);
                }
            } catch (Exception e10) {
                e10.toString();
                Ac.HicDZW.zDWsfFRp(e10);
            } finally {
                LksRT6.this.eszJ2B0a.clear();
                LksRT6.this.eLbhX59K.ivfTYNl();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public LksRT6(kotlinx.coroutines.UjGBKKw ioDispatcher) {
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.eszJ2B0a = new LinkedHashMap();
        this.aXYSYCVY = kotlinx.coroutines.YcaGN.eszJ2B0a(S104V.aXYSYCVY(null, 1, null).plus(ioDispatcher));
        this.eLbhX59K = HUx1xD.aXYSYCVY(null, 1, null);
        this.zDWsfFRp = new LinkedHashMap();
    }

    public static final Unit dUI84(LksRT6 lksRT6, Throwable th2) {
        kotlinx.coroutines.YcaGN.osx7Pl0E(lksRT6.aXYSYCVY, null, 1, null);
        String.valueOf(kotlinx.coroutines.YcaGN.rjljd6i(lksRT6.aXYSYCVY));
        return Unit.INSTANCE;
    }

    public final void oZ7qYn(Context context, XR9Xco type, String url, String appendFileFinderString, Function0 onPrepare, Function1 onError, AudioAttributes.Builder audioAttributesBuilder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(appendFileFinderString, "appendFileFinderString");
        Intrinsics.checkNotNullParameter(onPrepare, "onPrepare");
        Intrinsics.checkNotNullParameter(onError, "onError");
        Intrinsics.checkNotNullParameter(audioAttributesBuilder, "audioAttributesBuilder");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.aXYSYCVY, null, null, new AAnYcst(context, url, appendFileFinderString, this, type, onError, audioAttributesBuilder, onPrepare, null), 3, null);
    }

    public final void osx7Pl0E() {
        try {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(this.aXYSYCVY, this.eLbhX59K, null, new MY3jR(null), 2, null);
            this.eLbhX59K.q1ORKN(new Function1() { // from class: net.one97.paytm.passbook.utility.H8UuVVi
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LksRT6.dUI84(this.njNibPNp, (Throwable) obj);
                }
            });
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
            kotlinx.coroutines.YcaGN.osx7Pl0E(this.aXYSYCVY, null, 1, null);
        }
    }

    public final void q1ORKN(XR9Xco xR9Xco) {
        for (Map.Entry entry : this.eszJ2B0a.entrySet()) {
            XR9Xco xR9Xco2 = (XR9Xco) entry.getKey();
            MediaPlayer mediaPlayer = (MediaPlayer) entry.getValue();
            if (xR9Xco2 != xR9Xco && mediaPlayer != null && mediaPlayer.isPlaying()) {
                mediaPlayer.pause();
            }
        }
    }

    public final boolean qLLw0g(XR9Xco type) {
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            MediaPlayer mediaPlayer = (MediaPlayer) this.eszJ2B0a.get(type);
            if (mediaPlayer != null) {
                return mediaPlayer.isPlaying();
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public final void uTIfLNK0(XR9Xco type) {
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            q1ORKN(type);
            MediaPlayer mediaPlayer = (MediaPlayer) this.eszJ2B0a.get(type);
            if (mediaPlayer != null) {
                mediaPlayer.start();
            }
        } catch (Exception e10) {
            Ac.HicDZW.aXYSYCVY(6, "PassbookMediaPlayer", "Error in Playing MediaPlayer " + type + ": " + e10.getMessage());
        }
    }

    public final void uYRSwDm(XR9Xco xR9Xco) {
        try {
            MediaPlayer mediaPlayer = (MediaPlayer) this.eszJ2B0a.get(xR9Xco);
            if (mediaPlayer != null) {
                if (mediaPlayer.isPlaying()) {
                    mediaPlayer.stop();
                }
                mediaPlayer.reset();
                mediaPlayer.release();
                this.eszJ2B0a.put(xR9Xco, null);
                this.zDWsfFRp.remove(xR9Xco);
            }
        } catch (Exception e10) {
            Ac.HicDZW.aXYSYCVY(6, "PassbookMediaPlayer", "Error in releaseMediaPlayer " + xR9Xco + ": " + e10.getMessage());
        }
    }

    public final void yxejkub(XR9Xco type) {
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            MediaPlayer mediaPlayer = (MediaPlayer) this.eszJ2B0a.get(type);
            if (mediaPlayer != null) {
                mediaPlayer.stop();
            }
        } catch (Exception e10) {
            Ac.HicDZW.aXYSYCVY(6, "PassbookMediaPlayer", "Error in Pausing MediaPlayer " + type + ": " + e10.getMessage());
        }
    }

    public final boolean zPJpxWz() {
        return !this.eszJ2B0a.isEmpty();
    }

    public /* synthetic */ LksRT6(kotlinx.coroutines.UjGBKKw ujGBKKw, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? p467p7.AAnYcst.eszJ2B0a.eszJ2B0a() : ujGBKKw);
    }
}
