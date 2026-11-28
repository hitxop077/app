package net.one97.paytm.postpaymentsdk.share.util;

import Sk.GU39Hcg;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.StatFs;
import android.view.View;
import android.widget.ScrollView;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.HicDZW;
import kotlinx.coroutines.MNBnd;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import net.one97.paytm.postpaymentsdk.util.O5Z56VT6;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RFQ3AA8.this.zPJpxWz(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ View $view;
        final /* synthetic */ int $visibility;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(View view, int i10, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$view = view;
            this.$visibility = i10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new LNd998w(this.$view, this.$visibility, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$view.setVisibility(this.$visibility);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RFQ3AA8.this.rjljd6i(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RFQ3AA8.this.uYRSwDm(null, 0, null, this);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.postpaymentsdk.share.util.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1899RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C1899RFQ3AA8(Continuation<? super C1899RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RFQ3AA8.this.uTIfLNK0(null, 0, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ View $view;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(View view, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$view = view;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new W7Cnq5(this.$view, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Toast.makeText(this.$view.getContext(), this.$view.getContext().getString(GU39Hcg.upi_insufficient_storage_available), 0).show();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ Bitmap.CompressFormat $format;
        final /* synthetic */ View $view;
        final /* synthetic */ int $visibility;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(View view, int i10, Bitmap.CompressFormat compressFormat, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$view = view;
            this.$visibility = i10;
            this.$format = compressFormat;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new XbU7b(this.$view, this.$visibility, this.$format, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:36:0x009c, code lost:
        
            if (r13 == r0) goto L42;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) throws java.io.IOException {
            /*
                r12 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r12.label
                r2 = 0
                r3 = 4
                r4 = 3
                r5 = 2
                r6 = 1
                if (r1 == 0) goto L31
                if (r1 == r6) goto L2d
                if (r1 == r5) goto L29
                if (r1 == r4) goto L23
                if (r1 != r3) goto L1b
                kotlin.ResultKt.throwOnFailure(r13)
                r11 = r12
                goto Lae
            L1b:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r0)
                throw r13
            L23:
                kotlin.ResultKt.throwOnFailure(r13)
                r11 = r12
                goto L9f
            L29:
                kotlin.ResultKt.throwOnFailure(r13)
                goto L68
            L2d:
                kotlin.ResultKt.throwOnFailure(r13)
                goto L48
            L31:
                kotlin.ResultKt.throwOnFailure(r13)
                android.view.View r13 = r12.$view
                boolean r1 = r13 instanceof android.widget.ScrollView
                if (r1 == 0) goto L4c
                net.one97.paytm.postpaymentsdk.share.util.RFQ3AA8 r1 = net.one97.paytm.postpaymentsdk.share.util.RFQ3AA8.eszJ2B0a
                android.widget.ScrollView r13 = (android.widget.ScrollView) r13
                r12.label = r6
                java.lang.Object r13 = net.one97.paytm.postpaymentsdk.share.util.RFQ3AA8.eLbhX59K(r1, r13, r12)
                if (r13 != r0) goto L48
            L46:
                r11 = r12
                goto Lad
            L48:
                android.graphics.Bitmap r13 = (android.graphics.Bitmap) r13
            L4a:
                r9 = r13
                goto L6b
            L4c:
                int r13 = r13.getHeight()
                if (r13 > 0) goto L5b
                net.one97.paytm.postpaymentsdk.util.O5Z56VT6 r13 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a
                android.view.View r1 = r12.$view
                android.graphics.Bitmap r13 = r13.oFBLnx7(r1)
                goto L4a
            L5b:
                net.one97.paytm.postpaymentsdk.share.util.RFQ3AA8 r13 = net.one97.paytm.postpaymentsdk.share.util.RFQ3AA8.eszJ2B0a
                android.view.View r1 = r12.$view
                r12.label = r5
                java.lang.Object r13 = net.one97.paytm.postpaymentsdk.share.util.RFQ3AA8.aXYSYCVY(r13, r1, r12)
                if (r13 != r0) goto L68
                goto L46
            L68:
                android.graphics.Bitmap r13 = (android.graphics.Bitmap) r13
                goto L4a
            L6b:
                if (r9 != 0) goto L6e
                return r2
            L6e:
                android.view.View r13 = r12.$view
                android.content.Context r13 = r13.getContext()
                android.content.Context r8 = r13.getApplicationContext()
                net.one97.paytm.postpaymentsdk.share.util.RFQ3AA8 r5 = net.one97.paytm.postpaymentsdk.share.util.RFQ3AA8.eszJ2B0a
                kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
                boolean r13 = net.one97.paytm.postpaymentsdk.share.util.RFQ3AA8.zDWsfFRp(r5, r8)
                if (r13 != 0) goto L86
                net.one97.paytm.postpaymentsdk.share.util.RFQ3AA8.eszJ2B0a(r5, r8)
            L86:
                boolean r13 = net.one97.paytm.postpaymentsdk.share.util.RFQ3AA8.zDWsfFRp(r5, r8)
                if (r13 == 0) goto La2
                r9.getByteCount()
                android.view.View r6 = r12.$view
                int r7 = r12.$visibility
                android.graphics.Bitmap$CompressFormat r10 = r12.$format
                r12.label = r4
                r11 = r12
                java.lang.Object r13 = net.one97.paytm.postpaymentsdk.share.util.RFQ3AA8.ivfTYNl(r5, r6, r7, r8, r9, r10, r11)
                if (r13 != r0) goto L9f
                goto Lad
            L9f:
                kotlin.Pair r13 = (kotlin.Pair) r13
                return r13
            La2:
                r11 = r12
                android.view.View r13 = r11.$view
                r11.label = r3
                java.lang.Object r13 = net.one97.paytm.postpaymentsdk.share.util.RFQ3AA8.osx7Pl0E(r5, r13, r12)
                if (r13 != r0) goto Lae
            Lad:
                return r0
            Lae:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.postpaymentsdk.share.util.RFQ3AA8.XbU7b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Pair<? extends Uri, ? extends Uri>> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static /* synthetic */ Object yxejkub(RFQ3AA8 rfq3aa8, View view, int i10, Bitmap.CompressFormat compressFormat, Continuation continuation, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            compressFormat = Bitmap.CompressFormat.PNG;
        }
        return rfq3aa8.uYRSwDm(view, i10, compressFormat, continuation);
    }

    public final boolean dUI84(Context context) {
        File file = new File(context.getDir("upi", 0).getAbsolutePath());
        if (file.isDirectory()) {
            Iterator it2 = ArrayIteratorKt.iterator(file.listFiles());
            while (it2.hasNext()) {
                File file2 = (File) it2.next();
                Intrinsics.checkNotNull(file2);
                FilesKt.deleteRecursively(file2);
            }
        }
        return file.delete();
    }

    public final Object mTWLV(View view, Continuation continuation) {
        Object objDUI84 = HicDZW.dUI84(Q5YIo.eLbhX59K(), new W7Cnq5(view, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public final void oZ7qYn(Uri uri) {
        if (uri != null) {
            File file = new File(uri.toString());
            if (file.exists()) {
                file.delete();
            }
        }
    }

    public final boolean q1ORKN(Context context) {
        File file = new File(context.getDir("upi", 0).getAbsolutePath());
        if (!file.exists()) {
            file.mkdir();
        }
        if (file.exists() && file.isDirectory()) {
            StatFs statFs = new StatFs(file.getAbsolutePath());
            if ((statFs.getBlockSizeLong() * statFs.getBlockCountLong()) / ((long) 1048576) > 0.1d) {
                return true;
            }
        }
        return false;
    }

    public final boolean qLLw0g(long j10) {
        Runtime runtime = Runtime.getRuntime();
        return runtime.maxMemory() - (runtime.totalMemory() - runtime.freeMemory()) >= j10;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object rjljd6i(View view, Continuation continuation) {
        MY3jR mY3jR;
        if (continuation instanceof MY3jR) {
            mY3jR = (MY3jR) continuation;
            int i10 = mY3jR.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mY3jR.label = i10 - Integer.MIN_VALUE;
            } else {
                mY3jR = new MY3jR(continuation);
            }
        } else {
            mY3jR = new MY3jR(continuation);
        }
        Object obj = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (qLLw0g(((long) (view.getWidth() * view.getHeight())) * 4)) {
            return O5Z56VT6.eszJ2B0a.yFlnvGrD(view);
        }
        mY3jR.label = 1;
        if (mTWLV(view, mY3jR) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object uTIfLNK0(View view, int i10, Context context, Bitmap bitmap, Bitmap.CompressFormat compressFormat, Continuation continuation) throws IOException {
        C1899RFQ3AA8 c1899rfq3aa8;
        File file;
        if (continuation instanceof C1899RFQ3AA8) {
            c1899rfq3aa8 = (C1899RFQ3AA8) continuation;
            int i11 = c1899rfq3aa8.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c1899rfq3aa8.label = i11 - Integer.MIN_VALUE;
            } else {
                c1899rfq3aa8 = new C1899RFQ3AA8(continuation);
            }
        } else {
            c1899rfq3aa8 = new C1899RFQ3AA8(continuation);
        }
        Object obj = c1899rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = c1899rfq3aa8.label;
        if (i12 == 0) {
            ResultKt.throwOnFailure(obj);
            String str = "Title - " + System.currentTimeMillis();
            File file2 = new File(context.getDir("upi", 0).getAbsolutePath() + "/" + str + ".jpeg");
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            bitmap.compress(compressFormat, 50, fileOutputStream);
            fileOutputStream.close();
            bitmap.recycle();
            MNBnd mNBndELbhX59K = Q5YIo.eLbhX59K();
            LNd998w lNd998w = new LNd998w(view, i10, null);
            c1899rfq3aa8.L$0 = context;
            c1899rfq3aa8.L$1 = file2;
            c1899rfq3aa8.label = 1;
            if (HicDZW.dUI84(mNBndELbhX59K, lNd998w, c1899rfq3aa8) == coroutine_suspended) {
                return coroutine_suspended;
            }
            file = file2;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            file = (File) c1899rfq3aa8.L$1;
            context = (Context) c1899rfq3aa8.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return new Pair(FileProvider.oZ7qYn(context.getApplicationContext(), context.getApplicationContext().getPackageName() + ".provider", file), Uri.parse(file.getAbsolutePath()));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object uYRSwDm(View view, int i10, Bitmap.CompressFormat compressFormat, Continuation continuation) throws wndzh.MY3jR {
        N1vNRFSd n1vNRFSd;
        View view2 = view;
        if (continuation instanceof N1vNRFSd) {
            n1vNRFSd = (N1vNRFSd) continuation;
            int i11 = n1vNRFSd.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                n1vNRFSd.label = i11 - Integer.MIN_VALUE;
            } else {
                n1vNRFSd = new N1vNRFSd(continuation);
            }
        } else {
            n1vNRFSd = new N1vNRFSd(continuation);
        }
        Object objDUI84 = n1vNRFSd.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = n1vNRFSd.label;
        try {
            if (i12 == 0) {
                ResultKt.throwOnFailure(objDUI84);
                UjGBKKw ujGBKKwAXYSYCVY = Q5YIo.aXYSYCVY();
                XbU7b xbU7b = new XbU7b(view2, i10, compressFormat, null);
                n1vNRFSd.L$0 = view2;
                n1vNRFSd.label = 1;
                objDUI84 = HicDZW.dUI84(ujGBKKwAXYSYCVY, xbU7b, n1vNRFSd);
                if (objDUI84 == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                view2 = (View) n1vNRFSd.L$0;
                ResultKt.throwOnFailure(objDUI84);
            }
            return (Pair) objDUI84;
        } catch (Exception e10) {
            e10.getMessage();
            p236hl.MY3jR.eszJ2B0a.eLbhX59K(e10);
            net.one97.paytm.postpaymentsdk.util.RFQ3AA8 rfq3aa8 = net.one97.paytm.postpaymentsdk.util.RFQ3AA8.eszJ2B0a;
            Context context = view2 != null ? view2.getContext() : null;
            net.one97.paytm.postpaymentsdk.util.RFQ3AA8.zDWsfFRp(rfq3aa8, context, PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_FRAGMENT, "saveBitmapInInternalStorage() Exception = " + e10.getMessage(), null, null, null, 48, null);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zPJpxWz(ScrollView scrollView, Continuation continuation) {
        AAnYcst aAnYcst;
        if (continuation instanceof AAnYcst) {
            aAnYcst = (AAnYcst) continuation;
            int i10 = aAnYcst.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aAnYcst.label = i10 - Integer.MIN_VALUE;
            } else {
                aAnYcst = new AAnYcst(continuation);
            }
        } else {
            aAnYcst = new AAnYcst(continuation);
        }
        Object obj = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst.label;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (qLLw0g(((long) (scrollView.getChildAt(0).getWidth() * scrollView.getChildAt(0).getHeight())) * 4)) {
            return O5Z56VT6.eszJ2B0a.eeGvX4e(scrollView);
        }
        aAnYcst.label = 1;
        if (mTWLV(scrollView, aAnYcst) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return null;
    }
}
