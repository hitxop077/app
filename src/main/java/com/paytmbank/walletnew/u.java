package com.paytmbank.walletnew;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import net.one97.storefront.modal.sfcommon.Item;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class u extends AndroidViewModel {
    public androidx.lifecycle.AfGFIA njNibPNp;
    public androidx.lifecycle.AfGFIA vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements SKLHgO6 {
        public final /* synthetic */ Ref.ObjectRef vo5p9AUA;

        public AAnYcst(Ref.ObjectRef objectRef) {
            this.vo5p9AUA = objectRef;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.paytmbank.walletnew.SKLHgO6
        public void onErrorResponse(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            u.this.i8UtiT();
            if (pBNetworkCustomError == null) {
                pBNetworkCustomError = new PBNetworkCustomError();
            }
            ((androidx.lifecycle.AfGFIA) this.vo5p9AUA.element).postValue(pBNetworkCustomError);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements SKLHgO6 {
        public final /* synthetic */ Ref.ObjectRef vo5p9AUA;

        public MY3jR(Ref.ObjectRef objectRef) {
            this.vo5p9AUA = objectRef;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.paytmbank.walletnew.SKLHgO6
        public void onErrorResponse(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            u.this.i8UtiT();
            if (pBNetworkCustomError == null) {
                pBNetworkCustomError = new PBNetworkCustomError();
            }
            ((androidx.lifecycle.AfGFIA) this.vo5p9AUA.element).postValue(pBNetworkCustomError);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.njNibPNp = new androidx.lifecycle.AfGFIA();
        this.vo5p9AUA = new androidx.lifecycle.AfGFIA();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void pRC4y(u uVar, Ref.ObjectRef objectRef, PBNetworkDataModel pBNetworkDataModel) {
        uVar.i8UtiT();
        ((androidx.lifecycle.AfGFIA) objectRef.element).postValue((AllTagsResponse) pBNetworkDataModel);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void ueK9oLv(u uVar, Ref.ObjectRef objectRef, PBNetworkDataModel pBNetworkDataModel) {
        uVar.i8UtiT();
        ((androidx.lifecycle.AfGFIA) objectRef.element).postValue((UpdateTagsResponse) pBNetworkDataModel);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [T, androidx.lifecycle.AfGFIA] */
    /* JADX WARN: Type inference failed for: r3v0, types: [T, androidx.lifecycle.AfGFIA, java.lang.Object] */
    public final Pair hdY4U1I() {
        String strRjljd6i;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new androidx.lifecycle.AfGFIA();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        ?? afGFIA = new androidx.lifecycle.AfGFIA();
        objectRef2.element = afGFIA;
        Pair pair = new Pair(objectRef.element, afGFIA);
        String str = p497q7.Lx1jI.eLbhX59K(getApplication(), NaInibRC.rjljd6i().eszJ2B0a()) + SSyfW.eszJ2B0a.eLbhX59K();
        HashMap map = new HashMap();
        String bankSSOToken = PassbookHelper.getImplListener().getBankSSOToken();
        if (bankSSOToken == null || (strRjljd6i = com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) == null) {
            strRjljd6i = "";
        }
        map.put("ssotoken", strRjljd6i);
        map.put("Content-Type", "application/json");
        wsnPLH(new JWMyM(str, new HQRREN() { // from class: com.paytmbank.walletnew.GdWm2eTA
            @Override // com.paytmbank.walletnew.HQRREN
            public final void onResponse(Object obj) {
                u.pRC4y(this.njNibPNp, objectRef, (PBNetworkDataModel) obj);
            }
        }, new MY3jR(objectRef2), new AllTagsResponse(null, null, null, null, null, null, 63, null), map, PBCommonNetworkCall.VerticalId.PB_WALLET, PBCommonNetworkCall.UserFacing.USER_FACING, u.class.getSimpleName()));
        return pair;
    }

    public final void i8UtiT() {
        this.njNibPNp.postValue(Boolean.FALSE);
    }

    public final androidx.lifecycle.AfGFIA n40GqHTQ() {
        return this.njNibPNp;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [T, androidx.lifecycle.AfGFIA] */
    /* JADX WARN: Type inference failed for: r6v0, types: [T, androidx.lifecycle.AfGFIA, java.lang.Object] */
    public final Pair q621agW(String str, String txnId) throws JSONException {
        String strRjljd6i;
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new androidx.lifecycle.AfGFIA();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        ?? afGFIA = new androidx.lifecycle.AfGFIA();
        objectRef2.element = afGFIA;
        Pair pair = new Pair(objectRef.element, afGFIA);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("txnId", txnId);
        if (str != null) {
            jSONObject2.put(Item.KEY_TAG, str);
        }
        jSONObject.put("ipAddress", CJRWalletConstants.WALLET_IP_ADDRESS_VALUE);
        jSONObject.put("platformName", "PayTM");
        jSONObject.put("operationType", p497q7.SFMiYa.ORDER_SUMMARY_P2P_TRANSFER);
        String str2 = "";
        jSONObject.put("channel", "");
        jSONObject.put("version", "");
        jSONObject.put("request", jSONObject2);
        String str3 = p497q7.Lx1jI.eLbhX59K(getApplication(), NaInibRC.rjljd6i().oyaOvpOs()) + SSyfW.eszJ2B0a.eLbhX59K();
        HashMap map = new HashMap();
        String bankSSOToken = PassbookHelper.getImplListener().getBankSSOToken();
        if (bankSSOToken != null && (strRjljd6i = com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) != null) {
            str2 = strRjljd6i;
        }
        map.put("ssotoken", str2);
        map.put("Content-Type", "application/json");
        wsnPLH(new MwFCYRl(str3, new HQRREN() { // from class: com.paytmbank.walletnew.Z0nv5u
            @Override // com.paytmbank.walletnew.HQRREN
            public final void onResponse(Object obj) {
                u.ueK9oLv(this.njNibPNp, objectRef, (PBNetworkDataModel) obj);
            }
        }, new AAnYcst(objectRef2), new UpdateTagsResponse(null, null, null, null, null, null, 63, null), null, map, jSONObject.toString(), PBCommonNetworkCall.VerticalId.PB_WALLET, PBCommonNetworkCall.UserFacing.USER_FACING, u.class.getSimpleName()));
        return pair;
    }

    public final androidx.lifecycle.AfGFIA vY04b() {
        return this.vo5p9AUA;
    }

    public final void vZ7b2() {
        this.njNibPNp.postValue(Boolean.TRUE);
    }

    public final void wsnPLH(GMtmhHQ gMtmhHQ) {
        if (!p497q7.Lx1jI.eGN7m5(getApplication())) {
            if (gMtmhHQ != null) {
                this.vo5p9AUA.postValue(gMtmhHQ);
            }
        } else {
            vZ7b2();
            if (gMtmhHQ != null) {
                HTkVBZ3.eszJ2B0a(getApplication()).aXYSYCVY(gMtmhHQ);
            }
        }
    }
}
