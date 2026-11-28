package net.one97.paytm.wallet.viewmodel;

import androidx.lifecycle.CuakH3s9;
import androidx.lifecycle.Q5YIo;
import androidx.paging.XbU7b;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytm.android.chat.W7Cnq5;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.HicDZW;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.common.entity.chat.content.ChatChannelQuery;
import net.one97.paytm.common.entity.chat.content.model.ChannelCustomType;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001b\u0010\u000b\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR#\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00128\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00128\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018¨\u0006\u001e"}, d2 = {"Lnet/one97/paytm/wallet/viewmodel/ChatChannelViewModelMt;", "Landroidx/lifecycle/Q5YIo;", "Lcom/paytm/android/chat/RFQ3AA8;", "chatContentProvider", "<init>", "(Lcom/paytm/android/chat/RFQ3AA8;)V", "", "njNibPNp", "Lkotlin/Lazy;", "wsnPLH", "()I", "channelSizeMT", "Lcom/paytm/android/chat/W7Cnq5;", "vo5p9AUA", "Lcom/paytm/android/chat/W7Cnq5;", "queryAdapterForPaging", "gmzPK", "queryAdapterForZeroState", "Lkotlinx/coroutines/flow/HicDZW;", "Landroidx/paging/CWlPQz9u;", "Lnet/one97/paytm/common/entity/chat/content/model/MPCChatChannel;", "zYD7SXW6", "Lkotlinx/coroutines/flow/HicDZW;", "getPagedChannels", "()Lkotlinx/coroutines/flow/HicDZW;", "pagedChannels", "Lnet/one97/paytm/common/entity/chat/content/model/ChatQueryResult;", "xINpNt2d", "getChatChannels", "chatChannels", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatChannelViewModelMt extends Q5YIo {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final W7Cnq5 queryAdapterForZeroState;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Lazy channelSizeMT;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final W7Cnq5 queryAdapterForPaging;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final HicDZW chatChannels;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final HicDZW pagedChannels;

    public ChatChannelViewModelMt(com.paytm.android.chat.RFQ3AA8 chatContentProvider) {
        Iterable arrayList;
        Intrinsics.checkNotNullParameter(chatContentProvider, "chatContentProvider");
        this.channelSizeMT = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.wallet.viewmodel.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(ChatChannelViewModelMt.q621agW());
            }
        });
        CJRCommonNetworkCall.VerticalId verticalId = CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER;
        ChatChannelQuery.Builder builder = new ChatChannelQuery.Builder();
        String strZPJpxWz = CJRJarvisApplication.INSTANCE.aXYSYCVY().getAppManager().zPJpxWz("chat_toBankAC_customTypes_Android", "[\"p2p::user\",\"p2p::merchant\",\"p2c::vpa\",\"p2bk::bank\"]");
        if (strZPJpxWz != null) {
            try {
                Object objFromJson = new Gson().fromJson(strZPJpxWz, new TypeToken<List<? extends String>>() { // from class: net.one97.paytm.wallet.viewmodel.ChatChannelViewModelMt$queryAdapterForPaging$1$1$filterTypes$1
                }.getType());
                Intrinsics.checkNotNull(objFromJson);
                arrayList = (List) objFromJson;
            } catch (Exception e10) {
                e10.getLocalizedMessage();
                arrayList = new ArrayList();
            }
            Iterable iterable = arrayList;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                arrayList2.add(ChannelCustomType.INSTANCE.custom((String) it2.next()));
            }
            builder.customTypes = CollectionsKt.toSet(arrayList2);
            builder.pageSize = 20;
            builder.enablePlaceholder = true;
            builder.limit = IntCompanionObject.MAX_VALUE;
            builder.shouldFetchLastMessage = true;
        }
        Unit unit = Unit.INSTANCE;
        W7Cnq5 w7Cnq5ELbhX59K = chatContentProvider.eLbhX59K(verticalId, builder.build());
        this.queryAdapterForPaging = w7Cnq5ELbhX59K;
        CJRCommonNetworkCall.VerticalId verticalId2 = CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER;
        ChatChannelQuery.Builder builder2 = new ChatChannelQuery.Builder();
        builder2.limit = wsnPLH();
        builder2.pageSize = 20;
        builder2.enablePlaceholder = true;
        builder2.shouldFetchLastMessage = true;
        W7Cnq5 w7Cnq5ELbhX59K2 = chatContentProvider.eLbhX59K(verticalId2, builder2.build());
        this.queryAdapterForZeroState = w7Cnq5ELbhX59K2;
        this.pagedChannels = XbU7b.eszJ2B0a(w7Cnq5ELbhX59K.eLbhX59K(), CuakH3s9.eszJ2B0a(this));
        this.chatChannels = w7Cnq5ELbhX59K2.aXYSYCVY();
    }

    public static final int q621agW() {
        return p454op.AAnYcst.zDWsfFRp().getIntegerFromGTM("channelSizeMT", 40);
    }

    public final int wsnPLH() {
        return ((Number) this.channelSizeMT.getValue()).intValue();
    }
}
