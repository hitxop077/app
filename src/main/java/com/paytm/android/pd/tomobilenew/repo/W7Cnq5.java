package com.paytm.android.pd.tomobilenew.repo;

import android.content.Context;
import com.google.gson.Gson;
import java.io.File;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.LongUnaryOperator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import p524r4.CachedSuggestion;
import p524r4.SuggestionExperiment;
import p524r4.SuggestionSnapshot;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class W7Cnq5 implements com.paytm.android.pd.tomobilenew.repo.N1vNRFSd {
    public final UjGBKKw aXYSYCVY;
    public final p349lb.MY3jR dUI84;
    public final com.paytm.android.pd.tomobilenew.repo.AAnYcst eLbhX59K;
    public final File eszJ2B0a;
    public final Gson ivfTYNl;
    public final AtomicLong oZ7qYn;
    public final File osx7Pl0E;
    public long rjljd6i;
    public final Function0 zDWsfFRp;
    public static final AAnYcst zPJpxWz = new AAnYcst(null);
    public static final int qLLw0g = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ SuggestionExperiment $experiment;
        final /* synthetic */ boolean $hasContactPermission;
        final /* synthetic */ Long $ttlSeconds;
        final /* synthetic */ String $userId;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(String str, SuggestionExperiment suggestionExperiment, boolean z10, Long l10, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$userId = str;
            this.$experiment = suggestionExperiment;
            this.$hasContactPermission = z10;
            this.$ttlSeconds = l10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final long invokeSuspend$lambda$4(SuggestionSnapshot suggestionSnapshot, long j10) {
            return Math.max(j10, suggestionSnapshot.getGeneration());
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            LNd998w lNd998w = W7Cnq5.this.new LNd998w(this.$userId, this.$experiment, this.$hasContactPermission, this.$ttlSeconds, continuation);
            lNd998w.L$0 = obj;
            return lNd998w;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM429constructorimpl;
            String str;
            Object objM429constructorimpl2;
            p349lb.MY3jR mY3jR;
            SuggestionSnapshot suggestionSnapshot;
            W7Cnq5 w7Cnq5;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            String str2 = null;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (!W7Cnq5.this.eszJ2B0a.exists()) {
                    String str3 = W7Cnq5.this.osx7Pl0E.exists() ? "file_missing" : "first_launch";
                    com.paytm.android.pd.tomobilenew.repo.MY3jR.eszJ2B0a.eszJ2B0a("read: miss reason=" + str3 + " (no file)");
                    return new com.paytm.android.pd.tomobilenew.repo.LNd998w.AAnYcst(str3, null, 2, null);
                }
                W7Cnq5 w7Cnq6 = W7Cnq5.this;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(FilesKt.readText$default(w7Cnq6.eszJ2B0a, null, 1, null));
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
                }
                W7Cnq5 w7Cnq7 = W7Cnq5.this;
                Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
                if (thM432exceptionOrNullimpl != null) {
                    w7Cnq7.c1pvtY("read_error", thM432exceptionOrNullimpl);
                }
                if (Result.m435isFailureimpl(objM429constructorimpl)) {
                    objM429constructorimpl = null;
                }
                str = (String) objM429constructorimpl;
                if (str == null) {
                    return W7Cnq5.sMxPLer(W7Cnq5.this, "read_error", null, null, 6, null);
                }
                try {
                    objM429constructorimpl2 = Result.m429constructorimpl((SuggestionSnapshot) W7Cnq5.this.ivfTYNl.fromJson(str, SuggestionSnapshot.class));
                } catch (Throwable th3) {
                    Result.Companion companion3 = Result.INSTANCE;
                    objM429constructorimpl2 = Result.m429constructorimpl(ResultKt.createFailure(th3));
                }
                final SuggestionSnapshot suggestionSnapshot2 = (SuggestionSnapshot) (Result.m435isFailureimpl(objM429constructorimpl2) ? null : objM429constructorimpl2);
                if (suggestionSnapshot2 == null) {
                    W7Cnq5 w7Cnq8 = W7Cnq5.this;
                    w7Cnq8.c1pvtY("parse_error", Result.m432exceptionOrNullimpl(objM429constructorimpl2));
                    return W7Cnq5.sMxPLer(w7Cnq8, "parse_error", null, null, 6, null);
                }
                if (!W7Cnq5.this.n84TFkA9(suggestionSnapshot2)) {
                    W7Cnq5.this.c1pvtY("invalid_data", null);
                    return W7Cnq5.sMxPLer(W7Cnq5.this, "invalid_data", null, null, 6, null);
                }
                W7Cnq5.this.oZ7qYn.updateAndGet(new LongUnaryOperator() { // from class: com.paytm.android.pd.tomobilenew.repo.GU39Hcg
                    @Override // java.util.function.LongUnaryOperator
                    public final long applyAsLong(long j10) {
                        return W7Cnq5.LNd998w.invokeSuspend$lambda$4(suggestionSnapshot2, j10);
                    }
                });
                p349lb.MY3jR mY3jR2 = W7Cnq5.this.dUI84;
                W7Cnq5 w7Cnq9 = W7Cnq5.this;
                this.L$0 = str;
                this.L$1 = suggestionSnapshot2;
                this.L$2 = mY3jR2;
                this.L$3 = w7Cnq9;
                this.label = 1;
                if (mY3jR2.osx7Pl0E(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mY3jR = mY3jR2;
                suggestionSnapshot = suggestionSnapshot2;
                w7Cnq5 = w7Cnq9;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                w7Cnq5 = (W7Cnq5) this.L$3;
                mY3jR = (p349lb.MY3jR) this.L$2;
                suggestionSnapshot = (SuggestionSnapshot) this.L$1;
                str = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            try {
                w7Cnq5.rjljd6i = Math.max(w7Cnq5.rjljd6i, suggestionSnapshot.getGeneration());
                Unit unit = Unit.INSTANCE;
                mY3jR.dUI84(null);
                long jCoerceAtLeast = RangesKt.coerceAtLeast((((Number) W7Cnq5.this.zDWsfFRp.invoke()).longValue() - suggestionSnapshot.getSavedAtMillis()) / 1000, 0L);
                if (suggestionSnapshot.getSchemaVersion() != 2) {
                    str2 = "schema_changed";
                } else if (Intrinsics.areEqual(suggestionSnapshot.getUserScopeHash(), W7Cnq5.this.eTQUrp(this.$userId))) {
                    String experimentID = suggestionSnapshot.getExperimentID();
                    SuggestionExperiment suggestionExperiment = this.$experiment;
                    if (!Intrinsics.areEqual(experimentID, suggestionExperiment != null ? suggestionExperiment.getExperimentID() : null)) {
                        str2 = "experiment_changed";
                    } else if (!Intrinsics.areEqual(suggestionSnapshot.getConfigFingerprint(), W7Cnq5.this.oyaOvpOs(this.$experiment))) {
                        str2 = "config_changed";
                    } else if (suggestionSnapshot.getContactsPermission() != this.$hasContactPermission) {
                        str2 = "permission_changed";
                    } else {
                        Long l10 = this.$ttlSeconds;
                        if (l10 != null && jCoerceAtLeast >= l10.longValue()) {
                            str2 = "expired";
                        }
                    }
                } else {
                    str2 = "user_changed";
                }
                if (str2 != null) {
                    return W7Cnq5.this.bsO5Vo(str2, Boxing.boxLong(jCoerceAtLeast), Boxing.boxLong(suggestionSnapshot.getGeneration()));
                }
                com.paytm.android.pd.tomobilenew.repo.MY3jR mY3jR3 = com.paytm.android.pd.tomobilenew.repo.MY3jR.eszJ2B0a;
                long generation = suggestionSnapshot.getGeneration();
                String strEszJ2B0a = JQAVH.eszJ2B0a(jCoerceAtLeast);
                List<CachedSuggestion> suggestions = suggestionSnapshot.getSuggestions();
                if (suggestions == null) {
                    suggestions = CollectionsKt.emptyList();
                }
                mY3jR3.eszJ2B0a("read: hit gen=" + generation + " age=" + strEszJ2B0a + " items=" + suggestions.size() + " bytes=" + str.length());
                List<CachedSuggestion> suggestions2 = suggestionSnapshot.getSuggestions();
                if (suggestions2 == null) {
                    suggestions2 = CollectionsKt.emptyList();
                }
                return new com.paytm.android.pd.tomobilenew.repo.LNd998w.MY3jR(suggestions2, jCoerceAtLeast, suggestionSnapshot.getGeneration());
            } catch (Throwable th4) {
                mY3jR.dUI84(null);
                throw th4;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super com.paytm.android.pd.tomobilenew.repo.LNd998w> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR extends FunctionReferenceImpl implements Function0 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ SuggestionExperiment $experiment;
        final /* synthetic */ long $generation;
        final /* synthetic */ boolean $hasContactPermission;
        final /* synthetic */ List<CachedSuggestion> $suggestions;
        final /* synthetic */ String $userId;
        long J$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        boolean Z$0;
        int label;
        final /* synthetic */ W7Cnq5 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(List<CachedSuggestion> list, long j10, W7Cnq5 w7Cnq5, String str, SuggestionExperiment suggestionExperiment, boolean z10, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$suggestions = list;
            this.$generation = j10;
            this.this$0 = w7Cnq5;
            this.$userId = str;
            this.$experiment = suggestionExperiment;
            this.$hasContactPermission = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            N1vNRFSd n1vNRFSd = new N1vNRFSd(this.$suggestions, this.$generation, this.this$0, this.$userId, this.$experiment, this.$hasContactPermission, continuation);
            n1vNRFSd.L$0 = obj;
            return n1vNRFSd;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            p349lb.MY3jR mY3jR;
            long j10;
            W7Cnq5 w7Cnq5;
            String str;
            SuggestionExperiment suggestionExperiment;
            boolean z10;
            List<CachedSuggestion> list;
            Object objM429constructorimpl;
            String str2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                QLaNltKD qLaNltKD = (QLaNltKD) this.L$0;
                if (this.$suggestions.isEmpty()) {
                    com.paytm.android.pd.tomobilenew.repo.MY3jR.eszJ2B0a.eszJ2B0a("write: skipped gen=" + this.$generation + " (empty result, keeping previous file)");
                    return "skipped_empty";
                }
                mY3jR = this.this$0.dUI84;
                j10 = this.$generation;
                w7Cnq5 = this.this$0;
                str = this.$userId;
                SuggestionExperiment suggestionExperiment2 = this.$experiment;
                boolean z11 = this.$hasContactPermission;
                List<CachedSuggestion> list2 = this.$suggestions;
                this.L$0 = qLaNltKD;
                this.L$1 = mY3jR;
                this.L$2 = w7Cnq5;
                this.L$3 = str;
                this.L$4 = suggestionExperiment2;
                this.L$5 = list2;
                this.J$0 = j10;
                this.Z$0 = z11;
                this.label = 1;
                if (mY3jR.osx7Pl0E(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                suggestionExperiment = suggestionExperiment2;
                z10 = z11;
                list = list2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                boolean z12 = this.Z$0;
                j10 = this.J$0;
                List<CachedSuggestion> list3 = (List) this.L$5;
                suggestionExperiment = (SuggestionExperiment) this.L$4;
                str = (String) this.L$3;
                w7Cnq5 = (W7Cnq5) this.L$2;
                mY3jR = (p349lb.MY3jR) this.L$1;
                ResultKt.throwOnFailure(obj);
                z10 = z12;
                list = list3;
            }
            try {
                if (j10 <= w7Cnq5.rjljd6i) {
                    com.paytm.android.pd.tomobilenew.repo.MY3jR.eszJ2B0a.eszJ2B0a("write: skipped gen=" + j10 + " (newer gen=" + w7Cnq5.rjljd6i + " already saved)");
                    str2 = "stale_generation";
                } else {
                    String json = w7Cnq5.ivfTYNl.toJson(new SuggestionSnapshot(2, w7Cnq5.eTQUrp(str), suggestionExperiment != null ? suggestionExperiment.getExperimentID() : null, w7Cnq5.oyaOvpOs(suggestionExperiment), z10, ((Number) w7Cnq5.zDWsfFRp.invoke()).longValue(), j10, list));
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        File parentFile = w7Cnq5.eszJ2B0a.getParentFile();
                        if (parentFile != null) {
                            Boxing.boxBoolean(parentFile.mkdirs());
                        }
                        File file = new File(w7Cnq5.eszJ2B0a.getParentFile(), "to_mobile_suggestion_cache.json.tmp");
                        Intrinsics.checkNotNull(json);
                        FilesKt.writeText$default(file, json, null, 2, null);
                        if (!file.renameTo(w7Cnq5.eszJ2B0a)) {
                            file.delete();
                            throw new IllegalStateException("rename failed");
                        }
                        objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
                        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
                        if (thM432exceptionOrNullimpl != null) {
                            com.paytm.android.pd.tomobilenew.repo.MY3jR.eszJ2B0a.eszJ2B0a("write: ERROR gen=" + j10 + " " + thM432exceptionOrNullimpl.getClass().getSimpleName());
                            com.paytm.android.pd.tomobilenew.repo.AAnYcst aAnYcst = w7Cnq5.eLbhX59K;
                            if (aAnYcst != null) {
                                aAnYcst.eszJ2B0a("save_failed gen=" + j10 + " items=" + list.size() + " error=" + thM432exceptionOrNullimpl.getClass().getSimpleName());
                            }
                        }
                        if (Result.m436isSuccessimpl(objM429constructorimpl)) {
                            try {
                                Result.m429constructorimpl(Boxing.boxBoolean(w7Cnq5.osx7Pl0E.createNewFile()));
                            } catch (Throwable th2) {
                                Result.Companion companion2 = Result.INSTANCE;
                                Result.m429constructorimpl(ResultKt.createFailure(th2));
                            }
                            w7Cnq5.rjljd6i = j10;
                            com.paytm.android.pd.tomobilenew.repo.MY3jR.eszJ2B0a.eszJ2B0a("write: saved gen=" + j10 + " items=" + list.size() + " bytes=" + json.length());
                            str2 = "saved";
                        } else {
                            str2 = "write_error";
                        }
                    } catch (Throwable th3) {
                        Result.Companion companion3 = Result.INSTANCE;
                        objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th3));
                    }
                }
                mY3jR.dUI84(null);
                return str2;
            } catch (Throwable th4) {
                mY3jR.dUI84(null);
                throw th4;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super String> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        Object L$0;
        Object L$1;
        int label;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return W7Cnq5.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            p349lb.MY3jR mY3jR;
            W7Cnq5 w7Cnq5;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                mY3jR = W7Cnq5.this.dUI84;
                W7Cnq5 w7Cnq6 = W7Cnq5.this;
                this.L$0 = mY3jR;
                this.L$1 = w7Cnq6;
                this.label = 1;
                if (mY3jR.osx7Pl0E(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                w7Cnq5 = w7Cnq6;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                w7Cnq5 = (W7Cnq5) this.L$1;
                mY3jR = (p349lb.MY3jR) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            try {
                if (w7Cnq5.eszJ2B0a.delete()) {
                    com.paytm.android.pd.tomobilenew.repo.MY3jR.eszJ2B0a.eszJ2B0a("clear: snapshot deleted");
                }
                Unit unit = Unit.INSTANCE;
                return Unit.INSTANCE;
            } finally {
                mY3jR.dUI84(null);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public W7Cnq5(File file, UjGBKKw ioDispatcher, com.paytm.android.pd.tomobilenew.repo.AAnYcst aAnYcst, Function0 clock) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.eszJ2B0a = file;
        this.aXYSYCVY = ioDispatcher;
        this.eLbhX59K = aAnYcst;
        this.zDWsfFRp = clock;
        this.ivfTYNl = new Gson();
        this.osx7Pl0E = new File(file.getParentFile(), "to_mobile_suggestion_cache.json.saved");
        this.dUI84 = p349lb.W7Cnq5.aXYSYCVY(false, 1, null);
        this.oZ7qYn = new AtomicLong(0L);
    }

    public static final CharSequence mK94T(byte b10) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static /* synthetic */ com.paytm.android.pd.tomobilenew.repo.LNd998w.AAnYcst sMxPLer(W7Cnq5 w7Cnq5, String str, Long l10, Long l11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            l10 = null;
        }
        if ((i10 & 4) != 0) {
            l11 = null;
        }
        return w7Cnq5.bsO5Vo(str, l10, l11);
    }

    @Override // com.paytm.android.pd.tomobilenew.repo.N1vNRFSd
    public Object aXYSYCVY(Continuation continuation) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(this.aXYSYCVY, new RFQ3AA8(null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public final com.paytm.android.pd.tomobilenew.repo.LNd998w.AAnYcst bsO5Vo(String str, Long l10, Long l11) {
        com.paytm.android.pd.tomobilenew.repo.MY3jR.eszJ2B0a.eszJ2B0a("read: miss reason=" + str + " gen=" + l11 + " age=" + (l10 != null ? JQAVH.eszJ2B0a(l10.longValue()) : null) + " (file deleted)");
        this.eszJ2B0a.delete();
        return new com.paytm.android.pd.tomobilenew.repo.LNd998w.AAnYcst(str, l10);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0049  */
    public final void c1pvtY(String str, Throwable th2) {
        String str2;
        com.paytm.android.pd.tomobilenew.repo.MY3jR.eszJ2B0a.eszJ2B0a("read: failed reason=" + str + " error=" + (th2 != null ? th2.getClass().getSimpleName() : null));
        com.paytm.android.pd.tomobilenew.repo.AAnYcst aAnYcst = this.eLbhX59K;
        if (aAnYcst != null) {
            if (th2 != null) {
                str2 = " error=" + th2.getClass().getSimpleName();
                if (str2 == null) {
                    str2 = "";
                }
            } else {
                str2 = "";
            }
            aAnYcst.eszJ2B0a("read_failed reason=" + str + str2);
        }
    }

    public final String eImdmIyv(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return "sha256:" + ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.paytm.android.pd.tomobilenew.repo.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return W7Cnq5.mK94T(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
    }

    @Override // com.paytm.android.pd.tomobilenew.repo.N1vNRFSd
    public long eLbhX59K() {
        return this.oZ7qYn.incrementAndGet();
    }

    public final String eTQUrp(String str) {
        return eImdmIyv(str);
    }

    @Override // com.paytm.android.pd.tomobilenew.repo.N1vNRFSd
    public Object eszJ2B0a(String str, SuggestionExperiment suggestionExperiment, boolean z10, long j10, List list, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(this.aXYSYCVY, new N1vNRFSd(list, j10, this, str, suggestionExperiment, z10, null), continuation);
    }

    public final boolean n84TFkA9(SuggestionSnapshot suggestionSnapshot) {
        if (suggestionSnapshot.getUserScopeHash() == null || suggestionSnapshot.getConfigFingerprint() == null || suggestionSnapshot.getSuggestions() == null) {
            return false;
        }
        List<CachedSuggestion> suggestions = suggestionSnapshot.getSuggestions();
        if ((suggestions instanceof Collection) && suggestions.isEmpty()) {
            return true;
        }
        for (CachedSuggestion cachedSuggestion : suggestions) {
            if (cachedSuggestion == null || cachedSuggestion.getIdentifier() == null || cachedSuggestion.getRuleID() == null || cachedSuggestion.getExperimentID() == null || cachedSuggestion.getDisplayName() == null || cachedSuggestion.getDeeplink() == null || cachedSuggestion.getCombinedRuleIds() == null) {
                return false;
            }
        }
        return true;
    }

    public final String oyaOvpOs(SuggestionExperiment suggestionExperiment) {
        return eImdmIyv(this.ivfTYNl.toJson(suggestionExperiment) + "|target=12");
    }

    @Override // com.paytm.android.pd.tomobilenew.repo.N1vNRFSd
    public Object zDWsfFRp(String str, SuggestionExperiment suggestionExperiment, boolean z10, Long l10, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(this.aXYSYCVY, new LNd998w(str, suggestionExperiment, z10, l10, null), continuation);
    }

    public /* synthetic */ W7Cnq5(File file, UjGBKKw ujGBKKw, com.paytm.android.pd.tomobilenew.repo.AAnYcst aAnYcst, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, ujGBKKw, (i10 & 4) != 0 ? null : aAnYcst, (i10 & 8) != 0 ? MY3jR.INSTANCE : function0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public W7Cnq5(Context context, UjGBKKw ioDispatcher, com.paytm.android.pd.tomobilenew.repo.AAnYcst hawkEye) {
        this(new File(context.getNoBackupFilesDir(), "to_mobile_suggestion_cache.json"), ioDispatcher, hawkEye, null, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(hawkEye, "hawkEye");
    }
}
