package com.paytmbank.walletnew.passbook.main.entity;

import android.text.TextUtils;
import com.paytmbank.walletnew.KOcix7AQ;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.passbook.beans.CJRSubWallet;
import java.util.ArrayList;
import p497q7.IJQvNt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class MultiSubWallet extends CJRSubWallet {
    private final boolean mEnableActionButton;
    private ArrayList<CJRSubWallet> subWalletList;

    public MultiSubWallet(int i10) {
        this(i10, false);
    }

    public void addSubWallet(CJRSubWallet cJRSubWallet) {
        this.subWalletList.add(cJRSubWallet);
    }

    @Override // com.paytmbank.walletnew.passbook.beans.CJRSubWallet
    /* JADX INFO: renamed from: getBalance */
    public double getMBalance() {
        double mBalance = 0.0d;
        for (int i10 = 0; i10 < this.subWalletList.size(); i10++) {
            if (!this.subWalletList.get(i10).isExpired()) {
                mBalance += this.subWalletList.get(i10).getMBalance();
            }
        }
        return mBalance;
    }

    @Override // com.paytmbank.walletnew.passbook.beans.CJRSubWallet
    public String getDisplayName() {
        if (!IJQvNt.aXYSYCVY(super.getDisplayName())) {
            return super.getDisplayName();
        }
        for (int i10 = 0; i10 < this.subWalletList.size(); i10++) {
            if (!this.subWalletList.get(i10).isExpired()) {
                return this.subWalletList.get(i10).getDisplayName();
            }
        }
        return this.subWalletList.get(0).getDisplayName();
    }

    @Override // com.paytmbank.walletnew.passbook.beans.CJRSubWallet
    /* JADX INFO: renamed from: getIssuerMetadata */
    public String getMIssuerMetadata() {
        if (!IJQvNt.aXYSYCVY(super.getMIssuerMetadata())) {
            return super.getMIssuerMetadata();
        }
        String mIssuerMetadata = this.subWalletList.get(0).getMIssuerMetadata();
        for (int i10 = 0; i10 < this.subWalletList.size(); i10++) {
            if (!this.subWalletList.get(i10).isExpired() && this.subWalletList.get(i10).getIssuedOnTime() > 0) {
                mIssuerMetadata = this.subWalletList.get(i10).getMIssuerMetadata();
            }
        }
        return !TextUtils.isEmpty(mIssuerMetadata) ? String.format(PassbookHelper.getImplListener().getApplicationContext().getString(KOcix7AQ.wallet_passbook_wallet_issuedby), mIssuerMetadata) : mIssuerMetadata;
    }

    @Override // com.paytmbank.walletnew.passbook.beans.CJRSubWallet
    /* JADX INFO: renamed from: getMetaData */
    public String getMMetaData() {
        if (!IJQvNt.aXYSYCVY(super.getMMetaData())) {
            return super.getMMetaData();
        }
        if (this.subWalletList.size() > 0) {
            return this.subWalletList.get(0).getDisplayName();
        }
        return null;
    }

    public ArrayList<CJRSubWallet> getSubWalletList() {
        return this.subWalletList;
    }

    @Override // com.paytmbank.walletnew.passbook.beans.CJRSubWallet
    public String getSubWalletName() {
        return this.subWalletList.isEmpty() ? "" : this.subWalletList.get(0).getSubWalletName();
    }

    public boolean isActionButtonEnabled() {
        return this.mEnableActionButton;
    }

    public MultiSubWallet(int i10, boolean z10) {
        this.subWalletList = new ArrayList<>();
        setSubWalletType(i10);
        this.mEnableActionButton = z10;
    }
}
