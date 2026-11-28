package net.one97.paytm.moneytransfer.eas_revamp.components;

import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.upi.transaction.common.models.payment.SuggestedTagModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class Pp7Xv6vv {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ List<SuggestedTagModel> $chipsToShow;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $lastEmittedVisibleNotesKey$delegate;
        final /* synthetic */ Function2<Integer, String, Unit> $onSuggestedTagsShown;
        final /* synthetic */ String $visibleNotesKey;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(String str, Function2<? super Integer, ? super String, Unit> function2, List<SuggestedTagModel> list, androidx.compose.runtime.FjjWA4N fjjWA4N, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$visibleNotesKey = str;
            this.$onSuggestedTagsShown = function2;
            this.$chipsToShow = list;
            this.$lastEmittedVisibleNotesKey$delegate = fjjWA4N;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$visibleNotesKey, this.$onSuggestedTagsShown, this.$chipsToShow, this.$lastEmittedVisibleNotesKey$delegate, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.$visibleNotesKey.length() == 0) {
                return Unit.INSTANCE;
            }
            if (Intrinsics.areEqual(this.$visibleNotesKey, Pp7Xv6vv.zDWsfFRp(this.$lastEmittedVisibleNotesKey$delegate))) {
                return Unit.INSTANCE;
            }
            Pp7Xv6vv.ivfTYNl(this.$lastEmittedVisibleNotesKey$delegate, this.$visibleNotesKey);
            this.$onSuggestedTagsShown.invoke(Boxing.boxInt(this.$chipsToShow.size()), CollectionsKt.joinToString$default(this.$chipsToShow, ",", null, null, 0, null, new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.BKEAPb
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ((SuggestedTagModel) obj2).getNote();
                }
            }, 30, null));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final Unit dUI84(List list, Function2 function2, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        eLbhX59K(list, function2, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final void eLbhX59K(final List chipsToShow, final Function2 onSuggestedTagsShown, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        Object mY3jR;
        String str;
        Intrinsics.checkNotNullParameter(chipsToShow, "chipsToShow");
        Intrinsics.checkNotNullParameter(onSuggestedTagsShown, "onSuggestedTagsShown");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1053228057);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(chipsToShow) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onSuggestedTagsShown) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1053228057, i11, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.TrackVisibleSuggestedTagsShown (SuggestedMessageChipsVisibility.kt:37)");
            }
            sFMiYaMK94T.rJCQt16(626678148);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR2 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR2.eszJ2B0a()) {
                objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(null, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(626680405);
            boolean zMTWLV = sFMiYaMK94T.mTWLV(chipsToShow);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zMTWLV || objSgXstV2 == mY3jR2.eszJ2B0a()) {
                objSgXstV2 = CollectionsKt.joinToString$default(chipsToShow, "|", null, null, 0, null, new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.FL9zl3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Pp7Xv6vv.osx7Pl0E((SuggestedTagModel) obj);
                    }
                }, 30, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            String str2 = (String) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(626684829);
            boolean zMTWLV2 = sFMiYaMK94T.mTWLV(str2) | ((i11 & 112) == 32) | sFMiYaMK94T.aNB31q(chipsToShow);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (zMTWLV2 || objSgXstV3 == mY3jR2.eszJ2B0a()) {
                str = str2;
                mY3jR = new MY3jR(str, onSuggestedTagsShown, chipsToShow, fjjWA4N, null);
                sFMiYaMK94T.z3luKc(mY3jR);
            } else {
                mY3jR = objSgXstV3;
                str = str2;
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(str, (Function2) mY3jR, sFMiYaMK94T, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.RnbdIhH
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Pp7Xv6vv.dUI84(chipsToShow, onSuggestedTagsShown, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void ivfTYNl(androidx.compose.runtime.FjjWA4N fjjWA4N, String str) {
        fjjWA4N.setValue(str);
    }

    public static final CharSequence osx7Pl0E(SuggestedTagModel it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return it2.getNote();
    }

    public static final String zDWsfFRp(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return (String) fjjWA4N.getValue();
    }

    public static final List zPJpxWz(List list, String str, boolean z10, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (str == null) {
            if (z10 || !StringsKt.isBlank(message)) {
                return CollectionsKt.emptyList();
            }
            return list == null ? CollectionsKt.emptyList() : list;
        }
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (StringsKt.equals(str, ((SuggestedTagModel) obj).getNote(), true)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
