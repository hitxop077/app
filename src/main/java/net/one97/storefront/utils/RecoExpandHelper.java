package net.one97.storefront.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.paytmbank.walletnew.utilitycommon.HawkEyeUtils;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0080@¢\u0006\u0004\b\n\u0010\u000bJ \u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0003H\u0082@¢\u0006\u0002\u0010\u000eJ(\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0080@¢\u0006\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lnet/one97/storefront/utils/RecoExpandHelper;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getBlurImage", "Landroid/graphics/Bitmap;", "blurFileName", "", "getBlurImage$storefront_release", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBitmapFromFile", HawkEyeUtils.FILE_NAME, "(Ljava/lang/String;Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFilteredItemsForReco", "Ljava/util/ArrayList;", "Lnet/one97/storefront/modal/sfcommon/Item;", "Lkotlin/collections/ArrayList;", "recoView", "Lnet/one97/storefront/modal/sfcommon/View;", "getFilteredItemsForReco$storefront_release", "(Lnet/one97/storefront/modal/sfcommon/View;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecoExpandHelper {
    public static final int $stable = 8;
    private final Context context;

    /* JADX INFO: renamed from: net.one97.storefront.utils.RecoExpandHelper$getBitmapFromFile$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "Landroid/graphics/Bitmap;", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Landroid/graphics/Bitmap;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.utils.RecoExpandHelper$getBitmapFromFile$2", f = "RecoExpandHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Bitmap>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $fileName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Context context, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$fileName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$context, this.$fileName, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0033  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            FileInputStream fileInputStreamOpenFileInput;
            Throwable th2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                fileInputStreamOpenFileInput = this.$context.openFileInput(this.$fileName);
                try {
                    try {
                        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(fileInputStreamOpenFileInput);
                        if (fileInputStreamOpenFileInput != null) {
                            fileInputStreamOpenFileInput.close();
                        }
                        return bitmapDecodeStream;
                    } catch (Throwable th3) {
                        th2 = th3;
                        if (fileInputStreamOpenFileInput != null) {
                            fileInputStreamOpenFileInput.close();
                        }
                        throw th2;
                    }
                } catch (FileNotFoundException e10) {
                    e = e10;
                    LogUtils.printStackTrace(e);
                    if (fileInputStreamOpenFileInput != null) {
                        fileInputStreamOpenFileInput.close();
                    }
                    return null;
                }
            } catch (FileNotFoundException e11) {
                e = e11;
                fileInputStreamOpenFileInput = null;
            } catch (Throwable th4) {
                fileInputStreamOpenFileInput = null;
                th2 = th4;
                if (fileInputStreamOpenFileInput != null) {
                    fileInputStreamOpenFileInput.close();
                }
                throw th2;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Bitmap> continuation) {
            return ((AnonymousClass2) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public RecoExpandHelper(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getBitmapFromFile(String str, Context context, Continuation<? super Bitmap> continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.aXYSYCVY(), new AnonymousClass2(context, str, null), continuation);
    }

    public final Object getBlurImage$storefront_release(String str, Continuation<? super Bitmap> continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.eszJ2B0a(), new RecoExpandHelper$getBlurImage$2(this, str, null), continuation);
    }

    public final Object getFilteredItemsForReco$storefront_release(View view, Continuation<? super ArrayList<Item>> continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.eszJ2B0a(), new RecoExpandHelper$getFilteredItemsForReco$2(view, null), continuation);
    }
}
