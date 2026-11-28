package n0wir8t;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.media.ImageReader;
import android.media.MediaCodec;
import android.os.Bundle;
import android.util.Size;
import android.view.SurfaceHolder;
import androidx.camera.camera2.internal.compat.CWlPQz9u;
import androidx.camera.camera2.internal.compat.GMtmhHQ;
import androidx.camera.core.impl.EzDLb;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nuw20tz.BcXKTU;
import w1kfa9.S104V;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XR9Xco implements knkelhif.MY3jR {
    public final Lazy dUI84;
    public final Context eLbhX59K;
    public final CWlPQz9u ivfTYNl;
    public final Lazy oZ7qYn;
    public final Lazy osx7Pl0E;
    public final Lazy rjljd6i;
    public final String zDWsfFRp;
    public final Lazy zPJpxWz;
    public static final RFQ3AA8 qLLw0g = new RFQ3AA8(null);
    public static final AAnYcst q1ORKN = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends CameraCaptureSession.StateCallback {
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(CameraCaptureSession p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(CameraCaptureSession p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public /* synthetic */ RFQ3AA8(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public RFQ3AA8() {
        }
    }

    public XR9Xco(Context context, String cameraId, CWlPQz9u cameraManagerCompat) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        Intrinsics.checkNotNullParameter(cameraManagerCompat, "cameraManagerCompat");
        this.eLbhX59K = context;
        this.zDWsfFRp = cameraId;
        this.ivfTYNl = cameraManagerCompat;
        this.osx7Pl0E = LazyKt.lazy(new Function0() { // from class: n0wir8t.Gyx10a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return XR9Xco.zPJpxWz(this.njNibPNp);
            }
        });
        this.dUI84 = LazyKt.lazy(new Function0() { // from class: n0wir8t.NUIvmoc
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return XR9Xco.qLLw0g(this.njNibPNp);
            }
        });
        this.oZ7qYn = LazyKt.lazy(new Function0() { // from class: n0wir8t.O5Z56VT6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return XR9Xco.rjljd6i(this.njNibPNp);
            }
        });
        this.rjljd6i = LazyKt.lazy(new Function0() { // from class: n0wir8t.AXWzg4r
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return XR9Xco.uTIfLNK0(this.njNibPNp);
            }
        });
        this.zPJpxWz = LazyKt.lazy(new Function0() { // from class: n0wir8t.JmXmcSi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(XR9Xco.n84TFkA9(this.njNibPNp));
            }
        });
    }

    public static final boolean n84TFkA9(XR9Xco xR9Xco) {
        return Intrinsics.areEqual(xR9Xco.rtsRj(), Boolean.FALSE);
    }

    public static final CameraDevice.CameraDeviceSetup qLLw0g(XR9Xco xR9Xco) {
        if (xR9Xco.ivfTYNl.rjljd6i().isCameraDeviceSetupSupported(xR9Xco.zDWsfFRp)) {
            return xR9Xco.ivfTYNl.rjljd6i().getCameraDeviceSetup(xR9Xco.zDWsfFRp);
        }
        return null;
    }

    public static final GMtmhHQ rjljd6i(XR9Xco xR9Xco) throws nuw20tz.XR9Xco {
        try {
            GMtmhHQ gMtmhHQELbhX59K = xR9Xco.ivfTYNl.eLbhX59K(xR9Xco.zDWsfFRp);
            Intrinsics.checkNotNull(gMtmhHQELbhX59K);
            return gMtmhHQELbhX59K;
        } catch (androidx.camera.camera2.internal.compat.GU39Hcg e10) {
            throw S104V.eszJ2B0a(e10);
        }
    }

    public static final DynamicRangeProfiles uTIfLNK0(XR9Xco xR9Xco) {
        return n31mu2.XbU7b.eszJ2B0a(xR9Xco.yxejkub()).zDWsfFRp();
    }

    public static final d0jit6e.N1vNRFSd zPJpxWz(XR9Xco xR9Xco) {
        return new d0jit6e.XbU7b(xR9Xco.eLbhX59K).eszJ2B0a(xR9Xco.zDWsfFRp);
    }

    public final MY3jR bsO5Vo(EzDLb.XbU7b xbU7b) {
        long j10;
        Class clsDUI84 = xbU7b.osx7Pl0E().dUI84();
        if (Intrinsics.areEqual(clsDUI84, MediaCodec.class)) {
            j10 = 65536;
        } else if (Intrinsics.areEqual(clsDUI84, SurfaceHolder.class)) {
            j10 = 2048;
        } else {
            j10 = Intrinsics.areEqual(clsDUI84, SurfaceTexture.class) ? 256L : 0L;
        }
        long j11 = j10;
        BcXKTU.eszJ2B0a("FeatureCombinationQueryImpl", "toConcreteOutputConfiguration: surface containerClass = " + xbU7b.osx7Pl0E().dUI84() + ", usageFlag = " + j11);
        ImageReader imageReaderNewInstance = ImageReader.newInstance(xbU7b.osx7Pl0E().oZ7qYn().getWidth(), xbU7b.osx7Pl0E().oZ7qYn().getHeight(), xbU7b.osx7Pl0E().rjljd6i(), 1, j11);
        Intrinsics.checkNotNullExpressionValue(imageReaderNewInstance, "newInstance(...)");
        return new MY3jR(new OutputConfiguration(imageReaderNewInstance.getSurface()), imageReaderNewInstance);
    }

    public final String c1pvtY(EzDLb ezDLb) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("sessionParameters=[");
        sb2.append("fpsRange=" + ezDLb.ivfTYNl());
        sb2.append(", previewStabilizationMode=" + ezDLb.qLLw0g().oZ7qYn());
        sb2.append("], ");
        sb2.append("outputConfigurations=[");
        List listRjljd6i = ezDLb.rjljd6i();
        Intrinsics.checkNotNullExpressionValue(listRjljd6i, "getOutputConfigs(...)");
        int i10 = 0;
        for (Object obj : listRjljd6i) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            EzDLb.XbU7b xbU7b = (EzDLb.XbU7b) obj;
            if (i10 != 0) {
                sb2.append(",");
            }
            sb2.append("{format=" + xbU7b.osx7Pl0E().rjljd6i() + ", size=" + xbU7b.osx7Pl0E().oZ7qYn() + ", dynamicRange=" + xbU7b.aXYSYCVY() + ", class=" + xbU7b.osx7Pl0E().dUI84() + '}');
            i10 = i11;
        }
        sb2.append("]");
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // knkelhif.MY3jR
    public boolean eszJ2B0a(EzDLb sessionConfig) throws Exception {
        Intrinsics.checkNotNullParameter(sessionConfig, "sessionConfig");
        List listQ1ORKN = q1ORKN(sessionConfig);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listQ1ORKN, 10));
        Iterator it2 = listQ1ORKN.iterator();
        while (it2.hasNext()) {
            arrayList.add(((MY3jR) it2.next()).eszJ2B0a());
        }
        SessionConfiguration sessionConfigurationUYRSwDm = uYRSwDm(arrayList, sessionConfig);
        if (sessionConfigurationUYRSwDm == null) {
            return false;
        }
        int iEszJ2B0a = rJCQt16().eszJ2B0a(sessionConfigurationUYRSwDm).eszJ2B0a();
        BcXKTU.eszJ2B0a("FeatureCombinationQueryImpl", "isSupported: supported = " + iEszJ2B0a + " for session config with " + c1pvtY(sessionConfig));
        boolean z10 = iEszJ2B0a == 1;
        Iterator it3 = listQ1ORKN.iterator();
        while (it3.hasNext()) {
            U080F.eszJ2B0a((AutoCloseable) it3.next());
        }
        return z10;
    }

    public final DynamicRangeProfiles jAM6dcNA() {
        return Lx1jI.eszJ2B0a(this.rjljd6i.getValue());
    }

    public final CameraDevice.CameraDeviceSetup mTWLV() {
        return Bv3FS.eszJ2B0a(this.dUI84.getValue());
    }

    public final void oZ7qYn(OutputConfiguration outputConfiguration, EzDLb.XbU7b xbU7b) {
        DynamicRangeProfiles dynamicRangeProfilesJAM6dcNA = jAM6dcNA();
        if (dynamicRangeProfilesJAM6dcNA == null) {
            return;
        }
        Long lEszJ2B0a = n31mu2.LNd998w.eszJ2B0a(xbU7b.aXYSYCVY(), dynamicRangeProfilesJAM6dcNA);
        if (lEszJ2B0a == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        outputConfiguration.setDynamicRangeProfile(lEszJ2B0a.longValue());
    }

    public final boolean oyaOvpOs() {
        return ((Boolean) this.zPJpxWz.getValue()).booleanValue();
    }

    public final List q1ORKN(EzDLb ezDLb) {
        MY3jR mY3jRBsO5Vo;
        List listRjljd6i = ezDLb.rjljd6i();
        Intrinsics.checkNotNullExpressionValue(listRjljd6i, "getOutputConfigs(...)");
        List<EzDLb.XbU7b> list = listRjljd6i;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (EzDLb.XbU7b xbU7b : list) {
            if (oyaOvpOs()) {
                Intrinsics.checkNotNull(xbU7b);
                mY3jRBsO5Vo = sMxPLer(xbU7b);
            } else {
                Intrinsics.checkNotNull(xbU7b);
                mY3jRBsO5Vo = bsO5Vo(xbU7b);
            }
            if (xbU7b.osx7Pl0E().dUI84() != null) {
                oZ7qYn(mY3jRBsO5Vo.eszJ2B0a(), xbU7b);
            }
            arrayList.add(mY3jRBsO5Vo);
        }
        return arrayList;
    }

    public final d0jit6e.N1vNRFSd rJCQt16() {
        return (d0jit6e.N1vNRFSd) this.osx7Pl0E.getValue();
    }

    public final Boolean rtsRj() {
        try {
            ServiceInfo[] serviceInfoArr = this.eLbhX59K.getPackageManager().getPackageInfo(this.eLbhX59K.getPackageName(), 132).services;
            if (serviceInfoArr == null) {
                return Boolean.FALSE;
            }
            Iterator it2 = ArrayIteratorKt.iterator(serviceInfoArr);
            while (it2.hasNext()) {
                Bundle bundle = ((ServiceInfo) it2.next()).metaData;
                if (bundle != null && bundle.getString("androidx.camera.featurecombinationquery.PLAY_SERVICES_IMPL_PROVIDER_KEY") != null) {
                    return Boolean.TRUE;
                }
            }
            return Boolean.FALSE;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public final MY3jR sMxPLer(EzDLb.XbU7b xbU7b) {
        OutputConfiguration outputConfigurationEszJ2B0a;
        Class clsDUI84 = xbU7b.osx7Pl0E().dUI84();
        BcXKTU.eszJ2B0a("FeatureCombinationQueryImpl", "toDeferredOutputConfiguration: surface containerClass = " + xbU7b.osx7Pl0E().dUI84());
        if (clsDUI84 != null) {
            n0wir8t.RFQ3AA8.eszJ2B0a();
            Size sizeOZ7qYn = xbU7b.osx7Pl0E().oZ7qYn();
            if (sizeOZ7qYn == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            outputConfigurationEszJ2B0a = VVpVRy.eszJ2B0a(sizeOZ7qYn, clsDUI84);
        } else {
            n0wir8t.RFQ3AA8.eszJ2B0a();
            outputConfigurationEszJ2B0a = SFMiYa.eszJ2B0a(xbU7b.osx7Pl0E().rjljd6i(), xbU7b.osx7Pl0E().oZ7qYn());
        }
        return new MY3jR(outputConfigurationEszJ2B0a, null, 2, 0 == true ? 1 : 0);
    }

    public final SessionConfiguration uYRSwDm(List list, EzDLb ezDLb) {
        N1vNRFSd.eszJ2B0a();
        SessionConfiguration sessionConfigurationEszJ2B0a = LNd998w.eszJ2B0a(0, list, dqrdahh.MY3jR.eszJ2B0a(), q1ORKN);
        CameraDevice.CameraDeviceSetup cameraDeviceSetupMTWLV = mTWLV();
        if (cameraDeviceSetupMTWLV == null) {
            return null;
        }
        CaptureRequest.Builder builderCreateCaptureRequest = cameraDeviceSetupMTWLV.createCaptureRequest(ezDLb.mTWLV());
        builderCreateCaptureRequest.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, ezDLb.ivfTYNl());
        if (ezDLb.qLLw0g().oZ7qYn() == 2) {
            builderCreateCaptureRequest.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 2);
        }
        sessionConfigurationEszJ2B0a.setSessionParameters(builderCreateCaptureRequest.build());
        return sessionConfigurationEszJ2B0a;
    }

    public final GMtmhHQ yxejkub() {
        return (GMtmhHQ) this.oZ7qYn.getValue();
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class MY3jR implements AutoCloseable {
        public final OutputConfiguration njNibPNp;
        public final ImageReader vo5p9AUA;

        public MY3jR(OutputConfiguration value, ImageReader imageReader) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.njNibPNp = value;
            this.vo5p9AUA = imageReader;
        }

        @Override // java.lang.AutoCloseable
        public void close() {
            ImageReader imageReader = this.vo5p9AUA;
            if (imageReader != null) {
                imageReader.close();
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.njNibPNp, mY3jR.njNibPNp) && Intrinsics.areEqual(this.vo5p9AUA, mY3jR.vo5p9AUA);
        }

        public final OutputConfiguration eszJ2B0a() {
            return this.njNibPNp;
        }

        public int hashCode() {
            int iHashCode = this.njNibPNp.hashCode() * 31;
            ImageReader imageReader = this.vo5p9AUA;
            return iHashCode + (imageReader == null ? 0 : imageReader.hashCode());
        }

        public String toString() {
            return "CloseableOutputConfiguration(value=" + this.njNibPNp + ", backingImageReader=" + this.vo5p9AUA + ')';
        }

        public /* synthetic */ MY3jR(OutputConfiguration outputConfiguration, ImageReader imageReader, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(outputConfiguration, (i10 & 2) != 0 ? null : imageReader);
        }
    }
}
