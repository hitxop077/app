package com.paytmbank.walletnew.passbook.giftVoucher;

import Jq.nWf.npHpAFFKC;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.paytmbank.walletnew.F2eIDhA8;
import com.paytmbank.walletnew.IN53Wicu;
import com.paytmbank.walletnew.KOcix7AQ;
import com.paytmbank.walletnew.NkLCk;
import com.paytmbank.walletnew.UpCEL;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class AAnYcst extends RecyclerView.GU39Hcg {
    public ArrayList gmzPK = new MY3jR();
    public ArrayList njNibPNp;
    public LNd998w vo5p9AUA;

    /* JADX INFO: renamed from: com.paytmbank.walletnew.passbook.giftVoucher.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class ViewOnClickListenerC1295AAnYcst implements View.OnClickListener {
        public final /* synthetic */ NkLCk njNibPNp;

        public ViewOnClickListenerC1295AAnYcst(NkLCk nkLCk) {
            this.njNibPNp = nkLCk;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AAnYcst.this.vo5p9AUA.onClick(this.njNibPNp);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w {
        void onClick(NkLCk nkLCk);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends ArrayList {
        public MY3jR() {
            add("#2cce86");
            add("#6c7cff");
            add("#ffa400");
            add("#b069ec");
            add("#40cdd8");
            add("#fd5c7f");
            add("#f2c110");
            add("#f36bb4");
            add("#3ab6f4");
            add("#a6b7be");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends RecyclerView.GMtmhHQ {
        public TextView gmzPK;
        public TextView njNibPNp;
        public TextView vo5p9AUA;
        public TextView xINpNt2d;
        public TextView zYD7SXW6;

        public RFQ3AA8(View view) {
            super(view);
            this.njNibPNp = (TextView) view.findViewById(IN53Wicu.gvImageTitle);
            this.vo5p9AUA = (TextView) view.findViewById(IN53Wicu.tvGvFrom);
            this.gmzPK = (TextView) view.findViewById(IN53Wicu.gvExpires);
            this.zYD7SXW6 = (TextView) view.findViewById(IN53Wicu.tvRedeemAmount);
            this.xINpNt2d = (TextView) view.findViewById(IN53Wicu.tvGvRedeem);
        }
    }

    public AAnYcst(ArrayList arrayList, LNd998w lNd998w) {
        this.njNibPNp = arrayList;
        this.vo5p9AUA = lNd998w;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.njNibPNp.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
    public RFQ3AA8 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new RFQ3AA8(LayoutInflater.from(viewGroup.getContext()).inflate(UpCEL.wallet_pass_gv_redeem_item, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(RFQ3AA8 rfq3aa8, int i10) {
        String str = (String) this.gmzPK.get(i10 % 10);
        NkLCk nkLCk = (NkLCk) this.njNibPNp.get(i10);
        boolean zIsEmpty = TextUtils.isEmpty(nkLCk.b());
        String upperCase = npHpAFFKC.SKSQp;
        String strB = !zIsEmpty ? nkLCk.b() : upperCase;
        if (!TextUtils.isEmpty(strB)) {
            strB = strB.trim();
            String[] strArrSplit = strB.split(" ");
            String upperCase2 = String.valueOf(strArrSplit[0].charAt(0)).toUpperCase();
            if (strArrSplit.length > 1) {
                try {
                    upperCase = String.valueOf(strArrSplit[1].charAt(0)).toUpperCase();
                } catch (Exception unused) {
                }
            }
            upperCase = upperCase2 + upperCase;
        } else if (!TextUtils.isEmpty(nkLCk.c())) {
            upperCase = String.valueOf(nkLCk.c().substring(0, 2)).toUpperCase();
            strB = nkLCk.c();
        }
        String string = PassbookHelper.getImplListener().getApplicationContext().getString(KOcix7AQ.wallet_passbook_wallet_rs);
        String str2 = new DecimalFormat(F2eIDhA8.aXYSYCVY(Double.parseDouble(nkLCk.d())), DecimalFormatSymbols.getInstance(Locale.ENGLISH)).format(Double.parseDouble(nkLCk.d()));
        rfq3aa8.vo5p9AUA.setText(String.format(PassbookHelper.getImplListener().getApplicationContext().getString(KOcix7AQ.wallet_passbook_gv_from), strB));
        if (!TextUtils.isEmpty(upperCase)) {
            rfq3aa8.njNibPNp.setText(upperCase);
            rfq3aa8.njNibPNp.setBackgroundColor(Color.parseColor(str));
        }
        if (!TextUtils.isEmpty(nkLCk.a())) {
            rfq3aa8.gmzPK.setText(String.format(PassbookHelper.getImplListener().getApplicationContext().getString(KOcix7AQ.wallet_passbook_gv_expiry), F2eIDhA8.eLbhX59K("dd-MM-yyyy", "dd MMM yyyy", nkLCk.a())));
        }
        rfq3aa8.zYD7SXW6.setText(String.format(string, str2));
        rfq3aa8.xINpNt2d.setOnClickListener(new ViewOnClickListenerC1295AAnYcst(nkLCk));
    }
}
