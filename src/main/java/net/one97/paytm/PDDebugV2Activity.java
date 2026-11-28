package net.one97.paytm;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import android.widget.Toast;
import androidx.activity.ComponentActivity;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.pd.SuggestedPayeeData;
import net.one97.paytm.deeplink.PDDeeplinkHandler;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f*\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0014¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006%²\u0006\u000e\u0010\u001e\u001a\u00020\b8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001f\u001a\u00020\b8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010!\u001a\u00020 8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\"\u001a\u0004\u0018\u00010\b8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010$\u001a\u0004\u0018\u00010#8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\t\u001a\u00020\b8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lnet/one97/paytm/PDDebugV2Activity;", "Landroidx/activity/ComponentActivity;", "<init>", "()V", "", "gQqCm", "(Landroidx/compose/runtime/SFMiYa;I)V", "eeLOeo0r", "", "raw", "iu8f9oI", "(Ljava/lang/String;Landroidx/compose/runtime/SFMiYa;I)V", "LVf/MY3jR;", "Landroidx/compose/ui/graphics/ANa7XE;", "maskColor", "Landroidx/compose/ui/text/LNd998w;", "ldrPnFf5", "(LVf/MY3jR;J)Landroidx/compose/ui/text/LNd998w;", "", "index", "Lnet/one97/paytm/common/entity/pd/SuggestedPayeeData;", "payee", "uahdTd", "(ILnet/one97/paytm/common/entity/pd/SuggestedPayeeData;Landroidx/compose/runtime/SFMiYa;I)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "njNibPNp", "MY3jR", "source", "limitText", "", "isLoading", "errorMsg", "", "elapsedMs", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PDDebugV2Activity extends ComponentActivity {
    public static final List vo5p9AUA = CollectionsKt.listOf((Object[]) new String[]{"9484839393@ybl", "+91 9484839393", "948-483-9393@ybl", "vikas123@ybl", "vikas.sharma@okhdfc"});

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function3 {
        public final /* synthetic */ androidx.compose.runtime.FjjWA4N gmzPK;
        public final /* synthetic */ Vf.MY3jR njNibPNp;
        public final /* synthetic */ PDDebugV2Activity vo5p9AUA;

        /* JADX INFO: renamed from: net.one97.paytm.PDDebugV2Activity$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1581AAnYcst extends Lambda implements Function1 {
            public static final C1581AAnYcst INSTANCE = new C1581AAnYcst();

            public C1581AAnYcst() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(String str) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((String) obj);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w extends Lambda implements Function4 {
            final /* synthetic */ List $items;
            final /* synthetic */ androidx.compose.runtime.FjjWA4N $raw$delegate$inlined;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LNd998w(List list, androidx.compose.runtime.FjjWA4N fjjWA4N) {
                super(4);
                this.$items = list;
                this.$raw$delegate$inlined = fjjWA4N;
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                invoke((androidx.compose.foundation.lazy.RFQ3AA8) obj, ((Number) obj2).intValue(), (androidx.compose.runtime.SFMiYa) obj3, ((Number) obj4).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.foundation.lazy.RFQ3AA8 rfq3aa8, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
                int i12;
                if ((i11 & 6) == 0) {
                    i12 = i11 | (sFMiYa.mTWLV(rfq3aa8) ? 4 : 2);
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
                    androidx.compose.runtime.Gyx10a.rrOpSI(-632812321, i12, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
                }
                String str = (String) this.$items.get(i10);
                sFMiYa.rJCQt16(-811244935);
                androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.ui.JQAVH.eszJ2B0a, r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(6))), androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4292998654L), null, 2, null);
                sFMiYa.rJCQt16(1636405475);
                boolean zMTWLV = sFMiYa.mTWLV(str);
                Object objSgXstV = sFMiYa.sgXstV();
                if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new MY3jR(str, this.$raw$delegate$inlined);
                    sFMiYa.z3luKc(objSgXstV);
                }
                sFMiYa.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhQLLw0g = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhZDWsfFRp, false, null, null, (Function0) objSgXstV, 7, null), fxz8mb.GU39Hcg.qLLw0g(8), fxz8mb.GU39Hcg.qLLw0g(4));
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhQLLw0g);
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
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(str, null, 0L, fxz8mb.XR9Xco.rjljd6i(10), null, null, androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA.eLbhX59K(), 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa, 3072, 0, 130998);
                sFMiYa.dUI84();
                sFMiYa.uYRSwDm();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function0 {
            public final /* synthetic */ String njNibPNp;
            public final /* synthetic */ androidx.compose.runtime.FjjWA4N vo5p9AUA;

            public MY3jR(String str, androidx.compose.runtime.FjjWA4N fjjWA4N) {
                this.njNibPNp = str;
                this.vo5p9AUA = fjjWA4N;
            }

            public final void eszJ2B0a() {
                PDDebugV2Activity.vOPeUOp(this.vo5p9AUA, this.njNibPNp);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                eszJ2B0a();
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends Lambda implements Function1 {
            final /* synthetic */ Function1 $contentType;
            final /* synthetic */ List $items;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RFQ3AA8(Function1 function1, List list) {
                super(1);
                this.$contentType = function1;
                this.$items = list;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }

            public final Object invoke(int i10) {
                return this.$contentType.invoke(this.$items.get(i10));
            }
        }

        public AAnYcst(Vf.MY3jR mY3jR, PDDebugV2Activity pDDebugV2Activity, androidx.compose.runtime.FjjWA4N fjjWA4N) {
            this.njNibPNp = mY3jR;
            this.vo5p9AUA = pDDebugV2Activity;
            this.gmzPK = fjjWA4N;
        }

        public static final Unit ivfTYNl(androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.foundation.lazy.LksRT6 LazyRow) {
            Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
            List list = PDDebugV2Activity.vo5p9AUA;
            LazyRow.rjljd6i(list.size(), null, new RFQ3AA8(C1581AAnYcst.INSTANCE, list), androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-632812321, true, new LNd998w(list, fjjWA4N)));
            return Unit.INSTANCE;
        }

        public static final Unit zDWsfFRp(androidx.compose.runtime.FjjWA4N fjjWA4N, String it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            PDDebugV2Activity.vOPeUOp(fjjWA4N, it2);
            return Unit.INSTANCE;
        }

        public final void eLbhX59K(androidx.compose.foundation.layout.NUIvmoc Card, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            final androidx.compose.runtime.FjjWA4N fjjWA4N;
            final androidx.compose.runtime.FjjWA4N fjjWA4N2;
            float f10;
            androidx.compose.runtime.FjjWA4N fjjWA4N3;
            PDDebugV2Activity pDDebugV2Activity;
            androidx.compose.runtime.SFMiYa sFMiYa2;
            Intrinsics.checkNotNullParameter(Card, "$this$Card");
            if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-903013128, i10, -1, "net.one97.paytm.PDDebugV2Activity.MaskingDemoSection.<anonymous> (PDDebugV2Activity.kt:214)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhZPJpxWz = androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(mY3jR, fxz8mb.GU39Hcg.qLLw0g(12));
            Vf.MY3jR mY3jR2 = this.njNibPNp;
            PDDebugV2Activity pDDebugV2Activity2 = this.vo5p9AUA;
            androidx.compose.runtime.FjjWA4N fjjWA4N4 = this.gmzPK;
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYa, 0);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhZPJpxWz);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR3.eszJ2B0a();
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY("SensitiveInfoMasker.mask()", null, 0L, fxz8mb.XR9Xco.rjljd6i(14), null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa, 199686, 0, 131030);
            float f11 = 8;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f11)), sFMiYa, 6);
            String strZiEMq = PDDebugV2Activity.ziEMq(fjjWA4N4);
            androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
            sFMiYa.rJCQt16(-526985854);
            Object objSgXstV = sFMiYa.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR4 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR4.eszJ2B0a()) {
                fjjWA4N = fjjWA4N4;
                objSgXstV = new Function1() { // from class: net.one97.paytm.TYys0Y
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PDDebugV2Activity.AAnYcst.zDWsfFRp(fjjWA4N, (String) obj);
                    }
                };
                sFMiYa.z3luKc(objSgXstV);
            } else {
                fjjWA4N = fjjWA4N4;
            }
            sFMiYa.uYRSwDm();
            androidx.compose.runtime.FjjWA4N fjjWA4N5 = fjjWA4N;
            androidx.compose.material3.Kuh1mAB7.aXYSYCVY(strZiEMq, (Function1) objSgXstV, jqavhOZ7qYn, false, false, null, CuakH3s9.eszJ2B0a.ivfTYNl(), null, null, null, null, null, null, false, null, null, null, true, 0, 0, null, null, null, sFMiYa, 1573296, 12582912, 0, 8257464);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f11)), sFMiYa, 6);
            androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bYxejkub = n1vNRFSd.yxejkub(fxz8mb.GU39Hcg.qLLw0g(6));
            sFMiYa.rJCQt16(-526975485);
            Object objSgXstV2 = sFMiYa.sgXstV();
            if (objSgXstV2 == mY3jR4.eszJ2B0a()) {
                fjjWA4N2 = fjjWA4N5;
                objSgXstV2 = new Function1() { // from class: net.one97.paytm.EmRtIy
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PDDebugV2Activity.AAnYcst.ivfTYNl(fjjWA4N2, (androidx.compose.foundation.lazy.LksRT6) obj);
                    }
                };
                sFMiYa.z3luKc(objSgXstV2);
            } else {
                fjjWA4N2 = fjjWA4N5;
            }
            sFMiYa.uYRSwDm();
            androidx.compose.foundation.lazy.AAnYcst.aXYSYCVY(null, null, null, false, xbU7bYxejkub, null, null, false, (Function1) objSgXstV2, sFMiYa, 100687872, 239);
            float f12 = 10;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f12)), sFMiYa, 6);
            if (mY3jR2 == null) {
                sFMiYa.rJCQt16(844293915);
                f10 = f12;
                fjjWA4N3 = fjjWA4N2;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY("null → render raw: " + PDDebugV2Activity.ziEMq(fjjWA4N2), null, androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4294940672L), fxz8mb.XR9Xco.rjljd6i(14), null, null, androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA.eLbhX59K(), 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa, SDKConstants.REQUEST_CODE_SECURITY_SHIELD, 0, 130994);
                sFMiYa2 = sFMiYa;
                sFMiYa2.uYRSwDm();
                pDDebugV2Activity = pDDebugV2Activity2;
            } else {
                f10 = f12;
                fjjWA4N3 = fjjWA4N2;
                sFMiYa.rJCQt16(844730612);
                pDDebugV2Activity = pDDebugV2Activity2;
                androidx.compose.material3.IvVqPzQ.eLbhX59K(PDDebugV2Activity.njNibPNp(pDDebugV2Activity2, mY3jR2, 0L, 1, null), null, 0L, fxz8mb.XR9Xco.rjljd6i(18), null, null, androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA.eLbhX59K(), 0L, null, null, 0L, 0, false, 0, 0, null, null, null, sFMiYa, 3072, 0, 262070);
                androidx.compose.material3.IvVqPzQ.aXYSYCVY("span [" + mY3jR2.eLbhX59K() + ", " + mY3jR2.eszJ2B0a() + ") of " + mY3jR2.aXYSYCVY().length(), null, androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.eLbhX59K(), fxz8mb.XR9Xco.rjljd6i(11), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa, SDKConstants.REQUEST_CODE_SECURITY_SHIELD, 0, 131058);
                sFMiYa2 = sFMiYa;
                sFMiYa2.uYRSwDm();
            }
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYa2, 6);
            androidx.compose.material3.IvVqPzQ.aXYSYCVY("plain, no span:", null, androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.eLbhX59K(), fxz8mb.XR9Xco.rjljd6i(11), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa, 3462, 0, 131058);
            pDDebugV2Activity.iu8f9oI(PDDebugV2Activity.ziEMq(fjjWA4N3), sFMiYa, 0);
            sFMiYa.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eLbhX59K((androidx.compose.foundation.layout.NUIvmoc) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Function3 {
        public final /* synthetic */ androidx.compose.runtime.FjjWA4N fdmP9GD;
        public final /* synthetic */ androidx.compose.runtime.snapshots.Jg4Z0Io9 gmzPK;
        public final /* synthetic */ androidx.compose.runtime.FjjWA4N pz7TsV;
        public final /* synthetic */ kotlinx.coroutines.QLaNltKD vo5p9AUA;
        public final /* synthetic */ androidx.compose.runtime.FjjWA4N vskcqLTQ;
        public final /* synthetic */ androidx.compose.runtime.FjjWA4N xINpNt2d;
        public final /* synthetic */ androidx.compose.runtime.FjjWA4N zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements Function3 {
            public final /* synthetic */ androidx.compose.runtime.FjjWA4N njNibPNp;

            public AAnYcst(androidx.compose.runtime.FjjWA4N fjjWA4N) {
                this.njNibPNp = fjjWA4N;
            }

            public final void eszJ2B0a(androidx.compose.foundation.layout.CPitRVD Button, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                Intrinsics.checkNotNullParameter(Button, "$this$Button");
                if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(545280966, i10, -1, "net.one97.paytm.PDDebugV2Activity.SuggestedPayeesDebugScreen.<anonymous>.<anonymous>.<anonymous> (PDDebugV2Activity.kt:163)");
                }
                sFMiYa.rJCQt16(1850368991);
                if (PDDebugV2Activity.hvhb3(this.njNibPNp)) {
                    androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.material3.ZQB7k.aXYSYCVY(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(20)), androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.dUI84(), fxz8mb.GU39Hcg.qLLw0g(2), 0L, 0, sFMiYa, 438, 24);
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR, fxz8mb.GU39Hcg.qLLw0g(8)), sFMiYa, 6);
                }
                sFMiYa.uYRSwDm();
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(PDDebugV2Activity.hvhb3(this.njNibPNp) ? "Fetching..." : "Fetch Suggested Payees", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa, 0, 0, 131070);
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

        /* JADX INFO: renamed from: net.one97.paytm.PDDebugV2Activity$LNd998w$LNd998w, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1582LNd998w extends Lambda implements Function4 {
            final /* synthetic */ List $items;
            final /* synthetic */ PDDebugV2Activity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1582LNd998w(List list, PDDebugV2Activity pDDebugV2Activity) {
                super(4);
                this.$items = list;
                this.this$0 = pDDebugV2Activity;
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
                SuggestedPayeeData suggestedPayeeData = (SuggestedPayeeData) this.$items.get(i10);
                sFMiYa.rJCQt16(-1763289836);
                this.this$0.uahdTd(i10, suggestedPayeeData, sFMiYa, ((i12 & 126) >> 3) & 14);
                sFMiYa.uYRSwDm();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ androidx.compose.runtime.FjjWA4N $elapsedMs$delegate;
            final /* synthetic */ androidx.compose.runtime.FjjWA4N $errorMsg$delegate;
            final /* synthetic */ androidx.compose.runtime.FjjWA4N $isLoading$delegate;
            final /* synthetic */ androidx.compose.runtime.FjjWA4N $limitText$delegate;
            final /* synthetic */ androidx.compose.runtime.snapshots.Jg4Z0Io9 $results;
            final /* synthetic */ androidx.compose.runtime.FjjWA4N $source$delegate;
            long J$0;
            int label;
            final /* synthetic */ PDDebugV2Activity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(androidx.compose.runtime.snapshots.Jg4Z0Io9 jg4Z0Io9, PDDebugV2Activity pDDebugV2Activity, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.runtime.FjjWA4N fjjWA4N2, androidx.compose.runtime.FjjWA4N fjjWA4N3, androidx.compose.runtime.FjjWA4N fjjWA4N4, androidx.compose.runtime.FjjWA4N fjjWA4N5, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$results = jg4Z0Io9;
                this.this$0 = pDDebugV2Activity;
                this.$isLoading$delegate = fjjWA4N;
                this.$errorMsg$delegate = fjjWA4N2;
                this.$elapsedMs$delegate = fjjWA4N3;
                this.$limitText$delegate = fjjWA4N4;
                this.$source$delegate = fjjWA4N5;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$results, this.this$0, this.$isLoading$delegate, this.$errorMsg$delegate, this.$elapsedMs$delegate, this.$limitText$delegate, this.$source$delegate, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                long j10;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                try {
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        PDDebugV2Activity.puVo4fuE(this.$isLoading$delegate, true);
                        PDDebugV2Activity.jeZdGEk(this.$errorMsg$delegate, null);
                        PDDebugV2Activity.f65E22u(this.$elapsedMs$delegate, null);
                        this.$results.clear();
                        Integer intOrNull = StringsKt.toIntOrNull(PDDebugV2Activity.vZVj6pRS(this.$limitText$delegate));
                        int iIntValue = intOrNull != null ? intOrNull.intValue() : 0;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        PDDeeplinkHandler pDDeeplinkHandler = PDDeeplinkHandler.eszJ2B0a;
                        Context applicationContext = this.this$0.getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                        String strVX83xAS8 = PDDebugV2Activity.vX83xAS8(this.$source$delegate);
                        this.J$0 = jCurrentTimeMillis;
                        this.label = 1;
                        obj = pDDeeplinkHandler.rjljd6i(applicationContext, strVX83xAS8, iIntValue, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        j10 = jCurrentTimeMillis;
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        j10 = this.J$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    List list = (List) obj;
                    PDDebugV2Activity.f65E22u(this.$elapsedMs$delegate, Boxing.boxLong(System.currentTimeMillis() - j10));
                    this.$results.addAll(list);
                    list.size();
                    PDDebugV2Activity.dPwO8aR(this.$elapsedMs$delegate);
                } catch (Exception e10) {
                    PDDebugV2Activity.jeZdGEk(this.$errorMsg$delegate, e10.getClass().getSimpleName() + ": " + e10.getMessage());
                } finally {
                    PDDebugV2Activity.puVo4fuE(this.$isLoading$delegate, false);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends Lambda implements Function1 {
            final /* synthetic */ List $items;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RFQ3AA8(List list) {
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

        public LNd998w(kotlinx.coroutines.QLaNltKD qLaNltKD, androidx.compose.runtime.snapshots.Jg4Z0Io9 jg4Z0Io9, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.runtime.FjjWA4N fjjWA4N2, androidx.compose.runtime.FjjWA4N fjjWA4N3, androidx.compose.runtime.FjjWA4N fjjWA4N4, androidx.compose.runtime.FjjWA4N fjjWA4N5) {
            this.vo5p9AUA = qLaNltKD;
            this.gmzPK = jg4Z0Io9;
            this.zYD7SXW6 = fjjWA4N;
            this.xINpNt2d = fjjWA4N2;
            this.fdmP9GD = fjjWA4N3;
            this.vskcqLTQ = fjjWA4N4;
            this.pz7TsV = fjjWA4N5;
        }

        public static final Unit dUI84(androidx.compose.runtime.snapshots.Jg4Z0Io9 jg4Z0Io9, PDDebugV2Activity pDDebugV2Activity, androidx.compose.foundation.lazy.LksRT6 LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            LazyColumn.rjljd6i(jg4Z0Io9.size(), null, new RFQ3AA8(jg4Z0Io9), androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1091073711, true, new C1582LNd998w(jg4Z0Io9, pDDebugV2Activity)));
            return Unit.INSTANCE;
        }

        public static final Unit oZ7qYn(androidx.compose.runtime.FjjWA4N fjjWA4N, String it2) throws IOException {
            Intrinsics.checkNotNullParameter(it2, "it");
            StringBuilder sb2 = new StringBuilder();
            int length = it2.length();
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = it2.charAt(i10);
                if (Character.isDigit(cCharAt)) {
                    sb2.append(cCharAt);
                }
            }
            PDDebugV2Activity.x2wCHV(fjjWA4N, sb2.toString());
            return Unit.INSTANCE;
        }

        public static final Unit osx7Pl0E(androidx.compose.runtime.FjjWA4N fjjWA4N, String it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            PDDebugV2Activity.yTRok27e(fjjWA4N, it2);
            return Unit.INSTANCE;
        }

        public static final Unit rjljd6i(kotlinx.coroutines.QLaNltKD qLaNltKD, androidx.compose.runtime.snapshots.Jg4Z0Io9 jg4Z0Io9, PDDebugV2Activity pDDebugV2Activity, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.runtime.FjjWA4N fjjWA4N2, androidx.compose.runtime.FjjWA4N fjjWA4N3, androidx.compose.runtime.FjjWA4N fjjWA4N4, androidx.compose.runtime.FjjWA4N fjjWA4N5) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new MY3jR(jg4Z0Io9, pDDebugV2Activity, fjjWA4N, fjjWA4N2, fjjWA4N3, fjjWA4N4, fjjWA4N5, null), 3, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            ivfTYNl((androidx.compose.foundation.layout.Q5YIo) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }

        public final void ivfTYNl(androidx.compose.foundation.layout.Q5YIo innerPadding, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            int i11;
            final androidx.compose.runtime.FjjWA4N fjjWA4N;
            final androidx.compose.runtime.FjjWA4N fjjWA4N2;
            final androidx.compose.runtime.FjjWA4N fjjWA4N3;
            PDDebugV2Activity pDDebugV2Activity;
            androidx.compose.runtime.FjjWA4N fjjWA4N4;
            Intrinsics.checkNotNullParameter(innerPadding, "innerPadding");
            if ((i10 & 6) == 0) {
                i11 = i10 | (sFMiYa.mTWLV(innerPadding) ? 4 : 2);
            } else {
                i11 = i10;
            }
            if ((i11 & 19) == 18 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1556590496, i11, -1, "net.one97.paytm.PDDebugV2Activity.SuggestedPayeesDebugScreen.<anonymous> (PDDebugV2Activity.kt:90)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhZPJpxWz = androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(androidx.compose.foundation.layout.Db8eU7XV.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR, 0.0f, 1, null), innerPadding), fxz8mb.GU39Hcg.qLLw0g(16));
            final PDDebugV2Activity pDDebugV2Activity2 = PDDebugV2Activity.this;
            final kotlinx.coroutines.QLaNltKD qLaNltKD = this.vo5p9AUA;
            final androidx.compose.runtime.snapshots.Jg4Z0Io9 jg4Z0Io9 = this.gmzPK;
            androidx.compose.runtime.FjjWA4N fjjWA4N5 = this.zYD7SXW6;
            androidx.compose.runtime.FjjWA4N fjjWA4N6 = this.xINpNt2d;
            androidx.compose.runtime.FjjWA4N fjjWA4N7 = this.fdmP9GD;
            final androidx.compose.runtime.FjjWA4N fjjWA4N8 = this.vskcqLTQ;
            final androidx.compose.runtime.FjjWA4N fjjWA4N9 = this.pz7TsV;
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYa, 0);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhZPJpxWz);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR2.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY("Suggested Payees Debug", null, 0L, fxz8mb.XR9Xco.rjljd6i(20), null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa, 199686, 0, 131030);
            float f10 = 12;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYa, 6);
            String strVX83xAS8 = PDDebugV2Activity.vX83xAS8(fjjWA4N5);
            androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
            sFMiYa.rJCQt16(-1273596886);
            Object objSgXstV = sFMiYa.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR3 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR3.eszJ2B0a()) {
                fjjWA4N = fjjWA4N5;
                objSgXstV = new Function1() { // from class: net.one97.paytm.SUkpKn2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PDDebugV2Activity.LNd998w.osx7Pl0E(fjjWA4N, (String) obj);
                    }
                };
                sFMiYa.z3luKc(objSgXstV);
            } else {
                fjjWA4N = fjjWA4N5;
            }
            sFMiYa.uYRSwDm();
            CuakH3s9 cuakH3s9 = CuakH3s9.eszJ2B0a;
            final androidx.compose.runtime.FjjWA4N fjjWA4N10 = fjjWA4N;
            androidx.compose.material3.Kuh1mAB7.aXYSYCVY(strVX83xAS8, (Function1) objSgXstV, jqavhOZ7qYn, false, false, null, cuakH3s9.eszJ2B0a(), cuakH3s9.aXYSYCVY(), null, null, null, null, null, false, null, null, null, true, 0, 0, null, null, null, sFMiYa, 14156208, 12582912, 0, 8257336);
            float f11 = 8;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f11)), sFMiYa, 6);
            String strVZVj6pRS = PDDebugV2Activity.vZVj6pRS(fjjWA4N6);
            androidx.compose.foundation.text.IMpOqqn iMpOqqn = new androidx.compose.foundation.text.IMpOqqn(0, null, androidx.compose.ui.text.input.LksRT6.aXYSYCVY.zDWsfFRp(), 0, null, null, null, 123, null);
            androidx.compose.ui.JQAVH jqavhOZ7qYn2 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
            sFMiYa.rJCQt16(-1273583799);
            Object objSgXstV2 = sFMiYa.sgXstV();
            if (objSgXstV2 == mY3jR3.eszJ2B0a()) {
                fjjWA4N2 = fjjWA4N6;
                objSgXstV2 = new Function1() { // from class: net.one97.paytm.EcP69
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PDDebugV2Activity.LNd998w.oZ7qYn(fjjWA4N2, (String) obj);
                    }
                };
                sFMiYa.z3luKc(objSgXstV2);
            } else {
                fjjWA4N2 = fjjWA4N6;
            }
            sFMiYa.uYRSwDm();
            final androidx.compose.runtime.FjjWA4N fjjWA4N11 = fjjWA4N2;
            androidx.compose.material3.Kuh1mAB7.aXYSYCVY(strVZVj6pRS, (Function1) objSgXstV2, jqavhOZ7qYn2, false, false, null, cuakH3s9.eLbhX59K(), cuakH3s9.zDWsfFRp(), null, null, null, null, null, false, null, iMpOqqn, null, true, 0, 0, null, null, null, sFMiYa, 14156208, 12779520, 0, 8224568);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYa, 6);
            pDDebugV2Activity2.eeLOeo0r(sFMiYa, 0);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYa, 6);
            boolean z10 = !PDDebugV2Activity.hvhb3(fjjWA4N7);
            androidx.compose.ui.JQAVH jqavhOZ7qYn3 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
            androidx.compose.material3.N1vNRFSd n1vNRFSdAXYSYCVY = androidx.compose.material3.XbU7b.eszJ2B0a.aXYSYCVY(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4278237685L), 0L, 0L, 0L, sFMiYa, (androidx.compose.material3.XbU7b.yxejkub << 12) | 6, 14);
            sFMiYa.rJCQt16(-1273565070);
            boolean zANB31q = sFMiYa.aNB31q(qLaNltKD) | sFMiYa.mTWLV(pDDebugV2Activity2);
            Object objSgXstV3 = sFMiYa.sgXstV();
            if (zANB31q || objSgXstV3 == mY3jR3.eszJ2B0a()) {
                fjjWA4N3 = fjjWA4N7;
                Function0 function0 = new Function0() { // from class: net.one97.paytm.AM305
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PDDebugV2Activity.LNd998w.rjljd6i(qLaNltKD, jg4Z0Io9, pDDebugV2Activity2, fjjWA4N3, fjjWA4N8, fjjWA4N9, fjjWA4N11, fjjWA4N10);
                    }
                };
                pDDebugV2Activity = pDDebugV2Activity2;
                fjjWA4N4 = fjjWA4N8;
                sFMiYa.z3luKc(function0);
                objSgXstV3 = function0;
            } else {
                pDDebugV2Activity = pDDebugV2Activity2;
                fjjWA4N3 = fjjWA4N7;
                fjjWA4N4 = fjjWA4N8;
            }
            sFMiYa.uYRSwDm();
            androidx.compose.material3.GU39Hcg.eszJ2B0a((Function0) objSgXstV3, jqavhOZ7qYn3, z10, null, n1vNRFSdAXYSYCVY, null, null, null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(545280966, r14, new AAnYcst(fjjWA4N3), sFMiYa, 54), sFMiYa, 805306416, 488);
            androidx.compose.runtime.SFMiYa sFMiYa2 = sFMiYa;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f11)), sFMiYa2, 6);
            sFMiYa2.rJCQt16(-1273499722);
            if (PDDebugV2Activity.dPwO8aR(fjjWA4N9) != null) {
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(jg4Z0Io9.size() + " results in " + PDDebugV2Activity.dPwO8aR(fjjWA4N9) + "ms", null, androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.eLbhX59K(), fxz8mb.XR9Xco.rjljd6i(13), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa, SDKConstants.REQUEST_CODE_SECURITY_SHIELD, 0, 131058);
                sFMiYa2 = sFMiYa;
            }
            sFMiYa2.uYRSwDm();
            String strDalcauvV = PDDebugV2Activity.dalcauvV(fjjWA4N4);
            sFMiYa2.rJCQt16(-1273490949);
            if (strDalcauvV != null) {
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(strDalcauvV, null, androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.zDWsfFRp(), fxz8mb.XR9Xco.rjljd6i(13), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa, SDKConstants.REQUEST_CODE_SECURITY_SHIELD, 0, 131058);
                sFMiYa2 = sFMiYa;
                Unit unit = Unit.INSTANCE;
            }
            sFMiYa2.uYRSwDm();
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f11)), sFMiYa2, 6);
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR, 0.0f, 1, null);
            androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bYxejkub = n1vNRFSd.yxejkub(fxz8mb.GU39Hcg.qLLw0g(f11));
            sFMiYa2.rJCQt16(-1273480816);
            final PDDebugV2Activity pDDebugV2Activity3 = pDDebugV2Activity;
            boolean zMTWLV = sFMiYa2.mTWLV(pDDebugV2Activity3);
            Object objSgXstV4 = sFMiYa2.sgXstV();
            if (zMTWLV || objSgXstV4 == mY3jR3.eszJ2B0a()) {
                objSgXstV4 = new Function1() { // from class: net.one97.paytm.OKFkKs
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PDDebugV2Activity.LNd998w.dUI84(jg4Z0Io9, pDDebugV2Activity3, (androidx.compose.foundation.lazy.LksRT6) obj);
                    }
                };
                sFMiYa2.z3luKc(objSgXstV4);
            }
            sFMiYa2.uYRSwDm();
            androidx.compose.foundation.lazy.AAnYcst.eszJ2B0a(jqavhOsx7Pl0E2, null, null, false, xbU7bYxejkub, null, null, false, (Function1) objSgXstV4, sFMiYa2, 24582, 238);
            sFMiYa.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Function2 {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function2 {
            public final /* synthetic */ PDDebugV2Activity njNibPNp;

            public MY3jR(PDDebugV2Activity pDDebugV2Activity) {
                this.njNibPNp = pDDebugV2Activity;
            }

            public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1177738462, i10, -1, "net.one97.paytm.PDDebugV2Activity.onCreate.<anonymous>.<anonymous> (PDDebugV2Activity.kt:74)");
                }
                this.njNibPNp.gQqCm(sFMiYa, 0);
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

        public N1vNRFSd() {
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1369714482, i10, -1, "net.one97.paytm.PDDebugV2Activity.onCreate.<anonymous> (PDDebugV2Activity.kt:73)");
            }
            androidx.compose.material3.I1KGSb0S.eszJ2B0a(null, null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1177738462, true, new MY3jR(PDDebugV2Activity.this), sFMiYa, 54), sFMiYa, 3072, 7);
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
    public static final class RFQ3AA8 implements Function3 {
        public final /* synthetic */ int gmzPK;
        public final /* synthetic */ SuggestedPayeeData njNibPNp;
        public final /* synthetic */ PDDebugV2Activity vo5p9AUA;

        public RFQ3AA8(SuggestedPayeeData suggestedPayeeData, PDDebugV2Activity pDDebugV2Activity, int i10) {
            this.njNibPNp = suggestedPayeeData;
            this.vo5p9AUA = pDDebugV2Activity;
            this.gmzPK = i10;
        }

        public static final Unit eLbhX59K(PDDebugV2Activity pDDebugV2Activity, SuggestedPayeeData suggestedPayeeData) {
            Object systemService = pDDebugV2Activity.getSystemService("clipboard");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("deeplink", suggestedPayeeData.getDeeplink()));
            Toast.makeText(pDDebugV2Activity, "Deeplink copied", 0).show();
            return Unit.INSTANCE;
        }

        public final void aXYSYCVY(androidx.compose.foundation.layout.NUIvmoc Card, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(Card, "$this$Card");
            if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1500148992, i10, -1, "net.one97.paytm.PDDebugV2Activity.PayeeCard.<anonymous> (PDDebugV2Activity.kt:309)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            float f10 = 12;
            androidx.compose.ui.JQAVH jqavhZPJpxWz = androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f10));
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = mY3jR2.rjljd6i();
            final SuggestedPayeeData suggestedPayeeData = this.njNibPNp;
            final PDDebugV2Activity pDDebugV2Activity = this.vo5p9AUA;
            int i11 = this.gmzPK;
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa, 48);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhZPJpxWz);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR3.eszJ2B0a();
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(48)), r11p5ikb.GU39Hcg.oZ7qYn()), androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4278237685L), null, 2, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhZDWsfFRp);
            Function0 function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            String nameInitials = suggestedPayeeData.getNameInitials();
            androidx.compose.ui.graphics.ANa7XE.MY3jR mY3jR4 = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY;
            long jDUI84 = mY3jR4.dUI84();
            androidx.compose.ui.text.font.ZKBAd.MY3jR mY3jR5 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(nameInitials, null, jDUI84, fxz8mb.XR9Xco.rjljd6i(16), null, mY3jR5.aXYSYCVY(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa, 200064, 0, 131026);
            sFMiYa.dUI84();
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYa, 6);
            androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, mY3jR, 1.0f, false, 2, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR2.qLLw0g(), sFMiYa, 0);
            int iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhIvfTYNl);
            Function0 function0EszJ2B0a3 = mY3jR3.eszJ2B0a();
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR3.dUI84());
            Function2 function2AXYSYCVY3 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR2.rjljd6i(), sFMiYa, 48);
            int iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, mY3jR);
            Function0 function0EszJ2B0a4 = mY3jR3.eszJ2B0a();
            if (sFMiYa.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa.rjljd6i();
            if (sFMiYa.eImdmIyv()) {
                sFMiYa.rrOpSI(function0EszJ2B0a4);
            } else {
                sFMiYa.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a4 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdAXYSYCVY2, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp4, mY3jR3.dUI84());
            Function2 function2AXYSYCVY4 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a4.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a4.sgXstV(), Integer.valueOf(iEszJ2B0a4))) {
                sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E4, mY3jR3.osx7Pl0E());
            androidx.compose.material3.IvVqPzQ.aXYSYCVY("#" + i11 + " ", null, mY3jR4.eLbhX59K(), fxz8mb.XR9Xco.rjljd6i(11), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa, SDKConstants.REQUEST_CODE_SECURITY_SHIELD, 0, 131058);
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(suggestedPayeeData.getName(), null, 0L, fxz8mb.XR9Xco.rjljd6i(15), null, mY3jR5.oZ7qYn(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa, 199680, 0, 131030);
            sFMiYa.dUI84();
            String photo = suggestedPayeeData.getPhoto();
            if (photo == null || photo.length() == 0) {
                sFMiYa.rJCQt16(-1714075473);
                androidx.compose.material3.IvVqPzQ.aXYSYCVY("photo: (empty — fallback: " + suggestedPayeeData.getNameInitials() + ")", null, androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4294940672L), fxz8mb.XR9Xco.rjljd6i(11), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa, SDKConstants.REQUEST_CODE_SECURITY_SHIELD, 0, 131058);
                sFMiYa.uYRSwDm();
            } else {
                sFMiYa.rJCQt16(-1714419294);
                androidx.compose.material3.IvVqPzQ.aXYSYCVY("photo: " + suggestedPayeeData.getPhoto(), null, androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4283215696L), fxz8mb.XR9Xco.rjljd6i(11), null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa, SDKConstants.REQUEST_CODE_SECURITY_SHIELD, 3120, 120818);
                sFMiYa.uYRSwDm();
            }
            androidx.compose.material3.IvVqPzQ.aXYSYCVY("source: " + suggestedPayeeData.getSource(), null, mY3jR4.eLbhX59K(), fxz8mb.XR9Xco.rjljd6i(11), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa, SDKConstants.REQUEST_CODE_SECURITY_SHIELD, 0, 131058);
            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i2 = mY3jR2.rjljd6i();
            float f11 = (float) 4;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f11)));
            sFMiYa.rJCQt16(221825809);
            boolean zMTWLV = sFMiYa.mTWLV(pDDebugV2Activity) | sFMiYa.aNB31q(suggestedPayeeData);
            Object objSgXstV = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function0() { // from class: net.one97.paytm.LoLNhIF
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PDDebugV2Activity.RFQ3AA8.eLbhX59K(pDDebugV2Activity, suggestedPayeeData);
                    }
                };
                sFMiYa.z3luKc(objSgXstV);
            }
            sFMiYa.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhQ1ORKN = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhEszJ2B0a, false, null, null, (Function0) objSgXstV, 7, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(2), 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY3 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), interfaceC0503RFQ3AA8Rjljd6i2, sFMiYa, 48);
            int iEszJ2B0a5 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhQ1ORKN);
            Function0 function0EszJ2B0a5 = mY3jR3.eszJ2B0a();
            if (sFMiYa.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa.rjljd6i();
            if (sFMiYa.eImdmIyv()) {
                sFMiYa.rrOpSI(function0EszJ2B0a5);
            } else {
                sFMiYa.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a5 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, uvR31TdAXYSYCVY3, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, rkdvoZZDWsfFRp5, mY3jR3.dUI84());
            Function2 function2AXYSYCVY5 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a5.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a5.sgXstV(), Integer.valueOf(iEszJ2B0a5))) {
                sFMiYaEszJ2B0a5.z3luKc(Integer.valueOf(iEszJ2B0a5));
                sFMiYaEszJ2B0a5.eLbhX59K(Integer.valueOf(iEszJ2B0a5), function2AXYSYCVY5);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, jqavhOsx7Pl0E5, mY3jR3.osx7Pl0E());
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(suggestedPayeeData.getDeeplink(), androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, mY3jR, 1.0f, false, 2, null), androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4279592384L), fxz8mb.XR9Xco.rjljd6i(10), null, null, androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA.eLbhX59K(), 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 2, 0, null, null, sFMiYa, SDKConstants.REQUEST_CODE_SECURITY_SHIELD, 3120, 120752);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f11)), sFMiYa, 6);
            androidx.compose.material3.IvVqPzQ.aXYSYCVY("COPY", null, androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4278237685L), fxz8mb.XR9Xco.rjljd6i(9), null, mY3jR5.aXYSYCVY(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa, 200070, 0, 131026);
            sFMiYa.dUI84();
            sFMiYa.dUI84();
            sFMiYa.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            aXYSYCVY((androidx.compose.foundation.layout.NUIvmoc) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final Unit aVvcBYIN(PDDebugV2Activity pDDebugV2Activity, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        pDDebugV2Activity.eeLOeo0r(sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Long dPwO8aR(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return (Long) fjjWA4N.getValue();
    }

    public static final String dalcauvV(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return (String) fjjWA4N.getValue();
    }

    public static final void f65E22u(androidx.compose.runtime.FjjWA4N fjjWA4N, Long l10) {
        fjjWA4N.setValue(l10);
    }

    public static final Unit gSaZIdj(PDDebugV2Activity pDDebugV2Activity, String str, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        pDDebugV2Activity.iu8f9oI(str, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final boolean hvhb3(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }

    public static final void jeZdGEk(androidx.compose.runtime.FjjWA4N fjjWA4N, String str) {
        fjjWA4N.setValue(str);
    }

    public static final Unit mHsPVeZ1(PDDebugV2Activity pDDebugV2Activity, int i10, SuggestedPayeeData suggestedPayeeData, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        pDDebugV2Activity.uahdTd(i10, suggestedPayeeData, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i11 | 1));
        return Unit.INSTANCE;
    }

    public static /* synthetic */ androidx.compose.ui.text.LNd998w njNibPNp(PDDebugV2Activity pDDebugV2Activity, Vf.MY3jR mY3jR, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4285887861L);
        }
        return pDDebugV2Activity.ldrPnFf5(mY3jR, j10);
    }

    public static final void puVo4fuE(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    public static final Unit tsmgBj0M(PDDebugV2Activity pDDebugV2Activity, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        pDDebugV2Activity.gQqCm(sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final void vOPeUOp(androidx.compose.runtime.FjjWA4N fjjWA4N, String str) {
        fjjWA4N.setValue(str);
    }

    public static final String vX83xAS8(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return (String) fjjWA4N.getValue();
    }

    public static final String vZVj6pRS(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return (String) fjjWA4N.getValue();
    }

    public static final void x2wCHV(androidx.compose.runtime.FjjWA4N fjjWA4N, String str) {
        fjjWA4N.setValue(str);
    }

    public static final void yTRok27e(androidx.compose.runtime.FjjWA4N fjjWA4N, String str) {
        fjjWA4N.setValue(str);
    }

    public static final String ziEMq(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return (String) fjjWA4N.getValue();
    }

    public final void eeLOeo0r(androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1279242282);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1279242282, i11, -1, "net.one97.paytm.PDDebugV2Activity.MaskingDemoSection (PDDebugV2Activity.kt:204)");
            }
            sFMiYaMK94T.rJCQt16(1244158889);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(CollectionsKt.first(vo5p9AUA), null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            String strZiEMq = ziEMq(fjjWA4N);
            sFMiYaMK94T.rJCQt16(1244164167);
            boolean zMTWLV = sFMiYaMK94T.mTWLV(strZiEMq);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zMTWLV || objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = Vf.AAnYcst.eszJ2B0a.ivfTYNl(ziEMq(fjjWA4N));
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.material3.Bv3FS.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(12)), null, androidx.compose.material3.JQAVH.eszJ2B0a.eLbhX59K(fxz8mb.GU39Hcg.qLLw0g(2), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, sFMiYaMK94T, (androidx.compose.material3.JQAVH.aXYSYCVY << 18) | 6, 62), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-903013128, true, new AAnYcst((Vf.MY3jR) objSgXstV2, this, fjjWA4N), sFMiYaMK94T, 54), sFMiYaMK94T, 196614, 20);
            sFMiYa2 = sFMiYaMK94T;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.JmDWKvbs
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PDDebugV2Activity.aVvcBYIN(this.njNibPNp, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void gQqCm(androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-163811569);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-163811569, i11, -1, "net.one97.paytm.PDDebugV2Activity.SuggestedPayeesDebugScreen (PDDebugV2Activity.kt:80)");
            }
            sFMiYaMK94T.rJCQt16(-1338653657);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("my_vertical", null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1338651491);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("5", null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1338649633);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N3 = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1338647737);
            Object objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(null, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N4 = (androidx.compose.runtime.FjjWA4N) objSgXstV4;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1338645563);
            Object objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                objSgXstV5 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(null, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N5 = (androidx.compose.runtime.FjjWA4N) objSgXstV5;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1338643534);
            Object objSgXstV6 = sFMiYaMK94T.sgXstV();
            if (objSgXstV6 == mY3jR.eszJ2B0a()) {
                objSgXstV6 = androidx.compose.runtime.SvaBAkIt.osx7Pl0E();
                sFMiYaMK94T.z3luKc(objSgXstV6);
            }
            androidx.compose.runtime.snapshots.Jg4Z0Io9 jg4Z0Io9 = (androidx.compose.runtime.snapshots.Jg4Z0Io9) objSgXstV6;
            sFMiYaMK94T.uYRSwDm();
            Object objSgXstV7 = sFMiYaMK94T.sgXstV();
            if (objSgXstV7 == mY3jR.eszJ2B0a()) {
                objSgXstV7 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                sFMiYaMK94T.z3luKc(objSgXstV7);
            }
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.material3.CuakH3s9.eszJ2B0a(null, null, null, null, null, 0, 0L, 0L, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1556590496, true, new LNd998w(((androidx.compose.runtime.AliKj1I) objSgXstV7).eszJ2B0a(), jg4Z0Io9, fjjWA4N, fjjWA4N2, fjjWA4N3, fjjWA4N4, fjjWA4N5), sFMiYaMK94T, 54), sFMiYa2, 805306368, 511);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.WEiZIW
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PDDebugV2Activity.tsmgBj0M(this.njNibPNp, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void iu8f9oI(final String str, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        String strAXYSYCVY;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1296282963);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(str) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1296282963, i11, -1, "net.one97.paytm.PDDebugV2Activity.PlainMaskedText (PDDebugV2Activity.kt:284)");
            }
            sFMiYaMK94T.rJCQt16(-1275730760);
            boolean z10 = (i11 & 14) == 4;
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                Vf.MY3jR mY3jRIvfTYNl = Vf.AAnYcst.eszJ2B0a.ivfTYNl(str);
                objSgXstV = (mY3jRIvfTYNl == null || (strAXYSYCVY = mY3jRIvfTYNl.aXYSYCVY()) == null) ? str : strAXYSYCVY;
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY((String) objSgXstV, null, 0L, fxz8mb.XR9Xco.rjljd6i(18), null, null, androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA.eLbhX59K(), 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa2, 3072, 0, 130998);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.ZwLPSrZ
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PDDebugV2Activity.gSaZIdj(this.njNibPNp, str, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final androidx.compose.ui.text.LNd998w ldrPnFf5(Vf.MY3jR mY3jR, long j10) {
        androidx.compose.ui.text.LNd998w.MY3jR mY3jR2 = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
        mY3jR2.zPJpxWz(mY3jR.aXYSYCVY());
        mY3jR2.zDWsfFRp(new androidx.compose.ui.text.EY5bX(j10, 0L, (androidx.compose.ui.text.font.ZKBAd) null, (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (androidx.compose.ui.graphics.IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65534, (DefaultConstructorMarker) null), mY3jR.eLbhX59K(), mY3jR.eszJ2B0a());
        return mY3jR2.rJCQt16();
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        androidx.activity.compose.AAnYcst.aXYSYCVY(this, null, androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(1369714482, true, new N1vNRFSd()), 1, null);
    }

    public final void uahdTd(final int i10, final SuggestedPayeeData suggestedPayeeData, androidx.compose.runtime.SFMiYa sFMiYa, final int i11) {
        int i12;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1129307378);
        if ((i11 & 6) == 0) {
            i12 = (sFMiYaMK94T.n84TFkA9(i10) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(suggestedPayeeData) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(this) ? 256 : 128;
        }
        if ((i12 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1129307378, i12, -1, "net.one97.paytm.PDDebugV2Activity.PayeeCard (PDDebugV2Activity.kt:303)");
            }
            androidx.compose.material3.Bv3FS.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(12)), null, androidx.compose.material3.JQAVH.eszJ2B0a.eLbhX59K(fxz8mb.GU39Hcg.qLLw0g(2), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, sFMiYaMK94T, (androidx.compose.material3.JQAVH.aXYSYCVY << 18) | 6, 62), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1500148992, true, new RFQ3AA8(suggestedPayeeData, this, i10), sFMiYaMK94T, 54), sFMiYaMK94T, 196614, 20);
            sFMiYa2 = sFMiYaMK94T;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.XHtY1tQ
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PDDebugV2Activity.mHsPVeZ1(this.njNibPNp, i10, suggestedPayeeData, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
