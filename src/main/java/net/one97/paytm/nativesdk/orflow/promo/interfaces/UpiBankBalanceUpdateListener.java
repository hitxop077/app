package net.one97.paytm.nativesdk.orflow.promo.interfaces;

import kotlin.Metadata;
import net.one97.paytm.nativesdk.orflow.promo.model.PromoPayOptionAdapterParam;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.storefront.utils.SFConstants;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0002\u0010\bJ \u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u000fH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0012À\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/interfaces/UpiBankBalanceUpdateListener;", "", "onBalanceFetched", "", HicDZW.KEY_ACC_REF_ID, "", SFConstants.UPI_LITE_BALANCE, "", "(Ljava/lang/String;Ljava/lang/Double;)V", "fetchUpiWalletBalance", "selectPayOption", "Lnet/one97/paytm/nativesdk/orflow/promo/model/PromoPayOptionAdapterParam;", PayUtility.LRN, "updatePosition", "position", "", "selectNextEnabledPayOption", "fromPosition", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface UpiBankBalanceUpdateListener {
    void fetchUpiWalletBalance(PromoPayOptionAdapterParam selectPayOption, String accRefId, String lrn);

    void onBalanceFetched(String accRefId, Double balance);

    void selectNextEnabledPayOption(int fromPosition);

    void updatePosition(int position);
}
