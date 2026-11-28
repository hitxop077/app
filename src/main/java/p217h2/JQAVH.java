package p217h2;

import com.paytm.android.chat.data.db.room.entry.MarkAsReadUpdateState;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class JQAVH {
    public final int aXYSYCVY;
    public final MarkAsReadUpdateState eLbhX59K;
    public final String eszJ2B0a;

    public JQAVH(String channelUrl, int i10, MarkAsReadUpdateState markAsReadUpdateState) {
        Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
        this.eszJ2B0a = channelUrl;
        this.aXYSYCVY = i10;
        this.eLbhX59K = markAsReadUpdateState;
    }

    public final MarkAsReadUpdateState aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final int eLbhX59K() {
        return this.aXYSYCVY;
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }
}
