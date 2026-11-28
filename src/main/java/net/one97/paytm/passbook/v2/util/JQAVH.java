package net.one97.paytm.passbook.v2.util;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.utilitycommon.GAConstants;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.utility.BgOcqi;
import net.one97.paytm.passbook.utility.CuakH3s9;
import net.one97.paytm.passbook.utility.GTMLoader;
import net.one97.paytm.passbook.utility.UvR31Td;
import p537ri.Instrument;
import p537ri.Meta;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class JQAVH {
    public static final long aXYSYCVY(int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(545481907, i11, -1, "net.one97.paytm.passbook.v2.util.fontDimensionResource (PBComposeUtil.kt:31)");
        }
        long jOZ7qYn = fxz8mb.XR9Xco.oZ7qYn(yse280u.XbU7b.eszJ2B0a(i10, sFMiYa, i11 & 14));
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return jOZ7qYn;
    }

    public static final String dUI84(String text, p506qh.AAnYcst widgetType, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(widgetType, "widgetType");
        sFMiYa.rJCQt16(1156753732);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(1156753732, i10, -1, "net.one97.paytm.passbook.v2.util.getTextForWidget (PBComposeUtil.kt:43)");
        }
        if (widgetType == p506qh.AAnYcst.AMOUNT) {
            text = yse280u.JQAVH.eLbhX59K(net.one97.paytm.passbook.Gyx10a.passbook_pass_rupee, new Object[]{ivfTYNl(text)}, sFMiYa, 0);
        } else if (widgetType == p506qh.AAnYcst.NUMBER) {
            text = ivfTYNl(text);
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return text;
    }

    public static final int eLbhX59K(int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        sFMiYa.rJCQt16(1872084913);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(1872084913, i11, -1, "net.one97.paytm.passbook.v2.util.getColorIdFromAttr (PBComposeUtil.kt:34)");
        }
        int iOZ7qYn = UvR31Td.oZ7qYn((Context) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.dUI84()), i10);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return iOZ7qYn;
    }

    public static final void eszJ2B0a(String str, Context context) {
        net.one97.paytm.passbook.AAnYcst.aXYSYCVY().triggerDeeplink(str, context);
    }

    public static final String ivfTYNl(String str) {
        try {
            String strOsx7Pl0E = net.one97.paytm.passbook.utility.NUIvmoc.osx7Pl0E(Double.parseDouble(str));
            return strOsx7Pl0E == null ? "" : strOsx7Pl0E;
        } catch (Exception unused) {
            return str;
        }
    }

    public static final boolean oZ7qYn(String str) {
        return Intrinsics.areEqual(str, CJRConstants.UPI_CHECK_BALANCE);
    }

    public static final String osx7Pl0E() {
        return GTMLoader.eszJ2B0a.z3luKc();
    }

    public static final String q1ORKN(String str, Instrument instrument, boolean z10) {
        if (z10) {
            return Intrinsics.areEqual(instrument != null ? instrument.getCardType() : null, "UPI_CREDIT_LINE_POSTPAID") ? "paytmmp://mini-app?aId=f3fa36bde9af49cfb8d4adc8f1738bab&data=ewogICJwYXRoIjogIi9sZW5kaW5nLWxvYy9pbmRleC5odG1sIiwKICAicGFyYW1zIjogIj9wcm9kdWN0VHlwZT1sb2MiLAogInNwYXJhbXMiOiB7CiAgICAic2hvd1RpdGxlQmFyIjogZmFsc2UsCiAgICAiY2FuUHVsbERvd24iOiBmYWxzZQogIH0KfQ==&utm_source=Balance&HistoryPPYourAccountSquare&utm_medium=Balance&History&utm_campaign=Balance&HistoryPPYourAccountSquare_PP_Spends" : str;
        }
        return str;
    }

    public static final void qLLw0g(Context context, String str, String str2, String source, String layoutType) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        if (str == null || str.length() == 0) {
            return;
        }
        eszJ2B0a(str, context);
        uTIfLNK0(context, GAConstants.PASSBOOK_CLICKED, CollectionsKt.arrayListOf(str2, source, null, null, layoutType));
    }

    public static final boolean rjljd6i(String str) {
        return Intrinsics.areEqual(str, "UPI_CREDIT_CHECK_LIMIT") || Intrinsics.areEqual(str, "UPI_CREDIT_LINE_CHECK_LIMIT");
    }

    public static final void uTIfLNK0(Context context, String action, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(action, "action");
        CuakH3s9.eszJ2B0a.eszJ2B0a(context, "uth_passbook", action, arrayList, null, "/uth_passbook_myaccounts", (64 & 64) != 0 ? BgOcqi.eszJ2B0a.ivfTYNl().value : null);
    }

    public static final long zDWsfFRp(int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        sFMiYa.rJCQt16(1741504007);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(1741504007, i11, -1, "net.one97.paytm.passbook.v2.util.getComposeColorRes (PBComposeUtil.kt:40)");
        }
        long jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(eLbhX59K(i10, sFMiYa, i11 & 14), sFMiYa, 0);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return jEszJ2B0a;
    }

    public static final void zPJpxWz(Context context, String str, Instrument instrument, String source, int i10, String layoutType, boolean z10) {
        Meta meta;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        String strQ1ORKN = q1ORKN(str, instrument, z10);
        if (strQ1ORKN == null || strQ1ORKN.length() == 0) {
            return;
        }
        eszJ2B0a(strQ1ORKN, context);
        String checkBalanceActionCode = null;
        String cardType = instrument != null ? instrument.getCardType() : null;
        String title = instrument != null ? instrument.getTitle() : null;
        if (instrument != null && (meta = instrument.getMeta()) != null) {
            checkBalanceActionCode = meta.getCheckBalanceActionCode();
        }
        uTIfLNK0(context, GAConstants.PASSBOOK_CLICKED, CollectionsKt.arrayListOf(cardType, source, title, checkBalanceActionCode, layoutType, String.valueOf(i10)));
    }
}
