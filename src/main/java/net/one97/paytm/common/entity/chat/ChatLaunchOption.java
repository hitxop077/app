package net.one97.paytm.common.entity.chat;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lnet/one97/paytm/common/entity/chat/ChatLaunchOption;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "<init>", "()V", "None", "LaunchChat", "LaunchChatWithMessage", "SendMessageInBackground", "Lnet/one97/paytm/common/entity/chat/ChatLaunchOption$LaunchChat;", "Lnet/one97/paytm/common/entity/chat/ChatLaunchOption$LaunchChatWithMessage;", "Lnet/one97/paytm/common/entity/chat/ChatLaunchOption$None;", "Lnet/one97/paytm/common/entity/chat/ChatLaunchOption$SendMessageInBackground;", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ChatLaunchOption implements IJRDataModel {

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/paytm/common/entity/chat/ChatLaunchOption$LaunchChat;", "Lnet/one97/paytm/common/entity/chat/ChatLaunchOption;", "<init>", "()V", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class LaunchChat extends ChatLaunchOption {
        public LaunchChat() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lnet/one97/paytm/common/entity/chat/ChatLaunchOption$LaunchChatWithMessage;", "Lnet/one97/paytm/common/entity/chat/ChatLaunchOption;", "message", "", "autoSend", "", "<init>", "(Ljava/lang/String;Z)V", "getMessage", "()Ljava/lang/String;", "getAutoSend", "()Z", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class LaunchChatWithMessage extends ChatLaunchOption {

        @SerializedName("autoSend")
        private final boolean autoSend;

        @SerializedName("message")
        private final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LaunchChatWithMessage(String message, boolean z10) {
            super(null);
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
            this.autoSend = z10;
        }

        public final boolean getAutoSend() {
            return this.autoSend;
        }

        public final String getMessage() {
            return this.message;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/paytm/common/entity/chat/ChatLaunchOption$None;", "Lnet/one97/paytm/common/entity/chat/ChatLaunchOption;", "<init>", "()V", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class None extends ChatLaunchOption {
        public None() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lnet/one97/paytm/common/entity/chat/ChatLaunchOption$SendMessageInBackground;", "Lnet/one97/paytm/common/entity/chat/ChatLaunchOption;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class SendMessageInBackground extends ChatLaunchOption {

        @SerializedName("message")
        private final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SendMessageInBackground(String message) {
            super(null);
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
        }

        public final String getMessage() {
            return this.message;
        }
    }

    public /* synthetic */ ChatLaunchOption(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ChatLaunchOption() {
    }
}
