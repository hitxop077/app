package com.paytmbank.walletnew;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.Window;
import android.widget.TextView;
import com.paytm.utility.CustomTypefaceSpan;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class XrElQq extends p497q7.Lx1jI {
    public static final XrElQq rtsRj = new XrElQq();

    public final void adXMZ(Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        p497q7.Lx1jI.vX83xAS8(activity, activity.getResources().getString(KOcix7AQ.wallet_passbook_no_connection), activity.getResources().getString(KOcix7AQ.wallet_passbook_no_internet));
    }

    public final String cD2sVQK(Context context) {
        AZpXlk8 aZpXlk8 = AZpXlk8.eszJ2B0a;
        Context applicationContext = PassbookHelper.getImplListener().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        String strZDWsfFRp = aZpXlk8.zDWsfFRp(applicationContext, CJRConstants.PASS_WALLET_GRADE_KYC_STATE, "", false);
        return strZDWsfFRp == null ? "" : strZDWsfFRp;
    }

    public final void hvhb3(Context context, String str) {
        if (context != null) {
            AZpXlk8 aZpXlk8 = AZpXlk8.eszJ2B0a;
            Context applicationContext = PassbookHelper.getImplListener().getApplicationContext();
            Intrinsics.checkNotNull(applicationContext);
            aZpXlk8.zPJpxWz(applicationContext, "pref_key_wallet_balance", str, true);
        }
    }

    public final void i79wcYC(Activity activity, DialogInterface.OnClickListener onClickListener) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        androidx.appcompat.app.AAnYcst.MY3jR mY3jR = new androidx.appcompat.app.AAnYcst.MY3jR(activity);
        mY3jR.setTitle(activity.getResources().getString(KOcix7AQ.wallet_passbook_no_connection));
        mY3jR.osx7Pl0E(activity.getResources().getString(KOcix7AQ.wallet_passbook_no_internet));
        mY3jR.qLLw0g(activity.getResources().getString(KOcix7AQ.wallet_passbook_network_retry_yes), onClickListener);
        mY3jR.uYRSwDm();
    }

    public final void jbLylZb7(Activity activity, String str, String str2, DialogInterface.OnClickListener onClickListener) {
        if (activity != null) {
            try {
                if (activity.isFinishing()) {
                    return;
                }
                if (str == null) {
                    str = "";
                }
                if (str2 == null) {
                    str2 = "";
                }
                androidx.appcompat.app.AAnYcst.MY3jR mY3jR = new androidx.appcompat.app.AAnYcst.MY3jR(activity);
                mY3jR.setTitle(str);
                mY3jR.osx7Pl0E(str2);
                mY3jR.qLLw0g(activity.getResources().getString(KOcix7AQ.wallet_passbook_ok), onClickListener);
                mY3jR.aXYSYCVY(false);
                mY3jR.uYRSwDm();
            } catch (Exception unused) {
            }
        }
    }

    public final void lyNDS(Context context, String str) {
        AZpXlk8 aZpXlk8 = AZpXlk8.eszJ2B0a;
        Context applicationContext = PassbookHelper.getImplListener().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        aZpXlk8.zPJpxWz(applicationContext, "kyc_state", str, true);
        Context applicationContext2 = PassbookHelper.getImplListener().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext2);
        aZpXlk8.zPJpxWz(applicationContext2, CJRConstants.PASS_WALLET_GRADE_KYC_STATE, str, false);
    }

    public final void p7HVIC(String amount, TextView txt) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(txt, "txt");
        if (TextUtils.isEmpty(amount)) {
            return;
        }
        try {
            Typeface typefaceCreate = (txt.getTypeface() == null || txt.getTypeface() != null) ? Typeface.create("sans-serif-medium", 1) : null;
            Typeface typefaceCreate2 = (txt.getTypeface() == null || txt.getTypeface() != null) ? Typeface.create("sans-serif-light", 0) : null;
            List<String> listSplit = new Regex("\\.").split(amount, 0);
            if (!listSplit.isEmpty()) {
                ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        listEmptyList = CollectionsKt.emptyList();
                        break;
                    } else if (listIterator.previous().length() != 0) {
                        listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                        break;
                    }
                }
            } else {
                listEmptyList = CollectionsKt.emptyList();
                break;
            }
            String[] strArr = (String[]) listEmptyList.toArray(new String[0]);
            if (strArr != null && strArr.length >= 1) {
                int length = strArr[0].length();
                int length2 = amount.length();
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(amount);
                spannableStringBuilder.setSpan(new CustomTypefaceSpan("", typefaceCreate), 0, length, 34);
                if (StringsKt.contains$default((CharSequence) amount, (CharSequence) ".", false, 2, (Object) null)) {
                    spannableStringBuilder.setSpan(new CustomTypefaceSpan("", typefaceCreate2), length, length2, 34);
                }
                txt.setText(spannableStringBuilder);
            }
        } catch (Exception unused) {
        }
    }

    public final boolean puVo4fuE(Context context) {
        if (context == null) {
            return false;
        }
        AZpXlk8 aZpXlk8 = AZpXlk8.eszJ2B0a;
        Context applicationContext = PassbookHelper.getImplListener().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        return aZpXlk8.osx7Pl0E(applicationContext, "add_money_refund_setting", false, true);
    }

    public final String vZVj6pRS(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str == null) {
            return "";
        }
        switch (str.hashCode()) {
            case -1991355703:
                return !str.equals("accept_money") ? "" : "accept_money";
            case -1903828497:
                return !str.equals("show_code") ? "" : "show_code";
            case -1744309939:
                return !str.equals("scanner_only") ? "" : "scanner_only";
            case -1486739036:
                return !str.equals("wallet_to_ppb") ? "" : "wallet_to_ppb";
            case -1152004902:
                return !str.equals("sendmoneymobile") ? "" : "sendmoneymobile";
            case -1102914125:
                return !str.equals("lifafa") ? "" : "lifafa";
            case -619964558:
                return !str.equals("send_money_bank") ? "" : "send_money_bank";
            case -46456017:
                return !str.equals("transfer_money_bank") ? "" : "send_money_bank";
            case 116765:
                return !str.equals("vip") ? "" : "vip";
            case 337854370:
                return !str.equals("add_money") ? "" : "wallet_type_add";
            case 704464919:
                return !str.equals("request_money_dl") ? "" : "request_money_dl";
            case 821988681:
                return !str.equals("send_money") ? "" : "wallet_type_pay";
            case 1375125493:
                return !str.equals("cash_ledger") ? "" : "wallet_type_pay";
            case 1740443408:
                return !str.equals("request_money") ? "" : "wallet_type_request";
            case 1799528586:
                return !str.equals("money_transfer") ? "" : "money_transfer";
            case 1910961662:
                return !str.equals("scanner") ? "" : "scanner";
            case 1992578977:
                return !str.equals("insurance_buy") ? "" : "insurance_buy";
            default:
                return "";
        }
    }

    public final String x2wCHV(String str, String str2, String str3) {
        try {
            return new SimpleDateFormat(str2).format(new SimpleDateFormat(str, Locale.ENGLISH).parse(str3));
        } catch (Exception unused) {
            return "";
        }
    }

    public final Dialog yTRok27e(Activity activity) {
        if (activity == null) {
            return null;
        }
        try {
            Dialog dialog = new Dialog(activity);
            dialog.requestWindowFeature(1);
            dialog.setCancelable(false);
            dialog.setContentView(UpCEL.wallet_pass_lyt_progress_bar);
            Window window = dialog.getWindow();
            Intrinsics.checkNotNull(window);
            window.setBackgroundDrawableResource(GOEop.transparent);
            return dialog;
        } catch (Exception unused) {
            return null;
        }
    }
}
