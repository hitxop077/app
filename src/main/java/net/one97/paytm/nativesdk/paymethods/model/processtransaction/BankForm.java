package net.one97.paytm.nativesdk.paymethods.model.processtransaction;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u001a\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\tj\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u001d\u0010&\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\tj\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\nHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\fHÆ\u0003JW\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u001c\b\u0002\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\tj\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR.\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\tj\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u00060"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/BankForm;", "Ljava/io/Serializable;", "pageType", "", "redirectForm", "Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/BankFormItem;", "oneClickInfo", "Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/OneClickInfo;", "directForms", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "displayField", "Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/DisplayFields;", "<init>", "(Ljava/lang/String;Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/BankFormItem;Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/OneClickInfo;Ljava/util/ArrayList;Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/DisplayFields;)V", "getPageType", "()Ljava/lang/String;", "setPageType", "(Ljava/lang/String;)V", "getRedirectForm", "()Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/BankFormItem;", "setRedirectForm", "(Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/BankFormItem;)V", "getOneClickInfo", "()Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/OneClickInfo;", "setOneClickInfo", "(Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/OneClickInfo;)V", "getDirectForms", "()Ljava/util/ArrayList;", "setDirectForms", "(Ljava/util/ArrayList;)V", "getDisplayField", "()Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/DisplayFields;", "setDisplayField", "(Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/DisplayFields;)V", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BankForm implements Serializable {
    public static final int $stable = 8;
    private ArrayList<BankFormItem> directForms;
    private DisplayFields displayField;
    private OneClickInfo oneClickInfo;
    private String pageType;
    private BankFormItem redirectForm;

    public BankForm(String str, BankFormItem bankFormItem, OneClickInfo oneClickInfo, ArrayList<BankFormItem> arrayList, DisplayFields displayFields) {
        this.pageType = str;
        this.redirectForm = bankFormItem;
        this.oneClickInfo = oneClickInfo;
        this.directForms = arrayList;
        this.displayField = displayFields;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BankForm copy$default(BankForm bankForm, String str, BankFormItem bankFormItem, OneClickInfo oneClickInfo, ArrayList arrayList, DisplayFields displayFields, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = bankForm.pageType;
        }
        if ((i10 & 2) != 0) {
            bankFormItem = bankForm.redirectForm;
        }
        if ((i10 & 4) != 0) {
            oneClickInfo = bankForm.oneClickInfo;
        }
        if ((i10 & 8) != 0) {
            arrayList = bankForm.directForms;
        }
        if ((i10 & 16) != 0) {
            displayFields = bankForm.displayField;
        }
        DisplayFields displayFields2 = displayFields;
        OneClickInfo oneClickInfo2 = oneClickInfo;
        return bankForm.copy(str, bankFormItem, oneClickInfo2, arrayList, displayFields2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPageType() {
        return this.pageType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BankFormItem getRedirectForm() {
        return this.redirectForm;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OneClickInfo getOneClickInfo() {
        return this.oneClickInfo;
    }

    public final ArrayList<BankFormItem> component4() {
        return this.directForms;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final DisplayFields getDisplayField() {
        return this.displayField;
    }

    public final BankForm copy(String pageType, BankFormItem redirectForm, OneClickInfo oneClickInfo, ArrayList<BankFormItem> directForms, DisplayFields displayField) {
        return new BankForm(pageType, redirectForm, oneClickInfo, directForms, displayField);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BankForm)) {
            return false;
        }
        BankForm bankForm = (BankForm) other;
        return Intrinsics.areEqual(this.pageType, bankForm.pageType) && Intrinsics.areEqual(this.redirectForm, bankForm.redirectForm) && Intrinsics.areEqual(this.oneClickInfo, bankForm.oneClickInfo) && Intrinsics.areEqual(this.directForms, bankForm.directForms) && Intrinsics.areEqual(this.displayField, bankForm.displayField);
    }

    public final ArrayList<BankFormItem> getDirectForms() {
        return this.directForms;
    }

    public final DisplayFields getDisplayField() {
        return this.displayField;
    }

    public final OneClickInfo getOneClickInfo() {
        return this.oneClickInfo;
    }

    public final String getPageType() {
        return this.pageType;
    }

    public final BankFormItem getRedirectForm() {
        return this.redirectForm;
    }

    public int hashCode() {
        String str = this.pageType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        BankFormItem bankFormItem = this.redirectForm;
        int iHashCode2 = (iHashCode + (bankFormItem == null ? 0 : bankFormItem.hashCode())) * 31;
        OneClickInfo oneClickInfo = this.oneClickInfo;
        int iHashCode3 = (iHashCode2 + (oneClickInfo == null ? 0 : oneClickInfo.hashCode())) * 31;
        ArrayList<BankFormItem> arrayList = this.directForms;
        int iHashCode4 = (iHashCode3 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        DisplayFields displayFields = this.displayField;
        return iHashCode4 + (displayFields != null ? displayFields.hashCode() : 0);
    }

    public final void setDirectForms(ArrayList<BankFormItem> arrayList) {
        this.directForms = arrayList;
    }

    public final void setDisplayField(DisplayFields displayFields) {
        this.displayField = displayFields;
    }

    public final void setOneClickInfo(OneClickInfo oneClickInfo) {
        this.oneClickInfo = oneClickInfo;
    }

    public final void setPageType(String str) {
        this.pageType = str;
    }

    public final void setRedirectForm(BankFormItem bankFormItem) {
        this.redirectForm = bankFormItem;
    }

    public String toString() {
        return "BankForm(pageType=" + this.pageType + ", redirectForm=" + this.redirectForm + ", oneClickInfo=" + this.oneClickInfo + ", directForms=" + this.directForms + ", displayField=" + this.displayField + ")";
    }
}
