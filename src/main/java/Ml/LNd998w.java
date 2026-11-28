package Ml;

import net.one97.paytm.recharge.model.automatic.CJRAutomaticSubscriptionItemModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public interface LNd998w {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static /* synthetic */ void eszJ2B0a(LNd998w lNd998w, CJRAutomaticSubscriptionItemModel cJRAutomaticSubscriptionItemModel, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: paymentAutomaticSubscriptionAlreadyExists");
            }
            if ((i10 & 1) != 0) {
                cJRAutomaticSubscriptionItemModel = null;
            }
            lNd998w.eszJ2B0a(cJRAutomaticSubscriptionItemModel);
        }
    }

    void aXYSYCVY(boolean z10);

    void eLbhX59K();

    void eszJ2B0a(CJRAutomaticSubscriptionItemModel cJRAutomaticSubscriptionItemModel);
}
