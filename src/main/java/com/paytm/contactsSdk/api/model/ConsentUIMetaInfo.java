package com.paytm.contactsSdk.api.model;

import com.paytm.contactsSdk.ContactsSdk;
import com.paytm.contactsSdk.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u00002\u00020\u0001:\u0001\u0013B9\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006\u0014"}, d2 = {"Lcom/paytm/contactsSdk/api/model/ConsentUIMetaInfo;", "", "headerText", "", "descriptionText", "tnCLink", "", "tnCText", "confirmationButtonText", "deniedButtonText", "(IILjava/lang/String;III)V", "getConfirmationButtonText", "()I", "getDeniedButtonText", "getDescriptionText", "getHeaderText", "getTnCLink", "()Ljava/lang/String;", "getTnCText", "Builder", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ConsentUIMetaInfo {
    private final int confirmationButtonText;
    private final int deniedButtonText;
    private final int descriptionText;
    private final int headerText;
    private final String tnCLink;
    private final int tnCText;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0004J\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0004J\u000e\u0010\u0012\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u0013\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/paytm/contactsSdk/api/model/ConsentUIMetaInfo$Builder;", "", "()V", "confirmationButtonText", "", "deniedButtonText", "descriptionText", "headerText", "tnCLink", "", "tnCText", "build", "Lcom/paytm/contactsSdk/api/model/ConsentUIMetaInfo;", "setConfirmationButtonText", "setDeniedButtonText", "setDescriptionText", "consentDescription", "setHeaderText", "setTnCLink", "setTnCText", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Builder {
        private int headerText = R.string.header_contacts_sdk;
        private int descriptionText = R.string.description_contacts_sdk;
        private String tnCLink = ContactsSdk.INSTANCE.getContactsSDKApplicationInterface$contacts_sdk_release().consentPrivacyPolicyUrl();
        private int tnCText = R.string.privacy_contacts_sdk;
        private int confirmationButtonText = R.string.allow_contacts_sdk;
        private int deniedButtonText = R.string.skip_contact_sdk;

        public final ConsentUIMetaInfo build() {
            return new ConsentUIMetaInfo(this.headerText, this.descriptionText, this.tnCLink, this.tnCText, this.confirmationButtonText, this.deniedButtonText, null);
        }

        public final Builder setConfirmationButtonText(int confirmationButtonText) {
            this.confirmationButtonText = confirmationButtonText;
            return this;
        }

        public final Builder setDeniedButtonText(int deniedButtonText) {
            this.deniedButtonText = deniedButtonText;
            return this;
        }

        public final Builder setDescriptionText(int consentDescription) {
            this.descriptionText = consentDescription;
            return this;
        }

        public final Builder setHeaderText(int headerText) {
            this.headerText = headerText;
            return this;
        }

        public final Builder setTnCLink(String tnCLink) {
            Intrinsics.checkNotNullParameter(tnCLink, "tnCLink");
            this.tnCLink = tnCLink;
            return this;
        }

        public final Builder setTnCText(int tnCText) {
            this.tnCText = tnCText;
            return this;
        }
    }

    public /* synthetic */ ConsentUIMetaInfo(int i10, int i11, String str, int i12, int i13, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, str, i12, i13, i14);
    }

    public final int getConfirmationButtonText() {
        return this.confirmationButtonText;
    }

    public final int getDeniedButtonText() {
        return this.deniedButtonText;
    }

    public final int getDescriptionText() {
        return this.descriptionText;
    }

    public final int getHeaderText() {
        return this.headerText;
    }

    public final String getTnCLink() {
        return this.tnCLink;
    }

    public final int getTnCText() {
        return this.tnCText;
    }

    private ConsentUIMetaInfo(int i10, int i11, String str, int i12, int i13, int i14) {
        this.headerText = i10;
        this.descriptionText = i11;
        this.tnCLink = str;
        this.tnCText = i12;
        this.confirmationButtonText = i13;
        this.deniedButtonText = i14;
    }

    public /* synthetic */ ConsentUIMetaInfo(int i10, int i11, String str, int i12, int i13, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, (i15 & 4) != 0 ? "" : str, i12, i13, i14);
    }
}
