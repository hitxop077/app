package p552s2;

import com.paytm.android.chat.data.models.channels.membersdata.ChannelMemberState;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class LNd998w {
    public final String aXYSYCVY;
    public final ChannelMemberState eLbhX59K;
    public final String eszJ2B0a;

    public LNd998w(String channelUrl, String sendBirdId, ChannelMemberState memberState) {
        Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
        Intrinsics.checkNotNullParameter(sendBirdId, "sendBirdId");
        Intrinsics.checkNotNullParameter(memberState, "memberState");
        this.eszJ2B0a = channelUrl;
        this.aXYSYCVY = sendBirdId;
        this.eLbhX59K = memberState;
    }

    public final ChannelMemberState aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final String eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LNd998w)) {
            return false;
        }
        LNd998w lNd998w = (LNd998w) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, lNd998w.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, lNd998w.aXYSYCVY) && this.eLbhX59K == lNd998w.eLbhX59K;
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode();
    }

    public String toString() {
        return "MemberShipStateEntity(channelUrl=" + this.eszJ2B0a + ", sendBirdId=" + this.aXYSYCVY + ", memberState=" + this.eLbhX59K + ")";
    }
}
