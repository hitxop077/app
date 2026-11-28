package net.one97.paytm.nativesdk.paymethods.model.processtransaction;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bB\t\b\u0016¢\u0006\u0004\b\n\u0010\fJ\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003JQ\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018¨\u0006*"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/BankFormItem;", "Ljava/io/Serializable;", "actionUrl", "", "method", "type", "headers", "", "encType", "content", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", "()V", "getActionUrl", "()Ljava/lang/String;", "setActionUrl", "(Ljava/lang/String;)V", "getMethod", "setMethod", "getType", "setType", "getHeaders", "()Ljava/lang/Object;", "setHeaders", "(Ljava/lang/Object;)V", "getEncType", "setEncType", "getContent", "setContent", "component1", "component2", "component3", "component4", "component5", "component6", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BankFormItem implements Serializable {
    public static final int $stable = 8;
    private String actionUrl;
    private Object content;
    private Object encType;
    private Object headers;
    private String method;
    private String type;

    public BankFormItem(String str, String str2, String str3, Object obj, Object obj2, Object obj3) {
        this.actionUrl = str;
        this.method = str2;
        this.type = str3;
        this.headers = obj;
        this.encType = obj2;
        this.content = obj3;
    }

    public static /* synthetic */ BankFormItem copy$default(BankFormItem bankFormItem, String str, String str2, String str3, Object obj, Object obj2, Object obj3, int i10, Object obj4) {
        if ((i10 & 1) != 0) {
            str = bankFormItem.actionUrl;
        }
        if ((i10 & 2) != 0) {
            str2 = bankFormItem.method;
        }
        if ((i10 & 4) != 0) {
            str3 = bankFormItem.type;
        }
        if ((i10 & 8) != 0) {
            obj = bankFormItem.headers;
        }
        if ((i10 & 16) != 0) {
            obj2 = bankFormItem.encType;
        }
        if ((i10 & 32) != 0) {
            obj3 = bankFormItem.content;
        }
        Object obj5 = obj2;
        Object obj6 = obj3;
        return bankFormItem.copy(str, str2, str3, obj, obj5, obj6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getActionUrl() {
        return this.actionUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMethod() {
        return this.method;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Object getHeaders() {
        return this.headers;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Object getEncType() {
        return this.encType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Object getContent() {
        return this.content;
    }

    public final BankFormItem copy(String actionUrl, String method, String type, Object headers, Object encType, Object content) {
        return new BankFormItem(actionUrl, method, type, headers, encType, content);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BankFormItem)) {
            return false;
        }
        BankFormItem bankFormItem = (BankFormItem) other;
        return Intrinsics.areEqual(this.actionUrl, bankFormItem.actionUrl) && Intrinsics.areEqual(this.method, bankFormItem.method) && Intrinsics.areEqual(this.type, bankFormItem.type) && Intrinsics.areEqual(this.headers, bankFormItem.headers) && Intrinsics.areEqual(this.encType, bankFormItem.encType) && Intrinsics.areEqual(this.content, bankFormItem.content);
    }

    public final String getActionUrl() {
        return this.actionUrl;
    }

    public final Object getContent() {
        return this.content;
    }

    public final Object getEncType() {
        return this.encType;
    }

    public final Object getHeaders() {
        return this.headers;
    }

    public final String getMethod() {
        return this.method;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.actionUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.method;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.type;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Object obj = this.headers;
        int iHashCode4 = (iHashCode3 + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.encType;
        int iHashCode5 = (iHashCode4 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.content;
        return iHashCode5 + (obj3 != null ? obj3.hashCode() : 0);
    }

    public final void setActionUrl(String str) {
        this.actionUrl = str;
    }

    public final void setContent(Object obj) {
        this.content = obj;
    }

    public final void setEncType(Object obj) {
        this.encType = obj;
    }

    public final void setHeaders(Object obj) {
        this.headers = obj;
    }

    public final void setMethod(String str) {
        this.method = str;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public String toString() {
        return "BankFormItem(actionUrl=" + this.actionUrl + ", method=" + this.method + ", type=" + this.type + ", headers=" + this.headers + ", encType=" + this.encType + ", content=" + this.content + ")";
    }

    public BankFormItem() {
        this(null, null, null, null, null, null);
    }
}
