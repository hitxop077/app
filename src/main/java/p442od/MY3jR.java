package p442od;

import D7.GU39Hcg;
import D7.RFQ3AA8;
import D7.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR {
    public static final String aXYSYCVY;
    public static RFQ3AA8 dUI84;
    public static RFQ3AA8 eLbhX59K;
    public static final MY3jR eszJ2B0a;
    public static RFQ3AA8 ivfTYNl;
    public static boolean oZ7qYn;
    public static RFQ3AA8 osx7Pl0E;
    public static final int rjljd6i;
    public static RFQ3AA8 zDWsfFRp;

    static {
        MY3jR mY3jR = new MY3jR();
        eszJ2B0a = mY3jR;
        aXYSYCVY = mY3jR.getClass().getSimpleName();
        oZ7qYn = true;
        rjljd6i = 8;
    }

    public void aXYSYCVY() {
        if (oZ7qYn) {
            try {
                RFQ3AA8 rfq3aa8 = dUI84;
                if (rfq3aa8 != null) {
                    W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8, false, 1, null);
                }
                dUI84 = null;
                if (eLbhX59K == null) {
                    GU39Hcg gU39Hcg = new GU39Hcg("GROUP_OPEN_LEFT_PANEL", "FLOW_LEFT_PANEL_OPEN");
                    RFQ3AA8.MY3jR mY3jR = RFQ3AA8.rjljd6i;
                    RFQ3AA8 rfq3aa8AXYSYCVY = mY3jR.aXYSYCVY(gU39Hcg);
                    eLbhX59K = rfq3aa8AXYSYCVY;
                    rfq3aa8AXYSYCVY.uTIfLNK0("leftnavigation_openTrace");
                    zDWsfFRp = mY3jR.zDWsfFRp(rfq3aa8AXYSYCVY.dUI84());
                    ivfTYNl = mY3jR.zDWsfFRp(rfq3aa8AXYSYCVY.dUI84());
                    osx7Pl0E = mY3jR.zDWsfFRp(rfq3aa8AXYSYCVY.dUI84());
                    RFQ3AA8 rfq3aa9 = zDWsfFRp;
                    if (rfq3aa9 != null) {
                        rfq3aa9.uTIfLNK0("leftNavigation_profileDataRender");
                    }
                    RFQ3AA8 rfq3aa10 = ivfTYNl;
                    if (rfq3aa10 != null) {
                        rfq3aa10.uTIfLNK0("leftNavigation_securityShieldRender");
                    }
                    RFQ3AA8 rfq3aa11 = osx7Pl0E;
                    if (rfq3aa11 != null) {
                        rfq3aa11.uTIfLNK0("leftNavigation_profile_type_data");
                    }
                }
            } catch (Exception e10) {
                e10.getMessage();
            } catch (NoClassDefFoundError e11) {
                oZ7qYn = false;
                e11.getMessage();
            }
        }
    }

    public void eLbhX59K() {
        if (oZ7qYn) {
            try {
                if (dUI84 == null) {
                    RFQ3AA8 rfq3aa8AXYSYCVY = RFQ3AA8.rjljd6i.aXYSYCVY(new GU39Hcg("GROUP_OPEN_LEFT_PANEL_CLICK_TO_OPEN", "FLOW_LEFT_PANEL_CLICK_TO_OPEN"));
                    dUI84 = rfq3aa8AXYSYCVY;
                    if (rfq3aa8AXYSYCVY != null) {
                        rfq3aa8AXYSYCVY.uTIfLNK0("leftnavigation_Click_TO_Open_Trace");
                    }
                }
            } catch (Exception e10) {
                e10.getMessage();
            } catch (NoClassDefFoundError e11) {
                oZ7qYn = false;
                e11.getMessage();
            }
        }
    }

    public void eszJ2B0a() {
        if (oZ7qYn) {
            try {
                RFQ3AA8 rfq3aa8 = dUI84;
                if (rfq3aa8 != null) {
                    rfq3aa8.osx7Pl0E();
                }
                RFQ3AA8 rfq3aa9 = eLbhX59K;
                if (rfq3aa9 != null) {
                    rfq3aa9.osx7Pl0E();
                }
                RFQ3AA8 rfq3aa10 = zDWsfFRp;
                if (rfq3aa10 != null) {
                    rfq3aa10.osx7Pl0E();
                }
                RFQ3AA8 rfq3aa11 = ivfTYNl;
                if (rfq3aa11 != null) {
                    rfq3aa11.osx7Pl0E();
                }
                RFQ3AA8 rfq3aa12 = osx7Pl0E;
                if (rfq3aa12 != null) {
                    rfq3aa12.osx7Pl0E();
                }
            } catch (Exception e10) {
                e10.getMessage();
            } catch (NoClassDefFoundError e11) {
                oZ7qYn = false;
                e11.getMessage();
            }
        }
        dUI84 = null;
        osx7Pl0E = null;
        eLbhX59K = null;
        zDWsfFRp = null;
        ivfTYNl = null;
    }

    public void zDWsfFRp(boolean z10) {
        if (oZ7qYn) {
            try {
                RFQ3AA8 rfq3aa8 = ivfTYNl;
                if (rfq3aa8 != null) {
                    rfq3aa8.aXYSYCVY("security_shield_status", String.valueOf(z10));
                    W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8, false, 1, null);
                }
                ivfTYNl = null;
            } catch (Exception e10) {
                e10.getMessage();
            } catch (NoClassDefFoundError e11) {
                oZ7qYn = false;
                e11.getMessage();
            }
        }
    }
}
