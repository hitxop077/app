package t3jmd7k;

import Oa.zP.COsHXoE;
import android.app.UiModeManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.Display;
import android.view.WindowManager;
import com.google.android.exoplayer2.LzHtV;
import com.google.android.exoplayer2.MHwrO;
import com.google.android.exoplayer2.OTtpwH;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import easypay.manager.Constants;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.instruments.upicollect.view.UpiCollectViewNew;
import net.one97.paytm.passbook.uthdetails.TransactionDetailsV2Fragment;
import net.one97.paytm.scannpay.BR;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class YcaGN {
    public static final String aXYSYCVY;
    public static final Pattern dUI84;
    public static final String eLbhX59K;
    public static final int eszJ2B0a;
    public static final String ivfTYNl;
    public static final Pattern oZ7qYn;
    public static final byte[] osx7Pl0E;
    public static final String[] q1ORKN;
    public static HashMap qLLw0g;
    public static final Pattern rjljd6i;
    public static final String[] uTIfLNK0;
    public static final int[] uYRSwDm;
    public static final int[] yxejkub;
    public static final String zDWsfFRp;
    public static final Pattern zPJpxWz;

    static {
        int i10 = Build.VERSION.SDK_INT;
        eszJ2B0a = i10;
        String str = Build.DEVICE;
        aXYSYCVY = str;
        String str2 = Build.MANUFACTURER;
        eLbhX59K = str2;
        String str3 = Build.MODEL;
        zDWsfFRp = str3;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 17 + String.valueOf(str3).length() + String.valueOf(str2).length());
        sb2.append(str);
        sb2.append(", ");
        sb2.append(str3);
        sb2.append(", ");
        sb2.append(str2);
        sb2.append(", ");
        sb2.append(i10);
        ivfTYNl = sb2.toString();
        osx7Pl0E = new byte[0];
        dUI84 = Pattern.compile("(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)))?");
        oZ7qYn = Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
        rjljd6i = Pattern.compile("%([A-Fa-f0-9]{2})");
        zPJpxWz = Pattern.compile(".*\\.isml?(?:/(manifest(.*))?)?");
        q1ORKN = new String[]{"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", "cs", "dut", "nl", "ger", "de", "gre", "el", "fre", "fr", TransactionDetailsV2Fragment.GOOGLE_GEO, "ka", "ice", "is", "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", "id", "ms-ind", "iw", CJRConstants.HINGLISH_CODE, "heb", CJRConstants.HINGLISH_CODE, "ji", "yi", "in", "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", "bs", "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", "sr", "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};
        uTIfLNK0 = new String[]{"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
        uYRSwDm = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        yxejkub = new int[]{0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, 112, 119, 126, 121, 108, 107, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, 224, 231, 238, 233, 252, 251, 242, 245, 216, 223, p497q7.SFMiYa.REQUEST_CODE_IMAGE_CROP, 209, 196, 195, 202, 205, 144, Constants.ACTION_PASSWORD_VIEWER, Constants.ACTION_INCORRECT_OTP, Constants.ACTION_REMOVE_NB_LAYOUT, BR.viewModel, 139, 130, 133, 168, 175, 166, Constants.ACTION_NB_WV_LOGIN_CLICKED, 180, 179, 186, p497q7.SFMiYa.PP_GOLD_PAYMENT_REQUEST_CODE, p497q7.SFMiYa.PP_SAVED_CARD_REQUEST_CODE, 192, 201, 206, 219, p497q7.SFMiYa.REQUEST_CHECK_SETTINGS, p497q7.SFMiYa.REQUEST_CODE_PIC_UPLOAD, 210, 255, 248, 241, 246, 227, 228, 237, SDKConstants.REQUEST_CODE_UPI_SET_PIN, 183, SFConstants.STATIC_COMBO_52_RATIO_WIDTH, 185, 190, 171, 172, 165, 162, 143, 136, 129, 134, 147, 148, Constants.ACTION_SAVE_CUST_ID, Constants.ACTION_PASSWORD_FOUND, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, 111, 104, 97, 102, 115, 116, 125, 122, 137, 142, 135, 128, Constants.ACTION_CAPTCHA_VIEWER, 146, Constants.ACTION_START_NB_OTP, Constants.ACTION_DELAY_PASSWORD_FOUND, 177, 182, 191, 184, 173, 170, SFConstants.STATIC_COMBO_48_RATIO_WIDTH, HomeRevampV3.BANNER_2XN_CELL_HEIGHT_DP, 249, 254, 247, 240, 229, 226, CJRWalletConstants.BALANCE_INSUFFICIENT, 236, 193, p497q7.SFMiYa.INTENT_PASSWORD_RESET, 207, 200, Constants.EASY_PAY_MINIMIZE_ASSIST, 218, 211, p497q7.SFMiYa.REQUEST_CODE_CAMERA_UPLOAD, 105, 110, 103, 96, 117, 114, 123, 124, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, 118, 113, 120, 127, 106, 109, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, 174, 169, Constants.ACTION_NB_PREVIOUS_BTN_CLICKED, 167, 178, 181, 188, UpiCollectViewNew.REQUEST_CODE_UPI_APP, Constants.ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN, 145, Constants.ACTION_UID_VIEWER, Constants.ACTION_NB_NEXT_BTN_CLICKED, BR.view, 141, 132, 131, 222, 217, 208, p497q7.SFMiYa.REQUEST_CODE_PROMO_ADD_MONEY, 194, 197, 204, 203, 230, Constants.EASY_PAY_GENERIC_CALLBACK, 232, 239, 250, 253, 244, 243};
    }

    public static Object[] aB0u11(Object[] objArr, int i10, int i11) {
        MY3jR.eszJ2B0a(i10 >= 0);
        MY3jR.eszJ2B0a(i11 <= objArr.length);
        return Arrays.copyOfRange(objArr, i10, i11);
    }

    public static void aNB31q(Display display, Point point) {
        Display.Mode mode = display.getMode();
        point.x = mode.getPhysicalWidth();
        point.y = mode.getPhysicalHeight();
    }

    public static long aXYSYCVY(long j10, long j11, long j12) {
        long j13 = j10 + j11;
        return ((j10 ^ j13) & (j11 ^ j13)) < 0 ? j12 : j13;
    }

    public static boolean ajI4U(int i10) {
        return i10 == 536870912 || i10 == 805306368 || i10 == 4;
    }

    public static int akPTh9t(int i10) {
        if (i10 == 13) {
            return 1;
        }
        switch (i10) {
            case 2:
                return 0;
            case 3:
                return 8;
            case 4:
                return 4;
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
                return 5;
            case 6:
                return 2;
            default:
                return 3;
        }
    }

    public static long asrpyB(long j10) {
        return (j10 == -9223372036854775807L || j10 == Long.MIN_VALUE) ? j10 : j10 * 1000;
    }

    public static String ax4dV(String str) {
        int i10 = 0;
        while (true) {
            String[] strArr = uTIfLNK0;
            if (i10 >= strArr.length) {
                return str;
            }
            if (str.startsWith(strArr[i10])) {
                String strValueOf = String.valueOf(strArr[i10 + 1]);
                String strValueOf2 = String.valueOf(str.substring(strArr[i10].length()));
                return strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf);
            }
            i10 += 2;
        }
    }

    public static long bJd1xA(int i10) {
        return ((long) i10) & 4294967295L;
    }

    public static String baBvqf(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod(net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants.KEY_ACTION_GET, String.class).invoke(cls, str);
        } catch (Exception e10) {
            String strValueOf = String.valueOf(str);
            O5Z56VT6.zDWsfFRp("Util", strValueOf.length() != 0 ? "Failed to read system property ".concat(strValueOf) : new String("Failed to read system property "), e10);
            return null;
        }
    }

    public static Handler bsO5Vo(Handler.Callback callback) {
        return oyaOvpOs((Looper) MY3jR.oZ7qYn(Looper.myLooper()), callback);
    }

    public static int bzHsCEa(int i10) {
        if (i10 == 8) {
            return 3;
        }
        if (i10 == 16) {
            return 2;
        }
        if (i10 != 24) {
            return i10 != 32 ? 0 : 805306368;
        }
        return 536870912;
    }

    public static Handler c1pvtY(Handler.Callback callback) {
        return oyaOvpOs(f4bPf(), callback);
    }

    public static Object[] cNOKsX(Object[] objArr, Object[] objArr2) {
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + objArr2.length);
        System.arraycopy(objArr2, 0, objArrCopyOf, objArr.length, objArr2.length);
        return objArrCopyOf;
    }

    public static long cSo0B(int i10, int i11) {
        return bJd1xA(i11) | (bJd1xA(i10) << 32);
    }

    public static Point ceTXybVl(Context context) {
        DisplayManager displayManager;
        Display display = (eszJ2B0a < 17 || (displayManager = (DisplayManager) context.getSystemService("display")) == null) ? null : displayManager.getDisplay(0);
        if (display == null) {
            display = ((WindowManager) MY3jR.ivfTYNl((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
        }
        return d3penA(context, display);
    }

    public static int cn2fu(Uri uri, String str) {
        if (str == null) {
            return gbFHS2(uri);
        }
        switch (str) {
            case "application/x-mpegURL":
                return 2;
            case "application/vnd.ms-sstr+xml":
                return 1;
            case "application/dash+xml":
                return 0;
            case "application/x-rtsp":
                return 3;
            default:
                return 4;
        }
    }

    public static Point d3penA(Context context, Display display) {
        if (display.getDisplayId() == 0 && pGHyP(context)) {
            String strBaBvqf = eszJ2B0a < 28 ? baBvqf("sys.display-size") : baBvqf("vendor.display-size");
            if (!TextUtils.isEmpty(strBaBvqf)) {
                try {
                    String[] strArrOG3PNj = oG3PNj(strBaBvqf.trim(), "x");
                    if (strArrOG3PNj.length == 2) {
                        int i10 = Integer.parseInt(strArrOG3PNj[0]);
                        int i11 = Integer.parseInt(strArrOG3PNj[1]);
                        if (i10 > 0 && i11 > 0) {
                            return new Point(i10, i11);
                        }
                    }
                } catch (NumberFormatException unused) {
                }
                String strValueOf = String.valueOf(strBaBvqf);
                O5Z56VT6.eLbhX59K("Util", strValueOf.length() != 0 ? "Invalid display size: ".concat(strValueOf) : new String("Invalid display size: "));
            }
            if ("Sony".equals(eLbhX59K) && zDWsfFRp.startsWith("BRAVIA") && context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
                return new Point(3840, 2160);
            }
        }
        Point point = new Point();
        int i12 = eszJ2B0a;
        if (i12 >= 23) {
            aNB31q(display, point);
        } else if (i12 >= 17) {
            ydGaB1bU(display, point);
        } else {
            sgXstV(display, point);
        }
        return point;
    }

    public static int dUI84(AXWzg4r aXWzg4r, long j10, boolean z10, boolean z11) {
        int i10;
        int iELbhX59K = aXWzg4r.eLbhX59K() - 1;
        int i11 = 0;
        while (i11 <= iELbhX59K) {
            int i12 = (i11 + iELbhX59K) >>> 1;
            if (aXWzg4r.aXYSYCVY(i12) < j10) {
                i11 = i12 + 1;
            } else {
                iELbhX59K = i12 - 1;
            }
        }
        if (z10 && (i10 = iELbhX59K + 1) < aXWzg4r.eLbhX59K() && aXWzg4r.aXYSYCVY(i10) == j10) {
            return i10;
        }
        if (z11 && iELbhX59K == -1) {
            return 0;
        }
        return iELbhX59K;
    }

    public static String[] dhljW() {
        Configuration configuration = Resources.getSystem().getConfiguration();
        return eszJ2B0a >= 24 ? pXVfQS(configuration) : new String[]{rrOpSI(configuration.locale)};
    }

    public static boolean e13FQ6(Context context) {
        return eszJ2B0a >= 23 && context.getPackageManager().hasSystemFeature("android.hardware.type.automotive");
    }

    public static HashMap eImdmIyv() {
        String[] iSOLanguages = Locale.getISOLanguages();
        HashMap map = new HashMap(iSOLanguages.length + q1ORKN.length);
        int i10 = 0;
        for (String str : iSOLanguages) {
            try {
                String iSO3Language = new Locale(str).getISO3Language();
                if (!TextUtils.isEmpty(iSO3Language)) {
                    map.put(iSO3Language, str);
                }
            } catch (MissingResourceException unused) {
            }
        }
        while (true) {
            String[] strArr = q1ORKN;
            if (i10 >= strArr.length) {
                return map;
            }
            map.put(strArr[i10], strArr[i10 + 1]);
            i10 += 2;
        }
    }

    public static boolean eLbhX59K(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public static String eTQUrp(byte[] bArr) {
        return new String(bArr, com.google.common.base.N1vNRFSd.eLbhX59K);
    }

    public static String egsKh(Context context) {
        TelephonyManager telephonyManager;
        if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService(p524r4.HicDZW.KEY_PHONE)) != null) {
            String networkCountryIso = telephonyManager.getNetworkCountryIso();
            if (!TextUtils.isEmpty(networkCountryIso)) {
                return com.google.common.base.RFQ3AA8.osx7Pl0E(networkCountryIso);
            }
        }
        return com.google.common.base.RFQ3AA8.osx7Pl0E(Locale.getDefault().getCountry());
    }

    public static /* synthetic */ Thread eszJ2B0a(String str, Runnable runnable) {
        return new Thread(runnable, str);
    }

    public static Looper f4bPf() {
        Looper looperMyLooper = Looper.myLooper();
        return looperMyLooper != null ? looperMyLooper : Looper.getMainLooper();
    }

    public static int fIz14cTt(int i10) {
        if (i10 == 2 || i10 == 4) {
            return OTtpwH.ERROR_CODE_DRM_DISALLOWED_OPERATION;
        }
        if (i10 == 10) {
            return OTtpwH.ERROR_CODE_DRM_LICENSE_ACQUISITION_FAILED;
        }
        if (i10 == 7) {
            return OTtpwH.ERROR_CODE_DRM_DISALLOWED_OPERATION;
        }
        if (i10 == 8) {
            return OTtpwH.ERROR_CODE_DRM_CONTENT_ERROR;
        }
        switch (i10) {
            case 15:
                return OTtpwH.ERROR_CODE_DRM_CONTENT_ERROR;
            case 16:
            case 18:
                return OTtpwH.ERROR_CODE_DRM_DISALLOWED_OPERATION;
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
                return OTtpwH.ERROR_CODE_DRM_LICENSE_ACQUISITION_FAILED;
            default:
                switch (i10) {
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                        return OTtpwH.ERROR_CODE_DRM_PROVISIONING_FAILED;
                    default:
                        return OTtpwH.ERROR_CODE_DRM_SYSTEM_ERROR;
                }
        }
    }

    public static int fk0tr(ByteBuffer byteBuffer, int i10) {
        int i11 = byteBuffer.getInt(i10);
        return byteBuffer.order() == ByteOrder.BIG_ENDIAN ? i11 : Integer.reverseBytes(i11);
    }

    public static MHwrO.AAnYcst gA0EO(MHwrO mHwrO, MHwrO.AAnYcst aAnYcst) {
        boolean zQLLw0g = mHwrO.qLLw0g();
        boolean zJdF33N = mHwrO.jdF33N();
        boolean zOqgjooY = mHwrO.oqgjooY();
        boolean zJAM6dcNA = mHwrO.jAM6dcNA();
        boolean zD3penA = mHwrO.d3penA();
        boolean zFIz14cTt = mHwrO.fIz14cTt();
        boolean zN84TFkA9 = mHwrO.rrOpSI().n84TFkA9();
        boolean z10 = false;
        MHwrO.AAnYcst.MY3jR mY3jRZDWsfFRp = new MHwrO.AAnYcst.MY3jR().aXYSYCVY(aAnYcst).zDWsfFRp(4, !zQLLw0g).zDWsfFRp(5, zJdF33N && !zQLLw0g).zDWsfFRp(6, zOqgjooY && !zQLLw0g).zDWsfFRp(7, !zN84TFkA9 && (zOqgjooY || !zD3penA || zJdF33N) && !zQLLw0g).zDWsfFRp(8, zJAM6dcNA && !zQLLw0g).zDWsfFRp(9, !zN84TFkA9 && (zJAM6dcNA || (zD3penA && zFIz14cTt)) && !zQLLw0g).zDWsfFRp(10, !zQLLw0g).zDWsfFRp(11, zJdF33N && !zQLLw0g);
        if (zJdF33N && !zQLLw0g) {
            z10 = true;
        }
        return mY3jRZDWsfFRp.zDWsfFRp(12, z10).ivfTYNl();
    }

    public static String[] gGesuy64(String str, String str2) {
        return str.split(str2, 2);
    }

    public static long gOqrBax(long j10) {
        return j10 == -9223372036854775807L ? System.currentTimeMillis() : SystemClock.elapsedRealtime() + j10;
    }

    public static int gbFHS2(Uri uri) {
        String scheme = uri.getScheme();
        if (scheme != null && com.google.common.base.RFQ3AA8.eszJ2B0a("rtsp", scheme)) {
            return 3;
        }
        String path = uri.getPath();
        if (path == null) {
            return 4;
        }
        return supclA(path);
    }

    public static String hOK23P5(Locale locale) {
        return locale.toLanguageTag();
    }

    public static String[] htsFy() {
        String[] strArrDhljW = dhljW();
        for (int i10 = 0; i10 < strArrDhljW.length; i10++) {
            strArrDhljW[i10] = pIeOLUO0(strArrDhljW[i10]);
        }
        return strArrDhljW;
    }

    public static boolean iQPti(int i10) {
        return i10 == 10 || i10 == 13;
    }

    public static int ivfTYNl(long[] jArr, long j10, boolean z10, boolean z11) {
        int i10;
        int i11;
        int iBinarySearch = Arrays.binarySearch(jArr, j10);
        if (iBinarySearch < 0) {
            i11 = ~iBinarySearch;
        } else {
            while (true) {
                i10 = iBinarySearch + 1;
                if (i10 >= jArr.length || jArr[i10] != j10) {
                    break;
                }
                iBinarySearch = i10;
            }
            i11 = z10 ? iBinarySearch : i10;
        }
        return z11 ? Math.min(jArr.length - 1, i11) : i11;
    }

    public static int jAM6dcNA(byte[] bArr, int i10, int i11, int i12) {
        while (i10 < i11) {
            i12 = uYRSwDm[((i12 >>> 24) ^ (bArr[i10] & 255)) & 255] ^ (i12 << 8);
            i10++;
        }
        return i12;
    }

    public static LzHtV jNLC3lHE(int i10, int i11, int i12) {
        return new LzHtV.AAnYcst().pXVfQS("audio/raw").egsKh(i11).baBvqf(i12).kOOHmYh(i10).gA0EO();
    }

    public static int jdF33N(int i10) {
        switch (i10) {
            case 1:
                return 4;
            case 2:
                return 12;
            case 3:
                return 28;
            case 4:
                return 204;
            case 5:
                return p497q7.SFMiYa.REQUEST_CHECK_SETTINGS;
            case 6:
                return 252;
            case 7:
                return 1276;
            case 8:
                int i11 = eszJ2B0a;
                return (i11 < 23 && i11 < 21) ? 0 : 6396;
            default:
                return 0;
        }
    }

    public static String[] jwHWK(String str) {
        return TextUtils.isEmpty(str) ? new String[0] : oG3PNj(str.trim(), "(\\s*,\\s*)");
    }

    public static ExecutorService k1RnCK1W(final String str) {
        return Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: t3jmd7k.QLaNltKD
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return YcaGN.eszJ2B0a(str, runnable);
            }
        });
    }

    public static int kOOHmYh(int i10, int i11) {
        if (i10 != 2) {
            if (i10 == 3) {
                return i11;
            }
            if (i10 != 4) {
                if (i10 != 268435456) {
                    if (i10 == 536870912) {
                        return i11 * 3;
                    }
                    if (i10 != 805306368) {
                        throw new IllegalArgumentException();
                    }
                }
            }
            return i11 * 4;
        }
        return i11 * 2;
    }

    public static String mK94T(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    public static int mTWLV(int i10, int i11, int i12) {
        return Math.max(i11, Math.min(i10, i12));
    }

    public static Locale myMyVU() {
        return eszJ2B0a >= 24 ? Locale.getDefault(Locale.Category.DISPLAY) : Locale.getDefault();
    }

    public static Handler n84TFkA9() {
        return bsO5Vo(null);
    }

    public static long nZaGFW(long j10, long j11, long j12) {
        if (j12 >= j11 && j12 % j11 == 0) {
            return j10 / (j12 / j11);
        }
        if (j12 < j11 && j11 % j12 == 0) {
            return j10 * (j11 / j12);
        }
        return (long) (j10 * (j11 / j12));
    }

    public static String nyeBEo(byte[] bArr, int i10, int i11) {
        return new String(bArr, i10, i11, com.google.common.base.N1vNRFSd.eLbhX59K);
    }

    public static byte[] o2Yc6s8(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[4096];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int i10 = inputStream.read(bArr);
            if (i10 == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i10);
        }
    }

    public static byte[] oFBLnx7(String str) {
        return str.getBytes(com.google.common.base.N1vNRFSd.eLbhX59K);
    }

    public static String[] oG3PNj(String str, String str2) {
        return str.split(str2, -1);
    }

    public static int oZ7qYn(int[] iArr, int i10, boolean z10, boolean z11) {
        int i11;
        int i12;
        int iBinarySearch = Arrays.binarySearch(iArr, i10);
        if (iBinarySearch < 0) {
            i12 = -(iBinarySearch + 2);
        } else {
            while (true) {
                i11 = iBinarySearch - 1;
                if (i11 < 0 || iArr[i11] != i10) {
                    break;
                }
                iBinarySearch = i11;
            }
            i12 = z10 ? iBinarySearch : i11;
        }
        return z11 ? Math.max(0, i12) : i12;
    }

    public static CharSequence oZuW0(CharSequence charSequence, int i10) {
        return charSequence.length() <= i10 ? charSequence : charSequence.subSequence(0, i10);
    }

    public static String oqgjooY(StringBuilder sb2, Formatter formatter, long j10) {
        if (j10 == -9223372036854775807L) {
            j10 = 0;
        }
        String str = j10 < 0 ? Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER : "";
        long jAbs = (Math.abs(j10) + 500) / 1000;
        long j11 = jAbs % 60;
        long j12 = (jAbs / 60) % 60;
        long j13 = jAbs / 3600;
        sb2.setLength(0);
        return j13 > 0 ? formatter.format("%s%d:%02d:%02d", str, Long.valueOf(j13), Long.valueOf(j12), Long.valueOf(j11)).toString() : formatter.format("%s%02d:%02d", str, Long.valueOf(j12), Long.valueOf(j11)).toString();
    }

    public static int osx7Pl0E(List list, Comparable comparable, boolean z10, boolean z11) {
        int i10;
        int i11;
        int iBinarySearch = Collections.binarySearch(list, comparable);
        if (iBinarySearch < 0) {
            i11 = -(iBinarySearch + 2);
        } else {
            while (true) {
                i10 = iBinarySearch - 1;
                if (i10 < 0 || ((Comparable) list.get(i10)).compareTo(comparable) != 0) {
                    break;
                }
                iBinarySearch = i10;
            }
            i11 = z10 ? iBinarySearch : i10;
        }
        return z11 ? Math.max(0, i11) : i11;
    }

    public static Handler oyaOvpOs(Looper looper, Handler.Callback callback) {
        return new Handler(looper, callback);
    }

    public static boolean pGHyP(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getApplicationContext().getSystemService("uimode");
        return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
    }

    public static String pIeOLUO0(String str) {
        if (str == null) {
            return null;
        }
        String strReplace = str.replace('_', '-');
        if (!strReplace.isEmpty() && !strReplace.equals("und")) {
            str = strReplace;
        }
        String strIvfTYNl = com.google.common.base.RFQ3AA8.ivfTYNl(str);
        String str2 = gGesuy64(strIvfTYNl, Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER)[0];
        if (qLLw0g == null) {
            qLLw0g = eImdmIyv();
        }
        String str3 = (String) qLLw0g.get(str2);
        if (str3 != null) {
            String strValueOf = String.valueOf(strIvfTYNl.substring(str2.length()));
            strIvfTYNl = strValueOf.length() != 0 ? str3.concat(strValueOf) : new String(str3);
            str2 = str3;
        }
        return ("no".equals(str2) || "i".equals(str2) || "zh".equals(str2)) ? ax4dV(strIvfTYNl) : strIvfTYNl;
    }

    public static String[] pXVfQS(Configuration configuration) {
        return oG3PNj(configuration.getLocales().toLanguageTags(), ",");
    }

    public static long pfHToxF(long j10, long j11, long j12) {
        long j13 = j10 - j11;
        return ((j10 ^ j13) & (j11 ^ j10)) < 0 ? j12 : j13;
    }

    public static boolean pv6OM(Parcel parcel) {
        return parcel.readInt() != 0;
    }

    public static void pwNLHN6(Parcel parcel, boolean z10) {
        parcel.writeInt(z10 ? 1 : 0);
    }

    public static int q1ORKN(int i10, int i11) {
        return ((i10 + i11) - 1) / i11;
    }

    public static boolean qCP0O(ZKBAd zKBAd, ZKBAd zKBAd2, Inflater inflater) {
        if (zKBAd.eszJ2B0a() <= 0) {
            return false;
        }
        if (zKBAd2.aXYSYCVY() < zKBAd.eszJ2B0a()) {
            zKBAd2.eLbhX59K(zKBAd.eszJ2B0a() * 2);
        }
        if (inflater == null) {
            inflater = new Inflater();
        }
        inflater.setInput(zKBAd.zDWsfFRp(), zKBAd.ivfTYNl(), zKBAd.eszJ2B0a());
        int iInflate = 0;
        while (true) {
            try {
                iInflate += inflater.inflate(zKBAd2.zDWsfFRp(), iInflate, zKBAd2.aXYSYCVY() - iInflate);
                if (inflater.finished()) {
                    zKBAd2.aNB31q(iInflate);
                    inflater.reset();
                    return true;
                }
                if (!inflater.needsDictionary() && !inflater.needsInput()) {
                    if (iInflate == zKBAd2.aXYSYCVY()) {
                        zKBAd2.eLbhX59K(zKBAd2.aXYSYCVY() * 2);
                    }
                }
                inflater.reset();
                return false;
            } catch (DataFormatException unused) {
                inflater.reset();
                return false;
            } catch (Throwable th2) {
                inflater.reset();
                throw th2;
            }
        }
    }

    public static ComponentName r5PETn(Context context, Intent intent) {
        return eszJ2B0a >= 26 ? context.startForegroundService(intent) : context.startService(intent);
    }

    public static boolean rCZ0V(Uri uri) {
        String scheme = uri.getScheme();
        return TextUtils.isEmpty(scheme) || "file".equals(scheme);
    }

    public static long rD35B(long j10) {
        return (j10 == -9223372036854775807L || j10 == Long.MIN_VALUE) ? j10 : j10 / 1000;
    }

    public static void rE2D9ww(long[] jArr, long j10, long j11) {
        int i10 = 0;
        if (j11 >= j10 && j11 % j10 == 0) {
            long j12 = j11 / j10;
            while (i10 < jArr.length) {
                jArr[i10] = jArr[i10] / j12;
                i10++;
            }
            return;
        }
        if (j11 >= j10 || j10 % j11 != 0) {
            double d10 = j10 / j11;
            while (i10 < jArr.length) {
                jArr[i10] = (long) (jArr[i10] * d10);
                i10++;
            }
            return;
        }
        long j13 = j10 / j11;
        while (i10 < jArr.length) {
            jArr[i10] = jArr[i10] * j13;
            i10++;
        }
    }

    public static long rJCQt16(long j10, long j11, long j12) {
        return Math.max(j11, Math.min(j10, j12));
    }

    public static int rjljd6i(long[] jArr, long j10, boolean z10, boolean z11) {
        int i10;
        int i11;
        int iBinarySearch = Arrays.binarySearch(jArr, j10);
        if (iBinarySearch < 0) {
            i11 = -(iBinarySearch + 2);
        } else {
            while (true) {
                i10 = iBinarySearch - 1;
                if (i10 < 0 || jArr[i10] != j10) {
                    break;
                }
                iBinarySearch = i10;
            }
            i11 = z10 ? iBinarySearch : i10;
        }
        return z11 ? Math.max(0, i11) : i11;
    }

    public static String rrOpSI(Locale locale) {
        return eszJ2B0a >= 21 ? hOK23P5(locale) : locale.toString();
    }

    public static int rtsRj(byte[] bArr, int i10, int i11, int i12) {
        while (i10 < i11) {
            i12 = yxejkub[i12 ^ (bArr[i10] & 255)];
            i10++;
        }
        return i12;
    }

    public static Handler sMxPLer() {
        return c1pvtY(null);
    }

    public static int sVizei(String str) {
        String[] strArrOG3PNj;
        int length;
        int i10 = 0;
        if (str == null || (length = (strArrOG3PNj = oG3PNj(str, "_")).length) < 2) {
            return 0;
        }
        String str2 = strArrOG3PNj[length - 1];
        boolean z10 = length >= 3 && "neg".equals(strArrOG3PNj[length - 2]);
        try {
            i10 = Integer.parseInt((String) MY3jR.ivfTYNl(str2));
            if (z10) {
                return -i10;
            }
        } catch (NumberFormatException unused) {
        }
        return i10;
    }

    public static boolean sgCXktTD(Handler handler, Runnable runnable) {
        if (!handler.getLooper().getThread().isAlive()) {
            return false;
        }
        if (handler.getLooper() != Looper.myLooper()) {
            return handler.post(runnable);
        }
        runnable.run();
        return true;
    }

    public static void sgXstV(Display display, Point point) {
        display.getSize(point);
    }

    public static int supclA(String str) {
        String strIvfTYNl = com.google.common.base.RFQ3AA8.ivfTYNl(str);
        if (strIvfTYNl.endsWith(".mpd")) {
            return 0;
        }
        if (strIvfTYNl.endsWith(".m3u8")) {
            return 2;
        }
        Matcher matcher = zPJpxWz.matcher(strIvfTYNl);
        if (!matcher.matches()) {
            return 4;
        }
        String strGroup = matcher.group(2);
        if (strGroup == null) {
            return 1;
        }
        if (strGroup.contains("format=mpd-time-csf")) {
            return 0;
        }
        return strGroup.contains("format=m3u8-aapl") ? 2 : 1;
    }

    public static Object[] u4hrVG5i(Object[] objArr, int i10) {
        MY3jR.eszJ2B0a(i10 <= objArr.length);
        return Arrays.copyOf(objArr, i10);
    }

    public static void uTIfLNK0(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static int uYRSwDm(long j10, long j11) {
        if (j10 < j11) {
            return -1;
        }
        return j10 == j11 ? 0 : 1;
    }

    public static long wZvYQ(long j10, float f10) {
        return f10 == 1.0f ? j10 : Math.round(j10 / ((double) f10));
    }

    public static int wtGiK9b(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager == null) {
            return -1;
        }
        return audioManager.generateAudioSessionId();
    }

    public static boolean yRhi0ouT(int i10) {
        return i10 == 3 || i10 == 2 || i10 == 268435456 || i10 == 536870912 || i10 == 805306368 || i10 == 4;
    }

    public static void ydGaB1bU(Display display, Point point) {
        display.getRealSize(point);
    }

    public static long yiLiUsMh(long j10, float f10) {
        return f10 == 1.0f ? j10 : Math.round(j10 * ((double) f10));
    }

    public static float yxejkub(float f10, float f11, float f12) {
        return Math.max(f11, Math.min(f10, f12));
    }

    public static String z3luKc(Object[] objArr) {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < objArr.length; i10++) {
            sb2.append(objArr[i10].getClass().getSimpleName());
            if (i10 < objArr.length - 1) {
                sb2.append(", ");
            }
        }
        return sb2.toString();
    }

    public static int zDWsfFRp(List list, Comparable comparable, boolean z10, boolean z11) {
        int i10;
        int i11;
        int iBinarySearch = Collections.binarySearch(list, comparable);
        if (iBinarySearch < 0) {
            i11 = ~iBinarySearch;
        } else {
            int size = list.size();
            while (true) {
                i10 = iBinarySearch + 1;
                if (i10 >= size || ((Comparable) list.get(i10)).compareTo(comparable) != 0) {
                    break;
                }
                iBinarySearch = i10;
            }
            i11 = z10 ? iBinarySearch : i10;
        }
        return z11 ? Math.min(list.size() - 1, i11) : i11;
    }

    public static int zgyCN88q(int[] iArr, int i10) {
        for (int i11 = 0; i11 < iArr.length; i11++) {
            if (iArr[i11] == i10) {
                return i11;
            }
        }
        return -1;
    }

    public static String zlPyDfl(int i10) {
        switch (i10) {
            case -2:
                return "none";
            case -1:
                return SDKConstants.UNKNOWN;
            case 0:
                return "default";
            case 1:
                return "audio";
            case 2:
                return "video";
            case 3:
                return "text";
            case 4:
                return "image";
            case 5:
                return "metadata";
            case 6:
                return "camera motion";
            default:
                if (i10 < 10000) {
                    return "?";
                }
                StringBuilder sb2 = new StringBuilder(20);
                sb2.append("custom (");
                sb2.append(i10);
                sb2.append(")");
                return sb2.toString();
        }
    }

    public static String m7KrVcu(int i10) {
        if (i10 == 0) {
            return "NO";
        }
        if (i10 == 1) {
            return "NO_UNSUPPORTED_TYPE";
        }
        if (i10 == 2) {
            return COsHXoE.lkWiPHsNuMMqqv;
        }
        if (i10 == 3) {
            return "NO_EXCEEDS_CAPABILITIES";
        }
        if (i10 == 4) {
            return "YES";
        }
        throw new IllegalStateException();
    }

    public static Object[] qLLw0g(Object[] objArr) {
        return objArr;
    }

    public static Object zPJpxWz(Object obj) {
        return obj;
    }
}
