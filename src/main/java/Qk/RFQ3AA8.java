package Qk;

import android.content.Context;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.ui.JQAVH;
import com.paytm.utility.imagelib.VVpVRy;
import com.paytm.utility.imagelib.compose.HicDZW;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.utils.PI2oT3rO;
import net.one97.paytm.utils.UtilityDataProviderImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class RFQ3AA8 implements Tc.AAnYcst {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public static final VVpVRy.MY3jR.C1237MY3jR dUI84(p046bd.MY3jR mY3jR, Context it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(it2), mY3jR.eLbhX59K(), null, 2, null).rD35B(true).bJd1xA(mY3jR.dUI84(), mY3jR.ivfTYNl());
    }

    @Override // Tc.AAnYcst
    public void aXYSYCVY(JQAVH modifier, final p046bd.MY3jR imageConfig, Function3 function3, Function3 errorPlaceholder, SFMiYa sFMiYa, int i10) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(imageConfig, "imageConfig");
        Function3 placeholder = function3;
        Intrinsics.checkNotNullParameter(placeholder, "placeholder");
        Intrinsics.checkNotNullParameter(errorPlaceholder, "errorPlaceholder");
        sFMiYa.rJCQt16(35278966);
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(35278966, i10, -1, "net.one97.paytm.pods.PodsDataProviderImpl.LoadImage (PodsDataProviderImpl.kt:55)");
        }
        HicDZW hicDZW = HicDZW.eszJ2B0a;
        sFMiYa.rJCQt16(-1704236392);
        boolean z10 = (((i10 & 112) ^ 48) > 32 && sFMiYa.aNB31q(imageConfig)) || (i10 & 48) == 32;
        Object objSgXstV = sFMiYa.sgXstV();
        if (z10 || objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new Function1() { // from class: Qk.AAnYcst
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RFQ3AA8.dUI84(imageConfig, (Context) obj);
                }
            };
            sFMiYa.z3luKc(objSgXstV);
        }
        Function1 function1 = (Function1) objSgXstV;
        sFMiYa.uYRSwDm();
        String strEszJ2B0a = imageConfig.eszJ2B0a();
        if (imageConfig.osx7Pl0E()) {
            placeholder = Qk.MY3jR.eszJ2B0a.eszJ2B0a();
        }
        hicDZW.mTWLV(function1, strEszJ2B0a, modifier, placeholder, errorPlaceholder, null, null, 0.0f, null, null, sFMiYa, ((i10 << 6) & 896) | ((i10 << 3) & 57344), HicDZW.aXYSYCVY, 992);
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
    }

    @Override // Tc.AAnYcst
    public void eLbhX59K(Context context, String category, String action, String str, ArrayList arrayList, String str2, String str3, ArrayList arrayList2, String searchTerm) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(searchTerm, "searchTerm");
        new UtilityDataProviderImpl().aXYSYCVY(context, category, action, str, arrayList, str2, str3, arrayList2);
    }

    @Override // Tc.AAnYcst
    public boolean eszJ2B0a(String key, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        return GTMLoader.pGHyP().mK94T(key, z10);
    }

    @Override // Tc.AAnYcst
    public void ivfTYNl(Tc.MY3jR hawkEyeModel) {
        Intrinsics.checkNotNullParameter(hawkEyeModel, "hawkEyeModel");
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.tV9jQB5(hawkEyeModel.ivfTYNl());
        n1vNRFSd.hykDcAq(hawkEyeModel.rjljd6i());
        n1vNRFSd.vBYu1(hawkEyeModel.zPJpxWz());
        n1vNRFSd.iqeJCB(hawkEyeModel.dUI84());
        n1vNRFSd.pIeOLUO0(hawkEyeModel.eszJ2B0a());
        n1vNRFSd.cNOKsX(hawkEyeModel.aXYSYCVY());
        n1vNRFSd.tF6en9aP(hawkEyeModel.oZ7qYn());
        n1vNRFSd.pe41HzYS(hawkEyeModel.osx7Pl0E());
        n1vNRFSd.aB0u11(hawkEyeModel.eLbhX59K());
        n1vNRFSd.sgCXktTD(hawkEyeModel.zDWsfFRp());
        PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.LocalError.stringValue, CJRJarvisApplication.INSTANCE.aXYSYCVY());
    }

    @Override // Tc.AAnYcst
    public String zDWsfFRp(String key, String defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr(key, defaultValue);
        Intrinsics.checkNotNull(strKHUok5hr);
        return strKHUok5hr;
    }
}
