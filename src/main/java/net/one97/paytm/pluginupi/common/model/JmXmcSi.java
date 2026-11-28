package net.one97.paytm.pluginupi.common.model;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class JmXmcSi implements Serializable {
    public static final int $stable = 8;
    private final String appId;
    private final String authorizationValue;
    private String channel;
    private final String client;
    private final String clientId;
    private final String pgMid;
    private String version;

    public JmXmcSi(String channel, String version, String client, String appId, String clientId, String authorizationValue, String pgMid) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(authorizationValue, "authorizationValue");
        Intrinsics.checkNotNullParameter(pgMid, "pgMid");
        this.channel = channel;
        this.version = version;
        this.client = client;
        this.appId = appId;
        this.clientId = clientId;
        this.authorizationValue = authorizationValue;
        this.pgMid = pgMid;
    }

    public static /* synthetic */ JmXmcSi copy$default(JmXmcSi jmXmcSi, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = jmXmcSi.channel;
        }
        if ((i10 & 2) != 0) {
            str2 = jmXmcSi.version;
        }
        if ((i10 & 4) != 0) {
            str3 = jmXmcSi.client;
        }
        if ((i10 & 8) != 0) {
            str4 = jmXmcSi.appId;
        }
        if ((i10 & 16) != 0) {
            str5 = jmXmcSi.clientId;
        }
        if ((i10 & 32) != 0) {
            str6 = jmXmcSi.authorizationValue;
        }
        if ((i10 & 64) != 0) {
            str7 = jmXmcSi.pgMid;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return jmXmcSi.copy(str, str2, str11, str4, str10, str8, str9);
    }

    public final String component1() {
        return this.channel;
    }

    public final String component2() {
        return this.version;
    }

    public final String component3() {
        return this.client;
    }

    public final String component4() {
        return this.appId;
    }

    public final String component5() {
        return this.clientId;
    }

    public final String component6() {
        return this.authorizationValue;
    }

    public final String component7() {
        return this.pgMid;
    }

    public final JmXmcSi copy(String channel, String version, String client, String appId, String clientId, String authorizationValue, String pgMid) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(authorizationValue, "authorizationValue");
        Intrinsics.checkNotNullParameter(pgMid, "pgMid");
        return new JmXmcSi(channel, version, client, appId, clientId, authorizationValue, pgMid);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JmXmcSi)) {
            return false;
        }
        JmXmcSi jmXmcSi = (JmXmcSi) obj;
        return Intrinsics.areEqual(this.channel, jmXmcSi.channel) && Intrinsics.areEqual(this.version, jmXmcSi.version) && Intrinsics.areEqual(this.client, jmXmcSi.client) && Intrinsics.areEqual(this.appId, jmXmcSi.appId) && Intrinsics.areEqual(this.clientId, jmXmcSi.clientId) && Intrinsics.areEqual(this.authorizationValue, jmXmcSi.authorizationValue) && Intrinsics.areEqual(this.pgMid, jmXmcSi.pgMid);
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getAuthorizationValue() {
        return this.authorizationValue;
    }

    public final String getChannel() {
        return this.channel;
    }

    public final String getClient() {
        return this.client;
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final String getPgMid() {
        return this.pgMid;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        return (((((((((((this.channel.hashCode() * 31) + this.version.hashCode()) * 31) + this.client.hashCode()) * 31) + this.appId.hashCode()) * 31) + this.clientId.hashCode()) * 31) + this.authorizationValue.hashCode()) * 31) + this.pgMid.hashCode();
    }

    public final void setChannel(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.channel = str;
    }

    public final void setVersion(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.version = str;
    }

    public String toString() {
        return "UpiPluginMetadata(channel=" + this.channel + ", version=" + this.version + ", client=" + this.client + ", appId=" + this.appId + ", clientId=" + this.clientId + ", authorizationValue=" + this.authorizationValue + ", pgMid=" + this.pgMid + ")";
    }
}
