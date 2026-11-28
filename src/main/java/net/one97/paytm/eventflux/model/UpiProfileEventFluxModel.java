package net.one97.paytm.eventflux.model;

import com.paytm.eventflux.sdk.GU39Hcg;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.json.JSONObject;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\b\u0007\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u001d\u0010\u001a\"\u0004\b\u001e\u0010\u001c¨\u0006\u001f"}, d2 = {"Lnet/one97/paytm/eventflux/model/UpiProfileEventFluxModel;", "Lcom/paytm/eventflux/sdk/GU39Hcg;", "Lnet/one97/paytm/eventflux/model/ProfileState;", "profileState", "", "upiProfileUpdated", "", HicDZW.KEY_ACC_REF_ID, "metaData", "<init>", "(Lnet/one97/paytm/eventflux/model/ProfileState;ZLjava/lang/String;Ljava/lang/String;)V", "jsonString", "parseJson", "(Ljava/lang/String;)Lcom/paytm/eventflux/sdk/GU39Hcg;", "Lnet/one97/paytm/eventflux/model/ProfileState;", "getProfileState", "()Lnet/one97/paytm/eventflux/model/ProfileState;", "setProfileState", "(Lnet/one97/paytm/eventflux/model/ProfileState;)V", "Z", "getUpiProfileUpdated", "()Z", "setUpiProfileUpdated", "(Z)V", "Ljava/lang/String;", "getAccRefId", "()Ljava/lang/String;", "setAccRefId", "(Ljava/lang/String;)V", "getMetaData", "setMetaData", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class UpiProfileEventFluxModel extends GU39Hcg {
    private String accRefId;
    private String metaData;
    private ProfileState profileState;
    private boolean upiProfileUpdated;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UpiProfileEventFluxModel(ProfileState profileState, boolean z10) {
        this(profileState, z10, null, null, 12, null);
        Intrinsics.checkNotNullParameter(profileState, "profileState");
    }

    public final String getAccRefId() {
        return this.accRefId;
    }

    public final String getMetaData() {
        return this.metaData;
    }

    public final ProfileState getProfileState() {
        return this.profileState;
    }

    public final boolean getUpiProfileUpdated() {
        return this.upiProfileUpdated;
    }

    @Override // com.paytm.eventflux.sdk.GU39Hcg
    public GU39Hcg parseJson(String jsonString) {
        ProfileState upiCreditCardRemoved;
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        try {
            JSONObject jSONObject = new JSONObject(jsonString);
            boolean zOptBoolean = jSONObject.optBoolean("upiProfileUpdated");
            String strOptString = jSONObject.optString(HicDZW.KEY_ACC_REF_ID);
            String strOptString2 = jSONObject.optString("metaData");
            if (jSONObject.has(SDKConstants.KEY_BANK_ACCOUNT_ADDED)) {
                upiCreditCardRemoved = new ProfileState.BankAccountAdded(jSONObject.optBoolean(SDKConstants.KEY_BANK_ACCOUNT_ADDED), jSONObject.optBoolean("isAccountAlreadyLinked"));
            } else if (jSONObject.has("mPinSet")) {
                upiCreditCardRemoved = new ProfileState.MPinSet(jSONObject.optBoolean("mPinSet"));
            } else if (jSONObject.has("mPinChange")) {
                upiCreditCardRemoved = new ProfileState.MPinChange(jSONObject.optBoolean("mPinChange"));
            } else if (jSONObject.has("defaultAccountUpdated")) {
                upiCreditCardRemoved = new ProfileState.DefaultAccountUpdated(jSONObject.optBoolean("defaultAccountUpdated"));
            } else if (jSONObject.has("vpaUpdated")) {
                upiCreditCardRemoved = new ProfileState.VpaUpdated(jSONObject.optBoolean("vpaUpdated"));
            } else if (jSONObject.has("profileDeactivated")) {
                upiCreditCardRemoved = new ProfileState.ProfileDeactivated(jSONObject.optBoolean("profileDeactivated"));
            } else if (jSONObject.has("profileReactivated")) {
                upiCreditCardRemoved = new ProfileState.ProfileReactivated(jSONObject.optBoolean("profileReactivated"));
            } else if (jSONObject.has("bankAccountRemoved")) {
                upiCreditCardRemoved = new ProfileState.BankAccountRemoved(jSONObject.optBoolean("bankAccountRemoved"));
            } else if (jSONObject.has("isDeviceBinded")) {
                upiCreditCardRemoved = new ProfileState.IsDeviceBinded(jSONObject.optBoolean("isDeviceBinded"));
            } else if (jSONObject.has("upiWalletAdded")) {
                upiCreditCardRemoved = new ProfileState.UpiWalletAdded(jSONObject.optBoolean("upiWalletAdded"));
            } else if (jSONObject.has("upiWalletRemoved")) {
                upiCreditCardRemoved = new ProfileState.UpiWalletRemoved(jSONObject.optBoolean("upiWalletRemoved"));
            } else if (jSONObject.has("creditCardAdded")) {
                upiCreditCardRemoved = new ProfileState.UpiCreditCardAdded(jSONObject.optBoolean("creditCardAdded"));
            } else {
                upiCreditCardRemoved = jSONObject.has("creditCardRemoved") ? new ProfileState.UpiCreditCardRemoved(jSONObject.optBoolean("creditCardRemoved")) : new ProfileState.NullValue(false);
            }
            Intrinsics.checkNotNull(strOptString);
            Intrinsics.checkNotNull(strOptString2);
            return new UpiProfileEventFluxModel(upiCreditCardRemoved, zOptBoolean, strOptString, strOptString2);
        } catch (Exception e10) {
            e10.getMessage();
            return new UpiProfileEventFluxModel(new ProfileState.NullValue(false), false, "", null, 8, null);
        }
    }

    public final void setAccRefId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accRefId = str;
    }

    public final void setMetaData(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.metaData = str;
    }

    public final void setProfileState(ProfileState profileState) {
        Intrinsics.checkNotNullParameter(profileState, "<set-?>");
        this.profileState = profileState;
    }

    public final void setUpiProfileUpdated(boolean z10) {
        this.upiProfileUpdated = z10;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UpiProfileEventFluxModel(ProfileState profileState, boolean z10, String accRefId) {
        this(profileState, z10, accRefId, null, 8, null);
        Intrinsics.checkNotNullParameter(profileState, "profileState");
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
    }

    public /* synthetic */ UpiProfileEventFluxModel(ProfileState profileState, boolean z10, String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(profileState, z10, (i10 & 4) != 0 ? "" : str, (i10 & 8) != 0 ? "" : str2);
    }

    public UpiProfileEventFluxModel(ProfileState profileState, boolean z10, String accRefId, String metaData) {
        Intrinsics.checkNotNullParameter(profileState, "profileState");
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        Intrinsics.checkNotNullParameter(metaData, "metaData");
        this.profileState = profileState;
        this.upiProfileUpdated = z10;
        this.accRefId = accRefId;
        this.metaData = metaData;
    }
}
