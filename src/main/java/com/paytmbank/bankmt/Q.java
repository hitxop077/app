package com.paytmbank.bankmt;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytmbank.walletnew.utilitycommon.common.model.WalletLimitsResponseModelAddMoneyV2;
import com.paytmbank.walletnew.walletlanding.model.AMCashWalletResponse;
import com.paytmbank.walletnew.walletlanding.model.AMCashWalletV2;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.wallet.TwoFADetails;
import net.one97.paytm.common.entity.wallet.UserWalletFreezeDetails;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public class Q implements Parcelable {
    public b0 dNE3s;
    public String fdmP9GD;
    public S gmzPK;
    public L njNibPNp;
    public b0 pz7TsV;
    public X vo5p9AUA;
    public boolean vskcqLTQ;
    public HashMap xINpNt2d;
    public a0 zYD7SXW6;
    public static final MY3jR i2VlO = new MY3jR(null);
    public static final Parcelable.Creator<Q> CREATOR = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final Q[] newArray(int i10) {
            return new Q[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final Q createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return Q.i2VlO.eszJ2B0a(parcel);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public void aXYSYCVY(Q q10, Parcel parcel, int i10) {
            Intrinsics.checkNotNullParameter(q10, "<this>");
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            q10.aXYSYCVY(parcel, i10);
        }

        public Q eszJ2B0a(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new Q(parcel);
        }

        public MY3jR() {
        }
    }

    public Q(L l10, X x10, S s10, a0 a0Var) {
        this.njNibPNp = l10;
        this.vo5p9AUA = x10;
        this.gmzPK = s10;
        this.zYD7SXW6 = a0Var;
    }

    public final void aXYSYCVY(Parcel parcel, int i10) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeParcelable(this.njNibPNp, i10);
        parcel.writeParcelable(this.vo5p9AUA, i10);
        parcel.writeParcelable(this.zYD7SXW6, i10);
        parcel.writeParcelable(this.gmzPK, i10);
        parcel.writeSerializable(this.xINpNt2d);
        parcel.writeString(this.fdmP9GD);
        parcel.writeByte(this.vskcqLTQ ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.pz7TsV, i10);
        parcel.writeParcelable(this.dNE3s, i10);
    }

    public final void dUI84(WalletLimitsResponseModelAddMoneyV2 walletLimitsResponseModelAddMoneyV2) {
        WalletLimitsResponseModelAddMoneyV2.Response response;
        a0 a0Var = this.zYD7SXW6;
        if (a0Var != null) {
            a0Var.oZ7qYn(String.valueOf((walletLimitsResponseModelAddMoneyV2 == null || (response = walletLimitsResponseModelAddMoneyV2.getResponse()) == null) ? null : response.getIsLimitApplicable()));
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002a  */
    public final void eLbhX59K(BankMtGetUserDetailResponse bankMtGetUserDetailResponse) {
        ResponseItem response;
        String customerName;
        ResponseItem response2;
        ResponseItem response3;
        ResponseItem response4;
        X x10 = this.vo5p9AUA;
        String strRjljd6i = x10 != null ? x10.rjljd6i() : null;
        if (strRjljd6i != null && strRjljd6i.length() != 0) {
            X x11 = this.vo5p9AUA;
            if (x11 != null) {
                customerName = x11.rjljd6i();
            } else {
                customerName = null;
            }
        } else if (bankMtGetUserDetailResponse == null || (response = bankMtGetUserDetailResponse.getResponse()) == null) {
            customerName = null;
        } else {
            customerName = response.getCustomerName();
        }
        X x12 = this.vo5p9AUA;
        if (x12 != null) {
            x12.uYRSwDm(customerName);
            x12.oZ7qYn(String.valueOf((bankMtGetUserDetailResponse == null || (response4 = bankMtGetUserDetailResponse.getResponse()) == null) ? null : response4.getCustId()));
            x12.q1ORKN((bankMtGetUserDetailResponse == null || (response3 = bankMtGetUserDetailResponse.getResponse()) == null) ? null : response3.getLimitFreeze());
            x12.zDWsfFRp((bankMtGetUserDetailResponse == null || (response2 = bankMtGetUserDetailResponse.getResponse()) == null) ? null : response2.getAccountType());
            x12.eLbhX59K(bankMtGetUserDetailResponse != null ? bankMtGetUserDetailResponse.getRequestGuid() : null);
        }
    }

    public final void ivfTYNl(S s10) {
        this.gmzPK = s10;
    }

    public final void oZ7qYn(AMCashWalletV2 aMCashWalletV2) {
        AMCashWalletResponse response;
        TwoFADetails twoFaDetails;
        AMCashWalletResponse response2;
        TwoFADetails twoFaDetails2;
        AMCashWalletResponse response3;
        TwoFADetails twoFaDetails3;
        AMCashWalletResponse response4;
        UserWalletFreezeDetails userWalletFreezeDetails;
        AMCashWalletResponse response5;
        UserWalletFreezeDetails userWalletFreezeDetails2;
        AMCashWalletResponse response6;
        AMCashWalletResponse response7;
        a0 a0Var = this.zYD7SXW6;
        if (a0Var != null) {
            Boolean boolIsPassCodeExist = null;
            a0Var.zPJpxWz((aMCashWalletV2 == null || (response7 = aMCashWalletV2.getResponse()) == null) ? null : response7.getMWalletGrade());
            a0Var.zDWsfFRp((aMCashWalletV2 == null || (response6 = aMCashWalletV2.getResponse()) == null) ? null : Double.valueOf(response6.getMPaytmBankWalletBalance()));
            a0Var.ivfTYNl((aMCashWalletV2 == null || (response5 = aMCashWalletV2.getResponse()) == null || (userWalletFreezeDetails2 = response5.getUserWalletFreezeDetails()) == null) ? null : userWalletFreezeDetails2.getFreezeCode());
            a0Var.q1ORKN((aMCashWalletV2 == null || (response4 = aMCashWalletV2.getResponse()) == null || (userWalletFreezeDetails = response4.getUserWalletFreezeDetails()) == null) ? null : userWalletFreezeDetails.getWalletRbiState());
            a0Var.dUI84((aMCashWalletV2 == null || (response3 = aMCashWalletV2.getResponse()) == null || (twoFaDetails3 = response3.getTwoFaDetails()) == null) ? null : twoFaDetails3.getTwoFaEnabled());
            a0Var.uYRSwDm((aMCashWalletV2 == null || (response2 = aMCashWalletV2.getResponse()) == null || (twoFaDetails2 = response2.getTwoFaDetails()) == null) ? null : twoFaDetails2.getAmount());
            if (aMCashWalletV2 != null && (response = aMCashWalletV2.getResponse()) != null && (twoFaDetails = response.getTwoFaDetails()) != null) {
                boolIsPassCodeExist = twoFaDetails.isPassCodeExist();
            }
            a0Var.eLbhX59K(boolIsPassCodeExist);
        }
    }

    public final void osx7Pl0E(X x10) {
        this.vo5p9AUA = x10;
    }

    public final a0 q1ORKN() {
        return this.zYD7SXW6;
    }

    public final X qLLw0g() {
        return this.vo5p9AUA;
    }

    public final L rjljd6i() {
        return this.njNibPNp;
    }

    public void uTIfLNK0() {
        if (this.njNibPNp == null) {
            this.njNibPNp = new L(null, null, null, null, null, null, null, 0, null, null, null, null, null, null, 16383, null);
        }
        if (this.vo5p9AUA == null) {
            this.vo5p9AUA = new X(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 524287, null);
        }
        if (this.gmzPK == null) {
            this.gmzPK = new S(null, null, null, null, null, null, null, null, null, null, null, null, null, 0L, 0L, 0L, null, null, null, null, null, 2097151, null);
        }
        if (this.zYD7SXW6 == null) {
            this.zYD7SXW6 = new a0(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 134217727, null);
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        i2VlO.aXYSYCVY(this, dest, i10);
    }

    public final void zDWsfFRp(L l10) {
        this.njNibPNp = l10;
    }

    public final S zPJpxWz() {
        return this.gmzPK;
    }

    public /* synthetic */ Q(L l10, X x10, S s10, a0 a0Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : l10, (i10 & 2) != 0 ? null : x10, (i10 & 4) != 0 ? null : s10, (i10 & 8) != 0 ? null : a0Var);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0076  */
    public Q(Parcel parcel) {
        boolean z10;
        Serializable serializable;
        this(0 == true ? 1 : 0, null, null, null, 15, null);
        this.njNibPNp = parcel != null ? (L) parcel.readParcelable(L.class.getClassLoader()) : null;
        this.vo5p9AUA = parcel != null ? (X) parcel.readParcelable(X.class.getClassLoader()) : null;
        this.zYD7SXW6 = parcel != null ? (a0) parcel.readParcelable(a0.class.getClassLoader()) : null;
        this.gmzPK = parcel != null ? (S) parcel.readParcelable(S.class.getClassLoader()) : null;
        this.xINpNt2d = (HashMap) ((parcel == null || (serializable = parcel.readSerializable()) == null) ? new HashMap() : serializable);
        this.fdmP9GD = parcel != null ? parcel.readString() : null;
        if (parcel != null) {
            z10 = 1 == parcel.readByte();
        }
        this.vskcqLTQ = z10;
    }

    public final void uYRSwDm() {
    }
}
