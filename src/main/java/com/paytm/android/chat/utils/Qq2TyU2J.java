package com.paytm.android.chat.utils;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.compose.runtime.IGmZk;
import androidx.compose.ui.graphics.YcaGN;
import androidx.compose.ui.graphics.ZwLPSrZ;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class Qq2TyU2J extends SuspendLambda implements Function2 {
    final /* synthetic */ Function1<com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR, Unit> $builder;
    final /* synthetic */ Context $context;
    final /* synthetic */ String $imageUrl;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public Qq2TyU2J(String str, Context context, Function1<? super com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR, Unit> function1, Continuation<? super Qq2TyU2J> continuation) {
        super(2, continuation);
        this.$imageUrl = str;
        this.$context = context;
        this.$builder = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Qq2TyU2J qq2TyU2J = new Qq2TyU2J(this.$imageUrl, this.$context, this.$builder, continuation);
        qq2TyU2J.L$0 = obj;
        return qq2TyU2J;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(IGmZk iGmZk, Continuation<? super Unit> continuation) {
        return ((Qq2TyU2J) create(iGmZk, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IGmZk iGmZk;
        Throwable th2;
        Object objM429constructorimpl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            IGmZk iGmZk2 = (IGmZk) this.L$0;
            String str = this.$imageUrl;
            Context context = this.$context;
            Function1<com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR, Unit> function1 = this.$builder;
            try {
                Result.Companion companion = Result.INSTANCE;
                this.L$0 = iGmZk2;
                this.label = 1;
                Object objEszJ2B0a = EY5bX.eszJ2B0a(str, context, function1, this);
                if (objEszJ2B0a == coroutine_suspended) {
                    return coroutine_suspended;
                }
                iGmZk = iGmZk2;
                obj = objEszJ2B0a;
            } catch (Throwable th3) {
                iGmZk = iGmZk2;
                th2 = th3;
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            iGmZk = (IGmZk) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Throwable th4) {
                th2 = th4;
                Result.Companion companion3 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
        }
        objM429constructorimpl = Result.m429constructorimpl(YcaGN.eLbhX59K((Bitmap) obj));
        if (Result.m436isSuccessimpl(objM429constructorimpl)) {
            iGmZk.setValue((ZwLPSrZ) objM429constructorimpl);
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (thM432exceptionOrNullimpl != null) {
            thM432exceptionOrNullimpl.printStackTrace();
        }
        return Unit.INSTANCE;
    }
}
