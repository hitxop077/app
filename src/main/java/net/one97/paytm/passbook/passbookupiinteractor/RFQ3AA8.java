package net.one97.paytm.passbook.passbookupiinteractor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public interface RFQ3AA8 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static /* synthetic */ void eszJ2B0a(RFQ3AA8 rfq3aa8, String str, String str2, Integer num, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onError");
            }
            if ((i10 & 4) != 0) {
                num = null;
            }
            rfq3aa8.eszJ2B0a(str, str2, num);
        }
    }

    void aXYSYCVY(String str, String str2, String str3, String str4);

    void eszJ2B0a(String str, String str2, Integer num);

    void onRequestEnd();

    void onRequestStart();
}
