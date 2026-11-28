package com.paytm.android.pd.tomobilenew.usecase;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.pd.SuggestedPayeeData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class VVpVRy implements Lx1jI {
    public final Db8eU7XV aXYSYCVY;
    public final W7Cnq5 eLbhX59K;
    public final kotlinx.coroutines.UjGBKKw eszJ2B0a;
    public final O3.RFQ3AA8 zDWsfFRp;
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public static final int osx7Pl0E = 8;
    public static final Regex dUI84 = new Regex("([?&])source=([^&]*)");

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ int $limit;
        final /* synthetic */ String $source;
        int I$0;
        Object L$0;
        int label;
        final /* synthetic */ VVpVRy this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String str, int i10, VVpVRy vVpVRy, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$source = str;
            this.$limit = i10;
            this.this$0 = vVpVRy;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$source, this.$limit, this.this$0, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x00a2, code lost:
        
            if (r0 == r9) goto L26;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instruction units count: 267
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.pd.tomobilenew.usecase.VVpVRy.AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super List<SuggestedPayeeData>> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final CharSequence eLbhX59K(String str, MatchResult match) {
            Intrinsics.checkNotNullParameter(match, "match");
            String str2 = match.getGroupValues().get(1);
            String str3 = match.getGroupValues().get(2);
            int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) str3, '_', 0, false, 6, (Object) null);
            if (iLastIndexOf$default >= 0) {
                String strSubstring = str3.substring(0, iLastIndexOf$default + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                str = strSubstring + str;
            }
            return str2 + "source=" + str;
        }

        public final String aXYSYCVY(String deeplink, final String callerSource) {
            Intrinsics.checkNotNullParameter(deeplink, "deeplink");
            Intrinsics.checkNotNullParameter(callerSource, "callerSource");
            return callerSource.length() == 0 ? deeplink : VVpVRy.dUI84.replace(deeplink, new Function1() { // from class: com.paytm.android.pd.tomobilenew.usecase.Bv3FS
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return VVpVRy.MY3jR.eLbhX59K(callerSource, (MatchResult) obj);
                }
            });
        }

        public MY3jR() {
        }
    }

    public VVpVRy(kotlinx.coroutines.UjGBKKw ioDispatcher, Db8eU7XV suggestionProvider, W7Cnq5 getApplicableSuggestionExperiment, O3.RFQ3AA8 communicator) {
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(suggestionProvider, "suggestionProvider");
        Intrinsics.checkNotNullParameter(getApplicableSuggestionExperiment, "getApplicableSuggestionExperiment");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        this.eszJ2B0a = ioDispatcher;
        this.aXYSYCVY = suggestionProvider;
        this.eLbhX59K = getApplicableSuggestionExperiment;
        this.zDWsfFRp = communicator;
    }

    @Override // com.paytm.android.pd.tomobilenew.usecase.Lx1jI
    public Object eszJ2B0a(String str, int i10, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(this.eszJ2B0a, new AAnYcst(str, i10, this, null), continuation);
    }
}
