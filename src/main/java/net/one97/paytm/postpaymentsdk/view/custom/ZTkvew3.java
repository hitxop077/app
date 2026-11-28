package net.one97.paytm.postpaymentsdk.view.custom;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.airbnb.lottie.LottieAnimationView;
import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.postpaymentsdk.model.CTA;
import net.one97.paytm.postpaymentsdk.model.ConvenienceFeeDetails;
import net.one97.paytm.postpaymentsdk.model.InternationalTxnDetails;
import net.one97.paytm.postpaymentsdk.model.PairDetails;
import net.one97.paytm.postpaymentsdk.model.Timeline;
import net.one97.paytm.postpaymentsdk.model.TxnMeta;
import net.one97.paytm.postpaymentsdk.model.TxnReferenceInfo;
import net.one97.paytm.postpaymentsdk.model.p002enum.TimeLineNodeStatus;
import p184g0.JD.AKXHYEfN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ZTkvew3 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function1 {
        public final /* synthetic */ float gmzPK;
        public final /* synthetic */ androidx.constraintlayout.compose.XbU7b njNibPNp;
        public final /* synthetic */ float vo5p9AUA;

        public AAnYcst(androidx.constraintlayout.compose.XbU7b xbU7b, float f10, float f11) {
            this.njNibPNp = xbU7b;
            this.vo5p9AUA = f10;
            this.gmzPK = f11;
        }

        public final void eszJ2B0a(androidx.constraintlayout.compose.N1vNRFSd constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            androidx.constraintlayout.compose.JmXmcSi.MY3jR.eszJ2B0a(constrainAs.rjljd6i(), this.njNibPNp.eszJ2B0a(), this.vo5p9AUA, 0.0f, 4, null);
            androidx.constraintlayout.compose.RkdvoZ.MY3jR.eszJ2B0a(constrainAs.oZ7qYn(), this.njNibPNp.zDWsfFRp(), 0.0f, 0.0f, 6, null);
            androidx.constraintlayout.compose.JmXmcSi.MY3jR.eszJ2B0a(constrainAs.zDWsfFRp(), constrainAs.dUI84().eszJ2B0a(), this.gmzPK, 0.0f, 4, null);
            androidx.constraintlayout.compose.O5Z56VT6.AAnYcst aAnYcst = androidx.constraintlayout.compose.O5Z56VT6.eszJ2B0a;
            constrainAs.mTWLV(aAnYcst.eLbhX59K());
            constrainAs.uYRSwDm(aAnYcst.zDWsfFRp());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((androidx.constraintlayout.compose.N1vNRFSd) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS implements Function1 {
        public static final Bv3FS njNibPNp = new Bv3FS();

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final LottieAnimationView invoke(Context ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            LottieAnimationView lottieAnimationView = new LottieAnimationView(ctx);
            net.one97.paytm.common.widgets.MY3jR.eszJ2B0a(lottieAnimationView);
            return lottieAnimationView;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements Function1 {
        public static final GU39Hcg njNibPNp = new GU39Hcg();

        public final void eszJ2B0a(androidx.constraintlayout.compose.N1vNRFSd constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            androidx.constraintlayout.compose.JmXmcSi.MY3jR.eszJ2B0a(constrainAs.rjljd6i(), constrainAs.dUI84().ivfTYNl(), 0.0f, 0.0f, 6, null);
            androidx.constraintlayout.compose.RkdvoZ.MY3jR.eszJ2B0a(constrainAs.oZ7qYn(), constrainAs.dUI84().zDWsfFRp(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((androidx.constraintlayout.compose.N1vNRFSd) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Gyx10a extends Lambda implements Function4 {
        final /* synthetic */ Zk.LNd998w $balance$inlined;
        final /* synthetic */ net.one97.paytm.postpaymentsdk.util.AAnYcst $communicator$inlined;
        final /* synthetic */ List $items;
        final /* synthetic */ int $size$inlined;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Gyx10a(List list, Zk.LNd998w lNd998w, int i10, net.one97.paytm.postpaymentsdk.util.AAnYcst aAnYcst) {
            super(4);
            this.$items = list;
            this.$balance$inlined = lNd998w;
            this.$size$inlined = i10;
            this.$communicator$inlined = aAnYcst;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            invoke((androidx.compose.foundation.lazy.RFQ3AA8) obj, ((Number) obj2).intValue(), (androidx.compose.runtime.SFMiYa) obj3, ((Number) obj4).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.foundation.lazy.RFQ3AA8 rfq3aa8, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
            int i12;
            if ((i11 & 6) == 0) {
                i12 = (sFMiYa.mTWLV(rfq3aa8) ? 4 : 2) | i11;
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
                androidx.compose.runtime.Gyx10a.rrOpSI(-1091073711, i12, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:188)");
            }
            int i13 = i12 & 126;
            Timeline timeline = (Timeline) this.$items.get(i10);
            sFMiYa.rJCQt16(1493001368);
            ZTkvew3.jAM6dcNA(timeline, this.$balance$inlined, i10 == this.$size$inlined, this.$communicator$inlined, i10, sFMiYa, (i13 << 9) & 57344);
            sFMiYa.uYRSwDm();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW implements Function1 {
        public final /* synthetic */ androidx.constraintlayout.compose.XbU7b njNibPNp;
        public final /* synthetic */ float vo5p9AUA;

        public HicDZW(androidx.constraintlayout.compose.XbU7b xbU7b, float f10) {
            this.njNibPNp = xbU7b;
            this.vo5p9AUA = f10;
        }

        public final void eszJ2B0a(androidx.constraintlayout.compose.N1vNRFSd constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            androidx.constraintlayout.compose.JmXmcSi.MY3jR.eszJ2B0a(constrainAs.rjljd6i(), this.njNibPNp.eszJ2B0a(), 0.0f, 0.0f, 6, null);
            androidx.constraintlayout.compose.JmXmcSi.MY3jR.eszJ2B0a(constrainAs.zDWsfFRp(), constrainAs.dUI84().eszJ2B0a(), 0.0f, 0.0f, 6, null);
            androidx.constraintlayout.compose.RkdvoZ.MY3jR.eszJ2B0a(constrainAs.oZ7qYn(), constrainAs.dUI84().zDWsfFRp(), this.vo5p9AUA, 0.0f, 4, null);
            constrainAs.uYRSwDm(androidx.constraintlayout.compose.O5Z56VT6.eszJ2B0a.eszJ2B0a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((androidx.constraintlayout.compose.N1vNRFSd) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH implements Function1 {
        public final /* synthetic */ float gmzPK;
        public final /* synthetic */ androidx.constraintlayout.compose.XbU7b njNibPNp;
        public final /* synthetic */ float vo5p9AUA;

        public JQAVH(androidx.constraintlayout.compose.XbU7b xbU7b, float f10, float f11) {
            this.njNibPNp = xbU7b;
            this.vo5p9AUA = f10;
            this.gmzPK = f11;
        }

        public final void eszJ2B0a(androidx.constraintlayout.compose.N1vNRFSd constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            androidx.constraintlayout.compose.N1vNRFSd.uTIfLNK0(constrainAs, this.njNibPNp.aXYSYCVY(), constrainAs.dUI84().aXYSYCVY(), this.vo5p9AUA, this.gmzPK, 0.0f, 0.0f, 0.0f, 48, null);
            androidx.constraintlayout.compose.JmXmcSi.MY3jR.eszJ2B0a(constrainAs.rjljd6i(), constrainAs.dUI84().ivfTYNl(), 0.0f, 0.0f, 6, null);
            androidx.constraintlayout.compose.O5Z56VT6.AAnYcst aAnYcst = androidx.constraintlayout.compose.O5Z56VT6.eszJ2B0a;
            constrainAs.mTWLV(aAnYcst.eLbhX59K());
            constrainAs.uYRSwDm(aAnYcst.zDWsfFRp());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((androidx.constraintlayout.compose.N1vNRFSd) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Function1 {
        public final /* synthetic */ androidx.constraintlayout.compose.XbU7b gmzPK;
        public final /* synthetic */ androidx.constraintlayout.compose.XbU7b njNibPNp;
        public final /* synthetic */ float vo5p9AUA;
        public final /* synthetic */ float zYD7SXW6;

        public LNd998w(androidx.constraintlayout.compose.XbU7b xbU7b, float f10, androidx.constraintlayout.compose.XbU7b xbU7b2, float f11) {
            this.njNibPNp = xbU7b;
            this.vo5p9AUA = f10;
            this.gmzPK = xbU7b2;
            this.zYD7SXW6 = f11;
        }

        public final void eszJ2B0a(androidx.constraintlayout.compose.N1vNRFSd constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            androidx.constraintlayout.compose.O5Z56VT6.AAnYcst aAnYcst = androidx.constraintlayout.compose.O5Z56VT6.eszJ2B0a;
            constrainAs.mTWLV(aAnYcst.eLbhX59K());
            constrainAs.uYRSwDm(aAnYcst.zDWsfFRp());
            androidx.constraintlayout.compose.N1vNRFSd.uTIfLNK0(constrainAs, this.njNibPNp.zDWsfFRp(), constrainAs.dUI84().aXYSYCVY(), 0.0f, this.vo5p9AUA, 0.0f, 0.0f, 0.0f, 52, null);
            androidx.constraintlayout.compose.JmXmcSi jmXmcSiRjljd6i = constrainAs.rjljd6i();
            androidx.constraintlayout.compose.HicDZW.AAnYcst aAnYcstEszJ2B0a = this.gmzPK.eszJ2B0a();
            float f10 = this.zYD7SXW6;
            jmXmcSiRjljd6i.eszJ2B0a(aAnYcstEszJ2B0a, f10, f10);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((androidx.constraintlayout.compose.N1vNRFSd) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI implements Function1 {
        public final /* synthetic */ androidx.constraintlayout.compose.XbU7b gmzPK;
        public final /* synthetic */ androidx.constraintlayout.compose.XbU7b njNibPNp;
        public final /* synthetic */ float vo5p9AUA;
        public final /* synthetic */ float zYD7SXW6;

        public Lx1jI(androidx.constraintlayout.compose.XbU7b xbU7b, float f10, androidx.constraintlayout.compose.XbU7b xbU7b2, float f11) {
            this.njNibPNp = xbU7b;
            this.vo5p9AUA = f10;
            this.gmzPK = xbU7b2;
            this.zYD7SXW6 = f11;
        }

        public final void eszJ2B0a(androidx.constraintlayout.compose.N1vNRFSd constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            androidx.constraintlayout.compose.JmXmcSi.MY3jR.eszJ2B0a(constrainAs.rjljd6i(), this.njNibPNp.eszJ2B0a(), this.vo5p9AUA, 0.0f, 4, null);
            androidx.constraintlayout.compose.RkdvoZ.MY3jR.eszJ2B0a(constrainAs.oZ7qYn(), this.gmzPK.aXYSYCVY(), this.vo5p9AUA, 0.0f, 4, null);
            androidx.constraintlayout.compose.JmXmcSi.MY3jR.eszJ2B0a(constrainAs.zDWsfFRp(), constrainAs.dUI84().eszJ2B0a(), this.zYD7SXW6, 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((androidx.constraintlayout.compose.N1vNRFSd) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function1 {
        public static final MY3jR njNibPNp = new MY3jR();

        public final void eszJ2B0a(androidx.constraintlayout.compose.N1vNRFSd constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            androidx.constraintlayout.compose.JmXmcSi.MY3jR.eszJ2B0a(constrainAs.rjljd6i(), constrainAs.dUI84().ivfTYNl(), 0.0f, 0.0f, 6, null);
            androidx.constraintlayout.compose.RkdvoZ.MY3jR.eszJ2B0a(constrainAs.oZ7qYn(), constrainAs.dUI84().zDWsfFRp(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((androidx.constraintlayout.compose.N1vNRFSd) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Function1 {
        public final /* synthetic */ androidx.constraintlayout.compose.XbU7b gmzPK;
        public final /* synthetic */ Timeline njNibPNp;
        public final /* synthetic */ androidx.constraintlayout.compose.XbU7b vo5p9AUA;
        public final /* synthetic */ float zYD7SXW6;

        public N1vNRFSd(Timeline timeline, androidx.constraintlayout.compose.XbU7b xbU7b, androidx.constraintlayout.compose.XbU7b xbU7b2, float f10) {
            this.njNibPNp = timeline;
            this.vo5p9AUA = xbU7b;
            this.gmzPK = xbU7b2;
            this.zYD7SXW6 = f10;
        }

        public final void eszJ2B0a(androidx.constraintlayout.compose.N1vNRFSd constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            androidx.constraintlayout.compose.JmXmcSi jmXmcSiRjljd6i = constrainAs.rjljd6i();
            String message = this.njNibPNp.getMessage();
            androidx.constraintlayout.compose.JmXmcSi.MY3jR.eszJ2B0a(jmXmcSiRjljd6i, ((message == null || message.length() == 0) ? this.vo5p9AUA : this.gmzPK).eszJ2B0a(), 0.0f, this.zYD7SXW6, 2, null);
            androidx.constraintlayout.compose.RkdvoZ.MY3jR.eszJ2B0a(constrainAs.oZ7qYn(), constrainAs.dUI84().zDWsfFRp(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((androidx.constraintlayout.compose.N1vNRFSd) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class NUIvmoc {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[TimeLineNodeStatus.values().length];
            try {
                iArr[TimeLineNodeStatus.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TimeLineNodeStatus.FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TimeLineNodeStatus.PENDING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TimeLineNodeStatus.FUTURE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Function1 {
        public final /* synthetic */ Timeline gmzPK;
        public final /* synthetic */ androidx.constraintlayout.compose.XbU7b njNibPNp;
        public final /* synthetic */ float vo5p9AUA;

        public RFQ3AA8(androidx.constraintlayout.compose.XbU7b xbU7b, float f10, Timeline timeline) {
            this.njNibPNp = xbU7b;
            this.vo5p9AUA = f10;
            this.gmzPK = timeline;
        }

        public final void eszJ2B0a(androidx.constraintlayout.compose.N1vNRFSd constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            androidx.constraintlayout.compose.JmXmcSi.MY3jR.eszJ2B0a(constrainAs.rjljd6i(), this.njNibPNp.eszJ2B0a(), this.vo5p9AUA, 0.0f, 4, null);
            androidx.constraintlayout.compose.RkdvoZ.MY3jR.eszJ2B0a(constrainAs.oZ7qYn(), this.njNibPNp.zDWsfFRp(), 0.0f, 0.0f, 6, null);
            String message = this.gmzPK.getMessage();
            constrainAs.yxejkub((message == null || message.length() == 0) ? androidx.constraintlayout.compose.IMpOqqn.aXYSYCVY.eLbhX59K() : androidx.constraintlayout.compose.IMpOqqn.aXYSYCVY.eszJ2B0a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((androidx.constraintlayout.compose.N1vNRFSd) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa extends Lambda implements Function1 {
        final /* synthetic */ androidx.constraintlayout.compose.XR9Xco $measurer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SFMiYa(androidx.constraintlayout.compose.XR9Xco xR9Xco) {
            super(1);
            this.$measurer = xR9Xco;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.semantics.XR9Xco) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.semantics.XR9Xco semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            androidx.constraintlayout.compose.LksRT6.eszJ2B0a(semantics, this.$measurer);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ Zk.LNd998w $balanceState$inlined;
        final /* synthetic */ net.one97.paytm.postpaymentsdk.util.AAnYcst $communicator$inlined;
        final /* synthetic */ Context $ctx$inlined;
        final /* synthetic */ boolean $hideLine$inlined;
        final /* synthetic */ int $index$inlined;
        final /* synthetic */ float $margin15Dimen$inlined;
        final /* synthetic */ float $margin20Dimen$inlined;
        final /* synthetic */ float $margin7Dimen$inlined;
        final /* synthetic */ float $marginBottomDimen$inlined;
        final /* synthetic */ float $marginDimen$inlined;
        final /* synthetic */ Function0 $onHelpersChanged;
        final /* synthetic */ Timeline $rowData$inlined;
        final /* synthetic */ androidx.constraintlayout.compose.Bv3FS $scope;
        final /* synthetic */ String $timelineIconDescription$inlined;
        final /* synthetic */ androidx.compose.ui.JQAVH $timelineIconModifier$inlined;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public U080F(androidx.constraintlayout.compose.Bv3FS bv3FS, int i10, Function0 function0, Timeline timeline, androidx.compose.ui.JQAVH jqavh, int i11, String str, boolean z10, float f10, Context context, Zk.LNd998w lNd998w, float f11, float f12, float f13, float f14, net.one97.paytm.postpaymentsdk.util.AAnYcst aAnYcst) {
            super(2);
            this.$scope = bv3FS;
            this.$onHelpersChanged = function0;
            this.$rowData$inlined = timeline;
            this.$timelineIconModifier$inlined = jqavh;
            this.$index$inlined = i11;
            this.$timelineIconDescription$inlined = str;
            this.$hideLine$inlined = z10;
            this.$margin7Dimen$inlined = f10;
            this.$ctx$inlined = context;
            this.$balanceState$inlined = lNd998w;
            this.$marginDimen$inlined = f11;
            this.$marginBottomDimen$inlined = f12;
            this.$margin20Dimen$inlined = f13;
            this.$margin15Dimen$inlined = f14;
            this.$communicator$inlined = aAnYcst;
            this.$$changed = i10;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:121:0x07fb  */
        /* JADX WARN: Multi-variable type inference failed */
        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            int i11;
            androidx.constraintlayout.compose.XbU7b xbU7b;
            androidx.constraintlayout.compose.XbU7b xbU7b2;
            androidx.constraintlayout.compose.XbU7b xbU7b3;
            int i12;
            androidx.constraintlayout.compose.Bv3FS bv3FS;
            androidx.constraintlayout.compose.XbU7b xbU7b4;
            androidx.constraintlayout.compose.XbU7b xbU7b5;
            androidx.constraintlayout.compose.XbU7b xbU7b6;
            U080F u080f;
            androidx.constraintlayout.compose.Bv3FS bv3FS2;
            androidx.compose.runtime.SFMiYa sFMiYa2;
            androidx.constraintlayout.compose.XbU7b xbU7b7;
            androidx.compose.ui.JQAVH.MY3jR mY3jR;
            p205gl.O5Z56VT6 o5z56vt6;
            ArrayList ctas;
            U080F u080f2;
            androidx.constraintlayout.compose.Bv3FS bv3FS3;
            androidx.constraintlayout.compose.XbU7b xbU7b8;
            androidx.compose.ui.JQAVH.MY3jR mY3jR2;
            androidx.compose.runtime.SFMiYa sFMiYa3;
            androidx.constraintlayout.compose.XbU7b xbU7b9;
            p205gl.O5Z56VT6 o5z56vt7;
            androidx.constraintlayout.compose.Bv3FS bv3FS4;
            androidx.compose.ui.JQAVH.MY3jR mY3jR3;
            androidx.compose.runtime.SFMiYa sFMiYa4;
            p205gl.O5Z56VT6 o5z56vt8;
            androidx.constraintlayout.compose.Bv3FS bv3FS5;
            androidx.constraintlayout.compose.Bv3FS bv3FS6;
            androidx.constraintlayout.compose.XbU7b xbU7b10;
            androidx.compose.runtime.SFMiYa sFMiYa5 = sFMiYa;
            if (((i10 & 11) ^ 2) == 0 && sFMiYa5.aXYSYCVY()) {
                sFMiYa5.qLLw0g();
                return;
            }
            int iRjljd6i = this.$scope.rjljd6i();
            this.$scope.zPJpxWz();
            androidx.constraintlayout.compose.Bv3FS bv3FS7 = this.$scope;
            sFMiYa5.rJCQt16(-1126342575);
            androidx.constraintlayout.compose.Bv3FS.AAnYcst aAnYcstUYRSwDm = bv3FS7.uYRSwDm();
            androidx.constraintlayout.compose.XbU7b xbU7bEszJ2B0a = aAnYcstUYRSwDm.eszJ2B0a();
            androidx.constraintlayout.compose.XbU7b xbU7bZDWsfFRp = aAnYcstUYRSwDm.zDWsfFRp();
            androidx.constraintlayout.compose.XbU7b xbU7bIvfTYNl = aAnYcstUYRSwDm.ivfTYNl();
            androidx.constraintlayout.compose.XbU7b xbU7bOsx7Pl0E = aAnYcstUYRSwDm.osx7Pl0E();
            androidx.constraintlayout.compose.XbU7b xbU7bDUI84 = aAnYcstUYRSwDm.dUI84();
            androidx.constraintlayout.compose.XbU7b xbU7bOZ7qYn = aAnYcstUYRSwDm.oZ7qYn();
            androidx.constraintlayout.compose.XbU7b xbU7bRjljd6i = aAnYcstUYRSwDm.rjljd6i();
            String imageurl = this.$rowData$inlined.getImageurl();
            if (imageurl == null || imageurl.length() == 0) {
                i11 = iRjljd6i;
                xbU7b = xbU7bRjljd6i;
                xbU7b2 = xbU7bOsx7Pl0E;
                xbU7b3 = xbU7bDUI84;
                sFMiYa5.rJCQt16(-1124790964);
                i12 = 0;
                androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(ZTkvew3.egsKh(this.$rowData$inlined, sFMiYa5, 0), sFMiYa5, 0);
                androidx.compose.ui.graphics.CpUzy cpUzyCeTXybVl = ZTkvew3.ceTXybVl(this.$rowData$inlined, sFMiYa5, 0);
                androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
                androidx.compose.ui.JQAVH.MY3jR mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
                sFMiYa5.rJCQt16(1626295275);
                Object objSgXstV = sFMiYa5.sgXstV();
                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = GU39Hcg.njNibPNp;
                    sFMiYa5.z3luKc(objSgXstV);
                }
                sFMiYa5.uYRSwDm();
                bv3FS = bv3FS7;
                xbU7b4 = xbU7bEszJ2B0a;
                androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K, this.$timelineIconDescription$inlined, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(bv3FS.q1ORKN(mY3jR4, xbU7b4, (Function1) objSgXstV), yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_15dp, sFMiYa5, 0)).ivfTYNl(this.$timelineIconModifier$inlined), "net.one97.paytm:id/imageViewTimeline" + this.$index$inlined), rfq3aa8IvfTYNl, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eszJ2B0a(), 0.0f, cpUzyCeTXybVl, sFMiYa5, 27648, 32);
                sFMiYa5.uYRSwDm();
            } else {
                sFMiYa5.rJCQt16(-1126469676);
                com.paytm.utility.imagelib.compose.HicDZW hicDZW = com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a;
                androidx.compose.ui.JQAVH.MY3jR mY3jR5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                sFMiYa5.rJCQt16(1626232843);
                Object objSgXstV2 = sFMiYa5.sgXstV();
                if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = MY3jR.njNibPNp;
                    sFMiYa5.z3luKc(objSgXstV2);
                }
                sFMiYa5.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(bv3FS7.q1ORKN(mY3jR5, xbU7bEszJ2B0a, (Function1) objSgXstV2), yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_15dp, sFMiYa5, 0)).ivfTYNl(this.$timelineIconModifier$inlined), "net.one97.paytm:id/imageViewTimeline" + this.$index$inlined);
                String imageurl2 = this.$rowData$inlined.getImageurl();
                if (imageurl2 == null) {
                    imageurl2 = "";
                }
                androidx.compose.ui.layout.Lx1jI lx1jIEszJ2B0a = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eszJ2B0a();
                String str = this.$timelineIconDescription$inlined;
                xbU7b = xbU7bRjljd6i;
                xbU7b3 = xbU7bDUI84;
                i11 = iRjljd6i;
                xbU7b2 = xbU7bOsx7Pl0E;
                hicDZW.oZ7qYn(imageurl2, null, null, str, jqavhEszJ2B0a, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1443801980, true, new XbU7b(this.$rowData$inlined, str, this.$timelineIconModifier$inlined), sFMiYa5, 54), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1577388891, true, new W7Cnq5(this.$rowData$inlined, this.$timelineIconDescription$inlined, this.$timelineIconModifier$inlined), sFMiYa5, 54), null, lx1jIEszJ2B0a, 0.0f, null, null, sFMiYa, 102432768, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY << 6, 3718);
                sFMiYa5 = sFMiYa;
                sFMiYa5.uYRSwDm();
                bv3FS = bv3FS7;
                xbU7b4 = xbU7bEszJ2B0a;
                i12 = 0;
            }
            sFMiYa5.rJCQt16(1626310002);
            if (!this.$hideLine$inlined) {
                androidx.compose.ui.JQAVH.MY3jR mY3jR6 = androidx.compose.ui.JQAVH.eszJ2B0a;
                sFMiYa5.rJCQt16(1626313788);
                boolean zMTWLV = sFMiYa5.mTWLV(xbU7b4) | sFMiYa5.oyaOvpOs(this.$margin7Dimen$inlined);
                Object objSgXstV3 = sFMiYa5.sgXstV();
                if (zMTWLV || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV3 = new HicDZW(xbU7b4, this.$margin7Dimen$inlined);
                    sFMiYa5.z3luKc(objSgXstV3);
                }
                sFMiYa5.uYRSwDm();
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(bv3FS.q1ORKN(mY3jR6, xbU7bZDWsfFRp, (Function1) objSgXstV3), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(p205gl.O5Z56VT6.eszJ2B0a.jAM6dcNA(this.$ctx$inlined)), null, 2, null), yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_1dp, sFMiYa5, i12)), "net.one97.paytm:id/viewTimelineLine" + this.$index$inlined), sFMiYa5, i12);
            }
            sFMiYa5.uYRSwDm();
            sFMiYa5.rJCQt16(1626338321);
            String title = this.$rowData$inlined.getTitle();
            androidx.compose.ui.JQAVH.MY3jR mY3jR7 = androidx.compose.ui.JQAVH.eszJ2B0a;
            sFMiYa5.rJCQt16(-156722942);
            boolean zMTWLV2 = sFMiYa5.mTWLV(xbU7b4) | sFMiYa5.oyaOvpOs(this.$marginDimen$inlined) | sFMiYa5.oyaOvpOs(this.$margin15Dimen$inlined);
            Object objSgXstV4 = sFMiYa5.sgXstV();
            if (zMTWLV2 || objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV4 = new JQAVH(xbU7b4, this.$marginDimen$inlined, this.$margin15Dimen$inlined);
                sFMiYa5.z3luKc(objSgXstV4);
            }
            sFMiYa5.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(bv3FS.q1ORKN(mY3jR7, xbU7bIvfTYNl, (Function1) objSgXstV4), "net.one97.paytm:id/htmlTextViewTimeline" + this.$index$inlined);
            int i13 = Sk.RFQ3AA8.dimen_18sp;
            long jAsrpyB = AfGFIA.asrpyB(i13, sFMiYa5, i12);
            androidx.compose.ui.text.ZTkvew3 zTkvew3EszJ2B0a = ((Xc.W7Cnq5) sFMiYa5.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a();
            p205gl.O5Z56VT6 o5z56vt9 = p205gl.O5Z56VT6.eszJ2B0a;
            androidx.constraintlayout.compose.XbU7b xbU7b11 = xbU7b4;
            boolean z10 = i12;
            androidx.constraintlayout.compose.Bv3FS bv3FS8 = bv3FS;
            AfGFIA.yiLiUsMh(title, jqavhEszJ2B0a2, androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3EszJ2B0a, androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt9.kOOHmYh(this.$ctx$inlined)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, fxz8mb.XR9Xco.zDWsfFRp(1.5d), null, null, new androidx.compose.ui.text.style.GU39Hcg(androidx.compose.ui.text.style.GU39Hcg.MY3jR.eszJ2B0a.eszJ2B0a(), androidx.compose.ui.text.style.GU39Hcg.RFQ3AA8.eszJ2B0a.aXYSYCVY(), null), 0, 0, null, 15597566, null), false, 0, 0, null, null, jAsrpyB, 0, null, sFMiYa5, 0, 0, 1784);
            int i14 = Sk.RFQ3AA8.dimen_15dp;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR7, yse280u.XbU7b.eszJ2B0a(i14, sFMiYa5, z10 ? 1 : 0)), "net.one97.paytm:id/spacerTimeline" + this.$index$inlined), sFMiYa5, z10 ? 1 : 0);
            Unit unit = Unit.INSTANCE;
            sFMiYa5.uYRSwDm();
            Zk.LNd998w lNd998w = this.$balanceState$inlined;
            if (lNd998w == null || lNd998w.eszJ2B0a() != this.$index$inlined) {
                androidx.constraintlayout.compose.XbU7b xbU7b12 = xbU7b3;
                xbU7b5 = xbU7bOZ7qYn;
                xbU7b6 = xbU7bIvfTYNl;
                sFMiYa5.rJCQt16(-1118044558);
                sFMiYa5.rJCQt16(1626504415);
                u080f = this;
                boolean zMTWLV3 = sFMiYa5.mTWLV(xbU7b6) | sFMiYa5.oyaOvpOs(u080f.$marginDimen$inlined) | sFMiYa5.aNB31q(u080f.$rowData$inlined);
                Object objSgXstV5 = sFMiYa5.sgXstV();
                if (zMTWLV3 || objSgXstV5 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV5 = new RFQ3AA8(xbU7b6, u080f.$marginDimen$inlined, u080f.$rowData$inlined);
                    sFMiYa5.z3luKc(objSgXstV5);
                }
                sFMiYa5.uYRSwDm();
                bv3FS2 = bv3FS8;
                androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(bv3FS2.q1ORKN(mY3jR7, xbU7b12, (Function1) objSgXstV5), "net.one97.paytm:id/manageBoxTimeline" + u080f.$index$inlined);
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa5, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa5.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa5, jqavhEszJ2B0a3);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR8 = androidx.compose.ui.node.W7Cnq5.dUI84;
                Function0 function0EszJ2B0a = mY3jR8.eszJ2B0a();
                if (sFMiYa5.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa5.rjljd6i();
                if (sFMiYa5.eImdmIyv()) {
                    sFMiYa5.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYa5.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa5);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR8.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR8.dUI84());
                Function2 function2AXYSYCVY = mY3jR8.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR8.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS9 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                sFMiYa5.rJCQt16(-156548065);
                String message = u080f.$rowData$inlined.getMessage();
                if (message == null || message.length() == 0) {
                    Timeline timeline = u080f.$rowData$inlined;
                    CTA cta = (timeline == null || (ctas = timeline.getCtas()) == null) ? null : (CTA) CollectionsKt.firstOrNull((List) ctas);
                    if (cta == null) {
                        mY3jR = mY3jR7;
                        sFMiYa2 = sFMiYa5;
                        o5z56vt6 = o5z56vt9;
                        xbU7b7 = xbU7b12;
                    } else {
                        sFMiYa2 = sFMiYa5;
                        xbU7b7 = xbU7b12;
                        mY3jR = mY3jR7;
                        o5z56vt6 = o5z56vt9;
                        AfGFIA.kOOHmYh(cta, androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt9.oyaOvpOs(u080f.$ctx$inlined)), null, null, u080f.$communicator$inlined, u080f.$index$inlined, null, null, sFMiYa2, 0, 204);
                    }
                } else {
                    mY3jR = mY3jR7;
                    sFMiYa2 = sFMiYa5;
                    o5z56vt6 = o5z56vt9;
                    xbU7b7 = xbU7b12;
                }
                sFMiYa2.uYRSwDm();
                sFMiYa2.dUI84();
                sFMiYa2.uYRSwDm();
            } else {
                sFMiYa5.rJCQt16(-1121740099);
                Zk.LNd998w lNd998w2 = this.$balanceState$inlined;
                if (lNd998w2 instanceof Zk.LNd998w.C0262LNd998w) {
                    sFMiYa5.rJCQt16(-1121726149);
                    if (((Zk.LNd998w.C0262LNd998w) this.$balanceState$inlined).aXYSYCVY() == this.$index$inlined) {
                        sFMiYa5.rJCQt16(1626388129);
                        xbU7b10 = xbU7bIvfTYNl;
                        boolean zMTWLV4 = sFMiYa5.mTWLV(xbU7b10) | sFMiYa5.oyaOvpOs(this.$marginDimen$inlined) | sFMiYa5.mTWLV(xbU7b11) | sFMiYa5.oyaOvpOs(this.$marginBottomDimen$inlined);
                        Object objSgXstV6 = sFMiYa5.sgXstV();
                        if (zMTWLV4 || objSgXstV6 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV6 = new Lx1jI(xbU7b10, this.$marginDimen$inlined, xbU7b11, this.$marginBottomDimen$inlined);
                            sFMiYa5.z3luKc(objSgXstV6);
                        }
                        sFMiYa5.uYRSwDm();
                        bv3FS6 = bv3FS8;
                        androidx.compose.ui.JQAVH jqavhEszJ2B0a4 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(androidx.compose.foundation.layout.Wg91SLQ.wtGiK9b(bv3FS6.q1ORKN(mY3jR7, xbU7b, (Function1) objSgXstV6), androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), z10, 2, null), yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_40dp, sFMiYa5, z10 ? 1 : 0)), yse280u.XbU7b.eszJ2B0a(i14, sFMiYa5, z10 ? 1 : 0)), "net.one97.paytm:id/lottieViewTimeline" + this.$index$inlined);
                        sFMiYa5.rJCQt16(1626409164);
                        Object objSgXstV7 = sFMiYa5.sgXstV();
                        if (objSgXstV7 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV7 = Bv3FS.njNibPNp;
                            sFMiYa5.z3luKc(objSgXstV7);
                        }
                        sFMiYa5.uYRSwDm();
                        androidx.compose.ui.viewinterop.LNd998w.eszJ2B0a((Function1) objSgXstV7, jqavhEszJ2B0a4, null, sFMiYa5, 6, 4);
                    } else {
                        bv3FS6 = bv3FS8;
                        xbU7b10 = xbU7bIvfTYNl;
                    }
                    sFMiYa5.uYRSwDm();
                    xbU7b6 = xbU7b10;
                    bv3FS4 = bv3FS6;
                    mY3jR3 = mY3jR7;
                    xbU7b9 = xbU7b3;
                    xbU7b5 = xbU7bOZ7qYn;
                    o5z56vt7 = o5z56vt9;
                } else if (Intrinsics.areEqual(lNd998w2, Zk.LNd998w.AAnYcst.aXYSYCVY)) {
                    sFMiYa5.rJCQt16(-1120589038);
                    sFMiYa5.rJCQt16(1626422357);
                    boolean zMTWLV5 = sFMiYa5.mTWLV(xbU7bIvfTYNl) | sFMiYa5.oyaOvpOs(this.$marginDimen$inlined);
                    Object objSgXstV8 = sFMiYa5.sgXstV();
                    if (zMTWLV5 || objSgXstV8 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV8 = new VVpVRy(xbU7bIvfTYNl, this.$marginDimen$inlined);
                        sFMiYa5.z3luKc(objSgXstV8);
                    }
                    sFMiYa5.uYRSwDm();
                    androidx.constraintlayout.compose.XbU7b xbU7b13 = xbU7b3;
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a5 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(bv3FS8.q1ORKN(mY3jR7, xbU7b13, (Function1) objSgXstV8), "net.one97.paytm:id/boxTimeline" + this.$index$inlined);
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), z10);
                    int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa5, z10 ? 1 : 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYa5.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa5, jqavhEszJ2B0a5);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR9 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    Function0 function0EszJ2B0a2 = mY3jR9.eszJ2B0a();
                    if (sFMiYa5.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYa5.rjljd6i();
                    if (sFMiYa5.eImdmIyv()) {
                        sFMiYa5.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYa5.ivfTYNl();
                    }
                    androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa5);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn2, mY3jR9.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR9.dUI84());
                    Function2 function2AXYSYCVY2 = mY3jR9.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR9.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS10 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    ArrayList ctas2 = this.$rowData$inlined.getCtas();
                    CTA cta2 = ctas2 != null ? (CTA) CollectionsKt.firstOrNull((List) ctas2) : null;
                    sFMiYa5.rJCQt16(-156632358);
                    if (cta2 == null) {
                        xbU7b9 = xbU7b13;
                        xbU7b6 = xbU7bIvfTYNl;
                        sFMiYa4 = sFMiYa5;
                        o5z56vt8 = o5z56vt9;
                        bv3FS5 = bv3FS8;
                    } else {
                        sFMiYa4 = sFMiYa5;
                        o5z56vt8 = o5z56vt9;
                        bv3FS5 = bv3FS8;
                        xbU7b6 = xbU7bIvfTYNl;
                        xbU7b9 = xbU7b13;
                        AfGFIA.kOOHmYh(cta2, androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt9.oyaOvpOs(this.$ctx$inlined)), null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYa5.gA0EO(Xc.XbU7b.uYRSwDm())).bsO5Vo(), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt9.htsFy(this.$ctx$inlined)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a(), 0, 0L, null, null, null, 0, 0, null, 16744446, null), this.$communicator$inlined, this.$index$inlined, null, null, sFMiYa4, 0, 196);
                    }
                    sFMiYa4.uYRSwDm();
                    sFMiYa4.dUI84();
                    sFMiYa4.uYRSwDm();
                    bv3FS4 = bv3FS5;
                    mY3jR3 = mY3jR7;
                    xbU7b5 = xbU7bOZ7qYn;
                    o5z56vt7 = o5z56vt8;
                    sFMiYa5 = sFMiYa4;
                } else {
                    xbU7b6 = xbU7bIvfTYNl;
                    androidx.compose.runtime.SFMiYa sFMiYa6 = sFMiYa5;
                    xbU7b9 = xbU7b3;
                    o5z56vt7 = o5z56vt9;
                    bv3FS4 = bv3FS8;
                    if (lNd998w2 instanceof Zk.LNd998w.RFQ3AA8) {
                        sFMiYa6.rJCQt16(-1119402978);
                        if (((Zk.LNd998w.RFQ3AA8) this.$balanceState$inlined).eLbhX59K() == this.$index$inlined) {
                            sFMiYa6.rJCQt16(1626465879);
                            boolean zMTWLV6 = sFMiYa6.mTWLV(xbU7b6) | sFMiYa6.oyaOvpOs(this.$marginDimen$inlined) | sFMiYa6.oyaOvpOs(this.$margin20Dimen$inlined);
                            Object objSgXstV9 = sFMiYa6.sgXstV();
                            if (zMTWLV6 || objSgXstV9 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV9 = new AAnYcst(xbU7b6, this.$marginDimen$inlined, this.$margin20Dimen$inlined);
                                sFMiYa6.z3luKc(objSgXstV9);
                            }
                            sFMiYa6.uYRSwDm();
                            xbU7b5 = xbU7bOZ7qYn;
                            mY3jR3 = mY3jR7;
                            sFMiYa5 = sFMiYa;
                            AfGFIA.yiLiUsMh(((Zk.LNd998w.RFQ3AA8) this.$balanceState$inlined).aXYSYCVY(), androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.wtGiK9b(bv3FS4.q1ORKN(mY3jR7, xbU7bOZ7qYn, (Function1) objSgXstV9), androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false, 2, null), "net.one97.paytm:id/htmlTextViewBalance" + this.$index$inlined), androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYa6.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a(), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt7.kOOHmYh(this.$ctx$inlined)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), false, 0, 0, null, null, AfGFIA.asrpyB(i13, sFMiYa6, 0), 0, null, sFMiYa5, 0, 0, 1784);
                        } else {
                            mY3jR3 = mY3jR7;
                            xbU7b5 = xbU7bOZ7qYn;
                            sFMiYa5 = sFMiYa6;
                        }
                        sFMiYa5.uYRSwDm();
                    } else {
                        bv3FS4 = bv3FS4;
                        mY3jR3 = mY3jR7;
                        xbU7b5 = xbU7bOZ7qYn;
                        o5z56vt7 = o5z56vt7;
                        sFMiYa5 = sFMiYa6;
                        sFMiYa5.rJCQt16(-1118115238);
                        sFMiYa5.uYRSwDm();
                    }
                }
                sFMiYa5.uYRSwDm();
                u080f = this;
                sFMiYa2 = sFMiYa5;
                xbU7b7 = xbU7b9;
                bv3FS2 = bv3FS4;
                mY3jR = mY3jR3;
                o5z56vt6 = o5z56vt7;
            }
            sFMiYa2.rJCQt16(1626534709);
            String message2 = u080f.$rowData$inlined.getMessage();
            if (message2 == null || message2.length() == 0) {
                u080f2 = u080f;
                bv3FS3 = bv3FS2;
                xbU7b8 = xbU7b5;
                mY3jR2 = mY3jR;
                sFMiYa3 = sFMiYa2;
            } else {
                sFMiYa2.rJCQt16(1626539452);
                boolean zMTWLV7 = sFMiYa2.mTWLV(xbU7b6) | sFMiYa2.oyaOvpOs(u080f.$margin15Dimen$inlined) | sFMiYa2.mTWLV(xbU7b7) | sFMiYa2.oyaOvpOs(u080f.$marginDimen$inlined);
                Object objSgXstV10 = sFMiYa2.sgXstV();
                if (zMTWLV7 || objSgXstV10 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV10 = new LNd998w(xbU7b6, u080f.$margin15Dimen$inlined, xbU7b7, u080f.$marginDimen$inlined);
                    sFMiYa2.z3luKc(objSgXstV10);
                }
                sFMiYa2.uYRSwDm();
                androidx.constraintlayout.compose.XbU7b xbU7b14 = xbU7b5;
                androidx.compose.ui.JQAVH.MY3jR mY3jR10 = mY3jR;
                androidx.compose.ui.JQAVH jqavhEszJ2B0a6 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(bv3FS2.q1ORKN(mY3jR10, xbU7b14, (Function1) objSgXstV10), "net.one97.paytm:id/htmlTextViewMessage" + u080f.$index$inlined);
                String message3 = u080f.$rowData$inlined.getMessage();
                Intrinsics.checkNotNull(message3);
                xbU7b8 = xbU7b14;
                bv3FS3 = bv3FS2;
                mY3jR2 = mY3jR10;
                u080f2 = this;
                sFMiYa3 = sFMiYa;
                AfGFIA.yiLiUsMh(message3, jqavhEszJ2B0a6, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.kOOHmYh(u080f.$ctx$inlined)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, androidx.compose.ui.text.style.JQAVH.aXYSYCVY.zDWsfFRp(), 0, 0L, null, null, null, 0, 0, null, 16744446, null), false, 0, 0, null, null, AfGFIA.asrpyB(Sk.RFQ3AA8.dimen_16sp, sFMiYa2, 0), 0, null, sFMiYa3, 0, 0, 1784);
            }
            sFMiYa3.uYRSwDm();
            sFMiYa3.rJCQt16(1626573952);
            androidx.constraintlayout.compose.XbU7b xbU7b15 = xbU7b7;
            androidx.constraintlayout.compose.XbU7b xbU7b16 = xbU7b8;
            boolean zANB31q = sFMiYa3.aNB31q(u080f2.$rowData$inlined) | sFMiYa3.mTWLV(xbU7b15) | sFMiYa3.mTWLV(xbU7b16) | sFMiYa3.oyaOvpOs(u080f2.$marginBottomDimen$inlined);
            Object objSgXstV11 = sFMiYa3.sgXstV();
            if (zANB31q || objSgXstV11 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV11 = new N1vNRFSd(u080f2.$rowData$inlined, xbU7b15, xbU7b16, u080f2.$marginBottomDimen$inlined);
                sFMiYa3.z3luKc(objSgXstV11);
            }
            sFMiYa3.uYRSwDm();
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(bv3FS3.q1ORKN(mY3jR2, xbU7b2, (Function1) objSgXstV11), u080f2.$marginBottomDimen$inlined), "net.one97.paytm:id/spacerTimelineBottom" + u080f2.$index$inlined), sFMiYa3, 0);
            sFMiYa3.uYRSwDm();
            if (u080f2.$scope.rjljd6i() != i11) {
                u080f2.$onHelpersChanged.invoke();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VI3TfJlk extends Lambda implements Function1 {
        final /* synthetic */ List $items;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VI3TfJlk(List list) {
            super(1);
            this.$items = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).intValue());
        }

        public final Object invoke(int i10) {
            this.$items.get(i10);
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy implements Function1 {
        public final /* synthetic */ androidx.constraintlayout.compose.XbU7b njNibPNp;
        public final /* synthetic */ float vo5p9AUA;

        public VVpVRy(androidx.constraintlayout.compose.XbU7b xbU7b, float f10) {
            this.njNibPNp = xbU7b;
            this.vo5p9AUA = f10;
        }

        public final void eszJ2B0a(androidx.constraintlayout.compose.N1vNRFSd constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            androidx.constraintlayout.compose.JmXmcSi.MY3jR.eszJ2B0a(constrainAs.rjljd6i(), this.njNibPNp.eszJ2B0a(), this.vo5p9AUA, 0.0f, 4, null);
            androidx.constraintlayout.compose.RkdvoZ.MY3jR.eszJ2B0a(constrainAs.oZ7qYn(), this.njNibPNp.zDWsfFRp(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((androidx.constraintlayout.compose.N1vNRFSd) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements Function3 {
        public final /* synthetic */ androidx.compose.ui.JQAVH gmzPK;
        public final /* synthetic */ Timeline njNibPNp;
        public final /* synthetic */ String vo5p9AUA;

        public W7Cnq5(Timeline timeline, String str, androidx.compose.ui.JQAVH jqavh) {
            this.njNibPNp = timeline;
            this.vo5p9AUA = str;
            this.gmzPK = jqavh;
        }

        public final void eszJ2B0a(androidx.compose.foundation.layout.Lx1jI Bitmap, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(Bitmap, "$this$Bitmap");
            if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1577388891, i10, -1, "net.one97.paytm.postpaymentsdk.view.custom.RowUI.<anonymous>.<anonymous>.<anonymous> (ComposeViews.kt:281)");
            }
            androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(ZTkvew3.egsKh(this.njNibPNp, sFMiYa, 0), sFMiYa, 0);
            androidx.compose.ui.graphics.CpUzy cpUzyCeTXybVl = ZTkvew3.ceTXybVl(this.njNibPNp, sFMiYa, 0);
            androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K, this.vo5p9AUA, this.gmzPK, androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eszJ2B0a(), 0.0f, cpUzyCeTXybVl, sFMiYa, 27648, 32);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((androidx.compose.foundation.layout.Lx1jI) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements Function3 {
        public final /* synthetic */ androidx.compose.ui.JQAVH gmzPK;
        public final /* synthetic */ Timeline njNibPNp;
        public final /* synthetic */ String vo5p9AUA;

        public XbU7b(Timeline timeline, String str, androidx.compose.ui.JQAVH jqavh) {
            this.njNibPNp = timeline;
            this.vo5p9AUA = str;
            this.gmzPK = jqavh;
        }

        public final void eszJ2B0a(androidx.compose.foundation.layout.Lx1jI Bitmap, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(Bitmap, "$this$Bitmap");
            if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1443801980, i10, -1, "net.one97.paytm.postpaymentsdk.view.custom.RowUI.<anonymous>.<anonymous>.<anonymous> (ComposeViews.kt:271)");
            }
            androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(ZTkvew3.egsKh(this.njNibPNp, sFMiYa, 0), sFMiYa, 0);
            androidx.compose.ui.graphics.CpUzy cpUzyCeTXybVl = ZTkvew3.ceTXybVl(this.njNibPNp, sFMiYa, 0);
            androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K, this.vo5p9AUA, this.gmzPK, androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eszJ2B0a(), 0.0f, cpUzyCeTXybVl, sFMiYa, 27648, 32);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((androidx.compose.foundation.layout.Lx1jI) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final Unit bsO5Vo(String str, String str2, androidx.compose.ui.text.ZTkvew3 zTkvew3, Function0 function0, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        oyaOvpOs(str, str2, zTkvew3, function0, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit c1pvtY(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.JmXmcSi.eszJ2B0a(semantics, true);
        return Unit.INSTANCE;
    }

    public static final androidx.compose.ui.graphics.CpUzy ceTXybVl(Timeline rowData, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        Intrinsics.checkNotNullParameter(rowData, "rowData");
        sFMiYa.rJCQt16(432451068);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(432451068, i10, -1, "net.one97.paytm.postpaymentsdk.view.custom.getFilter (ComposeViews.kt:514)");
        }
        Context context = (Context) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
        TimeLineNodeStatus nodeStatusRes = rowData.getNodeStatusRes();
        int i11 = nodeStatusRes != null ? NUIvmoc.eszJ2B0a[nodeStatusRes.ordinal()] : -1;
        androidx.compose.ui.graphics.CpUzy cpUzyAXYSYCVY = null;
        if (i11 != 1 && i11 != 2 && i11 != 3) {
            cpUzyAXYSYCVY = i11 != 4 ? androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(p205gl.O5Z56VT6.eszJ2B0a.jdF33N(context)), 0, 2, null) : androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(p205gl.O5Z56VT6.eszJ2B0a.gA0EO(context)), 0, 2, null);
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return cpUzyAXYSYCVY;
    }

    public static final androidx.compose.ui.JQAVH d3penA(Timeline timeline, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        sFMiYa.rJCQt16(-2002154251);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-2002154251, i10, -1, "net.one97.paytm.postpaymentsdk.view.custom.timelineIconAccessibilityModifier (ComposeViews.kt:480)");
        }
        if (StringsKt.trim((CharSequence) timeline.getTitle()).toString().length() <= 0) {
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return mY3jR;
        }
        androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
        sFMiYa.rJCQt16(1886999578);
        Object objSgXstV = sFMiYa.sgXstV();
        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new Function1() { // from class: net.one97.paytm.postpaymentsdk.view.custom.QChIE25g
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ZTkvew3.f4bPf((androidx.compose.ui.semantics.XR9Xco) obj);
                }
            };
            sFMiYa.z3luKc(objSgXstV);
        }
        sFMiYa.uYRSwDm();
        androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV, 1, null);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return jqavhZDWsfFRp;
    }

    public static final Unit eImdmIyv(net.one97.paytm.postpaymentsdk.util.AAnYcst aAnYcst) {
        aAnYcst.oZ7qYn();
        return Unit.INSTANCE;
    }

    public static final Unit eTQUrp(net.one97.paytm.postpaymentsdk.util.AAnYcst aAnYcst, TxnReferenceInfo txnReferenceInfo) {
        aAnYcst.qLLw0g(txnReferenceInfo.getReferenceNo());
        return Unit.INSTANCE;
    }

    public static final int egsKh(Timeline timeline, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        int i11;
        sFMiYa.rJCQt16(-778633124);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-778633124, i10, -1, "net.one97.paytm.postpaymentsdk.view.custom.getDrawableResource (ComposeViews.kt:502)");
        }
        TimeLineNodeStatus nodeStatusRes = timeline.getNodeStatusRes();
        int i12 = nodeStatusRes != null ? NUIvmoc.eszJ2B0a[nodeStatusRes.ordinal()] : -1;
        if (i12 == 1) {
            i11 = Sk.LNd998w.ic_upi_checkmark_circle_blue;
        } else if (i12 == 2) {
            i11 = Kc.N1vNRFSd.failed_themed;
        } else if (i12 != 3) {
            i11 = i12 != 4 ? Kc.N1vNRFSd.processing : Kc.N1vNRFSd.radio_off;
        } else {
            i11 = Kc.N1vNRFSd.processing_themed;
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return i11;
    }

    public static final Unit f4bPf(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.c1pvtY(semantics);
        return Unit.INSTANCE;
    }

    public static final Unit gA0EO(List list, Zk.LNd998w lNd998w, net.one97.paytm.postpaymentsdk.util.AAnYcst aAnYcst, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        wtGiK9b(list, lNd998w, aAnYcst, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final void jAM6dcNA(final Timeline timeline, final Zk.LNd998w lNd998w, final boolean z10, final net.one97.paytm.postpaymentsdk.util.AAnYcst aAnYcst, final int i10, androidx.compose.runtime.SFMiYa sFMiYa, final int i11) {
        int i12;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-2132784664);
        if ((i11 & 6) == 0) {
            i12 = (sFMiYaMK94T.aNB31q(timeline) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(lNd998w) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= sFMiYaMK94T.rtsRj(z10) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= (i11 & 4096) == 0 ? sFMiYaMK94T.mTWLV(aAnYcst) : sFMiYaMK94T.aNB31q(aAnYcst) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 24576) == 0) {
            i12 |= sFMiYaMK94T.n84TFkA9(i10) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((i12 & 9363) == 9362 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-2132784664, i12, -1, "net.one97.paytm.postpaymentsdk.view.custom.RowUI (ComposeViews.kt:243)");
            }
            Context context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            float fEszJ2B0a = yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_10dp, sFMiYaMK94T, 0);
            int i13 = Sk.RFQ3AA8.dimen_15dp;
            float fEszJ2B0a2 = yse280u.XbU7b.eszJ2B0a(i13, sFMiYaMK94T, 0);
            float fEszJ2B0a3 = yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_20dp, sFMiYaMK94T, 0);
            float fEszJ2B0a4 = yse280u.XbU7b.eszJ2B0a(i13, sFMiYaMK94T, 0);
            float fEszJ2B0a5 = yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_7dp, sFMiYaMK94T, 0);
            int i14 = i12 & 14;
            androidx.compose.ui.JQAVH jqavhD3penA = d3penA(timeline, sFMiYaMK94T, i14);
            String strMyMyVU = myMyVU(timeline, sFMiYaMK94T, i14);
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.q1ORKN(), sFMiYaMK94T, 0);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            sFMiYaMK94T.myMyVU(-270267587);
            sFMiYaMK94T.myMyVU(-3687241);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR3 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR3.eszJ2B0a()) {
                objSgXstV = new androidx.constraintlayout.compose.XR9Xco();
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.bzHsCEa();
            androidx.constraintlayout.compose.XR9Xco xR9Xco = (androidx.constraintlayout.compose.XR9Xco) objSgXstV;
            sFMiYaMK94T.myMyVU(-3687241);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR3.eszJ2B0a()) {
                objSgXstV2 = new androidx.constraintlayout.compose.Bv3FS();
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.bzHsCEa();
            androidx.constraintlayout.compose.Bv3FS bv3FS = (androidx.constraintlayout.compose.Bv3FS) objSgXstV2;
            sFMiYaMK94T.myMyVU(-3687241);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (objSgXstV3 == mY3jR3.eszJ2B0a()) {
                objSgXstV3 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.bzHsCEa();
            Pair pairOsx7Pl0E = androidx.constraintlayout.compose.JQAVH.osx7Pl0E(257, bv3FS, (androidx.compose.runtime.FjjWA4N) objSgXstV3, xR9Xco, sFMiYaMK94T, 4544);
            sFMiYaMK94T = sFMiYaMK94T;
            androidx.compose.ui.layout.PGzD6265.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR, false, new SFMiYa(xR9Xco), 1, null), androidx.compose.runtime.internal.RFQ3AA8.aXYSYCVY(sFMiYaMK94T, -819894182, true, new U080F(bv3FS, 6, (Function0) pairOsx7Pl0E.component2(), timeline, jqavhD3penA, i10, strMyMyVU, z10, fEszJ2B0a5, context, lNd998w, fEszJ2B0a, fEszJ2B0a2, fEszJ2B0a3, fEszJ2B0a4, aAnYcst)), (androidx.compose.ui.layout.UvR31Td) pairOsx7Pl0E.component1(), sFMiYaMK94T, 48, 0);
            sFMiYaMK94T.bzHsCEa();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.postpaymentsdk.view.custom.UjGBKKw
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ZTkvew3.rtsRj(timeline, lNd998w, z10, aAnYcst, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit jdF33N(List list, Zk.LNd998w lNd998w, net.one97.paytm.postpaymentsdk.util.AAnYcst aAnYcst, androidx.compose.foundation.lazy.LksRT6 LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyColumn.rjljd6i(list.size(), null, new VI3TfJlk(list), androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1091073711, true, new Gyx10a(list, lNd998w, list.size() - 1, aAnYcst)));
        return Unit.INSTANCE;
    }

    public static final Unit mK94T(net.one97.paytm.postpaymentsdk.util.AAnYcst aAnYcst, TxnReferenceInfo txnReferenceInfo) {
        aAnYcst.qLLw0g(txnReferenceInfo.getUmnNo());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:132:0x078a  */
    /* JADX WARN: Code duplicated, block: B:134:0x0794  */
    /* JADX WARN: Code duplicated, block: B:135:0x07a6  */
    /* JADX WARN: Code duplicated, block: B:147:0x07a8 A[SYNTHETIC] */
    public static final void mTWLV(final InternationalTxnDetails internationalDetaiils, final TxnMeta txnMetadata, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        int i12;
        String str;
        int i13;
        String str2;
        androidx.compose.ui.JQAVH.MY3jR mY3jR;
        String str3;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.ui.JQAVH.MY3jR mY3jR2;
        androidx.compose.ui.JQAVH.MY3jR mY3jR3;
        int i14;
        String str4;
        int i15;
        int i16 = 1;
        Intrinsics.checkNotNullParameter(internationalDetaiils, "internationalDetaiils");
        Intrinsics.checkNotNullParameter(txnMetadata, "txnMetadata");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(470478923);
        int i17 = (i10 & 6) == 0 ? (sFMiYaMK94T.aNB31q(internationalDetaiils) ? 4 : 2) | i10 : i10;
        if ((i10 & 48) == 0) {
            i17 |= sFMiYaMK94T.aNB31q(txnMetadata) ? 32 : 16;
        }
        if ((i17 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(470478923, i17, -1, "net.one97.paytm.postpaymentsdk.view.custom.RenderInternationalDetailsLayout (ComposeViews.kt:528)");
            }
            Context context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            String header = txnMetadata.getHeader();
            if (header == null) {
                header = "";
            }
            androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl = androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K(), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(p205gl.O5Z56VT6.eszJ2B0a.kOOHmYh(context)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null);
            androidx.compose.ui.JQAVH.MY3jR mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.material.HTDmd.aXYSYCVY(header, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(mY3jR4, "net.one97.paytm:id/textViewInternationalDetailsHeader"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3IvfTYNl, sFMiYaMK94T, 48, 0, 65532);
            sFMiYaMK94T = sFMiYaMK94T;
            int i18 = 0;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR4, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_16dp, sFMiYaMK94T, 0)), "net.one97.paytm:id/spacerInternationalDetailsHeader"), sFMiYaMK94T, 0);
            List paymentDetails = internationalDetaiils.getPaymentDetails();
            Object obj = null;
            Integer numValueOf = paymentDetails != null ? Integer.valueOf(CollectionsKt.getLastIndex(paymentDetails)) : null;
            List paymentDetails2 = internationalDetaiils.getPaymentDetails();
            sFMiYaMK94T.rJCQt16(-609097995);
            float f10 = 0.0f;
            if (paymentDetails2 == null) {
                i11 = 1;
                i12 = 0;
            } else {
                int i19 = 0;
                for (Object obj2 : paymentDetails2) {
                    int i20 = i19 + 1;
                    if (i19 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    PairDetails pairDetails = (PairDetails) obj2;
                    androidx.compose.ui.JQAVH.MY3jR mY3jR5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR5, f10, i16, obj), "net.one97.paytm:id/rowInternationalDetails");
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 48);
                    int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, i18);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR6 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    Function0 function0EszJ2B0a = mY3jR6.eszJ2B0a();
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
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR6.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR6.dUI84());
                    Function2 function2AXYSYCVY = mY3jR6.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR6.osx7Pl0E());
                    androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                    String field = pairDetails.getField();
                    if (field == null) {
                        field = "";
                    }
                    androidx.compose.ui.text.ZTkvew3 zTkvew3BsO5Vo = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).bsO5Vo();
                    p205gl.O5Z56VT6 o5z56vt6 = p205gl.O5Z56VT6.eszJ2B0a;
                    androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl2 = androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3BsO5Vo, androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.kOOHmYh(context)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null);
                    int i21 = i19;
                    androidx.compose.runtime.SFMiYa sFMiYa3 = sFMiYaMK94T;
                    Integer num = numValueOf;
                    int i22 = i16;
                    androidx.compose.material.HTDmd.aXYSYCVY(field, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(mY3jR5, "net.one97.paytm:id/textViewInternationalDetailsField"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3IvfTYNl2, sFMiYa3, 48, 0, 65532);
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, mY3jR5, 1.0f, false, 2, null), sFMiYa3, 0);
                    String value = pairDetails.getValue();
                    if (value == null) {
                        value = "";
                    }
                    androidx.compose.material.HTDmd.aXYSYCVY(value, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(mY3jR5, "net.one97.paytm:id/textViewInternationalDetailsValue"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYa3.gA0EO(Xc.XbU7b.uYRSwDm())).bsO5Vo(), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.kOOHmYh(context)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYa3, 48, 0, 65532);
                    sFMiYaMK94T = sFMiYa3;
                    sFMiYaMK94T.dUI84();
                    sFMiYaMK94T.rJCQt16(-609066443);
                    if (num == null || num.intValue() != i21) {
                        androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR5, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_20dp, sFMiYaMK94T, 0)), "net.one97.paytm:id/spacerInternationalDetailsField"), sFMiYaMK94T, 0);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    i18 = 0;
                    i19 = i20;
                    i16 = i22;
                    numValueOf = num;
                    obj = null;
                    f10 = 0.0f;
                }
                i11 = i16;
                i12 = i18;
                Unit unit = Unit.INSTANCE;
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH.MY3jR mY3jR7 = androidx.compose.ui.JQAVH.eszJ2B0a;
            int i23 = Sk.RFQ3AA8.dimen_5dp;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR7, yse280u.XbU7b.eszJ2B0a(i23, sFMiYaMK94T, i12)), "net.one97.paytm:id/spacerInternationalDetails"), sFMiYaMK94T, i12);
            androidx.compose.material.LksRT6.eszJ2B0a(null, androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(p205gl.O5Z56VT6.eszJ2B0a.jAM6dcNA(context)), fxz8mb.GU39Hcg.qLLw0g((float) 0.5d), 0.0f, sFMiYaMK94T, 384, 9);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR7, yse280u.XbU7b.eszJ2B0a(i23, sFMiYaMK94T, i12)), "net.one97.paytm:id/spacerInternationalDetailsDivider"), sFMiYaMK94T, i12);
            List convertedDetails = internationalDetaiils.getConvertedDetails();
            Integer numValueOf2 = convertedDetails != null ? Integer.valueOf(CollectionsKt.getLastIndex(convertedDetails)) : null;
            List convertedDetails2 = internationalDetaiils.getConvertedDetails();
            sFMiYaMK94T.rJCQt16(-609041906);
            String str5 = "net.one97.paytm:id/spacerInternationalDetailsConvertedValue";
            if (convertedDetails2 == null) {
                str = "net.one97.paytm:id/spacerInternationalDetailsConvertedValue";
            } else {
                int i24 = i12;
                for (Object obj3 : convertedDetails2) {
                    int i25 = i24 + 1;
                    if (i24 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    PairDetails pairDetails2 = (PairDetails) obj3;
                    androidx.compose.ui.JQAVH.MY3jR mY3jR8 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR8, 0.0f, i11, null), "net.one97.paytm:id/rowInternationalDetailsConverted");
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 48);
                    int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, i12);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a2);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR9 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    Function0 function0EszJ2B0a2 = mY3jR9.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY2, mY3jR9.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR9.dUI84());
                    Function2 function2AXYSYCVY2 = mY3jR9.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR9.osx7Pl0E());
                    androidx.compose.foundation.layout.BcXKTU bcXKTU2 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                    String field2 = pairDetails2.getField();
                    if (field2 == null || !StringsKt.equals(field2, "Conversion Rate", true)) {
                        i13 = i24;
                        str2 = str5;
                        mY3jR = mY3jR8;
                        str3 = "Conversion Rate";
                        sFMiYaMK94T.rJCQt16(52963575);
                        String field3 = pairDetails2.getField();
                        if (field3 == null) {
                            field3 = "";
                        }
                        androidx.compose.runtime.SFMiYa sFMiYa4 = sFMiYaMK94T;
                        androidx.compose.material.HTDmd.aXYSYCVY(field3, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(mY3jR, "net.one97.paytm:id/textViewInternationalDetailsConvertedField"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(p205gl.O5Z56VT6.eszJ2B0a.kOOHmYh(context)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYa4, 48, 0, 65532);
                        sFMiYa2 = sFMiYa4;
                        sFMiYa2.uYRSwDm();
                    } else {
                        sFMiYaMK94T.rJCQt16(52540177);
                        String str6 = pairDetails2.getField() + ": ";
                        if (str6 == null) {
                            str6 = "";
                        }
                        androidx.compose.runtime.SFMiYa sFMiYa5 = sFMiYaMK94T;
                        i13 = i24;
                        mY3jR = mY3jR8;
                        str3 = "Conversion Rate";
                        str2 = str5;
                        androidx.compose.material.HTDmd.aXYSYCVY(str6, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(mY3jR8, "net.one97.paytm:id/textViewInternationalDetailsConvertedField"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(p205gl.O5Z56VT6.eszJ2B0a.bzHsCEa(context)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYa5, 48, 0, 65532);
                        sFMiYa2 = sFMiYa5;
                        sFMiYa2.uYRSwDm();
                    }
                    sFMiYa2.rJCQt16(694458253);
                    String field4 = pairDetails2.getField();
                    if (field4 == null || StringsKt.equals(field4, str3, true)) {
                        mY3jR2 = mY3jR;
                    } else {
                        androidx.compose.ui.JQAVH.MY3jR mY3jR10 = mY3jR;
                        mY3jR2 = mY3jR10;
                        androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU2, mY3jR10, 1.0f, false, 2, null), "net.one97.paytm:id/spacerInternationalDetailsConverted"), sFMiYa2, 0);
                    }
                    sFMiYa2.uYRSwDm();
                    String field5 = pairDetails2.getField();
                    if (field5 == null || !StringsKt.equals(field5, str3, true)) {
                        mY3jR3 = mY3jR2;
                        sFMiYa2.rJCQt16(54057751);
                        String value2 = pairDetails2.getValue();
                        if (value2 == null) {
                            value2 = "";
                        }
                        androidx.compose.runtime.SFMiYa sFMiYa6 = sFMiYa2;
                        androidx.compose.material.HTDmd.aXYSYCVY(value2, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(mY3jR3, "net.one97.paytm:id/textViewInternationalDetailsConvertedValue"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(p205gl.O5Z56VT6.eszJ2B0a.kOOHmYh(context)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYa6, 48, 0, 65532);
                        sFMiYaMK94T = sFMiYa6;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        sFMiYa2.rJCQt16(53628215);
                        String value3 = pairDetails2.getValue();
                        if (value3 == null) {
                            value3 = "";
                        }
                        androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl3 = androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(p205gl.O5Z56VT6.eszJ2B0a.bzHsCEa(context)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null);
                        androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(mY3jR2, "net.one97.paytm:id/textViewInternationalDetailsConvertedValue");
                        androidx.compose.runtime.SFMiYa sFMiYa7 = sFMiYa2;
                        androidx.compose.ui.JQAVH.MY3jR mY3jR11 = mY3jR2;
                        String str7 = value3;
                        mY3jR3 = mY3jR11;
                        androidx.compose.material.HTDmd.aXYSYCVY(str7, jqavhEszJ2B0a3, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3IvfTYNl3, sFMiYa7, 48, 0, 65532);
                        sFMiYaMK94T = sFMiYa7;
                        sFMiYaMK94T.uYRSwDm();
                    }
                    sFMiYaMK94T.dUI84();
                    sFMiYaMK94T.rJCQt16(-608972111);
                    if (numValueOf2 == 0) {
                        i14 = i13;
                    } else {
                        i14 = i13;
                        if (numValueOf2.intValue() == i14) {
                            str4 = str2;
                            i15 = 0;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(-608965962);
                        if (numValueOf2 != 0) {
                            i11 = 1;
                            if (i14 == numValueOf2.intValue() - 1) {
                                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR3, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_8dp, sFMiYaMK94T, i15)), "net.one97.paytm:id/spacerInternationalDetailsConverted"), sFMiYaMK94T, i15);
                            }
                        } else {
                            i11 = 1;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        numValueOf2 = numValueOf2;
                        str5 = str4;
                        i24 = i25;
                        i12 = 0;
                    }
                    i15 = 0;
                    str4 = str2;
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR3, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_4dp, sFMiYaMK94T, 0)), str4), sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-608965962);
                    if (numValueOf2 != 0) {
                        i11 = 1;
                        if (i14 == numValueOf2.intValue() - 1) {
                            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR3, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_8dp, sFMiYaMK94T, i15)), "net.one97.paytm:id/spacerInternationalDetailsConverted"), sFMiYaMK94T, i15);
                        }
                    } else {
                        i11 = 1;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    numValueOf2 = numValueOf2;
                    str5 = str4;
                    i24 = i25;
                    i12 = 0;
                }
                str = str5;
                Unit unit2 = Unit.INSTANCE;
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH.MY3jR mY3jR12 = androidx.compose.ui.JQAVH.eszJ2B0a;
            int i26 = Sk.RFQ3AA8.dimen_23dp;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR12, yse280u.XbU7b.eszJ2B0a(i26, sFMiYaMK94T, 0)), str), sFMiYaMK94T, 0);
            AfGFIA.m7KrVcu(sFMiYaMK94T, 0);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR12, yse280u.XbU7b.eszJ2B0a(i26, sFMiYaMK94T, 0)), "net.one97.paytm:id/spacerInternationalDetailsDashedLine"), sFMiYaMK94T, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.postpaymentsdk.view.custom.I1KGSb0S
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    return ZTkvew3.rJCQt16(internationalDetaiils, txnMetadata, i10, (androidx.compose.runtime.SFMiYa) obj4, ((Integer) obj5).intValue());
                }
            });
        }
    }

    public static final String myMyVU(Timeline timeline, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        String strAXYSYCVY;
        sFMiYa.rJCQt16(-314416609);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-314416609, i10, -1, "net.one97.paytm.postpaymentsdk.view.custom.timelineNodeIconContentDescription (ComposeViews.kt:488)");
        }
        if (StringsKt.trim((CharSequence) timeline.getTitle()).toString().length() > 0) {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return "";
        }
        TimeLineNodeStatus nodeStatusRes = timeline.getNodeStatusRes();
        int i11 = nodeStatusRes != null ? NUIvmoc.eszJ2B0a[nodeStatusRes.ordinal()] : -1;
        if (i11 == 1) {
            sFMiYa.rJCQt16(979826201);
            strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(Sk.GU39Hcg.pps_timeline_status_success, sFMiYa, 0);
            sFMiYa.uYRSwDm();
        } else if (i11 == 2) {
            sFMiYa.rJCQt16(979829080);
            strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(Sk.GU39Hcg.pps_timeline_status_failed, sFMiYa, 0);
            sFMiYa.uYRSwDm();
        } else if (i11 == 3) {
            sFMiYa.rJCQt16(979831961);
            strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(Sk.GU39Hcg.pps_timeline_status_pending, sFMiYa, 0);
            sFMiYa.uYRSwDm();
        } else if (i11 != 4) {
            sFMiYa.rJCQt16(979837081);
            strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(Sk.GU39Hcg.pps_timeline_status_pending, sFMiYa, 0);
            sFMiYa.uYRSwDm();
        } else {
            sFMiYa.rJCQt16(979834842);
            strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(Sk.GU39Hcg.pps_timeline_status_upcoming, sFMiYa, 0);
            sFMiYa.uYRSwDm();
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return strAXYSYCVY;
    }

    public static final Unit n84TFkA9(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit nyeBEo(TxnMeta txnMeta, String str, Zk.LNd998w lNd998w, InternationalTxnDetails internationalTxnDetails, net.one97.paytm.postpaymentsdk.util.AAnYcst aAnYcst, String str2, boolean z10, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        sMxPLer(txnMeta, str, lNd998w, internationalTxnDetails, aAnYcst, str2, z10, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final void oyaOvpOs(String testTag, final String text, final androidx.compose.ui.text.ZTkvew3 textStyle, Function0 onCopy, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        String str;
        final Function0 function0;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        Intrinsics.checkNotNullParameter(testTag, "testTag");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(textStyle, "textStyle");
        Intrinsics.checkNotNullParameter(onCopy, "onCopy");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1751381200);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(testTag) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(text) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(textStyle) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onCopy) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 1171) == 1170 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            function0 = onCopy;
            str = testTag;
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1751381200, i11, -1, "net.one97.paytm.postpaymentsdk.view.custom.TextWithCopy (ComposeViews.kt:197)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.CWlPQz9u.aXYSYCVY(mY3jR, androidx.compose.foundation.layout.FsJiNjAN.Max), testTag + "rowReferenceNo");
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.yxejkub(yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_10dp, sFMiYaMK94T, 0)), androidx.compose.ui.RFQ3AA8.eszJ2B0a.q1ORKN(), sFMiYaMK94T, 0);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            androidx.compose.material.HTDmd.aXYSYCVY(text, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(androidx.compose.foundation.layout.BcXKTU.eszJ2B0a, mY3jR, 1.0f, false, 2, null), testTag), 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, textStyle, sFMiYaMK94T, (i11 >> 3) & 14, ((i11 << 12) & 3670016) | 3120, 55292);
            androidx.compose.ui.JQAVH jqavhGA0EO = androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR, null, false, 3, null);
            StringBuilder sb2 = new StringBuilder();
            str = testTag;
            sb2.append(str);
            sb2.append("CopyCta");
            androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(jqavhGA0EO, sb2.toString());
            sFMiYaMK94T.rJCQt16(-1878934215);
            boolean z10 = (i11 & 7168) == 2048;
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                function0 = onCopy;
                objSgXstV = new Function0() { // from class: net.one97.paytm.postpaymentsdk.view.custom.CWlPQz9u
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ZTkvew3.n84TFkA9(function0);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                function0 = onCopy;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.material.HTDmd.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(Sk.GU39Hcg.copy, sFMiYaMK94T, 0), androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhEszJ2B0a2, false, null, null, (Function0) objSgXstV, 7, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).n84TFkA9(), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(p205gl.O5Z56VT6.eszJ2B0a.htsFy((Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84()))), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYa2, 0, 0, 65532);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            final String str2 = str;
            final Function0 function1 = function0;
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.postpaymentsdk.view.custom.BgOcqi
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ZTkvew3.bsO5Vo(str2, text, textStyle, function1, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit rJCQt16(InternationalTxnDetails internationalTxnDetails, TxnMeta txnMeta, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        mTWLV(internationalTxnDetails, txnMeta, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit rtsRj(Timeline timeline, Zk.LNd998w lNd998w, boolean z10, net.one97.paytm.postpaymentsdk.util.AAnYcst aAnYcst, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        jAM6dcNA(timeline, lNd998w, z10, aAnYcst, i10, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i11 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0235  */
    /* JADX WARN: Code duplicated, block: B:104:0x0252  */
    /* JADX WARN: Code duplicated, block: B:107:0x0320  */
    /* JADX WARN: Code duplicated, block: B:113:0x032d  */
    /* JADX WARN: Code duplicated, block: B:116:0x0334  */
    /* JADX WARN: Code duplicated, block: B:118:0x033a  */
    /* JADX WARN: Code duplicated, block: B:121:0x039d  */
    /* JADX WARN: Code duplicated, block: B:123:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:127:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:130:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:132:0x042e  */
    /* JADX WARN: Code duplicated, block: B:138:0x043b  */
    /* JADX WARN: Code duplicated, block: B:141:0x044a  */
    /* JADX WARN: Code duplicated, block: B:143:0x0450  */
    /* JADX WARN: Code duplicated, block: B:145:0x047d  */
    /* JADX WARN: Code duplicated, block: B:148:0x0493  */
    /* JADX WARN: Code duplicated, block: B:152:0x049c  */
    /* JADX WARN: Code duplicated, block: B:154:0x049f  */
    /* JADX WARN: Code duplicated, block: B:156:0x0510  */
    /* JADX WARN: Code duplicated, block: B:163:0x051f  */
    /* JADX WARN: Code duplicated, block: B:166:0x052c  */
    /* JADX WARN: Code duplicated, block: B:168:0x0532  */
    /* JADX WARN: Code duplicated, block: B:170:0x0547  */
    /* JADX WARN: Code duplicated, block: B:173:0x0552  */
    /* JADX WARN: Code duplicated, block: B:177:0x055b  */
    /* JADX WARN: Code duplicated, block: B:179:0x055e  */
    /* JADX WARN: Code duplicated, block: B:180:0x05e6  */
    /* JADX WARN: Code duplicated, block: B:184:0x05f5  */
    /* JADX WARN: Code duplicated, block: B:188:0x06c6  */
    /* JADX WARN: Code duplicated, block: B:192:0x06da  */
    /* JADX WARN: Code duplicated, block: B:196:0x06f8  */
    /* JADX WARN: Code duplicated, block: B:199:0x0715  */
    /* JADX WARN: Code duplicated, block: B:208:0x072a  */
    /* JADX WARN: Code duplicated, block: B:210:0x072d  */
    /* JADX WARN: Code duplicated, block: B:211:0x07e3  */
    /* JADX WARN: Code duplicated, block: B:214:0x07f1  */
    /* JADX WARN: Code duplicated, block: B:218:0x07fe  */
    /* JADX WARN: Code duplicated, block: B:220:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0058  */
    /* JADX WARN: Code duplicated, block: B:27:0x005b  */
    /* JADX WARN: Code duplicated, block: B:29:0x005f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0065  */
    /* JADX WARN: Code duplicated, block: B:32:0x0068  */
    /* JADX WARN: Code duplicated, block: B:36:0x006f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0072  */
    /* JADX WARN: Code duplicated, block: B:39:0x0076  */
    /* JADX WARN: Code duplicated, block: B:41:0x007c  */
    /* JADX WARN: Code duplicated, block: B:42:0x007f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0089  */
    /* JADX WARN: Code duplicated, block: B:48:0x008d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0091  */
    /* JADX WARN: Code duplicated, block: B:52:0x0095  */
    /* JADX WARN: Code duplicated, block: B:53:0x009a  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00be  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:77:0x012d  */
    /* JADX WARN: Code duplicated, block: B:80:0x0172  */
    /* JADX WARN: Code duplicated, block: B:83:0x017e  */
    /* JADX WARN: Code duplicated, block: B:84:0x0182  */
    /* JADX WARN: Code duplicated, block: B:87:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:89:0x01af  */
    /* JADX WARN: Code duplicated, block: B:92:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:95:0x0204  */
    /* JADX WARN: Code duplicated, block: B:96:0x0208  */
    /* JADX WARN: Code duplicated, block: B:99:0x0227  */
    /* JADX WARN: Instruction removed from duplicated block: B:130:0x03bb, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:154:0x049f, please report this as an issue */
    public static final void sMxPLer(final TxnMeta txnMetadata, String str, final Zk.LNd998w lNd998w, final InternationalTxnDetails internationalTxnDetails, final net.one97.paytm.postpaymentsdk.util.AAnYcst communicator, final String str2, boolean z10, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        String str3;
        int i13;
        int i14;
        boolean zANB31q;
        int i15;
        int i16;
        String str4;
        boolean z11;
        Context context;
        androidx.compose.ui.JQAVH.MY3jR mY3jR;
        p205gl.O5Z56VT6 o5z56vt6;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR2;
        String str5;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        String header;
        int i17;
        int i18;
        boolean z12;
        Object objSgXstV2;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        ConvenienceFeeDetails convenienceFeeDetails;
        ArrayList timeLine;
        TxnReferenceInfo txnReferenceInfo;
        boolean z13;
        androidx.compose.runtime.SFMiYa sFMiYa3;
        final String str6;
        final boolean z14;
        String referenceSecondDescription;
        final TxnReferenceInfo txnReferenceInfo2;
        String umnNo;
        boolean z15;
        TxnReferenceInfo txnReferenceInfo3;
        int i19;
        String referenceNo;
        boolean z16;
        final TxnReferenceInfo txnReferenceInfo4;
        String referenceDescription;
        boolean z17;
        boolean z18;
        boolean zANB31q2;
        Object objSgXstV3;
        boolean z19;
        boolean zANB31q3;
        Object objSgXstV4;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(txnMetadata, "txnMetadata");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1952348611);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.aNB31q(txnMetadata) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i20 = i11 & 2;
        if (i20 == 0) {
            if ((i10 & 48) == 0) {
                str3 = str;
                i12 |= sFMiYaMK94T.mTWLV(str3) ? 32 : 16;
            }
            if ((i11 & 4) != 0) {
                i12 |= 384;
            } else if ((i10 & 384) == 0) {
                if (sFMiYaMK94T.mTWLV(lNd998w)) {
                    i13 = 256;
                } else {
                    i13 = 128;
                }
                i12 |= i13;
            }
            if ((i11 & 8) != 0) {
                i12 |= 3072;
            } else if ((i10 & 3072) == 0) {
                if (sFMiYaMK94T.aNB31q(internationalTxnDetails)) {
                    i14 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i14 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i14;
            }
            if ((i11 & 16) != 0) {
                i12 |= 24576;
            } else if ((i10 & 24576) == 0) {
                if ((i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) == 0) {
                    zANB31q = sFMiYaMK94T.mTWLV(communicator);
                } else {
                    zANB31q = sFMiYaMK94T.aNB31q(communicator);
                }
                if (zANB31q) {
                    i15 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i15 = 8192;
                }
                i12 |= i15;
            }
            i16 = i12;
            if ((i16 & 9363) == 9362 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i20 != 0) {
                    str4 = null;
                } else {
                    str4 = str3;
                }
                if ((i11 & 64) != 0) {
                    z11 = false;
                } else {
                    z11 = z10;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1952348611, i16, -1, "net.one97.paytm.postpaymentsdk.view.custom.TimeLineView (ComposeViews.kt:82)");
                }
                context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
                o5z56vt6 = p205gl.O5Z56VT6.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhOZ7qYn, androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.m7KrVcu(context)), r11p5ikb.GU39Hcg.zDWsfFRp(5, 5, 0, 0, 12, null));
                int i21 = Sk.RFQ3AA8.dimen_15dp;
                float fEszJ2B0a = yse280u.XbU7b.eszJ2B0a(i21, sFMiYaMK94T, 0);
                int i22 = Sk.RFQ3AA8.dimen_24dp;
                androidx.compose.ui.JQAVH jqavhQLLw0g = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(jqavhELbhX59K, fEszJ2B0a, yse280u.XbU7b.eszJ2B0a(i22, sFMiYaMK94T, 0));
                sFMiYaMK94T.rJCQt16(-1447031030);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR2 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR2.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: net.one97.paytm.postpaymentsdk.view.custom.RNKsLmd
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ZTkvew3.c1pvtY((androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                str5 = str4;
                androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQLLw0g, false, (Function1) objSgXstV, 1, null), "net.one97.paytm:id/linearLayoutTimeline");
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = n1vNRFSd.oZ7qYn();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR3 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, mY3jR3.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR4 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR4.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR4.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR4.dUI84());
                function2AXYSYCVY = mY3jR4.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR4.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt7 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), "net.one97.paytm:id/rowHeader");
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR3.rjljd6i(), sFMiYaMK94T, 48);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a2);
                function0EszJ2B0a2 = mY3jR4.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR4.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR4.dUI84());
                function2AXYSYCVY2 = mY3jR4.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR4.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                header = txnMetadata.getHeader();
                if (header == null) {
                    header = "";
                }
                i17 = i21;
                AfGFIA.yiLiUsMh(header, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(mY3jR, "net.one97.paytm:id/textViewHeader"), androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eImdmIyv(), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.kOOHmYh(context)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), false, 0, 0, null, null, 0L, 0, null, sFMiYaMK94T, 48, 0, 2040);
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, mY3jR, 1.0f, false, 2, null), sFMiYaMK94T, 0);
                androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.dismiss, sFMiYaMK94T, 0);
                androidx.compose.ui.graphics.CpUzy cpUzyAXYSYCVY = androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.jdF33N(context)), 0, 2, null);
                String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(Sk.GU39Hcg.pps_close_cta_title, sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH jqavhJAM6dcNA = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_32dp, sFMiYaMK94T, 0));
                sFMiYaMK94T.rJCQt16(-1143795850);
                i18 = i16 & 57344;
                if (i18 != 16384 || ((i16 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 && sFMiYaMK94T.aNB31q(communicator))) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z12 || objSgXstV2 == mY3jR2.eszJ2B0a()) {
                    objSgXstV2 = new Function0() { // from class: net.one97.paytm.postpaymentsdk.view.custom.UvR31Td
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ZTkvew3.eImdmIyv(communicator);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K, strAXYSYCVY, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhJAM6dcNA, true, null, null, (Function0) objSgXstV2, 6, null), "net.one97.paytm:id/imageViewClose"), mY3jR3.osx7Pl0E(), null, 0.0f, cpUzyAXYSYCVY, sFMiYaMK94T, 3072, 48);
                sFMiYa2 = sFMiYaMK94T;
                sFMiYa2.dUI84();
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(i17, sFMiYa2, 0)), "net.one97.paytm:id/spacerHeader"), sFMiYa2, 0);
                sFMiYa2.rJCQt16(589007134);
                if (txnMetadata.getTxnReferenceInfo() != null) {
                    txnReferenceInfo2 = txnMetadata.getTxnReferenceInfo();
                    sFMiYa2.rJCQt16(589010270);
                    umnNo = txnReferenceInfo2.getUmnNo();
                    if (umnNo != null || StringsKt.isBlank(umnNo)) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    if (z15) {
                        txnReferenceInfo3 = txnReferenceInfo2;
                        i19 = i18;
                    } else {
                        String str7 = txnReferenceInfo2.getUmnLabel() + " " + txnReferenceInfo2.getUmnNo();
                        androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl = androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K(), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.kOOHmYh(context)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null);
                        sFMiYa2.rJCQt16(589019399);
                        i19 = i18;
                        if (i19 != 16384 || ((i16 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 && sFMiYa2.aNB31q(communicator))) {
                            z19 = true;
                        } else {
                            z19 = false;
                        }
                        zANB31q3 = z19 | sFMiYa2.aNB31q(txnReferenceInfo2);
                        objSgXstV4 = sFMiYa2.sgXstV();
                        if (zANB31q3 || objSgXstV4 == mY3jR2.eszJ2B0a()) {
                            objSgXstV4 = new Function0() { // from class: net.one97.paytm.postpaymentsdk.view.custom.O0DWnU
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ZTkvew3.mK94T(communicator, txnReferenceInfo2);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV4);
                        }
                        sFMiYa2.uYRSwDm();
                        txnReferenceInfo3 = txnReferenceInfo2;
                        oyaOvpOs("net.one97.paytm:id/textViewUMNNo", str7, zTkvew3IvfTYNl, (Function0) objSgXstV4, sFMiYa2, 6);
                        androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_10dp, sFMiYa2, 0)), sFMiYa2, 0);
                    }
                    sFMiYa2.uYRSwDm();
                    sFMiYa2.rJCQt16(589026589);
                    referenceNo = txnReferenceInfo3.getReferenceNo();
                    if (referenceNo != null || StringsKt.isBlank(referenceNo)) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    if (z16) {
                        txnReferenceInfo4 = txnReferenceInfo3;
                    } else {
                        String str8 = txnReferenceInfo3.getReferenceLabel() + " " + txnReferenceInfo3.getReferenceNo();
                        androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl2 = androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K(), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.kOOHmYh(context)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null);
                        sFMiYa2.rJCQt16(589036557);
                        if (i19 != 16384 || ((i16 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 && sFMiYa2.aNB31q(communicator))) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        txnReferenceInfo4 = txnReferenceInfo3;
                        zANB31q2 = sFMiYa2.aNB31q(txnReferenceInfo4) | z18;
                        objSgXstV3 = sFMiYa2.sgXstV();
                        if (zANB31q2 || objSgXstV3 == mY3jR2.eszJ2B0a()) {
                            objSgXstV3 = new Function0() { // from class: net.one97.paytm.postpaymentsdk.view.custom.QLaNltKD
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ZTkvew3.eTQUrp(communicator, txnReferenceInfo4);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV3);
                        }
                        sFMiYa2.uYRSwDm();
                        oyaOvpOs("net.one97.paytm:id/textViewReferenceNo", str8, zTkvew3IvfTYNl2, (Function0) objSgXstV3, sFMiYa2, 6);
                    }
                    sFMiYa2.uYRSwDm();
                    referenceDescription = txnReferenceInfo4.getReferenceDescription();
                    if (referenceDescription != null || StringsKt.isBlank(referenceDescription)) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    if (!z17) {
                        androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_10dp, sFMiYa2, 0)), "net.one97.paytm:id/spacerReferenceNo"), sFMiYa2, 0);
                        AfGFIA.yiLiUsMh(txnReferenceInfo4.getReferenceDescription(), androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(mY3jR, "net.one97.paytm:id/textViewReferenceDescription"), androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a(), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.kOOHmYh(context)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, fxz8mb.XR9Xco.zDWsfFRp(1.5d), null, null, null, 0, 0, null, 16646142, null), false, 0, 0, null, null, 0L, 0, null, sFMiYa2, 48, 0, 2040);
                        sFMiYa2 = sFMiYa2;
                    }
                } else {
                    i17 = i17;
                }
                sFMiYa2.uYRSwDm();
                sFMiYa2.rJCQt16(589063598);
                if (str5 != null) {
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_20dp, sFMiYa2, 0)), "net.one97.paytm:id/spacerReferenceDescription"), sFMiYa2, 0);
                    androidx.compose.runtime.SFMiYa sFMiYa4 = sFMiYa2;
                    androidx.compose.material.HTDmd.aXYSYCVY(str5, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(mY3jR, "net.one97.paytm:id/textViewDate"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.bzHsCEa(context)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, AfGFIA.asrpyB(Sk.RFQ3AA8.dimen_2sp, sFMiYa2, 0), null, null, null, 0, 0, null, 16646142, null), sFMiYa4, 48, 0, 65532);
                    str5 = str5;
                    sFMiYa2 = sFMiYa4;
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(i22, sFMiYa2, 0)), "net.one97.paytm:id/spacerDate"), sFMiYa2, 0);
                AfGFIA.m7KrVcu(sFMiYa2, 0);
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(i22, sFMiYa2, 0)), "net.one97.paytm:id/spacerDashedLine"), sFMiYa2, 0);
                convenienceFeeDetails = txnMetadata.getConvenienceFeeDetails();
                sFMiYa2.rJCQt16(589091295);
                if (convenienceFeeDetails != null) {
                    uYRSwDm(convenienceFeeDetails, sFMiYa2, 0);
                    communicator.osx7Pl0E();
                    Unit unit = Unit.INSTANCE;
                }
                sFMiYa2.uYRSwDm();
                sFMiYa2.rJCQt16(589095990);
                if (internationalTxnDetails != null) {
                    mTWLV(internationalTxnDetails, txnMetadata, sFMiYa2, ((i16 >> 9) & 14) | ((i16 << 3) & 112));
                    Unit unit2 = Unit.INSTANCE;
                }
                sFMiYa2.uYRSwDm();
                timeLine = txnMetadata.getTimeLine();
                sFMiYa2.rJCQt16(589099353);
                if (timeLine != null) {
                    wtGiK9b(timeLine, lNd998w, communicator, sFMiYa2, ((i16 >> 3) & 112) | ((i16 >> 6) & 896));
                    Unit unit3 = Unit.INSTANCE;
                }
                sFMiYa2.uYRSwDm();
                sFMiYa2.rJCQt16(589102178);
                txnReferenceInfo = txnMetadata.getTxnReferenceInfo();
                if (txnReferenceInfo != null || (referenceSecondDescription = txnReferenceInfo.getReferenceSecondDescription()) == null) {
                    z13 = false;
                } else {
                    if (referenceSecondDescription.length() > 0) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                }
                if (z13) {
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(i17, sFMiYa2, 0)), "net.one97.paytm:id/spacerTimeline"), sFMiYa2, 0);
                    AfGFIA.m7KrVcu(sFMiYa2, 0);
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_16dp, sFMiYa2, 0)), "net.one97.paytm:id/spacerDashedLineThree"), sFMiYa2, 0);
                    sFMiYa3 = sFMiYa2;
                    AfGFIA.yiLiUsMh(txnMetadata.getTxnReferenceInfo().getReferenceSecondDescription(), androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(mY3jR, "net.one97.paytm:id/textViewReferenceSecondDescription"), androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.kOOHmYh(context)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, fxz8mb.XR9Xco.zDWsfFRp(1.5d), null, null, new androidx.compose.ui.text.style.GU39Hcg(androidx.compose.ui.text.style.GU39Hcg.MY3jR.eszJ2B0a.eszJ2B0a(), androidx.compose.ui.text.style.GU39Hcg.RFQ3AA8.eszJ2B0a.aXYSYCVY(), null), 0, 0, null, 15597566, null), false, 0, 0, null, null, AfGFIA.asrpyB(Sk.RFQ3AA8.dimen_14sp, sFMiYa2, 0), 0, null, sFMiYa3, 48, 0, 1784);
                } else {
                    sFMiYa3 = sFMiYa2;
                }
                sFMiYa3.uYRSwDm();
                sFMiYa3.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                str6 = str5;
                z14 = z11;
            } else {
                sFMiYaMK94T.qLLw0g();
                z14 = z10;
                str6 = str3;
                sFMiYa3 = sFMiYaMK94T;
            }
            oTtpwHNyeBEo = sFMiYa3.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.postpaymentsdk.view.custom.YcaGN
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ZTkvew3.nyeBEo(txnMetadata, str6, lNd998w, internationalTxnDetails, communicator, str2, z14, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 48;
        str3 = str;
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            if (sFMiYaMK94T.mTWLV(lNd998w)) {
                i13 = 256;
            } else {
                i13 = 128;
            }
            i12 |= i13;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            if (sFMiYaMK94T.aNB31q(internationalTxnDetails)) {
                i14 = EmiUtil.EMI_PLAN_REQUEST_CODE;
            } else {
                i14 = RedirectTrail.MAX_SERIALIZED_LEN;
            }
            i12 |= i14;
        }
        if ((i11 & 16) != 0) {
            i12 |= 24576;
        } else if ((i10 & 24576) == 0) {
            if ((i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) == 0) {
                zANB31q = sFMiYaMK94T.mTWLV(communicator);
            } else {
                zANB31q = sFMiYaMK94T.aNB31q(communicator);
            }
            if (zANB31q) {
                i15 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
            } else {
                i15 = 8192;
            }
            i12 |= i15;
        }
        i16 = i12;
        if ((i16 & 9363) == 9362) {
            if (i20 != 0) {
                str4 = null;
            } else {
                str4 = str3;
            }
            if ((i11 & 64) != 0) {
                z11 = false;
            } else {
                z11 = z10;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1952348611, i16, -1, "net.one97.paytm.postpaymentsdk.view.custom.TimeLineView (ComposeViews.kt:82)");
            }
            context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn2 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
            o5z56vt6 = p205gl.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhELbhX59K2 = androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhOZ7qYn2, androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.m7KrVcu(context)), r11p5ikb.GU39Hcg.zDWsfFRp(5, 5, 0, 0, 12, null));
            int i23 = Sk.RFQ3AA8.dimen_15dp;
            float fEszJ2B0a2 = yse280u.XbU7b.eszJ2B0a(i23, sFMiYaMK94T, 0);
            int i24 = Sk.RFQ3AA8.dimen_24dp;
            androidx.compose.ui.JQAVH jqavhQLLw0g2 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(jqavhELbhX59K2, fEszJ2B0a2, yse280u.XbU7b.eszJ2B0a(i24, sFMiYaMK94T, 0));
            sFMiYaMK94T.rJCQt16(-1447031030);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR2 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR2.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: net.one97.paytm.postpaymentsdk.view.custom.RNKsLmd
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ZTkvew3.c1pvtY((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            str5 = str4;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQLLw0g2, false, (Function1) objSgXstV, 1, null), "net.one97.paytm:id/linearLayoutTimeline");
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd2 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn2 = n1vNRFSd2.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR5 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn2, mY3jR5.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a3);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR6 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR6.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a2, mY3jR6.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR6.dUI84());
            function2AXYSYCVY = mY3jR6.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR6.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt8 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a4 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), "net.one97.paytm:id/rowHeader");
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd2.dUI84(), mY3jR5.rjljd6i(), sFMiYaMK94T, 48);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a4);
            function0EszJ2B0a2 = mY3jR6.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY2, mY3jR6.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp4, mY3jR6.dUI84());
            function2AXYSYCVY2 = mY3jR6.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E4, mY3jR6.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU2 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            header = txnMetadata.getHeader();
            if (header == null) {
                header = "";
            }
            i17 = i23;
            AfGFIA.yiLiUsMh(header, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(mY3jR, "net.one97.paytm:id/textViewHeader"), androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eImdmIyv(), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.kOOHmYh(context)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), false, 0, 0, null, null, 0L, 0, null, sFMiYaMK94T, 48, 0, 2040);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU2, mY3jR, 1.0f, false, 2, null), sFMiYaMK94T, 0);
            androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K2 = yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.dismiss, sFMiYaMK94T, 0);
            androidx.compose.ui.graphics.CpUzy cpUzyAXYSYCVY2 = androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.jdF33N(context)), 0, 2, null);
            String strAXYSYCVY2 = yse280u.JQAVH.aXYSYCVY(Sk.GU39Hcg.pps_close_cta_title, sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH jqavhJAM6dcNA2 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_32dp, sFMiYaMK94T, 0));
            sFMiYaMK94T.rJCQt16(-1143795850);
            i18 = i16 & 57344;
            if (i18 != 16384) {
                z12 = true;
            } else {
                z12 = true;
            }
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z12) {
                objSgXstV2 = new Function0() { // from class: net.one97.paytm.postpaymentsdk.view.custom.UvR31Td
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ZTkvew3.eImdmIyv(communicator);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = new Function0() { // from class: net.one97.paytm.postpaymentsdk.view.custom.UvR31Td
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ZTkvew3.eImdmIyv(communicator);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K2, strAXYSYCVY2, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhJAM6dcNA2, true, null, null, (Function0) objSgXstV2, 6, null), "net.one97.paytm:id/imageViewClose"), mY3jR5.osx7Pl0E(), null, 0.0f, cpUzyAXYSYCVY2, sFMiYaMK94T, 3072, 48);
            sFMiYa2 = sFMiYaMK94T;
            sFMiYa2.dUI84();
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(i17, sFMiYa2, 0)), "net.one97.paytm:id/spacerHeader"), sFMiYa2, 0);
            sFMiYa2.rJCQt16(589007134);
            if (txnMetadata.getTxnReferenceInfo() != null) {
                txnReferenceInfo2 = txnMetadata.getTxnReferenceInfo();
                sFMiYa2.rJCQt16(589010270);
                umnNo = txnReferenceInfo2.getUmnNo();
                if (umnNo != null) {
                    z15 = true;
                } else {
                    z15 = true;
                }
                if (z15) {
                    String str9 = txnReferenceInfo2.getUmnLabel() + " " + txnReferenceInfo2.getUmnNo();
                    androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl3 = androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K(), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.kOOHmYh(context)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null);
                    sFMiYa2.rJCQt16(589019399);
                    i19 = i18;
                    if (i19 != 16384) {
                        z19 = true;
                    } else {
                        z19 = true;
                    }
                    zANB31q3 = z19 | sFMiYa2.aNB31q(txnReferenceInfo2);
                    objSgXstV4 = sFMiYa2.sgXstV();
                    if (zANB31q3) {
                        objSgXstV4 = new Function0() { // from class: net.one97.paytm.postpaymentsdk.view.custom.O0DWnU
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ZTkvew3.mK94T(communicator, txnReferenceInfo2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV4);
                    } else {
                        objSgXstV4 = new Function0() { // from class: net.one97.paytm.postpaymentsdk.view.custom.O0DWnU
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ZTkvew3.mK94T(communicator, txnReferenceInfo2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV4);
                    }
                    sFMiYa2.uYRSwDm();
                    txnReferenceInfo3 = txnReferenceInfo2;
                    oyaOvpOs("net.one97.paytm:id/textViewUMNNo", str9, zTkvew3IvfTYNl3, (Function0) objSgXstV4, sFMiYa2, 6);
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_10dp, sFMiYa2, 0)), sFMiYa2, 0);
                } else {
                    txnReferenceInfo3 = txnReferenceInfo2;
                    i19 = i18;
                }
                sFMiYa2.uYRSwDm();
                sFMiYa2.rJCQt16(589026589);
                referenceNo = txnReferenceInfo3.getReferenceNo();
                if (referenceNo != null) {
                    z16 = true;
                } else {
                    z16 = true;
                }
                if (z16) {
                    String str10 = txnReferenceInfo3.getReferenceLabel() + " " + txnReferenceInfo3.getReferenceNo();
                    androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl4 = androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K(), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.kOOHmYh(context)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null);
                    sFMiYa2.rJCQt16(589036557);
                    if (i19 != 16384) {
                        z18 = true;
                    } else {
                        z18 = true;
                    }
                    txnReferenceInfo4 = txnReferenceInfo3;
                    zANB31q2 = sFMiYa2.aNB31q(txnReferenceInfo4) | z18;
                    objSgXstV3 = sFMiYa2.sgXstV();
                    if (zANB31q2) {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.postpaymentsdk.view.custom.QLaNltKD
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ZTkvew3.eTQUrp(communicator, txnReferenceInfo4);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.postpaymentsdk.view.custom.QLaNltKD
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ZTkvew3.eTQUrp(communicator, txnReferenceInfo4);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV3);
                    }
                    sFMiYa2.uYRSwDm();
                    oyaOvpOs("net.one97.paytm:id/textViewReferenceNo", str10, zTkvew3IvfTYNl4, (Function0) objSgXstV3, sFMiYa2, 6);
                } else {
                    txnReferenceInfo4 = txnReferenceInfo3;
                }
                sFMiYa2.uYRSwDm();
                referenceDescription = txnReferenceInfo4.getReferenceDescription();
                if (referenceDescription != null) {
                    z17 = true;
                } else {
                    z17 = true;
                }
                if (!z17) {
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_10dp, sFMiYa2, 0)), "net.one97.paytm:id/spacerReferenceNo"), sFMiYa2, 0);
                    AfGFIA.yiLiUsMh(txnReferenceInfo4.getReferenceDescription(), androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(mY3jR, "net.one97.paytm:id/textViewReferenceDescription"), androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a(), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.kOOHmYh(context)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, fxz8mb.XR9Xco.zDWsfFRp(1.5d), null, null, null, 0, 0, null, 16646142, null), false, 0, 0, null, null, 0L, 0, null, sFMiYa2, 48, 0, 2040);
                    sFMiYa2 = sFMiYa2;
                }
            } else {
                i17 = i17;
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.rJCQt16(589063598);
            if (str5 != null) {
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_20dp, sFMiYa2, 0)), "net.one97.paytm:id/spacerReferenceDescription"), sFMiYa2, 0);
                androidx.compose.runtime.SFMiYa sFMiYa5 = sFMiYa2;
                androidx.compose.material.HTDmd.aXYSYCVY(str5, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(mY3jR, "net.one97.paytm:id/textViewDate"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.bzHsCEa(context)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, AfGFIA.asrpyB(Sk.RFQ3AA8.dimen_2sp, sFMiYa2, 0), null, null, null, 0, 0, null, 16646142, null), sFMiYa5, 48, 0, 65532);
                str5 = str5;
                sFMiYa2 = sFMiYa5;
            }
            sFMiYa2.uYRSwDm();
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(i24, sFMiYa2, 0)), "net.one97.paytm:id/spacerDate"), sFMiYa2, 0);
            AfGFIA.m7KrVcu(sFMiYa2, 0);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(i24, sFMiYa2, 0)), "net.one97.paytm:id/spacerDashedLine"), sFMiYa2, 0);
            convenienceFeeDetails = txnMetadata.getConvenienceFeeDetails();
            sFMiYa2.rJCQt16(589091295);
            if (convenienceFeeDetails != null) {
                uYRSwDm(convenienceFeeDetails, sFMiYa2, 0);
                communicator.osx7Pl0E();
                Unit unit4 = Unit.INSTANCE;
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.rJCQt16(589095990);
            if (internationalTxnDetails != null) {
                mTWLV(internationalTxnDetails, txnMetadata, sFMiYa2, ((i16 >> 9) & 14) | ((i16 << 3) & 112));
                Unit unit5 = Unit.INSTANCE;
            }
            sFMiYa2.uYRSwDm();
            timeLine = txnMetadata.getTimeLine();
            sFMiYa2.rJCQt16(589099353);
            if (timeLine != null) {
                wtGiK9b(timeLine, lNd998w, communicator, sFMiYa2, ((i16 >> 3) & 112) | ((i16 >> 6) & 896));
                Unit unit6 = Unit.INSTANCE;
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.rJCQt16(589102178);
            txnReferenceInfo = txnMetadata.getTxnReferenceInfo();
            if (txnReferenceInfo != null) {
                z13 = false;
            } else {
                z13 = false;
            }
            if (z13) {
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(i17, sFMiYa2, 0)), "net.one97.paytm:id/spacerTimeline"), sFMiYa2, 0);
                AfGFIA.m7KrVcu(sFMiYa2, 0);
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_16dp, sFMiYa2, 0)), "net.one97.paytm:id/spacerDashedLineThree"), sFMiYa2, 0);
                sFMiYa3 = sFMiYa2;
                AfGFIA.yiLiUsMh(txnMetadata.getTxnReferenceInfo().getReferenceSecondDescription(), androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(mY3jR, "net.one97.paytm:id/textViewReferenceSecondDescription"), androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.kOOHmYh(context)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, fxz8mb.XR9Xco.zDWsfFRp(1.5d), null, null, new androidx.compose.ui.text.style.GU39Hcg(androidx.compose.ui.text.style.GU39Hcg.MY3jR.eszJ2B0a.eszJ2B0a(), androidx.compose.ui.text.style.GU39Hcg.RFQ3AA8.eszJ2B0a.aXYSYCVY(), null), 0, 0, null, 15597566, null), false, 0, 0, null, null, AfGFIA.asrpyB(Sk.RFQ3AA8.dimen_14sp, sFMiYa2, 0), 0, null, sFMiYa3, 48, 0, 1784);
            } else {
                sFMiYa3 = sFMiYa2;
            }
            sFMiYa3.uYRSwDm();
            sFMiYa3.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            str6 = str5;
            z14 = z11;
        } else {
            if (i20 != 0) {
                str4 = null;
            } else {
                str4 = str3;
            }
            if ((i11 & 64) != 0) {
                z11 = false;
            } else {
                z11 = z10;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1952348611, i16, -1, "net.one97.paytm.postpaymentsdk.view.custom.TimeLineView (ComposeViews.kt:82)");
            }
            context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn3 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
            o5z56vt6 = p205gl.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhELbhX59K3 = androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhOZ7qYn3, androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.m7KrVcu(context)), r11p5ikb.GU39Hcg.zDWsfFRp(5, 5, 0, 0, 12, null));
            int i25 = Sk.RFQ3AA8.dimen_15dp;
            float fEszJ2B0a3 = yse280u.XbU7b.eszJ2B0a(i25, sFMiYaMK94T, 0);
            int i26 = Sk.RFQ3AA8.dimen_24dp;
            androidx.compose.ui.JQAVH jqavhQLLw0g3 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(jqavhELbhX59K3, fEszJ2B0a3, yse280u.XbU7b.eszJ2B0a(i26, sFMiYaMK94T, 0));
            sFMiYaMK94T.rJCQt16(-1447031030);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR2 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR2.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: net.one97.paytm.postpaymentsdk.view.custom.RNKsLmd
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ZTkvew3.c1pvtY((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            str5 = str4;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a5 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQLLw0g3, false, (Function1) objSgXstV, 1, null), "net.one97.paytm:id/linearLayoutTimeline");
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd3 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn3 = n1vNRFSd3.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR7 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn3, mY3jR7.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a5);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR8 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR8.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a3, mY3jR8.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR8.dUI84());
            function2AXYSYCVY = mY3jR8.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR8.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt9 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a6 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), "net.one97.paytm:id/rowHeader");
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY3 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd3.dUI84(), mY3jR7.rjljd6i(), sFMiYaMK94T, 48);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a6);
            function0EszJ2B0a2 = mY3jR8.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY3, mY3jR8.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp6, mY3jR8.dUI84());
            function2AXYSYCVY2 = mY3jR8.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E6, mY3jR8.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU3 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            header = txnMetadata.getHeader();
            if (header == null) {
                header = "";
            }
            i17 = i25;
            AfGFIA.yiLiUsMh(header, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(mY3jR, "net.one97.paytm:id/textViewHeader"), androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eImdmIyv(), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.kOOHmYh(context)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), false, 0, 0, null, null, 0L, 0, null, sFMiYaMK94T, 48, 0, 2040);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU3, mY3jR, 1.0f, false, 2, null), sFMiYaMK94T, 0);
            androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K3 = yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.dismiss, sFMiYaMK94T, 0);
            androidx.compose.ui.graphics.CpUzy cpUzyAXYSYCVY3 = androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.jdF33N(context)), 0, 2, null);
            String strAXYSYCVY3 = yse280u.JQAVH.aXYSYCVY(Sk.GU39Hcg.pps_close_cta_title, sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH jqavhJAM6dcNA3 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_32dp, sFMiYaMK94T, 0));
            sFMiYaMK94T.rJCQt16(-1143795850);
            i18 = i16 & 57344;
            if (i18 != 16384) {
                z12 = true;
            } else {
                z12 = true;
            }
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z12) {
                objSgXstV2 = new Function0() { // from class: net.one97.paytm.postpaymentsdk.view.custom.UvR31Td
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ZTkvew3.eImdmIyv(communicator);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = new Function0() { // from class: net.one97.paytm.postpaymentsdk.view.custom.UvR31Td
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ZTkvew3.eImdmIyv(communicator);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K3, strAXYSYCVY3, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhJAM6dcNA3, true, null, null, (Function0) objSgXstV2, 6, null), "net.one97.paytm:id/imageViewClose"), mY3jR7.osx7Pl0E(), null, 0.0f, cpUzyAXYSYCVY3, sFMiYaMK94T, 3072, 48);
            sFMiYa2 = sFMiYaMK94T;
            sFMiYa2.dUI84();
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(i17, sFMiYa2, 0)), "net.one97.paytm:id/spacerHeader"), sFMiYa2, 0);
            sFMiYa2.rJCQt16(589007134);
            if (txnMetadata.getTxnReferenceInfo() != null) {
                txnReferenceInfo2 = txnMetadata.getTxnReferenceInfo();
                sFMiYa2.rJCQt16(589010270);
                umnNo = txnReferenceInfo2.getUmnNo();
                if (umnNo != null) {
                    z15 = true;
                } else {
                    z15 = true;
                }
                if (z15) {
                    String str11 = txnReferenceInfo2.getUmnLabel() + " " + txnReferenceInfo2.getUmnNo();
                    androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl5 = androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K(), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.kOOHmYh(context)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null);
                    sFMiYa2.rJCQt16(589019399);
                    i19 = i18;
                    if (i19 != 16384) {
                        z19 = true;
                    } else {
                        z19 = true;
                    }
                    zANB31q3 = z19 | sFMiYa2.aNB31q(txnReferenceInfo2);
                    objSgXstV4 = sFMiYa2.sgXstV();
                    if (zANB31q3) {
                        objSgXstV4 = new Function0() { // from class: net.one97.paytm.postpaymentsdk.view.custom.O0DWnU
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ZTkvew3.mK94T(communicator, txnReferenceInfo2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV4);
                    } else {
                        objSgXstV4 = new Function0() { // from class: net.one97.paytm.postpaymentsdk.view.custom.O0DWnU
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ZTkvew3.mK94T(communicator, txnReferenceInfo2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV4);
                    }
                    sFMiYa2.uYRSwDm();
                    txnReferenceInfo3 = txnReferenceInfo2;
                    oyaOvpOs("net.one97.paytm:id/textViewUMNNo", str11, zTkvew3IvfTYNl5, (Function0) objSgXstV4, sFMiYa2, 6);
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_10dp, sFMiYa2, 0)), sFMiYa2, 0);
                } else {
                    txnReferenceInfo3 = txnReferenceInfo2;
                    i19 = i18;
                }
                sFMiYa2.uYRSwDm();
                sFMiYa2.rJCQt16(589026589);
                referenceNo = txnReferenceInfo3.getReferenceNo();
                if (referenceNo != null) {
                    z16 = true;
                } else {
                    z16 = true;
                }
                if (z16) {
                    String str12 = txnReferenceInfo3.getReferenceLabel() + " " + txnReferenceInfo3.getReferenceNo();
                    androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl6 = androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K(), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.kOOHmYh(context)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null);
                    sFMiYa2.rJCQt16(589036557);
                    if (i19 != 16384) {
                        z18 = true;
                    } else {
                        z18 = true;
                    }
                    txnReferenceInfo4 = txnReferenceInfo3;
                    zANB31q2 = sFMiYa2.aNB31q(txnReferenceInfo4) | z18;
                    objSgXstV3 = sFMiYa2.sgXstV();
                    if (zANB31q2) {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.postpaymentsdk.view.custom.QLaNltKD
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ZTkvew3.eTQUrp(communicator, txnReferenceInfo4);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.postpaymentsdk.view.custom.QLaNltKD
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ZTkvew3.eTQUrp(communicator, txnReferenceInfo4);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV3);
                    }
                    sFMiYa2.uYRSwDm();
                    oyaOvpOs("net.one97.paytm:id/textViewReferenceNo", str12, zTkvew3IvfTYNl6, (Function0) objSgXstV3, sFMiYa2, 6);
                } else {
                    txnReferenceInfo4 = txnReferenceInfo3;
                }
                sFMiYa2.uYRSwDm();
                referenceDescription = txnReferenceInfo4.getReferenceDescription();
                if (referenceDescription != null) {
                    z17 = true;
                } else {
                    z17 = true;
                }
                if (!z17) {
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_10dp, sFMiYa2, 0)), "net.one97.paytm:id/spacerReferenceNo"), sFMiYa2, 0);
                    AfGFIA.yiLiUsMh(txnReferenceInfo4.getReferenceDescription(), androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(mY3jR, "net.one97.paytm:id/textViewReferenceDescription"), androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a(), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.kOOHmYh(context)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, fxz8mb.XR9Xco.zDWsfFRp(1.5d), null, null, null, 0, 0, null, 16646142, null), false, 0, 0, null, null, 0L, 0, null, sFMiYa2, 48, 0, 2040);
                    sFMiYa2 = sFMiYa2;
                }
            } else {
                i17 = i17;
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.rJCQt16(589063598);
            if (str5 != null) {
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_20dp, sFMiYa2, 0)), "net.one97.paytm:id/spacerReferenceDescription"), sFMiYa2, 0);
                androidx.compose.runtime.SFMiYa sFMiYa6 = sFMiYa2;
                androidx.compose.material.HTDmd.aXYSYCVY(str5, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(mY3jR, "net.one97.paytm:id/textViewDate"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.bzHsCEa(context)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, AfGFIA.asrpyB(Sk.RFQ3AA8.dimen_2sp, sFMiYa2, 0), null, null, null, 0, 0, null, 16646142, null), sFMiYa6, 48, 0, 65532);
                str5 = str5;
                sFMiYa2 = sFMiYa6;
            }
            sFMiYa2.uYRSwDm();
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(i26, sFMiYa2, 0)), "net.one97.paytm:id/spacerDate"), sFMiYa2, 0);
            AfGFIA.m7KrVcu(sFMiYa2, 0);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(i26, sFMiYa2, 0)), "net.one97.paytm:id/spacerDashedLine"), sFMiYa2, 0);
            convenienceFeeDetails = txnMetadata.getConvenienceFeeDetails();
            sFMiYa2.rJCQt16(589091295);
            if (convenienceFeeDetails != null) {
                uYRSwDm(convenienceFeeDetails, sFMiYa2, 0);
                communicator.osx7Pl0E();
                Unit unit7 = Unit.INSTANCE;
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.rJCQt16(589095990);
            if (internationalTxnDetails != null) {
                mTWLV(internationalTxnDetails, txnMetadata, sFMiYa2, ((i16 >> 9) & 14) | ((i16 << 3) & 112));
                Unit unit8 = Unit.INSTANCE;
            }
            sFMiYa2.uYRSwDm();
            timeLine = txnMetadata.getTimeLine();
            sFMiYa2.rJCQt16(589099353);
            if (timeLine != null) {
                wtGiK9b(timeLine, lNd998w, communicator, sFMiYa2, ((i16 >> 3) & 112) | ((i16 >> 6) & 896));
                Unit unit9 = Unit.INSTANCE;
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.rJCQt16(589102178);
            txnReferenceInfo = txnMetadata.getTxnReferenceInfo();
            if (txnReferenceInfo != null) {
                z13 = false;
            } else {
                z13 = false;
            }
            if (z13) {
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(i17, sFMiYa2, 0)), "net.one97.paytm:id/spacerTimeline"), sFMiYa2, 0);
                AfGFIA.m7KrVcu(sFMiYa2, 0);
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_16dp, sFMiYa2, 0)), "net.one97.paytm:id/spacerDashedLineThree"), sFMiYa2, 0);
                sFMiYa3 = sFMiYa2;
                AfGFIA.yiLiUsMh(txnMetadata.getTxnReferenceInfo().getReferenceSecondDescription(), androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(mY3jR, "net.one97.paytm:id/textViewReferenceSecondDescription"), androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.kOOHmYh(context)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, fxz8mb.XR9Xco.zDWsfFRp(1.5d), null, null, new androidx.compose.ui.text.style.GU39Hcg(androidx.compose.ui.text.style.GU39Hcg.MY3jR.eszJ2B0a.eszJ2B0a(), androidx.compose.ui.text.style.GU39Hcg.RFQ3AA8.eszJ2B0a.aXYSYCVY(), null), 0, 0, null, 15597566, null), false, 0, 0, null, null, AfGFIA.asrpyB(Sk.RFQ3AA8.dimen_14sp, sFMiYa2, 0), 0, null, sFMiYa3, 48, 0, 1784);
            } else {
                sFMiYa3 = sFMiYa2;
            }
            sFMiYa3.uYRSwDm();
            sFMiYa3.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            str6 = str5;
            z14 = z11;
        }
        oTtpwHNyeBEo = sFMiYa3.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.postpaymentsdk.view.custom.YcaGN
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ZTkvew3.nyeBEo(txnMetadata, str6, lNd998w, internationalTxnDetails, communicator, str2, z14, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void wtGiK9b(final List list, final Zk.LNd998w lNd998w, final net.one97.paytm.postpaymentsdk.util.AAnYcst aAnYcst, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1756784345);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(list) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(lNd998w) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) == 0 ? sFMiYaMK94T.mTWLV(aAnYcst) : sFMiYaMK94T.aNB31q(aAnYcst) ? 256 : 128;
        }
        if ((i11 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1756784345, i11, -1, "net.one97.paytm.postpaymentsdk.view.custom.TimelineRow (ComposeViews.kt:224)");
            }
            boolean z10 = true;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), "net.one97.paytm:id/lazyColumnTimeline");
            sFMiYaMK94T.rJCQt16(855704174);
            boolean zANB31q = sFMiYaMK94T.aNB31q(list) | ((i11 & 112) == 32);
            if ((i11 & 896) != 256 && ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) == 0 || !sFMiYaMK94T.aNB31q(aAnYcst))) {
                z10 = false;
            }
            boolean z11 = zANB31q | z10;
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (z11 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: net.one97.paytm.postpaymentsdk.view.custom.FsJiNjAN
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ZTkvew3.jdF33N(list, lNd998w, aAnYcst, (androidx.compose.foundation.lazy.LksRT6) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.foundation.lazy.AAnYcst.eszJ2B0a(jqavhEszJ2B0a, null, null, false, null, null, null, false, (Function1) objSgXstV, sFMiYaMK94T, 6, 254);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.postpaymentsdk.view.custom.Kuh1mAB7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ZTkvew3.gA0EO(list, lNd998w, aAnYcst, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit yxejkub(ConvenienceFeeDetails convenienceFeeDetails, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        uYRSwDm(convenienceFeeDetails, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r29v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v6, types: [androidx.compose.foundation.layout.BcXKTU, androidx.compose.foundation.layout.CPitRVD] */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v25, types: [int] */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v22, types: [androidx.compose.foundation.layout.BcXKTU, androidx.compose.foundation.layout.CPitRVD] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void uYRSwDm(final ConvenienceFeeDetails convenienceFeeDetails, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        int i12;
        ?? r10;
        ?? r11;
        int i13 = 1;
        Intrinsics.checkNotNullParameter(convenienceFeeDetails, "convenienceFeeDetails");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1220836070);
        if ((i10 & 6) == 0) {
            i11 = i10 | (sFMiYaMK94T.aNB31q(convenienceFeeDetails) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1220836070, i11, -1, "net.one97.paytm.postpaymentsdk.view.custom.RenderConvenienceFeeLayout (ComposeViews.kt:625)");
            }
            Context context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            String headerText = convenienceFeeDetails.getHeaderText();
            if (headerText == null) {
                headerText = "";
            }
            androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl = androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K(), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(p205gl.O5Z56VT6.eszJ2B0a.kOOHmYh(context)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null);
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            AfGFIA.yiLiUsMh(headerText, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(mY3jR, "net.one97.paytm:id/textViewConvenienceFeeHeader"), zTkvew3IvfTYNl, false, 0, 0, null, null, 0L, 0, null, sFMiYaMK94T, 48, 0, 2040);
            sFMiYaMK94T = sFMiYaMK94T;
            ?? r12 = 0;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_12dp, sFMiYaMK94T, 0)), "net.one97.paytm:id/spacerConvenienceFeeHeader"), sFMiYaMK94T, 0);
            List paymentDetails = convenienceFeeDetails.getPaymentDetails();
            if (paymentDetails != null) {
                CollectionsKt.getLastIndex(paymentDetails);
            }
            List paymentDetails2 = convenienceFeeDetails.getPaymentDetails();
            sFMiYaMK94T.rJCQt16(-294491233);
            float f10 = 1.0f;
            int i14 = 54;
            float f11 = 0.0f;
            Object obj = null;
            if (paymentDetails2 == null) {
                i12 = 1;
                r10 = 0;
            } else {
                Iterator it2 = paymentDetails2.iterator();
                int i15 = 0;
                while (it2.hasNext()) {
                    Object next = it2.next();
                    int i16 = i15 + 1;
                    if (i15 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    PairDetails pairDetails = (PairDetails) next;
                    androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, f11, i13, obj), "net.one97.paytm:id/rowConvenienceFee");
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.ivfTYNl(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, i14);
                    int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, r12);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    Function0 function0EszJ2B0a = mY3jR3.eszJ2B0a();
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
                    int i17 = i13;
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
                    Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
                    ?? r13 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                    String field = pairDetails.getField();
                    if (field == null) {
                        field = "";
                    }
                    androidx.compose.ui.text.ZTkvew3 zTkvew3RtsRj = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj();
                    p205gl.O5Z56VT6 o5z56vt6 = p205gl.O5Z56VT6.eszJ2B0a;
                    androidx.compose.runtime.SFMiYa sFMiYa2 = sFMiYaMK94T;
                    ?? r29 = r12;
                    Iterator it3 = it2;
                    AfGFIA.yiLiUsMh(field, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(r13.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.aXYSYCVY(mY3jR2, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_100dp, sFMiYaMK94T, r12), f11, 2, obj), 0.0f, 0.0f, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_16dp, sFMiYaMK94T, r12), 0.0f, 11, null), f10, r12), "net.one97.paytm:id/textViewConvenienceFeeField"), androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3RtsRj, androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.kOOHmYh(context)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), false, 0, 0, null, null, 0L, 0, null, sFMiYa2, 0, 0, 2040);
                    String value = pairDetails.getValue();
                    if (value == null) {
                        value = "";
                    }
                    AfGFIA.yiLiUsMh(value, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(r13.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR2, null, r29, 3, null)), "net.one97.paytm:id/textViewConvenienceFeeValue"), androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.kOOHmYh(context)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), false, 0, 0, null, null, 0L, 0, null, sFMiYa2, 0, 0, 2040);
                    sFMiYaMK94T = sFMiYa2;
                    sFMiYaMK94T.dUI84();
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR2, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_12dp, sFMiYaMK94T, r29 == true ? 1 : 0)), "net.one97.paytm:id/spacerConvenienceFeeField"), sFMiYaMK94T, r29 == true ? 1 : 0);
                    f10 = 1.0f;
                    i14 = 54;
                    f11 = 0.0f;
                    obj = null;
                    r12 = r29 == true ? 1 : 0;
                    i15 = i16;
                    i13 = i17;
                    it2 = it3;
                }
                i12 = i13;
                r10 = r12;
                Unit unit = Unit.INSTANCE;
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.material.LksRT6.eszJ2B0a(null, androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(p205gl.O5Z56VT6.eszJ2B0a.jAM6dcNA(context)), fxz8mb.GU39Hcg.qLLw0g((float) 0.5d), 0.0f, sFMiYaMK94T, 384, 9);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_12dp, sFMiYaMK94T, r10 == true ? 1 : 0)), "net.one97.paytm:id/spacerConvenienceFeeDivider"), sFMiYaMK94T, r10 == true ? 1 : 0);
            List totalPaymentDetails = convenienceFeeDetails.getTotalPaymentDetails();
            sFMiYaMK94T.rJCQt16(-294435649);
            if (totalPaymentDetails == null) {
                r11 = r10 == true ? 1 : 0;
            } else {
                Iterator it4 = totalPaymentDetails.iterator();
                int i18 = r10 == true ? 1 : 0;
                ?? r14 = r10;
                while (it4.hasNext()) {
                    Object next2 = it4.next();
                    int i19 = i18 + 1;
                    if (i18 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    PairDetails pairDetails2 = (PairDetails) next2;
                    androidx.compose.ui.JQAVH.MY3jR mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR4, 0.0f, i12, null), "net.one97.paytm:id/rowConvenienceFeeTotal");
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.ivfTYNl(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 54);
                    int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, r14);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a2);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR5 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    Function0 function0EszJ2B0a2 = mY3jR5.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY2, mY3jR5.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR5.dUI84());
                    Function2 function2AXYSYCVY2 = mY3jR5.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR5.osx7Pl0E());
                    ?? r15 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                    String field2 = pairDetails2.getField();
                    if (field2 == null) {
                        field2 = "";
                    }
                    androidx.compose.ui.text.ZTkvew3 zTkvew3OyaOvpOs = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).oyaOvpOs();
                    p205gl.O5Z56VT6 o5z56vt7 = p205gl.O5Z56VT6.eszJ2B0a;
                    androidx.compose.runtime.SFMiYa sFMiYa3 = sFMiYaMK94T;
                    Iterator it5 = it4;
                    i12 = 1;
                    AfGFIA.yiLiUsMh(field2, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(r15.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.aXYSYCVY(mY3jR4, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_100dp, sFMiYaMK94T, r14), 0.0f, 2, null), 0.0f, 0.0f, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_16dp, sFMiYaMK94T, r14), 0.0f, 11, null), 1.0f, r14), "net.one97.paytm:id/textViewConvenienceFeeTotalField"), androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3OyaOvpOs, androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt7.kOOHmYh(context)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), false, 0, 0, null, null, 0L, 0, null, sFMiYa3, 0, 0, 2040);
                    String value2 = pairDetails2.getValue();
                    AfGFIA.yiLiUsMh(value2 == null ? "" : value2, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(r15.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR4, null, false, 3, null)), AKXHYEfN.cVXqoX), androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYa3.gA0EO(Xc.XbU7b.uYRSwDm())).oyaOvpOs(), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt7.kOOHmYh(context)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), false, 0, 0, null, null, 0L, 0, null, sFMiYa3, 0, 0, 2040);
                    sFMiYaMK94T = sFMiYa3;
                    sFMiYaMK94T.dUI84();
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR4, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_12dp, sFMiYaMK94T, 0)), "net.one97.paytm:id/spacerConvenienceFeeTotalField"), sFMiYaMK94T, 0);
                    it4 = it5;
                    i18 = i19;
                    r14 = 0;
                }
                r11 = r14;
                Unit unit2 = Unit.INSTANCE;
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH.MY3jR mY3jR6 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR6, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_8dp, sFMiYaMK94T, r11)), "net.one97.paytm:id/spacerConvenienceFeeTotalValue"), sFMiYaMK94T, r11);
            AfGFIA.m7KrVcu(sFMiYaMK94T, r11);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR6, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_23dp, sFMiYaMK94T, r11)), "net.one97.paytm:id/spacerConvenienceFeeDashedLine"), sFMiYaMK94T, r11);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.postpaymentsdk.view.custom.ECK8f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return ZTkvew3.yxejkub(convenienceFeeDetails, i10, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }
}
