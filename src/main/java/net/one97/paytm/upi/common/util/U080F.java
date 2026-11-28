package net.one97.paytm.upi.common.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.google.gson.Gson;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.transaction.QChIE25g;
import net.one97.paytm.pluginupi.common.model.transaction.UjGBKKw;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.upi.databinding.O0DWnU;
import net.one97.storefront.utils.SFConstants;
import p028ap.PaytmLogoConfiguration;
import p028ap.ScreenLogoConfig;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class U080F {
    public static final U080F eszJ2B0a = new U080F();

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[MY3jR.values().length];
            try {
                iArr[MY3jR.L.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MY3jR.M.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MY3jR.Q.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MY3jR.H.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        L(1),
        M(0),
        Q(3),
        H(2);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final int bits;

        MY3jR(int i10) {
            this.bits = i10;
        }

        public static EnumEntries<MY3jR> getEntries() {
            return $ENTRIES;
        }

        public final int getBits() {
            return this.bits;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements B7.RFQ3AA8 {
        public final /* synthetic */ Context aXYSYCVY;
        public final /* synthetic */ O0DWnU eszJ2B0a;

        public RFQ3AA8(O0DWnU o0DWnU, Context context) {
            this.eszJ2B0a = o0DWnU;
            this.aXYSYCVY = context;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            if (drawable != null) {
                this.eszJ2B0a.vo5p9AUA.setImageDrawable(drawable);
            } else {
                this.eszJ2B0a.vo5p9AUA.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(this.aXYSYCVY, net.one97.paytm.upi.Lx1jI.ic_powered_by_upi_logo_new));
            }
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            this.eszJ2B0a.vo5p9AUA.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(this.aXYSYCVY, net.one97.paytm.upi.Lx1jI.ic_powered_by_upi_logo_new));
        }
    }

    public static /* synthetic */ Hj.LNd998w dUI84(U080F u080f, QChIE25g qChIE25g, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        return u080f.osx7Pl0E(qChIE25g, str);
    }

    public static /* synthetic */ Bitmap zDWsfFRp(U080F u080f, String str, Context context, int i10, int i11, boolean z10, int i12, int i13, MY3jR mY3jR, int i14, Object obj) {
        return u080f.eLbhX59K(str, context, i10, i11, z10, (i14 & 32) != 0 ? -16777216 : i12, (i14 & 64) != 0 ? -1 : i13, (i14 & 128) != 0 ? MY3jR.H : mY3jR);
    }

    public final Bitmap aXYSYCVY(String str, Context context, int i10, int i11, boolean z10, int i12, int i13) {
        return zDWsfFRp(this, str, context, i10, i11, z10, i12, i13, null, 128, null);
    }

    public final Bitmap eLbhX59K(String str, Context context, int i10, int i11, boolean z10, int i12, int i13, MY3jR errorCorrectionLevel) {
        Intrinsics.checkNotNullParameter(errorCorrectionLevel, "errorCorrectionLevel");
        HashMap map = new HashMap();
        map.put(com.google.zxing.W7Cnq5.ERROR_CORRECTION, q1ORKN(errorCorrectionLevel));
        map.put(com.google.zxing.W7Cnq5.MARGIN, 0);
        if (!TextUtils.isEmpty(str)) {
            try {
                p095d1.AAnYcst aAnYcstEszJ2B0a = new com.google.zxing.Lx1jI().eszJ2B0a(z10 ? p573so.AAnYcst.eszJ2B0a(str, p497q7.SFMiYa.QR_KEY) : str, com.google.zxing.MY3jR.QR_CODE, i10, i11, map);
                Intrinsics.checkNotNull(aAnYcstEszJ2B0a);
                int iUYRSwDm = aAnYcstEszJ2B0a.uYRSwDm();
                int iRjljd6i = aAnYcstEszJ2B0a.rjljd6i();
                int[] iArr = new int[iUYRSwDm * iRjljd6i];
                for (int i14 = 0; i14 < iRjljd6i; i14++) {
                    int i15 = i14 * iUYRSwDm;
                    for (int i16 = 0; i16 < iUYRSwDm; i16++) {
                        iArr[i15 + i16] = aAnYcstEszJ2B0a.ivfTYNl(i16, i14) ? i12 : i13;
                    }
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iUYRSwDm, iRjljd6i, Bitmap.Config.RGB_565);
                Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
                bitmapCreateBitmap.setPixels(iArr, 0, iUYRSwDm, 0, 0, iUYRSwDm, iRjljd6i);
                return bitmapCreateBitmap;
            } catch (IllegalArgumentException unused) {
            }
        }
        return null;
    }

    public final Bitmap eszJ2B0a(String str, Context context, int i10, int i11, boolean z10) {
        return zDWsfFRp(this, str, context, i10, i11, z10, 0, 0, null, 224, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:26:0x0055  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final int ivfTYNl(String screen, Context context) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        Intrinsics.checkNotNullParameter(context, "context");
        int i10 = 10;
        switch (screen.hashCode()) {
            case -1706859178:
                if (!screen.equals("payment_request")) {
                    i10 = 0;
                }
                break;
            case -1154658672:
                if (!screen.equals("to_self")) {
                    i10 = 0;
                }
                break;
            case -891490063:
                if (!screen.equals("intent_bottomsheet")) {
                    i10 = 0;
                }
                break;
            case -607276555:
                if (!screen.equals("blocked_users")) {
                    i10 = 0;
                }
                break;
            case -450166484:
                if (!screen.equals("eas_bottomsheet")) {
                    i10 = 0;
                }
                break;
            case 100183:
                if (!screen.equals(ScanNPayPaymentsConstants.ADD_BEN_SUCCESS_EAS)) {
                    i10 = 0;
                } else {
                    i10 = 8;
                }
                break;
            case 100199:
                if (!screen.equals(ScanNPayPaymentsConstants.ADD_BEN_SUCCESS_EBD)) {
                    i10 = 0;
                }
                break;
            default:
                i10 = 0;
                break;
        }
        return (int) ((i10 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final ScreenLogoConfig oZ7qYn(String screen, Context context) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            PaytmLogoConfiguration paytmLogoConfiguration = (PaytmLogoConfiguration) new Gson().fromJson(UpiGTMLoader.pv6OM().q621agW(), PaytmLogoConfiguration.class);
            if (paytmLogoConfiguration == null) {
                return null;
            }
            switch (screen.hashCode()) {
                case -1706859178:
                    if (screen.equals("payment_request")) {
                        return paytmLogoConfiguration.getPaymentRequest();
                    }
                    return null;
                case -1154658672:
                    if (screen.equals("to_self")) {
                        return paytmLogoConfiguration.getToSelf();
                    }
                    return null;
                case -891490063:
                    if (screen.equals("intent_bottomsheet")) {
                        return paytmLogoConfiguration.getIntentBottomsheet();
                    }
                    return null;
                case -607276555:
                    if (screen.equals("blocked_users")) {
                        return paytmLogoConfiguration.getBlockedUsers();
                    }
                    return null;
                case -450166484:
                    if (screen.equals("eas_bottomsheet")) {
                        return paytmLogoConfiguration.getEasBottomsheet();
                    }
                    return null;
                case 100183:
                    if (screen.equals(ScanNPayPaymentsConstants.ADD_BEN_SUCCESS_EAS)) {
                        return paytmLogoConfiguration.getEas();
                    }
                    return null;
                case 100199:
                    if (screen.equals(ScanNPayPaymentsConstants.ADD_BEN_SUCCESS_EBD)) {
                        return paytmLogoConfiguration.getEbd();
                    }
                    return null;
                case 1916754623:
                    if (screen.equals("eas_bottomsheet_transparent")) {
                        return paytmLogoConfiguration.getEasBottomSheetTransparent();
                    }
                    return null;
                default:
                    return null;
            }
        } catch (Exception unused) {
            p688wj.O5Z56VT6.zDWsfFRp(p688wj.O5Z56VT6.eszJ2B0a, context, p688wj.HicDZW.LOCAL, p688wj.GU39Hcg.ImplicitEvent, screen, p688wj.N1vNRFSd.FAIL, null, null, 96, null);
            return null;
        }
    }

    public final Hj.LNd998w osx7Pl0E(QChIE25g qChIE25g, String str) {
        UjGBKKw mandateDetails;
        if (qChIE25g != null && Intrinsics.areEqual(SFConstants.COLLECT, qChIE25g.getType())) {
            return Hj.LNd998w.COLLECT_AUTH;
        }
        String accRefId = (qChIE25g == null || (mandateDetails = qChIE25g.getMandateDetails()) == null) ? null : mandateDetails.getAccRefId();
        return ((accRefId == null || StringsKt.isBlank(accRefId)) && (str == null || StringsKt.isBlank(str))) ? Hj.LNd998w.COLLECT : Hj.LNd998w.PAYEE_UPDATE;
    }

    public final p729y1.XbU7b q1ORKN(MY3jR mY3jR) {
        int i10 = AAnYcst.eszJ2B0a[mY3jR.ordinal()];
        if (i10 == 1) {
            return p729y1.XbU7b.L;
        }
        if (i10 == 2) {
            return p729y1.XbU7b.M;
        }
        if (i10 == 3) {
            return p729y1.XbU7b.Q;
        }
        if (i10 == 4) {
            return p729y1.XbU7b.H;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void qLLw0g(O0DWnU o0DWnU, String screenName, boolean z10, Context context) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(context, "context");
        if (o0DWnU == null) {
            return;
        }
        try {
            ScreenLogoConfig screenLogoConfigOZ7qYn = oZ7qYn(screenName, context);
            if (screenLogoConfigOZ7qYn == null) {
                o0DWnU.gmzPK.setVisibility(0);
                o0DWnU.vo5p9AUA.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(context, net.one97.paytm.upi.Lx1jI.ic_powered_by_upi_logo_new));
                return;
            }
            if (!screenLogoConfigOZ7qYn.getEnabled()) {
                o0DWnU.gmzPK.setVisibility(8);
                return;
            }
            o0DWnU.gmzPK.setVisibility(0);
            Integer containerMaxHeight = screenLogoConfigOZ7qYn.getContainerMaxHeight();
            if (containerMaxHeight != null) {
                o0DWnU.vo5p9AUA.setMaxHeight((int) ((containerMaxHeight.intValue() * context.getResources().getDisplayMetrics().density) + 0.5f));
            }
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context context2 = o0DWnU.vo5p9AUA.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context2).bJd1xA("TPAP_MONEYTRANSFER", screenName), z10 ? screenLogoConfigOZ7qYn.getUltraThemeUrl() : screenLogoConfigOZ7qYn.getLightThemeUrl(), null, 2, null).gbFHS2(null, new RFQ3AA8(o0DWnU, context));
            if (screenLogoConfigOZ7qYn.getStripEnabled()) {
                try {
                    o0DWnU.gmzPK.setBackgroundColor(Yc.XbU7b.eszJ2B0a.eszJ2B0a(context, net.one97.paytm.upi.W7Cnq5.surface4, fc6oya3h.RFQ3AA8.eLbhX59K(context, net.one97.paytm.upi.HicDZW.color_upi_logo_background)));
                    o0DWnU.gmzPK.setPadding(0, ivfTYNl(screenName, context), 0, ivfTYNl(screenName, context));
                } catch (Exception e10) {
                    net.one97.paytm.pluginupi.common.utils.O0DWnU.eszJ2B0a("logoStrip", "failed to render color - " + e10);
                }
            }
        } catch (Exception unused) {
            o0DWnU.gmzPK.setVisibility(8);
            p688wj.O5Z56VT6.zDWsfFRp(p688wj.O5Z56VT6.eszJ2B0a, context, p688wj.HicDZW.LOCAL, p688wj.GU39Hcg.ImplicitEvent, screenName, p688wj.N1vNRFSd.FAIL, null, null, 96, null);
        }
    }

    public final String rjljd6i(String str) {
        if (str != null && str.length() != 0) {
            if (StringsKt.equals(str, PostPaymentConstants.MANDATE_TYPE_RM, true)) {
                return PostPaymentConstants.MANDATE_TYPE_RM;
            }
            if (StringsKt.equals(str, "ONETIME", true)) {
                return "ONETIME";
            }
        }
        return "";
    }

    public final String zPJpxWz(String str) {
        try {
            Date date = new SimpleDateFormat("ddMMyyyy", Locale.ENGLISH).parse(str);
            return String.valueOf(date != null ? Long.valueOf(date.getTime()) : str);
        } catch (Exception e10) {
            net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
            return str == null ? "" : str;
        }
    }
}
