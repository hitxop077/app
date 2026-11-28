package com.paytm.sprint.sdk.network;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0015\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u000bHÆ\u0003JW\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u000bHÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lcom/paytm/sprint/sdk/network/SprintResponseContext;", "", "documentType", "Lcom/paytm/sprint/sdk/network/SprintDocumentType;", "source", "Lcom/paytm/sprint/sdk/network/SprintResponseSource;", "layoutUrl", "", "dataUrl", "title", SFMiYa.EXTRAS, "", "<init>", "(Lcom/paytm/sprint/sdk/network/SprintDocumentType;Lcom/paytm/sprint/sdk/network/SprintResponseSource;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getDocumentType", "()Lcom/paytm/sprint/sdk/network/SprintDocumentType;", "getSource", "()Lcom/paytm/sprint/sdk/network/SprintResponseSource;", "getLayoutUrl", "()Ljava/lang/String;", "getDataUrl", "getTitle", "getExtras", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SprintResponseContext {
    public static final int $stable = 8;
    private final String dataUrl;
    private final SprintDocumentType documentType;
    private final Map<String, String> extras;
    private final String layoutUrl;
    private final SprintResponseSource source;
    private final String title;

    public SprintResponseContext(SprintDocumentType documentType, SprintResponseSource source, String str, String str2, String str3, Map<String, String> extras) {
        Intrinsics.checkNotNullParameter(documentType, "documentType");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(extras, "extras");
        this.documentType = documentType;
        this.source = source;
        this.layoutUrl = str;
        this.dataUrl = str2;
        this.title = str3;
        this.extras = extras;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SprintResponseContext copy$default(SprintResponseContext sprintResponseContext, SprintDocumentType sprintDocumentType, SprintResponseSource sprintResponseSource, String str, String str2, String str3, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            sprintDocumentType = sprintResponseContext.documentType;
        }
        if ((i10 & 2) != 0) {
            sprintResponseSource = sprintResponseContext.source;
        }
        if ((i10 & 4) != 0) {
            str = sprintResponseContext.layoutUrl;
        }
        if ((i10 & 8) != 0) {
            str2 = sprintResponseContext.dataUrl;
        }
        if ((i10 & 16) != 0) {
            str3 = sprintResponseContext.title;
        }
        if ((i10 & 32) != 0) {
            map = sprintResponseContext.extras;
        }
        String str4 = str3;
        Map map2 = map;
        return sprintResponseContext.copy(sprintDocumentType, sprintResponseSource, str, str2, str4, map2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SprintDocumentType getDocumentType() {
        return this.documentType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SprintResponseSource getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLayoutUrl() {
        return this.layoutUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDataUrl() {
        return this.dataUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final Map<String, String> component6() {
        return this.extras;
    }

    public final SprintResponseContext copy(SprintDocumentType documentType, SprintResponseSource source, String layoutUrl, String dataUrl, String title, Map<String, String> extras) {
        Intrinsics.checkNotNullParameter(documentType, "documentType");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(extras, "extras");
        return new SprintResponseContext(documentType, source, layoutUrl, dataUrl, title, extras);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SprintResponseContext)) {
            return false;
        }
        SprintResponseContext sprintResponseContext = (SprintResponseContext) other;
        return this.documentType == sprintResponseContext.documentType && this.source == sprintResponseContext.source && Intrinsics.areEqual(this.layoutUrl, sprintResponseContext.layoutUrl) && Intrinsics.areEqual(this.dataUrl, sprintResponseContext.dataUrl) && Intrinsics.areEqual(this.title, sprintResponseContext.title) && Intrinsics.areEqual(this.extras, sprintResponseContext.extras);
    }

    public final String getDataUrl() {
        return this.dataUrl;
    }

    public final SprintDocumentType getDocumentType() {
        return this.documentType;
    }

    public final Map<String, String> getExtras() {
        return this.extras;
    }

    public final String getLayoutUrl() {
        return this.layoutUrl;
    }

    public final SprintResponseSource getSource() {
        return this.source;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((this.documentType.hashCode() * 31) + this.source.hashCode()) * 31;
        String str = this.layoutUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.dataUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.title;
        return ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.extras.hashCode();
    }

    public String toString() {
        return "SprintResponseContext(documentType=" + this.documentType + ", source=" + this.source + ", layoutUrl=" + this.layoutUrl + ", dataUrl=" + this.dataUrl + ", title=" + this.title + ", extras=" + this.extras + ")";
    }
}
