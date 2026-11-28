package p603tn;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import p692wn.Template;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR implements IJRDataModel {
    private final String receiverNumber;
    private final String receiverOperator;
    private final String senderId;
    private final String smsBody;
    public Template template;
    private final String templateId;

    public MY3jR(String smsBody, String senderId, String templateId, String str, String str2) {
        Intrinsics.checkNotNullParameter(smsBody, "smsBody");
        Intrinsics.checkNotNullParameter(senderId, "senderId");
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        this.smsBody = smsBody;
        this.senderId = senderId;
        this.templateId = templateId;
        this.receiverNumber = str;
        this.receiverOperator = str2;
    }

    public static /* synthetic */ MY3jR copy$default(MY3jR mY3jR, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = mY3jR.smsBody;
        }
        if ((i10 & 2) != 0) {
            str2 = mY3jR.senderId;
        }
        if ((i10 & 4) != 0) {
            str3 = mY3jR.templateId;
        }
        if ((i10 & 8) != 0) {
            str4 = mY3jR.receiverNumber;
        }
        if ((i10 & 16) != 0) {
            str5 = mY3jR.receiverOperator;
        }
        String str6 = str5;
        String str7 = str3;
        return mY3jR.copy(str, str2, str7, str4, str6);
    }

    public final String component1() {
        return this.smsBody;
    }

    public final String component2() {
        return this.senderId;
    }

    public final String component3() {
        return this.templateId;
    }

    public final String component4() {
        return this.receiverNumber;
    }

    public final String component5() {
        return this.receiverOperator;
    }

    public final MY3jR copy(String smsBody, String senderId, String templateId, String str, String str2) {
        Intrinsics.checkNotNullParameter(smsBody, "smsBody");
        Intrinsics.checkNotNullParameter(senderId, "senderId");
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        return new MY3jR(smsBody, senderId, templateId, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.smsBody, mY3jR.smsBody) && Intrinsics.areEqual(this.senderId, mY3jR.senderId) && Intrinsics.areEqual(this.templateId, mY3jR.templateId) && Intrinsics.areEqual(this.receiverNumber, mY3jR.receiverNumber) && Intrinsics.areEqual(this.receiverOperator, mY3jR.receiverOperator);
    }

    public final String getReceiverNumber() {
        return this.receiverNumber;
    }

    public final String getReceiverOperator() {
        return this.receiverOperator;
    }

    public final String getSenderId() {
        return this.senderId;
    }

    public final String getSmsBody() {
        return this.smsBody;
    }

    public final Template getTemplate() {
        Template template = this.template;
        if (template != null) {
            return template;
        }
        Intrinsics.throwUninitializedPropertyAccessException("template");
        return null;
    }

    public final String getTemplateId() {
        return this.templateId;
    }

    public int hashCode() {
        int iHashCode = ((((this.smsBody.hashCode() * 31) + this.senderId.hashCode()) * 31) + this.templateId.hashCode()) * 31;
        String str = this.receiverNumber;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.receiverOperator;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setTemplate(Template template) {
        Intrinsics.checkNotNullParameter(template, "<set-?>");
        this.template = template;
    }

    public String toString() {
        return "AlertingSystemSmsData(smsBody=" + this.smsBody + ", senderId=" + this.senderId + ", templateId=" + this.templateId + ", receiverNumber=" + this.receiverNumber + ", receiverOperator=" + this.receiverOperator + ")";
    }

    public /* synthetic */ MY3jR(String str, String str2, String str3, String str4, String str5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5);
    }
}
