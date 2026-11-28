package com.paytm.android.pd.common.manager.utility;

import Yc.W7Cnq5;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaPlayer;
import android.net.Uri;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.paytm.utility.permission.Bv3FS;
import com.paytm.utility.permission.VVpVRy;
import java.io.File;
import java.text.NumberFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.HicDZW;
import kotlinx.coroutines.QLaNltKD;
import net.one97.storefront.common.ViewUtils;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import p497q7.VX4rr;
import p729y1.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 implements com.paytm.android.pd.common.manager.utility.MY3jR {
    public final O3.RFQ3AA8 aXYSYCVY;
    public MediaPlayer eLbhX59K;
    public final Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Activity $activity;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class MY3jR {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[Bv3FS.values().length];
                try {
                    iArr[Bv3FS.BLOCKED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Bv3FS.UNAVAILABLE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Bv3FS.GRANTED.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Bv3FS.DENIED_CAN_ASK.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[Bv3FS.NEVER_ASKED.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                eszJ2B0a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Activity activity, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$activity = activity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$activity, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Bv3FS bv3FSAXYSYCVY = VVpVRy.aXYSYCVY(this.$activity, "android.permission.READ_CONTACTS");
            int i10 = bv3FSAXYSYCVY == null ? -1 : MY3jR.eszJ2B0a[bv3FSAXYSYCVY.ordinal()];
            if (i10 == 1 || i10 == 2) {
                return Boxing.boxBoolean(true);
            }
            if (i10 == 3 || i10 == 4) {
                return Boxing.boxBoolean(false);
            }
            if (i10 == 5) {
                return null;
            }
            throw new NoWhenBranchMatchedException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Boolean> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ int $minQrSize;
        final /* synthetic */ String $qrData;
        int label;
        final /* synthetic */ RFQ3AA8 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String str, RFQ3AA8 rfq3aa8, Activity activity, int i10, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$qrData = str;
            this.this$0 = rfq3aa8;
            this.$activity = activity;
            this.$minQrSize = i10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$qrData, this.this$0, this.$activity, this.$minQrSize, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = this.$qrData;
            if (str == null || str.length() == 0) {
                O3.RFQ3AA8.MY3jR.aXYSYCVY(this.this$0.aXYSYCVY, this.$activity, "generateQRBitmap qrData.isNullOrEmpty()", "FPDReceiveMoney", "PD Communicator", null, 16, null);
                return null;
            }
            RFQ3AA8 rfq3aa8 = this.this$0;
            String str2 = this.$qrData;
            Activity activity = this.$activity;
            int i10 = this.$minQrSize;
            return RFQ3AA8.bsO5Vo(rfq3aa8, str2, activity, i10, i10, false, SFMiYa.QR_KEY_BLACK, 0, null, 128, null);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Bitmap> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public RFQ3AA8(Context context, O3.RFQ3AA8 communicator) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        this.eszJ2B0a = context;
        this.aXYSYCVY = communicator;
    }

    public static /* synthetic */ Bitmap bsO5Vo(RFQ3AA8 rfq3aa8, String str, Context context, int i10, int i11, boolean z10, int i12, int i13, XbU7b xbU7b, int i14, Object obj) {
        return rfq3aa8.n84TFkA9(str, context, i10, i11, z10, i12, i13, (i14 & 128) != 0 ? XbU7b.H : xbU7b);
    }

    public static final void c1pvtY(RFQ3AA8 rfq3aa8, MediaPlayer mediaPlayer) {
        rfq3aa8.eImdmIyv();
    }

    @Override // com.paytm.android.pd.common.manager.utility.MY3jR
    public p763z6.AAnYcst dUI84() {
        return p763z6.AAnYcst.Provider.eszJ2B0a();
    }

    public final void eImdmIyv() {
        MediaPlayer mediaPlayer = this.eLbhX59K;
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        this.eLbhX59K = null;
    }

    @Override // com.paytm.android.pd.common.manager.utility.MY3jR
    public Pair eLbhX59K(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return W7Cnq5.zDWsfFRp(name);
    }

    @Override // com.paytm.android.pd.common.manager.utility.MY3jR
    public boolean eszJ2B0a() {
        return Lx1jI.eGN7m5(this.eszJ2B0a);
    }

    @Override // com.paytm.android.pd.common.manager.utility.MY3jR
    public String getString(int i10) {
        String string = this.eszJ2B0a.getResources().getString(i10);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.paytm.android.pd.common.manager.utility.MY3jR
    public boolean isDarkModeEnabled() {
        Boolean boolAkPTh9t = p497q7.LNd998w.akPTh9t();
        Intrinsics.checkNotNullExpressionValue(boolAkPTh9t, "isDarkModeEnabled(...)");
        return boolAkPTh9t.booleanValue();
    }

    @Override // com.paytm.android.pd.common.manager.utility.MY3jR
    public Object ivfTYNl(Activity activity, Continuation continuation) {
        return HicDZW.dUI84(U3.MY3jR.aXYSYCVY(), new AAnYcst(activity, null), continuation);
    }

    @Override // com.paytm.android.pd.common.manager.utility.MY3jR
    public Object jAM6dcNA(String str, Activity activity, int i10, Continuation continuation) {
        return HicDZW.dUI84(U3.MY3jR.eszJ2B0a(), new MY3jR(str, this, activity, Math.min(i10, 800), null), continuation);
    }

    @Override // com.paytm.android.pd.common.manager.utility.MY3jR
    public void mTWLV() {
        File cacheDir = this.eszJ2B0a.getCacheDir();
        File file = new File((cacheDir != null ? cacheDir.getAbsolutePath() : null) + "/chat_cache", "pinAudio");
        if (file.exists()) {
            Uri uriFromFile = Uri.fromFile(file);
            Intrinsics.checkNotNull(uriFromFile);
            sMxPLer(uriFromFile);
        }
    }

    public final Bitmap n84TFkA9(String str, Context context, int i10, int i11, boolean z10, int i12, int i13, XbU7b xbU7b) {
        HashMap map = new HashMap();
        map.put(com.google.zxing.W7Cnq5.ERROR_CORRECTION, xbU7b);
        map.put(com.google.zxing.W7Cnq5.MARGIN, 0);
        if (!TextUtils.isEmpty(str)) {
            try {
                p095d1.AAnYcst aAnYcstEszJ2B0a = new com.google.zxing.Lx1jI().eszJ2B0a(str, com.google.zxing.MY3jR.QR_CODE, i10, i11, map);
                Intrinsics.checkNotNull(aAnYcstEszJ2B0a);
                int iUYRSwDm = aAnYcstEszJ2B0a.uYRSwDm();
                int iRjljd6i = aAnYcstEszJ2B0a.rjljd6i();
                int[] iArr = new int[iUYRSwDm * iRjljd6i];
                for (int i14 = 0; i14 < iRjljd6i; i14++) {
                    int i15 = i14 * iUYRSwDm;
                    for (int i16 = 0; i16 < iUYRSwDm; i16++) {
                        iArr[i15 + i16] = aAnYcstEszJ2B0a.ivfTYNl(i16, i14) ? i12 : i13;
                    }
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iUYRSwDm, iRjljd6i, Bitmap.Config.ARGB_4444);
                Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
                bitmapCreateBitmap.setPixels(iArr, 0, iUYRSwDm, 0, 0, iUYRSwDm, iRjljd6i);
                return bitmapCreateBitmap;
            } catch (IllegalArgumentException unused) {
            }
        }
        return null;
    }

    @Override // com.paytm.android.pd.common.manager.utility.MY3jR
    public int oZ7qYn() {
        DisplayMetrics displayMetrics = this.eszJ2B0a.getResources().getDisplayMetrics();
        Intrinsics.checkNotNullExpressionValue(displayMetrics, "getDisplayMetrics(...)");
        return displayMetrics.widthPixels;
    }

    @Override // com.paytm.android.pd.common.manager.utility.MY3jR
    public String osx7Pl0E(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        String str2 = NumberFormat.getNumberInstance(new Locale("en", "IN")).format(Double.parseDouble(str));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    @Override // com.paytm.android.pd.common.manager.utility.MY3jR
    public String q1ORKN(int i10, String... arg) {
        Intrinsics.checkNotNullParameter(arg, "arg");
        String string = this.eszJ2B0a.getResources().getString(i10, Arrays.copyOf(arg, arg.length));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.paytm.android.pd.common.manager.utility.MY3jR
    public boolean qLLw0g(String filename) {
        Intrinsics.checkNotNullParameter(filename, "filename");
        File cacheDir = this.eszJ2B0a.getCacheDir();
        return new File((cacheDir != null ? cacheDir.getAbsolutePath() : null) + "/chat_cache", filename).exists();
    }

    @Override // com.paytm.android.pd.common.manager.utility.MY3jR
    public String rJCQt16(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return com.paytm.android.pd.tomobile.HicDZW.eszJ2B0a.zDWsfFRp(this.eszJ2B0a, input);
    }

    @Override // com.paytm.android.pd.common.manager.utility.MY3jR
    public boolean rjljd6i() {
        return VX4rr.eLbhX59K(this.eszJ2B0a);
    }

    @Override // com.paytm.android.pd.common.manager.utility.MY3jR
    public boolean rtsRj(String query) {
        Intrinsics.checkNotNullParameter(query, "query");
        return com.paytm.android.pd.tomobile.W7Cnq5.uYRSwDm(query) || com.paytm.android.pd.tomobile.W7Cnq5.q1ORKN(query, this.eszJ2B0a);
    }

    public void sMxPLer(Uri audioUri) {
        Intrinsics.checkNotNullParameter(audioUri, "audioUri");
        MediaPlayer mediaPlayer = this.eLbhX59K;
        if (mediaPlayer == null) {
            this.eLbhX59K = new MediaPlayer();
        } else if (mediaPlayer != null) {
            mediaPlayer.reset();
        }
        try {
            MediaPlayer mediaPlayer2 = this.eLbhX59K;
            if (mediaPlayer2 != null) {
                mediaPlayer2.setDataSource(this.eszJ2B0a, audioUri);
            }
            MediaPlayer mediaPlayer3 = this.eLbhX59K;
            if (mediaPlayer3 != null) {
                mediaPlayer3.prepare();
            }
            MediaPlayer mediaPlayer4 = this.eLbhX59K;
            if (mediaPlayer4 != null) {
                mediaPlayer4.start();
            }
            MediaPlayer mediaPlayer5 = this.eLbhX59K;
            if (mediaPlayer5 != null) {
                mediaPlayer5.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.paytm.android.pd.common.manager.utility.AAnYcst
                    @Override // android.media.MediaPlayer.OnCompletionListener
                    public final void onCompletion(MediaPlayer mediaPlayer6) {
                        RFQ3AA8.c1pvtY(this.njNibPNp, mediaPlayer6);
                    }
                });
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.paytm.android.pd.common.manager.utility.MY3jR
    public boolean uTIfLNK0(String deeplink) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        return Lx1jI.mpAwBV(deeplink, this.eszJ2B0a);
    }

    @Override // com.paytm.android.pd.common.manager.utility.MY3jR
    public int uYRSwDm(int i10) {
        return ViewUtils.convertDpToPixel(i10, this.eszJ2B0a);
    }

    @Override // com.paytm.android.pd.common.manager.utility.MY3jR
    public String yxejkub(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String strEszJ2B0a = p497q7.VVpVRy.eszJ2B0a(url, Boolean.valueOf(isDarkModeEnabled()));
        Intrinsics.checkNotNullExpressionValue(strEszJ2B0a, "appendDarkModeParam(...)");
        return strEszJ2B0a;
    }

    @Override // com.paytm.android.pd.common.manager.utility.MY3jR
    public p763z6.MY3jR zDWsfFRp() {
        return p763z6.MY3jR.C2392MY3jR.eLbhX59K(p763z6.MY3jR.Companion, this.eszJ2B0a, false, 2, null);
    }

    @Override // com.paytm.android.pd.common.manager.utility.MY3jR
    public boolean zPJpxWz() {
        return p497q7.LNd998w.iQPti(this.eszJ2B0a);
    }
}
