package w1kfa9;

import android.hardware.camera2.CameraManager;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class CadWAic extends androidx.camera.core.impl.AAnYcst {
    public static final MY3jR rjljd6i = new MY3jR(null);
    public final Executor dUI84;
    public CameraManager.AvailabilityCallback oZ7qYn;
    public final androidx.camera.camera2.internal.compat.CWlPQz9u osx7Pl0E;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends CameraManager.AvailabilityCallback {
        public AAnYcst() {
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraAccessPrioritiesChanged() {
            CadWAic cadWAic = CadWAic.this;
            cadWAic.mTWLV(cadWAic.aXYSYCVY());
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraAvailable(String cameraId) {
            Intrinsics.checkNotNullParameter(cameraId, "cameraId");
            CadWAic cadWAic = CadWAic.this;
            cadWAic.mTWLV(cadWAic.aXYSYCVY());
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraUnavailable(String cameraId) {
            Intrinsics.checkNotNullParameter(cameraId, "cameraId");
            CadWAic cadWAic = CadWAic.this;
            cadWAic.mTWLV(cadWAic.aXYSYCVY());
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CadWAic(List initialCameraIds, androidx.camera.camera2.internal.compat.CWlPQz9u cameraManager, Executor systemCallbackExecutor) {
        super(initialCameraIds);
        Intrinsics.checkNotNullParameter(initialCameraIds, "initialCameraIds");
        Intrinsics.checkNotNullParameter(cameraManager, "cameraManager");
        Intrinsics.checkNotNullParameter(systemCallbackExecutor, "systemCallbackExecutor");
        this.osx7Pl0E = cameraManager;
        this.dUI84 = systemCallbackExecutor;
    }

    public static final Object uYRSwDm(final CadWAic cadWAic, final androidx.concurrent.futures.RFQ3AA8.MY3jR completer) {
        Intrinsics.checkNotNullParameter(completer, "completer");
        cadWAic.dUI84.execute(new Runnable() { // from class: w1kfa9.XaeRKn
            @Override // java.lang.Runnable
            public final void run() {
                CadWAic.yxejkub(this.njNibPNp, completer);
            }
        });
        return "FetchData for CameraAvailability";
    }

    public static final void yxejkub(CadWAic cadWAic, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        try {
            String[] strArrZDWsfFRp = cadWAic.osx7Pl0E.zDWsfFRp();
            Intrinsics.checkNotNullExpressionValue(strArrZDWsfFRp, "getCameraIdList(...)");
            ArrayList arrayList = new ArrayList(strArrZDWsfFRp.length);
            for (String str : strArrZDWsfFRp) {
                nuw20tz.O5Z56VT6.MY3jR mY3jR2 = nuw20tz.O5Z56VT6.eLbhX59K;
                Intrinsics.checkNotNull(str);
                arrayList.add(nuw20tz.O5Z56VT6.MY3jR.zDWsfFRp(mY3jR2, str, null, null, 6, null));
            }
            CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null);
            cadWAic.oZ7qYn(arrayList);
            mY3jR.eLbhX59K(arrayList);
        } catch (androidx.camera.camera2.internal.compat.GU39Hcg e10) {
            nuw20tz.XR9Xco xR9XcoEszJ2B0a = S104V.eszJ2B0a(e10);
            Intrinsics.checkNotNullExpressionValue(xR9XcoEszJ2B0a, "createFrom(...)");
            cadWAic.rjljd6i(xR9XcoEszJ2B0a);
            mY3jR.osx7Pl0E(xR9XcoEszJ2B0a);
        }
    }

    @Override // androidx.camera.core.impl.Sk4GIh
    public kh5243.N1vNRFSd aXYSYCVY() {
        kh5243.N1vNRFSd n1vNRFSdEszJ2B0a = androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: w1kfa9.F2eIDhA8
            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                return CadWAic.uYRSwDm(this.eszJ2B0a, mY3jR);
            }
        });
        Intrinsics.checkNotNullExpressionValue(n1vNRFSdEszJ2B0a, "getFuture(...)");
        return n1vNRFSdEszJ2B0a;
    }

    @Override // androidx.camera.core.impl.AAnYcst
    public void dUI84() {
        CameraManager.AvailabilityCallback availabilityCallback = this.oZ7qYn;
        if (availabilityCallback != null) {
            try {
                this.osx7Pl0E.oZ7qYn(availabilityCallback);
                Unit unit = Unit.INSTANCE;
            } catch (Exception unused) {
            } finally {
                this.oZ7qYn = null;
            }
        }
    }

    public final void mTWLV(kh5243.N1vNRFSd n1vNRFSd) {
        z4yzqcs.SFMiYa.mK94T(n1vNRFSd);
    }

    @Override // androidx.camera.core.impl.AAnYcst
    public void osx7Pl0E() {
        if (this.oZ7qYn != null) {
            dUI84();
        }
        AAnYcst aAnYcst = new AAnYcst();
        this.oZ7qYn = aAnYcst;
        androidx.camera.camera2.internal.compat.CWlPQz9u cWlPQz9u = this.osx7Pl0E;
        Executor executor = this.dUI84;
        Intrinsics.checkNotNull(aAnYcst);
        cWlPQz9u.dUI84(executor, aAnYcst);
        mTWLV(aXYSYCVY());
    }
}
