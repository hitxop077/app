package net.one97.paytm.common.entity.chat.moneytransfer;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lnet/one97/paytm/common/entity/chat/moneytransfer/MTChatStates;", "Ljava/io/Serializable;", "<init>", "()V", "Loading", "Success", "Error", "ValidationError", "WrongInput", "Lnet/one97/paytm/common/entity/chat/moneytransfer/MTChatStates$Error;", "Lnet/one97/paytm/common/entity/chat/moneytransfer/MTChatStates$Loading;", "Lnet/one97/paytm/common/entity/chat/moneytransfer/MTChatStates$Success;", "Lnet/one97/paytm/common/entity/chat/moneytransfer/MTChatStates$ValidationError;", "Lnet/one97/paytm/common/entity/chat/moneytransfer/MTChatStates$WrongInput;", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class MTChatStates implements Serializable {

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/paytm/common/entity/chat/moneytransfer/MTChatStates$Error;", "Lnet/one97/paytm/common/entity/chat/moneytransfer/MTChatStates;", "<init>", "()V", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Error extends MTChatStates {
        public static final Error INSTANCE = new Error();

        private Error() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/paytm/common/entity/chat/moneytransfer/MTChatStates$Loading;", "Lnet/one97/paytm/common/entity/chat/moneytransfer/MTChatStates;", "<init>", "()V", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends MTChatStates {
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\t"}, d2 = {"Lnet/one97/paytm/common/entity/chat/moneytransfer/MTChatStates$Success;", "Lnet/one97/paytm/common/entity/chat/moneytransfer/MTChatStates;", "_data", "Lnet/one97/paytm/common/entity/chat/moneytransfer/MTChatData;", "<init>", "(Lnet/one97/paytm/common/entity/chat/moneytransfer/MTChatData;)V", "get_data", "()Lnet/one97/paytm/common/entity/chat/moneytransfer/MTChatData;", "set_data", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Success extends MTChatStates {
        private MTChatData _data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(MTChatData _data) {
            super(null);
            Intrinsics.checkNotNullParameter(_data, "_data");
            this._data = _data;
        }

        public final MTChatData get_data() {
            return this._data;
        }

        public final void set_data(MTChatData mTChatData) {
            Intrinsics.checkNotNullParameter(mTChatData, "<set-?>");
            this._data = mTChatData;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\t"}, d2 = {"Lnet/one97/paytm/common/entity/chat/moneytransfer/MTChatStates$ValidationError;", "Lnet/one97/paytm/common/entity/chat/moneytransfer/MTChatStates;", "errorMessage", "", "<init>", "(Ljava/lang/String;)V", "getErrorMessage", "()Ljava/lang/String;", "setErrorMessage", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ValidationError extends MTChatStates {
        private String errorMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ValidationError(String errorMessage) {
            super(null);
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            this.errorMessage = errorMessage;
        }

        public final String getErrorMessage() {
            return this.errorMessage;
        }

        public final void setErrorMessage(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.errorMessage = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/paytm/common/entity/chat/moneytransfer/MTChatStates$WrongInput;", "Lnet/one97/paytm/common/entity/chat/moneytransfer/MTChatStates;", "<init>", "()V", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class WrongInput extends MTChatStates {
        public static final WrongInput INSTANCE = new WrongInput();

        private WrongInput() {
            super(null);
        }
    }

    public /* synthetic */ MTChatStates(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private MTChatStates() {
    }
}
