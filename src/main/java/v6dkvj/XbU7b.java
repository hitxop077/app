package v6dkvj;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallIntentResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class XbU7b extends ir9vwy.AAnYcst implements W7Cnq5 {
    public XbU7b() {
        super("com.google.android.gms.common.moduleinstall.internal.IModuleInstallCallbacks");
    }

    @Override // ir9vwy.AAnYcst
    public final boolean ouycaSm(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            Status status = (Status) ir9vwy.RFQ3AA8.eszJ2B0a(parcel, Status.CREATOR);
            ModuleAvailabilityResponse moduleAvailabilityResponse = (ModuleAvailabilityResponse) ir9vwy.RFQ3AA8.eszJ2B0a(parcel, ModuleAvailabilityResponse.CREATOR);
            ir9vwy.RFQ3AA8.aXYSYCVY(parcel);
            rOicYIrx(status, moduleAvailabilityResponse);
        } else if (i10 == 2) {
            Status status2 = (Status) ir9vwy.RFQ3AA8.eszJ2B0a(parcel, Status.CREATOR);
            ModuleInstallResponse moduleInstallResponse = (ModuleInstallResponse) ir9vwy.RFQ3AA8.eszJ2B0a(parcel, ModuleInstallResponse.CREATOR);
            ir9vwy.RFQ3AA8.aXYSYCVY(parcel);
            pGHyP(status2, moduleInstallResponse);
        } else if (i10 == 3) {
            Status status3 = (Status) ir9vwy.RFQ3AA8.eszJ2B0a(parcel, Status.CREATOR);
            ModuleInstallIntentResponse moduleInstallIntentResponse = (ModuleInstallIntentResponse) ir9vwy.RFQ3AA8.eszJ2B0a(parcel, ModuleInstallIntentResponse.CREATOR);
            ir9vwy.RFQ3AA8.aXYSYCVY(parcel);
            d3penA(status3, moduleInstallIntentResponse);
        } else {
            if (i10 != 4) {
                return false;
            }
            Status status4 = (Status) ir9vwy.RFQ3AA8.eszJ2B0a(parcel, Status.CREATOR);
            ir9vwy.RFQ3AA8.aXYSYCVY(parcel);
            jwHWK(status4);
        }
        return true;
    }
}
