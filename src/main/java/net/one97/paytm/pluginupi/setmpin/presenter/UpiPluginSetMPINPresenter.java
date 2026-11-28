package net.one97.paytm.pluginupi.setmpin.presenter;

import Lj.UpiPluginGetOtpV3StatusModel;
import Mj.UpiSinglePspBankAccount;
import Nj.UpiRefreshAccountResponse;
import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.paytm.network.utils.CJRNetworkConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.function.BiConsumer;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;
import net.one97.paytm.pluginupi.common.model.IMpOqqn;
import net.one97.paytm.pluginupi.common.model.ItX6BnZf;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.model.UpiPluginListKeysResponse;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.pluginupi.common.utils.NUIvmoc;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.pluginupi.setmpin.model.UpiPluginAOTPSupportDataModel;
import org.json.JSONException;
import org.json.JSONObject;
import org.npci.upi.security.services.CLRemoteResultReceiver;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class UpiPluginSetMPINPresenter implements Nk.AAnYcst {
    public ItX6BnZf dUI84;
    public final net.one97.paytm.pluginupi.common.repository.HicDZW eLbhX59K;
    public Nk.RFQ3AA8 ivfTYNl;
    public Ej.N1vNRFSd oZ7qYn;
    public final p539rk.W7Cnq5 osx7Pl0E;
    public List qLLw0g;
    public final boolean rjljd6i;
    public final p630uk.AAnYcst zDWsfFRp;
    public final String zPJpxWz;
    public final String eszJ2B0a = "SetMPINPresenter";
    public net.one97.paytm.pluginupi.common.repository.N1vNRFSd aXYSYCVY = Vj.MY3jR.zDWsfFRp(null, null);

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR {
        public AAnYcst() {
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void eszJ2B0a(SFMiYa sFMiYa) {
            if (UpiPluginSetMPINPresenter.this.ivfTYNl == null) {
                return;
            }
            if (!(sFMiYa instanceof net.one97.paytm.pluginupi.common.model.AAnYcst)) {
                UpiPluginSetMPINPresenter.this.ivfTYNl.mK94T(null, "");
                return;
            }
            net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst = (net.one97.paytm.pluginupi.common.model.AAnYcst) sFMiYa;
            if (aAnYcst.isSuccess() && "0".equals(aAnYcst.getResponse())) {
                UpiPluginSetMPINPresenter.this.ivfTYNl.dhljW();
                return;
            }
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            n1vNRFSd.setAlertMessage(aAnYcst.getMessage());
            UpiPluginSetMPINPresenter.this.ivfTYNl.mK94T(n1vNRFSd, aAnYcst.getResponse());
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            if (UpiPluginSetMPINPresenter.this.ivfTYNl != null) {
                if (!Gyx10a.ydGaB1bU(n1vNRFSd.getmErrorCode())) {
                    UpiPluginSetMPINPresenter.this.ivfTYNl.mK94T(n1vNRFSd, "");
                } else {
                    UpiPluginSetMPINPresenter.this.ivfTYNl.zPJpxWz();
                    UpiPluginSetMPINPresenter.this.ivfTYNl.jNLC3lHE();
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class GU39Hcg implements net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR {

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements net.one97.paytm.pluginupi.common.repository.JQAVH {
            public MY3jR() {
            }

            @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
            public void eszJ2B0a(SFMiYa sFMiYa) {
                UpiPluginSetMPINPresenter.this.ivfTYNl.p6iT88D(UpiPluginSetMPINPresenter.this.dUI84);
            }

            @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
            public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
                UpiPluginSetMPINPresenter.this.ivfTYNl.p6iT88D(UpiPluginSetMPINPresenter.this.dUI84);
            }
        }

        public GU39Hcg() {
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void eszJ2B0a(SFMiYa sFMiYa) {
            if (UpiPluginSetMPINPresenter.this.ivfTYNl == null) {
                return;
            }
            if (!(sFMiYa instanceof net.one97.paytm.pluginupi.common.model.AAnYcst)) {
                UpiPluginSetMPINPresenter.this.ivfTYNl.rE2D9ww(null, "");
                return;
            }
            net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst = (net.one97.paytm.pluginupi.common.model.AAnYcst) sFMiYa;
            if (!aAnYcst.isSuccess() || !"0".equals(aAnYcst.getResponse())) {
                net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
                n1vNRFSd.setAlertMessage(aAnYcst.getMessage());
                UpiPluginSetMPINPresenter.this.ivfTYNl.rE2D9ww(n1vNRFSd, aAnYcst.getResponse());
            } else if (UpiPluginSetMPINPresenter.this.zDWsfFRp.aXYSYCVY()) {
                UpiPluginSetMPINPresenter.this.ivfTYNl.p6iT88D(UpiPluginSetMPINPresenter.this.dUI84);
            } else {
                Vj.MY3jR.zDWsfFRp(null, null).uTIfLNK0(new MY3jR(), "", "");
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            if (UpiPluginSetMPINPresenter.this.ivfTYNl == null) {
                return;
            }
            UpiPluginSetMPINPresenter.this.ivfTYNl.rE2D9ww(n1vNRFSd, "");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class HicDZW implements net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR {
        public HicDZW() {
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void eszJ2B0a(SFMiYa sFMiYa) {
            if (UpiPluginSetMPINPresenter.this.ivfTYNl == null) {
                return;
            }
            if (!(sFMiYa instanceof UpiRefreshAccountResponse)) {
                UpiPluginSetMPINPresenter.this.ivfTYNl.i1TWm();
                UpiPluginSetMPINPresenter.this.ivfTYNl.cb8NZGY("");
                return;
            }
            UpiRefreshAccountResponse upiRefreshAccountResponse = (UpiRefreshAccountResponse) sFMiYa;
            if (!upiRefreshAccountResponse.getStatus().equalsIgnoreCase("SUCCESS") || !"0".equalsIgnoreCase(upiRefreshAccountResponse.getRespCode())) {
                UpiPluginSetMPINPresenter.this.ivfTYNl.i1TWm();
                UpiPluginSetMPINPresenter.this.ivfTYNl.cb8NZGY(upiRefreshAccountResponse.getRespMessage());
                return;
            }
            UpiSinglePspBankAccount upiSinglePspBankAccountCNOKsX = UpiUtilsKT.cNOKsX(UpiPluginSetMPINPresenter.this.dUI84.getSelectedBankAccount(), upiRefreshAccountResponse);
            ArrayList arrayList = new ArrayList();
            arrayList.add(upiSinglePspBankAccountCNOKsX);
            UpiPluginSetMPINPresenter.this.dUI84 = new ItX6BnZf.MY3jR(UpiPluginSetMPINPresenter.this.dUI84).dUI84(arrayList).eszJ2B0a();
            UpiPluginSetMPINPresenter.this.qLLw0g = upiSinglePspBankAccountCNOKsX.getSupportedRegMobFormats();
            UpiPluginSetMPINPresenter.this.oFBLnx7();
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            if (UpiPluginSetMPINPresenter.this.ivfTYNl != null) {
                UpiPluginSetMPINPresenter.this.ivfTYNl.i1TWm();
                UpiPluginSetMPINPresenter.this.ivfTYNl.cb8NZGY(n1vNRFSd.getmErrorCode());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class JQAVH implements net.one97.paytm.pluginupi.common.repository.JQAVH {
        public JQAVH() {
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            if (UpiPluginSetMPINPresenter.this.ivfTYNl == null) {
                return;
            }
            if (sFMiYa instanceof UpiPluginListKeysResponse) {
                UpiPluginSetMPINPresenter.this.dhljW(((UpiPluginListKeysResponse) sFMiYa).getRespDetails().getServiceResponse());
            } else {
                UpiPluginSetMPINPresenter.this.ivfTYNl.rrOpSI("");
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            if (UpiPluginSetMPINPresenter.this.ivfTYNl != null) {
                if (!Gyx10a.ydGaB1bU(n1vNRFSd.getmErrorCode())) {
                    UpiPluginSetMPINPresenter.this.ivfTYNl.rrOpSI("");
                } else {
                    UpiPluginSetMPINPresenter.this.ivfTYNl.zPJpxWz();
                    UpiPluginSetMPINPresenter.this.ivfTYNl.jNLC3lHE();
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements net.one97.paytm.pluginupi.common.repository.JQAVH {
        public final /* synthetic */ String eszJ2B0a;

        public MY3jR(String str) {
            this.eszJ2B0a = str;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            if (sFMiYa instanceof IMpOqqn) {
                UpiPluginSetMPINPresenter.this.pXVfQS(this.eszJ2B0a, ((IMpOqqn) sFMiYa).getUpiToken());
            } else if (UpiPluginSetMPINPresenter.this.ivfTYNl != null) {
                UpiPluginSetMPINPresenter.this.ivfTYNl.mK94T(null, "");
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            if (UpiPluginSetMPINPresenter.this.ivfTYNl != null) {
                if (!Gyx10a.ydGaB1bU(n1vNRFSd.getmErrorCode())) {
                    UpiPluginSetMPINPresenter.this.ivfTYNl.mK94T(n1vNRFSd, n1vNRFSd.getAlertTitle());
                } else {
                    UpiPluginSetMPINPresenter.this.ivfTYNl.zPJpxWz();
                    UpiPluginSetMPINPresenter.this.ivfTYNl.jNLC3lHE();
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements net.one97.paytm.pluginupi.common.repository.JQAVH {
        public N1vNRFSd() {
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            if (UpiPluginSetMPINPresenter.this.ivfTYNl == null) {
                return;
            }
            if (!(sFMiYa instanceof UpiPluginListKeysResponse)) {
                UpiPluginSetMPINPresenter.this.ivfTYNl.rrOpSI("");
                return;
            }
            O0DWnU.eszJ2B0a("UPI_OB", "[UpiPluginSetMPinPresenter]getListKeys : onSuccess");
            String serviceResponse = ((UpiPluginListKeysResponse) sFMiYa).getRespDetails().getServiceResponse();
            O0DWnU.eszJ2B0a("UPI_OB", "[UpiPluginSetMPinPresenter]getListKeys - > " + serviceResponse);
            UpiPluginSetMPINPresenter.this.htsFy(serviceResponse);
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            if (UpiPluginSetMPINPresenter.this.ivfTYNl == null) {
                return;
            }
            O0DWnU.eszJ2B0a("UPI_OB", "[UpiPluginSetMPinPresenter]getListKeys : onError");
            UpiPluginSetMPINPresenter.this.ivfTYNl.rrOpSI("");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR {
        public final /* synthetic */ boolean eszJ2B0a;

        public RFQ3AA8(boolean z10) {
            this.eszJ2B0a = z10;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void eszJ2B0a(SFMiYa sFMiYa) {
            if (UpiPluginSetMPINPresenter.this.ivfTYNl == null) {
                return;
            }
            if (!(sFMiYa instanceof UpiPluginGetOtpV3StatusModel)) {
                UpiPluginSetMPINPresenter.this.ivfTYNl.quq9gmL(new net.one97.paytm.pluginupi.common.network.N1vNRFSd(), "", "");
                return;
            }
            UpiPluginGetOtpV3StatusModel upiPluginGetOtpV3StatusModel = (UpiPluginGetOtpV3StatusModel) sFMiYa;
            O0DWnU.eszJ2B0a("UPI_OB", "[UpiPluginSetMPinPresenter]generateOtpV3 : onSuccess");
            if (!upiPluginGetOtpV3StatusModel.getStatus().equals("SUCCESS") || !"0".equals(upiPluginGetOtpV3StatusModel.getRespCode())) {
                UpiPluginSetMPINPresenter.this.ivfTYNl.quq9gmL(new net.one97.paytm.pluginupi.common.network.N1vNRFSd(), upiPluginGetOtpV3StatusModel.getRespCode(), upiPluginGetOtpV3StatusModel.getRespMessage());
                return;
            }
            if (!this.eszJ2B0a) {
                UpiPluginSetMPINPresenter.this.ivfTYNl.k1RnCK1W();
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("status", "0");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("type", "TRIGGERED_OTP_RESPONSE");
                jSONObject2.put("data", jSONObject);
                UpiPluginSetMPINPresenter.this.osx7Pl0E.zPJpxWz(jSONObject2.toString());
            } catch (JSONException e10) {
                ZKBAd.ivfTYNl(e10);
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            if (UpiPluginSetMPINPresenter.this.ivfTYNl == null) {
                return;
            }
            O0DWnU.eszJ2B0a("UPI_OB", "[UpiPluginSetMPinPresenter]generateOtpV3 : onError");
            UpiPluginSetMPINPresenter.this.ivfTYNl.quq9gmL(n1vNRFSd, (n1vNRFSd == null || n1vNRFSd.getmErrorCode() == null) ? "" : n1vNRFSd.getmErrorCode(), "");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b implements net.one97.paytm.pluginupi.common.repository.JQAVH {
        public final /* synthetic */ String eszJ2B0a;

        public XbU7b(String str) {
            this.eszJ2B0a = str;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            if (UpiPluginSetMPINPresenter.this.ivfTYNl == null) {
                return;
            }
            UpiPluginSetMPINPresenter.this.ivfTYNl.i1TWm();
            if (!(sFMiYa instanceof IMpOqqn)) {
                UpiPluginSetMPINPresenter.this.ivfTYNl.rrOpSI(null);
                return;
            }
            O0DWnU.eszJ2B0a("UPI_OB", "[UpiPluginSetMPinPresenter]getToken : onSuccess");
            IMpOqqn iMpOqqn = (IMpOqqn) sFMiYa;
            O0DWnU.eszJ2B0a("UPI_OB", "[UpiPluginSetMPinPresenter] token => " + iMpOqqn.getUpiToken());
            UpiPluginSetMPINPresenter.this.zlPyDfl(this.eszJ2B0a, iMpOqqn.getUpiToken());
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            if (UpiPluginSetMPINPresenter.this.ivfTYNl == null) {
                return;
            }
            O0DWnU.eszJ2B0a("UPI_OB", "[UpiPluginSetMPinPresenter]getToken : onError");
            UpiPluginSetMPINPresenter.this.ivfTYNl.rE2D9ww(n1vNRFSd, n1vNRFSd.getAlertTitle());
            UpiPluginSetMPINPresenter.this.ivfTYNl.rrOpSI(null);
        }
    }

    public UpiPluginSetMPINPresenter(net.one97.paytm.pluginupi.common.repository.HicDZW hicDZW, p630uk.AAnYcst aAnYcst, p539rk.W7Cnq5 w7Cnq5, Nk.RFQ3AA8 rfq3aa8, ItX6BnZf itX6BnZf, boolean z10, String str) {
        this.eLbhX59K = hicDZW;
        this.ivfTYNl = rfq3aa8;
        if (str == null || str.isEmpty()) {
            this.zPJpxWz = rfq3aa8.getClass().getSimpleName();
        } else {
            this.zPJpxWz = str;
        }
        this.dUI84 = itX6BnZf;
        this.osx7Pl0E = w7Cnq5;
        this.zDWsfFRp = aAnYcst;
        this.rjljd6i = z10;
        this.ivfTYNl.setPresenter(this);
    }

    public static /* synthetic */ void eszJ2B0a(HashMap map, String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject(str2);
            JSONObject jSONObject2 = new JSONObject(jSONObject.getString(jSONObject.keys().next()));
            jSONObject2.put("credType", jSONObject.keys().next());
            map.put(str, jSONObject2.toString());
        } catch (JSONException e10) {
            ZKBAd.ivfTYNl(e10);
        }
    }

    public static /* synthetic */ void m7KrVcu(HashMap map, String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject(str2);
            JSONObject jSONObject2 = new JSONObject(jSONObject.getString(jSONObject.keys().next()));
            jSONObject2.put("credType", jSONObject.keys().next());
            map.put(str, jSONObject2.toString());
        } catch (JSONException e10) {
            ZKBAd.ivfTYNl(e10);
        }
    }

    public final void akPTh9t(String str, String str2, String str3) {
        Ej.N1vNRFSd n1vNRFSd = new Ej.N1vNRFSd();
        this.oZ7qYn = n1vNRFSd;
        n1vNRFSd.setCardDigits(str);
        this.oZ7qYn.setExpiryDate(str2, str3);
    }

    public final String baBvqf() {
        List list = this.qLLw0g;
        if (list != null && !list.isEmpty()) {
            if (this.qLLw0g.size() == 1) {
                return (String) this.qLLw0g.get(0);
            }
            if (this.qLLw0g.size() == 2) {
                return (String) this.qLLw0g.get(1);
            }
        }
        return "";
    }

    public void cn2fu(UpiSinglePspBankAccount upiSinglePspBankAccount) {
        if (upiSinglePspBankAccount != null) {
            qCP0O();
        }
    }

    @Override // p775zj.MY3jR
    public void destroy() {
        this.ivfTYNl = null;
        this.eLbhX59K.osx7Pl0E("SetMPINPresenter");
        this.zDWsfFRp.eszJ2B0a("SetMPINPresenter");
    }

    public void dhljW(String str) {
        this.aXYSYCVY.yxejkub(new MY3jR(str), "", this.zPJpxWz, this.dUI84.getSelectedBankAccount().getPspLinkedAccount().getPspName());
    }

    @Override // Nk.AAnYcst
    public void eTQUrp(String str, String str2, String str3) {
        if (!ZTkvew3.e13FQ6(str)) {
            this.ivfTYNl.cNOKsX(Nk.MY3jR.INVALID_CARDNUM);
            return;
        }
        if (!ZTkvew3.qCP0O(str2)) {
            this.ivfTYNl.cNOKsX(Nk.MY3jR.INVALID_DATE);
            return;
        }
        if (!ZTkvew3.ajI4U(str3)) {
            this.ivfTYNl.cNOKsX(Nk.MY3jR.INVALID_DATE);
            return;
        }
        if (!ZTkvew3.cn2fu(str2 + "/20" + str3)) {
            this.ivfTYNl.cNOKsX(Nk.MY3jR.INVALID_DATE);
        } else {
            akPTh9t(str, str2, str3);
            cn2fu(this.dUI84.getSelectedBankAccount());
        }
    }

    public void gbFHS2(int i10, Bundle bundle, String str) {
        String string = bundle.getString(AddMoneyConstants.THIRD_PARTY_ERROR);
        if (string != null && !string.isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                jSONObject.getString("errorCode");
                String string2 = jSONObject.getString("errorText");
                Nk.RFQ3AA8 rfq3aa8 = this.ivfTYNl;
                if (rfq3aa8 != null) {
                    rfq3aa8.rrOpSI(string2);
                    return;
                }
                return;
            } catch (JSONException e10) {
                ZKBAd.zDWsfFRp(e10);
                return;
            }
        }
        final HashMap map = (HashMap) bundle.getSerializable("credBlocks");
        ArrayList arrayList = new ArrayList();
        if (map == null) {
            Nk.RFQ3AA8 rfq3aa9 = this.ivfTYNl;
            if (rfq3aa9 != null) {
                rfq3aa9.rrOpSI("");
                return;
            }
            return;
        }
        map.forEach(new BiConsumer() { // from class: net.one97.paytm.pluginupi.setmpin.presenter.MY3jR
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                UpiPluginSetMPINPresenter.m7KrVcu(map, (String) obj, (String) obj2);
            }
        });
        for (String str2 : map.keySet()) {
            try {
                net.one97.paytm.pluginupi.common.model.Gyx10a gyx10a = (net.one97.paytm.pluginupi.common.model.Gyx10a) new Gson().fromJson((String) map.get(str2), net.one97.paytm.pluginupi.common.model.Gyx10a.class);
                gyx10a.setSubtype(str2);
                arrayList.add(gyx10a);
            } catch (JsonSyntaxException e11) {
                ZKBAd.zDWsfFRp(e11);
            }
        }
        O0DWnU.eszJ2B0a("getCredentials", map.toString());
        O0DWnU.eszJ2B0a("getCredentialsList", arrayList.toString());
        oqgjooY(arrayList, str);
    }

    public void htsFy(String str) {
        this.aXYSYCVY.yxejkub(new XbU7b(str), "SetMPINPresenter", this.zPJpxWz, this.dUI84.getSelectedBankAccount().getPspLinkedAccount().getPspName());
    }

    @Override // Nk.AAnYcst
    public void jAM6dcNA(String str) {
        this.ivfTYNl.mC2esWGU();
    }

    public final void oFBLnx7() {
        if (this.dUI84.getBankAccountList() != null && this.dUI84.getBankAccountList().size() > this.dUI84.selectedBankIdx) {
            rJCQt16(false);
            return;
        }
        net.one97.paytm.pluginupi.MY3jR mY3jR = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
        if (mY3jR.osx7Pl0E() != null) {
            mY3jR.osx7Pl0E().rJCQt16("SetMPINPresenter", "BankAccountList is null/empty or less than " + this.dUI84.selectedBankIdx, new Throwable("Set MPIN crash"));
        }
    }

    public void oqgjooY(List list, String str) {
        Ej.N1vNRFSd n1vNRFSd = new Ej.N1vNRFSd();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            net.one97.paytm.pluginupi.common.model.Gyx10a gyx10a = (net.one97.paytm.pluginupi.common.model.Gyx10a) it2.next();
            if (CJRPGTransactionRequestUtils.PAYER_UPI_MPIN.equalsIgnoreCase(gyx10a.getSubtype())) {
                n1vNRFSd.setOldMpin(gyx10a.getData().getCode() + "," + gyx10a.getData().getKi() + "," + gyx10a.getData().getEncryptedBase64String());
            } else if ("NMPIN".equalsIgnoreCase(gyx10a.getSubtype())) {
                n1vNRFSd.setNewMpin(gyx10a.getData().getCode() + "," + gyx10a.getData().getKi() + "," + gyx10a.getData().getEncryptedBase64String());
            }
        }
        Nk.RFQ3AA8 rfq3aa8 = this.ivfTYNl;
        if (rfq3aa8 != null) {
            rfq3aa8.showProgress();
        }
        this.eLbhX59K.oZ7qYn(str, n1vNRFSd, this.dUI84, new AAnYcst(), "", this.zPJpxWz);
    }

    public void pXVfQS(String str, final String str2) {
        Nk.RFQ3AA8 rfq3aa8 = this.ivfTYNl;
        if (rfq3aa8 != null) {
            rfq3aa8.zPJpxWz();
        }
        final String strFIz14cTt = ZTkvew3.fIz14cTt();
        O0DWnU.eszJ2B0a("UPI_OB", "-- isNewCL  getChangeMpinCredential-- ");
        final ArrayList arrayList = new ArrayList();
        arrayList.add(strFIz14cTt);
        p539rk.W7Cnq5.rJCQt16(this.ivfTYNl.getContext(), new rk.W7Cnq5.XbU7b() { // from class: net.one97.paytm.pluginupi.setmpin.presenter.UpiPluginSetMPINPresenter.11
            @Override // rk.W7Cnq5.XbU7b
            public void onServiceConnected() {
                net.one97.paytm.pluginupi.common.network.W7Cnq5.eszJ2B0a.rJCQt16(UpiPluginSetMPINPresenter.this.ivfTYNl.getContext(), CJRNetworkConstants.LOCATION_DEFAULT_VALUE, UpiPluginSetMPINPresenter.this.dUI84.getSelectedBankAccount().getPspLinkedAccount().getVpa(), UpiPluginSetMPINPresenter.this.dUI84.getSelectedBankAccount().getPspLinkedAccount().getVpa(), UpiPluginSetMPINPresenter.this.dUI84.getSelectedBankAccount(), arrayList, UpiPluginSetMPINPresenter.this.dUI84.getSelectedBankAccount().getBank(), null, true, UpiPluginSetMPINPresenter.this.dUI84.getIsFromMerchantSDK().booleanValue(), str2, UpiPluginSetMPINPresenter.this.dUI84.getSelectedBankAccount().getName(), 1, NUIvmoc.ChangeMpin, new CLRemoteResultReceiver(new ResultReceiver(new Handler()) { // from class: net.one97.paytm.pluginupi.setmpin.presenter.UpiPluginSetMPINPresenter.11.1
                    @Override // android.os.ResultReceiver
                    public void onReceiveResult(int i10, Bundle bundle) {
                        super.onReceiveResult(i10, bundle);
                        AnonymousClass11 anonymousClass11 = AnonymousClass11.this;
                        UpiPluginSetMPINPresenter.this.gbFHS2(0, bundle, strFIz14cTt);
                    }
                }));
            }

            @Override // rk.W7Cnq5.XbU7b
            public void onServiceDisconnected() {
            }
        });
    }

    public void qCP0O() {
        this.ivfTYNl.fhDfH(this.dUI84);
        this.eLbhX59K.n84TFkA9(this.dUI84, "SYNC_MPIN_ACCOUNT", new HicDZW(), "SetMPINPresenter", this.zPJpxWz);
    }

    @Override // Nk.AAnYcst
    public void qLLw0g(List list, String str) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            net.one97.paytm.pluginupi.common.model.Gyx10a gyx10a = (net.one97.paytm.pluginupi.common.model.Gyx10a) it2.next();
            if (p497q7.SFMiYa.KEY_VAL_OTP.equalsIgnoreCase(gyx10a.getSubtype()) || "SMS".equalsIgnoreCase(gyx10a.getSubtype())) {
                this.oZ7qYn.setOtp(gyx10a.getData().getCode() + "," + gyx10a.getData().getKi() + "," + gyx10a.getData().getEncryptedBase64String());
            } else if ("ATMPIN".equalsIgnoreCase(gyx10a.getSubtype())) {
                this.oZ7qYn.setAtmPin(gyx10a.getData().getCode() + "," + gyx10a.getData().getKi() + "," + gyx10a.getData().getEncryptedBase64String());
            } else if (CJRPGTransactionRequestUtils.PAYER_UPI_MPIN.equalsIgnoreCase(gyx10a.getSubtype())) {
                this.oZ7qYn.setMpin(gyx10a.getData().getCode() + "," + gyx10a.getData().getKi() + "," + gyx10a.getData().getEncryptedBase64String());
            }
        }
        this.ivfTYNl.showProgress();
        this.eLbhX59K.bsO5Vo("", str, baBvqf(), UpiUtilsKT.mTWLV(System.currentTimeMillis()), this.oZ7qYn, this.dUI84, new GU39Hcg(), this.zPJpxWz);
    }

    @Override // Nk.AAnYcst
    public void rJCQt16(boolean z10) {
        this.eLbhX59K.yxejkub(this.dUI84, this.oZ7qYn, new RFQ3AA8(z10), new UpiPluginAOTPSupportDataModel(baBvqf(), "", "", "", ZTkvew3.fIz14cTt(), "", false, false, "", false), new LNd998w(), this.zPJpxWz);
    }

    @Override // Nk.AAnYcst
    public void rjljd6i() {
        if (this.osx7Pl0E.eTQUrp()) {
            this.aXYSYCVY.rjljd6i(new N1vNRFSd(), "SetMPINPresenter", this.zPJpxWz, this.dUI84.getSelectedBankAccount().getPspLinkedAccount().getPspName());
        } else {
            this.ivfTYNl.c8t6q();
        }
    }

    @Override // p775zj.MY3jR
    public void start() {
        this.ivfTYNl.yRR2N(this.dUI84.getSelectedBankAccount());
    }

    public void supclA(Bundle bundle, String str) {
        String string = bundle.getString(AddMoneyConstants.THIRD_PARTY_ERROR);
        O0DWnU.eszJ2B0a("UPI_OB", "[UpiPluginSetMPinPresenter] parseResult : on CL callback");
        if (string != null && !string.isEmpty()) {
            O0DWnU.eszJ2B0a("UPI_OB", "[UpiPluginSetMPinPresenter]parseResult : errorMsgStr => " + string);
            try {
                JSONObject jSONObject = new JSONObject(string);
                jSONObject.getString("errorCode");
                this.ivfTYNl.rrOpSI(jSONObject.getString("errorText"));
                return;
            } catch (JSONException e10) {
                ZKBAd.zDWsfFRp(e10);
                return;
            }
        }
        final HashMap map = (HashMap) bundle.getSerializable("credBlocks");
        ArrayList arrayList = new ArrayList();
        if (map == null) {
            Nk.RFQ3AA8 rfq3aa8 = this.ivfTYNl;
            if (rfq3aa8 != null) {
                rfq3aa8.rrOpSI("");
                return;
            }
            return;
        }
        map.forEach(new BiConsumer() { // from class: net.one97.paytm.pluginupi.setmpin.presenter.AAnYcst
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                UpiPluginSetMPINPresenter.eszJ2B0a(map, (String) obj, (String) obj2);
            }
        });
        for (String str2 : map.keySet()) {
            try {
                net.one97.paytm.pluginupi.common.model.Gyx10a gyx10a = (net.one97.paytm.pluginupi.common.model.Gyx10a) new Gson().fromJson((String) map.get(str2), net.one97.paytm.pluginupi.common.model.Gyx10a.class);
                gyx10a.setSubtype(str2);
                arrayList.add(gyx10a);
            } catch (JsonSyntaxException e11) {
                ZKBAd.zDWsfFRp(e11);
            }
        }
        Nk.RFQ3AA8 rfq3aa9 = this.ivfTYNl;
        if (rfq3aa9 != null) {
            rfq3aa9.ahGz5t(arrayList, str);
        }
    }

    @Override // Nk.AAnYcst
    public void uTIfLNK0() {
        if (!this.osx7Pl0E.eTQUrp()) {
            this.ivfTYNl.sVizei();
            return;
        }
        Nk.RFQ3AA8 rfq3aa8 = this.ivfTYNl;
        if (rfq3aa8 != null) {
            rfq3aa8.showProgress();
        }
        this.aXYSYCVY.rjljd6i(new JQAVH(), "", this.zPJpxWz, this.dUI84.getSelectedBankAccount().getPspLinkedAccount().getPspName());
    }

    public void zlPyDfl(String str, String str2) {
        this.ivfTYNl.zPJpxWz();
        final String strFIz14cTt = ZTkvew3.fIz14cTt();
        O0DWnU.eszJ2B0a("UPI_OB", "[UpiPluginSetMPinPresenter]getSetMpinCredential : CLRemoteResultReceiver called");
        CLRemoteResultReceiver cLRemoteResultReceiver = new CLRemoteResultReceiver(new ResultReceiver(new Handler()) { // from class: net.one97.paytm.pluginupi.setmpin.presenter.UpiPluginSetMPINPresenter.5
            @Override // android.os.ResultReceiver
            public void onReceiveResult(int i10, Bundle bundle) {
                super.onReceiveResult(i10, bundle);
                O0DWnU.eszJ2B0a("UPI_OB", "[UpiPluginSetMPinPresenter]getSetMpinCredential : onReceiveResult => " + i10);
                try {
                    if (i10 == 2) {
                        UpiPluginSetMPINPresenter.this.rJCQt16(true);
                    } else {
                        UpiPluginSetMPINPresenter.this.supclA(bundle, strFIz14cTt);
                    }
                } catch (Exception e10) {
                    ZKBAd.ivfTYNl(e10);
                }
            }
        });
        ArrayList arrayList = new ArrayList();
        arrayList.add(strFIz14cTt);
        O0DWnU.eszJ2B0a("UPI_OB", "-- isNewCL -- ");
        p539rk.W7Cnq5.rJCQt16(this.ivfTYNl.getContext(), new W7Cnq5(arrayList, str2, cLRemoteResultReceiver));
        this.ivfTYNl.aunfN();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements Mk.MY3jR {
        public LNd998w() {
        }

        @Override // Mk.MY3jR
        public void aXYSYCVY() {
        }

        @Override // Mk.MY3jR
        public void eszJ2B0a() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 implements rk.W7Cnq5.XbU7b {
        public final /* synthetic */ CLRemoteResultReceiver gmzPK;
        public final /* synthetic */ ArrayList njNibPNp;
        public final /* synthetic */ String vo5p9AUA;

        public W7Cnq5(ArrayList arrayList, String str, CLRemoteResultReceiver cLRemoteResultReceiver) {
            this.njNibPNp = arrayList;
            this.vo5p9AUA = str;
            this.gmzPK = cLRemoteResultReceiver;
        }

        @Override // rk.W7Cnq5.XbU7b
        public void onServiceConnected() {
            net.one97.paytm.pluginupi.common.network.W7Cnq5.eszJ2B0a.rJCQt16(UpiPluginSetMPINPresenter.this.ivfTYNl.getContext(), CJRNetworkConstants.LOCATION_DEFAULT_VALUE, UpiPluginSetMPINPresenter.this.dUI84.getSelectedBankAccount().getPspLinkedAccount().getVpa(), UpiPluginSetMPINPresenter.this.dUI84.getSelectedBankAccount().getPspLinkedAccount().getVpa(), UpiPluginSetMPINPresenter.this.dUI84.getSelectedBankAccount(), this.njNibPNp, UpiPluginSetMPINPresenter.this.dUI84.getSelectedBankAccount().getBank(), null, true, UpiPluginSetMPINPresenter.this.dUI84.getIsFromMerchantSDK().booleanValue(), this.vo5p9AUA, UpiPluginSetMPINPresenter.this.dUI84.getSelectedBankAccount().getName(), 2, NUIvmoc.SetMpin, this.gmzPK);
        }

        @Override // rk.W7Cnq5.XbU7b
        public void onServiceDisconnected() {
        }
    }
}
