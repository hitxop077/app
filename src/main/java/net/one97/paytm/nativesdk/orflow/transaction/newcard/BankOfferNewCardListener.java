package net.one97.paytm.nativesdk.orflow.transaction.newcard;

import android.view.View;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\bH&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\bH&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\bH&J\b\u0010\u0012\u001a\u00020\u0003H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\bH&J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\bH&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0005H&J\b\u0010\u0017\u001a\u00020\u0003H&J(\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001cH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001fÀ\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/transaction/newcard/BankOfferNewCardListener;", "", "updateNewCardImage", "", "resourceId", "", "changeCardUi", AddMoneyConstants.THIRD_PARTY_ERROR, "", "editTextNumber", "showHideProgressDialog", "show", "closeKeyboard", "expiryEditTextFocus", "enableDisableExpiry", "enable", "changeExpiryRequiredNotRequired", "required", "cvvEditTextFocus", "enableDisableCvv", "changeCvvRequiredNotRequired", "changeCvvFieldLength", "length", "hideCvvKeyboard", "openCoftConsent", "v", "Landroid/view/View;", "authMode", "", "cardInfo", "expiry", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface BankOfferNewCardListener {
    void changeCardUi(boolean error, int editTextNumber);

    void changeCvvFieldLength(int length);

    void changeCvvRequiredNotRequired(boolean required);

    void changeExpiryRequiredNotRequired(boolean required);

    void closeKeyboard();

    void cvvEditTextFocus();

    void enableDisableCvv(boolean enable);

    void enableDisableExpiry(boolean enable);

    void expiryEditTextFocus();

    void hideCvvKeyboard();

    void openCoftConsent(View v10, String authMode, String cardInfo, String expiry);

    void showHideProgressDialog(boolean show);

    void updateNewCardImage(int resourceId);
}
