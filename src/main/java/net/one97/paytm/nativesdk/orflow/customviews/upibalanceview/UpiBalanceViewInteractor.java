package net.one97.paytm.nativesdk.orflow.customviews.upibalanceview;

import kotlin.Metadata;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0002\u0010\u0006J\u001a\u0010\u0007\u001a\u00020\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\u0003H&J\u001a\u0010\n\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/customviews/upibalanceview/UpiBalanceViewInteractor;", "", "checkSufficientBalance", "", PayUtility.AVAILABLE_BALANCE, "", "(Ljava/lang/Double;)Ljava/lang/String;", "onBalanceFetched", "", HicDZW.KEY_ACC_REF_ID, "onBalanceFetchError", "errorMessage", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface UpiBalanceViewInteractor {
    String checkSufficientBalance(Double availableBalance);

    void onBalanceFetchError(String errorMessage, String accRefId);

    void onBalanceFetched(String availableBalance, String accRefId);
}
