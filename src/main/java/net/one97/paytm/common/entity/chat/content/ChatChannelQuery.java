package net.one97.paytm.common.entity.chat.content;

import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.chat.content.model.ChannelCustomType;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u00012B\u007f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u000b\u0012\u0006\u0010\u0011\u001a\u00020\u000b\u0012\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u000b¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010(\u001a\u00020\u00002\u0017\u0010)\u001a\u0013\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,0*¢\u0006\u0002\b-J\b\u0010.\u001a\u00020\u0003H\u0016J\u0013\u0010/\u001a\u00020\u000b2\b\u00100\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u00101\u001a\u00020\bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000e\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001fR\u0011\u0010\u000f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001fR\u0011\u0010\u0010\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u001fR\u0011\u0010\u0011\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001fR\u001d\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0013¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0014\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001f¨\u00063"}, d2 = {"Lnet/one97/paytm/common/entity/chat/content/ChatChannelQuery;", "", "searchQuery", "", "customTypes", "", "Lnet/one97/paytm/common/entity/chat/content/model/ChannelCustomType;", "limit", "", CJRConstants.PAGE_SIZE, "enablePlaceholder", "", "fromTimestamp", "", "shouldFetchLastMessage", "shouldShowIndianCountryCode", "isFromChat", "getPinnedChannelsOnly", "customTypeWithWeights", "", "showPinnedChatsOnTop", "<init>", "(Ljava/lang/String;Ljava/util/Set;IIZJZZZZLjava/util/Map;Z)V", "getSearchQuery", "()Ljava/lang/String;", "getCustomTypes", "()Ljava/util/Set;", "getLimit", "()I", "getPageSize", "getEnablePlaceholder", "()Z", "getFromTimestamp", "()J", "getShouldFetchLastMessage", "getShouldShowIndianCountryCode", "getGetPinnedChannelsOnly", "getCustomTypeWithWeights", "()Ljava/util/Map;", "getShowPinnedChatsOnTop", "updateAndGet", "builder", "Lkotlin/Function1;", "Lnet/one97/paytm/common/entity/chat/content/ChatChannelQuery$Builder;", "", "Lkotlin/ExtensionFunctionType;", "toString", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "Builder", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ChatChannelQuery {
    private final Map<String, Integer> customTypeWithWeights;
    private final Set<ChannelCustomType> customTypes;
    private final boolean enablePlaceholder;
    private final long fromTimestamp;
    private final boolean getPinnedChannelsOnly;
    private final boolean isFromChat;
    private final int limit;
    private final int pageSize;
    private final String searchQuery;
    private final boolean shouldFetchLastMessage;
    private final boolean shouldShowIndianCountryCode;
    private final boolean showPinnedChatsOnTop;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0005J\u0014\u0010\u0019\u001a\u00020\u00002\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u001f\u0010\u0019\u001a\u00020\u00002\u0012\u0010\u001a\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u001b\"\u00020\b¢\u0006\u0002\u0010\u001cJ\u000e\u0010\u001d\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\u001f\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\rJ\u000e\u0010!\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\rJ\u000e\u0010\"\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010#\u001a\u00020\u00002\u0006\u0010$\u001a\u00020\rJ\u000e\u0010%\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\rJ\u001a\u0010'\u001a\u00020\u00002\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\u0014J\u000e\u0010(\u001a\u00020\u00002\u0006\u0010)\u001a\u00020\rJ\u000e\u0010*\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\rJ\u0006\u0010+\u001a\u00020,R\u0012\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0012\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0015\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0016\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lnet/one97/paytm/common/entity/chat/content/ChatChannelQuery$Builder;", "", "<init>", "()V", "searchQuery", "", "customTypes", "", "Lnet/one97/paytm/common/entity/chat/content/model/ChannelCustomType;", "limit", "", CJRConstants.PAGE_SIZE, "enablePlaceholder", "", "isFromChat", "fromTimestamp", "", "shouldFetchLastMessage", "shouldShowIndianCountryCode", "customTypeWithWeights", "", "getPinnedChannelsOnly", "showPinnedChatsOnTop", "setSearchQuery", SFMiYa.INTENT_QUERY, "setCustomTypes", "types", "", "([Lnet/one97/paytm/common/entity/chat/content/model/ChannelCustomType;)Lnet/one97/paytm/common/entity/chat/content/ChatChannelQuery$Builder;", "setLimit", "setPageSize", "setEnablePlaceholder", "enable", "setIsFromChat", "setFromTimestamp", "setShouldFetchLastMessage", "shouldFetch", "setShouldShowIndianCountryCode", "shouldShow", "setCustomTypeWithWeights", "setPinnedChannelsOnly", "getPinnedOnly", "setShowPinnedChannelsOnTop", "build", "Lnet/one97/paytm/common/entity/chat/content/ChatChannelQuery;", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Builder {
        public /* synthetic */ boolean getPinnedChannelsOnly;
        public /* synthetic */ boolean isFromChat;
        public /* synthetic */ boolean shouldFetchLastMessage;
        public /* synthetic */ String searchQuery = "";
        public /* synthetic */ Set<? extends ChannelCustomType> customTypes = SetsKt.setOf((Object[]) new ChannelCustomType[]{ChannelCustomType.Customer.INSTANCE, ChannelCustomType.Merchant.INSTANCE, ChannelCustomType.Bank.INSTANCE, ChannelCustomType.UPI.INSTANCE});
        public /* synthetic */ int limit = 10;
        public /* synthetic */ int pageSize = 10;
        public /* synthetic */ boolean enablePlaceholder = true;
        public /* synthetic */ long fromTimestamp = -1;
        public /* synthetic */ boolean shouldShowIndianCountryCode = true;
        public /* synthetic */ Map<String, Integer> customTypeWithWeights = MapsKt.emptyMap();
        public /* synthetic */ boolean showPinnedChatsOnTop = true;

        public final ChatChannelQuery build() throws IllegalStateException {
            if (this.limit < 0) {
                throw new IllegalStateException("Limit should not be zero or negative value.");
            }
            if (this.pageSize < 0) {
                throw new IllegalStateException("Page size should not be zero or negative value.");
            }
            return new ChatChannelQuery(StringsKt.trim((CharSequence) this.searchQuery).toString(), this.customTypes, this.limit, this.pageSize, this.enablePlaceholder, this.fromTimestamp, this.shouldFetchLastMessage, this.shouldShowIndianCountryCode, this.isFromChat, this.getPinnedChannelsOnly, this.customTypeWithWeights, this.showPinnedChatsOnTop, null);
        }

        public final Builder setCustomTypeWithWeights(Map<String, Integer> customTypeWithWeights) {
            Intrinsics.checkNotNullParameter(customTypeWithWeights, "customTypeWithWeights");
            this.customTypeWithWeights = customTypeWithWeights;
            return this;
        }

        public final Builder setCustomTypes(Set<? extends ChannelCustomType> types) {
            Intrinsics.checkNotNullParameter(types, "types");
            this.customTypes = types;
            return this;
        }

        public final Builder setEnablePlaceholder(boolean enable) {
            this.enablePlaceholder = enable;
            return this;
        }

        public final Builder setFromTimestamp(long fromTimestamp) {
            this.fromTimestamp = fromTimestamp;
            return this;
        }

        public final Builder setIsFromChat(boolean isFromChat) {
            this.isFromChat = isFromChat;
            return this;
        }

        public final Builder setLimit(int limit) {
            this.limit = limit;
            return this;
        }

        public final Builder setPageSize(int pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        public final Builder setPinnedChannelsOnly(boolean getPinnedOnly) {
            this.getPinnedChannelsOnly = getPinnedOnly;
            return this;
        }

        public final Builder setSearchQuery(String query) {
            Intrinsics.checkNotNullParameter(query, "query");
            this.searchQuery = query;
            return this;
        }

        public final Builder setShouldFetchLastMessage(boolean shouldFetch) {
            this.shouldFetchLastMessage = shouldFetch;
            return this;
        }

        public final Builder setShouldShowIndianCountryCode(boolean shouldShow) {
            this.shouldShowIndianCountryCode = shouldShow;
            return this;
        }

        public final Builder setShowPinnedChannelsOnTop(boolean showPinnedChatsOnTop) {
            this.showPinnedChatsOnTop = showPinnedChatsOnTop;
            return this;
        }

        public final Builder setCustomTypes(ChannelCustomType... types) {
            Intrinsics.checkNotNullParameter(types, "types");
            this.customTypes = ArraysKt.toSet(types);
            return this;
        }
    }

    public /* synthetic */ ChatChannelQuery(String str, Set set, int i10, int i11, boolean z10, long j10, boolean z11, boolean z12, boolean z13, boolean z14, Map map, boolean z15, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, set, i10, i11, z10, j10, z11, z12, z13, z14, map, z15);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatChannelQuery)) {
            return false;
        }
        ChatChannelQuery chatChannelQuery = (ChatChannelQuery) other;
        return Intrinsics.areEqual(this.searchQuery, chatChannelQuery.searchQuery) && Intrinsics.areEqual(this.customTypes, chatChannelQuery.customTypes) && this.limit == chatChannelQuery.limit && this.pageSize == chatChannelQuery.pageSize && this.enablePlaceholder == chatChannelQuery.enablePlaceholder && this.fromTimestamp == chatChannelQuery.fromTimestamp && this.shouldFetchLastMessage == chatChannelQuery.shouldFetchLastMessage && Intrinsics.areEqual(this.customTypeWithWeights, chatChannelQuery.customTypeWithWeights) && this.getPinnedChannelsOnly == chatChannelQuery.getPinnedChannelsOnly && this.showPinnedChatsOnTop == chatChannelQuery.showPinnedChatsOnTop;
    }

    public final Map<String, Integer> getCustomTypeWithWeights() {
        return this.customTypeWithWeights;
    }

    public final Set<ChannelCustomType> getCustomTypes() {
        return this.customTypes;
    }

    public final boolean getEnablePlaceholder() {
        return this.enablePlaceholder;
    }

    public final long getFromTimestamp() {
        return this.fromTimestamp;
    }

    public final boolean getGetPinnedChannelsOnly() {
        return this.getPinnedChannelsOnly;
    }

    public final int getLimit() {
        return this.limit;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    public final String getSearchQuery() {
        return this.searchQuery;
    }

    public final boolean getShouldFetchLastMessage() {
        return this.shouldFetchLastMessage;
    }

    public final boolean getShouldShowIndianCountryCode() {
        return this.shouldShowIndianCountryCode;
    }

    public final boolean getShowPinnedChatsOnTop() {
        return this.showPinnedChatsOnTop;
    }

    public int hashCode() {
        return (((((((((((((((((this.searchQuery.hashCode() * 31) + this.customTypes.hashCode()) * 31) + this.limit) * 31) + this.pageSize) * 31) + Boolean.hashCode(this.enablePlaceholder)) * 31) + Long.hashCode(this.fromTimestamp)) * 31) + Boolean.hashCode(this.shouldFetchLastMessage)) * 31) + this.customTypeWithWeights.hashCode()) * 31) + Boolean.hashCode(this.getPinnedChannelsOnly)) * 31) + Boolean.hashCode(this.showPinnedChatsOnTop);
    }

    /* JADX INFO: renamed from: isFromChat, reason: from getter */
    public final boolean getIsFromChat() {
        return this.isFromChat;
    }

    public String toString() {
        String str = this.searchQuery;
        Set<ChannelCustomType> set = this.customTypes;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it2 = set.iterator();
        while (it2.hasNext()) {
            CollectionsKt.addAll(arrayList, ((ChannelCustomType) it2.next()).getTypes());
        }
        return "Query(searchQuery=" + str + ",customTypes=" + arrayList + ",limit=" + this.limit + ",pageSize=" + this.pageSize + ",enablePlaceholder=" + this.enablePlaceholder + ",fromTimeStamp=" + this.fromTimestamp + ",shouldFetchLastMessage=" + this.shouldFetchLastMessage + ", shouldShowIndianCountryCode=" + this.shouldShowIndianCountryCode + ", getPinnedChannelOnly=" + this.getPinnedChannelsOnly + ", showPinnedChatsOnTop=" + this.showPinnedChatsOnTop + ")";
    }

    public final ChatChannelQuery updateAndGet(Function1<? super Builder, Unit> builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Builder builder2 = new Builder();
        builder2.searchQuery = this.searchQuery;
        builder2.customTypes = this.customTypes;
        builder2.limit = this.limit;
        builder2.pageSize = this.pageSize;
        builder2.enablePlaceholder = this.enablePlaceholder;
        builder2.fromTimestamp = this.fromTimestamp;
        builder2.shouldFetchLastMessage = this.shouldFetchLastMessage;
        builder2.shouldShowIndianCountryCode = this.shouldShowIndianCountryCode;
        builder2.customTypeWithWeights = this.customTypeWithWeights;
        builder2.getPinnedChannelsOnly = this.getPinnedChannelsOnly;
        builder2.showPinnedChatsOnTop = this.showPinnedChatsOnTop;
        builder.invoke(builder2);
        return builder2.build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ChatChannelQuery(String str, Set<? extends ChannelCustomType> set, int i10, int i11, boolean z10, long j10, boolean z11, boolean z12, boolean z13, boolean z14, Map<String, Integer> map, boolean z15) {
        this.searchQuery = str;
        this.customTypes = set;
        this.limit = i10;
        this.pageSize = i11;
        this.enablePlaceholder = z10;
        this.fromTimestamp = j10;
        this.shouldFetchLastMessage = z11;
        this.shouldShowIndianCountryCode = z12;
        this.isFromChat = z13;
        this.getPinnedChannelsOnly = z14;
        this.customTypeWithWeights = map;
        this.showPinnedChatsOnTop = z15;
    }

    public /* synthetic */ ChatChannelQuery(String str, Set set, int i10, int i11, boolean z10, long j10, boolean z11, boolean z12, boolean z13, boolean z14, Map map, boolean z15, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, set, i10, i11, z10, j10, z11, z12, z13, z14, (i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? MapsKt.emptyMap() : map, (i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? true : z15);
    }
}
