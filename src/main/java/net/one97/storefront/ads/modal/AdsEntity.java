package net.one97.storefront.ads.modal;

import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.storefront.ads.utils.AdsSignalEventLogger;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\bC\b\u0087\b\u0018\u00002\u00020\u0001B\u009d\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010E\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\"J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010J\u001a\u00020\rHÆ\u0003J\t\u0010K\u001a\u00020\u000fHÆ\u0003J\t\u0010L\u001a\u00020\u0011HÆ\u0003J\t\u0010M\u001a\u00020\u000fHÆ\u0003J\t\u0010N\u001a\u00020\u0014HÆ\u0003J\u0010\u0010O\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\"J\u000b\u0010P\u001a\u0004\u0018\u00010\u0003HÆ\u0003J¶\u0001\u0010Q\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010RJ\u0013\u0010S\u001a\u00020\u000f2\b\u0010T\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010U\u001a\u00020\u0007HÖ\u0001J\t\u0010V\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001a\"\u0004\b\u001e\u0010\u001cR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001a\"\u0004\b \u0010\u001cR\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010%\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001a\"\u0004\b'\u0010\u001cR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u001a\"\u0004\b)\u0010\u001cR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u001a\"\u0004\b+\u0010\u001cR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u001a\"\u0004\b-\u0010\u001cR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u00102\"\u0004\b3\u00104R\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001a\u0010\u0012\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u00102\"\u0004\b9\u00104R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010%\u001a\u0004\b>\u0010\"\"\u0004\b?\u0010$R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\u001a\"\u0004\bA\u0010\u001c¨\u0006W"}, d2 = {"Lnet/one97/storefront/ads/modal/AdsEntity;", "", "id", "", "adRequestId", "adId", "listPosition", "", "screenName", "verticalName", "viewId", "adsSelectionId", "displayMetadata", "Lnet/one97/storefront/ads/modal/SfDisplayMetadata;", "isAdsLoaded", "", "sfImpressionType", "Lnet/one97/storefront/ads/utils/AdsSignalEventLogger$Companion$SfImpressionType;", "isVideoPlaying", "videoStartedAt", "", "itemPosition", "htmlContent", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/storefront/ads/modal/SfDisplayMetadata;ZLnet/one97/storefront/ads/utils/AdsSignalEventLogger$Companion$SfImpressionType;ZJLjava/lang/Integer;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getAdRequestId", "setAdRequestId", "getAdId", "setAdId", "getListPosition", "()Ljava/lang/Integer;", "setListPosition", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getScreenName", "setScreenName", "getVerticalName", "setVerticalName", "getViewId", "setViewId", "getAdsSelectionId", "setAdsSelectionId", "getDisplayMetadata", "()Lnet/one97/storefront/ads/modal/SfDisplayMetadata;", "setDisplayMetadata", "(Lnet/one97/storefront/ads/modal/SfDisplayMetadata;)V", "()Z", "setAdsLoaded", "(Z)V", "getSfImpressionType", "()Lnet/one97/storefront/ads/utils/AdsSignalEventLogger$Companion$SfImpressionType;", "setSfImpressionType", "(Lnet/one97/storefront/ads/utils/AdsSignalEventLogger$Companion$SfImpressionType;)V", "setVideoPlaying", "getVideoStartedAt", "()J", "setVideoStartedAt", "(J)V", "getItemPosition", "setItemPosition", "getHtmlContent", "setHtmlContent", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/storefront/ads/modal/SfDisplayMetadata;ZLnet/one97/storefront/ads/utils/AdsSignalEventLogger$Companion$SfImpressionType;ZJLjava/lang/Integer;Ljava/lang/String;)Lnet/one97/storefront/ads/modal/AdsEntity;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AdsEntity {
    public static final int $stable = 8;
    private String adId;
    private String adRequestId;
    private String adsSelectionId;
    private SfDisplayMetadata displayMetadata;
    private String htmlContent;
    private String id;
    private boolean isAdsLoaded;
    private boolean isVideoPlaying;
    private Integer itemPosition;
    private Integer listPosition;
    private String screenName;
    private AdsSignalEventLogger.Companion.SfImpressionType sfImpressionType;
    private String verticalName;
    private long videoStartedAt;
    private String viewId;

    public AdsEntity(String id2, String str, String str2, Integer num, String str3, String str4, String str5, String str6, SfDisplayMetadata displayMetadata, boolean z10, AdsSignalEventLogger.Companion.SfImpressionType sfImpressionType, boolean z11, long j10, Integer num2, String str7) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(displayMetadata, "displayMetadata");
        Intrinsics.checkNotNullParameter(sfImpressionType, "sfImpressionType");
        this.id = id2;
        this.adRequestId = str;
        this.adId = str2;
        this.listPosition = num;
        this.screenName = str3;
        this.verticalName = str4;
        this.viewId = str5;
        this.adsSelectionId = str6;
        this.displayMetadata = displayMetadata;
        this.isAdsLoaded = z10;
        this.sfImpressionType = sfImpressionType;
        this.isVideoPlaying = z11;
        this.videoStartedAt = j10;
        this.itemPosition = num2;
        this.htmlContent = str7;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getIsAdsLoaded() {
        return this.isAdsLoaded;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final AdsSignalEventLogger.Companion.SfImpressionType getSfImpressionType() {
        return this.sfImpressionType;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getIsVideoPlaying() {
        return this.isVideoPlaying;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final long getVideoStartedAt() {
        return this.videoStartedAt;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Integer getItemPosition() {
        return this.itemPosition;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getHtmlContent() {
        return this.htmlContent;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAdRequestId() {
        return this.adRequestId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAdId() {
        return this.adId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getListPosition() {
        return this.listPosition;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getScreenName() {
        return this.screenName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getVerticalName() {
        return this.verticalName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getViewId() {
        return this.viewId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAdsSelectionId() {
        return this.adsSelectionId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final SfDisplayMetadata getDisplayMetadata() {
        return this.displayMetadata;
    }

    public final AdsEntity copy(String id2, String adRequestId, String adId, Integer listPosition, String screenName, String verticalName, String viewId, String adsSelectionId, SfDisplayMetadata displayMetadata, boolean isAdsLoaded, AdsSignalEventLogger.Companion.SfImpressionType sfImpressionType, boolean isVideoPlaying, long videoStartedAt, Integer itemPosition, String htmlContent) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(displayMetadata, "displayMetadata");
        Intrinsics.checkNotNullParameter(sfImpressionType, "sfImpressionType");
        return new AdsEntity(id2, adRequestId, adId, listPosition, screenName, verticalName, viewId, adsSelectionId, displayMetadata, isAdsLoaded, sfImpressionType, isVideoPlaying, videoStartedAt, itemPosition, htmlContent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdsEntity)) {
            return false;
        }
        AdsEntity adsEntity = (AdsEntity) other;
        return Intrinsics.areEqual(this.id, adsEntity.id) && Intrinsics.areEqual(this.adRequestId, adsEntity.adRequestId) && Intrinsics.areEqual(this.adId, adsEntity.adId) && Intrinsics.areEqual(this.listPosition, adsEntity.listPosition) && Intrinsics.areEqual(this.screenName, adsEntity.screenName) && Intrinsics.areEqual(this.verticalName, adsEntity.verticalName) && Intrinsics.areEqual(this.viewId, adsEntity.viewId) && Intrinsics.areEqual(this.adsSelectionId, adsEntity.adsSelectionId) && Intrinsics.areEqual(this.displayMetadata, adsEntity.displayMetadata) && this.isAdsLoaded == adsEntity.isAdsLoaded && this.sfImpressionType == adsEntity.sfImpressionType && this.isVideoPlaying == adsEntity.isVideoPlaying && this.videoStartedAt == adsEntity.videoStartedAt && Intrinsics.areEqual(this.itemPosition, adsEntity.itemPosition) && Intrinsics.areEqual(this.htmlContent, adsEntity.htmlContent);
    }

    public final String getAdId() {
        return this.adId;
    }

    public final String getAdRequestId() {
        return this.adRequestId;
    }

    public final String getAdsSelectionId() {
        return this.adsSelectionId;
    }

    public final SfDisplayMetadata getDisplayMetadata() {
        return this.displayMetadata;
    }

    public final String getHtmlContent() {
        return this.htmlContent;
    }

    public final String getId() {
        return this.id;
    }

    public final Integer getItemPosition() {
        return this.itemPosition;
    }

    public final Integer getListPosition() {
        return this.listPosition;
    }

    public final String getScreenName() {
        return this.screenName;
    }

    public final AdsSignalEventLogger.Companion.SfImpressionType getSfImpressionType() {
        return this.sfImpressionType;
    }

    public final String getVerticalName() {
        return this.verticalName;
    }

    public final long getVideoStartedAt() {
        return this.videoStartedAt;
    }

    public final String getViewId() {
        return this.viewId;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.adRequestId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.adId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.listPosition;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.screenName;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.verticalName;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.viewId;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.adsSelectionId;
        int iHashCode8 = (((((((((((iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.displayMetadata.hashCode()) * 31) + Boolean.hashCode(this.isAdsLoaded)) * 31) + this.sfImpressionType.hashCode()) * 31) + Boolean.hashCode(this.isVideoPlaying)) * 31) + Long.hashCode(this.videoStartedAt)) * 31;
        Integer num2 = this.itemPosition;
        int iHashCode9 = (iHashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str7 = this.htmlContent;
        return iHashCode9 + (str7 != null ? str7.hashCode() : 0);
    }

    public final boolean isAdsLoaded() {
        return this.isAdsLoaded;
    }

    public final boolean isVideoPlaying() {
        return this.isVideoPlaying;
    }

    public final void setAdId(String str) {
        this.adId = str;
    }

    public final void setAdRequestId(String str) {
        this.adRequestId = str;
    }

    public final void setAdsLoaded(boolean z10) {
        this.isAdsLoaded = z10;
    }

    public final void setAdsSelectionId(String str) {
        this.adsSelectionId = str;
    }

    public final void setDisplayMetadata(SfDisplayMetadata sfDisplayMetadata) {
        Intrinsics.checkNotNullParameter(sfDisplayMetadata, "<set-?>");
        this.displayMetadata = sfDisplayMetadata;
    }

    public final void setHtmlContent(String str) {
        this.htmlContent = str;
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final void setItemPosition(Integer num) {
        this.itemPosition = num;
    }

    public final void setListPosition(Integer num) {
        this.listPosition = num;
    }

    public final void setScreenName(String str) {
        this.screenName = str;
    }

    public final void setSfImpressionType(AdsSignalEventLogger.Companion.SfImpressionType sfImpressionType) {
        Intrinsics.checkNotNullParameter(sfImpressionType, "<set-?>");
        this.sfImpressionType = sfImpressionType;
    }

    public final void setVerticalName(String str) {
        this.verticalName = str;
    }

    public final void setVideoPlaying(boolean z10) {
        this.isVideoPlaying = z10;
    }

    public final void setVideoStartedAt(long j10) {
        this.videoStartedAt = j10;
    }

    public final void setViewId(String str) {
        this.viewId = str;
    }

    public String toString() {
        return "AdsEntity(id=" + this.id + ", adRequestId=" + this.adRequestId + ", adId=" + this.adId + ", listPosition=" + this.listPosition + ", screenName=" + this.screenName + ", verticalName=" + this.verticalName + ", viewId=" + this.viewId + ", adsSelectionId=" + this.adsSelectionId + ", displayMetadata=" + this.displayMetadata + ", isAdsLoaded=" + this.isAdsLoaded + ", sfImpressionType=" + this.sfImpressionType + ", isVideoPlaying=" + this.isVideoPlaying + ", videoStartedAt=" + this.videoStartedAt + ", itemPosition=" + this.itemPosition + ", htmlContent=" + this.htmlContent + ")";
    }

    public /* synthetic */ AdsEntity(String str, String str2, String str3, Integer num, String str4, String str5, String str6, String str7, SfDisplayMetadata sfDisplayMetadata, boolean z10, AdsSignalEventLogger.Companion.SfImpressionType sfImpressionType, boolean z11, long j10, Integer num2, String str8, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, num, str4, str5, str6, str7, sfDisplayMetadata, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? false : z10, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? AdsSignalEventLogger.Companion.SfImpressionType.BANNER : sfImpressionType, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? false : z11, (i10 & 4096) != 0 ? 0L : j10, (i10 & 8192) != 0 ? 0 : num2, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str8);
    }
}
