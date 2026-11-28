package com.paytm.sprint.sdk.image;

import aa9a0.XbU7b;
import android.content.Context;
import androidx.compose.foundation.O0DWnU;
import androidx.compose.foundation.layout.Bv3FS;
import androidx.compose.foundation.layout.HicDZW;
import androidx.compose.foundation.layout.Lx1jI;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.RkdvoZ;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.GU39Hcg;
import androidx.compose.ui.JQAVH;
import androidx.compose.ui.RFQ3AA8;
import androidx.compose.ui.graphics.painter.LNd998w;
import androidx.compose.ui.layout.UvR31Td;
import androidx.compose.ui.node.W7Cnq5;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import coil3.compose.AXWzg4r;
import coil3.compose.H8UuVVi;
import coil3.compose.N1vNRFSd;
import coil3.compose.O5Z56VT6;
import coil3.compose.XR9Xco;
import com.paytm.sprint.sdk.debug.SprintLogger;
import com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.CWlPQz9u;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JQ\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000b2\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0017¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0012²\u0006\f\u0010\u0011\u001a\u00020\u00108\nX\u008a\u0084\u0002"}, d2 = {"Lcom/paytm/sprint/sdk/image/CoilImageLoader;", "Lcom/paytm/sprint/sdk/image/SprintComposeImageDelegate;", "<init>", "()V", "Landroidx/compose/ui/JQAVH;", "modifier", "Lcom/paytm/sprint/sdk/image/ImageConfig;", "imageConfig", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/Lx1jI;", "", "Lkotlin/ExtensionFunctionType;", "placeholder", "errorPlaceholder", "LoadImage", "(Landroidx/compose/ui/JQAVH;Lcom/paytm/sprint/sdk/image/ImageConfig;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/SFMiYa;I)V", "Lcoil3/compose/N1vNRFSd$RFQ3AA8;", "observedState", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CoilImageLoader implements SprintComposeImageDelegate {
    public static final int $stable = 0;
    public static final CoilImageLoader INSTANCE = new CoilImageLoader();

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.image.CoilImageLoader$LoadImage$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass2 implements Function3<H8UuVVi, SFMiYa, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ Function3<Lx1jI, SFMiYa, Integer, Unit> $errorPlaceholder;
        final /* synthetic */ ImageConfig $imageConfig;
        final /* synthetic */ Function3<Lx1jI, SFMiYa, Integer, Unit> $placeholder;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(ImageConfig imageConfig, Context context, Function3<? super Lx1jI, ? super SFMiYa, ? super Integer, Unit> function3, Function3<? super Lx1jI, ? super SFMiYa, ? super Integer, Unit> function4) {
            this.$imageConfig = imageConfig;
            this.$context = context;
            this.$placeholder = function3;
            this.$errorPlaceholder = function4;
        }

        private static final N1vNRFSd.RFQ3AA8 invoke$lambda$0(QwG7ExJ qwG7ExJ) {
            return (N1vNRFSd.RFQ3AA8) qwG7ExJ.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4(Function3 function3, ImageConfig imageConfig, String str) {
            function3.invoke(imageConfig.getImgUrl(), str, "image load failed");
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(H8UuVVi h8UuVVi, SFMiYa sFMiYa, Integer num) {
            invoke(h8UuVVi, sFMiYa, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(H8UuVVi SubcomposeAsyncImage, SFMiYa sFMiYa, int i10) {
            int i11;
            N1vNRFSd.RFQ3AA8 rfq3aa8Invoke$lambda$0;
            final String str;
            SFMiYa sFMiYa2 = sFMiYa;
            Intrinsics.checkNotNullParameter(SubcomposeAsyncImage, "$this$SubcomposeAsyncImage");
            if ((i10 & 6) == 0) {
                i11 = i10 | (sFMiYa2.mTWLV(SubcomposeAsyncImage) ? 4 : 2);
            } else {
                i11 = i10;
            }
            if ((i11 & 19) == 18 && sFMiYa2.aXYSYCVY()) {
                sFMiYa2.qLLw0g();
                return;
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(596404119, i11, -1, "com.paytm.sprint.sdk.image.CoilImageLoader.LoadImage.<anonymous> (CoilImageLoader.kt:83)");
            }
            CWlPQz9u cWlPQz9uN84TFkA9 = SubcomposeAsyncImage.eLbhX59K().n84TFkA9();
            if (cWlPQz9uN84TFkA9 == null) {
                cWlPQz9uN84TFkA9 = null;
            }
            sFMiYa2.rJCQt16(-606965167);
            if (cWlPQz9uN84TFkA9 != null) {
                rfq3aa8Invoke$lambda$0 = invoke$lambda$0(SvaBAkIt.aXYSYCVY(cWlPQz9uN84TFkA9, null, sFMiYa2, 0, 1));
            } else {
                try {
                    CWlPQz9u cWlPQz9uN84TFkA10 = SubcomposeAsyncImage.eLbhX59K().n84TFkA9();
                    rfq3aa8Invoke$lambda$0 = cWlPQz9uN84TFkA10 instanceof N1vNRFSd.RFQ3AA8 ? (N1vNRFSd.RFQ3AA8) cWlPQz9uN84TFkA10 : null;
                } catch (Exception e10) {
                    SprintLogger sprintLogger = SprintLogger.INSTANCE;
                    SprintLogger.Level level = SprintLogger.Level.ERROR;
                    if (sprintLogger.isEnabled(level)) {
                        sprintLogger.log(level, "CoilImageLoader", "Error accessing state: " + e10.getMessage());
                    }
                }
            }
            sFMiYa2.uYRSwDm();
            if (rfq3aa8Invoke$lambda$0 instanceof N1vNRFSd.RFQ3AA8.C0812RFQ3AA8) {
                sFMiYa2.rJCQt16(-1635355506);
                if (this.$imageConfig.getShouldSkipPlaceholder()) {
                    sFMiYa2.rJCQt16(-1633525359);
                    XR9Xco.ivfTYNl(SubcomposeAsyncImage, null, null, null, null, null, 0.0f, null, false, sFMiYa, i11 & 14, 255);
                    sFMiYa2 = sFMiYa;
                    sFMiYa2.uYRSwDm();
                } else {
                    sFMiYa2.rJCQt16(-1635023248);
                    if (this.$imageConfig.getPlaceholderAssetResId() != null) {
                        sFMiYa2.rJCQt16(-1634948569);
                        LNd998w lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(this.$imageConfig.getPlaceholderAssetResId().intValue(), sFMiYa2, 0);
                        androidx.compose.ui.layout.Lx1jI contentScale = this.$imageConfig.getContentScale();
                        if (contentScale == null) {
                            contentScale = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl();
                        }
                        O0DWnU.eszJ2B0a(lNd998wELbhX59K, null, Wg91SLQ.osx7Pl0E(JQAVH.eszJ2B0a, 0.0f, 1, null), null, contentScale, 0.0f, null, sFMiYa2, 432, 104);
                        sFMiYa2.uYRSwDm();
                    } else if (this.$imageConfig.getPlaceholderUrl() != null) {
                        sFMiYa2.rJCQt16(-1634320571);
                        XbU7b xbU7bEszJ2B0a = new XbU7b.MY3jR(this.$context).eLbhX59K(this.$imageConfig.getPlaceholderUrl()).eszJ2B0a();
                        JQAVH jqavhOsx7Pl0E = Wg91SLQ.osx7Pl0E(JQAVH.eszJ2B0a, 0.0f, 1, null);
                        androidx.compose.ui.layout.Lx1jI contentScale2 = this.$imageConfig.getContentScale();
                        if (contentScale2 == null) {
                            contentScale2 = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl();
                        }
                        O5Z56VT6.eszJ2B0a(xbU7bEszJ2B0a, null, jqavhOsx7Pl0E, null, null, null, contentScale2, 0.0f, null, 0, false, sFMiYa2, 432, 0, 1976);
                        sFMiYa2.uYRSwDm();
                    } else {
                        sFMiYa2.rJCQt16(-1633761982);
                        JQAVH jqavhOsx7Pl0E2 = Wg91SLQ.osx7Pl0E(JQAVH.eszJ2B0a, 0.0f, 1, null);
                        Function3<Lx1jI, SFMiYa, Integer, Unit> function3 = this.$placeholder;
                        UvR31Td uvR31TdOZ7qYn = HicDZW.oZ7qYn(RFQ3AA8.eszJ2B0a.yxejkub(), false);
                        int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                        RkdvoZ rkdvoZZDWsfFRp = sFMiYa2.zDWsfFRp();
                        JQAVH jqavhOsx7Pl0E3 = GU39Hcg.osx7Pl0E(sFMiYa2, jqavhOsx7Pl0E2);
                        W7Cnq5.MY3jR mY3jR = W7Cnq5.dUI84;
                        Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
                        if (sFMiYa2.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYa2.rjljd6i();
                        if (sFMiYa2.eImdmIyv()) {
                            sFMiYa2.rrOpSI(function0EszJ2B0a);
                        } else {
                            sFMiYa2.ivfTYNl();
                        }
                        SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa2);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
                        Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR.osx7Pl0E());
                        function3.invoke(Bv3FS.eszJ2B0a, sFMiYa2, 6);
                        sFMiYa2.dUI84();
                        sFMiYa2.uYRSwDm();
                    }
                    sFMiYa2.uYRSwDm();
                }
                sFMiYa2.uYRSwDm();
            } else if (rfq3aa8Invoke$lambda$0 instanceof N1vNRFSd.RFQ3AA8.AAnYcst) {
                sFMiYa2.rJCQt16(-1633290565);
                N1vNRFSd.RFQ3AA8.AAnYcst aAnYcst = (N1vNRFSd.RFQ3AA8.AAnYcst) rfq3aa8Invoke$lambda$0;
                String message = aAnYcst.eszJ2B0a().eszJ2B0a().getMessage();
                if (message == null) {
                    message = "Unknown error";
                }
                Throwable thEszJ2B0a = aAnYcst.eszJ2B0a().eszJ2B0a();
                SprintLogger sprintLogger2 = SprintLogger.INSTANCE;
                SprintLogger.Level level2 = SprintLogger.Level.WARN;
                if (sprintLogger2.isEnabled(level2)) {
                    sprintLogger2.log(level2, "CoilImageLoader", "State: Error - Type: " + thEszJ2B0a + ", Message: " + message);
                }
                Throwable thEszJ2B0a2 = aAnYcst.eszJ2B0a().eszJ2B0a();
                if (thEszJ2B0a2 != null) {
                    thEszJ2B0a2.printStackTrace();
                }
                if (this.$imageConfig.getErrorAssetResId() != null) {
                    str = "asset";
                } else if (this.$imageConfig.getErrorImageUrl() != null) {
                    str = "url:" + this.$imageConfig.getErrorImageUrl();
                } else {
                    str = null;
                }
                final Function3<String, String, String, Unit> imageFailureSink = DynamicLayoutKt.getImageFailureSink();
                sFMiYa2.rJCQt16(-606848192);
                if (str != null && imageFailureSink != null) {
                    sFMiYa2.rJCQt16(-606845889);
                    boolean zMTWLV = sFMiYa2.mTWLV(imageFailureSink) | sFMiYa2.mTWLV(this.$imageConfig) | sFMiYa2.mTWLV(str);
                    final ImageConfig imageConfig = this.$imageConfig;
                    Object objSgXstV = sFMiYa2.sgXstV();
                    if (zMTWLV || objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function0() { // from class: com.paytm.sprint.sdk.image.MY3jR
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CoilImageLoader.AnonymousClass2.invoke$lambda$5$lambda$4(imageFailureSink, imageConfig, str);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV);
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.rjljd6i((Function0) objSgXstV, sFMiYa2, 0);
                }
                sFMiYa2.uYRSwDm();
                if (this.$imageConfig.getErrorAssetResId() != null) {
                    sFMiYa2.rJCQt16(-1632168303);
                    LNd998w lNd998wELbhX59K2 = yse280u.N1vNRFSd.eLbhX59K(this.$imageConfig.getErrorAssetResId().intValue(), sFMiYa2, 0);
                    androidx.compose.ui.layout.Lx1jI contentScale3 = this.$imageConfig.getContentScale();
                    if (contentScale3 == null) {
                        contentScale3 = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl();
                    }
                    O0DWnU.eszJ2B0a(lNd998wELbhX59K2, null, Wg91SLQ.osx7Pl0E(JQAVH.eszJ2B0a, 0.0f, 1, null), null, contentScale3, 0.0f, null, sFMiYa2, 432, 104);
                    sFMiYa2.uYRSwDm();
                } else if (this.$imageConfig.getErrorImageUrl() != null) {
                    sFMiYa2.rJCQt16(-1631586774);
                    XbU7b xbU7bEszJ2B0a2 = new XbU7b.MY3jR(this.$context).eLbhX59K(this.$imageConfig.getErrorImageUrl()).eszJ2B0a();
                    JQAVH jqavhOsx7Pl0E4 = Wg91SLQ.osx7Pl0E(JQAVH.eszJ2B0a, 0.0f, 1, null);
                    androidx.compose.ui.layout.Lx1jI contentScale4 = this.$imageConfig.getContentScale();
                    if (contentScale4 == null) {
                        contentScale4 = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl();
                    }
                    O5Z56VT6.eszJ2B0a(xbU7bEszJ2B0a2, null, jqavhOsx7Pl0E4, null, null, null, contentScale4, 0.0f, null, 0, false, sFMiYa2, 432, 0, 1976);
                    sFMiYa2.uYRSwDm();
                } else {
                    sFMiYa2.rJCQt16(-1631068051);
                    JQAVH jqavhOsx7Pl0E5 = Wg91SLQ.osx7Pl0E(JQAVH.eszJ2B0a, 0.0f, 1, null);
                    Function3<Lx1jI, SFMiYa, Integer, Unit> function4 = this.$errorPlaceholder;
                    UvR31Td uvR31TdOZ7qYn2 = HicDZW.oZ7qYn(RFQ3AA8.eszJ2B0a.yxejkub(), false);
                    int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                    RkdvoZ rkdvoZZDWsfFRp2 = sFMiYa2.zDWsfFRp();
                    JQAVH jqavhOsx7Pl0E6 = GU39Hcg.osx7Pl0E(sFMiYa2, jqavhOsx7Pl0E5);
                    W7Cnq5.MY3jR mY3jR2 = W7Cnq5.dUI84;
                    Function0 function0EszJ2B0a2 = mY3jR2.eszJ2B0a();
                    if (sFMiYa2.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYa2.rjljd6i();
                    if (sFMiYa2.eImdmIyv()) {
                        sFMiYa2.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYa2.ivfTYNl();
                    }
                    SFMiYa sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYa2);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn2, mY3jR2.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR2.dUI84());
                    Function2 function2AXYSYCVY2 = mY3jR2.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E6, mY3jR2.osx7Pl0E());
                    function4.invoke(Bv3FS.eszJ2B0a, sFMiYa2, 6);
                    sFMiYa2.dUI84();
                    sFMiYa2.uYRSwDm();
                }
                sFMiYa2.uYRSwDm();
            } else {
                sFMiYa2.rJCQt16(-1630826251);
                XR9Xco.ivfTYNl(SubcomposeAsyncImage, null, null, null, null, null, 0.0f, null, false, sFMiYa, i11 & 14, 255);
                sFMiYa.uYRSwDm();
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }
    }

    private CoilImageLoader() {
    }

    @Override // com.paytm.sprint.sdk.image.SprintComposeImageDelegate
    public void LoadImage(JQAVH modifier, ImageConfig imageConfig, Function3<? super Lx1jI, ? super SFMiYa, ? super Integer, Unit> placeholder, Function3<? super Lx1jI, ? super SFMiYa, ? super Integer, Unit> errorPlaceholder, SFMiYa sFMiYa, int i10) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(imageConfig, "imageConfig");
        Intrinsics.checkNotNullParameter(placeholder, "placeholder");
        Intrinsics.checkNotNullParameter(errorPlaceholder, "errorPlaceholder");
        sFMiYa.rJCQt16(933661656);
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(933661656, i10, -1, "com.paytm.sprint.sdk.image.CoilImageLoader.LoadImage (CoilImageLoader.kt:64)");
        }
        Context context = (Context) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
        SprintLogger sprintLogger = SprintLogger.INSTANCE;
        SprintLogger.Level level = SprintLogger.Level.DEBUG;
        if (sprintLogger.isEnabled(level)) {
            sprintLogger.log(level, "CoilImageLoader", "Loading image: " + imageConfig.getImgUrl());
        }
        XbU7b xbU7bEszJ2B0a = aa9a0.W7Cnq5.eszJ2B0a(new XbU7b.MY3jR(context).eLbhX59K(imageConfig.getImgUrl()), true).eszJ2B0a();
        String contentDescription = imageConfig.getContentDescription();
        androidx.compose.ui.layout.Lx1jI contentScale = imageConfig.getContentScale();
        if (contentScale == null) {
            contentScale = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl();
        }
        AXWzg4r.eszJ2B0a(xbU7bEszJ2B0a, contentDescription, modifier, null, null, null, contentScale, 0.0f, imageConfig.getColorFilter(), 0, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(596404119, true, new AnonymousClass2(imageConfig, context, placeholder, errorPlaceholder), sFMiYa, 54), sFMiYa, (i10 << 6) & 896, 48, 1720);
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
    }
}
