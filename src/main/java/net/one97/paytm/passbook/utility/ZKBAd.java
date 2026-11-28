package net.one97.paytm.passbook.utility;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class ZKBAd {
    public static final ZKBAd eszJ2B0a = new ZKBAd();

    public static /* synthetic */ void ivfTYNl(ZKBAd zKBAd, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        if ((i10 & 4) != 0) {
            str3 = null;
        }
        if ((i10 & 8) != 0) {
            str4 = null;
        }
        if ((i10 & 16) != 0) {
            str5 = null;
        }
        if ((i10 & 32) != 0) {
            str6 = null;
        }
        if ((i10 & 64) != 0) {
            str7 = null;
        }
        zKBAd.zDWsfFRp(str, str2, str3, str4, str5, str6, str7);
    }

    public final void aXYSYCVY(long j10, long j11) {
        ivfTYNl(this, "UTH_ScratchCard", "API_TTL_Exceeded", String.valueOf(j10), String.valueOf(j11), null, null, null, 64, null);
    }

    public final void eLbhX59K(int i10) {
        ivfTYNl(this, "UTH_ScratchCard", "Counter_Refreshed", String.valueOf(i10), null, null, null, null, 64, null);
    }

    public final void eszJ2B0a(int i10, boolean z10, int i11, long j10) {
        ivfTYNl(this, "UTH_ScratchCard", "API_Response_Received", String.valueOf(i10), String.valueOf(z10), String.valueOf(i11), String.valueOf(j10), null, 64, null);
    }

    public final void zDWsfFRp(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        net.one97.paytm.passbook.MY3jR.C1718MY3jR.eszJ2B0a(net.one97.paytm.passbook.AAnYcst.aXYSYCVY(), str, str2, str3, str4, str5, str6, null, str7, 64, null);
    }
}
