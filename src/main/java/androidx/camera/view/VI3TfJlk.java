package androidx.camera.view;

import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class VI3TfJlk {
    public wodoxfe.N1vNRFSd eszJ2B0a;

    public static /* synthetic */ Object eszJ2B0a(VI3TfJlk vI3TfJlk, Object obj, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        wodoxfe.N1vNRFSd n1vNRFSd = vI3TfJlk.eszJ2B0a;
        if (n1vNRFSd != null) {
            androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR2 = (androidx.concurrent.futures.RFQ3AA8.MY3jR) n1vNRFSd.eszJ2B0a;
            Objects.requireNonNull(mY3jR2);
            mY3jR2.zDWsfFRp();
        }
        vI3TfJlk.eszJ2B0a = new wodoxfe.N1vNRFSd(mY3jR, obj);
        return "PendingValue " + obj;
    }

    public void aXYSYCVY(cep38wc.MY3jR mY3jR) {
        irvr1b.LksRT6.aXYSYCVY();
        wodoxfe.N1vNRFSd n1vNRFSd = this.eszJ2B0a;
        if (n1vNRFSd != null) {
            kh5243.N1vNRFSd n1vNRFSd2 = (kh5243.N1vNRFSd) mY3jR.apply(n1vNRFSd.aXYSYCVY);
            androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR2 = (androidx.concurrent.futures.RFQ3AA8.MY3jR) this.eszJ2B0a.eszJ2B0a;
            Objects.requireNonNull(mY3jR2);
            z4yzqcs.SFMiYa.oyaOvpOs(n1vNRFSd2, mY3jR2);
            this.eszJ2B0a = null;
        }
    }

    public kh5243.N1vNRFSd eLbhX59K(final Object obj) {
        irvr1b.LksRT6.aXYSYCVY();
        return androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: androidx.camera.view.U080F
            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                return VI3TfJlk.eszJ2B0a(this.eszJ2B0a, obj, mY3jR);
            }
        });
    }
}
