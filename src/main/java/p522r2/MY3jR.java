package p522r2;

import com.google.gson.Gson;
import com.paytm.android.chat.bean.ChatType;
import com.paytm.android.chat.data.db.room.entry.MarkAsReadUpdateState;
import com.paytm.android.chat.data.models.channels.membership.CPCMembership;
import com.paytm.android.chat.data.models.messages.MPCPreviewDrawable;
import com.paytm.android.chat.data.models.sync.base.MPCSyncInfo;
import com.paytm.android.chat.utils.ChatMessageState;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR {
    public final Gson eszJ2B0a = new Gson();

    public final String aXYSYCVY(ChatMessageState chatMessageState) {
        return ChatMessageState.INSTANCE.eszJ2B0a(chatMessageState);
    }

    public final CPCMembership dUI84(String str) {
        return CPCMembership.INSTANCE.aXYSYCVY(str);
    }

    public final String eLbhX59K(ChatType chatType) {
        return ChatType.INSTANCE.eszJ2B0a(chatType);
    }

    public final String eszJ2B0a(CPCMembership cPCMembership) {
        return CPCMembership.INSTANCE.eszJ2B0a(cPCMembership);
    }

    public final String ivfTYNl(MarkAsReadUpdateState markAsReadUpdateState) {
        return MarkAsReadUpdateState.INSTANCE.eszJ2B0a(markAsReadUpdateState);
    }

    public final ChatMessageState oZ7qYn(String str) {
        return ChatMessageState.INSTANCE.eLbhX59K(str);
    }

    public final String osx7Pl0E(MPCSyncInfo mPCSyncInfo) {
        if (mPCSyncInfo != null) {
            return this.eszJ2B0a.toJson(mPCSyncInfo);
        }
        return null;
    }

    public final MPCSyncInfo q1ORKN(String str) {
        if (str != null) {
            return (MPCSyncInfo) this.eszJ2B0a.fromJson(str, MPCSyncInfo.class);
        }
        return null;
    }

    public final MarkAsReadUpdateState qLLw0g(String str) {
        return MarkAsReadUpdateState.INSTANCE.aXYSYCVY(str);
    }

    public final ChatType rjljd6i(String str) {
        return ChatType.INSTANCE.aXYSYCVY(str);
    }

    public final String zDWsfFRp(MPCPreviewDrawable mPCPreviewDrawable) {
        return MPCPreviewDrawable.INSTANCE.eszJ2B0a(mPCPreviewDrawable);
    }

    public final MPCPreviewDrawable zPJpxWz(String str) {
        return MPCPreviewDrawable.INSTANCE.aXYSYCVY(str);
    }
}
