package com.paytm.android.chat.usecase.groups;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class W7Cnq5 {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final String zDWsfFRp;

    public W7Cnq5(String channelName, String channelProfileUrl, String channelCreationTime, String channelUrl) {
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        Intrinsics.checkNotNullParameter(channelProfileUrl, "channelProfileUrl");
        Intrinsics.checkNotNullParameter(channelCreationTime, "channelCreationTime");
        Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
        this.eszJ2B0a = channelName;
        this.aXYSYCVY = channelProfileUrl;
        this.eLbhX59K = channelCreationTime;
        this.zDWsfFRp = channelUrl;
    }

    public final String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final String eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W7Cnq5)) {
            return false;
        }
        W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, w7Cnq5.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, w7Cnq5.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, w7Cnq5.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, w7Cnq5.zDWsfFRp);
    }

    public final String eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        return (((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode();
    }

    public String toString() {
        return "ChannelDetailsForJoining(channelName=" + this.eszJ2B0a + ", channelProfileUrl=" + this.aXYSYCVY + ", channelCreationTime=" + this.eLbhX59K + ", channelUrl=" + this.zDWsfFRp + ")";
    }

    public final String zDWsfFRp() {
        return this.zDWsfFRp;
    }
}
