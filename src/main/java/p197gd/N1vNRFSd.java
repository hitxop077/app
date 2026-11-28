package p197gd;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.VI3TfJlk;
import java.util.ArrayList;
import net.one97.paytm.R;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.dynamicModule.AAnYcst;
import net.one97.paytm.dynamicModule.MY3jR;
import net.one97.paytm.utils.PGzD6265;
import net.one97.paytm.utils.PI2oT3rO;
import net.one97.storefront.client.SFEventPriority;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class N1vNRFSd {
    public static String aXYSYCVY = "Activity";
    public static String eszJ2B0a = "BottomSheet";

    public static String aXYSYCVY(int i10) {
        if (i10 == -100) {
            return "-100(INTERNAL_ERROR)";
        }
        switch (i10) {
            case -15:
                return "-15(APP_NOT_OWNED)";
            case -14:
                return "-14(PLAY_STORE_NOT_FOUND)";
            case -13:
                return "-13(SPLITCOMPAT_COPY_ERROR)";
            case -12:
                return "-12(SPLITCOMPAT_EMULATION_ERROR)";
            case -11:
                return "-11(SPLITCOMPAT_VERIFICATION_ERROR)";
            case SFEventPriority.LOW /* -10 */:
                return "-10(INSUFFICIENT_STORAGE)";
            default:
                switch (i10) {
                    case -8:
                        return "-8(INCOMPATIBLE_WITH_EXISTING_SESSION)";
                    case -7:
                        return "-7(ACCESS_DENIED)";
                    case -6:
                        return "-6(NETWORK_ERROR)";
                    case -5:
                        return "-5(API_NOT_AVAILABLE)";
                    case -4:
                        return "-4(SESSION_NOT_FOUND)";
                    case -3:
                        return "-3(INVALID_REQUEST)";
                    case -2:
                        return "-2(MODULE_UNAVAILABLE)";
                    case -1:
                        return "-1(ACTIVE_SESSIONS_LIMIT_EXCEEDED)";
                    case 0:
                        return "0(NO_ERROR)";
                    default:
                        return i10 + "(DEFAULT_ERROR)";
                }
        }
    }

    public static void dUI84(FragmentManager fragmentManager, String str, String str2, int i10, String str3) {
        try {
            MY3jR mY3jRTGEOvI2 = MY3jR.tGEOvI2(str, str2, i10, str3);
            if (fragmentManager != null) {
                mY3jRTGEOvI2.show(fragmentManager, "DynamicModuleErrorBottomSheet");
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static int eLbhX59K(String str) {
        str.getClass();
        switch (str) {
            case "chat":
                return R.drawable.ic_chat_home;
            case "movie":
                return R.drawable.ic_dd_entertainment;
            case "flight_dynamic":
                return R.drawable.ic_dd_travel;
            default:
                return 2131233359;
        }
    }

    public static ArrayList eszJ2B0a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("flight_dynamic");
        arrayList.add("movie");
        arrayList.add("flight_dynamic");
        return arrayList;
    }

    public static ArrayList ivfTYNl(String str) {
        new ArrayList();
        str.getClass();
        return null;
    }

    public static void oZ7qYn(Context context, U080F u080f, boolean z10) {
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        PI2oT3rO.MY3jR mY3jR = new PI2oT3rO.MY3jR();
        mY3jR.ivfTYNl(u080f.osx7Pl0E());
        mY3jR.eszJ2B0a(PGzD6265.q1ORKN());
        if (u080f.oZ7qYn() != -5000) {
            mY3jR.osx7Pl0E(String.valueOf(u080f.oZ7qYn()));
        }
        if (u080f.rjljd6i() != -5000) {
            mY3jR.dUI84(String.valueOf(u080f.rjljd6i()));
        }
        if (u080f.eLbhX59K() != -5000 || z10) {
            mY3jR.eLbhX59K(aXYSYCVY(u080f.eLbhX59K()));
        }
        if (u080f.aXYSYCVY() != -5000) {
            mY3jR.aXYSYCVY(String.valueOf(u080f.aXYSYCVY()));
        }
        if (u080f.zDWsfFRp() != null) {
            mY3jR.zDWsfFRp(u080f.zDWsfFRp());
        }
        n1vNRFSd.oG3PNj(mY3jR);
        PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.DFMLog.stringValue, context);
    }

    public static void osx7Pl0E(AppCompatActivity appCompatActivity, String str, VI3TfJlk vI3TfJlk) {
        AAnYcst aAnYcstNcaY0ovd = AAnYcst.ncaY0ovd(str);
        aAnYcstNcaY0ovd.eKMa02P(vI3TfJlk);
        if (appCompatActivity == null || !appCompatActivity.getLifecycle().aXYSYCVY().isAtLeast(VI3TfJlk.AAnYcst.RESUMED)) {
            return;
        }
        aAnYcstNcaY0ovd.show(appCompatActivity.getSupportFragmentManager(), "DynamicModuleLoaderBottomSheet");
    }

    public static void rjljd6i(Context context, String str, int i10, int i11, String str2) {
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        PI2oT3rO.MY3jR mY3jR = new PI2oT3rO.MY3jR();
        mY3jR.ivfTYNl(str);
        mY3jR.eszJ2B0a(PGzD6265.q1ORKN());
        if (i10 != -5000) {
            mY3jR.dUI84(String.valueOf(i10));
        }
        if (i11 != -5000) {
            mY3jR.eLbhX59K(aXYSYCVY(i11));
        }
        if (str2 != null) {
            mY3jR.zDWsfFRp(str2);
        }
        n1vNRFSd.oG3PNj(mY3jR);
        PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.DFMLog.stringValue, context);
    }

    public static String zDWsfFRp(String str) {
        int i10;
        str.getClass();
        switch (str) {
            case "chat":
                i10 = R.string.title_chat;
                break;
            case "movie":
                i10 = R.string.title_paytm_entertainment;
                break;
            case "flight_dynamic":
                i10 = R.string.title_dynamic_flight;
                break;
            default:
                i10 = R.string.paytm;
                break;
        }
        return CJRJarvisApplication.getAppContext().getResources().getString(i10);
    }
}
