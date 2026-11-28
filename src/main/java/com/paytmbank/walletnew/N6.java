package com.paytmbank.walletnew;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.passbook.beans.PBCJRTransaction;
import com.paytmbank.walletnew.passbook.transactionDetail.RecentTransactionsActivity;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class N6 extends AndroidViewModel implements SKLHgO6, HQRREN {
    public androidx.lifecycle.AfGFIA dNE3s;
    public final int fdmP9GD;
    public String gmzPK;
    public androidx.lifecycle.AfGFIA i2VlO;
    public boolean njNibPNp;
    public androidx.lifecycle.AfGFIA pz7TsV;
    public boolean vo5p9AUA;
    public androidx.lifecycle.AfGFIA vskcqLTQ;
    public int xINpNt2d;
    public String zYD7SXW6;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N6(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.fdmP9GD = 100;
        this.vskcqLTQ = new androidx.lifecycle.AfGFIA();
        this.pz7TsV = new androidx.lifecycle.AfGFIA();
        this.dNE3s = new androidx.lifecycle.AfGFIA();
        this.i2VlO = new androidx.lifecycle.AfGFIA();
    }

    private final void p5ixf7A() {
        this.vskcqLTQ.postValue(Boolean.FALSE);
    }

    private final void t6NhO2() {
        this.vskcqLTQ.postValue(Boolean.TRUE);
    }

    public final androidx.lifecycle.AfGFIA hdY4U1I() {
        return this.i2VlO;
    }

    public final androidx.lifecycle.AfGFIA hk3cm() {
        return this.dNE3s;
    }

    public final int i8UtiT() {
        return this.xINpNt2d;
    }

    public final void mdZSo(GMtmhHQ gMtmhHQ) {
        t6NhO2();
        if (gMtmhHQ != null) {
            HTkVBZ3.eszJ2B0a(getApplication()).aXYSYCVY(gMtmhHQ);
        }
    }

    public final void n40GqHTQ(boolean z10) {
        this.njNibPNp = z10;
    }

    @Override // com.paytmbank.walletnew.SKLHgO6
    public void onErrorResponse(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
        p5ixf7A();
        if (pBNetworkCustomError != null) {
            this.i2VlO.postValue(pBNetworkCustomError);
        }
    }

    /* JADX WARN: Code duplicated, block: B:60:0x011c A[Catch: JSONException -> 0x0148, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0148, blocks: (B:17:0x006a, B:20:0x0083, B:30:0x009b, B:32:0x00a0, B:50:0x00db, B:69:0x0143, B:35:0x00aa, B:38:0x00b4, B:41:0x00be, B:44:0x00c8, B:60:0x011c, B:63:0x0126, B:67:0x0139, B:64:0x012c, B:66:0x0134, B:47:0x00d2, B:51:0x0101, B:54:0x010a, B:57:0x0113, B:68:0x013c), top: B:76:0x006a }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0126 A[Catch: JSONException -> 0x0148, TRY_ENTER, TryCatch #0 {JSONException -> 0x0148, blocks: (B:17:0x006a, B:20:0x0083, B:30:0x009b, B:32:0x00a0, B:50:0x00db, B:69:0x0143, B:35:0x00aa, B:38:0x00b4, B:41:0x00be, B:44:0x00c8, B:60:0x011c, B:63:0x0126, B:67:0x0139, B:64:0x012c, B:66:0x0134, B:47:0x00d2, B:51:0x0101, B:54:0x010a, B:57:0x0113, B:68:0x013c), top: B:76:0x006a }] */
    /* JADX WARN: Code duplicated, block: B:64:0x012c A[Catch: JSONException -> 0x0148, TryCatch #0 {JSONException -> 0x0148, blocks: (B:17:0x006a, B:20:0x0083, B:30:0x009b, B:32:0x00a0, B:50:0x00db, B:69:0x0143, B:35:0x00aa, B:38:0x00b4, B:41:0x00be, B:44:0x00c8, B:60:0x011c, B:63:0x0126, B:67:0x0139, B:64:0x012c, B:66:0x0134, B:47:0x00d2, B:51:0x0101, B:54:0x010a, B:57:0x0113, B:68:0x013c), top: B:76:0x006a }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0134 A[Catch: JSONException -> 0x0148, TryCatch #0 {JSONException -> 0x0148, blocks: (B:17:0x006a, B:20:0x0083, B:30:0x009b, B:32:0x00a0, B:50:0x00db, B:69:0x0143, B:35:0x00aa, B:38:0x00b4, B:41:0x00be, B:44:0x00c8, B:60:0x011c, B:63:0x0126, B:67:0x0139, B:64:0x012c, B:66:0x0134, B:47:0x00d2, B:51:0x0101, B:54:0x010a, B:57:0x0113, B:68:0x013c), top: B:76:0x006a }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void pRC4y(PBCJRTransaction transaction) {
        String strAXYSYCVY;
        String strRjljd6i;
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        if (!this.vo5p9AUA && !this.njNibPNp) {
            this.zYD7SXW6 = transaction.getPayeeId();
            this.gmzPK = transaction.getPayerId();
            transaction.getMTxnType();
            if (AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().isStaging()) {
                strAXYSYCVY = "https://wallet-staging.paytmbank.com/service/wrapper/searchUserTransactionHistory";
            } else {
                strAXYSYCVY = NaInibRC.rjljd6i().aXYSYCVY(AddMoneyGTMConstants.BANK_PASSBOOK_USER_TRANSACTION_HISTORY_URL);
                Intrinsics.checkNotNull(strAXYSYCVY);
            }
            String strELbhX59K = p497q7.Lx1jI.eLbhX59K(getApplication(), strAXYSYCVY);
            HashMap map = new HashMap();
            String bankSSOToken = PassbookHelper.getImplListener().getBankSSOToken();
            if (bankSSOToken != null && (strRjljd6i = com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) != null) {
                map.put("ssotoken", strRjljd6i);
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("startLimit", this.xINpNt2d);
                    jSONObject2.put("lastLimit", this.xINpNt2d + this.fdmP9GD);
                    String mType = transaction.getMType();
                    if (mType == null) {
                        jSONObject2.put("txnType", transaction.getMType());
                    } else {
                        int iHashCode = mType.hashCode();
                        if (iHashCode != 49) {
                            if (iHashCode != 50) {
                                if (iHashCode != 53) {
                                    if (iHashCode != 1667) {
                                        if (iHashCode != 1731) {
                                            switch (iHashCode) {
                                                case 1570:
                                                    if (!mType.equals("13")) {
                                                    }
                                                    break;
                                                case 1571:
                                                    if (!mType.equals("14")) {
                                                    }
                                                    break;
                                                case 1572:
                                                    if (!mType.equals("15")) {
                                                    }
                                                    break;
                                                case 1573:
                                                    if (!mType.equals(AddMoneyConstants.ADD_MONEY_CASHBACK_VERTICAL_ID)) {
                                                    }
                                                    break;
                                                default:
                                                    break;
                                            }
                                            JSONArray jSONArray = new JSONArray();
                                            jSONArray.put(13).put(14).put(15).put(16).put(47);
                                            jSONObject2.put("txnType", jSONArray);
                                        } else if (mType.equals("69")) {
                                            if (!p497q7.IJQvNt.aXYSYCVY(this.zYD7SXW6)) {
                                                jSONObject2.put("accompanimentId", this.zYD7SXW6);
                                            } else if (!p497q7.IJQvNt.aXYSYCVY(this.gmzPK)) {
                                                jSONObject2.put("accompanimentId", this.gmzPK);
                                            }
                                            Unit unit = Unit.INSTANCE;
                                        }
                                        jSONObject2.put("txnType", transaction.getMType());
                                    } else if (mType.equals("47")) {
                                        JSONArray jSONArray2 = new JSONArray();
                                        jSONArray2.put(13).put(14).put(15).put(16).put(47);
                                        jSONObject2.put("txnType", jSONArray2);
                                    } else {
                                        jSONObject2.put("txnType", transaction.getMType());
                                    }
                                } else if (mType.equals("5")) {
                                    if (!p497q7.IJQvNt.aXYSYCVY(this.zYD7SXW6)) {
                                        jSONObject2.put("accompanimentId", this.zYD7SXW6);
                                    } else if (!p497q7.IJQvNt.aXYSYCVY(this.gmzPK)) {
                                        jSONObject2.put("accompanimentId", this.gmzPK);
                                    }
                                    Unit unit2 = Unit.INSTANCE;
                                } else {
                                    jSONObject2.put("txnType", transaction.getMType());
                                }
                            } else if (mType.equals("2")) {
                                if (!p497q7.IJQvNt.aXYSYCVY(this.zYD7SXW6)) {
                                    jSONObject2.put("accompanimentId", this.zYD7SXW6);
                                } else if (!p497q7.IJQvNt.aXYSYCVY(this.gmzPK)) {
                                    jSONObject2.put("accompanimentId", this.gmzPK);
                                }
                                Unit unit3 = Unit.INSTANCE;
                            } else {
                                jSONObject2.put("txnType", transaction.getMType());
                            }
                        } else if (mType.equals("1")) {
                            if (!p497q7.IJQvNt.aXYSYCVY(this.zYD7SXW6)) {
                                jSONObject2.put("accompanimentId", this.zYD7SXW6);
                            } else if (!p497q7.IJQvNt.aXYSYCVY(this.gmzPK)) {
                                jSONObject2.put("accompanimentId", this.gmzPK);
                            }
                            Unit unit4 = Unit.INSTANCE;
                        } else {
                            jSONObject2.put("txnType", transaction.getMType());
                        }
                    }
                    jSONObject.put("request", jSONObject2);
                } catch (JSONException unused) {
                }
                MwFCYRl mwFCYRl = new MwFCYRl(strELbhX59K, this, this, new QpOuCt(), SSyfW.eszJ2B0a.aXYSYCVY(), map, jSONObject.toString(), PBCommonNetworkCall.VerticalId.PB_WALLET, PBCommonNetworkCall.UserFacing.USER_FACING, RecentTransactionsActivity.class.getSimpleName());
                if (p497q7.Lx1jI.eGN7m5(getApplication())) {
                    mdZSo(mwFCYRl);
                } else {
                    this.pz7TsV.postValue(mwFCYRl);
                }
            }
        }
    }

    public final void pYrsb() {
        this.xINpNt2d = 0;
        this.njNibPNp = false;
        this.vo5p9AUA = false;
    }

    public final void q621agW(int i10) {
        this.xINpNt2d = i10;
    }

    public final androidx.lifecycle.AfGFIA ueK9oLv() {
        return this.vskcqLTQ;
    }

    public final void vY04b(boolean z10) {
        this.vo5p9AUA = z10;
    }

    public final androidx.lifecycle.AfGFIA vZ7b2() {
        return this.pz7TsV;
    }

    @Override // com.paytmbank.walletnew.HQRREN
    /* JADX INFO: renamed from: wsnPLH, reason: merged with bridge method [inline-methods] */
    public void onResponse(PBNetworkDataModel pBNetworkDataModel) {
        p5ixf7A();
        this.dNE3s.postValue(pBNetworkDataModel);
    }
}
