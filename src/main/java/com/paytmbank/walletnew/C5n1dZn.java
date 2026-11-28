package com.paytmbank.walletnew;

import android.text.TextUtils;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class C5n1dZn implements O4dWSEah {
    public final com.paytmbank.walletnew.p2b.data.source.MY3jR aXYSYCVY;
    public boolean eLbhX59K;
    public final EqoNERY eszJ2B0a;
    public String ivfTYNl;
    public final boolean zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements SendMoneyToBankDataSource.IJRPaytmBankDataCallback {
        public AAnYcst() {
        }

        @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource.IJRPaytmBankDataCallback
        public void onError(PBNetworkCustomError pBNetworkCustomError) {
            C5n1dZn.this.eszJ2B0a.uvpAZ(pBNetworkCustomError);
        }

        @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource.IJRPaytmBankDataCallback
        public void onSuccess(PBNetworkDataModel pBNetworkDataModel) {
            C5n1dZn.this.eszJ2B0a.mbqfW(pBNetworkDataModel);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements SendMoneyToBankDataSource.IJRPaytmBankDataCallback {
        public MY3jR() {
        }

        @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource.IJRPaytmBankDataCallback
        public void onError(PBNetworkCustomError pBNetworkCustomError) {
            C5n1dZn.this.eszJ2B0a.b();
            C5n1dZn.this.eszJ2B0a.wtGiK9b(pBNetworkCustomError);
        }

        @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource.IJRPaytmBankDataCallback
        public void onSuccess(PBNetworkDataModel pBNetworkDataModel) {
            Intrinsics.checkNotNull(pBNetworkDataModel, "null cannot be cast to non-null type com.paytmbank.walletnew.coreModel.PBBankDetails");
            TfJvu4q tfJvu4q = (TfJvu4q) pBNetworkDataModel;
            C5n1dZn.this.eszJ2B0a.b();
            if (tfJvu4q.a() == null) {
                C5n1dZn.this.eszJ2B0a.jwHWK(null);
                return;
            }
            String str = tfJvu4q.a().getmBranchAddress();
            Intrinsics.checkNotNullExpressionValue(str, "getmBranchAddress(...)");
            if (TextUtils.isEmpty(str) || str.length() < 2) {
                C5n1dZn.this.eszJ2B0a.jwHWK(tfJvu4q.a().getBranch());
            } else {
                C5n1dZn.this.eszJ2B0a.jwHWK(str);
            }
        }
    }

    public C5n1dZn(EqoNERY mView, com.paytmbank.walletnew.p2b.data.source.MY3jR mY3jR, boolean z10, String TAG) {
        Intrinsics.checkNotNullParameter(mView, "mView");
        Intrinsics.checkNotNullParameter(TAG, "TAG");
        this.eszJ2B0a = mView;
        this.aXYSYCVY = mY3jR;
        this.zDWsfFRp = z10;
        this.ivfTYNl = TAG;
    }

    @Override // com.paytmbank.walletnew.O4dWSEah
    public boolean a(String str) {
        return CLofV.wtGiK9b(str);
    }

    @Override // com.paytmbank.walletnew.O4dWSEah
    public boolean b() {
        return this.eLbhX59K;
    }

    @Override // com.paytmbank.walletnew.O4dWSEah
    public boolean c(String str) {
        if (!TextUtils.isEmpty(str)) {
            return true;
        }
        this.eszJ2B0a.p();
        return false;
    }

    @Override // com.paytmbank.walletnew.XoX1tMk
    public void destroy() {
        com.paytmbank.walletnew.p2b.data.source.MY3jR mY3jR = this.aXYSYCVY;
        if (mY3jR != null) {
            mY3jR.cancelRequestsWithTag(this.ivfTYNl);
        }
    }

    @Override // com.paytmbank.walletnew.O4dWSEah
    public boolean e(String str) {
        if (a(str)) {
            return true;
        }
        this.eszJ2B0a.w();
        return false;
    }

    @Override // com.paytmbank.walletnew.O4dWSEah
    public void eImdmIyv(String str, boolean z10) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (z10) {
            this.eszJ2B0a.a();
        }
        com.paytmbank.walletnew.p2b.data.source.MY3jR mY3jR = this.aXYSYCVY;
        if (mY3jR != null) {
            mY3jR.validateIfscCode(new MY3jR(), str, this.ivfTYNl);
        }
    }

    @Override // com.paytmbank.walletnew.O4dWSEah
    public boolean mK94T(String str, boolean z10, String str2) {
        if (TextUtils.isEmpty(str) || !z10) {
            this.eszJ2B0a.f();
            return false;
        }
        if (StringsKt.equals(AddMoneyConstants.SENDER_BANK_IFSC, str, true) && !TextUtils.isEmpty(str2)) {
            Intrinsics.checkNotNull(str2);
            int length = str2.length() - 1;
            int i10 = 0;
            boolean z11 = false;
            while (i10 <= length) {
                boolean z12 = Intrinsics.compare((int) str2.charAt(!z11 ? i10 : length), 32) <= 0;
                if (z11) {
                    if (!z12) {
                        break;
                    }
                    length--;
                } else if (z12) {
                    i10++;
                } else {
                    z11 = true;
                }
            }
            if (str2.subSequence(i10, length + 1).toString().length() < 12) {
                this.eszJ2B0a.h();
                return false;
            }
        }
        return true;
    }

    @Override // com.paytmbank.walletnew.O4dWSEah
    public void sMxPLer(String str) {
        com.paytmbank.walletnew.p2b.data.source.MY3jR mY3jR;
        if (TextUtils.isEmpty(str) || (mY3jR = this.aXYSYCVY) == null) {
            return;
        }
        mY3jR.validateIfscCode(new AAnYcst(), str, this.ivfTYNl);
    }

    @Override // com.paytmbank.walletnew.O4dWSEah
    public boolean a(String str, String str2) {
        return StringsKt.equals(str, str2, true);
    }

    @Override // com.paytmbank.walletnew.XoX1tMk
    public void start() {
    }
}
