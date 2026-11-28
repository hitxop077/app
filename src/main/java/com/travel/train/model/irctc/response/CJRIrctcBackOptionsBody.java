package com.travel.train.model.irctc.response;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/travel/train/model/irctc/response/CJRIrctcBackOptionsBody;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "title", "", SFMiYa.UTILITY_KEY_DESCRIPTION, "options", "", "Lcom/travel/train/model/irctc/response/CJRIrctcBackOptions;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getDescription", "getOptions", "()Ljava/util/List;", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "train_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CJRIrctcBackOptionsBody extends IJRPaytmDataModel {

    @SerializedName(SFMiYa.UTILITY_KEY_DESCRIPTION)
    private final String description;

    @SerializedName("options")
    private final List<CJRIrctcBackOptions> options;

    @SerializedName("title")
    private final String title;

    public CJRIrctcBackOptionsBody() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CJRIrctcBackOptionsBody copy$default(CJRIrctcBackOptionsBody cJRIrctcBackOptionsBody, String str, String str2, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cJRIrctcBackOptionsBody.title;
        }
        if ((i10 & 2) != 0) {
            str2 = cJRIrctcBackOptionsBody.description;
        }
        if ((i10 & 4) != 0) {
            list = cJRIrctcBackOptionsBody.options;
        }
        return cJRIrctcBackOptionsBody.copy(str, str2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public final List<CJRIrctcBackOptions> component3() {
        return this.options;
    }

    public final CJRIrctcBackOptionsBody copy(String title, String description, List<CJRIrctcBackOptions> options) {
        return new CJRIrctcBackOptionsBody(title, description, options);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CJRIrctcBackOptionsBody)) {
            return false;
        }
        CJRIrctcBackOptionsBody cJRIrctcBackOptionsBody = (CJRIrctcBackOptionsBody) other;
        return Intrinsics.areEqual(this.title, cJRIrctcBackOptionsBody.title) && Intrinsics.areEqual(this.description, cJRIrctcBackOptionsBody.description) && Intrinsics.areEqual(this.options, cJRIrctcBackOptionsBody.options);
    }

    public final String getDescription() {
        return this.description;
    }

    public final List<CJRIrctcBackOptions> getOptions() {
        return this.options;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.description;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<CJRIrctcBackOptions> list = this.options;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "CJRIrctcBackOptionsBody(title=" + this.title + ", description=" + this.description + ", options=" + this.options + ")";
    }

    public /* synthetic */ CJRIrctcBackOptionsBody(String str, String str2, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : list);
    }

    public CJRIrctcBackOptionsBody(String str, String str2, List<CJRIrctcBackOptions> list) {
        this.title = str;
        this.description = str2;
        this.options = list;
    }
}
