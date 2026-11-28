package net.one97.storefront.view.viewmodel;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.SFResponse;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.HomeUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010,\u001a\u0004\u0018\u00010\u0011J\u0010\u0010-\u001a\u00020.2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\u000e\u00102\u001a\u00020.2\u0006\u0010/\u001a\u00020\u0018J\b\u00103\u001a\u0004\u0018\u00010\u0018R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R \u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R \u0010\u0017\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR \u0010\u001d\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR \u0010 \u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001a\"\u0004\b\"\u0010\u001cR\u001c\u0010#\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001a\"\u0004\b%\u0010\u001cR\u001a\u0010&\u001a\u00020'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001c\u0010/\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u001a\"\u0004\b1\u0010\u001c¨\u00064"}, d2 = {"Lnet/one97/storefront/view/viewmodel/HomeResponse;", "Lnet/one97/storefront/modal/sfcommon/SFResponse;", "<init>", "()V", "context", "Lnet/one97/storefront/view/viewmodel/UserContext;", "getContext", "()Lnet/one97/storefront/view/viewmodel/UserContext;", "setContext", "(Lnet/one97/storefront/view/viewmodel/UserContext;)V", "dataSource", "", "getDataSource", "()I", "setDataSource", "(I)V", "pageExp", "Lnet/one97/storefront/modal/sfcommon/SFJsonObject;", "metaData", "getMetaData", "()Lnet/one97/storefront/modal/sfcommon/SFJsonObject;", "setMetaData", "(Lnet/one97/storefront/modal/sfcommon/SFJsonObject;)V", net.one97.paytm.common.utils.LNd998w.SERVER_TIME, "", "getServerTime", "()Ljava/lang/String;", "setServerTime", "(Ljava/lang/String;)V", "sanitizeTime", "getSanitizeTime", "setSanitizeTime", "segmentationSource", "getSegmentationSource", "setSegmentationSource", "rawResponse", "getRawResponse", "setRawResponse", "sfParseTime", "", "getSfParseTime", "()J", "setSfParseTime", "(J)V", "getPageExp", "setPageExp", "", "langId", "getLangId", "setLangId", "setLanguageId", "getLanguageId", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class HomeResponse extends SFResponse {
    public static final int $stable = 8;

    @SerializedName("context")
    private UserContext context;
    private int dataSource = HomeUtils.INSTANCE.getDATA_SOURCE_UNKNOWN();
    private String langId;

    @SerializedName("metadata")
    private SFJsonObject metaData;

    @SerializedName("experiment")
    private SFJsonObject pageExp;
    private volatile String rawResponse;

    @SerializedName("sanitize_time")
    private String sanitizeTime;

    @SerializedName("segmentation_source")
    private String segmentationSource;

    @SerializedName(GAUtil.SERVER_TIME)
    private String serverTime;
    private volatile long sfParseTime;

    public final UserContext getContext() {
        return this.context;
    }

    public final int getDataSource() {
        return this.dataSource;
    }

    public final String getLangId() {
        return this.langId;
    }

    public final String getLanguageId() {
        return this.langId;
    }

    public final SFJsonObject getMetaData() {
        return this.metaData;
    }

    public final SFJsonObject getPageExp() {
        return this.pageExp;
    }

    public final String getRawResponse() {
        return this.rawResponse;
    }

    public final String getSanitizeTime() {
        return this.sanitizeTime;
    }

    public final String getSegmentationSource() {
        return this.segmentationSource;
    }

    public final String getServerTime() {
        return this.serverTime;
    }

    public final long getSfParseTime() {
        return this.sfParseTime;
    }

    public final void setContext(UserContext userContext) {
        this.context = userContext;
    }

    public final void setDataSource(int i10) {
        this.dataSource = i10;
    }

    public final void setLangId(String str) {
        this.langId = str;
    }

    public final void setLanguageId(String langId) {
        Intrinsics.checkNotNullParameter(langId, "langId");
        this.langId = langId;
    }

    public final void setMetaData(SFJsonObject sFJsonObject) {
        this.metaData = sFJsonObject;
    }

    public final void setPageExp(SFJsonObject pageExp) {
        this.pageExp = pageExp;
    }

    public final void setRawResponse(String str) {
        this.rawResponse = str;
    }

    public final void setSanitizeTime(String str) {
        this.sanitizeTime = str;
    }

    public final void setSegmentationSource(String str) {
        this.segmentationSource = str;
    }

    public final void setServerTime(String str) {
        this.serverTime = str;
    }

    public final void setSfParseTime(long j10) {
        this.sfParseTime = j10;
    }
}
