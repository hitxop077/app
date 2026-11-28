package net.one97.paytm.nativesdk.transcation.viewmodel;

import android.app.Application;
import androidx.lifecycle.AfGFIA;
import com.android.volley.VolleyError;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;
import net.one97.paytm.nativesdk.paymethods.model.processtransaction.BankForm;
import net.one97.paytm.nativesdk.paymethods.model.processtransaction.BankFormItem;
import net.one97.paytm.nativesdk.paymethods.model.processtransaction.Body;
import net.one97.paytm.nativesdk.paymethods.model.processtransaction.ProcessTransactionInfo;
import net.one97.paytm.nativesdk.transcation.listners.NativePlusActionListener;
import net.one97.paytm.nativesdk.transcation.model.OtpApiResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ'\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017RB\u0010\u001b\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u00190\u0018j\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u0019`\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R,\u0010#\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\"\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R,\u0010)\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\"\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010$\u001a\u0004\b*\u0010&\"\u0004\b+\u0010(R,\u0010,\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\"\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010$\u001a\u0004\b-\u0010&\"\u0004\b.\u0010(¨\u0006/"}, d2 = {"Lnet/one97/paytm/nativesdk/transcation/viewmodel/NativePlusPayViewModel;", "Lnet/one97/paytm/nativesdk/transcation/listners/NativePlusActionListener;", "Landroid/app/Application;", "applicationContext", "Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/ProcessTransactionInfo;", "mProcessTransactionInfo", "Lnet/one97/paytm/nativesdk/paymethods/datasource/NativeSDKRepository;", "mRepository", "<init>", "(Landroid/app/Application;Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/ProcessTransactionInfo;Lnet/one97/paytm/nativesdk/paymethods/datasource/NativeSDKRepository;)V", "", "initDirectFormItemMap", "()V", "resendOtp", "", "otp", "autoRead", "autoSubmit", "paySecurely", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "cancelTransaction", "Landroid/app/Application;", "Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/ProcessTransactionInfo;", "Lnet/one97/paytm/nativesdk/paymethods/datasource/NativeSDKRepository;", "Ljava/util/HashMap;", "Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/BankFormItem;", "Lkotlin/collections/HashMap;", "directFormItemMap", "Ljava/util/HashMap;", "getDirectFormItemMap", "()Ljava/util/HashMap;", "setDirectFormItemMap", "(Ljava/util/HashMap;)V", "Landroidx/lifecycle/AfGFIA;", "Lnet/one97/paytm/nativesdk/transcation/model/OtpApiResponse;", "otpSubmitResponse", "Landroidx/lifecycle/AfGFIA;", "getOtpSubmitResponse", "()Landroidx/lifecycle/AfGFIA;", "setOtpSubmitResponse", "(Landroidx/lifecycle/AfGFIA;)V", "otpResendResponse", "getOtpResendResponse", "setOtpResendResponse", "otpCancelResponse", "getOtpCancelResponse", "setOtpCancelResponse", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NativePlusPayViewModel implements NativePlusActionListener {
    public static final int $stable = 8;
    private final Application applicationContext;
    private HashMap<String, BankFormItem> directFormItemMap;
    private final ProcessTransactionInfo mProcessTransactionInfo;
    private final NativeSDKRepository mRepository;
    private AfGFIA otpCancelResponse;
    private AfGFIA otpResendResponse;
    private AfGFIA otpSubmitResponse;

    public NativePlusPayViewModel(Application applicationContext, ProcessTransactionInfo processTransactionInfo, NativeSDKRepository nativeSDKRepository) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        this.applicationContext = applicationContext;
        this.mProcessTransactionInfo = processTransactionInfo;
        this.mRepository = nativeSDKRepository;
        this.directFormItemMap = new HashMap<>();
        this.otpSubmitResponse = new AfGFIA();
        this.otpResendResponse = new AfGFIA();
        this.otpCancelResponse = new AfGFIA();
        initDirectFormItemMap();
    }

    private final void initDirectFormItemMap() {
        Body body;
        BankForm bankForm;
        ArrayList<BankFormItem> directForms;
        ProcessTransactionInfo processTransactionInfo = this.mProcessTransactionInfo;
        if (processTransactionInfo == null || (body = processTransactionInfo.getBody()) == null || (bankForm = body.getBankForm()) == null || (directForms = bankForm.getDirectForms()) == null) {
            return;
        }
        Iterator<BankFormItem> it2 = directForms.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            BankFormItem next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            BankFormItem bankFormItem = next;
            this.directFormItemMap.put(bankFormItem.getType(), bankFormItem);
        }
    }

    @Override // net.one97.paytm.nativesdk.transcation.listners.NativePlusActionListener
    public void cancelTransaction() {
        NativeSDKRepository nativeSDKRepository = this.mRepository;
        if (nativeSDKRepository != null) {
            nativeSDKRepository.makeOtpCancelRequest(this.directFormItemMap.get(DirectFormItemType.CANCEL), new NativeSDKRepository.Callback<OtpApiResponse>() { // from class: net.one97.paytm.nativesdk.transcation.viewmodel.NativePlusPayViewModel.cancelTransaction.1
                @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                public void onErrorResponse(VolleyError error, OtpApiResponse errorInfo) {
                    AfGFIA otpCancelResponse = NativePlusPayViewModel.this.getOtpCancelResponse();
                    if (otpCancelResponse != null) {
                        otpCancelResponse.postValue(errorInfo);
                    }
                }

                @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                public void onResponse(OtpApiResponse response) {
                    AfGFIA otpCancelResponse = NativePlusPayViewModel.this.getOtpCancelResponse();
                    if (otpCancelResponse != null) {
                        otpCancelResponse.postValue(response);
                    }
                }
            });
        }
    }

    public final HashMap<String, BankFormItem> getDirectFormItemMap() {
        return this.directFormItemMap;
    }

    public final AfGFIA getOtpCancelResponse() {
        return this.otpCancelResponse;
    }

    public final AfGFIA getOtpResendResponse() {
        return this.otpResendResponse;
    }

    public final AfGFIA getOtpSubmitResponse() {
        return this.otpSubmitResponse;
    }

    @Override // net.one97.paytm.nativesdk.transcation.listners.NativePlusActionListener
    public void paySecurely(String otp, String autoRead, String autoSubmit) {
        Intrinsics.checkNotNullParameter(otp, "otp");
        Intrinsics.checkNotNullParameter(autoRead, "autoRead");
        Intrinsics.checkNotNullParameter(autoSubmit, "autoSubmit");
        NativeSDKRepository nativeSDKRepository = this.mRepository;
        if (nativeSDKRepository != null) {
            nativeSDKRepository.makeOtpSubmitRequest(otp, autoRead, autoSubmit, this.directFormItemMap.get(DirectFormItemType.SUBMIT), new NativeSDKRepository.Callback<OtpApiResponse>() { // from class: net.one97.paytm.nativesdk.transcation.viewmodel.NativePlusPayViewModel.paySecurely.1
                @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                public void onErrorResponse(VolleyError error, OtpApiResponse errorInfo) {
                    AfGFIA otpSubmitResponse = NativePlusPayViewModel.this.getOtpSubmitResponse();
                    if (otpSubmitResponse != null) {
                        otpSubmitResponse.postValue(errorInfo);
                    }
                }

                @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                public void onResponse(OtpApiResponse response) {
                    AfGFIA otpSubmitResponse = NativePlusPayViewModel.this.getOtpSubmitResponse();
                    if (otpSubmitResponse != null) {
                        otpSubmitResponse.postValue(response);
                    }
                }
            });
        }
    }

    @Override // net.one97.paytm.nativesdk.transcation.listners.NativePlusActionListener
    public void resendOtp() {
        NativeSDKRepository nativeSDKRepository = this.mRepository;
        if (nativeSDKRepository != null) {
            nativeSDKRepository.makeOtpResendRequest(this.directFormItemMap.get(DirectFormItemType.RESEND), new NativeSDKRepository.Callback<OtpApiResponse>() { // from class: net.one97.paytm.nativesdk.transcation.viewmodel.NativePlusPayViewModel.resendOtp.1
                @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                public void onErrorResponse(VolleyError error, OtpApiResponse errorInfo) {
                    AfGFIA otpResendResponse = NativePlusPayViewModel.this.getOtpResendResponse();
                    if (otpResendResponse != null) {
                        otpResendResponse.postValue(errorInfo);
                    }
                }

                @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                public void onResponse(OtpApiResponse response) {
                    AfGFIA otpResendResponse = NativePlusPayViewModel.this.getOtpResendResponse();
                    if (otpResendResponse != null) {
                        otpResendResponse.postValue(response);
                    }
                }
            });
        }
    }

    public final void setDirectFormItemMap(HashMap<String, BankFormItem> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.directFormItemMap = map;
    }

    public final void setOtpCancelResponse(AfGFIA afGFIA) {
        this.otpCancelResponse = afGFIA;
    }

    public final void setOtpResendResponse(AfGFIA afGFIA) {
        this.otpResendResponse = afGFIA;
    }

    public final void setOtpSubmitResponse(AfGFIA afGFIA) {
        this.otpSubmitResponse = afGFIA;
    }
}
