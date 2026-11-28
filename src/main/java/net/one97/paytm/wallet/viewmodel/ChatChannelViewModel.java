package net.one97.paytm.wallet.viewmodel;

import androidx.lifecycle.CuakH3s9;
import androidx.lifecycle.Q5YIo;
import androidx.paging.XbU7b;
import com.paytm.android.chat.W7Cnq5;
import com.paytm.network.CJRCommonNetworkCall;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.HicDZW;
import net.one97.paytm.common.entity.chat.content.ChatChannelQuery;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0016\u0010\u000f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0012R#\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\u00188\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR!\u0010$\u001a\b\u0012\u0004\u0012\u00020 0\u00188FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u001eR\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020 0\u00188\u0006¢\u0006\f\n\u0004\b%\u0010\u001c\u001a\u0004\b&\u0010\u001e¨\u0006("}, d2 = {"Lnet/one97/paytm/wallet/viewmodel/ChatChannelViewModel;", "Landroidx/lifecycle/Q5YIo;", "Lcom/paytm/android/chat/RFQ3AA8;", "chatContentProvider", "<init>", "(Lcom/paytm/android/chat/RFQ3AA8;)V", "", "queryLimit", "", "n40GqHTQ", "(I)V", "njNibPNp", "Lcom/paytm/android/chat/RFQ3AA8;", "vo5p9AUA", "I", "channelSizeMT", "Lcom/paytm/android/chat/W7Cnq5;", "gmzPK", "Lcom/paytm/android/chat/W7Cnq5;", "queryAdapterForPaging", "zYD7SXW6", "queryAdapterForZeroState", "xINpNt2d", "queryAdapterForScanner", "Lkotlinx/coroutines/flow/HicDZW;", "Landroidx/paging/CWlPQz9u;", "Lnet/one97/paytm/common/entity/chat/content/model/MPCChatChannel;", "fdmP9GD", "Lkotlinx/coroutines/flow/HicDZW;", "getPagedChannels", "()Lkotlinx/coroutines/flow/HicDZW;", "pagedChannels", "Lnet/one97/paytm/common/entity/chat/content/model/ChatQueryResult;", "vskcqLTQ", "Lkotlin/Lazy;", "getChatChannels", "chatChannels", "pz7TsV", "pRC4y", "scannerChannels", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatChannelViewModel extends Q5YIo {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final HicDZW pagedChannels;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final W7Cnq5 queryAdapterForPaging;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final com.paytm.android.chat.RFQ3AA8 chatContentProvider;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final HicDZW scannerChannels;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public int channelSizeMT;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final Lazy chatChannels;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final W7Cnq5 queryAdapterForScanner;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final W7Cnq5 queryAdapterForZeroState;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        int label;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatChannelViewModel.this.new MY3jR(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ChatChannelViewModel.this.channelSizeMT = p454op.AAnYcst.zDWsfFRp().getIntegerFromGTM("channelSizeMT", 40);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public ChatChannelViewModel(com.paytm.android.chat.RFQ3AA8 chatContentProvider) {
        Intrinsics.checkNotNullParameter(chatContentProvider, "chatContentProvider");
        this.chatContentProvider = chatContentProvider;
        this.channelSizeMT = 40;
        Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new MY3jR(null), 2, null);
        CJRCommonNetworkCall.VerticalId verticalId = CJRCommonNetworkCall.VerticalId.WALLET;
        ChatChannelQuery.Builder builder = new ChatChannelQuery.Builder();
        builder.pageSize = 20;
        builder.enablePlaceholder = true;
        builder.limit = IntCompanionObject.MAX_VALUE;
        builder.shouldFetchLastMessage = true;
        Unit unit = Unit.INSTANCE;
        W7Cnq5 w7Cnq5ELbhX59K = chatContentProvider.eLbhX59K(verticalId, builder.build());
        this.queryAdapterForPaging = w7Cnq5ELbhX59K;
        ChatChannelQuery.Builder builder2 = new ChatChannelQuery.Builder();
        builder2.limit = this.channelSizeMT;
        builder2.pageSize = 20;
        builder2.enablePlaceholder = true;
        builder2.shouldFetchLastMessage = true;
        this.queryAdapterForZeroState = chatContentProvider.eLbhX59K(verticalId, builder2.build());
        ChatChannelQuery.Builder builder3 = new ChatChannelQuery.Builder();
        builder3.pageSize = 20;
        W7Cnq5 w7Cnq5ELbhX59K2 = chatContentProvider.eLbhX59K(verticalId, builder3.build());
        this.queryAdapterForScanner = w7Cnq5ELbhX59K2;
        this.pagedChannels = XbU7b.eszJ2B0a(w7Cnq5ELbhX59K.eLbhX59K(), CuakH3s9.eszJ2B0a(this));
        this.chatChannels = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.wallet.viewmodel.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatChannelViewModel.mdZSo(this.njNibPNp);
            }
        });
        this.scannerChannels = w7Cnq5ELbhX59K2.aXYSYCVY();
    }

    public static final HicDZW mdZSo(ChatChannelViewModel chatChannelViewModel) {
        return chatChannelViewModel.queryAdapterForZeroState.aXYSYCVY();
    }

    public static final Unit ueK9oLv(int i10, ChatChannelQuery.Builder updateQuery) {
        Intrinsics.checkNotNullParameter(updateQuery, "$this$updateQuery");
        updateQuery.limit = i10;
        updateQuery.pageSize = i10;
        return Unit.INSTANCE;
    }

    public final void n40GqHTQ(final int queryLimit) {
        W7Cnq5.MY3jR.eszJ2B0a(this.queryAdapterForScanner, 0L, new Function1() { // from class: net.one97.paytm.wallet.viewmodel.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChatChannelViewModel.ueK9oLv(queryLimit, (ChatChannelQuery.Builder) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: pRC4y, reason: from getter */
    public final HicDZW getScannerChannels() {
        return this.scannerChannels;
    }
}
