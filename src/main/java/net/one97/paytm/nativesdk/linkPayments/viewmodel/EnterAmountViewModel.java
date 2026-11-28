package net.one97.paytm.nativesdk.linkPayments.viewmodel;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.AndroidViewModel;
import com.android.volley.VolleyError;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.linkPayments.models.GenerateTxnTokenResponse;
import net.one97.paytm.nativesdk.linkPayments.models.LinkInfoResponse;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\fR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR*\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R*\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017¨\u0006\u001c"}, d2 = {"Lnet/one97/paytm/nativesdk/linkPayments/viewmodel/EnterAmountViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "context", "Lnet/one97/paytm/nativesdk/paymethods/datasource/NativeSDKRepository;", "repository", "<init>", "(Landroid/app/Application;Lnet/one97/paytm/nativesdk/paymethods/datasource/NativeSDKRepository;)V", "", "generateTxnToken", "()V", "callGetInfo", "Lnet/one97/paytm/nativesdk/paymethods/datasource/NativeSDKRepository;", "Landroid/content/Context;", "mContext", "Landroid/content/Context;", "Landroidx/lifecycle/AfGFIA;", "Lnet/one97/paytm/nativesdk/linkPayments/models/LinkInfoResponse;", "linkInfoResponse", "Landroidx/lifecycle/AfGFIA;", "getLinkInfoResponse", "()Landroidx/lifecycle/AfGFIA;", "setLinkInfoResponse", "(Landroidx/lifecycle/AfGFIA;)V", "Lnet/one97/paytm/nativesdk/linkPayments/models/GenerateTxnTokenResponse;", "generateTxnTokenResponse", "getGenerateTxnTokenResponse", "setGenerateTxnTokenResponse", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EnterAmountViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private AfGFIA generateTxnTokenResponse;
    private AfGFIA linkInfoResponse;
    private Context mContext;
    private final NativeSDKRepository repository;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterAmountViewModel(Application context, NativeSDKRepository repository) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.repository = repository;
        this.linkInfoResponse = new AfGFIA();
        this.generateTxnTokenResponse = new AfGFIA();
        this.mContext = context;
    }

    public final void callGetInfo() {
        this.repository.getLinkInfo("", new NativeSDKRepository.Callback<LinkInfoResponse>() { // from class: net.one97.paytm.nativesdk.linkPayments.viewmodel.EnterAmountViewModel.callGetInfo.1
            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onErrorResponse(VolleyError error, LinkInfoResponse errorInfo) {
                AfGFIA linkInfoResponse = EnterAmountViewModel.this.getLinkInfoResponse();
                if (linkInfoResponse != null) {
                    linkInfoResponse.setValue(errorInfo);
                }
            }

            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onResponse(LinkInfoResponse response) {
                AfGFIA linkInfoResponse;
                if (response == null || (linkInfoResponse = EnterAmountViewModel.this.getLinkInfoResponse()) == null) {
                    return;
                }
                linkInfoResponse.setValue(response);
            }
        });
    }

    public final void generateTxnToken() {
        this.repository.generateTxnToken(new NativeSDKRepository.Callback<GenerateTxnTokenResponse>() { // from class: net.one97.paytm.nativesdk.linkPayments.viewmodel.EnterAmountViewModel.generateTxnToken.1
            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onErrorResponse(VolleyError error, GenerateTxnTokenResponse errorInfo) {
                AfGFIA generateTxnTokenResponse = EnterAmountViewModel.this.getGenerateTxnTokenResponse();
                if (generateTxnTokenResponse != null) {
                    generateTxnTokenResponse.setValue(errorInfo);
                }
            }

            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onResponse(GenerateTxnTokenResponse response) {
                AfGFIA generateTxnTokenResponse;
                if (response == null || response.body == null || (generateTxnTokenResponse = EnterAmountViewModel.this.getGenerateTxnTokenResponse()) == null) {
                    return;
                }
                generateTxnTokenResponse.setValue(response);
            }
        });
    }

    public final AfGFIA getGenerateTxnTokenResponse() {
        return this.generateTxnTokenResponse;
    }

    public final AfGFIA getLinkInfoResponse() {
        return this.linkInfoResponse;
    }

    public final void setGenerateTxnTokenResponse(AfGFIA afGFIA) {
        this.generateTxnTokenResponse = afGFIA;
    }

    public final void setLinkInfoResponse(AfGFIA afGFIA) {
        this.linkInfoResponse = afGFIA;
    }
}
