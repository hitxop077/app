package net.one97.paytm.phoenix.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toCameraState", "Lnet/one97/paytm/phoenix/data/CameraState;", "Lnet/one97/paytm/phoenix/data/CameraRequestModel;", "phoenix_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CameraRequestModelKt {
    public static final CameraState toCameraState(CameraRequestModel cameraRequestModel) {
        Intrinsics.checkNotNullParameter(cameraRequestModel, "<this>");
        return new CameraState(cameraRequestModel.getLensFacing());
    }
}
