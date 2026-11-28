package com.paytm.network;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkAddress;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003)*+B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0007J\b\u0010\u000b\u001a\u00020\u0007H\u0007J\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\u0006\u0010\t\u001a\u00020\nH\u0007J\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\u0006\u0010\t\u001a\u00020\nH\u0007J\u0018\u0010\u000f\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u0010\u0010\u0012\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0007J\u0010\u0010\u0013\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0007J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\nH\u0007J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\t\u001a\u00020\nH\u0002J\u0018\u0010\u0019\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u00052\u0006\u0010 \u001a\u00020!H\u0002J\u001d\u0010\"\u001a\u0004\u0018\u00010\u00052\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00050\rH\u0000¢\u0006\u0002\b$J\u001b\u0010%\u001a\u00020\u00072\f\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\rH\u0000¢\u0006\u0002\b(R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/paytm/network/DeviceIpUtils;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "EMPTY", "Lcom/paytm/network/DeviceIpUtils$DeviceIps;", "getActiveNetworkIps", "context", "Landroid/content/Context;", "getAllInterfaceIps", "getIpv4Addresses", "", "getIpv6Addresses", "getNetworkIps", "type", "Lcom/paytm/network/DeviceIpUtils$NetworkType;", "getCellularIps", "getWifiIps", "EMPTY_CELLULAR", "Lcom/paytm/network/DeviceIpUtils$CellularStatus;", "getCellularStatus", "connectivityManager", "Landroid/net/ConnectivityManager;", "findNetworkByTransport", "transport", "", "findFirstNetworkByTransport", "Landroid/net/Network;", "cm", "findClatStackedInterfaceName", "parentLp", "Landroid/net/LinkProperties;", "pickClatInterfaceName", "interfaceNames", "pickClatInterfaceName$networkmodule_release", "partition", "addresses", "Ljava/net/InetAddress;", "partition$networkmodule_release", "DeviceIps", "NetworkType", "CellularStatus", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeviceIpUtils {
    private static final DeviceIps EMPTY;
    private static final CellularStatus EMPTY_CELLULAR;
    public static final DeviceIpUtils INSTANCE = new DeviceIpUtils();
    private static final String TAG = "DeviceIpUtils";

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J5\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/paytm/network/DeviceIpUtils$CellularStatus;", "", "cellularAvailable", "", "interfaceName", "", "clatStackedInterface", "ips", "Lcom/paytm/network/DeviceIpUtils$DeviceIps;", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Lcom/paytm/network/DeviceIpUtils$DeviceIps;)V", "getCellularAvailable", "()Z", "getInterfaceName", "()Ljava/lang/String;", "getClatStackedInterface", "getIps", "()Lcom/paytm/network/DeviceIpUtils$DeviceIps;", "isClatActive", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class CellularStatus {
        private final boolean cellularAvailable;
        private final String clatStackedInterface;
        private final String interfaceName;
        private final DeviceIps ips;

        public CellularStatus(boolean z10, String str, String str2, DeviceIps ips) {
            Intrinsics.checkNotNullParameter(ips, "ips");
            this.cellularAvailable = z10;
            this.interfaceName = str;
            this.clatStackedInterface = str2;
            this.ips = ips;
        }

        public static /* synthetic */ CellularStatus copy$default(CellularStatus cellularStatus, boolean z10, String str, String str2, DeviceIps deviceIps, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = cellularStatus.cellularAvailable;
            }
            if ((i10 & 2) != 0) {
                str = cellularStatus.interfaceName;
            }
            if ((i10 & 4) != 0) {
                str2 = cellularStatus.clatStackedInterface;
            }
            if ((i10 & 8) != 0) {
                deviceIps = cellularStatus.ips;
            }
            return cellularStatus.copy(z10, str, str2, deviceIps);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getCellularAvailable() {
            return this.cellularAvailable;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getInterfaceName() {
            return this.interfaceName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getClatStackedInterface() {
            return this.clatStackedInterface;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final DeviceIps getIps() {
            return this.ips;
        }

        public final CellularStatus copy(boolean cellularAvailable, String interfaceName, String clatStackedInterface, DeviceIps ips) {
            Intrinsics.checkNotNullParameter(ips, "ips");
            return new CellularStatus(cellularAvailable, interfaceName, clatStackedInterface, ips);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CellularStatus)) {
                return false;
            }
            CellularStatus cellularStatus = (CellularStatus) other;
            return this.cellularAvailable == cellularStatus.cellularAvailable && Intrinsics.areEqual(this.interfaceName, cellularStatus.interfaceName) && Intrinsics.areEqual(this.clatStackedInterface, cellularStatus.clatStackedInterface) && Intrinsics.areEqual(this.ips, cellularStatus.ips);
        }

        public final boolean getCellularAvailable() {
            return this.cellularAvailable;
        }

        public final String getClatStackedInterface() {
            return this.clatStackedInterface;
        }

        public final String getInterfaceName() {
            return this.interfaceName;
        }

        public final DeviceIps getIps() {
            return this.ips;
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.cellularAvailable) * 31;
            String str = this.interfaceName;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.clatStackedInterface;
            return this.ips.hashCode() + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
        }

        public final boolean isClatActive() {
            return this.clatStackedInterface != null;
        }

        public String toString() {
            return "CellularStatus(cellularAvailable=" + this.cellularAvailable + ", interfaceName=" + this.interfaceName + ", clatStackedInterface=" + this.clatStackedInterface + ", ips=" + this.ips + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004J\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004J\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0004J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\u001b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u000b\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0011\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0012\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\u0013\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000e¨\u0006!"}, d2 = {"Lcom/paytm/network/DeviceIpUtils$DeviceIps;", "", "ipv4", "", "", "ipv6", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getIpv4", "()Ljava/util/List;", "getIpv6", "hasIpv4", "", "getHasIpv4", "()Z", "hasIpv6", "getHasIpv6", "isDualStack", "isV6Only", "isV4Only", "primaryIpv4", "primaryIpv6", "toJson", "Lorg/json/JSONObject;", "toJsonString", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class DeviceIps {
        private final List<String> ipv4;
        private final List<String> ipv6;

        public DeviceIps(List<String> ipv4, List<String> ipv6) {
            Intrinsics.checkNotNullParameter(ipv4, "ipv4");
            Intrinsics.checkNotNullParameter(ipv6, "ipv6");
            this.ipv4 = ipv4;
            this.ipv6 = ipv6;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DeviceIps copy$default(DeviceIps deviceIps, List list, List list2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                list = deviceIps.ipv4;
            }
            if ((i10 & 2) != 0) {
                list2 = deviceIps.ipv6;
            }
            return deviceIps.copy(list, list2);
        }

        public final List<String> component1() {
            return this.ipv4;
        }

        public final List<String> component2() {
            return this.ipv6;
        }

        public final DeviceIps copy(List<String> ipv4, List<String> ipv6) {
            Intrinsics.checkNotNullParameter(ipv4, "ipv4");
            Intrinsics.checkNotNullParameter(ipv6, "ipv6");
            return new DeviceIps(ipv4, ipv6);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DeviceIps)) {
                return false;
            }
            DeviceIps deviceIps = (DeviceIps) other;
            return Intrinsics.areEqual(this.ipv4, deviceIps.ipv4) && Intrinsics.areEqual(this.ipv6, deviceIps.ipv6);
        }

        public final boolean getHasIpv4() {
            return !this.ipv4.isEmpty();
        }

        public final boolean getHasIpv6() {
            return !this.ipv6.isEmpty();
        }

        public final List<String> getIpv4() {
            return this.ipv4;
        }

        public final List<String> getIpv6() {
            return this.ipv6;
        }

        public int hashCode() {
            return this.ipv6.hashCode() + (this.ipv4.hashCode() * 31);
        }

        public final boolean isDualStack() {
            return getHasIpv4() && getHasIpv6();
        }

        public final boolean isV4Only() {
            return getHasIpv4() && !getHasIpv6();
        }

        public final boolean isV6Only() {
            return getHasIpv6() && !getHasIpv4();
        }

        public final String primaryIpv4() {
            return (String) CollectionsKt.firstOrNull((List) this.ipv4);
        }

        public final String primaryIpv6() {
            return (String) CollectionsKt.firstOrNull((List) this.ipv6);
        }

        public final JSONObject toJson() throws JSONException {
            JSONObject jSONObjectPut = new JSONObject().put("ipv4", new JSONArray((Collection) this.ipv4)).put("ipv6", new JSONArray((Collection) this.ipv6));
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            return jSONObjectPut;
        }

        public final String toJsonString() {
            String string = toJson().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        public String toString() {
            return "DeviceIps(ipv4=" + this.ipv4 + ", ipv6=" + this.ipv6 + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/paytm/network/DeviceIpUtils$NetworkType;", "", "transport", "", "<init>", "(Ljava/lang/String;ILjava/lang/Integer;)V", "getTransport$networkmodule_release", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", p497q7.SFMiYa.BRAND_STORE_SEARCH_ACTIVITY_KEY, "CELLULAR", "WIFI", "ETHERNET", "VPN", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum NetworkType {
        DEFAULT(null),
        CELLULAR(0),
        WIFI(1),
        ETHERNET(3),
        VPN(4);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final Integer transport;

        NetworkType(Integer num) {
            this.transport = num;
        }

        public static EnumEntries<NetworkType> getEntries() {
            return $ENTRIES;
        }

        /* JADX INFO: renamed from: getTransport$networkmodule_release, reason: from getter */
        public final Integer getTransport() {
            return this.transport;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NetworkType.values().length];
            try {
                iArr[NetworkType.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        DeviceIps deviceIps = new DeviceIps(CollectionsKt.emptyList(), CollectionsKt.emptyList());
        EMPTY = deviceIps;
        EMPTY_CELLULAR = new CellularStatus(false, null, null, deviceIps);
    }

    private DeviceIpUtils() {
    }

    private final ConnectivityManager connectivityManager(Context context) {
        Object systemService = context.getSystemService("connectivity");
        if (systemService instanceof ConnectivityManager) {
            return (ConnectivityManager) systemService;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0053  */
    /* JADX WARN: Multi-variable type inference failed */
    private final String findClatStackedInterfaceName(LinkProperties parentLp) {
        List listEmptyList;
        try {
            String interfaceName = parentLp.getInterfaceName();
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            if (networkInterfaces != null) {
                ArrayList list = Collections.list(networkInterfaces);
                Intrinsics.checkNotNullExpressionValue(list, "list(...)");
                if (list != null) {
                    ArrayList arrayList = new ArrayList();
                    int size = list.size();
                    int i10 = 0;
                    int i11 = 0;
                    while (i11 < size) {
                        Object obj = list.get(i11);
                        i11++;
                        String name = ((NetworkInterface) obj).getName();
                        if (name != null) {
                            arrayList.add(name);
                        }
                    }
                    listEmptyList = new ArrayList();
                    int size2 = arrayList.size();
                    while (i10 < size2) {
                        Object obj2 = arrayList.get(i10);
                        i10++;
                        if (!Intrinsics.areEqual((String) obj2, interfaceName)) {
                            listEmptyList.add(obj2);
                        }
                    }
                } else {
                    listEmptyList = null;
                }
            } else {
                listEmptyList = null;
            }
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            return pickClatInterfaceName$networkmodule_release(listEmptyList);
        } catch (Throwable unused) {
            return null;
        }
    }

    private final Network findFirstNetworkByTransport(ConnectivityManager cm2, int transport) {
        Network[] allNetworks = cm2.getAllNetworks();
        Intrinsics.checkNotNullExpressionValue(allNetworks, "getAllNetworks(...)");
        for (Network network : allNetworks) {
            NetworkCapabilities networkCapabilities = cm2.getNetworkCapabilities(network);
            if (networkCapabilities != null && networkCapabilities.hasTransport(transport) && networkCapabilities.hasCapability(12)) {
                return network;
            }
        }
        return null;
    }

    private final DeviceIps findNetworkByTransport(Context context, int transport) {
        try {
            ConnectivityManager connectivityManager = connectivityManager(context);
            if (connectivityManager == null) {
                return EMPTY;
            }
            Network networkFindFirstNetworkByTransport = findFirstNetworkByTransport(connectivityManager, transport);
            if (networkFindFirstNetworkByTransport == null) {
                return EMPTY;
            }
            LinkProperties linkProperties = connectivityManager.getLinkProperties(networkFindFirstNetworkByTransport);
            if (linkProperties == null) {
                return EMPTY;
            }
            List<LinkAddress> linkAddresses = linkProperties.getLinkAddresses();
            Intrinsics.checkNotNullExpressionValue(linkAddresses, "getLinkAddresses(...)");
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(linkAddresses, 10));
            Iterator<T> it2 = linkAddresses.iterator();
            while (it2.hasNext()) {
                arrayList.add(((LinkAddress) it2.next()).getAddress());
            }
            return partition$networkmodule_release(arrayList);
        } catch (Throwable th2) {
            th2.getMessage();
            return EMPTY;
        }
    }

    @JvmStatic
    public static final DeviceIps getActiveNetworkIps(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            DeviceIpUtils deviceIpUtils = INSTANCE;
            ConnectivityManager connectivityManager = deviceIpUtils.connectivityManager(context);
            if (connectivityManager == null) {
                return EMPTY;
            }
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork == null) {
                return EMPTY;
            }
            LinkProperties linkProperties = connectivityManager.getLinkProperties(activeNetwork);
            if (linkProperties == null) {
                return EMPTY;
            }
            List<LinkAddress> linkAddresses = linkProperties.getLinkAddresses();
            Intrinsics.checkNotNullExpressionValue(linkAddresses, "getLinkAddresses(...)");
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(linkAddresses, 10));
            Iterator<T> it2 = linkAddresses.iterator();
            while (it2.hasNext()) {
                arrayList.add(((LinkAddress) it2.next()).getAddress());
            }
            return deviceIpUtils.partition$networkmodule_release(arrayList);
        } catch (Throwable th2) {
            th2.getMessage();
            return EMPTY;
        }
    }

    @JvmStatic
    public static final DeviceIps getAllInterfaceIps() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            if (networkInterfaces == null) {
                return EMPTY;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it2 = CollectionsKt.iterator(networkInterfaces);
            while (it2.hasNext()) {
                NetworkInterface networkInterface = (NetworkInterface) it2.next();
                if (networkInterface.isUp() && !networkInterface.isLoopback()) {
                    Enumeration<InetAddress> inetAddresses = networkInterface.getInetAddresses();
                    Intrinsics.checkNotNullExpressionValue(inetAddresses, "getInetAddresses(...)");
                    Iterator it3 = CollectionsKt.iterator(inetAddresses);
                    while (it3.hasNext()) {
                        InetAddress inetAddress = (InetAddress) it3.next();
                        Intrinsics.checkNotNull(inetAddress);
                        arrayList.add(inetAddress);
                    }
                }
            }
            return INSTANCE.partition$networkmodule_release(arrayList);
        } catch (Throwable th2) {
            th2.getMessage();
            return EMPTY;
        }
    }

    @JvmStatic
    public static final DeviceIps getCellularIps(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getNetworkIps(context, NetworkType.CELLULAR);
    }

    @JvmStatic
    public static final CellularStatus getCellularStatus(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            DeviceIpUtils deviceIpUtils = INSTANCE;
            ConnectivityManager connectivityManager = deviceIpUtils.connectivityManager(context);
            if (connectivityManager == null) {
                return EMPTY_CELLULAR;
            }
            Network networkFindFirstNetworkByTransport = deviceIpUtils.findFirstNetworkByTransport(connectivityManager, 0);
            if (networkFindFirstNetworkByTransport == null) {
                return EMPTY_CELLULAR;
            }
            LinkProperties linkProperties = connectivityManager.getLinkProperties(networkFindFirstNetworkByTransport);
            if (linkProperties == null) {
                return EMPTY_CELLULAR;
            }
            String interfaceName = linkProperties.getInterfaceName();
            String strFindClatStackedInterfaceName = deviceIpUtils.findClatStackedInterfaceName(linkProperties);
            List<LinkAddress> linkAddresses = linkProperties.getLinkAddresses();
            Intrinsics.checkNotNullExpressionValue(linkAddresses, "getLinkAddresses(...)");
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(linkAddresses, 10));
            Iterator<T> it2 = linkAddresses.iterator();
            while (it2.hasNext()) {
                arrayList.add(((LinkAddress) it2.next()).getAddress());
            }
            return new CellularStatus(true, interfaceName, strFindClatStackedInterfaceName, deviceIpUtils.partition$networkmodule_release(arrayList));
        } catch (Throwable th2) {
            th2.getMessage();
            return EMPTY_CELLULAR;
        }
    }

    @JvmStatic
    public static final List<String> getIpv4Addresses(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getActiveNetworkIps(context).getIpv4();
    }

    @JvmStatic
    public static final List<String> getIpv6Addresses(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getActiveNetworkIps(context).getIpv6();
    }

    @JvmStatic
    public static final DeviceIps getNetworkIps(Context context, NetworkType type) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        if (WhenMappings.$EnumSwitchMapping$0[type.ordinal()] == 1) {
            return getActiveNetworkIps(context);
        }
        Integer transport = type.getTransport();
        if (transport != null) {
            DeviceIps deviceIpsFindNetworkByTransport = INSTANCE.findNetworkByTransport(context, transport.intValue());
            if (deviceIpsFindNetworkByTransport != null) {
                return deviceIpsFindNetworkByTransport;
            }
        }
        return EMPTY;
    }

    @JvmStatic
    public static final DeviceIps getWifiIps(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getNetworkIps(context, NetworkType.WIFI);
    }

    public final DeviceIps partition$networkmodule_release(List<? extends InetAddress> addresses) {
        String hostAddress;
        Intrinsics.checkNotNullParameter(addresses, "addresses");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (InetAddress inetAddress : addresses) {
            if (!inetAddress.isLoopbackAddress() && !inetAddress.isLinkLocalAddress() && !inetAddress.isAnyLocalAddress()) {
                if (inetAddress instanceof Inet4Address) {
                    String hostAddress2 = ((Inet4Address) inetAddress).getHostAddress();
                    if (hostAddress2 != null) {
                        arrayList.add(hostAddress2);
                    }
                } else if (inetAddress instanceof Inet6Address) {
                    Inet6Address inet6Address = (Inet6Address) inetAddress;
                    if (!inet6Address.isSiteLocalAddress() && (hostAddress = inet6Address.getHostAddress()) != null) {
                        arrayList2.add(hostAddress);
                    }
                }
            }
        }
        return new DeviceIps(arrayList, arrayList2);
    }

    public final String pickClatInterfaceName$networkmodule_release(List<String> interfaceNames) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(interfaceNames, "interfaceNames");
        Iterator<T> it2 = interfaceNames.iterator();
        do {
            obj = null;
            if (it2.hasNext()) {
                next = it2.next();
            }
            return (String) obj;
        } while (!StringsKt.startsWith$default((String) next, "clat", false, 2, (Object) null));
        obj = next;
        return (String) obj;
    }
}
