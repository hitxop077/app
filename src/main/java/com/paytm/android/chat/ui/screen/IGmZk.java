package com.paytm.android.chat.ui.screen;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.paytm.android.chat.bean.CtaType;
import com.paytm.android.chat.bean.jsonbean.TxNotifyData;
import com.paytm.android.chat.data.models.messages.ComposeList;
import com.paytm.android.chat.data.models.messages.SplitStatus;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.android.chat.view.MenuItem;
import com.paytm.android.chat.view.PayButtonView;
import com.paytm.android.chat.viewmodels.VPCChat;
import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.moneytransfer.requestmoney.CollectRequestType;
import net.one97.paytm.common.entity.moneytransfer.requestmoney.RequestMoneyError;
import net.one97.paytm.common.entity.wallet.chatintegration.MTSDKPostPaymentResponse;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class IGmZk {
    public static final androidx.compose.animation.core.HicDZW eszJ2B0a = androidx.compose.animation.core.JQAVH.osx7Pl0E(new Function1() { // from class: com.paytm.android.chat.ui.screen.MY3jR
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return IGmZk.bx8pGa((androidx.compose.animation.core.CWlPQz9u.AAnYcst) obj);
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function3 {
        public final /* synthetic */ Function4 aunfN;
        public final /* synthetic */ Function2 bBHqyf;
        public final /* synthetic */ Function3 c7YX1WU9;
        public final /* synthetic */ Function1 cOkM2;
        public final /* synthetic */ Function1 cYUiV;
        public final /* synthetic */ Function1 ca3iT;
        public final /* synthetic */ Function2 dNE3s;
        public final /* synthetic */ Function1 dUMDR3;
        public final /* synthetic */ Function1 egwiL;
        public final /* synthetic */ Function1 fdmP9GD;
        public final /* synthetic */ Function0 fhDfH;
        public final /* synthetic */ androidx.compose.runtime.FjjWA4N fuOP47Cb;
        public final /* synthetic */ Function1 gCEutX;
        public final /* synthetic */ Function1 gWHlGdCk;
        public final /* synthetic */ com.paytm.android.chat.usecase.onboarding.RFQ3AA8 gmzPK;
        public final /* synthetic */ Function4 gzG2nSGx;
        public final /* synthetic */ Function1 hPPIn;
        public final /* synthetic */ Function0 i2VlO;
        public final /* synthetic */ Function1 iAc5tE;
        public final /* synthetic */ androidx.compose.runtime.FjjWA4N iKLSkMU1;
        public final /* synthetic */ androidx.compose.runtime.FjjWA4N jG3Kcwxd;
        public final /* synthetic */ Function1 jac3rpKK;
        public final /* synthetic */ Function2 jjhZYMmG;
        public final /* synthetic */ Function4 kEFka3;
        public final /* synthetic */ Function1 kTQyJgB;
        public final /* synthetic */ Function1 lMYBjm1Z;
        public final /* synthetic */ Function3 lw3QOa;
        public final /* synthetic */ Function0 lxTJQA;
        public final /* synthetic */ Function1 mmRtg;
        public final /* synthetic */ Function3 nhkrxQ;
        public final /* synthetic */ androidx.compose.material.HUwff njNibPNp;
        public final /* synthetic */ Function1 pJRO5;
        public final /* synthetic */ androidx.compose.runtime.FjjWA4N pLwVUFgf;
        public final /* synthetic */ androidx.compose.runtime.FjjWA4N pl7gz;
        public final /* synthetic */ Function0 pz7TsV;
        public final /* synthetic */ androidx.compose.runtime.FjjWA4N qIFPdAS;
        public final /* synthetic */ Function3 qLTwSRg;
        public final /* synthetic */ Function0 qfNLGfG;
        public final /* synthetic */ Function1 rIHX3;
        public final /* synthetic */ Function1 rNBr2J6;
        public final /* synthetic */ androidx.compose.runtime.FjjWA4N rVVCuD;
        public final /* synthetic */ Function1 sRtu3PUY;
        public final /* synthetic */ androidx.compose.runtime.FjjWA4N t6vEnjR;
        public final /* synthetic */ Function0 tEbMphw;
        public final /* synthetic */ Function0 tsE7SX;
        public final /* synthetic */ Function1 unpHX;
        public final /* synthetic */ Function0 utI2b6;
        public final /* synthetic */ androidx.compose.runtime.FjjWA4N v89owQ;
        public final /* synthetic */ Y2.W7Cnq5 vo5p9AUA;
        public final /* synthetic */ Function0 vskcqLTQ;
        public final /* synthetic */ Function1 vzUOf;
        public final /* synthetic */ Function2 w8CBmK;
        public final /* synthetic */ androidx.compose.runtime.FjjWA4N x7Pg0Y;
        public final /* synthetic */ Function4 xDFeab8G;
        public final /* synthetic */ Function0 xINpNt2d;
        public final /* synthetic */ Function0 xKNXp;
        public final /* synthetic */ Function1 xnFvJEz;
        public final /* synthetic */ Function2 yTL1Gt;
        public final /* synthetic */ Function1 ytgMq;
        public final /* synthetic */ Function0 zYD7SXW6;
        public final /* synthetic */ com.paytm.android.chat.viewmodels.AAnYcst.RFQ3AA8 zigsCJW;

        /* JADX INFO: renamed from: com.paytm.android.chat.ui.screen.IGmZk$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1005AAnYcst implements Function3 {
            public final /* synthetic */ androidx.compose.runtime.FjjWA4N njNibPNp;

            public C1005AAnYcst(androidx.compose.runtime.FjjWA4N fjjWA4N) {
                this.njNibPNp = fjjWA4N;
            }

            public static final com.paytm.android.chat.utils.UjGBKKw eLbhX59K(androidx.compose.runtime.FjjWA4N fjjWA4N) {
                return (com.paytm.android.chat.utils.UjGBKKw) fjjWA4N.getValue();
            }

            public static final Unit zDWsfFRp(androidx.compose.material.FjjWA4N fjjWA4N) {
                fjjWA4N.zDWsfFRp();
                return Unit.INSTANCE;
            }

            public final void aXYSYCVY(final androidx.compose.material.FjjWA4N snackbarData, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                Intrinsics.checkNotNullParameter(snackbarData, "snackbarData");
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1227639050, i10, -1, "com.paytm.android.chat.ui.screen.ChatContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:841)");
                }
                sFMiYa.rJCQt16(1849434622);
                androidx.compose.runtime.FjjWA4N fjjWA4N = this.njNibPNp;
                Object objSgXstV = sFMiYa.sgXstV();
                androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(IGmZk.rxiMtKDl(fjjWA4N).eszJ2B0a(), null, 2, null);
                    sFMiYa.z3luKc(objSgXstV);
                }
                sFMiYa.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
                com.paytm.android.chat.utils.UjGBKKw ujGBKKwELbhX59K = eLbhX59K((androidx.compose.runtime.FjjWA4N) objSgXstV);
                String strELbhX59K = snackbarData.eLbhX59K();
                String strIvfTYNl = snackbarData.ivfTYNl();
                sFMiYa.rJCQt16(5004770);
                boolean zANB31q = sFMiYa.aNB31q(snackbarData);
                Object objSgXstV2 = sFMiYa.sgXstV();
                if (zANB31q || objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.screen.IGWlX
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return IGmZk.AAnYcst.C1005AAnYcst.zDWsfFRp(snackbarData);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV2);
                }
                sFMiYa.uYRSwDm();
                com.paytm.android.chat.ui.components.common.Kuh1mAB7.zDWsfFRp(jqavhOZ7qYn, ujGBKKwELbhX59K, strELbhX59K, strIvfTYNl, (Function0) objSgXstV2, sFMiYa, 6, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                aXYSYCVY((androidx.compose.material.FjjWA4N) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function3 {
            public final /* synthetic */ Function2 dNE3s;
            public final /* synthetic */ Function0 fdmP9GD;
            public final /* synthetic */ Function1 gmzPK;
            public final /* synthetic */ Function2 i2VlO;
            public final /* synthetic */ com.paytm.android.chat.usecase.onboarding.RFQ3AA8 njNibPNp;
            public final /* synthetic */ androidx.compose.runtime.FjjWA4N pz7TsV;
            public final /* synthetic */ Y2.W7Cnq5 vo5p9AUA;
            public final /* synthetic */ Function0 vskcqLTQ;
            public final /* synthetic */ Function1 xINpNt2d;
            public final /* synthetic */ Function0 zYD7SXW6;

            public MY3jR(com.paytm.android.chat.usecase.onboarding.RFQ3AA8 rfq3aa8, Y2.W7Cnq5 w7Cnq5, Function1 function1, Function0 function0, Function1 function2, Function0 function3, Function0 function4, androidx.compose.runtime.FjjWA4N fjjWA4N, Function2 function5, Function2 function6) {
                this.njNibPNp = rfq3aa8;
                this.vo5p9AUA = w7Cnq5;
                this.gmzPK = function1;
                this.zYD7SXW6 = function0;
                this.xINpNt2d = function2;
                this.fdmP9GD = function3;
                this.vskcqLTQ = function4;
                this.pz7TsV = fjjWA4N;
                this.dNE3s = function5;
                this.i2VlO = function6;
            }

            public static final Unit dUI84(Function2 function2, com.paytm.android.chat.usecase.onboarding.RFQ3AA8 rfq3aa8) {
                function2.invoke(rfq3aa8 != null ? rfq3aa8.osx7Pl0E() : null, rfq3aa8 != null ? rfq3aa8.mK94T() : null);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit ivfTYNl(Function0 function0, androidx.compose.runtime.FjjWA4N fjjWA4N) {
                IGmZk.k85yoboL(fjjWA4N, false);
                function0.invoke();
                return Unit.INSTANCE;
            }

            public static final Unit osx7Pl0E(Function2 function2, com.paytm.android.chat.usecase.onboarding.RFQ3AA8 rfq3aa8) {
                function2.invoke(rfq3aa8 != null ? rfq3aa8.dUI84() : null, rfq3aa8 != null ? rfq3aa8.oZ7qYn() : null);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                zDWsfFRp((androidx.compose.animation.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }

            /* JADX WARN: Failed to calculate best type for var: r10v6 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v6 ??, new type: java.lang.String
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException
             */
            /* JADX WARN: Failed to calculate best type for var: r10v7 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v7 ??, new type: java.lang.String
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException
             */
            /* JADX WARN: Failed to calculate best type for var: r10v8 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v8 ??, new type: java.lang.String
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException
             */
            /* JADX WARN: Failed to calculate best type for var: r11v1 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v1 ??, new type: com.paytm.android.chat.usecase.onboarding.RFQ3AA8
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
            Caused by: java.lang.NullPointerException
             */
            /* JADX WARN: Failed to calculate best type for var: r11v1 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v1 ??, new type: com.paytm.android.chat.usecase.onboarding.RFQ3AA8
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException
             */
            /* JADX WARN: Failed to calculate best type for var: r11v2 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v2 ??, new type: java.lang.String
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
            Caused by: java.lang.NullPointerException
             */
            /* JADX WARN: Failed to calculate best type for var: r11v2 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v2 ??, new type: java.lang.String
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException
             */
            /* JADX WARN: Failed to calculate best type for var: r11v5 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v5 ??, new type: java.lang.String
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException
             */
            /* JADX WARN: Failed to calculate best type for var: r12v0 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v0 ??, new type: com.paytm.android.chat.usecase.onboarding.RFQ3AA8
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException
             */
            /* JADX WARN: Failed to calculate best type for var: r12v1 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v1 ??, new type: java.lang.String
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException
             */
            /* JADX WARN: Failed to calculate best type for var: r12v4 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v4 ??, new type: java.lang.String
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException
             */
            /* JADX WARN: Failed to calculate best type for var: r13v0 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v0 ??, new type: com.paytm.android.chat.usecase.onboarding.RFQ3AA8
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException
             */
            /* JADX WARN: Failed to calculate best type for var: r13v1 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v1 ??, new type: java.lang.String
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException
             */
            /* JADX WARN: Failed to calculate best type for var: r13v4 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v4 ??, new type: java.lang.String
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException
             */
            /* JADX WARN: Failed to calculate best type for var: r14v0 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v0 ??, new type: com.paytm.android.chat.usecase.onboarding.RFQ3AA8
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException
             */
            /* JADX WARN: Failed to calculate best type for var: r14v1 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v1 ??, new type: java.lang.String
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException
             */
            /* JADX WARN: Failed to calculate best type for var: r14v7 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v7 ??, new type: java.lang.String
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException
             */
            /* JADX WARN: Failed to calculate best type for var: r39v4 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r39v4 ??, new type: java.lang.String
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException
             */
            /* JADX WARN: Failed to calculate best type for var: r39v5 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r39v5 ??, new type: java.lang.String
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException
             */
            /* JADX WARN: Failed to calculate best type for var: r7v3 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v3 ??, new type: java.lang.String
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException
             */
            /*  JADX ERROR: Types fix failed
                jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v2 ??, new type: java.lang.CharSequence
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderAllow(TypeUpdate.java:66)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryWiderObjects(FixTypesVisitor.java:795)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:249)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                Caused by: java.lang.NullPointerException
                */
            public final void zDWsfFRp(androidx.compose.animation.JQAVH r45, androidx.compose.runtime.SFMiYa r46, int r47) {
                /*
                    Method dump skipped, instruction units count: 736
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.ui.screen.IGmZk.AAnYcst.MY3jR.zDWsfFRp(androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, int):void");
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 implements Function3 {
            public final /* synthetic */ androidx.compose.runtime.FjjWA4N njNibPNp;

            public RFQ3AA8(androidx.compose.runtime.FjjWA4N fjjWA4N) {
                this.njNibPNp = fjjWA4N;
            }

            public final void eszJ2B0a(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1998746453, i10, -1, "com.paytm.android.chat.ui.screen.ChatContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:874)");
                }
                if (!StringsKt.isBlank(IGmZk.pjLCAo(this.njNibPNp))) {
                    com.paytm.android.chat.ui.components.message.QChIE25g.eLbhX59K(IGmZk.pjLCAo(this.njNibPNp), AppUtilKt.rtsRj(Kc.AAnYcst.backgroundNeutralWeak, sFMiYa, 0), true, sFMiYa, 384, 0);
                }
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

        public AAnYcst(androidx.compose.material.HUwff hUwff, Y2.W7Cnq5 w7Cnq5, com.paytm.android.chat.usecase.onboarding.RFQ3AA8 rfq3aa8, Function0 function0, Function0 function1, Function1 function2, Function0 function3, Function0 function4, Function2 function5, Function0 function6, com.paytm.android.chat.viewmodels.AAnYcst.RFQ3AA8 rfq3aa9, Function1 function7, Function2 function8, Function1 function9, Function1 function10, Function1 function11, Function1 function12, Function3 function13, Function3 function14, Function4 function15, Function3 function16, Function4 function17, Function4 function18, Function0 function19, Function3 function20, Function1 function21, Function1 function22, Function1 function23, Function1 function24, Function0 function25, Function1 function26, Function0 function27, Function1 function28, Function1 function29, Function1 function30, Function1 function31, Function2 function32, Function4 function33, Function1 function34, Function0 function35, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.runtime.FjjWA4N fjjWA4N2, Function1 function36, Function0 function37, androidx.compose.runtime.FjjWA4N fjjWA4N3, Function1 function38, androidx.compose.runtime.FjjWA4N fjjWA4N4, androidx.compose.runtime.FjjWA4N fjjWA4N5, androidx.compose.runtime.FjjWA4N fjjWA4N6, androidx.compose.runtime.FjjWA4N fjjWA4N7, Function1 function39, Function0 function40, Function0 function41, Function2 function42, Function2 function43, Function1 function44, androidx.compose.runtime.FjjWA4N fjjWA4N8, Function1 function45, androidx.compose.runtime.FjjWA4N fjjWA4N9, Function1 function46, androidx.compose.runtime.FjjWA4N fjjWA4N10) {
            this.njNibPNp = hUwff;
            this.vo5p9AUA = w7Cnq5;
            this.gmzPK = rfq3aa8;
            this.zYD7SXW6 = function0;
            this.xINpNt2d = function1;
            this.fdmP9GD = function2;
            this.vskcqLTQ = function3;
            this.pz7TsV = function4;
            this.dNE3s = function5;
            this.i2VlO = function6;
            this.zigsCJW = rfq3aa9;
            this.ca3iT = function7;
            this.bBHqyf = function8;
            this.xnFvJEz = function9;
            this.cOkM2 = function10;
            this.sRtu3PUY = function11;
            this.ytgMq = function12;
            this.lw3QOa = function13;
            this.qLTwSRg = function14;
            this.kEFka3 = function15;
            this.nhkrxQ = function16;
            this.gzG2nSGx = function17;
            this.aunfN = function18;
            this.lxTJQA = function19;
            this.c7YX1WU9 = function20;
            this.unpHX = function21;
            this.jac3rpKK = function22;
            this.egwiL = function23;
            this.hPPIn = function24;
            this.tEbMphw = function25;
            this.vzUOf = function26;
            this.tsE7SX = function27;
            this.rNBr2J6 = function28;
            this.gWHlGdCk = function29;
            this.mmRtg = function30;
            this.iAc5tE = function31;
            this.jjhZYMmG = function32;
            this.xDFeab8G = function33;
            this.kTQyJgB = function34;
            this.qfNLGfG = function35;
            this.iKLSkMU1 = fjjWA4N;
            this.pl7gz = fjjWA4N2;
            this.dUMDR3 = function36;
            this.utI2b6 = function37;
            this.qIFPdAS = fjjWA4N3;
            this.rIHX3 = function38;
            this.rVVCuD = fjjWA4N4;
            this.jG3Kcwxd = fjjWA4N5;
            this.pLwVUFgf = fjjWA4N6;
            this.x7Pg0Y = fjjWA4N7;
            this.lMYBjm1Z = function39;
            this.fhDfH = function40;
            this.xKNXp = function41;
            this.w8CBmK = function42;
            this.yTL1Gt = function43;
            this.cYUiV = function44;
            this.v89owQ = fjjWA4N8;
            this.pJRO5 = function45;
            this.t6vEnjR = fjjWA4N9;
            this.gCEutX = function46;
            this.fuOP47Cb = fjjWA4N10;
        }

        public static final Unit jAM6dcNA(Function1 function1, androidx.compose.runtime.FjjWA4N fjjWA4N) {
            function1.invoke(IGmZk.hFmLjv(fjjWA4N));
            return Unit.INSTANCE;
        }

        public static final Unit mTWLV(androidx.compose.ui.semantics.XR9Xco semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
            return Unit.INSTANCE;
        }

        public static final int n84TFkA9(int i10) {
            return -300;
        }

        public static final int oyaOvpOs(int i10) {
            return -300;
        }

        public static final Unit q1ORKN(androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.runtime.FjjWA4N fjjWA4N2, String date, boolean z10) {
            Intrinsics.checkNotNullParameter(date, "date");
            IGmZk.ixFdeR(fjjWA4N, date);
            IGmZk.nCkWf(fjjWA4N2, z10);
            return Unit.INSTANCE;
        }

        public static final Unit rJCQt16(Function1 function1, androidx.compose.runtime.FjjWA4N fjjWA4N) {
            function1.invoke(IGmZk.tV9jQB5(fjjWA4N));
            return Unit.INSTANCE;
        }

        public static final Unit rtsRj(Function1 function1, Y2.W7Cnq5 w7Cnq5) {
            function1.invoke(w7Cnq5.qLLw0g());
            return Unit.INSTANCE;
        }

        public static final Unit uTIfLNK0(Function1 function1, Function0 function0, androidx.compose.runtime.FjjWA4N fjjWA4N, List it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            IGmZk.g6RGH0(fjjWA4N, it2.isEmpty());
            function1.invoke(it2);
            function0.invoke();
            return Unit.INSTANCE;
        }

        public static final Unit uYRSwDm(Function1 function1, C2.W7Cnq5 w7Cnq5) {
            function1.invoke(w7Cnq5);
            return Unit.INSTANCE;
        }

        public static final Unit yxejkub(androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.runtime.FjjWA4N fjjWA4N2, androidx.compose.runtime.FjjWA4N fjjWA4N3, androidx.compose.runtime.FjjWA4N fjjWA4N4, boolean z10) {
            IGmZk.k85yoboL(fjjWA4N4, (!z10 || IGmZk.rD35B(fjjWA4N) || IGmZk.h50zL1N(fjjWA4N2) || IGmZk.bJd1xA(fjjWA4N3)) ? false : true);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            qLLw0g((androidx.compose.foundation.layout.Q5YIo) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void qLLw0g(androidx.compose.foundation.layout.Q5YIo it2, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            int i11;
            androidx.compose.foundation.layout.Bv3FS bv3FS;
            androidx.compose.ui.JQAVH.MY3jR mY3jR;
            int i12;
            int i13;
            androidx.compose.ui.JQAVH jqavh;
            int i14;
            Intrinsics.checkNotNullParameter(it2, "it");
            if ((i10 & 6) == 0) {
                i11 = i10 | (sFMiYa.mTWLV(it2) ? 4 : 2);
            } else {
                i11 = i10;
            }
            if ((i11 & 19) == 18 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(630156535, i11, -1, "com.paytm.android.chat.ui.screen.ChatContent.<anonymous>.<anonymous> (ChatScreen.kt:567)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(androidx.compose.foundation.layout.Db8eU7XV.rjljd6i(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(mY3jR2, AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYa, 0), null, 2, null), it2), 0.0f, 1, null);
            androidx.compose.material.HUwff hUwff = this.njNibPNp;
            final Y2.W7Cnq5 w7Cnq5 = this.vo5p9AUA;
            com.paytm.android.chat.usecase.onboarding.RFQ3AA8 rfq3aa8 = this.gmzPK;
            Function0 function0 = this.zYD7SXW6;
            Function0 function1 = this.xINpNt2d;
            Function1 function2 = this.fdmP9GD;
            Function0 function3 = this.vskcqLTQ;
            Function0 function4 = this.pz7TsV;
            Function2 function5 = this.dNE3s;
            Function0 function6 = this.i2VlO;
            com.paytm.android.chat.viewmodels.AAnYcst.RFQ3AA8 rfq3aa9 = this.zigsCJW;
            Function1 function7 = this.ca3iT;
            Function2 function8 = this.bBHqyf;
            Function1 function9 = this.xnFvJEz;
            Function1 function10 = this.cOkM2;
            Function1 function11 = this.sRtu3PUY;
            Function1 function12 = this.ytgMq;
            Function3 function13 = this.lw3QOa;
            Function3 function14 = this.qLTwSRg;
            Function4 function15 = this.kEFka3;
            Function3 function16 = this.nhkrxQ;
            Function4 function17 = this.gzG2nSGx;
            Function4 function18 = this.aunfN;
            Function0 function19 = this.lxTJQA;
            Function3 function20 = this.c7YX1WU9;
            Function1 function21 = this.unpHX;
            Function1 function22 = this.jac3rpKK;
            Function1 function23 = this.egwiL;
            Function1 function24 = this.hPPIn;
            Function0 function25 = this.tEbMphw;
            Function1 function26 = this.vzUOf;
            Function0 function27 = this.tsE7SX;
            Function1 function28 = this.rNBr2J6;
            Function1 function29 = this.gWHlGdCk;
            Function1 function30 = this.mmRtg;
            Function1 function31 = this.iAc5tE;
            Function2 function32 = this.jjhZYMmG;
            Function4 function33 = this.xDFeab8G;
            Function1 function34 = this.kTQyJgB;
            Function0 function35 = this.qfNLGfG;
            final androidx.compose.runtime.FjjWA4N fjjWA4N = this.iKLSkMU1;
            final androidx.compose.runtime.FjjWA4N fjjWA4N2 = this.pl7gz;
            final Function1 function36 = this.dUMDR3;
            final Function0 function37 = this.utI2b6;
            final androidx.compose.runtime.FjjWA4N fjjWA4N3 = this.qIFPdAS;
            final Function1 function38 = this.rIHX3;
            final androidx.compose.runtime.FjjWA4N fjjWA4N4 = this.rVVCuD;
            final androidx.compose.runtime.FjjWA4N fjjWA4N5 = this.jG3Kcwxd;
            final androidx.compose.runtime.FjjWA4N fjjWA4N6 = this.pLwVUFgf;
            final androidx.compose.runtime.FjjWA4N fjjWA4N7 = this.x7Pg0Y;
            Function1 function39 = this.lMYBjm1Z;
            Function0 function40 = this.fhDfH;
            Function0 function41 = this.xKNXp;
            Function2 function42 = this.w8CBmK;
            Function2 function43 = this.yTL1Gt;
            final Function1 function44 = this.cYUiV;
            final androidx.compose.runtime.FjjWA4N fjjWA4N8 = this.v89owQ;
            final Function1 function45 = this.pJRO5;
            final androidx.compose.runtime.FjjWA4N fjjWA4N9 = this.t6vEnjR;
            final Function1 function46 = this.gCEutX;
            androidx.compose.runtime.FjjWA4N fjjWA4N10 = this.fuOP47Cb;
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR3 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR3.yxejkub(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhOsx7Pl0E);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR4 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR4.eszJ2B0a();
            if (sFMiYa.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa.rjljd6i();
            if (sFMiYa.eImdmIyv()) {
                sFMiYa.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYa.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR4.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR4.dUI84());
            Function2 function2AXYSYCVY = mY3jR4.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR4.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS2 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR2, 0.0f, 1, null);
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR3.qLLw0g(), sFMiYa, 0);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhOsx7Pl0E3);
            Function0 function0EszJ2B0a2 = mY3jR4.eszJ2B0a();
            if (sFMiYa.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa.rjljd6i();
            if (sFMiYa.eImdmIyv()) {
                sFMiYa.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYa.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a, mY3jR4.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR4.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR4.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E4, mY3jR4.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.foundation.layout.NUIvmoc.aXYSYCVY(o5z56vt6, androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR2, 0.0f, 1, null), 1.0f, false, 2, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR3.yxejkub(), false);
            int iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhAXYSYCVY);
            Function0 function0EszJ2B0a3 = mY3jR4.eszJ2B0a();
            if (sFMiYa.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa.rjljd6i();
            if (sFMiYa.eImdmIyv()) {
                sFMiYa.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYa.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn2, mY3jR4.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR4.dUI84());
            Function2 function2AXYSYCVY3 = mY3jR4.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E5, mY3jR4.osx7Pl0E());
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR2, 0.0f, 1, null);
            boolean zF4bPf = w7Cnq5.f4bPf();
            Y2.GMtmhHQ gMtmhHQGA0EO = w7Cnq5.gA0EO();
            int iOsx7Pl0E = w7Cnq5.osx7Pl0E();
            Y2.U080F u080fQ1ORKN = w7Cnq5.q1ORKN();
            sFMiYa.rJCQt16(1849434622);
            Object objSgXstV = sFMiYa.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR5 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR5.eszJ2B0a()) {
                objSgXstV = new Function2() { // from class: com.paytm.android.chat.ui.screen.FtzTzIH2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return IGmZk.AAnYcst.q1ORKN(fjjWA4N, fjjWA4N2, (String) obj, ((Boolean) obj2).booleanValue());
                    }
                };
                sFMiYa.z3luKc(objSgXstV);
            }
            Function2 function47 = (Function2) objSgXstV;
            sFMiYa.uYRSwDm();
            sFMiYa.rJCQt16(1849434622);
            Object objSgXstV2 = sFMiYa.sgXstV();
            if (objSgXstV2 == mY3jR5.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.screen.HUx1xD
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return IGmZk.AAnYcst.uTIfLNK0(function36, function37, fjjWA4N3, (List) obj);
                    }
                };
                sFMiYa.z3luKc(objSgXstV2);
            }
            Function1 function48 = (Function1) objSgXstV2;
            sFMiYa.uYRSwDm();
            sFMiYa.rJCQt16(1849434622);
            Object objSgXstV3 = sFMiYa.sgXstV();
            if (objSgXstV3 == mY3jR5.eszJ2B0a()) {
                objSgXstV3 = new Function1() { // from class: com.paytm.android.chat.ui.screen.HTDmd
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return IGmZk.AAnYcst.uYRSwDm(function38, (C2.W7Cnq5) obj);
                    }
                };
                sFMiYa.z3luKc(objSgXstV3);
            }
            Function1 function49 = (Function1) objSgXstV3;
            sFMiYa.uYRSwDm();
            String strUTIfLNK0 = w7Cnq5.uTIfLNK0();
            sFMiYa.rJCQt16(1849434622);
            Object objSgXstV4 = sFMiYa.sgXstV();
            if (objSgXstV4 == mY3jR5.eszJ2B0a()) {
                objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.screen.GJpNs6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return IGmZk.AAnYcst.yxejkub(fjjWA4N4, fjjWA4N5, fjjWA4N6, fjjWA4N7, ((Boolean) obj).booleanValue());
                    }
                };
                sFMiYa.z3luKc(objSgXstV4);
            }
            sFMiYa.uYRSwDm();
            IGmZk.nTsRtF9(jqavhOsx7Pl0E6, zF4bPf, rfq3aa9, strUTIfLNK0, gMtmhHQGA0EO, iOsx7Pl0E, u080fQ1ORKN, function7, function8, function2, function9, function10, function11, function12, function13, function14, function15, function16, function17, function18, function19, function20, function21, function22, function23, function24, function25, function47, function48, function26, function49, function27, (Function1) objSgXstV4, function28, function29, function30, function31, function32, function33, function34, sFMiYa, 6, 0, 113246208, 390);
            androidx.compose.runtime.SFMiYa sFMiYa2 = sFMiYa;
            sFMiYa2.rJCQt16(-1670035215);
            if (w7Cnq5.rtsRj()) {
                mY3jR = mY3jR2;
                androidx.compose.ui.JQAVH jqavhQ1ORKN = com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR, 0.0f, 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(16), 7, null), fxz8mb.GU39Hcg.qLLw0g(36)), false, null, function35, 3, null);
                sFMiYa2.rJCQt16(1849434622);
                Object objSgXstV5 = sFMiYa2.sgXstV();
                if (objSgXstV5 == mY3jR5.eszJ2B0a()) {
                    objSgXstV5 = new Function1() { // from class: com.paytm.android.chat.ui.screen.EfnyevO
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return IGmZk.AAnYcst.mTWLV((androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV5);
                }
                sFMiYa2.uYRSwDm();
                i12 = 0;
                i13 = 1;
                jqavh = null;
                float f10 = 18;
                bv3FS = bv3FS2;
                androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(bv3FS.dUI84(androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(androidx.compose.foundation.GU39Hcg.osx7Pl0E(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQ1ORKN, false, (Function1) objSgXstV5, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.backgroundNeutralWeak, sFMiYa2, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10))), fxz8mb.GU39Hcg.qLLw0g(1), AppUtilKt.rtsRj(Kc.AAnYcst.borderNeutralWeak, sFMiYa2, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10))), fxz8mb.GU39Hcg.qLLw0g(8)), mY3jR3.aXYSYCVY()), "mlp-chat-jump-to-bottom");
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR3.ivfTYNl(), false);
                int iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYa2.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhEszJ2B0a);
                Function0 function0EszJ2B0a4 = mY3jR4.eszJ2B0a();
                if (sFMiYa2.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa2.rjljd6i();
                if (sFMiYa2.eImdmIyv()) {
                    sFMiYa2.rrOpSI(function0EszJ2B0a4);
                } else {
                    sFMiYa2.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a4 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa2);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdOZ7qYn3, mY3jR4.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp4, mY3jR4.dUI84());
                Function2 function2AXYSYCVY4 = mY3jR4.aXYSYCVY();
                if (sFMiYaEszJ2B0a4.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a4.sgXstV(), Integer.valueOf(iEszJ2B0a4))) {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E7, mY3jR4.osx7Pl0E());
                androidx.compose.material.FsJiNjAN.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.arrow_with_tail_down, sFMiYa2, 0), yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_jump_to_bottom, sFMiYa2, 0), null, AppUtilKt.rtsRj(Kc.AAnYcst.iconNeutralMedium, sFMiYa2, 0), sFMiYa, 0, 4);
                sFMiYa2 = sFMiYa;
                sFMiYa2.dUI84();
            } else {
                bv3FS = bv3FS2;
                mY3jR = mY3jR2;
                i12 = 0;
                i13 = 1;
                jqavh = null;
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.rJCQt16(-1669981998);
            if (IGmZk.jQ1un5PA(fjjWA4N7)) {
                Ncz6mJ.ceTXybVl(sFMiYa2, i12);
            }
            sFMiYa2.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E8 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR, 0.0f, i13, jqavh);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR3.qLLw0g(), sFMiYa2, i12);
            int iEszJ2B0a5 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, i12);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYa2.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E9 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhOsx7Pl0E8);
            Function0 function0EszJ2B0a5 = mY3jR4.eszJ2B0a();
            if (sFMiYa2.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa2.rjljd6i();
            if (sFMiYa2.eImdmIyv()) {
                sFMiYa2.rrOpSI(function0EszJ2B0a5);
            } else {
                sFMiYa2.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a5 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa2);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, uvR31TdEszJ2B0a2, mY3jR4.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, rkdvoZZDWsfFRp5, mY3jR4.dUI84());
            Function2 function2AXYSYCVY5 = mY3jR4.aXYSYCVY();
            if (sFMiYaEszJ2B0a5.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a5.sgXstV(), Integer.valueOf(iEszJ2B0a5))) {
                sFMiYaEszJ2B0a5.z3luKc(Integer.valueOf(iEszJ2B0a5));
                sFMiYaEszJ2B0a5.eLbhX59K(Integer.valueOf(iEszJ2B0a5), function2AXYSYCVY5);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, jqavhOsx7Pl0E9, mY3jR4.osx7Pl0E());
            boolean z10 = (w7Cnq5.n84TFkA9() && rfq3aa8 != null && IGmZk.wzitIAJ8(fjjWA4N3)) ? i13 : i12;
            androidx.compose.animation.H8UuVVi h8UuVViYxejkub = androidx.compose.animation.Jg4Z0Io9.yxejkub(androidx.compose.animation.core.JQAVH.uYRSwDm(250, i12, androidx.compose.animation.core.ZKBAd.osx7Pl0E(), 2, jqavh), 0.0f, 2, jqavh);
            androidx.compose.animation.RkdvoZ rkdvoZRJCQt16 = androidx.compose.animation.Jg4Z0Io9.rJCQt16(androidx.compose.animation.core.JQAVH.uYRSwDm(250, i12, androidx.compose.animation.core.ZKBAd.osx7Pl0E(), 2, jqavh), 0.0f, 2, jqavh);
            boolean z11 = i13;
            androidx.compose.ui.JQAVH jqavh2 = jqavh;
            androidx.compose.foundation.layout.Bv3FS bv3FS3 = bv3FS;
            androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1598565063, z11, new MY3jR(rfq3aa8, w7Cnq5, function2, function1, function39, function40, function41, fjjWA4N7, function42, function43), sFMiYa2, 54);
            boolean z12 = i12;
            androidx.compose.ui.JQAVH.MY3jR mY3jR6 = mY3jR;
            androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt6, z10, null, h8UuVViYxejkub, rkdvoZRJCQt16, null, mY3jRIvfTYNl, sFMiYa, 1572870, 18);
            androidx.compose.runtime.SFMiYa sFMiYa3 = sFMiYa;
            sFMiYa3.dUI84();
            sFMiYa3.dUI84();
            if (w7Cnq5.egsKh()) {
                mY3jR6 = mY3jR6;
                i14 = z12 ? 1 : 0;
                sFMiYa3.rJCQt16(807795154);
                if (!StringsKt.isBlank(w7Cnq5.fk0tr().qLLw0g())) {
                    com.paytm.android.chat.ui.components.chat.bottombar.HicDZW.oZ7qYn(null, w7Cnq5.fk0tr(), function6, sFMiYa, 0, 1);
                    sFMiYa3 = sFMiYa;
                }
                sFMiYa3.uYRSwDm();
            } else {
                sFMiYa3.rJCQt16(803514550);
                sFMiYa3.rJCQt16(-112627035);
                if (!w7Cnq5.jAM6dcNA() || (w7Cnq5.n84TFkA9() && rfq3aa8 != null && IGmZk.wzitIAJ8(fjjWA4N3))) {
                    i14 = z12 ? 1 : 0;
                } else {
                    IGmZk.mpAwBV(jqavh2, w7Cnq5.oZ7qYn(), sFMiYa3, z12 ? 1 : 0, z11 ? 1 : 0);
                    String strEszJ2B0a = w7Cnq5.dUI84().eszJ2B0a();
                    sFMiYa3.rJCQt16(-112620862);
                    if (w7Cnq5.dUI84().aXYSYCVY() && !StringsKt.isBlank(strEszJ2B0a)) {
                        IGmZk.pRC4y(jqavh2, strEszJ2B0a, sFMiYa3, z12 ? 1 : 0, z11 ? 1 : 0);
                    }
                    sFMiYa3.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR6, 0.0f, z11 ? 1 : 0, jqavh2);
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn4 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR3.yxejkub(), z12);
                    int iEszJ2B0a6 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, z12 ? 1 : 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYa3.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E10 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhOZ7qYn);
                    Function0 function0EszJ2B0a6 = mY3jR4.eszJ2B0a();
                    if (sFMiYa3.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYa3.rjljd6i();
                    if (sFMiYa3.eImdmIyv()) {
                        sFMiYa3.rrOpSI(function0EszJ2B0a6);
                    } else {
                        sFMiYa3.ivfTYNl();
                    }
                    androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a6 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa3);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a6, uvR31TdOZ7qYn4, mY3jR4.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a6, rkdvoZZDWsfFRp6, mY3jR4.dUI84());
                    Function2 function2AXYSYCVY6 = mY3jR4.aXYSYCVY();
                    if (sFMiYaEszJ2B0a6.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a6.sgXstV(), Integer.valueOf(iEszJ2B0a6))) {
                        sFMiYaEszJ2B0a6.z3luKc(Integer.valueOf(iEszJ2B0a6));
                        sFMiYaEszJ2B0a6.eLbhX59K(Integer.valueOf(iEszJ2B0a6), function2AXYSYCVY6);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a6, jqavhOsx7Pl0E10, mY3jR4.osx7Pl0E());
                    sFMiYa3.rJCQt16(-257432433);
                    if (w7Cnq5.zPJpxWz() != null) {
                        String strZDWsfFRp = w7Cnq5.zPJpxWz().zDWsfFRp();
                        String strEszJ2B0a2 = w7Cnq5.zPJpxWz().eszJ2B0a();
                        boolean zAXYSYCVY = w7Cnq5.zPJpxWz().aXYSYCVY();
                        sFMiYa3.rJCQt16(1849434622);
                        Object objSgXstV6 = sFMiYa3.sgXstV();
                        if (objSgXstV6 == mY3jR5.eszJ2B0a()) {
                            objSgXstV6 = new Function0() { // from class: com.paytm.android.chat.ui.screen.FOuNY
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return IGmZk.AAnYcst.rJCQt16(function44, fjjWA4N8);
                                }
                            };
                            sFMiYa3.z3luKc(objSgXstV6);
                        }
                        sFMiYa3.uYRSwDm();
                        com.paytm.android.chat.ui.components.chat.LksRT6.eLbhX59K(strZDWsfFRp, strEszJ2B0a2, zAXYSYCVY, (Function0) objSgXstV6, sFMiYa3, 3072, 0);
                    }
                    sFMiYa3.uYRSwDm();
                    sFMiYa3.rJCQt16(-257406496);
                    if (w7Cnq5.rjljd6i() != null) {
                        String strELbhX59K = w7Cnq5.rjljd6i().eLbhX59K();
                        String strEszJ2B0a3 = w7Cnq5.rjljd6i().eszJ2B0a();
                        boolean zAXYSYCVY2 = w7Cnq5.rjljd6i().aXYSYCVY();
                        sFMiYa3.rJCQt16(1849434622);
                        Object objSgXstV7 = sFMiYa3.sgXstV();
                        if (objSgXstV7 == mY3jR5.eszJ2B0a()) {
                            objSgXstV7 = new Function0() { // from class: com.paytm.android.chat.ui.screen.C7hy1o
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return IGmZk.AAnYcst.jAM6dcNA(function45, fjjWA4N9);
                                }
                            };
                            sFMiYa3.z3luKc(objSgXstV7);
                        }
                        sFMiYa3.uYRSwDm();
                        com.paytm.android.chat.ui.components.chat.LksRT6.eLbhX59K(strELbhX59K, strEszJ2B0a3, zAXYSYCVY2, (Function0) objSgXstV7, sFMiYa3, 3072, 0);
                    }
                    sFMiYa3.uYRSwDm();
                    sFMiYa3.rJCQt16(-257380988);
                    if (w7Cnq5.qLLw0g() != null) {
                        String strELbhX59K2 = w7Cnq5.qLLw0g().eLbhX59K();
                        String strEszJ2B0a4 = w7Cnq5.qLLw0g().eszJ2B0a();
                        boolean zAXYSYCVY3 = w7Cnq5.qLLw0g().aXYSYCVY();
                        sFMiYa3.rJCQt16(1849434622);
                        Object objSgXstV8 = sFMiYa3.sgXstV();
                        if (objSgXstV8 == mY3jR5.eszJ2B0a()) {
                            objSgXstV8 = new Function0() { // from class: com.paytm.android.chat.ui.screen.MNBnd
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return IGmZk.AAnYcst.rtsRj(function46, w7Cnq5);
                                }
                            };
                            sFMiYa3.z3luKc(objSgXstV8);
                        }
                        sFMiYa3.uYRSwDm();
                        com.paytm.android.chat.ui.components.chat.LksRT6.eLbhX59K(strELbhX59K2, strEszJ2B0a4, zAXYSYCVY3, (Function0) objSgXstV8, sFMiYa3, 3072, 0);
                    }
                    sFMiYa.uYRSwDm();
                    sFMiYa.dUI84();
                    if (w7Cnq5.oZ7qYn() != PayButtonView.Type.NONE) {
                        PayButtonView.Type typeOZ7qYn = w7Cnq5.oZ7qYn();
                        boolean z13 = w7Cnq5.ivfTYNl() == com.paytm.android.chat.viewmodels.N1vNRFSd.SHOW ? z11 ? 1 : 0 : z12 ? 1 : 0;
                        boolean zD3penA = w7Cnq5.d3penA();
                        boolean zN84TFkA9 = w7Cnq5.n84TFkA9();
                        boolean zZ3luKc = w7Cnq5.z3luKc();
                        i14 = z12 ? 1 : 0;
                        com.paytm.android.chat.ui.components.chat.bottombar.HicDZW.qLLw0g(typeOZ7qYn, null, z13, zD3penA, zN84TFkA9, zZ3luKc, function0, function1, function2, function3, function4, sFMiYa, 0, 0, 2);
                        sFMiYa3 = sFMiYa;
                    } else {
                        sFMiYa3 = sFMiYa;
                        i14 = z12 ? 1 : 0;
                    }
                }
                sFMiYa3.uYRSwDm();
                if (!
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r11v10 ??
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                    */
                /*
                    Method dump skipped, instruction units count: 2334
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.ui.screen.IGmZk.AAnYcst.qLLw0g(androidx.compose.foundation.layout.Q5YIo, androidx.compose.runtime.SFMiYa, int):void");
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AXWzg4r implements Function2 {
            public final /* synthetic */ Function3 fdmP9GD;
            public final /* synthetic */ boolean gmzPK;
            public final /* synthetic */ com.paytm.android.chat.data.models.messages.W7Cnq5 njNibPNp;
            public final /* synthetic */ Function1 pz7TsV;
            public final /* synthetic */ com.paytm.android.chat.data.models.messages.HicDZW vo5p9AUA;
            public final /* synthetic */ Function1 vskcqLTQ;
            public final /* synthetic */ Function1 xINpNt2d;
            public final /* synthetic */ String zYD7SXW6;

            public AXWzg4r(com.paytm.android.chat.data.models.messages.W7Cnq5 w7Cnq5, com.paytm.android.chat.data.models.messages.HicDZW hicDZW, boolean z10, String str, Function1 function1, Function3 function3, Function1 function2, Function1 function4) {
                this.njNibPNp = w7Cnq5;
                this.vo5p9AUA = hicDZW;
                this.gmzPK = z10;
                this.zYD7SXW6 = str;
                this.xINpNt2d = function1;
                this.fdmP9GD = function3;
                this.vskcqLTQ = function2;
                this.pz7TsV = function4;
            }

            public static final Unit dUI84(com.paytm.android.chat.data.models.messages.W7Cnq5 w7Cnq5, Function3 function3) {
                com.paytm.android.chat.data.models.messages.W7Cnq5.XbU7b xbU7b = (com.paytm.android.chat.data.models.messages.W7Cnq5.XbU7b) w7Cnq5;
                if (xbU7b.uTIfLNK0() != null) {
                    function3.invoke(xbU7b.uTIfLNK0(), SFConstants.IMAGE, xbU7b.zPJpxWz());
                }
                return Unit.INSTANCE;
            }

            public static final Unit oZ7qYn(Function1 function1, com.paytm.android.chat.data.models.messages.HicDZW hicDZW) {
                function1.invoke(hicDZW);
                return Unit.INSTANCE;
            }

            public static final Unit osx7Pl0E(com.paytm.android.chat.data.models.messages.W7Cnq5 w7Cnq5, Function1 function1) {
                com.paytm.android.chat.data.models.messages.W7Cnq5.XbU7b xbU7b = (com.paytm.android.chat.data.models.messages.W7Cnq5.XbU7b) w7Cnq5;
                Long longOrNull = StringsKt.toLongOrNull(xbU7b.zPJpxWz());
                if (longOrNull != null && longOrNull.longValue() > 0) {
                    function1.invoke(new com.paytm.android.chat.data.models.messages.VI3TfJlk(xbU7b.q1ORKN(), xbU7b.uTIfLNK0(), SFConstants.IMAGE, xbU7b.zPJpxWz(), xbU7b.qLLw0g()));
                }
                return Unit.INSTANCE;
            }

            public static final Unit rjljd6i(Function1 function1) {
                function1.invoke("-1");
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                ivfTYNl((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void ivfTYNl(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1420865759, i10, -1, "com.paytm.android.chat.ui.screen.Message.<anonymous> (ChatScreen.kt:1306)");
                }
                com.paytm.android.chat.data.models.messages.W7Cnq5.XbU7b xbU7b = (com.paytm.android.chat.data.models.messages.W7Cnq5.XbU7b) this.njNibPNp;
                sFMiYa.rJCQt16(5004770);
                boolean zMTWLV = sFMiYa.mTWLV(xbU7b);
                final com.paytm.android.chat.data.models.messages.W7Cnq5 w7Cnq5 = this.njNibPNp;
                final Function1 function1 = this.xINpNt2d;
                Object objSgXstV = sFMiYa.sgXstV();
                if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.UhFXwfhx
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return IGmZk.AXWzg4r.osx7Pl0E(w7Cnq5, function1);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV);
                }
                Function0 function0 = (Function0) objSgXstV;
                sFMiYa.uYRSwDm();
                com.paytm.android.chat.data.models.messages.W7Cnq5.XbU7b xbU7b2 = (com.paytm.android.chat.data.models.messages.W7Cnq5.XbU7b) this.njNibPNp;
                sFMiYa.rJCQt16(5004770);
                boolean zMTWLV2 = sFMiYa.mTWLV(xbU7b2);
                final com.paytm.android.chat.data.models.messages.W7Cnq5 w7Cnq6 = this.njNibPNp;
                final Function3 function3 = this.fdmP9GD;
                Object objSgXstV2 = sFMiYa.sgXstV();
                if (zMTWLV2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.screen.OTtpwH
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return IGmZk.AXWzg4r.dUI84(w7Cnq6, function3);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV2);
                }
                Function0 function2 = (Function0) objSgXstV2;
                sFMiYa.uYRSwDm();
                com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst aAnYcst = (com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst) this.vo5p9AUA;
                sFMiYa.rJCQt16(5004770);
                boolean zMTWLV3 = sFMiYa.mTWLV(aAnYcst);
                final Function1 function4 = this.vskcqLTQ;
                final com.paytm.android.chat.data.models.messages.HicDZW hicDZW = this.vo5p9AUA;
                Object objSgXstV3 = sFMiYa.sgXstV();
                if (zMTWLV3 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.QeEV5ji
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return IGmZk.AXWzg4r.oZ7qYn(function4, hicDZW);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV3);
                }
                Function0 function5 = (Function0) objSgXstV3;
                sFMiYa.uYRSwDm();
                com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst aAnYcst2 = (com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst) this.vo5p9AUA;
                sFMiYa.rJCQt16(5004770);
                boolean zMTWLV4 = sFMiYa.mTWLV(aAnYcst2);
                final Function1 function6 = this.pz7TsV;
                Object objSgXstV4 = sFMiYa.sgXstV();
                if (zMTWLV4 || objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV4 = new Function0() { // from class: com.paytm.android.chat.ui.screen.S104V
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return IGmZk.AXWzg4r.rjljd6i(function6);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV4);
                }
                sFMiYa.uYRSwDm();
                com.paytm.android.chat.ui.components.message.ROakya.n84TFkA9(null, (com.paytm.android.chat.data.models.messages.W7Cnq5.XbU7b) this.njNibPNp, this.gmzPK, this.zYD7SXW6, function0, function2, function5, (Function0) objSgXstV4, sFMiYa, 0, 1);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AfGFIA implements Function3 {
            public final /* synthetic */ androidx.compose.runtime.QwG7ExJ njNibPNp;

            public AfGFIA(androidx.compose.runtime.QwG7ExJ qwG7ExJ) {
                this.njNibPNp = qwG7ExJ;
            }

            public final void eszJ2B0a(androidx.compose.foundation.layout.CPitRVD SwipeToReply, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                Intrinsics.checkNotNullParameter(SwipeToReply, "$this$SwipeToReply");
                if ((i10 & 6) == 0) {
                    i10 |= sFMiYa.mTWLV(SwipeToReply) ? 4 : 2;
                }
                if ((i10 & 19) == 18 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(2114629841, i10, -1, "com.paytm.android.chat.ui.screen.SwipeableMessage.<anonymous> (ChatScreen.kt:1861)");
                }
                androidx.compose.animation.HicDZW.ivfTYNl(SwipeToReply, IGmZk.ywA25jds(this.njNibPNp), null, androidx.compose.animation.Jg4Z0Io9.jdF33N(androidx.compose.animation.core.JQAVH.uYRSwDm(10, 0, null, 6, null), null, 2, null), androidx.compose.animation.Jg4Z0Io9.ceTXybVl(androidx.compose.animation.core.JQAVH.uYRSwDm(10, 0, null, 6, null), null, 2, null), null, CkUmZ9.eszJ2B0a.eLbhX59K(), sFMiYa, (i10 & 14) | 1600512, 18);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                eszJ2B0a((androidx.compose.foundation.layout.CPitRVD) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AliKj1I implements Function4 {
            public final /* synthetic */ Function1 aunfN;
            public final /* synthetic */ Function4 bBHqyf;
            public final /* synthetic */ Function1 c7YX1WU9;
            public final /* synthetic */ Function0 cOkM2;
            public final /* synthetic */ Function3 ca3iT;
            public final /* synthetic */ Function1 dNE3s;
            public final /* synthetic */ Function4 egwiL;
            public final /* synthetic */ Function1 fdmP9GD;
            public final /* synthetic */ Function1 gmzPK;
            public final /* synthetic */ Function1 gzG2nSGx;
            public final /* synthetic */ Function1 hPPIn;
            public final /* synthetic */ Function3 i2VlO;
            public final /* synthetic */ Function2 jac3rpKK;
            public final /* synthetic */ Function1 kEFka3;
            public final /* synthetic */ Function1 lw3QOa;
            public final /* synthetic */ Function1 lxTJQA;
            public final /* synthetic */ Function0 nhkrxQ;
            public final /* synthetic */ androidx.paging.compose.AAnYcst njNibPNp;
            public final /* synthetic */ Function1 pz7TsV;
            public final /* synthetic */ Function1 qLTwSRg;
            public final /* synthetic */ Function3 sRtu3PUY;
            public final /* synthetic */ androidx.compose.runtime.FjjWA4N tEbMphw;
            public final /* synthetic */ Function1 unpHX;
            public final /* synthetic */ Function1 vo5p9AUA;
            public final /* synthetic */ Function1 vskcqLTQ;
            public final /* synthetic */ androidx.compose.runtime.FjjWA4N vzUOf;
            public final /* synthetic */ Function2 xINpNt2d;
            public final /* synthetic */ Function4 xnFvJEz;
            public final /* synthetic */ Function1 ytgMq;
            public final /* synthetic */ Function3 zYD7SXW6;
            public final /* synthetic */ Function4 zigsCJW;

            public AliKj1I(androidx.paging.compose.AAnYcst aAnYcst, Function1 function1, Function1 function2, Function3 function3, Function2 function4, Function1 function5, Function1 function6, Function1 function7, Function1 function8, Function3 function9, Function4 function10, Function3 function11, Function4 function12, Function4 function13, Function0 function0, Function3 function14, Function1 function15, Function1 function16, Function1 function17, Function1 function18, Function0 function19, Function1 function20, Function1 function21, Function1 function22, Function1 function23, Function1 function24, Function2 function25, Function4 function26, Function1 function27, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.runtime.FjjWA4N fjjWA4N2) {
                this.njNibPNp = aAnYcst;
                this.vo5p9AUA = function1;
                this.gmzPK = function2;
                this.zYD7SXW6 = function3;
                this.xINpNt2d = function4;
                this.fdmP9GD = function5;
                this.vskcqLTQ = function6;
                this.pz7TsV = function7;
                this.dNE3s = function8;
                this.i2VlO = function9;
                this.zigsCJW = function10;
                this.ca3iT = function11;
                this.bBHqyf = function12;
                this.xnFvJEz = function13;
                this.cOkM2 = function0;
                this.sRtu3PUY = function14;
                this.ytgMq = function15;
                this.lw3QOa = function16;
                this.qLTwSRg = function17;
                this.kEFka3 = function18;
                this.nhkrxQ = function19;
                this.gzG2nSGx = function20;
                this.aunfN = function21;
                this.lxTJQA = function22;
                this.c7YX1WU9 = function23;
                this.unpHX = function24;
                this.jac3rpKK = function25;
                this.egwiL = function26;
                this.hPPIn = function27;
                this.tEbMphw = fjjWA4N;
                this.vzUOf = fjjWA4N2;
            }

            private static final boolean aXYSYCVY(androidx.compose.runtime.FjjWA4N fjjWA4N) {
                return ((Boolean) fjjWA4N.getValue()).booleanValue();
            }

            private static final void eLbhX59K(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
                fjjWA4N.setValue(Boolean.valueOf(z10));
            }

            public final void eszJ2B0a(androidx.compose.foundation.lazy.RFQ3AA8 items, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
                int i12;
                Object objM429constructorimpl;
                Intrinsics.checkNotNullParameter(items, "$this$items");
                if ((i11 & 6) == 0) {
                    i12 = i11 | (sFMiYa.mTWLV(items) ? 4 : 2);
                } else {
                    i12 = i11;
                }
                if ((i11 & 48) == 0) {
                    i12 |= sFMiYa.n84TFkA9(i10) ? 32 : 16;
                }
                if ((i12 & 147) == 146 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-586562584, i12, -1, "com.paytm.android.chat.ui.screen.Messages.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:1051)");
                }
                com.paytm.android.chat.data.models.messages.HicDZW hicDZW = (com.paytm.android.chat.data.models.messages.HicDZW) this.njNibPNp.osx7Pl0E(i10);
                sFMiYa.rJCQt16(1849434622);
                Object objSgXstV = sFMiYa.sgXstV();
                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
                    sFMiYa.z3luKc(objSgXstV);
                }
                androidx.compose.runtime.FjjWA4N fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                sFMiYa.uYRSwDm();
                androidx.paging.compose.AAnYcst aAnYcst = this.njNibPNp;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl((com.paytm.android.chat.data.models.messages.HicDZW) aAnYcst.osx7Pl0E(i10 + 1));
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
                }
                com.paytm.android.chat.data.models.messages.HicDZW hicDZW2 = (com.paytm.android.chat.data.models.messages.HicDZW) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
                if (hicDZW2 != null && (hicDZW2 instanceof com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst) && hicDZW != null && (hicDZW instanceof com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst)) {
                    eLbhX59K(fjjWA4N, !Intrinsics.areEqual(((com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst) hicDZW2).zDWsfFRp().ivfTYNl(), ((com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst) hicDZW).zDWsfFRp().ivfTYNl()));
                }
                if (hicDZW != null) {
                    IGmZk.vY04b(hicDZW, aXYSYCVY(fjjWA4N), i10 == 0, IGmZk.rJZoEBN(this.vzUOf), this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD, this.vskcqLTQ, this.pz7TsV, this.dNE3s, this.i2VlO, this.zigsCJW, this.ca3iT, this.bBHqyf, this.xnFvJEz, this.cOkM2, this.sRtu3PUY, this.ytgMq, this.lw3QOa, this.qLTwSRg, this.kEFka3, this.nhkrxQ, IGmZk.o8XBpFs(this.tEbMphw), this.gzG2nSGx, this.aunfN, this.lxTJQA, this.c7YX1WU9, this.unpHX, this.jac3rpKK, this.egwiL, this.hPPIn, sFMiYa, 0, 0, 0, 0);
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                eszJ2B0a((androidx.compose.foundation.lazy.RFQ3AA8) obj, ((Number) obj2).intValue(), (androidx.compose.runtime.SFMiYa) obj3, ((Number) obj4).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class Bv3FS implements Function2 {
            public final /* synthetic */ Function0 fdmP9GD;
            public final /* synthetic */ String gmzPK;
            public final /* synthetic */ com.paytm.android.chat.data.models.messages.W7Cnq5 njNibPNp;
            public final /* synthetic */ boolean vo5p9AUA;
            public final /* synthetic */ Function0 xINpNt2d;
            public final /* synthetic */ Function0 zYD7SXW6;

            public Bv3FS(com.paytm.android.chat.data.models.messages.W7Cnq5 w7Cnq5, boolean z10, String str, Function0 function0, Function0 function1, Function0 function2) {
                this.njNibPNp = w7Cnq5;
                this.vo5p9AUA = z10;
                this.gmzPK = str;
                this.zYD7SXW6 = function0;
                this.xINpNt2d = function1;
                this.fdmP9GD = function2;
            }

            public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1673179263, i10, -1, "com.paytm.android.chat.ui.screen.Message.<anonymous> (ChatScreen.kt:1575)");
                }
                androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                com.paytm.android.chat.data.models.messages.W7Cnq5 w7Cnq5 = this.njNibPNp;
                SplitStatus splitStatusYxejkub = ((com.paytm.android.chat.data.models.messages.W7Cnq5.Gyx10a) w7Cnq5).yxejkub();
                String strJAM6dcNA = ((com.paytm.android.chat.data.models.messages.W7Cnq5.Gyx10a) this.njNibPNp).jAM6dcNA();
                com.paytm.android.chat.ui.components.message.ArqY6z.sVizei(mY3jR, (com.paytm.android.chat.data.models.messages.W7Cnq5.Gyx10a) w7Cnq5, this.vo5p9AUA, this.gmzPK, ((com.paytm.android.chat.data.models.messages.W7Cnq5.Gyx10a) this.njNibPNp).mTWLV(), splitStatusYxejkub, strJAM6dcNA, ((com.paytm.android.chat.data.models.messages.W7Cnq5.Gyx10a) this.njNibPNp).rJCQt16(), this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD, sFMiYa, 6, 0, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class EY5bX extends SuspendLambda implements Function2 {
            final /* synthetic */ androidx.compose.runtime.QwG7ExJ $endReached$delegate;
            final /* synthetic */ com.paytm.android.chat.viewmodels.AAnYcst.RFQ3AA8 $scrollEvent;
            final /* synthetic */ androidx.compose.foundation.lazy.PGzD6265 $scrollState;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public EY5bX(com.paytm.android.chat.viewmodels.AAnYcst.RFQ3AA8 rfq3aa8, androidx.compose.foundation.lazy.PGzD6265 pGzD6265, androidx.compose.runtime.QwG7ExJ qwG7ExJ, Continuation<? super EY5bX> continuation) {
                super(2, continuation);
                this.$scrollEvent = rfq3aa8;
                this.$scrollState = pGzD6265;
                this.$endReached$delegate = qwG7ExJ;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new EY5bX(this.$scrollEvent, this.$scrollState, this.$endReached$delegate, continuation);
            }

            /* JADX WARN: Code duplicated, block: B:22:0x005f  */
            /* JADX WARN: Code restructure failed: missing block: B:23:0x006b, code lost:
            
                if (androidx.compose.foundation.lazy.PGzD6265.myMyVU(r3, 0, 0, r6, 2, null) == r0) goto L24;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                /*
                    r10 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r10.label
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1e
                    if (r1 == r3) goto L1a
                    if (r1 != r2) goto L12
                    kotlin.ResultKt.throwOnFailure(r11)
                    goto L6e
                L12:
                    java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r11.<init>(r0)
                    throw r11
                L1a:
                    kotlin.ResultKt.throwOnFailure(r11)
                    goto L56
                L1e:
                    kotlin.ResultKt.throwOnFailure(r11)
                    com.paytm.android.chat.viewmodels.AAnYcst$RFQ3AA8 r11 = r10.$scrollEvent
                    boolean r11 = r11.eszJ2B0a()
                    if (r11 == 0) goto L33
                    androidx.compose.foundation.lazy.PGzD6265 r11 = r10.$scrollState
                    int r11 = r11.rtsRj()
                    r1 = 10
                    if (r11 < r1) goto L45
                L33:
                    androidx.compose.runtime.QwG7ExJ r11 = r10.$endReached$delegate
                    kotlin.jvm.functions.Function0 r11 = com.paytm.android.chat.ui.screen.IGmZk.aVvcBYIN(r11)
                    java.lang.Object r11 = r11.invoke()
                    java.lang.Boolean r11 = (java.lang.Boolean) r11
                    boolean r11 = r11.booleanValue()
                    if (r11 == 0) goto L56
                L45:
                    androidx.compose.foundation.lazy.PGzD6265 r4 = r10.$scrollState
                    r10.label = r3
                    r5 = 0
                    r6 = 0
                    r8 = 2
                    r9 = 0
                    r7 = r10
                    java.lang.Object r11 = androidx.compose.foundation.lazy.PGzD6265.uTIfLNK0(r4, r5, r6, r7, r8, r9)
                    r6 = r7
                    if (r11 != r0) goto L57
                    goto L6d
                L56:
                    r6 = r10
                L57:
                    com.paytm.android.chat.viewmodels.AAnYcst$RFQ3AA8 r11 = r6.$scrollEvent
                    boolean r11 = r11.aXYSYCVY()
                    if (r11 == 0) goto L6e
                    androidx.compose.foundation.lazy.PGzD6265 r3 = r6.$scrollState
                    r6.label = r2
                    r4 = 0
                    r5 = 0
                    r7 = 2
                    r8 = 0
                    java.lang.Object r11 = androidx.compose.foundation.lazy.PGzD6265.myMyVU(r3, r4, r5, r6, r7, r8)
                    if (r11 != r0) goto L6e
                L6d:
                    return r0
                L6e:
                    kotlin.Unit r11 = kotlin.Unit.INSTANCE
                    return r11
                */
                throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.ui.screen.IGmZk.EY5bX.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((EY5bX) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class GMtmhHQ extends SuspendLambda implements Function2 {
            final /* synthetic */ int $chatLoaderWaitTimeInMillis;
            final /* synthetic */ boolean $isUthEnabled;
            final /* synthetic */ androidx.paging.compose.AAnYcst $lazyPagingItems;
            final /* synthetic */ Function1<Boolean, Unit> $onLoading;
            int label;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class AAnYcst extends SuspendLambda implements Function2 {
                final /* synthetic */ boolean $isUthEnabled;
                final /* synthetic */ androidx.paging.compose.AAnYcst $lazyPagingItems;
                final /* synthetic */ Function1<Boolean, Unit> $onLoading;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public AAnYcst(androidx.paging.compose.AAnYcst aAnYcst, boolean z10, Function1<? super Boolean, Unit> function1, Continuation<? super AAnYcst> continuation) {
                    super(2, continuation);
                    this.$lazyPagingItems = aAnYcst;
                    this.$isUthEnabled = z10;
                    this.$onLoading = function1;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AAnYcst(this.$lazyPagingItems, this.$isUthEnabled, this.$onLoading, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(androidx.paging.JQAVH jqavh, Continuation<? super Unit> continuation) {
                    return ((AAnYcst) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                /* JADX WARN: Code duplicated, block: B:22:0x004f  */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    androidx.paging.LksRT6 lksRT6IvfTYNl = this.$lazyPagingItems.rjljd6i().ivfTYNl();
                    androidx.paging.LksRT6 lksRT6AXYSYCVY = this.$lazyPagingItems.rjljd6i().aXYSYCVY();
                    boolean z10 = false;
                    if (this.$isUthEnabled) {
                        boolean z11 = (lksRT6AXYSYCVY != null ? lksRT6AXYSYCVY.ivfTYNl() : null) instanceof androidx.paging.H8UuVVi.AAnYcst;
                        boolean z12 = (lksRT6AXYSYCVY != null ? lksRT6AXYSYCVY.osx7Pl0E() : null) instanceof androidx.paging.H8UuVVi.AAnYcst;
                        boolean z13 = (lksRT6AXYSYCVY != null ? lksRT6AXYSYCVY.zDWsfFRp() : null) instanceof androidx.paging.H8UuVVi.AAnYcst;
                        if (this.$lazyPagingItems.dUI84() == 0 && (z11 || z12 || z13)) {
                            z10 = true;
                        }
                    } else if ((lksRT6IvfTYNl.osx7Pl0E() instanceof androidx.paging.H8UuVVi.AAnYcst) && this.$lazyPagingItems.dUI84() == 0) {
                        z10 = true;
                    }
                    this.$onLoading.invoke(Boxing.boxBoolean(z10));
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ int $chatLoaderWaitTimeInMillis;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public MY3jR(int i10, Continuation<? super MY3jR> continuation) {
                    super(2, continuation);
                    this.$chatLoaderWaitTimeInMillis = i10;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new MY3jR(this.$chatLoaderWaitTimeInMillis, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        long j10 = this.$chatLoaderWaitTimeInMillis;
                        this.label = 1;
                        if (kotlinx.coroutines.VX4rr.aXYSYCVY(j10, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Continuation<? super Unit> continuation) {
                    return ((MY3jR) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public GMtmhHQ(androidx.paging.compose.AAnYcst aAnYcst, int i10, boolean z10, Function1<? super Boolean, Unit> function1, Continuation<? super GMtmhHQ> continuation) {
                super(2, continuation);
                this.$lazyPagingItems = aAnYcst;
                this.$chatLoaderWaitTimeInMillis = i10;
                this.$isUthEnabled = z10;
                this.$onLoading = function1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final long invokeSuspend$lambda$1(boolean z10, androidx.paging.JQAVH jqavh) {
                return z10 ? 200L : 0L;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new GMtmhHQ(this.$lazyPagingItems, this.$chatLoaderWaitTimeInMillis, this.$isUthEnabled, this.$onLoading, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    final androidx.paging.compose.AAnYcst aAnYcst = this.$lazyPagingItems;
                    kotlinx.coroutines.flow.HicDZW hicDZWHOK23P5 = kotlinx.coroutines.flow.Lx1jI.hOK23P5(androidx.compose.runtime.SvaBAkIt.rtsRj(new Function0() { // from class: com.paytm.android.chat.ui.screen.EzDLb
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return aAnYcst.rjljd6i();
                        }
                    }), new MY3jR(this.$chatLoaderWaitTimeInMillis, null));
                    final boolean z10 = this.$isUthEnabled;
                    kotlinx.coroutines.flow.HicDZW hicDZWMTWLV = kotlinx.coroutines.flow.Lx1jI.mTWLV(hicDZWHOK23P5, new Function1() { // from class: com.paytm.android.chat.ui.screen.I8loLBkM
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Long.valueOf(IGmZk.GMtmhHQ.invokeSuspend$lambda$1(z10, (androidx.paging.JQAVH) obj2));
                        }
                    });
                    AAnYcst aAnYcst2 = new AAnYcst(this.$lazyPagingItems, this.$isUthEnabled, this.$onLoading, null);
                    this.label = 1;
                    if (kotlinx.coroutines.flow.Lx1jI.qLLw0g(hicDZWMTWLV, aAnYcst2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((GMtmhHQ) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class GU39Hcg implements Function3 {
            public final /* synthetic */ androidx.compose.ui.JQAVH njNibPNp;
            public final /* synthetic */ String vo5p9AUA;

            public GU39Hcg(androidx.compose.ui.JQAVH jqavh, String str) {
                this.njNibPNp = jqavh;
                this.vo5p9AUA = str;
            }

            public final void eszJ2B0a(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-183693883, i10, -1, "com.paytm.android.chat.ui.screen.CollectIntentNote.<anonymous> (ChatScreen.kt:922)");
                }
                IGmZk.bYzRfh(this.njNibPNp, this.vo5p9AUA, sFMiYa, 0);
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

        /* JADX INFO: compiled from: Obfuscated */
        public static final class Gyx10a implements Function2 {
            public final /* synthetic */ Function1 fdmP9GD;
            public final /* synthetic */ boolean gmzPK;
            public final /* synthetic */ com.paytm.android.chat.data.models.messages.HicDZW njNibPNp;
            public final /* synthetic */ com.paytm.android.chat.data.models.messages.W7Cnq5 vo5p9AUA;
            public final /* synthetic */ Function1 vskcqLTQ;
            public final /* synthetic */ Function1 xINpNt2d;
            public final /* synthetic */ String zYD7SXW6;

            public Gyx10a(com.paytm.android.chat.data.models.messages.HicDZW hicDZW, com.paytm.android.chat.data.models.messages.W7Cnq5 w7Cnq5, boolean z10, String str, Function1 function1, Function1 function2, Function1 function3) {
                this.njNibPNp = hicDZW;
                this.vo5p9AUA = w7Cnq5;
                this.gmzPK = z10;
                this.zYD7SXW6 = str;
                this.xINpNt2d = function1;
                this.fdmP9GD = function2;
                this.vskcqLTQ = function3;
            }

            public static final Unit ivfTYNl(Function1 function1) {
                function1.invoke("-1");
                return Unit.INSTANCE;
            }

            public static final Unit zDWsfFRp(Function1 function1, com.paytm.android.chat.data.models.messages.HicDZW hicDZW) {
                function1.invoke(hicDZW);
                return Unit.INSTANCE;
            }

            public final void eLbhX59K(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(644311846, i10, -1, "com.paytm.android.chat.ui.screen.Message.<anonymous> (ChatScreen.kt:1262)");
                }
                com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst aAnYcst = (com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst) this.njNibPNp;
                sFMiYa.rJCQt16(5004770);
                boolean zMTWLV = sFMiYa.mTWLV(aAnYcst);
                final Function1 function1 = this.vskcqLTQ;
                final com.paytm.android.chat.data.models.messages.HicDZW hicDZW = this.njNibPNp;
                Object objSgXstV = sFMiYa.sgXstV();
                if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.Wl27nX2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return IGmZk.Gyx10a.zDWsfFRp(function1, hicDZW);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV);
                }
                Function0 function0 = (Function0) objSgXstV;
                sFMiYa.uYRSwDm();
                com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst aAnYcst2 = (com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst) this.njNibPNp;
                sFMiYa.rJCQt16(5004770);
                boolean zMTWLV2 = sFMiYa.mTWLV(aAnYcst2);
                final Function1 function2 = this.fdmP9GD;
                Object objSgXstV2 = sFMiYa.sgXstV();
                if (zMTWLV2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.screen.Sk4GIh
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return IGmZk.Gyx10a.ivfTYNl(function2);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV2);
                }
                sFMiYa.uYRSwDm();
                com.paytm.android.chat.ui.components.message.JmXmcSi.mTWLV(null, (com.paytm.android.chat.data.models.messages.W7Cnq5.NUIvmoc) this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d, function0, this.fdmP9GD, (Function0) objSgXstV2, sFMiYa, 0, 1);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                eLbhX59K((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class H8UuVVi implements Function2 {
            public final /* synthetic */ Function1 fdmP9GD;
            public final /* synthetic */ Function0 gmzPK;
            public final /* synthetic */ com.paytm.android.chat.data.models.messages.W7Cnq5 njNibPNp;
            public final /* synthetic */ Function3 pz7TsV;
            public final /* synthetic */ String vo5p9AUA;
            public final /* synthetic */ com.paytm.android.chat.data.models.messages.HicDZW vskcqLTQ;
            public final /* synthetic */ Function1 xINpNt2d;
            public final /* synthetic */ boolean zYD7SXW6;

            public H8UuVVi(com.paytm.android.chat.data.models.messages.W7Cnq5 w7Cnq5, String str, Function0 function0, boolean z10, Function1 function1, Function1 function2, com.paytm.android.chat.data.models.messages.HicDZW hicDZW, Function3 function3) {
                this.njNibPNp = w7Cnq5;
                this.vo5p9AUA = str;
                this.gmzPK = function0;
                this.zYD7SXW6 = z10;
                this.xINpNt2d = function1;
                this.fdmP9GD = function2;
                this.vskcqLTQ = hicDZW;
                this.pz7TsV = function3;
            }

            public static final Unit dUI84(com.paytm.android.chat.data.models.messages.W7Cnq5 w7Cnq5, Function3 function3, com.paytm.android.chat.services.HicDZW listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                com.paytm.android.chat.data.models.messages.W7Cnq5.AAnYcst aAnYcst = (com.paytm.android.chat.data.models.messages.W7Cnq5.AAnYcst) w7Cnq5;
                if (aAnYcst.qLLw0g() != null && aAnYcst.uTIfLNK0() != null) {
                    function3.invoke(aAnYcst.qLLw0g(), aAnYcst.uTIfLNK0(), listener);
                }
                return Unit.INSTANCE;
            }

            public static final Unit ivfTYNl(Function1 function1) {
                function1.invoke("-1");
                return Unit.INSTANCE;
            }

            public static final Unit osx7Pl0E(Function1 function1, com.paytm.android.chat.data.models.messages.HicDZW hicDZW) {
                function1.invoke(hicDZW);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                zDWsfFRp((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void zDWsfFRp(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-934872349, i10, -1, "com.paytm.android.chat.ui.screen.Message.<anonymous> (ChatScreen.kt:1396)");
                }
                com.paytm.android.chat.data.models.messages.W7Cnq5.AAnYcst aAnYcst = (com.paytm.android.chat.data.models.messages.W7Cnq5.AAnYcst) this.njNibPNp;
                sFMiYa.rJCQt16(5004770);
                boolean zMTWLV = sFMiYa.mTWLV(aAnYcst);
                final Function1 function1 = this.xINpNt2d;
                Object objSgXstV = sFMiYa.sgXstV();
                if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.MHwrO
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return IGmZk.H8UuVVi.ivfTYNl(function1);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV);
                }
                Function0 function0 = (Function0) objSgXstV;
                sFMiYa.uYRSwDm();
                com.paytm.android.chat.data.models.messages.W7Cnq5.AAnYcst aAnYcst2 = (com.paytm.android.chat.data.models.messages.W7Cnq5.AAnYcst) this.njNibPNp;
                sFMiYa.rJCQt16(5004770);
                boolean zMTWLV2 = sFMiYa.mTWLV(aAnYcst2);
                final Function1 function2 = this.fdmP9GD;
                final com.paytm.android.chat.data.models.messages.HicDZW hicDZW = this.vskcqLTQ;
                Object objSgXstV2 = sFMiYa.sgXstV();
                if (zMTWLV2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.screen.DuA2vx
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return IGmZk.H8UuVVi.osx7Pl0E(function2, hicDZW);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV2);
                }
                Function0 function3 = (Function0) objSgXstV2;
                sFMiYa.uYRSwDm();
                com.paytm.android.chat.data.models.messages.W7Cnq5 w7Cnq5 = this.njNibPNp;
                com.paytm.android.chat.data.models.messages.W7Cnq5.AAnYcst aAnYcst3 = (com.paytm.android.chat.data.models.messages.W7Cnq5.AAnYcst) w7Cnq5;
                sFMiYa.rJCQt16(5004770);
                boolean zMTWLV3 = sFMiYa.mTWLV((com.paytm.android.chat.data.models.messages.W7Cnq5.AAnYcst) w7Cnq5);
                final com.paytm.android.chat.data.models.messages.W7Cnq5 w7Cnq6 = this.njNibPNp;
                final Function3 function4 = this.pz7TsV;
                Object objSgXstV3 = sFMiYa.sgXstV();
                if (zMTWLV3 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV3 = new Function1() { // from class: com.paytm.android.chat.ui.screen.ArqY6z
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return IGmZk.H8UuVVi.dUI84(w7Cnq6, function4, (com.paytm.android.chat.services.HicDZW) obj);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV3);
                }
                sFMiYa.uYRSwDm();
                com.paytm.android.chat.ui.components.message.Bv3FS.dUI84(null, aAnYcst3, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, (Function1) objSgXstV3, function3, function0, sFMiYa, 0, 1);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class HicDZW implements Function2 {
            public final /* synthetic */ Function0 fdmP9GD;
            public final /* synthetic */ boolean gmzPK;
            public final /* synthetic */ com.paytm.android.chat.data.models.messages.W7Cnq5 njNibPNp;
            public final /* synthetic */ String vo5p9AUA;
            public final /* synthetic */ Function0 xINpNt2d;
            public final /* synthetic */ Function0 zYD7SXW6;

            public HicDZW(com.paytm.android.chat.data.models.messages.W7Cnq5 w7Cnq5, String str, boolean z10, Function0 function0, Function0 function1, Function0 function2) {
                this.njNibPNp = w7Cnq5;
                this.vo5p9AUA = str;
                this.gmzPK = z10;
                this.zYD7SXW6 = function0;
                this.xINpNt2d = function1;
                this.fdmP9GD = function2;
            }

            public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-2112741403, i10, -1, "com.paytm.android.chat.ui.screen.Message.<anonymous> (ChatScreen.kt:1481)");
                }
                com.paytm.android.chat.ui.components.message.BgOcqi.osx7Pl0E(androidx.compose.ui.JQAVH.eszJ2B0a, (com.paytm.android.chat.data.models.messages.W7Cnq5.LNd998w) this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD, sFMiYa, 6);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class I1KGSb0S extends SuspendLambda implements Function2 {
            final /* synthetic */ androidx.compose.animation.core.MY3jR $offsetX;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public I1KGSb0S(androidx.compose.animation.core.MY3jR mY3jR, Continuation<? super I1KGSb0S> continuation) {
                super(2, continuation);
                this.$offsetX = mY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new I1KGSb0S(this.$offsetX, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    androidx.compose.animation.core.MY3jR mY3jR = this.$offsetX;
                    Float fBoxFloat = Boxing.boxFloat(0.0f);
                    androidx.compose.animation.core.HicDZW hicDZWDalcauvV = IGmZk.dalcauvV();
                    this.label = 1;
                    if (androidx.compose.animation.core.MY3jR.osx7Pl0E(mY3jR, fBoxFloat, hicDZWDalcauvV, null, null, this, 12, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((I1KGSb0S) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class IMpOqqn extends SuspendLambda implements Function2 {
            final /* synthetic */ String $messageIdToScroll;
            final /* synthetic */ androidx.compose.runtime.FjjWA4N $positionProvider$delegate;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public IMpOqqn(String str, androidx.compose.runtime.FjjWA4N fjjWA4N, Continuation<? super IMpOqqn> continuation) {
                super(2, continuation);
                this.$messageIdToScroll = str;
                this.$positionProvider$delegate = fjjWA4N;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new IMpOqqn(this.$messageIdToScroll, this.$positionProvider$delegate, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (!Intrinsics.areEqual(this.$messageIdToScroll, "-1")) {
                        this.label = 1;
                        if (kotlinx.coroutines.VX4rr.aXYSYCVY(150L, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                IGmZk.o8XBpFs(this.$positionProvider$delegate).invoke(this.$messageIdToScroll);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((IMpOqqn) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class ItX6BnZf extends SuspendLambda implements Function2 {
            final /* synthetic */ androidx.paging.compose.AAnYcst $lazyPagingItems;
            final /* synthetic */ Function1<List<com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst>, Unit> $onMessagesFetched;
            int label;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ Function1<List<com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst>, Unit> $onMessagesFetched;
                /* synthetic */ Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public MY3jR(Function1<? super List<com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst>, Unit> function1, Continuation<? super MY3jR> continuation) {
                    super(2, continuation);
                    this.$onMessagesFetched = function1;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    MY3jR mY3jR = new MY3jR(this.$onMessagesFetched, continuation);
                    mY3jR.L$0 = obj;
                    return mY3jR;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(androidx.paging.XR9Xco xR9Xco, Continuation<? super Unit> continuation) {
                    return ((MY3jR) create(xR9Xco, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    androidx.paging.XR9Xco xR9Xco = (androidx.paging.XR9Xco) this.L$0;
                    Function1<List<com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst>, Unit> function1 = this.$onMessagesFetched;
                    List listIvfTYNl = xR9Xco.ivfTYNl();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : listIvfTYNl) {
                        if (obj2 instanceof com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst) {
                            arrayList.add(obj2);
                        }
                    }
                    function1.invoke(arrayList);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public ItX6BnZf(androidx.paging.compose.AAnYcst aAnYcst, Function1<? super List<com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst>, Unit> function1, Continuation<? super ItX6BnZf> continuation) {
                super(2, continuation);
                this.$lazyPagingItems = aAnYcst;
                this.$onMessagesFetched = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new ItX6BnZf(this.$lazyPagingItems, this.$onMessagesFetched, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    final androidx.paging.compose.AAnYcst aAnYcst = this.$lazyPagingItems;
                    kotlinx.coroutines.flow.HicDZW hicDZWSgXstV = kotlinx.coroutines.flow.Lx1jI.sgXstV(kotlinx.coroutines.flow.Lx1jI.rrOpSI(kotlinx.coroutines.flow.Lx1jI.rJCQt16(androidx.compose.runtime.SvaBAkIt.rtsRj(new Function0() { // from class: com.paytm.android.chat.ui.screen.ANdw3bYe
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return aAnYcst.oZ7qYn();
                        }
                    })), new MY3jR(this.$onMessagesFetched, null)), kotlinx.coroutines.Q5YIo.eszJ2B0a());
                    this.label = 1;
                    if (kotlinx.coroutines.flow.Lx1jI.zPJpxWz(hicDZWSgXstV, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((ItX6BnZf) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class JQAVH implements Function2 {
            public final /* synthetic */ Function0 fdmP9GD;
            public final /* synthetic */ boolean gmzPK;
            public final /* synthetic */ com.paytm.android.chat.data.models.messages.W7Cnq5 njNibPNp;
            public final /* synthetic */ boolean vo5p9AUA;
            public final /* synthetic */ Function2 vskcqLTQ;
            public final /* synthetic */ Function1 xINpNt2d;
            public final /* synthetic */ Function4 zYD7SXW6;

            public JQAVH(com.paytm.android.chat.data.models.messages.W7Cnq5 w7Cnq5, boolean z10, boolean z11, Function4 function4, Function1 function1, Function0 function0, Function2 function2) {
                this.njNibPNp = w7Cnq5;
                this.vo5p9AUA = z10;
                this.gmzPK = z11;
                this.zYD7SXW6 = function4;
                this.xINpNt2d = function1;
                this.fdmP9GD = function0;
                this.vskcqLTQ = function2;
            }

            public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-495310209, i10, -1, "com.paytm.android.chat.ui.screen.Message.<anonymous> (ChatScreen.kt:1500)");
                }
                IGmZk.lfkSI((com.paytm.android.chat.data.models.messages.W7Cnq5.Lx1jI) this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD, this.vskcqLTQ, sFMiYa, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class Jg4Z0Io9 implements Function2 {
            public final /* synthetic */ Function1 gmzPK;
            public final /* synthetic */ com.paytm.android.chat.data.models.messages.W7Cnq5 njNibPNp;
            public final /* synthetic */ boolean vo5p9AUA;

            public Jg4Z0Io9(com.paytm.android.chat.data.models.messages.W7Cnq5 w7Cnq5, boolean z10, Function1 function1) {
                this.njNibPNp = w7Cnq5;
                this.vo5p9AUA = z10;
                this.gmzPK = function1;
            }

            public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(242996705, i10, -1, "com.paytm.android.chat.ui.screen.Message.<anonymous> (ChatScreen.kt:1366)");
                }
                com.paytm.android.chat.ui.components.message.OhhnIqrf.zDWsfFRp(androidx.compose.ui.JQAVH.eszJ2B0a, (com.paytm.android.chat.data.models.messages.W7Cnq5.HicDZW) this.njNibPNp, this.vo5p9AUA, this.gmzPK, sFMiYa, 6, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class JmXmcSi implements Function2 {
            public final /* synthetic */ Function2 gmzPK;
            public final /* synthetic */ com.paytm.android.chat.data.models.messages.W7Cnq5 njNibPNp;
            public final /* synthetic */ boolean vo5p9AUA;

            public JmXmcSi(com.paytm.android.chat.data.models.messages.W7Cnq5 w7Cnq5, boolean z10, Function2 function2) {
                this.njNibPNp = w7Cnq5;
                this.vo5p9AUA = z10;
                this.gmzPK = function2;
            }

            public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(831931232, i10, -1, "com.paytm.android.chat.ui.screen.Message.<anonymous> (ChatScreen.kt:1356)");
                }
                com.paytm.android.chat.ui.components.message.VX4rr.eLbhX59K(null, (com.paytm.android.chat.data.models.messages.W7Cnq5.N1vNRFSd) this.njNibPNp, this.vo5p9AUA, this.gmzPK, sFMiYa, 0, 1);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w extends SuspendLambda implements Function2 {
            final /* synthetic */ androidx.compose.runtime.FjjWA4N $snackBarDelegate$delegate;
            final /* synthetic */ com.paytm.android.chat.viewmodels.AAnYcst.MY3jR $snackBarEvent;
            final /* synthetic */ androidx.compose.material.HUwff $snackState;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ String $message;
                final /* synthetic */ androidx.compose.runtime.FjjWA4N $snackBarDelegate$delegate;
                final /* synthetic */ com.paytm.android.chat.viewmodels.AAnYcst.MY3jR $snackBarEvent;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public MY3jR(com.paytm.android.chat.viewmodels.AAnYcst.MY3jR mY3jR, String str, androidx.compose.runtime.FjjWA4N fjjWA4N, Continuation<? super MY3jR> continuation) {
                    super(2, continuation);
                    this.$snackBarEvent = mY3jR;
                    this.$message = str;
                    this.$snackBarDelegate$delegate = fjjWA4N;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new MY3jR(this.$snackBarEvent, this.$message, this.$snackBarDelegate$delegate, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        com.paytm.android.chat.ui.utils.JQAVH jqavhRxiMtKDl = IGmZk.rxiMtKDl(this.$snackBarDelegate$delegate);
                        com.paytm.android.chat.utils.UjGBKKw ujGBKKwAXYSYCVY = this.$snackBarEvent.aXYSYCVY();
                        String str = this.$message;
                        androidx.compose.material.OhhnIqrf ohhnIqrf = androidx.compose.material.OhhnIqrf.Indefinite;
                        this.label = 1;
                        if (com.paytm.android.chat.ui.utils.JQAVH.zDWsfFRp(jqavhRxiMtKDl, ujGBKKwAXYSYCVY, str, null, ohhnIqrf, this, 4, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LNd998w(com.paytm.android.chat.viewmodels.AAnYcst.MY3jR mY3jR, androidx.compose.material.HUwff hUwff, androidx.compose.runtime.FjjWA4N fjjWA4N, Continuation<? super LNd998w> continuation) {
                super(2, continuation);
                this.$snackBarEvent = mY3jR;
                this.$snackState = hUwff;
                this.$snackBarDelegate$delegate = fjjWA4N;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                LNd998w lNd998w = new LNd998w(this.$snackBarEvent, this.$snackState, this.$snackBarDelegate$delegate, continuation);
                lNd998w.L$0 = obj;
                return lNd998w;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                kotlinx.coroutines.IDClkQ0 iDClkQ0;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
                    String strEszJ2B0a = this.$snackBarEvent.eszJ2B0a();
                    if (strEszJ2B0a.length() > 0) {
                        androidx.compose.material.FjjWA4N fjjWA4NAXYSYCVY = this.$snackState.aXYSYCVY();
                        if (fjjWA4NAXYSYCVY != null) {
                            fjjWA4NAXYSYCVY.dismiss();
                        }
                        kotlinx.coroutines.IDClkQ0 iDClkQ0ZDWsfFRp = kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new MY3jR(this.$snackBarEvent, strEszJ2B0a, this.$snackBarDelegate$delegate, null), 3, null);
                        this.L$0 = iDClkQ0ZDWsfFRp;
                        this.label = 1;
                        if (kotlinx.coroutines.VX4rr.aXYSYCVY(p497q7.SFMiYa.ANIM_VIEWPAGER_DELAY, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        iDClkQ0 = iDClkQ0ZDWsfFRp;
                    }
                    return Unit.INSTANCE;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                iDClkQ0 = (kotlinx.coroutines.IDClkQ0) this.L$0;
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LksRT6 implements Function2 {
            public final /* synthetic */ Function1 fdmP9GD;
            public final /* synthetic */ String gmzPK;
            public final /* synthetic */ com.paytm.android.chat.data.models.messages.W7Cnq5 njNibPNp;
            public final /* synthetic */ boolean vo5p9AUA;
            public final /* synthetic */ Function0 xINpNt2d;
            public final /* synthetic */ Function0 zYD7SXW6;

            public LksRT6(com.paytm.android.chat.data.models.messages.W7Cnq5 w7Cnq5, boolean z10, String str, Function0 function0, Function0 function1, Function1 function2) {
                this.njNibPNp = w7Cnq5;
                this.vo5p9AUA = z10;
                this.gmzPK = str;
                this.zYD7SXW6 = function0;
                this.xINpNt2d = function1;
                this.fdmP9GD = function2;
            }

            public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1523806876, i10, -1, "com.paytm.android.chat.ui.screen.Message.<anonymous> (ChatScreen.kt:1432)");
                }
                if (!((com.paytm.android.chat.data.models.messages.W7Cnq5.RFQ3AA8) this.njNibPNp).qLLw0g().isEmpty()) {
                    com.paytm.android.chat.ui.components.message.RNKsLmd.zPJpxWz(androidx.compose.ui.JQAVH.eszJ2B0a, (com.paytm.android.chat.data.models.messages.W7Cnq5.RFQ3AA8) this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD, sFMiYa, 6);
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class Lx1jI implements Function2 {
            public final /* synthetic */ Function0 fdmP9GD;
            public final /* synthetic */ String gmzPK;
            public final /* synthetic */ com.paytm.android.chat.data.models.messages.W7Cnq5 njNibPNp;
            public final /* synthetic */ boolean vo5p9AUA;
            public final /* synthetic */ Function0 vskcqLTQ;
            public final /* synthetic */ Function0 xINpNt2d;
            public final /* synthetic */ Function0 zYD7SXW6;

            public Lx1jI(com.paytm.android.chat.data.models.messages.W7Cnq5 w7Cnq5, boolean z10, String str, Function0 function0, Function0 function1, Function0 function2, Function0 function3) {
                this.njNibPNp = w7Cnq5;
                this.vo5p9AUA = z10;
                this.gmzPK = str;
                this.zYD7SXW6 = function0;
                this.xINpNt2d = function1;
                this.fdmP9GD = function2;
                this.vskcqLTQ = function3;
            }

            public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1084244736, i10, -1, "com.paytm.android.chat.ui.screen.Message.<anonymous> (ChatScreen.kt:1532)");
                }
                androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                com.paytm.android.chat.data.models.messages.W7Cnq5 w7Cnq5 = this.njNibPNp;
                com.paytm.android.chat.ui.components.message.ArqY6z.mK94T(mY3jR, (com.paytm.android.chat.data.models.messages.W7Cnq5.U080F) w7Cnq5, this.vo5p9AUA, ((com.paytm.android.chat.data.models.messages.W7Cnq5.U080F) w7Cnq5).eLbhX59K(), ((com.paytm.android.chat.data.models.messages.W7Cnq5.U080F) this.njNibPNp).mTWLV(), ((com.paytm.android.chat.data.models.messages.W7Cnq5.U080F) this.njNibPNp).rJCQt16(), ((com.paytm.android.chat.data.models.messages.W7Cnq5.U080F) this.njNibPNp).uTIfLNK0(), ((com.paytm.android.chat.data.models.messages.W7Cnq5.U080F) this.njNibPNp).yxejkub(), this.gmzPK, this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD, this.vskcqLTQ, sFMiYa, 6, 0, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function2 {
            public final /* synthetic */ Function1 fdmP9GD;
            public final /* synthetic */ androidx.compose.ui.platform.KPH7ZX6 gmzPK;
            public final /* synthetic */ Y2.W7Cnq5 njNibPNp;
            public final /* synthetic */ Function0 vo5p9AUA;
            public final /* synthetic */ Function1 xINpNt2d;
            public final /* synthetic */ Function0 zYD7SXW6;

            public MY3jR(Y2.W7Cnq5 w7Cnq5, Function0 function0, androidx.compose.ui.platform.KPH7ZX6 kph7zx6, Function0 function1, Function1 function2, Function1 function3) {
                this.njNibPNp = w7Cnq5;
                this.vo5p9AUA = function0;
                this.gmzPK = kph7zx6;
                this.zYD7SXW6 = function1;
                this.xINpNt2d = function2;
                this.fdmP9GD = function3;
            }

            public static final Unit dUI84(androidx.compose.ui.platform.KPH7ZX6 kph7zx6, Function1 function1, View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                if (kph7zx6 != null) {
                    kph7zx6.hide();
                }
                function1.invoke(view);
                return Unit.INSTANCE;
            }

            public static final Unit ivfTYNl(androidx.compose.ui.platform.KPH7ZX6 kph7zx6, Function0 function0) {
                if (kph7zx6 != null) {
                    kph7zx6.hide();
                }
                function0.invoke();
                return Unit.INSTANCE;
            }

            public static final Unit osx7Pl0E(Function1 function1, androidx.compose.ui.layout.Jg4Z0Io9 it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                function1.invoke(it2);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                zDWsfFRp((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void zDWsfFRp(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-623881154, i10, -1, "com.paytm.android.chat.ui.screen.ChatContent.<anonymous>.<anonymous> (ChatScreen.kt:534)");
                }
                androidx.compose.ui.JQAVH jqavhETQUrp = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYa, 0), null, 2, null), null, false, 3, null);
                Y2.W7Cnq5 w7Cnq5 = this.njNibPNp;
                Function0 function0 = this.vo5p9AUA;
                final androidx.compose.ui.platform.KPH7ZX6 kph7zx6 = this.gmzPK;
                final Function0 function1 = this.zYD7SXW6;
                final Function1 function2 = this.xINpNt2d;
                final Function1 function3 = this.fdmP9GD;
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhETQUrp);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
                Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
                if (sFMiYa.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa.rjljd6i();
                if (sFMiYa.eImdmIyv()) {
                    sFMiYa.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYa.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
                Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                String strETQUrp = w7Cnq5.eTQUrp();
                if (strETQUrp == null) {
                    strETQUrp = "";
                }
                int iNyeBEo = w7Cnq5.nyeBEo();
                String strYeAakhkZ = p497q7.Lx1jI.yeAakhkZ(w7Cnq5.eTQUrp());
                Intrinsics.checkNotNullExpressionValue(strYeAakhkZ, "getNameInitials(...)");
                String strWtGiK9b = w7Cnq5.wtGiK9b();
                String strRJCQt16 = w7Cnq5.rJCQt16();
                boolean zMK94T = w7Cnq5.mK94T();
                boolean zJdF33N = w7Cnq5.jdF33N();
                boolean zC1pvtY = w7Cnq5.c1pvtY();
                boolean zSMxPLer = w7Cnq5.sMxPLer();
                boolean zOyaOvpOs = w7Cnq5.oyaOvpOs();
                sFMiYa.rJCQt16(1849434622);
                Object objSgXstV = sFMiYa.sgXstV();
                androidx.compose.runtime.SFMiYa.MY3jR mY3jR2 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                String str = strETQUrp;
                if (objSgXstV == mY3jR2.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.IvVqPzQ
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return IGmZk.MY3jR.ivfTYNl(kph7zx6, function1);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV);
                }
                Function0 function4 = (Function0) objSgXstV;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(1849434622);
                Object objSgXstV2 = sFMiYa.sgXstV();
                if (objSgXstV2 == mY3jR2.eszJ2B0a()) {
                    objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.screen.IDClkQ0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return IGmZk.MY3jR.osx7Pl0E(function2, (androidx.compose.ui.layout.Jg4Z0Io9) obj);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV2);
                }
                Function1 function5 = (Function1) objSgXstV2;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(1849434622);
                Object objSgXstV3 = sFMiYa.sgXstV();
                if (objSgXstV3 == mY3jR2.eszJ2B0a()) {
                    objSgXstV3 = new Function1() { // from class: com.paytm.android.chat.ui.screen.PI2oT3rO
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return IGmZk.MY3jR.dUI84(kph7zx6, function3, (View) obj);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV3);
                }
                sFMiYa.uYRSwDm();
                EqoNERY.zPJpxWz(str, iNyeBEo, strYeAakhkZ, strWtGiK9b, strRJCQt16, zMK94T, zSMxPLer, zJdF33N, zC1pvtY, zOyaOvpOs, function0, function4, function5, (Function1) objSgXstV3, sFMiYa, 0, 3504);
                sFMiYa.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class N1vNRFSd extends SuspendLambda implements Function2 {
            final /* synthetic */ androidx.compose.runtime.QwG7ExJ $event$delegate;
            final /* synthetic */ androidx.compose.runtime.FjjWA4N $scrollEvent$delegate;
            final /* synthetic */ androidx.compose.runtime.FjjWA4N $snackBarEvent$delegate;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public N1vNRFSd(androidx.compose.runtime.QwG7ExJ qwG7ExJ, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.runtime.FjjWA4N fjjWA4N2, Continuation<? super N1vNRFSd> continuation) {
                super(2, continuation);
                this.$event$delegate = qwG7ExJ;
                this.$snackBarEvent$delegate = fjjWA4N;
                this.$scrollEvent$delegate = fjjWA4N2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new N1vNRFSd(this.$event$delegate, this.$snackBarEvent$delegate, this.$scrollEvent$delegate, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                com.paytm.android.chat.viewmodels.AAnYcst aAnYcstXtDvlagA = IGmZk.xtDvlagA(this.$event$delegate);
                if (aAnYcstXtDvlagA instanceof com.paytm.android.chat.viewmodels.AAnYcst.MY3jR) {
                    androidx.compose.runtime.FjjWA4N fjjWA4N = this.$snackBarEvent$delegate;
                    com.paytm.android.chat.viewmodels.AAnYcst aAnYcstXtDvlagA2 = IGmZk.xtDvlagA(this.$event$delegate);
                    Intrinsics.checkNotNull(aAnYcstXtDvlagA2, "null cannot be cast to non-null type com.paytm.android.chat.viewmodels.ChatScreenEvent.ChatSnackBarEvent");
                    IGmZk.jAMNa31d(fjjWA4N, (com.paytm.android.chat.viewmodels.AAnYcst.MY3jR) aAnYcstXtDvlagA2);
                } else if (aAnYcstXtDvlagA instanceof com.paytm.android.chat.viewmodels.AAnYcst.RFQ3AA8) {
                    androidx.compose.runtime.FjjWA4N fjjWA4N2 = this.$scrollEvent$delegate;
                    com.paytm.android.chat.viewmodels.AAnYcst aAnYcstXtDvlagA3 = IGmZk.xtDvlagA(this.$event$delegate);
                    Intrinsics.checkNotNull(aAnYcstXtDvlagA3, "null cannot be cast to non-null type com.paytm.android.chat.viewmodels.ChatScreenEvent.ScrollEvent");
                    IGmZk.mdZSo(fjjWA4N2, (com.paytm.android.chat.viewmodels.AAnYcst.RFQ3AA8) aAnYcstXtDvlagA3);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class NUIvmoc implements Function2 {
            public final /* synthetic */ Function1 gmzPK;
            public final /* synthetic */ com.paytm.android.chat.data.models.messages.W7Cnq5 njNibPNp;
            public final /* synthetic */ boolean vo5p9AUA;

            public NUIvmoc(com.paytm.android.chat.data.models.messages.W7Cnq5 w7Cnq5, boolean z10, Function1 function1) {
                this.njNibPNp = w7Cnq5;
                this.vo5p9AUA = z10;
                this.gmzPK = function1;
            }

            public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1696232483, i10, -1, "com.paytm.android.chat.ui.screen.Message.<anonymous> (ChatScreen.kt:1286)");
                }
                com.paytm.android.chat.ui.components.message.N1vNRFSd.ivfTYNl((com.paytm.android.chat.data.models.messages.W7Cnq5.MY3jR) this.njNibPNp, this.vo5p9AUA, this.gmzPK, sFMiYa, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class O5Z56VT6 implements Function2 {
            public final /* synthetic */ Function1 gmzPK;
            public final /* synthetic */ com.paytm.android.chat.data.models.messages.W7Cnq5 njNibPNp;
            public final /* synthetic */ boolean vo5p9AUA;

            public O5Z56VT6(com.paytm.android.chat.data.models.messages.W7Cnq5 w7Cnq5, boolean z10, Function1 function1) {
                this.njNibPNp = w7Cnq5;
                this.vo5p9AUA = z10;
                this.gmzPK = function1;
            }

            public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(2009800286, i10, -1, "com.paytm.android.chat.ui.screen.Message.<anonymous> (ChatScreen.kt:1296)");
                }
                com.paytm.android.chat.ui.components.message.IDClkQ0.osx7Pl0E(null, (com.paytm.android.chat.data.models.messages.W7Cnq5.JQAVH) this.njNibPNp, this.vo5p9AUA, this.gmzPK, sFMiYa, 0, 1);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class PGzD6265 extends SuspendLambda implements Function2 {
            final /* synthetic */ androidx.compose.ui.platform.KPH7ZX6 $keyboardController;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ androidx.compose.ui.platform.KPH7ZX6 $keyboardController;
                private /* synthetic */ Object L$0;
                int label;

                /* JADX INFO: renamed from: com.paytm.android.chat.ui.screen.IGmZk$PGzD6265$MY3jR$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C1006MY3jR extends RestrictedSuspendLambda implements Function2 {
                    final /* synthetic */ androidx.compose.ui.platform.KPH7ZX6 $keyboardController;
                    private /* synthetic */ Object L$0;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C1006MY3jR(androidx.compose.ui.platform.KPH7ZX6 kph7zx6, Continuation<? super C1006MY3jR> continuation) {
                        super(2, continuation);
                        this.$keyboardController = kph7zx6;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C1006MY3jR c1006MY3jR = new C1006MY3jR(this.$keyboardController, continuation);
                        c1006MY3jR.L$0 = obj;
                        return c1006MY3jR;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(androidx.compose.ui.input.pointer.AAnYcst aAnYcst, Continuation<? super Unit> continuation) {
                        return ((C1006MY3jR) create(aAnYcst, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        C1006MY3jR c1006MY3jR;
                        androidx.compose.ui.platform.KPH7ZX6 kph7zx6;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i10 = this.label;
                        if (i10 == 0) {
                            ResultKt.throwOnFailure(obj);
                            androidx.compose.ui.input.pointer.AAnYcst aAnYcst = (androidx.compose.ui.input.pointer.AAnYcst) this.L$0;
                            this.label = 1;
                            c1006MY3jR = this;
                            obj = androidx.compose.foundation.gestures.YcaGN.ivfTYNl(aAnYcst, false, null, c1006MY3jR, 2, null);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            c1006MY3jR = this;
                        }
                        if (!((androidx.compose.ui.input.pointer.IMpOqqn) obj).mTWLV() && (kph7zx6 = c1006MY3jR.$keyboardController) != null) {
                            kph7zx6.hide();
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public MY3jR(androidx.compose.ui.platform.KPH7ZX6 kph7zx6, Continuation<? super MY3jR> continuation) {
                    super(2, continuation);
                    this.$keyboardController = kph7zx6;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    MY3jR mY3jR = new MY3jR(this.$keyboardController, continuation);
                    mY3jR.L$0 = obj;
                    return mY3jR;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd, Continuation<? super Unit> continuation) {
                    return ((MY3jR) create(rNKsLmd, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd = (androidx.compose.ui.input.pointer.RNKsLmd) this.L$0;
                        C1006MY3jR c1006MY3jR = new C1006MY3jR(this.$keyboardController, null);
                        this.label = 1;
                        if (rNKsLmd.jQ1un5PA(c1006MY3jR, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PGzD6265(androidx.compose.ui.platform.KPH7ZX6 kph7zx6, Continuation<? super PGzD6265> continuation) {
                super(2, continuation);
                this.$keyboardController = kph7zx6;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                PGzD6265 pGzD6265 = new PGzD6265(this.$keyboardController, continuation);
                pGzD6265.L$0 = obj;
                return pGzD6265;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd, Continuation<? super Unit> continuation) {
                return ((PGzD6265) create(rNKsLmd, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd = (androidx.compose.ui.input.pointer.RNKsLmd) this.L$0;
                    MY3jR mY3jR = new MY3jR(this.$keyboardController, null);
                    this.label = 1;
                    if (androidx.compose.foundation.gestures.LksRT6.ivfTYNl(rNKsLmd, mY3jR, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class QChIE25g extends SuspendLambda implements Function2 {
            final /* synthetic */ Function0<Unit> $animationComplete;
            final /* synthetic */ androidx.compose.runtime.FjjWA4N $isAnimationCompleted$delegate;
            final /* synthetic */ androidx.compose.animation.core.MY3jR $offsetY;
            final /* synthetic */ boolean $showAnim;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public QChIE25g(boolean z10, androidx.compose.animation.core.MY3jR mY3jR, Function0<Unit> function0, androidx.compose.runtime.FjjWA4N fjjWA4N, Continuation<? super QChIE25g> continuation) {
                super(2, continuation);
                this.$showAnim = z10;
                this.$offsetY = mY3jR;
                this.$animationComplete = function0;
                this.$isAnimationCompleted$delegate = fjjWA4N;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new QChIE25g(this.$showAnim, this.$offsetY, this.$animationComplete, this.$isAnimationCompleted$delegate, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                QChIE25g qChIE25g;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (this.$showAnim) {
                        androidx.compose.animation.core.MY3jR mY3jR = this.$offsetY;
                        Float fBoxFloat = Boxing.boxFloat(0.0f);
                        androidx.compose.animation.core.AjKBk ajKBkUYRSwDm = androidx.compose.animation.core.JQAVH.uYRSwDm(500, 100, null, 4, null);
                        this.label = 1;
                        qChIE25g = this;
                        if (androidx.compose.animation.core.MY3jR.osx7Pl0E(mY3jR, fBoxFloat, ajKBkUYRSwDm, null, null, qChIE25g, 12, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                qChIE25g = this;
                qChIE25g.$animationComplete.invoke();
                IGmZk.yFlnvGrD(qChIE25g.$isAnimationCompleted$delegate, true);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((QChIE25g) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class Qq2TyU2J extends SuspendLambda implements Function2 {
            final /* synthetic */ int $position;
            final /* synthetic */ androidx.compose.foundation.lazy.PGzD6265 $scrollState;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Qq2TyU2J(androidx.compose.foundation.lazy.PGzD6265 pGzD6265, int i10, Continuation<? super Qq2TyU2J> continuation) {
                super(2, continuation);
                this.$scrollState = pGzD6265;
                this.$position = i10;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new Qq2TyU2J(this.$scrollState, this.$position, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    androidx.compose.foundation.lazy.PGzD6265 pGzD6265 = this.$scrollState;
                    int i11 = this.$position;
                    this.label = 1;
                    if (androidx.compose.foundation.lazy.PGzD6265.uTIfLNK0(pGzD6265, i11, 0, this, 2, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((Qq2TyU2J) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
            final /* synthetic */ androidx.compose.runtime.FjjWA4N $dormantUserNote$delegate;
            final /* synthetic */ androidx.compose.runtime.FjjWA4N $goToBusinessAcNote$delegate;
            final /* synthetic */ androidx.compose.runtime.FjjWA4N $isBlocked$delegate;
            final /* synthetic */ androidx.compose.runtime.FjjWA4N $isDeactivated$delegate;
            final /* synthetic */ androidx.compose.runtime.FjjWA4N $showOnBoarding$delegate;
            final /* synthetic */ Y2.W7Cnq5 $state;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RFQ3AA8(Y2.W7Cnq5 w7Cnq5, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.runtime.FjjWA4N fjjWA4N2, androidx.compose.runtime.FjjWA4N fjjWA4N3, androidx.compose.runtime.FjjWA4N fjjWA4N4, androidx.compose.runtime.FjjWA4N fjjWA4N5, Continuation<? super RFQ3AA8> continuation) {
                super(2, continuation);
                this.$state = w7Cnq5;
                this.$isDeactivated$delegate = fjjWA4N;
                this.$showOnBoarding$delegate = fjjWA4N2;
                this.$isBlocked$delegate = fjjWA4N3;
                this.$goToBusinessAcNote$delegate = fjjWA4N4;
                this.$dormantUserNote$delegate = fjjWA4N5;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new RFQ3AA8(this.$state, this.$isDeactivated$delegate, this.$showOnBoarding$delegate, this.$isBlocked$delegate, this.$goToBusinessAcNote$delegate, this.$dormantUserNote$delegate, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                IGmZk.oZuW0(this.$isDeactivated$delegate, this.$state.ceTXybVl());
                IGmZk.pwNLHN6(this.$showOnBoarding$delegate, this.$state.n84TFkA9());
                IGmZk.xAepMXB(this.$isBlocked$delegate, this.$state.egsKh());
                IGmZk.sxIF4R1(this.$goToBusinessAcNote$delegate, this.$state.zPJpxWz());
                IGmZk.elpzZmY(this.$dormantUserNote$delegate, this.$state.rjljd6i());
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RNKsLmd implements Function3 {
            public final /* synthetic */ Function2 njNibPNp;

            public RNKsLmd(Function2 function2) {
                this.njNibPNp = function2;
            }

            public final void eszJ2B0a(androidx.compose.foundation.layout.CPitRVD SwipeToReply, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                Intrinsics.checkNotNullParameter(SwipeToReply, "$this$SwipeToReply");
                if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-2011193680, i10, -1, "com.paytm.android.chat.ui.screen.SwipeableMessage.<anonymous> (ChatScreen.kt:1879)");
                }
                this.njNibPNp.invoke(sFMiYa, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                eszJ2B0a((androidx.compose.foundation.layout.CPitRVD) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RkdvoZ extends SuspendLambda implements Function2 {
            final /* synthetic */ Function1<Boolean, Unit> $onShowJumpToBottom;
            final /* synthetic */ androidx.compose.runtime.QwG7ExJ $showJumpToBottom$delegate;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public RkdvoZ(Function1<? super Boolean, Unit> function1, androidx.compose.runtime.QwG7ExJ qwG7ExJ, Continuation<? super RkdvoZ> continuation) {
                super(2, continuation);
                this.$onShowJumpToBottom = function1;
                this.$showJumpToBottom$delegate = qwG7ExJ;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new RkdvoZ(this.$onShowJumpToBottom, this.$showJumpToBottom$delegate, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$onShowJumpToBottom.invoke(Boxing.boxBoolean(IGmZk.mnnFu(this.$showJumpToBottom$delegate)));
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((RkdvoZ) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class SFMiYa implements Function2 {
            public final /* synthetic */ String gmzPK;
            public final /* synthetic */ com.paytm.android.chat.data.models.messages.W7Cnq5 njNibPNp;
            public final /* synthetic */ boolean vo5p9AUA;
            public final /* synthetic */ Function0 xINpNt2d;
            public final /* synthetic */ Function0 zYD7SXW6;

            public SFMiYa(com.paytm.android.chat.data.models.messages.W7Cnq5 w7Cnq5, boolean z10, String str, Function0 function0, Function0 function1) {
                this.njNibPNp = w7Cnq5;
                this.vo5p9AUA = z10;
                this.gmzPK = str;
                this.zYD7SXW6 = function0;
                this.xINpNt2d = function1;
            }

            public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1443918979, i10, -1, "com.paytm.android.chat.ui.screen.Message.<anonymous> (ChatScreen.kt:1625)");
                }
                androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                com.paytm.android.chat.data.models.messages.W7Cnq5 w7Cnq5 = this.njNibPNp;
                com.paytm.android.chat.ui.components.message.ArqY6z.rtsRj(mY3jR, (com.paytm.android.chat.data.models.messages.W7Cnq5.SFMiYa) w7Cnq5, this.vo5p9AUA, ((com.paytm.android.chat.data.models.messages.W7Cnq5.SFMiYa) w7Cnq5).uTIfLNK0(), this.gmzPK, this.zYD7SXW6, this.xINpNt2d, sFMiYa, 6, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class U080F implements Function2 {
            public final /* synthetic */ Function0 dNE3s;
            public final /* synthetic */ Function3 fdmP9GD;
            public final /* synthetic */ String gmzPK;
            public final /* synthetic */ com.paytm.android.chat.data.models.messages.W7Cnq5 njNibPNp;
            public final /* synthetic */ Function4 pz7TsV;
            public final /* synthetic */ boolean vo5p9AUA;
            public final /* synthetic */ Function4 vskcqLTQ;
            public final /* synthetic */ Function4 xINpNt2d;
            public final /* synthetic */ Function3 zYD7SXW6;

            public U080F(com.paytm.android.chat.data.models.messages.W7Cnq5 w7Cnq5, boolean z10, String str, Function3 function3, Function4 function4, Function3 function5, Function4 function6, Function4 function7, Function0 function0) {
                this.njNibPNp = w7Cnq5;
                this.vo5p9AUA = z10;
                this.gmzPK = str;
                this.zYD7SXW6 = function3;
                this.xINpNt2d = function4;
                this.fdmP9GD = function5;
                this.vskcqLTQ = function6;
                this.pz7TsV = function7;
                this.dNE3s = function0;
            }

            public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(854984452, i10, -1, "com.paytm.android.chat.ui.screen.Message.<anonymous> (ChatScreen.kt:1644)");
                }
                com.paytm.android.chat.ui.components.message.LoLNhIF.n84TFkA9(null, (com.paytm.android.chat.data.models.messages.W7Cnq5.O5Z56VT6) this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD, this.vskcqLTQ, this.pz7TsV, this.dNE3s, sFMiYa, 0, 1);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class UjGBKKw extends SuspendLambda implements Function2 {
            final /* synthetic */ androidx.compose.animation.core.MY3jR $offsetX;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UjGBKKw(androidx.compose.animation.core.MY3jR mY3jR, Continuation<? super UjGBKKw> continuation) {
                super(2, continuation);
                this.$offsetX = mY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new UjGBKKw(this.$offsetX, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    androidx.compose.animation.core.MY3jR mY3jR = this.$offsetX;
                    Float fBoxFloat = Boxing.boxFloat(0.0f);
                    androidx.compose.animation.core.HicDZW hicDZWDalcauvV = IGmZk.dalcauvV();
                    this.label = 1;
                    if (androidx.compose.animation.core.MY3jR.osx7Pl0E(mY3jR, fBoxFloat, hicDZWDalcauvV, null, null, this, 12, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((UjGBKKw) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class UvR31Td implements androidx.compose.runtime.UvR31Td {
            public final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener aXYSYCVY;
            public final /* synthetic */ View eszJ2B0a;

            public UvR31Td(View view, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
                this.eszJ2B0a = view;
                this.aXYSYCVY = onGlobalLayoutListener;
            }

            @Override // androidx.compose.runtime.UvR31Td
            public void dispose() {
                this.eszJ2B0a.getViewTreeObserver().removeOnGlobalLayoutListener(this.aXYSYCVY);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class VI3TfJlk implements Function2 {
            public final /* synthetic */ Function4 fdmP9GD;
            public final /* synthetic */ String gmzPK;
            public final /* synthetic */ com.paytm.android.chat.data.models.messages.W7Cnq5 njNibPNp;
            public final /* synthetic */ Function0 pz7TsV;
            public final /* synthetic */ boolean vo5p9AUA;
            public final /* synthetic */ Function4 vskcqLTQ;
            public final /* synthetic */ Function3 xINpNt2d;
            public final /* synthetic */ Function1 zYD7SXW6;

            public VI3TfJlk(com.paytm.android.chat.data.models.messages.W7Cnq5 w7Cnq5, boolean z10, String str, Function1 function1, Function3 function3, Function4 function4, Function4 function5, Function0 function0) {
                this.njNibPNp = w7Cnq5;
                this.vo5p9AUA = z10;
                this.gmzPK = str;
                this.zYD7SXW6 = function1;
                this.xINpNt2d = function3;
                this.fdmP9GD = function4;
                this.vskcqLTQ = function5;
                this.pz7TsV = function0;
            }

            public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(266049925, i10, -1, "com.paytm.android.chat.ui.screen.Message.<anonymous> (ChatScreen.kt:1665)");
                }
                com.paytm.android.chat.ui.components.message.FjpcyPCD.uTIfLNK0(null, (com.paytm.android.chat.data.models.messages.W7Cnq5.AXWzg4r) this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD, this.vskcqLTQ, this.pz7TsV, sFMiYa, 0, 1);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class VVpVRy implements Function2 {
            public final /* synthetic */ boolean gmzPK;
            public final /* synthetic */ com.paytm.android.chat.data.models.messages.W7Cnq5 njNibPNp;
            public final /* synthetic */ String vo5p9AUA;
            public final /* synthetic */ Function0 xINpNt2d;
            public final /* synthetic */ Function0 zYD7SXW6;

            public VVpVRy(com.paytm.android.chat.data.models.messages.W7Cnq5 w7Cnq5, String str, boolean z10, Function0 function0, Function0 function1) {
                this.njNibPNp = w7Cnq5;
                this.vo5p9AUA = str;
                this.gmzPK = z10;
                this.zYD7SXW6 = function0;
                this.xINpNt2d = function1;
            }

            public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(2032853506, i10, -1, "com.paytm.android.chat.ui.screen.Message.<anonymous> (ChatScreen.kt:1602)");
                }
                androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                com.paytm.android.chat.data.models.messages.W7Cnq5 w7Cnq5 = this.njNibPNp;
                com.paytm.android.chat.ui.components.message.ArqY6z.d3penA(mY3jR, (com.paytm.android.chat.data.models.messages.W7Cnq5.VI3TfJlk) w7Cnq5, this.vo5p9AUA, this.gmzPK, ((com.paytm.android.chat.data.models.messages.W7Cnq5.VI3TfJlk) w7Cnq5).qLLw0g(), this.zYD7SXW6, this.xINpNt2d, sFMiYa, 6, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class W7Cnq5 extends SuspendLambda implements Function2 {
            final /* synthetic */ Function3<Boolean, Boolean, ComposeList<MenuItem>, Unit> $onStatusBarColorChange;
            final /* synthetic */ androidx.compose.runtime.QwG7ExJ $state$delegate;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public W7Cnq5(Function3<? super Boolean, ? super Boolean, ? super ComposeList<MenuItem>, Unit> function3, androidx.compose.runtime.QwG7ExJ qwG7ExJ, Continuation<? super W7Cnq5> continuation) {
                super(2, continuation);
                this.$onStatusBarColorChange = function3;
                this.$state$delegate = qwG7ExJ;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new W7Cnq5(this.$onStatusBarColorChange, this.$state$delegate, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$onStatusBarColorChange.invoke(Boxing.boxBoolean(IGmZk.fJF5ikJ(this.$state$delegate).sMxPLer()), Boxing.boxBoolean(IGmZk.fJF5ikJ(this.$state$delegate).egsKh()), IGmZk.fJF5ikJ(this.$state$delegate).zDWsfFRp());
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class XR9Xco implements Function2 {
            public final /* synthetic */ Function1 dNE3s;
            public final /* synthetic */ Function1 fdmP9GD;
            public final /* synthetic */ boolean gmzPK;
            public final /* synthetic */ com.paytm.android.chat.data.models.messages.W7Cnq5 njNibPNp;
            public final /* synthetic */ Function1 pz7TsV;
            public final /* synthetic */ boolean vo5p9AUA;
            public final /* synthetic */ Function1 vskcqLTQ;
            public final /* synthetic */ Function1 xINpNt2d;
            public final /* synthetic */ String zYD7SXW6;

            public XR9Xco(com.paytm.android.chat.data.models.messages.W7Cnq5 w7Cnq5, boolean z10, boolean z11, String str, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function1 function5) {
                this.njNibPNp = w7Cnq5;
                this.vo5p9AUA = z10;
                this.gmzPK = z11;
                this.zYD7SXW6 = str;
                this.xINpNt2d = function1;
                this.fdmP9GD = function2;
                this.vskcqLTQ = function3;
                this.pz7TsV = function4;
                this.dNE3s = function5;
            }

            public static final Unit eLbhX59K(Function1 function1, com.paytm.android.chat.data.models.messages.W7Cnq5 w7Cnq5) {
                function1.invoke(((com.paytm.android.chat.data.models.messages.W7Cnq5.Bv3FS) w7Cnq5).rJCQt16());
                return Unit.INSTANCE;
            }

            public final void aXYSYCVY(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-345937822, i10, -1, "com.paytm.android.chat.ui.screen.Message.<anonymous> (ChatScreen.kt:1377)");
                }
                com.paytm.android.chat.data.models.messages.W7Cnq5.Bv3FS bv3FS = (com.paytm.android.chat.data.models.messages.W7Cnq5.Bv3FS) this.njNibPNp;
                sFMiYa.rJCQt16(5004770);
                boolean zMTWLV = sFMiYa.mTWLV(bv3FS);
                final Function1 function1 = this.dNE3s;
                final com.paytm.android.chat.data.models.messages.W7Cnq5 w7Cnq5 = this.njNibPNp;
                Object objSgXstV = sFMiYa.sgXstV();
                if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.Xad7syi
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return IGmZk.XR9Xco.eLbhX59K(function1, w7Cnq5);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV);
                }
                sFMiYa.uYRSwDm();
                com.paytm.android.chat.data.models.messages.W7Cnq5.Bv3FS bv3FS2 = (com.paytm.android.chat.data.models.messages.W7Cnq5.Bv3FS) this.njNibPNp;
                IGmZk.xh7Miikf(this.vo5p9AUA, bv3FS2, this.gmzPK, this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD, this.vskcqLTQ, this.pz7TsV, (Function0) objSgXstV, sFMiYa, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                aXYSYCVY((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class XbU7b extends SuspendLambda implements Function4 {
            final /* synthetic */ VPCChat $vm;
            /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public XbU7b(VPCChat vPCChat, Continuation<? super XbU7b> continuation) {
                super(4, continuation);
                this.$vm = vPCChat;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    MTSDKPostPaymentResponse mTSDKPostPaymentResponse = (MTSDKPostPaymentResponse) this.L$0;
                    CtaType ctaType = (CtaType) this.L$1;
                    String mChannelUrl = this.$vm.getMChannelUrl();
                    if (mChannelUrl != null) {
                        TxNotifyData txNotifyDataZDWsfFRp = TxNotifyData.INSTANCE.zDWsfFRp(mChannelUrl, mTSDKPostPaymentResponse, ctaType);
                        VPCChat vPCChat = this.$vm;
                        this.L$0 = null;
                        this.label = 1;
                        if (vPCChat.fhDfH(txNotifyDataZDWsfFRp, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    ((Result) obj).getValue();
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(MTSDKPostPaymentResponse mTSDKPostPaymentResponse, CollectRequestType collectRequestType, CtaType ctaType, Continuation<? super Unit> continuation) {
                XbU7b xbU7b = new XbU7b(this.$vm, continuation);
                xbU7b.L$0 = mTSDKPostPaymentResponse;
                xbU7b.L$1 = ctaType;
                return xbU7b.invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class ZKBAd extends SuspendLambda implements Function2 {
            final /* synthetic */ androidx.paging.compose.AAnYcst $lazyPagingItems;
            final /* synthetic */ Function2<String, Boolean, Unit> $onHeaderDateChanged;
            final /* synthetic */ androidx.compose.foundation.lazy.PGzD6265 $scrollState;
            final /* synthetic */ Function0<Unit> $stopMessageVisibilityTrace;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ androidx.paging.compose.AAnYcst $lazyPagingItems;
                final /* synthetic */ Function2<String, Boolean, Unit> $onHeaderDateChanged;
                final /* synthetic */ androidx.compose.foundation.lazy.PGzD6265 $scrollState;
                private /* synthetic */ Object L$0;
                int label;

                /* JADX INFO: compiled from: Obfuscated */
                public static final class AAnYcst implements kotlinx.coroutines.flow.HicDZW {
                    public final /* synthetic */ androidx.paging.compose.AAnYcst gmzPK;
                    public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;
                    public final /* synthetic */ kotlinx.coroutines.QLaNltKD vo5p9AUA;

                    /* JADX INFO: renamed from: com.paytm.android.chat.ui.screen.IGmZk$ZKBAd$MY3jR$AAnYcst$MY3jR, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: Obfuscated */
                    public static final class C1007MY3jR implements kotlinx.coroutines.flow.JQAVH {
                        public final /* synthetic */ androidx.paging.compose.AAnYcst gmzPK;
                        public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;
                        public final /* synthetic */ kotlinx.coroutines.QLaNltKD vo5p9AUA;

                        /* JADX INFO: renamed from: com.paytm.android.chat.ui.screen.IGmZk$ZKBAd$MY3jR$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
                        public static final class C1008MY3jR extends ContinuationImpl {
                            Object L$0;
                            int label;
                            /* synthetic */ Object result;

                            public C1008MY3jR(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return C1007MY3jR.this.emit(null, this);
                            }
                        }

                        public C1007MY3jR(kotlinx.coroutines.flow.JQAVH jqavh, kotlinx.coroutines.QLaNltKD qLaNltKD, androidx.paging.compose.AAnYcst aAnYcst) {
                            this.njNibPNp = jqavh;
                            this.vo5p9AUA = qLaNltKD;
                            this.gmzPK = aAnYcst;
                        }

                        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                        @Override // kotlinx.coroutines.flow.JQAVH
                        public final Object emit(Object obj, Continuation continuation) {
                            C1008MY3jR c1008MY3jR;
                            Object objM429constructorimpl;
                            com.paytm.android.chat.data.models.messages.W7Cnq5 w7Cnq5ZDWsfFRp;
                            String strOZ7qYn;
                            if (continuation instanceof C1008MY3jR) {
                                c1008MY3jR = (C1008MY3jR) continuation;
                                int i10 = c1008MY3jR.label;
                                if ((i10 & Integer.MIN_VALUE) != 0) {
                                    c1008MY3jR.label = i10 - Integer.MIN_VALUE;
                                } else {
                                    c1008MY3jR = new C1008MY3jR(continuation);
                                }
                            } else {
                                c1008MY3jR = new C1008MY3jR(continuation);
                            }
                            Object obj2 = c1008MY3jR.result;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i11 = c1008MY3jR.label;
                            if (i11 == 0) {
                                ResultKt.throwOnFailure(obj2);
                                kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                                Pair pair = (Pair) obj;
                                int iIntValue = ((Number) pair.component1()).intValue();
                                boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
                                try {
                                    Result.Companion companion = Result.INSTANCE;
                                    objM429constructorimpl = Result.m429constructorimpl((com.paytm.android.chat.data.models.messages.HicDZW) this.gmzPK.zPJpxWz(iIntValue));
                                } catch (Throwable th2) {
                                    Result.Companion companion2 = Result.INSTANCE;
                                    objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
                                }
                                String strEszJ2B0a = null;
                                if (Result.m435isFailureimpl(objM429constructorimpl)) {
                                    objM429constructorimpl = null;
                                }
                                com.paytm.android.chat.data.models.messages.HicDZW hicDZW = (com.paytm.android.chat.data.models.messages.HicDZW) objM429constructorimpl;
                                com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst aAnYcst = hicDZW instanceof com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst ? (com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst) hicDZW : null;
                                if (aAnYcst == null || (w7Cnq5ZDWsfFRp = aAnYcst.zDWsfFRp()) == null || (strOZ7qYn = w7Cnq5ZDWsfFRp.oZ7qYn()) == null) {
                                    com.paytm.android.chat.data.models.messages.HicDZW.MY3jR mY3jR = hicDZW instanceof com.paytm.android.chat.data.models.messages.HicDZW.MY3jR ? (com.paytm.android.chat.data.models.messages.HicDZW.MY3jR) hicDZW : null;
                                    if (mY3jR != null) {
                                        strEszJ2B0a = mY3jR.eszJ2B0a();
                                    }
                                } else {
                                    strEszJ2B0a = strOZ7qYn;
                                }
                                Pair pair2 = new Pair(strEszJ2B0a, Boxing.boxBoolean(zBooleanValue));
                                c1008MY3jR.label = 1;
                                if (jqavh.emit(pair2, c1008MY3jR) == coroutine_suspended) {
                                    return coroutine_suspended;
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

                    public AAnYcst(kotlinx.coroutines.flow.HicDZW hicDZW, kotlinx.coroutines.QLaNltKD qLaNltKD, androidx.paging.compose.AAnYcst aAnYcst) {
                        this.njNibPNp = hicDZW;
                        this.vo5p9AUA = qLaNltKD;
                        this.gmzPK = aAnYcst;
                    }

                    @Override // kotlinx.coroutines.flow.HicDZW
                    public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
                        Object objCollect = this.njNibPNp.collect(new C1007MY3jR(jqavh, this.vo5p9AUA, this.gmzPK), continuation);
                        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.paytm.android.chat.ui.screen.IGmZk$ZKBAd$MY3jR$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C1009MY3jR implements kotlinx.coroutines.flow.JQAVH {
                    public final /* synthetic */ Function2 njNibPNp;

                    public C1009MY3jR(Function2 function2) {
                        this.njNibPNp = function2;
                    }

                    @Override // kotlinx.coroutines.flow.JQAVH
                    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(Pair pair, Continuation continuation) {
                        String str = (String) pair.component1();
                        boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
                        if (str != null && !StringsKt.isBlank(str)) {
                            this.njNibPNp.invoke(str, Boxing.boxBoolean(zBooleanValue));
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public MY3jR(androidx.compose.foundation.lazy.PGzD6265 pGzD6265, androidx.paging.compose.AAnYcst aAnYcst, Function2<? super String, ? super Boolean, Unit> function2, Continuation<? super MY3jR> continuation) {
                    super(2, continuation);
                    this.$scrollState = pGzD6265;
                    this.$lazyPagingItems = aAnYcst;
                    this.$onHeaderDateChanged = function2;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Pair invokeSuspend$lambda$0(androidx.compose.foundation.lazy.PGzD6265 pGzD6265) {
                    return new Pair(Integer.valueOf(CollectionsKt.getLastIndex(pGzD6265.c1pvtY().rjljd6i()) + pGzD6265.rtsRj()), Boolean.valueOf(pGzD6265.eszJ2B0a()));
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    MY3jR mY3jR = new MY3jR(this.$scrollState, this.$lazyPagingItems, this.$onHeaderDateChanged, continuation);
                    mY3jR.L$0 = obj;
                    return mY3jR;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
                        final androidx.compose.foundation.lazy.PGzD6265 pGzD6265 = this.$scrollState;
                        kotlinx.coroutines.flow.HicDZW hicDZWRJCQt16 = kotlinx.coroutines.flow.Lx1jI.rJCQt16(kotlinx.coroutines.flow.Lx1jI.sgXstV(new AAnYcst(androidx.compose.runtime.SvaBAkIt.rtsRj(new Function0() { // from class: com.paytm.android.chat.ui.screen.SiyNFU
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return IGmZk.ZKBAd.MY3jR.invokeSuspend$lambda$0(pGzD6265);
                            }
                        }), qLaNltKD, this.$lazyPagingItems), kotlinx.coroutines.Q5YIo.eszJ2B0a()));
                        C1009MY3jR c1009MY3jR = new C1009MY3jR(this.$onHeaderDateChanged);
                        this.label = 1;
                        if (hicDZWRJCQt16.collect(c1009MY3jR, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public ZKBAd(Function0<Unit> function0, androidx.compose.foundation.lazy.PGzD6265 pGzD6265, androidx.paging.compose.AAnYcst aAnYcst, Function2<? super String, ? super Boolean, Unit> function2, Continuation<? super ZKBAd> continuation) {
                super(2, continuation);
                this.$stopMessageVisibilityTrace = function0;
                this.$scrollState = pGzD6265;
                this.$lazyPagingItems = aAnYcst;
                this.$onHeaderDateChanged = function2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                ZKBAd zKBAd = new ZKBAd(this.$stopMessageVisibilityTrace, this.$scrollState, this.$lazyPagingItems, this.$onHeaderDateChanged, continuation);
                zKBAd.L$0 = obj;
                return zKBAd;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.Lx1jI.zDWsfFRp((kotlinx.coroutines.QLaNltKD) this.L$0, null, null, new MY3jR(this.$scrollState, this.$lazyPagingItems, this.$onHeaderDateChanged, null), 3, null);
                this.$stopMessageVisibilityTrace.invoke();
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((ZKBAd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public static final Object aJzbOa5L(com.paytm.android.chat.data.models.messages.HicDZW it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            return it2.aXYSYCVY();
        }

        public static final Unit aaT6EaG(Function1 function1) {
            function1.invoke("-1");
            return Unit.INSTANCE;
        }

        public static final boolean ahxwvx7(androidx.compose.foundation.lazy.PGzD6265 pGzD6265) {
            return pGzD6265.rtsRj() > 3;
        }

        public static final boolean bJd1xA(androidx.compose.runtime.FjjWA4N fjjWA4N) {
            return ((Boolean) fjjWA4N.getValue()).booleanValue();
        }

        public static final void bYzRfh(final androidx.compose.ui.JQAVH jqavh, String str, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
            int i11;
            androidx.compose.runtime.SFMiYa sFMiYa2;
            final String str2;
            androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-77380958);
            if ((i10 & 6) == 0) {
                i11 = i10 | (sFMiYaMK94T.mTWLV(jqavh) ? 4 : 2);
            } else {
                i11 = i10;
            }
            if ((i10 & 48) == 0) {
                i11 |= sFMiYaMK94T.mTWLV(str) ? 32 : 16;
            }
            int i12 = i11;
            if ((i12 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
                sFMiYaMK94T.qLLw0g();
                str2 = str;
                sFMiYa2 = sFMiYaMK94T;
            } else {
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-77380958, i12, -1, "com.paytm.android.chat.ui.screen.ChatNoteText (ChatScreen.kt:900)");
                }
                sFMiYa2 = sFMiYaMK94T;
                str2 = str;
                androidx.compose.material.HTDmd.aXYSYCVY(str2, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(jqavh, AppUtilKt.rtsRj(Kc.AAnYcst.backgroundOffset2Medium, sFMiYaMK94T, 0), null, 2, null), 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(16), fxz8mb.GU39Hcg.qLLw0g(8)), "mlp-chat-note"), AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), sFMiYa2, (i12 >> 3) & 14, 0, 65528);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
            androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.EY5bX
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return IGmZk.fDw2PHn(jqavh, str2, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        public static final Unit bbHLTg0(Function1 function1) {
            function1.invoke("-1");
            return Unit.INSTANCE;
        }

        public static final Unit bx8pGa(androidx.compose.animation.core.CWlPQz9u.AAnYcst keyframes) {
            Intrinsics.checkNotNullParameter(keyframes, "$this$keyframes");
            keyframes.zDWsfFRp(800);
            androidx.compose.animation.core.ItX6BnZf itX6BnZfELbhX59K = androidx.compose.animation.core.ZKBAd.eLbhX59K();
            for (int i10 = 1; i10 < 9; i10++) {
                int i11 = i10 % 3;
                keyframes.dUI84(keyframes.osx7Pl0E(Float.valueOf(i11 != 0 ? i11 != 1 ? 0.0f : -4.0f : 4.0f), (keyframes.aXYSYCVY() / 10) * i10), itX6BnZfELbhX59K);
            }
            return Unit.INSTANCE;
        }

        public static final Unit cS1hSU(Function0 function0) {
            function0.invoke();
            return Unit.INSTANCE;
        }

        public static final Unit cSLNcU(boolean z10, com.paytm.android.chat.data.models.messages.W7Cnq5.Bv3FS bv3FS, boolean z11, String str, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function0 function0, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
            xh7Miikf(z10, bv3FS, z11, str, function1, function2, function3, function4, function0, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
            return Unit.INSTANCE;
        }

        public static final Unit cSo0B() {
            return Unit.INSTANCE;
        }

        public static final void dPwO8aR(final androidx.compose.ui.JQAVH jqavh, final Y2.U080F u080f, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
            int i11;
            androidx.compose.runtime.SFMiYa sFMiYa2;
            androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-550279951);
            if ((i10 & 6) == 0) {
                i11 = (sFMiYaMK94T.mTWLV(jqavh) ? 4 : 2) | i10;
            } else {
                i11 = i10;
            }
            if ((i10 & 48) == 0) {
                i11 |= sFMiYaMK94T.mTWLV(u080f) ? 32 : 16;
            }
            if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
                sFMiYaMK94T.qLLw0g();
                sFMiYa2 = sFMiYaMK94T;
            } else {
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-550279951, i11, -1, "com.paytm.android.chat.ui.screen.showMaxHistoryCard (ChatScreen.kt:1172)");
                }
                float f10 = 8;
                androidx.compose.ui.JQAVH jqavhZPJpxWz = androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(5), 0.0f, 2, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(2), 0.0f, fxz8mb.GU39Hcg.qLLw0g(6), 5, null), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(com.paytm.android.chat.Gyx10a.backgroundOffset2Medium, sFMiYaMK94T, 0), sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10))), fxz8mb.GU39Hcg.qLLw0g(f10));
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false);
                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZPJpxWz);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
                Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
                Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
                int iEszJ2B0a2 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a();
                sFMiYaMK94T.rJCQt16(-1816242236);
                androidx.compose.ui.text.LNd998w.MY3jR mY3jR2 = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                int iMTWLV = mY3jR2.mTWLV(androidx.compose.ui.text.EY5bX.aXYSYCVY(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj().fIz14cTt(), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(com.paytm.android.chat.Gyx10a.textNeutralStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0), fxz8mb.XR9Xco.rjljd6i(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65532, null));
                try {
                    mY3jR2.zPJpxWz(u080f.aXYSYCVY());
                    Unit unit = Unit.INSTANCE;
                    mY3jR2.uTIfLNK0(iMTWLV);
                    Y2.U080F.MY3jR mY3jREszJ2B0a = u080f.eszJ2B0a();
                    sFMiYaMK94T.rJCQt16(-1816229199);
                    if (mY3jREszJ2B0a != null) {
                        int iMTWLV2 = mY3jR2.mTWLV(androidx.compose.ui.text.EY5bX.aXYSYCVY(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).bsO5Vo().fIz14cTt(), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(com.paytm.android.chat.Gyx10a.textPrimaryStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0), fxz8mb.XR9Xco.rjljd6i(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65532, null));
                        try {
                            mY3jR2.zPJpxWz(" ");
                            mY3jR2.zPJpxWz(mY3jREszJ2B0a.aXYSYCVY());
                            mY3jR2.uTIfLNK0(iMTWLV2);
                        } catch (Throwable th2) {
                            mY3jR2.uTIfLNK0(iMTWLV2);
                            throw th2;
                        }
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYa2 = sFMiYaMK94T;
                    androidx.compose.ui.text.LNd998w lNd998wRJCQt16 = mY3jR2.rJCQt16();
                    sFMiYa2.uYRSwDm();
                    androidx.compose.material.HTDmd.eLbhX59K(lNd998wRJCQt16, jqavhOZ7qYn, 0L, 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(iEszJ2B0a2), 0L, 0, false, 0, 0, null, null, null, sFMiYa2, 48, 0, 261628);
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                } catch (Throwable th3) {
                    mY3jR2.uTIfLNK0(iMTWLV);
                    throw th3;
                }
            }
            androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.AjKBk
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return IGmZk.f65E22u(jqavh, u080f, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        public static final Unit dQccS3(Function1 function1) {
            function1.invoke("-1");
            return Unit.INSTANCE;
        }

        public static final Unit dSqtT(Context context) {
            p497q7.Lx1jI.sjlceay(context);
            return Unit.INSTANCE;
        }

        public static final androidx.compose.animation.core.HicDZW dalcauvV() {
            return eszJ2B0a;
        }

        public static final void e0iijGfH(final VPCChat vm2, final Function1 onDownloadClick, final Function3 onFileClick, final Function0 onPauseBtnClick, final Function3 onPlayBtnClick, final Function1 onContactClick, final Function1 onPayClick, final Function1 onSplitClick, final Function1 onSplitCardClick, final Function0 onProfileIconClick, final Function3 onStatusBarColorChange, final Function0 onToolbarClick, final Function2 onMenuItemClick, final Function1 onInviteBtnClick, final Function4 onUpiReqCancelled, final Function0 onReminderButtonClicked, final Function1 onReminderButtonGloballyPositioned, final Function1 onMoreOptionsClicked, final Function2 deepLinkHandlerForGenericMessage, final Function1 onAdminMessageClick, final Function0 onSplitBottomCtaClick, final Function0 onScanClick, final Function0 stopMessageVisibilityTrace, final Function1 fireDeepLink, final Function1 onPayDetailClick, final Function1 onShareSplit, final Function1 onGoToBusinessAccClick, final Function1 onDormantUserNoteClick, final Function1 onNonSilentAdminCTAClick, final Function1 onAddToContact, final Function2 onFailureCardInlineCTAClick, final Function4 onRetryClick, final Function1 openSplitRenameBottomSheet, final Function0 onEBDCtaClick, final Function0 onSelfTransferClick, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11, final int i12, final int i13) {
            int i14;
            int i15;
            final Function4 function4;
            int i16;
            final Function1 function1;
            final Function1 function2;
            int i17;
            androidx.compose.runtime.SFMiYa sFMiYa2;
            Intrinsics.checkNotNullParameter(vm2, "vm");
            Intrinsics.checkNotNullParameter(onDownloadClick, "onDownloadClick");
            Intrinsics.checkNotNullParameter(onFileClick, "onFileClick");
            Intrinsics.checkNotNullParameter(onPauseBtnClick, "onPauseBtnClick");
            Intrinsics.checkNotNullParameter(onPlayBtnClick, "onPlayBtnClick");
            Intrinsics.checkNotNullParameter(onContactClick, "onContactClick");
            Intrinsics.checkNotNullParameter(onPayClick, "onPayClick");
            Intrinsics.checkNotNullParameter(onSplitClick, "onSplitClick");
            Intrinsics.checkNotNullParameter(onSplitCardClick, "onSplitCardClick");
            Intrinsics.checkNotNullParameter(onProfileIconClick, "onProfileIconClick");
            Intrinsics.checkNotNullParameter(onStatusBarColorChange, "onStatusBarColorChange");
            Intrinsics.checkNotNullParameter(onToolbarClick, "onToolbarClick");
            Intrinsics.checkNotNullParameter(onMenuItemClick, "onMenuItemClick");
            Intrinsics.checkNotNullParameter(onInviteBtnClick, "onInviteBtnClick");
            Intrinsics.checkNotNullParameter(onUpiReqCancelled, "onUpiReqCancelled");
            Intrinsics.checkNotNullParameter(onReminderButtonClicked, "onReminderButtonClicked");
            Intrinsics.checkNotNullParameter(onReminderButtonGloballyPositioned, "onReminderButtonGloballyPositioned");
            Intrinsics.checkNotNullParameter(onMoreOptionsClicked, "onMoreOptionsClicked");
            Intrinsics.checkNotNullParameter(deepLinkHandlerForGenericMessage, "deepLinkHandlerForGenericMessage");
            Intrinsics.checkNotNullParameter(onAdminMessageClick, "onAdminMessageClick");
            Intrinsics.checkNotNullParameter(onSplitBottomCtaClick, "onSplitBottomCtaClick");
            Intrinsics.checkNotNullParameter(onScanClick, "onScanClick");
            Intrinsics.checkNotNullParameter(stopMessageVisibilityTrace, "stopMessageVisibilityTrace");
            Intrinsics.checkNotNullParameter(fireDeepLink, "fireDeepLink");
            Intrinsics.checkNotNullParameter(onPayDetailClick, "onPayDetailClick");
            Intrinsics.checkNotNullParameter(onShareSplit, "onShareSplit");
            Intrinsics.checkNotNullParameter(onGoToBusinessAccClick, "onGoToBusinessAccClick");
            Intrinsics.checkNotNullParameter(onDormantUserNoteClick, "onDormantUserNoteClick");
            Intrinsics.checkNotNullParameter(onNonSilentAdminCTAClick, "onNonSilentAdminCTAClick");
            Intrinsics.checkNotNullParameter(onAddToContact, "onAddToContact");
            Intrinsics.checkNotNullParameter(onFailureCardInlineCTAClick, "onFailureCardInlineCTAClick");
            Intrinsics.checkNotNullParameter(onRetryClick, "onRetryClick");
            Intrinsics.checkNotNullParameter(openSplitRenameBottomSheet, "openSplitRenameBottomSheet");
            Intrinsics.checkNotNullParameter(onEBDCtaClick, "onEBDCtaClick");
            Intrinsics.checkNotNullParameter(onSelfTransferClick, "onSelfTransferClick");
            androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1131868934);
            if ((i10 & 6) == 0) {
                i14 = i10 | (sFMiYaMK94T.aNB31q(vm2) ? 4 : 2);
            } else {
                i14 = i10;
            }
            if ((i10 & 48) == 0) {
                i14 |= sFMiYaMK94T.aNB31q(onDownloadClick) ? 32 : 16;
            }
            if ((i10 & 384) == 0) {
                i14 |= sFMiYaMK94T.aNB31q(onFileClick) ? 256 : 128;
            }
            int i18 = i10 & 3072;
            int i19 = RedirectTrail.MAX_SERIALIZED_LEN;
            if (i18 == 0) {
                i14 |= sFMiYaMK94T.aNB31q(onPauseBtnClick) ? 2048 : 1024;
            }
            if ((i10 & 24576) == 0) {
                i14 |= sFMiYaMK94T.aNB31q(onPlayBtnClick) ? 16384 : 8192;
            }
            if ((i10 & 196608) == 0) {
                i14 |= sFMiYaMK94T.aNB31q(onContactClick) ? 131072 : 65536;
            }
            if ((i10 & 1572864) == 0) {
                i14 |= sFMiYaMK94T.aNB31q(onPayClick) ? 1048576 : 524288;
            }
            if ((i10 & 12582912) == 0) {
                i14 |= sFMiYaMK94T.aNB31q(onSplitClick) ? 8388608 : 4194304;
            }
            if ((i10 & 100663296) == 0) {
                i14 |= sFMiYaMK94T.aNB31q(onSplitCardClick) ? 67108864 : 33554432;
            }
            if ((i10 & 805306368) == 0) {
                i14 |= sFMiYaMK94T.aNB31q(onProfileIconClick) ? 536870912 : 268435456;
            }
            int i20 = i14;
            if ((i11 & 6) == 0) {
                i15 = i11 | (sFMiYaMK94T.aNB31q(onStatusBarColorChange) ? 4 : 2);
            } else {
                i15 = i11;
            }
            if ((i11 & 48) == 0) {
                i15 |= sFMiYaMK94T.aNB31q(onToolbarClick) ? 32 : 16;
            }
            if ((i11 & 384) == 0) {
                i15 |= sFMiYaMK94T.aNB31q(onMenuItemClick) ? 256 : 128;
            }
            if ((i11 & 3072) == 0) {
                i15 |= sFMiYaMK94T.aNB31q(onInviteBtnClick) ? 2048 : 1024;
            }
            if ((i11 & 24576) == 0) {
                function4 = onUpiReqCancelled;
                i15 |= sFMiYaMK94T.aNB31q(function4) ? 16384 : 8192;
            } else {
                function4 = onUpiReqCancelled;
            }
            if ((i11 & 196608) == 0) {
                i15 |= sFMiYaMK94T.aNB31q(onReminderButtonClicked) ? 131072 : 65536;
            }
            if ((i11 & 1572864) == 0) {
                i15 |= sFMiYaMK94T.aNB31q(onReminderButtonGloballyPositioned) ? 1048576 : 524288;
            }
            if ((i11 & 12582912) == 0) {
                i15 |= sFMiYaMK94T.aNB31q(onMoreOptionsClicked) ? 8388608 : 4194304;
            }
            if ((i11 & 100663296) == 0) {
                i15 |= sFMiYaMK94T.aNB31q(deepLinkHandlerForGenericMessage) ? 67108864 : 33554432;
            }
            if ((i11 & 805306368) == 0) {
                i15 |= sFMiYaMK94T.aNB31q(onAdminMessageClick) ? 536870912 : 268435456;
            }
            int i21 = i15;
            if ((i12 & 6) == 0) {
                i16 = i12 | (sFMiYaMK94T.aNB31q(onSplitBottomCtaClick) ? 4 : 2);
            } else {
                i16 = i12;
            }
            if ((i12 & 48) == 0) {
                i16 |= sFMiYaMK94T.aNB31q(onScanClick) ? 32 : 16;
            }
            if ((i12 & 384) == 0) {
                i16 |= sFMiYaMK94T.aNB31q(stopMessageVisibilityTrace) ? 256 : 128;
            }
            if ((i12 & 3072) == 0) {
                function1 = fireDeepLink;
                i16 |= sFMiYaMK94T.aNB31q(function1) ? 2048 : 1024;
            } else {
                function1 = fireDeepLink;
            }
            if ((i12 & 24576) == 0) {
                function2 = onPayDetailClick;
                i16 |= sFMiYaMK94T.aNB31q(function2) ? 16384 : 8192;
            } else {
                function2 = onPayDetailClick;
            }
            if ((i12 & 196608) == 0) {
                i16 |= sFMiYaMK94T.aNB31q(onShareSplit) ? 131072 : 65536;
            }
            if ((i12 & 1572864) == 0) {
                i16 |= sFMiYaMK94T.aNB31q(onGoToBusinessAccClick) ? 1048576 : 524288;
            }
            if ((i12 & 12582912) == 0) {
                i16 |= sFMiYaMK94T.aNB31q(onDormantUserNoteClick) ? 8388608 : 4194304;
            }
            if ((i12 & 100663296) == 0) {
                i16 |= sFMiYaMK94T.aNB31q(onNonSilentAdminCTAClick) ? 67108864 : 33554432;
            }
            if ((i12 & 805306368) == 0) {
                i16 |= sFMiYaMK94T.aNB31q(onAddToContact) ? 536870912 : 268435456;
            }
            int i22 = i16;
            if ((i13 & 6) == 0) {
                i17 = i13 | (sFMiYaMK94T.aNB31q(onFailureCardInlineCTAClick) ? 4 : 2);
            } else {
                i17 = i13;
            }
            if ((i13 & 48) == 0) {
                i17 |= sFMiYaMK94T.aNB31q(onRetryClick) ? 32 : 16;
            }
            if ((i13 & 384) == 0) {
                i17 |= sFMiYaMK94T.aNB31q(openSplitRenameBottomSheet) ? 256 : 128;
            }
            if ((i13 & 3072) == 0) {
                if (sFMiYaMK94T.aNB31q(onEBDCtaClick)) {
                    i19 = 2048;
                }
                i17 |= i19;
            }
            if ((i13 & 24576) == 0) {
                i17 |= sFMiYaMK94T.aNB31q(onSelfTransferClick) ? 16384 : 8192;
            }
            int i23 = i17;
            if ((i20 & 306783379) == 306783378 && (306783379 & i21) == 306783378 && (i22 & 306783379) == 306783378 && (i23 & 9363) == 9362 && sFMiYaMK94T.aXYSYCVY()) {
                sFMiYaMK94T.qLLw0g();
                sFMiYa2 = sFMiYaMK94T;
            } else {
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1131868934, i20, i21, "com.paytm.android.chat.ui.screen.ChatScreen (ChatScreen.kt:212)");
                }
                androidx.compose.runtime.QwG7ExJ qwG7ExJAXYSYCVY = androidx.compose.runtime.SvaBAkIt.aXYSYCVY(vm2.getState(), null, sFMiYaMK94T, 0, 1);
                androidx.compose.material.VaiTyLF vaiTyLFDUI84 = androidx.compose.material.FtRxP0tp.dUI84(null, null, sFMiYaMK94T, 0, 3);
                final Context context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                androidx.compose.runtime.QwG7ExJ qwG7ExJEszJ2B0a = androidx.compose.runtime.SvaBAkIt.eszJ2B0a(vm2.getNet.one97.storefront.utils.GAUtil.EVENT java.lang.String(), com.paytm.android.chat.viewmodels.AAnYcst.C1047AAnYcst.eszJ2B0a, null, sFMiYaMK94T, 48, 2);
                sFMiYaMK94T.rJCQt16(1849434622);
                Object objSgXstV = sFMiYaMK94T.sgXstV();
                androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(new com.paytm.android.chat.viewmodels.AAnYcst.MY3jR(null, null, 3, null), null, 2, null);
                    sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl);
                    objSgXstV = fjjWA4NIvfTYNl;
                }
                androidx.compose.runtime.FjjWA4N fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1849434622);
                Object objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(new com.paytm.android.chat.viewmodels.AAnYcst.RFQ3AA8(false, false, 3, null), null, 2, null);
                    sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl2);
                    objSgXstV2 = fjjWA4NIvfTYNl2;
                }
                androidx.compose.runtime.FjjWA4N fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                com.paytm.android.chat.viewmodels.AAnYcst aAnYcstXtDvlagA = xtDvlagA(qwG7ExJEszJ2B0a);
                sFMiYaMK94T.rJCQt16(-1746271574);
                boolean zMTWLV = sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a);
                Object objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (zMTWLV || objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = new N1vNRFSd(qwG7ExJEszJ2B0a, fjjWA4N, fjjWA4N2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(aAnYcstXtDvlagA, (Function2) objSgXstV3, sFMiYaMK94T, 0);
                Object[] objArr = {Boolean.valueOf(fJF5ikJ(qwG7ExJAXYSYCVY).sMxPLer()), Boolean.valueOf(fJF5ikJ(qwG7ExJAXYSYCVY).egsKh()), fJF5ikJ(qwG7ExJAXYSYCVY).zDWsfFRp()};
                sFMiYaMK94T.rJCQt16(-1633490746);
                boolean zMTWLV2 = sFMiYaMK94T.mTWLV(qwG7ExJAXYSYCVY) | ((i21 & 14) == 4);
                Object objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (zMTWLV2 || objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = new W7Cnq5(onStatusBarColorChange, qwG7ExJAXYSYCVY, null);
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.oZ7qYn(objArr, (Function2) objSgXstV4, sFMiYaMK94T, 0);
                Y2.W7Cnq5 w7Cnq5FJF5ikJ = fJF5ikJ(qwG7ExJAXYSYCVY);
                com.paytm.android.chat.viewmodels.AAnYcst.MY3jR mY3jRQTUhfZ = qTUhfZ(fjjWA4N);
                com.paytm.android.chat.viewmodels.AAnYcst.RFQ3AA8 rfq3aa8WsnPLH = wsnPLH(fjjWA4N2);
                sFMiYaMK94T.rJCQt16(1849434622);
                Object objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                    objSgXstV5 = new Function1() { // from class: com.paytm.android.chat.ui.screen.Bv3FS
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return IGmZk.kuaYnerb(vm2, (String) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                Function1 function3 = (Function1) objSgXstV5;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1849434622);
                Object objSgXstV6 = sFMiYaMK94T.sgXstV();
                if (objSgXstV6 == mY3jR.eszJ2B0a()) {
                    objSgXstV6 = new Function3() { // from class: com.paytm.android.chat.ui.screen.LNd998w
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return IGmZk.k3b39g5(vm2, context, (com.paytm.android.chat.data.models.messages.H8UuVVi) obj, (com.paytm.android.chat.data.models.messages.IMpOqqn) obj2, (P2.MY3jR) obj3);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                }
                Function3 function5 = (Function3) objSgXstV6;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1849434622);
                Object objSgXstV7 = sFMiYaMK94T.sgXstV();
                if (objSgXstV7 == mY3jR.eszJ2B0a()) {
                    objSgXstV7 = new Function1() { // from class: com.paytm.android.chat.ui.screen.N1vNRFSd
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return IGmZk.r1Qlf(vm2, (String) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                }
                Function1 function6 = (Function1) objSgXstV7;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1849434622);
                Object objSgXstV8 = sFMiYaMK94T.sgXstV();
                if (objSgXstV8 == mY3jR.eszJ2B0a()) {
                    objSgXstV8 = new Function0() { // from class: com.paytm.android.chat.ui.screen.XbU7b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return IGmZk.iQJlO(vm2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV8);
                }
                Function0 function0 = (Function0) objSgXstV8;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1849434622);
                Object objSgXstV9 = sFMiYaMK94T.sgXstV();
                if (objSgXstV9 == mY3jR.eszJ2B0a()) {
                    objSgXstV9 = new Function1() { // from class: com.paytm.android.chat.ui.screen.W7Cnq5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return IGmZk.pe41HzYS((com.paytm.android.chat.data.models.messages.HicDZW) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV9);
                }
                Function1 function7 = (Function1) objSgXstV9;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1849434622);
                Object objSgXstV10 = sFMiYaMK94T.sgXstV();
                if (objSgXstV10 == mY3jR.eszJ2B0a()) {
                    objSgXstV10 = new Function1() { // from class: com.paytm.android.chat.ui.screen.GU39Hcg
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return IGmZk.iqeJCB((com.paytm.android.chat.data.models.messages.HicDZW) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV10);
                }
                Function1 function8 = (Function1) objSgXstV10;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1849434622);
                Object objSgXstV11 = sFMiYaMK94T.sgXstV();
                if (objSgXstV11 == mY3jR.eszJ2B0a()) {
                    objSgXstV11 = new Function2() { // from class: com.paytm.android.chat.ui.screen.HicDZW
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return IGmZk.yRR2N(vm2, (String) obj, (String) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV11);
                }
                Function2 function9 = (Function2) objSgXstV11;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1849434622);
                Object objSgXstV12 = sFMiYaMK94T.sgXstV();
                if (objSgXstV12 == mY3jR.eszJ2B0a()) {
                    objSgXstV12 = new Function2() { // from class: com.paytm.android.chat.ui.screen.JQAVH
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return IGmZk.tF6en9aP(vm2, function1, (String) obj, (String) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV12);
                }
                Function2 function10 = (Function2) objSgXstV12;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1849434622);
                Object objSgXstV13 = sFMiYaMK94T.sgXstV();
                if (objSgXstV13 == mY3jR.eszJ2B0a()) {
                    objSgXstV13 = new XbU7b(vm2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV13);
                }
                Function4 function11 = (Function4) objSgXstV13;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1849434622);
                Object objSgXstV14 = sFMiYaMK94T.sgXstV();
                if (objSgXstV14 == mY3jR.eszJ2B0a()) {
                    objSgXstV14 = new Function4() { // from class: com.paytm.android.chat.ui.screen.Lx1jI
                        @Override // kotlin.jvm.functions.Function4
                        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                            return IGmZk.leZeY(vm2, context, (RequestMoneyError) obj, (String) obj2, (CollectRequestType) obj3, (CtaType) obj4);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV14);
                }
                Function4 function12 = (Function4) objSgXstV14;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1849434622);
                Object objSgXstV15 = sFMiYaMK94T.sgXstV();
                if (objSgXstV15 == mY3jR.eszJ2B0a()) {
                    objSgXstV15 = new Function4() { // from class: com.paytm.android.chat.ui.screen.VVpVRy
                        @Override // kotlin.jvm.functions.Function4
                        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                            return IGmZk.eS7gMnr(function4, (com.paytm.android.chat.data.models.messages.H8UuVVi) obj, (com.paytm.android.chat.data.models.messages.IMpOqqn) obj2, (P2.MY3jR) obj3, ((Boolean) obj4).booleanValue());
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV15);
                }
                Function4 function13 = (Function4) objSgXstV15;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1849434622);
                Object objSgXstV16 = sFMiYaMK94T.sgXstV();
                if (objSgXstV16 == mY3jR.eszJ2B0a()) {
                    objSgXstV16 = new Function3() { // from class: com.paytm.android.chat.ui.screen.XR9Xco
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return IGmZk.pCNha(vm2, context, (com.paytm.android.chat.data.models.messages.H8UuVVi) obj, (com.paytm.android.chat.data.models.messages.IMpOqqn) obj2, (P2.MY3jR) obj3);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV16);
                }
                Function3 function14 = (Function3) objSgXstV16;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1849434622);
                Object objSgXstV17 = sFMiYaMK94T.sgXstV();
                if (objSgXstV17 == mY3jR.eszJ2B0a()) {
                    objSgXstV17 = new Function0() { // from class: com.paytm.android.chat.ui.screen.Qq2TyU2J
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return IGmZk.tLvuDX9(vm2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV17);
                }
                Function0 function15 = (Function0) objSgXstV17;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1849434622);
                Object objSgXstV18 = sFMiYaMK94T.sgXstV();
                if (objSgXstV18 == mY3jR.eszJ2B0a()) {
                    objSgXstV18 = new Function0() { // from class: com.paytm.android.chat.ui.screen.BgOcqi
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return IGmZk.dSqtT(context);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV18);
                }
                Function0 function16 = (Function0) objSgXstV18;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1849434622);
                Object objSgXstV19 = sFMiYaMK94T.sgXstV();
                if (objSgXstV19 == mY3jR.eszJ2B0a()) {
                    objSgXstV19 = new Function1() { // from class: com.paytm.android.chat.ui.screen.Db8eU7XV
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return IGmZk.owktvLvb(vm2, (List) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV19);
                }
                Function1 function17 = (Function1) objSgXstV19;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1849434622);
                Object objSgXstV20 = sFMiYaMK94T.sgXstV();
                if (objSgXstV20 == mY3jR.eszJ2B0a()) {
                    objSgXstV20 = new Function1() { // from class: com.paytm.android.chat.ui.screen.CPitRVD
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return IGmZk.iH2Sq1o7(function2, (C2.W7Cnq5) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV20);
                }
                Function1 function18 = (Function1) objSgXstV20;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1849434622);
                Object objSgXstV21 = sFMiYaMK94T.sgXstV();
                if (objSgXstV21 == mY3jR.eszJ2B0a()) {
                    objSgXstV21 = new Function1() { // from class: com.paytm.android.chat.ui.screen.LzHtV
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return IGmZk.hykDcAq(vm2, (Y2.PGzD6265) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV21);
                }
                Function1 function19 = (Function1) objSgXstV21;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1849434622);
                Object objSgXstV22 = sFMiYaMK94T.sgXstV();
                if (objSgXstV22 == mY3jR.eszJ2B0a()) {
                    objSgXstV22 = new Function1() { // from class: com.paytm.android.chat.ui.screen.ANa7XE
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return IGmZk.ksKCnVS(vm2, ((Boolean) obj).booleanValue());
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV22);
                }
                Function1 function20 = (Function1) objSgXstV22;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1849434622);
                Object objSgXstV23 = sFMiYaMK94T.sgXstV();
                if (objSgXstV23 == mY3jR.eszJ2B0a()) {
                    objSgXstV23 = new Function0() { // from class: com.paytm.android.chat.ui.screen.CpUzy
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return IGmZk.vBYu1(vm2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV23);
                }
                Function0 function21 = (Function0) objSgXstV23;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(5004770);
                boolean zANB31q = sFMiYaMK94T.aNB31q(vm2);
                Object objSgXstV24 = sFMiYaMK94T.sgXstV();
                if (zANB31q || objSgXstV24 == mY3jR.eszJ2B0a()) {
                    objSgXstV24 = new Function0() { // from class: com.paytm.android.chat.ui.screen.AAnYcst
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return IGmZk.hdY4U1I(vm2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV24);
                }
                Function0 function22 = (Function0) objSgXstV24;
                sFMiYaMK94T.uYRSwDm();
                int i24 = i20 << 6;
                int i25 = i20 << 21;
                int i26 = (i24 & 29360128) | (458752 & i24) | 24576 | (3670016 & i24) | (234881024 & i25) | (i25 & 1879048192);
                int i27 = i20 >> 12;
                int i28 = ((i22 >> 9) & 14) | 113442816 | ((i21 >> 21) & 112) | (i27 & 896) | (i27 & 7168) | (i27 & 57344) | (3670016 & (i20 >> 9)) | ((i21 << 18) & 1879048192);
                int i29 = i21 >> 12;
                int i30 = i21 << 9;
                int i31 = (i29 & 7168) | (i29 & 112) | 920125446 | (i29 & 896) | (57344 & i30) | (i30 & 458752);
                int i32 = i22 << 24;
                int i33 = (3670016 & (i21 >> 9)) | 12807558 | (234881024 & i32) | (i32 & 1879048192);
                int i34 = i22 >> 12;
                int i35 = ((i22 >> 6) & 14) | 1794048 | (i34 & 112) | (i34 & 896) | (i34 & 7168);
                int i36 = i22 >> 3;
                sFMiYa2 = sFMiYaMK94T;
                pv6OM(w7Cnq5FJF5ikJ, mY3jRQTUhfZ, rfq3aa8WsnPLH, vaiTyLFDUI84, function3, onPauseBtnClick, onPlayBtnClick, onContactClick, onDownloadClick, onFileClick, function1, deepLinkHandlerForGenericMessage, onPayClick, onSplitClick, onSplitCardClick, function6, onProfileIconClick, function9, function10, onInviteBtnClick, function0, onReminderButtonClicked, onReminderButtonGloballyPositioned, onMoreOptionsClicked, onToolbarClick, onMenuItemClick, function7, function8, function5, function13, function14, function11, function12, function16, function15, function17, onAdminMessageClick, function18, onSplitBottomCtaClick, onScanClick, stopMessageVisibilityTrace, onShareSplit, onGoToBusinessAccClick, onDormantUserNoteClick, function19, function20, function21, onNonSilentAdminCTAClick, onAddToContact, onFailureCardInlineCTAClick, onRetryClick, openSplitRenameBottomSheet, onEBDCtaClick, onSelfTransferClick, function22, sFMiYa2, i26, i28, i31, i33, i35 | (29360128 & i36) | (i36 & 234881024) | ((i23 << 27) & 1879048192), (i23 >> 3) & 8190, 0, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
            androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.RFQ3AA8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return IGmZk.q621agW(vm2, onDownloadClick, onFileClick, onPauseBtnClick, onPlayBtnClick, onContactClick, onPayClick, onSplitClick, onSplitCardClick, onProfileIconClick, onStatusBarColorChange, onToolbarClick, onMenuItemClick, onInviteBtnClick, onUpiReqCancelled, onReminderButtonClicked, onReminderButtonGloballyPositioned, onMoreOptionsClicked, deepLinkHandlerForGenericMessage, onAdminMessageClick, onSplitBottomCtaClick, onScanClick, stopMessageVisibilityTrace, fireDeepLink, onPayDetailClick, onShareSplit, onGoToBusinessAccClick, onDormantUserNoteClick, onNonSilentAdminCTAClick, onAddToContact, onFailureCardInlineCTAClick, onRetryClick, openSplitRenameBottomSheet, onEBDCtaClick, onSelfTransferClick, i10, i11, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        public static final Unit e6rmnLZn(Function1 function1, com.paytm.android.chat.data.models.messages.W7Cnq5.Bv3FS bv3FS) {
            function1.invoke(new p643v2.AAnYcst("PaymentCard", "", null, bv3FS.uYRSwDm(), null, null, null, null, false, null, false, 2036, null));
            return Unit.INSTANCE;
        }

        public static final void eGN7m5(androidx.compose.runtime.FjjWA4N fjjWA4N, int i10) {
            fjjWA4N.setValue(Integer.valueOf(i10));
        }

        public static final Unit eS7gMnr(Function4 function4, com.paytm.android.chat.data.models.messages.H8UuVVi cta, com.paytm.android.chat.data.models.messages.IMpOqqn dataBean, P2.MY3jR listener, boolean z10) {
            Intrinsics.checkNotNullParameter(cta, "cta");
            Intrinsics.checkNotNullParameter(dataBean, "dataBean");
            Intrinsics.checkNotNullParameter(listener, "listener");
            function4.invoke(cta, dataBean, listener, Boolean.valueOf(z10));
            return Unit.INSTANCE;
        }

        public static final boolean eeGvX4e(androidx.compose.runtime.QwG7ExJ qwG7ExJ) {
            return ((Boolean) qwG7ExJ.getValue()).booleanValue();
        }

        public static final androidx.compose.runtime.UvR31Td eexffCIX(final View view, final androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.runtime.O0DWnU DisposableEffect) {
            Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
            ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.paytm.android.chat.ui.screen.I1KGSb0S
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    IGmZk.jeZdGEk(view, fjjWA4N);
                }
            };
            view.getViewTreeObserver().addOnGlobalLayoutListener(onGlobalLayoutListener);
            return new UvR31Td(view, onGlobalLayoutListener);
        }

        public static final void elpzZmY(androidx.compose.runtime.FjjWA4N fjjWA4N, Y2.RkdvoZ rkdvoZ) {
            fjjWA4N.setValue(rkdvoZ);
        }

        public static final Unit f65E22u(androidx.compose.ui.JQAVH jqavh, Y2.U080F u080f, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
            dPwO8aR(jqavh, u080f, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
            return Unit.INSTANCE;
        }

        public static final Unit fDw2PHn(androidx.compose.ui.JQAVH jqavh, String str, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
            bYzRfh(jqavh, str, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
            return Unit.INSTANCE;
        }

        public static final Y2.W7Cnq5 fJF5ikJ(androidx.compose.runtime.QwG7ExJ qwG7ExJ) {
            return (Y2.W7Cnq5) qwG7ExJ.getValue();
        }

        public static final Unit fxjjp3L(Function1 function1, com.paytm.android.chat.data.models.messages.HicDZW hicDZW) {
            String strZDWsfFRp;
            com.paytm.android.chat.data.models.messages.RkdvoZ rkdvoZZDWsfFRp;
            com.paytm.android.chat.data.models.messages.W7Cnq5 w7Cnq5ZDWsfFRp = ((com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst) hicDZW).zDWsfFRp();
            com.paytm.android.chat.data.models.messages.W7Cnq5.U080F u080f = w7Cnq5ZDWsfFRp instanceof com.paytm.android.chat.data.models.messages.W7Cnq5.U080F ? (com.paytm.android.chat.data.models.messages.W7Cnq5.U080F) w7Cnq5ZDWsfFRp : null;
            if (u080f == null || (rkdvoZZDWsfFRp = u080f.zDWsfFRp()) == null || (strZDWsfFRp = rkdvoZZDWsfFRp.zDWsfFRp()) == null) {
                strZDWsfFRp = "";
            }
            function1.invoke(strZDWsfFRp);
            return Unit.INSTANCE;
        }

        public static final void g6RGH0(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
            fjjWA4N.setValue(Boolean.valueOf(z10));
        }

        public static final Unit gGesuy64(String str, String str2) {
            return Unit.INSTANCE;
        }

        public static final void gUh8W(androidx.compose.runtime.FjjWA4N fjjWA4N, String str) {
            fjjWA4N.setValue(str);
        }

        public static final boolean h50zL1N(androidx.compose.runtime.FjjWA4N fjjWA4N) {
            return ((Boolean) fjjWA4N.getValue()).booleanValue();
        }

        public static final Y2.RkdvoZ hFmLjv(androidx.compose.runtime.FjjWA4N fjjWA4N) {
            return (Y2.RkdvoZ) fjjWA4N.getValue();
        }

        public static final Unit hOufK(com.paytm.android.chat.data.models.messages.W7Cnq5 w7Cnq5, Function1 function1) {
            Y2.U080F.MY3jR mY3jREszJ2B0a = ((com.paytm.android.chat.data.models.messages.W7Cnq5.C0947W7Cnq5) w7Cnq5).qLLw0g().eszJ2B0a();
            String strEszJ2B0a = mY3jREszJ2B0a != null ? mY3jREszJ2B0a.eszJ2B0a() : null;
            if (strEszJ2B0a != null) {
                function1.invoke(strEszJ2B0a);
            }
            return Unit.INSTANCE;
        }

        public static final Unit hdY4U1I(VPCChat vPCChat) {
            vPCChat.gCEutX();
            return Unit.INSTANCE;
        }

        public static final Unit hk3cm(Function1 function1) {
            function1.invoke("-1");
            return Unit.INSTANCE;
        }

        public static final Unit hykDcAq(VPCChat vPCChat, Y2.PGzD6265 pGzD6265) {
            if (pGzD6265 != null) {
                vPCChat.ioVdxLDA(pGzD6265.eLbhX59K(), pGzD6265.eszJ2B0a());
                vPCChat.t6vEnjR(pGzD6265.zDWsfFRp());
            }
            return Unit.INSTANCE;
        }

        public static final boolean i8UtiT(boolean z10) {
            return false;
        }

        public static final Unit iH2Sq1o7(Function1 function1, C2.W7Cnq5 w7Cnq5) {
            if (w7Cnq5 != null) {
                function1.invoke(w7Cnq5);
            }
            return Unit.INSTANCE;
        }

        public static final Unit iQJlO(VPCChat vPCChat) {
            vPCChat.fuOP47Cb();
            return Unit.INSTANCE;
        }

        public static final Unit iqeJCB(com.paytm.android.chat.data.models.messages.HicDZW it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            return Unit.INSTANCE;
        }

        public static final void ixFdeR(androidx.compose.runtime.FjjWA4N fjjWA4N, String str) {
            fjjWA4N.setValue(str);
        }

        public static final boolean j7Fl83(androidx.compose.material.HUx1xD hUx1xD) {
            return ((Boolean) hUx1xD.n84TFkA9().eszJ2B0a()).booleanValue();
        }

        public static final void jAMNa31d(androidx.compose.runtime.FjjWA4N fjjWA4N, com.paytm.android.chat.viewmodels.AAnYcst.MY3jR mY3jR) {
            fjjWA4N.setValue(mY3jR);
        }

        public static final boolean jG8vLKI(androidx.compose.runtime.FjjWA4N fjjWA4N) {
            return ((Boolean) fjjWA4N.getValue()).booleanValue();
        }

        public static final boolean jQ1un5PA(androidx.compose.runtime.FjjWA4N fjjWA4N) {
            return ((Boolean) fjjWA4N.getValue()).booleanValue();
        }

        public static final androidx.compose.runtime.QwG7ExJ jU0WYe(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            sFMiYa.rJCQt16(-2101123678);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-2101123678, i10, -1, "com.paytm.android.chat.ui.screen.rememberKeyboardIsVisible (ChatScreen.kt:1898)");
            }
            sFMiYa.rJCQt16(1849434622);
            Object objSgXstV = sFMiYa.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYa.z3luKc(objSgXstV);
            }
            final androidx.compose.runtime.FjjWA4N fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYa.uYRSwDm();
            final View view = (View) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.qLLw0g());
            sFMiYa.rJCQt16(-1633490746);
            boolean zANB31q = sFMiYa.aNB31q(view);
            Object objSgXstV2 = sFMiYa.sgXstV();
            if (zANB31q || objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.screen.AfGFIA
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return IGmZk.eexffCIX(view, fjjWA4N, (androidx.compose.runtime.O0DWnU) obj);
                    }
                };
                sFMiYa.z3luKc(objSgXstV2);
            }
            sFMiYa.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.eLbhX59K(view, (Function1) objSgXstV2, sFMiYa, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return fjjWA4N;
        }

        public static final Function0 jcL6PiUV(androidx.compose.runtime.QwG7ExJ qwG7ExJ) {
            return (Function0) qwG7ExJ.getValue();
        }

        public static final void jeZdGEk(View view, androidx.compose.runtime.FjjWA4N fjjWA4N) {
            Rect rect = new Rect();
            view.getWindowVisibleDisplayFrame(rect);
            int height = view.getRootView().getHeight();
            fjjWA4N.setValue(Boolean.valueOf(((double) (height - rect.bottom)) > ((double) height) * 0.15d));
        }

        public static final Unit jwHWK(String str, String str2) {
            return Unit.INSTANCE;
        }

        public static final Unit k3b39g5(VPCChat vPCChat, Context context, com.paytm.android.chat.data.models.messages.H8UuVVi cta, com.paytm.android.chat.data.models.messages.IMpOqqn dataBean, P2.MY3jR listener) {
            Intrinsics.checkNotNullParameter(cta, "cta");
            Intrinsics.checkNotNullParameter(dataBean, "dataBean");
            Intrinsics.checkNotNullParameter(listener, "listener");
            vPCChat.fUgw8K(context, cta, dataBean, listener);
            return Unit.INSTANCE;
        }

        public static final void k85yoboL(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
            fjjWA4N.setValue(Boolean.valueOf(z10));
        }

        public static final Unit kHUok5hr(Function1 function1) {
            function1.invoke("-1");
            return Unit.INSTANCE;
        }

        public static final int kYt7w(androidx.compose.runtime.FjjWA4N fjjWA4N) {
            return ((Number) fjjWA4N.getValue()).intValue();
        }

        public static final Unit ksKCnVS(VPCChat vPCChat, boolean z10) {
            vPCChat.iSYsk6K(z10);
            return Unit.INSTANCE;
        }

        public static final Unit kuaYnerb(VPCChat vPCChat, String it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            vPCChat.mEx3H(it2, false);
            return Unit.INSTANCE;
        }

        public static final boolean kwniG(androidx.compose.foundation.lazy.PGzD6265 pGzD6265, androidx.compose.runtime.FjjWA4N fjjWA4N) {
            List listRjljd6i = pGzD6265.c1pvtY().rjljd6i();
            if ((listRjljd6i instanceof Collection) && listRjljd6i.isEmpty()) {
                return false;
            }
            Iterator it2 = listRjljd6i.iterator();
            while (it2.hasNext()) {
                if (((androidx.compose.foundation.lazy.Bv3FS) it2.next()).getIndex() == kYt7w(fjjWA4N)) {
                    return true;
                }
            }
            return false;
        }

        public static final Unit lAA5v0F(Function1 function1, com.paytm.android.chat.data.models.messages.HicDZW hicDZW) {
            function1.invoke(hicDZW);
            return Unit.INSTANCE;
        }

        public static final Unit lJEvO(com.paytm.android.chat.data.models.messages.HicDZW hicDZW, boolean z10, boolean z11, String str, Function1 function1, Function1 function2, Function3 function3, Function2 function4, Function1 function5, Function1 function6, Function1 function7, Function1 function8, Function3 function9, Function4 function10, Function3 function11, Function4 function12, Function4 function13, Function0 function0, Function3 function14, Function1 function15, Function1 function16, Function1 function17, Function1 function18, Function0 function19, Function1 function20, Function1 function21, Function1 function22, Function1 function23, Function1 function24, Function1 function25, Function2 function26, Function4 function27, Function1 function28, int i10, int i11, int i12, int i13, androidx.compose.runtime.SFMiYa sFMiYa, int i14) {
            vY04b(hicDZW, z10, z11, str, function1, function2, function3, function4, function5, function6, function7, function8, function9, function10, function11, function12, function13, function0, function14, function15, function16, function17, function18, function19, function20, function21, function22, function23, function24, function25, function26, function27, function28, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), androidx.compose.runtime.FOuNY.eszJ2B0a(i11), androidx.compose.runtime.FOuNY.eszJ2B0a(i12), androidx.compose.runtime.FOuNY.eszJ2B0a(i13));
            return Unit.INSTANCE;
        }

        public static final Unit lLajV96G(Function1 function1) {
            function1.invoke("-1");
            return Unit.INSTANCE;
        }

        public static final Unit lRish(Function1 function1, com.paytm.android.chat.data.models.messages.HicDZW hicDZW) {
            function1.invoke(hicDZW);
            return Unit.INSTANCE;
        }

        public static final Unit leZeY(VPCChat vPCChat, Context context, RequestMoneyError error, String message, CollectRequestType type, CtaType ctaType) {
            Intrinsics.checkNotNullParameter(error, "error");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(ctaType, "ctaType");
            vPCChat.mmRtg(context, error, message, ctaType);
            return Unit.INSTANCE;
        }

        public static final void lfkSI(final com.paytm.android.chat.data.models.messages.W7Cnq5.Lx1jI lx1jI, final boolean z10, final boolean z11, final Function4 function4, final Function1 function1, final Function0 function0, final Function2 function2, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
            int i11;
            Function4 function5;
            androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1694595735);
            if ((i10 & 6) == 0) {
                i11 = (sFMiYaMK94T.mTWLV(lx1jI) ? 4 : 2) | i10;
            } else {
                i11 = i10;
            }
            if ((i10 & 48) == 0) {
                i11 |= sFMiYaMK94T.rtsRj(z10) ? 32 : 16;
            }
            if ((i10 & 384) == 0) {
                i11 |= sFMiYaMK94T.rtsRj(z11) ? 256 : 128;
            }
            if ((i10 & 3072) == 0) {
                function5 = function4;
                i11 |= sFMiYaMK94T.aNB31q(function5) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
            } else {
                function5 = function4;
            }
            if ((i10 & 24576) == 0) {
                i11 |= sFMiYaMK94T.aNB31q(function1) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
            }
            if ((196608 & i10) == 0) {
                i11 |= sFMiYaMK94T.aNB31q(function0) ? 131072 : 65536;
            }
            if ((1572864 & i10) == 0) {
                i11 |= sFMiYaMK94T.aNB31q(function2) ? 1048576 : 524288;
            }
            if ((599187 & i11) == 599186 && sFMiYaMK94T.aXYSYCVY()) {
                sFMiYaMK94T.qLLw0g();
            } else {
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1694595735, i11, -1, "com.paytm.android.chat.ui.screen.TransferFailurePaymentMessage (ChatScreen.kt:1828)");
                }
                int i12 = i11 << 3;
                int i13 = (i12 & 896) | (i12 & 112) | 6 | ((i11 << 6) & 57344);
                int i14 = i11 << 9;
                com.paytm.android.chat.ui.components.message.KeEzd6Yp.zPJpxWz(androidx.compose.ui.JQAVH.eszJ2B0a, lx1jI, z10, (z11 && lx1jI.eTQUrp()) || lx1jI.mK94T(), z11, lx1jI.rtsRj(), function5, function1, function0, function2, sFMiYaMK94T, i13 | (3670016 & i14) | (29360128 & i14) | (234881024 & i14) | (i14 & 1879048192), 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
            androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.BcXKTU
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return IGmZk.nuVNgEgU(lx1jI, z10, z11, function4, function1, function0, function2, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        public static final Unit m8rcW6(androidx.compose.ui.semantics.XR9Xco semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
            return Unit.INSTANCE;
        }

        public static final Unit mO2eijT(Function1 function1, com.paytm.android.chat.data.models.messages.HicDZW hicDZW) {
            function1.invoke(hicDZW);
            return Unit.INSTANCE;
        }

        public static final Unit mbqfW(androidx.paging.compose.AAnYcst aAnYcst, Function1 function1, Function1 function2, Function3 function3, Function2 function4, Function1 function5, Function1 function6, Function1 function7, Function1 function8, Function3 function9, Function4 function10, Function3 function11, Function4 function12, Function4 function13, Function0 function0, Function3 function14, Function1 function15, Function1 function16, Function1 function17, Function1 function18, Function0 function19, Function1 function20, Function1 function21, Function1 function22, Function1 function23, Function1 function24, Function2 function25, Function4 function26, Function1 function27, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.runtime.FjjWA4N fjjWA4N2, androidx.compose.foundation.lazy.LksRT6 LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            androidx.compose.foundation.lazy.LksRT6.ivfTYNl(LazyColumn, aAnYcst.dUI84(), androidx.paging.compose.MY3jR.eszJ2B0a(aAnYcst, new Function1() { // from class: com.paytm.android.chat.ui.screen.ZKBAd
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return IGmZk.aJzbOa5L((com.paytm.android.chat.data.models.messages.HicDZW) obj);
                }
            }), null, androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-586562584, true, new AliKj1I(aAnYcst, function1, function2, function3, function4, function5, function6, function7, function8, function9, function10, function11, function12, function13, function0, function14, function15, function16, function17, function18, function19, function20, function21, function22, function23, function24, function25, function26, function27, fjjWA4N, fjjWA4N2)), 4, null);
            return Unit.INSTANCE;
        }

        public static final void mdZSo(androidx.compose.runtime.FjjWA4N fjjWA4N, com.paytm.android.chat.viewmodels.AAnYcst.RFQ3AA8 rfq3aa8) {
            fjjWA4N.setValue(rfq3aa8);
        }

        public static final boolean mnnFu(androidx.compose.runtime.QwG7ExJ qwG7ExJ) {
            return ((Boolean) qwG7ExJ.getValue()).booleanValue();
        }

        public static final void mpAwBV(final androidx.compose.ui.JQAVH jqavh, final PayButtonView.Type ctaType, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
            int i12;
            Intrinsics.checkNotNullParameter(ctaType, "ctaType");
            androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1233487958);
            int i13 = i11 & 1;
            if (i13 != 0) {
                i12 = i10 | 6;
            } else if ((i10 & 6) == 0) {
                i12 = (sFMiYaMK94T.mTWLV(jqavh) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
            if ((i11 & 2) != 0) {
                i12 |= 48;
            } else if ((i10 & 48) == 0) {
                i12 |= sFMiYaMK94T.n84TFkA9(ctaType.ordinal()) ? 32 : 16;
            }
            if ((i12 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
                sFMiYaMK94T.qLLw0g();
            } else {
                if (i13 != 0) {
                    jqavh = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1233487958, i12, -1, "com.paytm.android.chat.ui.screen.ScanQRLabel (ChatScreen.kt:885)");
                }
                if (!ytuWpJ(jU0WYe(sFMiYaMK94T, 0)) && ctaType == PayButtonView.Type.SCAN_BUTTON) {
                    bYzRfh(jqavh, (String) com.paytm.android.chat.ItX6BnZf.osx7Pl0E(com.paytm.android.chat.LksRT6.chat_scan_qr_note, sFMiYaMK94T, 0).getValue(), sFMiYaMK94T, i12 & 14);
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
            androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.GMtmhHQ
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return IGmZk.mtvoSHYx(jqavh, ctaType, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        public static final Unit mtvoSHYx(androidx.compose.ui.JQAVH jqavh, PayButtonView.Type type, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
            mpAwBV(jqavh, type, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
            return Unit.INSTANCE;
        }

        public static final boolean n40GqHTQ(androidx.compose.runtime.QwG7ExJ qwG7ExJ) {
            return ((Boolean) qwG7ExJ.getValue()).booleanValue();
        }

        public static final void nCkWf(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
            fjjWA4N.setValue(Boolean.valueOf(z10));
        }

        public static final Unit nMgzJAb(Function1 function1) {
            function1.invoke("-1");
            return Unit.INSTANCE;
        }

        public static final void nTsRtF9(final androidx.compose.ui.JQAVH modifier, final boolean z10, com.paytm.android.chat.viewmodels.AAnYcst.RFQ3AA8 scrollEvent, final String messageIdToScroll, final Y2.GMtmhHQ uiPagingData, final int i10, final Y2.U080F u080f, final Function1 deepLinkHandler, final Function2 deepLinkHandlerForGenericMessage, final Function1 onPayClick, final Function1 onSplitClick, final Function1 onSplitCardClick, final Function1 onAnimationCompleted, final Function1 onDownloadClick, final Function3 onFileClick, final Function3 onPayClickOnUpiRequestCard, final Function4 onUpiReqCancelled, final Function3 onMarkAsSpamClick, final Function4 makeTxNotifyCallForRequestMoneyActionResponse, final Function4 handleRequestMoneyActionError, final Function0 onPauseBtnClick, final Function3 onPlayBtnClick, final Function1 onContactClick, final Function1 onTaggedUserClick, final Function1 onMessageLongPress, final Function1 onMessageClick, final Function0 onInvalidAppVersionUpdateClick, final Function2 onHeaderDateChanged, Function1 onMessagesFetched, final Function1 onAdminMessageClick, final Function1 onPaymentMessageClick, final Function0 stopMessageVisibilityTrace, final Function1 onLoading, final Function1 onShareSplit, final Function1 onShowJumpToBottom, final Function1 onNonSilentAdminCTAClick, final Function1 onAddToContact, final Function2 onInlineCTAClick, final Function4 onRetryClick, final Function1 openSplitRenameBottomSheet, androidx.compose.runtime.SFMiYa sFMiYa, final int i11, final int i12, final int i13, final int i14) {
            int i15;
            int i16;
            int i17;
            int i18;
            Function1 function1;
            final androidx.compose.foundation.lazy.PGzD6265 pGzD6265;
            Continuation continuation;
            androidx.compose.runtime.SFMiYa sFMiYa2;
            Object obj;
            Continuation continuation2;
            boolean z11;
            boolean z12;
            androidx.paging.compose.AAnYcst aAnYcst;
            Function1 function2;
            Unit unit;
            int i19;
            final com.paytm.android.chat.viewmodels.AAnYcst.RFQ3AA8 rfq3aa8;
            Intrinsics.checkNotNullParameter(modifier, "modifier");
            Intrinsics.checkNotNullParameter(scrollEvent, "scrollEvent");
            Intrinsics.checkNotNullParameter(messageIdToScroll, "messageIdToScroll");
            Intrinsics.checkNotNullParameter(uiPagingData, "uiPagingData");
            Intrinsics.checkNotNullParameter(deepLinkHandler, "deepLinkHandler");
            Intrinsics.checkNotNullParameter(deepLinkHandlerForGenericMessage, "deepLinkHandlerForGenericMessage");
            Intrinsics.checkNotNullParameter(onPayClick, "onPayClick");
            Intrinsics.checkNotNullParameter(onSplitClick, "onSplitClick");
            Intrinsics.checkNotNullParameter(onSplitCardClick, "onSplitCardClick");
            Intrinsics.checkNotNullParameter(onAnimationCompleted, "onAnimationCompleted");
            Intrinsics.checkNotNullParameter(onDownloadClick, "onDownloadClick");
            Intrinsics.checkNotNullParameter(onFileClick, "onFileClick");
            Intrinsics.checkNotNullParameter(onPayClickOnUpiRequestCard, "onPayClickOnUpiRequestCard");
            Intrinsics.checkNotNullParameter(onUpiReqCancelled, "onUpiReqCancelled");
            Intrinsics.checkNotNullParameter(onMarkAsSpamClick, "onMarkAsSpamClick");
            Intrinsics.checkNotNullParameter(makeTxNotifyCallForRequestMoneyActionResponse, "makeTxNotifyCallForRequestMoneyActionResponse");
            Intrinsics.checkNotNullParameter(handleRequestMoneyActionError, "handleRequestMoneyActionError");
            Intrinsics.checkNotNullParameter(onPauseBtnClick, "onPauseBtnClick");
            Intrinsics.checkNotNullParameter(onPlayBtnClick, "onPlayBtnClick");
            Intrinsics.checkNotNullParameter(onContactClick, "onContactClick");
            Intrinsics.checkNotNullParameter(onTaggedUserClick, "onTaggedUserClick");
            Intrinsics.checkNotNullParameter(onMessageLongPress, "onMessageLongPress");
            Intrinsics.checkNotNullParameter(onMessageClick, "onMessageClick");
            Intrinsics.checkNotNullParameter(onInvalidAppVersionUpdateClick, "onInvalidAppVersionUpdateClick");
            Intrinsics.checkNotNullParameter(onHeaderDateChanged, "onHeaderDateChanged");
            Intrinsics.checkNotNullParameter(onMessagesFetched, "onMessagesFetched");
            Intrinsics.checkNotNullParameter(onAdminMessageClick, "onAdminMessageClick");
            Intrinsics.checkNotNullParameter(onPaymentMessageClick, "onPaymentMessageClick");
            Intrinsics.checkNotNullParameter(stopMessageVisibilityTrace, "stopMessageVisibilityTrace");
            Intrinsics.checkNotNullParameter(onLoading, "onLoading");
            Intrinsics.checkNotNullParameter(onShareSplit, "onShareSplit");
            Intrinsics.checkNotNullParameter(onShowJumpToBottom, "onShowJumpToBottom");
            Intrinsics.checkNotNullParameter(onNonSilentAdminCTAClick, "onNonSilentAdminCTAClick");
            Intrinsics.checkNotNullParameter(onAddToContact, "onAddToContact");
            Intrinsics.checkNotNullParameter(onInlineCTAClick, "onInlineCTAClick");
            Intrinsics.checkNotNullParameter(onRetryClick, "onRetryClick");
            Intrinsics.checkNotNullParameter(openSplitRenameBottomSheet, "openSplitRenameBottomSheet");
            androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-775417051);
            if ((i11 & 6) == 0) {
                i15 = i11 | (sFMiYaMK94T.mTWLV(modifier) ? 4 : 2);
            } else {
                i15 = i11;
            }
            if ((i11 & 48) == 0) {
                i15 |= sFMiYaMK94T.rtsRj(z10) ? 32 : 16;
            }
            if ((i11 & 384) == 0) {
                i15 |= sFMiYaMK94T.mTWLV(scrollEvent) ? 256 : 128;
            }
            if ((i11 & 3072) == 0) {
                i15 |= sFMiYaMK94T.mTWLV(messageIdToScroll) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
            }
            if ((i11 & 24576) == 0) {
                i15 |= sFMiYaMK94T.mTWLV(uiPagingData) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
            }
            if ((i11 & 196608) == 0) {
                i15 |= sFMiYaMK94T.n84TFkA9(i10) ? 131072 : 65536;
            }
            if ((i11 & 12582912) == 0) {
                i15 |= sFMiYaMK94T.aNB31q(deepLinkHandler) ? 8388608 : 4194304;
            }
            if ((i11 & 100663296) == 0) {
                i15 |= sFMiYaMK94T.aNB31q(deepLinkHandlerForGenericMessage) ? 67108864 : 33554432;
            }
            if ((i11 & 805306368) == 0) {
                i15 |= sFMiYaMK94T.aNB31q(onPayClick) ? 536870912 : 268435456;
            }
            int i20 = i15;
            if ((i12 & 6) == 0) {
                i16 = i12 | (sFMiYaMK94T.aNB31q(onSplitClick) ? 4 : 2);
            } else {
                i16 = i12;
            }
            if ((i12 & 48) == 0) {
                i16 |= sFMiYaMK94T.aNB31q(onSplitCardClick) ? 32 : 16;
            }
            if ((i12 & 384) == 0) {
                i16 |= sFMiYaMK94T.aNB31q(onAnimationCompleted) ? 256 : 128;
            }
            if ((i12 & 3072) == 0) {
                i16 |= sFMiYaMK94T.aNB31q(onDownloadClick) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
            }
            if ((i12 & 24576) == 0) {
                i16 |= sFMiYaMK94T.aNB31q(onFileClick) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
            }
            if ((196608 & i12) == 0) {
                i16 |= sFMiYaMK94T.aNB31q(onPayClickOnUpiRequestCard) ? 131072 : 65536;
            }
            if ((1572864 & i12) == 0) {
                i16 |= sFMiYaMK94T.aNB31q(onUpiReqCancelled) ? 1048576 : 524288;
            }
            if ((i12 & 12582912) == 0) {
                i16 |= sFMiYaMK94T.aNB31q(onMarkAsSpamClick) ? 8388608 : 4194304;
            }
            if ((i12 & 100663296) == 0) {
                i16 |= sFMiYaMK94T.aNB31q(makeTxNotifyCallForRequestMoneyActionResponse) ? 67108864 : 33554432;
            }
            if ((i12 & 805306368) == 0) {
                i16 |= sFMiYaMK94T.aNB31q(handleRequestMoneyActionError) ? 536870912 : 268435456;
            }
            int i21 = i16;
            if ((i13 & 6) == 0) {
                i17 = i13 | (sFMiYaMK94T.aNB31q(onPauseBtnClick) ? 4 : 2);
            } else {
                i17 = i13;
            }
            if ((i13 & 48) == 0) {
                i17 |= sFMiYaMK94T.aNB31q(onPlayBtnClick) ? 32 : 16;
            }
            if ((i13 & 384) == 0) {
                i17 |= sFMiYaMK94T.aNB31q(onContactClick) ? 256 : 128;
            }
            if ((i13 & 3072) == 0) {
                i17 |= sFMiYaMK94T.aNB31q(onTaggedUserClick) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
            }
            if ((i13 & 24576) == 0) {
                i17 |= sFMiYaMK94T.aNB31q(onMessageLongPress) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
            }
            if ((i13 & 196608) == 0) {
                i17 |= sFMiYaMK94T.aNB31q(onMessageClick) ? 131072 : 65536;
            }
            if ((i13 & 1572864) == 0) {
                i17 |= sFMiYaMK94T.aNB31q(onInvalidAppVersionUpdateClick) ? 1048576 : 524288;
            }
            if ((i13 & 12582912) == 0) {
                i17 |= sFMiYaMK94T.aNB31q(onHeaderDateChanged) ? 8388608 : 4194304;
            }
            if ((i13 & 100663296) == 0) {
                i17 |= sFMiYaMK94T.aNB31q(onMessagesFetched) ? 67108864 : 33554432;
            }
            if ((i13 & 805306368) == 0) {
                i17 |= sFMiYaMK94T.aNB31q(onAdminMessageClick) ? 536870912 : 268435456;
            }
            int i22 = i17;
            if ((i14 & 6) == 0) {
                i18 = i14 | (sFMiYaMK94T.aNB31q(onPaymentMessageClick) ? 4 : 2);
            } else {
                i18 = i14;
            }
            if ((i14 & 48) == 0) {
                i18 |= sFMiYaMK94T.aNB31q(stopMessageVisibilityTrace) ? 32 : 16;
            }
            if ((i14 & 384) == 0) {
                i18 |= sFMiYaMK94T.aNB31q(onLoading) ? 256 : 128;
            }
            if ((i14 & 3072) == 0) {
                i18 |= sFMiYaMK94T.aNB31q(onShareSplit) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
            }
            if ((i14 & 24576) == 0) {
                function1 = onShowJumpToBottom;
                i18 |= sFMiYaMK94T.aNB31q(function1) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
            } else {
                function1 = onShowJumpToBottom;
            }
            if ((i14 & 196608) == 0) {
                i18 |= sFMiYaMK94T.aNB31q(onNonSilentAdminCTAClick) ? 131072 : 65536;
            }
            if ((i14 & 1572864) == 0) {
                i18 |= sFMiYaMK94T.aNB31q(onAddToContact) ? 1048576 : 524288;
            }
            if ((i14 & 12582912) == 0) {
                i18 |= sFMiYaMK94T.aNB31q(onInlineCTAClick) ? 8388608 : 4194304;
            }
            if ((i14 & 100663296) == 0) {
                i18 |= sFMiYaMK94T.aNB31q(onRetryClick) ? 67108864 : 33554432;
            }
            if ((i14 & 805306368) == 0) {
                i18 |= sFMiYaMK94T.aNB31q(openSplitRenameBottomSheet) ? 536870912 : 268435456;
            }
            int i23 = i18;
            if ((i20 & 306259091) == 306259090 && (306783379 & i21) == 306783378 && (306783379 & i22) == 306783378 && (306783379 & i23) == 306783378 && sFMiYaMK94T.aXYSYCVY()) {
                sFMiYaMK94T.qLLw0g();
                rfq3aa8 = scrollEvent;
                function2 = onMessagesFetched;
                sFMiYa2 = sFMiYaMK94T;
            } else {
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-775417051, i20, i21, "com.paytm.android.chat.ui.screen.Messages (ChatScreen.kt:969)");
                }
                androidx.compose.ui.platform.KPH7ZX6 kph7zx6 = (androidx.compose.ui.platform.KPH7ZX6) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.mTWLV());
                final androidx.paging.compose.AAnYcst aAnYcstAXYSYCVY = androidx.paging.compose.RFQ3AA8.aXYSYCVY(uiPagingData.eszJ2B0a(), null, sFMiYaMK94T, 0, 1);
                final androidx.compose.foundation.lazy.PGzD6265 pGzD6265ELbhX59K = androidx.compose.foundation.lazy.AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
                sFMiYaMK94T.rJCQt16(1849434622);
                Object objSgXstV = sFMiYaMK94T.sgXstV();
                androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("-1", null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                final androidx.compose.runtime.FjjWA4N fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                Object objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    androidx.compose.runtime.AliKj1I aliKj1I = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                    sFMiYaMK94T.z3luKc(aliKj1I);
                    objSgXstV2 = aliKj1I;
                }
                final kotlinx.coroutines.QLaNltKD qLaNltKDEszJ2B0a = ((androidx.compose.runtime.AliKj1I) objSgXstV2).eszJ2B0a();
                sFMiYaMK94T.rJCQt16(1849434622);
                Object objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(-1, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                final androidx.compose.runtime.FjjWA4N fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1849434622);
                Object objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = androidx.compose.runtime.SvaBAkIt.ivfTYNl(new Function0() { // from class: com.paytm.android.chat.ui.screen.H8UuVVi
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(IGmZk.kwniG(pGzD6265ELbhX59K, fjjWA4N2));
                        }
                    });
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                final androidx.compose.runtime.QwG7ExJ qwG7ExJ = (androidx.compose.runtime.QwG7ExJ) objSgXstV4;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1849434622);
                Object objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                    objSgXstV5 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(new Function1() { // from class: com.paytm.android.chat.ui.screen.LksRT6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return IGmZk.uGNMI(aAnYcstAXYSYCVY, qLaNltKDEszJ2B0a, fjjWA4N, fjjWA4N2, qwG7ExJ, pGzD6265ELbhX59K, (String) obj2);
                        }
                    }, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                    pGzD6265 = pGzD6265ELbhX59K;
                } else {
                    pGzD6265 = pGzD6265ELbhX59K;
                }
                final androidx.compose.runtime.FjjWA4N fjjWA4N3 = (androidx.compose.runtime.FjjWA4N) objSgXstV5;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1849434622);
                Object objSgXstV6 = sFMiYaMK94T.sgXstV();
                if (objSgXstV6 == mY3jR.eszJ2B0a()) {
                    objSgXstV6 = androidx.compose.runtime.SvaBAkIt.ivfTYNl(new Function0() { // from class: com.paytm.android.chat.ui.screen.RkdvoZ
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return IGmZk.zqwV0(pGzD6265);
                        }
                    });
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                }
                androidx.compose.runtime.QwG7ExJ qwG7ExJ2 = (androidx.compose.runtime.QwG7ExJ) objSgXstV6;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1849434622);
                Object objSgXstV7 = sFMiYaMK94T.sgXstV();
                if (objSgXstV7 == mY3jR.eszJ2B0a()) {
                    objSgXstV7 = androidx.compose.runtime.SvaBAkIt.ivfTYNl(new Function0() { // from class: com.paytm.android.chat.ui.screen.IMpOqqn
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(IGmZk.ahxwvx7(pGzD6265));
                        }
                    });
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                }
                androidx.compose.runtime.QwG7ExJ qwG7ExJ3 = (androidx.compose.runtime.QwG7ExJ) objSgXstV7;
                sFMiYaMK94T.uYRSwDm();
                aAnYcstAXYSYCVY.rjljd6i().eszJ2B0a();
                Boolean boolValueOf = Boolean.valueOf(mnnFu(qwG7ExJ3));
                androidx.compose.foundation.lazy.PGzD6265 pGzD6266 = pGzD6265;
                sFMiYaMK94T.rJCQt16(-1633490746);
                boolean z13 = (57344 & i23) == 16384;
                Object objSgXstV8 = sFMiYaMK94T.sgXstV();
                if (z13 || objSgXstV8 == mY3jR.eszJ2B0a()) {
                    objSgXstV8 = new RkdvoZ(function1, qwG7ExJ3, null);
                    sFMiYaMK94T.z3luKc(objSgXstV8);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(boolValueOf, (Function2) objSgXstV8, sFMiYaMK94T, 0);
                sFMiYaMK94T.rJCQt16(-1633490746);
                boolean z14 = (i20 & 7168) == 2048;
                Object objSgXstV9 = sFMiYaMK94T.sgXstV();
                if (z14 || objSgXstV9 == mY3jR.eszJ2B0a()) {
                    continuation = null;
                    objSgXstV9 = new IMpOqqn(messageIdToScroll, fjjWA4N3, null);
                    sFMiYaMK94T.z3luKc(objSgXstV9);
                } else {
                    continuation = null;
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(messageIdToScroll, (Function2) objSgXstV9, sFMiYaMK94T, (i20 >> 9) & 14);
                Continuation continuation3 = continuation;
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(modifier, AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
                Unit unit2 = Unit.INSTANCE;
                sFMiYa2.rJCQt16(5004770);
                boolean zMTWLV = sFMiYa2.mTWLV(kph7zx6);
                Object objSgXstV10 = sFMiYa2.sgXstV();
                if (zMTWLV || objSgXstV10 == mY3jR.eszJ2B0a()) {
                    objSgXstV10 = new PGzD6265(kph7zx6, continuation3);
                    sFMiYa2.z3luKc(objSgXstV10);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp2 = androidx.compose.ui.input.pointer.BgOcqi.zDWsfFRp(jqavhZDWsfFRp, unit2, (Function2) objSgXstV10);
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
                float f10 = 8;
                androidx.compose.foundation.layout.Q5YIo q5YIoIvfTYNl = androidx.compose.foundation.layout.Db8eU7XV.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10), 2, null);
                sFMiYa2.rJCQt16(-1224400529);
                boolean zANB31q = sFMiYa2.aNB31q(aAnYcstAXYSYCVY) | ((i21 & 896) == 256) | ((i21 & 7168) == 2048) | ((57344 & i21) == 16384) | ((i20 & 234881024) == 67108864) | ((29360128 & i20) == 8388608) | ((i20 & 1879048192) == 536870912) | ((i21 & 14) == 4) | ((i21 & 112) == 32) | ((458752 & i21) == 131072) | ((3670016 & i21) == 1048576) | ((29360128 & i21) == 8388608) | sFMiYa2.aNB31q(makeTxNotifyCallForRequestMoneyActionResponse) | ((i21 & 1879048192) == 536870912) | ((i22 & 14) == 4) | ((i22 & 112) == 32) | ((i22 & 896) == 256) | ((i22 & 7168) == 2048) | ((57344 & i22) == 16384) | ((458752 & i22) == 131072) | ((3670016 & i22) == 1048576) | ((1879048192 & i22) == 536870912) | ((i23 & 14) == 4) | ((i23 & 7168) == 2048) | ((458752 & i23) == 131072) | ((3670016 & i23) == 1048576) | ((29360128 & i23) == 8388608) | ((234881024 & i23) == 67108864) | ((1879048192 & i23) == 536870912);
                Object objSgXstV11 = sFMiYa2.sgXstV();
                if (zANB31q || objSgXstV11 == mY3jR.eszJ2B0a()) {
                    continuation2 = null;
                    z11 = false;
                    z12 = true;
                    obj = new Function1() { // from class: com.paytm.android.chat.ui.screen.PGzD6265
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return IGmZk.mbqfW(aAnYcstAXYSYCVY, onAnimationCompleted, onDownloadClick, onFileClick, deepLinkHandlerForGenericMessage, deepLinkHandler, onPayClick, onSplitClick, onSplitCardClick, onPayClickOnUpiRequestCard, onUpiReqCancelled, onMarkAsSpamClick, makeTxNotifyCallForRequestMoneyActionResponse, handleRequestMoneyActionError, onPauseBtnClick, onPlayBtnClick, onContactClick, onTaggedUserClick, onMessageLongPress, onMessageClick, onInvalidAppVersionUpdateClick, onAdminMessageClick, onPaymentMessageClick, onShareSplit, onNonSilentAdminCTAClick, onAddToContact, onInlineCTAClick, onRetryClick, openSplitRenameBottomSheet, fjjWA4N3, fjjWA4N, (androidx.compose.foundation.lazy.LksRT6) obj2);
                        }
                    };
                    aAnYcst = aAnYcstAXYSYCVY;
                    sFMiYa2.z3luKc(obj);
                } else {
                    aAnYcst = aAnYcstAXYSYCVY;
                    z11 = false;
                    z12 = true;
                    obj = objSgXstV11;
                    continuation2 = null;
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.foundation.lazy.AAnYcst.eszJ2B0a(jqavhZDWsfFRp2, pGzD6266, q5YIoIvfTYNl, true, vVpVRyOZ7qYn, null, null, false, (Function1) obj, sFMiYa2, 27648, 224);
                sFMiYa2.rJCQt16(-1633490746);
                boolean zANB31q2 = sFMiYa2.aNB31q(aAnYcst) | ((234881024 & i22) == 67108864 ? z12 : z11);
                Object objSgXstV12 = sFMiYa2.sgXstV();
                if (zANB31q2 || objSgXstV12 == mY3jR.eszJ2B0a()) {
                    function2 = onMessagesFetched;
                    objSgXstV12 = new ItX6BnZf(aAnYcst, function2, continuation2);
                    sFMiYa2.z3luKc(objSgXstV12);
                } else {
                    function2 = onMessagesFetched;
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(unit2, (Function2) objSgXstV12, sFMiYa2, 6);
                sFMiYa2.rJCQt16(-1224400529);
                boolean zANB31q3 = sFMiYa2.aNB31q(aAnYcst) | ((i20 & 458752) == 131072 ? z12 : z11) | ((i20 & 112) == 32 ? z12 : z11) | ((i23 & 896) == 256 ? z12 : z11);
                Object objSgXstV13 = sFMiYa2.sgXstV();
                if (zANB31q3 || objSgXstV13 == mY3jR.eszJ2B0a()) {
                    unit = unit2;
                    i19 = 8388608;
                    GMtmhHQ gMtmhHQ = new GMtmhHQ(aAnYcst, i10, z10, onLoading, null);
                    sFMiYa2.z3luKc(gMtmhHQ);
                    objSgXstV13 = gMtmhHQ;
                } else {
                    unit = unit2;
                    i19 = 8388608;
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(unit, (Function2) objSgXstV13, sFMiYa2, 6);
                sFMiYa2.rJCQt16(-1224400529);
                boolean zMTWLV2 = sFMiYa2.mTWLV(pGzD6266) | sFMiYa2.aNB31q(aAnYcst) | ((29360128 & i22) == i19 ? z12 : z11) | ((i23 & 112) == 32 ? z12 : z11);
                Object objSgXstV14 = sFMiYa2.sgXstV();
                if (zMTWLV2 || objSgXstV14 == mY3jR.eszJ2B0a()) {
                    ZKBAd zKBAd = new ZKBAd(stopMessageVisibilityTrace, pGzD6266, aAnYcst, onHeaderDateChanged, null);
                    sFMiYa2.z3luKc(zKBAd);
                    objSgXstV14 = zKBAd;
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(unit, (Function2) objSgXstV14, sFMiYa2, 6);
                sFMiYa2.rJCQt16(-1746271574);
                if ((
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r46v1 int
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                    */
                /*
                    Method dump skipped, instruction units count: 2477
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.ui.screen.IGmZk.nTsRtF9(androidx.compose.ui.JQAVH, boolean, com.paytm.android.chat.viewmodels.AAnYcst$RFQ3AA8, java.lang.String, Y2.GMtmhHQ, int, Y2.U080F, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function4, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function4, kotlin.jvm.functions.Function4, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function4, kotlin.jvm.functions.Function1, androidx.compose.runtime.SFMiYa, int, int, int, int):void");
            }

            public static final Unit nZaGFW(androidx.compose.ui.semantics.XR9Xco semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                androidx.compose.ui.semantics.JmXmcSi.eszJ2B0a(semantics, true);
                return Unit.INSTANCE;
            }

            public static final Unit nuVNgEgU(com.paytm.android.chat.data.models.messages.W7Cnq5.Lx1jI lx1jI, boolean z10, boolean z11, Function4 function4, Function1 function1, Function0 function0, Function2 function2, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
                lfkSI(lx1jI, z10, z11, function4, function1, function0, function2, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
                return Unit.INSTANCE;
            }

            public static final Unit o2Yc6s8(View it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                return Unit.INSTANCE;
            }

            public static final Function1 o8XBpFs(androidx.compose.runtime.FjjWA4N fjjWA4N) {
                return (Function1) fjjWA4N.getValue();
            }

            public static final Unit oG3PNj() {
                return Unit.INSTANCE;
            }

            public static final void oZuW0(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
                fjjWA4N.setValue(Boolean.valueOf(z10));
            }

            public static final boolean ouycaSm(androidx.compose.foundation.lazy.PGzD6265 pGzD6265) {
                return CollectionsKt.listOf((Object[]) new Integer[]{0, 1}).contains(Integer.valueOf(pGzD6265.rtsRj()));
            }

            public static final Unit owktvLvb(VPCChat vPCChat, List it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                vPCChat.yTL1Gt(it2);
                return Unit.INSTANCE;
            }

            public static final Unit p5ixf7A(com.paytm.android.chat.data.models.messages.W7Cnq5 w7Cnq5, Function3 function3, Function1 function1) {
                com.paytm.android.chat.data.models.messages.W7Cnq5.LNd998w lNd998w = (com.paytm.android.chat.data.models.messages.W7Cnq5.LNd998w) w7Cnq5;
                if (lNd998w.uTIfLNK0() != null) {
                    function3.invoke(lNd998w.uTIfLNK0(), "File", lNd998w.zPJpxWz());
                } else {
                    function1.invoke(new com.paytm.android.chat.data.models.messages.VI3TfJlk(lNd998w.q1ORKN().aXYSYCVY(), null, "File", lNd998w.zPJpxWz(), lNd998w.qLLw0g()));
                }
                return Unit.INSTANCE;
            }

            public static final Unit pCNha(VPCChat vPCChat, Context context, com.paytm.android.chat.data.models.messages.H8UuVVi cta, com.paytm.android.chat.data.models.messages.IMpOqqn dataBean, P2.MY3jR listener) {
                Intrinsics.checkNotNullParameter(cta, "cta");
                Intrinsics.checkNotNullParameter(dataBean, "dataBean");
                Intrinsics.checkNotNullParameter(listener, "listener");
                vPCChat.fUgw8K(context, cta, dataBean, listener);
                return Unit.INSTANCE;
            }

            public static final Unit pOWyalWZ(com.paytm.android.chat.data.models.messages.W7Cnq5.Bv3FS bv3FS, kotlinx.coroutines.QLaNltKD qLaNltKD, Function0 function0, androidx.compose.animation.core.MY3jR mY3jR) {
                if (!bv3FS.eLbhX59K() && !bv3FS.z3luKc()) {
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new I1KGSb0S(mY3jR, null), 3, null);
                }
                if (bv3FS.z3luKc() && bv3FS.egsKh()) {
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new UjGBKKw(mY3jR, null), 3, null);
                }
                function0.invoke();
                return Unit.INSTANCE;
            }

            public static final void pRC4y(androidx.compose.ui.JQAVH jqavh, final String note, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
                androidx.compose.ui.JQAVH jqavh2;
                int i12;
                final androidx.compose.ui.JQAVH jqavh3;
                Intrinsics.checkNotNullParameter(note, "note");
                androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1111296099);
                int i13 = i11 & 1;
                if (i13 != 0) {
                    i12 = i10 | 6;
                    jqavh2 = jqavh;
                } else if ((i10 & 6) == 0) {
                    jqavh2 = jqavh;
                    i12 = (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2) | i10;
                } else {
                    jqavh2 = jqavh;
                    i12 = i10;
                }
                if ((i11 & 2) != 0) {
                    i12 |= 48;
                } else if ((i10 & 48) == 0) {
                    i12 |= sFMiYaMK94T.mTWLV(note) ? 32 : 16;
                }
                if ((i12 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
                    sFMiYaMK94T.qLLw0g();
                    jqavh3 = jqavh2;
                } else {
                    jqavh3 = i13 != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh2;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1111296099, i12, -1, "com.paytm.android.chat.ui.screen.CollectIntentNote (ChatScreen.kt:914)");
                    }
                    androidx.compose.animation.HicDZW.osx7Pl0E(!n40GqHTQ(jU0WYe(sFMiYaMK94T, 0)), androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.JQAVH.eszJ2B0a, AppUtilKt.rtsRj(Kc.AAnYcst.backgroundOffset1Weak, sFMiYaMK94T, 0), null, 2, null), null, null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-183693883, true, new GU39Hcg(jqavh3, note), sFMiYaMK94T, 54), sFMiYaMK94T, 196608, 28);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
                androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.ItX6BnZf
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return IGmZk.ueK9oLv(jqavh3, note, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }

            public static final Unit pYrsb(Function1 function1, com.paytm.android.chat.data.models.messages.HicDZW hicDZW) {
                function1.invoke(hicDZW);
                return Unit.INSTANCE;
            }

            public static final Unit pe41HzYS(com.paytm.android.chat.data.models.messages.HicDZW it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                return Unit.INSTANCE;
            }

            public static final Unit pfHToxF() {
                return Unit.INSTANCE;
            }

            public static final String pjLCAo(androidx.compose.runtime.FjjWA4N fjjWA4N) {
                return (String) fjjWA4N.getValue();
            }

            /* JADX WARN: Code duplicated, block: B:156:0x031b  */
            /* JADX WARN: Code duplicated, block: B:158:0x0320  */
            /* JADX WARN: Code duplicated, block: B:160:0x0324  */
            /* JADX WARN: Code duplicated, block: B:162:0x032c  */
            /* JADX WARN: Code duplicated, block: B:163:0x032f  */
            /* JADX WARN: Code duplicated, block: B:167:0x033a  */
            /* JADX WARN: Code duplicated, block: B:168:0x033f  */
            /* JADX WARN: Code duplicated, block: B:170:0x0345  */
            /* JADX WARN: Code duplicated, block: B:172:0x034b  */
            /* JADX WARN: Code duplicated, block: B:173:0x034e  */
            /* JADX WARN: Code duplicated, block: B:177:0x0356  */
            /* JADX WARN: Code duplicated, block: B:178:0x035b  */
            /* JADX WARN: Code duplicated, block: B:180:0x0361  */
            /* JADX WARN: Code duplicated, block: B:182:0x0367  */
            /* JADX WARN: Code duplicated, block: B:183:0x036a  */
            /* JADX WARN: Code duplicated, block: B:187:0x0372  */
            /* JADX WARN: Code duplicated, block: B:188:0x0377  */
            /* JADX WARN: Code duplicated, block: B:190:0x037d  */
            /* JADX WARN: Code duplicated, block: B:192:0x0383  */
            /* JADX WARN: Code duplicated, block: B:193:0x0386  */
            /* JADX WARN: Code duplicated, block: B:197:0x0390  */
            /* JADX WARN: Code duplicated, block: B:198:0x0395  */
            /* JADX WARN: Code duplicated, block: B:200:0x039b  */
            /* JADX WARN: Code duplicated, block: B:202:0x03a1  */
            /* JADX WARN: Code duplicated, block: B:203:0x03a4  */
            /* JADX WARN: Code duplicated, block: B:207:0x03ac  */
            /* JADX WARN: Code duplicated, block: B:208:0x03b1  */
            /* JADX WARN: Code duplicated, block: B:210:0x03b7  */
            /* JADX WARN: Code duplicated, block: B:212:0x03bd  */
            /* JADX WARN: Code duplicated, block: B:213:0x03c0  */
            /* JADX WARN: Code duplicated, block: B:217:0x03ca  */
            /* JADX WARN: Code duplicated, block: B:218:0x03cf  */
            /* JADX WARN: Code duplicated, block: B:220:0x03d5  */
            /* JADX WARN: Code duplicated, block: B:222:0x03db  */
            /* JADX WARN: Code duplicated, block: B:223:0x03de  */
            /* JADX WARN: Code duplicated, block: B:225:0x03e3  */
            /* JADX WARN: Code duplicated, block: B:228:0x03eb  */
            /* JADX WARN: Code duplicated, block: B:230:0x03f0  */
            /* JADX WARN: Code duplicated, block: B:232:0x03f6  */
            /* JADX WARN: Code duplicated, block: B:234:0x03fc  */
            /* JADX WARN: Code duplicated, block: B:235:0x03ff  */
            /* JADX WARN: Code duplicated, block: B:239:0x0408  */
            /* JADX WARN: Code duplicated, block: B:240:0x040b  */
            /* JADX WARN: Code duplicated, block: B:242:0x0411  */
            /* JADX WARN: Code duplicated, block: B:244:0x0419  */
            /* JADX WARN: Code duplicated, block: B:245:0x041c  */
            /* JADX WARN: Code duplicated, block: B:248:0x0423  */
            /* JADX WARN: Code duplicated, block: B:251:0x042a  */
            /* JADX WARN: Code duplicated, block: B:252:0x042d  */
            /* JADX WARN: Code duplicated, block: B:254:0x0433  */
            /* JADX WARN: Code duplicated, block: B:256:0x043b  */
            /* JADX WARN: Code duplicated, block: B:257:0x043e  */
            /* JADX WARN: Code duplicated, block: B:260:0x0445  */
            /* JADX WARN: Code duplicated, block: B:263:0x044e  */
            /* JADX WARN: Code duplicated, block: B:265:0x0455  */
            /* JADX WARN: Code duplicated, block: B:267:0x045b  */
            /* JADX WARN: Code duplicated, block: B:269:0x0463  */
            /* JADX WARN: Code duplicated, block: B:270:0x0466  */
            /* JADX WARN: Code duplicated, block: B:274:0x046e  */
            /* JADX WARN: Code duplicated, block: B:275:0x0473  */
            /* JADX WARN: Code duplicated, block: B:277:0x0479  */
            /* JADX WARN: Code duplicated, block: B:279:0x047f  */
            /* JADX WARN: Code duplicated, block: B:280:0x0482  */
            /* JADX WARN: Code duplicated, block: B:284:0x048a  */
            /* JADX WARN: Code duplicated, block: B:285:0x048f  */
            /* JADX WARN: Code duplicated, block: B:287:0x0495  */
            /* JADX WARN: Code duplicated, block: B:289:0x049b  */
            /* JADX WARN: Code duplicated, block: B:290:0x049e  */
            /* JADX WARN: Code duplicated, block: B:294:0x04a8  */
            /* JADX WARN: Code duplicated, block: B:295:0x04ad  */
            /* JADX WARN: Code duplicated, block: B:297:0x04b3  */
            /* JADX WARN: Code duplicated, block: B:299:0x04b9  */
            /* JADX WARN: Code duplicated, block: B:300:0x04bc  */
            /* JADX WARN: Code duplicated, block: B:304:0x04c4  */
            /* JADX WARN: Code duplicated, block: B:305:0x04c9  */
            /* JADX WARN: Code duplicated, block: B:307:0x04cf  */
            /* JADX WARN: Code duplicated, block: B:309:0x04d5  */
            /* JADX WARN: Code duplicated, block: B:310:0x04d8  */
            /* JADX WARN: Code duplicated, block: B:314:0x04e0  */
            /* JADX WARN: Code duplicated, block: B:315:0x04e5  */
            /* JADX WARN: Code duplicated, block: B:317:0x04eb  */
            /* JADX WARN: Code duplicated, block: B:319:0x04f1  */
            /* JADX WARN: Code duplicated, block: B:320:0x04f4  */
            /* JADX WARN: Code duplicated, block: B:324:0x0500  */
            /* JADX WARN: Code duplicated, block: B:326:0x0507  */
            /* JADX WARN: Code duplicated, block: B:328:0x050d  */
            /* JADX WARN: Code duplicated, block: B:330:0x0513  */
            /* JADX WARN: Code duplicated, block: B:331:0x0516  */
            /* JADX WARN: Code duplicated, block: B:333:0x051b  */
            /* JADX WARN: Code duplicated, block: B:336:0x0523  */
            /* JADX WARN: Code duplicated, block: B:338:0x0528  */
            /* JADX WARN: Code duplicated, block: B:340:0x052e  */
            /* JADX WARN: Code duplicated, block: B:342:0x0534  */
            /* JADX WARN: Code duplicated, block: B:343:0x0537  */
            /* JADX WARN: Code duplicated, block: B:347:0x0540  */
            /* JADX WARN: Code duplicated, block: B:348:0x0543  */
            /* JADX WARN: Code duplicated, block: B:350:0x0549  */
            /* JADX WARN: Code duplicated, block: B:352:0x0551  */
            /* JADX WARN: Code duplicated, block: B:353:0x0554  */
            /* JADX WARN: Code duplicated, block: B:356:0x055b  */
            /* JADX WARN: Code duplicated, block: B:359:0x0562  */
            /* JADX WARN: Code duplicated, block: B:360:0x0565  */
            /* JADX WARN: Code duplicated, block: B:362:0x056b  */
            /* JADX WARN: Code duplicated, block: B:364:0x0573  */
            /* JADX WARN: Code duplicated, block: B:365:0x0576  */
            /* JADX WARN: Code duplicated, block: B:368:0x057d  */
            /* JADX WARN: Code duplicated, block: B:371:0x0584  */
            /* JADX WARN: Code duplicated, block: B:373:0x058b  */
            /* JADX WARN: Code duplicated, block: B:375:0x0591  */
            /* JADX WARN: Code duplicated, block: B:377:0x0599  */
            /* JADX WARN: Code duplicated, block: B:378:0x059c  */
            /* JADX WARN: Code duplicated, block: B:382:0x05a4  */
            /* JADX WARN: Code duplicated, block: B:383:0x05a9  */
            /* JADX WARN: Code duplicated, block: B:385:0x05af  */
            /* JADX WARN: Code duplicated, block: B:387:0x05b5  */
            /* JADX WARN: Code duplicated, block: B:388:0x05b8  */
            /* JADX WARN: Code duplicated, block: B:392:0x05c0  */
            /* JADX WARN: Code duplicated, block: B:393:0x05c5  */
            /* JADX WARN: Code duplicated, block: B:395:0x05cb  */
            /* JADX WARN: Code duplicated, block: B:397:0x05d1  */
            /* JADX WARN: Code duplicated, block: B:398:0x05d4  */
            /* JADX WARN: Code duplicated, block: B:402:0x05dc  */
            /* JADX WARN: Code duplicated, block: B:403:0x05e1  */
            /* JADX WARN: Code duplicated, block: B:405:0x05e7  */
            /* JADX WARN: Code duplicated, block: B:407:0x05ed  */
            /* JADX WARN: Code duplicated, block: B:408:0x05f0  */
            /* JADX WARN: Code duplicated, block: B:412:0x05f8  */
            /* JADX WARN: Code duplicated, block: B:414:0x05fd  */
            /* JADX WARN: Code duplicated, block: B:416:0x0601  */
            /* JADX WARN: Code duplicated, block: B:418:0x0609  */
            /* JADX WARN: Code duplicated, block: B:419:0x060c  */
            /* JADX WARN: Code duplicated, block: B:423:0x0614  */
            /* JADX WARN: Code duplicated, block: B:425:0x0619  */
            /* JADX WARN: Code duplicated, block: B:427:0x061d  */
            /* JADX WARN: Code duplicated, block: B:429:0x0625  */
            /* JADX WARN: Code duplicated, block: B:430:0x0628  */
            /* JADX WARN: Code duplicated, block: B:434:0x0630  */
            /* JADX WARN: Code duplicated, block: B:435:0x0637  */
            /* JADX WARN: Code duplicated, block: B:437:0x063f  */
            /* JADX WARN: Code duplicated, block: B:439:0x0645  */
            /* JADX WARN: Code duplicated, block: B:440:0x0648  */
            /* JADX WARN: Code duplicated, block: B:442:0x064d  */
            /* JADX WARN: Code duplicated, block: B:445:0x0653  */
            /* JADX WARN: Code duplicated, block: B:447:0x0658  */
            /* JADX WARN: Code duplicated, block: B:449:0x065c  */
            /* JADX WARN: Code duplicated, block: B:451:0x0664  */
            /* JADX WARN: Code duplicated, block: B:452:0x0667  */
            /* JADX WARN: Code duplicated, block: B:454:0x066c  */
            /* JADX WARN: Code duplicated, block: B:457:0x0673  */
            /* JADX WARN: Code duplicated, block: B:459:0x0678  */
            /* JADX WARN: Code duplicated, block: B:461:0x067c  */
            /* JADX WARN: Code duplicated, block: B:463:0x0684  */
            /* JADX WARN: Code duplicated, block: B:464:0x0687  */
            /* JADX WARN: Code duplicated, block: B:468:0x068f  */
            /* JADX WARN: Code duplicated, block: B:470:0x0694  */
            /* JADX WARN: Code duplicated, block: B:472:0x0698  */
            /* JADX WARN: Code duplicated, block: B:474:0x06a0  */
            /* JADX WARN: Code duplicated, block: B:475:0x06a3  */
            /* JADX WARN: Code duplicated, block: B:477:0x06a8  */
            /* JADX WARN: Code duplicated, block: B:480:0x06af  */
            /* JADX WARN: Code duplicated, block: B:482:0x06b4  */
            /* JADX WARN: Code duplicated, block: B:484:0x06b8  */
            /* JADX WARN: Code duplicated, block: B:486:0x06c0  */
            /* JADX WARN: Code duplicated, block: B:487:0x06c3  */
            /* JADX WARN: Code duplicated, block: B:491:0x06cb  */
            /* JADX WARN: Code duplicated, block: B:493:0x06d0  */
            /* JADX WARN: Code duplicated, block: B:495:0x06d4  */
            /* JADX WARN: Code duplicated, block: B:497:0x06dc  */
            /* JADX WARN: Code duplicated, block: B:498:0x06df  */
            /* JADX WARN: Code duplicated, block: B:502:0x06ea  */
            /* JADX WARN: Code duplicated, block: B:503:0x06ef  */
            /* JADX WARN: Code duplicated, block: B:505:0x06f5  */
            /* JADX WARN: Code duplicated, block: B:507:0x06fb  */
            /* JADX WARN: Code duplicated, block: B:508:0x06fe  */
            /* JADX WARN: Code duplicated, block: B:512:0x0706  */
            /* JADX WARN: Code duplicated, block: B:513:0x070b  */
            /* JADX WARN: Code duplicated, block: B:515:0x0711  */
            /* JADX WARN: Code duplicated, block: B:517:0x0717  */
            /* JADX WARN: Code duplicated, block: B:518:0x071a  */
            /* JADX WARN: Code duplicated, block: B:522:0x0722  */
            /* JADX WARN: Code duplicated, block: B:523:0x0727  */
            /* JADX WARN: Code duplicated, block: B:525:0x072d  */
            /* JADX WARN: Code duplicated, block: B:527:0x0733  */
            /* JADX WARN: Code duplicated, block: B:531:0x073d  */
            /* JADX WARN: Code duplicated, block: B:532:0x0742  */
            /* JADX WARN: Code duplicated, block: B:534:0x0748  */
            /* JADX WARN: Code duplicated, block: B:536:0x074e  */
            /* JADX WARN: Code duplicated, block: B:540:0x0758  */
            /* JADX WARN: Code duplicated, block: B:541:0x075d  */
            /* JADX WARN: Code duplicated, block: B:543:0x0763  */
            /* JADX WARN: Code duplicated, block: B:545:0x0769  */
            /* JADX WARN: Code duplicated, block: B:546:0x076c  */
            /* JADX WARN: Code duplicated, block: B:548:0x0771  */
            /* JADX WARN: Code duplicated, block: B:551:0x0777  */
            /* JADX WARN: Code duplicated, block: B:553:0x077c  */
            /* JADX WARN: Code duplicated, block: B:555:0x0782  */
            /* JADX WARN: Code duplicated, block: B:557:0x0788  */
            /* JADX WARN: Code duplicated, block: B:561:0x0793  */
            /* JADX WARN: Code duplicated, block: B:562:0x0796  */
            /* JADX WARN: Code duplicated, block: B:564:0x079c  */
            /* JADX WARN: Code duplicated, block: B:566:0x07a4  */
            /* JADX WARN: Code duplicated, block: B:569:0x07ab  */
            /* JADX WARN: Code duplicated, block: B:572:0x07b2  */
            /* JADX WARN: Code duplicated, block: B:573:0x07b5  */
            /* JADX WARN: Code duplicated, block: B:575:0x07bb  */
            /* JADX WARN: Code duplicated, block: B:577:0x07c3  */
            /* JADX WARN: Code duplicated, block: B:580:0x07ca  */
            /* JADX WARN: Code duplicated, block: B:583:0x07d1  */
            /* JADX WARN: Code duplicated, block: B:585:0x07d6  */
            /* JADX WARN: Code duplicated, block: B:587:0x07dc  */
            /* JADX WARN: Code duplicated, block: B:590:0x07e5  */
            /* JADX WARN: Code duplicated, block: B:593:0x07ec  */
            /* JADX WARN: Code duplicated, block: B:596:0x07f6  */
            /* JADX WARN: Code duplicated, block: B:610:0x0828  */
            /* JADX WARN: Code duplicated, block: B:612:0x082d  */
            /* JADX WARN: Code duplicated, block: B:614:0x083c  */
            /* JADX WARN: Code duplicated, block: B:616:0x084c  */
            /* JADX WARN: Code duplicated, block: B:618:0x0850  */
            /* JADX WARN: Code duplicated, block: B:620:0x085f  */
            /* JADX WARN: Code duplicated, block: B:622:0x086f  */
            /* JADX WARN: Code duplicated, block: B:624:0x0873  */
            /* JADX WARN: Code duplicated, block: B:626:0x0882  */
            /* JADX WARN: Code duplicated, block: B:628:0x0892  */
            /* JADX WARN: Code duplicated, block: B:630:0x0896  */
            /* JADX WARN: Code duplicated, block: B:632:0x08a5  */
            /* JADX WARN: Code duplicated, block: B:634:0x08b5  */
            /* JADX WARN: Code duplicated, block: B:636:0x08b9  */
            /* JADX WARN: Code duplicated, block: B:638:0x08c8  */
            /* JADX WARN: Code duplicated, block: B:640:0x08d8  */
            /* JADX WARN: Code duplicated, block: B:642:0x08dc  */
            /* JADX WARN: Code duplicated, block: B:644:0x08eb  */
            /* JADX WARN: Code duplicated, block: B:646:0x08fb  */
            /* JADX WARN: Code duplicated, block: B:648:0x08ff  */
            /* JADX WARN: Code duplicated, block: B:650:0x090e  */
            /* JADX WARN: Code duplicated, block: B:652:0x091e  */
            /* JADX WARN: Code duplicated, block: B:655:0x0926  */
            /* JADX WARN: Code duplicated, block: B:658:0x093e  */
            /* JADX WARN: Code duplicated, block: B:661:0x0963  */
            /* JADX WARN: Code duplicated, block: B:664:0x0986  */
            /* JADX WARN: Code duplicated, block: B:665:0x099c  */
            /* JADX WARN: Code duplicated, block: B:668:0x09b4  */
            /* JADX WARN: Code duplicated, block: B:669:0x09c6  */
            /* JADX WARN: Code duplicated, block: B:672:0x09de  */
            /* JADX WARN: Code duplicated, block: B:673:0x09ee  */
            /* JADX WARN: Code duplicated, block: B:676:0x0a03  */
            /* JADX WARN: Code duplicated, block: B:677:0x0a06  */
            /* JADX WARN: Code duplicated, block: B:680:0x0a0d  */
            /* JADX WARN: Code duplicated, block: B:682:0x0a13  */
            /* JADX WARN: Code duplicated, block: B:687:0x0a59  */
            /* JADX WARN: Code duplicated, block: B:690:0x0a7e  */
            /* JADX WARN: Code duplicated, block: B:693:0x0a99  */
            /* JADX WARN: Code duplicated, block: B:694:0x0aa8  */
            /* JADX WARN: Code duplicated, block: B:697:0x0abf  */
            /* JADX WARN: Code duplicated, block: B:700:0x0adb  */
            /* JADX WARN: Code duplicated, block: B:701:0x0add  */
            /* JADX WARN: Code duplicated, block: B:704:0x0ae4  */
            /* JADX WARN: Code duplicated, block: B:706:0x0aea  */
            /* JADX WARN: Code duplicated, block: B:709:0x0b0e  */
            /* JADX WARN: Code duplicated, block: B:710:0x0b19  */
            /* JADX WARN: Code duplicated, block: B:713:0x0b2e  */
            /* JADX WARN: Code duplicated, block: B:716:0x0b4e  */
            /* JADX WARN: Code duplicated, block: B:719:0x0b6c  */
            /* JADX WARN: Code duplicated, block: B:722:0x0bbf  */
            /* JADX WARN: Code duplicated, block: B:725:0x0bcb  */
            /* JADX WARN: Code duplicated, block: B:726:0x0bcf  */
            /* JADX WARN: Code duplicated, block: B:729:0x0bf0  */
            /* JADX WARN: Code duplicated, block: B:731:0x0bfe  */
            /* JADX WARN: Code duplicated, block: B:734:0x0c2c  */
            /* JADX WARN: Code duplicated, block: B:737:0x0cff  */
            /* JADX WARN: Code duplicated, block: B:741:0x0d16  */
            /* JADX WARN: Code duplicated, block: B:743:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Type inference failed for: r4v30 */
            /* JADX WARN: Type inference failed for: r4v31, types: [androidx.compose.runtime.KeEzd6Yp, java.lang.Object, kotlin.coroutines.Continuation] */
            /* JADX WARN: Type inference failed for: r4v44 */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:734:0x0c2c
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            public static final void pv6OM(final Y2.W7Cnq5 r70, final com.paytm.android.chat.viewmodels.AAnYcst.MY3jR r71, final com.paytm.android.chat.viewmodels.AAnYcst.RFQ3AA8 r72, final androidx.compose.material.VaiTyLF r73, final kotlin.jvm.functions.Function1 r74, final kotlin.jvm.functions.Function0 r75, final kotlin.jvm.functions.Function3 r76, final kotlin.jvm.functions.Function1 r77, final kotlin.jvm.functions.Function1 r78, final kotlin.jvm.functions.Function3 r79, final kotlin.jvm.functions.Function1 r80, final kotlin.jvm.functions.Function2 r81, final kotlin.jvm.functions.Function1 r82, final kotlin.jvm.functions.Function1 r83, final kotlin.jvm.functions.Function1 r84, final kotlin.jvm.functions.Function1 r85, kotlin.jvm.functions.Function0 r86, kotlin.jvm.functions.Function2 r87, kotlin.jvm.functions.Function2 r88, kotlin.jvm.functions.Function1 r89, kotlin.jvm.functions.Function0 r90, final kotlin.jvm.functions.Function0 r91, final kotlin.jvm.functions.Function1 r92, kotlin.jvm.functions.Function1 r93, kotlin.jvm.functions.Function0 r94, final kotlin.jvm.functions.Function2 r95, final kotlin.jvm.functions.Function1 r96, final kotlin.jvm.functions.Function1 r97, final kotlin.jvm.functions.Function3 r98, final kotlin.jvm.functions.Function4 r99, final kotlin.jvm.functions.Function3 r100, final kotlin.jvm.functions.Function4 r101, final kotlin.jvm.functions.Function4 r102, final kotlin.jvm.functions.Function0 r103, final kotlin.jvm.functions.Function0 r104, final kotlin.jvm.functions.Function1 r105, final kotlin.jvm.functions.Function1 r106, final kotlin.jvm.functions.Function1 r107, final kotlin.jvm.functions.Function0 r108, final kotlin.jvm.functions.Function0 r109, final kotlin.jvm.functions.Function0 r110, final kotlin.jvm.functions.Function1 r111, final kotlin.jvm.functions.Function1 r112, final kotlin.jvm.functions.Function1 r113, final kotlin.jvm.functions.Function1 r114, final kotlin.jvm.functions.Function1 r115, final kotlin.jvm.functions.Function0 r116, final kotlin.jvm.functions.Function1 r117, final kotlin.jvm.functions.Function1 r118, final kotlin.jvm.functions.Function2 r119, final kotlin.jvm.functions.Function4 r120, final kotlin.jvm.functions.Function1 r121, final kotlin.jvm.functions.Function0 r122, final kotlin.jvm.functions.Function0 r123, final kotlin.jvm.functions.Function0 r124, androidx.compose.runtime.SFMiYa r125, final int r126, final int r127, final int r128, final int r129, final int r130, final int r131, final int r132, final int r133) {
                /*
                    Method dump skipped, instruction units count: 3476
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.ui.screen.IGmZk.pv6OM(Y2.W7Cnq5, com.paytm.android.chat.viewmodels.AAnYcst$MY3jR, com.paytm.android.chat.viewmodels.AAnYcst$RFQ3AA8, androidx.compose.material.VaiTyLF, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function4, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function4, kotlin.jvm.functions.Function4, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function4, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.SFMiYa, int, int, int, int, int, int, int, int):void");
            }

            public static final void pwNLHN6(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
                fjjWA4N.setValue(Boolean.valueOf(z10));
            }

            public static final Unit q621agW(VPCChat vPCChat, Function1 function1, Function3 function3, Function0 function0, Function3 function4, Function1 function2, Function1 function5, Function1 function6, Function1 function7, Function0 function8, Function3 function9, Function0 function10, Function2 function11, Function1 function12, Function4 function13, Function0 function14, Function1 function15, Function1 function16, Function2 function17, Function1 function18, Function0 function19, Function0 function20, Function0 function21, Function1 function22, Function1 function23, Function1 function24, Function1 function25, Function1 function26, Function1 function27, Function1 function28, Function2 function29, Function4 function30, Function1 function31, Function0 function32, Function0 function33, int i10, int i11, int i12, int i13, androidx.compose.runtime.SFMiYa sFMiYa, int i14) {
                e0iijGfH(vPCChat, function1, function3, function0, function4, function2, function5, function6, function7, function8, function9, function10, function11, function12, function13, function14, function15, function16, function17, function18, function19, function20, function21, function22, function23, function24, function25, function26, function27, function28, function29, function30, function31, function32, function33, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), androidx.compose.runtime.FOuNY.eszJ2B0a(i11), androidx.compose.runtime.FOuNY.eszJ2B0a(i12), androidx.compose.runtime.FOuNY.eszJ2B0a(i13));
                return Unit.INSTANCE;
            }

            public static final com.paytm.android.chat.viewmodels.AAnYcst.MY3jR qTUhfZ(androidx.compose.runtime.FjjWA4N fjjWA4N) {
                return (com.paytm.android.chat.viewmodels.AAnYcst.MY3jR) fjjWA4N.getValue();
            }

            public static final Unit r1Qlf(VPCChat vPCChat, String it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                vPCChat.wF4dOnYr(it2);
                return Unit.INSTANCE;
            }

            public static final Unit r5PETn(String it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                return Unit.INSTANCE;
            }

            public static final boolean rD35B(androidx.compose.runtime.FjjWA4N fjjWA4N) {
                return ((Boolean) fjjWA4N.getValue()).booleanValue();
            }

            public static final Unit rE2D9ww(Y2.W7Cnq5 w7Cnq5, com.paytm.android.chat.viewmodels.AAnYcst.MY3jR mY3jR, com.paytm.android.chat.viewmodels.AAnYcst.RFQ3AA8 rfq3aa8, androidx.compose.material.VaiTyLF vaiTyLF, Function1 function1, Function0 function0, Function3 function3, Function1 function2, Function1 function4, Function3 function5, Function1 function6, Function2 function7, Function1 function8, Function1 function9, Function1 function10, Function1 function11, Function0 function12, Function2 function13, Function2 function14, Function1 function15, Function0 function16, Function0 function17, Function1 function18, Function1 function19, Function0 function20, Function2 function21, Function1 function22, Function1 function23, Function3 function24, Function4 function25, Function3 function26, Function4 function27, Function4 function28, Function0 function29, Function0 function30, Function1 function31, Function1 function32, Function1 function33, Function0 function34, Function0 function35, Function0 function36, Function1 function37, Function1 function38, Function1 function39, Function1 function40, Function1 function41, Function0 function42, Function1 function43, Function1 function44, Function2 function45, Function4 function46, Function1 function47, Function0 function48, Function0 function49, Function0 function50, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, androidx.compose.runtime.SFMiYa sFMiYa, int i18) {
                pv6OM(w7Cnq5, mY3jR, rfq3aa8, vaiTyLF, function1, function0, function3, function2, function4, function5, function6, function7, function8, function9, function10, function11, function12, function13, function14, function15, function16, function17, function18, function19, function20, function21, function22, function23, function24, function25, function26, function27, function28, function29, function30, function31, function32, function33, function34, function35, function36, function37, function38, function39, function40, function41, function42, function43, function44, function45, function46, function47, function48, function49, function50, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), androidx.compose.runtime.FOuNY.eszJ2B0a(i11), androidx.compose.runtime.FOuNY.eszJ2B0a(i12), androidx.compose.runtime.FOuNY.eszJ2B0a(i13), androidx.compose.runtime.FOuNY.eszJ2B0a(i14), androidx.compose.runtime.FOuNY.eszJ2B0a(i15), i16, i17);
                return Unit.INSTANCE;
            }

            public static final Unit rFPiQv6(boolean z10, androidx.compose.material.HUx1xD hUx1xD, Function2 function2, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
                xtQACAHT(z10, hUx1xD, function2, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
                return Unit.INSTANCE;
            }

            public static final Unit rGuJugJ(Function1 function1) {
                function1.invoke("-1");
                return Unit.INSTANCE;
            }

            public static final String rJZoEBN(androidx.compose.runtime.FjjWA4N fjjWA4N) {
                return (String) fjjWA4N.getValue();
            }

            public static final Unit rOicYIrx(Function1 function1, com.paytm.android.chat.data.models.messages.HicDZW hicDZW) {
                function1.invoke(hicDZW);
                return Unit.INSTANCE;
            }

            public static final fxz8mb.SFMiYa rjEcYLh(com.paytm.android.chat.data.models.messages.W7Cnq5.Bv3FS bv3FS, androidx.compose.animation.core.MY3jR mY3jR, androidx.compose.animation.core.MY3jR mY3jR2, fxz8mb.LNd998w remember) {
                Intrinsics.checkNotNullParameter(remember, "$this$remember");
                return fxz8mb.SFMiYa.aXYSYCVY(fxz8mb.U080F.eszJ2B0a(!bv3FS.eLbhX59K() ? MathKt.roundToInt(((Number) mY3jR.uYRSwDm()).floatValue()) : 0, MathKt.roundToInt(((Number) mY3jR2.uYRSwDm()).floatValue())));
            }

            public static final Unit roOlr(Function1 function1, com.paytm.android.chat.data.models.messages.W7Cnq5.Bv3FS bv3FS) {
                String strOsx7Pl0E;
                String string = bv3FS.zPJpxWz().toString();
                String strIvfTYNl = bv3FS.ivfTYNl();
                String strUYRSwDm = bv3FS.uYRSwDm();
                C2.W7Cnq5 w7Cnq5RJCQt16 = bv3FS.rJCQt16();
                if (w7Cnq5RJCQt16 == null || (strOsx7Pl0E = w7Cnq5RJCQt16.osx7Pl0E()) == null) {
                    strOsx7Pl0E = "";
                }
                function1.invoke(new Y2.VI3TfJlk.LNd998w(string, strIvfTYNl, strUYRSwDm, strOsx7Pl0E));
                return Unit.INSTANCE;
            }

            public static final com.paytm.android.chat.ui.utils.JQAVH rxiMtKDl(androidx.compose.runtime.FjjWA4N fjjWA4N) {
                return (com.paytm.android.chat.ui.utils.JQAVH) fjjWA4N.getValue();
            }

            public static final void sxIF4R1(androidx.compose.runtime.FjjWA4N fjjWA4N, Y2.IMpOqqn iMpOqqn) {
                fjjWA4N.setValue(iMpOqqn);
            }

            public static final Unit t6NhO2(Function1 function1, com.paytm.android.chat.data.models.messages.HicDZW hicDZW) {
                function1.invoke(hicDZW);
                return Unit.INSTANCE;
            }

            public static final Unit tF6en9aP(VPCChat vPCChat, Function1 function1, String str, String str2) {
                if (str != null) {
                    vPCChat.c7h0nDNJ(str2, "Secondary CTA");
                    function1.invoke(str);
                }
                return Unit.INSTANCE;
            }

            public static final Unit tLvuDX9(VPCChat vPCChat) {
                vPCChat.v5dmPkk("Chat");
                return Unit.INSTANCE;
            }

            public static final Y2.IMpOqqn tV9jQB5(androidx.compose.runtime.FjjWA4N fjjWA4N) {
                return (Y2.IMpOqqn) fjjWA4N.getValue();
            }

            public static final Unit uGNMI(androidx.paging.compose.AAnYcst aAnYcst, kotlinx.coroutines.QLaNltKD qLaNltKD, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.runtime.FjjWA4N fjjWA4N2, androidx.compose.runtime.QwG7ExJ qwG7ExJ, androidx.compose.foundation.lazy.PGzD6265 pGzD6265, String id2) {
                Intrinsics.checkNotNullParameter(id2, "id");
                gUh8W(fjjWA4N, id2);
                if (!Intrinsics.areEqual(id2, "-1")) {
                    int iVX83xAS8 = vX83xAS8(aAnYcst, id2);
                    eGN7m5(fjjWA4N2, iVX83xAS8);
                    if (iVX83xAS8 != -1 && !eeGvX4e(qwG7ExJ)) {
                        kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new Qq2TyU2J(pGzD6265, iVX83xAS8, null), 3, null);
                    }
                }
                return Unit.INSTANCE;
            }

            public static final Unit ueK9oLv(androidx.compose.ui.JQAVH jqavh, String str, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
                pRC4y(jqavh, str, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
                return Unit.INSTANCE;
            }

            public static final Unit vBYu1(VPCChat vPCChat) {
                vPCChat.pShAnnp();
                return Unit.INSTANCE;
            }

            public static final int vX83xAS8(androidx.paging.compose.AAnYcst lazyPagingItems, String uniqueId) {
                Object next;
                Intrinsics.checkNotNullParameter(lazyPagingItems, "lazyPagingItems");
                Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
                List listIvfTYNl = lazyPagingItems.oZ7qYn().ivfTYNl();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listIvfTYNl) {
                    if (obj instanceof com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst) {
                        arrayList.add(obj);
                    }
                }
                Iterator it2 = arrayList.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!Intrinsics.areEqual(uniqueId, ((com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst) next).zDWsfFRp().zPJpxWz()));
                com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst aAnYcst = (com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst) next;
                if (aAnYcst != null) {
                    return listIvfTYNl.indexOf(aAnYcst);
                }
                return -1;
            }

            public static final void vY04b(final com.paytm.android.chat.data.models.messages.HicDZW pagingItem, final boolean z10, final boolean z11, final String messageIdToHighLight, final Function1 onAnimationCompleted, Function1 onDownloadClick, Function3 onFileClick, final Function2 deepLinkHandlerForGenericMessage, final Function1 deepLinkHandler, final Function1 onPayClick, final Function1 onSplitClick, final Function1 onSplitCardClick, final Function3 onPayClickOnUpiRequestCard, final Function4 onUpiReqCancelled, final Function3 onMarkAsSpamClick, final Function4 makeTxNotifyCallForRequestMoneyActionResponse, final Function4 handleRequestMoneyActionError, final Function0 onPauseBtnClick, final Function3 onPlayBtnClick, final Function1 onContactClick, final Function1 onTaggedUserClick, final Function1 onMessageLongPress, final Function1 onMessageClick, Function0 onInvalidAppVersionUpdateClick, final Function1 onReplyMessageClick, final Function1 onAdminMessageClick, final Function1 onPaymentMessageClick, final Function1 onShareSplit, final Function1 onNonSilentAdminCTAClick, final Function1 onAddToContact, final Function2 onInlineCTAClick, final Function4 onRetryClick, final Function1 openSplitRenameBottomSheet, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11, final int i12, final int i13) {
                int i14;
                int i15;
                int i16;
                int i17;
                androidx.compose.runtime.SFMiYa sFMiYa2;
                final Function3 function3;
                final Function1 function1;
                final Function0 function0;
                Intrinsics.checkNotNullParameter(pagingItem, "pagingItem");
                Intrinsics.checkNotNullParameter(messageIdToHighLight, "messageIdToHighLight");
                Intrinsics.checkNotNullParameter(onAnimationCompleted, "onAnimationCompleted");
                Intrinsics.checkNotNullParameter(onDownloadClick, "onDownloadClick");
                Intrinsics.checkNotNullParameter(onFileClick, "onFileClick");
                Intrinsics.checkNotNullParameter(deepLinkHandlerForGenericMessage, "deepLinkHandlerForGenericMessage");
                Intrinsics.checkNotNullParameter(deepLinkHandler, "deepLinkHandler");
                Intrinsics.checkNotNullParameter(onPayClick, "onPayClick");
                Intrinsics.checkNotNullParameter(onSplitClick, "onSplitClick");
                Intrinsics.checkNotNullParameter(onSplitCardClick, "onSplitCardClick");
                Intrinsics.checkNotNullParameter(onPayClickOnUpiRequestCard, "onPayClickOnUpiRequestCard");
                Intrinsics.checkNotNullParameter(onUpiReqCancelled, "onUpiReqCancelled");
                Intrinsics.checkNotNullParameter(onMarkAsSpamClick, "onMarkAsSpamClick");
                Intrinsics.checkNotNullParameter(makeTxNotifyCallForRequestMoneyActionResponse, "makeTxNotifyCallForRequestMoneyActionResponse");
                Intrinsics.checkNotNullParameter(handleRequestMoneyActionError, "handleRequestMoneyActionError");
                Intrinsics.checkNotNullParameter(onPauseBtnClick, "onPauseBtnClick");
                Intrinsics.checkNotNullParameter(onPlayBtnClick, "onPlayBtnClick");
                Intrinsics.checkNotNullParameter(onContactClick, "onContactClick");
                Intrinsics.checkNotNullParameter(onTaggedUserClick, "onTaggedUserClick");
                Intrinsics.checkNotNullParameter(onMessageLongPress, "onMessageLongPress");
                Intrinsics.checkNotNullParameter(onMessageClick, "onMessageClick");
                Intrinsics.checkNotNullParameter(onInvalidAppVersionUpdateClick, "onInvalidAppVersionUpdateClick");
                Intrinsics.checkNotNullParameter(onReplyMessageClick, "onReplyMessageClick");
                Intrinsics.checkNotNullParameter(onAdminMessageClick, "onAdminMessageClick");
                Intrinsics.checkNotNullParameter(onPaymentMessageClick, "onPaymentMessageClick");
                Intrinsics.checkNotNullParameter(onShareSplit, "onShareSplit");
                Intrinsics.checkNotNullParameter(onNonSilentAdminCTAClick, "onNonSilentAdminCTAClick");
                Intrinsics.checkNotNullParameter(onAddToContact, "onAddToContact");
                Intrinsics.checkNotNullParameter(onInlineCTAClick, "onInlineCTAClick");
                Intrinsics.checkNotNullParameter(onRetryClick, "onRetryClick");
                Intrinsics.checkNotNullParameter(openSplitRenameBottomSheet, "openSplitRenameBottomSheet");
                androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1992839999);
                if ((i10 & 6) == 0) {
                    i14 = i10 | (sFMiYaMK94T.mTWLV(pagingItem) ? 4 : 2);
                } else {
                    i14 = i10;
                }
                if ((i10 & 48) == 0) {
                    i14 |= sFMiYaMK94T.rtsRj(z10) ? 32 : 16;
                }
                if ((i10 & 384) == 0) {
                    i14 |= sFMiYaMK94T.rtsRj(z11) ? 256 : 128;
                }
                int i18 = i10 & 3072;
                int i19 = RedirectTrail.MAX_SERIALIZED_LEN;
                if (i18 == 0) {
                    i14 |= sFMiYaMK94T.mTWLV(messageIdToHighLight) ? 2048 : 1024;
                }
                if ((i10 & 24576) == 0) {
                    i14 |= sFMiYaMK94T.aNB31q(onAnimationCompleted) ? 16384 : 8192;
                }
                if ((i10 & 196608) == 0) {
                    i14 |= sFMiYaMK94T.aNB31q(onDownloadClick) ? 131072 : 65536;
                }
                if ((i10 & 1572864) == 0) {
                    i14 |= sFMiYaMK94T.aNB31q(onFileClick) ? 1048576 : 524288;
                }
                if ((i10 & 12582912) == 0) {
                    i14 |= sFMiYaMK94T.aNB31q(deepLinkHandlerForGenericMessage) ? 8388608 : 4194304;
                }
                if ((i10 & 100663296) == 0) {
                    i14 |= sFMiYaMK94T.aNB31q(deepLinkHandler) ? 67108864 : 33554432;
                }
                if ((i10 & 805306368) == 0) {
                    i14 |= sFMiYaMK94T.aNB31q(onPayClick) ? 536870912 : 268435456;
                }
                int i20 = i14;
                if ((i11 & 6) == 0) {
                    i15 = i11 | (sFMiYaMK94T.aNB31q(onSplitClick) ? 4 : 2);
                } else {
                    i15 = i11;
                }
                if ((i11 & 48) == 0) {
                    i15 |= sFMiYaMK94T.aNB31q(onSplitCardClick) ? 32 : 16;
                }
                if ((i11 & 384) == 0) {
                    i15 |= sFMiYaMK94T.aNB31q(onPayClickOnUpiRequestCard) ? 256 : 128;
                }
                if ((i11 & 3072) == 0) {
                    i15 |= sFMiYaMK94T.aNB31q(onUpiReqCancelled) ? 2048 : 1024;
                }
                if ((i11 & 24576) == 0) {
                    i15 |= sFMiYaMK94T.aNB31q(onMarkAsSpamClick) ? 16384 : 8192;
                }
                if ((i11 & 196608) == 0) {
                    i15 |= sFMiYaMK94T.aNB31q(makeTxNotifyCallForRequestMoneyActionResponse) ? 131072 : 65536;
                }
                if ((1572864 & i11) == 0) {
                    i15 |= sFMiYaMK94T.aNB31q(handleRequestMoneyActionError) ? 1048576 : 524288;
                }
                if ((i11 & 12582912) == 0) {
                    i15 |= sFMiYaMK94T.aNB31q(onPauseBtnClick) ? 8388608 : 4194304;
                }
                if ((i11 & 100663296) == 0) {
                    i15 |= sFMiYaMK94T.aNB31q(onPlayBtnClick) ? 67108864 : 33554432;
                }
                int i21 = i15;
                if ((i12 & 6) == 0) {
                    i16 = i12 | (sFMiYaMK94T.aNB31q(onTaggedUserClick) ? 4 : 2);
                } else {
                    i16 = i12;
                }
                if ((i12 & 48) == 0) {
                    i16 |= sFMiYaMK94T.aNB31q(onMessageLongPress) ? 32 : 16;
                }
                if ((i12 & 384) == 0) {
                    i16 |= sFMiYaMK94T.aNB31q(onMessageClick) ? 256 : 128;
                }
                if ((i12 & 3072) == 0) {
                    if (sFMiYaMK94T.aNB31q(onInvalidAppVersionUpdateClick)) {
                        i19 = 2048;
                    }
                    i16 |= i19;
                }
                if ((i12 & 24576) == 0) {
                    i16 |= sFMiYaMK94T.aNB31q(onReplyMessageClick) ? 16384 : 8192;
                }
                if ((i12 & 196608) == 0) {
                    i16 |= sFMiYaMK94T.aNB31q(onAdminMessageClick) ? 131072 : 65536;
                }
                if ((i12 & 1572864) == 0) {
                    i16 |= sFMiYaMK94T.aNB31q(onPaymentMessageClick) ? 1048576 : 524288;
                }
                if ((i12 & 12582912) == 0) {
                    i16 |= sFMiYaMK94T.aNB31q(onShareSplit) ? 8388608 : 4194304;
                }
                if ((i12 & 100663296) == 0) {
                    i16 |= sFMiYaMK94T.aNB31q(onNonSilentAdminCTAClick) ? 67108864 : 33554432;
                }
                if ((i12 & 805306368) == 0) {
                    i16 |= sFMiYaMK94T.aNB31q(onAddToContact) ? 536870912 : 268435456;
                }
                if ((i13 & 6) == 0) {
                    i17 = i13 | (sFMiYaMK94T.aNB31q(onInlineCTAClick) ? 4 : 2);
                } else {
                    i17 = i13;
                }
                if ((i13 & 48) == 0) {
                    i17 |= sFMiYaMK94T.aNB31q(onRetryClick) ? 32 : 16;
                }
                if ((i13 & 384) == 0) {
                    i17 |= sFMiYaMK94T.aNB31q(openSplitRenameBottomSheet) ? 256 : 128;
                }
                int i22 = i17;
                if ((i20 & 306783379) == 306783378 && (38347923 & i21) == 38347922 && (i16 & 306783379) == 306783378 && (i22 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
                    sFMiYaMK94T.qLLw0g();
                    function3 = onFileClick;
                    function0 = onInvalidAppVersionUpdateClick;
                    sFMiYa2 = sFMiYaMK94T;
                    function1 = onDownloadClick;
                } else {
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1992839999, i20, i21, "com.paytm.android.chat.ui.screen.Message (ChatScreen.kt:1250)");
                    }
                    Boolean bool = Boolean.FALSE;
                    sFMiYaMK94T.rJCQt16(1849434622);
                    Object objSgXstV = sFMiYaMK94T.sgXstV();
                    androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.screen.UjGBKKw
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Boolean.valueOf(IGmZk.i8UtiT(((Boolean) obj).booleanValue()));
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.material.HUx1xD hUx1xDDUI84 = androidx.compose.material.FtzTzIH2.dUI84(bool, null, (Function1) objSgXstV, sFMiYaMK94T, 390, 2);
                    if (pagingItem instanceof com.paytm.android.chat.data.models.messages.HicDZW.MY3jR) {
                        sFMiYaMK94T.rJCQt16(639039601);
                        com.paytm.android.chat.data.models.messages.HicDZW.MY3jR mY3jR2 = (com.paytm.android.chat.data.models.messages.HicDZW.MY3jR) pagingItem;
                        sFMiYaMK94T.sVizei(436256601, mY3jR2.eszJ2B0a());
                        com.paytm.android.chat.ui.components.message.QChIE25g.eLbhX59K(mY3jR2.eszJ2B0a(), 0L, false, sFMiYaMK94T, 0, 6);
                        sFMiYaMK94T.gOqrBax();
                        sFMiYaMK94T.uYRSwDm();
                        function3 = onFileClick;
                        function0 = onInvalidAppVersionUpdateClick;
                        sFMiYa2 = sFMiYaMK94T;
                        function1 = onDownloadClick;
                    } else {
                        if (!(pagingItem instanceof com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst)) {
                            sFMiYaMK94T.rJCQt16(436276379);
                            sFMiYaMK94T.uYRSwDm();
                            throw new NoWhenBranchMatchedException();
                        }
                        sFMiYaMK94T.rJCQt16(639871331);
                        com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst aAnYcst = (com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst) pagingItem;
                        final com.paytm.android.chat.data.models.messages.W7Cnq5 w7Cnq5ZDWsfFRp = aAnYcst.zDWsfFRp();
                        if (w7Cnq5ZDWsfFRp instanceof com.paytm.android.chat.data.models.messages.W7Cnq5.NUIvmoc) {
                            sFMiYaMK94T.rJCQt16(639325266);
                            xtQACAHT(false, hUx1xDDUI84, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(644311846, true, new Gyx10a(pagingItem, w7Cnq5ZDWsfFRp, z10, messageIdToHighLight, onTaggedUserClick, onReplyMessageClick, onMessageLongPress), sFMiYaMK94T, 54), sFMiYaMK94T, 390, 0);
                            sFMiYa2 = sFMiYaMK94T;
                            sFMiYa2.uYRSwDm();
                        } else {
                            sFMiYa2 = sFMiYaMK94T;
                            if (w7Cnq5ZDWsfFRp instanceof com.paytm.android.chat.data.models.messages.W7Cnq5.MY3jR) {
                                sFMiYa2.rJCQt16(640445761);
                                xtQACAHT(false, hUx1xDDUI84, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1696232483, true, new NUIvmoc(w7Cnq5ZDWsfFRp, z10, onAdminMessageClick), sFMiYa2, 54), sFMiYa2, 390, 0);
                                sFMiYa2.uYRSwDm();
                            } else {
                                if (w7Cnq5ZDWsfFRp instanceof com.paytm.android.chat.data.models.messages.W7Cnq5.JQAVH) {
                                    sFMiYa2.rJCQt16(640884380);
                                    xtQACAHT(false, hUx1xDDUI84, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2009800286, true, new O5Z56VT6(w7Cnq5ZDWsfFRp, z10, onNonSilentAdminCTAClick), sFMiYa2, 54), sFMiYa2, 390, 0);
                                    sFMiYa2.uYRSwDm();
                                    function1 = onDownloadClick;
                                    function3 = onFileClick;
                                    function0 = onInvalidAppVersionUpdateClick;
                                    sFMiYa2 = sFMiYa2;
                                } else if (w7Cnq5ZDWsfFRp instanceof com.paytm.android.chat.data.models.messages.W7Cnq5.XbU7b) {
                                    sFMiYa2.rJCQt16(641385309);
                                    androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1420865759, true, new AXWzg4r(w7Cnq5ZDWsfFRp, pagingItem, z10, messageIdToHighLight, onDownloadClick, onFileClick, onMessageLongPress, onReplyMessageClick), sFMiYa2, 54);
                                    sFMiYa2 = sFMiYa2;
                                    xtQACAHT(false, hUx1xDDUI84, mY3jRIvfTYNl, sFMiYa2, 390, 0);
                                    sFMiYa2.uYRSwDm();
                                } else {
                                    sFMiYa2 = sFMiYa2;
                                    if (w7Cnq5ZDWsfFRp instanceof com.paytm.android.chat.data.models.messages.W7Cnq5.N1vNRFSd) {
                                        sFMiYa2.rJCQt16(643881243);
                                        xtQACAHT(false, hUx1xDDUI84, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(831931232, true, new JmXmcSi(w7Cnq5ZDWsfFRp, z10, deepLinkHandlerForGenericMessage), sFMiYa2, 54), sFMiYa2, 390, 0);
                                        sFMiYa2.uYRSwDm();
                                    } else if (w7Cnq5ZDWsfFRp instanceof com.paytm.android.chat.data.models.messages.W7Cnq5.HicDZW) {
                                        sFMiYa2.rJCQt16(644322931);
                                        xtQACAHT(false, hUx1xDDUI84, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(242996705, true, new Jg4Z0Io9(w7Cnq5ZDWsfFRp, z10, deepLinkHandler), sFMiYa2, 54), sFMiYa2, 390, 0);
                                        sFMiYa2.uYRSwDm();
                                    } else {
                                        if (w7Cnq5ZDWsfFRp instanceof com.paytm.android.chat.data.models.messages.W7Cnq5.Bv3FS) {
                                            sFMiYa2.rJCQt16(644823612);
                                            function1 = onDownloadClick;
                                            function3 = onFileClick;
                                            androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl2 = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-345937822, true, new XR9Xco(w7Cnq5ZDWsfFRp, z11, z10, messageIdToHighLight, onAnimationCompleted, onPayClick, onSplitClick, onReplyMessageClick, onPaymentMessageClick), sFMiYa2, 54);
                                            sFMiYa2 = sFMiYa2;
                                            xtQACAHT(false, hUx1xDDUI84, mY3jRIvfTYNl2, sFMiYa2, 390, 0);
                                            sFMiYa2.uYRSwDm();
                                        } else {
                                            function3 = onFileClick;
                                            function1 = onDownloadClick;
                                            if (w7Cnq5ZDWsfFRp instanceof com.paytm.android.chat.data.models.messages.W7Cnq5.AAnYcst) {
                                                sFMiYa2.rJCQt16(645840660);
                                                androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl3 = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-934872349, true, new H8UuVVi(w7Cnq5ZDWsfFRp, messageIdToHighLight, onPauseBtnClick, z10, onReplyMessageClick, onMessageLongPress, pagingItem, onPlayBtnClick), sFMiYa2, 54);
                                                sFMiYa2 = sFMiYa2;
                                                xtQACAHT(false, hUx1xDDUI84, mY3jRIvfTYNl3, sFMiYa2, 390, 0);
                                                sFMiYa2.uYRSwDm();
                                            } else if (w7Cnq5ZDWsfFRp instanceof com.paytm.android.chat.data.models.messages.W7Cnq5.RFQ3AA8) {
                                                sFMiYa2.rJCQt16(647201436);
                                                sFMiYa2.rJCQt16(5004770);
                                                boolean zMTWLV = sFMiYa2.mTWLV(aAnYcst);
                                                Object objSgXstV2 = sFMiYa2.sgXstV();
                                                if (zMTWLV || objSgXstV2 == mY3jR.eszJ2B0a()) {
                                                    objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.screen.ZQB7k
                                                        @Override // kotlin.jvm.functions.Function0
                                                        public final Object invoke() {
                                                            return IGmZk.vZ7b2(onMessageLongPress, pagingItem);
                                                        }
                                                    };
                                                    sFMiYa2.z3luKc(objSgXstV2);
                                                }
                                                Function0 function2 = (Function0) objSgXstV2;
                                                sFMiYa2.uYRSwDm();
                                                sFMiYa2.rJCQt16(5004770);
                                                boolean zMTWLV2 = sFMiYa2.mTWLV(aAnYcst);
                                                Object objSgXstV3 = sFMiYa2.sgXstV();
                                                if (zMTWLV2 || objSgXstV3 == mY3jR.eszJ2B0a()) {
                                                    objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.TPlO3
                                                        @Override // kotlin.jvm.functions.Function0
                                                        public final Object invoke() {
                                                            return IGmZk.hk3cm(onReplyMessageClick);
                                                        }
                                                    };
                                                    sFMiYa2.z3luKc(objSgXstV3);
                                                }
                                                sFMiYa2.uYRSwDm();
                                                androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl4 = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1523806876, true, new LksRT6(w7Cnq5ZDWsfFRp, z10, messageIdToHighLight, function2, (Function0) objSgXstV3, onAddToContact), sFMiYa2, 54);
                                                sFMiYa2 = sFMiYa2;
                                                xtQACAHT(false, hUx1xDDUI84, mY3jRIvfTYNl4, sFMiYa2, 390, 0);
                                                sFMiYa2.uYRSwDm();
                                            } else if (w7Cnq5ZDWsfFRp instanceof com.paytm.android.chat.data.models.messages.W7Cnq5.LNd998w) {
                                                sFMiYa2.rJCQt16(648460501);
                                                sFMiYa2.rJCQt16(5004770);
                                                boolean zMTWLV3 = sFMiYa2.mTWLV(aAnYcst);
                                                Object objSgXstV4 = sFMiYa2.sgXstV();
                                                if (zMTWLV3 || objSgXstV4 == mY3jR.eszJ2B0a()) {
                                                    objSgXstV4 = new Function0() { // from class: com.paytm.android.chat.ui.screen.Q5YIo
                                                        @Override // kotlin.jvm.functions.Function0
                                                        public final Object invoke() {
                                                            return IGmZk.p5ixf7A(w7Cnq5ZDWsfFRp, function3, function1);
                                                        }
                                                    };
                                                    sFMiYa2.z3luKc(objSgXstV4);
                                                }
                                                Function0 function4 = (Function0) objSgXstV4;
                                                sFMiYa2.uYRSwDm();
                                                sFMiYa2.rJCQt16(5004770);
                                                boolean zMTWLV4 = sFMiYa2.mTWLV(aAnYcst);
                                                Object objSgXstV5 = sFMiYa2.sgXstV();
                                                if (zMTWLV4 || objSgXstV5 == mY3jR.eszJ2B0a()) {
                                                    objSgXstV5 = new Function0() { // from class: com.paytm.android.chat.ui.screen.CuakH3s9
                                                        @Override // kotlin.jvm.functions.Function0
                                                        public final Object invoke() {
                                                            return IGmZk.pYrsb(onMessageLongPress, pagingItem);
                                                        }
                                                    };
                                                    sFMiYa2.z3luKc(objSgXstV5);
                                                }
                                                Function0 function5 = (Function0) objSgXstV5;
                                                sFMiYa2.uYRSwDm();
                                                sFMiYa2.rJCQt16(5004770);
                                                boolean zMTWLV5 = sFMiYa2.mTWLV(aAnYcst);
                                                Object objSgXstV6 = sFMiYa2.sgXstV();
                                                if (zMTWLV5 || objSgXstV6 == mY3jR.eszJ2B0a()) {
                                                    objSgXstV6 = new Function0() { // from class: com.paytm.android.chat.ui.screen.IJQvNt
                                                        @Override // kotlin.jvm.functions.Function0
                                                        public final Object invoke() {
                                                            return IGmZk.t6NhO2(onMessageClick, pagingItem);
                                                        }
                                                    };
                                                    sFMiYa2.z3luKc(objSgXstV6);
                                                }
                                                sFMiYa2.uYRSwDm();
                                                sFMiYa2.rJCQt16(5004770);
                                                boolean zMTWLV6 = sFMiYa2.mTWLV((com.paytm.android.chat.data.models.messages.W7Cnq5.LNd998w) w7Cnq5ZDWsfFRp);
                                                Object objSgXstV7 = sFMiYa2.sgXstV();
                                                if (zMTWLV6 || objSgXstV7 == mY3jR.eszJ2B0a()) {
                                                    objSgXstV7 = new Function0() { // from class: com.paytm.android.chat.ui.screen.D4KLUvX
                                                        @Override // kotlin.jvm.functions.Function0
                                                        public final Object invoke() {
                                                            return IGmZk.bbHLTg0(onReplyMessageClick);
                                                        }
                                                    };
                                                    sFMiYa2.z3luKc(objSgXstV7);
                                                }
                                                sFMiYa2.uYRSwDm();
                                                androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl5 = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-2112741403, true, new HicDZW(w7Cnq5ZDWsfFRp, messageIdToHighLight, z10, function4, function5, (Function0) objSgXstV7), sFMiYa2, 54);
                                                sFMiYa2 = sFMiYa2;
                                                xtQACAHT(false, hUx1xDDUI84, mY3jRIvfTYNl5, sFMiYa2, 390, 0);
                                                sFMiYa2.uYRSwDm();
                                            } else if (w7Cnq5ZDWsfFRp instanceof com.paytm.android.chat.data.models.messages.W7Cnq5.Lx1jI) {
                                                sFMiYa2.rJCQt16(650676846);
                                                sFMiYa2.rJCQt16(5004770);
                                                boolean zMTWLV7 = sFMiYa2.mTWLV(aAnYcst);
                                                Object objSgXstV8 = sFMiYa2.sgXstV();
                                                if (zMTWLV7 || objSgXstV8 == mY3jR.eszJ2B0a()) {
                                                    objSgXstV8 = new Function0() { // from class: com.paytm.android.chat.ui.screen.KpPYc30
                                                        @Override // kotlin.jvm.functions.Function0
                                                        public final Object invoke() {
                                                            return IGmZk.znIff(onPaymentMessageClick, w7Cnq5ZDWsfFRp);
                                                        }
                                                    };
                                                    sFMiYa2.z3luKc(objSgXstV8);
                                                }
                                                sFMiYa2.uYRSwDm();
                                                androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl6 = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-495310209, true, new JQAVH(w7Cnq5ZDWsfFRp, z10, z11, onRetryClick, onReplyMessageClick, (Function0) objSgXstV8, onInlineCTAClick), sFMiYa2, 54);
                                                sFMiYa2 = sFMiYa2;
                                                xtQACAHT(false, hUx1xDDUI84, mY3jRIvfTYNl6, sFMiYa2, 390, 0);
                                                sFMiYa2.uYRSwDm();
                                            } else if (w7Cnq5ZDWsfFRp instanceof com.paytm.android.chat.data.models.messages.W7Cnq5.U080F) {
                                                sFMiYa2.rJCQt16(651573707);
                                                sFMiYa2.rJCQt16(5004770);
                                                boolean zMTWLV8 = sFMiYa2.mTWLV(aAnYcst);
                                                Object objSgXstV9 = sFMiYa2.sgXstV();
                                                if (zMTWLV8 || objSgXstV9 == mY3jR.eszJ2B0a()) {
                                                    objSgXstV9 = new Function0() { // from class: com.paytm.android.chat.ui.screen.FtRxP0tp
                                                        @Override // kotlin.jvm.functions.Function0
                                                        public final Object invoke() {
                                                            return IGmZk.mO2eijT(onSplitCardClick, pagingItem);
                                                        }
                                                    };
                                                    sFMiYa2.z3luKc(objSgXstV9);
                                                }
                                                Function0 function6 = (Function0) objSgXstV9;
                                                sFMiYa2.uYRSwDm();
                                                sFMiYa2.rJCQt16(5004770);
                                                boolean zMTWLV9 = sFMiYa2.mTWLV(aAnYcst);
                                                Object objSgXstV10 = sFMiYa2.sgXstV();
                                                if (zMTWLV9 || objSgXstV10 == mY3jR.eszJ2B0a()) {
                                                    objSgXstV10 = new Function0() { // from class: com.paytm.android.chat.ui.screen.PNhZ1c
                                                        @Override // kotlin.jvm.functions.Function0
                                                        public final Object invoke() {
                                                            return IGmZk.kHUok5hr(onReplyMessageClick);
                                                        }
                                                    };
                                                    sFMiYa2.z3luKc(objSgXstV10);
                                                }
                                                Function0 function7 = (Function0) objSgXstV10;
                                                sFMiYa2.uYRSwDm();
                                                sFMiYa2.rJCQt16(5004770);
                                                boolean zMTWLV10 = sFMiYa2.mTWLV(aAnYcst);
                                                Object objSgXstV11 = sFMiYa2.sgXstV();
                                                if (zMTWLV10 || objSgXstV11 == mY3jR.eszJ2B0a()) {
                                                    objSgXstV11 = new Function0() { // from class: com.paytm.android.chat.ui.screen.QChIE25g
                                                        @Override // kotlin.jvm.functions.Function0
                                                        public final Object invoke() {
                                                            return IGmZk.zY0gbzI(onShareSplit, pagingItem);
                                                        }
                                                    };
                                                    sFMiYa2.z3luKc(objSgXstV11);
                                                }
                                                Function0 function8 = (Function0) objSgXstV11;
                                                sFMiYa2.uYRSwDm();
                                                sFMiYa2.rJCQt16(5004770);
                                                boolean zMTWLV11 = sFMiYa2.mTWLV(aAnYcst);
                                                Object objSgXstV12 = sFMiYa2.sgXstV();
                                                if (zMTWLV11 || objSgXstV12 == mY3jR.eszJ2B0a()) {
                                                    objSgXstV12 = new Function0() { // from class: com.paytm.android.chat.ui.screen.UvR31Td
                                                        @Override // kotlin.jvm.functions.Function0
                                                        public final Object invoke() {
                                                            return IGmZk.fxjjp3L(openSplitRenameBottomSheet, pagingItem);
                                                        }
                                                    };
                                                    sFMiYa2.z3luKc(objSgXstV12);
                                                }
                                                sFMiYa2.uYRSwDm();
                                                androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl7 = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1084244736, true, new Lx1jI(w7Cnq5ZDWsfFRp, z10, messageIdToHighLight, function6, function7, function8, (Function0) objSgXstV12), sFMiYa2, 54);
                                                sFMiYa2 = sFMiYa2;
                                                xtQACAHT(false, hUx1xDDUI84, mY3jRIvfTYNl7, sFMiYa2, 390, 0);
                                                sFMiYa2.uYRSwDm();
                                            } else if (w7Cnq5ZDWsfFRp instanceof com.paytm.android.chat.data.models.messages.W7Cnq5.Gyx10a) {
                                                sFMiYa2.rJCQt16(653555258);
                                                sFMiYa2.rJCQt16(5004770);
                                                boolean zMTWLV12 = sFMiYa2.mTWLV(aAnYcst);
                                                Object objSgXstV13 = sFMiYa2.sgXstV();
                                                if (zMTWLV12 || objSgXstV13 == mY3jR.eszJ2B0a()) {
                                                    objSgXstV13 = new Function0() { // from class: com.paytm.android.chat.ui.screen.O0DWnU
                                                        @Override // kotlin.jvm.functions.Function0
                                                        public final Object invoke() {
                                                            return IGmZk.xaBTL6e(onPayClick, w7Cnq5ZDWsfFRp);
                                                        }
                                                    };
                                                    sFMiYa2.z3luKc(objSgXstV13);
                                                }
                                                Function0 function9 = (Function0) objSgXstV13;
                                                sFMiYa2.uYRSwDm();
                                                sFMiYa2.rJCQt16(5004770);
                                                boolean zMTWLV13 = sFMiYa2.mTWLV(aAnYcst);
                                                Object objSgXstV14 = sFMiYa2.sgXstV();
                                                if (zMTWLV13 || objSgXstV14 == mY3jR.eszJ2B0a()) {
                                                    objSgXstV14 = new Function0() { // from class: com.paytm.android.chat.ui.screen.QLaNltKD
                                                        @Override // kotlin.jvm.functions.Function0
                                                        public final Object invoke() {
                                                            return IGmZk.lAA5v0F(onSplitCardClick, pagingItem);
                                                        }
                                                    };
                                                    sFMiYa2.z3luKc(objSgXstV14);
                                                }
                                                Function0 function10 = (Function0) objSgXstV14;
                                                sFMiYa2.uYRSwDm();
                                                sFMiYa2.rJCQt16(5004770);
                                                boolean zMTWLV14 = sFMiYa2.mTWLV(aAnYcst);
                                                Object objSgXstV15 = sFMiYa2.sgXstV();
                                                if (zMTWLV14 || objSgXstV15 == mY3jR.eszJ2B0a()) {
                                                    objSgXstV15 = new Function0() { // from class: com.paytm.android.chat.ui.screen.YcaGN
                                                        @Override // kotlin.jvm.functions.Function0
                                                        public final Object invoke() {
                                                            return IGmZk.lLajV96G(onReplyMessageClick);
                                                        }
                                                    };
                                                    sFMiYa2.z3luKc(objSgXstV15);
                                                }
                                                sFMiYa2.uYRSwDm();
                                                androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl8 = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1673179263, true, new Bv3FS(w7Cnq5ZDWsfFRp, z10, messageIdToHighLight, function10, function9, (Function0) objSgXstV15), sFMiYa2, 54);
                                                sFMiYa2 = sFMiYa2;
                                                xtQACAHT(false, hUx1xDDUI84, mY3jRIvfTYNl8, sFMiYa2, 390, 0);
                                                sFMiYa2.uYRSwDm();
                                            } else {
                                                sFMiYa2 = sFMiYa2;
                                                if (w7Cnq5ZDWsfFRp instanceof com.paytm.android.chat.data.models.messages.W7Cnq5.VI3TfJlk) {
                                                    sFMiYa2.rJCQt16(655592516);
                                                    sFMiYa2.rJCQt16(5004770);
                                                    boolean zMTWLV15 = sFMiYa2.mTWLV(aAnYcst);
                                                    Object objSgXstV16 = sFMiYa2.sgXstV();
                                                    if (zMTWLV15 || objSgXstV16 == mY3jR.eszJ2B0a()) {
                                                        objSgXstV16 = new Function0() { // from class: com.paytm.android.chat.ui.screen.CWlPQz9u
                                                            @Override // kotlin.jvm.functions.Function0
                                                            public final Object invoke() {
                                                                return IGmZk.lRish(onSplitCardClick, pagingItem);
                                                            }
                                                        };
                                                        sFMiYa2.z3luKc(objSgXstV16);
                                                    }
                                                    Function0 function11 = (Function0) objSgXstV16;
                                                    sFMiYa2.uYRSwDm();
                                                    sFMiYa2.rJCQt16(5004770);
                                                    boolean zMTWLV16 = sFMiYa2.mTWLV(aAnYcst);
                                                    Object objSgXstV17 = sFMiYa2.sgXstV();
                                                    if (zMTWLV16 || objSgXstV17 == mY3jR.eszJ2B0a()) {
                                                        objSgXstV17 = new Function0() { // from class: com.paytm.android.chat.ui.screen.FsJiNjAN
                                                            @Override // kotlin.jvm.functions.Function0
                                                            public final Object invoke() {
                                                                return IGmZk.vtWRdB6(onReplyMessageClick);
                                                            }
                                                        };
                                                        sFMiYa2.z3luKc(objSgXstV17);
                                                    }
                                                    sFMiYa2.uYRSwDm();
                                                    xtQACAHT(false, hUx1xDDUI84, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2032853506, true, new VVpVRy(w7Cnq5ZDWsfFRp, messageIdToHighLight, z10, function11, (Function0) objSgXstV17), sFMiYa2, 54), sFMiYa2, 390, 0);
                                                    sFMiYa2.uYRSwDm();
                                                } else if (w7Cnq5ZDWsfFRp instanceof com.paytm.android.chat.data.models.messages.W7Cnq5.SFMiYa) {
                                                    sFMiYa2.rJCQt16(656695558);
                                                    sFMiYa2.rJCQt16(5004770);
                                                    boolean zMTWLV17 = sFMiYa2.mTWLV(aAnYcst);
                                                    Object objSgXstV18 = sFMiYa2.sgXstV();
                                                    if (zMTWLV17 || objSgXstV18 == mY3jR.eszJ2B0a()) {
                                                        objSgXstV18 = new Function0() { // from class: com.paytm.android.chat.ui.screen.Kuh1mAB7
                                                            @Override // kotlin.jvm.functions.Function0
                                                            public final Object invoke() {
                                                                return IGmZk.rOicYIrx(onSplitCardClick, pagingItem);
                                                            }
                                                        };
                                                        sFMiYa2.z3luKc(objSgXstV18);
                                                    }
                                                    Function0 function12 = (Function0) objSgXstV18;
                                                    sFMiYa2.uYRSwDm();
                                                    sFMiYa2.rJCQt16(5004770);
                                                    boolean zMTWLV18 = sFMiYa2.mTWLV(aAnYcst);
                                                    Object objSgXstV19 = sFMiYa2.sgXstV();
                                                    if (zMTWLV18 || objSgXstV19 == mY3jR.eszJ2B0a()) {
                                                        objSgXstV19 = new Function0() { // from class: com.paytm.android.chat.ui.screen.ECK8f
                                                            @Override // kotlin.jvm.functions.Function0
                                                            public final Object invoke() {
                                                                return IGmZk.dQccS3(onReplyMessageClick);
                                                            }
                                                        };
                                                        sFMiYa2.z3luKc(objSgXstV19);
                                                    }
                                                    sFMiYa2.uYRSwDm();
                                                    xtQACAHT(false, hUx1xDDUI84, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1443918979, true, new SFMiYa(w7Cnq5ZDWsfFRp, z10, messageIdToHighLight, function12, (Function0) objSgXstV19), sFMiYa2, 54), sFMiYa2, 390, 0);
                                                    sFMiYa2.uYRSwDm();
                                                } else if (w7Cnq5ZDWsfFRp instanceof com.paytm.android.chat.data.models.messages.W7Cnq5.O5Z56VT6) {
                                                    sFMiYa2.rJCQt16(657793113);
                                                    sFMiYa2.rJCQt16(5004770);
                                                    boolean zMTWLV19 = sFMiYa2.mTWLV(aAnYcst);
                                                    Object objSgXstV20 = sFMiYa2.sgXstV();
                                                    if (zMTWLV19 || objSgXstV20 == mY3jR.eszJ2B0a()) {
                                                        objSgXstV20 = new Function0() { // from class: com.paytm.android.chat.ui.screen.ZTkvew3
                                                            @Override // kotlin.jvm.functions.Function0
                                                            public final Object invoke() {
                                                                return IGmZk.rGuJugJ(onReplyMessageClick);
                                                            }
                                                        };
                                                        sFMiYa2.z3luKc(objSgXstV20);
                                                    }
                                                    sFMiYa2.uYRSwDm();
                                                    androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl9 = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(854984452, true, new U080F(w7Cnq5ZDWsfFRp, z10, messageIdToHighLight, onPayClickOnUpiRequestCard, onUpiReqCancelled, onMarkAsSpamClick, makeTxNotifyCallForRequestMoneyActionResponse, handleRequestMoneyActionError, (Function0) objSgXstV20), sFMiYa2, 54);
                                                    sFMiYa2 = sFMiYa2;
                                                    xtQACAHT(false, hUx1xDDUI84, mY3jRIvfTYNl9, sFMiYa2, 390, 0);
                                                    sFMiYa2.uYRSwDm();
                                                } else if (w7Cnq5ZDWsfFRp instanceof com.paytm.android.chat.data.models.messages.W7Cnq5.AXWzg4r) {
                                                    sFMiYa2.rJCQt16(658932921);
                                                    sFMiYa2.rJCQt16(5004770);
                                                    boolean zMTWLV20 = sFMiYa2.mTWLV(aAnYcst);
                                                    Object objSgXstV21 = sFMiYa2.sgXstV();
                                                    if (zMTWLV20 || objSgXstV21 == mY3jR.eszJ2B0a()) {
                                                        objSgXstV21 = new Function0() { // from class: com.paytm.android.chat.ui.screen.AL02fFI
                                                            @Override // kotlin.jvm.functions.Function0
                                                            public final Object invoke() {
                                                                return IGmZk.aaT6EaG(onReplyMessageClick);
                                                            }
                                                        };
                                                        sFMiYa2.z3luKc(objSgXstV21);
                                                    }
                                                    sFMiYa2.uYRSwDm();
                                                    androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl10 = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(266049925, true, new VI3TfJlk(w7Cnq5ZDWsfFRp, z10, messageIdToHighLight, onReplyMessageClick, onMarkAsSpamClick, makeTxNotifyCallForRequestMoneyActionResponse, handleRequestMoneyActionError, (Function0) objSgXstV21), sFMiYa2, 54);
                                                    sFMiYa2 = sFMiYa2;
                                                    xtQACAHT(false, hUx1xDDUI84, mY3jRIvfTYNl10, sFMiYa2, 390, 0);
                                                    sFMiYa2.uYRSwDm();
                                                } else {
                                                    sFMiYa2 = sFMiYa2;
                                                    if (w7Cnq5ZDWsfFRp instanceof com.paytm.android.chat.data.models.messages.W7Cnq5.GU39Hcg) {
                                                        sFMiYa2.rJCQt16(659997430);
                                                        com.paytm.android.chat.data.models.messages.W7Cnq5.GU39Hcg gU39Hcg = (com.paytm.android.chat.data.models.messages.W7Cnq5.GU39Hcg) w7Cnq5ZDWsfFRp;
                                                        sFMiYa2.rJCQt16(5004770);
                                                        boolean zMTWLV21 = sFMiYa2.mTWLV(gU39Hcg);
                                                        Object objSgXstV22 = sFMiYa2.sgXstV();
                                                        if (zMTWLV21 || objSgXstV22 == mY3jR.eszJ2B0a()) {
                                                            function0 = onInvalidAppVersionUpdateClick;
                                                            objSgXstV22 = new Function0() { // from class: com.paytm.android.chat.ui.screen.VX4rr
                                                                @Override // kotlin.jvm.functions.Function0
                                                                public final Object invoke() {
                                                                    return IGmZk.cS1hSU(function0);
                                                                }
                                                            };
                                                            sFMiYa2.z3luKc(objSgXstV22);
                                                        } else {
                                                            function0 = onInvalidAppVersionUpdateClick;
                                                        }
                                                        sFMiYa2.uYRSwDm();
                                                        com.paytm.android.chat.ui.components.message.Wg91SLQ.zDWsfFRp(androidx.compose.ui.JQAVH.eszJ2B0a, gU39Hcg, z10, (Function0) objSgXstV22, sFMiYa2, ((i20 << 3) & 896) | 6);
                                                        sFMiYa2.uYRSwDm();
                                                    } else {
                                                        function0 = onInvalidAppVersionUpdateClick;
                                                        if (w7Cnq5ZDWsfFRp instanceof com.paytm.android.chat.data.models.messages.W7Cnq5.C0947W7Cnq5) {
                                                            sFMiYa2.rJCQt16(660564885);
                                                            androidx.compose.ui.JQAVH.MY3jR mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                                            sFMiYa2.rJCQt16(-1633490746);
                                                            boolean zMTWLV22 = sFMiYa2.mTWLV(w7Cnq5ZDWsfFRp) | ((i20 & 234881024) == 67108864);
                                                            Object objSgXstV23 = sFMiYa2.sgXstV();
                                                            if (zMTWLV22 || objSgXstV23 == mY3jR.eszJ2B0a()) {
                                                                objSgXstV23 = new Function0() { // from class: com.paytm.android.chat.ui.screen.ZnYtB8l
                                                                    @Override // kotlin.jvm.functions.Function0
                                                                    public final Object invoke() {
                                                                        return IGmZk.hOufK(w7Cnq5ZDWsfFRp, deepLinkHandler);
                                                                    }
                                                                };
                                                                sFMiYa2.z3luKc(objSgXstV23);
                                                            }
                                                            sFMiYa2.uYRSwDm();
                                                            androidx.compose.ui.JQAVH jqavhQ1ORKN = com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(mY3jR3, false, null, (Function0) objSgXstV23, 3, null);
                                                            sFMiYa2.rJCQt16(1849434622);
                                                            Object objSgXstV24 = sFMiYa2.sgXstV();
                                                            if (objSgXstV24 == mY3jR.eszJ2B0a()) {
                                                                objSgXstV24 = new Function1() { // from class: com.paytm.android.chat.ui.screen.DrXCNOo9
                                                                    @Override // kotlin.jvm.functions.Function1
                                                                    public final Object invoke(Object obj) {
                                                                        return IGmZk.m8rcW6((androidx.compose.ui.semantics.XR9Xco) obj);
                                                                    }
                                                                };
                                                                sFMiYa2.z3luKc(objSgXstV24);
                                                            }
                                                            sFMiYa2.uYRSwDm();
                                                            dPwO8aR(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQ1ORKN, false, (Function1) objSgXstV24, 1, null), ((com.paytm.android.chat.data.models.messages.W7Cnq5.C0947W7Cnq5) w7Cnq5ZDWsfFRp).qLLw0g(), sFMiYa2, 0);
                                                            sFMiYa2.uYRSwDm();
                                                        } else {
                                                            sFMiYa2.rJCQt16(660970303);
                                                            sFMiYa2.uYRSwDm();
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        function0 = onInvalidAppVersionUpdateClick;
                                    }
                                }
                                sFMiYa2.uYRSwDm();
                            }
                        }
                        function1 = onDownloadClick;
                        function3 = onFileClick;
                        function0 = onInvalidAppVersionUpdateClick;
                        sFMiYa2.uYRSwDm();
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
                androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    final Function0 function13 = function0;
                    final Function1 function14 = function1;
                    final Function3 function15 = function3;
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.B7egvu
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return IGmZk.lJEvO(pagingItem, z10, z11, messageIdToHighLight, onAnimationCompleted, function14, function15, deepLinkHandlerForGenericMessage, deepLinkHandler, onPayClick, onSplitClick, onSplitCardClick, onPayClickOnUpiRequestCard, onUpiReqCancelled, onMarkAsSpamClick, makeTxNotifyCallForRequestMoneyActionResponse, handleRequestMoneyActionError, onPauseBtnClick, onPlayBtnClick, onContactClick, onTaggedUserClick, onMessageLongPress, onMessageClick, function13, onReplyMessageClick, onAdminMessageClick, onPaymentMessageClick, onShareSplit, onNonSilentAdminCTAClick, onAddToContact, onInlineCTAClick, onRetryClick, openSplitRenameBottomSheet, i10, i11, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }

            public static final Unit vZ7b2(Function1 function1, com.paytm.android.chat.data.models.messages.HicDZW hicDZW) {
                function1.invoke(hicDZW);
                return Unit.INSTANCE;
            }

            public static final Unit vtWRdB6(Function1 function1) {
                function1.invoke("-1");
                return Unit.INSTANCE;
            }

            public static final Unit wbdsoq(Function1 function1, com.paytm.android.chat.data.models.messages.W7Cnq5.Bv3FS bv3FS) {
                function1.invoke(bv3FS.zPJpxWz());
                return Unit.INSTANCE;
            }

            public static final com.paytm.android.chat.viewmodels.AAnYcst.RFQ3AA8 wsnPLH(androidx.compose.runtime.FjjWA4N fjjWA4N) {
                return (com.paytm.android.chat.viewmodels.AAnYcst.RFQ3AA8) fjjWA4N.getValue();
            }

            public static final boolean wzitIAJ8(androidx.compose.runtime.FjjWA4N fjjWA4N) {
                return ((Boolean) fjjWA4N.getValue()).booleanValue();
            }

            public static final void xAepMXB(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
                fjjWA4N.setValue(Boolean.valueOf(z10));
            }

            public static final Unit xaBTL6e(Function1 function1, com.paytm.android.chat.data.models.messages.W7Cnq5 w7Cnq5) {
                String strIvfTYNl;
                String strIvfTYNl2;
                com.paytm.android.chat.data.models.messages.W7Cnq5.Gyx10a gyx10a = (com.paytm.android.chat.data.models.messages.W7Cnq5.Gyx10a) w7Cnq5;
                String string = gyx10a.zPJpxWz().toString();
                String strIvfTYNl3 = gyx10a.ivfTYNl();
                String strValueOf = String.valueOf(gyx10a.uYRSwDm());
                com.paytm.android.chat.data.models.messages.RkdvoZ rkdvoZZDWsfFRp = gyx10a.zDWsfFRp();
                String str = (rkdvoZZDWsfFRp == null || (strIvfTYNl2 = rkdvoZZDWsfFRp.ivfTYNl()) == null) ? "" : strIvfTYNl2;
                com.paytm.android.chat.data.models.messages.RkdvoZ rkdvoZZDWsfFRp2 = gyx10a.zDWsfFRp();
                String strZDWsfFRp = rkdvoZZDWsfFRp2 != null ? rkdvoZZDWsfFRp2.zDWsfFRp() : null;
                com.paytm.android.chat.data.models.messages.RkdvoZ rkdvoZZDWsfFRp3 = gyx10a.zDWsfFRp();
                function1.invoke(new Y2.VI3TfJlk.XbU7b(string, strIvfTYNl3, strValueOf, (rkdvoZZDWsfFRp3 == null || (strIvfTYNl = rkdvoZZDWsfFRp3.ivfTYNl()) == null) ? "" : strIvfTYNl, str, strZDWsfFRp));
                return Unit.INSTANCE;
            }

            public static final void xh7Miikf(final boolean z10, final com.paytm.android.chat.data.models.messages.W7Cnq5.Bv3FS bv3FS, final boolean z11, final String str, final Function1 function1, final Function1 function2, final Function1 function3, final Function1 function4, final Function0 function0, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
                int i11;
                String str2;
                androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(354002886);
                if ((i10 & 6) == 0) {
                    i11 = (sFMiYaMK94T.rtsRj(z10) ? 4 : 2) | i10;
                } else {
                    i11 = i10;
                }
                if ((i10 & 48) == 0) {
                    i11 |= sFMiYaMK94T.mTWLV(bv3FS) ? 32 : 16;
                }
                if ((i10 & 384) == 0) {
                    i11 |= sFMiYaMK94T.rtsRj(z11) ? 256 : 128;
                }
                if ((i10 & 3072) == 0) {
                    str2 = str;
                    i11 |= sFMiYaMK94T.mTWLV(str2) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
                } else {
                    str2 = str;
                }
                if ((i10 & 24576) == 0) {
                    i11 |= sFMiYaMK94T.aNB31q(function1) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
                }
                if ((196608 & i10) == 0) {
                    i11 |= sFMiYaMK94T.aNB31q(function2) ? 131072 : 65536;
                }
                if ((1572864 & i10) == 0) {
                    i11 |= sFMiYaMK94T.aNB31q(function3) ? 1048576 : 524288;
                }
                if ((12582912 & i10) == 0) {
                    i11 |= sFMiYaMK94T.aNB31q(function4) ? 8388608 : 4194304;
                }
                if ((100663296 & i10) == 0) {
                    i11 |= sFMiYaMK94T.aNB31q(function0) ? 67108864 : 33554432;
                }
                if ((38347923 & i11) == 38347922 && sFMiYaMK94T.aXYSYCVY()) {
                    sFMiYaMK94T.qLLw0g();
                } else {
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(354002886, i11, -1, "com.paytm.android.chat.ui.screen.TransferPaymentMessageWithAnimation (ChatScreen.kt:1717)");
                    }
                    boolean z12 = bv3FS.eLbhX59K() && z10 && bv3FS.eTQUrp();
                    boolean z13 = (z10 && bv3FS.wtGiK9b()) || bv3FS.nyeBEo();
                    sFMiYaMK94T.rJCQt16(1849434622);
                    Object objSgXstV = sFMiYaMK94T.sgXstV();
                    androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        androidx.compose.animation.core.MY3jR mY3jRAXYSYCVY = androidx.compose.animation.core.AAnYcst.aXYSYCVY(z12 ? 400.0f : 0.0f, 0.0f, 2, null);
                        sFMiYaMK94T.z3luKc(mY3jRAXYSYCVY);
                        objSgXstV = mY3jRAXYSYCVY;
                    }
                    final androidx.compose.animation.core.MY3jR mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1849434622);
                    Object objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                        sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl);
                        objSgXstV2 = fjjWA4NIvfTYNl;
                    }
                    androidx.compose.runtime.FjjWA4N fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    Object objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                        objSgXstV3 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    final kotlinx.coroutines.QLaNltKD qLaNltKDEszJ2B0a = ((androidx.compose.runtime.AliKj1I) objSgXstV3).eszJ2B0a();
                    sFMiYaMK94T.rJCQt16(1849434622);
                    Object objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                        objSgXstV4 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(0.0f, 0.0f, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    final androidx.compose.animation.core.MY3jR mY3jR3 = (androidx.compose.animation.core.MY3jR) objSgXstV4;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(5004770);
                    int i12 = i11 & 112;
                    boolean z14 = i12 == 32;
                    Object objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (z14 || objSgXstV5 == mY3jR.eszJ2B0a()) {
                        objSgXstV5 = new Function0() { // from class: com.paytm.android.chat.ui.screen.Wg91SLQ
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return IGmZk.roOlr(function2, bv3FS);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    Function0 function5 = (Function0) objSgXstV5;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(5004770);
                    boolean z15 = i12 == 32;
                    Object objSgXstV6 = sFMiYaMK94T.sgXstV();
                    if (z15 || objSgXstV6 == mY3jR.eszJ2B0a()) {
                        objSgXstV6 = new Function0() { // from class: com.paytm.android.chat.ui.screen.ZIAa4n
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return IGmZk.e6rmnLZn(function3, bv3FS);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV6);
                    }
                    Function0 function6 = (Function0) objSgXstV6;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(5004770);
                    boolean z16 = i12 == 32;
                    Object objSgXstV7 = sFMiYaMK94T.sgXstV();
                    if (z16 || objSgXstV7 == mY3jR.eszJ2B0a()) {
                        objSgXstV7 = new Function0() { // from class: com.paytm.android.chat.ui.screen.FjjWA4N
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return IGmZk.nMgzJAb(function4);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV7);
                    }
                    Function0 function7 = (Function0) objSgXstV7;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(5004770);
                    boolean z17 = i12 == 32;
                    Object objSgXstV8 = sFMiYaMK94T.sgXstV();
                    if (z17 || objSgXstV8 == mY3jR.eszJ2B0a()) {
                        objSgXstV8 = new Function0() { // from class: com.paytm.android.chat.ui.screen.Ctz0A
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return IGmZk.wbdsoq(function1, bv3FS);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV8);
                    }
                    Function0 function8 = (Function0) objSgXstV8;
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH.MY3jR mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.ui.draw.GU39Hcg.aXYSYCVY(androidx.compose.foundation.layout.Wg91SLQ.wtGiK9b(mY3jR4, null, false, 3, null));
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                    int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR5 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    Function0 function0EszJ2B0a = mY3jR5.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR5.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR5.dUI84());
                    Function2 function2AXYSYCVY = mY3jR5.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR5.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS2 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    sFMiYaMK94T.rJCQt16(1849434622);
                    Object objSgXstV9 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV9 == mY3jR.eszJ2B0a()) {
                        objSgXstV9 = new Function1() { // from class: com.paytm.android.chat.ui.screen.OhhnIqrf
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return IGmZk.rjEcYLh(bv3FS, mY3jR3, mY3jR2, (fxz8mb.LNd998w) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV9);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.foundation.layout.VX4rr.eszJ2B0a(mY3jR4, (Function1) objSgXstV9);
                    boolean zJG8vLKI = jG8vLKI(fjjWA4N);
                    sFMiYaMK94T.rJCQt16(5004770);
                    boolean z18 = i12 == 32;
                    Object objSgXstV10 = sFMiYaMK94T.sgXstV();
                    if (z18 || objSgXstV10 == mY3jR.eszJ2B0a()) {
                        objSgXstV10 = new Function0() { // from class: com.paytm.android.chat.ui.screen.MCUSO
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return IGmZk.pOWyalWZ(bv3FS, qLaNltKDEszJ2B0a, function0, mY3jR3);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV10);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    boolean z19 = z12;
                    com.paytm.android.chat.ui.components.message.QwG7ExJ.mK94T(jqavhEszJ2B0a, bv3FS, z11, z19, str2, zJG8vLKI, z13, function5, function6, function4, function7, (Function0) objSgXstV10, sFMiYaMK94T, (i11 & 1008) | ((i11 << 3) & 57344) | (1879048192 & (i11 << 6)), 0, 0);
                    sFMiYaMK94T.dUI84();
                    Boolean boolValueOf = Boolean.valueOf(z19);
                    sFMiYaMK94T.rJCQt16(-1224400529);
                    boolean zRtsRj = sFMiYaMK94T.rtsRj(z19) | sFMiYaMK94T.aNB31q(mY3jR2) | sFMiYaMK94T.mTWLV(function8);
                    Object objSgXstV11 = sFMiYaMK94T.sgXstV();
                    if (zRtsRj || objSgXstV11 == mY3jR.eszJ2B0a()) {
                        objSgXstV11 = new QChIE25g(z19, mY3jR2, function8, fjjWA4N, null);
                        sFMiYaMK94T.z3luKc(objSgXstV11);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.dUI84(boolValueOf, (Function2) objSgXstV11, sFMiYaMK94T, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
                androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.HUwff
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return IGmZk.cSLNcU(z10, bv3FS, z11, str, function1, function2, function3, function4, function0, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }

            public static final com.paytm.android.chat.viewmodels.AAnYcst xtDvlagA(androidx.compose.runtime.QwG7ExJ qwG7ExJ) {
                return (com.paytm.android.chat.viewmodels.AAnYcst) qwG7ExJ.getValue();
            }

            public static final void xtQACAHT(final boolean z10, final androidx.compose.material.HUx1xD swipeState, Function2 function2, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
                int i12;
                Intrinsics.checkNotNullParameter(swipeState, "swipeState");
                androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1990827710);
                if ((i11 & 1) != 0) {
                    i12 = i10 | 6;
                } else if ((i10 & 6) == 0) {
                    i12 = (sFMiYaMK94T.rtsRj(z10) ? 4 : 2) | i10;
                } else {
                    i12 = i10;
                }
                if ((i11 & 2) != 0) {
                    i12 |= 48;
                } else if ((i10 & 48) == 0) {
                    i12 |= sFMiYaMK94T.mTWLV(swipeState) ? 32 : 16;
                }
                int i13 = i11 & 4;
                if (i13 != 0) {
                    i12 |= 384;
                } else if ((i10 & 384) == 0) {
                    i12 |= sFMiYaMK94T.aNB31q(function2) ? 256 : 128;
                }
                if ((i12 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
                    sFMiYaMK94T.qLLw0g();
                } else {
                    if (i13 != 0) {
                        function2 = CkUmZ9.eszJ2B0a.eszJ2B0a();
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1990827710, i12, -1, "com.paytm.android.chat.ui.screen.SwipeableMessage (ChatScreen.kt:1851)");
                    }
                    Map mapMapOf = MapsKt.mapOf(TuplesKt.to(Float.valueOf(0.0f), Boolean.FALSE), TuplesKt.to(Float.valueOf(300.0f), Boolean.TRUE));
                    sFMiYaMK94T.rJCQt16(5004770);
                    int i14 = i12 & 112;
                    boolean z11 = i14 == 32;
                    Object objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z11 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = androidx.compose.runtime.SvaBAkIt.ivfTYNl(new Function0() { // from class: com.paytm.android.chat.ui.screen.VaiTyLF
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Boolean.valueOf(IGmZk.j7Fl83(swipeState));
                            }
                        });
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    com.paytm.android.chat.ui.utils.VVpVRy.eLbhX59K(z10, swipeState, mapMapOf, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2114629841, true, new AfGFIA((androidx.compose.runtime.QwG7ExJ) objSgXstV), sFMiYaMK94T, 54), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-2011193680, true, new RNKsLmd(function2), sFMiYaMK94T, 54), sFMiYaMK94T, (i12 & 14) | 28032 | i14);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
                final Function2 function3 = function2;
                androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.ROakya
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return IGmZk.rFPiQv6(z10, swipeState, function3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }

            public static final void yFlnvGrD(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
                fjjWA4N.setValue(Boolean.valueOf(z10));
            }

            public static final Unit yRR2N(VPCChat vPCChat, String str, String str2) {
                vPCChat.c7h0nDNJ(str, "Primary CTA");
                vPCChat.t6vEnjR(str2);
                return Unit.INSTANCE;
            }

            public static final boolean yeAakhkZ(androidx.compose.runtime.FjjWA4N fjjWA4N) {
                return ((Boolean) fjjWA4N.getValue()).booleanValue();
            }

            public static final Unit ygu2r(androidx.compose.ui.JQAVH jqavh, boolean z10, com.paytm.android.chat.viewmodels.AAnYcst.RFQ3AA8 rfq3aa8, String str, Y2.GMtmhHQ gMtmhHQ, int i10, Y2.U080F u080f, Function1 function1, Function2 function2, Function1 function3, Function1 function4, Function1 function5, Function1 function6, Function1 function7, Function3 function8, Function3 function9, Function4 function10, Function3 function11, Function4 function12, Function4 function13, Function0 function0, Function3 function14, Function1 function15, Function1 function16, Function1 function17, Function1 function18, Function0 function19, Function2 function20, Function1 function21, Function1 function22, Function1 function23, Function0 function24, Function1 function25, Function1 function26, Function1 function27, Function1 function28, Function1 function29, Function2 function30, Function4 function31, Function1 function32, int i11, int i12, int i13, int i14, androidx.compose.runtime.SFMiYa sFMiYa, int i15) {
                nTsRtF9(jqavh, z10, rfq3aa8, str, gMtmhHQ, i10, u080f, function1, function2, function3, function4, function5, function6, function7, function8, function9, function10, function11, function12, function13, function0, function14, function15, function16, function17, function18, function19, function20, function21, function22, function23, function24, function25, function26, function27, function28, function29, function30, function31, function32, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i11 | 1), androidx.compose.runtime.FOuNY.eszJ2B0a(i12), androidx.compose.runtime.FOuNY.eszJ2B0a(i13), androidx.compose.runtime.FOuNY.eszJ2B0a(i14));
                return Unit.INSTANCE;
            }

            public static final boolean ytuWpJ(androidx.compose.runtime.QwG7ExJ qwG7ExJ) {
                return ((Boolean) qwG7ExJ.getValue()).booleanValue();
            }

            public static final boolean ywA25jds(androidx.compose.runtime.QwG7ExJ qwG7ExJ) {
                return ((Boolean) qwG7ExJ.getValue()).booleanValue();
            }

            public static final Unit zY0gbzI(Function1 function1, com.paytm.android.chat.data.models.messages.HicDZW hicDZW) {
                com.paytm.android.chat.data.models.messages.W7Cnq5 w7Cnq5ZDWsfFRp = ((com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst) hicDZW).zDWsfFRp();
                Intrinsics.checkNotNull(w7Cnq5ZDWsfFRp, "null cannot be cast to non-null type com.paytm.android.chat.data.models.messages.ChatMessage.SplitMessageMe");
                function1.invoke((com.paytm.android.chat.data.models.messages.W7Cnq5.U080F) w7Cnq5ZDWsfFRp);
                return Unit.INSTANCE;
            }

            public static final Unit znIff(Function1 function1, com.paytm.android.chat.data.models.messages.W7Cnq5 w7Cnq5) {
                function1.invoke(((com.paytm.android.chat.data.models.messages.W7Cnq5.Lx1jI) w7Cnq5).yxejkub());
                return Unit.INSTANCE;
            }

            public static final Function0 zqwV0(final androidx.compose.foundation.lazy.PGzD6265 pGzD6265) {
                return new Function0() { // from class: com.paytm.android.chat.ui.screen.RNKsLmd
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(IGmZk.ouycaSm(pGzD6265));
                    }
                };
            }
        }
