package com.paytmbank.walletnew.passbook.statementDownload;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.paytmbank.walletnew.UpCEL;
import com.paytmbank.walletnew.W8ZYB;
import java.util.Calendar;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class MY3jR extends W8ZYB implements c.MY3jR {
    public c njNibPNp;

    @Override // com.paytmbank.walletnew.passbook.statementDownload.c.MY3jR
    public boolean dq5uT66(String str, int i10) {
        return false;
    }

    @Override // com.paytmbank.walletnew.passbook.statementDownload.c.MY3jR
    public boolean e(String str) {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (this.njNibPNp == null) {
            c cVar = new c();
            this.njNibPNp = cVar;
            cVar.osx7Pl0E("dd MMM yyyy");
        }
        this.njNibPNp.zDWsfFRp(activity);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(UpCEL.wallet_pass_w_calendar_view, viewGroup, false);
        int iTF6en9aP = Lx1jI.tF6en9aP(getActivity());
        viewInflate.setPadding(iTF6en9aP, 0, iTF6en9aP, 0);
        boolean z10 = getArguments().getInt("key_index") == 1;
        this.njNibPNp.ivfTYNl(viewInflate, z10);
        Calendar calendar = Calendar.getInstance();
        calendar.add(2, z10 ? 0 : -1);
        this.njNibPNp.eLbhX59K(calendar.get(1), calendar.get(2) + 1, calendar.get(5));
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        c cVar = this.njNibPNp;
        if (cVar != null) {
            cVar.dUI84();
        }
    }
}
