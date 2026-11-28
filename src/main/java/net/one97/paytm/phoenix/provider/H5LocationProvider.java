package net.one97.paytm.phoenix.provider;

import android.app.Activity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class H5LocationProvider implements PaytmH5LocationProvider {
    @Override // net.one97.paytm.phoenix.provider.PaytmH5LocationProvider
    public void getCurrentLocation(Activity activity, final PaytmH5LocationProviderCallback paytmH5LocationProviderCallback) {
        p624ud.RFQ3AA8.eszJ2B0a.aXYSYCVY(new ud.RFQ3AA8.MY3jR() { // from class: net.one97.paytm.phoenix.provider.LNd998w
            @Override // ud.RFQ3AA8.MY3jR
            public final void eszJ2B0a(double d10, double d11, long j10) {
                paytmH5LocationProviderCallback.onLocationFound(d10, d11);
            }
        });
    }
}
