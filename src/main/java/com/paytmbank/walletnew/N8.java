package com.paytmbank.walletnew;

import android.app.Application;
import android.text.TextUtils;
import android.webkit.URLUtil;
import androidx.lifecycle.AndroidViewModel;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.passbook.beans.PBCJRLedgerV2;
import com.paytmbank.walletnew.passbook.beans.PBCJRTransaction;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.passbook.utility.PassbookType;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.WalletEncryptedResult;
import com.paytmbank.walletnew.utilitycommon.WalletNetworkDataEncryption;
import com.paytmbank.walletnew.walletforMT.WalletAPIConstant;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.crypto.NoSuchPaddingException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class N8 extends AndroidViewModel implements HQRREN, SKLHgO6 {
    public int fdmP9GD;
    public androidx.lifecycle.AfGFIA gmzPK;
    public androidx.lifecycle.AfGFIA njNibPNp;
    public boolean pz7TsV;
    public androidx.lifecycle.AfGFIA vo5p9AUA;
    public boolean vskcqLTQ;
    public ArrayList xINpNt2d;
    public androidx.lifecycle.AfGFIA zYD7SXW6;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N8(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.njNibPNp = new androidx.lifecycle.AfGFIA();
        this.vo5p9AUA = new androidx.lifecycle.AfGFIA();
        this.gmzPK = new androidx.lifecycle.AfGFIA();
        this.zYD7SXW6 = new androidx.lifecycle.AfGFIA();
        this.xINpNt2d = new ArrayList();
    }

    public final androidx.lifecycle.AfGFIA hdY4U1I() {
        return this.zYD7SXW6;
    }

    public final boolean hk3cm() {
        return this.vskcqLTQ;
    }

    public final JSONObject i8UtiT(int i10, String str, String str2) throws JSONException {
        new JSONObject();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("userGuid", "");
        jSONObject.put("startLimit", this.fdmP9GD);
        jSONObject.put("lastLimit", 20);
        JSONObject jSONObject2 = new JSONObject();
        ArrayList arrayList = new ArrayList();
        if (i10 == PassbookType.TOLL.getValue()) {
            arrayList.add("TOLL");
            jSONObject2.put("subWalletType", new JSONArray((Collection) arrayList));
            jSONObject.put("subWalletParams", jSONObject2);
            jSONObject.put("walletTransactiontype", "ALL");
        } else if (i10 == PassbookType.GIFT_VOUCHER.getValue()) {
            arrayList.add(AddMoneyConstants.ADD_MONEY_DESTINATION_GV);
            jSONObject2.put("subWalletType", new JSONArray((Collection) arrayList));
            jSONObject.put("subWalletParams", jSONObject2);
            jSONObject.put("walletTransactiontype", "ALL");
        } else {
            if (p497q7.IJQvNt.aXYSYCVY(str) || StringsKt.equals("MAIN", str, true)) {
                arrayList.add("PAYTM WALLET");
            } else {
                Intrinsics.checkNotNull(str);
                arrayList.add(str);
            }
            jSONObject2.put("subWalletType", new JSONArray((Collection) arrayList));
            jSONObject.put("subWalletParams", jSONObject2);
            jSONObject.put("walletTransactiontype", "ALL");
        }
        jSONObject2.put("subWalletType", new JSONArray((Collection) arrayList));
        jSONObject.put("subWalletParams", jSONObject2);
        if (TextUtils.isEmpty(str2)) {
            jSONObject.put("walletTransactiontype", "ALL");
            return jSONObject;
        }
        jSONObject.put("walletTransactiontype", str2);
        return jSONObject;
    }

    @Override // com.paytmbank.walletnew.HQRREN
    /* JADX INFO: renamed from: mdZSo, reason: merged with bridge method [inline-methods] */
    public void onResponse(PBNetworkDataModel pBNetworkDataModel) throws ParseException {
        this.gmzPK.postValue(Boolean.FALSE);
        if (pBNetworkDataModel instanceof QpOuCt) {
            this.vskcqLTQ = false;
            QpOuCt qpOuCt = (QpOuCt) pBNetworkDataModel;
            ArrayList arrayListB = qpOuCt.b();
            if (arrayListB != null) {
                this.fdmP9GD += arrayListB.size();
            }
            ArrayList arrayListB2 = qpOuCt.b();
            Intrinsics.checkNotNullExpressionValue(arrayListB2, "getTransactionList(...)");
            n40GqHTQ(arrayListB2);
            t6NhO2();
            return;
        }
        if (pBNetworkDataModel instanceof PBCJRLedgerV2) {
            this.vskcqLTQ = false;
            PBCJRLedgerV2 pBCJRLedgerV2 = (PBCJRLedgerV2) pBNetworkDataModel;
            ArrayList<PBCJRTransaction> transactionList = pBCJRLedgerV2.getTransactionList();
            if (transactionList != null) {
                this.fdmP9GD += transactionList.size();
            }
            ArrayList<PBCJRTransaction> transactionList2 = pBCJRLedgerV2.getTransactionList();
            Intrinsics.checkNotNull(transactionList2, "null cannot be cast to non-null type java.util.ArrayList<com.paytmbank.walletnew.passbook.beans.PBCJRTransaction>");
            n40GqHTQ(transactionList2);
            t6NhO2();
        }
    }

    public final void n40GqHTQ(ArrayList arrayList) throws ParseException {
        String mTxnDate;
        if (arrayList.size() == 0) {
            this.pz7TsV = true;
        }
        if (this.xINpNt2d.size() <= 0 || (mTxnDate = ((PBCJRTransaction) CollectionsKt.last((List) this.xINpNt2d)).getMTxnDate()) == null) {
            mTxnDate = "";
        }
        Iterator it2 = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            PBCJRTransaction pBCJRTransaction = (PBCJRTransaction) next;
            String mTxnDate2 = pBCJRTransaction.getMTxnDate();
            if (mTxnDate2 == null) {
                mTxnDate2 = "";
            }
            String strQ621agW = q621agW(mTxnDate2);
            if (this.xINpNt2d.size() == 0) {
                this.xINpNt2d.add(new LIHzAH(strQ621agW));
            } else if (!StringsKt.equals(strQ621agW, mTxnDate, true)) {
                this.xINpNt2d.add(new LIHzAH(strQ621agW));
            }
            pBCJRTransaction.setmTxnDate(strQ621agW);
            this.xINpNt2d.add(pBCJRTransaction);
            mTxnDate = strQ621agW;
        }
    }

    @Override // com.paytmbank.walletnew.SKLHgO6
    public void onErrorResponse(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
        if (i10 == 401 || i10 == 403 || i10 == 410) {
            this.zYD7SXW6.postValue(pBNetworkCustomError);
        }
        this.gmzPK.postValue(Boolean.FALSE);
    }

    public final androidx.lifecycle.AfGFIA p5ixf7A() {
        return this.vo5p9AUA;
    }

    public final void pRC4y(GMtmhHQ request) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (p497q7.Lx1jI.eGN7m5(getApplication())) {
            HTkVBZ3.eszJ2B0a(getApplication()).aXYSYCVY(request);
        } else {
            this.vo5p9AUA.postValue(request);
        }
    }

    public final androidx.lifecycle.AfGFIA pYrsb() {
        return this.njNibPNp;
    }

    public final String q621agW(String str) throws ParseException {
        String str2 = new SimpleDateFormat("dd MMM yyyy").format(new SimpleDateFormat("yyyy-MM-dd").parse(str));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        String upperCase = str2.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    public final void t6NhO2() {
        this.njNibPNp.postValue(this.xINpNt2d);
    }

    public final androidx.lifecycle.AfGFIA ueK9oLv() {
        return this.gmzPK;
    }

    public final void vY04b(int i10, String str, String str2) throws JSONException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        String strRjljd6i;
        String keyHex;
        String ivHex;
        String keyHex2;
        String ivHex2;
        String str3 = "";
        if (this.pz7TsV || this.vskcqLTQ) {
            return;
        }
        this.gmzPK.postValue(Boolean.TRUE);
        JSONObject jSONObjectI8UtiT = i8UtiT(i10, str, str2);
        jSONObjectI8UtiT.put(CJRConstants.SPAYREQUEST, false);
        WalletNetworkDataEncryption walletNetworkDataEncryption = WalletNetworkDataEncryption.INSTANCE;
        WalletEncryptedResult walletEncryptedResultAesEncrypt = walletNetworkDataEncryption.aesEncrypt(jSONObjectI8UtiT, true);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("request", walletEncryptedResultAesEncrypt != null ? walletEncryptedResultAesEncrypt.getPayload() : null);
        String strQ1ORKN = NaInibRC.rjljd6i().q1ORKN();
        if (strQ1ORKN == null || !URLUtil.isValidUrl(strQ1ORKN)) {
            return;
        }
        String strAXYSYCVY = p497q7.Lx1jI.aXYSYCVY(getApplication(), strQ1ORKN);
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        map.put("Accept-Encoding", "gzip");
        map.putAll(SSyfW.eszJ2B0a.aXYSYCVY());
        String bankSSOToken = PassbookHelper.getImplListener().getBankSSOToken();
        if (bankSSOToken == null || (strRjljd6i = com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) == null) {
            return;
        }
        map.put("ssotoken", strRjljd6i);
        try {
            WalletAPIConstant walletAPIConstant = WalletAPIConstant.INSTANCE;
            String x_key = walletAPIConstant.getX_KEY();
            if (walletEncryptedResultAesEncrypt == null || (keyHex2 = walletEncryptedResultAesEncrypt.getKeyHex()) == null) {
                keyHex2 = "";
            }
            String strEncryptRSA = walletNetworkDataEncryption.encryptRSA(keyHex2);
            if (strEncryptRSA == null) {
                strEncryptRSA = "";
            }
            map.put(x_key, strEncryptRSA);
            String init_vector = walletAPIConstant.getINIT_VECTOR();
            if (walletEncryptedResultAesEncrypt == null || (ivHex2 = walletEncryptedResultAesEncrypt.getIvHex()) == null) {
                ivHex2 = "";
            }
            String strEncryptRSA2 = walletNetworkDataEncryption.encryptRSA(ivHex2);
            if (strEncryptRSA2 == null) {
                strEncryptRSA2 = "";
            }
            map.put(init_vector, strEncryptRSA2);
        } catch (Exception unused) {
        }
        PBCJRLedgerV2 pBCJRLedgerV2 = new PBCJRLedgerV2();
        if (walletEncryptedResultAesEncrypt == null || (keyHex = walletEncryptedResultAesEncrypt.getKeyHex()) == null) {
            keyHex = "";
        }
        pBCJRLedgerV2.setKey(keyHex);
        if (walletEncryptedResultAesEncrypt != null && (ivHex = walletEncryptedResultAesEncrypt.getIvHex()) != null) {
            str3 = ivHex;
        }
        pBCJRLedgerV2.setIv(str3);
        pRC4y(new MwFCYRl(strAXYSYCVY, this, this, pBCJRLedgerV2, SSyfW.eszJ2B0a.aXYSYCVY(), map, jSONObject.toString(), PBCommonNetworkCall.VerticalId.PB_WALLET, PBCommonNetworkCall.UserFacing.USER_FACING, N8.class.getName()));
    }

    public final boolean vZ7b2() {
        return this.pz7TsV;
    }

    public final void wsnPLH(int i10, String str, String str2) throws JSONException {
        String strRjljd6i;
        if (!this.pz7TsV && !this.vskcqLTQ) {
            this.gmzPK.postValue(Boolean.TRUE);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("request", i8UtiT(i10, str, str2));
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String strQLLw0g = NaInibRC.rjljd6i().qLLw0g();
            if (strQLLw0g != null && URLUtil.isValidUrl(strQLLw0g)) {
                String strAXYSYCVY = p497q7.Lx1jI.aXYSYCVY(getApplication(), strQLLw0g);
                HashMap map = new HashMap();
                map.put("Content-Type", "application/json");
                map.put("Accept-Encoding", "gzip");
                SSyfW.MY3jR mY3jR = SSyfW.eszJ2B0a;
                map.putAll(mY3jR.aXYSYCVY());
                String bankSSOToken = PassbookHelper.getImplListener().getBankSSOToken();
                if (bankSSOToken != null && (strRjljd6i = com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) != null) {
                    map.put("ssotoken", strRjljd6i);
                    pRC4y(new MwFCYRl(strAXYSYCVY, this, this, new QpOuCt(), mY3jR.aXYSYCVY(), map, string, PBCommonNetworkCall.VerticalId.PB_WALLET, PBCommonNetworkCall.UserFacing.USER_FACING, N8.class.getName()));
                }
            }
        }
    }
}
