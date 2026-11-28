package com.paytmbank.walletnew;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class GJMKnq extends androidx.fragment.app.AfGFIA {
    public ArrayList njNibPNp;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GJMKnq(FragmentManager fragmentManager, ArrayList arrayList) {
        super(fragmentManager);
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        this.njNibPNp = arrayList;
    }

    @Override // androidx.viewpager.widget.MY3jR
    public int getCount() {
        ArrayList arrayList = this.njNibPNp;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // androidx.fragment.app.AfGFIA
    public Fragment getItem(int i10) {
        Bundle bundle = new Bundle();
        Context applicationContext = PassbookHelper.getImplListener().getApplicationContext();
        bundle.putInt(applicationContext != null ? applicationContext.getString(KOcix7AQ.wallet_passbook_spend_analytics_position) : null, i10);
        Context applicationContext2 = PassbookHelper.getImplListener().getApplicationContext();
        bundle.putStringArrayList(applicationContext2 != null ? applicationContext2.getString(KOcix7AQ.wallet_passbook_spend_analytics_month_list) : null, this.njNibPNp);
        W7ePUN w7ePUN = new W7ePUN();
        w7ePUN.setArguments(bundle);
        return w7ePUN;
    }
}
