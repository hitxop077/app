package W6;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.hardware.Camera;
import android.util.Size;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR {
    public final Integer aXYSYCVY;
    public final String eLbhX59K;
    public final AAnYcst eszJ2B0a;
    public final int[] zDWsfFRp;

    /* JADX INFO: renamed from: W6.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0218MY3jR implements RFQ3AA8 {
        public static final C0219MY3jR zDWsfFRp = new C0219MY3jR(null);
        public final p101d7.MY3jR aXYSYCVY;
        public final p071c7.AAnYcst eLbhX59K;
        public final p011a7.MY3jR eszJ2B0a;

        /* JADX INFO: renamed from: W6.MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0219MY3jR {
            public /* synthetic */ C0219MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public C0219MY3jR() {
            }
        }

        public C0218MY3jR(p011a7.MY3jR cameraSpecification, p071c7.AAnYcst.InterfaceC0782AAnYcst cameraPreferenceStoreFactory) {
            Intrinsics.checkNotNullParameter(cameraSpecification, "cameraSpecification");
            Intrinsics.checkNotNullParameter(cameraPreferenceStoreFactory, "cameraPreferenceStoreFactory");
            this.eszJ2B0a = cameraSpecification;
            this.aXYSYCVY = new p101d7.MY3jR("CameraConfiguration");
            this.eLbhX59K = cameraPreferenceStoreFactory.oZ7qYn(1);
        }

        /* JADX WARN: Code duplicated, block: B:24:0x00cd  */
        public final MY3jR aXYSYCVY(Camera camera, p011a7.MY3jR mY3jR, p071c7.AAnYcst aAnYcst) {
            Camera camera2;
            AAnYcst aAnYcst2;
            Object objM429constructorimpl;
            Integer numValueOf;
            long jCurrentTimeMillis = System.currentTimeMillis();
            Size sizeAXYSYCVY = mY3jR.aXYSYCVY();
            AAnYcst aAnYcstZDWsfFRp = aAnYcst.zDWsfFRp(sizeAXYSYCVY);
            if (aAnYcstZDWsfFRp != null) {
                aAnYcst.aXYSYCVY.aXYSYCVY("getOrComputeCameraSize: returned " + aAnYcstZDWsfFRp + " from cache");
                aAnYcst2 = aAnYcstZDWsfFRp;
                camera2 = camera;
            } else {
                camera2 = camera;
                AAnYcst aAnYcstOsx7Pl0E = osx7Pl0E(camera2, sizeAXYSYCVY);
                aAnYcst.aXYSYCVY.aXYSYCVY("getOrComputeCameraSize: computed " + aAnYcstOsx7Pl0E + " and persisting");
                aAnYcst.dUI84(aAnYcstOsx7Pl0E, sizeAXYSYCVY);
                aAnYcst2 = aAnYcstOsx7Pl0E;
            }
            String strIvfTYNl = aAnYcst.ivfTYNl();
            if (strIvfTYNl != null) {
                aAnYcst.aXYSYCVY.aXYSYCVY("getOrComputeFocusMode: returned " + strIvfTYNl + " from cache");
            } else {
                strIvfTYNl = zDWsfFRp(camera);
                aAnYcst.aXYSYCVY.aXYSYCVY("getOrComputeFocusMode: computed " + strIvfTYNl + " and persisting");
                aAnYcst.oZ7qYn(strIvfTYNl);
            }
            String str = strIvfTYNl;
            try {
                Result.Companion companion = Result.INSTANCE;
                M6.MY3jR.RFQ3AA8 rfq3aa8EszJ2B0a = mY3jR.eszJ2B0a();
                if (rfq3aa8EszJ2B0a != null) {
                    int value = (int) rfq3aa8EszJ2B0a.getValue();
                    Camera.Parameters parameters = camera2.getParameters();
                    if (!parameters.isZoomSupported()) {
                        parameters = null;
                    }
                    if (parameters != null) {
                        int maxZoom = parameters.getMaxZoom();
                        numValueOf = Integer.valueOf(value);
                        if (numValueOf.intValue() > maxZoom) {
                            numValueOf = null;
                        }
                    } else {
                        numValueOf = null;
                    }
                } else {
                    numValueOf = null;
                }
                objM429constructorimpl = Result.m429constructorimpl(numValueOf);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            Integer num = (Integer) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
            int[] iArrOsx7Pl0E = aAnYcst.osx7Pl0E();
            if (iArrOsx7Pl0E != null) {
                aAnYcst.aXYSYCVY.aXYSYCVY("getOrComputeFps: returned " + iArrOsx7Pl0E + " from cache");
            } else {
                iArrOsx7Pl0E = ivfTYNl(camera);
                aAnYcst.aXYSYCVY.aXYSYCVY("getOrComputeFps: computed " + iArrOsx7Pl0E + " and persisting");
                aAnYcst.rjljd6i(iArrOsx7Pl0E);
            }
            MY3jR mY3jR2 = new MY3jR(aAnYcst2, num, str, iArrOsx7Pl0E, null);
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            this.aXYSYCVY.aXYSYCVY("Total Time for configuration computation = " + jCurrentTimeMillis2 + "ms");
            return mY3jR2;
        }

        public final List eLbhX59K(Camera camera) {
            Intrinsics.checkNotNullParameter(camera, "camera");
            Camera.Parameters parameters = camera.getParameters();
            List<Camera.Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes();
            List<Camera.Size> supportedPictureSizes = parameters.getSupportedPictureSizes();
            ArrayList arrayList = new ArrayList();
            for (Camera.Size size : supportedPreviewSizes) {
                float f10 = size.width / size.height;
                for (Camera.Size size2 : supportedPictureSizes) {
                    if (Math.abs(f10 - (size2.width / size2.height)) < 0.1d) {
                        Intrinsics.checkNotNull(size);
                        arrayList.add(new AAnYcst(size, size2));
                        break;
                    }
                }
            }
            if (arrayList.isEmpty()) {
                for (Camera.Size size3 : supportedPreviewSizes) {
                    Intrinsics.checkNotNull(size3);
                    arrayList.add(new AAnYcst(size3, (Camera.Size) null));
                }
            }
            return arrayList;
        }

        @Override // W6.MY3jR.RFQ3AA8
        public MY3jR eszJ2B0a(Camera camera) {
            Intrinsics.checkNotNullParameter(camera, "camera");
            return aXYSYCVY(camera, this.eszJ2B0a, this.eLbhX59K);
        }

        public final int[] ivfTYNl(Camera camera) {
            int[] iArr = null;
            int i10 = IntCompanionObject.MAX_VALUE;
            for (int[] iArr2 : camera.getParameters().getSupportedPreviewFpsRange()) {
                int iAbs = Math.abs(30000 - iArr2[0]) + Math.abs(30000 - iArr2[1]);
                if (iAbs < i10) {
                    iArr = iArr2;
                    i10 = iAbs;
                }
            }
            return iArr;
        }

        public final AAnYcst osx7Pl0E(Camera camera, Size size) {
            List<AAnYcst> listELbhX59K = eLbhX59K(camera);
            AAnYcst aAnYcst = null;
            float f10 = Float.MAX_VALUE;
            for (AAnYcst aAnYcst2 : listELbhX59K) {
                AAnYcst.C0217MY3jR c0217MY3jRAXYSYCVY = aAnYcst2.aXYSYCVY();
                if (c0217MY3jRAXYSYCVY.aXYSYCVY() >= 400 && c0217MY3jRAXYSYCVY.aXYSYCVY() <= size.getWidth()) {
                    Configuration configuration = Resources.getSystem().getConfiguration();
                    float fAbs = Math.abs((configuration.screenHeightDp / configuration.screenWidthDp) - (c0217MY3jRAXYSYCVY.aXYSYCVY() / c0217MY3jRAXYSYCVY.eszJ2B0a()));
                    if (Math.abs(fAbs - f10) < 0.1d) {
                        if (aAnYcst == null || aAnYcst.aXYSYCVY().aXYSYCVY() < aAnYcst2.aXYSYCVY().aXYSYCVY()) {
                            aAnYcst = aAnYcst2;
                        }
                    } else if (fAbs < f10) {
                        aAnYcst = aAnYcst2;
                        f10 = fAbs;
                    }
                }
            }
            if (aAnYcst == null) {
                int i10 = IntCompanionObject.MAX_VALUE;
                for (AAnYcst aAnYcst3 : listELbhX59K) {
                    AAnYcst.C0217MY3jR c0217MY3jRAXYSYCVY2 = aAnYcst3.aXYSYCVY();
                    int iAbs = Math.abs(c0217MY3jRAXYSYCVY2.eszJ2B0a() - size.getHeight()) + Math.abs(c0217MY3jRAXYSYCVY2.aXYSYCVY() - size.getWidth());
                    if (iAbs < i10) {
                        aAnYcst = aAnYcst3;
                        i10 = iAbs;
                    }
                }
                if (aAnYcst == null) {
                    return (AAnYcst) CollectionsKt.last(listELbhX59K);
                }
            }
            return aAnYcst;
        }

        public final String zDWsfFRp(Camera camera) {
            List<String> supportedFocusModes = camera.getParameters().getSupportedFocusModes();
            if (supportedFocusModes.contains("continuous-picture")) {
                return "continuous-picture";
            }
            if (supportedFocusModes.contains("continuous-video")) {
                return "continuous-video";
            }
            return supportedFocusModes.contains("auto") ? "auto" : "fixed";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        MY3jR eszJ2B0a(Camera camera);
    }

    public /* synthetic */ MY3jR(AAnYcst aAnYcst, Integer num, String str, int[] iArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(aAnYcst, num, str, iArr);
    }

    public final String aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final int[] eLbhX59K() {
        return this.zDWsfFRp;
    }

    public final AAnYcst eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public String toString() {
        String string;
        AAnYcst aAnYcst = this.eszJ2B0a;
        Integer num = this.aXYSYCVY;
        String str = this.eLbhX59K;
        int[] iArr = this.zDWsfFRp;
        if (iArr != null) {
            string = Arrays.toString(iArr);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } else {
            string = null;
        }
        return "CameraConfiguration(cameraSize=" + aAnYcst + ", zoom=" + num + ", focusMode='" + str + "', fps=" + string + ")";
    }

    public final Integer zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public MY3jR(AAnYcst aAnYcst, Integer num, String str, int[] iArr) {
        this.eszJ2B0a = aAnYcst;
        this.aXYSYCVY = num;
        this.eLbhX59K = str;
        this.zDWsfFRp = iArr;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final C0217MY3jR aXYSYCVY;
        public final C0217MY3jR eszJ2B0a;

        /* JADX INFO: renamed from: W6.MY3jR$AAnYcst$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0217MY3jR {
            public final int aXYSYCVY;
            public final int eszJ2B0a;

            public C0217MY3jR(int i10, int i11) {
                this.eszJ2B0a = i10;
                this.aXYSYCVY = i11;
            }

            public final int aXYSYCVY() {
                return this.eszJ2B0a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0217MY3jR)) {
                    return false;
                }
                C0217MY3jR c0217MY3jR = (C0217MY3jR) obj;
                return this.eszJ2B0a == c0217MY3jR.eszJ2B0a && this.aXYSYCVY == c0217MY3jR.aXYSYCVY;
            }

            public final int eszJ2B0a() {
                return this.aXYSYCVY;
            }

            public int hashCode() {
                return (Integer.hashCode(this.eszJ2B0a) * 31) + Integer.hashCode(this.aXYSYCVY);
            }

            public String toString() {
                return "Size(width=" + this.eszJ2B0a + ", height=" + this.aXYSYCVY + ")";
            }
        }

        public AAnYcst(Camera.Size previewSize, Camera.Size size) {
            Intrinsics.checkNotNullParameter(previewSize, "previewSize");
            this.eszJ2B0a = new C0217MY3jR(previewSize.width, previewSize.height);
            this.aXYSYCVY = size != null ? new C0217MY3jR(size.width, size.height) : null;
        }

        public final C0217MY3jR aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!Intrinsics.areEqual(AAnYcst.class, obj != null ? obj.getClass() : null)) {
                return false;
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.paytm.scanosaur.camera.parameters.CameraConfiguration.CameraSizePair");
            AAnYcst aAnYcst = (AAnYcst) obj;
            if (Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a)) {
                return Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY);
            }
            return false;
        }

        public final C0217MY3jR eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            int iHashCode = this.eszJ2B0a.hashCode() * 31;
            C0217MY3jR c0217MY3jR = this.aXYSYCVY;
            return iHashCode + (c0217MY3jR != null ? c0217MY3jR.hashCode() : 0);
        }

        public String toString() {
            return "CameraSizePair(preview=" + this.eszJ2B0a + ", picture=" + this.aXYSYCVY + ")";
        }

        public AAnYcst(C0217MY3jR previewSize, C0217MY3jR c0217MY3jR) {
            Intrinsics.checkNotNullParameter(previewSize, "previewSize");
            this.eszJ2B0a = previewSize;
            this.aXYSYCVY = c0217MY3jR;
        }
    }
}
