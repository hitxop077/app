package net.one97.storefront.utils;

import android.content.Context;
import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "Landroid/graphics/Bitmap;", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Landroid/graphics/Bitmap;"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "net.one97.storefront.utils.RecoExpandHelper$getBlurImage$2", f = "RecoExpandHelper.kt", i = {}, l = {16}, m = "invokeSuspend", n = {}, s = {})
public final class RecoExpandHelper$getBlurImage$2 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Bitmap>, Object> {
    final /* synthetic */ String $blurFileName;
    int label;
    final /* synthetic */ RecoExpandHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecoExpandHelper$getBlurImage$2(RecoExpandHelper recoExpandHelper, String str, Continuation<? super RecoExpandHelper$getBlurImage$2> continuation) {
        super(2, continuation);
        this.this$0 = recoExpandHelper;
        this.$blurFileName = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecoExpandHelper$getBlurImage$2(this.this$0, this.$blurFileName, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            RecoExpandHelper recoExpandHelper = this.this$0;
            String str = this.$blurFileName;
            Context context = recoExpandHelper.context;
            this.label = 1;
            obj = recoExpandHelper.getBitmapFromFile(str, context, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap == null) {
            return null;
        }
        return BlurBuilder.INSTANCE.blur(this.this$0.context, bitmap);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Bitmap> continuation) {
        return ((RecoExpandHelper$getBlurImage$2) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
