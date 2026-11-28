package com.paytm.android.chat.bean;

import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/paytm/android/chat/bean/ChannelsAndUnreadMessagesCount;", "", "channelsCount", "", "unreadMessagesCount", "unReadChannelsCount", "<init>", "(III)V", "getChannelsCount", "()I", "getUnreadMessagesCount", "getUnReadChannelsCount", "toString", "", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChannelsAndUnreadMessagesCount {
    public static final int $stable = 0;
    private final int channelsCount;
    private final int unReadChannelsCount;
    private final int unreadMessagesCount;

    public ChannelsAndUnreadMessagesCount(int i10, int i11, int i12) {
        this.channelsCount = i10;
        this.unreadMessagesCount = i11;
        this.unReadChannelsCount = i12;
    }

    public final int getChannelsCount() {
        return this.channelsCount;
    }

    public final int getUnReadChannelsCount() {
        return this.unReadChannelsCount;
    }

    public final int getUnreadMessagesCount() {
        return this.unreadMessagesCount;
    }

    public String toString() {
        return "ChannelsAndUnreadMessagesCount(channelsCount=" + this.channelsCount + ", unreadMessagesCount=" + this.unreadMessagesCount + ", unReadChannelsCount=" + this.unReadChannelsCount + ")";
    }
}
