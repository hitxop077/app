package net.one97.paytm.nativesdk.linkPayments;

import android.app.Application;
import android.content.Intent;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.AndroidViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.Utils.SingleLiveEvent;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;
import net.one97.paytm.nativesdk.linkPayments.models.P2MPostPaymentDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\bJ\u001b\u0010\u000f\u001a\u00020\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0015\u0010\bR\"\u0010\u0017\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 \"\u0004\b!\u0010\"R\"\u0010#\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001f\u001a\u0004\b#\u0010 \"\u0004\b$\u0010\"R\"\u0010%\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001f\u001a\u0004\b&\u0010 \"\u0004\b'\u0010\"R*\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R*\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010+\u001a\u0004\b0\u0010-\"\u0004\b1\u0010/R*\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010+\u001a\u0004\b2\u0010-\"\u0004\b3\u0010/R*\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001040(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010+\u001a\u0004\b5\u0010-\"\u0004\b6\u0010/R*\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010+\u001a\u0004\b8\u0010-\"\u0004\b9\u0010/R(\u0010<\u001a\b\u0012\u0004\u0012\u00020;0:8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010A¨\u0006B"}, d2 = {"Lnet/one97/paytm/nativesdk/linkPayments/LinkPostViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "context", "<init>", "(Landroid/app/Application;)V", "", "handleBackPressCase", "()V", "postTxnStatus", "onTxnProcessing", "onTxnSuccess", "onTxnFailed", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "response", "initTxnDataFromApiResponse", "(Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;)V", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "initData", "(Landroid/content/Intent;)V", "onCleared", "Lnet/one97/paytm/nativesdk/linkPayments/models/P2MPostPaymentDataModel;", "model", "Lnet/one97/paytm/nativesdk/linkPayments/models/P2MPostPaymentDataModel;", "getModel", "()Lnet/one97/paytm/nativesdk/linkPayments/models/P2MPostPaymentDataModel;", "setModel", "(Lnet/one97/paytm/nativesdk/linkPayments/models/P2MPostPaymentDataModel;)V", "", "isTimelineExpanded", "Z", "()Z", "setTimelineExpanded", "(Z)V", "isCbViewExpandable", "setCbViewExpandable", "shouldPlaySound", "getShouldPlaySound", "setShouldPlaySound", "Lnet/one97/paytm/nativesdk/Utils/SingleLiveEvent;", "Ljava/lang/Void;", "playSuccess", "Lnet/one97/paytm/nativesdk/Utils/SingleLiveEvent;", "getPlaySuccess", "()Lnet/one97/paytm/nativesdk/Utils/SingleLiveEvent;", "setPlaySuccess", "(Lnet/one97/paytm/nativesdk/Utils/SingleLiveEvent;)V", "getOnTxnSuccess", "setOnTxnSuccess", "getOnTxnFailed", "setOnTxnFailed", "", "getOnTxnProcessing", "setOnTxnProcessing", "onTxnPending", "getOnTxnPending", "setOnTxnPending", "Landroidx/lifecycle/AfGFIA;", "", "instrumentBalance", "Landroidx/lifecycle/AfGFIA;", "getInstrumentBalance", "()Landroidx/lifecycle/AfGFIA;", "setInstrumentBalance", "(Landroidx/lifecycle/AfGFIA;)V", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LinkPostViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private AfGFIA instrumentBalance;
    private boolean isCbViewExpandable;
    private boolean isTimelineExpanded;
    private P2MPostPaymentDataModel model;
    private SingleLiveEvent<Void> onTxnFailed;
    private SingleLiveEvent<Void> onTxnPending;
    private SingleLiveEvent<Integer> onTxnProcessing;
    private SingleLiveEvent<Void> onTxnSuccess;
    private SingleLiveEvent<Void> playSuccess;
    private boolean shouldPlaySound;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkPostViewModel(Application context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.model = new P2MPostPaymentDataModel(null, null, null, null, null, null, null, null, null, null, false, null, false, false, null, null, false, null, null, false, false, false, null, null, false, null, false, null, null, null, false, 0.0d, null, false, null, false, false, false, null, null, null, null, false, null, null, null, null, false, -1, 65535, null);
        this.shouldPlaySound = true;
        this.playSuccess = new SingleLiveEvent<>();
        this.onTxnSuccess = new SingleLiveEvent<>();
        this.onTxnFailed = new SingleLiveEvent<>();
        this.onTxnProcessing = new SingleLiveEvent<>();
        this.onTxnPending = new SingleLiveEvent<>();
        this.instrumentBalance = new AfGFIA();
    }

    private final void handleBackPressCase() {
        if (this.model.isBackPressOfflinePG()) {
            onTxnProcessing();
        }
    }

    private final void initTxnDataFromApiResponse(BaseDataModel response) {
        P2MPostTransactionDataMapper.INSTANCE.parseData(response, this.model);
    }

    public static /* synthetic */ void initTxnDataFromApiResponse$default(LinkPostViewModel linkPostViewModel, BaseDataModel baseDataModel, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            baseDataModel = linkPostViewModel.model.getResponse();
        }
        linkPostViewModel.initTxnDataFromApiResponse(baseDataModel);
    }

    private final void onTxnFailed() {
        this.onTxnFailed.call();
    }

    private final void onTxnProcessing() {
        this.onTxnProcessing.call(1);
    }

    private final void onTxnSuccess() {
        this.onTxnSuccess.call();
        this.playSuccess.call();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
    
        if (r0.equals("TXN_FAILURE") == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        if (r0.equals("TXN_SUCCESS") == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002e, code lost:
    
        if (r0.equals("PROCESSING") == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0037, code lost:
    
        if (r0.equals("PENDING") == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0040, code lost:
    
        if (r0.equals("FAIL") == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0049, code lost:
    
        if (r0.equals("FAILURE") == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x004c, code lost:
    
        onTxnFailed();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0056, code lost:
    
        if (r0.equals("SUCCESS") == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0059, code lost:
    
        onTxnSuccess();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0063, code lost:
    
        if (r0.equals(com.paytm.android.chat.bean.jsonbean.TxNotifyData.PAYMENT_STATUS_TXN_PENDING) == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0069, code lost:
    
        onTxnProcessing();
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void postTxnStatus() {
        /*
            r2 = this;
            net.one97.paytm.nativesdk.linkPayments.models.P2MPostPaymentDataModel r0 = r2.model
            net.one97.paytm.nativesdk.linkPayments.models.P2MTxnInfo r0 = r0.getTxnInfo()
            if (r0 == 0) goto L6c
            java.lang.String r0 = r0.getTxnStatus()
            if (r0 == 0) goto L6c
            int r1 = r0.hashCode()
            switch(r1) {
                case -1882253182: goto L5d;
                case -1149187101: goto L50;
                case -368591510: goto L43;
                case 2150174: goto L3a;
                case 35394935: goto L31;
                case 907287315: goto L28;
                case 1228132078: goto L1f;
                case 2008727669: goto L16;
                default: goto L15;
            }
        L15:
            goto L65
        L16:
            java.lang.String r1 = "TXN_FAILURE"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L4c
            goto L65
        L1f:
            java.lang.String r1 = "TXN_SUCCESS"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L59
            goto L65
        L28:
            java.lang.String r1 = "PROCESSING"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L69
            goto L65
        L31:
            java.lang.String r1 = "PENDING"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L69
            goto L65
        L3a:
            java.lang.String r1 = "FAIL"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L4c
            goto L65
        L43:
            java.lang.String r1 = "FAILURE"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L4c
            goto L65
        L4c:
            r2.onTxnFailed()
            return
        L50:
            java.lang.String r1 = "SUCCESS"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L59
            goto L65
        L59:
            r2.onTxnSuccess()
            return
        L5d:
            java.lang.String r1 = "TXN_PENDING"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L69
        L65:
            r2.onTxnFailed()
            return
        L69:
            r2.onTxnProcessing()
        L6c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.nativesdk.linkPayments.LinkPostViewModel.postTxnStatus():void");
    }

    public final AfGFIA getInstrumentBalance() {
        return this.instrumentBalance;
    }

    public final P2MPostPaymentDataModel getModel() {
        return this.model;
    }

    public final SingleLiveEvent<Void> getOnTxnFailed() {
        return this.onTxnFailed;
    }

    public final SingleLiveEvent<Void> getOnTxnPending() {
        return this.onTxnPending;
    }

    public final SingleLiveEvent<Integer> getOnTxnProcessing() {
        return this.onTxnProcessing;
    }

    public final SingleLiveEvent<Void> getOnTxnSuccess() {
        return this.onTxnSuccess;
    }

    public final SingleLiveEvent<Void> getPlaySuccess() {
        return this.playSuccess;
    }

    public final boolean getShouldPlaySound() {
        return this.shouldPlaySound;
    }

    public final void initData(Intent intent) {
        P2MPostTransactionDataMapper.INSTANCE.parseData(intent, this.model);
        handleBackPressCase();
        initTxnDataFromApiResponse$default(this, null, 1, null);
        postTxnStatus();
    }

    /* JADX INFO: renamed from: isCbViewExpandable, reason: from getter */
    public final boolean getIsCbViewExpandable() {
        return this.isCbViewExpandable;
    }

    /* JADX INFO: renamed from: isTimelineExpanded, reason: from getter */
    public final boolean getIsTimelineExpanded() {
        return this.isTimelineExpanded;
    }

    @Override // androidx.lifecycle.Q5YIo
    public void onCleared() {
        super.onCleared();
    }

    public final void setCbViewExpandable(boolean z10) {
        this.isCbViewExpandable = z10;
    }

    public final void setInstrumentBalance(AfGFIA afGFIA) {
        Intrinsics.checkNotNullParameter(afGFIA, "<set-?>");
        this.instrumentBalance = afGFIA;
    }

    public final void setModel(P2MPostPaymentDataModel p2MPostPaymentDataModel) {
        Intrinsics.checkNotNullParameter(p2MPostPaymentDataModel, "<set-?>");
        this.model = p2MPostPaymentDataModel;
    }

    public final void setOnTxnFailed(SingleLiveEvent<Void> singleLiveEvent) {
        Intrinsics.checkNotNullParameter(singleLiveEvent, "<set-?>");
        this.onTxnFailed = singleLiveEvent;
    }

    public final void setOnTxnPending(SingleLiveEvent<Void> singleLiveEvent) {
        Intrinsics.checkNotNullParameter(singleLiveEvent, "<set-?>");
        this.onTxnPending = singleLiveEvent;
    }

    public final void setOnTxnProcessing(SingleLiveEvent<Integer> singleLiveEvent) {
        Intrinsics.checkNotNullParameter(singleLiveEvent, "<set-?>");
        this.onTxnProcessing = singleLiveEvent;
    }

    public final void setOnTxnSuccess(SingleLiveEvent<Void> singleLiveEvent) {
        Intrinsics.checkNotNullParameter(singleLiveEvent, "<set-?>");
        this.onTxnSuccess = singleLiveEvent;
    }

    public final void setPlaySuccess(SingleLiveEvent<Void> singleLiveEvent) {
        Intrinsics.checkNotNullParameter(singleLiveEvent, "<set-?>");
        this.playSuccess = singleLiveEvent;
    }

    public final void setShouldPlaySound(boolean z10) {
        this.shouldPlaySound = z10;
    }

    public final void setTimelineExpanded(boolean z10) {
        this.isTimelineExpanded = z10;
    }
}
