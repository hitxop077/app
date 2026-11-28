package net.one97.paytm.passbook.utility;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.lifecycle.ROakya;
import com.airbnb.lottie.LottieAnimationView;
import com.paytm.network.model.NetworkCustomError;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class UvR31Td {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Function0<Unit> $block;
        final /* synthetic */ long $durationInMillis;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(long j10, Function0<Unit> function0, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$durationInMillis = j10;
            this.$block = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$durationInMillis, this.$block, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                long j10 = this.$durationInMillis;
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
            this.$block.invoke();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static /* synthetic */ IDClkQ0 aXYSYCVY(View view, long j10, kotlinx.coroutines.UjGBKKw ujGBKKw, Function0 function0, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            ujGBKKw = kotlinx.coroutines.Q5YIo.eLbhX59K();
        }
        return eszJ2B0a(view, j10, ujGBKKw, function0);
    }

    public static final int dUI84(Context context, int i10) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i10, typedValue, true);
        return typedValue.data;
    }

    public static final void eLbhX59K(LottieAnimationView lottieAnimationView, boolean z10) {
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<this>");
        if (z10) {
            lottieAnimationView.setVisibility(0);
            RFQ3AA8.eszJ2B0a.eszJ2B0a(lottieAnimationView);
        } else {
            lottieAnimationView.setVisibility(8);
            RFQ3AA8.eszJ2B0a.eLbhX59K(lottieAnimationView);
        }
    }

    public static final IDClkQ0 eszJ2B0a(View view, long j10, kotlinx.coroutines.UjGBKKw dispatcher, Function0 block) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(block, "block");
        androidx.lifecycle.RkdvoZ rkdvoZEszJ2B0a = ROakya.eszJ2B0a(view);
        if (rkdvoZEszJ2B0a != null) {
            return kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.H8UuVVi.eszJ2B0a(rkdvoZEszJ2B0a.getLifecycle()), dispatcher, null, new MY3jR(j10, block, null), 2, null);
        }
        return null;
    }

    public static final Bitmap ivfTYNl(Context context, Bitmap resource, int i10) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(resource, "resource");
        View viewInflate = LayoutInflater.from(context).inflate(net.one97.paytm.passbook.VI3TfJlk.imageview_whitebg, (ViewGroup) null);
        ImageView imageView = viewInflate instanceof ImageView ? (ImageView) viewInflate : null;
        if (imageView == null) {
            return null;
        }
        imageView.setImageBitmap(resource);
        imageView.setDrawingCacheEnabled(true);
        imageView.layout(0, 0, i10, i10);
        imageView.buildDrawingCache(true);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(imageView.getDrawingCache());
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        imageView.setDrawingCacheEnabled(false);
        return bitmapCreateBitmap;
    }

    public static final int oZ7qYn(Context context, int i10) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i10, typedValue, true);
        return typedValue.resourceId;
    }

    public static final boolean osx7Pl0E(NetworkCustomError networkCustomError) {
        Intrinsics.checkNotNullParameter(networkCustomError, "<this>");
        return networkCustomError.getStatusCode() == 410 || networkCustomError.getStatusCode() == 401 || networkCustomError.getStatusCode() == 403;
    }

    public static final int rjljd6i(Context context, int i10) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i10, typedValue, true);
        return typedValue.resourceId;
    }

    public static final String zDWsfFRp(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (str == null || str.length() == 0) {
            return str;
        }
        if (!net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getBooleanFromGTM("isMaskedAcNoEnabledOnUpiPassbook", false)) {
            return String.valueOf(str);
        }
        return context.getString(net.one97.paytm.passbook.Gyx10a.passbook_masked_ac_prefix_upi) + (str != null ? StringsKt.takeLast(str, 4) : null);
    }
}
