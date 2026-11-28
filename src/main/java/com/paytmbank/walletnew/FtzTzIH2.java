package com.paytmbank.walletnew;

import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public interface FtzTzIH2 {

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst extends RFQ3AA8 {
        void a(String str);

        void eszJ2B0a(REBykYG rEBykYG);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w extends RFQ3AA8 {
        void aXYSYCVY(JnjO6rX jnjO6rX);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR extends RFQ3AA8 {
        void eLbhX59K(SwmaT swmaT);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        void a();

        void handleError(PBNetworkCustomError pBNetworkCustomError);

        void jdF33N(PBCommonNetworkCall pBCommonNetworkCall);

        void wtGiK9b(PBNetworkCustomError pBNetworkCustomError);
    }

    void aXYSYCVY(String str, String str2, String str3, String str4, MY3jR mY3jR);

    void eLbhX59K(String str, boolean z10, AAnYcst aAnYcst);

    void eszJ2B0a(LNd998w lNd998w);
}
