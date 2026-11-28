package net.one97.paytm.common.entity.chat.content.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.HicDZW;
import kotlinx.coroutines.flow.Lx1jI;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\u001aC\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000*\b\u0012\u0004\u0012\u00020\u00010\u00002\u001e\b\u0004\u0010\u0006\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001aO\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000*\b\u0012\u0004\u0012\u00020\u00010\u00002*\b\u0004\u0010\u0006\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\tH\u0086\bø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001aI\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000*\b\u0012\u0004\u0012\u00020\u00010\u00002$\b\u0004\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\tH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\r\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0010"}, d2 = {"Lkotlinx/coroutines/flow/HicDZW;", "Lnet/one97/paytm/common/entity/chat/content/model/ChatQueryResult;", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "", "block", "onSyncing", "(Lkotlinx/coroutines/flow/HicDZW;Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/flow/HicDZW;", "Lkotlin/Function2;", "", "Lnet/one97/paytm/common/entity/chat/content/model/MPCChatChannel;", "onChannelsAvailable", "(Lkotlinx/coroutines/flow/HicDZW;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/HicDZW;", "", "onQueryError", "android-module-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ChatQueryResultKt {

    /* JADX INFO: renamed from: net.one97.paytm.common.entity.chat.content.model.ChatQueryResultKt$onChannelsAvailable$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/one97/paytm/common/entity/chat/content/model/ChatQueryResult;"}, k = 3, mv = {2, 0, 0}, xi = SFConstants.STATIC_COMBO_52_RATIO_WIDTH)
    @DebugMetadata(c = "net.one97.paytm.common.entity.chat.content.model.ChatQueryResultKt$onChannelsAvailable$1", f = "ChatQueryResult.kt", i = {}, l = {50}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ChatQueryResult, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<List<MPCChatChannel>, Continuation<? super Unit>, Object> $block;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Function2<? super List<MPCChatChannel>, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$block, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ChatQueryResult chatQueryResult = (ChatQueryResult) this.L$0;
                if (chatQueryResult instanceof ChatQueryResult.ChatChannels) {
                    Function2<List<MPCChatChannel>, Continuation<? super Unit>, Object> function2 = this.$block;
                    List<MPCChatChannel> list = ((ChatQueryResult.ChatChannels) chatQueryResult).channels;
                    this.label = 1;
                    if (function2.invoke(list, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invokeSuspend$$forInline(Object obj) {
            ChatQueryResult chatQueryResult = (ChatQueryResult) this.L$0;
            if (chatQueryResult instanceof ChatQueryResult.ChatChannels) {
                this.$block.invoke(((ChatQueryResult.ChatChannels) chatQueryResult).channels, this);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ChatQueryResult chatQueryResult, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(chatQueryResult, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.common.entity.chat.content.model.ChatQueryResultKt$onQueryError$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/one97/paytm/common/entity/chat/content/model/ChatQueryResult;"}, k = 3, mv = {2, 0, 0}, xi = SFConstants.STATIC_COMBO_52_RATIO_WIDTH)
    @DebugMetadata(c = "net.one97.paytm.common.entity.chat.content.model.ChatQueryResultKt$onQueryError$1", f = "ChatQueryResult.kt", i = {}, l = {61}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25851 extends SuspendLambda implements Function2<ChatQueryResult, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<Throwable, Continuation<? super Unit>, Object> $block;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C25851(Function2<? super Throwable, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C25851> continuation) {
            super(2, continuation);
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C25851 c25851 = new C25851(this.$block, continuation);
            c25851.L$0 = obj;
            return c25851;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ChatQueryResult chatQueryResult = (ChatQueryResult) this.L$0;
                if (chatQueryResult instanceof ChatQueryResult.Failure) {
                    Function2<Throwable, Continuation<? super Unit>, Object> function2 = this.$block;
                    Throwable th2 = ((ChatQueryResult.Failure) chatQueryResult).error;
                    this.label = 1;
                    if (function2.invoke(th2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invokeSuspend$$forInline(Object obj) {
            ChatQueryResult chatQueryResult = (ChatQueryResult) this.L$0;
            if (chatQueryResult instanceof ChatQueryResult.Failure) {
                this.$block.invoke(((ChatQueryResult.Failure) chatQueryResult).error, this);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ChatQueryResult chatQueryResult, Continuation<? super Unit> continuation) {
            return ((C25851) create(chatQueryResult, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.common.entity.chat.content.model.ChatQueryResultKt$onSyncing$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/one97/paytm/common/entity/chat/content/model/ChatQueryResult;"}, k = 3, mv = {2, 0, 0}, xi = SFConstants.STATIC_COMBO_52_RATIO_WIDTH)
    @DebugMetadata(c = "net.one97.paytm.common.entity.chat.content.model.ChatQueryResultKt$onSyncing$1", f = "ChatQueryResult.kt", i = {}, l = {38}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25861 extends SuspendLambda implements Function2<ChatQueryResult, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> $block;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C25861(Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super C25861> continuation) {
            super(2, continuation);
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C25861 c25861 = new C25861(this.$block, continuation);
            c25861.L$0 = obj;
            return c25861;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (((ChatQueryResult) this.L$0) instanceof ChatQueryResult.Syncing) {
                    Function1<Continuation<? super Unit>, Object> function1 = this.$block;
                    this.label = 1;
                    if (function1.invoke(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invokeSuspend$$forInline(Object obj) {
            if (((ChatQueryResult) this.L$0) instanceof ChatQueryResult.Syncing) {
                this.$block.invoke(this);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ChatQueryResult chatQueryResult, Continuation<? super Unit> continuation) {
            return ((C25861) create(chatQueryResult, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final HicDZW onChannelsAvailable(HicDZW hicDZW, Function2<? super List<MPCChatChannel>, ? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(hicDZW, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        return Lx1jI.rrOpSI(hicDZW, new AnonymousClass1(block, null));
    }

    public static final HicDZW onQueryError(HicDZW hicDZW, Function2<? super Throwable, ? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(hicDZW, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        return Lx1jI.rrOpSI(hicDZW, new C25851(block, null));
    }

    public static final HicDZW onSyncing(HicDZW hicDZW, Function1<? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(hicDZW, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        return Lx1jI.rrOpSI(hicDZW, new C25861(block, null));
    }
}
