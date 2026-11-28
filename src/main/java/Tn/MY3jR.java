package Tn;

import D7.GU39Hcg;
import D7.RFQ3AA8;
import D7.W7Cnq5;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class MY3jR implements p053bk.MY3jR {
    public static final String aXYSYCVY;
    public static RFQ3AA8 eLbhX59K;
    public static final MY3jR eszJ2B0a;
    public static RFQ3AA8 ivfTYNl;
    public static RFQ3AA8 zDWsfFRp;

    static {
        MY3jR mY3jR = new MY3jR();
        eszJ2B0a = mY3jR;
        aXYSYCVY = mY3jR.getClass().getSimpleName();
    }

    @Override // p053bk.MY3jR
    public void aXYSYCVY() {
        RFQ3AA8 rfq3aa8 = ivfTYNl;
        if (rfq3aa8 != null) {
            W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8, false, 1, null);
        }
        ivfTYNl = null;
    }

    @Override // p053bk.MY3jR
    public void eLbhX59K() {
        RFQ3AA8 rfq3aa8;
        if (eLbhX59K == null) {
            ivfTYNl("openLap");
        }
        RFQ3AA8 rfq3aa9 = eLbhX59K;
        if (rfq3aa9 != null) {
            rfq3aa9.q1ORKN();
            RFQ3AA8 rfq3aa10 = ivfTYNl;
            if (rfq3aa10 == null) {
                RFQ3AA8 rfq3aa8ZDWsfFRp = RFQ3AA8.rjljd6i.zDWsfFRp(rfq3aa9.dUI84());
                ivfTYNl = rfq3aa8ZDWsfFRp;
                if (rfq3aa8ZDWsfFRp != null) {
                    rfq3aa8ZDWsfFRp.uTIfLNK0("bankSelected_LAPBankLinkingTrace");
                    return;
                }
                return;
            }
            if (rfq3aa10 == null || rfq3aa10.oZ7qYn() != 2 || (rfq3aa8 = ivfTYNl) == null) {
                return;
            }
            rfq3aa8.q1ORKN();
        }
    }

    @Override // p053bk.MY3jR
    public void eszJ2B0a() {
        RFQ3AA8 rfq3aa8 = ivfTYNl;
        if (rfq3aa8 != null) {
            rfq3aa8.osx7Pl0E();
        }
        ivfTYNl = null;
    }

    public final void ivfTYNl(String start_point) {
        Intrinsics.checkNotNullParameter(start_point, "start_point");
        zDWsfFRp();
        if (eLbhX59K == null) {
            RFQ3AA8 rfq3aa8AXYSYCVY = RFQ3AA8.rjljd6i.aXYSYCVY(new GU39Hcg("GROUP_LAP_ADD_BANK", "FLOW_LAP_BANK_LINKING"));
            eLbhX59K = rfq3aa8AXYSYCVY;
            if (rfq3aa8AXYSYCVY != null) {
                rfq3aa8AXYSYCVY.uTIfLNK0("addBank_openLAPScreenTrace");
            }
            RFQ3AA8 rfq3aa8 = eLbhX59K;
            if (rfq3aa8 != null) {
                rfq3aa8.aXYSYCVY("start_point", start_point);
            }
        }
    }

    public void zDWsfFRp() {
        RFQ3AA8 rfq3aa8 = eLbhX59K;
        if (rfq3aa8 != null) {
            rfq3aa8.osx7Pl0E();
        }
        RFQ3AA8 rfq3aa9 = zDWsfFRp;
        if (rfq3aa9 != null) {
            rfq3aa9.osx7Pl0E();
        }
        RFQ3AA8 rfq3aa10 = ivfTYNl;
        if (rfq3aa10 != null) {
            rfq3aa10.osx7Pl0E();
        }
        eLbhX59K = null;
        zDWsfFRp = null;
        ivfTYNl = null;
    }
}
