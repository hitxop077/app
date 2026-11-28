package net.one97.paytm.common.entity.pd;

import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.chat.content.model.ChannelCustomType;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002IJB¿\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\n\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\n\u0012\b\b\u0002\u0010\u0015\u001a\u00020\n\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\u0019\u00104\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bHÆ\u0003J\t\u00105\u001a\u00020\nHÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00107\u001a\u00020\nHÆ\u0003J\t\u00108\u001a\u00020\nHÆ\u0003J\u000f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fHÆ\u0003J\t\u0010:\u001a\u00020\u0012HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010<\u001a\u00020\nHÆ\u0003J\t\u0010=\u001a\u00020\nHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003JË\u0001\u0010B\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0018\b\u0002\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0014\u001a\u00020\n2\b\b\u0002\u0010\u0015\u001a\u00020\n2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010C\u001a\u00020\n2\b\u0010D\u001a\u0004\u0018\u00010EHÖ\u0003J\t\u0010F\u001a\u00020GHÖ\u0001J\t\u0010H\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR!\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001eR\u0011\u0010\f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b%\u0010#R\u0011\u0010\r\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b&\u0010#R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001eR\u0011\u0010\u0014\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b,\u0010#R\u0011\u0010\u0015\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010#R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001eR\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001eR\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001e¨\u0006K"}, d2 = {"Lnet/one97/paytm/common/entity/pd/MPDSearchConfig;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "screenName", "", "category", "customTypes", "Ljava/util/HashSet;", "Lnet/one97/paytm/common/entity/chat/content/model/ChannelCustomType;", "Lkotlin/collections/HashSet;", "showEmptyQueryRecentTitle", "", "searchHintText", "showUnreadCount", "showMuteIcon", "longPressItems", "", "Lnet/one97/paytm/common/entity/pd/MPDSearchConfig$LongPressItem;", "datePlacement", "Lnet/one97/paytm/common/entity/pd/MPDSearchConfig$DatePlacement;", "recentTitle", "fullScreenSheet", "isFromChat", "source", "Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;", "deeplinkSource", "sfUrl", "headerTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/HashSet;ZLjava/lang/String;ZZLjava/util/List;Lnet/one97/paytm/common/entity/pd/MPDSearchConfig$DatePlacement;Ljava/lang/String;ZZLnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getScreenName", "()Ljava/lang/String;", "getCategory", "getCustomTypes", "()Ljava/util/HashSet;", "getShowEmptyQueryRecentTitle", "()Z", "getSearchHintText", "getShowUnreadCount", "getShowMuteIcon", "getLongPressItems", "()Ljava/util/List;", "getDatePlacement", "()Lnet/one97/paytm/common/entity/pd/MPDSearchConfig$DatePlacement;", "getRecentTitle", "getFullScreenSheet", "getSource", "()Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;", "getDeeplinkSource", "getSfUrl", "getHeaderTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "LongPressItem", "DatePlacement", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MPDSearchConfig implements IJRDataModel {
    private final String category;
    private final HashSet<ChannelCustomType> customTypes;
    private final DatePlacement datePlacement;
    private final String deeplinkSource;
    private final boolean fullScreenSheet;
    private final String headerTitle;
    private final boolean isFromChat;
    private final List<LongPressItem> longPressItems;
    private final String recentTitle;
    private final String screenName;
    private final String searchHintText;
    private final String sfUrl;
    private final boolean showEmptyQueryRecentTitle;
    private final boolean showMuteIcon;
    private final boolean showUnreadCount;
    private final MPCChatSourceTracker source;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lnet/one97/paytm/common/entity/pd/MPDSearchConfig$DatePlacement;", "", "<init>", "(Ljava/lang/String;I)V", "INLINE_WITH_MESSAGE", "END_OF_TITLE", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum DatePlacement {
        INLINE_WITH_MESSAGE,
        END_OF_TITLE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<DatePlacement> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lnet/one97/paytm/common/entity/pd/MPDSearchConfig$LongPressItem;", "", "<init>", "(Ljava/lang/String;I)V", "PIN", "MUTE", "DELETE", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum LongPressItem {
        PIN,
        MUTE,
        DELETE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<LongPressItem> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MPDSearchConfig(String screenName, String category, HashSet<ChannelCustomType> customTypes, boolean z10, String str, boolean z11, boolean z12, List<? extends LongPressItem> longPressItems, DatePlacement datePlacement, String str2, boolean z13, boolean z14, MPCChatSourceTracker mPCChatSourceTracker, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(customTypes, "customTypes");
        Intrinsics.checkNotNullParameter(longPressItems, "longPressItems");
        Intrinsics.checkNotNullParameter(datePlacement, "datePlacement");
        this.screenName = screenName;
        this.category = category;
        this.customTypes = customTypes;
        this.showEmptyQueryRecentTitle = z10;
        this.searchHintText = str;
        this.showUnreadCount = z11;
        this.showMuteIcon = z12;
        this.longPressItems = longPressItems;
        this.datePlacement = datePlacement;
        this.recentTitle = str2;
        this.fullScreenSheet = z13;
        this.isFromChat = z14;
        this.source = mPCChatSourceTracker;
        this.deeplinkSource = str3;
        this.sfUrl = str4;
        this.headerTitle = str5;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getScreenName() {
        return this.screenName;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getRecentTitle() {
        return this.recentTitle;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getFullScreenSheet() {
        return this.fullScreenSheet;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getIsFromChat() {
        return this.isFromChat;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final MPCChatSourceTracker getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getDeeplinkSource() {
        return this.deeplinkSource;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getSfUrl() {
        return this.sfUrl;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getHeaderTitle() {
        return this.headerTitle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    public final HashSet<ChannelCustomType> component3() {
        return this.customTypes;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getShowEmptyQueryRecentTitle() {
        return this.showEmptyQueryRecentTitle;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSearchHintText() {
        return this.searchHintText;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getShowUnreadCount() {
        return this.showUnreadCount;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getShowMuteIcon() {
        return this.showMuteIcon;
    }

    public final List<LongPressItem> component8() {
        return this.longPressItems;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final DatePlacement getDatePlacement() {
        return this.datePlacement;
    }

    public final MPDSearchConfig copy(String screenName, String category, HashSet<ChannelCustomType> customTypes, boolean showEmptyQueryRecentTitle, String searchHintText, boolean showUnreadCount, boolean showMuteIcon, List<? extends LongPressItem> longPressItems, DatePlacement datePlacement, String recentTitle, boolean fullScreenSheet, boolean isFromChat, MPCChatSourceTracker source, String deeplinkSource, String sfUrl, String headerTitle) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(customTypes, "customTypes");
        Intrinsics.checkNotNullParameter(longPressItems, "longPressItems");
        Intrinsics.checkNotNullParameter(datePlacement, "datePlacement");
        return new MPDSearchConfig(screenName, category, customTypes, showEmptyQueryRecentTitle, searchHintText, showUnreadCount, showMuteIcon, longPressItems, datePlacement, recentTitle, fullScreenSheet, isFromChat, source, deeplinkSource, sfUrl, headerTitle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MPDSearchConfig)) {
            return false;
        }
        MPDSearchConfig mPDSearchConfig = (MPDSearchConfig) other;
        return Intrinsics.areEqual(this.screenName, mPDSearchConfig.screenName) && Intrinsics.areEqual(this.category, mPDSearchConfig.category) && Intrinsics.areEqual(this.customTypes, mPDSearchConfig.customTypes) && this.showEmptyQueryRecentTitle == mPDSearchConfig.showEmptyQueryRecentTitle && Intrinsics.areEqual(this.searchHintText, mPDSearchConfig.searchHintText) && this.showUnreadCount == mPDSearchConfig.showUnreadCount && this.showMuteIcon == mPDSearchConfig.showMuteIcon && Intrinsics.areEqual(this.longPressItems, mPDSearchConfig.longPressItems) && this.datePlacement == mPDSearchConfig.datePlacement && Intrinsics.areEqual(this.recentTitle, mPDSearchConfig.recentTitle) && this.fullScreenSheet == mPDSearchConfig.fullScreenSheet && this.isFromChat == mPDSearchConfig.isFromChat && Intrinsics.areEqual(this.source, mPDSearchConfig.source) && Intrinsics.areEqual(this.deeplinkSource, mPDSearchConfig.deeplinkSource) && Intrinsics.areEqual(this.sfUrl, mPDSearchConfig.sfUrl) && Intrinsics.areEqual(this.headerTitle, mPDSearchConfig.headerTitle);
    }

    public final String getCategory() {
        return this.category;
    }

    public final HashSet<ChannelCustomType> getCustomTypes() {
        return this.customTypes;
    }

    public final DatePlacement getDatePlacement() {
        return this.datePlacement;
    }

    public final String getDeeplinkSource() {
        return this.deeplinkSource;
    }

    public final boolean getFullScreenSheet() {
        return this.fullScreenSheet;
    }

    public final String getHeaderTitle() {
        return this.headerTitle;
    }

    public final List<LongPressItem> getLongPressItems() {
        return this.longPressItems;
    }

    public final String getRecentTitle() {
        return this.recentTitle;
    }

    public final String getScreenName() {
        return this.screenName;
    }

    public final String getSearchHintText() {
        return this.searchHintText;
    }

    public final String getSfUrl() {
        return this.sfUrl;
    }

    public final boolean getShowEmptyQueryRecentTitle() {
        return this.showEmptyQueryRecentTitle;
    }

    public final boolean getShowMuteIcon() {
        return this.showMuteIcon;
    }

    public final boolean getShowUnreadCount() {
        return this.showUnreadCount;
    }

    public final MPCChatSourceTracker getSource() {
        return this.source;
    }

    public int hashCode() {
        int iHashCode = ((((((this.screenName.hashCode() * 31) + this.category.hashCode()) * 31) + this.customTypes.hashCode()) * 31) + Boolean.hashCode(this.showEmptyQueryRecentTitle)) * 31;
        String str = this.searchHintText;
        int iHashCode2 = (((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.showUnreadCount)) * 31) + Boolean.hashCode(this.showMuteIcon)) * 31) + this.longPressItems.hashCode()) * 31) + this.datePlacement.hashCode()) * 31;
        String str2 = this.recentTitle;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.fullScreenSheet)) * 31) + Boolean.hashCode(this.isFromChat)) * 31;
        MPCChatSourceTracker mPCChatSourceTracker = this.source;
        int iHashCode4 = (iHashCode3 + (mPCChatSourceTracker == null ? 0 : mPCChatSourceTracker.hashCode())) * 31;
        String str3 = this.deeplinkSource;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.sfUrl;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.headerTitle;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    public final boolean isFromChat() {
        return this.isFromChat;
    }

    public String toString() {
        return "MPDSearchConfig(screenName=" + this.screenName + ", category=" + this.category + ", customTypes=" + this.customTypes + ", showEmptyQueryRecentTitle=" + this.showEmptyQueryRecentTitle + ", searchHintText=" + this.searchHintText + ", showUnreadCount=" + this.showUnreadCount + ", showMuteIcon=" + this.showMuteIcon + ", longPressItems=" + this.longPressItems + ", datePlacement=" + this.datePlacement + ", recentTitle=" + this.recentTitle + ", fullScreenSheet=" + this.fullScreenSheet + ", isFromChat=" + this.isFromChat + ", source=" + this.source + ", deeplinkSource=" + this.deeplinkSource + ", sfUrl=" + this.sfUrl + ", headerTitle=" + this.headerTitle + ")";
    }

    public /* synthetic */ MPDSearchConfig(String str, String str2, HashSet hashSet, boolean z10, String str3, boolean z11, boolean z12, List list, DatePlacement datePlacement, String str4, boolean z13, boolean z14, MPCChatSourceTracker mPCChatSourceTracker, String str5, String str6, String str7, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, hashSet, z10, str3, (i10 & 32) != 0 ? false : z11, (i10 & 64) != 0 ? false : z12, (i10 & 128) != 0 ? CollectionsKt.listOf(LongPressItem.PIN) : list, (i10 & 256) != 0 ? DatePlacement.INLINE_WITH_MESSAGE : datePlacement, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str4, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? false : z13, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? false : z14, (i10 & 4096) != 0 ? null : mPCChatSourceTracker, (i10 & 8192) != 0 ? null : str5, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str6, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : str7);
    }
}
