package net.one97.paytm.nativesdk.transactionsummary;

import android.app.Application;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.AndroidViewModel;
import com.android.volley.VolleyError;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;
import net.one97.paytm.nativesdk.transactionsummary.model.Body;
import net.one97.paytm.nativesdk.transactionsummary.model.TxnSummaryResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\rR*\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R*\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0011\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0015R*\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0011\u001a\u0004\b\u001b\u0010\u0013\"\u0004\b\u001c\u0010\u0015R\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lnet/one97/paytm/nativesdk/transactionsummary/TxnSummaryVM;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "context", "Lnet/one97/paytm/nativesdk/paymethods/datasource/NativeSDKRepository;", "repository", "<init>", "(Landroid/app/Application;Lnet/one97/paytm/nativesdk/paymethods/datasource/NativeSDKRepository;)V", "", "retry", "()V", "checkStatus", "Landroid/app/Application;", "Lnet/one97/paytm/nativesdk/paymethods/datasource/NativeSDKRepository;", "Landroidx/lifecycle/AfGFIA;", "Lnet/one97/paytm/nativesdk/transactionsummary/model/TxnSummaryResponse;", "responseTxnSummary", "Landroidx/lifecycle/AfGFIA;", "getResponseTxnSummary", "()Landroidx/lifecycle/AfGFIA;", "setResponseTxnSummary", "(Landroidx/lifecycle/AfGFIA;)V", "", "loaderVisibilty", "getLoaderVisibilty", "setLoaderVisibilty", "hasErrorOccured", "getHasErrorOccured", "setHasErrorOccured", "", "retTryCount", "I", "getRetTryCount", "()I", "setRetTryCount", "(I)V", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TxnSummaryVM extends AndroidViewModel {
    public static final int $stable = 8;
    private final Application context;
    private AfGFIA hasErrorOccured;
    private AfGFIA loaderVisibilty;
    private final NativeSDKRepository repository;
    private AfGFIA responseTxnSummary;
    private int retTryCount;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TxnSummaryVM(Application context, NativeSDKRepository repository) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.context = context;
        this.repository = repository;
        this.loaderVisibilty = new AfGFIA();
        this.hasErrorOccured = new AfGFIA();
        this.responseTxnSummary = new AfGFIA();
        checkStatus();
    }

    private final void checkStatus() {
        AfGFIA afGFIA = this.loaderVisibilty;
        if (afGFIA != null) {
            afGFIA.postValue(Boolean.TRUE);
        }
        this.repository.checkSubsPaymentStatus(new NativeSDKRepository.Callback<TxnSummaryResponse>() { // from class: net.one97.paytm.nativesdk.transactionsummary.TxnSummaryVM.checkStatus.1
            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onErrorResponse(VolleyError error, TxnSummaryResponse errorInfo) {
                AfGFIA hasErrorOccured = TxnSummaryVM.this.getHasErrorOccured();
                if (hasErrorOccured != null) {
                    hasErrorOccured.postValue(Boolean.TRUE);
                }
                AfGFIA responseTxnSummary = TxnSummaryVM.this.getResponseTxnSummary();
                if (responseTxnSummary != null) {
                    responseTxnSummary.postValue(errorInfo);
                }
                AfGFIA loaderVisibilty = TxnSummaryVM.this.getLoaderVisibilty();
                if (loaderVisibilty != null) {
                    loaderVisibilty.postValue(Boolean.FALSE);
                }
            }

            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onResponse(TxnSummaryResponse response) {
                Body body;
                if (response != null && (body = response.getBody()) != null && body.getResultInfo() != null) {
                    TxnSummaryVM txnSummaryVM = TxnSummaryVM.this;
                    if (Intrinsics.areEqual(response.getBody().getResultInfo().getStatus(), "SUCCESS")) {
                        AfGFIA responseTxnSummary = txnSummaryVM.getResponseTxnSummary();
                        if (responseTxnSummary != null) {
                            responseTxnSummary.postValue(response);
                        }
                    } else {
                        txnSummaryVM.retry();
                    }
                }
                AfGFIA loaderVisibilty = TxnSummaryVM.this.getLoaderVisibilty();
                if (loaderVisibilty != null) {
                    loaderVisibilty.postValue(Boolean.FALSE);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void retry() {
        int i10 = this.retTryCount;
        if (i10 < 3) {
            this.retTryCount = i10 + 1;
            checkStatus();
            return;
        }
        this.retTryCount = 0;
        AfGFIA afGFIA = this.hasErrorOccured;
        if (afGFIA != null) {
            afGFIA.postValue(Boolean.TRUE);
        }
    }

    public final AfGFIA getHasErrorOccured() {
        return this.hasErrorOccured;
    }

    public final AfGFIA getLoaderVisibilty() {
        return this.loaderVisibilty;
    }

    public final AfGFIA getResponseTxnSummary() {
        return this.responseTxnSummary;
    }

    public final int getRetTryCount() {
        return this.retTryCount;
    }

    public final void setHasErrorOccured(AfGFIA afGFIA) {
        this.hasErrorOccured = afGFIA;
    }

    public final void setLoaderVisibilty(AfGFIA afGFIA) {
        this.loaderVisibilty = afGFIA;
    }

    public final void setResponseTxnSummary(AfGFIA afGFIA) {
        this.responseTxnSummary = afGFIA;
    }

    public final void setRetTryCount(int i10) {
        this.retTryCount = i10;
    }
}
