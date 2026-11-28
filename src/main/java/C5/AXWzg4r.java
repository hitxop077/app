package C5;

import com.paytm.integrity.model.IntegrityPayload;
import com.paytm.integrity.model.IntegrityResultPayload;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AXWzg4r implements e7.MY3jR.AAnYcst {
    public final /* synthetic */ kotlinx.coroutines.VI3TfJlk aXYSYCVY;
    public final /* synthetic */ IntegrityResultPayload eszJ2B0a;

    public AXWzg4r(IntegrityResultPayload integrityResultPayload, kotlinx.coroutines.VI3TfJlk vI3TfJlk) {
        this.eszJ2B0a = integrityResultPayload;
        this.aXYSYCVY = vI3TfJlk;
    }

    @Override // e7.MY3jR.AAnYcst
    public final void aXYSYCVY() {
        MY3jR mY3jR = MY3jR.eszJ2B0a;
        IntegrityPayload integrityPayloadOffline = this.eszJ2B0a.getIntegrityPayloadOffline();
        if (integrityPayloadOffline != null) {
            integrityPayloadOffline.setAppRecognitionVerdict("PLAY_RECOGNIZED");
        }
        System.currentTimeMillis();
        NUIvmoc.zDWsfFRp(",isTempered:false");
        kotlinx.coroutines.VI3TfJlk vI3TfJlk = this.aXYSYCVY;
        Result.Companion companion = Result.INSTANCE;
        vI3TfJlk.resumeWith(Result.m429constructorimpl(this.eszJ2B0a));
    }

    @Override // e7.MY3jR.AAnYcst
    public final void eszJ2B0a(String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        IntegrityPayload integrityPayloadOffline = this.eszJ2B0a.getIntegrityPayloadOffline();
        if (integrityPayloadOffline != null) {
            integrityPayloadOffline.setAppRecognitionVerdict("UNRECOGNIZED_VERSION");
        }
        MY3jR mY3jR = MY3jR.eszJ2B0a;
        System.currentTimeMillis();
        NUIvmoc.zDWsfFRp(",isTempered:true");
        kotlinx.coroutines.VI3TfJlk vI3TfJlk = this.aXYSYCVY;
        Result.Companion companion = Result.INSTANCE;
        vI3TfJlk.resumeWith(Result.m429constructorimpl(this.eszJ2B0a));
    }
}
