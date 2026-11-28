package net.one97.paytm.upi.onboarding.profile.presenter;

import Lj.UpiPluginCreateSignatureResponse;
import Zn.HicDZW;
import Zn.JQAVH;
import android.text.TextUtils;
import net.one97.paytm.pluginupi.common.model.LksRT6;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.repository.GU39Hcg;
import net.one97.paytm.pluginupi.common.utils.VVpVRy;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class N1vNRFSd implements HicDZW, GU39Hcg.MY3jR {
    public final LksRT6 aXYSYCVY;
    public String dUI84;
    public LksRT6 eLbhX59K;
    public JQAVH eszJ2B0a;
    public String ivfTYNl;
    public String osx7Pl0E;
    public final net.one97.paytm.pluginupi.common.repository.HicDZW zDWsfFRp;

    public N1vNRFSd(JQAVH jqavh, LksRT6 lksRT6, net.one97.paytm.pluginupi.common.repository.HicDZW hicDZW) {
        this.eszJ2B0a = jqavh;
        this.aXYSYCVY = lksRT6;
        this.zDWsfFRp = hicDZW;
        jqavh.setPresenter(this);
    }

    @Override // Zn.HicDZW
    public void eImdmIyv(String str) {
        this.osx7Pl0E = VVpVRy.uYRSwDm(str);
        LksRT6 lksRT6 = this.aXYSYCVY;
        if (lksRT6 == null || lksRT6.getCreditBank() == null || this.aXYSYCVY.getCreditBank().getCustomerName() == null || this.aXYSYCVY.getVirtualAddress() == null) {
            this.eszJ2B0a.zDWsfFRp("");
        } else {
            m7KrVcu(hOK23P5());
        }
    }

    @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
    public void eszJ2B0a(SFMiYa sFMiYa) {
        if (sFMiYa instanceof UpiPluginCreateSignatureResponse) {
            UpiPluginCreateSignatureResponse upiPluginCreateSignatureResponse = (UpiPluginCreateSignatureResponse) sFMiYa;
            this.eszJ2B0a.hideLoading();
            if (!"success".equalsIgnoreCase(upiPluginCreateSignatureResponse.getStatus()) || !"0".equalsIgnoreCase(upiPluginCreateSignatureResponse.getRespCode())) {
                this.eszJ2B0a.zDWsfFRp(upiPluginCreateSignatureResponse.getRespMessage());
                return;
            }
            rrOpSI(this.dUI84.concat("&sign=" + upiPluginCreateSignatureResponse.getSignature()));
        }
    }

    public final String hOK23P5() {
        net.one97.paytm.pluginupi.common.model.JQAVH creditBank = this.aXYSYCVY.getCreditBank();
        String virtualAddress = this.aXYSYCVY.getVirtualAddress();
        StringBuilder sb2 = new StringBuilder("upi://pay?");
        sb2.append("pa=");
        sb2.append(virtualAddress);
        sb2.append("&pn=");
        sb2.append(creditBank.getCustomerName());
        if (!TextUtils.isEmpty(this.osx7Pl0E)) {
            sb2.append("&am=");
            sb2.append(this.osx7Pl0E);
        }
        if (!TextUtils.isEmpty(this.ivfTYNl)) {
            sb2.append("&tn=");
            sb2.append(this.ivfTYNl);
        }
        sb2.append("&orgid=");
        sb2.append("153006");
        sb2.append("&mc=");
        sb2.append("0000");
        return sb2.toString();
    }

    public void m7KrVcu(String str) {
        this.eszJ2B0a.showLoading();
        this.dUI84 = str;
        this.zDWsfFRp.q1ORKN(str, this, "UpiQrCodePresenter", "");
    }

    @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
    public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        JQAVH jqavh = this.eszJ2B0a;
        if (jqavh != null) {
            jqavh.hideLoading();
            this.eszJ2B0a.eszJ2B0a(n1vNRFSd);
        }
    }

    public final void rrOpSI(String str) {
        this.eszJ2B0a.hideLoading();
        String strValueOf = "";
        try {
            if (!TextUtils.isEmpty(this.osx7Pl0E)) {
                strValueOf = String.valueOf(Double.parseDouble(this.osx7Pl0E));
            }
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
        }
        this.eszJ2B0a.kuaYnerb(str, strValueOf);
    }

    @Override // Zn.HicDZW
    public void setAmount(String str) {
        this.osx7Pl0E = str;
    }

    @Override // p775zj.MY3jR
    public void start() {
        this.eszJ2B0a.showLoading();
        this.eLbhX59K = null;
        LksRT6 lksRT6 = this.aXYSYCVY;
        if (lksRT6 == null) {
            this.eszJ2B0a.hideLoading();
        } else {
            this.eszJ2B0a.eGN7m5(VVpVRy.gOqrBax(lksRT6.getCreditBank() != null ? this.aXYSYCVY.getCreditBank().getCustomerName() : ""), this.aXYSYCVY.getVirtualAddress());
            rrOpSI(this.aXYSYCVY.getQrData());
        }
    }
}
