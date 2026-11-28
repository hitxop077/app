package com.paytmbank.walletnew;

import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MBkY20 implements FUFQHvXg, SendMoneyToBankDataSource.IJRPaytmBankDataCallback {
    public double aXYSYCVY;
    public String dUI84;
    public double eLbhX59K;
    public double eszJ2B0a;
    public double ivfTYNl;
    public String oZ7qYn;
    public String osx7Pl0E;
    public String q1ORKN;
    public String qLLw0g;
    public boolean rjljd6i;
    public VsPVe uTIfLNK0;
    public com.paytmbank.walletnew.p2b.data.source.MY3jR uYRSwDm;
    public double zDWsfFRp;
    public String zPJpxWz;

    public MBkY20(VsPVe mView, String TAG, com.paytmbank.walletnew.p2b.data.source.MY3jR sendMoneyToBankRemoteDataSource) {
        Intrinsics.checkNotNullParameter(mView, "mView");
        Intrinsics.checkNotNullParameter(TAG, "TAG");
        Intrinsics.checkNotNullParameter(sendMoneyToBankRemoteDataSource, "sendMoneyToBankRemoteDataSource");
        this.q1ORKN = TAG;
        this.uTIfLNK0 = mView;
        this.uYRSwDm = sendMoneyToBankRemoteDataSource;
    }

    @Override // com.paytmbank.walletnew.FUFQHvXg
    public double a() {
        return this.zDWsfFRp;
    }

    @Override // com.paytmbank.walletnew.FUFQHvXg
    public String e() {
        return this.qLLw0g;
    }

    @Override // com.paytmbank.walletnew.FUFQHvXg
    public void eszJ2B0a(double d10) {
        this.eszJ2B0a = d10;
    }

    @Override // com.paytmbank.walletnew.FUFQHvXg
    public double f() {
        return this.ivfTYNl;
    }

    @Override // com.paytmbank.walletnew.FUFQHvXg
    public double g() {
        return this.eLbhX59K;
    }

    @Override // com.paytmbank.walletnew.FUFQHvXg
    public double getAmount() {
        return this.eszJ2B0a;
    }

    @Override // com.paytmbank.walletnew.FUFQHvXg
    public String i() {
        return this.dUI84;
    }

    @Override // com.paytmbank.walletnew.FUFQHvXg
    public void ivfTYNl(String str, String str2, String str3, boolean z10, String str4, String str5) {
        this.osx7Pl0E = str;
        this.dUI84 = str2;
        this.oZ7qYn = str3;
        this.rjljd6i = z10;
        this.zPJpxWz = str4;
        this.qLLw0g = str5;
    }

    @Override // com.paytmbank.walletnew.FUFQHvXg
    public void j() {
        VsPVe vsPVe = this.uTIfLNK0;
        Intrinsics.checkNotNull(vsPVe);
        vsPVe.showProgressBar();
        com.paytmbank.walletnew.p2b.data.source.MY3jR mY3jR = this.uYRSwDm;
        Intrinsics.checkNotNull(mY3jR);
        mY3jR.getComission(this, null, null, null, false, this.q1ORKN);
    }

    @Override // com.paytmbank.walletnew.FUFQHvXg
    public String m() {
        return this.oZ7qYn;
    }

    @Override // com.paytmbank.walletnew.FUFQHvXg
    public double n() {
        return this.aXYSYCVY;
    }

    @Override // com.paytmbank.walletnew.FUFQHvXg
    public String o() {
        return this.osx7Pl0E;
    }

    @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource.IJRPaytmBankDataCallback
    public void onError(PBNetworkCustomError pBNetworkCustomError) {
        VsPVe vsPVe = this.uTIfLNK0;
        if (vsPVe != null) {
            vsPVe.hideProgressBar();
        }
        VsPVe vsPVe2 = this.uTIfLNK0;
        if (vsPVe2 != null) {
            vsPVe2.handleError(pBNetworkCustomError);
        }
    }

    @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource.IJRPaytmBankDataCallback
    public void onSuccess(PBNetworkDataModel pBNetworkDataModel) {
        VsPVe vsPVe = this.uTIfLNK0;
        if (vsPVe != null) {
            vsPVe.hideProgressBar();
        }
        if (pBNetworkDataModel instanceof PxxW8Q1) {
            PxxW8Q1 pxxW8Q1 = (PxxW8Q1) pBNetworkDataModel;
            VsPVe vsPVe2 = this.uTIfLNK0;
            if (vsPVe2 != null) {
                vsPVe2.onCommisionDetailFetched(pxxW8Q1);
            }
        }
    }

    @Override // com.paytmbank.walletnew.FUFQHvXg
    public String p() {
        return this.zPJpxWz;
    }

    @Override // com.paytmbank.walletnew.FUFQHvXg
    public void saveAmountDetails(double d10, double d11, double d12, double d13, double d14) {
        this.eszJ2B0a = d10;
        this.aXYSYCVY = d11;
        this.eLbhX59K = d13;
        this.ivfTYNl = d12;
        this.zDWsfFRp = d14;
    }
}
