package S8;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.util.SparseIntArray;
import android.view.Surface;
import android.view.TextureView;
import com.paytmbank.imageupload.camera.AutoFitTextureView;
import com.paytmbank.imageupload.camera.CustomCameraUI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XR9Xco {
    public static final MY3jR c1pvtY = new MY3jR(null);
    public static final SparseIntArray eImdmIyv;
    public static final Comparator mK94T;
    public final AutoFitTextureView aXYSYCVY;
    public final W7Cnq5 bsO5Vo;
    public String dUI84;
    public Function1 eLbhX59K;
    public final Activity eszJ2B0a;
    public int ivfTYNl;
    public boolean jAM6dcNA;
    public Surface mTWLV;
    public final RFQ3AA8 n84TFkA9;
    public Handler oZ7qYn;
    public Size osx7Pl0E;
    public int oyaOvpOs;
    public CaptureRequest.Builder q1ORKN;
    public CameraCaptureSession qLLw0g;
    public boolean rJCQt16;
    public HandlerThread rjljd6i;
    public int rtsRj;
    public final LNd998w sMxPLer;
    public CaptureRequest uTIfLNK0;
    public LksRT6 uYRSwDm;
    public int yxejkub;
    public final CameraManager zDWsfFRp;
    public CameraDevice zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[LksRT6.values().length];
            try {
                iArr[LksRT6.ON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LksRT6.AUTO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends CameraDevice.StateCallback {
        public LNd998w() {
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice camera) {
            Intrinsics.checkNotNullParameter(camera, "camera");
            camera.close();
            XR9Xco.this.zPJpxWz = null;
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice camera, int i10) {
            Intrinsics.checkNotNullParameter(camera, "camera");
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(CameraDevice camera) {
            Intrinsics.checkNotNullParameter(camera, "camera");
            XR9Xco.this.zPJpxWz = camera;
            XR9Xco.this.egsKh();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Size aXYSYCVY(Size[] sizeArr, int i10, int i11, int i12, int i13, Size size) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int width = size.getWidth();
            int height = size.getHeight();
            for (Size size2 : sizeArr) {
                if (size2.getWidth() <= i12 && size2.getHeight() <= i13 && size2.getHeight() == (size2.getWidth() * height) / width) {
                    if (size2.getWidth() < i10 || size2.getHeight() < i11) {
                        arrayList2.add(size2);
                    } else {
                        arrayList.add(size2);
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                Object objMin = Collections.min(arrayList, XR9Xco.mK94T);
                Intrinsics.checkNotNullExpressionValue(objMin, "min(...)");
                return (Size) objMin;
            }
            if (arrayList2.isEmpty()) {
                return sizeArr[0];
            }
            Object objMax = Collections.max(arrayList2, XR9Xco.mK94T);
            Intrinsics.checkNotNullExpressionValue(objMax, "max(...)");
            return (Size) objMax;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends CameraCaptureSession.CaptureCallback {
        public N1vNRFSd() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession session, CaptureRequest request, TotalCaptureResult result) {
            Intrinsics.checkNotNullParameter(session, "session");
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(result, "result");
            XR9Xco.this.jAM6dcNA();
            XR9Xco.this.hOK23P5();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends CameraCaptureSession.CaptureCallback {
        public RFQ3AA8() {
        }

        public final void eszJ2B0a(CaptureResult captureResult) {
            int i10 = XR9Xco.this.yxejkub;
            if (i10 == 1) {
                XR9Xco.this.c1pvtY(XR9Xco.this.sgXstV() + 1);
                if (XR9Xco.this.myMyVU()) {
                    return;
                }
                XR9Xco.this.rJCQt16(true);
                XR9Xco.this.sMxPLer();
                return;
            }
            if (i10 == 2) {
                Integer num = (Integer) captureResult.get(CaptureResult.CONTROL_AE_STATE);
                if (num == null || num.intValue() == 5 || num.intValue() == 4) {
                    XR9Xco.this.yxejkub = 3;
                    return;
                }
                return;
            }
            if (i10 != 3) {
                return;
            }
            Integer num2 = (Integer) captureResult.get(CaptureResult.CONTROL_AE_STATE);
            if (num2 == null || num2.intValue() != 5) {
                XR9Xco.this.yxejkub = 4;
                XR9Xco.this.sMxPLer();
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession session, CaptureRequest request, TotalCaptureResult result) {
            Intrinsics.checkNotNullParameter(session, "session");
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(result, "result");
            eszJ2B0a(result);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureProgressed(CameraCaptureSession session, CaptureRequest request, CaptureResult partialResult) {
            Intrinsics.checkNotNullParameter(session, "session");
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(partialResult, "partialResult");
            eszJ2B0a(partialResult);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements TextureView.SurfaceTextureListener {
        public W7Cnq5() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surface, int i10, int i11) {
            Intrinsics.checkNotNullParameter(surface, "surface");
            XR9Xco.this.oyaOvpOs(i10, i11);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
            Intrinsics.checkNotNullParameter(surface, "surface");
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i10, int i11) {
            Intrinsics.checkNotNullParameter(surface, "surface");
            XR9Xco.this.ivfTYNl(i10, i11);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surface) {
            Intrinsics.checkNotNullParameter(surface, "surface");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends CameraCaptureSession.StateCallback {
        public XbU7b() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
            Intrinsics.checkNotNullParameter(cameraCaptureSession, "cameraCaptureSession");
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(CameraCaptureSession cameraCaptureSession) {
            Intrinsics.checkNotNullParameter(cameraCaptureSession, "cameraCaptureSession");
            if (XR9Xco.this.zPJpxWz == null) {
                return;
            }
            try {
                XR9Xco.this.qLLw0g = cameraCaptureSession;
                CaptureRequest.Builder builder = XR9Xco.this.q1ORKN;
                Intrinsics.checkNotNull(builder);
                builder.set(CaptureRequest.CONTROL_AF_MODE, 4);
                XR9Xco xR9Xco = XR9Xco.this;
                CaptureRequest.Builder builder2 = xR9Xco.q1ORKN;
                Intrinsics.checkNotNull(builder2);
                xR9Xco.uTIfLNK0 = builder2.build();
                CameraCaptureSession cameraCaptureSession2 = XR9Xco.this.qLLw0g;
                Intrinsics.checkNotNull(cameraCaptureSession2);
                CaptureRequest captureRequest = XR9Xco.this.uTIfLNK0;
                Intrinsics.checkNotNull(captureRequest);
                cameraCaptureSession2.setRepeatingRequest(captureRequest, XR9Xco.this.n84TFkA9, XR9Xco.this.oZ7qYn);
                XR9Xco xR9Xco2 = XR9Xco.this;
                CaptureRequest.Builder builder3 = xR9Xco2.q1ORKN;
                Intrinsics.checkNotNull(builder3);
                xR9Xco2.yxejkub(builder3, true);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        eImdmIyv = sparseIntArray;
        sparseIntArray.append(0, 90);
        sparseIntArray.append(1, 0);
        sparseIntArray.append(2, 270);
        sparseIntArray.append(3, 180);
        mK94T = new Comparator() { // from class: S8.JmXmcSi
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return XR9Xco.aXYSYCVY((Size) obj, (Size) obj2);
            }
        };
    }

    public XR9Xco(Activity activity, AutoFitTextureView textureView) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(textureView, "textureView");
        this.eszJ2B0a = activity;
        this.aXYSYCVY = textureView;
        this.eLbhX59K = new Function1() { // from class: S8.Jg4Z0Io9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return XR9Xco.zDWsfFRp((Bitmap) obj);
            }
        };
        Object systemService = textureView.getContext().getSystemService("camera");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.camera2.CameraManager");
        this.zDWsfFRp = (CameraManager) systemService;
        this.dUI84 = "-1";
        this.uYRSwDm = LksRT6.AUTO;
        this.jAM6dcNA = true;
        this.n84TFkA9 = new RFQ3AA8();
        this.bsO5Vo = new W7Cnq5();
        this.sMxPLer = new LNd998w();
    }

    public static final int aXYSYCVY(Size size, Size size2) {
        return Long.signum((((long) size.getWidth()) * ((long) size.getHeight())) - (((long) size2.getWidth()) * ((long) size2.getHeight())));
    }

    public static final Unit zDWsfFRp(Bitmap it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Unit.INSTANCE;
    }

    public final void aNB31q() {
        try {
            CaptureRequest.Builder builder = this.q1ORKN;
            Intrinsics.checkNotNull(builder);
            builder.set(CaptureRequest.CONTROL_AF_TRIGGER, 1);
            this.yxejkub = 1;
            CameraCaptureSession cameraCaptureSession = this.qLLw0g;
            Intrinsics.checkNotNull(cameraCaptureSession);
            CaptureRequest.Builder builder2 = this.q1ORKN;
            Intrinsics.checkNotNull(builder2);
            cameraCaptureSession.capture(builder2.build(), this.n84TFkA9, this.oZ7qYn);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void c1pvtY(int i10) {
        this.oyaOvpOs = i10;
    }

    public final void d3penA() {
        Activity activity = this.eszJ2B0a;
        if (activity == null || !(activity instanceof CustomCameraUI)) {
            return;
        }
        ((CustomCameraUI) activity).b("");
    }

    public final void eImdmIyv(int i10, int i11) throws CameraAccessException {
        int i12;
        int i13;
        Size[] outputSizes;
        boolean z10 = false;
        for (String str : this.zDWsfFRp.getCameraIdList()) {
            CameraCharacteristics cameraCharacteristics = this.zDWsfFRp.getCameraCharacteristics(str);
            Intrinsics.checkNotNullExpressionValue(cameraCharacteristics, "getCameraCharacteristics(...)");
            Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING);
            int i14 = this.ivfTYNl;
            if (num != null && num.intValue() == i14) {
                StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
                Size size = (Size) Collections.max((streamConfigurationMap == null || (outputSizes = streamConfigurationMap.getOutputSizes(256)) == null) ? null : ArraysKt.toList(outputSizes), mK94T);
                int rotation = this.eszJ2B0a.getWindowManager().getDefaultDisplay().getRotation();
                Integer num2 = (Integer) cameraCharacteristics.get(CameraCharacteristics.SENSOR_ORIENTATION);
                int iIntValue = num2 != null ? num2.intValue() : 0;
                this.rtsRj = iIntValue;
                if (rotation != 0 && rotation != 1 && (rotation == 2 ? iIntValue == 90 || iIntValue == 270 : rotation == 3 && (iIntValue == 0 || iIntValue == 180))) {
                    z10 = true;
                }
                Point point = new Point();
                this.eszJ2B0a.getWindowManager().getDefaultDisplay().getSize(point);
                int i15 = point.x;
                int i16 = point.y;
                if (z10) {
                    i15 = i16;
                    i16 = i15;
                    i13 = i10;
                    i12 = i11;
                } else {
                    i12 = i10;
                    i13 = i11;
                }
                int i17 = i15 > 1920 ? 1920 : i15;
                int i18 = i16 > 1080 ? 1080 : i16;
                MY3jR mY3jR = c1pvtY;
                Intrinsics.checkNotNull(streamConfigurationMap);
                Size[] outputSizes2 = streamConfigurationMap.getOutputSizes(SurfaceTexture.class);
                Intrinsics.checkNotNullExpressionValue(outputSizes2, "getOutputSizes(...)");
                Intrinsics.checkNotNull(size);
                this.osx7Pl0E = mY3jR.aXYSYCVY(outputSizes2, i12, i13, i17, i18, size);
                if (this.eszJ2B0a.getResources().getConfiguration().orientation == 2) {
                    AutoFitTextureView autoFitTextureView = this.aXYSYCVY;
                    Size size2 = this.osx7Pl0E;
                    Intrinsics.checkNotNull(size2);
                    int width = size2.getWidth();
                    Size size3 = this.osx7Pl0E;
                    Intrinsics.checkNotNull(size3);
                    autoFitTextureView.eszJ2B0a(width, size3.getHeight());
                } else {
                    AutoFitTextureView autoFitTextureView2 = this.aXYSYCVY;
                    Size size4 = this.osx7Pl0E;
                    Intrinsics.checkNotNull(size4);
                    int height = size4.getHeight();
                    Size size5 = this.osx7Pl0E;
                    Intrinsics.checkNotNull(size5);
                    autoFitTextureView2.eszJ2B0a(height, size5.getWidth());
                }
                this.jAM6dcNA = Intrinsics.areEqual((Boolean) cameraCharacteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE), Boolean.FALSE);
                System.out.getClass();
                this.dUI84 = str;
                return;
            }
        }
    }

    public final void egsKh() {
        try {
            SurfaceTexture surfaceTexture = this.aXYSYCVY.getSurfaceTexture();
            if (surfaceTexture != null) {
                Size size = this.osx7Pl0E;
                Intrinsics.checkNotNull(size);
                int width = size.getWidth();
                Size size2 = this.osx7Pl0E;
                Intrinsics.checkNotNull(size2);
                surfaceTexture.setDefaultBufferSize(width, size2.getHeight());
            }
            if (this.mTWLV == null) {
                this.mTWLV = new Surface(surfaceTexture);
            }
            Surface surface = this.mTWLV;
            CameraDevice cameraDevice = this.zPJpxWz;
            Intrinsics.checkNotNull(cameraDevice);
            CaptureRequest.Builder builderCreateCaptureRequest = cameraDevice.createCaptureRequest(1);
            this.q1ORKN = builderCreateCaptureRequest;
            Intrinsics.checkNotNull(builderCreateCaptureRequest);
            Intrinsics.checkNotNull(surface);
            builderCreateCaptureRequest.addTarget(surface);
            CameraDevice cameraDevice2 = this.zPJpxWz;
            Intrinsics.checkNotNull(cameraDevice2);
            cameraDevice2.createCaptureSession(Collections.singletonList(surface), new XbU7b(), this.oZ7qYn);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final int eszJ2B0a(int i10) {
        return ((eImdmIyv.get(i10) + this.rtsRj) + 270) % 360;
    }

    public final void fk0tr() {
        CameraCaptureSession cameraCaptureSession = this.qLLw0g;
        if (cameraCaptureSession != null) {
            Intrinsics.checkNotNull(cameraCaptureSession);
            cameraCaptureSession.close();
            this.qLLw0g = null;
        }
        CameraDevice cameraDevice = this.zPJpxWz;
        if (cameraDevice != null) {
            Intrinsics.checkNotNull(cameraDevice);
            cameraDevice.close();
            this.zPJpxWz = null;
        }
    }

    public final void hOK23P5() {
        try {
            CaptureRequest.Builder builder = this.q1ORKN;
            Intrinsics.checkNotNull(builder);
            builder.set(CaptureRequest.CONTROL_AF_TRIGGER, 2);
            CaptureRequest.Builder builder2 = this.q1ORKN;
            Intrinsics.checkNotNull(builder2);
            yxejkub(builder2, false);
            CameraCaptureSession cameraCaptureSession = this.qLLw0g;
            Intrinsics.checkNotNull(cameraCaptureSession);
            CaptureRequest.Builder builder3 = this.q1ORKN;
            Intrinsics.checkNotNull(builder3);
            cameraCaptureSession.capture(builder3.build(), this.n84TFkA9, this.oZ7qYn);
            this.yxejkub = 0;
            CameraCaptureSession cameraCaptureSession2 = this.qLLw0g;
            Intrinsics.checkNotNull(cameraCaptureSession2);
            CaptureRequest captureRequest = this.uTIfLNK0;
            Intrinsics.checkNotNull(captureRequest);
            cameraCaptureSession2.setRepeatingRequest(captureRequest, this.n84TFkA9, this.oZ7qYn);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void ivfTYNl(int i10, int i11) {
        int rotation = this.eszJ2B0a.getWindowManager().getDefaultDisplay().getRotation();
        Matrix matrix = new Matrix();
        float f10 = i10;
        float f11 = i11;
        RectF rectF = new RectF(0.0f, 0.0f, f10, f11);
        Size size = this.osx7Pl0E;
        Intrinsics.checkNotNull(size);
        float height = size.getHeight();
        Size size2 = this.osx7Pl0E;
        Intrinsics.checkNotNull(size2);
        RectF rectF2 = new RectF(0.0f, 0.0f, height, size2.getWidth());
        float fCenterX = rectF.centerX();
        float fCenterY = rectF.centerY();
        if (1 == rotation || 3 == rotation) {
            rectF2.offset(fCenterX - rectF2.centerX(), fCenterY - rectF2.centerY());
            matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
            Size size3 = this.osx7Pl0E;
            Intrinsics.checkNotNull(size3);
            float height2 = f11 / size3.getHeight();
            Size size4 = this.osx7Pl0E;
            Intrinsics.checkNotNull(size4);
            float fMax = Math.max(height2, f10 / size4.getWidth());
            matrix.postScale(fMax, fMax, fCenterX, fCenterY);
            matrix.postRotate((rotation - 2) * 90, fCenterX, fCenterY);
        } else if (2 == rotation) {
            matrix.postRotate(180.0f, fCenterX, fCenterY);
        }
        this.aXYSYCVY.setTransform(matrix);
    }

    public final void jAM6dcNA() {
        if (!this.aXYSYCVY.isAvailable() || this.aXYSYCVY.getBitmap() == null) {
            return;
        }
        Function1 function1 = this.eLbhX59K;
        Bitmap bitmap = this.aXYSYCVY.getBitmap();
        Intrinsics.checkNotNull(bitmap);
        function1.invoke(bitmap);
    }

    public final void jdF33N() {
        if (this.oZ7qYn != null) {
            HandlerThread handlerThread = this.rjljd6i;
            Intrinsics.checkNotNull(handlerThread);
            handlerThread.quitSafely();
            this.rjljd6i = null;
            this.oZ7qYn = null;
        }
    }

    public final void m7KrVcu() {
        HandlerThread handlerThread = new HandlerThread("camera_background_thread");
        this.rjljd6i = handlerThread;
        Intrinsics.checkNotNull(handlerThread);
        handlerThread.start();
        HandlerThread handlerThread2 = this.rjljd6i;
        Intrinsics.checkNotNull(handlerThread2);
        this.oZ7qYn = new Handler(handlerThread2.getLooper());
    }

    public final void mTWLV(Function1 onBitmapReady) {
        Intrinsics.checkNotNullParameter(onBitmapReady, "onBitmapReady");
        this.rJCQt16 = false;
        this.eLbhX59K = onBitmapReady;
        aNB31q();
    }

    public final boolean myMyVU() {
        return this.rJCQt16;
    }

    public final void nyeBEo() {
        fk0tr();
        jdF33N();
    }

    public final void oyaOvpOs(int i10, int i11) {
        if (fc6oya3h.RFQ3AA8.eszJ2B0a(this.aXYSYCVY.getContext(), "android.permission.CAMERA") == 0) {
            try {
                eImdmIyv(i10, i11);
                if (this.osx7Pl0E == null) {
                    d3penA();
                } else {
                    ivfTYNl(i10, i11);
                    this.zDWsfFRp.openCamera(this.dUI84, this.sMxPLer, this.oZ7qYn);
                }
            } catch (Exception unused) {
                d3penA();
            }
        }
    }

    public final void rJCQt16(boolean z10) {
        this.rJCQt16 = z10;
    }

    public final void rrOpSI() {
        nyeBEo();
        this.ivfTYNl = this.ivfTYNl == 1 ? 0 : 1;
        sVizei();
    }

    public final void rtsRj(int i10) {
        this.ivfTYNl = i10;
    }

    public final void sMxPLer() {
        try {
            CameraDevice cameraDevice = this.zPJpxWz;
            CaptureRequest.Builder builderCreateCaptureRequest = cameraDevice != null ? cameraDevice.createCaptureRequest(2) : null;
            if (builderCreateCaptureRequest != null) {
                Surface surface = this.mTWLV;
                Intrinsics.checkNotNull(surface);
                builderCreateCaptureRequest.addTarget(surface);
            }
            if (builderCreateCaptureRequest != null) {
                builderCreateCaptureRequest.set(CaptureRequest.CONTROL_AF_MODE, 4);
            }
            if (builderCreateCaptureRequest != null) {
                yxejkub(builderCreateCaptureRequest, true);
                builderCreateCaptureRequest.set(CaptureRequest.JPEG_ORIENTATION, Integer.valueOf(eszJ2B0a(this.eszJ2B0a.getWindowManager().getDefaultDisplay().getRotation())));
                CameraCaptureSession cameraCaptureSession = this.qLLw0g;
                if (cameraCaptureSession != null) {
                    cameraCaptureSession.stopRepeating();
                }
                CameraCaptureSession cameraCaptureSession2 = this.qLLw0g;
                if (cameraCaptureSession2 != null) {
                    cameraCaptureSession2.abortCaptures();
                }
                CameraCaptureSession cameraCaptureSession3 = this.qLLw0g;
                if (cameraCaptureSession3 != null) {
                    cameraCaptureSession3.capture(builderCreateCaptureRequest.build(), new N1vNRFSd(), null);
                }
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void sVizei() {
        m7KrVcu();
        if (this.aXYSYCVY.isAvailable()) {
            oyaOvpOs(this.aXYSYCVY.getWidth(), this.aXYSYCVY.getHeight());
        } else {
            this.aXYSYCVY.setSurfaceTextureListener(this.bsO5Vo);
        }
    }

    public final int sgXstV() {
        return this.oyaOvpOs;
    }

    public final void uTIfLNK0(LksRT6 flash) {
        CaptureRequest.Builder builder;
        Intrinsics.checkNotNullParameter(flash, "flash");
        try {
            this.uYRSwDm = flash;
            if (!this.aXYSYCVY.getContext().getPackageManager().hasSystemFeature("android.hardware.camera.flash") || (builder = this.q1ORKN) == null) {
                return;
            }
            Intrinsics.checkNotNull(builder);
            yxejkub(builder, true);
        } catch (Exception unused) {
        }
    }

    public final void uYRSwDm(CaptureRequest.Builder builder) {
        if (Build.VERSION.SDK_INT > 28) {
            builder.set(CaptureRequest.FLASH_MODE, 2);
        } else {
            builder.set(CaptureRequest.FLASH_MODE, 2);
        }
    }

    public final void yxejkub(CaptureRequest.Builder builder, boolean z10) {
        if (z10) {
            builder.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 1);
        }
        int i10 = AAnYcst.eszJ2B0a[this.uYRSwDm.ordinal()];
        if (i10 == 1) {
            uYRSwDm(builder);
        } else if (i10 != 2) {
            builder.set(CaptureRequest.FLASH_MODE, 0);
        } else {
            builder.set(CaptureRequest.CONTROL_AE_MODE, 2);
        }
    }
}
