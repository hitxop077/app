package net.one97.paytm.common.entity.chat.content;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a'\u0010\u0000\u001a\u00020\u00012\u0019\b\u0002\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0007"}, d2 = {"ChatChannelQuery", "Lnet/one97/paytm/common/entity/chat/content/ChatChannelQuery;", "builder", "Lkotlin/Function1;", "Lnet/one97/paytm/common/entity/chat/content/ChatChannelQuery$Builder;", "", "Lkotlin/ExtensionFunctionType;", "android-module-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ChatChannelQueryKt {
    public static final ChatChannelQuery ChatChannelQuery(Function1<? super ChatChannelQuery.Builder, Unit> builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        ChatChannelQuery.Builder builder2 = new ChatChannelQuery.Builder();
        builder.invoke(builder2);
        return builder2.build();
    }

    public static /* synthetic */ ChatChannelQuery ChatChannelQuery$default(Function1 builder, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            builder = new Function1<ChatChannelQuery.Builder, Unit>() { // from class: net.one97.paytm.common.entity.chat.content.ChatChannelQueryKt.ChatChannelQuery.1
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(ChatChannelQuery.Builder builder2) {
                    Intrinsics.checkNotNullParameter(builder2, "<this>");
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ChatChannelQuery.Builder builder2) {
                    invoke2(builder2);
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(builder, "builder");
        ChatChannelQuery.Builder builder2 = new ChatChannelQuery.Builder();
        builder.invoke(builder2);
        return builder2.build();
    }
}
