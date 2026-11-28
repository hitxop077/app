package com.airbnb.lottie.compose;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.util.Base64;
import androidx.compose.foundation.lazy.mVyI.YXAkFhvmrjl;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.CWlPQz9u;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.airbnb.lottie.AXWzg4r;
import com.airbnb.lottie.QLaNltKD;
import com.airbnb.lottie.YcaGN;
import com.airbnb.lottie.ZTkvew3;
import easypay.manager.Constants;
import java.io.IOException;
import java.io.InputStream;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class U080F {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements YcaGN {
        public final /* synthetic */ kotlinx.coroutines.SFMiYa njNibPNp;

        public AAnYcst(kotlinx.coroutines.SFMiYa sFMiYa) {
            this.njNibPNp = sFMiYa;
        }

        @Override // com.airbnb.lottie.YcaGN
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final void onResult(Throwable th2) {
            if (this.njNibPNp.yxejkub()) {
                return;
            }
            kotlinx.coroutines.SFMiYa sFMiYa = this.njNibPNp;
            Result.Companion companion = Result.INSTANCE;
            Intrinsics.checkNotNull(th2);
            sFMiYa.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(th2)));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ com.airbnb.lottie.HicDZW $composition;
        final /* synthetic */ Context $context;
        final /* synthetic */ String $imageAssetsFolder;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(com.airbnb.lottie.HicDZW hicDZW, Context context, String str, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$composition = hicDZW;
            this.$context = context;
            this.$imageAssetsFolder = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new LNd998w(this.$composition, this.$context, this.$imageAssetsFolder, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            for (QLaNltKD qLaNltKD : this.$composition.zPJpxWz().values()) {
                Intrinsics.checkNotNull(qLaNltKD);
                U080F.yxejkub(qLaNltKD);
                U080F.mTWLV(this.$context, qLaNltKD, this.$imageAssetsFolder);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements YcaGN {
        public final /* synthetic */ kotlinx.coroutines.SFMiYa njNibPNp;

        public MY3jR(kotlinx.coroutines.SFMiYa sFMiYa) {
            this.njNibPNp = sFMiYa;
        }

        @Override // com.airbnb.lottie.YcaGN
        public final void onResult(Object obj) {
            if (this.njNibPNp.yxejkub()) {
                return;
            }
            this.njNibPNp.resumeWith(Result.m429constructorimpl(obj));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return U080F.uTIfLNK0(null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ com.airbnb.lottie.HicDZW $composition;
        final /* synthetic */ Context $context;
        final /* synthetic */ String $fontAssetsFolder;
        final /* synthetic */ String $fontFileExtension;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(com.airbnb.lottie.HicDZW hicDZW, Context context, String str, String str2, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$composition = hicDZW;
            this.$context = context;
            this.$fontAssetsFolder = str;
            this.$fontFileExtension = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$composition, this.$context, this.$fontAssetsFolder, this.$fontFileExtension, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            for (h7sblt.RFQ3AA8 rfq3aa8 : this.$composition.dUI84().values()) {
                Context context = this.$context;
                Intrinsics.checkNotNull(rfq3aa8);
                U080F.rJCQt16(context, rfq3aa8, this.$fontAssetsFolder, this.$fontFileExtension);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $cacheKey;
        final /* synthetic */ Context $context;
        final /* synthetic */ String $fontAssetsFolder;
        final /* synthetic */ String $fontFileExtension;
        final /* synthetic */ String $imageAssetsFolder;
        final /* synthetic */ Function3<Integer, Throwable, Continuation<? super Boolean>, Object> $onRetry;
        final /* synthetic */ FjjWA4N $result$delegate;
        final /* synthetic */ VVpVRy $spec;
        int I$0;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public W7Cnq5(Function3<? super Integer, ? super Throwable, ? super Continuation<? super Boolean>, ? extends Object> function3, Context context, VVpVRy vVpVRy, String str, String str2, String str3, String str4, FjjWA4N fjjWA4N, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$onRetry = function3;
            this.$context = context;
            this.$spec = vVpVRy;
            this.$imageAssetsFolder = str;
            this.$fontAssetsFolder = str2;
            this.$fontFileExtension = str3;
            this.$cacheKey = str4;
            this.$result$delegate = fjjWA4N;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new W7Cnq5(this.$onRetry, this.$context, this.$spec, this.$imageAssetsFolder, this.$fontAssetsFolder, this.$fontFileExtension, this.$cacheKey, this.$result$delegate, continuation);
        }

        /* JADX WARN: Can't wrap try/catch for region: R(5:23|45|25|26|27) */
        /* JADX WARN: Code duplicated, block: B:17:0x0046 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:18:0x0048  */
        /* JADX WARN: Code duplicated, block: B:20:0x005d  */
        /* JADX WARN: Code duplicated, block: B:21:0x005f A[PHI: r0 r4 r14
  0x005f: PHI (r0v7 int) = (r0v8 int), (r0v12 int) binds: [B:19:0x005b, B:13:0x002a] A[DONT_GENERATE, DONT_INLINE]
  0x005f: PHI (r4v6 java.lang.Throwable) = (r4v7 java.lang.Throwable), (r4v11 java.lang.Throwable) binds: [B:19:0x005b, B:13:0x002a] A[DONT_GENERATE, DONT_INLINE]
  0x005f: PHI (r14v14 java.lang.Object) = (r14v21 java.lang.Object), (r14v0 java.lang.Object) binds: [B:19:0x005b, B:13:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:23:0x0067 A[PHI: r0 r4
  0x0067: PHI (r0v4 int) = (r0v7 int), (r0v8 int) binds: [B:22:0x0065, B:17:0x0046] A[DONT_GENERATE, DONT_INLINE]
  0x0067: PHI (r4v4 java.lang.Throwable) = (r4v6 java.lang.Throwable), (r4v7 java.lang.Throwable) binds: [B:22:0x0065, B:17:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:39:0x00ba A[ADDED_TO_REGION] */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0065, code lost:
        
            if (((java.lang.Boolean) r14).booleanValue() != false) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0090, code lost:
        
            if (r14 == r1) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x00a8, code lost:
        
            r0 = th;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0090 -> B:43:0x0093). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                r13 = this;
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r13.label
                r2 = 2
                r3 = 1
                if (r0 == 0) goto L34
                if (r0 == r3) goto L2a
                if (r0 != r2) goto L22
                int r4 = r13.I$0
                java.lang.Object r0 = r13.L$0
                java.lang.Throwable r0 = (java.lang.Throwable) r0
                kotlin.ResultKt.throwOnFailure(r14)     // Catch: java.lang.Throwable -> L1a
                r11 = r13
                goto L93
            L1a:
                r0 = move-exception
                r14 = r0
                r11 = r4
                r4 = r14
                r14 = r11
                r11 = r13
                goto Lab
            L22:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r0)
                throw r14
            L2a:
                int r0 = r13.I$0
                java.lang.Object r4 = r13.L$0
                java.lang.Throwable r4 = (java.lang.Throwable) r4
                kotlin.ResultKt.throwOnFailure(r14)
                goto L5f
            L34:
                kotlin.ResultKt.throwOnFailure(r14)
                r14 = 0
                r0 = 0
                r4 = r14
            L3a:
                androidx.compose.runtime.FjjWA4N r14 = r13.$result$delegate
                com.airbnb.lottie.compose.Bv3FS r14 = com.airbnb.lottie.compose.U080F.dUI84(r14)
                boolean r14 = r14.jdF33N()
                if (r14 != 0) goto L6b
                if (r0 == 0) goto L67
                kotlin.jvm.functions.Function3<java.lang.Integer, java.lang.Throwable, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> r14 = r13.$onRetry
                java.lang.Integer r5 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
                kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
                r13.L$0 = r4
                r13.I$0 = r0
                r13.label = r3
                java.lang.Object r14 = r14.invoke(r5, r4, r13)
                if (r14 != r1) goto L5f
                r11 = r13
                goto L92
            L5f:
                java.lang.Boolean r14 = (java.lang.Boolean) r14
                boolean r14 = r14.booleanValue()
                if (r14 == 0) goto L6b
            L67:
                r12 = r4
                r4 = r0
                r0 = r12
                goto L6d
            L6b:
                r11 = r13
                goto Lae
            L6d:
                android.content.Context r5 = r13.$context     // Catch: java.lang.Throwable -> La8
                com.airbnb.lottie.compose.VVpVRy r6 = r13.$spec     // Catch: java.lang.Throwable -> La8
                java.lang.String r14 = r13.$imageAssetsFolder     // Catch: java.lang.Throwable -> La8
                java.lang.String r7 = com.airbnb.lottie.compose.U080F.aXYSYCVY(r14)     // Catch: java.lang.Throwable -> La8
                java.lang.String r14 = r13.$fontAssetsFolder     // Catch: java.lang.Throwable -> La8
                java.lang.String r8 = com.airbnb.lottie.compose.U080F.aXYSYCVY(r14)     // Catch: java.lang.Throwable -> La8
                java.lang.String r14 = r13.$fontFileExtension     // Catch: java.lang.Throwable -> La8
                java.lang.String r9 = com.airbnb.lottie.compose.U080F.eszJ2B0a(r14)     // Catch: java.lang.Throwable -> La8
                java.lang.String r10 = r13.$cacheKey     // Catch: java.lang.Throwable -> La8
                r13.L$0 = r0     // Catch: java.lang.Throwable -> La8
                r13.I$0 = r4     // Catch: java.lang.Throwable -> La8
                r13.label = r2     // Catch: java.lang.Throwable -> La8
                r11 = r13
                java.lang.Object r14 = com.airbnb.lottie.compose.U080F.eLbhX59K(r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> La2
                if (r14 != r1) goto L93
            L92:
                return r1
            L93:
                com.airbnb.lottie.HicDZW r14 = (com.airbnb.lottie.HicDZW) r14     // Catch: java.lang.Throwable -> La2
                androidx.compose.runtime.FjjWA4N r5 = r11.$result$delegate     // Catch: java.lang.Throwable -> La2
                com.airbnb.lottie.compose.Bv3FS r5 = com.airbnb.lottie.compose.U080F.dUI84(r5)     // Catch: java.lang.Throwable -> La2
                r5.q1ORKN(r14)     // Catch: java.lang.Throwable -> La2
                r12 = r4
                r4 = r0
                r0 = r12
                goto L3a
            La2:
                r0 = move-exception
            La3:
                r14 = r0
                r12 = r4
                r4 = r14
                r14 = r12
                goto Lab
            La8:
                r0 = move-exception
                r11 = r13
                goto La3
            Lab:
                int r0 = r14 + 1
                goto L3a
            Lae:
                androidx.compose.runtime.FjjWA4N r14 = r11.$result$delegate
                com.airbnb.lottie.compose.Bv3FS r14 = com.airbnb.lottie.compose.U080F.dUI84(r14)
                boolean r14 = r14.sMxPLer()
                if (r14 != 0) goto Lc5
                if (r4 == 0) goto Lc5
                androidx.compose.runtime.FjjWA4N r14 = r11.$result$delegate
                com.airbnb.lottie.compose.Bv3FS r14 = com.airbnb.lottie.compose.U080F.dUI84(r14)
                r14.yxejkub(r4)
            Lc5:
                kotlin.Unit r14 = kotlin.Unit.INSTANCE
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.compose.U080F.W7Cnq5.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function3 {
        int label;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(3, continuation);
        }

        public final Object invoke(int i10, Throwable th2, Continuation<? super Boolean> continuation) {
            return new XbU7b(continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(false);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke(((Number) obj).intValue(), (Throwable) obj2, (Continuation<? super Boolean>) obj3);
        }
    }

    public static final Lx1jI jAM6dcNA(VVpVRy spec, String str, String str2, String str3, String str4, Function3 function3, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        sFMiYa.myMyVU(-1248473602);
        String str5 = (i11 & 2) != 0 ? null : str;
        String str6 = (i11 & 4) != 0 ? "fonts/" : str2;
        String str7 = (i11 & 8) != 0 ? ".ttf" : str3;
        String str8 = (i11 & 16) != 0 ? "__LottieInternalDefaultCacheKey__" : str4;
        Function3 xbU7b = (i11 & 32) != 0 ? new XbU7b(null) : function3;
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(-1248473602, i10, -1, "com.airbnb.lottie.compose.rememberLottieComposition (rememberLottieComposition.kt:82)");
        }
        Context context = (Context) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
        sFMiYa.myMyVU(1388713922);
        int i12 = i10 & 14;
        int i13 = i12 ^ 6;
        boolean z10 = (i13 > 4 && sFMiYa.mTWLV(spec)) || (i10 & 6) == 4;
        Object objSgXstV = sFMiYa.sgXstV();
        if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = AWBQ0Hz.ivfTYNl(new Bv3FS(), null, 2, null);
            sFMiYa.z3luKc(objSgXstV);
        }
        FjjWA4N fjjWA4N = (FjjWA4N) objSgXstV;
        sFMiYa.bzHsCEa();
        sFMiYa.myMyVU(1388714213);
        boolean z11 = ((i13 > 4 && sFMiYa.mTWLV(spec)) || (i10 & 6) == 4) | ((((57344 & i10) ^ 24576) > 16384 && sFMiYa.mTWLV(str8)) || (i10 & 24576) == 16384);
        Object objSgXstV2 = sFMiYa.sgXstV();
        if (z11 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV2 = uYRSwDm(context, spec, str8, true);
            sFMiYa.z3luKc(objSgXstV2);
        }
        sFMiYa.bzHsCEa();
        CWlPQz9u.osx7Pl0E(spec, str8, new W7Cnq5(xbU7b, context, spec, str5, str6, str7, str8, fjjWA4N, null), sFMiYa, i12 | ConstantsKt.MINIMUM_BLOCK_SIZE | ((i10 >> 9) & 112));
        Bv3FS bv3FSRtsRj = rtsRj(fjjWA4N);
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        sFMiYa.bzHsCEa();
        return bv3FSRtsRj;
    }

    public static final void mTWLV(Context context, QLaNltKD qLaNltKD, String str) {
        if (qLaNltKD.aXYSYCVY() != null || str == null) {
            return;
        }
        String strELbhX59K = qLaNltKD.eLbhX59K();
        try {
            InputStream inputStreamOpen = context.getAssets().open(str + strELbhX59K);
            Intrinsics.checkNotNull(inputStreamOpen);
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inScaled = true;
                options.inDensity = Constants.ACTION_NB_PREVIOUS_BTN_CLICKED;
                qLaNltKD.dUI84(j05nfv3.Bv3FS.uTIfLNK0(BitmapFactory.decodeStream(inputStreamOpen, null, options), qLaNltKD.osx7Pl0E(), qLaNltKD.zDWsfFRp()));
            } catch (IllegalArgumentException e10) {
                j05nfv3.XbU7b.zDWsfFRp("Unable to decode image.", e10);
            }
        } catch (IOException e11) {
            j05nfv3.XbU7b.zDWsfFRp("Unable to open asset.", e11);
        }
    }

    public static final Object oZ7qYn(ZTkvew3 zTkvew3, Continuation continuation) throws Throwable {
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        zTkvew3.zDWsfFRp(new MY3jR(vI3TfJlk)).eLbhX59K(new AAnYcst(vI3TfJlk));
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    public static final Typeface oyaOvpOs(Typeface typeface, String str) {
        int i10 = 0;
        boolean zContains$default = StringsKt.contains$default((CharSequence) str, (CharSequence) "Italic", false, 2, (Object) null);
        boolean zContains$default2 = StringsKt.contains$default((CharSequence) str, (CharSequence) "Bold", false, 2, (Object) null);
        if (zContains$default && zContains$default2) {
            i10 = 3;
        } else if (zContains$default) {
            i10 = 2;
        } else if (zContains$default2) {
            i10 = 1;
        }
        return typeface.getStyle() == i10 ? typeface : Typeface.create(typeface, i10);
    }

    public static final Object q1ORKN(Context context, com.airbnb.lottie.HicDZW hicDZW, String str, Continuation continuation) {
        if (!hicDZW.rtsRj()) {
            return Unit.INSTANCE;
        }
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new LNd998w(hicDZW, context, str, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public static final Object qLLw0g(Context context, com.airbnb.lottie.HicDZW hicDZW, String str, String str2, Continuation continuation) {
        if (hicDZW.dUI84().isEmpty()) {
            return Unit.INSTANCE;
        }
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new RFQ3AA8(hicDZW, context, str, str2, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public static final void rJCQt16(Context context, h7sblt.RFQ3AA8 rfq3aa8, String str, String str2) {
        String str3 = str + rfq3aa8.eszJ2B0a() + str2;
        try {
            Typeface typefaceCreateFromAsset = Typeface.createFromAsset(context.getAssets(), str3);
            try {
                Intrinsics.checkNotNull(typefaceCreateFromAsset);
                String strELbhX59K = rfq3aa8.eLbhX59K();
                Intrinsics.checkNotNullExpressionValue(strELbhX59K, "getStyle(...)");
                rfq3aa8.ivfTYNl(oyaOvpOs(typefaceCreateFromAsset, strELbhX59K));
            } catch (Exception e10) {
                j05nfv3.XbU7b.aXYSYCVY("Failed to create " + rfq3aa8.eszJ2B0a() + " typeface with style=" + rfq3aa8.eLbhX59K() + "!", e10);
            }
        } catch (Exception e11) {
            j05nfv3.XbU7b.aXYSYCVY("Failed to find typeface in assets with path " + str3 + ".", e11);
        }
    }

    public static final String rjljd6i(String str) {
        if (StringsKt.isBlank(str) || StringsKt.startsWith$default(str, ".", false, 2, (Object) null)) {
            return str;
        }
        return "." + str;
    }

    public static final Bv3FS rtsRj(FjjWA4N fjjWA4N) {
        return (Bv3FS) fjjWA4N.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00ab A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object uTIfLNK0(Context context, VVpVRy vVpVRy, String str, String str2, String str3, String str4, Continuation continuation) throws Throwable {
        N1vNRFSd n1vNRFSd;
        String str5;
        Context context2;
        com.airbnb.lottie.HicDZW hicDZW;
        String str6;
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
        Object objOZ7qYn = n1vNRFSd.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = n1vNRFSd.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objOZ7qYn);
            ZTkvew3 zTkvew3UYRSwDm = uYRSwDm(context, vVpVRy, str4, false);
            if (zTkvew3UYRSwDm == null) {
                throw new IllegalArgumentException(("Unable to create parsing task for " + vVpVRy + ".").toString());
            }
            n1vNRFSd.L$0 = context;
            n1vNRFSd.L$1 = str;
            n1vNRFSd.L$2 = str2;
            n1vNRFSd.L$3 = str3;
            n1vNRFSd.label = 1;
            objOZ7qYn = oZ7qYn(zTkvew3UYRSwDm, n1vNRFSd);
            if (objOZ7qYn != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i11 == 1) {
            str3 = (String) n1vNRFSd.L$3;
            str2 = (String) n1vNRFSd.L$2;
            str = (String) n1vNRFSd.L$1;
            context = (Context) n1vNRFSd.L$0;
            ResultKt.throwOnFailure(objOZ7qYn);
        } else {
            if (i11 != 2) {
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                com.airbnb.lottie.HicDZW hicDZW2 = (com.airbnb.lottie.HicDZW) n1vNRFSd.L$0;
                ResultKt.throwOnFailure(objOZ7qYn);
                return hicDZW2;
            }
            hicDZW = (com.airbnb.lottie.HicDZW) n1vNRFSd.L$3;
            str6 = (String) n1vNRFSd.L$2;
            str5 = (String) n1vNRFSd.L$1;
            context2 = (Context) n1vNRFSd.L$0;
            ResultKt.throwOnFailure(objOZ7qYn);
        }
        n1vNRFSd.L$0 = hicDZW;
        n1vNRFSd.L$1 = null;
        n1vNRFSd.L$2 = null;
        n1vNRFSd.L$3 = null;
        n1vNRFSd.label = 3;
        if (qLLw0g(context2, hicDZW, str5, str6, n1vNRFSd) != coroutine_suspended) {
            return coroutine_suspended;
        }
        return hicDZW;
        com.airbnb.lottie.HicDZW hicDZW3 = (com.airbnb.lottie.HicDZW) objOZ7qYn;
        n1vNRFSd.L$0 = context;
        n1vNRFSd.L$1 = str2;
        n1vNRFSd.L$2 = str3;
        n1vNRFSd.L$3 = hicDZW3;
        n1vNRFSd.label = 2;
        if (q1ORKN(context, hicDZW3, str, n1vNRFSd) != coroutine_suspended) {
            str5 = str2;
            context2 = context;
            hicDZW = hicDZW3;
            str6 = str3;
            n1vNRFSd.L$0 = hicDZW;
            n1vNRFSd.L$1 = null;
            n1vNRFSd.L$2 = null;
            n1vNRFSd.L$3 = null;
            n1vNRFSd.label = 3;
            if (qLLw0g(context2, hicDZW, str5, str6, n1vNRFSd) != coroutine_suspended) {
                return hicDZW;
            }
        }
        return coroutine_suspended;
    }

    public static final void yxejkub(QLaNltKD qLaNltKD) {
        if (qLaNltKD.aXYSYCVY() != null) {
            return;
        }
        String strELbhX59K = qLaNltKD.eLbhX59K();
        Intrinsics.checkNotNull(strELbhX59K);
        if (!StringsKt.startsWith$default(strELbhX59K, "data:", false, 2, (Object) null) || StringsKt.indexOf$default((CharSequence) strELbhX59K, "base64,", 0, false, 6, (Object) null) <= 0) {
            return;
        }
        try {
            String strSubstring = strELbhX59K.substring(StringsKt.indexOf$default((CharSequence) strELbhX59K, ',', 0, false, 6, (Object) null) + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            byte[] bArrDecode = Base64.decode(strSubstring, 0);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inScaled = true;
            options.inDensity = Constants.ACTION_NB_PREVIOUS_BTN_CLICKED;
            qLaNltKD.dUI84(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options));
        } catch (IllegalArgumentException e10) {
            j05nfv3.XbU7b.zDWsfFRp("data URL did not have correct base64 format.", e10);
        }
    }

    public static final String zPJpxWz(String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        if (StringsKt.endsWith$default((CharSequence) str, '/', false, 2, (Object) null)) {
            return str;
        }
        return str + "/";
    }

    public static final ZTkvew3 uYRSwDm(Context context, VVpVRy vVpVRy, String str, boolean z10) {
        boolean z11 = vVpVRy instanceof VVpVRy.RFQ3AA8;
        String str2 = YXAkFhvmrjl.xKCgGJrfM;
        if (z11) {
            return Intrinsics.areEqual(str, str2) ? AXWzg4r.nyeBEo(context, ((VVpVRy.RFQ3AA8) vVpVRy).osx7Pl0E()) : AXWzg4r.wtGiK9b(context, ((VVpVRy.RFQ3AA8) vVpVRy).osx7Pl0E(), str);
        }
        if (vVpVRy instanceof VVpVRy.LNd998w) {
            return Intrinsics.areEqual(str, str2) ? AXWzg4r.fk0tr(context, ((VVpVRy.LNd998w) vVpVRy).osx7Pl0E()) : AXWzg4r.z3luKc(context, ((VVpVRy.LNd998w) vVpVRy).osx7Pl0E(), str);
        }
        if (vVpVRy instanceof VVpVRy.MY3jR) {
            return Intrinsics.areEqual(str, str2) ? AXWzg4r.uYRSwDm(context, ((VVpVRy.MY3jR) vVpVRy).osx7Pl0E()) : AXWzg4r.yxejkub(context, ((VVpVRy.MY3jR) vVpVRy).osx7Pl0E(), str);
        }
        if (!(vVpVRy instanceof VVpVRy.AAnYcst)) {
            throw new NoWhenBranchMatchedException();
        }
        if (Intrinsics.areEqual(str, str2)) {
            str = String.valueOf(((VVpVRy.AAnYcst) vVpVRy).osx7Pl0E().hashCode());
        }
        return AXWzg4r.mK94T(((VVpVRy.AAnYcst) vVpVRy).osx7Pl0E(), str);
    }
}
