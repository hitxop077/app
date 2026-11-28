package net.one97.paytm.upi.common.util;

import Mj.UpiBankPspDetail;
import Mj.UpiSinglePspBankAccount;
import Oa.zP.COsHXoE;
import android.content.Context;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class W7Cnq5 {
    public static final void aXYSYCVY(EditText editText) {
        Intrinsics.checkNotNullParameter(editText, "<this>");
        try {
            Object systemService = editText.getContext().getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).hideSoftInputFromWindow(editText.getWindowToken(), 0);
        } catch (Exception unused) {
        }
    }

    public static final void eLbhX59K(View view, int i10, final Function1 onSafeClick) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(onSafeClick, "onSafeClick");
        view.setOnClickListener(new MY3jR(i10, new Function1() { // from class: net.one97.paytm.upi.common.util.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return W7Cnq5.ivfTYNl(onSafeClick, (View) obj);
            }
        }));
    }

    public static final Unit ivfTYNl(Function1 function1, View v10) {
        Intrinsics.checkNotNullParameter(v10, "v");
        function1.invoke(v10);
        return Unit.INSTANCE;
    }

    public static final void osx7Pl0E(EditText editText) {
        Intrinsics.checkNotNullParameter(editText, "<this>");
        try {
            Object systemService = editText.getContext().getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).showSoftInput(editText, 1);
        } catch (Exception unused) {
        }
    }

    public static /* synthetic */ void zDWsfFRp(View view, int i10, Function1 function1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 2000;
        }
        eLbhX59K(view, i10, function1);
    }

    public static final Go.AAnYcst dUI84(UpiSinglePspBankAccount upiSinglePspBankAccount, Context context, boolean z10) {
        String accountType;
        Intrinsics.checkNotNullParameter(upiSinglePspBankAccount, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        UpiBankPspDetail pspLinkedAccount = upiSinglePspBankAccount.getPspLinkedAccount();
        boolean zIsMpinSet = pspLinkedAccount != null ? pspLinkedAccount.isMpinSet() : false;
        String ifsc = upiSinglePspBankAccount.getIfsc();
        String str = COsHXoE.CuiuVeNQErLAp;
        String strSubstring = null;
        if (ifsc == null || !StringsKt.startsWith$default(ifsc, p497q7.SFMiYa.PAYTM_IFSC, false, 2, (Object) null) || (accountType = upiSinglePspBankAccount.getAccountType()) == null || !net.one97.paytm.pluginupi.common.utils.ZKBAd.eLbhX59K(accountType)) {
            String name = upiSinglePspBankAccount.getName();
            String maskedAccountNumber = upiSinglePspBankAccount.getMaskedAccountNumber();
            if (maskedAccountNumber != null) {
                strSubstring = maskedAccountNumber.substring(maskedAccountNumber.length() - 4);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            }
            String str2 = name + str + strSubstring;
            String string = zIsMpinSet ? context.getString(net.one97.paytm.upi.Gyx10a.check_balance) : context.getString(net.one97.paytm.upi.Gyx10a.upi_setting_reset_mpin);
            Intrinsics.checkNotNull(string);
            Go.AAnYcst aAnYcst = new Go.AAnYcst(str2, string, zIsMpinSet, null, false, null, null, 80, null);
            aAnYcst.aXYSYCVY(z10);
            return aAnYcst;
        }
        String string2 = context.getString(net.one97.paytm.upi.Gyx10a.upi_balance_paytm_bank_current);
        String maskedAccountNumber2 = upiSinglePspBankAccount.getMaskedAccountNumber();
        if (maskedAccountNumber2 != null) {
            strSubstring = maskedAccountNumber2.substring(maskedAccountNumber2.length() - 4);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        String str3 = string2 + str + strSubstring;
        String string3 = zIsMpinSet ? context.getString(net.one97.paytm.upi.Gyx10a.check_balance) : context.getString(net.one97.paytm.upi.Gyx10a.upi_setting_reset_mpin);
        Intrinsics.checkNotNull(string3);
        Go.AAnYcst aAnYcst2 = new Go.AAnYcst(str3, string3, zIsMpinSet, null, false, null, null, 80, null);
        aAnYcst2.aXYSYCVY(z10);
        return aAnYcst2;
    }
}
