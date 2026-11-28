package net.one97.paytm.scanner.utils;

import java.util.HashMap;
import net.one97.paytm.scanner.models.QrData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class Gyx10a {
    public static volatile AAnYcst eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public Long aXYSYCVY;
        public Long eLbhX59K;
        public Long eszJ2B0a;
        public HashMap ivfTYNl = new HashMap();
        public final String osx7Pl0E = "p2m/p2p";
        public boolean zDWsfFRp;

        public Long aXYSYCVY() {
            return eLbhX59K("Tscan");
        }

        public final Long eLbhX59K(String str) {
            return Long.valueOf(this.ivfTYNl.get(str) != null ? ((Long) this.ivfTYNl.get(str)).longValue() : 0L);
        }

        public Long eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public void ivfTYNl(Long l10) {
            this.eszJ2B0a = l10;
        }

        public void zDWsfFRp(MY3jR mY3jR, long j10, String str) {
            QrData qrData;
            int iOrdinal = mY3jR.ordinal();
            QrData qrData2 = null;
            if (iOrdinal == 0) {
                if (this.eszJ2B0a != null) {
                    String strName = mY3jR.name();
                    Long l10 = this.eszJ2B0a;
                    QrData qrData3 = new QrData(strName, l10, j10, j10 - l10.longValue(), "", "p2m/p2p");
                    this.ivfTYNl.put("Tscan", Long.valueOf(j10 - this.eszJ2B0a.longValue()));
                    qrData2 = qrData3;
                }
                this.zDWsfFRp = true;
            } else if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    if (iOrdinal != 3) {
                        if (iOrdinal == 4 && this.eszJ2B0a != null && this.zDWsfFRp) {
                            String strName2 = mY3jR.name();
                            Long l11 = this.eszJ2B0a;
                            QrData qrData4 = new QrData(strName2, l11, j10, j10 - l11.longValue(), str, "p2m/p2p");
                            this.ivfTYNl.put("Tpayment", Long.valueOf(j10 - this.eszJ2B0a.longValue()));
                            qrData2 = qrData4;
                        }
                    } else if (this.aXYSYCVY != null && this.zDWsfFRp) {
                        String strName3 = mY3jR.name();
                        Long l12 = this.aXYSYCVY;
                        qrData = new QrData(strName3, l12, j10, j10 - l12.longValue(), "", "p2m/p2p");
                        this.ivfTYNl.put("Tcache", Long.valueOf(j10 - this.aXYSYCVY.longValue()));
                        qrData2 = qrData;
                    }
                } else if (this.aXYSYCVY != null && this.zDWsfFRp) {
                    String strName4 = mY3jR.name();
                    Long l13 = this.aXYSYCVY;
                    qrData = new QrData(strName4, l13, j10, j10 - l13.longValue(), str, "p2m/p2p");
                    this.ivfTYNl.put("Tbackend", Long.valueOf(j10 - this.aXYSYCVY.longValue()));
                    qrData2 = qrData;
                }
            } else if (this.eLbhX59K != null && this.zDWsfFRp) {
                String strName5 = mY3jR.name();
                Long l14 = this.eLbhX59K;
                qrData = new QrData(strName5, l14, j10, j10 - l14.longValue(), "", "p2m/p2p");
                this.ivfTYNl.put("Tprocess", Long.valueOf(j10 - this.eLbhX59K.longValue()));
                qrData2 = qrData;
            }
            if (qrData2 != null) {
                Ec.MY3jR.eszJ2B0a().sendPaymentSessionEvent(Ec.MY3jR.eszJ2B0a().getContext(), qrData2);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        Tscan,
        Tprocess,
        Tbackend,
        Tcached,
        Tpayment
    }

    public static void aXYSYCVY() {
        eszJ2B0a = null;
    }

    public static AAnYcst eszJ2B0a() {
        if (eszJ2B0a == null) {
            synchronized (AAnYcst.class) {
                try {
                    if (eszJ2B0a == null) {
                        eszJ2B0a = new AAnYcst();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return eszJ2B0a;
    }
}
