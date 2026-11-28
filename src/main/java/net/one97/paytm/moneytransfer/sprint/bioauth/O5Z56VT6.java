package net.one97.paytm.moneytransfer.sprint.bioauth;

import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import com.paytm.android.pd.common.activities.Gje.fhlIYZ;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class O5Z56VT6 implements KpPYc30.RFQ3AA8 {
    public final BioActivationSheetViewModel.LNd998w aXYSYCVY;
    public final VVpVRy eLbhX59K;
    public final p168ff.MY3jR zDWsfFRp;

    public O5Z56VT6(BioActivationSheetViewModel.LNd998w assistedFactory, VVpVRy clientParams, p168ff.MY3jR sheetVariant) {
        Intrinsics.checkNotNullParameter(assistedFactory, "assistedFactory");
        Intrinsics.checkNotNullParameter(clientParams, "clientParams");
        Intrinsics.checkNotNullParameter(sheetVariant, "sheetVariant");
        this.aXYSYCVY = assistedFactory;
        this.eLbhX59K = clientParams;
        this.zDWsfFRp = sheetVariant;
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public Q5YIo create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(BioActivationSheetViewModel.class)) {
            BioActivationSheetViewModel bioActivationSheetViewModelEszJ2B0a = this.aXYSYCVY.eszJ2B0a(this.eLbhX59K, this.zDWsfFRp);
            Intrinsics.checkNotNull(bioActivationSheetViewModelEszJ2B0a, fhlIYZ.MTfEti);
            return bioActivationSheetViewModelEszJ2B0a;
        }
        throw new IllegalArgumentException("Unknown ViewModel class: " + modelClass.getName());
    }
}
