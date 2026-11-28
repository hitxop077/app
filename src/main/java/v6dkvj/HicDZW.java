package v6dkvj;

import android.os.Parcel;
import com.google.android.gms.common.moduleinstall.ModuleInstallStatusUpdate;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class HicDZW extends ir9vwy.AAnYcst implements JQAVH {
    public HicDZW() {
        super("com.google.android.gms.common.moduleinstall.internal.IModuleInstallStatusListener");
    }

    @Override // ir9vwy.AAnYcst
    public final boolean ouycaSm(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            return false;
        }
        ModuleInstallStatusUpdate moduleInstallStatusUpdate = (ModuleInstallStatusUpdate) ir9vwy.RFQ3AA8.eszJ2B0a(parcel, ModuleInstallStatusUpdate.CREATOR);
        ir9vwy.RFQ3AA8.aXYSYCVY(parcel);
        gGesuy64(moduleInstallStatusUpdate);
        return true;
    }
}
