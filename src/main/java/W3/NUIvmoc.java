package W3;

import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFCacheUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class NUIvmoc {

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[p763z6.AAnYcst.values().length];
            try {
                iArr[p763z6.AAnYcst.HIGH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p763z6.AAnYcst.AVERAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p763z6.AAnYcst.LOW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[p763z6.MY3jR.values().length];
            try {
                iArr2[p763z6.MY3jR.UNKNOWN.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[p763z6.MY3jR.LOW.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[p763z6.MY3jR.AVERAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[p763z6.MY3jR.HIGH.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            aXYSYCVY = iArr2;
        }
    }

    public static final boolean aXYSYCVY(String str, int i10) {
        if (str == null || StringsKt.isBlank(str)) {
            return false;
        }
        return com.paytm.android.pd.tomobile.XbU7b.eszJ2B0a.eszJ2B0a(Integer.valueOf(i10), str);
    }

    public static /* synthetic */ String dUI84(Am.N1vNRFSd n1vNRFSd, W7Cnq5 w7Cnq5, p763z6.AAnYcst aAnYcst, p763z6.MY3jR mY3jR, boolean z10, boolean z11, boolean z12, String str, int i10, Object obj) {
        if ((i10 & 32) != 0) {
            z12 = true;
        }
        return osx7Pl0E(n1vNRFSd, w7Cnq5, aAnYcst, mY3jR, z10, z11, z12, (i10 & 64) != 0 ? "" : str);
    }

    public static final boolean eLbhX59K(String str, String paytmQRRegex) {
        Intrinsics.checkNotNullParameter(paytmQRRegex, "paytmQRRegex");
        if (str == null) {
            return false;
        }
        return Pattern.compile(paytmQRRegex, 2).matcher(str).find();
    }

    public static final Lx1jI eszJ2B0a(boolean z10, boolean z11, boolean z12, boolean z13, Bv3FS bv3FS, boolean z14) {
        boolean z15 = z14 || !(bv3FS == Bv3FS.BORDER_AND_BOUNDARY_AND_FALLBACK_FOR_PAYTM_ONLY);
        return new Lx1jI(z10 ? "1" : "0", (z15 && z11 && (!z12 || !z13)) ? "1" : "0", (z15 && z12 && z13) ? "1" : "0", z14 ? "0" : "1");
    }

    public static final Y3.MY3jR ivfTYNl(View view) {
        Object next;
        if (view == null) {
            return null;
        }
        List<Item> items = view.getItems();
        Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
        Iterator<T> it2 = items.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!Intrinsics.areEqual(((Item) next).getTag(), "scan_sf_widget_data"));
        Item item = (Item) next;
        if (item == null) {
            return null;
        }
        SFJsonObject customProperties = item.getCustomProperties();
        return new Y3.MY3jR(customProperties != null ? customProperties.getBoolean("show_sf_widget") : false, item.getCtCampaignId());
    }

    public static final String osx7Pl0E(Am.N1vNRFSd n1vNRFSd, W7Cnq5 scannerAnimManager, p763z6.AAnYcst devicePerformanceClass, p763z6.MY3jR deviceGpuPerfClass, boolean z10, boolean z11, boolean z12, String cameraVersion) {
        boolean zIvfTYNl;
        boolean zOZ7qYn;
        String str;
        Intrinsics.checkNotNullParameter(n1vNRFSd, "<this>");
        Intrinsics.checkNotNullParameter(scannerAnimManager, "scannerAnimManager");
        Intrinsics.checkNotNullParameter(devicePerformanceClass, "devicePerformanceClass");
        Intrinsics.checkNotNullParameter(deviceGpuPerfClass, "deviceGpuPerfClass");
        Intrinsics.checkNotNullParameter(cameraVersion, "cameraVersion");
        String strAXYSYCVY = n1vNRFSd.aXYSYCVY();
        int iELbhX59K = n1vNRFSd.eLbhX59K();
        if (scannerAnimManager.zDWsfFRp()) {
            zIvfTYNl = scannerAnimManager.ivfTYNl();
        } else {
            zIvfTYNl = scannerAnimManager.ivfTYNl() && scannerAnimManager.eLbhX59K();
        }
        if (scannerAnimManager.zDWsfFRp()) {
            zOZ7qYn = scannerAnimManager.oZ7qYn();
        } else {
            zOZ7qYn = scannerAnimManager.oZ7qYn() && scannerAnimManager.eLbhX59K();
        }
        Lx1jI lx1jIEszJ2B0a = eszJ2B0a(scannerAnimManager.eszJ2B0a(), z12 && zOZ7qYn, z12 && zIvfTYNl, z10, scannerAnimManager.aXYSYCVY(), z11);
        String strEszJ2B0a = lx1jIEszJ2B0a.eszJ2B0a();
        String strAXYSYCVY2 = lx1jIEszJ2B0a.aXYSYCVY();
        String strELbhX59K = lx1jIEszJ2B0a.eLbhX59K();
        String strZDWsfFRp = lx1jIEszJ2B0a.zDWsfFRp();
        int i10 = MY3jR.eszJ2B0a[devicePerformanceClass.ordinal()];
        String str2 = "H";
        if (i10 != 1) {
            str = i10 != 2 ? "L" : PaymentBankConstants.EXTRA_ALL_SLFD;
        } else {
            str = "H";
        }
        int i11 = MY3jR.aXYSYCVY[deviceGpuPerfClass.ordinal()];
        if (i11 == 1) {
            str2 = "U";
        } else if (i11 == 2) {
            str2 = "L";
        } else if (i11 == 3) {
            str2 = PaymentBankConstants.EXTRA_ALL_SLFD;
        } else if (i11 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        if (strAXYSYCVY == null || StringsKt.isBlank(strAXYSYCVY)) {
            return iELbhX59K + strEszJ2B0a + strAXYSYCVY2 + strELbhX59K + strZDWsfFRp + cameraVersion + str + str2;
        }
        return strAXYSYCVY + "_" + iELbhX59K + strEszJ2B0a + strAXYSYCVY2 + strELbhX59K + strZDWsfFRp + cameraVersion + str + str2;
    }

    public static final boolean zDWsfFRp() {
        Object verticalData = SFCacheUtils.INSTANCE.getVerticalData("scan_animation_toggle");
        Boolean bool = verticalData instanceof Boolean ? (Boolean) verticalData : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }
}
