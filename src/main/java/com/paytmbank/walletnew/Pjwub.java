package com.paytmbank.walletnew;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.paytmbank.walletnew.passbook.beans.CJRSubWallet;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Locale;
import p012a8.QSF.unxpZGuGQEiNMG;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class Pjwub extends androidx.viewpager.widget.MY3jR {
    public TextView fdmP9GD;
    public ArrayList gmzPK;
    public Context njNibPNp;
    public LayoutInflater vo5p9AUA;
    public ImageView vskcqLTQ;
    public TextView xINpNt2d;
    public TextView zYD7SXW6;

    public Pjwub(Context context, ArrayList arrayList) {
        this.njNibPNp = context;
        this.gmzPK = arrayList;
        this.vo5p9AUA = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // androidx.viewpager.widget.MY3jR
    public void destroyItem(ViewGroup viewGroup, int i10, Object obj) {
        viewGroup.removeView((LinearLayout) obj);
    }

    @Override // androidx.viewpager.widget.MY3jR
    public int getCount() {
        return this.gmzPK.size();
    }

    @Override // androidx.viewpager.widget.MY3jR
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }

    public final void ivfTYNl(CJRSubWallet cJRSubWallet) {
        if (cJRSubWallet.getMSubWalletType() == 7 && cJRSubWallet.getMIssuerId() != null && cJRSubWallet.getMIssuerId().equalsIgnoreCase(this.njNibPNp.getString(KOcix7AQ.wallet_passbook_gamepind_wallet_issuer_id))) {
            this.fdmP9GD.setVisibility(8);
        }
    }

    @Override // androidx.viewpager.widget.MY3jR
    public Object instantiateItem(ViewGroup viewGroup, int i10) {
        View viewInflate = this.vo5p9AUA.inflate(UpCEL.wallet_pass_subwallet_pager_item, viewGroup, false);
        this.zYD7SXW6 = (TextView) viewInflate.findViewById(IN53Wicu.tv_issued_by);
        this.vskcqLTQ = (ImageView) viewInflate.findViewById(IN53Wicu.iv_issuer_image);
        this.xINpNt2d = (TextView) viewInflate.findViewById(IN53Wicu.tv_amount_balance);
        this.fdmP9GD = (TextView) viewInflate.findViewById(IN53Wicu.tv_request_expires);
        CJRSubWallet cJRSubWallet = (CJRSubWallet) this.gmzPK.get(i10);
        if (!p497q7.IJQvNt.aXYSYCVY(cJRSubWallet.getMIssuerMetadata())) {
            this.zYD7SXW6.setText(cJRSubWallet.getMIssuerMetadata());
        }
        if (!TextUtils.isEmpty(cJRSubWallet.getMExpiry())) {
            this.fdmP9GD.setText(String.format(this.njNibPNp.getResources().getString(KOcix7AQ.wallet_passbook_food_wallet_expires), RFQ3AA8.rtsRj.jbLylZb7(cJRSubWallet.getMExpiry())));
        }
        String str = new DecimalFormat(unxpZGuGQEiNMG.ZZHhj, DecimalFormatSymbols.getInstance(Locale.ENGLISH)).format(cJRSubWallet.getMBalance());
        XrElQq.rtsRj.p7HVIC(this.njNibPNp.getString(KOcix7AQ.wallet_passbook_subwallet_balance) + " " + str, this.xINpNt2d);
        viewGroup.addView(viewInflate);
        ivfTYNl(cJRSubWallet);
        return viewInflate;
    }
}
