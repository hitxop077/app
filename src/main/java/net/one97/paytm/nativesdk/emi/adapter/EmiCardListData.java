package net.one97.paytm.nativesdk.emi.adapter;

import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.DataTraceBuffer;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.PaymentIntent;
import net.one97.paytm.nativesdk.common.model.SavedInstruments;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.nativesdk.emi.EmiDetailsModel;
import net.one97.paytm.nativesdk.emiSubvention.EMIConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b1\b\u0087\b\u0018\u00002\u00020\u0001B\u009d\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0010\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\u001c\b\u0002\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011j\n\u0012\u0004\u0012\u00020\u0012\u0018\u0001`\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\b\u00103\u001a\u00020\u000eH\u0016J\u0013\u00104\u001a\u00020\u00072\b\u00105\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\t\u00106\u001a\u00020\u0001HÆ\u0003J\u0011\u00107\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003J\t\u00108\u001a\u00020\u0007HÆ\u0003J\t\u00109\u001a\u00020\u0007HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010;\u001a\u00020\u0007HÆ\u0003J\t\u0010<\u001a\u00020\u0007HÆ\u0003J\t\u0010=\u001a\u00020\u000eHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\nHÆ\u0003J\u001d\u0010?\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011j\n\u0012\u0004\u0012\u00020\u0012\u0018\u0001`\u0013HÆ\u0003J\t\u0010@\u001a\u00020\u0007HÆ\u0003J\t\u0010A\u001a\u00020\u0007HÆ\u0003J¡\u0001\u0010B\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0010\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n2\u001c\b\u0002\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011j\n\u0012\u0004\u0012\u00020\u0012\u0018\u0001`\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00072\b\b\u0002\u0010\u0015\u001a\u00020\u0007HÆ\u0001J\t\u0010C\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u001a\u0010\u000b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u001d\"\u0004\b!\u0010\"R\u001a\u0010\f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u001d\"\u0004\b#\u0010\"R\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010 \"\u0004\b)\u0010*R.\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011j\n\u0012\u0004\u0012\u00020\u0012\u0018\u0001`\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001a\u0010\u0014\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u001d\"\u0004\b0\u0010\"R\u001a\u0010\u0015\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u001d\"\u0004\b2\u0010\"¨\u0006D"}, d2 = {"Lnet/one97/paytm/nativesdk/emi/adapter/EmiCardListData;", "", BaseViewModel.PaymentType.CARD, "emiDetailsList", "", "Lnet/one97/paytm/nativesdk/emi/EmiDetailsModel;", "hasError", "", "retryAvailable", "errorMessage", "", "isExpanded", "isPlanListRendered", "selectedPlanPosition", "", "subventionTenureResponse", EMIConstants.PAYMENT_INTENT, "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/common/model/PaymentIntent;", "Lkotlin/collections/ArrayList;", DataTraceBuffer.STATUS_LOADING, "proceedButtonDisabled", "<init>", "(Ljava/lang/Object;Ljava/util/List;ZZLjava/lang/String;ZZILjava/lang/String;Ljava/util/ArrayList;ZZ)V", "getCard", "()Ljava/lang/Object;", "getEmiDetailsList", "()Ljava/util/List;", "getHasError", "()Z", "getRetryAvailable", "getErrorMessage", "()Ljava/lang/String;", "setExpanded", "(Z)V", "setPlanListRendered", "getSelectedPlanPosition", "()I", "setSelectedPlanPosition", "(I)V", "getSubventionTenureResponse", "setSubventionTenureResponse", "(Ljava/lang/String;)V", "getPaymentIntent", "()Ljava/util/ArrayList;", "setPaymentIntent", "(Ljava/util/ArrayList;)V", "getLoading", "setLoading", "getProceedButtonDisabled", "setProceedButtonDisabled", "hashCode", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class EmiCardListData {
    public static final int $stable = 8;
    private final Object card;
    private final List<EmiDetailsModel> emiDetailsList;
    private final String errorMessage;
    private final boolean hasError;
    private boolean isExpanded;
    private boolean isPlanListRendered;
    private boolean loading;
    private ArrayList<PaymentIntent> paymentIntent;
    private boolean proceedButtonDisabled;
    private final boolean retryAvailable;
    private int selectedPlanPosition;
    private String subventionTenureResponse;

    public EmiCardListData(Object card, List<EmiDetailsModel> list, boolean z10, boolean z11, String str, boolean z12, boolean z13, int i10, String str2, ArrayList<PaymentIntent> arrayList, boolean z14, boolean z15) {
        Intrinsics.checkNotNullParameter(card, "card");
        this.card = card;
        this.emiDetailsList = list;
        this.hasError = z10;
        this.retryAvailable = z11;
        this.errorMessage = str;
        this.isExpanded = z12;
        this.isPlanListRendered = z13;
        this.selectedPlanPosition = i10;
        this.subventionTenureResponse = str2;
        this.paymentIntent = arrayList;
        this.loading = z14;
        this.proceedButtonDisabled = z15;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EmiCardListData copy$default(EmiCardListData emiCardListData, Object obj, List list, boolean z10, boolean z11, String str, boolean z12, boolean z13, int i10, String str2, ArrayList arrayList, boolean z14, boolean z15, int i11, Object obj2) {
        if ((i11 & 1) != 0) {
            obj = emiCardListData.card;
        }
        if ((i11 & 2) != 0) {
            list = emiCardListData.emiDetailsList;
        }
        if ((i11 & 4) != 0) {
            z10 = emiCardListData.hasError;
        }
        if ((i11 & 8) != 0) {
            z11 = emiCardListData.retryAvailable;
        }
        if ((i11 & 16) != 0) {
            str = emiCardListData.errorMessage;
        }
        if ((i11 & 32) != 0) {
            z12 = emiCardListData.isExpanded;
        }
        if ((i11 & 64) != 0) {
            z13 = emiCardListData.isPlanListRendered;
        }
        if ((i11 & 128) != 0) {
            i10 = emiCardListData.selectedPlanPosition;
        }
        if ((i11 & 256) != 0) {
            str2 = emiCardListData.subventionTenureResponse;
        }
        if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            arrayList = emiCardListData.paymentIntent;
        }
        if ((i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            z14 = emiCardListData.loading;
        }
        if ((i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
            z15 = emiCardListData.proceedButtonDisabled;
        }
        boolean z16 = z14;
        boolean z17 = z15;
        String str3 = str2;
        ArrayList arrayList2 = arrayList;
        boolean z18 = z13;
        int i12 = i10;
        String str4 = str;
        boolean z19 = z12;
        return emiCardListData.copy(obj, list, z10, z11, str4, z19, z18, i12, str3, arrayList2, z16, z17);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Object getCard() {
        return this.card;
    }

    public final ArrayList<PaymentIntent> component10() {
        return this.paymentIntent;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getLoading() {
        return this.loading;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getProceedButtonDisabled() {
        return this.proceedButtonDisabled;
    }

    public final List<EmiDetailsModel> component2() {
        return this.emiDetailsList;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getHasError() {
        return this.hasError;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getRetryAvailable() {
        return this.retryAvailable;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsExpanded() {
        return this.isExpanded;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsPlanListRendered() {
        return this.isPlanListRendered;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getSelectedPlanPosition() {
        return this.selectedPlanPosition;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSubventionTenureResponse() {
        return this.subventionTenureResponse;
    }

    public final EmiCardListData copy(Object card, List<EmiDetailsModel> emiDetailsList, boolean hasError, boolean retryAvailable, String errorMessage, boolean isExpanded, boolean isPlanListRendered, int selectedPlanPosition, String subventionTenureResponse, ArrayList<PaymentIntent> paymentIntent, boolean loading, boolean proceedButtonDisabled) {
        Intrinsics.checkNotNullParameter(card, "card");
        return new EmiCardListData(card, emiDetailsList, hasError, retryAvailable, errorMessage, isExpanded, isPlanListRendered, selectedPlanPosition, subventionTenureResponse, paymentIntent, loading, proceedButtonDisabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(EmiCardListData.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type net.one97.paytm.nativesdk.emi.adapter.EmiCardListData");
        return Intrinsics.areEqual(this.card, ((EmiCardListData) other).card);
    }

    public final Object getCard() {
        return this.card;
    }

    public final List<EmiDetailsModel> getEmiDetailsList() {
        return this.emiDetailsList;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final boolean getHasError() {
        return this.hasError;
    }

    public final boolean getLoading() {
        return this.loading;
    }

    public final ArrayList<PaymentIntent> getPaymentIntent() {
        return this.paymentIntent;
    }

    public final boolean getProceedButtonDisabled() {
        return this.proceedButtonDisabled;
    }

    public final boolean getRetryAvailable() {
        return this.retryAvailable;
    }

    public final int getSelectedPlanPosition() {
        return this.selectedPlanPosition;
    }

    public final String getSubventionTenureResponse() {
        return this.subventionTenureResponse;
    }

    public int hashCode() {
        Object obj = this.card;
        if (obj instanceof SavedInstruments) {
            return obj.hashCode();
        }
        return obj instanceof EmiListNewCardModel ? ((EmiListNewCardModel) obj).getCardId().hashCode() : hashCode();
    }

    public final boolean isExpanded() {
        return this.isExpanded;
    }

    public final boolean isPlanListRendered() {
        return this.isPlanListRendered;
    }

    public final void setExpanded(boolean z10) {
        this.isExpanded = z10;
    }

    public final void setLoading(boolean z10) {
        this.loading = z10;
    }

    public final void setPaymentIntent(ArrayList<PaymentIntent> arrayList) {
        this.paymentIntent = arrayList;
    }

    public final void setPlanListRendered(boolean z10) {
        this.isPlanListRendered = z10;
    }

    public final void setProceedButtonDisabled(boolean z10) {
        this.proceedButtonDisabled = z10;
    }

    public final void setSelectedPlanPosition(int i10) {
        this.selectedPlanPosition = i10;
    }

    public final void setSubventionTenureResponse(String str) {
        this.subventionTenureResponse = str;
    }

    public String toString() {
        return "EmiCardListData(card=" + this.card + ", emiDetailsList=" + this.emiDetailsList + ", hasError=" + this.hasError + ", retryAvailable=" + this.retryAvailable + ", errorMessage=" + this.errorMessage + ", isExpanded=" + this.isExpanded + ", isPlanListRendered=" + this.isPlanListRendered + ", selectedPlanPosition=" + this.selectedPlanPosition + ", subventionTenureResponse=" + this.subventionTenureResponse + ", paymentIntent=" + this.paymentIntent + ", loading=" + this.loading + ", proceedButtonDisabled=" + this.proceedButtonDisabled + ")";
    }

    public /* synthetic */ EmiCardListData(Object obj, List list, boolean z10, boolean z11, String str, boolean z12, boolean z13, int i10, String str2, ArrayList arrayList, boolean z14, boolean z15, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, (i11 & 2) != 0 ? null : list, (i11 & 4) != 0 ? false : z10, (i11 & 8) != 0 ? false : z11, (i11 & 16) != 0 ? null : str, (i11 & 32) != 0 ? false : z12, (i11 & 64) != 0 ? false : z13, (i11 & 128) != 0 ? -1 : i10, (i11 & 256) != 0 ? null : str2, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) == 0 ? arrayList : null, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? false : z14, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? false : z15);
    }
}
