package com.paytm.android.chat.ui.utils;

import android.content.Context;
import android.widget.Toast;
import androidx.compose.foundation.gestures.YcaGN;
import androidx.compose.material.HTDmd;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.ui.graphics.IY86dI;
import androidx.compose.ui.input.pointer.BgOcqi;
import androidx.compose.ui.input.pointer.RNKsLmd;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CuakH3s9;
import androidx.compose.ui.platform.O4Wup9pT;
import androidx.compose.ui.text.EY5bX;
import androidx.compose.ui.text.ItX6BnZf;
import androidx.compose.ui.text.QLaNltKD;
import androidx.compose.ui.text.ZTkvew3;
import androidx.compose.ui.text.font.IMpOqqn;
import androidx.compose.ui.text.font.PGzD6265;
import androidx.compose.ui.text.font.VI3TfJlk;
import androidx.compose.ui.text.font.ZKBAd;
import androidx.compose.ui.text.style.AXWzg4r;
import androidx.compose.ui.text.style.U080F;
import com.paytm.android.chat.data.models.messages.ComposeList;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.network.utils.RedirectTrail;
import com.paytmbank.walletnew.passbook.utility.PassbookAppUtils;
import fxz8mb.NUIvmoc;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class HicDZW {
    public static final Pattern aXYSYCVY;
    public static final Pattern eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.ui.text.LNd998w $annotatedString;
        final /* synthetic */ Context $context;
        final /* synthetic */ FjjWA4N $layoutResult;
        final /* synthetic */ Function1<String, Unit> $onTaggedUserClick;
        final /* synthetic */ O4Wup9pT $uriHandler;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(FjjWA4N fjjWA4N, androidx.compose.ui.text.LNd998w lNd998w, Function1<? super String, Unit> function1, O4Wup9pT o4Wup9pT, Context context, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$layoutResult = fjjWA4N;
            this.$annotatedString = lNd998w;
            this.$onTaggedUserClick = function1;
            this.$uriHandler = o4Wup9pT;
            this.$context = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$6(FjjWA4N fjjWA4N, androidx.compose.ui.text.LNd998w lNd998w, RNKsLmd rNKsLmd, Function1 function1, O4Wup9pT o4Wup9pT, Context context, fu36n3.W7Cnq5 w7Cnq5) {
            Object objM429constructorimpl;
            Object objM429constructorimpl2;
            QLaNltKD qLaNltKD = (QLaNltKD) fjjWA4N.getValue();
            if (qLaNltKD != null) {
                int iC1pvtY = qLaNltKD.c1pvtY(w7Cnq5.bsO5Vo());
                androidx.compose.ui.text.LNd998w.RFQ3AA8 rfq3aa8 = (androidx.compose.ui.text.LNd998w.RFQ3AA8) CollectionsKt.firstOrNull(lNd998w.rjljd6i(iC1pvtY, iC1pvtY));
                if (rfq3aa8 != null) {
                    if (Intrinsics.areEqual(rfq3aa8.dUI84(), PassbookAppUtils.TYPE_URL)) {
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            o4Wup9pT.eszJ2B0a((String) rfq3aa8.ivfTYNl());
                            objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th2) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
                        }
                        if (Result.m432exceptionOrNullimpl(objM429constructorimpl) != null) {
                            Toast.makeText(context, "No application found to handle this action", 0).show();
                        }
                    } else if (Intrinsics.areEqual(rfq3aa8.dUI84(), "PHONE")) {
                        try {
                            Result.Companion companion3 = Result.INSTANCE;
                            o4Wup9pT.eszJ2B0a(SFMiYa.CALL_URI_CONSTANT_PREFIX + rfq3aa8.ivfTYNl());
                            objM429constructorimpl2 = Result.m429constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th3) {
                            Result.Companion companion4 = Result.INSTANCE;
                            objM429constructorimpl2 = Result.m429constructorimpl(ResultKt.createFailure(th3));
                        }
                        if (Result.m432exceptionOrNullimpl(objM429constructorimpl2) != null) {
                            Toast.makeText(context, "No application found to handle this action", 0).show();
                        }
                    } else if (!Intrinsics.areEqual(rfq3aa8.dUI84(), "text")) {
                        function1.invoke(rfq3aa8.dUI84());
                    }
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = new MY3jR(this.$layoutResult, this.$annotatedString, this.$onTaggedUserClick, this.$uriHandler, this.$context, continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(RNKsLmd rNKsLmd, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(rNKsLmd, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                final RNKsLmd rNKsLmd = (RNKsLmd) this.L$0;
                final FjjWA4N fjjWA4N = this.$layoutResult;
                final androidx.compose.ui.text.LNd998w lNd998w = this.$annotatedString;
                final Function1<String, Unit> function1 = this.$onTaggedUserClick;
                final O4Wup9pT o4Wup9pT = this.$uriHandler;
                final Context context = this.$context;
                Function1 function2 = new Function1() { // from class: com.paytm.android.chat.ui.utils.GU39Hcg
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return HicDZW.MY3jR.invokeSuspend$lambda$6(fjjWA4N, lNd998w, rNKsLmd, function1, o4Wup9pT, context, (fu36n3.W7Cnq5) obj2);
                    }
                };
                this.label = 1;
                if (YcaGN.zPJpxWz(rNKsLmd, null, null, null, function2, this, 7, null) == coroutine_suspended) {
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

    static {
        Pattern patternCompile = Pattern.compile("(?:^|[\\W])((ht|f)tp(s?)://|www\\.)(([\\w\\-]+\\.){1,}?([\\w\\-.~]+/?)*[\\p{Alnum}.,%_=?&#\\-+()\\[\\]*$~@!:/{};']*)", 42);
        Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(...)");
        eszJ2B0a = patternCompile;
        Pattern patternCompile2 = Pattern.compile("(\\d{8,11})", 42);
        Intrinsics.checkNotNullExpressionValue(patternCompile2, "compile(...)");
        aXYSYCVY = patternCompile2;
    }

    public static final Unit dUI84(C2.RFQ3AA8 rfq3aa8, androidx.compose.ui.JQAVH jqavh, int i10, boolean z10, int i11, ZTkvew3 zTkvew3, AAnYcst aAnYcst, Function1 function1, int i12, int i13, androidx.compose.runtime.SFMiYa sFMiYa, int i14) {
        zDWsfFRp(rfq3aa8, jqavh, i10, z10, i11, zTkvew3, aAnYcst, function1, sFMiYa, FOuNY.eszJ2B0a(i12 | 1), i13);
        return Unit.INSTANCE;
    }

    public static final Unit ivfTYNl(String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Unit.INSTANCE;
    }

    public static final List oZ7qYn(String text, ComposeList annotationRange) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(annotationRange, "annotationRange");
        return CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) q1ORKN(text, eszJ2B0a), (Iterable) q1ORKN(text, aXYSYCVY)), (Iterable) qLLw0g(annotationRange));
    }

    public static final Unit osx7Pl0E(FjjWA4N fjjWA4N, AAnYcst aAnYcst, C2.RFQ3AA8 rfq3aa8, QLaNltKD it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        fjjWA4N.setValue(it2);
        if (aAnYcst != null) {
            aAnYcst.q1ORKN(rfq3aa8.eszJ2B0a().qLLw0g());
            aAnYcst.oZ7qYn(it2.uYRSwDm());
            aAnYcst.dUI84(it2.oyaOvpOs(it2.uYRSwDm() - 1));
            aAnYcst.uTIfLNK0(NUIvmoc.dUI84(it2.nyeBEo()));
        }
        return Unit.INSTANCE;
    }

    public static final List q1ORKN(String text, Pattern pattern) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        Matcher matcher = pattern.matcher(text);
        ArrayList arrayList = new ArrayList();
        while (matcher.find()) {
            int iStart = matcher.start(1);
            int iEnd = matcher.end();
            String strSubstring = text.substring(iStart, iEnd);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            if (!StringsKt.startsWith$default(strSubstring, "http://", false, 2, (Object) null) && !StringsKt.startsWith$default(strSubstring, "https://", false, 2, (Object) null) && !zPJpxWz(strSubstring)) {
                strSubstring = "https://" + strSubstring;
            }
            arrayList.add(new LNd998w(strSubstring, iStart, iEnd, null, 8, null));
        }
        return arrayList;
    }

    public static final List qLLw0g(ComposeList listOfAnnotationRange) {
        Intrinsics.checkNotNullParameter(listOfAnnotationRange, "listOfAnnotationRange");
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listOfAnnotationRange, 10));
        Iterator<T> it2 = listOfAnnotationRange.iterator();
        while (it2.hasNext()) {
            androidx.compose.ui.text.LNd998w.RFQ3AA8 rfq3aa8 = (androidx.compose.ui.text.LNd998w.RFQ3AA8) it2.next();
            arrayList.add(new LNd998w((String) rfq3aa8.ivfTYNl(), rfq3aa8.osx7Pl0E(), rfq3aa8.zDWsfFRp(), rfq3aa8.dUI84()));
        }
        return arrayList;
    }

    public static final Pair rjljd6i(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        Matcher matcher = eszJ2B0a.matcher(text);
        if (!matcher.find()) {
            return null;
        }
        matcher.group();
        return new Pair(Integer.valueOf(matcher.start()), Integer.valueOf(matcher.end()));
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0142 A[PHI: r2 r5 r6 r8 r12 r14 r21
  0x0142: PHI (r2v18 com.paytm.android.chat.ui.utils.AAnYcst) = (r2v8 com.paytm.android.chat.ui.utils.AAnYcst), (r2v23 com.paytm.android.chat.ui.utils.AAnYcst) binds: [B:118:0x017f, B:101:0x0140] A[DONT_GENERATE, DONT_INLINE]
  0x0142: PHI (r5v7 androidx.compose.ui.text.ZTkvew3) = (r5v2 androidx.compose.ui.text.ZTkvew3), (r5v1 androidx.compose.ui.text.ZTkvew3) binds: [B:118:0x017f, B:101:0x0140] A[DONT_GENERATE, DONT_INLINE]
  0x0142: PHI (r6v6 int) = (r6v3 int), (r6v2 int) binds: [B:118:0x017f, B:101:0x0140] A[DONT_GENERATE, DONT_INLINE]
  0x0142: PHI (r8v6 androidx.compose.ui.JQAVH) = (r8v3 androidx.compose.ui.JQAVH), (r8v2 androidx.compose.ui.JQAVH) binds: [B:118:0x017f, B:101:0x0140] A[DONT_GENERATE, DONT_INLINE]
  0x0142: PHI (r12v6 int) = (r12v3 int), (r12v2 int) binds: [B:118:0x017f, B:101:0x0140] A[DONT_GENERATE, DONT_INLINE]
  0x0142: PHI (r14v6 boolean) = (r14v3 boolean), (r14v2 boolean) binds: [B:118:0x017f, B:101:0x0140] A[DONT_GENERATE, DONT_INLINE]
  0x0142: PHI (r21v9 int) = (r21v6 int), (r21v5 int) binds: [B:118:0x017f, B:101:0x0140] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:104:0x014f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x0151  */
    /* JADX WARN: Code duplicated, block: B:107:0x0156  */
    /* JADX WARN: Code duplicated, block: B:109:0x015f  */
    /* JADX WARN: Code duplicated, block: B:111:0x0162  */
    /* JADX WARN: Code duplicated, block: B:114:0x016a  */
    /* JADX WARN: Code duplicated, block: B:116:0x017b  */
    /* JADX WARN: Code duplicated, block: B:117:0x017d  */
    /* JADX WARN: Code duplicated, block: B:119:0x0181  */
    /* JADX WARN: Code duplicated, block: B:121:0x0193  */
    /* JADX WARN: Code duplicated, block: B:125:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:128:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:132:0x0223  */
    /* JADX WARN: Code duplicated, block: B:134:0x0249 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:137:0x0251  */
    /* JADX WARN: Code duplicated, block: B:139:0x028e  */
    /* JADX WARN: Code duplicated, block: B:140:0x0299  */
    /* JADX WARN: Code duplicated, block: B:142:0x029f  */
    /* JADX WARN: Code duplicated, block: B:144:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:148:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:151:0x0306  */
    /* JADX WARN: Code duplicated, block: B:152:0x0324 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:153:0x0326  */
    /* JADX WARN: Code duplicated, block: B:154:0x0338 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:155:0x033a  */
    /* JADX WARN: Code duplicated, block: B:156:0x034e  */
    /* JADX WARN: Code duplicated, block: B:160:0x038b  */
    /* JADX WARN: Code duplicated, block: B:161:0x038d  */
    /* JADX WARN: Code duplicated, block: B:164:0x0395  */
    /* JADX WARN: Code duplicated, block: B:168:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:171:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:172:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:175:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:177:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:180:0x0427  */
    /* JADX WARN: Code duplicated, block: B:184:0x043c  */
    /* JADX WARN: Code duplicated, block: B:191:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x0094  */
    /* JADX WARN: Code duplicated, block: B:59:0x009e  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:79:0x00da  */
    /* JADX WARN: Code duplicated, block: B:80:0x00df  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:84:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:93:0x0116  */
    /* JADX WARN: Code duplicated, block: B:95:0x0121  */
    public static final void zDWsfFRp(final C2.RFQ3AA8 text, androidx.compose.ui.JQAVH jqavh, int i10, boolean z10, int i11, ZTkvew3 zTkvew3, AAnYcst aAnYcst, Function1 function1, androidx.compose.runtime.SFMiYa sFMiYa, final int i12, final int i13) {
        int i14;
        androidx.compose.ui.JQAVH jqavh2;
        int i15;
        int iEszJ2B0a;
        int i16;
        int i17;
        boolean z11;
        int i18;
        int i19;
        int i20;
        int i21;
        ZTkvew3 zTkvew4;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        final AAnYcst aAnYcst2;
        Object objSgXstV;
        Function1 function2;
        ZTkvew3 zTkvew5;
        int i27;
        int i28;
        boolean z12;
        int i29;
        Context context;
        O4Wup9pT o4Wup9pT;
        Object objSgXstV2;
        final FjjWA4N fjjWA4N;
        androidx.compose.ui.text.LNd998w.MY3jR mY3jR;
        int i30;
        Iterator it2;
        androidx.compose.ui.text.LNd998w lNd998wRJCQt16;
        boolean z13;
        boolean z14;
        Object objSgXstV3;
        androidx.compose.ui.text.LNd998w lNd998w;
        boolean z15;
        boolean z16;
        Object objSgXstV4;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final AAnYcst aAnYcst3;
        final androidx.compose.ui.JQAVH jqavh3;
        final Function1 function3;
        final int i31;
        final boolean z17;
        final int i32;
        final ZTkvew3 zTkvew6;
        LNd998w lNd998w2;
        Pair pairRjljd6i;
        boolean zZPJpxWz;
        boolean zAreEqual;
        int iAXYSYCVY;
        int iEszJ2B0a2;
        OTtpwH oTtpwHNyeBEo;
        int i33;
        Intrinsics.checkNotNullParameter(text, "text");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(915954109);
        if ((i13 & 1) != 0) {
            i14 = i12 | 6;
        } else if ((i12 & 6) == 0) {
            i14 = (sFMiYaMK94T.mTWLV(text) ? 4 : 2) | i12;
        } else {
            i14 = i12;
        }
        int i34 = i13 & 2;
        if (i34 == 0) {
            if ((i12 & 48) == 0) {
                jqavh2 = jqavh;
                i14 |= sFMiYaMK94T.mTWLV(jqavh2) ? 32 : 16;
            }
            i15 = i13 & 4;
            if (i15 != 0) {
                if ((i12 & 384) == 0) {
                    iEszJ2B0a = i10;
                    if (sFMiYaMK94T.n84TFkA9(iEszJ2B0a)) {
                        i16 = 256;
                    } else {
                        i16 = 128;
                    }
                    i14 |= i16;
                }
                i17 = i13 & 8;
                if (i17 != 0) {
                    if ((i12 & 3072) == 0) {
                        z11 = z10;
                        if (sFMiYaMK94T.rtsRj(z11)) {
                            i18 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                        } else {
                            i18 = RedirectTrail.MAX_SERIALIZED_LEN;
                        }
                        i14 |= i18;
                    }
                    i19 = i13 & 16;
                    if (i19 != 0) {
                        if ((i12 & 24576) == 0) {
                            i20 = i11;
                            if (sFMiYaMK94T.n84TFkA9(i20)) {
                                i21 = SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                            } else {
                                i21 = 8192;
                            }
                            i14 |= i21;
                        }
                        if ((i12 & 196608) == 0) {
                            zTkvew4 = zTkvew3;
                            if ((i13 & 32) == 0 || !sFMiYaMK94T.mTWLV(zTkvew4)) {
                                i33 = 65536;
                            } else {
                                i33 = 131072;
                            }
                            i14 |= i33;
                        } else {
                            zTkvew4 = zTkvew3;
                        }
                        i22 = i13 & 64;
                        if (i22 != 0) {
                            i14 |= 1572864;
                        } else if ((i12 & 1572864) == 0) {
                            if (sFMiYaMK94T.aNB31q(aAnYcst)) {
                                i23 = 1048576;
                            } else {
                                i23 = 524288;
                            }
                            i14 |= i23;
                        }
                        i24 = i13 & 128;
                        if (i24 != 0) {
                            i14 |= 12582912;
                        } else if ((i12 & 12582912) == 0) {
                            if (sFMiYaMK94T.aNB31q(function1)) {
                                i25 = 8388608;
                            } else {
                                i25 = 4194304;
                            }
                            i14 |= i25;
                        }
                        i26 = i14;
                        if ((i14 & 4793491) == 4793490 || !sFMiYaMK94T.aXYSYCVY()) {
                            sFMiYaMK94T.fIz14cTt();
                            if ((i12 & 1) != 0 || sFMiYaMK94T.q1ORKN()) {
                                if (i34 != 0) {
                                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i15 != 0) {
                                    iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                                }
                                if (i17 != 0) {
                                    z11 = true;
                                }
                                if (i19 != 0) {
                                    i20 = Integer.MAX_VALUE;
                                }
                                if ((i13 & 32) != 0) {
                                    i26 &= -458753;
                                    zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                                }
                                if (i22 != 0) {
                                    aAnYcst2 = null;
                                } else {
                                    aAnYcst2 = aAnYcst;
                                }
                                if (i24 != 0) {
                                    sFMiYaMK94T.rJCQt16(1849434622);
                                    objSgXstV = sFMiYaMK94T.sgXstV();
                                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                        objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return HicDZW.ivfTYNl((String) obj);
                                            }
                                        };
                                        sFMiYaMK94T.z3luKc(objSgXstV);
                                    }
                                    function2 = (Function1) objSgXstV;
                                    sFMiYaMK94T.uYRSwDm();
                                }
                                zTkvew5 = zTkvew4;
                                i27 = i20;
                                i28 = iEszJ2B0a;
                                z12 = z11;
                                i29 = i26;
                                sFMiYaMK94T.egsKh();
                                if (Gyx10a.d3penA()) {
                                    Gyx10a.rrOpSI(915954109, i29, -1, "com.paytm.android.chat.ui.utils.LinkifyText (LinkifyText.kt:33)");
                                }
                                context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                o4Wup9pT = (O4Wup9pT) sFMiYaMK94T.gA0EO(CuakH3s9.jAM6dcNA());
                                sFMiYaMK94T.rJCQt16(1849434622);
                                objSgXstV2 = sFMiYaMK94T.sgXstV();
                                if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV2 = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                                    sFMiYaMK94T.z3luKc(objSgXstV2);
                                }
                                fjjWA4N = (FjjWA4N) objSgXstV2;
                                sFMiYaMK94T.uYRSwDm();
                                List listOZ7qYn = oZ7qYn(text.eszJ2B0a().qLLw0g(), text.aXYSYCVY());
                                sFMiYaMK94T.rJCQt16(-236374275);
                                i30 = i29;
                                mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                                mY3jR.zPJpxWz(text.eszJ2B0a().qLLw0g());
                                sFMiYaMK94T.rJCQt16(-236371677);
                                for (it2 = listOZ7qYn.iterator(); it2.hasNext(); it2 = it2) {
                                    lNd998w2 = (LNd998w) it2.next();
                                    pairRjljd6i = rjljd6i(lNd998w2.zDWsfFRp());
                                    zZPJpxWz = zPJpxWz(lNd998w2.zDWsfFRp());
                                    zAreEqual = Intrinsics.areEqual(lNd998w2.eLbhX59K(), "text");
                                    sFMiYaMK94T.rJCQt16(-236367008);
                                    if (pairRjljd6i == null || zZPJpxWz) {
                                        EY5bX eY5bX = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                                        if (pairRjljd6i != null) {
                                            iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                                        } else {
                                            iAXYSYCVY = lNd998w2.aXYSYCVY();
                                        }
                                        if (pairRjljd6i != null) {
                                            iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                                        } else {
                                            iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                                        }
                                        mY3jR.zDWsfFRp(eY5bX, iAXYSYCVY, iEszJ2B0a2);
                                    }
                                    sFMiYaMK94T.uYRSwDm();
                                    sFMiYaMK94T.rJCQt16(-236351280);
                                    if (zAreEqual == 0) {
                                        mY3jR.zDWsfFRp(new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textPrimaryStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65534, (DefaultConstructorMarker) null), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                                    }
                                    sFMiYaMK94T.uYRSwDm();
                                    if (pairRjljd6i != null) {
                                        mY3jR.aXYSYCVY(PassbookAppUtils.TYPE_URL, lNd998w2.zDWsfFRp(), ((Number) pairRjljd6i.getFirst()).intValue(), ((Number) pairRjljd6i.getSecond()).intValue());
                                    } else if (zZPJpxWz) {
                                        mY3jR.aXYSYCVY("PHONE", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                                    } else if (zAreEqual) {
                                        mY3jR.aXYSYCVY("text", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                                    } else {
                                        mY3jR.aXYSYCVY(lNd998w2.eLbhX59K(), lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                                    }
                                }
                                sFMiYaMK94T.uYRSwDm();
                                lNd998wRJCQt16 = mY3jR.rJCQt16();
                                sFMiYaMK94T.uYRSwDm();
                                Unit unit = Unit.INSTANCE;
                                sFMiYaMK94T.rJCQt16(-1224400529);
                                boolean zMTWLV = sFMiYaMK94T.mTWLV(lNd998wRJCQt16) | sFMiYaMK94T.aNB31q(o4Wup9pT) | sFMiYaMK94T.aNB31q(context);
                                if ((i30 & 29360128) == 8388608) {
                                    z13 = true;
                                } else {
                                    z13 = false;
                                }
                                z14 = zMTWLV | z13;
                                objSgXstV3 = sFMiYaMK94T.sgXstV();
                                if (!z14 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                                    lNd998w = lNd998wRJCQt16;
                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                } else {
                                    lNd998w = lNd998wRJCQt16;
                                }
                                sFMiYaMK94T.uYRSwDm();
                                androidx.compose.ui.JQAVH jqavhZDWsfFRp = BgOcqi.zDWsfFRp(jqavh2, unit, (Function2) objSgXstV3);
                                sFMiYaMK94T.rJCQt16(-1746271574);
                                boolean zANB31q = sFMiYaMK94T.aNB31q(aAnYcst2);
                                if ((i30 & 14) == 4) {
                                    z15 = true;
                                } else {
                                    z15 = false;
                                }
                                z16 = zANB31q | z15;
                                objSgXstV4 = sFMiYaMK94T.sgXstV();
                                if (z16 || objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV4);
                                }
                                sFMiYaMK94T.uYRSwDm();
                                sFMiYa2 = sFMiYaMK94T;
                                HTDmd.eLbhX59K(lNd998w, jqavhZDWsfFRp, 0L, 0L, null, null, null, 0L, null, null, 0L, i28, z12, i27, 0, null, (Function1) objSgXstV4, zTkvew5, sFMiYa2, 0, ((i30 >> 3) & 8176) | ((i30 << 6) & 29360128), 51196);
                                if (Gyx10a.d3penA()) {
                                    Gyx10a.m7KrVcu();
                                }
                                Function1 function4 = function2;
                                aAnYcst3 = aAnYcst2;
                                jqavh3 = jqavh2;
                                function3 = function4;
                                i31 = i28;
                                z17 = z12;
                                i32 = i27;
                                zTkvew6 = zTkvew5;
                            } else {
                                sFMiYaMK94T.qLLw0g();
                                if ((i13 & 32) != 0) {
                                    function2 = function1;
                                    zTkvew5 = zTkvew4;
                                    i27 = i20;
                                    i28 = iEszJ2B0a;
                                    z12 = z11;
                                    i29 = i26 & (-458753);
                                    aAnYcst2 = aAnYcst;
                                } else {
                                    aAnYcst2 = aAnYcst;
                                }
                                sFMiYaMK94T.egsKh();
                                if (Gyx10a.d3penA()) {
                                    Gyx10a.rrOpSI(915954109, i29, -1, "com.paytm.android.chat.ui.utils.LinkifyText (LinkifyText.kt:33)");
                                }
                                context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                o4Wup9pT = (O4Wup9pT) sFMiYaMK94T.gA0EO(CuakH3s9.jAM6dcNA());
                                sFMiYaMK94T.rJCQt16(1849434622);
                                objSgXstV2 = sFMiYaMK94T.sgXstV();
                                if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV2 = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                                    sFMiYaMK94T.z3luKc(objSgXstV2);
                                }
                                fjjWA4N = (FjjWA4N) objSgXstV2;
                                sFMiYaMK94T.uYRSwDm();
                                List listOZ7qYn2 = oZ7qYn(text.eszJ2B0a().qLLw0g(), text.aXYSYCVY());
                                sFMiYaMK94T.rJCQt16(-236374275);
                                i30 = i29;
                                mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                                mY3jR.zPJpxWz(text.eszJ2B0a().qLLw0g());
                                sFMiYaMK94T.rJCQt16(-236371677);
                                while (it2.hasNext()) {
                                    lNd998w2 = (LNd998w) it2.next();
                                    pairRjljd6i = rjljd6i(lNd998w2.zDWsfFRp());
                                    zZPJpxWz = zPJpxWz(lNd998w2.zDWsfFRp());
                                    zAreEqual = Intrinsics.areEqual(lNd998w2.eLbhX59K(), "text");
                                    sFMiYaMK94T.rJCQt16(-236367008);
                                    if (pairRjljd6i == null) {
                                        EY5bX eY5bX2 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                                        if (pairRjljd6i != null) {
                                            iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                                        } else {
                                            iAXYSYCVY = lNd998w2.aXYSYCVY();
                                        }
                                        if (pairRjljd6i != null) {
                                            iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                                        } else {
                                            iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                                        }
                                        mY3jR.zDWsfFRp(eY5bX2, iAXYSYCVY, iEszJ2B0a2);
                                    } else {
                                        EY5bX eY5bX3 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                                        if (pairRjljd6i != null) {
                                            iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                                        } else {
                                            iAXYSYCVY = lNd998w2.aXYSYCVY();
                                        }
                                        if (pairRjljd6i != null) {
                                            iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                                        } else {
                                            iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                                        }
                                        mY3jR.zDWsfFRp(eY5bX3, iAXYSYCVY, iEszJ2B0a2);
                                    }
                                    sFMiYaMK94T.uYRSwDm();
                                    sFMiYaMK94T.rJCQt16(-236351280);
                                    if (zAreEqual == 0) {
                                        mY3jR.zDWsfFRp(new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textPrimaryStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65534, (DefaultConstructorMarker) null), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                                    }
                                    sFMiYaMK94T.uYRSwDm();
                                    if (pairRjljd6i != null) {
                                        mY3jR.aXYSYCVY(PassbookAppUtils.TYPE_URL, lNd998w2.zDWsfFRp(), ((Number) pairRjljd6i.getFirst()).intValue(), ((Number) pairRjljd6i.getSecond()).intValue());
                                    } else if (zZPJpxWz) {
                                        mY3jR.aXYSYCVY("PHONE", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                                    } else if (zAreEqual) {
                                        mY3jR.aXYSYCVY(lNd998w2.eLbhX59K(), lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                                    } else {
                                        mY3jR.aXYSYCVY("text", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                                    }
                                }
                                sFMiYaMK94T.uYRSwDm();
                                lNd998wRJCQt16 = mY3jR.rJCQt16();
                                sFMiYaMK94T.uYRSwDm();
                                Unit unit2 = Unit.INSTANCE;
                                sFMiYaMK94T.rJCQt16(-1224400529);
                                boolean zMTWLV2 = sFMiYaMK94T.mTWLV(lNd998wRJCQt16) | sFMiYaMK94T.aNB31q(o4Wup9pT) | sFMiYaMK94T.aNB31q(context);
                                if ((i30 & 29360128) == 8388608) {
                                    z13 = true;
                                } else {
                                    z13 = false;
                                }
                                z14 = zMTWLV2 | z13;
                                objSgXstV3 = sFMiYaMK94T.sgXstV();
                                if (z14) {
                                    objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                                    lNd998w = lNd998wRJCQt16;
                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                } else {
                                    objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                                    lNd998w = lNd998wRJCQt16;
                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                }
                                sFMiYaMK94T.uYRSwDm();
                                androidx.compose.ui.JQAVH jqavhZDWsfFRp2 = BgOcqi.zDWsfFRp(jqavh2, unit2, (Function2) objSgXstV3);
                                sFMiYaMK94T.rJCQt16(-1746271574);
                                boolean zANB31q2 = sFMiYaMK94T.aNB31q(aAnYcst2);
                                if ((i30 & 14) == 4) {
                                    z15 = true;
                                } else {
                                    z15 = false;
                                }
                                z16 = zANB31q2 | z15;
                                objSgXstV4 = sFMiYaMK94T.sgXstV();
                                if (z16) {
                                    objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV4);
                                } else {
                                    objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV4);
                                }
                                sFMiYaMK94T.uYRSwDm();
                                sFMiYa2 = sFMiYaMK94T;
                                HTDmd.eLbhX59K(lNd998w, jqavhZDWsfFRp2, 0L, 0L, null, null, null, 0L, null, null, 0L, i28, z12, i27, 0, null, (Function1) objSgXstV4, zTkvew5, sFMiYa2, 0, ((i30 >> 3) & 8176) | ((i30 << 6) & 29360128), 51196);
                                if (Gyx10a.d3penA()) {
                                    Gyx10a.m7KrVcu();
                                }
                                Function1 function5 = function2;
                                aAnYcst3 = aAnYcst2;
                                jqavh3 = jqavh2;
                                function3 = function5;
                                i31 = i28;
                                z17 = z12;
                                i32 = i27;
                                zTkvew6 = zTkvew5;
                            }
                            function2 = function1;
                            zTkvew5 = zTkvew4;
                            i27 = i20;
                            i28 = iEszJ2B0a;
                            z12 = z11;
                            i29 = i26;
                            sFMiYaMK94T.egsKh();
                            if (Gyx10a.d3penA()) {
                                Gyx10a.rrOpSI(915954109, i29, -1, "com.paytm.android.chat.ui.utils.LinkifyText (LinkifyText.kt:33)");
                            }
                            context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                            o4Wup9pT = (O4Wup9pT) sFMiYaMK94T.gA0EO(CuakH3s9.jAM6dcNA());
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV2 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV2 = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                                sFMiYaMK94T.z3luKc(objSgXstV2);
                            }
                            fjjWA4N = (FjjWA4N) objSgXstV2;
                            sFMiYaMK94T.uYRSwDm();
                            List listOZ7qYn3 = oZ7qYn(text.eszJ2B0a().qLLw0g(), text.aXYSYCVY());
                            sFMiYaMK94T.rJCQt16(-236374275);
                            i30 = i29;
                            mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                            mY3jR.zPJpxWz(text.eszJ2B0a().qLLw0g());
                            sFMiYaMK94T.rJCQt16(-236371677);
                            while (it2.hasNext()) {
                                lNd998w2 = (LNd998w) it2.next();
                                pairRjljd6i = rjljd6i(lNd998w2.zDWsfFRp());
                                zZPJpxWz = zPJpxWz(lNd998w2.zDWsfFRp());
                                zAreEqual = Intrinsics.areEqual(lNd998w2.eLbhX59K(), "text");
                                sFMiYaMK94T.rJCQt16(-236367008);
                                if (pairRjljd6i == null) {
                                    EY5bX eY5bX4 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                                    if (pairRjljd6i != null) {
                                        iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                                    } else {
                                        iAXYSYCVY = lNd998w2.aXYSYCVY();
                                    }
                                    if (pairRjljd6i != null) {
                                        iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                                    } else {
                                        iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                                    }
                                    mY3jR.zDWsfFRp(eY5bX4, iAXYSYCVY, iEszJ2B0a2);
                                } else {
                                    EY5bX eY5bX5 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                                    if (pairRjljd6i != null) {
                                        iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                                    } else {
                                        iAXYSYCVY = lNd998w2.aXYSYCVY();
                                    }
                                    if (pairRjljd6i != null) {
                                        iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                                    } else {
                                        iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                                    }
                                    mY3jR.zDWsfFRp(eY5bX5, iAXYSYCVY, iEszJ2B0a2);
                                }
                                sFMiYaMK94T.uYRSwDm();
                                sFMiYaMK94T.rJCQt16(-236351280);
                                if (zAreEqual == 0) {
                                    mY3jR.zDWsfFRp(new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textPrimaryStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65534, (DefaultConstructorMarker) null), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                                }
                                sFMiYaMK94T.uYRSwDm();
                                if (pairRjljd6i != null) {
                                    mY3jR.aXYSYCVY(PassbookAppUtils.TYPE_URL, lNd998w2.zDWsfFRp(), ((Number) pairRjljd6i.getFirst()).intValue(), ((Number) pairRjljd6i.getSecond()).intValue());
                                } else if (zZPJpxWz) {
                                    mY3jR.aXYSYCVY("PHONE", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                                } else if (zAreEqual) {
                                    mY3jR.aXYSYCVY(lNd998w2.eLbhX59K(), lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                                } else {
                                    mY3jR.aXYSYCVY("text", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                                }
                            }
                            sFMiYaMK94T.uYRSwDm();
                            lNd998wRJCQt16 = mY3jR.rJCQt16();
                            sFMiYaMK94T.uYRSwDm();
                            Unit unit3 = Unit.INSTANCE;
                            sFMiYaMK94T.rJCQt16(-1224400529);
                            boolean zMTWLV3 = sFMiYaMK94T.mTWLV(lNd998wRJCQt16) | sFMiYaMK94T.aNB31q(o4Wup9pT) | sFMiYaMK94T.aNB31q(context);
                            if ((i30 & 29360128) == 8388608) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            z14 = zMTWLV3 | z13;
                            objSgXstV3 = sFMiYaMK94T.sgXstV();
                            if (z14) {
                                objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                                lNd998w = lNd998wRJCQt16;
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            } else {
                                objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                                lNd998w = lNd998wRJCQt16;
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            androidx.compose.ui.JQAVH jqavhZDWsfFRp3 = BgOcqi.zDWsfFRp(jqavh2, unit3, (Function2) objSgXstV3);
                            sFMiYaMK94T.rJCQt16(-1746271574);
                            boolean zANB31q3 = sFMiYaMK94T.aNB31q(aAnYcst2);
                            if ((i30 & 14) == 4) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            z16 = zANB31q3 | z15;
                            objSgXstV4 = sFMiYaMK94T.sgXstV();
                            if (z16) {
                                objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV4);
                            } else {
                                objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV4);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            sFMiYa2 = sFMiYaMK94T;
                            HTDmd.eLbhX59K(lNd998w, jqavhZDWsfFRp3, 0L, 0L, null, null, null, 0L, null, null, 0L, i28, z12, i27, 0, null, (Function1) objSgXstV4, zTkvew5, sFMiYa2, 0, ((i30 >> 3) & 8176) | ((i30 << 6) & 29360128), 51196);
                            if (Gyx10a.d3penA()) {
                                Gyx10a.m7KrVcu();
                            }
                            Function1 function6 = function2;
                            aAnYcst3 = aAnYcst2;
                            jqavh3 = jqavh2;
                            function3 = function6;
                            i31 = i28;
                            z17 = z12;
                            i32 = i27;
                            zTkvew6 = zTkvew5;
                        } else {
                            sFMiYaMK94T.qLLw0g();
                            int i35 = i20;
                            zTkvew6 = zTkvew4;
                            i32 = i35;
                            aAnYcst3 = aAnYcst;
                            sFMiYa2 = sFMiYaMK94T;
                            jqavh3 = jqavh2;
                            i31 = iEszJ2B0a;
                            z17 = z11;
                            function3 = function1;
                        }
                        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.utils.W7Cnq5
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return HicDZW.dUI84(text, jqavh3, i31, z17, i32, zTkvew6, aAnYcst3, function3, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i14 |= 24576;
                    i20 = i11;
                    if ((i12 & 196608) == 0) {
                        zTkvew4 = zTkvew3;
                        if ((i13 & 32) == 0) {
                            i33 = 65536;
                        } else {
                            i33 = 65536;
                        }
                        i14 |= i33;
                    } else {
                        zTkvew4 = zTkvew3;
                    }
                    i22 = i13 & 64;
                    if (i22 != 0) {
                        i14 |= 1572864;
                    } else if ((i12 & 1572864) == 0) {
                        if (sFMiYaMK94T.aNB31q(aAnYcst)) {
                            i23 = 1048576;
                        } else {
                            i23 = 524288;
                        }
                        i14 |= i23;
                    }
                    i24 = i13 & 128;
                    if (i24 != 0) {
                        i14 |= 12582912;
                    } else if ((i12 & 12582912) == 0) {
                        if (sFMiYaMK94T.aNB31q(function1)) {
                            i25 = 8388608;
                        } else {
                            i25 = 4194304;
                        }
                        i14 |= i25;
                    }
                    i26 = i14;
                    if ((i14 & 4793491) == 4793490) {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i12 & 1) != 0) {
                            if (i34 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i15 != 0) {
                                iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                            }
                            if (i17 != 0) {
                                z11 = true;
                            }
                            if (i19 != 0) {
                                i20 = Integer.MAX_VALUE;
                            }
                            if ((i13 & 32) != 0) {
                                i26 &= -458753;
                                zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                            }
                            if (i22 != 0) {
                                aAnYcst2 = null;
                            } else {
                                aAnYcst2 = aAnYcst;
                            }
                            if (i24 != 0) {
                                sFMiYaMK94T.rJCQt16(1849434622);
                                objSgXstV = sFMiYaMK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return HicDZW.ivfTYNl((String) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV);
                                }
                                function2 = (Function1) objSgXstV;
                                sFMiYaMK94T.uYRSwDm();
                            } else {
                                function2 = function1;
                            }
                            zTkvew5 = zTkvew4;
                            i27 = i20;
                            i28 = iEszJ2B0a;
                            z12 = z11;
                            i29 = i26;
                        } else {
                            if (i34 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i15 != 0) {
                                iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                            }
                            if (i17 != 0) {
                                z11 = true;
                            }
                            if (i19 != 0) {
                                i20 = Integer.MAX_VALUE;
                            }
                            if ((i13 & 32) != 0) {
                                i26 &= -458753;
                                zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                            }
                            if (i22 != 0) {
                                aAnYcst2 = null;
                            } else {
                                aAnYcst2 = aAnYcst;
                            }
                            if (i24 != 0) {
                                sFMiYaMK94T.rJCQt16(1849434622);
                                objSgXstV = sFMiYaMK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return HicDZW.ivfTYNl((String) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV);
                                }
                                function2 = (Function1) objSgXstV;
                                sFMiYaMK94T.uYRSwDm();
                            } else {
                                function2 = function1;
                            }
                            zTkvew5 = zTkvew4;
                            i27 = i20;
                            i28 = iEszJ2B0a;
                            z12 = z11;
                            i29 = i26;
                        }
                        sFMiYaMK94T.egsKh();
                        if (Gyx10a.d3penA()) {
                            Gyx10a.rrOpSI(915954109, i29, -1, "com.paytm.android.chat.ui.utils.LinkifyText (LinkifyText.kt:33)");
                        }
                        context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                        o4Wup9pT = (O4Wup9pT) sFMiYaMK94T.gA0EO(CuakH3s9.jAM6dcNA());
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        fjjWA4N = (FjjWA4N) objSgXstV2;
                        sFMiYaMK94T.uYRSwDm();
                        List listOZ7qYn4 = oZ7qYn(text.eszJ2B0a().qLLw0g(), text.aXYSYCVY());
                        sFMiYaMK94T.rJCQt16(-236374275);
                        i30 = i29;
                        mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                        mY3jR.zPJpxWz(text.eszJ2B0a().qLLw0g());
                        sFMiYaMK94T.rJCQt16(-236371677);
                        while (it2.hasNext()) {
                            lNd998w2 = (LNd998w) it2.next();
                            pairRjljd6i = rjljd6i(lNd998w2.zDWsfFRp());
                            zZPJpxWz = zPJpxWz(lNd998w2.zDWsfFRp());
                            zAreEqual = Intrinsics.areEqual(lNd998w2.eLbhX59K(), "text");
                            sFMiYaMK94T.rJCQt16(-236367008);
                            if (pairRjljd6i == null) {
                                EY5bX eY5bX6 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                                if (pairRjljd6i != null) {
                                    iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                                } else {
                                    iAXYSYCVY = lNd998w2.aXYSYCVY();
                                }
                                if (pairRjljd6i != null) {
                                    iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                                } else {
                                    iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                                }
                                mY3jR.zDWsfFRp(eY5bX6, iAXYSYCVY, iEszJ2B0a2);
                            } else {
                                EY5bX eY5bX7 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                                if (pairRjljd6i != null) {
                                    iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                                } else {
                                    iAXYSYCVY = lNd998w2.aXYSYCVY();
                                }
                                if (pairRjljd6i != null) {
                                    iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                                } else {
                                    iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                                }
                                mY3jR.zDWsfFRp(eY5bX7, iAXYSYCVY, iEszJ2B0a2);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            sFMiYaMK94T.rJCQt16(-236351280);
                            if (zAreEqual == 0) {
                                mY3jR.zDWsfFRp(new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textPrimaryStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65534, (DefaultConstructorMarker) null), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                            }
                            sFMiYaMK94T.uYRSwDm();
                            if (pairRjljd6i != null) {
                                mY3jR.aXYSYCVY(PassbookAppUtils.TYPE_URL, lNd998w2.zDWsfFRp(), ((Number) pairRjljd6i.getFirst()).intValue(), ((Number) pairRjljd6i.getSecond()).intValue());
                            } else if (zZPJpxWz) {
                                mY3jR.aXYSYCVY("PHONE", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                            } else if (zAreEqual) {
                                mY3jR.aXYSYCVY(lNd998w2.eLbhX59K(), lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                            } else {
                                mY3jR.aXYSYCVY("text", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                            }
                        }
                        sFMiYaMK94T.uYRSwDm();
                        lNd998wRJCQt16 = mY3jR.rJCQt16();
                        sFMiYaMK94T.uYRSwDm();
                        Unit unit4 = Unit.INSTANCE;
                        sFMiYaMK94T.rJCQt16(-1224400529);
                        boolean zMTWLV4 = sFMiYaMK94T.mTWLV(lNd998wRJCQt16) | sFMiYaMK94T.aNB31q(o4Wup9pT) | sFMiYaMK94T.aNB31q(context);
                        if ((i30 & 29360128) == 8388608) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        z14 = zMTWLV4 | z13;
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (z14) {
                            objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                            lNd998w = lNd998wRJCQt16;
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        } else {
                            objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                            lNd998w = lNd998wRJCQt16;
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhZDWsfFRp4 = BgOcqi.zDWsfFRp(jqavh2, unit4, (Function2) objSgXstV3);
                        sFMiYaMK94T.rJCQt16(-1746271574);
                        boolean zANB31q4 = sFMiYaMK94T.aNB31q(aAnYcst2);
                        if ((i30 & 14) == 4) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        z16 = zANB31q4 | z15;
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (z16) {
                            objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        } else {
                            objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYa2 = sFMiYaMK94T;
                        HTDmd.eLbhX59K(lNd998w, jqavhZDWsfFRp4, 0L, 0L, null, null, null, 0L, null, null, 0L, i28, z12, i27, 0, null, (Function1) objSgXstV4, zTkvew5, sFMiYa2, 0, ((i30 >> 3) & 8176) | ((i30 << 6) & 29360128), 51196);
                        if (Gyx10a.d3penA()) {
                            Gyx10a.m7KrVcu();
                        }
                        Function1 function7 = function2;
                        aAnYcst3 = aAnYcst2;
                        jqavh3 = jqavh2;
                        function3 = function7;
                        i31 = i28;
                        z17 = z12;
                        i32 = i27;
                        zTkvew6 = zTkvew5;
                    } else {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i12 & 1) != 0) {
                            if (i34 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i15 != 0) {
                                iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                            }
                            if (i17 != 0) {
                                z11 = true;
                            }
                            if (i19 != 0) {
                                i20 = Integer.MAX_VALUE;
                            }
                            if ((i13 & 32) != 0) {
                                i26 &= -458753;
                                zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                            }
                            if (i22 != 0) {
                                aAnYcst2 = null;
                            } else {
                                aAnYcst2 = aAnYcst;
                            }
                            if (i24 != 0) {
                                sFMiYaMK94T.rJCQt16(1849434622);
                                objSgXstV = sFMiYaMK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return HicDZW.ivfTYNl((String) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV);
                                }
                                function2 = (Function1) objSgXstV;
                                sFMiYaMK94T.uYRSwDm();
                            } else {
                                function2 = function1;
                            }
                            zTkvew5 = zTkvew4;
                            i27 = i20;
                            i28 = iEszJ2B0a;
                            z12 = z11;
                            i29 = i26;
                        } else {
                            if (i34 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i15 != 0) {
                                iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                            }
                            if (i17 != 0) {
                                z11 = true;
                            }
                            if (i19 != 0) {
                                i20 = Integer.MAX_VALUE;
                            }
                            if ((i13 & 32) != 0) {
                                i26 &= -458753;
                                zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                            }
                            if (i22 != 0) {
                                aAnYcst2 = null;
                            } else {
                                aAnYcst2 = aAnYcst;
                            }
                            if (i24 != 0) {
                                sFMiYaMK94T.rJCQt16(1849434622);
                                objSgXstV = sFMiYaMK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return HicDZW.ivfTYNl((String) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV);
                                }
                                function2 = (Function1) objSgXstV;
                                sFMiYaMK94T.uYRSwDm();
                            } else {
                                function2 = function1;
                            }
                            zTkvew5 = zTkvew4;
                            i27 = i20;
                            i28 = iEszJ2B0a;
                            z12 = z11;
                            i29 = i26;
                        }
                        sFMiYaMK94T.egsKh();
                        if (Gyx10a.d3penA()) {
                            Gyx10a.rrOpSI(915954109, i29, -1, "com.paytm.android.chat.ui.utils.LinkifyText (LinkifyText.kt:33)");
                        }
                        context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                        o4Wup9pT = (O4Wup9pT) sFMiYaMK94T.gA0EO(CuakH3s9.jAM6dcNA());
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        fjjWA4N = (FjjWA4N) objSgXstV2;
                        sFMiYaMK94T.uYRSwDm();
                        List listOZ7qYn5 = oZ7qYn(text.eszJ2B0a().qLLw0g(), text.aXYSYCVY());
                        sFMiYaMK94T.rJCQt16(-236374275);
                        i30 = i29;
                        mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                        mY3jR.zPJpxWz(text.eszJ2B0a().qLLw0g());
                        sFMiYaMK94T.rJCQt16(-236371677);
                        while (it2.hasNext()) {
                            lNd998w2 = (LNd998w) it2.next();
                            pairRjljd6i = rjljd6i(lNd998w2.zDWsfFRp());
                            zZPJpxWz = zPJpxWz(lNd998w2.zDWsfFRp());
                            zAreEqual = Intrinsics.areEqual(lNd998w2.eLbhX59K(), "text");
                            sFMiYaMK94T.rJCQt16(-236367008);
                            if (pairRjljd6i == null) {
                                EY5bX eY5bX8 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                                if (pairRjljd6i != null) {
                                    iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                                } else {
                                    iAXYSYCVY = lNd998w2.aXYSYCVY();
                                }
                                if (pairRjljd6i != null) {
                                    iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                                } else {
                                    iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                                }
                                mY3jR.zDWsfFRp(eY5bX8, iAXYSYCVY, iEszJ2B0a2);
                            } else {
                                EY5bX eY5bX9 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                                if (pairRjljd6i != null) {
                                    iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                                } else {
                                    iAXYSYCVY = lNd998w2.aXYSYCVY();
                                }
                                if (pairRjljd6i != null) {
                                    iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                                } else {
                                    iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                                }
                                mY3jR.zDWsfFRp(eY5bX9, iAXYSYCVY, iEszJ2B0a2);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            sFMiYaMK94T.rJCQt16(-236351280);
                            if (zAreEqual == 0) {
                                mY3jR.zDWsfFRp(new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textPrimaryStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65534, (DefaultConstructorMarker) null), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                            }
                            sFMiYaMK94T.uYRSwDm();
                            if (pairRjljd6i != null) {
                                mY3jR.aXYSYCVY(PassbookAppUtils.TYPE_URL, lNd998w2.zDWsfFRp(), ((Number) pairRjljd6i.getFirst()).intValue(), ((Number) pairRjljd6i.getSecond()).intValue());
                            } else if (zZPJpxWz) {
                                mY3jR.aXYSYCVY("PHONE", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                            } else if (zAreEqual) {
                                mY3jR.aXYSYCVY(lNd998w2.eLbhX59K(), lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                            } else {
                                mY3jR.aXYSYCVY("text", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                            }
                        }
                        sFMiYaMK94T.uYRSwDm();
                        lNd998wRJCQt16 = mY3jR.rJCQt16();
                        sFMiYaMK94T.uYRSwDm();
                        Unit unit5 = Unit.INSTANCE;
                        sFMiYaMK94T.rJCQt16(-1224400529);
                        boolean zMTWLV5 = sFMiYaMK94T.mTWLV(lNd998wRJCQt16) | sFMiYaMK94T.aNB31q(o4Wup9pT) | sFMiYaMK94T.aNB31q(context);
                        if ((i30 & 29360128) == 8388608) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        z14 = zMTWLV5 | z13;
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (z14) {
                            objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                            lNd998w = lNd998wRJCQt16;
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        } else {
                            objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                            lNd998w = lNd998wRJCQt16;
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhZDWsfFRp5 = BgOcqi.zDWsfFRp(jqavh2, unit5, (Function2) objSgXstV3);
                        sFMiYaMK94T.rJCQt16(-1746271574);
                        boolean zANB31q5 = sFMiYaMK94T.aNB31q(aAnYcst2);
                        if ((i30 & 14) == 4) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        z16 = zANB31q5 | z15;
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (z16) {
                            objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        } else {
                            objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYa2 = sFMiYaMK94T;
                        HTDmd.eLbhX59K(lNd998w, jqavhZDWsfFRp5, 0L, 0L, null, null, null, 0L, null, null, 0L, i28, z12, i27, 0, null, (Function1) objSgXstV4, zTkvew5, sFMiYa2, 0, ((i30 >> 3) & 8176) | ((i30 << 6) & 29360128), 51196);
                        if (Gyx10a.d3penA()) {
                            Gyx10a.m7KrVcu();
                        }
                        Function1 function8 = function2;
                        aAnYcst3 = aAnYcst2;
                        jqavh3 = jqavh2;
                        function3 = function8;
                        i31 = i28;
                        z17 = z12;
                        i32 = i27;
                        zTkvew6 = zTkvew5;
                    }
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.utils.W7Cnq5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return HicDZW.dUI84(text, jqavh3, i31, z17, i32, zTkvew6, aAnYcst3, function3, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i14 |= 3072;
                z11 = z10;
                i19 = i13 & 16;
                if (i19 != 0) {
                    if ((i12 & 24576) == 0) {
                        i20 = i11;
                        if (sFMiYaMK94T.n84TFkA9(i20)) {
                            i21 = SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                        } else {
                            i21 = 8192;
                        }
                        i14 |= i21;
                    }
                    if ((i12 & 196608) == 0) {
                        zTkvew4 = zTkvew3;
                        if ((i13 & 32) == 0) {
                            i33 = 65536;
                        } else {
                            i33 = 65536;
                        }
                        i14 |= i33;
                    } else {
                        zTkvew4 = zTkvew3;
                    }
                    i22 = i13 & 64;
                    if (i22 != 0) {
                        i14 |= 1572864;
                    } else if ((i12 & 1572864) == 0) {
                        if (sFMiYaMK94T.aNB31q(aAnYcst)) {
                            i23 = 1048576;
                        } else {
                            i23 = 524288;
                        }
                        i14 |= i23;
                    }
                    i24 = i13 & 128;
                    if (i24 != 0) {
                        i14 |= 12582912;
                    } else if ((i12 & 12582912) == 0) {
                        if (sFMiYaMK94T.aNB31q(function1)) {
                            i25 = 8388608;
                        } else {
                            i25 = 4194304;
                        }
                        i14 |= i25;
                    }
                    i26 = i14;
                    if ((i14 & 4793491) == 4793490) {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i12 & 1) != 0) {
                            if (i34 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i15 != 0) {
                                iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                            }
                            if (i17 != 0) {
                                z11 = true;
                            }
                            if (i19 != 0) {
                                i20 = Integer.MAX_VALUE;
                            }
                            if ((i13 & 32) != 0) {
                                i26 &= -458753;
                                zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                            }
                            if (i22 != 0) {
                                aAnYcst2 = null;
                            } else {
                                aAnYcst2 = aAnYcst;
                            }
                            if (i24 != 0) {
                                sFMiYaMK94T.rJCQt16(1849434622);
                                objSgXstV = sFMiYaMK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return HicDZW.ivfTYNl((String) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV);
                                }
                                function2 = (Function1) objSgXstV;
                                sFMiYaMK94T.uYRSwDm();
                            } else {
                                function2 = function1;
                            }
                            zTkvew5 = zTkvew4;
                            i27 = i20;
                            i28 = iEszJ2B0a;
                            z12 = z11;
                            i29 = i26;
                        } else {
                            if (i34 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i15 != 0) {
                                iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                            }
                            if (i17 != 0) {
                                z11 = true;
                            }
                            if (i19 != 0) {
                                i20 = Integer.MAX_VALUE;
                            }
                            if ((i13 & 32) != 0) {
                                i26 &= -458753;
                                zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                            }
                            if (i22 != 0) {
                                aAnYcst2 = null;
                            } else {
                                aAnYcst2 = aAnYcst;
                            }
                            if (i24 != 0) {
                                sFMiYaMK94T.rJCQt16(1849434622);
                                objSgXstV = sFMiYaMK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return HicDZW.ivfTYNl((String) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV);
                                }
                                function2 = (Function1) objSgXstV;
                                sFMiYaMK94T.uYRSwDm();
                            } else {
                                function2 = function1;
                            }
                            zTkvew5 = zTkvew4;
                            i27 = i20;
                            i28 = iEszJ2B0a;
                            z12 = z11;
                            i29 = i26;
                        }
                        sFMiYaMK94T.egsKh();
                        if (Gyx10a.d3penA()) {
                            Gyx10a.rrOpSI(915954109, i29, -1, "com.paytm.android.chat.ui.utils.LinkifyText (LinkifyText.kt:33)");
                        }
                        context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                        o4Wup9pT = (O4Wup9pT) sFMiYaMK94T.gA0EO(CuakH3s9.jAM6dcNA());
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        fjjWA4N = (FjjWA4N) objSgXstV2;
                        sFMiYaMK94T.uYRSwDm();
                        List listOZ7qYn6 = oZ7qYn(text.eszJ2B0a().qLLw0g(), text.aXYSYCVY());
                        sFMiYaMK94T.rJCQt16(-236374275);
                        i30 = i29;
                        mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                        mY3jR.zPJpxWz(text.eszJ2B0a().qLLw0g());
                        sFMiYaMK94T.rJCQt16(-236371677);
                        while (it2.hasNext()) {
                            lNd998w2 = (LNd998w) it2.next();
                            pairRjljd6i = rjljd6i(lNd998w2.zDWsfFRp());
                            zZPJpxWz = zPJpxWz(lNd998w2.zDWsfFRp());
                            zAreEqual = Intrinsics.areEqual(lNd998w2.eLbhX59K(), "text");
                            sFMiYaMK94T.rJCQt16(-236367008);
                            if (pairRjljd6i == null) {
                                EY5bX eY5bX10 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                                if (pairRjljd6i != null) {
                                    iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                                } else {
                                    iAXYSYCVY = lNd998w2.aXYSYCVY();
                                }
                                if (pairRjljd6i != null) {
                                    iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                                } else {
                                    iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                                }
                                mY3jR.zDWsfFRp(eY5bX10, iAXYSYCVY, iEszJ2B0a2);
                            } else {
                                EY5bX eY5bX11 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                                if (pairRjljd6i != null) {
                                    iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                                } else {
                                    iAXYSYCVY = lNd998w2.aXYSYCVY();
                                }
                                if (pairRjljd6i != null) {
                                    iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                                } else {
                                    iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                                }
                                mY3jR.zDWsfFRp(eY5bX11, iAXYSYCVY, iEszJ2B0a2);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            sFMiYaMK94T.rJCQt16(-236351280);
                            if (zAreEqual == 0) {
                                mY3jR.zDWsfFRp(new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textPrimaryStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65534, (DefaultConstructorMarker) null), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                            }
                            sFMiYaMK94T.uYRSwDm();
                            if (pairRjljd6i != null) {
                                mY3jR.aXYSYCVY(PassbookAppUtils.TYPE_URL, lNd998w2.zDWsfFRp(), ((Number) pairRjljd6i.getFirst()).intValue(), ((Number) pairRjljd6i.getSecond()).intValue());
                            } else if (zZPJpxWz) {
                                mY3jR.aXYSYCVY("PHONE", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                            } else if (zAreEqual) {
                                mY3jR.aXYSYCVY(lNd998w2.eLbhX59K(), lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                            } else {
                                mY3jR.aXYSYCVY("text", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                            }
                        }
                        sFMiYaMK94T.uYRSwDm();
                        lNd998wRJCQt16 = mY3jR.rJCQt16();
                        sFMiYaMK94T.uYRSwDm();
                        Unit unit6 = Unit.INSTANCE;
                        sFMiYaMK94T.rJCQt16(-1224400529);
                        boolean zMTWLV6 = sFMiYaMK94T.mTWLV(lNd998wRJCQt16) | sFMiYaMK94T.aNB31q(o4Wup9pT) | sFMiYaMK94T.aNB31q(context);
                        if ((i30 & 29360128) == 8388608) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        z14 = zMTWLV6 | z13;
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (z14) {
                            objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                            lNd998w = lNd998wRJCQt16;
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        } else {
                            objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                            lNd998w = lNd998wRJCQt16;
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhZDWsfFRp6 = BgOcqi.zDWsfFRp(jqavh2, unit6, (Function2) objSgXstV3);
                        sFMiYaMK94T.rJCQt16(-1746271574);
                        boolean zANB31q6 = sFMiYaMK94T.aNB31q(aAnYcst2);
                        if ((i30 & 14) == 4) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        z16 = zANB31q6 | z15;
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (z16) {
                            objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        } else {
                            objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYa2 = sFMiYaMK94T;
                        HTDmd.eLbhX59K(lNd998w, jqavhZDWsfFRp6, 0L, 0L, null, null, null, 0L, null, null, 0L, i28, z12, i27, 0, null, (Function1) objSgXstV4, zTkvew5, sFMiYa2, 0, ((i30 >> 3) & 8176) | ((i30 << 6) & 29360128), 51196);
                        if (Gyx10a.d3penA()) {
                            Gyx10a.m7KrVcu();
                        }
                        Function1 function9 = function2;
                        aAnYcst3 = aAnYcst2;
                        jqavh3 = jqavh2;
                        function3 = function9;
                        i31 = i28;
                        z17 = z12;
                        i32 = i27;
                        zTkvew6 = zTkvew5;
                    } else {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i12 & 1) != 0) {
                            if (i34 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i15 != 0) {
                                iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                            }
                            if (i17 != 0) {
                                z11 = true;
                            }
                            if (i19 != 0) {
                                i20 = Integer.MAX_VALUE;
                            }
                            if ((i13 & 32) != 0) {
                                i26 &= -458753;
                                zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                            }
                            if (i22 != 0) {
                                aAnYcst2 = null;
                            } else {
                                aAnYcst2 = aAnYcst;
                            }
                            if (i24 != 0) {
                                sFMiYaMK94T.rJCQt16(1849434622);
                                objSgXstV = sFMiYaMK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return HicDZW.ivfTYNl((String) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV);
                                }
                                function2 = (Function1) objSgXstV;
                                sFMiYaMK94T.uYRSwDm();
                            } else {
                                function2 = function1;
                            }
                            zTkvew5 = zTkvew4;
                            i27 = i20;
                            i28 = iEszJ2B0a;
                            z12 = z11;
                            i29 = i26;
                        } else {
                            if (i34 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i15 != 0) {
                                iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                            }
                            if (i17 != 0) {
                                z11 = true;
                            }
                            if (i19 != 0) {
                                i20 = Integer.MAX_VALUE;
                            }
                            if ((i13 & 32) != 0) {
                                i26 &= -458753;
                                zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                            }
                            if (i22 != 0) {
                                aAnYcst2 = null;
                            } else {
                                aAnYcst2 = aAnYcst;
                            }
                            if (i24 != 0) {
                                sFMiYaMK94T.rJCQt16(1849434622);
                                objSgXstV = sFMiYaMK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return HicDZW.ivfTYNl((String) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV);
                                }
                                function2 = (Function1) objSgXstV;
                                sFMiYaMK94T.uYRSwDm();
                            } else {
                                function2 = function1;
                            }
                            zTkvew5 = zTkvew4;
                            i27 = i20;
                            i28 = iEszJ2B0a;
                            z12 = z11;
                            i29 = i26;
                        }
                        sFMiYaMK94T.egsKh();
                        if (Gyx10a.d3penA()) {
                            Gyx10a.rrOpSI(915954109, i29, -1, "com.paytm.android.chat.ui.utils.LinkifyText (LinkifyText.kt:33)");
                        }
                        context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                        o4Wup9pT = (O4Wup9pT) sFMiYaMK94T.gA0EO(CuakH3s9.jAM6dcNA());
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        fjjWA4N = (FjjWA4N) objSgXstV2;
                        sFMiYaMK94T.uYRSwDm();
                        List listOZ7qYn7 = oZ7qYn(text.eszJ2B0a().qLLw0g(), text.aXYSYCVY());
                        sFMiYaMK94T.rJCQt16(-236374275);
                        i30 = i29;
                        mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                        mY3jR.zPJpxWz(text.eszJ2B0a().qLLw0g());
                        sFMiYaMK94T.rJCQt16(-236371677);
                        while (it2.hasNext()) {
                            lNd998w2 = (LNd998w) it2.next();
                            pairRjljd6i = rjljd6i(lNd998w2.zDWsfFRp());
                            zZPJpxWz = zPJpxWz(lNd998w2.zDWsfFRp());
                            zAreEqual = Intrinsics.areEqual(lNd998w2.eLbhX59K(), "text");
                            sFMiYaMK94T.rJCQt16(-236367008);
                            if (pairRjljd6i == null) {
                                EY5bX eY5bX12 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                                if (pairRjljd6i != null) {
                                    iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                                } else {
                                    iAXYSYCVY = lNd998w2.aXYSYCVY();
                                }
                                if (pairRjljd6i != null) {
                                    iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                                } else {
                                    iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                                }
                                mY3jR.zDWsfFRp(eY5bX12, iAXYSYCVY, iEszJ2B0a2);
                            } else {
                                EY5bX eY5bX13 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                                if (pairRjljd6i != null) {
                                    iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                                } else {
                                    iAXYSYCVY = lNd998w2.aXYSYCVY();
                                }
                                if (pairRjljd6i != null) {
                                    iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                                } else {
                                    iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                                }
                                mY3jR.zDWsfFRp(eY5bX13, iAXYSYCVY, iEszJ2B0a2);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            sFMiYaMK94T.rJCQt16(-236351280);
                            if (zAreEqual == 0) {
                                mY3jR.zDWsfFRp(new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textPrimaryStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65534, (DefaultConstructorMarker) null), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                            }
                            sFMiYaMK94T.uYRSwDm();
                            if (pairRjljd6i != null) {
                                mY3jR.aXYSYCVY(PassbookAppUtils.TYPE_URL, lNd998w2.zDWsfFRp(), ((Number) pairRjljd6i.getFirst()).intValue(), ((Number) pairRjljd6i.getSecond()).intValue());
                            } else if (zZPJpxWz) {
                                mY3jR.aXYSYCVY("PHONE", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                            } else if (zAreEqual) {
                                mY3jR.aXYSYCVY(lNd998w2.eLbhX59K(), lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                            } else {
                                mY3jR.aXYSYCVY("text", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                            }
                        }
                        sFMiYaMK94T.uYRSwDm();
                        lNd998wRJCQt16 = mY3jR.rJCQt16();
                        sFMiYaMK94T.uYRSwDm();
                        Unit unit7 = Unit.INSTANCE;
                        sFMiYaMK94T.rJCQt16(-1224400529);
                        boolean zMTWLV7 = sFMiYaMK94T.mTWLV(lNd998wRJCQt16) | sFMiYaMK94T.aNB31q(o4Wup9pT) | sFMiYaMK94T.aNB31q(context);
                        if ((i30 & 29360128) == 8388608) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        z14 = zMTWLV7 | z13;
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (z14) {
                            objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                            lNd998w = lNd998wRJCQt16;
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        } else {
                            objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                            lNd998w = lNd998wRJCQt16;
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhZDWsfFRp7 = BgOcqi.zDWsfFRp(jqavh2, unit7, (Function2) objSgXstV3);
                        sFMiYaMK94T.rJCQt16(-1746271574);
                        boolean zANB31q7 = sFMiYaMK94T.aNB31q(aAnYcst2);
                        if ((i30 & 14) == 4) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        z16 = zANB31q7 | z15;
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (z16) {
                            objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        } else {
                            objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYa2 = sFMiYaMK94T;
                        HTDmd.eLbhX59K(lNd998w, jqavhZDWsfFRp7, 0L, 0L, null, null, null, 0L, null, null, 0L, i28, z12, i27, 0, null, (Function1) objSgXstV4, zTkvew5, sFMiYa2, 0, ((i30 >> 3) & 8176) | ((i30 << 6) & 29360128), 51196);
                        if (Gyx10a.d3penA()) {
                            Gyx10a.m7KrVcu();
                        }
                        Function1 function10 = function2;
                        aAnYcst3 = aAnYcst2;
                        jqavh3 = jqavh2;
                        function3 = function10;
                        i31 = i28;
                        z17 = z12;
                        i32 = i27;
                        zTkvew6 = zTkvew5;
                    }
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.utils.W7Cnq5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return HicDZW.dUI84(text, jqavh3, i31, z17, i32, zTkvew6, aAnYcst3, function3, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i14 |= 24576;
                i20 = i11;
                if ((i12 & 196608) == 0) {
                    zTkvew4 = zTkvew3;
                    if ((i13 & 32) == 0) {
                        i33 = 65536;
                    } else {
                        i33 = 65536;
                    }
                    i14 |= i33;
                } else {
                    zTkvew4 = zTkvew3;
                }
                i22 = i13 & 64;
                if (i22 != 0) {
                    i14 |= 1572864;
                } else if ((i12 & 1572864) == 0) {
                    if (sFMiYaMK94T.aNB31q(aAnYcst)) {
                        i23 = 1048576;
                    } else {
                        i23 = 524288;
                    }
                    i14 |= i23;
                }
                i24 = i13 & 128;
                if (i24 != 0) {
                    i14 |= 12582912;
                } else if ((i12 & 12582912) == 0) {
                    if (sFMiYaMK94T.aNB31q(function1)) {
                        i25 = 8388608;
                    } else {
                        i25 = 4194304;
                    }
                    i14 |= i25;
                }
                i26 = i14;
                if ((i14 & 4793491) == 4793490) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i12 & 1) != 0) {
                        if (i34 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i15 != 0) {
                            iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i17 != 0) {
                            z11 = true;
                        }
                        if (i19 != 0) {
                            i20 = Integer.MAX_VALUE;
                        }
                        if ((i13 & 32) != 0) {
                            i26 &= -458753;
                            zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        }
                        if (i22 != 0) {
                            aAnYcst2 = null;
                        } else {
                            aAnYcst2 = aAnYcst;
                        }
                        if (i24 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return HicDZW.ivfTYNl((String) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        zTkvew5 = zTkvew4;
                        i27 = i20;
                        i28 = iEszJ2B0a;
                        z12 = z11;
                        i29 = i26;
                    } else {
                        if (i34 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i15 != 0) {
                            iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i17 != 0) {
                            z11 = true;
                        }
                        if (i19 != 0) {
                            i20 = Integer.MAX_VALUE;
                        }
                        if ((i13 & 32) != 0) {
                            i26 &= -458753;
                            zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        }
                        if (i22 != 0) {
                            aAnYcst2 = null;
                        } else {
                            aAnYcst2 = aAnYcst;
                        }
                        if (i24 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return HicDZW.ivfTYNl((String) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        zTkvew5 = zTkvew4;
                        i27 = i20;
                        i28 = iEszJ2B0a;
                        z12 = z11;
                        i29 = i26;
                    }
                    sFMiYaMK94T.egsKh();
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(915954109, i29, -1, "com.paytm.android.chat.ui.utils.LinkifyText (LinkifyText.kt:33)");
                    }
                    context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                    o4Wup9pT = (O4Wup9pT) sFMiYaMK94T.gA0EO(CuakH3s9.jAM6dcNA());
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    fjjWA4N = (FjjWA4N) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    List listOZ7qYn8 = oZ7qYn(text.eszJ2B0a().qLLw0g(), text.aXYSYCVY());
                    sFMiYaMK94T.rJCQt16(-236374275);
                    i30 = i29;
                    mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                    mY3jR.zPJpxWz(text.eszJ2B0a().qLLw0g());
                    sFMiYaMK94T.rJCQt16(-236371677);
                    while (it2.hasNext()) {
                        lNd998w2 = (LNd998w) it2.next();
                        pairRjljd6i = rjljd6i(lNd998w2.zDWsfFRp());
                        zZPJpxWz = zPJpxWz(lNd998w2.zDWsfFRp());
                        zAreEqual = Intrinsics.areEqual(lNd998w2.eLbhX59K(), "text");
                        sFMiYaMK94T.rJCQt16(-236367008);
                        if (pairRjljd6i == null) {
                            EY5bX eY5bX14 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                            if (pairRjljd6i != null) {
                                iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                            } else {
                                iAXYSYCVY = lNd998w2.aXYSYCVY();
                            }
                            if (pairRjljd6i != null) {
                                iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                            } else {
                                iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                            }
                            mY3jR.zDWsfFRp(eY5bX14, iAXYSYCVY, iEszJ2B0a2);
                        } else {
                            EY5bX eY5bX15 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                            if (pairRjljd6i != null) {
                                iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                            } else {
                                iAXYSYCVY = lNd998w2.aXYSYCVY();
                            }
                            if (pairRjljd6i != null) {
                                iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                            } else {
                                iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                            }
                            mY3jR.zDWsfFRp(eY5bX15, iAXYSYCVY, iEszJ2B0a2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(-236351280);
                        if (zAreEqual == 0) {
                            mY3jR.zDWsfFRp(new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textPrimaryStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65534, (DefaultConstructorMarker) null), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        }
                        sFMiYaMK94T.uYRSwDm();
                        if (pairRjljd6i != null) {
                            mY3jR.aXYSYCVY(PassbookAppUtils.TYPE_URL, lNd998w2.zDWsfFRp(), ((Number) pairRjljd6i.getFirst()).intValue(), ((Number) pairRjljd6i.getSecond()).intValue());
                        } else if (zZPJpxWz) {
                            mY3jR.aXYSYCVY("PHONE", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        } else if (zAreEqual) {
                            mY3jR.aXYSYCVY(lNd998w2.eLbhX59K(), lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        } else {
                            mY3jR.aXYSYCVY("text", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        }
                    }
                    sFMiYaMK94T.uYRSwDm();
                    lNd998wRJCQt16 = mY3jR.rJCQt16();
                    sFMiYaMK94T.uYRSwDm();
                    Unit unit8 = Unit.INSTANCE;
                    sFMiYaMK94T.rJCQt16(-1224400529);
                    boolean zMTWLV8 = sFMiYaMK94T.mTWLV(lNd998wRJCQt16) | sFMiYaMK94T.aNB31q(o4Wup9pT) | sFMiYaMK94T.aNB31q(context);
                    if ((i30 & 29360128) == 8388608) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    z14 = zMTWLV8 | z13;
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (z14) {
                        objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                        lNd998w = lNd998wRJCQt16;
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                        lNd998w = lNd998wRJCQt16;
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp8 = BgOcqi.zDWsfFRp(jqavh2, unit8, (Function2) objSgXstV3);
                    sFMiYaMK94T.rJCQt16(-1746271574);
                    boolean zANB31q8 = sFMiYaMK94T.aNB31q(aAnYcst2);
                    if ((i30 & 14) == 4) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = zANB31q8 | z15;
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (z16) {
                        objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    } else {
                        objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYa2 = sFMiYaMK94T;
                    HTDmd.eLbhX59K(lNd998w, jqavhZDWsfFRp8, 0L, 0L, null, null, null, 0L, null, null, 0L, i28, z12, i27, 0, null, (Function1) objSgXstV4, zTkvew5, sFMiYa2, 0, ((i30 >> 3) & 8176) | ((i30 << 6) & 29360128), 51196);
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                    Function1 function11 = function2;
                    aAnYcst3 = aAnYcst2;
                    jqavh3 = jqavh2;
                    function3 = function11;
                    i31 = i28;
                    z17 = z12;
                    i32 = i27;
                    zTkvew6 = zTkvew5;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i12 & 1) != 0) {
                        if (i34 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i15 != 0) {
                            iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i17 != 0) {
                            z11 = true;
                        }
                        if (i19 != 0) {
                            i20 = Integer.MAX_VALUE;
                        }
                        if ((i13 & 32) != 0) {
                            i26 &= -458753;
                            zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        }
                        if (i22 != 0) {
                            aAnYcst2 = null;
                        } else {
                            aAnYcst2 = aAnYcst;
                        }
                        if (i24 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return HicDZW.ivfTYNl((String) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        zTkvew5 = zTkvew4;
                        i27 = i20;
                        i28 = iEszJ2B0a;
                        z12 = z11;
                        i29 = i26;
                    } else {
                        if (i34 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i15 != 0) {
                            iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i17 != 0) {
                            z11 = true;
                        }
                        if (i19 != 0) {
                            i20 = Integer.MAX_VALUE;
                        }
                        if ((i13 & 32) != 0) {
                            i26 &= -458753;
                            zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        }
                        if (i22 != 0) {
                            aAnYcst2 = null;
                        } else {
                            aAnYcst2 = aAnYcst;
                        }
                        if (i24 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return HicDZW.ivfTYNl((String) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        zTkvew5 = zTkvew4;
                        i27 = i20;
                        i28 = iEszJ2B0a;
                        z12 = z11;
                        i29 = i26;
                    }
                    sFMiYaMK94T.egsKh();
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(915954109, i29, -1, "com.paytm.android.chat.ui.utils.LinkifyText (LinkifyText.kt:33)");
                    }
                    context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                    o4Wup9pT = (O4Wup9pT) sFMiYaMK94T.gA0EO(CuakH3s9.jAM6dcNA());
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    fjjWA4N = (FjjWA4N) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    List listOZ7qYn9 = oZ7qYn(text.eszJ2B0a().qLLw0g(), text.aXYSYCVY());
                    sFMiYaMK94T.rJCQt16(-236374275);
                    i30 = i29;
                    mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                    mY3jR.zPJpxWz(text.eszJ2B0a().qLLw0g());
                    sFMiYaMK94T.rJCQt16(-236371677);
                    while (it2.hasNext()) {
                        lNd998w2 = (LNd998w) it2.next();
                        pairRjljd6i = rjljd6i(lNd998w2.zDWsfFRp());
                        zZPJpxWz = zPJpxWz(lNd998w2.zDWsfFRp());
                        zAreEqual = Intrinsics.areEqual(lNd998w2.eLbhX59K(), "text");
                        sFMiYaMK94T.rJCQt16(-236367008);
                        if (pairRjljd6i == null) {
                            EY5bX eY5bX16 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                            if (pairRjljd6i != null) {
                                iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                            } else {
                                iAXYSYCVY = lNd998w2.aXYSYCVY();
                            }
                            if (pairRjljd6i != null) {
                                iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                            } else {
                                iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                            }
                            mY3jR.zDWsfFRp(eY5bX16, iAXYSYCVY, iEszJ2B0a2);
                        } else {
                            EY5bX eY5bX17 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                            if (pairRjljd6i != null) {
                                iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                            } else {
                                iAXYSYCVY = lNd998w2.aXYSYCVY();
                            }
                            if (pairRjljd6i != null) {
                                iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                            } else {
                                iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                            }
                            mY3jR.zDWsfFRp(eY5bX17, iAXYSYCVY, iEszJ2B0a2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(-236351280);
                        if (zAreEqual == 0) {
                            mY3jR.zDWsfFRp(new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textPrimaryStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65534, (DefaultConstructorMarker) null), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        }
                        sFMiYaMK94T.uYRSwDm();
                        if (pairRjljd6i != null) {
                            mY3jR.aXYSYCVY(PassbookAppUtils.TYPE_URL, lNd998w2.zDWsfFRp(), ((Number) pairRjljd6i.getFirst()).intValue(), ((Number) pairRjljd6i.getSecond()).intValue());
                        } else if (zZPJpxWz) {
                            mY3jR.aXYSYCVY("PHONE", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        } else if (zAreEqual) {
                            mY3jR.aXYSYCVY(lNd998w2.eLbhX59K(), lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        } else {
                            mY3jR.aXYSYCVY("text", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        }
                    }
                    sFMiYaMK94T.uYRSwDm();
                    lNd998wRJCQt16 = mY3jR.rJCQt16();
                    sFMiYaMK94T.uYRSwDm();
                    Unit unit9 = Unit.INSTANCE;
                    sFMiYaMK94T.rJCQt16(-1224400529);
                    boolean zMTWLV9 = sFMiYaMK94T.mTWLV(lNd998wRJCQt16) | sFMiYaMK94T.aNB31q(o4Wup9pT) | sFMiYaMK94T.aNB31q(context);
                    if ((i30 & 29360128) == 8388608) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    z14 = zMTWLV9 | z13;
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (z14) {
                        objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                        lNd998w = lNd998wRJCQt16;
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                        lNd998w = lNd998wRJCQt16;
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp9 = BgOcqi.zDWsfFRp(jqavh2, unit9, (Function2) objSgXstV3);
                    sFMiYaMK94T.rJCQt16(-1746271574);
                    boolean zANB31q9 = sFMiYaMK94T.aNB31q(aAnYcst2);
                    if ((i30 & 14) == 4) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = zANB31q9 | z15;
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (z16) {
                        objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    } else {
                        objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYa2 = sFMiYaMK94T;
                    HTDmd.eLbhX59K(lNd998w, jqavhZDWsfFRp9, 0L, 0L, null, null, null, 0L, null, null, 0L, i28, z12, i27, 0, null, (Function1) objSgXstV4, zTkvew5, sFMiYa2, 0, ((i30 >> 3) & 8176) | ((i30 << 6) & 29360128), 51196);
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                    Function1 function12 = function2;
                    aAnYcst3 = aAnYcst2;
                    jqavh3 = jqavh2;
                    function3 = function12;
                    i31 = i28;
                    z17 = z12;
                    i32 = i27;
                    zTkvew6 = zTkvew5;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.utils.W7Cnq5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return HicDZW.dUI84(text, jqavh3, i31, z17, i32, zTkvew6, aAnYcst3, function3, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i14 |= 384;
            iEszJ2B0a = i10;
            i17 = i13 & 8;
            if (i17 != 0) {
                if ((i12 & 3072) == 0) {
                    z11 = z10;
                    if (sFMiYaMK94T.rtsRj(z11)) {
                        i18 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i18 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i14 |= i18;
                }
                i19 = i13 & 16;
                if (i19 != 0) {
                    if ((i12 & 24576) == 0) {
                        i20 = i11;
                        if (sFMiYaMK94T.n84TFkA9(i20)) {
                            i21 = SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                        } else {
                            i21 = 8192;
                        }
                        i14 |= i21;
                    }
                    if ((i12 & 196608) == 0) {
                        zTkvew4 = zTkvew3;
                        if ((i13 & 32) == 0) {
                            i33 = 65536;
                        } else {
                            i33 = 65536;
                        }
                        i14 |= i33;
                    } else {
                        zTkvew4 = zTkvew3;
                    }
                    i22 = i13 & 64;
                    if (i22 != 0) {
                        i14 |= 1572864;
                    } else if ((i12 & 1572864) == 0) {
                        if (sFMiYaMK94T.aNB31q(aAnYcst)) {
                            i23 = 1048576;
                        } else {
                            i23 = 524288;
                        }
                        i14 |= i23;
                    }
                    i24 = i13 & 128;
                    if (i24 != 0) {
                        i14 |= 12582912;
                    } else if ((i12 & 12582912) == 0) {
                        if (sFMiYaMK94T.aNB31q(function1)) {
                            i25 = 8388608;
                        } else {
                            i25 = 4194304;
                        }
                        i14 |= i25;
                    }
                    i26 = i14;
                    if ((i14 & 4793491) == 4793490) {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i12 & 1) != 0) {
                            if (i34 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i15 != 0) {
                                iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                            }
                            if (i17 != 0) {
                                z11 = true;
                            }
                            if (i19 != 0) {
                                i20 = Integer.MAX_VALUE;
                            }
                            if ((i13 & 32) != 0) {
                                i26 &= -458753;
                                zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                            }
                            if (i22 != 0) {
                                aAnYcst2 = null;
                            } else {
                                aAnYcst2 = aAnYcst;
                            }
                            if (i24 != 0) {
                                sFMiYaMK94T.rJCQt16(1849434622);
                                objSgXstV = sFMiYaMK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return HicDZW.ivfTYNl((String) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV);
                                }
                                function2 = (Function1) objSgXstV;
                                sFMiYaMK94T.uYRSwDm();
                            } else {
                                function2 = function1;
                            }
                            zTkvew5 = zTkvew4;
                            i27 = i20;
                            i28 = iEszJ2B0a;
                            z12 = z11;
                            i29 = i26;
                        } else {
                            if (i34 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i15 != 0) {
                                iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                            }
                            if (i17 != 0) {
                                z11 = true;
                            }
                            if (i19 != 0) {
                                i20 = Integer.MAX_VALUE;
                            }
                            if ((i13 & 32) != 0) {
                                i26 &= -458753;
                                zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                            }
                            if (i22 != 0) {
                                aAnYcst2 = null;
                            } else {
                                aAnYcst2 = aAnYcst;
                            }
                            if (i24 != 0) {
                                sFMiYaMK94T.rJCQt16(1849434622);
                                objSgXstV = sFMiYaMK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return HicDZW.ivfTYNl((String) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV);
                                }
                                function2 = (Function1) objSgXstV;
                                sFMiYaMK94T.uYRSwDm();
                            } else {
                                function2 = function1;
                            }
                            zTkvew5 = zTkvew4;
                            i27 = i20;
                            i28 = iEszJ2B0a;
                            z12 = z11;
                            i29 = i26;
                        }
                        sFMiYaMK94T.egsKh();
                        if (Gyx10a.d3penA()) {
                            Gyx10a.rrOpSI(915954109, i29, -1, "com.paytm.android.chat.ui.utils.LinkifyText (LinkifyText.kt:33)");
                        }
                        context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                        o4Wup9pT = (O4Wup9pT) sFMiYaMK94T.gA0EO(CuakH3s9.jAM6dcNA());
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        fjjWA4N = (FjjWA4N) objSgXstV2;
                        sFMiYaMK94T.uYRSwDm();
                        List listOZ7qYn10 = oZ7qYn(text.eszJ2B0a().qLLw0g(), text.aXYSYCVY());
                        sFMiYaMK94T.rJCQt16(-236374275);
                        i30 = i29;
                        mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                        mY3jR.zPJpxWz(text.eszJ2B0a().qLLw0g());
                        sFMiYaMK94T.rJCQt16(-236371677);
                        while (it2.hasNext()) {
                            lNd998w2 = (LNd998w) it2.next();
                            pairRjljd6i = rjljd6i(lNd998w2.zDWsfFRp());
                            zZPJpxWz = zPJpxWz(lNd998w2.zDWsfFRp());
                            zAreEqual = Intrinsics.areEqual(lNd998w2.eLbhX59K(), "text");
                            sFMiYaMK94T.rJCQt16(-236367008);
                            if (pairRjljd6i == null) {
                                EY5bX eY5bX18 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                                if (pairRjljd6i != null) {
                                    iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                                } else {
                                    iAXYSYCVY = lNd998w2.aXYSYCVY();
                                }
                                if (pairRjljd6i != null) {
                                    iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                                } else {
                                    iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                                }
                                mY3jR.zDWsfFRp(eY5bX18, iAXYSYCVY, iEszJ2B0a2);
                            } else {
                                EY5bX eY5bX19 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                                if (pairRjljd6i != null) {
                                    iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                                } else {
                                    iAXYSYCVY = lNd998w2.aXYSYCVY();
                                }
                                if (pairRjljd6i != null) {
                                    iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                                } else {
                                    iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                                }
                                mY3jR.zDWsfFRp(eY5bX19, iAXYSYCVY, iEszJ2B0a2);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            sFMiYaMK94T.rJCQt16(-236351280);
                            if (zAreEqual == 0) {
                                mY3jR.zDWsfFRp(new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textPrimaryStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65534, (DefaultConstructorMarker) null), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                            }
                            sFMiYaMK94T.uYRSwDm();
                            if (pairRjljd6i != null) {
                                mY3jR.aXYSYCVY(PassbookAppUtils.TYPE_URL, lNd998w2.zDWsfFRp(), ((Number) pairRjljd6i.getFirst()).intValue(), ((Number) pairRjljd6i.getSecond()).intValue());
                            } else if (zZPJpxWz) {
                                mY3jR.aXYSYCVY("PHONE", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                            } else if (zAreEqual) {
                                mY3jR.aXYSYCVY(lNd998w2.eLbhX59K(), lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                            } else {
                                mY3jR.aXYSYCVY("text", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                            }
                        }
                        sFMiYaMK94T.uYRSwDm();
                        lNd998wRJCQt16 = mY3jR.rJCQt16();
                        sFMiYaMK94T.uYRSwDm();
                        Unit unit10 = Unit.INSTANCE;
                        sFMiYaMK94T.rJCQt16(-1224400529);
                        boolean zMTWLV10 = sFMiYaMK94T.mTWLV(lNd998wRJCQt16) | sFMiYaMK94T.aNB31q(o4Wup9pT) | sFMiYaMK94T.aNB31q(context);
                        if ((i30 & 29360128) == 8388608) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        z14 = zMTWLV10 | z13;
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (z14) {
                            objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                            lNd998w = lNd998wRJCQt16;
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        } else {
                            objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                            lNd998w = lNd998wRJCQt16;
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhZDWsfFRp10 = BgOcqi.zDWsfFRp(jqavh2, unit10, (Function2) objSgXstV3);
                        sFMiYaMK94T.rJCQt16(-1746271574);
                        boolean zANB31q10 = sFMiYaMK94T.aNB31q(aAnYcst2);
                        if ((i30 & 14) == 4) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        z16 = zANB31q10 | z15;
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (z16) {
                            objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        } else {
                            objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYa2 = sFMiYaMK94T;
                        HTDmd.eLbhX59K(lNd998w, jqavhZDWsfFRp10, 0L, 0L, null, null, null, 0L, null, null, 0L, i28, z12, i27, 0, null, (Function1) objSgXstV4, zTkvew5, sFMiYa2, 0, ((i30 >> 3) & 8176) | ((i30 << 6) & 29360128), 51196);
                        if (Gyx10a.d3penA()) {
                            Gyx10a.m7KrVcu();
                        }
                        Function1 function13 = function2;
                        aAnYcst3 = aAnYcst2;
                        jqavh3 = jqavh2;
                        function3 = function13;
                        i31 = i28;
                        z17 = z12;
                        i32 = i27;
                        zTkvew6 = zTkvew5;
                    } else {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i12 & 1) != 0) {
                            if (i34 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i15 != 0) {
                                iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                            }
                            if (i17 != 0) {
                                z11 = true;
                            }
                            if (i19 != 0) {
                                i20 = Integer.MAX_VALUE;
                            }
                            if ((i13 & 32) != 0) {
                                i26 &= -458753;
                                zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                            }
                            if (i22 != 0) {
                                aAnYcst2 = null;
                            } else {
                                aAnYcst2 = aAnYcst;
                            }
                            if (i24 != 0) {
                                sFMiYaMK94T.rJCQt16(1849434622);
                                objSgXstV = sFMiYaMK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return HicDZW.ivfTYNl((String) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV);
                                }
                                function2 = (Function1) objSgXstV;
                                sFMiYaMK94T.uYRSwDm();
                            } else {
                                function2 = function1;
                            }
                            zTkvew5 = zTkvew4;
                            i27 = i20;
                            i28 = iEszJ2B0a;
                            z12 = z11;
                            i29 = i26;
                        } else {
                            if (i34 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i15 != 0) {
                                iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                            }
                            if (i17 != 0) {
                                z11 = true;
                            }
                            if (i19 != 0) {
                                i20 = Integer.MAX_VALUE;
                            }
                            if ((i13 & 32) != 0) {
                                i26 &= -458753;
                                zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                            }
                            if (i22 != 0) {
                                aAnYcst2 = null;
                            } else {
                                aAnYcst2 = aAnYcst;
                            }
                            if (i24 != 0) {
                                sFMiYaMK94T.rJCQt16(1849434622);
                                objSgXstV = sFMiYaMK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return HicDZW.ivfTYNl((String) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV);
                                }
                                function2 = (Function1) objSgXstV;
                                sFMiYaMK94T.uYRSwDm();
                            } else {
                                function2 = function1;
                            }
                            zTkvew5 = zTkvew4;
                            i27 = i20;
                            i28 = iEszJ2B0a;
                            z12 = z11;
                            i29 = i26;
                        }
                        sFMiYaMK94T.egsKh();
                        if (Gyx10a.d3penA()) {
                            Gyx10a.rrOpSI(915954109, i29, -1, "com.paytm.android.chat.ui.utils.LinkifyText (LinkifyText.kt:33)");
                        }
                        context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                        o4Wup9pT = (O4Wup9pT) sFMiYaMK94T.gA0EO(CuakH3s9.jAM6dcNA());
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        fjjWA4N = (FjjWA4N) objSgXstV2;
                        sFMiYaMK94T.uYRSwDm();
                        List listOZ7qYn11 = oZ7qYn(text.eszJ2B0a().qLLw0g(), text.aXYSYCVY());
                        sFMiYaMK94T.rJCQt16(-236374275);
                        i30 = i29;
                        mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                        mY3jR.zPJpxWz(text.eszJ2B0a().qLLw0g());
                        sFMiYaMK94T.rJCQt16(-236371677);
                        while (it2.hasNext()) {
                            lNd998w2 = (LNd998w) it2.next();
                            pairRjljd6i = rjljd6i(lNd998w2.zDWsfFRp());
                            zZPJpxWz = zPJpxWz(lNd998w2.zDWsfFRp());
                            zAreEqual = Intrinsics.areEqual(lNd998w2.eLbhX59K(), "text");
                            sFMiYaMK94T.rJCQt16(-236367008);
                            if (pairRjljd6i == null) {
                                EY5bX eY5bX110 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                                if (pairRjljd6i != null) {
                                    iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                                } else {
                                    iAXYSYCVY = lNd998w2.aXYSYCVY();
                                }
                                if (pairRjljd6i != null) {
                                    iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                                } else {
                                    iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                                }
                                mY3jR.zDWsfFRp(eY5bX110, iAXYSYCVY, iEszJ2B0a2);
                            } else {
                                EY5bX eY5bX111 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                                if (pairRjljd6i != null) {
                                    iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                                } else {
                                    iAXYSYCVY = lNd998w2.aXYSYCVY();
                                }
                                if (pairRjljd6i != null) {
                                    iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                                } else {
                                    iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                                }
                                mY3jR.zDWsfFRp(eY5bX111, iAXYSYCVY, iEszJ2B0a2);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            sFMiYaMK94T.rJCQt16(-236351280);
                            if (zAreEqual == 0) {
                                mY3jR.zDWsfFRp(new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textPrimaryStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65534, (DefaultConstructorMarker) null), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                            }
                            sFMiYaMK94T.uYRSwDm();
                            if (pairRjljd6i != null) {
                                mY3jR.aXYSYCVY(PassbookAppUtils.TYPE_URL, lNd998w2.zDWsfFRp(), ((Number) pairRjljd6i.getFirst()).intValue(), ((Number) pairRjljd6i.getSecond()).intValue());
                            } else if (zZPJpxWz) {
                                mY3jR.aXYSYCVY("PHONE", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                            } else if (zAreEqual) {
                                mY3jR.aXYSYCVY(lNd998w2.eLbhX59K(), lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                            } else {
                                mY3jR.aXYSYCVY("text", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                            }
                        }
                        sFMiYaMK94T.uYRSwDm();
                        lNd998wRJCQt16 = mY3jR.rJCQt16();
                        sFMiYaMK94T.uYRSwDm();
                        Unit unit11 = Unit.INSTANCE;
                        sFMiYaMK94T.rJCQt16(-1224400529);
                        boolean zMTWLV11 = sFMiYaMK94T.mTWLV(lNd998wRJCQt16) | sFMiYaMK94T.aNB31q(o4Wup9pT) | sFMiYaMK94T.aNB31q(context);
                        if ((i30 & 29360128) == 8388608) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        z14 = zMTWLV11 | z13;
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (z14) {
                            objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                            lNd998w = lNd998wRJCQt16;
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        } else {
                            objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                            lNd998w = lNd998wRJCQt16;
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhZDWsfFRp11 = BgOcqi.zDWsfFRp(jqavh2, unit11, (Function2) objSgXstV3);
                        sFMiYaMK94T.rJCQt16(-1746271574);
                        boolean zANB31q11 = sFMiYaMK94T.aNB31q(aAnYcst2);
                        if ((i30 & 14) == 4) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        z16 = zANB31q11 | z15;
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (z16) {
                            objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        } else {
                            objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYa2 = sFMiYaMK94T;
                        HTDmd.eLbhX59K(lNd998w, jqavhZDWsfFRp11, 0L, 0L, null, null, null, 0L, null, null, 0L, i28, z12, i27, 0, null, (Function1) objSgXstV4, zTkvew5, sFMiYa2, 0, ((i30 >> 3) & 8176) | ((i30 << 6) & 29360128), 51196);
                        if (Gyx10a.d3penA()) {
                            Gyx10a.m7KrVcu();
                        }
                        Function1 function14 = function2;
                        aAnYcst3 = aAnYcst2;
                        jqavh3 = jqavh2;
                        function3 = function14;
                        i31 = i28;
                        z17 = z12;
                        i32 = i27;
                        zTkvew6 = zTkvew5;
                    }
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.utils.W7Cnq5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return HicDZW.dUI84(text, jqavh3, i31, z17, i32, zTkvew6, aAnYcst3, function3, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i14 |= 24576;
                i20 = i11;
                if ((i12 & 196608) == 0) {
                    zTkvew4 = zTkvew3;
                    if ((i13 & 32) == 0) {
                        i33 = 65536;
                    } else {
                        i33 = 65536;
                    }
                    i14 |= i33;
                } else {
                    zTkvew4 = zTkvew3;
                }
                i22 = i13 & 64;
                if (i22 != 0) {
                    i14 |= 1572864;
                } else if ((i12 & 1572864) == 0) {
                    if (sFMiYaMK94T.aNB31q(aAnYcst)) {
                        i23 = 1048576;
                    } else {
                        i23 = 524288;
                    }
                    i14 |= i23;
                }
                i24 = i13 & 128;
                if (i24 != 0) {
                    i14 |= 12582912;
                } else if ((i12 & 12582912) == 0) {
                    if (sFMiYaMK94T.aNB31q(function1)) {
                        i25 = 8388608;
                    } else {
                        i25 = 4194304;
                    }
                    i14 |= i25;
                }
                i26 = i14;
                if ((i14 & 4793491) == 4793490) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i12 & 1) != 0) {
                        if (i34 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i15 != 0) {
                            iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i17 != 0) {
                            z11 = true;
                        }
                        if (i19 != 0) {
                            i20 = Integer.MAX_VALUE;
                        }
                        if ((i13 & 32) != 0) {
                            i26 &= -458753;
                            zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        }
                        if (i22 != 0) {
                            aAnYcst2 = null;
                        } else {
                            aAnYcst2 = aAnYcst;
                        }
                        if (i24 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return HicDZW.ivfTYNl((String) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        zTkvew5 = zTkvew4;
                        i27 = i20;
                        i28 = iEszJ2B0a;
                        z12 = z11;
                        i29 = i26;
                    } else {
                        if (i34 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i15 != 0) {
                            iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i17 != 0) {
                            z11 = true;
                        }
                        if (i19 != 0) {
                            i20 = Integer.MAX_VALUE;
                        }
                        if ((i13 & 32) != 0) {
                            i26 &= -458753;
                            zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        }
                        if (i22 != 0) {
                            aAnYcst2 = null;
                        } else {
                            aAnYcst2 = aAnYcst;
                        }
                        if (i24 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return HicDZW.ivfTYNl((String) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        zTkvew5 = zTkvew4;
                        i27 = i20;
                        i28 = iEszJ2B0a;
                        z12 = z11;
                        i29 = i26;
                    }
                    sFMiYaMK94T.egsKh();
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(915954109, i29, -1, "com.paytm.android.chat.ui.utils.LinkifyText (LinkifyText.kt:33)");
                    }
                    context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                    o4Wup9pT = (O4Wup9pT) sFMiYaMK94T.gA0EO(CuakH3s9.jAM6dcNA());
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    fjjWA4N = (FjjWA4N) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    List listOZ7qYn12 = oZ7qYn(text.eszJ2B0a().qLLw0g(), text.aXYSYCVY());
                    sFMiYaMK94T.rJCQt16(-236374275);
                    i30 = i29;
                    mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                    mY3jR.zPJpxWz(text.eszJ2B0a().qLLw0g());
                    sFMiYaMK94T.rJCQt16(-236371677);
                    while (it2.hasNext()) {
                        lNd998w2 = (LNd998w) it2.next();
                        pairRjljd6i = rjljd6i(lNd998w2.zDWsfFRp());
                        zZPJpxWz = zPJpxWz(lNd998w2.zDWsfFRp());
                        zAreEqual = Intrinsics.areEqual(lNd998w2.eLbhX59K(), "text");
                        sFMiYaMK94T.rJCQt16(-236367008);
                        if (pairRjljd6i == null) {
                            EY5bX eY5bX112 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                            if (pairRjljd6i != null) {
                                iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                            } else {
                                iAXYSYCVY = lNd998w2.aXYSYCVY();
                            }
                            if (pairRjljd6i != null) {
                                iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                            } else {
                                iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                            }
                            mY3jR.zDWsfFRp(eY5bX112, iAXYSYCVY, iEszJ2B0a2);
                        } else {
                            EY5bX eY5bX113 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                            if (pairRjljd6i != null) {
                                iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                            } else {
                                iAXYSYCVY = lNd998w2.aXYSYCVY();
                            }
                            if (pairRjljd6i != null) {
                                iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                            } else {
                                iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                            }
                            mY3jR.zDWsfFRp(eY5bX113, iAXYSYCVY, iEszJ2B0a2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(-236351280);
                        if (zAreEqual == 0) {
                            mY3jR.zDWsfFRp(new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textPrimaryStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65534, (DefaultConstructorMarker) null), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        }
                        sFMiYaMK94T.uYRSwDm();
                        if (pairRjljd6i != null) {
                            mY3jR.aXYSYCVY(PassbookAppUtils.TYPE_URL, lNd998w2.zDWsfFRp(), ((Number) pairRjljd6i.getFirst()).intValue(), ((Number) pairRjljd6i.getSecond()).intValue());
                        } else if (zZPJpxWz) {
                            mY3jR.aXYSYCVY("PHONE", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        } else if (zAreEqual) {
                            mY3jR.aXYSYCVY(lNd998w2.eLbhX59K(), lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        } else {
                            mY3jR.aXYSYCVY("text", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        }
                    }
                    sFMiYaMK94T.uYRSwDm();
                    lNd998wRJCQt16 = mY3jR.rJCQt16();
                    sFMiYaMK94T.uYRSwDm();
                    Unit unit12 = Unit.INSTANCE;
                    sFMiYaMK94T.rJCQt16(-1224400529);
                    boolean zMTWLV12 = sFMiYaMK94T.mTWLV(lNd998wRJCQt16) | sFMiYaMK94T.aNB31q(o4Wup9pT) | sFMiYaMK94T.aNB31q(context);
                    if ((i30 & 29360128) == 8388608) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    z14 = zMTWLV12 | z13;
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (z14) {
                        objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                        lNd998w = lNd998wRJCQt16;
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                        lNd998w = lNd998wRJCQt16;
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp12 = BgOcqi.zDWsfFRp(jqavh2, unit12, (Function2) objSgXstV3);
                    sFMiYaMK94T.rJCQt16(-1746271574);
                    boolean zANB31q12 = sFMiYaMK94T.aNB31q(aAnYcst2);
                    if ((i30 & 14) == 4) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = zANB31q12 | z15;
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (z16) {
                        objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    } else {
                        objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYa2 = sFMiYaMK94T;
                    HTDmd.eLbhX59K(lNd998w, jqavhZDWsfFRp12, 0L, 0L, null, null, null, 0L, null, null, 0L, i28, z12, i27, 0, null, (Function1) objSgXstV4, zTkvew5, sFMiYa2, 0, ((i30 >> 3) & 8176) | ((i30 << 6) & 29360128), 51196);
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                    Function1 function15 = function2;
                    aAnYcst3 = aAnYcst2;
                    jqavh3 = jqavh2;
                    function3 = function15;
                    i31 = i28;
                    z17 = z12;
                    i32 = i27;
                    zTkvew6 = zTkvew5;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i12 & 1) != 0) {
                        if (i34 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i15 != 0) {
                            iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i17 != 0) {
                            z11 = true;
                        }
                        if (i19 != 0) {
                            i20 = Integer.MAX_VALUE;
                        }
                        if ((i13 & 32) != 0) {
                            i26 &= -458753;
                            zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        }
                        if (i22 != 0) {
                            aAnYcst2 = null;
                        } else {
                            aAnYcst2 = aAnYcst;
                        }
                        if (i24 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return HicDZW.ivfTYNl((String) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        zTkvew5 = zTkvew4;
                        i27 = i20;
                        i28 = iEszJ2B0a;
                        z12 = z11;
                        i29 = i26;
                    } else {
                        if (i34 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i15 != 0) {
                            iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i17 != 0) {
                            z11 = true;
                        }
                        if (i19 != 0) {
                            i20 = Integer.MAX_VALUE;
                        }
                        if ((i13 & 32) != 0) {
                            i26 &= -458753;
                            zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        }
                        if (i22 != 0) {
                            aAnYcst2 = null;
                        } else {
                            aAnYcst2 = aAnYcst;
                        }
                        if (i24 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return HicDZW.ivfTYNl((String) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        zTkvew5 = zTkvew4;
                        i27 = i20;
                        i28 = iEszJ2B0a;
                        z12 = z11;
                        i29 = i26;
                    }
                    sFMiYaMK94T.egsKh();
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(915954109, i29, -1, "com.paytm.android.chat.ui.utils.LinkifyText (LinkifyText.kt:33)");
                    }
                    context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                    o4Wup9pT = (O4Wup9pT) sFMiYaMK94T.gA0EO(CuakH3s9.jAM6dcNA());
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    fjjWA4N = (FjjWA4N) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    List listOZ7qYn13 = oZ7qYn(text.eszJ2B0a().qLLw0g(), text.aXYSYCVY());
                    sFMiYaMK94T.rJCQt16(-236374275);
                    i30 = i29;
                    mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                    mY3jR.zPJpxWz(text.eszJ2B0a().qLLw0g());
                    sFMiYaMK94T.rJCQt16(-236371677);
                    while (it2.hasNext()) {
                        lNd998w2 = (LNd998w) it2.next();
                        pairRjljd6i = rjljd6i(lNd998w2.zDWsfFRp());
                        zZPJpxWz = zPJpxWz(lNd998w2.zDWsfFRp());
                        zAreEqual = Intrinsics.areEqual(lNd998w2.eLbhX59K(), "text");
                        sFMiYaMK94T.rJCQt16(-236367008);
                        if (pairRjljd6i == null) {
                            EY5bX eY5bX114 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                            if (pairRjljd6i != null) {
                                iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                            } else {
                                iAXYSYCVY = lNd998w2.aXYSYCVY();
                            }
                            if (pairRjljd6i != null) {
                                iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                            } else {
                                iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                            }
                            mY3jR.zDWsfFRp(eY5bX114, iAXYSYCVY, iEszJ2B0a2);
                        } else {
                            EY5bX eY5bX115 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                            if (pairRjljd6i != null) {
                                iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                            } else {
                                iAXYSYCVY = lNd998w2.aXYSYCVY();
                            }
                            if (pairRjljd6i != null) {
                                iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                            } else {
                                iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                            }
                            mY3jR.zDWsfFRp(eY5bX115, iAXYSYCVY, iEszJ2B0a2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(-236351280);
                        if (zAreEqual == 0) {
                            mY3jR.zDWsfFRp(new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textPrimaryStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65534, (DefaultConstructorMarker) null), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        }
                        sFMiYaMK94T.uYRSwDm();
                        if (pairRjljd6i != null) {
                            mY3jR.aXYSYCVY(PassbookAppUtils.TYPE_URL, lNd998w2.zDWsfFRp(), ((Number) pairRjljd6i.getFirst()).intValue(), ((Number) pairRjljd6i.getSecond()).intValue());
                        } else if (zZPJpxWz) {
                            mY3jR.aXYSYCVY("PHONE", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        } else if (zAreEqual) {
                            mY3jR.aXYSYCVY(lNd998w2.eLbhX59K(), lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        } else {
                            mY3jR.aXYSYCVY("text", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        }
                    }
                    sFMiYaMK94T.uYRSwDm();
                    lNd998wRJCQt16 = mY3jR.rJCQt16();
                    sFMiYaMK94T.uYRSwDm();
                    Unit unit13 = Unit.INSTANCE;
                    sFMiYaMK94T.rJCQt16(-1224400529);
                    boolean zMTWLV13 = sFMiYaMK94T.mTWLV(lNd998wRJCQt16) | sFMiYaMK94T.aNB31q(o4Wup9pT) | sFMiYaMK94T.aNB31q(context);
                    if ((i30 & 29360128) == 8388608) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    z14 = zMTWLV13 | z13;
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (z14) {
                        objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                        lNd998w = lNd998wRJCQt16;
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                        lNd998w = lNd998wRJCQt16;
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp13 = BgOcqi.zDWsfFRp(jqavh2, unit13, (Function2) objSgXstV3);
                    sFMiYaMK94T.rJCQt16(-1746271574);
                    boolean zANB31q13 = sFMiYaMK94T.aNB31q(aAnYcst2);
                    if ((i30 & 14) == 4) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = zANB31q13 | z15;
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (z16) {
                        objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    } else {
                        objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYa2 = sFMiYaMK94T;
                    HTDmd.eLbhX59K(lNd998w, jqavhZDWsfFRp13, 0L, 0L, null, null, null, 0L, null, null, 0L, i28, z12, i27, 0, null, (Function1) objSgXstV4, zTkvew5, sFMiYa2, 0, ((i30 >> 3) & 8176) | ((i30 << 6) & 29360128), 51196);
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                    Function1 function16 = function2;
                    aAnYcst3 = aAnYcst2;
                    jqavh3 = jqavh2;
                    function3 = function16;
                    i31 = i28;
                    z17 = z12;
                    i32 = i27;
                    zTkvew6 = zTkvew5;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.utils.W7Cnq5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return HicDZW.dUI84(text, jqavh3, i31, z17, i32, zTkvew6, aAnYcst3, function3, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i14 |= 3072;
            z11 = z10;
            i19 = i13 & 16;
            if (i19 != 0) {
                if ((i12 & 24576) == 0) {
                    i20 = i11;
                    if (sFMiYaMK94T.n84TFkA9(i20)) {
                        i21 = SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i21 = 8192;
                    }
                    i14 |= i21;
                }
                if ((i12 & 196608) == 0) {
                    zTkvew4 = zTkvew3;
                    if ((i13 & 32) == 0) {
                        i33 = 65536;
                    } else {
                        i33 = 65536;
                    }
                    i14 |= i33;
                } else {
                    zTkvew4 = zTkvew3;
                }
                i22 = i13 & 64;
                if (i22 != 0) {
                    i14 |= 1572864;
                } else if ((i12 & 1572864) == 0) {
                    if (sFMiYaMK94T.aNB31q(aAnYcst)) {
                        i23 = 1048576;
                    } else {
                        i23 = 524288;
                    }
                    i14 |= i23;
                }
                i24 = i13 & 128;
                if (i24 != 0) {
                    i14 |= 12582912;
                } else if ((i12 & 12582912) == 0) {
                    if (sFMiYaMK94T.aNB31q(function1)) {
                        i25 = 8388608;
                    } else {
                        i25 = 4194304;
                    }
                    i14 |= i25;
                }
                i26 = i14;
                if ((i14 & 4793491) == 4793490) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i12 & 1) != 0) {
                        if (i34 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i15 != 0) {
                            iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i17 != 0) {
                            z11 = true;
                        }
                        if (i19 != 0) {
                            i20 = Integer.MAX_VALUE;
                        }
                        if ((i13 & 32) != 0) {
                            i26 &= -458753;
                            zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        }
                        if (i22 != 0) {
                            aAnYcst2 = null;
                        } else {
                            aAnYcst2 = aAnYcst;
                        }
                        if (i24 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return HicDZW.ivfTYNl((String) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        zTkvew5 = zTkvew4;
                        i27 = i20;
                        i28 = iEszJ2B0a;
                        z12 = z11;
                        i29 = i26;
                    } else {
                        if (i34 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i15 != 0) {
                            iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i17 != 0) {
                            z11 = true;
                        }
                        if (i19 != 0) {
                            i20 = Integer.MAX_VALUE;
                        }
                        if ((i13 & 32) != 0) {
                            i26 &= -458753;
                            zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        }
                        if (i22 != 0) {
                            aAnYcst2 = null;
                        } else {
                            aAnYcst2 = aAnYcst;
                        }
                        if (i24 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return HicDZW.ivfTYNl((String) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        zTkvew5 = zTkvew4;
                        i27 = i20;
                        i28 = iEszJ2B0a;
                        z12 = z11;
                        i29 = i26;
                    }
                    sFMiYaMK94T.egsKh();
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(915954109, i29, -1, "com.paytm.android.chat.ui.utils.LinkifyText (LinkifyText.kt:33)");
                    }
                    context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                    o4Wup9pT = (O4Wup9pT) sFMiYaMK94T.gA0EO(CuakH3s9.jAM6dcNA());
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    fjjWA4N = (FjjWA4N) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    List listOZ7qYn14 = oZ7qYn(text.eszJ2B0a().qLLw0g(), text.aXYSYCVY());
                    sFMiYaMK94T.rJCQt16(-236374275);
                    i30 = i29;
                    mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                    mY3jR.zPJpxWz(text.eszJ2B0a().qLLw0g());
                    sFMiYaMK94T.rJCQt16(-236371677);
                    while (it2.hasNext()) {
                        lNd998w2 = (LNd998w) it2.next();
                        pairRjljd6i = rjljd6i(lNd998w2.zDWsfFRp());
                        zZPJpxWz = zPJpxWz(lNd998w2.zDWsfFRp());
                        zAreEqual = Intrinsics.areEqual(lNd998w2.eLbhX59K(), "text");
                        sFMiYaMK94T.rJCQt16(-236367008);
                        if (pairRjljd6i == null) {
                            EY5bX eY5bX116 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                            if (pairRjljd6i != null) {
                                iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                            } else {
                                iAXYSYCVY = lNd998w2.aXYSYCVY();
                            }
                            if (pairRjljd6i != null) {
                                iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                            } else {
                                iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                            }
                            mY3jR.zDWsfFRp(eY5bX116, iAXYSYCVY, iEszJ2B0a2);
                        } else {
                            EY5bX eY5bX117 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                            if (pairRjljd6i != null) {
                                iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                            } else {
                                iAXYSYCVY = lNd998w2.aXYSYCVY();
                            }
                            if (pairRjljd6i != null) {
                                iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                            } else {
                                iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                            }
                            mY3jR.zDWsfFRp(eY5bX117, iAXYSYCVY, iEszJ2B0a2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(-236351280);
                        if (zAreEqual == 0) {
                            mY3jR.zDWsfFRp(new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textPrimaryStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65534, (DefaultConstructorMarker) null), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        }
                        sFMiYaMK94T.uYRSwDm();
                        if (pairRjljd6i != null) {
                            mY3jR.aXYSYCVY(PassbookAppUtils.TYPE_URL, lNd998w2.zDWsfFRp(), ((Number) pairRjljd6i.getFirst()).intValue(), ((Number) pairRjljd6i.getSecond()).intValue());
                        } else if (zZPJpxWz) {
                            mY3jR.aXYSYCVY("PHONE", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        } else if (zAreEqual) {
                            mY3jR.aXYSYCVY(lNd998w2.eLbhX59K(), lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        } else {
                            mY3jR.aXYSYCVY("text", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        }
                    }
                    sFMiYaMK94T.uYRSwDm();
                    lNd998wRJCQt16 = mY3jR.rJCQt16();
                    sFMiYaMK94T.uYRSwDm();
                    Unit unit14 = Unit.INSTANCE;
                    sFMiYaMK94T.rJCQt16(-1224400529);
                    boolean zMTWLV14 = sFMiYaMK94T.mTWLV(lNd998wRJCQt16) | sFMiYaMK94T.aNB31q(o4Wup9pT) | sFMiYaMK94T.aNB31q(context);
                    if ((i30 & 29360128) == 8388608) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    z14 = zMTWLV14 | z13;
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (z14) {
                        objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                        lNd998w = lNd998wRJCQt16;
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                        lNd998w = lNd998wRJCQt16;
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp14 = BgOcqi.zDWsfFRp(jqavh2, unit14, (Function2) objSgXstV3);
                    sFMiYaMK94T.rJCQt16(-1746271574);
                    boolean zANB31q14 = sFMiYaMK94T.aNB31q(aAnYcst2);
                    if ((i30 & 14) == 4) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = zANB31q14 | z15;
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (z16) {
                        objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    } else {
                        objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYa2 = sFMiYaMK94T;
                    HTDmd.eLbhX59K(lNd998w, jqavhZDWsfFRp14, 0L, 0L, null, null, null, 0L, null, null, 0L, i28, z12, i27, 0, null, (Function1) objSgXstV4, zTkvew5, sFMiYa2, 0, ((i30 >> 3) & 8176) | ((i30 << 6) & 29360128), 51196);
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                    Function1 function17 = function2;
                    aAnYcst3 = aAnYcst2;
                    jqavh3 = jqavh2;
                    function3 = function17;
                    i31 = i28;
                    z17 = z12;
                    i32 = i27;
                    zTkvew6 = zTkvew5;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i12 & 1) != 0) {
                        if (i34 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i15 != 0) {
                            iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i17 != 0) {
                            z11 = true;
                        }
                        if (i19 != 0) {
                            i20 = Integer.MAX_VALUE;
                        }
                        if ((i13 & 32) != 0) {
                            i26 &= -458753;
                            zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        }
                        if (i22 != 0) {
                            aAnYcst2 = null;
                        } else {
                            aAnYcst2 = aAnYcst;
                        }
                        if (i24 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return HicDZW.ivfTYNl((String) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        zTkvew5 = zTkvew4;
                        i27 = i20;
                        i28 = iEszJ2B0a;
                        z12 = z11;
                        i29 = i26;
                    } else {
                        if (i34 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i15 != 0) {
                            iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i17 != 0) {
                            z11 = true;
                        }
                        if (i19 != 0) {
                            i20 = Integer.MAX_VALUE;
                        }
                        if ((i13 & 32) != 0) {
                            i26 &= -458753;
                            zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        }
                        if (i22 != 0) {
                            aAnYcst2 = null;
                        } else {
                            aAnYcst2 = aAnYcst;
                        }
                        if (i24 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return HicDZW.ivfTYNl((String) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        zTkvew5 = zTkvew4;
                        i27 = i20;
                        i28 = iEszJ2B0a;
                        z12 = z11;
                        i29 = i26;
                    }
                    sFMiYaMK94T.egsKh();
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(915954109, i29, -1, "com.paytm.android.chat.ui.utils.LinkifyText (LinkifyText.kt:33)");
                    }
                    context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                    o4Wup9pT = (O4Wup9pT) sFMiYaMK94T.gA0EO(CuakH3s9.jAM6dcNA());
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    fjjWA4N = (FjjWA4N) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    List listOZ7qYn15 = oZ7qYn(text.eszJ2B0a().qLLw0g(), text.aXYSYCVY());
                    sFMiYaMK94T.rJCQt16(-236374275);
                    i30 = i29;
                    mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                    mY3jR.zPJpxWz(text.eszJ2B0a().qLLw0g());
                    sFMiYaMK94T.rJCQt16(-236371677);
                    while (it2.hasNext()) {
                        lNd998w2 = (LNd998w) it2.next();
                        pairRjljd6i = rjljd6i(lNd998w2.zDWsfFRp());
                        zZPJpxWz = zPJpxWz(lNd998w2.zDWsfFRp());
                        zAreEqual = Intrinsics.areEqual(lNd998w2.eLbhX59K(), "text");
                        sFMiYaMK94T.rJCQt16(-236367008);
                        if (pairRjljd6i == null) {
                            EY5bX eY5bX118 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                            if (pairRjljd6i != null) {
                                iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                            } else {
                                iAXYSYCVY = lNd998w2.aXYSYCVY();
                            }
                            if (pairRjljd6i != null) {
                                iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                            } else {
                                iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                            }
                            mY3jR.zDWsfFRp(eY5bX118, iAXYSYCVY, iEszJ2B0a2);
                        } else {
                            EY5bX eY5bX119 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                            if (pairRjljd6i != null) {
                                iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                            } else {
                                iAXYSYCVY = lNd998w2.aXYSYCVY();
                            }
                            if (pairRjljd6i != null) {
                                iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                            } else {
                                iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                            }
                            mY3jR.zDWsfFRp(eY5bX119, iAXYSYCVY, iEszJ2B0a2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(-236351280);
                        if (zAreEqual == 0) {
                            mY3jR.zDWsfFRp(new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textPrimaryStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65534, (DefaultConstructorMarker) null), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        }
                        sFMiYaMK94T.uYRSwDm();
                        if (pairRjljd6i != null) {
                            mY3jR.aXYSYCVY(PassbookAppUtils.TYPE_URL, lNd998w2.zDWsfFRp(), ((Number) pairRjljd6i.getFirst()).intValue(), ((Number) pairRjljd6i.getSecond()).intValue());
                        } else if (zZPJpxWz) {
                            mY3jR.aXYSYCVY("PHONE", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        } else if (zAreEqual) {
                            mY3jR.aXYSYCVY(lNd998w2.eLbhX59K(), lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        } else {
                            mY3jR.aXYSYCVY("text", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        }
                    }
                    sFMiYaMK94T.uYRSwDm();
                    lNd998wRJCQt16 = mY3jR.rJCQt16();
                    sFMiYaMK94T.uYRSwDm();
                    Unit unit15 = Unit.INSTANCE;
                    sFMiYaMK94T.rJCQt16(-1224400529);
                    boolean zMTWLV15 = sFMiYaMK94T.mTWLV(lNd998wRJCQt16) | sFMiYaMK94T.aNB31q(o4Wup9pT) | sFMiYaMK94T.aNB31q(context);
                    if ((i30 & 29360128) == 8388608) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    z14 = zMTWLV15 | z13;
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (z14) {
                        objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                        lNd998w = lNd998wRJCQt16;
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                        lNd998w = lNd998wRJCQt16;
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp15 = BgOcqi.zDWsfFRp(jqavh2, unit15, (Function2) objSgXstV3);
                    sFMiYaMK94T.rJCQt16(-1746271574);
                    boolean zANB31q15 = sFMiYaMK94T.aNB31q(aAnYcst2);
                    if ((i30 & 14) == 4) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = zANB31q15 | z15;
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (z16) {
                        objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    } else {
                        objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYa2 = sFMiYaMK94T;
                    HTDmd.eLbhX59K(lNd998w, jqavhZDWsfFRp15, 0L, 0L, null, null, null, 0L, null, null, 0L, i28, z12, i27, 0, null, (Function1) objSgXstV4, zTkvew5, sFMiYa2, 0, ((i30 >> 3) & 8176) | ((i30 << 6) & 29360128), 51196);
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                    Function1 function18 = function2;
                    aAnYcst3 = aAnYcst2;
                    jqavh3 = jqavh2;
                    function3 = function18;
                    i31 = i28;
                    z17 = z12;
                    i32 = i27;
                    zTkvew6 = zTkvew5;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.utils.W7Cnq5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return HicDZW.dUI84(text, jqavh3, i31, z17, i32, zTkvew6, aAnYcst3, function3, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i14 |= 24576;
            i20 = i11;
            if ((i12 & 196608) == 0) {
                zTkvew4 = zTkvew3;
                if ((i13 & 32) == 0) {
                    i33 = 65536;
                } else {
                    i33 = 65536;
                }
                i14 |= i33;
            } else {
                zTkvew4 = zTkvew3;
            }
            i22 = i13 & 64;
            if (i22 != 0) {
                i14 |= 1572864;
            } else if ((i12 & 1572864) == 0) {
                if (sFMiYaMK94T.aNB31q(aAnYcst)) {
                    i23 = 1048576;
                } else {
                    i23 = 524288;
                }
                i14 |= i23;
            }
            i24 = i13 & 128;
            if (i24 != 0) {
                i14 |= 12582912;
            } else if ((i12 & 12582912) == 0) {
                if (sFMiYaMK94T.aNB31q(function1)) {
                    i25 = 8388608;
                } else {
                    i25 = 4194304;
                }
                i14 |= i25;
            }
            i26 = i14;
            if ((i14 & 4793491) == 4793490) {
                sFMiYaMK94T.fIz14cTt();
                if ((i12 & 1) != 0) {
                    if (i34 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i15 != 0) {
                        iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                    }
                    if (i17 != 0) {
                        z11 = true;
                    }
                    if (i19 != 0) {
                        i20 = Integer.MAX_VALUE;
                    }
                    if ((i13 & 32) != 0) {
                        i26 &= -458753;
                        zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                    }
                    if (i22 != 0) {
                        aAnYcst2 = null;
                    } else {
                        aAnYcst2 = aAnYcst;
                    }
                    if (i24 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.ivfTYNl((String) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function2 = (Function1) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function2 = function1;
                    }
                    zTkvew5 = zTkvew4;
                    i27 = i20;
                    i28 = iEszJ2B0a;
                    z12 = z11;
                    i29 = i26;
                } else {
                    if (i34 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i15 != 0) {
                        iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                    }
                    if (i17 != 0) {
                        z11 = true;
                    }
                    if (i19 != 0) {
                        i20 = Integer.MAX_VALUE;
                    }
                    if ((i13 & 32) != 0) {
                        i26 &= -458753;
                        zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                    }
                    if (i22 != 0) {
                        aAnYcst2 = null;
                    } else {
                        aAnYcst2 = aAnYcst;
                    }
                    if (i24 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.ivfTYNl((String) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function2 = (Function1) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function2 = function1;
                    }
                    zTkvew5 = zTkvew4;
                    i27 = i20;
                    i28 = iEszJ2B0a;
                    z12 = z11;
                    i29 = i26;
                }
                sFMiYaMK94T.egsKh();
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(915954109, i29, -1, "com.paytm.android.chat.ui.utils.LinkifyText (LinkifyText.kt:33)");
                }
                context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                o4Wup9pT = (O4Wup9pT) sFMiYaMK94T.gA0EO(CuakH3s9.jAM6dcNA());
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                fjjWA4N = (FjjWA4N) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                List listOZ7qYn16 = oZ7qYn(text.eszJ2B0a().qLLw0g(), text.aXYSYCVY());
                sFMiYaMK94T.rJCQt16(-236374275);
                i30 = i29;
                mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                mY3jR.zPJpxWz(text.eszJ2B0a().qLLw0g());
                sFMiYaMK94T.rJCQt16(-236371677);
                while (it2.hasNext()) {
                    lNd998w2 = (LNd998w) it2.next();
                    pairRjljd6i = rjljd6i(lNd998w2.zDWsfFRp());
                    zZPJpxWz = zPJpxWz(lNd998w2.zDWsfFRp());
                    zAreEqual = Intrinsics.areEqual(lNd998w2.eLbhX59K(), "text");
                    sFMiYaMK94T.rJCQt16(-236367008);
                    if (pairRjljd6i == null) {
                        EY5bX eY5bX1110 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                        if (pairRjljd6i != null) {
                            iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                        } else {
                            iAXYSYCVY = lNd998w2.aXYSYCVY();
                        }
                        if (pairRjljd6i != null) {
                            iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                        } else {
                            iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                        }
                        mY3jR.zDWsfFRp(eY5bX1110, iAXYSYCVY, iEszJ2B0a2);
                    } else {
                        EY5bX eY5bX1111 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                        if (pairRjljd6i != null) {
                            iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                        } else {
                            iAXYSYCVY = lNd998w2.aXYSYCVY();
                        }
                        if (pairRjljd6i != null) {
                            iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                        } else {
                            iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                        }
                        mY3jR.zDWsfFRp(eY5bX1111, iAXYSYCVY, iEszJ2B0a2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-236351280);
                    if (zAreEqual == 0) {
                        mY3jR.zDWsfFRp(new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textPrimaryStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65534, (DefaultConstructorMarker) null), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                    }
                    sFMiYaMK94T.uYRSwDm();
                    if (pairRjljd6i != null) {
                        mY3jR.aXYSYCVY(PassbookAppUtils.TYPE_URL, lNd998w2.zDWsfFRp(), ((Number) pairRjljd6i.getFirst()).intValue(), ((Number) pairRjljd6i.getSecond()).intValue());
                    } else if (zZPJpxWz) {
                        mY3jR.aXYSYCVY("PHONE", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                    } else if (zAreEqual) {
                        mY3jR.aXYSYCVY(lNd998w2.eLbhX59K(), lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                    } else {
                        mY3jR.aXYSYCVY("text", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                    }
                }
                sFMiYaMK94T.uYRSwDm();
                lNd998wRJCQt16 = mY3jR.rJCQt16();
                sFMiYaMK94T.uYRSwDm();
                Unit unit16 = Unit.INSTANCE;
                sFMiYaMK94T.rJCQt16(-1224400529);
                boolean zMTWLV16 = sFMiYaMK94T.mTWLV(lNd998wRJCQt16) | sFMiYaMK94T.aNB31q(o4Wup9pT) | sFMiYaMK94T.aNB31q(context);
                if ((i30 & 29360128) == 8388608) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                z14 = zMTWLV16 | z13;
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (z14) {
                    objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                    lNd998w = lNd998wRJCQt16;
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                    lNd998w = lNd998wRJCQt16;
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp16 = BgOcqi.zDWsfFRp(jqavh2, unit16, (Function2) objSgXstV3);
                sFMiYaMK94T.rJCQt16(-1746271574);
                boolean zANB31q16 = sFMiYaMK94T.aNB31q(aAnYcst2);
                if ((i30 & 14) == 4) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                z16 = zANB31q16 | z15;
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (z16) {
                    objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                } else {
                    objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYa2 = sFMiYaMK94T;
                HTDmd.eLbhX59K(lNd998w, jqavhZDWsfFRp16, 0L, 0L, null, null, null, 0L, null, null, 0L, i28, z12, i27, 0, null, (Function1) objSgXstV4, zTkvew5, sFMiYa2, 0, ((i30 >> 3) & 8176) | ((i30 << 6) & 29360128), 51196);
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
                Function1 function19 = function2;
                aAnYcst3 = aAnYcst2;
                jqavh3 = jqavh2;
                function3 = function19;
                i31 = i28;
                z17 = z12;
                i32 = i27;
                zTkvew6 = zTkvew5;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i12 & 1) != 0) {
                    if (i34 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i15 != 0) {
                        iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                    }
                    if (i17 != 0) {
                        z11 = true;
                    }
                    if (i19 != 0) {
                        i20 = Integer.MAX_VALUE;
                    }
                    if ((i13 & 32) != 0) {
                        i26 &= -458753;
                        zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                    }
                    if (i22 != 0) {
                        aAnYcst2 = null;
                    } else {
                        aAnYcst2 = aAnYcst;
                    }
                    if (i24 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.ivfTYNl((String) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function2 = (Function1) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function2 = function1;
                    }
                    zTkvew5 = zTkvew4;
                    i27 = i20;
                    i28 = iEszJ2B0a;
                    z12 = z11;
                    i29 = i26;
                } else {
                    if (i34 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i15 != 0) {
                        iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                    }
                    if (i17 != 0) {
                        z11 = true;
                    }
                    if (i19 != 0) {
                        i20 = Integer.MAX_VALUE;
                    }
                    if ((i13 & 32) != 0) {
                        i26 &= -458753;
                        zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                    }
                    if (i22 != 0) {
                        aAnYcst2 = null;
                    } else {
                        aAnYcst2 = aAnYcst;
                    }
                    if (i24 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.ivfTYNl((String) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function2 = (Function1) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function2 = function1;
                    }
                    zTkvew5 = zTkvew4;
                    i27 = i20;
                    i28 = iEszJ2B0a;
                    z12 = z11;
                    i29 = i26;
                }
                sFMiYaMK94T.egsKh();
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(915954109, i29, -1, "com.paytm.android.chat.ui.utils.LinkifyText (LinkifyText.kt:33)");
                }
                context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                o4Wup9pT = (O4Wup9pT) sFMiYaMK94T.gA0EO(CuakH3s9.jAM6dcNA());
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                fjjWA4N = (FjjWA4N) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                List listOZ7qYn17 = oZ7qYn(text.eszJ2B0a().qLLw0g(), text.aXYSYCVY());
                sFMiYaMK94T.rJCQt16(-236374275);
                i30 = i29;
                mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                mY3jR.zPJpxWz(text.eszJ2B0a().qLLw0g());
                sFMiYaMK94T.rJCQt16(-236371677);
                while (it2.hasNext()) {
                    lNd998w2 = (LNd998w) it2.next();
                    pairRjljd6i = rjljd6i(lNd998w2.zDWsfFRp());
                    zZPJpxWz = zPJpxWz(lNd998w2.zDWsfFRp());
                    zAreEqual = Intrinsics.areEqual(lNd998w2.eLbhX59K(), "text");
                    sFMiYaMK94T.rJCQt16(-236367008);
                    if (pairRjljd6i == null) {
                        EY5bX eY5bX1112 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                        if (pairRjljd6i != null) {
                            iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                        } else {
                            iAXYSYCVY = lNd998w2.aXYSYCVY();
                        }
                        if (pairRjljd6i != null) {
                            iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                        } else {
                            iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                        }
                        mY3jR.zDWsfFRp(eY5bX1112, iAXYSYCVY, iEszJ2B0a2);
                    } else {
                        EY5bX eY5bX1113 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                        if (pairRjljd6i != null) {
                            iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                        } else {
                            iAXYSYCVY = lNd998w2.aXYSYCVY();
                        }
                        if (pairRjljd6i != null) {
                            iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                        } else {
                            iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                        }
                        mY3jR.zDWsfFRp(eY5bX1113, iAXYSYCVY, iEszJ2B0a2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-236351280);
                    if (zAreEqual == 0) {
                        mY3jR.zDWsfFRp(new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textPrimaryStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65534, (DefaultConstructorMarker) null), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                    }
                    sFMiYaMK94T.uYRSwDm();
                    if (pairRjljd6i != null) {
                        mY3jR.aXYSYCVY(PassbookAppUtils.TYPE_URL, lNd998w2.zDWsfFRp(), ((Number) pairRjljd6i.getFirst()).intValue(), ((Number) pairRjljd6i.getSecond()).intValue());
                    } else if (zZPJpxWz) {
                        mY3jR.aXYSYCVY("PHONE", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                    } else if (zAreEqual) {
                        mY3jR.aXYSYCVY(lNd998w2.eLbhX59K(), lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                    } else {
                        mY3jR.aXYSYCVY("text", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                    }
                }
                sFMiYaMK94T.uYRSwDm();
                lNd998wRJCQt16 = mY3jR.rJCQt16();
                sFMiYaMK94T.uYRSwDm();
                Unit unit17 = Unit.INSTANCE;
                sFMiYaMK94T.rJCQt16(-1224400529);
                boolean zMTWLV17 = sFMiYaMK94T.mTWLV(lNd998wRJCQt16) | sFMiYaMK94T.aNB31q(o4Wup9pT) | sFMiYaMK94T.aNB31q(context);
                if ((i30 & 29360128) == 8388608) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                z14 = zMTWLV17 | z13;
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (z14) {
                    objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                    lNd998w = lNd998wRJCQt16;
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                    lNd998w = lNd998wRJCQt16;
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp17 = BgOcqi.zDWsfFRp(jqavh2, unit17, (Function2) objSgXstV3);
                sFMiYaMK94T.rJCQt16(-1746271574);
                boolean zANB31q17 = sFMiYaMK94T.aNB31q(aAnYcst2);
                if ((i30 & 14) == 4) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                z16 = zANB31q17 | z15;
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (z16) {
                    objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                } else {
                    objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYa2 = sFMiYaMK94T;
                HTDmd.eLbhX59K(lNd998w, jqavhZDWsfFRp17, 0L, 0L, null, null, null, 0L, null, null, 0L, i28, z12, i27, 0, null, (Function1) objSgXstV4, zTkvew5, sFMiYa2, 0, ((i30 >> 3) & 8176) | ((i30 << 6) & 29360128), 51196);
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
                Function1 function110 = function2;
                aAnYcst3 = aAnYcst2;
                jqavh3 = jqavh2;
                function3 = function110;
                i31 = i28;
                z17 = z12;
                i32 = i27;
                zTkvew6 = zTkvew5;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.utils.W7Cnq5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return HicDZW.dUI84(text, jqavh3, i31, z17, i32, zTkvew6, aAnYcst3, function3, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i14 |= 48;
        jqavh2 = jqavh;
        i15 = i13 & 4;
        if (i15 != 0) {
            if ((i12 & 384) == 0) {
                iEszJ2B0a = i10;
                if (sFMiYaMK94T.n84TFkA9(iEszJ2B0a)) {
                    i16 = 256;
                } else {
                    i16 = 128;
                }
                i14 |= i16;
            }
            i17 = i13 & 8;
            if (i17 != 0) {
                if ((i12 & 3072) == 0) {
                    z11 = z10;
                    if (sFMiYaMK94T.rtsRj(z11)) {
                        i18 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i18 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i14 |= i18;
                }
                i19 = i13 & 16;
                if (i19 != 0) {
                    if ((i12 & 24576) == 0) {
                        i20 = i11;
                        if (sFMiYaMK94T.n84TFkA9(i20)) {
                            i21 = SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                        } else {
                            i21 = 8192;
                        }
                        i14 |= i21;
                    }
                    if ((i12 & 196608) == 0) {
                        zTkvew4 = zTkvew3;
                        if ((i13 & 32) == 0) {
                            i33 = 65536;
                        } else {
                            i33 = 65536;
                        }
                        i14 |= i33;
                    } else {
                        zTkvew4 = zTkvew3;
                    }
                    i22 = i13 & 64;
                    if (i22 != 0) {
                        i14 |= 1572864;
                    } else if ((i12 & 1572864) == 0) {
                        if (sFMiYaMK94T.aNB31q(aAnYcst)) {
                            i23 = 1048576;
                        } else {
                            i23 = 524288;
                        }
                        i14 |= i23;
                    }
                    i24 = i13 & 128;
                    if (i24 != 0) {
                        i14 |= 12582912;
                    } else if ((i12 & 12582912) == 0) {
                        if (sFMiYaMK94T.aNB31q(function1)) {
                            i25 = 8388608;
                        } else {
                            i25 = 4194304;
                        }
                        i14 |= i25;
                    }
                    i26 = i14;
                    if ((i14 & 4793491) == 4793490) {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i12 & 1) != 0) {
                            if (i34 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i15 != 0) {
                                iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                            }
                            if (i17 != 0) {
                                z11 = true;
                            }
                            if (i19 != 0) {
                                i20 = Integer.MAX_VALUE;
                            }
                            if ((i13 & 32) != 0) {
                                i26 &= -458753;
                                zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                            }
                            if (i22 != 0) {
                                aAnYcst2 = null;
                            } else {
                                aAnYcst2 = aAnYcst;
                            }
                            if (i24 != 0) {
                                sFMiYaMK94T.rJCQt16(1849434622);
                                objSgXstV = sFMiYaMK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return HicDZW.ivfTYNl((String) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV);
                                }
                                function2 = (Function1) objSgXstV;
                                sFMiYaMK94T.uYRSwDm();
                            } else {
                                function2 = function1;
                            }
                            zTkvew5 = zTkvew4;
                            i27 = i20;
                            i28 = iEszJ2B0a;
                            z12 = z11;
                            i29 = i26;
                        } else {
                            if (i34 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i15 != 0) {
                                iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                            }
                            if (i17 != 0) {
                                z11 = true;
                            }
                            if (i19 != 0) {
                                i20 = Integer.MAX_VALUE;
                            }
                            if ((i13 & 32) != 0) {
                                i26 &= -458753;
                                zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                            }
                            if (i22 != 0) {
                                aAnYcst2 = null;
                            } else {
                                aAnYcst2 = aAnYcst;
                            }
                            if (i24 != 0) {
                                sFMiYaMK94T.rJCQt16(1849434622);
                                objSgXstV = sFMiYaMK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return HicDZW.ivfTYNl((String) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV);
                                }
                                function2 = (Function1) objSgXstV;
                                sFMiYaMK94T.uYRSwDm();
                            } else {
                                function2 = function1;
                            }
                            zTkvew5 = zTkvew4;
                            i27 = i20;
                            i28 = iEszJ2B0a;
                            z12 = z11;
                            i29 = i26;
                        }
                        sFMiYaMK94T.egsKh();
                        if (Gyx10a.d3penA()) {
                            Gyx10a.rrOpSI(915954109, i29, -1, "com.paytm.android.chat.ui.utils.LinkifyText (LinkifyText.kt:33)");
                        }
                        context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                        o4Wup9pT = (O4Wup9pT) sFMiYaMK94T.gA0EO(CuakH3s9.jAM6dcNA());
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        fjjWA4N = (FjjWA4N) objSgXstV2;
                        sFMiYaMK94T.uYRSwDm();
                        List listOZ7qYn18 = oZ7qYn(text.eszJ2B0a().qLLw0g(), text.aXYSYCVY());
                        sFMiYaMK94T.rJCQt16(-236374275);
                        i30 = i29;
                        mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                        mY3jR.zPJpxWz(text.eszJ2B0a().qLLw0g());
                        sFMiYaMK94T.rJCQt16(-236371677);
                        while (it2.hasNext()) {
                            lNd998w2 = (LNd998w) it2.next();
                            pairRjljd6i = rjljd6i(lNd998w2.zDWsfFRp());
                            zZPJpxWz = zPJpxWz(lNd998w2.zDWsfFRp());
                            zAreEqual = Intrinsics.areEqual(lNd998w2.eLbhX59K(), "text");
                            sFMiYaMK94T.rJCQt16(-236367008);
                            if (pairRjljd6i == null) {
                                EY5bX eY5bX1114 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                                if (pairRjljd6i != null) {
                                    iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                                } else {
                                    iAXYSYCVY = lNd998w2.aXYSYCVY();
                                }
                                if (pairRjljd6i != null) {
                                    iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                                } else {
                                    iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                                }
                                mY3jR.zDWsfFRp(eY5bX1114, iAXYSYCVY, iEszJ2B0a2);
                            } else {
                                EY5bX eY5bX1115 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                                if (pairRjljd6i != null) {
                                    iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                                } else {
                                    iAXYSYCVY = lNd998w2.aXYSYCVY();
                                }
                                if (pairRjljd6i != null) {
                                    iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                                } else {
                                    iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                                }
                                mY3jR.zDWsfFRp(eY5bX1115, iAXYSYCVY, iEszJ2B0a2);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            sFMiYaMK94T.rJCQt16(-236351280);
                            if (zAreEqual == 0) {
                                mY3jR.zDWsfFRp(new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textPrimaryStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65534, (DefaultConstructorMarker) null), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                            }
                            sFMiYaMK94T.uYRSwDm();
                            if (pairRjljd6i != null) {
                                mY3jR.aXYSYCVY(PassbookAppUtils.TYPE_URL, lNd998w2.zDWsfFRp(), ((Number) pairRjljd6i.getFirst()).intValue(), ((Number) pairRjljd6i.getSecond()).intValue());
                            } else if (zZPJpxWz) {
                                mY3jR.aXYSYCVY("PHONE", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                            } else if (zAreEqual) {
                                mY3jR.aXYSYCVY(lNd998w2.eLbhX59K(), lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                            } else {
                                mY3jR.aXYSYCVY("text", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                            }
                        }
                        sFMiYaMK94T.uYRSwDm();
                        lNd998wRJCQt16 = mY3jR.rJCQt16();
                        sFMiYaMK94T.uYRSwDm();
                        Unit unit18 = Unit.INSTANCE;
                        sFMiYaMK94T.rJCQt16(-1224400529);
                        boolean zMTWLV18 = sFMiYaMK94T.mTWLV(lNd998wRJCQt16) | sFMiYaMK94T.aNB31q(o4Wup9pT) | sFMiYaMK94T.aNB31q(context);
                        if ((i30 & 29360128) == 8388608) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        z14 = zMTWLV18 | z13;
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (z14) {
                            objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                            lNd998w = lNd998wRJCQt16;
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        } else {
                            objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                            lNd998w = lNd998wRJCQt16;
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhZDWsfFRp18 = BgOcqi.zDWsfFRp(jqavh2, unit18, (Function2) objSgXstV3);
                        sFMiYaMK94T.rJCQt16(-1746271574);
                        boolean zANB31q18 = sFMiYaMK94T.aNB31q(aAnYcst2);
                        if ((i30 & 14) == 4) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        z16 = zANB31q18 | z15;
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (z16) {
                            objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        } else {
                            objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYa2 = sFMiYaMK94T;
                        HTDmd.eLbhX59K(lNd998w, jqavhZDWsfFRp18, 0L, 0L, null, null, null, 0L, null, null, 0L, i28, z12, i27, 0, null, (Function1) objSgXstV4, zTkvew5, sFMiYa2, 0, ((i30 >> 3) & 8176) | ((i30 << 6) & 29360128), 51196);
                        if (Gyx10a.d3penA()) {
                            Gyx10a.m7KrVcu();
                        }
                        Function1 function111 = function2;
                        aAnYcst3 = aAnYcst2;
                        jqavh3 = jqavh2;
                        function3 = function111;
                        i31 = i28;
                        z17 = z12;
                        i32 = i27;
                        zTkvew6 = zTkvew5;
                    } else {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i12 & 1) != 0) {
                            if (i34 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i15 != 0) {
                                iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                            }
                            if (i17 != 0) {
                                z11 = true;
                            }
                            if (i19 != 0) {
                                i20 = Integer.MAX_VALUE;
                            }
                            if ((i13 & 32) != 0) {
                                i26 &= -458753;
                                zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                            }
                            if (i22 != 0) {
                                aAnYcst2 = null;
                            } else {
                                aAnYcst2 = aAnYcst;
                            }
                            if (i24 != 0) {
                                sFMiYaMK94T.rJCQt16(1849434622);
                                objSgXstV = sFMiYaMK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return HicDZW.ivfTYNl((String) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV);
                                }
                                function2 = (Function1) objSgXstV;
                                sFMiYaMK94T.uYRSwDm();
                            } else {
                                function2 = function1;
                            }
                            zTkvew5 = zTkvew4;
                            i27 = i20;
                            i28 = iEszJ2B0a;
                            z12 = z11;
                            i29 = i26;
                        } else {
                            if (i34 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i15 != 0) {
                                iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                            }
                            if (i17 != 0) {
                                z11 = true;
                            }
                            if (i19 != 0) {
                                i20 = Integer.MAX_VALUE;
                            }
                            if ((i13 & 32) != 0) {
                                i26 &= -458753;
                                zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                            }
                            if (i22 != 0) {
                                aAnYcst2 = null;
                            } else {
                                aAnYcst2 = aAnYcst;
                            }
                            if (i24 != 0) {
                                sFMiYaMK94T.rJCQt16(1849434622);
                                objSgXstV = sFMiYaMK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return HicDZW.ivfTYNl((String) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV);
                                }
                                function2 = (Function1) objSgXstV;
                                sFMiYaMK94T.uYRSwDm();
                            } else {
                                function2 = function1;
                            }
                            zTkvew5 = zTkvew4;
                            i27 = i20;
                            i28 = iEszJ2B0a;
                            z12 = z11;
                            i29 = i26;
                        }
                        sFMiYaMK94T.egsKh();
                        if (Gyx10a.d3penA()) {
                            Gyx10a.rrOpSI(915954109, i29, -1, "com.paytm.android.chat.ui.utils.LinkifyText (LinkifyText.kt:33)");
                        }
                        context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                        o4Wup9pT = (O4Wup9pT) sFMiYaMK94T.gA0EO(CuakH3s9.jAM6dcNA());
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        fjjWA4N = (FjjWA4N) objSgXstV2;
                        sFMiYaMK94T.uYRSwDm();
                        List listOZ7qYn19 = oZ7qYn(text.eszJ2B0a().qLLw0g(), text.aXYSYCVY());
                        sFMiYaMK94T.rJCQt16(-236374275);
                        i30 = i29;
                        mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                        mY3jR.zPJpxWz(text.eszJ2B0a().qLLw0g());
                        sFMiYaMK94T.rJCQt16(-236371677);
                        while (it2.hasNext()) {
                            lNd998w2 = (LNd998w) it2.next();
                            pairRjljd6i = rjljd6i(lNd998w2.zDWsfFRp());
                            zZPJpxWz = zPJpxWz(lNd998w2.zDWsfFRp());
                            zAreEqual = Intrinsics.areEqual(lNd998w2.eLbhX59K(), "text");
                            sFMiYaMK94T.rJCQt16(-236367008);
                            if (pairRjljd6i == null) {
                                EY5bX eY5bX1116 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                                if (pairRjljd6i != null) {
                                    iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                                } else {
                                    iAXYSYCVY = lNd998w2.aXYSYCVY();
                                }
                                if (pairRjljd6i != null) {
                                    iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                                } else {
                                    iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                                }
                                mY3jR.zDWsfFRp(eY5bX1116, iAXYSYCVY, iEszJ2B0a2);
                            } else {
                                EY5bX eY5bX1117 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                                if (pairRjljd6i != null) {
                                    iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                                } else {
                                    iAXYSYCVY = lNd998w2.aXYSYCVY();
                                }
                                if (pairRjljd6i != null) {
                                    iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                                } else {
                                    iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                                }
                                mY3jR.zDWsfFRp(eY5bX1117, iAXYSYCVY, iEszJ2B0a2);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            sFMiYaMK94T.rJCQt16(-236351280);
                            if (zAreEqual == 0) {
                                mY3jR.zDWsfFRp(new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textPrimaryStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65534, (DefaultConstructorMarker) null), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                            }
                            sFMiYaMK94T.uYRSwDm();
                            if (pairRjljd6i != null) {
                                mY3jR.aXYSYCVY(PassbookAppUtils.TYPE_URL, lNd998w2.zDWsfFRp(), ((Number) pairRjljd6i.getFirst()).intValue(), ((Number) pairRjljd6i.getSecond()).intValue());
                            } else if (zZPJpxWz) {
                                mY3jR.aXYSYCVY("PHONE", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                            } else if (zAreEqual) {
                                mY3jR.aXYSYCVY(lNd998w2.eLbhX59K(), lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                            } else {
                                mY3jR.aXYSYCVY("text", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                            }
                        }
                        sFMiYaMK94T.uYRSwDm();
                        lNd998wRJCQt16 = mY3jR.rJCQt16();
                        sFMiYaMK94T.uYRSwDm();
                        Unit unit19 = Unit.INSTANCE;
                        sFMiYaMK94T.rJCQt16(-1224400529);
                        boolean zMTWLV19 = sFMiYaMK94T.mTWLV(lNd998wRJCQt16) | sFMiYaMK94T.aNB31q(o4Wup9pT) | sFMiYaMK94T.aNB31q(context);
                        if ((i30 & 29360128) == 8388608) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        z14 = zMTWLV19 | z13;
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (z14) {
                            objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                            lNd998w = lNd998wRJCQt16;
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        } else {
                            objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                            lNd998w = lNd998wRJCQt16;
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhZDWsfFRp19 = BgOcqi.zDWsfFRp(jqavh2, unit19, (Function2) objSgXstV3);
                        sFMiYaMK94T.rJCQt16(-1746271574);
                        boolean zANB31q19 = sFMiYaMK94T.aNB31q(aAnYcst2);
                        if ((i30 & 14) == 4) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        z16 = zANB31q19 | z15;
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (z16) {
                            objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        } else {
                            objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYa2 = sFMiYaMK94T;
                        HTDmd.eLbhX59K(lNd998w, jqavhZDWsfFRp19, 0L, 0L, null, null, null, 0L, null, null, 0L, i28, z12, i27, 0, null, (Function1) objSgXstV4, zTkvew5, sFMiYa2, 0, ((i30 >> 3) & 8176) | ((i30 << 6) & 29360128), 51196);
                        if (Gyx10a.d3penA()) {
                            Gyx10a.m7KrVcu();
                        }
                        Function1 function112 = function2;
                        aAnYcst3 = aAnYcst2;
                        jqavh3 = jqavh2;
                        function3 = function112;
                        i31 = i28;
                        z17 = z12;
                        i32 = i27;
                        zTkvew6 = zTkvew5;
                    }
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.utils.W7Cnq5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return HicDZW.dUI84(text, jqavh3, i31, z17, i32, zTkvew6, aAnYcst3, function3, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i14 |= 24576;
                i20 = i11;
                if ((i12 & 196608) == 0) {
                    zTkvew4 = zTkvew3;
                    if ((i13 & 32) == 0) {
                        i33 = 65536;
                    } else {
                        i33 = 65536;
                    }
                    i14 |= i33;
                } else {
                    zTkvew4 = zTkvew3;
                }
                i22 = i13 & 64;
                if (i22 != 0) {
                    i14 |= 1572864;
                } else if ((i12 & 1572864) == 0) {
                    if (sFMiYaMK94T.aNB31q(aAnYcst)) {
                        i23 = 1048576;
                    } else {
                        i23 = 524288;
                    }
                    i14 |= i23;
                }
                i24 = i13 & 128;
                if (i24 != 0) {
                    i14 |= 12582912;
                } else if ((i12 & 12582912) == 0) {
                    if (sFMiYaMK94T.aNB31q(function1)) {
                        i25 = 8388608;
                    } else {
                        i25 = 4194304;
                    }
                    i14 |= i25;
                }
                i26 = i14;
                if ((i14 & 4793491) == 4793490) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i12 & 1) != 0) {
                        if (i34 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i15 != 0) {
                            iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i17 != 0) {
                            z11 = true;
                        }
                        if (i19 != 0) {
                            i20 = Integer.MAX_VALUE;
                        }
                        if ((i13 & 32) != 0) {
                            i26 &= -458753;
                            zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        }
                        if (i22 != 0) {
                            aAnYcst2 = null;
                        } else {
                            aAnYcst2 = aAnYcst;
                        }
                        if (i24 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return HicDZW.ivfTYNl((String) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        zTkvew5 = zTkvew4;
                        i27 = i20;
                        i28 = iEszJ2B0a;
                        z12 = z11;
                        i29 = i26;
                    } else {
                        if (i34 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i15 != 0) {
                            iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i17 != 0) {
                            z11 = true;
                        }
                        if (i19 != 0) {
                            i20 = Integer.MAX_VALUE;
                        }
                        if ((i13 & 32) != 0) {
                            i26 &= -458753;
                            zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        }
                        if (i22 != 0) {
                            aAnYcst2 = null;
                        } else {
                            aAnYcst2 = aAnYcst;
                        }
                        if (i24 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return HicDZW.ivfTYNl((String) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        zTkvew5 = zTkvew4;
                        i27 = i20;
                        i28 = iEszJ2B0a;
                        z12 = z11;
                        i29 = i26;
                    }
                    sFMiYaMK94T.egsKh();
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(915954109, i29, -1, "com.paytm.android.chat.ui.utils.LinkifyText (LinkifyText.kt:33)");
                    }
                    context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                    o4Wup9pT = (O4Wup9pT) sFMiYaMK94T.gA0EO(CuakH3s9.jAM6dcNA());
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    fjjWA4N = (FjjWA4N) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    List listOZ7qYn110 = oZ7qYn(text.eszJ2B0a().qLLw0g(), text.aXYSYCVY());
                    sFMiYaMK94T.rJCQt16(-236374275);
                    i30 = i29;
                    mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                    mY3jR.zPJpxWz(text.eszJ2B0a().qLLw0g());
                    sFMiYaMK94T.rJCQt16(-236371677);
                    while (it2.hasNext()) {
                        lNd998w2 = (LNd998w) it2.next();
                        pairRjljd6i = rjljd6i(lNd998w2.zDWsfFRp());
                        zZPJpxWz = zPJpxWz(lNd998w2.zDWsfFRp());
                        zAreEqual = Intrinsics.areEqual(lNd998w2.eLbhX59K(), "text");
                        sFMiYaMK94T.rJCQt16(-236367008);
                        if (pairRjljd6i == null) {
                            EY5bX eY5bX1118 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                            if (pairRjljd6i != null) {
                                iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                            } else {
                                iAXYSYCVY = lNd998w2.aXYSYCVY();
                            }
                            if (pairRjljd6i != null) {
                                iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                            } else {
                                iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                            }
                            mY3jR.zDWsfFRp(eY5bX1118, iAXYSYCVY, iEszJ2B0a2);
                        } else {
                            EY5bX eY5bX1119 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                            if (pairRjljd6i != null) {
                                iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                            } else {
                                iAXYSYCVY = lNd998w2.aXYSYCVY();
                            }
                            if (pairRjljd6i != null) {
                                iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                            } else {
                                iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                            }
                            mY3jR.zDWsfFRp(eY5bX1119, iAXYSYCVY, iEszJ2B0a2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(-236351280);
                        if (zAreEqual == 0) {
                            mY3jR.zDWsfFRp(new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textPrimaryStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65534, (DefaultConstructorMarker) null), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        }
                        sFMiYaMK94T.uYRSwDm();
                        if (pairRjljd6i != null) {
                            mY3jR.aXYSYCVY(PassbookAppUtils.TYPE_URL, lNd998w2.zDWsfFRp(), ((Number) pairRjljd6i.getFirst()).intValue(), ((Number) pairRjljd6i.getSecond()).intValue());
                        } else if (zZPJpxWz) {
                            mY3jR.aXYSYCVY("PHONE", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        } else if (zAreEqual) {
                            mY3jR.aXYSYCVY(lNd998w2.eLbhX59K(), lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        } else {
                            mY3jR.aXYSYCVY("text", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        }
                    }
                    sFMiYaMK94T.uYRSwDm();
                    lNd998wRJCQt16 = mY3jR.rJCQt16();
                    sFMiYaMK94T.uYRSwDm();
                    Unit unit110 = Unit.INSTANCE;
                    sFMiYaMK94T.rJCQt16(-1224400529);
                    boolean zMTWLV110 = sFMiYaMK94T.mTWLV(lNd998wRJCQt16) | sFMiYaMK94T.aNB31q(o4Wup9pT) | sFMiYaMK94T.aNB31q(context);
                    if ((i30 & 29360128) == 8388608) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    z14 = zMTWLV110 | z13;
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (z14) {
                        objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                        lNd998w = lNd998wRJCQt16;
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                        lNd998w = lNd998wRJCQt16;
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp110 = BgOcqi.zDWsfFRp(jqavh2, unit110, (Function2) objSgXstV3);
                    sFMiYaMK94T.rJCQt16(-1746271574);
                    boolean zANB31q110 = sFMiYaMK94T.aNB31q(aAnYcst2);
                    if ((i30 & 14) == 4) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = zANB31q110 | z15;
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (z16) {
                        objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    } else {
                        objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYa2 = sFMiYaMK94T;
                    HTDmd.eLbhX59K(lNd998w, jqavhZDWsfFRp110, 0L, 0L, null, null, null, 0L, null, null, 0L, i28, z12, i27, 0, null, (Function1) objSgXstV4, zTkvew5, sFMiYa2, 0, ((i30 >> 3) & 8176) | ((i30 << 6) & 29360128), 51196);
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                    Function1 function113 = function2;
                    aAnYcst3 = aAnYcst2;
                    jqavh3 = jqavh2;
                    function3 = function113;
                    i31 = i28;
                    z17 = z12;
                    i32 = i27;
                    zTkvew6 = zTkvew5;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i12 & 1) != 0) {
                        if (i34 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i15 != 0) {
                            iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i17 != 0) {
                            z11 = true;
                        }
                        if (i19 != 0) {
                            i20 = Integer.MAX_VALUE;
                        }
                        if ((i13 & 32) != 0) {
                            i26 &= -458753;
                            zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        }
                        if (i22 != 0) {
                            aAnYcst2 = null;
                        } else {
                            aAnYcst2 = aAnYcst;
                        }
                        if (i24 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return HicDZW.ivfTYNl((String) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        zTkvew5 = zTkvew4;
                        i27 = i20;
                        i28 = iEszJ2B0a;
                        z12 = z11;
                        i29 = i26;
                    } else {
                        if (i34 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i15 != 0) {
                            iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i17 != 0) {
                            z11 = true;
                        }
                        if (i19 != 0) {
                            i20 = Integer.MAX_VALUE;
                        }
                        if ((i13 & 32) != 0) {
                            i26 &= -458753;
                            zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        }
                        if (i22 != 0) {
                            aAnYcst2 = null;
                        } else {
                            aAnYcst2 = aAnYcst;
                        }
                        if (i24 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return HicDZW.ivfTYNl((String) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        zTkvew5 = zTkvew4;
                        i27 = i20;
                        i28 = iEszJ2B0a;
                        z12 = z11;
                        i29 = i26;
                    }
                    sFMiYaMK94T.egsKh();
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(915954109, i29, -1, "com.paytm.android.chat.ui.utils.LinkifyText (LinkifyText.kt:33)");
                    }
                    context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                    o4Wup9pT = (O4Wup9pT) sFMiYaMK94T.gA0EO(CuakH3s9.jAM6dcNA());
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    fjjWA4N = (FjjWA4N) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    List listOZ7qYn111 = oZ7qYn(text.eszJ2B0a().qLLw0g(), text.aXYSYCVY());
                    sFMiYaMK94T.rJCQt16(-236374275);
                    i30 = i29;
                    mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                    mY3jR.zPJpxWz(text.eszJ2B0a().qLLw0g());
                    sFMiYaMK94T.rJCQt16(-236371677);
                    while (it2.hasNext()) {
                        lNd998w2 = (LNd998w) it2.next();
                        pairRjljd6i = rjljd6i(lNd998w2.zDWsfFRp());
                        zZPJpxWz = zPJpxWz(lNd998w2.zDWsfFRp());
                        zAreEqual = Intrinsics.areEqual(lNd998w2.eLbhX59K(), "text");
                        sFMiYaMK94T.rJCQt16(-236367008);
                        if (pairRjljd6i == null) {
                            EY5bX eY5bX11110 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                            if (pairRjljd6i != null) {
                                iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                            } else {
                                iAXYSYCVY = lNd998w2.aXYSYCVY();
                            }
                            if (pairRjljd6i != null) {
                                iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                            } else {
                                iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                            }
                            mY3jR.zDWsfFRp(eY5bX11110, iAXYSYCVY, iEszJ2B0a2);
                        } else {
                            EY5bX eY5bX11111 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                            if (pairRjljd6i != null) {
                                iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                            } else {
                                iAXYSYCVY = lNd998w2.aXYSYCVY();
                            }
                            if (pairRjljd6i != null) {
                                iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                            } else {
                                iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                            }
                            mY3jR.zDWsfFRp(eY5bX11111, iAXYSYCVY, iEszJ2B0a2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(-236351280);
                        if (zAreEqual == 0) {
                            mY3jR.zDWsfFRp(new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textPrimaryStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65534, (DefaultConstructorMarker) null), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        }
                        sFMiYaMK94T.uYRSwDm();
                        if (pairRjljd6i != null) {
                            mY3jR.aXYSYCVY(PassbookAppUtils.TYPE_URL, lNd998w2.zDWsfFRp(), ((Number) pairRjljd6i.getFirst()).intValue(), ((Number) pairRjljd6i.getSecond()).intValue());
                        } else if (zZPJpxWz) {
                            mY3jR.aXYSYCVY("PHONE", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        } else if (zAreEqual) {
                            mY3jR.aXYSYCVY(lNd998w2.eLbhX59K(), lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        } else {
                            mY3jR.aXYSYCVY("text", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        }
                    }
                    sFMiYaMK94T.uYRSwDm();
                    lNd998wRJCQt16 = mY3jR.rJCQt16();
                    sFMiYaMK94T.uYRSwDm();
                    Unit unit111 = Unit.INSTANCE;
                    sFMiYaMK94T.rJCQt16(-1224400529);
                    boolean zMTWLV111 = sFMiYaMK94T.mTWLV(lNd998wRJCQt16) | sFMiYaMK94T.aNB31q(o4Wup9pT) | sFMiYaMK94T.aNB31q(context);
                    if ((i30 & 29360128) == 8388608) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    z14 = zMTWLV111 | z13;
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (z14) {
                        objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                        lNd998w = lNd998wRJCQt16;
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                        lNd998w = lNd998wRJCQt16;
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp111 = BgOcqi.zDWsfFRp(jqavh2, unit111, (Function2) objSgXstV3);
                    sFMiYaMK94T.rJCQt16(-1746271574);
                    boolean zANB31q111 = sFMiYaMK94T.aNB31q(aAnYcst2);
                    if ((i30 & 14) == 4) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = zANB31q111 | z15;
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (z16) {
                        objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    } else {
                        objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYa2 = sFMiYaMK94T;
                    HTDmd.eLbhX59K(lNd998w, jqavhZDWsfFRp111, 0L, 0L, null, null, null, 0L, null, null, 0L, i28, z12, i27, 0, null, (Function1) objSgXstV4, zTkvew5, sFMiYa2, 0, ((i30 >> 3) & 8176) | ((i30 << 6) & 29360128), 51196);
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                    Function1 function114 = function2;
                    aAnYcst3 = aAnYcst2;
                    jqavh3 = jqavh2;
                    function3 = function114;
                    i31 = i28;
                    z17 = z12;
                    i32 = i27;
                    zTkvew6 = zTkvew5;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.utils.W7Cnq5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return HicDZW.dUI84(text, jqavh3, i31, z17, i32, zTkvew6, aAnYcst3, function3, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i14 |= 3072;
            z11 = z10;
            i19 = i13 & 16;
            if (i19 != 0) {
                if ((i12 & 24576) == 0) {
                    i20 = i11;
                    if (sFMiYaMK94T.n84TFkA9(i20)) {
                        i21 = SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i21 = 8192;
                    }
                    i14 |= i21;
                }
                if ((i12 & 196608) == 0) {
                    zTkvew4 = zTkvew3;
                    if ((i13 & 32) == 0) {
                        i33 = 65536;
                    } else {
                        i33 = 65536;
                    }
                    i14 |= i33;
                } else {
                    zTkvew4 = zTkvew3;
                }
                i22 = i13 & 64;
                if (i22 != 0) {
                    i14 |= 1572864;
                } else if ((i12 & 1572864) == 0) {
                    if (sFMiYaMK94T.aNB31q(aAnYcst)) {
                        i23 = 1048576;
                    } else {
                        i23 = 524288;
                    }
                    i14 |= i23;
                }
                i24 = i13 & 128;
                if (i24 != 0) {
                    i14 |= 12582912;
                } else if ((i12 & 12582912) == 0) {
                    if (sFMiYaMK94T.aNB31q(function1)) {
                        i25 = 8388608;
                    } else {
                        i25 = 4194304;
                    }
                    i14 |= i25;
                }
                i26 = i14;
                if ((i14 & 4793491) == 4793490) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i12 & 1) != 0) {
                        if (i34 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i15 != 0) {
                            iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i17 != 0) {
                            z11 = true;
                        }
                        if (i19 != 0) {
                            i20 = Integer.MAX_VALUE;
                        }
                        if ((i13 & 32) != 0) {
                            i26 &= -458753;
                            zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        }
                        if (i22 != 0) {
                            aAnYcst2 = null;
                        } else {
                            aAnYcst2 = aAnYcst;
                        }
                        if (i24 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return HicDZW.ivfTYNl((String) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        zTkvew5 = zTkvew4;
                        i27 = i20;
                        i28 = iEszJ2B0a;
                        z12 = z11;
                        i29 = i26;
                    } else {
                        if (i34 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i15 != 0) {
                            iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i17 != 0) {
                            z11 = true;
                        }
                        if (i19 != 0) {
                            i20 = Integer.MAX_VALUE;
                        }
                        if ((i13 & 32) != 0) {
                            i26 &= -458753;
                            zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        }
                        if (i22 != 0) {
                            aAnYcst2 = null;
                        } else {
                            aAnYcst2 = aAnYcst;
                        }
                        if (i24 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return HicDZW.ivfTYNl((String) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        zTkvew5 = zTkvew4;
                        i27 = i20;
                        i28 = iEszJ2B0a;
                        z12 = z11;
                        i29 = i26;
                    }
                    sFMiYaMK94T.egsKh();
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(915954109, i29, -1, "com.paytm.android.chat.ui.utils.LinkifyText (LinkifyText.kt:33)");
                    }
                    context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                    o4Wup9pT = (O4Wup9pT) sFMiYaMK94T.gA0EO(CuakH3s9.jAM6dcNA());
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    fjjWA4N = (FjjWA4N) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    List listOZ7qYn112 = oZ7qYn(text.eszJ2B0a().qLLw0g(), text.aXYSYCVY());
                    sFMiYaMK94T.rJCQt16(-236374275);
                    i30 = i29;
                    mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                    mY3jR.zPJpxWz(text.eszJ2B0a().qLLw0g());
                    sFMiYaMK94T.rJCQt16(-236371677);
                    while (it2.hasNext()) {
                        lNd998w2 = (LNd998w) it2.next();
                        pairRjljd6i = rjljd6i(lNd998w2.zDWsfFRp());
                        zZPJpxWz = zPJpxWz(lNd998w2.zDWsfFRp());
                        zAreEqual = Intrinsics.areEqual(lNd998w2.eLbhX59K(), "text");
                        sFMiYaMK94T.rJCQt16(-236367008);
                        if (pairRjljd6i == null) {
                            EY5bX eY5bX11112 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                            if (pairRjljd6i != null) {
                                iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                            } else {
                                iAXYSYCVY = lNd998w2.aXYSYCVY();
                            }
                            if (pairRjljd6i != null) {
                                iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                            } else {
                                iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                            }
                            mY3jR.zDWsfFRp(eY5bX11112, iAXYSYCVY, iEszJ2B0a2);
                        } else {
                            EY5bX eY5bX11113 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                            if (pairRjljd6i != null) {
                                iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                            } else {
                                iAXYSYCVY = lNd998w2.aXYSYCVY();
                            }
                            if (pairRjljd6i != null) {
                                iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                            } else {
                                iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                            }
                            mY3jR.zDWsfFRp(eY5bX11113, iAXYSYCVY, iEszJ2B0a2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(-236351280);
                        if (zAreEqual == 0) {
                            mY3jR.zDWsfFRp(new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textPrimaryStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65534, (DefaultConstructorMarker) null), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        }
                        sFMiYaMK94T.uYRSwDm();
                        if (pairRjljd6i != null) {
                            mY3jR.aXYSYCVY(PassbookAppUtils.TYPE_URL, lNd998w2.zDWsfFRp(), ((Number) pairRjljd6i.getFirst()).intValue(), ((Number) pairRjljd6i.getSecond()).intValue());
                        } else if (zZPJpxWz) {
                            mY3jR.aXYSYCVY("PHONE", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        } else if (zAreEqual) {
                            mY3jR.aXYSYCVY(lNd998w2.eLbhX59K(), lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        } else {
                            mY3jR.aXYSYCVY("text", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        }
                    }
                    sFMiYaMK94T.uYRSwDm();
                    lNd998wRJCQt16 = mY3jR.rJCQt16();
                    sFMiYaMK94T.uYRSwDm();
                    Unit unit112 = Unit.INSTANCE;
                    sFMiYaMK94T.rJCQt16(-1224400529);
                    boolean zMTWLV112 = sFMiYaMK94T.mTWLV(lNd998wRJCQt16) | sFMiYaMK94T.aNB31q(o4Wup9pT) | sFMiYaMK94T.aNB31q(context);
                    if ((i30 & 29360128) == 8388608) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    z14 = zMTWLV112 | z13;
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (z14) {
                        objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                        lNd998w = lNd998wRJCQt16;
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                        lNd998w = lNd998wRJCQt16;
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp112 = BgOcqi.zDWsfFRp(jqavh2, unit112, (Function2) objSgXstV3);
                    sFMiYaMK94T.rJCQt16(-1746271574);
                    boolean zANB31q112 = sFMiYaMK94T.aNB31q(aAnYcst2);
                    if ((i30 & 14) == 4) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = zANB31q112 | z15;
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (z16) {
                        objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    } else {
                        objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYa2 = sFMiYaMK94T;
                    HTDmd.eLbhX59K(lNd998w, jqavhZDWsfFRp112, 0L, 0L, null, null, null, 0L, null, null, 0L, i28, z12, i27, 0, null, (Function1) objSgXstV4, zTkvew5, sFMiYa2, 0, ((i30 >> 3) & 8176) | ((i30 << 6) & 29360128), 51196);
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                    Function1 function115 = function2;
                    aAnYcst3 = aAnYcst2;
                    jqavh3 = jqavh2;
                    function3 = function115;
                    i31 = i28;
                    z17 = z12;
                    i32 = i27;
                    zTkvew6 = zTkvew5;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i12 & 1) != 0) {
                        if (i34 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i15 != 0) {
                            iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i17 != 0) {
                            z11 = true;
                        }
                        if (i19 != 0) {
                            i20 = Integer.MAX_VALUE;
                        }
                        if ((i13 & 32) != 0) {
                            i26 &= -458753;
                            zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        }
                        if (i22 != 0) {
                            aAnYcst2 = null;
                        } else {
                            aAnYcst2 = aAnYcst;
                        }
                        if (i24 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return HicDZW.ivfTYNl((String) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        zTkvew5 = zTkvew4;
                        i27 = i20;
                        i28 = iEszJ2B0a;
                        z12 = z11;
                        i29 = i26;
                    } else {
                        if (i34 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i15 != 0) {
                            iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i17 != 0) {
                            z11 = true;
                        }
                        if (i19 != 0) {
                            i20 = Integer.MAX_VALUE;
                        }
                        if ((i13 & 32) != 0) {
                            i26 &= -458753;
                            zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        }
                        if (i22 != 0) {
                            aAnYcst2 = null;
                        } else {
                            aAnYcst2 = aAnYcst;
                        }
                        if (i24 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return HicDZW.ivfTYNl((String) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        zTkvew5 = zTkvew4;
                        i27 = i20;
                        i28 = iEszJ2B0a;
                        z12 = z11;
                        i29 = i26;
                    }
                    sFMiYaMK94T.egsKh();
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(915954109, i29, -1, "com.paytm.android.chat.ui.utils.LinkifyText (LinkifyText.kt:33)");
                    }
                    context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                    o4Wup9pT = (O4Wup9pT) sFMiYaMK94T.gA0EO(CuakH3s9.jAM6dcNA());
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    fjjWA4N = (FjjWA4N) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    List listOZ7qYn113 = oZ7qYn(text.eszJ2B0a().qLLw0g(), text.aXYSYCVY());
                    sFMiYaMK94T.rJCQt16(-236374275);
                    i30 = i29;
                    mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                    mY3jR.zPJpxWz(text.eszJ2B0a().qLLw0g());
                    sFMiYaMK94T.rJCQt16(-236371677);
                    while (it2.hasNext()) {
                        lNd998w2 = (LNd998w) it2.next();
                        pairRjljd6i = rjljd6i(lNd998w2.zDWsfFRp());
                        zZPJpxWz = zPJpxWz(lNd998w2.zDWsfFRp());
                        zAreEqual = Intrinsics.areEqual(lNd998w2.eLbhX59K(), "text");
                        sFMiYaMK94T.rJCQt16(-236367008);
                        if (pairRjljd6i == null) {
                            EY5bX eY5bX11114 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                            if (pairRjljd6i != null) {
                                iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                            } else {
                                iAXYSYCVY = lNd998w2.aXYSYCVY();
                            }
                            if (pairRjljd6i != null) {
                                iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                            } else {
                                iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                            }
                            mY3jR.zDWsfFRp(eY5bX11114, iAXYSYCVY, iEszJ2B0a2);
                        } else {
                            EY5bX eY5bX11115 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                            if (pairRjljd6i != null) {
                                iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                            } else {
                                iAXYSYCVY = lNd998w2.aXYSYCVY();
                            }
                            if (pairRjljd6i != null) {
                                iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                            } else {
                                iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                            }
                            mY3jR.zDWsfFRp(eY5bX11115, iAXYSYCVY, iEszJ2B0a2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(-236351280);
                        if (zAreEqual == 0) {
                            mY3jR.zDWsfFRp(new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textPrimaryStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65534, (DefaultConstructorMarker) null), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        }
                        sFMiYaMK94T.uYRSwDm();
                        if (pairRjljd6i != null) {
                            mY3jR.aXYSYCVY(PassbookAppUtils.TYPE_URL, lNd998w2.zDWsfFRp(), ((Number) pairRjljd6i.getFirst()).intValue(), ((Number) pairRjljd6i.getSecond()).intValue());
                        } else if (zZPJpxWz) {
                            mY3jR.aXYSYCVY("PHONE", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        } else if (zAreEqual) {
                            mY3jR.aXYSYCVY(lNd998w2.eLbhX59K(), lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        } else {
                            mY3jR.aXYSYCVY("text", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        }
                    }
                    sFMiYaMK94T.uYRSwDm();
                    lNd998wRJCQt16 = mY3jR.rJCQt16();
                    sFMiYaMK94T.uYRSwDm();
                    Unit unit113 = Unit.INSTANCE;
                    sFMiYaMK94T.rJCQt16(-1224400529);
                    boolean zMTWLV113 = sFMiYaMK94T.mTWLV(lNd998wRJCQt16) | sFMiYaMK94T.aNB31q(o4Wup9pT) | sFMiYaMK94T.aNB31q(context);
                    if ((i30 & 29360128) == 8388608) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    z14 = zMTWLV113 | z13;
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (z14) {
                        objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                        lNd998w = lNd998wRJCQt16;
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                        lNd998w = lNd998wRJCQt16;
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp113 = BgOcqi.zDWsfFRp(jqavh2, unit113, (Function2) objSgXstV3);
                    sFMiYaMK94T.rJCQt16(-1746271574);
                    boolean zANB31q113 = sFMiYaMK94T.aNB31q(aAnYcst2);
                    if ((i30 & 14) == 4) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = zANB31q113 | z15;
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (z16) {
                        objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    } else {
                        objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYa2 = sFMiYaMK94T;
                    HTDmd.eLbhX59K(lNd998w, jqavhZDWsfFRp113, 0L, 0L, null, null, null, 0L, null, null, 0L, i28, z12, i27, 0, null, (Function1) objSgXstV4, zTkvew5, sFMiYa2, 0, ((i30 >> 3) & 8176) | ((i30 << 6) & 29360128), 51196);
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                    Function1 function116 = function2;
                    aAnYcst3 = aAnYcst2;
                    jqavh3 = jqavh2;
                    function3 = function116;
                    i31 = i28;
                    z17 = z12;
                    i32 = i27;
                    zTkvew6 = zTkvew5;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.utils.W7Cnq5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return HicDZW.dUI84(text, jqavh3, i31, z17, i32, zTkvew6, aAnYcst3, function3, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i14 |= 24576;
            i20 = i11;
            if ((i12 & 196608) == 0) {
                zTkvew4 = zTkvew3;
                if ((i13 & 32) == 0) {
                    i33 = 65536;
                } else {
                    i33 = 65536;
                }
                i14 |= i33;
            } else {
                zTkvew4 = zTkvew3;
            }
            i22 = i13 & 64;
            if (i22 != 0) {
                i14 |= 1572864;
            } else if ((i12 & 1572864) == 0) {
                if (sFMiYaMK94T.aNB31q(aAnYcst)) {
                    i23 = 1048576;
                } else {
                    i23 = 524288;
                }
                i14 |= i23;
            }
            i24 = i13 & 128;
            if (i24 != 0) {
                i14 |= 12582912;
            } else if ((i12 & 12582912) == 0) {
                if (sFMiYaMK94T.aNB31q(function1)) {
                    i25 = 8388608;
                } else {
                    i25 = 4194304;
                }
                i14 |= i25;
            }
            i26 = i14;
            if ((i14 & 4793491) == 4793490) {
                sFMiYaMK94T.fIz14cTt();
                if ((i12 & 1) != 0) {
                    if (i34 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i15 != 0) {
                        iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                    }
                    if (i17 != 0) {
                        z11 = true;
                    }
                    if (i19 != 0) {
                        i20 = Integer.MAX_VALUE;
                    }
                    if ((i13 & 32) != 0) {
                        i26 &= -458753;
                        zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                    }
                    if (i22 != 0) {
                        aAnYcst2 = null;
                    } else {
                        aAnYcst2 = aAnYcst;
                    }
                    if (i24 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.ivfTYNl((String) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function2 = (Function1) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function2 = function1;
                    }
                    zTkvew5 = zTkvew4;
                    i27 = i20;
                    i28 = iEszJ2B0a;
                    z12 = z11;
                    i29 = i26;
                } else {
                    if (i34 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i15 != 0) {
                        iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                    }
                    if (i17 != 0) {
                        z11 = true;
                    }
                    if (i19 != 0) {
                        i20 = Integer.MAX_VALUE;
                    }
                    if ((i13 & 32) != 0) {
                        i26 &= -458753;
                        zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                    }
                    if (i22 != 0) {
                        aAnYcst2 = null;
                    } else {
                        aAnYcst2 = aAnYcst;
                    }
                    if (i24 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.ivfTYNl((String) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function2 = (Function1) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function2 = function1;
                    }
                    zTkvew5 = zTkvew4;
                    i27 = i20;
                    i28 = iEszJ2B0a;
                    z12 = z11;
                    i29 = i26;
                }
                sFMiYaMK94T.egsKh();
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(915954109, i29, -1, "com.paytm.android.chat.ui.utils.LinkifyText (LinkifyText.kt:33)");
                }
                context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                o4Wup9pT = (O4Wup9pT) sFMiYaMK94T.gA0EO(CuakH3s9.jAM6dcNA());
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                fjjWA4N = (FjjWA4N) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                List listOZ7qYn114 = oZ7qYn(text.eszJ2B0a().qLLw0g(), text.aXYSYCVY());
                sFMiYaMK94T.rJCQt16(-236374275);
                i30 = i29;
                mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                mY3jR.zPJpxWz(text.eszJ2B0a().qLLw0g());
                sFMiYaMK94T.rJCQt16(-236371677);
                while (it2.hasNext()) {
                    lNd998w2 = (LNd998w) it2.next();
                    pairRjljd6i = rjljd6i(lNd998w2.zDWsfFRp());
                    zZPJpxWz = zPJpxWz(lNd998w2.zDWsfFRp());
                    zAreEqual = Intrinsics.areEqual(lNd998w2.eLbhX59K(), "text");
                    sFMiYaMK94T.rJCQt16(-236367008);
                    if (pairRjljd6i == null) {
                        EY5bX eY5bX11116 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                        if (pairRjljd6i != null) {
                            iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                        } else {
                            iAXYSYCVY = lNd998w2.aXYSYCVY();
                        }
                        if (pairRjljd6i != null) {
                            iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                        } else {
                            iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                        }
                        mY3jR.zDWsfFRp(eY5bX11116, iAXYSYCVY, iEszJ2B0a2);
                    } else {
                        EY5bX eY5bX11117 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                        if (pairRjljd6i != null) {
                            iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                        } else {
                            iAXYSYCVY = lNd998w2.aXYSYCVY();
                        }
                        if (pairRjljd6i != null) {
                            iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                        } else {
                            iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                        }
                        mY3jR.zDWsfFRp(eY5bX11117, iAXYSYCVY, iEszJ2B0a2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-236351280);
                    if (zAreEqual == 0) {
                        mY3jR.zDWsfFRp(new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textPrimaryStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65534, (DefaultConstructorMarker) null), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                    }
                    sFMiYaMK94T.uYRSwDm();
                    if (pairRjljd6i != null) {
                        mY3jR.aXYSYCVY(PassbookAppUtils.TYPE_URL, lNd998w2.zDWsfFRp(), ((Number) pairRjljd6i.getFirst()).intValue(), ((Number) pairRjljd6i.getSecond()).intValue());
                    } else if (zZPJpxWz) {
                        mY3jR.aXYSYCVY("PHONE", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                    } else if (zAreEqual) {
                        mY3jR.aXYSYCVY(lNd998w2.eLbhX59K(), lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                    } else {
                        mY3jR.aXYSYCVY("text", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                    }
                }
                sFMiYaMK94T.uYRSwDm();
                lNd998wRJCQt16 = mY3jR.rJCQt16();
                sFMiYaMK94T.uYRSwDm();
                Unit unit114 = Unit.INSTANCE;
                sFMiYaMK94T.rJCQt16(-1224400529);
                boolean zMTWLV114 = sFMiYaMK94T.mTWLV(lNd998wRJCQt16) | sFMiYaMK94T.aNB31q(o4Wup9pT) | sFMiYaMK94T.aNB31q(context);
                if ((i30 & 29360128) == 8388608) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                z14 = zMTWLV114 | z13;
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (z14) {
                    objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                    lNd998w = lNd998wRJCQt16;
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                    lNd998w = lNd998wRJCQt16;
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp114 = BgOcqi.zDWsfFRp(jqavh2, unit114, (Function2) objSgXstV3);
                sFMiYaMK94T.rJCQt16(-1746271574);
                boolean zANB31q114 = sFMiYaMK94T.aNB31q(aAnYcst2);
                if ((i30 & 14) == 4) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                z16 = zANB31q114 | z15;
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (z16) {
                    objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                } else {
                    objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYa2 = sFMiYaMK94T;
                HTDmd.eLbhX59K(lNd998w, jqavhZDWsfFRp114, 0L, 0L, null, null, null, 0L, null, null, 0L, i28, z12, i27, 0, null, (Function1) objSgXstV4, zTkvew5, sFMiYa2, 0, ((i30 >> 3) & 8176) | ((i30 << 6) & 29360128), 51196);
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
                Function1 function117 = function2;
                aAnYcst3 = aAnYcst2;
                jqavh3 = jqavh2;
                function3 = function117;
                i31 = i28;
                z17 = z12;
                i32 = i27;
                zTkvew6 = zTkvew5;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i12 & 1) != 0) {
                    if (i34 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i15 != 0) {
                        iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                    }
                    if (i17 != 0) {
                        z11 = true;
                    }
                    if (i19 != 0) {
                        i20 = Integer.MAX_VALUE;
                    }
                    if ((i13 & 32) != 0) {
                        i26 &= -458753;
                        zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                    }
                    if (i22 != 0) {
                        aAnYcst2 = null;
                    } else {
                        aAnYcst2 = aAnYcst;
                    }
                    if (i24 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.ivfTYNl((String) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function2 = (Function1) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function2 = function1;
                    }
                    zTkvew5 = zTkvew4;
                    i27 = i20;
                    i28 = iEszJ2B0a;
                    z12 = z11;
                    i29 = i26;
                } else {
                    if (i34 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i15 != 0) {
                        iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                    }
                    if (i17 != 0) {
                        z11 = true;
                    }
                    if (i19 != 0) {
                        i20 = Integer.MAX_VALUE;
                    }
                    if ((i13 & 32) != 0) {
                        i26 &= -458753;
                        zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                    }
                    if (i22 != 0) {
                        aAnYcst2 = null;
                    } else {
                        aAnYcst2 = aAnYcst;
                    }
                    if (i24 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.ivfTYNl((String) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function2 = (Function1) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function2 = function1;
                    }
                    zTkvew5 = zTkvew4;
                    i27 = i20;
                    i28 = iEszJ2B0a;
                    z12 = z11;
                    i29 = i26;
                }
                sFMiYaMK94T.egsKh();
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(915954109, i29, -1, "com.paytm.android.chat.ui.utils.LinkifyText (LinkifyText.kt:33)");
                }
                context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                o4Wup9pT = (O4Wup9pT) sFMiYaMK94T.gA0EO(CuakH3s9.jAM6dcNA());
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                fjjWA4N = (FjjWA4N) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                List listOZ7qYn115 = oZ7qYn(text.eszJ2B0a().qLLw0g(), text.aXYSYCVY());
                sFMiYaMK94T.rJCQt16(-236374275);
                i30 = i29;
                mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                mY3jR.zPJpxWz(text.eszJ2B0a().qLLw0g());
                sFMiYaMK94T.rJCQt16(-236371677);
                while (it2.hasNext()) {
                    lNd998w2 = (LNd998w) it2.next();
                    pairRjljd6i = rjljd6i(lNd998w2.zDWsfFRp());
                    zZPJpxWz = zPJpxWz(lNd998w2.zDWsfFRp());
                    zAreEqual = Intrinsics.areEqual(lNd998w2.eLbhX59K(), "text");
                    sFMiYaMK94T.rJCQt16(-236367008);
                    if (pairRjljd6i == null) {
                        EY5bX eY5bX11118 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                        if (pairRjljd6i != null) {
                            iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                        } else {
                            iAXYSYCVY = lNd998w2.aXYSYCVY();
                        }
                        if (pairRjljd6i != null) {
                            iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                        } else {
                            iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                        }
                        mY3jR.zDWsfFRp(eY5bX11118, iAXYSYCVY, iEszJ2B0a2);
                    } else {
                        EY5bX eY5bX11119 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                        if (pairRjljd6i != null) {
                            iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                        } else {
                            iAXYSYCVY = lNd998w2.aXYSYCVY();
                        }
                        if (pairRjljd6i != null) {
                            iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                        } else {
                            iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                        }
                        mY3jR.zDWsfFRp(eY5bX11119, iAXYSYCVY, iEszJ2B0a2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-236351280);
                    if (zAreEqual == 0) {
                        mY3jR.zDWsfFRp(new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textPrimaryStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65534, (DefaultConstructorMarker) null), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                    }
                    sFMiYaMK94T.uYRSwDm();
                    if (pairRjljd6i != null) {
                        mY3jR.aXYSYCVY(PassbookAppUtils.TYPE_URL, lNd998w2.zDWsfFRp(), ((Number) pairRjljd6i.getFirst()).intValue(), ((Number) pairRjljd6i.getSecond()).intValue());
                    } else if (zZPJpxWz) {
                        mY3jR.aXYSYCVY("PHONE", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                    } else if (zAreEqual) {
                        mY3jR.aXYSYCVY(lNd998w2.eLbhX59K(), lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                    } else {
                        mY3jR.aXYSYCVY("text", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                    }
                }
                sFMiYaMK94T.uYRSwDm();
                lNd998wRJCQt16 = mY3jR.rJCQt16();
                sFMiYaMK94T.uYRSwDm();
                Unit unit115 = Unit.INSTANCE;
                sFMiYaMK94T.rJCQt16(-1224400529);
                boolean zMTWLV115 = sFMiYaMK94T.mTWLV(lNd998wRJCQt16) | sFMiYaMK94T.aNB31q(o4Wup9pT) | sFMiYaMK94T.aNB31q(context);
                if ((i30 & 29360128) == 8388608) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                z14 = zMTWLV115 | z13;
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (z14) {
                    objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                    lNd998w = lNd998wRJCQt16;
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                    lNd998w = lNd998wRJCQt16;
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp115 = BgOcqi.zDWsfFRp(jqavh2, unit115, (Function2) objSgXstV3);
                sFMiYaMK94T.rJCQt16(-1746271574);
                boolean zANB31q115 = sFMiYaMK94T.aNB31q(aAnYcst2);
                if ((i30 & 14) == 4) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                z16 = zANB31q115 | z15;
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (z16) {
                    objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                } else {
                    objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYa2 = sFMiYaMK94T;
                HTDmd.eLbhX59K(lNd998w, jqavhZDWsfFRp115, 0L, 0L, null, null, null, 0L, null, null, 0L, i28, z12, i27, 0, null, (Function1) objSgXstV4, zTkvew5, sFMiYa2, 0, ((i30 >> 3) & 8176) | ((i30 << 6) & 29360128), 51196);
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
                Function1 function118 = function2;
                aAnYcst3 = aAnYcst2;
                jqavh3 = jqavh2;
                function3 = function118;
                i31 = i28;
                z17 = z12;
                i32 = i27;
                zTkvew6 = zTkvew5;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.utils.W7Cnq5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return HicDZW.dUI84(text, jqavh3, i31, z17, i32, zTkvew6, aAnYcst3, function3, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i14 |= 384;
        iEszJ2B0a = i10;
        i17 = i13 & 8;
        if (i17 != 0) {
            if ((i12 & 3072) == 0) {
                z11 = z10;
                if (sFMiYaMK94T.rtsRj(z11)) {
                    i18 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i18 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i14 |= i18;
            }
            i19 = i13 & 16;
            if (i19 != 0) {
                if ((i12 & 24576) == 0) {
                    i20 = i11;
                    if (sFMiYaMK94T.n84TFkA9(i20)) {
                        i21 = SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i21 = 8192;
                    }
                    i14 |= i21;
                }
                if ((i12 & 196608) == 0) {
                    zTkvew4 = zTkvew3;
                    if ((i13 & 32) == 0) {
                        i33 = 65536;
                    } else {
                        i33 = 65536;
                    }
                    i14 |= i33;
                } else {
                    zTkvew4 = zTkvew3;
                }
                i22 = i13 & 64;
                if (i22 != 0) {
                    i14 |= 1572864;
                } else if ((i12 & 1572864) == 0) {
                    if (sFMiYaMK94T.aNB31q(aAnYcst)) {
                        i23 = 1048576;
                    } else {
                        i23 = 524288;
                    }
                    i14 |= i23;
                }
                i24 = i13 & 128;
                if (i24 != 0) {
                    i14 |= 12582912;
                } else if ((i12 & 12582912) == 0) {
                    if (sFMiYaMK94T.aNB31q(function1)) {
                        i25 = 8388608;
                    } else {
                        i25 = 4194304;
                    }
                    i14 |= i25;
                }
                i26 = i14;
                if ((i14 & 4793491) == 4793490) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i12 & 1) != 0) {
                        if (i34 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i15 != 0) {
                            iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i17 != 0) {
                            z11 = true;
                        }
                        if (i19 != 0) {
                            i20 = Integer.MAX_VALUE;
                        }
                        if ((i13 & 32) != 0) {
                            i26 &= -458753;
                            zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        }
                        if (i22 != 0) {
                            aAnYcst2 = null;
                        } else {
                            aAnYcst2 = aAnYcst;
                        }
                        if (i24 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return HicDZW.ivfTYNl((String) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        zTkvew5 = zTkvew4;
                        i27 = i20;
                        i28 = iEszJ2B0a;
                        z12 = z11;
                        i29 = i26;
                    } else {
                        if (i34 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i15 != 0) {
                            iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i17 != 0) {
                            z11 = true;
                        }
                        if (i19 != 0) {
                            i20 = Integer.MAX_VALUE;
                        }
                        if ((i13 & 32) != 0) {
                            i26 &= -458753;
                            zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        }
                        if (i22 != 0) {
                            aAnYcst2 = null;
                        } else {
                            aAnYcst2 = aAnYcst;
                        }
                        if (i24 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return HicDZW.ivfTYNl((String) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        zTkvew5 = zTkvew4;
                        i27 = i20;
                        i28 = iEszJ2B0a;
                        z12 = z11;
                        i29 = i26;
                    }
                    sFMiYaMK94T.egsKh();
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(915954109, i29, -1, "com.paytm.android.chat.ui.utils.LinkifyText (LinkifyText.kt:33)");
                    }
                    context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                    o4Wup9pT = (O4Wup9pT) sFMiYaMK94T.gA0EO(CuakH3s9.jAM6dcNA());
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    fjjWA4N = (FjjWA4N) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    List listOZ7qYn116 = oZ7qYn(text.eszJ2B0a().qLLw0g(), text.aXYSYCVY());
                    sFMiYaMK94T.rJCQt16(-236374275);
                    i30 = i29;
                    mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                    mY3jR.zPJpxWz(text.eszJ2B0a().qLLw0g());
                    sFMiYaMK94T.rJCQt16(-236371677);
                    while (it2.hasNext()) {
                        lNd998w2 = (LNd998w) it2.next();
                        pairRjljd6i = rjljd6i(lNd998w2.zDWsfFRp());
                        zZPJpxWz = zPJpxWz(lNd998w2.zDWsfFRp());
                        zAreEqual = Intrinsics.areEqual(lNd998w2.eLbhX59K(), "text");
                        sFMiYaMK94T.rJCQt16(-236367008);
                        if (pairRjljd6i == null) {
                            EY5bX eY5bX111110 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                            if (pairRjljd6i != null) {
                                iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                            } else {
                                iAXYSYCVY = lNd998w2.aXYSYCVY();
                            }
                            if (pairRjljd6i != null) {
                                iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                            } else {
                                iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                            }
                            mY3jR.zDWsfFRp(eY5bX111110, iAXYSYCVY, iEszJ2B0a2);
                        } else {
                            EY5bX eY5bX111111 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                            if (pairRjljd6i != null) {
                                iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                            } else {
                                iAXYSYCVY = lNd998w2.aXYSYCVY();
                            }
                            if (pairRjljd6i != null) {
                                iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                            } else {
                                iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                            }
                            mY3jR.zDWsfFRp(eY5bX111111, iAXYSYCVY, iEszJ2B0a2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(-236351280);
                        if (zAreEqual == 0) {
                            mY3jR.zDWsfFRp(new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textPrimaryStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65534, (DefaultConstructorMarker) null), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        }
                        sFMiYaMK94T.uYRSwDm();
                        if (pairRjljd6i != null) {
                            mY3jR.aXYSYCVY(PassbookAppUtils.TYPE_URL, lNd998w2.zDWsfFRp(), ((Number) pairRjljd6i.getFirst()).intValue(), ((Number) pairRjljd6i.getSecond()).intValue());
                        } else if (zZPJpxWz) {
                            mY3jR.aXYSYCVY("PHONE", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        } else if (zAreEqual) {
                            mY3jR.aXYSYCVY(lNd998w2.eLbhX59K(), lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        } else {
                            mY3jR.aXYSYCVY("text", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        }
                    }
                    sFMiYaMK94T.uYRSwDm();
                    lNd998wRJCQt16 = mY3jR.rJCQt16();
                    sFMiYaMK94T.uYRSwDm();
                    Unit unit116 = Unit.INSTANCE;
                    sFMiYaMK94T.rJCQt16(-1224400529);
                    boolean zMTWLV116 = sFMiYaMK94T.mTWLV(lNd998wRJCQt16) | sFMiYaMK94T.aNB31q(o4Wup9pT) | sFMiYaMK94T.aNB31q(context);
                    if ((i30 & 29360128) == 8388608) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    z14 = zMTWLV116 | z13;
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (z14) {
                        objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                        lNd998w = lNd998wRJCQt16;
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                        lNd998w = lNd998wRJCQt16;
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp116 = BgOcqi.zDWsfFRp(jqavh2, unit116, (Function2) objSgXstV3);
                    sFMiYaMK94T.rJCQt16(-1746271574);
                    boolean zANB31q116 = sFMiYaMK94T.aNB31q(aAnYcst2);
                    if ((i30 & 14) == 4) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = zANB31q116 | z15;
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (z16) {
                        objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    } else {
                        objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYa2 = sFMiYaMK94T;
                    HTDmd.eLbhX59K(lNd998w, jqavhZDWsfFRp116, 0L, 0L, null, null, null, 0L, null, null, 0L, i28, z12, i27, 0, null, (Function1) objSgXstV4, zTkvew5, sFMiYa2, 0, ((i30 >> 3) & 8176) | ((i30 << 6) & 29360128), 51196);
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                    Function1 function119 = function2;
                    aAnYcst3 = aAnYcst2;
                    jqavh3 = jqavh2;
                    function3 = function119;
                    i31 = i28;
                    z17 = z12;
                    i32 = i27;
                    zTkvew6 = zTkvew5;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i12 & 1) != 0) {
                        if (i34 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i15 != 0) {
                            iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i17 != 0) {
                            z11 = true;
                        }
                        if (i19 != 0) {
                            i20 = Integer.MAX_VALUE;
                        }
                        if ((i13 & 32) != 0) {
                            i26 &= -458753;
                            zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        }
                        if (i22 != 0) {
                            aAnYcst2 = null;
                        } else {
                            aAnYcst2 = aAnYcst;
                        }
                        if (i24 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return HicDZW.ivfTYNl((String) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        zTkvew5 = zTkvew4;
                        i27 = i20;
                        i28 = iEszJ2B0a;
                        z12 = z11;
                        i29 = i26;
                    } else {
                        if (i34 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i15 != 0) {
                            iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i17 != 0) {
                            z11 = true;
                        }
                        if (i19 != 0) {
                            i20 = Integer.MAX_VALUE;
                        }
                        if ((i13 & 32) != 0) {
                            i26 &= -458753;
                            zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        }
                        if (i22 != 0) {
                            aAnYcst2 = null;
                        } else {
                            aAnYcst2 = aAnYcst;
                        }
                        if (i24 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return HicDZW.ivfTYNl((String) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        zTkvew5 = zTkvew4;
                        i27 = i20;
                        i28 = iEszJ2B0a;
                        z12 = z11;
                        i29 = i26;
                    }
                    sFMiYaMK94T.egsKh();
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(915954109, i29, -1, "com.paytm.android.chat.ui.utils.LinkifyText (LinkifyText.kt:33)");
                    }
                    context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                    o4Wup9pT = (O4Wup9pT) sFMiYaMK94T.gA0EO(CuakH3s9.jAM6dcNA());
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    fjjWA4N = (FjjWA4N) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    List listOZ7qYn117 = oZ7qYn(text.eszJ2B0a().qLLw0g(), text.aXYSYCVY());
                    sFMiYaMK94T.rJCQt16(-236374275);
                    i30 = i29;
                    mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                    mY3jR.zPJpxWz(text.eszJ2B0a().qLLw0g());
                    sFMiYaMK94T.rJCQt16(-236371677);
                    while (it2.hasNext()) {
                        lNd998w2 = (LNd998w) it2.next();
                        pairRjljd6i = rjljd6i(lNd998w2.zDWsfFRp());
                        zZPJpxWz = zPJpxWz(lNd998w2.zDWsfFRp());
                        zAreEqual = Intrinsics.areEqual(lNd998w2.eLbhX59K(), "text");
                        sFMiYaMK94T.rJCQt16(-236367008);
                        if (pairRjljd6i == null) {
                            EY5bX eY5bX111112 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                            if (pairRjljd6i != null) {
                                iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                            } else {
                                iAXYSYCVY = lNd998w2.aXYSYCVY();
                            }
                            if (pairRjljd6i != null) {
                                iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                            } else {
                                iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                            }
                            mY3jR.zDWsfFRp(eY5bX111112, iAXYSYCVY, iEszJ2B0a2);
                        } else {
                            EY5bX eY5bX111113 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                            if (pairRjljd6i != null) {
                                iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                            } else {
                                iAXYSYCVY = lNd998w2.aXYSYCVY();
                            }
                            if (pairRjljd6i != null) {
                                iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                            } else {
                                iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                            }
                            mY3jR.zDWsfFRp(eY5bX111113, iAXYSYCVY, iEszJ2B0a2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(-236351280);
                        if (zAreEqual == 0) {
                            mY3jR.zDWsfFRp(new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textPrimaryStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65534, (DefaultConstructorMarker) null), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        }
                        sFMiYaMK94T.uYRSwDm();
                        if (pairRjljd6i != null) {
                            mY3jR.aXYSYCVY(PassbookAppUtils.TYPE_URL, lNd998w2.zDWsfFRp(), ((Number) pairRjljd6i.getFirst()).intValue(), ((Number) pairRjljd6i.getSecond()).intValue());
                        } else if (zZPJpxWz) {
                            mY3jR.aXYSYCVY("PHONE", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        } else if (zAreEqual) {
                            mY3jR.aXYSYCVY(lNd998w2.eLbhX59K(), lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        } else {
                            mY3jR.aXYSYCVY("text", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                        }
                    }
                    sFMiYaMK94T.uYRSwDm();
                    lNd998wRJCQt16 = mY3jR.rJCQt16();
                    sFMiYaMK94T.uYRSwDm();
                    Unit unit117 = Unit.INSTANCE;
                    sFMiYaMK94T.rJCQt16(-1224400529);
                    boolean zMTWLV117 = sFMiYaMK94T.mTWLV(lNd998wRJCQt16) | sFMiYaMK94T.aNB31q(o4Wup9pT) | sFMiYaMK94T.aNB31q(context);
                    if ((i30 & 29360128) == 8388608) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    z14 = zMTWLV117 | z13;
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (z14) {
                        objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                        lNd998w = lNd998wRJCQt16;
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                        lNd998w = lNd998wRJCQt16;
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp117 = BgOcqi.zDWsfFRp(jqavh2, unit117, (Function2) objSgXstV3);
                    sFMiYaMK94T.rJCQt16(-1746271574);
                    boolean zANB31q117 = sFMiYaMK94T.aNB31q(aAnYcst2);
                    if ((i30 & 14) == 4) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = zANB31q117 | z15;
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (z16) {
                        objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    } else {
                        objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYa2 = sFMiYaMK94T;
                    HTDmd.eLbhX59K(lNd998w, jqavhZDWsfFRp117, 0L, 0L, null, null, null, 0L, null, null, 0L, i28, z12, i27, 0, null, (Function1) objSgXstV4, zTkvew5, sFMiYa2, 0, ((i30 >> 3) & 8176) | ((i30 << 6) & 29360128), 51196);
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                    Function1 function1110 = function2;
                    aAnYcst3 = aAnYcst2;
                    jqavh3 = jqavh2;
                    function3 = function1110;
                    i31 = i28;
                    z17 = z12;
                    i32 = i27;
                    zTkvew6 = zTkvew5;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.utils.W7Cnq5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return HicDZW.dUI84(text, jqavh3, i31, z17, i32, zTkvew6, aAnYcst3, function3, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i14 |= 24576;
            i20 = i11;
            if ((i12 & 196608) == 0) {
                zTkvew4 = zTkvew3;
                if ((i13 & 32) == 0) {
                    i33 = 65536;
                } else {
                    i33 = 65536;
                }
                i14 |= i33;
            } else {
                zTkvew4 = zTkvew3;
            }
            i22 = i13 & 64;
            if (i22 != 0) {
                i14 |= 1572864;
            } else if ((i12 & 1572864) == 0) {
                if (sFMiYaMK94T.aNB31q(aAnYcst)) {
                    i23 = 1048576;
                } else {
                    i23 = 524288;
                }
                i14 |= i23;
            }
            i24 = i13 & 128;
            if (i24 != 0) {
                i14 |= 12582912;
            } else if ((i12 & 12582912) == 0) {
                if (sFMiYaMK94T.aNB31q(function1)) {
                    i25 = 8388608;
                } else {
                    i25 = 4194304;
                }
                i14 |= i25;
            }
            i26 = i14;
            if ((i14 & 4793491) == 4793490) {
                sFMiYaMK94T.fIz14cTt();
                if ((i12 & 1) != 0) {
                    if (i34 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i15 != 0) {
                        iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                    }
                    if (i17 != 0) {
                        z11 = true;
                    }
                    if (i19 != 0) {
                        i20 = Integer.MAX_VALUE;
                    }
                    if ((i13 & 32) != 0) {
                        i26 &= -458753;
                        zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                    }
                    if (i22 != 0) {
                        aAnYcst2 = null;
                    } else {
                        aAnYcst2 = aAnYcst;
                    }
                    if (i24 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.ivfTYNl((String) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function2 = (Function1) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function2 = function1;
                    }
                    zTkvew5 = zTkvew4;
                    i27 = i20;
                    i28 = iEszJ2B0a;
                    z12 = z11;
                    i29 = i26;
                } else {
                    if (i34 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i15 != 0) {
                        iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                    }
                    if (i17 != 0) {
                        z11 = true;
                    }
                    if (i19 != 0) {
                        i20 = Integer.MAX_VALUE;
                    }
                    if ((i13 & 32) != 0) {
                        i26 &= -458753;
                        zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                    }
                    if (i22 != 0) {
                        aAnYcst2 = null;
                    } else {
                        aAnYcst2 = aAnYcst;
                    }
                    if (i24 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.ivfTYNl((String) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function2 = (Function1) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function2 = function1;
                    }
                    zTkvew5 = zTkvew4;
                    i27 = i20;
                    i28 = iEszJ2B0a;
                    z12 = z11;
                    i29 = i26;
                }
                sFMiYaMK94T.egsKh();
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(915954109, i29, -1, "com.paytm.android.chat.ui.utils.LinkifyText (LinkifyText.kt:33)");
                }
                context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                o4Wup9pT = (O4Wup9pT) sFMiYaMK94T.gA0EO(CuakH3s9.jAM6dcNA());
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                fjjWA4N = (FjjWA4N) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                List listOZ7qYn118 = oZ7qYn(text.eszJ2B0a().qLLw0g(), text.aXYSYCVY());
                sFMiYaMK94T.rJCQt16(-236374275);
                i30 = i29;
                mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                mY3jR.zPJpxWz(text.eszJ2B0a().qLLw0g());
                sFMiYaMK94T.rJCQt16(-236371677);
                while (it2.hasNext()) {
                    lNd998w2 = (LNd998w) it2.next();
                    pairRjljd6i = rjljd6i(lNd998w2.zDWsfFRp());
                    zZPJpxWz = zPJpxWz(lNd998w2.zDWsfFRp());
                    zAreEqual = Intrinsics.areEqual(lNd998w2.eLbhX59K(), "text");
                    sFMiYaMK94T.rJCQt16(-236367008);
                    if (pairRjljd6i == null) {
                        EY5bX eY5bX111114 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                        if (pairRjljd6i != null) {
                            iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                        } else {
                            iAXYSYCVY = lNd998w2.aXYSYCVY();
                        }
                        if (pairRjljd6i != null) {
                            iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                        } else {
                            iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                        }
                        mY3jR.zDWsfFRp(eY5bX111114, iAXYSYCVY, iEszJ2B0a2);
                    } else {
                        EY5bX eY5bX111115 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                        if (pairRjljd6i != null) {
                            iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                        } else {
                            iAXYSYCVY = lNd998w2.aXYSYCVY();
                        }
                        if (pairRjljd6i != null) {
                            iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                        } else {
                            iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                        }
                        mY3jR.zDWsfFRp(eY5bX111115, iAXYSYCVY, iEszJ2B0a2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-236351280);
                    if (zAreEqual == 0) {
                        mY3jR.zDWsfFRp(new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textPrimaryStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65534, (DefaultConstructorMarker) null), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                    }
                    sFMiYaMK94T.uYRSwDm();
                    if (pairRjljd6i != null) {
                        mY3jR.aXYSYCVY(PassbookAppUtils.TYPE_URL, lNd998w2.zDWsfFRp(), ((Number) pairRjljd6i.getFirst()).intValue(), ((Number) pairRjljd6i.getSecond()).intValue());
                    } else if (zZPJpxWz) {
                        mY3jR.aXYSYCVY("PHONE", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                    } else if (zAreEqual) {
                        mY3jR.aXYSYCVY(lNd998w2.eLbhX59K(), lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                    } else {
                        mY3jR.aXYSYCVY("text", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                    }
                }
                sFMiYaMK94T.uYRSwDm();
                lNd998wRJCQt16 = mY3jR.rJCQt16();
                sFMiYaMK94T.uYRSwDm();
                Unit unit118 = Unit.INSTANCE;
                sFMiYaMK94T.rJCQt16(-1224400529);
                boolean zMTWLV118 = sFMiYaMK94T.mTWLV(lNd998wRJCQt16) | sFMiYaMK94T.aNB31q(o4Wup9pT) | sFMiYaMK94T.aNB31q(context);
                if ((i30 & 29360128) == 8388608) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                z14 = zMTWLV118 | z13;
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (z14) {
                    objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                    lNd998w = lNd998wRJCQt16;
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                    lNd998w = lNd998wRJCQt16;
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp118 = BgOcqi.zDWsfFRp(jqavh2, unit118, (Function2) objSgXstV3);
                sFMiYaMK94T.rJCQt16(-1746271574);
                boolean zANB31q118 = sFMiYaMK94T.aNB31q(aAnYcst2);
                if ((i30 & 14) == 4) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                z16 = zANB31q118 | z15;
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (z16) {
                    objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                } else {
                    objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYa2 = sFMiYaMK94T;
                HTDmd.eLbhX59K(lNd998w, jqavhZDWsfFRp118, 0L, 0L, null, null, null, 0L, null, null, 0L, i28, z12, i27, 0, null, (Function1) objSgXstV4, zTkvew5, sFMiYa2, 0, ((i30 >> 3) & 8176) | ((i30 << 6) & 29360128), 51196);
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
                Function1 function1111 = function2;
                aAnYcst3 = aAnYcst2;
                jqavh3 = jqavh2;
                function3 = function1111;
                i31 = i28;
                z17 = z12;
                i32 = i27;
                zTkvew6 = zTkvew5;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i12 & 1) != 0) {
                    if (i34 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i15 != 0) {
                        iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                    }
                    if (i17 != 0) {
                        z11 = true;
                    }
                    if (i19 != 0) {
                        i20 = Integer.MAX_VALUE;
                    }
                    if ((i13 & 32) != 0) {
                        i26 &= -458753;
                        zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                    }
                    if (i22 != 0) {
                        aAnYcst2 = null;
                    } else {
                        aAnYcst2 = aAnYcst;
                    }
                    if (i24 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.ivfTYNl((String) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function2 = (Function1) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function2 = function1;
                    }
                    zTkvew5 = zTkvew4;
                    i27 = i20;
                    i28 = iEszJ2B0a;
                    z12 = z11;
                    i29 = i26;
                } else {
                    if (i34 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i15 != 0) {
                        iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                    }
                    if (i17 != 0) {
                        z11 = true;
                    }
                    if (i19 != 0) {
                        i20 = Integer.MAX_VALUE;
                    }
                    if ((i13 & 32) != 0) {
                        i26 &= -458753;
                        zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                    }
                    if (i22 != 0) {
                        aAnYcst2 = null;
                    } else {
                        aAnYcst2 = aAnYcst;
                    }
                    if (i24 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.ivfTYNl((String) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function2 = (Function1) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function2 = function1;
                    }
                    zTkvew5 = zTkvew4;
                    i27 = i20;
                    i28 = iEszJ2B0a;
                    z12 = z11;
                    i29 = i26;
                }
                sFMiYaMK94T.egsKh();
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(915954109, i29, -1, "com.paytm.android.chat.ui.utils.LinkifyText (LinkifyText.kt:33)");
                }
                context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                o4Wup9pT = (O4Wup9pT) sFMiYaMK94T.gA0EO(CuakH3s9.jAM6dcNA());
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                fjjWA4N = (FjjWA4N) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                List listOZ7qYn119 = oZ7qYn(text.eszJ2B0a().qLLw0g(), text.aXYSYCVY());
                sFMiYaMK94T.rJCQt16(-236374275);
                i30 = i29;
                mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                mY3jR.zPJpxWz(text.eszJ2B0a().qLLw0g());
                sFMiYaMK94T.rJCQt16(-236371677);
                while (it2.hasNext()) {
                    lNd998w2 = (LNd998w) it2.next();
                    pairRjljd6i = rjljd6i(lNd998w2.zDWsfFRp());
                    zZPJpxWz = zPJpxWz(lNd998w2.zDWsfFRp());
                    zAreEqual = Intrinsics.areEqual(lNd998w2.eLbhX59K(), "text");
                    sFMiYaMK94T.rJCQt16(-236367008);
                    if (pairRjljd6i == null) {
                        EY5bX eY5bX111116 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                        if (pairRjljd6i != null) {
                            iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                        } else {
                            iAXYSYCVY = lNd998w2.aXYSYCVY();
                        }
                        if (pairRjljd6i != null) {
                            iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                        } else {
                            iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                        }
                        mY3jR.zDWsfFRp(eY5bX111116, iAXYSYCVY, iEszJ2B0a2);
                    } else {
                        EY5bX eY5bX111117 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                        if (pairRjljd6i != null) {
                            iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                        } else {
                            iAXYSYCVY = lNd998w2.aXYSYCVY();
                        }
                        if (pairRjljd6i != null) {
                            iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                        } else {
                            iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                        }
                        mY3jR.zDWsfFRp(eY5bX111117, iAXYSYCVY, iEszJ2B0a2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-236351280);
                    if (zAreEqual == 0) {
                        mY3jR.zDWsfFRp(new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textPrimaryStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65534, (DefaultConstructorMarker) null), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                    }
                    sFMiYaMK94T.uYRSwDm();
                    if (pairRjljd6i != null) {
                        mY3jR.aXYSYCVY(PassbookAppUtils.TYPE_URL, lNd998w2.zDWsfFRp(), ((Number) pairRjljd6i.getFirst()).intValue(), ((Number) pairRjljd6i.getSecond()).intValue());
                    } else if (zZPJpxWz) {
                        mY3jR.aXYSYCVY("PHONE", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                    } else if (zAreEqual) {
                        mY3jR.aXYSYCVY(lNd998w2.eLbhX59K(), lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                    } else {
                        mY3jR.aXYSYCVY("text", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                    }
                }
                sFMiYaMK94T.uYRSwDm();
                lNd998wRJCQt16 = mY3jR.rJCQt16();
                sFMiYaMK94T.uYRSwDm();
                Unit unit119 = Unit.INSTANCE;
                sFMiYaMK94T.rJCQt16(-1224400529);
                boolean zMTWLV119 = sFMiYaMK94T.mTWLV(lNd998wRJCQt16) | sFMiYaMK94T.aNB31q(o4Wup9pT) | sFMiYaMK94T.aNB31q(context);
                if ((i30 & 29360128) == 8388608) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                z14 = zMTWLV119 | z13;
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (z14) {
                    objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                    lNd998w = lNd998wRJCQt16;
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                    lNd998w = lNd998wRJCQt16;
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp119 = BgOcqi.zDWsfFRp(jqavh2, unit119, (Function2) objSgXstV3);
                sFMiYaMK94T.rJCQt16(-1746271574);
                boolean zANB31q119 = sFMiYaMK94T.aNB31q(aAnYcst2);
                if ((i30 & 14) == 4) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                z16 = zANB31q119 | z15;
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (z16) {
                    objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                } else {
                    objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYa2 = sFMiYaMK94T;
                HTDmd.eLbhX59K(lNd998w, jqavhZDWsfFRp119, 0L, 0L, null, null, null, 0L, null, null, 0L, i28, z12, i27, 0, null, (Function1) objSgXstV4, zTkvew5, sFMiYa2, 0, ((i30 >> 3) & 8176) | ((i30 << 6) & 29360128), 51196);
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
                Function1 function1112 = function2;
                aAnYcst3 = aAnYcst2;
                jqavh3 = jqavh2;
                function3 = function1112;
                i31 = i28;
                z17 = z12;
                i32 = i27;
                zTkvew6 = zTkvew5;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.utils.W7Cnq5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return HicDZW.dUI84(text, jqavh3, i31, z17, i32, zTkvew6, aAnYcst3, function3, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i14 |= 3072;
        z11 = z10;
        i19 = i13 & 16;
        if (i19 != 0) {
            if ((i12 & 24576) == 0) {
                i20 = i11;
                if (sFMiYaMK94T.n84TFkA9(i20)) {
                    i21 = SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i21 = 8192;
                }
                i14 |= i21;
            }
            if ((i12 & 196608) == 0) {
                zTkvew4 = zTkvew3;
                if ((i13 & 32) == 0) {
                    i33 = 65536;
                } else {
                    i33 = 65536;
                }
                i14 |= i33;
            } else {
                zTkvew4 = zTkvew3;
            }
            i22 = i13 & 64;
            if (i22 != 0) {
                i14 |= 1572864;
            } else if ((i12 & 1572864) == 0) {
                if (sFMiYaMK94T.aNB31q(aAnYcst)) {
                    i23 = 1048576;
                } else {
                    i23 = 524288;
                }
                i14 |= i23;
            }
            i24 = i13 & 128;
            if (i24 != 0) {
                i14 |= 12582912;
            } else if ((i12 & 12582912) == 0) {
                if (sFMiYaMK94T.aNB31q(function1)) {
                    i25 = 8388608;
                } else {
                    i25 = 4194304;
                }
                i14 |= i25;
            }
            i26 = i14;
            if ((i14 & 4793491) == 4793490) {
                sFMiYaMK94T.fIz14cTt();
                if ((i12 & 1) != 0) {
                    if (i34 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i15 != 0) {
                        iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                    }
                    if (i17 != 0) {
                        z11 = true;
                    }
                    if (i19 != 0) {
                        i20 = Integer.MAX_VALUE;
                    }
                    if ((i13 & 32) != 0) {
                        i26 &= -458753;
                        zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                    }
                    if (i22 != 0) {
                        aAnYcst2 = null;
                    } else {
                        aAnYcst2 = aAnYcst;
                    }
                    if (i24 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.ivfTYNl((String) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function2 = (Function1) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function2 = function1;
                    }
                    zTkvew5 = zTkvew4;
                    i27 = i20;
                    i28 = iEszJ2B0a;
                    z12 = z11;
                    i29 = i26;
                } else {
                    if (i34 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i15 != 0) {
                        iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                    }
                    if (i17 != 0) {
                        z11 = true;
                    }
                    if (i19 != 0) {
                        i20 = Integer.MAX_VALUE;
                    }
                    if ((i13 & 32) != 0) {
                        i26 &= -458753;
                        zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                    }
                    if (i22 != 0) {
                        aAnYcst2 = null;
                    } else {
                        aAnYcst2 = aAnYcst;
                    }
                    if (i24 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.ivfTYNl((String) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function2 = (Function1) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function2 = function1;
                    }
                    zTkvew5 = zTkvew4;
                    i27 = i20;
                    i28 = iEszJ2B0a;
                    z12 = z11;
                    i29 = i26;
                }
                sFMiYaMK94T.egsKh();
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(915954109, i29, -1, "com.paytm.android.chat.ui.utils.LinkifyText (LinkifyText.kt:33)");
                }
                context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                o4Wup9pT = (O4Wup9pT) sFMiYaMK94T.gA0EO(CuakH3s9.jAM6dcNA());
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                fjjWA4N = (FjjWA4N) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                List listOZ7qYn1110 = oZ7qYn(text.eszJ2B0a().qLLw0g(), text.aXYSYCVY());
                sFMiYaMK94T.rJCQt16(-236374275);
                i30 = i29;
                mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                mY3jR.zPJpxWz(text.eszJ2B0a().qLLw0g());
                sFMiYaMK94T.rJCQt16(-236371677);
                while (it2.hasNext()) {
                    lNd998w2 = (LNd998w) it2.next();
                    pairRjljd6i = rjljd6i(lNd998w2.zDWsfFRp());
                    zZPJpxWz = zPJpxWz(lNd998w2.zDWsfFRp());
                    zAreEqual = Intrinsics.areEqual(lNd998w2.eLbhX59K(), "text");
                    sFMiYaMK94T.rJCQt16(-236367008);
                    if (pairRjljd6i == null) {
                        EY5bX eY5bX111118 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                        if (pairRjljd6i != null) {
                            iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                        } else {
                            iAXYSYCVY = lNd998w2.aXYSYCVY();
                        }
                        if (pairRjljd6i != null) {
                            iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                        } else {
                            iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                        }
                        mY3jR.zDWsfFRp(eY5bX111118, iAXYSYCVY, iEszJ2B0a2);
                    } else {
                        EY5bX eY5bX111119 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                        if (pairRjljd6i != null) {
                            iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                        } else {
                            iAXYSYCVY = lNd998w2.aXYSYCVY();
                        }
                        if (pairRjljd6i != null) {
                            iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                        } else {
                            iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                        }
                        mY3jR.zDWsfFRp(eY5bX111119, iAXYSYCVY, iEszJ2B0a2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-236351280);
                    if (zAreEqual == 0) {
                        mY3jR.zDWsfFRp(new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textPrimaryStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65534, (DefaultConstructorMarker) null), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                    }
                    sFMiYaMK94T.uYRSwDm();
                    if (pairRjljd6i != null) {
                        mY3jR.aXYSYCVY(PassbookAppUtils.TYPE_URL, lNd998w2.zDWsfFRp(), ((Number) pairRjljd6i.getFirst()).intValue(), ((Number) pairRjljd6i.getSecond()).intValue());
                    } else if (zZPJpxWz) {
                        mY3jR.aXYSYCVY("PHONE", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                    } else if (zAreEqual) {
                        mY3jR.aXYSYCVY(lNd998w2.eLbhX59K(), lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                    } else {
                        mY3jR.aXYSYCVY("text", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                    }
                }
                sFMiYaMK94T.uYRSwDm();
                lNd998wRJCQt16 = mY3jR.rJCQt16();
                sFMiYaMK94T.uYRSwDm();
                Unit unit1110 = Unit.INSTANCE;
                sFMiYaMK94T.rJCQt16(-1224400529);
                boolean zMTWLV1110 = sFMiYaMK94T.mTWLV(lNd998wRJCQt16) | sFMiYaMK94T.aNB31q(o4Wup9pT) | sFMiYaMK94T.aNB31q(context);
                if ((i30 & 29360128) == 8388608) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                z14 = zMTWLV1110 | z13;
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (z14) {
                    objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                    lNd998w = lNd998wRJCQt16;
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                    lNd998w = lNd998wRJCQt16;
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp1110 = BgOcqi.zDWsfFRp(jqavh2, unit1110, (Function2) objSgXstV3);
                sFMiYaMK94T.rJCQt16(-1746271574);
                boolean zANB31q1110 = sFMiYaMK94T.aNB31q(aAnYcst2);
                if ((i30 & 14) == 4) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                z16 = zANB31q1110 | z15;
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (z16) {
                    objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                } else {
                    objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYa2 = sFMiYaMK94T;
                HTDmd.eLbhX59K(lNd998w, jqavhZDWsfFRp1110, 0L, 0L, null, null, null, 0L, null, null, 0L, i28, z12, i27, 0, null, (Function1) objSgXstV4, zTkvew5, sFMiYa2, 0, ((i30 >> 3) & 8176) | ((i30 << 6) & 29360128), 51196);
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
                Function1 function1113 = function2;
                aAnYcst3 = aAnYcst2;
                jqavh3 = jqavh2;
                function3 = function1113;
                i31 = i28;
                z17 = z12;
                i32 = i27;
                zTkvew6 = zTkvew5;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i12 & 1) != 0) {
                    if (i34 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i15 != 0) {
                        iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                    }
                    if (i17 != 0) {
                        z11 = true;
                    }
                    if (i19 != 0) {
                        i20 = Integer.MAX_VALUE;
                    }
                    if ((i13 & 32) != 0) {
                        i26 &= -458753;
                        zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                    }
                    if (i22 != 0) {
                        aAnYcst2 = null;
                    } else {
                        aAnYcst2 = aAnYcst;
                    }
                    if (i24 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.ivfTYNl((String) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function2 = (Function1) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function2 = function1;
                    }
                    zTkvew5 = zTkvew4;
                    i27 = i20;
                    i28 = iEszJ2B0a;
                    z12 = z11;
                    i29 = i26;
                } else {
                    if (i34 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i15 != 0) {
                        iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                    }
                    if (i17 != 0) {
                        z11 = true;
                    }
                    if (i19 != 0) {
                        i20 = Integer.MAX_VALUE;
                    }
                    if ((i13 & 32) != 0) {
                        i26 &= -458753;
                        zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                    }
                    if (i22 != 0) {
                        aAnYcst2 = null;
                    } else {
                        aAnYcst2 = aAnYcst;
                    }
                    if (i24 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.ivfTYNl((String) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function2 = (Function1) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function2 = function1;
                    }
                    zTkvew5 = zTkvew4;
                    i27 = i20;
                    i28 = iEszJ2B0a;
                    z12 = z11;
                    i29 = i26;
                }
                sFMiYaMK94T.egsKh();
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(915954109, i29, -1, "com.paytm.android.chat.ui.utils.LinkifyText (LinkifyText.kt:33)");
                }
                context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                o4Wup9pT = (O4Wup9pT) sFMiYaMK94T.gA0EO(CuakH3s9.jAM6dcNA());
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                fjjWA4N = (FjjWA4N) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                List listOZ7qYn1111 = oZ7qYn(text.eszJ2B0a().qLLw0g(), text.aXYSYCVY());
                sFMiYaMK94T.rJCQt16(-236374275);
                i30 = i29;
                mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                mY3jR.zPJpxWz(text.eszJ2B0a().qLLw0g());
                sFMiYaMK94T.rJCQt16(-236371677);
                while (it2.hasNext()) {
                    lNd998w2 = (LNd998w) it2.next();
                    pairRjljd6i = rjljd6i(lNd998w2.zDWsfFRp());
                    zZPJpxWz = zPJpxWz(lNd998w2.zDWsfFRp());
                    zAreEqual = Intrinsics.areEqual(lNd998w2.eLbhX59K(), "text");
                    sFMiYaMK94T.rJCQt16(-236367008);
                    if (pairRjljd6i == null) {
                        EY5bX eY5bX1111110 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                        if (pairRjljd6i != null) {
                            iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                        } else {
                            iAXYSYCVY = lNd998w2.aXYSYCVY();
                        }
                        if (pairRjljd6i != null) {
                            iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                        } else {
                            iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                        }
                        mY3jR.zDWsfFRp(eY5bX1111110, iAXYSYCVY, iEszJ2B0a2);
                    } else {
                        EY5bX eY5bX1111111 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                        if (pairRjljd6i != null) {
                            iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                        } else {
                            iAXYSYCVY = lNd998w2.aXYSYCVY();
                        }
                        if (pairRjljd6i != null) {
                            iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                        } else {
                            iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                        }
                        mY3jR.zDWsfFRp(eY5bX1111111, iAXYSYCVY, iEszJ2B0a2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-236351280);
                    if (zAreEqual == 0) {
                        mY3jR.zDWsfFRp(new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textPrimaryStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65534, (DefaultConstructorMarker) null), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                    }
                    sFMiYaMK94T.uYRSwDm();
                    if (pairRjljd6i != null) {
                        mY3jR.aXYSYCVY(PassbookAppUtils.TYPE_URL, lNd998w2.zDWsfFRp(), ((Number) pairRjljd6i.getFirst()).intValue(), ((Number) pairRjljd6i.getSecond()).intValue());
                    } else if (zZPJpxWz) {
                        mY3jR.aXYSYCVY("PHONE", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                    } else if (zAreEqual) {
                        mY3jR.aXYSYCVY(lNd998w2.eLbhX59K(), lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                    } else {
                        mY3jR.aXYSYCVY("text", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                    }
                }
                sFMiYaMK94T.uYRSwDm();
                lNd998wRJCQt16 = mY3jR.rJCQt16();
                sFMiYaMK94T.uYRSwDm();
                Unit unit1111 = Unit.INSTANCE;
                sFMiYaMK94T.rJCQt16(-1224400529);
                boolean zMTWLV1111 = sFMiYaMK94T.mTWLV(lNd998wRJCQt16) | sFMiYaMK94T.aNB31q(o4Wup9pT) | sFMiYaMK94T.aNB31q(context);
                if ((i30 & 29360128) == 8388608) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                z14 = zMTWLV1111 | z13;
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (z14) {
                    objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                    lNd998w = lNd998wRJCQt16;
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                    lNd998w = lNd998wRJCQt16;
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp1111 = BgOcqi.zDWsfFRp(jqavh2, unit1111, (Function2) objSgXstV3);
                sFMiYaMK94T.rJCQt16(-1746271574);
                boolean zANB31q1111 = sFMiYaMK94T.aNB31q(aAnYcst2);
                if ((i30 & 14) == 4) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                z16 = zANB31q1111 | z15;
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (z16) {
                    objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                } else {
                    objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYa2 = sFMiYaMK94T;
                HTDmd.eLbhX59K(lNd998w, jqavhZDWsfFRp1111, 0L, 0L, null, null, null, 0L, null, null, 0L, i28, z12, i27, 0, null, (Function1) objSgXstV4, zTkvew5, sFMiYa2, 0, ((i30 >> 3) & 8176) | ((i30 << 6) & 29360128), 51196);
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
                Function1 function1114 = function2;
                aAnYcst3 = aAnYcst2;
                jqavh3 = jqavh2;
                function3 = function1114;
                i31 = i28;
                z17 = z12;
                i32 = i27;
                zTkvew6 = zTkvew5;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.utils.W7Cnq5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return HicDZW.dUI84(text, jqavh3, i31, z17, i32, zTkvew6, aAnYcst3, function3, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i14 |= 24576;
        i20 = i11;
        if ((i12 & 196608) == 0) {
            zTkvew4 = zTkvew3;
            if ((i13 & 32) == 0) {
                i33 = 65536;
            } else {
                i33 = 65536;
            }
            i14 |= i33;
        } else {
            zTkvew4 = zTkvew3;
        }
        i22 = i13 & 64;
        if (i22 != 0) {
            i14 |= 1572864;
        } else if ((i12 & 1572864) == 0) {
            if (sFMiYaMK94T.aNB31q(aAnYcst)) {
                i23 = 1048576;
            } else {
                i23 = 524288;
            }
            i14 |= i23;
        }
        i24 = i13 & 128;
        if (i24 != 0) {
            i14 |= 12582912;
        } else if ((i12 & 12582912) == 0) {
            if (sFMiYaMK94T.aNB31q(function1)) {
                i25 = 8388608;
            } else {
                i25 = 4194304;
            }
            i14 |= i25;
        }
        i26 = i14;
        if ((i14 & 4793491) == 4793490) {
            sFMiYaMK94T.fIz14cTt();
            if ((i12 & 1) != 0) {
                if (i34 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i15 != 0) {
                    iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                }
                if (i17 != 0) {
                    z11 = true;
                }
                if (i19 != 0) {
                    i20 = Integer.MAX_VALUE;
                }
                if ((i13 & 32) != 0) {
                    i26 &= -458753;
                    zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                }
                if (i22 != 0) {
                    aAnYcst2 = null;
                } else {
                    aAnYcst2 = aAnYcst;
                }
                if (i24 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.ivfTYNl((String) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    function2 = (Function1) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function2 = function1;
                }
                zTkvew5 = zTkvew4;
                i27 = i20;
                i28 = iEszJ2B0a;
                z12 = z11;
                i29 = i26;
            } else {
                if (i34 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i15 != 0) {
                    iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                }
                if (i17 != 0) {
                    z11 = true;
                }
                if (i19 != 0) {
                    i20 = Integer.MAX_VALUE;
                }
                if ((i13 & 32) != 0) {
                    i26 &= -458753;
                    zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                }
                if (i22 != 0) {
                    aAnYcst2 = null;
                } else {
                    aAnYcst2 = aAnYcst;
                }
                if (i24 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.ivfTYNl((String) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    function2 = (Function1) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function2 = function1;
                }
                zTkvew5 = zTkvew4;
                i27 = i20;
                i28 = iEszJ2B0a;
                z12 = z11;
                i29 = i26;
            }
            sFMiYaMK94T.egsKh();
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(915954109, i29, -1, "com.paytm.android.chat.ui.utils.LinkifyText (LinkifyText.kt:33)");
            }
            context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            o4Wup9pT = (O4Wup9pT) sFMiYaMK94T.gA0EO(CuakH3s9.jAM6dcNA());
            sFMiYaMK94T.rJCQt16(1849434622);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            fjjWA4N = (FjjWA4N) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            List listOZ7qYn1112 = oZ7qYn(text.eszJ2B0a().qLLw0g(), text.aXYSYCVY());
            sFMiYaMK94T.rJCQt16(-236374275);
            i30 = i29;
            mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
            mY3jR.zPJpxWz(text.eszJ2B0a().qLLw0g());
            sFMiYaMK94T.rJCQt16(-236371677);
            while (it2.hasNext()) {
                lNd998w2 = (LNd998w) it2.next();
                pairRjljd6i = rjljd6i(lNd998w2.zDWsfFRp());
                zZPJpxWz = zPJpxWz(lNd998w2.zDWsfFRp());
                zAreEqual = Intrinsics.areEqual(lNd998w2.eLbhX59K(), "text");
                sFMiYaMK94T.rJCQt16(-236367008);
                if (pairRjljd6i == null) {
                    EY5bX eY5bX1111112 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                    if (pairRjljd6i != null) {
                        iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                    } else {
                        iAXYSYCVY = lNd998w2.aXYSYCVY();
                    }
                    if (pairRjljd6i != null) {
                        iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                    } else {
                        iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                    }
                    mY3jR.zDWsfFRp(eY5bX1111112, iAXYSYCVY, iEszJ2B0a2);
                } else {
                    EY5bX eY5bX1111113 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                    if (pairRjljd6i != null) {
                        iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                    } else {
                        iAXYSYCVY = lNd998w2.aXYSYCVY();
                    }
                    if (pairRjljd6i != null) {
                        iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                    } else {
                        iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                    }
                    mY3jR.zDWsfFRp(eY5bX1111113, iAXYSYCVY, iEszJ2B0a2);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-236351280);
                if (zAreEqual == 0) {
                    mY3jR.zDWsfFRp(new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textPrimaryStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65534, (DefaultConstructorMarker) null), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                }
                sFMiYaMK94T.uYRSwDm();
                if (pairRjljd6i != null) {
                    mY3jR.aXYSYCVY(PassbookAppUtils.TYPE_URL, lNd998w2.zDWsfFRp(), ((Number) pairRjljd6i.getFirst()).intValue(), ((Number) pairRjljd6i.getSecond()).intValue());
                } else if (zZPJpxWz) {
                    mY3jR.aXYSYCVY("PHONE", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                } else if (zAreEqual) {
                    mY3jR.aXYSYCVY(lNd998w2.eLbhX59K(), lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                } else {
                    mY3jR.aXYSYCVY("text", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                }
            }
            sFMiYaMK94T.uYRSwDm();
            lNd998wRJCQt16 = mY3jR.rJCQt16();
            sFMiYaMK94T.uYRSwDm();
            Unit unit1112 = Unit.INSTANCE;
            sFMiYaMK94T.rJCQt16(-1224400529);
            boolean zMTWLV1112 = sFMiYaMK94T.mTWLV(lNd998wRJCQt16) | sFMiYaMK94T.aNB31q(o4Wup9pT) | sFMiYaMK94T.aNB31q(context);
            if ((i30 & 29360128) == 8388608) {
                z13 = true;
            } else {
                z13 = false;
            }
            z14 = zMTWLV1112 | z13;
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (z14) {
                objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                lNd998w = lNd998wRJCQt16;
                sFMiYaMK94T.z3luKc(objSgXstV3);
            } else {
                objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                lNd998w = lNd998wRJCQt16;
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp1112 = BgOcqi.zDWsfFRp(jqavh2, unit1112, (Function2) objSgXstV3);
            sFMiYaMK94T.rJCQt16(-1746271574);
            boolean zANB31q1112 = sFMiYaMK94T.aNB31q(aAnYcst2);
            if ((i30 & 14) == 4) {
                z15 = true;
            } else {
                z15 = false;
            }
            z16 = zANB31q1112 | z15;
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (z16) {
                objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            } else {
                objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYa2 = sFMiYaMK94T;
            HTDmd.eLbhX59K(lNd998w, jqavhZDWsfFRp1112, 0L, 0L, null, null, null, 0L, null, null, 0L, i28, z12, i27, 0, null, (Function1) objSgXstV4, zTkvew5, sFMiYa2, 0, ((i30 >> 3) & 8176) | ((i30 << 6) & 29360128), 51196);
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
            Function1 function1115 = function2;
            aAnYcst3 = aAnYcst2;
            jqavh3 = jqavh2;
            function3 = function1115;
            i31 = i28;
            z17 = z12;
            i32 = i27;
            zTkvew6 = zTkvew5;
        } else {
            sFMiYaMK94T.fIz14cTt();
            if ((i12 & 1) != 0) {
                if (i34 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i15 != 0) {
                    iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                }
                if (i17 != 0) {
                    z11 = true;
                }
                if (i19 != 0) {
                    i20 = Integer.MAX_VALUE;
                }
                if ((i13 & 32) != 0) {
                    i26 &= -458753;
                    zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                }
                if (i22 != 0) {
                    aAnYcst2 = null;
                } else {
                    aAnYcst2 = aAnYcst;
                }
                if (i24 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.ivfTYNl((String) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    function2 = (Function1) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function2 = function1;
                }
                zTkvew5 = zTkvew4;
                i27 = i20;
                i28 = iEszJ2B0a;
                z12 = z11;
                i29 = i26;
            } else {
                if (i34 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i15 != 0) {
                    iEszJ2B0a = AXWzg4r.eszJ2B0a.eszJ2B0a();
                }
                if (i17 != 0) {
                    z11 = true;
                }
                if (i19 != 0) {
                    i20 = Integer.MAX_VALUE;
                }
                if ((i13 & 32) != 0) {
                    i26 &= -458753;
                    zTkvew4 = (ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                }
                if (i22 != 0) {
                    aAnYcst2 = null;
                } else {
                    aAnYcst2 = aAnYcst;
                }
                if (i24 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.utils.N1vNRFSd
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.ivfTYNl((String) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    function2 = (Function1) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function2 = function1;
                }
                zTkvew5 = zTkvew4;
                i27 = i20;
                i28 = iEszJ2B0a;
                z12 = z11;
                i29 = i26;
            }
            sFMiYaMK94T.egsKh();
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(915954109, i29, -1, "com.paytm.android.chat.ui.utils.LinkifyText (LinkifyText.kt:33)");
            }
            context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            o4Wup9pT = (O4Wup9pT) sFMiYaMK94T.gA0EO(CuakH3s9.jAM6dcNA());
            sFMiYaMK94T.rJCQt16(1849434622);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            fjjWA4N = (FjjWA4N) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            List listOZ7qYn1113 = oZ7qYn(text.eszJ2B0a().qLLw0g(), text.aXYSYCVY());
            sFMiYaMK94T.rJCQt16(-236374275);
            i30 = i29;
            mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
            mY3jR.zPJpxWz(text.eszJ2B0a().qLLw0g());
            sFMiYaMK94T.rJCQt16(-236371677);
            while (it2.hasNext()) {
                lNd998w2 = (LNd998w) it2.next();
                pairRjljd6i = rjljd6i(lNd998w2.zDWsfFRp());
                zZPJpxWz = zPJpxWz(lNd998w2.zDWsfFRp());
                zAreEqual = Intrinsics.areEqual(lNd998w2.eLbhX59K(), "text");
                sFMiYaMK94T.rJCQt16(-236367008);
                if (pairRjljd6i == null) {
                    EY5bX eY5bX1111114 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                    if (pairRjljd6i != null) {
                        iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                    } else {
                        iAXYSYCVY = lNd998w2.aXYSYCVY();
                    }
                    if (pairRjljd6i != null) {
                        iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                    } else {
                        iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                    }
                    mY3jR.zDWsfFRp(eY5bX1111114, iAXYSYCVY, iEszJ2B0a2);
                } else {
                    EY5bX eY5bX1111115 = new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61438, (DefaultConstructorMarker) null);
                    if (pairRjljd6i != null) {
                        iAXYSYCVY = ((Number) pairRjljd6i.getFirst()).intValue();
                    } else {
                        iAXYSYCVY = lNd998w2.aXYSYCVY();
                    }
                    if (pairRjljd6i != null) {
                        iEszJ2B0a2 = ((Number) pairRjljd6i.getSecond()).intValue();
                    } else {
                        iEszJ2B0a2 = lNd998w2.eszJ2B0a();
                    }
                    mY3jR.zDWsfFRp(eY5bX1111115, iAXYSYCVY, iEszJ2B0a2);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-236351280);
                if (zAreEqual == 0) {
                    mY3jR.zDWsfFRp(new EY5bX(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textPrimaryStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65534, (DefaultConstructorMarker) null), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                }
                sFMiYaMK94T.uYRSwDm();
                if (pairRjljd6i != null) {
                    mY3jR.aXYSYCVY(PassbookAppUtils.TYPE_URL, lNd998w2.zDWsfFRp(), ((Number) pairRjljd6i.getFirst()).intValue(), ((Number) pairRjljd6i.getSecond()).intValue());
                } else if (zZPJpxWz) {
                    mY3jR.aXYSYCVY("PHONE", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                } else if (zAreEqual) {
                    mY3jR.aXYSYCVY(lNd998w2.eLbhX59K(), lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                } else {
                    mY3jR.aXYSYCVY("text", lNd998w2.zDWsfFRp(), lNd998w2.aXYSYCVY(), lNd998w2.eszJ2B0a());
                }
            }
            sFMiYaMK94T.uYRSwDm();
            lNd998wRJCQt16 = mY3jR.rJCQt16();
            sFMiYaMK94T.uYRSwDm();
            Unit unit1113 = Unit.INSTANCE;
            sFMiYaMK94T.rJCQt16(-1224400529);
            boolean zMTWLV1113 = sFMiYaMK94T.mTWLV(lNd998wRJCQt16) | sFMiYaMK94T.aNB31q(o4Wup9pT) | sFMiYaMK94T.aNB31q(context);
            if ((i30 & 29360128) == 8388608) {
                z13 = true;
            } else {
                z13 = false;
            }
            z14 = zMTWLV1113 | z13;
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (z14) {
                objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                lNd998w = lNd998wRJCQt16;
                sFMiYaMK94T.z3luKc(objSgXstV3);
            } else {
                objSgXstV3 = new MY3jR(fjjWA4N, lNd998wRJCQt16, function2, o4Wup9pT, context, null);
                lNd998w = lNd998wRJCQt16;
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp1113 = BgOcqi.zDWsfFRp(jqavh2, unit1113, (Function2) objSgXstV3);
            sFMiYaMK94T.rJCQt16(-1746271574);
            boolean zANB31q1113 = sFMiYaMK94T.aNB31q(aAnYcst2);
            if ((i30 & 14) == 4) {
                z15 = true;
            } else {
                z15 = false;
            }
            z16 = zANB31q1113 | z15;
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (z16) {
                objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            } else {
                objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.utils.XbU7b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HicDZW.osx7Pl0E(fjjWA4N, aAnYcst2, text, (QLaNltKD) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYa2 = sFMiYaMK94T;
            HTDmd.eLbhX59K(lNd998w, jqavhZDWsfFRp1113, 0L, 0L, null, null, null, 0L, null, null, 0L, i28, z12, i27, 0, null, (Function1) objSgXstV4, zTkvew5, sFMiYa2, 0, ((i30 >> 3) & 8176) | ((i30 << 6) & 29360128), 51196);
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
            Function1 function1116 = function2;
            aAnYcst3 = aAnYcst2;
            jqavh3 = jqavh2;
            function3 = function1116;
            i31 = i28;
            z17 = z12;
            i32 = i27;
            zTkvew6 = zTkvew5;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.utils.W7Cnq5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HicDZW.dUI84(text, jqavh3, i31, z17, i32, zTkvew6, aAnYcst3, function3, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final boolean zPJpxWz(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return aXYSYCVY.matcher(text).matches();
    }
}
