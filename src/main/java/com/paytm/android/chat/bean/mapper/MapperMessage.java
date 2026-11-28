package com.paytm.android.chat.bean.mapper;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.transcation.PayUtility;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/paytm/android/chat/bean/mapper/MapperMessage;", "", "messageId", "", PayUtility.CREATED_AT, "channelUrl", "", "<init>", "(JLjava/lang/Long;Ljava/lang/String;)V", "getMessageId", "()J", "getCreatedAt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getChannelUrl", "()Ljava/lang/String;", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MapperMessage {
    public static final int $stable = 0;
    private final String channelUrl;
    private final Long createdAt;
    private final long messageId;

    public MapperMessage(long j10, Long l10, String channelUrl) {
        Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
        this.messageId = j10;
        this.createdAt = l10;
        this.channelUrl = channelUrl;
    }

    public final String getChannelUrl() {
        return this.channelUrl;
    }

    public final Long getCreatedAt() {
        return this.createdAt;
    }

    public final long getMessageId() {
        return this.messageId;
    }
}
