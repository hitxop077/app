package com.paytmbank.walletnew;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.walletwrapper.WalletRoboTextView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR*\u0010\u0016\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011j\n\u0012\u0004\u0012\u00020\u0012\u0018\u0001`\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/paytmbank/walletnew/W7ePUN;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "njNibPNp", "I", "position", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "vo5p9AUA", "Ljava/util/ArrayList;", "displayMonthsList", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class W7ePUN extends Fragment {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public int position;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public ArrayList displayMonthsList;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        int i10;
        ArrayList<String> stringArrayList;
        String str;
        List listSplit$default;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Bundle arguments = getArguments();
        String str2 = null;
        if (arguments != null) {
            Context applicationContext = PassbookHelper.getImplListener().getApplicationContext();
            i10 = arguments.getInt(applicationContext != null ? applicationContext.getString(KOcix7AQ.wallet_passbook_spend_analytics_position) : null);
        } else {
            i10 = 0;
        }
        this.position = i10;
        if (arguments != null) {
            Context applicationContext2 = PassbookHelper.getImplListener().getApplicationContext();
            stringArrayList = arguments.getStringArrayList(applicationContext2 != null ? applicationContext2.getString(KOcix7AQ.wallet_passbook_spend_analytics_month_list) : null);
        } else {
            stringArrayList = null;
        }
        this.displayMonthsList = stringArrayList;
        View viewInflate = inflater.inflate(UpCEL.wallet_pass_fragment_spend_analytics_home, container, false);
        WalletRoboTextView walletRoboTextView = (WalletRoboTextView) viewInflate.findViewById(IN53Wicu.tvMonth);
        ArrayList arrayList = this.displayMonthsList;
        if (arrayList != null && (str = (String) arrayList.get(this.position)) != null && (listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null)) != null) {
            str2 = (String) listSplit$default.get(0);
        }
        walletRoboTextView.setText(str2);
        return viewInflate;
    }
}
