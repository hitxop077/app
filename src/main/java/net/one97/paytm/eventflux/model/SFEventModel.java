package net.one97.paytm.eventflux.model;

import com.paytm.eventflux.sdk.GU39Hcg;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u0001BM\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016¨\u0006\u001b"}, d2 = {"Lnet/one97/paytm/eventflux/model/SFEventModel;", "Lcom/paytm/eventflux/sdk/GU39Hcg;", "Lnet/one97/paytm/eventflux/model/SFEventType;", "sfEventType", "", "sfPageId", "sfViewId", "sfItemUID", "sfViewTag", "sfMetaData", "<init>", "(Lnet/one97/paytm/eventflux/model/SFEventType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "jsonString", "parseJson", "(Ljava/lang/String;)Lcom/paytm/eventflux/sdk/GU39Hcg;", "Lnet/one97/paytm/eventflux/model/SFEventType;", "getSfEventType", "()Lnet/one97/paytm/eventflux/model/SFEventType;", "setSfEventType", "(Lnet/one97/paytm/eventflux/model/SFEventType;)V", "Ljava/lang/String;", "getSfPageId", "()Ljava/lang/String;", "getSfViewId", "getSfItemUID", "getSfViewTag", "getSfMetaData", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SFEventModel extends GU39Hcg {
    private transient SFEventType sfEventType;
    private final String sfItemUID;
    private final String sfMetaData;
    private final String sfPageId;
    private final String sfViewId;
    private final String sfViewTag;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SFEventModel(SFEventType sfEventType) {
        this(sfEventType, null, null, null, null, null, 62, null);
        Intrinsics.checkNotNullParameter(sfEventType, "sfEventType");
    }

    public final SFEventType getSfEventType() {
        return this.sfEventType;
    }

    public final String getSfItemUID() {
        return this.sfItemUID;
    }

    public final String getSfMetaData() {
        return this.sfMetaData;
    }

    public final String getSfPageId() {
        return this.sfPageId;
    }

    public final String getSfViewId() {
        return this.sfViewId;
    }

    public final String getSfViewTag() {
        return this.sfViewTag;
    }

    @Override // com.paytm.eventflux.sdk.GU39Hcg
    public GU39Hcg parseJson(String jsonString) {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        try {
            JSONObject jSONObject = new JSONObject(jsonString);
            return new SFEventModel(SFEventType.INSTANCE.getEnumFromString(jSONObject.optString("sfEventType")), jSONObject.optString("sfPageId"), jSONObject.optString("sfViewId"), jSONObject.optString("sfItemUID"), jSONObject.optString("sfViewTag"), jSONObject.optString("sfMetaData"));
        } catch (Exception e10) {
            e10.getMessage();
            return new SFEventModel(SFEventType.SF_UNKNOWN_ACTION.INSTANCE, null, null, null, null, null, 62, null);
        }
    }

    public final void setSfEventType(SFEventType sFEventType) {
        Intrinsics.checkNotNullParameter(sFEventType, "<set-?>");
        this.sfEventType = sFEventType;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SFEventModel(SFEventType sfEventType, String str) {
        this(sfEventType, str, null, null, null, null, 60, null);
        Intrinsics.checkNotNullParameter(sfEventType, "sfEventType");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SFEventModel(SFEventType sfEventType, String str, String str2) {
        this(sfEventType, str, str2, null, null, null, 56, null);
        Intrinsics.checkNotNullParameter(sfEventType, "sfEventType");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SFEventModel(SFEventType sfEventType, String str, String str2, String str3) {
        this(sfEventType, str, str2, str3, null, null, 48, null);
        Intrinsics.checkNotNullParameter(sfEventType, "sfEventType");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SFEventModel(SFEventType sfEventType, String str, String str2, String str3, String str4) {
        this(sfEventType, str, str2, str3, str4, null, 32, null);
        Intrinsics.checkNotNullParameter(sfEventType, "sfEventType");
    }

    public /* synthetic */ SFEventModel(SFEventType sFEventType, String str, String str2, String str3, String str4, String str5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(sFEventType, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : str5);
    }

    public SFEventModel(SFEventType sfEventType, String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(sfEventType, "sfEventType");
        this.sfEventType = sfEventType;
        this.sfPageId = str;
        this.sfViewId = str2;
        this.sfItemUID = str3;
        this.sfViewTag = str4;
        this.sfMetaData = str5;
    }
}
