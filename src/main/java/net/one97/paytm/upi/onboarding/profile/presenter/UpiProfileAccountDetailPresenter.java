package net.one97.paytm.upi.onboarding.profile.presenter;

import Lj.UpiPluginSetDefaultBankDataModel;
import Mj.UpiMultiPspProfileResponse;
import Mj.UpiSinglePspBankAccount;
import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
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
import net.one97.paytm.pluginupi.common.repository.GU39Hcg;
import net.one97.paytm.pluginupi.common.repository.HicDZW;
import net.one97.paytm.pluginupi.common.repository.JQAVH;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.upi.QChIE25g;
import org.json.JSONException;
import org.json.JSONObject;
import org.npci.upi.security.services.CLRemoteResultReceiver;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class UpiProfileAccountDetailPresenter implements Zn.MY3jR {
    public final p539rk.W7Cnq5 dUI84;
    public final HicDZW eLbhX59K;
    public final net.one97.paytm.pluginupi.common.repository.N1vNRFSd ivfTYNl;
    public final ItX6BnZf oZ7qYn;
    public Zn.AAnYcst osx7Pl0E;
    public final String rjljd6i;
    public final p630uk.AAnYcst zDWsfFRp;
    public String zPJpxWz;
    public final String eszJ2B0a = "UpiProfileAccountDetailPresenter";
    public final String aXYSYCVY = "UpiProfileAccountDetailPresenter";

    /* JADX INFO: renamed from: net.one97.paytm.upi.onboarding.profile.presenter.UpiProfileAccountDetailPresenter$5, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    class AnonymousClass5 extends ResultReceiver {
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ UpiProfileAccountDetailPresenter vo5p9AUA;

        @Override // android.os.ResultReceiver
        public void onReceiveResult(int i10, Bundle bundle) {
            super.onReceiveResult(i10, bundle);
            if (i10 == 3) {
                this.vo5p9AUA.osx7Pl0E.gCEutX(this.vo5p9AUA.oZ7qYn, Boolean.FALSE);
            } else {
                this.vo5p9AUA.dhljW(1, bundle, this.njNibPNp);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements JQAVH {
        public AAnYcst() {
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            if (UpiProfileAccountDetailPresenter.this.osx7Pl0E == null) {
                return;
            }
            if (sFMiYa instanceof net.one97.paytm.pluginupi.common.model.AAnYcst) {
                UpiProfileAccountDetailPresenter.this.akPTh9t((String) ((net.one97.paytm.pluginupi.common.model.AAnYcst) sFMiYa).getMobileAppData());
            } else {
                UpiProfileAccountDetailPresenter.this.osx7Pl0E.rrOpSI("");
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            if (UpiProfileAccountDetailPresenter.this.osx7Pl0E == null) {
                return;
            }
            UpiProfileAccountDetailPresenter.this.osx7Pl0E.rrOpSI("");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements GU39Hcg.MY3jR {
        public LNd998w() {
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void eszJ2B0a(SFMiYa sFMiYa) {
            if (UpiProfileAccountDetailPresenter.this.osx7Pl0E == null) {
                return;
            }
            if (!(sFMiYa instanceof net.one97.paytm.pluginupi.common.model.AAnYcst)) {
                UpiProfileAccountDetailPresenter.this.osx7Pl0E.mK94T(null, "");
                return;
            }
            net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst = (net.one97.paytm.pluginupi.common.model.AAnYcst) sFMiYa;
            if (aAnYcst.isSuccess() && "0".equals(aAnYcst.getResponse())) {
                UpiProfileAccountDetailPresenter.this.osx7Pl0E.dhljW();
            } else {
                UpiProfileAccountDetailPresenter.this.osx7Pl0E.mK94T(null, aAnYcst.getResponse());
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            if (UpiProfileAccountDetailPresenter.this.osx7Pl0E != null) {
                if (!Gyx10a.ydGaB1bU(n1vNRFSd.getmErrorCode())) {
                    UpiProfileAccountDetailPresenter.this.osx7Pl0E.mK94T(n1vNRFSd, "");
                } else {
                    UpiProfileAccountDetailPresenter.this.osx7Pl0E.zPJpxWz();
                    UpiProfileAccountDetailPresenter.this.osx7Pl0E.jNLC3lHE();
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements JQAVH {
        public MY3jR() {
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            if (UpiProfileAccountDetailPresenter.this.osx7Pl0E != null && (sFMiYa instanceof UpiMultiPspProfileResponse)) {
                UpiMultiPspProfileResponse upiMultiPspProfileResponse = (UpiMultiPspProfileResponse) sFMiYa;
                if (upiMultiPspProfileResponse.getStatus().equalsIgnoreCase("SUCCESS") && "0".equalsIgnoreCase(upiMultiPspProfileResponse.getRespCode()) && upiMultiPspProfileResponse.getUpiRespDetails().getUpiProfileDetail().getUpiVpaDetails() != null) {
                    UpiSinglePspBankAccount primaryInstrument = upiMultiPspProfileResponse.getUpiRespDetails().getUpiProfileDetail().getPrimaryInstrument();
                    UpiProfileAccountDetailPresenter.this.zPJpxWz = primaryInstrument.getPspLinkedAccount().getVpa();
                    if (UpiProfileAccountDetailPresenter.this.oZ7qYn.getBankAccountList().get(0).getMaskedAccountNumber().equalsIgnoreCase(primaryInstrument.getMaskedAccountNumber())) {
                        return;
                    }
                    UpiProfileAccountDetailPresenter.this.osx7Pl0E.v89owQ(true);
                }
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            if (UpiProfileAccountDetailPresenter.this.osx7Pl0E == null || !Gyx10a.ydGaB1bU(n1vNRFSd.getmErrorCode())) {
                return;
            }
            UpiProfileAccountDetailPresenter.this.osx7Pl0E.jNLC3lHE();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements GU39Hcg.MY3jR {
        public N1vNRFSd() {
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void eszJ2B0a(SFMiYa sFMiYa) {
            if (UpiProfileAccountDetailPresenter.this.osx7Pl0E == null) {
                return;
            }
            if (!(sFMiYa instanceof UpiPluginSetDefaultBankDataModel)) {
                UpiProfileAccountDetailPresenter.this.osx7Pl0E.jdF33N(null, null);
                return;
            }
            UpiPluginSetDefaultBankDataModel upiPluginSetDefaultBankDataModel = (UpiPluginSetDefaultBankDataModel) sFMiYa;
            if (upiPluginSetDefaultBankDataModel.getStatus() == "SUCCESS" && "0" == upiPluginSetDefaultBankDataModel.getRespCode()) {
                UpiProfileAccountDetailPresenter.this.osx7Pl0E.ioVdxLDA();
            } else {
                UpiProfileAccountDetailPresenter.this.osx7Pl0E.jdF33N(null, upiPluginSetDefaultBankDataModel.getRespMessage());
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            if (UpiProfileAccountDetailPresenter.this.osx7Pl0E != null) {
                if (n1vNRFSd == null || n1vNRFSd.getmErrorCode() == null) {
                    UpiProfileAccountDetailPresenter.this.osx7Pl0E.jdF33N(n1vNRFSd, null);
                } else if (!Gyx10a.ydGaB1bU(n1vNRFSd.getmErrorCode())) {
                    UpiProfileAccountDetailPresenter.this.osx7Pl0E.jdF33N(n1vNRFSd, null);
                } else {
                    UpiProfileAccountDetailPresenter.this.osx7Pl0E.zPJpxWz();
                    UpiProfileAccountDetailPresenter.this.osx7Pl0E.jNLC3lHE();
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements JQAVH {
        public final /* synthetic */ String eszJ2B0a;

        public RFQ3AA8(String str) {
            this.eszJ2B0a = str;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            if (UpiProfileAccountDetailPresenter.this.osx7Pl0E == null) {
                return;
            }
            if (sFMiYa instanceof IMpOqqn) {
                UpiProfileAccountDetailPresenter.this.oqgjooY(this.eszJ2B0a, ((IMpOqqn) sFMiYa).getUpiToken());
            } else {
                UpiProfileAccountDetailPresenter.this.osx7Pl0E.aaT6EaG(null, "");
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            if (UpiProfileAccountDetailPresenter.this.osx7Pl0E != null) {
                if (!Gyx10a.ydGaB1bU(n1vNRFSd.getmErrorCode())) {
                    UpiProfileAccountDetailPresenter.this.osx7Pl0E.aaT6EaG(n1vNRFSd, n1vNRFSd.getAlertTitle());
                } else {
                    UpiProfileAccountDetailPresenter.this.osx7Pl0E.zPJpxWz();
                    UpiProfileAccountDetailPresenter.this.osx7Pl0E.jNLC3lHE();
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b implements GU39Hcg.MY3jR {
        public final /* synthetic */ ItX6BnZf eszJ2B0a;

        public XbU7b(ItX6BnZf itX6BnZf) {
            this.eszJ2B0a = itX6BnZf;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void eszJ2B0a(SFMiYa sFMiYa) {
            if (!(sFMiYa instanceof UpiPluginSetDefaultBankDataModel)) {
                UpiProfileAccountDetailPresenter.this.osx7Pl0E.showLoader(false);
                UpiProfileAccountDetailPresenter.this.osx7Pl0E.bBHqyf(null, "");
                return;
            }
            UpiPluginSetDefaultBankDataModel upiPluginSetDefaultBankDataModel = (UpiPluginSetDefaultBankDataModel) sFMiYa;
            UpiProfileAccountDetailPresenter.this.osx7Pl0E.showLoader(false);
            if ((upiPluginSetDefaultBankDataModel.getStatus() == "SUCCESS" && "0" == upiPluginSetDefaultBankDataModel.getRespCode()) || (upiPluginSetDefaultBankDataModel.getStatus() == "FAILURE" && "INT-1345" == upiPluginSetDefaultBankDataModel.getRespCode())) {
                UpiProfileAccountDetailPresenter.this.osx7Pl0E.jcL6PiUV(this.eszJ2B0a);
            } else {
                UpiProfileAccountDetailPresenter.this.osx7Pl0E.bBHqyf(null, upiPluginSetDefaultBankDataModel.getRespMessage());
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            if (UpiProfileAccountDetailPresenter.this.osx7Pl0E == null) {
                return;
            }
            UpiProfileAccountDetailPresenter.this.osx7Pl0E.showLoader(false);
            if (!Gyx10a.ydGaB1bU(n1vNRFSd.getmErrorCode())) {
                UpiProfileAccountDetailPresenter.this.osx7Pl0E.bBHqyf(n1vNRFSd, "");
            } else {
                UpiProfileAccountDetailPresenter.this.osx7Pl0E.zPJpxWz();
                UpiProfileAccountDetailPresenter.this.osx7Pl0E.jNLC3lHE();
            }
        }
    }

    public UpiProfileAccountDetailPresenter(HicDZW hicDZW, p630uk.AAnYcst aAnYcst, net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSd, p539rk.W7Cnq5 w7Cnq5, Zn.AAnYcst aAnYcst2, ItX6BnZf itX6BnZf) {
        this.eLbhX59K = hicDZW;
        this.osx7Pl0E = aAnYcst2;
        this.rjljd6i = aAnYcst2.getClass().getSimpleName();
        this.dUI84 = w7Cnq5;
        this.oZ7qYn = itX6BnZf;
        this.zDWsfFRp = aAnYcst;
        this.ivfTYNl = n1vNRFSd;
        this.osx7Pl0E.setPresenter(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dhljW(int i10, Bundle bundle, String str) {
        String string = bundle.getString(AddMoneyConstants.THIRD_PARTY_ERROR);
        if (string != null && !string.isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                jSONObject.getString("errorCode");
                this.osx7Pl0E.rrOpSI(jSONObject.getString("errorText"));
                return;
            } catch (JSONException e10) {
                ZKBAd.zDWsfFRp(e10);
                return;
            }
        }
        final HashMap map = (HashMap) bundle.getSerializable("credBlocks");
        ArrayList arrayList = new ArrayList();
        map.forEach(new BiConsumer() { // from class: net.one97.paytm.upi.onboarding.profile.presenter.MY3jR
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                UpiProfileAccountDetailPresenter.eszJ2B0a(map, (String) obj, (String) obj2);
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
        O0DWnU.eszJ2B0a("getCredentials", "credential count: " + map.size());
        O0DWnU.eszJ2B0a("getCredentialsList", "credential subtypes: " + map.keySet());
        if (i10 == 0) {
            kOOHmYh(arrayList, str);
        } else {
            if (i10 != 1) {
                return;
            }
            jNLC3lHE(arrayList, str);
        }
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

    private void jNLC3lHE(List list, String str) {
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
        this.osx7Pl0E.dQccS3();
        this.eLbhX59K.oZ7qYn(str, n1vNRFSd, this.oZ7qYn, new LNd998w(), "UpiProfileAccountDetailPresenter", this.rjljd6i);
    }

    public final void akPTh9t(String str) {
        this.ivfTYNl.yxejkub(new RFQ3AA8(str), "UpiProfileAccountDetailPresenter", this.rjljd6i, this.oZ7qYn.getSelectedBankAccount().getPspLinkedAccount().getPspName());
    }

    @Override // p775zj.MY3jR
    public void destroy() {
        this.osx7Pl0E = null;
    }

    @Override // Zn.MY3jR
    public void egsKh() {
        this.osx7Pl0E.showLoader(true);
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.oZ7qYn.getBankAccountList().get(0));
        this.eLbhX59K.aXYSYCVY(new ArrayList(), new XbU7b(new ItX6BnZf.MY3jR(null, this.zPJpxWz).dUI84(arrayList).eszJ2B0a()), "UpiProfileAccountDetailPresenter", this.rjljd6i);
        this.eLbhX59K.aXYSYCVY(new ArrayList(), new W7Cnq5(), "UpiProfileAccountDetailPresenter", this.rjljd6i);
    }

    public final void htsFy() {
        Vj.MY3jR.zDWsfFRp(null, null).oZ7qYn(new MY3jR(), "UpiProfileAccountDetailPresenter", this.rjljd6i);
    }

    public final void kOOHmYh(List list, String str) {
        Ej.N1vNRFSd n1vNRFSd = new Ej.N1vNRFSd();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            net.one97.paytm.pluginupi.common.model.Gyx10a gyx10a = (net.one97.paytm.pluginupi.common.model.Gyx10a) it2.next();
            if (CJRPGTransactionRequestUtils.PAYER_UPI_MPIN.equalsIgnoreCase(gyx10a.getSubtype())) {
                try {
                    try {
                        n1vNRFSd.setMpin(gyx10a.getData().getCode() + "," + gyx10a.getData().getKi() + "," + gyx10a.getData().getEncryptedBase64String());
                    } catch (Exception unused) {
                        net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().sMxPLer(QChIE25g.zDWsfFRp().ivfTYNl().getApplicationContext(), "Error while fetching mpin credential for check balance " + new Gson().toJson(gyx10a), "Check Balance", "credential_processing_error");
                    }
                } catch (Exception e10) {
                    e10.getLocalizedMessage();
                }
            }
        }
        this.osx7Pl0E.hOufK();
    }

    @Override // Zn.MY3jR
    public void mTWLV() {
        this.osx7Pl0E.myMyVU();
        this.eLbhX59K.eszJ2B0a(new ArrayList(), new N1vNRFSd(), "UpiProfileAccountDetailPresenter", this.rjljd6i);
    }

    public final void oqgjooY(String str, String str2) {
        this.osx7Pl0E.zPJpxWz();
        final String strFIz14cTt = ZTkvew3.fIz14cTt();
        this.dUI84.rtsRj(strFIz14cTt, str, str2, 0, this.oZ7qYn.getSelectedBankAccount(), null, new CLRemoteResultReceiver(new ResultReceiver(new Handler()) { // from class: net.one97.paytm.upi.onboarding.profile.presenter.UpiProfileAccountDetailPresenter.4
            @Override // android.os.ResultReceiver
            public void onReceiveResult(int i10, Bundle bundle) {
                super.onReceiveResult(i10, bundle);
                if (i10 == 3) {
                    UpiProfileAccountDetailPresenter.this.osx7Pl0E.gCEutX(UpiProfileAccountDetailPresenter.this.oZ7qYn, Boolean.FALSE);
                } else {
                    UpiProfileAccountDetailPresenter.this.dhljW(0, bundle, strFIz14cTt);
                }
            }
        }));
    }

    @Override // Zn.MY3jR
    public void q1ORKN(Boolean bool) {
        this.osx7Pl0E.gCEutX(this.oZ7qYn, bool);
    }

    @Override // p775zj.MY3jR
    public void start() {
        this.osx7Pl0E.lAA5v0F(this.oZ7qYn);
        htsFy();
    }

    @Override // Zn.MY3jR
    public void wZvYQ() {
        if (!this.dUI84.eTQUrp()) {
            this.osx7Pl0E.sVizei();
        } else {
            this.osx7Pl0E.hOufK();
            this.ivfTYNl.rjljd6i(new AAnYcst(), "UpiProfileAccountDetailPresenter", this.rjljd6i, this.oZ7qYn.getSelectedBankAccount().getPspLinkedAccount().getPspName());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 implements GU39Hcg.MY3jR {
        public W7Cnq5() {
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            if (Gyx10a.ydGaB1bU(n1vNRFSd.getmErrorCode())) {
                UpiProfileAccountDetailPresenter.this.osx7Pl0E.jNLC3lHE();
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void eszJ2B0a(SFMiYa sFMiYa) {
        }
    }
}
