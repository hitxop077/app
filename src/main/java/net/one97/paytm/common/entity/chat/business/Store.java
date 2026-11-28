package net.one97.paytm.common.entity.chat.business;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b#\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jz\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010'J\u0013\u0010(\u001a\u00020\u00072\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013¨\u0006-"}, d2 = {"Lnet/one97/paytm/common/entity/chat/business/Store;", "", "address", "Lnet/one97/paytm/common/entity/chat/business/Address;", "chatChannelId", "", "chatEnabled", "", "id", "kybId", "logoUrl", "name", "shopId", "type", "<init>", "(Lnet/one97/paytm/common/entity/chat/business/Address;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAddress", "()Lnet/one97/paytm/common/entity/chat/business/Address;", "getChatChannelId", "()Ljava/lang/String;", "getChatEnabled", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getId", "getKybId", "getLogoUrl", "getName", "getShopId", "getType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Lnet/one97/paytm/common/entity/chat/business/Address;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lnet/one97/paytm/common/entity/chat/business/Store;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Store {
    private final Address address;
    private final String chatChannelId;
    private final Boolean chatEnabled;
    private final String id;
    private final String kybId;
    private final String logoUrl;
    private final String name;
    private final String shopId;
    private final String type;

    public Store(Address address, String str, Boolean bool, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.address = address;
        this.chatChannelId = str;
        this.chatEnabled = bool;
        this.id = str2;
        this.kybId = str3;
        this.logoUrl = str4;
        this.name = str5;
        this.shopId = str6;
        this.type = str7;
    }

    public static /* synthetic */ Store copy$default(Store store, Address address, String str, Boolean bool, String str2, String str3, String str4, String str5, String str6, String str7, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            address = store.address;
        }
        if ((i10 & 2) != 0) {
            str = store.chatChannelId;
        }
        if ((i10 & 4) != 0) {
            bool = store.chatEnabled;
        }
        if ((i10 & 8) != 0) {
            str2 = store.id;
        }
        if ((i10 & 16) != 0) {
            str3 = store.kybId;
        }
        if ((i10 & 32) != 0) {
            str4 = store.logoUrl;
        }
        if ((i10 & 64) != 0) {
            str5 = store.name;
        }
        if ((i10 & 128) != 0) {
            str6 = store.shopId;
        }
        if ((i10 & 256) != 0) {
            str7 = store.type;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str4;
        String str11 = str5;
        String str12 = str3;
        Boolean bool2 = bool;
        return store.copy(address, str, bool2, str2, str12, str10, str11, str8, str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Address getAddress() {
        return this.address;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getChatChannelId() {
        return this.chatChannelId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getChatEnabled() {
        return this.chatEnabled;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getKybId() {
        return this.kybId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLogoUrl() {
        return this.logoUrl;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getShopId() {
        return this.shopId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final Store copy(Address address, String chatChannelId, Boolean chatEnabled, String id2, String kybId, String logoUrl, String name, String shopId, String type) {
        return new Store(address, chatChannelId, chatEnabled, id2, kybId, logoUrl, name, shopId, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Store)) {
            return false;
        }
        Store store = (Store) other;
        return Intrinsics.areEqual(this.address, store.address) && Intrinsics.areEqual(this.chatChannelId, store.chatChannelId) && Intrinsics.areEqual(this.chatEnabled, store.chatEnabled) && Intrinsics.areEqual(this.id, store.id) && Intrinsics.areEqual(this.kybId, store.kybId) && Intrinsics.areEqual(this.logoUrl, store.logoUrl) && Intrinsics.areEqual(this.name, store.name) && Intrinsics.areEqual(this.shopId, store.shopId) && Intrinsics.areEqual(this.type, store.type);
    }

    public final Address getAddress() {
        return this.address;
    }

    public final String getChatChannelId() {
        return this.chatChannelId;
    }

    public final Boolean getChatEnabled() {
        return this.chatEnabled;
    }

    public final String getId() {
        return this.id;
    }

    public final String getKybId() {
        return this.kybId;
    }

    public final String getLogoUrl() {
        return this.logoUrl;
    }

    public final String getName() {
        return this.name;
    }

    public final String getShopId() {
        return this.shopId;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        Address address = this.address;
        int iHashCode = (address == null ? 0 : address.hashCode()) * 31;
        String str = this.chatChannelId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.chatEnabled;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.id;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.kybId;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.logoUrl;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.name;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.shopId;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.type;
        return iHashCode8 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        return "Store(address=" + this.address + ", chatChannelId=" + this.chatChannelId + ", chatEnabled=" + this.chatEnabled + ", id=" + this.id + ", kybId=" + this.kybId + ", logoUrl=" + this.logoUrl + ", name=" + this.name + ", shopId=" + this.shopId + ", type=" + this.type + ")";
    }
}
