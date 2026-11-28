package net.one97.paytm.phoenix.manager;

import android.content.ClipData;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import androidx.fragment.app.FragmentActivity;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.HicDZW;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import net.one97.paytm.phoenix.XR9Xco;
import net.one97.paytm.phoenix.data.CameraRequestModel;
import net.one97.paytm.phoenix.data.PhoenixHTMLFilePicker;
import net.one97.paytm.phoenix.data.ToastDetails;
import net.one97.paytm.phoenix.plugin.Kb9URZ;
import net.one97.paytm.phoenix.ui.camera.BaazoculusCameraActivity;
import net.one97.paytm.phoenix.util.YcaGN;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class N1vNRFSd {
    public static final MY3jR q1ORKN = new MY3jR(null);
    public static final int uTIfLNK0 = 8;
    public final net.one97.paytm.phoenix.domainLayer.MY3jR aXYSYCVY;
    public final String dUI84;
    public final WebChromeClient.FileChooserParams eLbhX59K;
    public final Oi.MY3jR eszJ2B0a;
    public final net.one97.paytm.phoenix.N1vNRFSd ivfTYNl;
    public ValueCallback oZ7qYn;
    public final QLaNltKD osx7Pl0E;
    public final String qLLw0g;
    public final PhoenixHTMLFilePicker rjljd6i;
    public final Ni.MY3jR zDWsfFRp;
    public Uri zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Uri[] $data;
        int label;

        /* JADX INFO: renamed from: net.one97.paytm.phoenix.manager.N1vNRFSd$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1831AAnYcst extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ N1vNRFSd this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1831AAnYcst(N1vNRFSd n1vNRFSd, Continuation<? super C1831AAnYcst> continuation) {
                super(2, continuation);
                this.this$0 = n1vNRFSd;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1831AAnYcst(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                String string;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.phoenix.domainLayer.MY3jR mY3jR = this.this$0.aXYSYCVY;
                Context contextCa3iT = this.this$0.ivfTYNl().ca3iT();
                if (contextCa3iT == null || (string = contextCa3iT.getString(XR9Xco.invalid_file)) == null) {
                    string = "Invalid file, please select another file";
                }
                mY3jR.eImdmIyv(new ToastDetails(string, 0, 2, null));
                this.this$0.uTIfLNK0(null);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C1831AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Uri[] $validatedArray;
            int label;
            final /* synthetic */ N1vNRFSd this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(N1vNRFSd n1vNRFSd, Uri[] uriArr, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = n1vNRFSd;
                this.$validatedArray = uriArr;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$validatedArray, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.uTIfLNK0(this.$validatedArray);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Uri[] uriArr, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$data = uriArr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return N1vNRFSd.this.new AAnYcst(this.$data, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:31:0x00dc, code lost:
        
            if (kotlinx.coroutines.HicDZW.dUI84(r13, r1, r12) == r0) goto L32;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instruction units count: 242
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.phoenix.manager.N1vNRFSd.AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Uri[] $data;
        int label;
        final /* synthetic */ N1vNRFSd this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Uri[] uriArr, N1vNRFSd n1vNRFSd, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$data = uriArr;
            this.this$0 = n1vNRFSd;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$data, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ContentResolver contentResolver;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List<Uri> mutableList = ArraysKt.toMutableList(this.$data);
            N1vNRFSd n1vNRFSd = this.this$0;
            for (Uri uri : mutableList) {
                try {
                    Context contextCa3iT = n1vNRFSd.ivfTYNl().ca3iT();
                    InputStream inputStreamOpenInputStream = (contextCa3iT == null || (contentResolver = contextCa3iT.getContentResolver()) == null) ? null : contentResolver.openInputStream(uri);
                    if (inputStreamOpenInputStream != null) {
                        try {
                            if (ByteStreamsKt.readBytes(inputStreamOpenInputStream).length == 0) {
                            }
                            Unit unit = Unit.INSTANCE;
                            CloseableKt.closeFinally(inputStreamOpenInputStream, null);
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                CloseableKt.closeFinally(inputStreamOpenInputStream, th2);
                                throw th3;
                            }
                        }
                    }
                    mutableList.remove(uri);
                    Unit unit2 = Unit.INSTANCE;
                    CloseableKt.closeFinally(inputStreamOpenInputStream, null);
                } catch (Throwable th4) {
                    YcaGN ycaGN = YcaGN.eszJ2B0a;
                    String strDUI84 = n1vNRFSd.dUI84();
                    Intrinsics.checkNotNullExpressionValue(strDUI84, "<get-TAG>(...)");
                    ycaGN.eLbhX59K(strDUI84, "validateFileURIs: Error while validating file", th4);
                    mutableList.remove(uri);
                }
            }
            return mutableList.toArray(new Uri[0]);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Uri[]> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public N1vNRFSd(Oi.MY3jR containerProvider, net.one97.paytm.phoenix.domainLayer.MY3jR containerMediator, WebChromeClient.FileChooserParams fileChooserParams, Ni.MY3jR activityRequestResultHandler, ValueCallback valueCallback, net.one97.paytm.phoenix.N1vNRFSd n1vNRFSd, QLaNltKD coroutineScope) {
        Intrinsics.checkNotNullParameter(containerProvider, "containerProvider");
        Intrinsics.checkNotNullParameter(containerMediator, "containerMediator");
        Intrinsics.checkNotNullParameter(activityRequestResultHandler, "activityRequestResultHandler");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.eszJ2B0a = containerProvider;
        this.aXYSYCVY = containerMediator;
        this.eLbhX59K = fileChooserParams;
        this.zDWsfFRp = activityRequestResultHandler;
        this.ivfTYNl = n1vNRFSd;
        this.osx7Pl0E = coroutineScope;
        this.dUI84 = "SKIP_RESULT_DATA";
        this.oZ7qYn = valueCallback;
        this.rjljd6i = new PhoenixHTMLFilePicker(false, false, false, false, 15, null);
        activityRequestResultHandler.uTIfLNK0(this);
        rJCQt16(valueCallback);
        this.qLLw0g = N1vNRFSd.class.getSimpleName();
    }

    public final String dUI84() {
        return this.qLLw0g;
    }

    public final boolean eLbhX59K(String[] strArr) {
        boolean z10;
        boolean z11 = false;
        if (!ArraysKt.contains(strArr, "camera/*")) {
            return false;
        }
        if (ArraysKt.contains(strArr, "user/*")) {
            z10 = true;
        } else if (ArraysKt.contains(strArr, "environment/*")) {
            z10 = false;
        } else if (ArraysKt.contains(strArr, "user-environment/*")) {
            z10 = true;
            z11 = true;
        } else {
            if (!ArraysKt.contains(strArr, "environment-user/*")) {
                return false;
            }
            z10 = false;
            z11 = true;
        }
        BaazoculusCameraActivity.Companion mY3jR = BaazoculusCameraActivity.INSTANCE;
        Context contextCa3iT = this.eszJ2B0a.ca3iT();
        Uri uri = this.zPJpxWz;
        CameraRequestModel cameraRequestModel = new CameraRequestModel(z11, z10 ? K4.MY3jR.FRONT : K4.MY3jR.BACK);
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jR2 = this.aXYSYCVY;
        net.one97.paytm.phoenix.domainLayer.RFQ3AA8 rfq3aa8 = mY3jR2 instanceof net.one97.paytm.phoenix.domainLayer.RFQ3AA8 ? (net.one97.paytm.phoenix.domainLayer.RFQ3AA8) mY3jR2 : null;
        this.zDWsfFRp.yxejkub(mY3jR.eszJ2B0a(contextCa3iT, cameraRequestModel, uri, rfq3aa8 != null ? rfq3aa8.jwHWK() : null), 12345, "phoenixHtmlPickFile");
        return true;
    }

    public final Oi.MY3jR ivfTYNl() {
        return this.eszJ2B0a;
    }

    public final Object jAM6dcNA(Uri[] uriArr, Continuation continuation) {
        return HicDZW.dUI84(Q5YIo.aXYSYCVY(), new RFQ3AA8(uriArr, this, null), continuation);
    }

    public final void mTWLV(Uri uri) {
        this.zPJpxWz = uri;
    }

    public final Uri oZ7qYn(Exception exc) {
        Set externalVolumeNames;
        if (exc instanceof IllegalArgumentException) {
            if (Build.VERSION.SDK_INT >= 29) {
                Context contextCa3iT = this.eszJ2B0a.ca3iT();
                if (contextCa3iT == null || (externalVolumeNames = MediaStore.getExternalVolumeNames(contextCa3iT)) == null) {
                    YcaGN.eszJ2B0a.eLbhX59K("invokeFileSelector", "invokeFileSelector: Android version greater than Q/29/10 context null", exc);
                    externalVolumeNames = null;
                }
                if (externalVolumeNames != null && externalVolumeNames.contains("external_primary")) {
                    return MediaStore.Images.Media.getContentUri("external_primary");
                }
                YcaGN.eszJ2B0a.eLbhX59K("invokeFileSelector", "invokeFileSelector: Android version less than Q/29/10 , No external storage found on device", exc);
                return null;
            }
            YcaGN.eszJ2B0a.eLbhX59K("invokeFileSelector", "invokeFileSelector: Android version less than Q/29/10", exc);
        }
        return null;
    }

    public final String osx7Pl0E() {
        return this.dUI84;
    }

    public final void q1ORKN(boolean z10, String[] strArr) {
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a("openImageIntent", "isMultipleSelect: " + z10 + ", acceptType = " + strArr);
        if (this.rjljd6i.getShowOnlyGallery()) {
            by9d0b1.AAnYcst aAnYcstRjljd6i = this.zDWsfFRp.rjljd6i(z10, 12345, "phoenixHtmlPickFile");
            ycaGN.eszJ2B0a("openImageIntent", "Show Only gallery flow");
            if ((strArr.length == 0) || TextUtils.isEmpty(strArr[0])) {
                return;
            }
            if ((ArraysKt.contains(strArr, "image/*") || ArraysKt.contains(strArr, ".png")) && (ArraysKt.contains(strArr, ".mp4") || ArraysKt.contains(strArr, "video/*"))) {
                ycaGN.eszJ2B0a("openImageIntent", "requesting Image & Video");
                if (aAnYcstRjljd6i != null) {
                    aAnYcstRjljd6i.aXYSYCVY(by9d0b1.W7Cnq5.eLbhX59K(bvyou.W7Cnq5.RFQ3AA8.eszJ2B0a, 0, false, null, 14, null));
                    return;
                }
                return;
            }
            if (ArraysKt.contains(strArr, "image/*") || ArraysKt.contains(strArr, ".png")) {
                ycaGN.eszJ2B0a("openImageIntent", "requesting Image Only");
                if (aAnYcstRjljd6i != null) {
                    aAnYcstRjljd6i.aXYSYCVY(by9d0b1.W7Cnq5.eLbhX59K(bvyou.W7Cnq5.LNd998w.eszJ2B0a, 0, false, null, 14, null));
                    return;
                }
                return;
            }
            if (ArraysKt.contains(strArr, ".mp4") || ArraysKt.contains(strArr, "video/*")) {
                ycaGN.eszJ2B0a("openImageIntent", "requesting Video Only");
                if (aAnYcstRjljd6i != null) {
                    aAnYcstRjljd6i.aXYSYCVY(by9d0b1.W7Cnq5.eLbhX59K(bvyou.W7Cnq5.N1vNRFSd.eszJ2B0a, 0, false, null, 14, null));
                    return;
                }
                return;
            }
            return;
        }
        ycaGN.eszJ2B0a("openImageIntent", "In else case : Image Capture or Document");
        ArrayList arrayList = new ArrayList();
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        if (!(strArr.length == 0) && !TextUtils.isEmpty(strArr[0]) && (ArraysKt.contains(strArr, "image/*") || ArraysKt.contains(strArr, ".png"))) {
            intent.putExtra("output", this.zPJpxWz);
            FragmentActivity containerActivity = this.eszJ2B0a.getContainerActivity();
            PackageManager packageManager = containerActivity != null ? containerActivity.getPackageManager() : null;
            List<ResolveInfo> listQueryIntentActivities = packageManager != null ? packageManager.queryIntentActivities(intent, 0) : null;
            if (listQueryIntentActivities != null) {
                XbU7b.eLbhX59K(listQueryIntentActivities, intent, arrayList);
            }
        }
        Intent intent2 = new Intent();
        if (this.rjljd6i.getShowOnlyCamera()) {
            intent.setType(strArr[0]);
        } else {
            intent2.setType(SFMiYa.ACCEPT_VALUE);
            intent2.setAction("android.intent.action.GET_CONTENT");
            if (!(strArr.length == 0) && !TextUtils.isEmpty(strArr[0])) {
                XbU7b.zDWsfFRp(intent2, strArr);
            }
            intent = intent2;
        }
        if (z10) {
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        }
        Intent intentCreateChooser = Intent.createChooser(intent, "Select Source");
        if (!this.rjljd6i.getShowOnlyFileExplorer() && !this.rjljd6i.getShowOnlyGallery()) {
            intentCreateChooser.putExtra("android.intent.extra.INITIAL_INTENTS", (Parcelable[]) arrayList.toArray(new Parcelable[0]));
        }
        Ni.MY3jR mY3jR = this.zDWsfFRp;
        Intrinsics.checkNotNull(intentCreateChooser);
        mY3jR.yxejkub(intentCreateChooser, 12345, "phoenixHtmlPickFile");
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0075, code lost:
    
        r0 = r0.getContentResolver();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean qLLw0g(boolean r9, java.lang.String[] r10) {
        /*
            Method dump skipped, instruction units count: 291
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.phoenix.manager.N1vNRFSd.qLLw0g(boolean, java.lang.String[]):boolean");
    }

    public final void rJCQt16(ValueCallback valueCallback) {
        this.oZ7qYn = valueCallback;
    }

    public final boolean rjljd6i() {
        WebChromeClient.FileChooserParams fileChooserParams = this.eLbhX59K;
        boolean z10 = fileChooserParams != null && fileChooserParams.getMode() == 1;
        WebChromeClient.FileChooserParams fileChooserParams2 = this.eLbhX59K;
        String[] acceptTypes = fileChooserParams2 != null ? fileChooserParams2.getAcceptTypes() : null;
        if (acceptTypes != null && ArraysKt.contains(acceptTypes, "camera/*") && !ArraysKt.contains(acceptTypes, "gallery/*")) {
            this.rjljd6i.setShowOnlyCamera(true);
        }
        if (acceptTypes != null && ArraysKt.contains(acceptTypes, "gallery/*") && !ArraysKt.contains(acceptTypes, "camera/*")) {
            this.rjljd6i.setShowOnlyGallery(true);
        }
        if (acceptTypes != null && ArraysKt.contains(acceptTypes, "camera/*") && ArraysKt.contains(acceptTypes, "gallery/*")) {
            this.rjljd6i.setShowCameraGallery(true);
        }
        if (acceptTypes != null && ArraysKt.contains(acceptTypes, "file/*") && !ArraysKt.contains(acceptTypes, "camera/*") && !ArraysKt.contains(acceptTypes, "gallery/*")) {
            this.rjljd6i.setShowOnlyFileExplorer(true);
        }
        if (acceptTypes == null) {
            return false;
        }
        qLLw0g(z10, acceptTypes);
        net.one97.paytm.phoenix.N1vNRFSd n1vNRFSd = this.ivfTYNl;
        if (n1vNRFSd != null) {
            n1vNRFSd.oZ7qYn();
        }
        return true;
    }

    public final void uTIfLNK0(Uri[] uriArr) {
        ValueCallback valueCallback = this.oZ7qYn;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(uriArr);
        }
        this.oZ7qYn = null;
    }

    public final void uYRSwDm(boolean z10) {
        List mutableList = ArraysKt.toMutableList(new Uri[0]);
        Uri uri = this.zPJpxWz;
        if (uri != null) {
            mutableList.add(uri);
        }
        if (z10) {
            new Kb9URZ().yxejkub(this, mutableList);
        } else {
            yxejkub((Uri[]) mutableList.toArray(new Uri[0]));
        }
    }

    public final void yxejkub(Uri[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Lx1jI.zDWsfFRp(this.osx7Pl0E, null, null, new AAnYcst(data, null), 3, null);
    }

    public final Ni.MY3jR zDWsfFRp() {
        return this.zDWsfFRp;
    }

    public final Object zPJpxWz(int i10, Intent intent, boolean z10, List list) {
        Uri uri = null;
        if (i10 != -1) {
            uTIfLNK0(null);
            return null;
        }
        if (intent == null) {
            try {
                YcaGN ycaGN = YcaGN.eszJ2B0a;
                String TAG = this.qLLw0g;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                ycaGN.eszJ2B0a(TAG, "image uri: " + this.zPJpxWz);
                uYRSwDm(z10);
            } catch (Exception unused) {
                YcaGN ycaGN2 = YcaGN.eszJ2B0a;
                String TAG2 = this.qLLw0g;
                Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                ycaGN2.eszJ2B0a(TAG2, "Some Issues with File Picker");
            }
            return this.dUI84;
        }
        String dataString = intent.getDataString();
        YcaGN ycaGN3 = YcaGN.eszJ2B0a;
        String TAG3 = this.qLLw0g;
        Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
        ycaGN3.eszJ2B0a(TAG3, "dataString: " + dataString);
        ClipData clipData = intent.getClipData();
        if (clipData != null) {
            List mutableList = ArraysKt.toMutableList(new Uri[0]);
            int itemCount = clipData.getItemCount();
            for (int i11 = 0; i11 < itemCount; i11++) {
                Uri uri2 = clipData.getItemAt(i11).getUri();
                Intrinsics.checkNotNullExpressionValue(uri2, "getUri(...)");
                mutableList.add(uri2);
            }
            if (this.eszJ2B0a.getContainerActivity() != null && mutableList.size() == 1) {
                FragmentActivity containerActivity = this.eszJ2B0a.getContainerActivity();
                Intrinsics.checkNotNull(containerActivity);
                if (XbU7b.ivfTYNl(containerActivity, ((Uri) mutableList.get(0)).toString()) && z10) {
                    new Kb9URZ().yxejkub(this, CollectionsKt.toMutableList((Collection) mutableList));
                    return this.dUI84;
                }
            }
            yxejkub((Uri[]) mutableList.toArray(new Uri[0]));
        } else if (list != null) {
            if (this.eszJ2B0a.getContainerActivity() != null && list.size() == 1) {
                FragmentActivity containerActivity2 = this.eszJ2B0a.getContainerActivity();
                Intrinsics.checkNotNull(containerActivity2);
                if (XbU7b.ivfTYNl(containerActivity2, ((Uri) list.get(0)).toString()) && z10) {
                    new Kb9URZ().yxejkub(this, CollectionsKt.toMutableList((Collection) list));
                    return this.dUI84;
                }
            }
            yxejkub((Uri[]) list.toArray(new Uri[0]));
        }
        if (dataString != null) {
            uri = Uri.parse(dataString);
            Intrinsics.checkNotNull(uri, "null cannot be cast to non-null type android.net.Uri");
            Uri[] uriArr = {uri};
            if (this.eszJ2B0a.getContainerActivity() != null) {
                FragmentActivity containerActivity3 = this.eszJ2B0a.getContainerActivity();
                Intrinsics.checkNotNull(containerActivity3);
                if (XbU7b.ivfTYNl(containerActivity3, dataString) && z10) {
                    new Kb9URZ().yxejkub(this, ArraysKt.toMutableList(uriArr));
                    return this.dUI84;
                }
            }
            yxejkub(uriArr);
        } else if (intent.getData() == null) {
            uYRSwDm(z10);
        }
        if (intent.getData() == null) {
            return uri;
        }
        if (intent.getData() != null) {
            Uri data = intent.getData();
            YcaGN ycaGN4 = YcaGN.eszJ2B0a;
            String TAG4 = this.qLLw0g;
            Intrinsics.checkNotNullExpressionValue(TAG4, "TAG");
            ycaGN4.eszJ2B0a(TAG4, "dataString video: " + data);
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type android.net.Uri");
            yxejkub(new Uri[]{data});
        }
        return this.dUI84;
    }

    public /* synthetic */ N1vNRFSd(Oi.MY3jR mY3jR, net.one97.paytm.phoenix.domainLayer.MY3jR mY3jR2, WebChromeClient.FileChooserParams fileChooserParams, Ni.MY3jR mY3jR3, ValueCallback valueCallback, net.one97.paytm.phoenix.N1vNRFSd n1vNRFSd, QLaNltKD qLaNltKD, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(mY3jR, mY3jR2, fileChooserParams, mY3jR3, valueCallback, n1vNRFSd, (i10 & 64) != 0 ? kotlinx.coroutines.YcaGN.eszJ2B0a(S104V.aXYSYCVY(null, 1, null)) : qLaNltKD);
    }
}
