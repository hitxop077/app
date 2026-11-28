package p484pp;

import C6.AAnYcst;
import android.content.Context;
import com.google.android.material.bottomsheet.RFQ3AA8;
import com.paytmbank.bankCommon.prefs.BankSharedPrefs;
import net.one97.paytm.utils.CPitRVD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class MY3jR {
    public static boolean dUI84(Context context) {
        return true;
    }

    public static net.one97.paytm.utils.MY3jR eLbhX59K(Context context) {
        int iRJCQt16 = CPitRVD.aXYSYCVY(context.getApplicationContext()).rJCQt16(BankSharedPrefs.KEY_ACC_STATUS, 0, true);
        net.one97.paytm.utils.MY3jR mY3jR = net.one97.paytm.utils.MY3jR.NOT_APPLIED;
        if (iRJCQt16 == mY3jR.getNumVal()) {
            return mY3jR;
        }
        net.one97.paytm.utils.MY3jR mY3jR2 = net.one97.paytm.utils.MY3jR.PROCESSING;
        if (iRJCQt16 == mY3jR2.getNumVal()) {
            return mY3jR2;
        }
        net.one97.paytm.utils.MY3jR mY3jR3 = net.one97.paytm.utils.MY3jR.ISSUED;
        return iRJCQt16 == mY3jR3.getNumVal() ? mY3jR3 : net.one97.paytm.utils.MY3jR.DEFAULT;
    }

    public static void eszJ2B0a(Context context) {
        AAnYcst aAnYcstAXYSYCVY = CPitRVD.aXYSYCVY(context.getApplicationContext());
        aAnYcstAXYSYCVY.eImdmIyv("is_bank_user", false, true);
        aAnYcstAXYSYCVY.eImdmIyv(BankSharedPrefs.KEY_IS_PASSCODE_SET, false, true);
        aAnYcstAXYSYCVY.eImdmIyv(BankSharedPrefs.KEY_IS_BANK_LEAD, false, true);
        aAnYcstAXYSYCVY.eImdmIyv(BankSharedPrefs.KEY_OPEN_BANK_INVITE, false, true);
        aAnYcstAXYSYCVY.wtGiK9b(BankSharedPrefs.KEY_IS_BANK_KYC, "N", true);
        aAnYcstAXYSYCVY.wtGiK9b(BankSharedPrefs.KEY_PAN, "N", true);
        aAnYcstAXYSYCVY.wtGiK9b(BankSharedPrefs.KEY_FORM60, "N", true);
        aAnYcstAXYSYCVY.wtGiK9b(BankSharedPrefs.KEY_NOMINEE, "N", true);
        aAnYcstAXYSYCVY.wtGiK9b(BankSharedPrefs.KEY_AADHAAR, "N", true);
        aAnYcstAXYSYCVY.eImdmIyv(BankSharedPrefs.KEY_SHOW_BANK_POP_UP, true, true);
        aAnYcstAXYSYCVY.eTQUrp(BankSharedPrefs.KEY_ACC_STATUS, net.one97.paytm.utils.MY3jR.DEFAULT.getNumVal(), true);
        aAnYcstAXYSYCVY.eTQUrp(BankSharedPrefs.KEY_SHOW_OPEN_BANK_BOTTOM_SHEET_COUNT, 1, true);
        aAnYcstAXYSYCVY.eImdmIyv(BankSharedPrefs.KEY_SHOW_ACTIVATE_PDC_POPUP, false, true);
        aAnYcstAXYSYCVY.eImdmIyv("bank_item_first_click", false, true);
    }

    public static void oZ7qYn(Context context, int i10) {
        AAnYcst aAnYcstAXYSYCVY = CPitRVD.aXYSYCVY(context.getApplicationContext());
        if (i10 == net.one97.paytm.utils.MY3jR.NOT_APPLIED.getNumVal()) {
            aAnYcstAXYSYCVY.eTQUrp(BankSharedPrefs.KEY_ACC_STATUS, 1, true);
        } else if (i10 == net.one97.paytm.utils.MY3jR.PROCESSING.getNumVal()) {
            aAnYcstAXYSYCVY.eTQUrp(BankSharedPrefs.KEY_ACC_STATUS, 2, true);
        } else if (i10 == net.one97.paytm.utils.MY3jR.ISSUED.getNumVal()) {
            aAnYcstAXYSYCVY.eTQUrp(BankSharedPrefs.KEY_ACC_STATUS, 3, true);
        }
    }

    public static boolean osx7Pl0E(Context context) {
        return CPitRVD.aXYSYCVY(context.getApplicationContext()).rJCQt16(BankSharedPrefs.KEY_ACC_STATUS, 0, true) == net.one97.paytm.utils.MY3jR.ISSUED.getNumVal();
    }

    public static void qLLw0g(Context context, boolean z10) {
        CPitRVD.aXYSYCVY(context.getApplicationContext()).eImdmIyv("ppb_customer", z10, true);
    }

    public static void rjljd6i(Context context, boolean z10) {
        CPitRVD.aXYSYCVY(context.getApplicationContext()).eImdmIyv(BankSharedPrefs.KEY_OPEN_BANK_INVITE, z10, true);
    }

    public static RFQ3AA8 zDWsfFRp() {
        return null;
    }

    public static void zPJpxWz(Context context, boolean z10) {
        CPitRVD.aXYSYCVY(context.getApplicationContext()).eImdmIyv(BankSharedPrefs.KEY_IS_BANK_LEAD, z10, true);
    }

    public static void aXYSYCVY(Context context) {
    }

    public static void ivfTYNl(Context context) {
    }
}
