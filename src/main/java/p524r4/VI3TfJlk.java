package p524r4;

import com.paytm.android.pd.tomobilenew.viewmodels.N1vNRFSd;
import com.paytm.network.utils.RedirectTrail;
import java.util.HashSet;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.chat.content.model.ChannelCustomType;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class VI3TfJlk implements IJRDataModel {
    public static final String LIST_PURPOSE_SEARCH = "search";
    public static final String LIST_PURPOSE_SEE_ALL_CONTACT = "see_all_contact";
    public static final String LIST_PURPOSE_SEE_ALL_RECENT = "see_all_recent";
    public static final String SOURCE_CONTACTS_HEADER_SEARCH = "contacts_header_search_bar";
    public static final String SOURCE_CONTACT_ICON_CLICKED = "contact_icon_clicked";
    public static final String SOURCE_RECENTS_HEADER_SEARCH = "recents_header_search_bar";
    public static final String SOURCE_VIEW_ALL_CONTACTS = "view_all_contacts_to_mobile";
    public static final String SOURCE_VIEW_ALL_RECENTS = "view_all_recents_to_mobile";
    private final boolean contactsEnabled;
    private final HashSet<ChannelCustomType> customTypesForRecents;
    private final String entrySource;
    private final boolean isFromMT;
    private final boolean isLaunchedForResult;
    private final String listPurpose;
    private final AAnYcst listingType;
    private final String parentScreenName;
    private final int parentTabIndex;
    private final String pulseCategory;
    private final boolean showRecentTitleInZeroState;
    private final MPCChatSourceTracker source;
    private final N1vNRFSd vmStoreOwnerType;
    public static final MY3jR Companion = new MY3jR(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        ONLY_RECENTS,
        ONLY_CONTACTS,
        ALL;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<AAnYcst> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public VI3TfJlk(N1vNRFSd vmStoreOwnerType, String pulseCategory, int i10, String parentScreenName, AAnYcst listingType, String listPurpose, HashSet<ChannelCustomType> customTypesForRecents, boolean z10, MPCChatSourceTracker source, boolean z11, boolean z12, String entrySource, boolean z13) {
        Intrinsics.checkNotNullParameter(vmStoreOwnerType, "vmStoreOwnerType");
        Intrinsics.checkNotNullParameter(pulseCategory, "pulseCategory");
        Intrinsics.checkNotNullParameter(parentScreenName, "parentScreenName");
        Intrinsics.checkNotNullParameter(listingType, "listingType");
        Intrinsics.checkNotNullParameter(listPurpose, "listPurpose");
        Intrinsics.checkNotNullParameter(customTypesForRecents, "customTypesForRecents");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(entrySource, "entrySource");
        this.vmStoreOwnerType = vmStoreOwnerType;
        this.pulseCategory = pulseCategory;
        this.parentTabIndex = i10;
        this.parentScreenName = parentScreenName;
        this.listingType = listingType;
        this.listPurpose = listPurpose;
        this.customTypesForRecents = customTypesForRecents;
        this.showRecentTitleInZeroState = z10;
        this.source = source;
        this.isLaunchedForResult = z11;
        this.isFromMT = z12;
        this.entrySource = entrySource;
        this.contactsEnabled = z13;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VI3TfJlk copy$default(VI3TfJlk vI3TfJlk, N1vNRFSd n1vNRFSd, String str, int i10, String str2, AAnYcst aAnYcst, String str3, HashSet hashSet, boolean z10, MPCChatSourceTracker mPCChatSourceTracker, boolean z11, boolean z12, String str4, boolean z13, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            n1vNRFSd = vI3TfJlk.vmStoreOwnerType;
        }
        return vI3TfJlk.copy(n1vNRFSd, (i11 & 2) != 0 ? vI3TfJlk.pulseCategory : str, (i11 & 4) != 0 ? vI3TfJlk.parentTabIndex : i10, (i11 & 8) != 0 ? vI3TfJlk.parentScreenName : str2, (i11 & 16) != 0 ? vI3TfJlk.listingType : aAnYcst, (i11 & 32) != 0 ? vI3TfJlk.listPurpose : str3, (i11 & 64) != 0 ? vI3TfJlk.customTypesForRecents : hashSet, (i11 & 128) != 0 ? vI3TfJlk.showRecentTitleInZeroState : z10, (i11 & 256) != 0 ? vI3TfJlk.source : mPCChatSourceTracker, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? vI3TfJlk.isLaunchedForResult : z11, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? vI3TfJlk.isFromMT : z12, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? vI3TfJlk.entrySource : str4, (i11 & 4096) != 0 ? vI3TfJlk.contactsEnabled : z13);
    }

    public final N1vNRFSd component1() {
        return this.vmStoreOwnerType;
    }

    public final boolean component10() {
        return this.isLaunchedForResult;
    }

    public final boolean component11() {
        return this.isFromMT;
    }

    public final String component12() {
        return this.entrySource;
    }

    public final boolean component13() {
        return this.contactsEnabled;
    }

    public final String component2() {
        return this.pulseCategory;
    }

    public final int component3() {
        return this.parentTabIndex;
    }

    public final String component4() {
        return this.parentScreenName;
    }

    public final AAnYcst component5() {
        return this.listingType;
    }

    public final String component6() {
        return this.listPurpose;
    }

    public final HashSet<ChannelCustomType> component7() {
        return this.customTypesForRecents;
    }

    public final boolean component8() {
        return this.showRecentTitleInZeroState;
    }

    public final MPCChatSourceTracker component9() {
        return this.source;
    }

    public final VI3TfJlk copy(N1vNRFSd vmStoreOwnerType, String pulseCategory, int i10, String parentScreenName, AAnYcst listingType, String listPurpose, HashSet<ChannelCustomType> customTypesForRecents, boolean z10, MPCChatSourceTracker source, boolean z11, boolean z12, String entrySource, boolean z13) {
        Intrinsics.checkNotNullParameter(vmStoreOwnerType, "vmStoreOwnerType");
        Intrinsics.checkNotNullParameter(pulseCategory, "pulseCategory");
        Intrinsics.checkNotNullParameter(parentScreenName, "parentScreenName");
        Intrinsics.checkNotNullParameter(listingType, "listingType");
        Intrinsics.checkNotNullParameter(listPurpose, "listPurpose");
        Intrinsics.checkNotNullParameter(customTypesForRecents, "customTypesForRecents");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(entrySource, "entrySource");
        return new VI3TfJlk(vmStoreOwnerType, pulseCategory, i10, parentScreenName, listingType, listPurpose, customTypesForRecents, z10, source, z11, z12, entrySource, z13);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VI3TfJlk)) {
            return false;
        }
        VI3TfJlk vI3TfJlk = (VI3TfJlk) obj;
        return this.vmStoreOwnerType == vI3TfJlk.vmStoreOwnerType && Intrinsics.areEqual(this.pulseCategory, vI3TfJlk.pulseCategory) && this.parentTabIndex == vI3TfJlk.parentTabIndex && Intrinsics.areEqual(this.parentScreenName, vI3TfJlk.parentScreenName) && this.listingType == vI3TfJlk.listingType && Intrinsics.areEqual(this.listPurpose, vI3TfJlk.listPurpose) && Intrinsics.areEqual(this.customTypesForRecents, vI3TfJlk.customTypesForRecents) && this.showRecentTitleInZeroState == vI3TfJlk.showRecentTitleInZeroState && Intrinsics.areEqual(this.source, vI3TfJlk.source) && this.isLaunchedForResult == vI3TfJlk.isLaunchedForResult && this.isFromMT == vI3TfJlk.isFromMT && Intrinsics.areEqual(this.entrySource, vI3TfJlk.entrySource) && this.contactsEnabled == vI3TfJlk.contactsEnabled;
    }

    public final boolean getContactsEnabled() {
        return this.contactsEnabled;
    }

    public final HashSet<ChannelCustomType> getCustomTypesForRecents() {
        return this.customTypesForRecents;
    }

    public final String getEntrySource() {
        return this.entrySource;
    }

    public final String getListPurpose() {
        return this.listPurpose;
    }

    public final AAnYcst getListingType() {
        return this.listingType;
    }

    public final String getParentScreenName() {
        return this.parentScreenName;
    }

    public final int getParentTabIndex() {
        return this.parentTabIndex;
    }

    public final String getPulseCategory() {
        return this.pulseCategory;
    }

    public final boolean getShowRecentTitleInZeroState() {
        return this.showRecentTitleInZeroState;
    }

    public final MPCChatSourceTracker getSource() {
        return this.source;
    }

    public final N1vNRFSd getVmStoreOwnerType() {
        return this.vmStoreOwnerType;
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.vmStoreOwnerType.hashCode() * 31) + this.pulseCategory.hashCode()) * 31) + Integer.hashCode(this.parentTabIndex)) * 31) + this.parentScreenName.hashCode()) * 31) + this.listingType.hashCode()) * 31) + this.listPurpose.hashCode()) * 31) + this.customTypesForRecents.hashCode()) * 31) + Boolean.hashCode(this.showRecentTitleInZeroState)) * 31) + this.source.hashCode()) * 31) + Boolean.hashCode(this.isLaunchedForResult)) * 31) + Boolean.hashCode(this.isFromMT)) * 31) + this.entrySource.hashCode()) * 31) + Boolean.hashCode(this.contactsEnabled);
    }

    public final boolean isFromMT() {
        return this.isFromMT;
    }

    public final boolean isLaunchedForResult() {
        return this.isLaunchedForResult;
    }

    public String toString() {
        return "MPDSearchListConfig(vmStoreOwnerType=" + this.vmStoreOwnerType + ", pulseCategory=" + this.pulseCategory + ", parentTabIndex=" + this.parentTabIndex + ", parentScreenName=" + this.parentScreenName + ", listingType=" + this.listingType + ", listPurpose=" + this.listPurpose + ", customTypesForRecents=" + this.customTypesForRecents + ", showRecentTitleInZeroState=" + this.showRecentTitleInZeroState + ", source=" + this.source + ", isLaunchedForResult=" + this.isLaunchedForResult + ", isFromMT=" + this.isFromMT + ", entrySource=" + this.entrySource + ", contactsEnabled=" + this.contactsEnabled + ")";
    }

    public /* synthetic */ VI3TfJlk(N1vNRFSd n1vNRFSd, String str, int i10, String str2, AAnYcst aAnYcst, String str3, HashSet hashSet, boolean z10, MPCChatSourceTracker mPCChatSourceTracker, boolean z11, boolean z12, String str4, boolean z13, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(n1vNRFSd, (i11 & 2) != 0 ? "" : str, (i11 & 4) != 0 ? -1 : i10, (i11 & 8) != 0 ? "" : str2, (i11 & 16) != 0 ? AAnYcst.ONLY_RECENTS : aAnYcst, (i11 & 32) != 0 ? "" : str3, hashSet, (i11 & 128) != 0 ? false : z10, mPCChatSourceTracker, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? false : z11, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? true : z12, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? "" : str4, (i11 & 4096) != 0 ? true : z13);
    }
}
