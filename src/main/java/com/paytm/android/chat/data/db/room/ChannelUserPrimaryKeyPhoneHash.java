package com.paytm.android.chat.data.db.room;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/paytm/android/chat/data/db/room/ChannelUserPrimaryKeyPhoneHash;", "", "channelUrl", "", "userPrimaryKey", "", "phoneHash", "<init>", "(Ljava/lang/String;JLjava/lang/String;)V", "getChannelUrl", "()Ljava/lang/String;", "getUserPrimaryKey", "()J", "getPhoneHash", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChannelUserPrimaryKeyPhoneHash {
    public static final int $stable = 0;
    private final String channelUrl;
    private final String phoneHash;
    private final long userPrimaryKey;

    public ChannelUserPrimaryKeyPhoneHash(String channelUrl, long j10, String str) {
        Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
        this.channelUrl = channelUrl;
        this.userPrimaryKey = j10;
        this.phoneHash = str;
    }

    public final String getChannelUrl() {
        return this.channelUrl;
    }

    public final String getPhoneHash() {
        return this.phoneHash;
    }

    public final long getUserPrimaryKey() {
        return this.userPrimaryKey;
    }
}
