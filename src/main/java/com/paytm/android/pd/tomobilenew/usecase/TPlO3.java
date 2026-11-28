package com.paytm.android.pd.tomobilenew.usecase;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.concurrent.internal.IXFl.pdEt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.chat.moneytransfer.LastMessage;
import p524r4.QueryRule;
import p524r4.SuggestionExperiment;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class TPlO3 implements Db8eU7XV {
    public final XR9Xco aXYSYCVY;
    public final O5Z56VT6 eLbhX59K;
    public final kotlinx.coroutines.UjGBKKw eszJ2B0a;
    public final H3.MY3jR ivfTYNl;
    public final PGzD6265 zDWsfFRp;
    public static final MY3jR osx7Pl0E = new MY3jR(null);
    public static final int dUI84 = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public GU39Hcg(Continuation<? super GU39Hcg> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TPlO3.this.uTIfLNK0(null, null, 0L, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        final /* synthetic */ SuggestionExperiment $applicableExperiment;
        final /* synthetic */ String $dataSource;
        final /* synthetic */ VX4rr $perfContext;
        final /* synthetic */ String $userId;
        final /* synthetic */ String $variant;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(String str, String str2, String str3, SuggestionExperiment suggestionExperiment, VX4rr vX4rr, Continuation<? super HicDZW> continuation) {
            super(2, continuation);
            this.$userId = str;
            this.$dataSource = str2;
            this.$variant = str3;
            this.$applicableExperiment = suggestionExperiment;
            this.$perfContext = vX4rr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TPlO3.this.new HicDZW(this.$userId, this.$dataSource, this.$variant, this.$applicableExperiment, this.$perfContext, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            com.paytm.android.pd.tomobile.GU39Hcg.eszJ2B0a.uYRSwDm();
            TPlO3 tPlO3 = TPlO3.this;
            String str = this.$userId;
            String str2 = this.$dataSource;
            String str3 = this.$variant;
            SuggestionExperiment suggestionExperiment = this.$applicableExperiment;
            XR9Xco xR9Xco = tPlO3.aXYSYCVY;
            O5Z56VT6 o5z56vt6 = TPlO3.this.eLbhX59K;
            PGzD6265 pGzD6265 = TPlO3.this.zDWsfFRp;
            VX4rr vX4rr = this.$perfContext;
            this.label = 1;
            Object objQ1ORKN = tPlO3.q1ORKN(str, str2, str3, suggestionExperiment, xR9Xco, o5z56vt6, pGzD6265, vX4rr, this);
            return objQ1ORKN == coroutine_suspended ? coroutine_suspended : objQ1ORKN;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super List<p524r4.HicDZW>> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
        public final FtRxP0tp aXYSYCVY;
        public final boolean eLbhX59K;
        public final String eszJ2B0a;

        public LNd998w(String verticalId, FtRxP0tp response, boolean z10) {
            Intrinsics.checkNotNullParameter(verticalId, "verticalId");
            Intrinsics.checkNotNullParameter(response, "response");
            this.eszJ2B0a = verticalId;
            this.aXYSYCVY = response;
            this.eLbhX59K = z10;
        }

        public final boolean aXYSYCVY() {
            return this.eLbhX59K;
        }

        public final String eLbhX59K() {
            return this.eszJ2B0a;
        }

        public final FtRxP0tp eszJ2B0a() {
            return this.aXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues(Integer.valueOf(((p524r4.HicDZW) obj2).getWeight()), Integer.valueOf(((p524r4.HicDZW) obj).getWeight()));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum RFQ3AA8 {
        CHAT("chat", 3),
        REMINDER("reminder", 2),
        CONTACT(p497q7.SFMiYa.CONTACT_MSG, 1);

        private final int priority;
        private final String source;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        public static final MY3jR Companion = new MY3jR(null);

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final RFQ3AA8 eszJ2B0a(String source) {
                RFQ3AA8 next;
                Intrinsics.checkNotNullParameter(source, "source");
                Iterator<RFQ3AA8> it2 = RFQ3AA8.getEntries().iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!Intrinsics.areEqual(next.getSource(), source));
                RFQ3AA8 rfq3aa8 = next;
                return rfq3aa8 == null ? RFQ3AA8.CONTACT : rfq3aa8;
            }

            public MY3jR() {
            }
        }

        RFQ3AA8(String str, int i10) {
            this.source = str;
            this.priority = i10;
        }

        public static EnumEntries<RFQ3AA8> getEntries() {
            return $ENTRIES;
        }

        public final int getPriority() {
            return this.priority;
        }

        public final String getSource() {
            return this.source;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1 $fetch$inlined;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(Continuation continuation, Function1 function1) {
            super(2, continuation);
            this.$fetch$inlined = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new W7Cnq5(continuation, this.$fetch$inlined);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            Function1 function1 = this.$fetch$inlined;
            this.label = 1;
            InlineMarker.mark(6);
            Object objInvoke = function1.invoke(this);
            InlineMarker.mark(7);
            return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super FtRxP0tp> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ SuggestionExperiment $applicableExperiment;
        final /* synthetic */ String $dataSource;
        final /* synthetic */ XR9Xco $getSuggestionsFromChat;
        final /* synthetic */ PGzD6265 $getSuggestionsFromComs;
        final /* synthetic */ O5Z56VT6 $getSuggestionsFromReminders;
        final /* synthetic */ VX4rr $perfContext;
        final /* synthetic */ String $userId;
        final /* synthetic */ String $variant;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        final /* synthetic */ TPlO3 this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ int $bufferLimit;
            final /* synthetic */ List<QueryRule> $comsRule;
            final /* synthetic */ String $dataSource;
            final /* synthetic */ String $experimentID;
            final /* synthetic */ PGzD6265 $getSuggestionsFromComs;
            final /* synthetic */ VX4rr $perfContext;
            final /* synthetic */ String $variant;
            int label;
            final /* synthetic */ TPlO3 this$0;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR extends SuspendLambda implements Function1 {
                final /* synthetic */ int $bufferLimit;
                final /* synthetic */ List<QueryRule> $comsRule;
                final /* synthetic */ String $dataSource;
                final /* synthetic */ String $experimentID;
                final /* synthetic */ PGzD6265 $getSuggestionsFromComs;
                final /* synthetic */ VX4rr $perfContext;
                final /* synthetic */ String $variant;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public MY3jR(PGzD6265 pGzD6265, String str, List<QueryRule> list, int i10, String str2, String str3, VX4rr vX4rr, Continuation<? super MY3jR> continuation) {
                    super(1, continuation);
                    this.$getSuggestionsFromComs = pGzD6265;
                    this.$experimentID = str;
                    this.$comsRule = list;
                    this.$bufferLimit = i10;
                    this.$dataSource = str2;
                    this.$variant = str3;
                    this.$perfContext = vX4rr;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Continuation<?> continuation) {
                    return new MY3jR(this.$getSuggestionsFromComs, this.$experimentID, this.$comsRule, this.$bufferLimit, this.$dataSource, this.$variant, this.$perfContext, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 != 0) {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    ResultKt.throwOnFailure(obj);
                    PGzD6265 pGzD6265 = this.$getSuggestionsFromComs;
                    String str = this.$experimentID;
                    List<QueryRule> list = this.$comsRule;
                    int i11 = this.$bufferLimit;
                    String str2 = this.$dataSource;
                    String str3 = this.$variant;
                    VX4rr vX4rr = this.$perfContext;
                    this.label = 1;
                    Object objEszJ2B0a = PGzD6265.MY3jR.eszJ2B0a(pGzD6265, str, list, i11, str2, str3, null, vX4rr, this, 32, null);
                    return objEszJ2B0a == coroutine_suspended ? coroutine_suspended : objEszJ2B0a;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Continuation<? super FtRxP0tp> continuation) {
                    return ((MY3jR) create(continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(TPlO3 tPlO3, String str, VX4rr vX4rr, List<QueryRule> list, PGzD6265 pGzD6265, int i10, String str2, String str3, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.this$0 = tPlO3;
                this.$experimentID = str;
                this.$perfContext = vX4rr;
                this.$comsRule = list;
                this.$getSuggestionsFromComs = pGzD6265;
                this.$bufferLimit = i10;
                this.$dataSource = str2;
                this.$variant = str3;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AAnYcst(this.this$0, this.$experimentID, this.$perfContext, this.$comsRule, this.$getSuggestionsFromComs, this.$bufferLimit, this.$dataSource, this.$variant, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Exception {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                TPlO3 tPlO3 = this.this$0;
                String str = this.$experimentID;
                Long contacts = tPlO3.ivfTYNl.jNLC3lHE().getContacts();
                long jLongValue = contacts != null ? contacts.longValue() : 0L;
                VX4rr vX4rr = this.$perfContext;
                if (this.$comsRule.isEmpty()) {
                    vX4rr = null;
                }
                MY3jR mY3jR = new MY3jR(this.$getSuggestionsFromComs, this.$experimentID, this.$comsRule, this.$bufferLimit, this.$dataSource, this.$variant, this.$perfContext, null);
                this.label = 1;
                Object objUTIfLNK0 = tPlO3.uTIfLNK0("coms", str, jLongValue, vX4rr, mY3jR, this);
                return objUTIfLNK0 == coroutine_suspended ? coroutine_suspended : objUTIfLNK0;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super LNd998w> continuation) {
                return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w implements Comparator {
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((p524r4.HicDZW) obj2).getWeight()), Integer.valueOf(((p524r4.HicDZW) obj).getWeight()));
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ int $bufferLimit;
            final /* synthetic */ List<QueryRule> $chatRules;
            final /* synthetic */ String $dataSource;
            final /* synthetic */ String $experimentID;
            final /* synthetic */ XR9Xco $getSuggestionsFromChat;
            final /* synthetic */ VX4rr $perfContext;
            final /* synthetic */ String $variant;
            int label;
            final /* synthetic */ TPlO3 this$0;

            /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.usecase.TPlO3$XbU7b$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1146MY3jR extends SuspendLambda implements Function1 {
                final /* synthetic */ int $bufferLimit;
                final /* synthetic */ List<QueryRule> $chatRules;
                final /* synthetic */ String $dataSource;
                final /* synthetic */ String $experimentID;
                final /* synthetic */ XR9Xco $getSuggestionsFromChat;
                final /* synthetic */ VX4rr $perfContext;
                final /* synthetic */ String $variant;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C1146MY3jR(XR9Xco xR9Xco, String str, List<QueryRule> list, int i10, String str2, String str3, VX4rr vX4rr, Continuation<? super C1146MY3jR> continuation) {
                    super(1, continuation);
                    this.$getSuggestionsFromChat = xR9Xco;
                    this.$experimentID = str;
                    this.$chatRules = list;
                    this.$bufferLimit = i10;
                    this.$dataSource = str2;
                    this.$variant = str3;
                    this.$perfContext = vX4rr;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Continuation<?> continuation) {
                    return new C1146MY3jR(this.$getSuggestionsFromChat, this.$experimentID, this.$chatRules, this.$bufferLimit, this.$dataSource, this.$variant, this.$perfContext, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 != 0) {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    ResultKt.throwOnFailure(obj);
                    XR9Xco xR9Xco = this.$getSuggestionsFromChat;
                    String str = this.$experimentID;
                    List<QueryRule> list = this.$chatRules;
                    int i11 = this.$bufferLimit;
                    String str2 = this.$dataSource;
                    String str3 = this.$variant;
                    VX4rr vX4rr = this.$perfContext;
                    this.label = 1;
                    Object objEszJ2B0a = XR9Xco.MY3jR.eszJ2B0a(xR9Xco, str, list, i11, str2, str3, null, vX4rr, this, 32, null);
                    return objEszJ2B0a == coroutine_suspended ? coroutine_suspended : objEszJ2B0a;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Continuation<? super FtRxP0tp> continuation) {
                    return ((C1146MY3jR) create(continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(TPlO3 tPlO3, String str, VX4rr vX4rr, List<QueryRule> list, XR9Xco xR9Xco, int i10, String str2, String str3, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = tPlO3;
                this.$experimentID = str;
                this.$perfContext = vX4rr;
                this.$chatRules = list;
                this.$getSuggestionsFromChat = xR9Xco;
                this.$bufferLimit = i10;
                this.$dataSource = str2;
                this.$variant = str3;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$experimentID, this.$perfContext, this.$chatRules, this.$getSuggestionsFromChat, this.$bufferLimit, this.$dataSource, this.$variant, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Exception {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                TPlO3 tPlO3 = this.this$0;
                String str = this.$experimentID;
                Long chats = tPlO3.ivfTYNl.jNLC3lHE().getChats();
                long jLongValue = chats != null ? chats.longValue() : 0L;
                VX4rr vX4rr = this.$perfContext;
                if (this.$chatRules.isEmpty()) {
                    vX4rr = null;
                }
                C1146MY3jR c1146MY3jR = new C1146MY3jR(this.$getSuggestionsFromChat, this.$experimentID, this.$chatRules, this.$bufferLimit, this.$dataSource, this.$variant, this.$perfContext, null);
                this.label = 1;
                Object objUTIfLNK0 = tPlO3.uTIfLNK0("chat", str, jLongValue, vX4rr, c1146MY3jR, this);
                return objUTIfLNK0 == coroutine_suspended ? coroutine_suspended : objUTIfLNK0;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super LNd998w> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class N1vNRFSd implements Comparator {
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((p524r4.HicDZW) obj2).getWeight()), Integer.valueOf(((p524r4.HicDZW) obj).getWeight()));
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
            final /* synthetic */ int $bufferLimit;
            final /* synthetic */ String $dataSource;
            final /* synthetic */ String $experimentID;
            final /* synthetic */ O5Z56VT6 $getSuggestionsFromReminders;
            final /* synthetic */ VX4rr $perfContext;
            final /* synthetic */ List<QueryRule> $reminderRules;
            final /* synthetic */ String $variant;
            int label;
            final /* synthetic */ TPlO3 this$0;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR extends SuspendLambda implements Function1 {
                final /* synthetic */ int $bufferLimit;
                final /* synthetic */ String $dataSource;
                final /* synthetic */ String $experimentID;
                final /* synthetic */ O5Z56VT6 $getSuggestionsFromReminders;
                final /* synthetic */ VX4rr $perfContext;
                final /* synthetic */ List<QueryRule> $reminderRules;
                final /* synthetic */ String $variant;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public MY3jR(O5Z56VT6 o5z56vt6, String str, List<QueryRule> list, int i10, String str2, String str3, VX4rr vX4rr, Continuation<? super MY3jR> continuation) {
                    super(1, continuation);
                    this.$getSuggestionsFromReminders = o5z56vt6;
                    this.$experimentID = str;
                    this.$reminderRules = list;
                    this.$bufferLimit = i10;
                    this.$dataSource = str2;
                    this.$variant = str3;
                    this.$perfContext = vX4rr;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Continuation<?> continuation) {
                    return new MY3jR(this.$getSuggestionsFromReminders, this.$experimentID, this.$reminderRules, this.$bufferLimit, this.$dataSource, this.$variant, this.$perfContext, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 != 0) {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    ResultKt.throwOnFailure(obj);
                    O5Z56VT6 o5z56vt6 = this.$getSuggestionsFromReminders;
                    String str = this.$experimentID;
                    List<QueryRule> list = this.$reminderRules;
                    int i11 = this.$bufferLimit;
                    String str2 = this.$dataSource;
                    String str3 = this.$variant;
                    VX4rr vX4rr = this.$perfContext;
                    this.label = 1;
                    Object objEszJ2B0a = O5Z56VT6.MY3jR.eszJ2B0a(o5z56vt6, str, list, i11, str2, str3, null, vX4rr, this, 32, null);
                    return objEszJ2B0a == coroutine_suspended ? coroutine_suspended : objEszJ2B0a;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Continuation<? super FtRxP0tp> continuation) {
                    return ((MY3jR) create(continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RFQ3AA8(TPlO3 tPlO3, String str, VX4rr vX4rr, List<QueryRule> list, O5Z56VT6 o5z56vt6, int i10, String str2, String str3, Continuation<? super RFQ3AA8> continuation) {
                super(2, continuation);
                this.this$0 = tPlO3;
                this.$experimentID = str;
                this.$perfContext = vX4rr;
                this.$reminderRules = list;
                this.$getSuggestionsFromReminders = o5z56vt6;
                this.$bufferLimit = i10;
                this.$dataSource = str2;
                this.$variant = str3;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new RFQ3AA8(this.this$0, this.$experimentID, this.$perfContext, this.$reminderRules, this.$getSuggestionsFromReminders, this.$bufferLimit, this.$dataSource, this.$variant, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Exception {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                TPlO3 tPlO3 = this.this$0;
                String str = this.$experimentID;
                Long reminders = tPlO3.ivfTYNl.jNLC3lHE().getReminders();
                long jLongValue = reminders != null ? reminders.longValue() : 0L;
                VX4rr vX4rr = this.$perfContext;
                if (this.$reminderRules.isEmpty()) {
                    vX4rr = null;
                }
                MY3jR mY3jR = new MY3jR(this.$getSuggestionsFromReminders, this.$experimentID, this.$reminderRules, this.$bufferLimit, this.$dataSource, this.$variant, this.$perfContext, null);
                this.label = 1;
                Object objUTIfLNK0 = tPlO3.uTIfLNK0("discovery_reminders", str, jLongValue, vX4rr, mY3jR, this);
                return objUTIfLNK0 == coroutine_suspended ? coroutine_suspended : objUTIfLNK0;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super LNd998w> continuation) {
                return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.usecase.TPlO3$XbU7b$XbU7b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1147XbU7b implements Comparator {
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((p524r4.HicDZW) obj2).getWeight()), Integer.valueOf(((p524r4.HicDZW) obj).getWeight()));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(String str, SuggestionExperiment suggestionExperiment, TPlO3 tPlO3, String str2, String str3, VX4rr vX4rr, XR9Xco xR9Xco, O5Z56VT6 o5z56vt6, PGzD6265 pGzD6265, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$userId = str;
            this.$applicableExperiment = suggestionExperiment;
            this.this$0 = tPlO3;
            this.$variant = str2;
            this.$dataSource = str3;
            this.$perfContext = vX4rr;
            this.$getSuggestionsFromChat = xR9Xco;
            this.$getSuggestionsFromReminders = o5z56vt6;
            this.$getSuggestionsFromComs = pGzD6265;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence invokeSuspend$lambda$4(p524r4.HicDZW hicDZW) {
            return "(" + hicDZW.getDisplayName() + " | " + hicDZW.getRuleID() + ")";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence invokeSuspend$lambda$5(p524r4.HicDZW hicDZW) {
            return "(" + hicDZW.getDisplayName() + " | " + hicDZW.getRuleID() + ")";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence invokeSuspend$lambda$6(p524r4.HicDZW hicDZW) {
            return "(" + hicDZW.getDisplayName() + " | " + hicDZW.getRuleID() + ")";
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            XbU7b xbU7b = new XbU7b(this.$userId, this.$applicableExperiment, this.this$0, this.$variant, this.$dataSource, this.$perfContext, this.$getSuggestionsFromChat, this.$getSuggestionsFromReminders, this.$getSuggestionsFromComs, continuation);
            xbU7b.L$0 = obj;
            return xbU7b;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super List<p524r4.HicDZW>> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:105:0x0436 A[EDGE_INSN: B:105:0x0436->B:69:0x0436 BREAK  A[LOOP:0: B:66:0x03d2->B:68:0x03e2], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:111:0x0700 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:113:0x06ed A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:64:0x02d2  */
        /* JADX WARN: Code duplicated, block: B:68:0x03e2 A[LOOP:0: B:66:0x03d2->B:68:0x03e2, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:72:0x0485 A[LOOP:1: B:70:0x047f->B:72:0x0485, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:76:0x0512 A[LOOP:2: B:74:0x050c->B:76:0x0512, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:80:0x05d3 A[LOOP:3: B:78:0x05cd->B:80:0x05d3, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:84:0x062c A[LOOP:4: B:82:0x0626->B:84:0x062c, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:88:0x06f3  */
        /* JADX WARN: Code duplicated, block: B:94:0x0719 A[LOOP:6: B:92:0x0713->B:94:0x0719, LOOP_END] */
        /* JADX WARN: Instruction removed from duplicated block: B:68:0x03e2, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:72:0x0485, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:76:0x0512, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:80:0x05d3, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:84:0x062c, please report this as an issue */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.ZTkvew3 zTkvew3AXYSYCVY;
            Object objRjljd6i;
            List list;
            kotlinx.coroutines.ZTkvew3 zTkvew3;
            List list2;
            List list3;
            String str;
            List<QueryRule> list4;
            int i10;
            LNd998w lNd998w;
            Object objRjljd6i2;
            kotlinx.coroutines.ZTkvew3 zTkvew4;
            List list5;
            List list6;
            List<QueryRule> list7;
            LNd998w lNd998w2;
            Object objRjljd6i3;
            int i11;
            LNd998w lNd998w3;
            LNd998w lNd998w4;
            List list8;
            String str2;
            ArrayList arrayList;
            Iterator it2;
            List list9;
            List list10;
            ArrayList arrayList2;
            Iterator it3;
            ArrayList arrayList3;
            Iterator it4;
            List listOyaOvpOs;
            ArrayList arrayList4;
            ArrayList arrayList5;
            ArrayList arrayList6;
            Iterator it5;
            VX4rr vX4rr;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i12 = this.label;
            String str3 = "suggestion_provider";
            if (i12 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
                KpPYc30.eLbhX59K("Initiating suggestions processing for user: " + this.$userId, null, 2, null);
                SuggestionExperiment suggestionExperiment = this.$applicableExperiment;
                if (suggestionExperiment == null) {
                    return CollectionsKt.emptyList();
                }
                p373m4.MY3jR.eszJ2B0a.eszJ2B0a("suggestion_provider", "applicableExperiment experimentID " + suggestionExperiment.getExperimentID());
                Integer targetCount = this.$applicableExperiment.getTargetCount();
                int iIntValue = targetCount != null ? targetCount.intValue() : 12;
                List<QueryRule> queryRules = this.$applicableExperiment.getQueryRules();
                if (queryRules == null) {
                    queryRules = CollectionsKt.emptyList();
                }
                String experimentID = this.$applicableExperiment.getExperimentID();
                if (experimentID == null) {
                    experimentID = "-1";
                }
                String str4 = experimentID;
                KpPYc30.eLbhX59K("Applicable experiment: " + this.$applicableExperiment.getExperimentID(), null, 2, null);
                KpPYc30.eLbhX59K("Applicable rules " + queryRules, null, 2, null);
                TPlO3 tPlO3 = this.this$0;
                ArrayList arrayList7 = new ArrayList();
                for (Object obj2 : queryRules) {
                    if (tPlO3.jAM6dcNA((QueryRule) obj2)) {
                        arrayList7.add(obj2);
                    }
                }
                KpPYc30.eLbhX59K("Valid applicable rules: " + arrayList7.size(), null, 2, null);
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = new ArrayList();
                ArrayList arrayList11 = new ArrayList();
                for (Object obj3 : arrayList7) {
                    if (Intrinsics.areEqual(((QueryRule) obj3).getVerticalID(), "chat")) {
                        arrayList11.add(obj3);
                    }
                }
                ArrayList arrayList12 = new ArrayList();
                Iterator it6 = arrayList7.iterator();
                while (it6.hasNext()) {
                    Object next = it6.next();
                    Iterator it7 = it6;
                    if (Intrinsics.areEqual(((QueryRule) next).getVerticalID(), "discovery_reminders")) {
                        arrayList12.add(next);
                    }
                    it6 = it7;
                }
                ArrayList arrayList13 = new ArrayList();
                for (Object obj4 : arrayList7) {
                    ArrayList arrayList14 = arrayList12;
                    if (Intrinsics.areEqual(((QueryRule) obj4).getVerticalID(), "coms")) {
                        arrayList13.add(obj4);
                    }
                    arrayList12 = arrayList14;
                }
                kotlinx.coroutines.ZTkvew3 zTkvew3AXYSYCVY2 = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, null, null, new MY3jR(this.this$0, str4, this.$perfContext, arrayList11, this.$getSuggestionsFromChat, iIntValue, this.$dataSource, this.$variant, null), 3, null);
                kotlinx.coroutines.ZTkvew3 zTkvew3AXYSYCVY3 = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, null, null, new RFQ3AA8(this.this$0, str4, this.$perfContext, arrayList12, this.$getSuggestionsFromReminders, iIntValue, this.$dataSource, this.$variant, null), 3, null);
                zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, null, null, new AAnYcst(this.this$0, str4, this.$perfContext, arrayList13, this.$getSuggestionsFromComs, iIntValue, this.$dataSource, this.$variant, null), 3, null);
                this.L$0 = queryRules;
                this.L$1 = str4;
                this.L$2 = arrayList8;
                this.L$3 = arrayList9;
                this.L$4 = arrayList10;
                this.L$5 = zTkvew3AXYSYCVY3;
                this.L$6 = zTkvew3AXYSYCVY;
                this.I$0 = iIntValue;
                this.label = 1;
                objRjljd6i = zTkvew3AXYSYCVY2.rjljd6i(this);
                if (objRjljd6i != coroutine_suspended) {
                    list = arrayList8;
                    zTkvew3 = zTkvew3AXYSYCVY3;
                    list2 = arrayList9;
                    list3 = arrayList10;
                    str = str4;
                    list4 = queryRules;
                    i10 = iIntValue;
                }
                return coroutine_suspended;
            }
            if (i12 == 1) {
                i10 = this.I$0;
                zTkvew3AXYSYCVY = (kotlinx.coroutines.ZTkvew3) this.L$6;
                zTkvew3 = (kotlinx.coroutines.ZTkvew3) this.L$5;
                list3 = (List) this.L$4;
                list2 = (List) this.L$3;
                list = (List) this.L$2;
                str = (String) this.L$1;
                list4 = (List) this.L$0;
                ResultKt.throwOnFailure(obj);
                objRjljd6i = obj;
            } else {
                if (i12 == 2) {
                    i10 = this.I$0;
                    LNd998w lNd998w5 = (LNd998w) this.L$6;
                    zTkvew4 = (kotlinx.coroutines.ZTkvew3) this.L$5;
                    list3 = (List) this.L$4;
                    list2 = (List) this.L$3;
                    list = (List) this.L$2;
                    str = (String) this.L$1;
                    list4 = (List) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objRjljd6i2 = obj;
                    str3 = "suggestion_provider";
                    lNd998w = lNd998w5;
                    list5 = list3;
                    list6 = list;
                    list7 = list4;
                    lNd998w2 = (LNd998w) objRjljd6i2;
                    this.L$0 = list7;
                    this.L$1 = str;
                    this.L$2 = list6;
                    this.L$3 = list2;
                    this.L$4 = list5;
                    this.L$5 = lNd998w;
                    this.L$6 = lNd998w2;
                    this.I$0 = i10;
                    this.label = 3;
                    objRjljd6i3 = zTkvew4.rjljd6i(this);
                    if (objRjljd6i3 != coroutine_suspended) {
                        i11 = i10;
                        lNd998w3 = lNd998w2;
                        lNd998w4 = lNd998w;
                        list8 = list2;
                        str2 = str;
                    }
                    return coroutine_suspended;
                }
                if (i12 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i11 = this.I$0;
                lNd998w3 = (LNd998w) this.L$6;
                lNd998w4 = (LNd998w) this.L$5;
                list5 = (List) this.L$4;
                list8 = (List) this.L$3;
                list6 = (List) this.L$2;
                String str5 = (String) this.L$1;
                list7 = (List) this.L$0;
                ResultKt.throwOnFailure(obj);
                str3 = "suggestion_provider";
                str2 = str5;
                objRjljd6i3 = obj;
            }
            LNd998w lNd998w6 = (LNd998w) objRjljd6i3;
            FtRxP0tp ftRxP0tpEszJ2B0a = lNd998w4.eszJ2B0a();
            FtRxP0tp ftRxP0tpEszJ2B0a2 = lNd998w3.eszJ2B0a();
            FtRxP0tp ftRxP0tpEszJ2B0a3 = lNd998w6.eszJ2B0a();
            KpPYc30.aXYSYCVY("Chat mainList suggestions: \n" + CollectionsKt.joinToString$default(ftRxP0tpEszJ2B0a.aXYSYCVY(), null, null, null, 0, null, new Function1() { // from class: com.paytm.android.pd.tomobilenew.usecase.Q5YIo
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj5) {
                    return TPlO3.XbU7b.invokeSuspend$lambda$4((p524r4.HicDZW) obj5);
                }
            }, 31, null), "SuggestionResponse");
            KpPYc30.aXYSYCVY("Reminder mainList suggestions: \n" + CollectionsKt.joinToString$default(ftRxP0tpEszJ2B0a2.aXYSYCVY(), null, null, null, 0, null, new Function1() { // from class: com.paytm.android.pd.tomobilenew.usecase.CuakH3s9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj5) {
                    return TPlO3.XbU7b.invokeSuspend$lambda$5((p524r4.HicDZW) obj5);
                }
            }, 31, null), "SuggestionResponse");
            KpPYc30.aXYSYCVY("Coms mainList suggestions: \n" + CollectionsKt.joinToString$default(ftRxP0tpEszJ2B0a3.aXYSYCVY(), null, null, null, 0, null, new Function1() { // from class: com.paytm.android.pd.tomobilenew.usecase.IJQvNt
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj5) {
                    return TPlO3.XbU7b.invokeSuspend$lambda$6((p524r4.HicDZW) obj5);
                }
            }, 31, null), "SuggestionResponse");
            list6.addAll(CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) ftRxP0tpEszJ2B0a.aXYSYCVY(), (Iterable) ftRxP0tpEszJ2B0a2.aXYSYCVY()), (Iterable) ftRxP0tpEszJ2B0a3.aXYSYCVY()));
            list8.addAll(CollectionsKt.plus((Collection) ftRxP0tpEszJ2B0a.eszJ2B0a(), (Iterable) ftRxP0tpEszJ2B0a2.eszJ2B0a()));
            list5.addAll(ftRxP0tpEszJ2B0a3.eszJ2B0a());
            KpPYc30.aXYSYCVY("Main suggestion list: " + list6.size(), "MainSuggestionList");
            p373m4.MY3jR mY3jR = p373m4.MY3jR.eszJ2B0a;
            List list11 = list6;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list11, 10));
            it2 = list11.iterator();
            while (true) {
                list9 = list5;
                list10 = list8;
                if (it2.hasNext()) {
                    break;
                }
                p524r4.HicDZW hicDZW = (p524r4.HicDZW) it2.next();
                List list12 = list6;
                List<QueryRule> list13 = list7;
                Iterator it8 = it2;
                arrayList.add("(" + hicDZW.getDisplayName() + " | " + hicDZW.getConstructedFromSource() + " | " + hicDZW.getRuleID() + " | " + hicDZW.getCombinedRuleIds() + "})\n");
                list5 = list9;
                list8 = list10;
                list6 = list12;
                list7 = list13;
                it2 = it8;
                lNd998w3 = lNd998w3;
            }
            LNd998w lNd998w7 = lNd998w3;
            List list14 = list6;
            List<QueryRule> list15 = list7;
            mY3jR.eszJ2B0a("MainSuggestionList", "mainSuggestionList " + arrayList);
            KpPYc30.eLbhX59K("Chat/Reminder backup list: " + list10.size(), null, 2, null);
            p373m4.MY3jR mY3jR2 = p373m4.MY3jR.eszJ2B0a;
            List list16 = list10;
            arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list16, 10));
            for (it3 = list16.iterator(); it3.hasNext(); it3 = it3) {
                p524r4.HicDZW hicDZW2 = (p524r4.HicDZW) it3.next();
                arrayList2.add("(" + hicDZW2.getDisplayName() + " | " + hicDZW2.getConstructedFromSource() + " | " + hicDZW2.getRuleID() + " | " + hicDZW2.getCombinedRuleIds() + "})\n");
            }
            mY3jR2.eszJ2B0a("ChatReminderBackupList", "chatReminderBackupList " + arrayList2);
            KpPYc30.eLbhX59K("Coms backup list: " + list9.size(), null, 2, null);
            p373m4.MY3jR mY3jR3 = p373m4.MY3jR.eszJ2B0a;
            List list17 = list9;
            arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list17, 10));
            it4 = list17.iterator();
            while (it4.hasNext()) {
                p524r4.HicDZW hicDZW3 = (p524r4.HicDZW) it4.next();
                Iterator it9 = it4;
                arrayList3.add("(" + hicDZW3.getDisplayName() + " | " + hicDZW3.getConstructedFromSource() + " | " + hicDZW3.getRuleID() + " | " + hicDZW3.getCombinedRuleIds() + "})\n");
                it4 = it9;
                lNd998w4 = lNd998w4;
            }
            LNd998w lNd998w8 = lNd998w4;
            mY3jR3.eszJ2B0a("ComsBackupList", pdEt.MDZWIIVYBkqWW + arrayList3);
            String str6 = str3;
            p373m4.MY3jR.eszJ2B0a.eszJ2B0a(str6, "mainList size " + list14.size() + " chatAndReminderBackupList size " + list10.size() + " comsBackupList size " + list9.size());
            listOyaOvpOs = this.this$0.oyaOvpOs(CollectionsKt.sortedWith(list11, new LNd998w()), CollectionsKt.sortedWith(list16, new N1vNRFSd()), CollectionsKt.sortedWith(list17, new C1147XbU7b()), i11);
            List<p524r4.HicDZW> list18 = listOyaOvpOs;
            for (p524r4.HicDZW hicDZW4 : list18) {
                KpPYc30.aXYSYCVY("(" + hicDZW4.getDisplayName() + " | " + hicDZW4.getConstructedFromSource() + " | " + hicDZW4.getRuleID() + " | " + hicDZW4.getCombinedRuleIds() + "})", "FinalSortedList");
            }
            p373m4.MY3jR mY3jR4 = p373m4.MY3jR.eszJ2B0a;
            arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list18, 10));
            for (p524r4.HicDZW hicDZW5 : list18) {
                arrayList4.add("(" + hicDZW5.getDisplayName() + " | " + hicDZW5.getConstructedFromSource() + " | " + hicDZW5.getRuleID() + " | " + hicDZW5.getCombinedRuleIds() + "})\n");
            }
            mY3jR4.eszJ2B0a(str6, "suggestionList " + arrayList4);
            List list19 = listOyaOvpOs;
            com.paytm.android.pd.tomobile.GU39Hcg.eszJ2B0a.uTIfLNK0(MapsKt.hashMapOf(TuplesKt.to("screenName", "suggestions"), TuplesKt.to("hasItems", String.valueOf(list19.isEmpty() ^ true)), TuplesKt.to(p497q7.SFMiYa.INSURANCE_VARIENT, this.$variant), TuplesKt.to("source", this.$dataSource), TuplesKt.to("numOfRules", String.valueOf(list15.size())), TuplesKt.to("expId", String.valueOf(this.$applicableExperiment.getExperimentID()))));
            List listListOf = CollectionsKt.listOf((Object[]) new LNd998w[]{lNd998w8, lNd998w7, lNd998w6});
            arrayList5 = new ArrayList();
            for (Object obj5 : listListOf) {
                if (((LNd998w) obj5).aXYSYCVY()) {
                    arrayList5.add(obj5);
                }
            }
            arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
            it5 = arrayList5.iterator();
            while (it5.hasNext()) {
                arrayList6.add(((LNd998w) it5.next()).eLbhX59K());
            }
            if (!arrayList6.isEmpty() && !list19.isEmpty() && (vX4rr = this.$perfContext) != null) {
                vX4rr.aXYSYCVY(new ZnYtB8l("partial_render", str2, null, null, null, CollectionsKt.joinToString$default(arrayList6, ",", null, null, 0, null, null, 62, null), null, Boxing.boxLong(listOyaOvpOs.size()), false, 348, null));
                Unit unit = Unit.INSTANCE;
            }
            return listOyaOvpOs;
            lNd998w = (LNd998w) objRjljd6i;
            this.L$0 = list4;
            this.L$1 = str;
            this.L$2 = list;
            this.L$3 = list2;
            this.L$4 = list3;
            this.L$5 = zTkvew3AXYSYCVY;
            this.L$6 = lNd998w;
            this.I$0 = i10;
            this.label = 2;
            objRjljd6i2 = zTkvew3.rjljd6i(this);
            if (objRjljd6i2 != coroutine_suspended) {
                zTkvew4 = zTkvew3AXYSYCVY;
                list5 = list3;
                list6 = list;
                list7 = list4;
                lNd998w2 = (LNd998w) objRjljd6i2;
                this.L$0 = list7;
                this.L$1 = str;
                this.L$2 = list6;
                this.L$3 = list2;
                this.L$4 = list5;
                this.L$5 = lNd998w;
                this.L$6 = lNd998w2;
                this.I$0 = i10;
                this.label = 3;
                objRjljd6i3 = zTkvew4.rjljd6i(this);
                if (objRjljd6i3 != coroutine_suspended) {
                    i11 = i10;
                    lNd998w3 = lNd998w2;
                    lNd998w4 = lNd998w;
                    list8 = list2;
                    str2 = str;
                    LNd998w lNd998w9 = (LNd998w) objRjljd6i3;
                    FtRxP0tp ftRxP0tpEszJ2B0a4 = lNd998w4.eszJ2B0a();
                    FtRxP0tp ftRxP0tpEszJ2B0a5 = lNd998w3.eszJ2B0a();
                    FtRxP0tp ftRxP0tpEszJ2B0a6 = lNd998w9.eszJ2B0a();
                    KpPYc30.aXYSYCVY("Chat mainList suggestions: \n" + CollectionsKt.joinToString$default(ftRxP0tpEszJ2B0a4.aXYSYCVY(), null, null, null, 0, null, new Function1() { // from class: com.paytm.android.pd.tomobilenew.usecase.Q5YIo
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj6) {
                            return TPlO3.XbU7b.invokeSuspend$lambda$4((p524r4.HicDZW) obj6);
                        }
                    }, 31, null), "SuggestionResponse");
                    KpPYc30.aXYSYCVY("Reminder mainList suggestions: \n" + CollectionsKt.joinToString$default(ftRxP0tpEszJ2B0a5.aXYSYCVY(), null, null, null, 0, null, new Function1() { // from class: com.paytm.android.pd.tomobilenew.usecase.CuakH3s9
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj6) {
                            return TPlO3.XbU7b.invokeSuspend$lambda$5((p524r4.HicDZW) obj6);
                        }
                    }, 31, null), "SuggestionResponse");
                    KpPYc30.aXYSYCVY("Coms mainList suggestions: \n" + CollectionsKt.joinToString$default(ftRxP0tpEszJ2B0a6.aXYSYCVY(), null, null, null, 0, null, new Function1() { // from class: com.paytm.android.pd.tomobilenew.usecase.IJQvNt
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj6) {
                            return TPlO3.XbU7b.invokeSuspend$lambda$6((p524r4.HicDZW) obj6);
                        }
                    }, 31, null), "SuggestionResponse");
                    list6.addAll(CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) ftRxP0tpEszJ2B0a4.aXYSYCVY(), (Iterable) ftRxP0tpEszJ2B0a5.aXYSYCVY()), (Iterable) ftRxP0tpEszJ2B0a6.aXYSYCVY()));
                    list8.addAll(CollectionsKt.plus((Collection) ftRxP0tpEszJ2B0a4.eszJ2B0a(), (Iterable) ftRxP0tpEszJ2B0a5.eszJ2B0a()));
                    list5.addAll(ftRxP0tpEszJ2B0a6.eszJ2B0a());
                    KpPYc30.aXYSYCVY("Main suggestion list: " + list6.size(), "MainSuggestionList");
                    p373m4.MY3jR mY3jR5 = p373m4.MY3jR.eszJ2B0a;
                    List list110 = list6;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list110, 10));
                    it2 = list110.iterator();
                    while (true) {
                        list9 = list5;
                        list10 = list8;
                        if (it2.hasNext()) {
                            break;
                            break;
                        }
                        p524r4.HicDZW hicDZW6 = (p524r4.HicDZW) it2.next();
                        List list111 = list6;
                        List<QueryRule> list112 = list7;
                        Iterator it10 = it2;
                        arrayList.add("(" + hicDZW6.getDisplayName() + " | " + hicDZW6.getConstructedFromSource() + " | " + hicDZW6.getRuleID() + " | " + hicDZW6.getCombinedRuleIds() + "})\n");
                        list5 = list9;
                        list8 = list10;
                        list6 = list111;
                        list7 = list112;
                        it2 = it10;
                        lNd998w3 = lNd998w3;
                    }
                    LNd998w lNd998w10 = lNd998w3;
                    List list113 = list6;
                    List<QueryRule> list114 = list7;
                    mY3jR5.eszJ2B0a("MainSuggestionList", "mainSuggestionList " + arrayList);
                    KpPYc30.eLbhX59K("Chat/Reminder backup list: " + list10.size(), null, 2, null);
                    p373m4.MY3jR mY3jR6 = p373m4.MY3jR.eszJ2B0a;
                    List list115 = list10;
                    arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list115, 10));
                    while (it3.hasNext()) {
                        p524r4.HicDZW hicDZW7 = (p524r4.HicDZW) it3.next();
                        arrayList2.add("(" + hicDZW7.getDisplayName() + " | " + hicDZW7.getConstructedFromSource() + " | " + hicDZW7.getRuleID() + " | " + hicDZW7.getCombinedRuleIds() + "})\n");
                    }
                    mY3jR6.eszJ2B0a("ChatReminderBackupList", "chatReminderBackupList " + arrayList2);
                    KpPYc30.eLbhX59K("Coms backup list: " + list9.size(), null, 2, null);
                    p373m4.MY3jR mY3jR7 = p373m4.MY3jR.eszJ2B0a;
                    List list116 = list9;
                    arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list116, 10));
                    it4 = list116.iterator();
                    while (it4.hasNext()) {
                        p524r4.HicDZW hicDZW8 = (p524r4.HicDZW) it4.next();
                        Iterator it11 = it4;
                        arrayList3.add("(" + hicDZW8.getDisplayName() + " | " + hicDZW8.getConstructedFromSource() + " | " + hicDZW8.getRuleID() + " | " + hicDZW8.getCombinedRuleIds() + "})\n");
                        it4 = it11;
                        lNd998w4 = lNd998w4;
                    }
                    LNd998w lNd998w11 = lNd998w4;
                    mY3jR7.eszJ2B0a("ComsBackupList", pdEt.MDZWIIVYBkqWW + arrayList3);
                    String str7 = str3;
                    p373m4.MY3jR.eszJ2B0a.eszJ2B0a(str7, "mainList size " + list113.size() + " chatAndReminderBackupList size " + list10.size() + " comsBackupList size " + list9.size());
                    listOyaOvpOs = this.this$0.oyaOvpOs(CollectionsKt.sortedWith(list110, new LNd998w()), CollectionsKt.sortedWith(list115, new N1vNRFSd()), CollectionsKt.sortedWith(list116, new C1147XbU7b()), i11);
                    List<p524r4.HicDZW> list117 = listOyaOvpOs;
                    while (r3.hasNext()) {
                        KpPYc30.aXYSYCVY("(" + hicDZW4.getDisplayName() + " | " + hicDZW4.getConstructedFromSource() + " | " + hicDZW4.getRuleID() + " | " + hicDZW4.getCombinedRuleIds() + "})", "FinalSortedList");
                    }
                    p373m4.MY3jR mY3jR8 = p373m4.MY3jR.eszJ2B0a;
                    arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list117, 10));
                    while (r2.hasNext()) {
                        arrayList4.add("(" + hicDZW5.getDisplayName() + " | " + hicDZW5.getConstructedFromSource() + " | " + hicDZW5.getRuleID() + " | " + hicDZW5.getCombinedRuleIds() + "})\n");
                    }
                    mY3jR8.eszJ2B0a(str7, "suggestionList " + arrayList4);
                    List list118 = listOyaOvpOs;
                    com.paytm.android.pd.tomobile.GU39Hcg.eszJ2B0a.uTIfLNK0(MapsKt.hashMapOf(TuplesKt.to("screenName", "suggestions"), TuplesKt.to("hasItems", String.valueOf(list118.isEmpty() ^ true)), TuplesKt.to(p497q7.SFMiYa.INSURANCE_VARIENT, this.$variant), TuplesKt.to("source", this.$dataSource), TuplesKt.to("numOfRules", String.valueOf(list114.size())), TuplesKt.to("expId", String.valueOf(this.$applicableExperiment.getExperimentID()))));
                    List listListOf2 = CollectionsKt.listOf((Object[]) new LNd998w[]{lNd998w11, lNd998w10, lNd998w9});
                    arrayList5 = new ArrayList();
                    while (r3.hasNext()) {
                        if (((LNd998w) obj5).aXYSYCVY()) {
                            arrayList5.add(obj5);
                        }
                    }
                    arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
                    it5 = arrayList5.iterator();
                    while (it5.hasNext()) {
                        arrayList6.add(((LNd998w) it5.next()).eLbhX59K());
                    }
                    if (!arrayList6.isEmpty()) {
                        vX4rr.aXYSYCVY(new ZnYtB8l("partial_render", str2, null, null, null, CollectionsKt.joinToString$default(arrayList6, ",", null, null, 0, null, null, 62, null), null, Boxing.boxLong(listOyaOvpOs.size()), false, 348, null));
                        Unit unit2 = Unit.INSTANCE;
                    }
                    return listOyaOvpOs;
                }
            }
            return coroutine_suspended;
        }
    }

    public TPlO3(kotlinx.coroutines.UjGBKKw ioDispatcher, XR9Xco getSuggestionsFromChat, O5Z56VT6 getSuggestionsFromReminders, PGzD6265 getSuggestionsFromComs, H3.MY3jR configStore) {
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(getSuggestionsFromChat, "getSuggestionsFromChat");
        Intrinsics.checkNotNullParameter(getSuggestionsFromReminders, "getSuggestionsFromReminders");
        Intrinsics.checkNotNullParameter(getSuggestionsFromComs, "getSuggestionsFromComs");
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        this.eszJ2B0a = ioDispatcher;
        this.aXYSYCVY = getSuggestionsFromChat;
        this.eLbhX59K = getSuggestionsFromReminders;
        this.zDWsfFRp = getSuggestionsFromComs;
        this.ivfTYNl = configStore;
    }

    public final AAnYcst bsO5Vo(p524r4.HicDZW hicDZW, AAnYcst aAnYcst) {
        Object next;
        p524r4.HicDZW hicDZW2;
        String phoneNumber = hicDZW.getPhoneNumber();
        if (phoneNumber != null && (hicDZW2 = (p524r4.HicDZW) aAnYcst.eLbhX59K().get(phoneNumber)) != null) {
            KpPYc30.aXYSYCVY("Found duplicate phone number: " + phoneNumber, "ProcessSuggestion");
            Pair pair = hicDZW2.getWeight() >= hicDZW.getWeight() ? TuplesKt.to(hicDZW2, hicDZW) : TuplesKt.to(hicDZW, hicDZW2);
            p524r4.HicDZW hicDZW3 = (p524r4.HicDZW) pair.component1();
            p524r4.HicDZW hicDZW4 = (p524r4.HicDZW) pair.component2();
            p373m4.MY3jR.eszJ2B0a.eszJ2B0a("suggestion_provider", "Found duplicate phone number merging (" + hicDZW4.getDisplayName() + " | " + hicDZW4.getRuleID() + ") with (" + hicDZW3.getDisplayName() + " | " + hicDZW3.getRuleID() + ")");
            return n84TFkA9(aAnYcst, hicDZW3, hicDZW4);
        }
        if (hicDZW.getIdentifier().length() > 0 && aAnYcst.aXYSYCVY().contains(hicDZW.getIdentifier())) {
            KpPYc30.aXYSYCVY("Found duplicate identifier: " + hicDZW.getIdentifier(), "ProcessSuggestion");
            Iterator it2 = aAnYcst.zDWsfFRp().iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!Intrinsics.areEqual(((p524r4.HicDZW) next).getIdentifier(), hicDZW.getIdentifier()));
            p524r4.HicDZW hicDZW5 = (p524r4.HicDZW) next;
            if (hicDZW5 != null) {
                Pair pair2 = hicDZW5.getWeight() >= hicDZW.getWeight() ? TuplesKt.to(hicDZW5, hicDZW) : TuplesKt.to(hicDZW, hicDZW5);
                p524r4.HicDZW hicDZW6 = (p524r4.HicDZW) pair2.component1();
                p524r4.HicDZW hicDZW7 = (p524r4.HicDZW) pair2.component2();
                p373m4.MY3jR.eszJ2B0a.eszJ2B0a("suggestion_provider", "Found duplicate identifier merging (" + hicDZW7.getDisplayName() + " | " + hicDZW7.getRuleID() + ") with (" + hicDZW6.getDisplayName() + " | " + hicDZW6.getRuleID() + ")");
                return n84TFkA9(aAnYcst, hicDZW6, hicDZW7);
            }
        }
        return aAnYcst.eszJ2B0a(CollectionsKt.plus((Collection<? extends p524r4.HicDZW>) aAnYcst.zDWsfFRp(), hicDZW), hicDZW.getPhoneNumber() != null ? MapsKt.plus(aAnYcst.eLbhX59K(), TuplesKt.to(hicDZW.getPhoneNumber(), hicDZW)) : aAnYcst.eLbhX59K(), SetsKt.plus((Set<? extends String>) aAnYcst.aXYSYCVY(), hicDZW.getIdentifier()));
    }

    @Override // com.paytm.android.pd.tomobilenew.usecase.Db8eU7XV
    public Object eszJ2B0a(String str, String str2, String str3, SuggestionExperiment suggestionExperiment, VX4rr vX4rr, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(this.eszJ2B0a, new HicDZW(str, str2, str3, suggestionExperiment, vX4rr, null), continuation);
    }

    public final boolean jAM6dcNA(QueryRule queryRule) {
        String ruleID = queryRule.getRuleID();
        if (ruleID == null || ruleID.length() == 0) {
            KpPYc30.aXYSYCVY("Rule ID is null or empty, skipping rule", "RuleValidation");
            return false;
        }
        String verticalID = queryRule.getVerticalID();
        if (verticalID == null || verticalID.length() == 0) {
            KpPYc30.aXYSYCVY("Vertical ID is null or empty, skipping rule with id: " + queryRule.getRuleID(), "RuleValidation");
            return false;
        }
        String source = queryRule.getSource();
        if (source == null || source.length() == 0) {
            KpPYc30.aXYSYCVY("Source is null or empty, skipping rule with id: " + queryRule.getRuleID(), "RuleValidation");
            return false;
        }
        if (queryRule.getWeight() != null) {
            return true;
        }
        KpPYc30.aXYSYCVY("Weight is null, skipping rule with id: " + queryRule.getRuleID(), "RuleValidation");
        return false;
    }

    public final String mTWLV(p524r4.HicDZW hicDZW, p524r4.HicDZW hicDZW2) {
        RFQ3AA8.MY3jR mY3jR = RFQ3AA8.Companion;
        if (mY3jR.eszJ2B0a(hicDZW.getConstructedFromSource()).getPriority() < mY3jR.eszJ2B0a(hicDZW2.getConstructedFromSource()).getPriority()) {
            return hicDZW2.getPhoneNumber();
        }
        String phoneNumber = hicDZW.getPhoneNumber();
        return phoneNumber == null ? hicDZW2.getPhoneNumber() : phoneNumber;
    }

    public final AAnYcst n84TFkA9(AAnYcst aAnYcst, p524r4.HicDZW hicDZW, p524r4.HicDZW hicDZW2) {
        String experimentID = hicDZW.getExperimentID();
        String ruleID = hicDZW.getRuleID();
        int weight = hicDZW.getWeight();
        String source = hicDZW.getSource();
        String identifier = hicDZW.getIdentifier();
        String strRJCQt16 = rJCQt16(hicDZW, hicDZW2);
        String constructedFromSource = hicDZW.getConstructedFromSource();
        String strUYRSwDm = uYRSwDm(hicDZW, hicDZW2);
        String strMTWLV = mTWLV(hicDZW, hicDZW2);
        String strYxejkub = yxejkub(hicDZW, hicDZW2);
        String userId = hicDZW.getUserId();
        if (userId == null) {
            userId = hicDZW2.getUserId();
        }
        String channelUrl = hicDZW.getChannelUrl();
        if (channelUrl == null) {
            channelUrl = hicDZW2.getChannelUrl();
        }
        String customType = hicDZW.getCustomType();
        if (customType == null) {
            customType = hicDZW2.getCustomType();
        }
        Integer unreadCount = hicDZW.getUnreadCount();
        if (unreadCount == null) {
            unreadCount = hicDZW2.getUnreadCount();
        }
        LastMessage lastMessage = hicDZW.getLastMessage();
        if (lastMessage == null) {
            lastMessage = hicDZW2.getLastMessage();
        }
        Boolean boolIsChannelPinned = hicDZW.isChannelPinned();
        if (boolIsChannelPinned == null) {
            boolIsChannelPinned = hicDZW2.isChannelPinned();
        }
        Boolean boolIsChannelMuted = hicDZW.isChannelMuted();
        if (boolIsChannelMuted == null) {
            boolIsChannelMuted = hicDZW2.isChannelMuted();
        }
        String reminderIdentifier = hicDZW.getReminderIdentifier();
        if (reminderIdentifier == null) {
            reminderIdentifier = hicDZW2.getReminderIdentifier();
        }
        Integer reminderType = hicDZW.getReminderType();
        if (reminderType == null) {
            reminderType = hicDZW2.getReminderType();
        }
        Integer remType = hicDZW.getRemType();
        if (remType == null) {
            remType = hicDZW2.getRemType();
        }
        Integer recurrenceDay = hicDZW.getRecurrenceDay();
        if (recurrenceDay == null) {
            recurrenceDay = hicDZW2.getRecurrenceDay();
        }
        Integer recurrenceType = hicDZW.getRecurrenceType();
        if (recurrenceType == null) {
            recurrenceType = hicDZW2.getRecurrenceType();
        }
        Double amount = hicDZW.getAmount();
        if (amount == null) {
            amount = hicDZW2.getAmount();
        }
        String payeeVpa = hicDZW.getPayeeVpa();
        if (payeeVpa == null) {
            payeeVpa = hicDZW2.getPayeeVpa();
        }
        String payeeAccountRefId = hicDZW.getPayeeAccountRefId();
        if (payeeAccountRefId == null) {
            payeeAccountRefId = hicDZW2.getPayeeAccountRefId();
        }
        String payeeMid = hicDZW.getPayeeMid();
        if (payeeMid == null) {
            payeeMid = hicDZW2.getPayeeMid();
        }
        Long lastTxnTimeMillis = hicDZW.getLastTxnTimeMillis();
        if (lastTxnTimeMillis == null) {
            lastTxnTimeMillis = hicDZW2.getLastTxnTimeMillis();
        }
        Long expiryTimeMillis = hicDZW.getExpiryTimeMillis();
        if (expiryTimeMillis == null) {
            expiryTimeMillis = hicDZW2.getExpiryTimeMillis();
        }
        Integer score = hicDZW.getScore();
        if (score == null) {
            score = hicDZW2.getScore();
        }
        String contactName = hicDZW.getContactName();
        if (contactName == null) {
            contactName = hicDZW2.getContactName();
        }
        String contactId = hicDZW.getContactId();
        if (contactId == null) {
            contactId = hicDZW2.getContactId();
        }
        p524r4.HicDZW hicDZWCopy = hicDZW.copy(experimentID, ruleID, weight, source, identifier, strRJCQt16, hicDZW.getCombinedRuleIds() + "," + hicDZW2.getCombinedRuleIds(), strUYRSwDm, strMTWLV, strYxejkub, userId, channelUrl, customType, unreadCount, lastMessage, boolIsChannelPinned, boolIsChannelMuted, reminderIdentifier, reminderType, remType, recurrenceDay, recurrenceType, amount, payeeVpa, payeeAccountRefId, payeeMid, lastTxnTimeMillis, expiryTimeMillis, score, contactName, contactId, MapsKt.plus(hicDZW.getMetadata(), hicDZW2.getMetadata()), constructedFromSource);
        List listZDWsfFRp = aAnYcst.zDWsfFRp();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listZDWsfFRp) {
            if (!Intrinsics.areEqual(((p524r4.HicDZW) obj).getIdentifier(), hicDZW.getIdentifier())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (!Intrinsics.areEqual(((p524r4.HicDZW) obj2).getIdentifier(), hicDZW2.getIdentifier())) {
                arrayList2.add(obj2);
            }
        }
        List listPlus = CollectionsKt.plus((Collection<? extends p524r4.HicDZW>) arrayList2, hicDZWCopy);
        Set setPlus = SetsKt.plus((Set<? extends String>) SetsKt.minus((Set<? extends String>) SetsKt.minus((Set<? extends String>) aAnYcst.aXYSYCVY(), hicDZW.getIdentifier()), hicDZW2.getIdentifier()), hicDZWCopy.getIdentifier());
        Map mutableMap = MapsKt.toMutableMap(aAnYcst.eLbhX59K());
        String phoneNumber = hicDZW.getPhoneNumber();
        if (phoneNumber != null) {
        }
        String phoneNumber2 = hicDZW2.getPhoneNumber();
        if (phoneNumber2 != null) {
        }
        String phoneNumber3 = hicDZWCopy.getPhoneNumber();
        if (phoneNumber3 != null) {
            mutableMap.put(phoneNumber3, hicDZWCopy);
        }
        return new AAnYcst(listPlus, mutableMap, setPlus);
    }

    public final List oyaOvpOs(List list, List list2, List list3, int i10) {
        KpPYc30.eLbhX59K("Starting list merge:", null, 2, null);
        KpPYc30.eLbhX59K("Main list: " + list.size(), null, 2, null);
        KpPYc30.eLbhX59K("Chat/Reminder backup: " + list2.size(), null, 2, null);
        KpPYc30.eLbhX59K("Contact backup: " + list3.size(), null, 2, null);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            p524r4.HicDZW hicDZW = (p524r4.HicDZW) it2.next();
            KpPYc30.aXYSYCVY("Main list suggestion: (" + hicDZW.getDisplayName() + " | " + hicDZW.getConstructedFromSource() + " | " + hicDZW.getRuleID() + ")", "MainList");
        }
        return zPJpxWz(list, list2, list3, i10);
    }

    public final Object q1ORKN(String str, String str2, String str3, SuggestionExperiment suggestionExperiment, XR9Xco xR9Xco, O5Z56VT6 o5z56vt6, PGzD6265 pGzD6265, VX4rr vX4rr, Continuation continuation) {
        return kotlinx.coroutines.YcaGN.dUI84(new XbU7b(str, suggestionExperiment, this, str3, str2, vX4rr, xR9Xco, o5z56vt6, pGzD6265, null), continuation);
    }

    public final List qLLw0g(List list) {
        AAnYcst aAnYcst = new AAnYcst(null, null, null, 7, null);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            aAnYcst = bsO5Vo((p524r4.HicDZW) it2.next(), aAnYcst);
        }
        List listZDWsfFRp = aAnYcst.zDWsfFRp();
        KpPYc30.eLbhX59K("Deduplication complete: " + list.size() + " -> " + listZDWsfFRp.size() + " suggestions", null, 2, null);
        return listZDWsfFRp;
    }

    public final String rJCQt16(p524r4.HicDZW hicDZW, p524r4.HicDZW hicDZW2) {
        RFQ3AA8.MY3jR mY3jR = RFQ3AA8.Companion;
        return mY3jR.eszJ2B0a(hicDZW.getConstructedFromSource()).getPriority() >= mY3jR.eszJ2B0a(hicDZW2.getConstructedFromSource()).getPriority() ? hicDZW.getDeeplink() : hicDZW2.getDeeplink();
    }

    public final List rtsRj(List list, List list2) {
        return qLLw0g(CollectionsKt.plus((Collection) list, (Iterable) list2));
    }

    /* JADX WARN: Code duplicated, block: B:73:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x011b, code lost:
    
        if (r1 == r3) goto L53;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r14v0, types: [com.paytm.android.pd.tomobilenew.usecase.VX4rr, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v2, types: [long] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9, types: [long] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.List, kotlin.jvm.internal.DefaultConstructorMarker] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13, types: [long] */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18, types: [com.paytm.android.pd.tomobilenew.usecase.VX4rr] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2, types: [com.paytm.android.pd.tomobilenew.usecase.VX4rr] */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r8v35 */
    /* JADX WARN: Type inference failed for: r8v36 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object uTIfLNK0(java.lang.String r29, java.lang.String r30, long r31, com.paytm.android.pd.tomobilenew.usecase.VX4rr r33, kotlin.jvm.functions.Function1 r34, kotlin.coroutines.Continuation r35) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 462
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.pd.tomobilenew.usecase.TPlO3.uTIfLNK0(java.lang.String, java.lang.String, long, com.paytm.android.pd.tomobilenew.usecase.VX4rr, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final String uYRSwDm(p524r4.HicDZW hicDZW, p524r4.HicDZW hicDZW2) {
        RFQ3AA8.MY3jR mY3jR = RFQ3AA8.Companion;
        return mY3jR.eszJ2B0a(hicDZW.getConstructedFromSource()).getPriority() >= mY3jR.eszJ2B0a(hicDZW2.getConstructedFromSource()).getPriority() ? hicDZW.getDisplayName() : hicDZW2.getDisplayName();
    }

    public final String yxejkub(p524r4.HicDZW hicDZW, p524r4.HicDZW hicDZW2) {
        RFQ3AA8.MY3jR mY3jR = RFQ3AA8.Companion;
        if (mY3jR.eszJ2B0a(hicDZW.getConstructedFromSource()).getPriority() < mY3jR.eszJ2B0a(hicDZW2.getConstructedFromSource()).getPriority()) {
            return hicDZW2.getImageURL();
        }
        String imageURL = hicDZW.getImageURL();
        return imageURL == null ? hicDZW2.getImageURL() : imageURL;
    }

    public final List zPJpxWz(List list, List list2, List list3, int i10) {
        List listQLLw0g = qLLw0g(list);
        KpPYc30.eLbhX59K("After initial dedup: " + listQLLw0g.size(), null, 2, null);
        p373m4.MY3jR.eszJ2B0a.eszJ2B0a("suggestion_provider", "After initial dedupe suggestion size " + listQLLw0g.size());
        List<p524r4.HicDZW> list4 = listQLLw0g;
        for (p524r4.HicDZW hicDZW : list4) {
            KpPYc30.aXYSYCVY("Deduped suggestion: (" + hicDZW.getDisplayName() + " | " + hicDZW.getConstructedFromSource() + " | " + hicDZW.getRuleID() + ")", "InitialDedupe");
        }
        p373m4.MY3jR mY3jR = p373m4.MY3jR.eszJ2B0a;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
        for (Iterator it2 = list4.iterator(); it2.hasNext(); it2 = it2) {
            p524r4.HicDZW hicDZW2 = (p524r4.HicDZW) it2.next();
            arrayList.add("(" + hicDZW2.getDisplayName() + " | " + hicDZW2.getConstructedFromSource() + " | " + hicDZW2.getRuleID() + " | " + hicDZW2.getCombinedRuleIds() + "})\n");
        }
        mY3jR.eszJ2B0a("suggestion_provider", "initialDedupe " + arrayList);
        if (listQLLw0g.size() < i10) {
            int size = i10 - listQLLw0g.size();
            KpPYc30.eLbhX59K("Adding from chat/reminder backup (slots: " + size + ")", null, 2, null);
            p373m4.MY3jR.eszJ2B0a.eszJ2B0a("suggestion_provider", "Adding from chat/reminder backup (slots: " + size + ")");
            List listRtsRj = rtsRj(listQLLw0g, CollectionsKt.take(list2, size));
            KpPYc30.eLbhX59K("After chat/reminder merge: " + listRtsRj.size(), null, 2, null);
            List<p524r4.HicDZW> list5 = listRtsRj;
            for (p524r4.HicDZW hicDZW3 : list5) {
                KpPYc30.aXYSYCVY("Deduped suggestion: (" + hicDZW3.getDisplayName() + " | " + hicDZW3.getConstructedFromSource() + " | " + hicDZW3.getRuleID() + ")", "BackupReminderDedupe");
            }
            p373m4.MY3jR mY3jR2 = p373m4.MY3jR.eszJ2B0a;
            mY3jR2.eszJ2B0a("suggestion_provider", "After chat/reminder merge suggestion size " + listRtsRj.size());
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
            for (Iterator it3 = list5.iterator(); it3.hasNext(); it3 = it3) {
                p524r4.HicDZW hicDZW4 = (p524r4.HicDZW) it3.next();
                List list6 = listRtsRj;
                arrayList2.add("(" + hicDZW4.getDisplayName() + " | " + hicDZW4.getConstructedFromSource() + " | " + hicDZW4.getRuleID() + " | " + hicDZW4.getCombinedRuleIds() + "})\n");
                listRtsRj = list6;
            }
            mY3jR2.eszJ2B0a("suggestion_provider", "dedupeWithChatAndReminderBackupList " + arrayList2);
            listQLLw0g = listRtsRj;
        }
        if (listQLLw0g.size() < i10) {
            int size2 = i10 - listQLLw0g.size();
            KpPYc30.eLbhX59K("Adding from contact backup (slots: " + size2 + ")", null, 2, null);
            p373m4.MY3jR.eszJ2B0a.eszJ2B0a("suggestion_provider", "Adding from contact backup (slots: " + size2 + ")");
            listQLLw0g = rtsRj(listQLLw0g, CollectionsKt.take(list3, size2));
            KpPYc30.eLbhX59K("After contact merge: " + listQLLw0g.size(), null, 2, null);
            List<p524r4.HicDZW> list7 = listQLLw0g;
            for (p524r4.HicDZW hicDZW5 : list7) {
                KpPYc30.aXYSYCVY("Deduped suggestion: (" + hicDZW5.getDisplayName() + " | " + hicDZW5.getConstructedFromSource() + " | " + hicDZW5.getRuleID() + ")", "BackupContactDedupe");
            }
            p373m4.MY3jR mY3jR3 = p373m4.MY3jR.eszJ2B0a;
            mY3jR3.eszJ2B0a("suggestion_provider", "After contact merge suggestion size " + listQLLw0g.size());
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list7, 10));
            for (p524r4.HicDZW hicDZW6 : list7) {
                arrayList3.add("(" + hicDZW6.getDisplayName() + " | " + hicDZW6.getConstructedFromSource() + " | " + hicDZW6.getRuleID() + " | " + hicDZW6.getCombinedRuleIds() + "})\n");
            }
            mY3jR3.eszJ2B0a("suggestion_provider", "dedupeWithChatAndReminderBackupList " + arrayList3);
        }
        return CollectionsKt.take(CollectionsKt.sortedWith(listQLLw0g, new N1vNRFSd()), i10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final Map aXYSYCVY;
        public final Set eLbhX59K;
        public final List eszJ2B0a;

        public AAnYcst(List suggestions, Map phoneNumberMap, Set identifierSet) {
            Intrinsics.checkNotNullParameter(suggestions, "suggestions");
            Intrinsics.checkNotNullParameter(phoneNumberMap, "phoneNumberMap");
            Intrinsics.checkNotNullParameter(identifierSet, "identifierSet");
            this.eszJ2B0a = suggestions;
            this.aXYSYCVY = phoneNumberMap;
            this.eLbhX59K = identifierSet;
        }

        public final Set aXYSYCVY() {
            return this.eLbhX59K;
        }

        public final Map eLbhX59K() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K);
        }

        public final AAnYcst eszJ2B0a(List suggestions, Map phoneNumberMap, Set identifierSet) {
            Intrinsics.checkNotNullParameter(suggestions, "suggestions");
            Intrinsics.checkNotNullParameter(phoneNumberMap, "phoneNumberMap");
            Intrinsics.checkNotNullParameter(identifierSet, "identifierSet");
            return new AAnYcst(suggestions, phoneNumberMap, identifierSet);
        }

        public int hashCode() {
            return (((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode();
        }

        public String toString() {
            return "DeduplicationResult(suggestions=" + this.eszJ2B0a + ", phoneNumberMap=" + this.aXYSYCVY + ", identifierSet=" + this.eLbhX59K + ")";
        }

        public final List zDWsfFRp() {
            return this.eszJ2B0a;
        }

        public /* synthetic */ AAnYcst(List list, Map map, Set set, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? CollectionsKt.emptyList() : list, (i10 & 2) != 0 ? MapsKt.emptyMap() : map, (i10 & 4) != 0 ? SetsKt.emptySet() : set);
        }
    }
}
