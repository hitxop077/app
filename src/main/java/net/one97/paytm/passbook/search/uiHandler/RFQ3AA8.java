package net.one97.paytm.passbook.search.uiHandler;

import Ac.HicDZW;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import net.one97.paytm.passbook.Bv3FS;
import net.one97.paytm.passbook.Gyx10a;
import net.one97.paytm.passbook.U080F;
import net.one97.paytm.passbook.search.activity.SearchTransactionHistory;
import net.one97.paytm.passbook.utility.GTMLoader;
import net.one97.paytm.passbook.utility.NUIvmoc;
import net.one97.paytm.passbook.utility.UvR31Td;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class RFQ3AA8 {
    public AppCompatTextView aXYSYCVY;
    public final SearchTransactionHistory eszJ2B0a;

    public RFQ3AA8(SearchTransactionHistory searchActivity) {
        Intrinsics.checkNotNullParameter(searchActivity, "searchActivity");
        this.eszJ2B0a = searchActivity;
    }

    public final void aXYSYCVY(ConstraintLayout rootViewCL) {
        Intrinsics.checkNotNullParameter(rootViewCL, "rootViewCL");
        this.aXYSYCVY = (AppCompatTextView) rootViewCL.findViewById(U080F.pleaseEnterThreeViewSearchV2);
    }

    public final void eLbhX59K() {
        if (this.eszJ2B0a.getShowSearchBarAndFilter()) {
            AppCompatTextView appCompatTextView = this.aXYSYCVY;
            AppCompatTextView appCompatTextView2 = null;
            if (appCompatTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pleaseEnterThreeViewSearchV2");
                appCompatTextView = null;
            }
            appCompatTextView.setTextColor(UvR31Td.dUI84(this.eszJ2B0a, Bv3FS.textNegativeStrong));
            AppCompatTextView appCompatTextView3 = this.aXYSYCVY;
            if (appCompatTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pleaseEnterThreeViewSearchV2");
                appCompatTextView3 = null;
            }
            AppCompatTextView appCompatTextView4 = this.aXYSYCVY;
            if (appCompatTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pleaseEnterThreeViewSearchV2");
            } else {
                appCompatTextView2 = appCompatTextView4;
            }
            appCompatTextView3.startAnimation(Ph.LNd998w.qLLw0g(appCompatTextView2, false));
        }
    }

    public final void eszJ2B0a(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (this.eszJ2B0a.getShowSearchBarAndFilter() && !this.eszJ2B0a.getMSearchTransactionHistoryViewModel().getPaymentHistorySearchTriggered()) {
            boolean z10 = text.length() > 0 && !ivfTYNl(text);
            zDWsfFRp(z10);
            if (z10) {
                this.eszJ2B0a.hideTransactionList();
            }
        }
    }

    public final boolean ivfTYNl(String str) {
        try {
            return str.length() >= GTMLoader.eszJ2B0a.xAepMXB();
        } catch (Exception e10) {
            HicDZW.zDWsfFRp(e10);
            return false;
        }
    }

    public final void zDWsfFRp(boolean z10) {
        if (this.eszJ2B0a.getShowSearchBarAndFilter()) {
            AppCompatTextView appCompatTextView = this.aXYSYCVY;
            AppCompatTextView appCompatTextView2 = null;
            if (appCompatTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pleaseEnterThreeViewSearchV2");
                appCompatTextView = null;
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = this.eszJ2B0a.getString(Gyx10a.passbook_enter_three_characters);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(GTMLoader.eszJ2B0a.xAepMXB())}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            appCompatTextView.setText(str);
            AppCompatTextView appCompatTextView3 = this.aXYSYCVY;
            if (appCompatTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pleaseEnterThreeViewSearchV2");
                appCompatTextView3 = null;
            }
            appCompatTextView3.setTextColor(UvR31Td.dUI84(this.eszJ2B0a, Bv3FS.textNeutralMedium));
            AppCompatTextView appCompatTextView4 = this.aXYSYCVY;
            if (appCompatTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pleaseEnterThreeViewSearchV2");
            } else {
                appCompatTextView2 = appCompatTextView4;
            }
            NUIvmoc.c1pvtY(appCompatTextView2, z10);
        }
    }
}
