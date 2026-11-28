package net.one97.paytm.phoenix.plugin;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ContextWrapper;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.view.PixelCopy;
import android.view.View;
import androidx.core.content.FileProvider;
import androidx.fragment.app.FragmentActivity;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.data.WebPdfModel;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Kzoay5 extends net.one97.paytm.phoenix.core.AAnYcst {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ H5Event $event;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(H5Event h5Event, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$event = h5Event;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Kzoay5.this.new AAnYcst(this.$event, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Kzoay5 kzoay5 = Kzoay5.this;
                H5Event h5Event = this.$event;
                this.label = 1;
                if (kzoay5.nyeBEo(h5Event, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class LNd998w extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Kzoay5.this.nyeBEo(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ FragmentActivity $activity;
        final /* synthetic */ H5Event $event;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(H5Event h5Event, FragmentActivity fragmentActivity, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$event = h5Event;
            this.$activity = fragmentActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Kzoay5.this.new MY3jR(this.$event, this.$activity, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Kzoay5.this.eImdmIyv(this.$event, this.$activity);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ H5Event $event;
        final /* synthetic */ File $imageFile;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(H5Event h5Event, File file, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$event = h5Event;
            this.$imageFile = file;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Kzoay5.this.new N1vNRFSd(this.$event, this.$imageFile, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Kzoay5.this.eTQUrp(this.$event, this.$imageFile);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class RFQ3AA8 implements xkbswm.AAnYcst.MY3jR {
        public final /* synthetic */ H5Event aXYSYCVY;
        public final /* synthetic */ Activity eLbhX59K;

        public RFQ3AA8(H5Event h5Event, Activity activity) {
            this.aXYSYCVY = h5Event;
            this.eLbhX59K = activity;
        }

        @Override // xkbswm.AAnYcst.MY3jR
        public void aXYSYCVY(Object obj) throws JSONException {
            if (obj == null) {
                net.one97.paytm.phoenix.core.AAnYcst.sendError$default(Kzoay5.this, this.aXYSYCVY, Fi.AAnYcst.UNKNOWN_ERROR, null, 4, null);
            } else {
                Kzoay5.this.sendErrorWithAdditionalMessage(this.aXYSYCVY, Fi.AAnYcst.UNKNOWN_ERROR, obj.toString());
            }
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("pdfViewer", "failure");
        }

        @Override // xkbswm.AAnYcst.MY3jR
        public void eszJ2B0a(String path) throws JSONException {
            Intrinsics.checkNotNullParameter(path, "path");
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("pdfViewer", "success: " + path);
            Kzoay5.this.c1pvtY(this.aXYSYCVY, this.eLbhX59K, path);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ H5Event $event;
        final /* synthetic */ View $v1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(View view, H5Event h5Event, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$v1 = view;
            this.$event = h5Event;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(Kzoay5 kzoay5, H5Event h5Event, Bitmap bitmap) throws JSONException, IOException {
            if (bitmap != null) {
                kzoay5.mK94T(h5Event, bitmap);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Kzoay5.this.new XbU7b(this.$v1, this.$event, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Kzoay5 kzoay5 = Kzoay5.this;
            View view = this.$v1;
            FragmentActivity containerActivity = kzoay5.getContainerActivity();
            Intrinsics.checkNotNull(containerActivity);
            final Kzoay5 kzoay6 = Kzoay5.this;
            final H5Event h5Event = this.$event;
            kzoay5.n84TFkA9(view, containerActivity, new Function1() { // from class: net.one97.paytm.phoenix.plugin.RVhqXS
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Kzoay5.XbU7b.invokeSuspend$lambda$0(kzoay6, h5Event, (Bitmap) obj2);
                }
            });
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public Kzoay5() {
        super("paytmShareScreenshot");
    }

    public static final void bsO5Vo(Function1 function1, Bitmap bitmap, int i10) {
        if (i10 == 0) {
            function1.invoke(bitmap);
        }
    }

    public final void c1pvtY(H5Event h5Event, Activity activity, String str) throws JSONException {
        H5Event h5Event2;
        File file = new File(str);
        Intent intent = new Intent("android.intent.action.SEND");
        Uri uriOZ7qYn = FileProvider.oZ7qYn(activity, activity.getPackageName() + ".provider", file);
        Intrinsics.checkNotNullExpressionValue(uriOZ7qYn, "getUriForFile(...)");
        intent.setType("application/pdf");
        intent.putExtra("android.intent.extra.STREAM", uriOZ7qYn);
        intent.setFlags(1);
        try {
            activity.startActivity(Intent.createChooser(intent, "Open File"));
            addDataInResult("uri", uriOZ7qYn);
            addDataInResult("success", Boolean.TRUE);
            h5Event2 = h5Event;
            try {
                net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event2, null, false, 6, null);
            } catch (ActivityNotFoundException e10) {
                e = e10;
                ActivityNotFoundException activityNotFoundException = e;
                Fi.AAnYcst aAnYcst = Fi.AAnYcst.UNKNOWN_ERROR;
                String string = activity.getResources().getString(net.one97.paytm.phoenix.XR9Xco.ph5_cannot_find_pdf_viewer);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                sendCustomErrorMessage(h5Event2, aAnYcst, string);
                activityNotFoundException.getMessage();
            }
        } catch (ActivityNotFoundException e11) {
            e = e11;
            h5Event2 = h5Event;
        }
    }

    public final void eImdmIyv(H5Event h5Event, Activity activity) {
        File externalFilesDir = activity.getExternalFilesDir(null);
        File absoluteFile = externalFilesDir != null ? externalFilesDir.getAbsoluteFile() : null;
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("pdfViewer", "path: " + absoluteFile);
        String str = "Paytm_" + System.currentTimeMillis() + ".pdf";
        if (absoluteFile != null) {
            WebPdfModel webPdfModel = new WebPdfModel(absoluteFile, str, new RFQ3AA8(h5Event, activity));
            net.one97.paytm.phoenix.domainLayer.MY3jR phoenixContainerMediator = getPhoenixContainerMediator();
            if (phoenixContainerMediator != null) {
                phoenixContainerMediator.fk0tr(webPdfModel);
            }
        }
    }

    public final void eTQUrp(H5Event h5Event, File file) throws JSONException {
        JSONObject params = h5Event.getParams();
        if (params == null) {
            params = new JSONObject();
        }
        String strOptString = params.optString("message");
        FragmentActivity containerActivity = getContainerActivity();
        Intrinsics.checkNotNull(containerActivity);
        FragmentActivity containerActivity2 = getContainerActivity();
        Uri uriOZ7qYn = FileProvider.oZ7qYn(containerActivity, (containerActivity2 != null ? containerActivity2.getPackageName() : null) + ".provider", file);
        Intrinsics.checkNotNullExpressionValue(uriOZ7qYn, "getUriForFile(...)");
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("image/*");
        intent.putExtra("android.intent.extra.TEXT", strOptString);
        intent.putExtra("android.intent.extra.STREAM", uriOZ7qYn);
        intent.addFlags(1);
        FragmentActivity containerActivity3 = getContainerActivity();
        if (containerActivity3 == null || intent.resolveActivity(containerActivity3.getPackageManager()) == null) {
            return;
        }
        containerActivity3.startActivity(intent);
        addDataInResult("uri", uriOZ7qYn);
        addDataInResult("success", Boolean.TRUE);
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, false, 6, null);
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) {
        Pi.MY3jR archServiceProviderImpl;
        Oi.MY3jR mY3jRQ1ORKN;
        FragmentActivity containerActivity;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (!isValidParam(event) || (archServiceProviderImpl = getArchServiceProviderImpl()) == null || (mY3jRQ1ORKN = archServiceProviderImpl.q1ORKN()) == null || (containerActivity = mY3jRQ1ORKN.getContainerActivity()) == null) {
            return false;
        }
        JSONObject params = event.getParams();
        if (Intrinsics.areEqual(params != null ? Boolean.valueOf(params.optBoolean("fullViewPort")) : null, Boolean.TRUE)) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.eLbhX59K()), null, null, new MY3jR(event, containerActivity, null), 3, null);
            return true;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), null, null, new AAnYcst(event, null), 3, null);
        return true;
    }

    public final void mK94T(H5Event h5Event, Bitmap bitmap) throws JSONException, IOException {
        File file = new File(sMxPLer(h5Event));
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
        fileOutputStream.flush();
        fileOutputStream.close();
        eTQUrp(h5Event, file);
    }

    public final void n84TFkA9(View view, Activity activity, final Function1 callback) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i10 = iArr[0];
        PixelCopy.request(activity.getWindow(), new Rect(i10, iArr[1], view.getWidth() + i10, iArr[1] + view.getHeight()), bitmapCreateBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: net.one97.paytm.phoenix.plugin.ZCSXESq
            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
            public final void onPixelCopyFinished(int i11) {
                Kzoay5.bsO5Vo(callback, bitmapCreateBitmap, i11);
            }
        }, new Handler(Looper.getMainLooper()));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ad, code lost:
    
        if (kotlinx.coroutines.HicDZW.dUI84(r4, r5, r0) == r1) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object nyeBEo(net.one97.paytm.phoenix.api.H5Event r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof net.one97.paytm.phoenix.plugin.Kzoay5.LNd998w
            if (r0 == 0) goto L13
            r0 = r10
            net.one97.paytm.phoenix.plugin.Kzoay5$LNd998w r0 = (net.one97.paytm.phoenix.plugin.Kzoay5.LNd998w) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            net.one97.paytm.phoenix.plugin.Kzoay5$LNd998w r0 = new net.one97.paytm.phoenix.plugin.Kzoay5$LNd998w
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L28
            if (r2 != r3) goto L30
        L28:
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L2d
            goto Lbf
        L2d:
            r9 = move-exception
            goto Lb0
        L30:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L38:
            kotlin.ResultKt.throwOnFailure(r10)
            androidx.fragment.app.FragmentActivity r10 = r8.getContainerActivity()     // Catch: java.lang.Throwable -> L2d
            r2 = 0
            if (r10 == 0) goto L53
            android.view.Window r10 = r10.getWindow()     // Catch: java.lang.Throwable -> L2d
            if (r10 == 0) goto L53
            android.view.View r10 = r10.getDecorView()     // Catch: java.lang.Throwable -> L2d
            if (r10 == 0) goto L53
            android.view.View r10 = r10.getRootView()     // Catch: java.lang.Throwable -> L2d
            goto L54
        L53:
            r10 = r2
        L54:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r10)     // Catch: java.lang.Throwable -> L2d
            int r5 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L2d
            r6 = 26
            if (r5 >= r6) goto L9e
            java.lang.String r3 = r8.sMxPLer(r9)     // Catch: java.lang.Throwable -> L2d
            r10.setDrawingCacheEnabled(r4)     // Catch: java.lang.Throwable -> L2d
            android.graphics.Bitmap r5 = r10.getDrawingCache()     // Catch: java.lang.Throwable -> L2d
            android.graphics.Bitmap r5 = android.graphics.Bitmap.createBitmap(r5)     // Catch: java.lang.Throwable -> L2d
            java.lang.String r6 = "createBitmap(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)     // Catch: java.lang.Throwable -> L2d
            r6 = 0
            r10.setDrawingCacheEnabled(r6)     // Catch: java.lang.Throwable -> L2d
            java.io.File r10 = new java.io.File     // Catch: java.lang.Throwable -> L2d
            r10.<init>(r3)     // Catch: java.lang.Throwable -> L2d
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L2d
            r3.<init>(r10)     // Catch: java.lang.Throwable -> L2d
            android.graphics.Bitmap$CompressFormat r6 = android.graphics.Bitmap.CompressFormat.JPEG     // Catch: java.lang.Throwable -> L2d
            r7 = 100
            r5.compress(r6, r7, r3)     // Catch: java.lang.Throwable -> L2d
            r3.flush()     // Catch: java.lang.Throwable -> L2d
            r3.close()     // Catch: java.lang.Throwable -> L2d
            kotlinx.coroutines.MNBnd r3 = kotlinx.coroutines.Q5YIo.eLbhX59K()     // Catch: java.lang.Throwable -> L2d
            net.one97.paytm.phoenix.plugin.Kzoay5$N1vNRFSd r5 = new net.one97.paytm.phoenix.plugin.Kzoay5$N1vNRFSd     // Catch: java.lang.Throwable -> L2d
            r5.<init>(r9, r10, r2)     // Catch: java.lang.Throwable -> L2d
            r0.label = r4     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r9 = kotlinx.coroutines.HicDZW.dUI84(r3, r5, r0)     // Catch: java.lang.Throwable -> L2d
            if (r9 != r1) goto Lbf
            goto Laf
        L9e:
            kotlinx.coroutines.MNBnd r4 = kotlinx.coroutines.Q5YIo.eLbhX59K()     // Catch: java.lang.Throwable -> L2d
            net.one97.paytm.phoenix.plugin.Kzoay5$XbU7b r5 = new net.one97.paytm.phoenix.plugin.Kzoay5$XbU7b     // Catch: java.lang.Throwable -> L2d
            r5.<init>(r10, r9, r2)     // Catch: java.lang.Throwable -> L2d
            r0.label = r3     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r9 = kotlinx.coroutines.HicDZW.dUI84(r4, r5, r0)     // Catch: java.lang.Throwable -> L2d
            if (r9 != r1) goto Lbf
        Laf:
            return r1
        Lb0:
            net.one97.paytm.phoenix.util.YcaGN r10 = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a
            java.lang.String r9 = r9.getMessage()
            java.lang.String r9 = java.lang.String.valueOf(r9)
            java.lang.String r0 = "PhoenixScreenShotPlugin"
            r10.aXYSYCVY(r0, r9)
        Lbf:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.phoenix.plugin.Kzoay5.nyeBEo(net.one97.paytm.phoenix.api.H5Event, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final String sMxPLer(H5Event h5Event) {
        FragmentActivity containerActivity = getContainerActivity();
        String path = new File(new ContextWrapper(containerActivity != null ? containerActivity.getApplicationContext() : null).getExternalFilesDir(Environment.DIRECTORY_PICTURES), "screenshot.jpg").getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        return path;
    }
}
