package com.paytmbank.walletnew;

import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RFQ3AA8 extends p497q7.Lx1jI {
    public static final RFQ3AA8 rtsRj = new RFQ3AA8();

    public static final void hvhb3(Context context, GMtmhHQ gMtmhHQ, DialogInterface.OnCancelListener onCancelListener, DialogInterface dialog, int i10) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.cancel();
        if (p497q7.Lx1jI.eGN7m5(context)) {
            HTkVBZ3.eszJ2B0a(context.getApplicationContext()).aXYSYCVY(gMtmhHQ);
        } else {
            rtsRj.p7HVIC(gMtmhHQ, context, onCancelListener);
        }
    }

    public final String cD2sVQK(double d10) {
        String str = new DecimalFormat("##,##,##,##,###.##").format(d10);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final String i79wcYC(Context context) {
        if (TextUtils.isEmpty(NaInibRC.rjljd6i().oZ7qYn())) {
            return "Paytm Wallet";
        }
        String strOZ7qYn = NaInibRC.rjljd6i().oZ7qYn();
        Intrinsics.checkNotNull(strOZ7qYn);
        return strOZ7qYn;
    }

    public final String jbLylZb7(String str) {
        Date date;
        try {
            date = new SimpleDateFormat("dd-MM-yyy", Locale.US).parse(str);
        } catch (ParseException unused) {
            date = null;
        }
        return new SimpleDateFormat("dd MMM yyyy", Locale.US).format(date);
    }

    public final void p7HVIC(final GMtmhHQ gMtmhHQ, final Context context, final DialogInterface.OnCancelListener onCancelListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        androidx.appcompat.app.AAnYcst.MY3jR mY3jR = new androidx.appcompat.app.AAnYcst.MY3jR(context);
        mY3jR.setTitle(context.getResources().getString(KOcix7AQ.wallet_passbook_no_connection));
        mY3jR.osx7Pl0E(context.getResources().getString(KOcix7AQ.wallet_passbook_no_internet));
        mY3jR.qLLw0g(context.getResources().getString(KOcix7AQ.wallet_passbook_network_retry_yes), new DialogInterface.OnClickListener() { // from class: com.paytmbank.walletnew.AAnYcst
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                RFQ3AA8.hvhb3(context, gMtmhHQ, onCancelListener, dialogInterface, i10);
            }
        });
        if (onCancelListener != null) {
            mY3jR.oZ7qYn(onCancelListener);
        }
        mY3jR.uYRSwDm();
    }

    public final String puVo4fuE(double d10) {
        String str = new DecimalFormat("##,##,##,##,###.00").format(d10);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final androidx.appcompat.app.AAnYcst vZVj6pRS(Context context, String str, String str2, String str3, String str4, boolean z10, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2) {
        Intrinsics.checkNotNull(context);
        androidx.appcompat.app.AAnYcst.MY3jR mY3jR = new androidx.appcompat.app.AAnYcst.MY3jR(context);
        mY3jR.setTitle(str);
        mY3jR.osx7Pl0E(str2);
        if (!TextUtils.isEmpty(str3)) {
            mY3jR.qLLw0g(str3, onClickListener);
        }
        if (!TextUtils.isEmpty(str4)) {
            mY3jR.dUI84(str4, onClickListener2);
        }
        mY3jR.aXYSYCVY(z10);
        androidx.appcompat.app.AAnYcst aAnYcstUYRSwDm = mY3jR.uYRSwDm();
        Intrinsics.checkNotNullExpressionValue(aAnYcstUYRSwDm, "show(...)");
        return aAnYcstUYRSwDm;
    }

    public final String x2wCHV(double d10) {
        if (StringsKt.indexOf$default((CharSequence) cD2sVQK(d10), ".", 0, false, 6, (Object) null) > 0) {
            if (d10 >= 1.0d || d10 <= 0.0d) {
                return puVo4fuE(d10);
            }
            return "0" + puVo4fuE(d10);
        }
        if (d10 >= 1.0d || d10 <= 0.0d) {
            return cD2sVQK(d10);
        }
        return "0" + cD2sVQK(d10);
    }

    public final int yTRok27e(Date date, Date date2) {
        if (date == null || date2 == null) {
            return 0;
        }
        return (int) ((date2.getTime() - date.getTime()) / ((long) 86400000));
    }
}
