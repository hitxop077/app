package f6qhq1i;

import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.SFMiYa;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.VaiTyLF;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class N1vNRFSd {
    public static final Q5YIo aXYSYCVY(KClass kClass, VaiTyLF vaiTyLF, String str, KpPYc30.RFQ3AA8 rfq3aa8, giothpj5.MY3jR mY3jR, SFMiYa sFMiYa, int i10, int i11) {
        if ((i11 & 2) != 0 && (vaiTyLF = AAnYcst.eszJ2B0a.eLbhX59K(sFMiYa, 6)) == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        if ((i11 & 4) != 0) {
            str = null;
        }
        if ((i11 & 8) != 0) {
            rfq3aa8 = null;
        }
        if ((i11 & 16) != 0) {
            mY3jR = vaiTyLF instanceof androidx.lifecycle.SFMiYa ? ((androidx.lifecycle.SFMiYa) vaiTyLF).getDefaultViewModelCreationExtras() : giothpj5.MY3jR.AAnYcst.eLbhX59K;
        }
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(1673618944, i10, -1, "androidx.lifecycle.viewmodel.compose.viewModel (ViewModel.kt:105)");
        }
        Q5YIo q5YIoEszJ2B0a = LNd998w.eszJ2B0a(vaiTyLF, kClass, str, rfq3aa8, mY3jR);
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        return q5YIoEszJ2B0a;
    }

    public static final Q5YIo eszJ2B0a(VaiTyLF vaiTyLF, KClass kClass, String str, KpPYc30.RFQ3AA8 rfq3aa8, giothpj5.MY3jR mY3jR) {
        KpPYc30 kpPYc30EszJ2B0a;
        if (rfq3aa8 != null) {
            kpPYc30EszJ2B0a = KpPYc30.aXYSYCVY.eszJ2B0a(vaiTyLF.getViewModelStore(), rfq3aa8, mY3jR);
        } else {
            kpPYc30EszJ2B0a = vaiTyLF instanceof androidx.lifecycle.SFMiYa ? KpPYc30.aXYSYCVY.eszJ2B0a(vaiTyLF.getViewModelStore(), ((androidx.lifecycle.SFMiYa) vaiTyLF).getDefaultViewModelProviderFactory(), mY3jR) : KpPYc30.AAnYcst.zDWsfFRp(KpPYc30.aXYSYCVY, vaiTyLF, null, null, 6, null);
        }
        return str != null ? kpPYc30EszJ2B0a.eLbhX59K(str, kClass) : kpPYc30EszJ2B0a.zDWsfFRp(kClass);
    }
}
