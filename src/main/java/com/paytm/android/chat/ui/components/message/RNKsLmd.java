package com.paytm.android.chat.ui.components.message;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class RNKsLmd {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function3 {
        public final /* synthetic */ androidx.compose.runtime.FjjWA4N gmzPK;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ Function0 vo5p9AUA;

        public MY3jR(String str, Function0 function0, androidx.compose.runtime.FjjWA4N fjjWA4N) {
            this.njNibPNp = str;
            this.vo5p9AUA = function0;
            this.gmzPK = fjjWA4N;
        }

        public final void eszJ2B0a(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1298070820, i10, -1, "com.paytm.android.chat.ui.components.message.ContactMessage.<anonymous>.<anonymous> (ContactMessage.kt:285)");
            }
            HTDmd.aXYSYCVY(null, RNKsLmd.rtsRj(this.gmzPK), this.njNibPNp, this.vo5p9AUA, sFMiYa, 0, 1);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((androidx.compose.animation.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final Unit jAM6dcNA(androidx.compose.ui.JQAVH jqavh, com.paytm.android.chat.data.models.messages.W7Cnq5.RFQ3AA8 rfq3aa8, boolean z10, String str, Function0 function0, Function0 function1, Function1 function2, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        zPJpxWz(jqavh, rfq3aa8, z10, str, function0, function1, function2, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit mTWLV(String str, Function1 function1, Function0 function0) {
        if (str != null) {
            function1.invoke(str);
        } else {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final Unit n84TFkA9(String str, Function1 function1) {
        if (str != null) {
            function1.invoke(str);
        }
        return Unit.INSTANCE;
    }

    public static final void oyaOvpOs(androidx.compose.runtime.FjjWA4N fjjWA4N, float f10) {
        fjjWA4N.setValue(fxz8mb.GU39Hcg.oZ7qYn(f10));
    }

    public static final Unit q1ORKN(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit qLLw0g(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit rJCQt16(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
        return Unit.INSTANCE;
    }

    public static final float rtsRj(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((fxz8mb.GU39Hcg) fjjWA4N.getValue()).rJCQt16();
    }

    public static final androidx.compose.ui.JQAVH uTIfLNK0(final fxz8mb.LNd998w lNd998w, final androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.ui.JQAVH conditional) {
        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
        return androidx.compose.ui.layout.AL02fFI.eszJ2B0a(conditional, new Function1() { // from class: com.paytm.android.chat.ui.components.message.AfGFIA
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RNKsLmd.uYRSwDm(lNd998w, fjjWA4N, (androidx.compose.ui.layout.Jg4Z0Io9) obj);
            }
        });
    }

    public static final Unit uYRSwDm(fxz8mb.LNd998w lNd998w, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.ui.layout.Jg4Z0Io9 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        oyaOvpOs(fjjWA4N, lNd998w.n84TFkA9(fxz8mb.NUIvmoc.osx7Pl0E(it2.aXYSYCVY())));
        return Unit.INSTANCE;
    }

    public static final Unit yxejkub(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v13 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    public static final void zPJpxWz(androidx.compose.ui.JQAVH r63, com.paytm.android.chat.data.models.messages.W7Cnq5.RFQ3AA8 r64, boolean r65, java.lang.String r66, kotlin.jvm.functions.Function0 r67, kotlin.jvm.functions.Function0 r68, kotlin.jvm.functions.Function1 r69, androidx.compose.runtime.SFMiYa r70, int r71) {
        /*
            Method dump skipped, instruction units count: 2779
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.ui.components.message.RNKsLmd.zPJpxWz(androidx.compose.ui.JQAVH, com.paytm.android.chat.data.models.messages.W7Cnq5$RFQ3AA8, boolean, java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.SFMiYa, int):void");
    }
}
