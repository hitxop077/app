package p270ip;

import com.paytm.network.CJRCommonNetworkCall;
import net.one97.paytm.pluginupi.common.network.RFQ3AA8;
import p332kp.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class AAnYcst implements MY3jR {
    public static AAnYcst aXYSYCVY;
    public final MY3jR eszJ2B0a;

    public AAnYcst(MY3jR mY3jR, MY3jR mY3jR2) {
        this.eszJ2B0a = mY3jR2;
    }

    public static AAnYcst qLLw0g(MY3jR mY3jR, MY3jR mY3jR2) {
        if (aXYSYCVY == null) {
            aXYSYCVY = new AAnYcst(mY3jR, mY3jR2);
        }
        return aXYSYCVY;
    }

    @Override // p270ip.MY3jR
    public void aXYSYCVY(int i10) {
        this.eszJ2B0a.aXYSYCVY(i10);
    }

    @Override // p270ip.MY3jR
    public String dUI84() {
        return this.eszJ2B0a.dUI84();
    }

    @Override // p270ip.MY3jR
    public void eLbhX59K(RFQ3AA8 rfq3aa8, String str, String str2, String str3) {
        this.eszJ2B0a.eLbhX59K(rfq3aa8, str, str2, str3);
    }

    @Override // p270ip.MY3jR
    public void eszJ2B0a(String str) {
        this.eszJ2B0a.eszJ2B0a(str);
    }

    @Override // p270ip.MY3jR
    public void ivfTYNl() {
        this.eszJ2B0a.ivfTYNl();
    }

    @Override // p270ip.MY3jR
    public net.one97.paytm.pluginupi.common.model.AAnYcst oZ7qYn() {
        return this.eszJ2B0a.oZ7qYn();
    }

    @Override // p270ip.MY3jR
    public void osx7Pl0E(String str) {
        this.eszJ2B0a.osx7Pl0E(str);
    }

    @Override // p270ip.MY3jR
    public void rjljd6i(MY3jR.InterfaceC1457MY3jR interfaceC1457MY3jR, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13) {
        this.eszJ2B0a.rjljd6i(interfaceC1457MY3jR, str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13);
    }

    @Override // p270ip.MY3jR
    public void zDWsfFRp(MY3jR.InterfaceC1457MY3jR interfaceC1457MY3jR, String str, String str2, String str3, Boolean bool, boolean z10, boolean z11, boolean z12, int i10, boolean z13, boolean z14) {
        aXYSYCVY(i10);
        this.eszJ2B0a.zDWsfFRp(interfaceC1457MY3jR, str, str2, str3, bool, z10, z11, z12, i10, z13, z14);
    }

    @Override // p270ip.MY3jR
    /* JADX INFO: renamed from: zPJpxWz */
    public void d3penA(MY3jR mY3jR, CJRCommonNetworkCall.VerticalId verticalId, MY3jR.AAnYcst aAnYcst) {
        osx7Pl0E(mY3jR.getPollingConfig());
        this.eszJ2B0a.d3penA(mY3jR, verticalId, aAnYcst);
    }
}
