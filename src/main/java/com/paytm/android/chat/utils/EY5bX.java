package com.paytm.android.chat.utils;

import android.content.Context;
import android.graphics.Bitmap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class EY5bX {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements B7.RFQ3AA8 {
        public final /* synthetic */ Continuation eszJ2B0a;

        public MY3jR(Continuation continuation) {
            this.eszJ2B0a = continuation;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Bitmap bitmap, B7.LNd998w lNd998w) {
            Continuation continuation = this.eszJ2B0a;
            try {
                Result.Companion companion = Result.INSTANCE;
                if (bitmap != null) {
                    continuation.resumeWith(Result.m429constructorimpl(bitmap));
                } else {
                    continuation.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(new IllegalStateException("Can't load image"))));
                }
                Result.m429constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            Continuation continuation = this.eszJ2B0a;
            try {
                Result.Companion companion = Result.INSTANCE;
                if (exc == null) {
                    exc = new Exception("Error occurred");
                }
                continuation.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(exc)));
                Result.m429constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
        }
    }

    public static final Object eszJ2B0a(String str, Context context, Function1 function1, Continuation continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRAXYSYCVY = com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context).aXYSYCVY();
        function1.invoke(c1237MY3jRAXYSYCVY);
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jRAXYSYCVY, str, null, 2, null).gbFHS2(null, new MY3jR(safeContinuation));
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
