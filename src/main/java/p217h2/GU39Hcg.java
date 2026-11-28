package p217h2;

import com.paytm.android.chat.bean.ChatType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class GU39Hcg {
    public String aXYSYCVY;
    public ChatType eszJ2B0a;

    public GU39Hcg(ChatType chatType, String str) {
        Intrinsics.checkNotNullParameter(chatType, "chatType");
        this.eszJ2B0a = chatType;
        this.aXYSYCVY = str;
    }

    public final void aXYSYCVY(ChatType chatType) {
        Intrinsics.checkNotNullParameter(chatType, "<set-?>");
        this.eszJ2B0a = chatType;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GU39Hcg)) {
            return false;
        }
        GU39Hcg gU39Hcg = (GU39Hcg) obj;
        return this.eszJ2B0a == gU39Hcg.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, gU39Hcg.aXYSYCVY);
    }

    public final ChatType eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        String str = this.aXYSYCVY;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "ChannelInfoMetaData(chatType=" + this.eszJ2B0a + ", source=" + this.aXYSYCVY + ")";
    }

    public /* synthetic */ GU39Hcg(ChatType chatType, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? ChatType.P2P : chatType, (i10 & 2) != 0 ? null : str);
    }
}
