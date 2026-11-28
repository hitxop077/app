package E2;

import com.paytm.android.chat.utils.Jg4Z0Io9;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR implements IJRDataModel {
    public static final int $stable = 8;
    private final List<String> channelType;
    private final List<String> messageTypes;
    private final long pushDelay;
    private final int rollOutPercent;
    private final int unreadMessageMaxCount;

    public MY3jR(List<String> channelType, List<String> messageTypes, long j10, int i10, int i11) {
        Intrinsics.checkNotNullParameter(channelType, "channelType");
        Intrinsics.checkNotNullParameter(messageTypes, "messageTypes");
        this.channelType = channelType;
        this.messageTypes = messageTypes;
        this.pushDelay = j10;
        this.unreadMessageMaxCount = i10;
        this.rollOutPercent = i11;
    }

    public final boolean canShowInAppNotification(String customerId) {
        Intrinsics.checkNotNullParameter(customerId, "customerId");
        return Jg4Z0Io9.eszJ2B0a.eszJ2B0a(Integer.valueOf(this.rollOutPercent), customerId);
    }

    public final List<String> getChannelType() {
        return this.channelType;
    }

    public final List<String> getMessageTypes() {
        return this.messageTypes;
    }

    public final long getPushDelay() {
        return this.pushDelay;
    }

    public final int getRollOutPercent() {
        return this.rollOutPercent;
    }

    public final int getUnreadMessageMaxCount() {
        return this.unreadMessageMaxCount;
    }
}
