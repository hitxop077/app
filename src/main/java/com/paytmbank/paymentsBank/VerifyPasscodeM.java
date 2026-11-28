package com.paytmbank.paymentsBank;

import G8.FtRxP0tp;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: com.paytmbank.paymentsBank.M0, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b \b\u0087\b\u0018\u00002\u00060\u0001j\u0002`\u00022\u00020\u0003B\u0085\u0001\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u000f\u001a\u00020\t\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0015¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001bJ\u001a\u0010!\u001a\u00020\t2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u001d\"\u0004\b&\u0010'R$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010$\u001a\u0004\b)\u0010\u001d\"\u0004\b*\u0010'R$\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010$\u001a\u0004\b,\u0010\u001d\"\u0004\b-\u0010'R$\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010$\u001a\u0004\b.\u0010\u001d\"\u0004\b/\u0010'R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b6\u0010$\u001a\u0004\b#\u0010\u001d\"\u0004\b7\u0010'R\"\u0010\f\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b.\u00101\u001a\u0004\b6\u00103\"\u0004\b8\u00105R$\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010$\u001a\u0004\b(\u0010\u001d\"\u0004\b9\u0010'R$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010$\u001a\u0004\b+\u0010\u001d\"\u0004\b:\u0010'R\"\u0010\u000f\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b;\u00101\u001a\u0004\b;\u00103\"\u0004\b<\u00105R$\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b=\u0010$\u001a\u0004\b0\u0010\u001d\"\u0004\b>\u0010'¨\u0006?"}, d2 = {"Lcom/paytmbank/paymentsBank/M0;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/paymentsBank/pblibalias/BankIJRPaytmBankDataModel;", "Landroid/os/Parcelable;", "", "title", "subTitle", "flow", "source", "", "banksScope", "bankScopeValue", "shouldUseNewClientAndSecret", "clientId", PaymentBankConstants.ARG_BANK_CLIENT_SECRET, PaymentBankConstants.ARG_BANK_IS_SINGLE_USE_TOKEN, "flowType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "Ljava/lang/String;", "i", "setTitle", "(Ljava/lang/String;)V", "b", "h", "setSubTitle", "c", "d", "setFlow", "g", "setSource", "e", "Z", "getBanksScope", "()Z", "setBanksScope", "(Z)V", "f", "setBankScopeValue", "setShouldUseNewClientAndSecret", "setClientId", "setClientSecret", "j", "setSingleUseToken", "k", "setFlowType", "paymentsbank_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class VerifyPasscodeM extends PBNetworkDataModel implements Parcelable {
    public static final Parcelable.Creator<VerifyPasscodeM> CREATOR = new MY3jR();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("title")
    private String title;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("subTitle")
    private String subTitle;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("flow")
    private String flow;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("source")
    private String source;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("banksScope")
    private boolean banksScope;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("bankScopeValue")
    private String bankScopeValue;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("shouldUseNewClientAndSecret")
    private boolean shouldUseNewClientAndSecret;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("clientId")
    private String clientId;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName(PaymentBankConstants.ARG_BANK_CLIENT_SECRET)
    private String clientSecret;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName(PaymentBankConstants.ARG_BANK_IS_SINGLE_USE_TOKEN)
    private boolean isSingleUseToken;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("flowType")
    private String flowType;

    /* JADX INFO: renamed from: com.paytmbank.paymentsBank.M0$MY3jR */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final VerifyPasscodeM[] newArray(int i10) {
            return new VerifyPasscodeM[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final VerifyPasscodeM createFromParcel(Parcel parcel) {
            boolean z10;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            boolean z11 = false;
            if (parcel.readInt() != 0) {
                z11 = true;
                z10 = true;
            } else {
                z10 = true;
            }
            String string5 = parcel.readString();
            if (parcel.readInt() == 0) {
                z10 = z11;
            }
            String string6 = parcel.readString();
            boolean z12 = z10;
            String string7 = parcel.readString();
            if (parcel.readInt() == 0) {
                z12 = false;
            }
            return new VerifyPasscodeM(string, string2, string3, string4, z11, string5, z10, string6, string7, z12, parcel.readString());
        }
    }

    public VerifyPasscodeM() {
        this(null, null, null, null, false, null, false, null, null, false, null, 2047, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBankScopeValue() {
        return this.bankScopeValue;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getClientSecret() {
        return this.clientSecret;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getFlow() {
        return this.flow;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getFlowType() {
        return this.flowType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VerifyPasscodeM)) {
            return false;
        }
        VerifyPasscodeM verifyPasscodeM = (VerifyPasscodeM) other;
        return Intrinsics.areEqual(this.title, verifyPasscodeM.title) && Intrinsics.areEqual(this.subTitle, verifyPasscodeM.subTitle) && Intrinsics.areEqual(this.flow, verifyPasscodeM.flow) && Intrinsics.areEqual(this.source, verifyPasscodeM.source) && this.banksScope == verifyPasscodeM.banksScope && Intrinsics.areEqual(this.bankScopeValue, verifyPasscodeM.bankScopeValue) && this.shouldUseNewClientAndSecret == verifyPasscodeM.shouldUseNewClientAndSecret && Intrinsics.areEqual(this.clientId, verifyPasscodeM.clientId) && Intrinsics.areEqual(this.clientSecret, verifyPasscodeM.clientSecret) && this.isSingleUseToken == verifyPasscodeM.isSingleUseToken && Intrinsics.areEqual(this.flowType, verifyPasscodeM.flowType);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getShouldUseNewClientAndSecret() {
        return this.shouldUseNewClientAndSecret;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.flow;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.source;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + Boolean.hashCode(this.banksScope)) * 31;
        String str5 = this.bankScopeValue;
        int iHashCode5 = (((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + Boolean.hashCode(this.shouldUseNewClientAndSecret)) * 31;
        String str6 = this.clientId;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.clientSecret;
        int iHashCode7 = (((iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31) + Boolean.hashCode(this.isSingleUseToken)) * 31;
        String str8 = this.flowType;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getIsSingleUseToken() {
        return this.isSingleUseToken;
    }

    public String toString() {
        return "VerifyPasscodeM(title=" + this.title + ", subTitle=" + this.subTitle + ", flow=" + this.flow + ", source=" + this.source + ", banksScope=" + this.banksScope + ", bankScopeValue=" + this.bankScopeValue + ", shouldUseNewClientAndSecret=" + this.shouldUseNewClientAndSecret + ", clientId=" + this.clientId + ", clientSecret=" + this.clientSecret + ", isSingleUseToken=" + this.isSingleUseToken + ", flowType=" + this.flowType + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.title);
        dest.writeString(this.subTitle);
        dest.writeString(this.flow);
        dest.writeString(this.source);
        dest.writeInt(this.banksScope ? 1 : 0);
        dest.writeString(this.bankScopeValue);
        dest.writeInt(this.shouldUseNewClientAndSecret ? 1 : 0);
        dest.writeString(this.clientId);
        dest.writeString(this.clientSecret);
        dest.writeInt(this.isSingleUseToken ? 1 : 0);
        dest.writeString(this.flowType);
    }

    public /* synthetic */ VerifyPasscodeM(String str, String str2, String str3, String str4, boolean z10, String str5, boolean z11, String str6, String str7, boolean z12, String str8, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? "" : str4, (i10 & 16) != 0 ? true : z10, (i10 & 32) != 0 ? FtRxP0tp.BANK_TRANSACTION.b() : str5, (i10 & 64) != 0 ? false : z11, (i10 & 128) != 0 ? "" : str6, (i10 & 256) != 0 ? "" : str7, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? true : z12, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? "" : str8);
    }

    public VerifyPasscodeM(String str, String str2, String str3, String str4, boolean z10, String str5, boolean z11, String str6, String str7, boolean z12, String str8) {
        this.title = str;
        this.subTitle = str2;
        this.flow = str3;
        this.source = str4;
        this.banksScope = z10;
        this.bankScopeValue = str5;
        this.shouldUseNewClientAndSecret = z11;
        this.clientId = str6;
        this.clientSecret = str7;
        this.isSingleUseToken = z12;
        this.flowType = str8;
    }
}
