package com.paytm.android.pd.tomobilenew.usecase;

import com.paytm.network.CJRCommonNetworkCall;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.chat.content.ChatChannelQuery;
import net.one97.paytm.common.entity.chat.content.model.ChannelCustomType;
import net.one97.paytm.common.entity.chat.content.model.ChatQueryResult;
import net.one97.paytm.common.entity.chat.content.model.MPCChatChannel;
import p524r4.QueryRule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class LksRT6 implements XR9Xco {
    public final com.paytm.android.pd.tomobilenew.reminders.usecase.MY3jR aXYSYCVY;
    public final AfGFIA eLbhX59K;
    public final O3.RFQ3AA8 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LksRT6.this.osx7Pl0E(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;

        /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.usecase.LksRT6$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1143MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;

            /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.usecase.LksRT6$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            public static final class C1144MY3jR extends ContinuationImpl {
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                public C1144MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C1143MY3jR.this.emit(null, this);
                }
            }

            public C1143MY3jR(kotlinx.coroutines.flow.JQAVH jqavh) {
                this.njNibPNp = jqavh;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.JQAVH
            public final Object emit(Object obj, Continuation continuation) {
                C1144MY3jR c1144MY3jR;
                if (continuation instanceof C1144MY3jR) {
                    c1144MY3jR = (C1144MY3jR) continuation;
                    int i10 = c1144MY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c1144MY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        c1144MY3jR = new C1144MY3jR(continuation);
                    }
                } else {
                    c1144MY3jR = new C1144MY3jR(continuation);
                }
                Object obj2 = c1144MY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = c1144MY3jR.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                    if (obj instanceof ChatQueryResult.ChatChannels) {
                        c1144MY3jR.label = 1;
                        if (jqavh.emit(obj, c1144MY3jR) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj2);
                }
                return Unit.INSTANCE;
            }
        }

        public MY3jR(kotlinx.coroutines.flow.HicDZW hicDZW) {
            this.njNibPNp = hicDZW;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new C1143MY3jR(jqavh), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$14;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LksRT6.this.eszJ2B0a(null, null, 0, null, null, null, null, this);
        }
    }

    public LksRT6(O3.RFQ3AA8 communicator, com.paytm.android.pd.tomobilenew.reminders.usecase.MY3jR constructSuggestionDeeplink, AfGFIA perfTracesUseCase) {
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        Intrinsics.checkNotNullParameter(constructSuggestionDeeplink, "constructSuggestionDeeplink");
        Intrinsics.checkNotNullParameter(perfTracesUseCase, "perfTracesUseCase");
        this.eszJ2B0a = communicator;
        this.aXYSYCVY = constructSuggestionDeeplink;
        this.eLbhX59K = perfTracesUseCase;
    }

    public static final Unit ivfTYNl(QueryRule queryRule, int i10, com.paytm.android.pd.tomobilenew.usecase.RFQ3AA8 chatQuery) {
        Intrinsics.checkNotNullParameter(chatQuery, "$this$chatQuery");
        Boolean boolIsPinned = queryRule.isPinned();
        chatQuery.eLbhX59K(boolIsPinned != null ? boolIsPinned.booleanValue() : false);
        List<String> customType = queryRule.getCustomType();
        if (customType != null && !customType.isEmpty()) {
            List<String> customType2 = queryRule.getCustomType();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(customType2, 10));
            Iterator<T> it2 = customType2.iterator();
            while (it2.hasNext()) {
                arrayList.add(ChannelCustomType.INSTANCE.custom((String) it2.next()));
            }
            chatQuery.aXYSYCVY(arrayList);
        }
        Integer limit = queryRule.getLimit();
        chatQuery.zDWsfFRp(Integer.valueOf((limit != null ? limit.intValue() : 0) + i10));
        return Unit.INSTANCE;
    }

    public final boolean dUI84(QueryRule queryRule) {
        Integer limit = queryRule.getLimit();
        if (limit == null || limit.intValue() != 0) {
            return true;
        }
        IMpOqqn.eLbhX59K("Rule limit is 0, skipping rule with id " + queryRule.getRuleID(), "RuleValidation");
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:103:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:104:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:109:0x0534 A[LOOP:1: B:107:0x052e->B:109:0x0534, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:112:0x0567  */
    /* JADX WARN: Code duplicated, block: B:113:0x056c  */
    /* JADX WARN: Code duplicated, block: B:116:0x057d  */
    /* JADX WARN: Code duplicated, block: B:117:0x0582  */
    /* JADX WARN: Code duplicated, block: B:139:0x063a  */
    /* JADX WARN: Code duplicated, block: B:158:0x0662 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x01ef A[ADDED_TO_REGION, EDGE_INSN: B:159:0x01ef->B:39:0x01ef BREAK  A[LOOP:2: B:23:0x018a->B:140:0x064d], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x0190  */
    /* JADX WARN: Code duplicated, block: B:27:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:29:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:32:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:41:0x0213  */
    /* JADX WARN: Code duplicated, block: B:44:0x0247  */
    /* JADX WARN: Code duplicated, block: B:62:0x0367  */
    /* JADX WARN: Code duplicated, block: B:64:0x036c  */
    /* JADX WARN: Code duplicated, block: B:67:0x0383  */
    /* JADX WARN: Code duplicated, block: B:69:0x038a  */
    /* JADX WARN: Code duplicated, block: B:73:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:75:0x042b  */
    /* JADX WARN: Code duplicated, block: B:76:0x0430  */
    /* JADX WARN: Code duplicated, block: B:79:0x043d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x0443  */
    /* JADX WARN: Code duplicated, block: B:84:0x0479 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x047b  */
    /* JADX WARN: Code duplicated, block: B:86:0x047e  */
    /* JADX WARN: Code duplicated, block: B:87:0x0481  */
    /* JADX WARN: Code duplicated, block: B:90:0x0489  */
    /* JADX WARN: Code duplicated, block: B:91:0x048c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0494  */
    /* JADX WARN: Code duplicated, block: B:96:0x049b  */
    /* JADX WARN: Code duplicated, block: B:99:0x04a4  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x02ef -> B:143:0x0300). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.paytm.android.pd.tomobilenew.usecase.XR9Xco
    public java.lang.Object eszJ2B0a(java.lang.String r78, java.util.List r79, int r80, java.lang.String r81, java.lang.String r82, java.lang.Long r83, com.paytm.android.pd.tomobilenew.usecase.VX4rr r84, kotlin.coroutines.Continuation r85) {
        /*
            Method dump skipped, instruction units count: 1708
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.pd.tomobilenew.usecase.LksRT6.eszJ2B0a(java.lang.String, java.util.List, int, java.lang.String, java.lang.String, java.lang.Long, com.paytm.android.pd.tomobilenew.usecase.VX4rr, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object osx7Pl0E(com.paytm.android.pd.tomobilenew.usecase.AAnYcst aAnYcst, Continuation continuation) {
        AAnYcst aAnYcst2;
        Set<? extends ChannelCustomType> setEmptySet;
        List<MPCChatChannel> listEmptyList;
        if (continuation instanceof AAnYcst) {
            aAnYcst2 = (AAnYcst) continuation;
            int i10 = aAnYcst2.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aAnYcst2.label = i10 - Integer.MIN_VALUE;
            } else {
                aAnYcst2 = new AAnYcst(continuation);
            }
        } else {
            aAnYcst2 = new AAnYcst(continuation);
        }
        Object objNyeBEo = aAnYcst2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objNyeBEo);
            ChatChannelQuery.Builder builder = new ChatChannelQuery.Builder();
            Integer numAXYSYCVY = aAnYcst.aXYSYCVY();
            ChatChannelQuery.Builder limit = builder.setLimit(numAXYSYCVY != null ? numAXYSYCVY.intValue() : 0);
            List listEszJ2B0a = aAnYcst.eszJ2B0a();
            if (listEszJ2B0a == null || (setEmptySet = CollectionsKt.toSet(listEszJ2B0a)) == null) {
                setEmptySet = SetsKt.emptySet();
            }
            MY3jR mY3jR = new MY3jR(this.eszJ2B0a.asrpyB(CJRCommonNetworkCall.VerticalId.PAYTM_DISCOVERY, limit.setCustomTypes(setEmptySet).setPinnedChannelsOnly(aAnYcst.eLbhX59K()).setShouldFetchLastMessage(true).build()).aXYSYCVY());
            aAnYcst2.label = 1;
            objNyeBEo = kotlinx.coroutines.flow.Lx1jI.nyeBEo(mY3jR, aAnYcst2);
            if (objNyeBEo == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objNyeBEo);
        }
        ChatQueryResult.ChatChannels chatChannels = (ChatQueryResult.ChatChannels) objNyeBEo;
        if (chatChannels == null || (listEmptyList = chatChannels.channels) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        IMpOqqn.zDWsfFRp("result: " + listEmptyList.size(), null, 2, null);
        return listEmptyList;
    }

    public final com.paytm.android.pd.tomobilenew.usecase.AAnYcst zDWsfFRp(final QueryRule queryRule, final int i10) {
        return IMpOqqn.aXYSYCVY(new Function1() { // from class: com.paytm.android.pd.tomobilenew.usecase.H8UuVVi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LksRT6.ivfTYNl(queryRule, i10, (RFQ3AA8) obj);
            }
        });
    }
}
