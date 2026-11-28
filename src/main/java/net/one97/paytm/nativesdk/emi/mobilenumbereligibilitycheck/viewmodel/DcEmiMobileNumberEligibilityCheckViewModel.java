package net.one97.paytm.nativesdk.emi.mobilenumbereligibilitycheck.viewmodel;

import android.app.Application;
import android.view.View;
import androidx.databinding.JQAVH;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ZKBAd;
import com.android.volley.VolleyError;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.ApiSession;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.SingleLiveEvent;
import net.one97.paytm.nativesdk.emi.mobilenumbereligibilitycheck.models.DcEmiMobileNumberEligibilityResponse;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;
import net.one97.storefront.utils.SFConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\rJ-\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0018R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001f\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00198\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR\u0017\u0010!\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R%\u0010&\u001a\u0010\u0012\f\u0012\n %*\u0004\u0018\u00010\u00040\u00040\u00198\u0006¢\u0006\f\n\u0004\b&\u0010\u001b\u001a\u0004\b'\u0010\u001dR\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00040(8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00040(8\u0006¢\u0006\f\n\u0004\b-\u0010*\u001a\u0004\b.\u0010,R\u001d\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000b0(8\u0006¢\u0006\f\n\u0004\b/\u0010*\u001a\u0004\b0\u0010,R\u001a\u00103\u001a\b\u0012\u0004\u0012\u000202018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001d\u00106\u001a\b\u0012\u0004\u0012\u000202058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001d\u0010:\u001a\b\u0012\u0004\u0012\u00020\u000b0(8\u0006¢\u0006\f\n\u0004\b:\u0010*\u001a\u0004\b;\u0010,¨\u0006<"}, d2 = {"Lnet/one97/paytm/nativesdk/emi/mobilenumbereligibilitycheck/viewmodel/DcEmiMobileNumberEligibilityCheckViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "applicationContext", "", SDKConstants.KEY_BANK_CODE, "txnAmount", "<init>", "(Landroid/app/Application;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/view/View;", SFConstants.VIEW, "", "checkEligibility", "(Landroid/view/View;)V", SFMiYa.CLOSE_ACTION, "", "text", "", "start", "end", "count", "onTextChanged", "(Ljava/lang/CharSequence;III)V", "Landroid/app/Application;", "Ljava/lang/String;", "Landroidx/databinding/JQAVH;", "mobileNumberOF", "Landroidx/databinding/JQAVH;", "getMobileNumberOF", "()Landroidx/databinding/JQAVH;", AddMoneyConstants.THIRD_PARTY_ERROR, "getError", "Landroidx/databinding/ObservableBoolean;", "loadingState", "Landroidx/databinding/ObservableBoolean;", "getLoadingState", "()Landroidx/databinding/ObservableBoolean;", "kotlin.jvm.PlatformType", "bankNameOF", "getBankNameOF", "Lnet/one97/paytm/nativesdk/Utils/SingleLiveEvent;", "mobileNumberEligibleLiveData", "Lnet/one97/paytm/nativesdk/Utils/SingleLiveEvent;", "getMobileNumberEligibleLiveData", "()Lnet/one97/paytm/nativesdk/Utils/SingleLiveEvent;", "mobileNumberIneligibleLiveData", "getMobileNumberIneligibleLiveData", "closeLiveData", "getCloseLiveData", "Landroidx/lifecycle/AfGFIA;", "", "_loaderLiveData", "Landroidx/lifecycle/AfGFIA;", "Landroidx/lifecycle/ZKBAd;", "loaderLiveDat", "Landroidx/lifecycle/ZKBAd;", "getLoaderLiveDat", "()Landroidx/lifecycle/ZKBAd;", "hideKeyboardEvent", "getHideKeyboardEvent", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DcEmiMobileNumberEligibilityCheckViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private final AfGFIA _loaderLiveData;
    private final Application applicationContext;
    private final String bankCode;
    private final JQAVH bankNameOF;
    private final SingleLiveEvent<Unit> closeLiveData;
    private final JQAVH error;
    private final SingleLiveEvent<Unit> hideKeyboardEvent;
    private final ZKBAd loaderLiveDat;
    private final ObservableBoolean loadingState;
    private final SingleLiveEvent<String> mobileNumberEligibleLiveData;
    private final SingleLiveEvent<String> mobileNumberIneligibleLiveData;
    private final JQAVH mobileNumberOF;
    private final String txnAmount;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DcEmiMobileNumberEligibilityCheckViewModel(Application applicationContext, String bankCode, String txnAmount) {
        super(applicationContext);
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(bankCode, "bankCode");
        Intrinsics.checkNotNullParameter(txnAmount, "txnAmount");
        this.applicationContext = applicationContext;
        this.bankCode = bankCode;
        this.txnAmount = txnAmount;
        this.mobileNumberOF = new JQAVH("");
        this.error = new JQAVH("");
        this.loadingState = new ObservableBoolean(false);
        this.bankNameOF = new JQAVH("");
        this.mobileNumberEligibleLiveData = new SingleLiveEvent<>();
        this.mobileNumberIneligibleLiveData = new SingleLiveEvent<>();
        this.closeLiveData = new SingleLiveEvent<>();
        AfGFIA afGFIA = new AfGFIA(Boolean.FALSE);
        this._loaderLiveData = afGFIA;
        this.loaderLiveDat = afGFIA;
        this.hideKeyboardEvent = new SingleLiveEvent<>();
    }

    public final void checkEligibility(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        final String str = (String) this.mobileNumberOF.get();
        if (str == null || str.length() == 0) {
            this.error.set(this.applicationContext.getString(R.string.pg_enter_valid_mobile_number));
        } else if (str.length() < 10) {
            this.error.set(this.applicationContext.getString(R.string.pg_enter_valid_mobile_number));
        } else {
            this.loadingState.set(true);
            NativeSDKRepository.INSTANCE.getInstance().checkDcEmiMobileNumberEligibility(this.bankCode, str, this.txnAmount, new NativeSDKRepository.Callback<DcEmiMobileNumberEligibilityResponse>() { // from class: net.one97.paytm.nativesdk.emi.mobilenumbereligibilitycheck.viewmodel.DcEmiMobileNumberEligibilityCheckViewModel.checkEligibility.1
                @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                public void onErrorResponse(VolleyError error, DcEmiMobileNumberEligibilityResponse errorInfo) {
                    DcEmiMobileNumberEligibilityResponse.Body body;
                    DcEmiMobileNumberEligibilityResponse.Body.ResultInfo resultInfo;
                    DcEmiMobileNumberEligibilityResponse.Body body2;
                    DcEmiMobileNumberEligibilityResponse.Body.ResultInfo resultInfo2;
                    DcEmiMobileNumberEligibilityCheckViewModel.this.getLoadingState().set(false);
                    String string = null;
                    if (!ExtensionsKt.isNotNullNotBlank((errorInfo == null || (body2 = errorInfo.getBody()) == null || (resultInfo2 = body2.getResultInfo()) == null) ? null : resultInfo2.getResultMsg())) {
                        string = DcEmiMobileNumberEligibilityCheckViewModel.this.applicationContext.getString(R.string.pg_promo_something_went_wrong);
                    } else if (errorInfo != null && (body = errorInfo.getBody()) != null && (resultInfo = body.getResultInfo()) != null) {
                        string = resultInfo.getResultMsg();
                    }
                    DcEmiMobileNumberEligibilityCheckViewModel.this.getError().set(string);
                }

                @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                public void onResponse(DcEmiMobileNumberEligibilityResponse response) {
                    DcEmiMobileNumberEligibilityResponse.Body body;
                    List<DcEmiMobileNumberEligibilityResponse.Body.EmiEligibility> emiEligibility;
                    DcEmiMobileNumberEligibilityCheckViewModel.this.getLoadingState().set(false);
                    if (response == null || (body = response.getBody()) == null || (emiEligibility = body.getEmiEligibility()) == null) {
                        return;
                    }
                    DcEmiMobileNumberEligibilityCheckViewModel dcEmiMobileNumberEligibilityCheckViewModel = DcEmiMobileNumberEligibilityCheckViewModel.this;
                    String str2 = str;
                    for (DcEmiMobileNumberEligibilityResponse.Body.EmiEligibility emiEligibility2 : emiEligibility) {
                        if (StringsKt.equals(dcEmiMobileNumberEligibilityCheckViewModel.bankCode, emiEligibility2.getChannelCode(), true)) {
                            ApiSession.getInstance().insertMobileBankCodePair(str2, dcEmiMobileNumberEligibilityCheckViewModel.bankCode, response);
                            if (Intrinsics.areEqual(emiEligibility2.getEligible(), Boolean.TRUE)) {
                                SingleLiveEvent<String> mobileNumberEligibleLiveData = dcEmiMobileNumberEligibilityCheckViewModel.getMobileNumberEligibleLiveData();
                                Intrinsics.checkNotNull(str2);
                                mobileNumberEligibleLiveData.setValue(str2);
                            } else {
                                dcEmiMobileNumberEligibilityCheckViewModel.getError().set(ExtensionsKt.isNotNullNotBlank(emiEligibility2.getMessage()) ? emiEligibility2.getMessage() : dcEmiMobileNumberEligibilityCheckViewModel.applicationContext.getString(R.string.pg_promo_something_went_wrong));
                            }
                        }
                    }
                }
            });
        }
    }

    public final void close(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.closeLiveData.setValue(Unit.INSTANCE);
    }

    public final JQAVH getBankNameOF() {
        return this.bankNameOF;
    }

    public final SingleLiveEvent<Unit> getCloseLiveData() {
        return this.closeLiveData;
    }

    public final JQAVH getError() {
        return this.error;
    }

    public final SingleLiveEvent<Unit> getHideKeyboardEvent() {
        return this.hideKeyboardEvent;
    }

    public final ZKBAd getLoaderLiveDat() {
        return this.loaderLiveDat;
    }

    public final ObservableBoolean getLoadingState() {
        return this.loadingState;
    }

    public final SingleLiveEvent<String> getMobileNumberEligibleLiveData() {
        return this.mobileNumberEligibleLiveData;
    }

    public final SingleLiveEvent<String> getMobileNumberIneligibleLiveData() {
        return this.mobileNumberIneligibleLiveData;
    }

    public final JQAVH getMobileNumberOF() {
        return this.mobileNumberOF;
    }

    public final void onTextChanged(CharSequence text, int start, int end, int count) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (ExtensionsKt.isNotNullNotBlank((String) this.error.get())) {
            this.error.set(null);
        }
        if (text.length() == 10) {
            this.hideKeyboardEvent.setValue(Unit.INSTANCE);
        }
    }
}
