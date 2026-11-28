package com.paytm.notification.carousel;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.work.WorkerParameters;
import androidx.work.XR9Xco;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.paicommon.JmXmcSi;
import com.paytm.taskpilot.Task;
import com.paytm.utility.imagelib.VVpVRy;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Future;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.HicDZW;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRAppUtility;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ(\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/paytm/notification/carousel/PaytmCarouselPrefetchWorker;", "Lcom/paytm/taskpilot/Task;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/XR9Xco$MY3jR;", "doTask", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "onTimeout", "()V", "", "url", "", "notificationId", "index", "", "wtGiK9b", "(Ljava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "imageIndex", "Ljava/io/File;", "jdF33N", "(II)Ljava/io/File;", "eszJ2B0a", "Landroid/content/Context;", "aXYSYCVY", "MY3jR", "paytmnotification_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmCarouselPrefetchWorker extends Task {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public final Context appContext;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        Object L$0;
        Object L$1;
        boolean Z$0;
        boolean Z$1;
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaytmCarouselPrefetchWorker.this.new AAnYcst(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:37:0x00c0 A[Catch: Exception -> 0x002d, TryCatch #0 {Exception -> 0x002d, blocks: (B:7:0x0026, B:55:0x013d, B:57:0x0145, B:58:0x0147, B:52:0x0120, B:59:0x0149, B:62:0x014e, B:63:0x015a, B:14:0x004c, B:40:0x00de, B:47:0x00f8, B:49:0x00fe, B:44:0x00ee, B:37:0x00c0, B:17:0x0056, B:19:0x0088, B:23:0x008f, B:25:0x0095, B:35:0x00b6, B:28:0x009f, B:30:0x00a5, B:32:0x00ab, B:34:0x00b1, B:65:0x0160), top: B:69:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:39:0x00dc  */
        /* JADX WARN: Code duplicated, block: B:40:0x00de A[Catch: Exception -> 0x002d, PHI: r2 r7 r8 r9 r10 r11 r12 r13 r14
  0x00de: PHI (r2v8 int) = (r2v5 int), (r2v15 int) binds: [B:38:0x00da, B:15:0x004f] A[DONT_GENERATE, DONT_INLINE]
  0x00de: PHI (r7v11 int) = (r7v5 int), (r7v17 int) binds: [B:38:0x00da, B:15:0x004f] A[DONT_GENERATE, DONT_INLINE]
  0x00de: PHI (r8v10 int) = (r8v5 int), (r8v14 int) binds: [B:38:0x00da, B:15:0x004f] A[DONT_GENERATE, DONT_INLINE]
  0x00de: PHI (r9v8 boolean) = (r9v4 boolean), (r9v12 boolean) binds: [B:38:0x00da, B:15:0x004f] A[DONT_GENERATE, DONT_INLINE]
  0x00de: PHI (r10v10 boolean) = (r10v6 boolean), (r10v15 boolean) binds: [B:38:0x00da, B:15:0x004f] A[DONT_GENERATE, DONT_INLINE]
  0x00de: PHI (r11v9 int) = (r11v5 int), (r11v14 int) binds: [B:38:0x00da, B:15:0x004f] A[DONT_GENERATE, DONT_INLINE]
  0x00de: PHI (r12v5 com.paytm.notification.models.PushMessage) = (r12v2 com.paytm.notification.models.PushMessage), (r12v12 com.paytm.notification.models.PushMessage) binds: [B:38:0x00da, B:15:0x004f] A[DONT_GENERATE, DONT_INLINE]
  0x00de: PHI (r13v4 java.lang.String[]) = (r13v1 java.lang.String[]), (r13v8 java.lang.String[]) binds: [B:38:0x00da, B:15:0x004f] A[DONT_GENERATE, DONT_INLINE]
  0x00de: PHI (r14v3 java.lang.Object) = (r14v1 java.lang.Object), (r14v6 java.lang.Object) binds: [B:38:0x00da, B:15:0x004f] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x002d, blocks: (B:7:0x0026, B:55:0x013d, B:57:0x0145, B:58:0x0147, B:52:0x0120, B:59:0x0149, B:62:0x014e, B:63:0x015a, B:14:0x004c, B:40:0x00de, B:47:0x00f8, B:49:0x00fe, B:44:0x00ee, B:37:0x00c0, B:17:0x0056, B:19:0x0088, B:23:0x008f, B:25:0x0095, B:35:0x00b6, B:28:0x009f, B:30:0x00a5, B:32:0x00ab, B:34:0x00b1, B:65:0x0160), top: B:69:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:42:0x00e6  */
        /* JADX WARN: Code duplicated, block: B:44:0x00ee A[Catch: Exception -> 0x002d, TryCatch #0 {Exception -> 0x002d, blocks: (B:7:0x0026, B:55:0x013d, B:57:0x0145, B:58:0x0147, B:52:0x0120, B:59:0x0149, B:62:0x014e, B:63:0x015a, B:14:0x004c, B:40:0x00de, B:47:0x00f8, B:49:0x00fe, B:44:0x00ee, B:37:0x00c0, B:17:0x0056, B:19:0x0088, B:23:0x008f, B:25:0x0095, B:35:0x00b6, B:28:0x009f, B:30:0x00a5, B:32:0x00ab, B:34:0x00b1, B:65:0x0160), top: B:69:0x000c }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00da -> B:40:0x00de). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x011e -> B:58:0x0147). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x013a -> B:55:0x013d). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instruction units count: 367
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.notification.carousel.PaytmCarouselPrefetchWorker.AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super XR9Xco.MY3jR> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(String str, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$url = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaytmCarouselPrefetchWorker.this.new LNd998w(this.$url, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Future futureXAepMXB = VVpVRy.MY3jR.C1237MY3jR.xAepMXB(VVpVRy.MY3jR.C1237MY3jR.jwHWK(VVpVRy.MY3jR.C1237MY3jR.oZuW0(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(PaytmCarouselPrefetchWorker.this.appContext), this.$url, null, 2, null).aXYSYCVY(), "notificationSDK", null, 2, null), 16, 0, null, 6, null), 0, 0, 3, null);
            if (futureXAepMXB != null) {
                return (Bitmap) futureXAepMXB.get();
            }
            return null;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Bitmap> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.notification.carousel.PaytmCarouselPrefetchWorker$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final File aXYSYCVY(Context context, int i10, int i11) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new File(context.getCacheDir(), "carousel_" + i10 + "_" + i11 + CJRAppUtility.IMAGE_FORMAT_WEBP);
        }

        public final boolean eszJ2B0a(Context context, int i10, int i11) {
            Intrinsics.checkNotNullParameter(context, "context");
            Iterable iterableUntil = RangesKt.until(0, i11);
            if ((iterableUntil instanceof Collection) && ((Collection) iterableUntil).isEmpty()) {
                return true;
            }
            Iterator it2 = iterableUntil.iterator();
            while (it2.hasNext()) {
                if (!PaytmCarouselPrefetchWorker.INSTANCE.aXYSYCVY(context, i10, ((IntIterator) it2).nextInt()).exists()) {
                    return false;
                }
            }
            return true;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PaytmCarouselPrefetchWorker.this.wtGiK9b(null, 0, 0, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmCarouselPrefetchWorker(Context appContext, WorkerParameters params) {
        super(appContext, params);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(params, "params");
        this.appContext = appContext;
    }

    @Override // com.paytm.taskpilot.Task
    public Object doTask(Continuation continuation) {
        return HicDZW.dUI84(JmXmcSi.eszJ2B0a.eLbhX59K(), new AAnYcst(null), continuation);
    }

    public final File jdF33N(int notificationId, int imageIndex) {
        return new File(this.appContext.getCacheDir(), "carousel_" + notificationId + "_" + imageIndex + CJRAppUtility.IMAGE_FORMAT_WEBP);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object wtGiK9b(String str, int i10, int i11, Continuation continuation) {
        RFQ3AA8 rfq3aa8;
        PaytmCarouselPrefetchWorker paytmCarouselPrefetchWorker;
        if (continuation instanceof RFQ3AA8) {
            rfq3aa8 = (RFQ3AA8) continuation;
            int i12 = rfq3aa8.label;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                rfq3aa8.label = i12 - Integer.MIN_VALUE;
            } else {
                rfq3aa8 = new RFQ3AA8(continuation);
            }
        } else {
            rfq3aa8 = new RFQ3AA8(continuation);
        }
        Object objDUI84 = rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i13 = rfq3aa8.label;
        boolean z10 = false;
        try {
            if (i13 == 0) {
                ResultKt.throwOnFailure(objDUI84);
                UjGBKKw ujGBKKwELbhX59K = JmXmcSi.eszJ2B0a.eLbhX59K();
                LNd998w lNd998w = new LNd998w(str, null);
                rfq3aa8.L$0 = this;
                rfq3aa8.I$0 = i10;
                rfq3aa8.I$1 = i11;
                rfq3aa8.label = 1;
                objDUI84 = HicDZW.dUI84(ujGBKKwELbhX59K, lNd998w, rfq3aa8);
                if (objDUI84 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                paytmCarouselPrefetchWorker = this;
            } else {
                if (i13 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i11 = rfq3aa8.I$1;
                i10 = rfq3aa8.I$0;
                paytmCarouselPrefetchWorker = (PaytmCarouselPrefetchWorker) rfq3aa8.L$0;
                ResultKt.throwOnFailure(objDUI84);
            }
            Bitmap bitmap = (Bitmap) objDUI84;
            if (bitmap == null) {
                return Boxing.boxBoolean(false);
            }
            File fileJdF33N = paytmCarouselPrefetchWorker.jdF33N(i10, i11);
            FileOutputStream fileOutputStream = new FileOutputStream(fileJdF33N);
            try {
                bitmap.compress(Bitmap.CompressFormat.WEBP, 85, fileOutputStream);
                CloseableKt.closeFinally(fileOutputStream, null);
                long length = fileJdF33N.length() / ((long) RedirectTrail.MAX_SERIALIZED_LEN);
                fileJdF33N.getAbsolutePath();
                z10 = true;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(fileOutputStream, th2);
                    throw th3;
                }
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
        return Boxing.boxBoolean(z10);
    }

    @Override // com.paytm.taskpilot.BaseTask
    public void onTimeout() {
    }
}
