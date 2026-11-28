package net.one97.paytm.nativesdk.paymethods.viewmodel;

import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.Q5YIo;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\u0005J\u0013\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/viewmodel/TranscationViewModel;", "Landroidx/lifecycle/Q5YIo;", "", "transcationStatus", "<init>", "(Ljava/lang/String;)V", "response", "", "handleResponse", "Landroidx/lifecycle/AfGFIA;", "Lnet/one97/paytm/nativesdk/paymethods/viewmodel/TranscationStatus;", "getOrderStatusLiveData", "()Landroidx/lifecycle/AfGFIA;", "Ljava/lang/String;", "getTranscationStatus", "()Ljava/lang/String;", "transcationStatusData", "Landroidx/lifecycle/AfGFIA;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TranscationViewModel extends Q5YIo {
    public static final int $stable = 8;
    private final String transcationStatus;
    private final AfGFIA transcationStatusData;

    public TranscationViewModel(String transcationStatus) {
        Intrinsics.checkNotNullParameter(transcationStatus, "transcationStatus");
        this.transcationStatus = transcationStatus;
        this.transcationStatusData = new AfGFIA();
        handleResponse(transcationStatus);
    }

    /* JADX INFO: renamed from: getOrderStatusLiveData, reason: from getter */
    public final AfGFIA getTranscationStatusData() {
        return this.transcationStatusData;
    }

    public final String getTranscationStatus() {
        return this.transcationStatus;
    }

    public final void handleResponse(String response) {
        Intrinsics.checkNotNullParameter(response, "response");
        String upperCase = response.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        if (Intrinsics.areEqual(upperCase, "TXN_SUCCESS")) {
            this.transcationStatusData.setValue(TranscationStatus.TXN_SUCCESS);
        } else if (Intrinsics.areEqual(upperCase, "TXN_FAILURE")) {
            this.transcationStatusData.setValue(TranscationStatus.TXN_FAILURE);
        } else {
            this.transcationStatusData.setValue(TranscationStatus.PENDING);
        }
    }
}
