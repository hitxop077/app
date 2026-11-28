package androidx.compose.ui.platform;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\"\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u00168\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u00168\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019\" \u0010 \u001a\b\u0012\u0004\u0012\u00020\u000e0\u00168\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001f\u0010\u0019\" \u0010#\u001a\b\u0012\u0004\u0012\u00020\t0\u00168\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010\u0017\u001a\u0004\b\"\u0010\u0019\"\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020$0\u00168\u0006¢\u0006\f\n\u0004\b%\u0010\u0017\u001a\u0004\b&\u0010\u0019\"\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020(0\u00168\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b)\u0010\u0019\" \u0010/\u001a\b\u0012\u0004\u0012\u00020+0\u00168FX\u0087\u0004¢\u0006\f\u0012\u0004\b-\u0010.\u001a\u0004\b,\u0010\u0019¨\u00060²\u0006\u000e\u0010\r\u001a\u00020\f8\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeView;", "owner", "Lkotlin/Function0;", "", "content", "eszJ2B0a", "(Landroidx/compose/ui/platform/AndroidComposeView;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/SFMiYa;I)V", "Landroid/content/Context;", "context", "Lyse280u/W7Cnq5;", "uYRSwDm", "(Landroid/content/Context;Landroidx/compose/runtime/SFMiYa;I)Lyse280u/W7Cnq5;", "Landroid/content/res/Configuration;", "configuration", "Lyse280u/LNd998w;", "uTIfLNK0", "(Landroid/content/Context;Landroid/content/res/Configuration;Landroidx/compose/runtime/SFMiYa;I)Lyse280u/LNd998w;", "", "name", "", "q1ORKN", "(Ljava/lang/String;)Ljava/lang/Void;", "Landroidx/compose/runtime/HUx1xD;", "Landroidx/compose/runtime/HUx1xD;", "osx7Pl0E", "()Landroidx/compose/runtime/HUx1xD;", "LocalConfiguration", "aXYSYCVY", "dUI84", "LocalContext", "eLbhX59K", "oZ7qYn", "LocalImageVectorCache", "zDWsfFRp", "rjljd6i", "LocalResourceIdCache", "Lsw8h7mi/JQAVH;", "ivfTYNl", "zPJpxWz", "LocalSavedStateRegistryOwner", "Landroid/view/View;", "qLLw0g", "LocalView", "Landroidx/lifecycle/RkdvoZ;", "getLocalLifecycleOwner", "getLocalLifecycleOwner$annotations", "()V", "LocalLifecycleOwner", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AndroidCompositionLocals_androidKt {
    public static final androidx.compose.runtime.HUx1xD eszJ2B0a = androidx.compose.runtime.LksRT6.zDWsfFRp(null, MY3jR.INSTANCE, 1, null);
    public static final androidx.compose.runtime.HUx1xD aXYSYCVY = androidx.compose.runtime.LksRT6.osx7Pl0E(AAnYcst.INSTANCE);
    public static final androidx.compose.runtime.HUx1xD eLbhX59K = androidx.compose.runtime.LksRT6.osx7Pl0E(RFQ3AA8.INSTANCE);
    public static final androidx.compose.runtime.HUx1xD zDWsfFRp = androidx.compose.runtime.LksRT6.osx7Pl0E(LNd998w.INSTANCE);
    public static final androidx.compose.runtime.HUx1xD ivfTYNl = androidx.compose.runtime.LksRT6.osx7Pl0E(N1vNRFSd.INSTANCE);
    public static final androidx.compose.runtime.HUx1xD osx7Pl0E = androidx.compose.runtime.LksRT6.osx7Pl0E(XbU7b.INSTANCE);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function0 {
        public static final AAnYcst INSTANCE = new AAnYcst();

        public AAnYcst() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Context invoke() {
            AndroidCompositionLocals_androidKt.q1ORKN("LocalContext");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS implements ComponentCallbacks2 {
        public final /* synthetic */ Configuration njNibPNp;
        public final /* synthetic */ yse280u.LNd998w vo5p9AUA;

        public Bv3FS(Configuration configuration, yse280u.LNd998w lNd998w) {
            this.njNibPNp = configuration;
            this.vo5p9AUA = lNd998w;
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration configuration) {
            this.vo5p9AUA.eLbhX59K(this.njNibPNp.updateFrom(configuration));
            this.njNibPNp.setTo(configuration);
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
            this.vo5p9AUA.eszJ2B0a();
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int i10) {
            this.vo5p9AUA.eszJ2B0a();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends Lambda implements Function1 {
        final /* synthetic */ FtRxP0tp $saveableStateRegistry;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements androidx.compose.runtime.UvR31Td {
            public final /* synthetic */ FtRxP0tp eszJ2B0a;

            public MY3jR(FtRxP0tp ftRxP0tp) {
                this.eszJ2B0a = ftRxP0tp;
            }

            @Override // androidx.compose.runtime.UvR31Td
            public void dispose() {
                this.eszJ2B0a.zDWsfFRp();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(FtRxP0tp ftRxP0tp) {
            super(1);
            this.$saveableStateRegistry = ftRxP0tp;
        }

        @Override // kotlin.jvm.functions.Function1
        public final androidx.compose.runtime.UvR31Td invoke(androidx.compose.runtime.O0DWnU o0DWnU) {
            return new MY3jR(this.$saveableStateRegistry);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends Lambda implements Function2 {
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $content;
        final /* synthetic */ AndroidComposeView $owner;
        final /* synthetic */ FsJiNjAN $uriHandler;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public HicDZW(AndroidComposeView androidComposeView, FsJiNjAN fsJiNjAN, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2) {
            super(2);
            this.$owner = androidComposeView;
            this.$uriHandler = fsJiNjAN;
            this.$content = function2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1471621628, i10, -1, "androidx.compose.ui.platform.ProvideAndroidCompositionLocals.<anonymous> (AndroidCompositionLocals.android.kt:131)");
            }
            CuakH3s9.eszJ2B0a(this.$owner, this.$uriHandler, this.$content, sFMiYa, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $content;
        final /* synthetic */ AndroidComposeView $owner;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public JQAVH(AndroidComposeView androidComposeView, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2, int i10) {
            super(2);
            this.$owner = androidComposeView;
            this.$content = function2;
            this.$$changed = i10;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            AndroidCompositionLocals_androidKt.eszJ2B0a(this.$owner, this.$content, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(this.$$changed | 1));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function0 {
        public static final LNd998w INSTANCE = new LNd998w();

        public LNd998w() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final yse280u.W7Cnq5 invoke() {
            AndroidCompositionLocals_androidKt.q1ORKN("LocalResourceIdCache");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends Lambda implements Function1 {
        final /* synthetic */ Bv3FS $callbacks;
        final /* synthetic */ Context $context;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements androidx.compose.runtime.UvR31Td {
            public final /* synthetic */ Bv3FS aXYSYCVY;
            public final /* synthetic */ Context eszJ2B0a;

            public MY3jR(Context context, Bv3FS bv3FS) {
                this.eszJ2B0a = context;
                this.aXYSYCVY = bv3FS;
            }

            @Override // androidx.compose.runtime.UvR31Td
            public void dispose() {
                this.eszJ2B0a.getApplicationContext().unregisterComponentCallbacks(this.aXYSYCVY);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Lx1jI(Context context, Bv3FS bv3FS) {
            super(1);
            this.$context = context;
            this.$callbacks = bv3FS;
        }

        @Override // kotlin.jvm.functions.Function1
        public final androidx.compose.runtime.UvR31Td invoke(androidx.compose.runtime.O0DWnU o0DWnU) {
            this.$context.getApplicationContext().registerComponentCallbacks(this.$callbacks);
            return new MY3jR(this.$context, this.$callbacks);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Configuration invoke() {
            AndroidCompositionLocals_androidKt.q1ORKN("LocalConfiguration");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function0 {
        public static final N1vNRFSd INSTANCE = new N1vNRFSd();

        public N1vNRFSd() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final sw8h7mi.JQAVH invoke() {
            AndroidCompositionLocals_androidKt.q1ORKN("LocalSavedStateRegistryOwner");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function0 {
        public static final RFQ3AA8 INSTANCE = new RFQ3AA8();

        public RFQ3AA8() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final yse280u.LNd998w invoke() {
            AndroidCompositionLocals_androidKt.q1ORKN("LocalImageVectorCache");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa implements ComponentCallbacks2 {
        public final /* synthetic */ yse280u.W7Cnq5 njNibPNp;

        public SFMiYa(yse280u.W7Cnq5 w7Cnq5) {
            this.njNibPNp = w7Cnq5;
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration configuration) {
            this.njNibPNp.eszJ2B0a();
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
            this.njNibPNp.eszJ2B0a();
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int i10) {
            this.njNibPNp.eszJ2B0a();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy extends Lambda implements Function1 {
        final /* synthetic */ SFMiYa $callbacks;
        final /* synthetic */ Context $context;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements androidx.compose.runtime.UvR31Td {
            public final /* synthetic */ SFMiYa aXYSYCVY;
            public final /* synthetic */ Context eszJ2B0a;

            public MY3jR(Context context, SFMiYa sFMiYa) {
                this.eszJ2B0a = context;
                this.aXYSYCVY = sFMiYa;
            }

            @Override // androidx.compose.runtime.UvR31Td
            public void dispose() {
                this.eszJ2B0a.getApplicationContext().unregisterComponentCallbacks(this.aXYSYCVY);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VVpVRy(Context context, SFMiYa sFMiYa) {
            super(1);
            this.$context = context;
            this.$callbacks = sFMiYa;
        }

        @Override // kotlin.jvm.functions.Function1
        public final androidx.compose.runtime.UvR31Td invoke(androidx.compose.runtime.O0DWnU o0DWnU) {
            this.$context.getApplicationContext().registerComponentCallbacks(this.$callbacks);
            return new MY3jR(this.$context, this.$callbacks);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends Lambda implements Function1 {
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $configuration$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(androidx.compose.runtime.FjjWA4N fjjWA4N) {
            super(1);
            this.$configuration$delegate = fjjWA4N;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Configuration) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(Configuration configuration) {
            AndroidCompositionLocals_androidKt.eLbhX59K(this.$configuration$delegate, new Configuration(configuration));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function0 {
        public static final XbU7b INSTANCE = new XbU7b();

        public XbU7b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final View invoke() {
            AndroidCompositionLocals_androidKt.q1ORKN("LocalView");
            throw new KotlinNothingValueException();
        }
    }

    public static final Configuration aXYSYCVY(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return (Configuration) fjjWA4N.getValue();
    }

    public static final androidx.compose.runtime.HUx1xD dUI84() {
        return aXYSYCVY;
    }

    public static final void eLbhX59K(androidx.compose.runtime.FjjWA4N fjjWA4N, Configuration configuration) {
        fjjWA4N.setValue(configuration);
    }

    public static final void eszJ2B0a(AndroidComposeView androidComposeView, Function2 function2, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1396852028);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(androidComposeView) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function2) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1396852028, i11, -1, "androidx.compose.ui.platform.ProvideAndroidCompositionLocals (AndroidCompositionLocals.android.kt:91)");
            }
            Context context = androidComposeView.getContext();
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(new Configuration(context.getResources().getConfiguration()), null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new W7Cnq5(fjjWA4N);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            androidComposeView.setConfigurationChangeObserver((Function1) objSgXstV2);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = new FsJiNjAN(context);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            FsJiNjAN fsJiNjAN = (FsJiNjAN) objSgXstV3;
            AndroidComposeView.AAnYcst viewTreeOwners = androidComposeView.getViewTreeOwners();
            if (viewTreeOwners == null) {
                throw new IllegalStateException("Called when the ViewTreeOwnersAvailability is not yet in Available state");
            }
            Object objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = VaiTyLF.aXYSYCVY(androidComposeView, viewTreeOwners.aXYSYCVY());
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            FtRxP0tp ftRxP0tp = (FtRxP0tp) objSgXstV4;
            Unit unit = Unit.INSTANCE;
            boolean zANB31q = sFMiYaMK94T.aNB31q(ftRxP0tp);
            Object objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (zANB31q || objSgXstV5 == mY3jR.eszJ2B0a()) {
                objSgXstV5 = new GU39Hcg(ftRxP0tp);
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            androidx.compose.runtime.CWlPQz9u.eLbhX59K(unit, (Function1) objSgXstV5, sFMiYaMK94T, 6);
            androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{eszJ2B0a.zDWsfFRp(aXYSYCVY(fjjWA4N)), aXYSYCVY.zDWsfFRp(context), androidx.lifecycle.compose.RFQ3AA8.eLbhX59K().zDWsfFRp(viewTreeOwners.eszJ2B0a()), ivfTYNl.zDWsfFRp(viewTreeOwners.aXYSYCVY()), androidx.compose.runtime.saveable.HicDZW.zDWsfFRp().zDWsfFRp(ftRxP0tp), osx7Pl0E.zDWsfFRp(androidComposeView.getView()), eLbhX59K.zDWsfFRp(uTIfLNK0(context, aXYSYCVY(fjjWA4N), sFMiYaMK94T, 0)), zDWsfFRp.zDWsfFRp(uYRSwDm(context, sFMiYaMK94T, 0)), CuakH3s9.uYRSwDm().zDWsfFRp(Boolean.valueOf(((Boolean) sFMiYaMK94T.gA0EO(CuakH3s9.yxejkub())).booleanValue() | androidComposeView.getScrollCaptureInProgress$ui_release()))}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1471621628, true, new HicDZW(androidComposeView, fsJiNjAN, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new JQAVH(androidComposeView, function2, i10));
        }
    }

    public static final androidx.compose.runtime.HUx1xD getLocalLifecycleOwner() {
        return androidx.lifecycle.compose.RFQ3AA8.eLbhX59K();
    }

    public static final androidx.compose.runtime.HUx1xD oZ7qYn() {
        return eLbhX59K;
    }

    public static final androidx.compose.runtime.HUx1xD osx7Pl0E() {
        return eszJ2B0a;
    }

    public static final Void q1ORKN(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }

    public static final androidx.compose.runtime.HUx1xD qLLw0g() {
        return osx7Pl0E;
    }

    public static final androidx.compose.runtime.HUx1xD rjljd6i() {
        return zDWsfFRp;
    }

    public static final yse280u.LNd998w uTIfLNK0(Context context, Configuration configuration, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-485908294, i10, -1, "androidx.compose.ui.platform.obtainImageVectorCache (AndroidCompositionLocals.android.kt:172)");
        }
        Object objSgXstV = sFMiYa.sgXstV();
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
        if (objSgXstV == mY3jR.eszJ2B0a()) {
            objSgXstV = new yse280u.LNd998w();
            sFMiYa.z3luKc(objSgXstV);
        }
        yse280u.LNd998w lNd998w = (yse280u.LNd998w) objSgXstV;
        Object objSgXstV2 = sFMiYa.sgXstV();
        Object obj = objSgXstV2;
        if (objSgXstV2 == mY3jR.eszJ2B0a()) {
            Configuration configuration2 = new Configuration();
            if (configuration != null) {
                configuration2.setTo(configuration);
            }
            sFMiYa.z3luKc(configuration2);
            obj = configuration2;
        }
        Configuration configuration3 = (Configuration) obj;
        Object objSgXstV3 = sFMiYa.sgXstV();
        if (objSgXstV3 == mY3jR.eszJ2B0a()) {
            objSgXstV3 = new Bv3FS(configuration3, lNd998w);
            sFMiYa.z3luKc(objSgXstV3);
        }
        Bv3FS bv3FS = (Bv3FS) objSgXstV3;
        boolean zANB31q = sFMiYa.aNB31q(context);
        Object objSgXstV4 = sFMiYa.sgXstV();
        if (zANB31q || objSgXstV4 == mY3jR.eszJ2B0a()) {
            objSgXstV4 = new Lx1jI(context, bv3FS);
            sFMiYa.z3luKc(objSgXstV4);
        }
        androidx.compose.runtime.CWlPQz9u.eLbhX59K(lNd998w, (Function1) objSgXstV4, sFMiYa, 0);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return lNd998w;
    }

    public static final yse280u.W7Cnq5 uYRSwDm(Context context, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-1348507246, i10, -1, "androidx.compose.ui.platform.obtainResourceIdCache (AndroidCompositionLocals.android.kt:141)");
        }
        Object objSgXstV = sFMiYa.sgXstV();
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
        if (objSgXstV == mY3jR.eszJ2B0a()) {
            objSgXstV = new yse280u.W7Cnq5();
            sFMiYa.z3luKc(objSgXstV);
        }
        yse280u.W7Cnq5 w7Cnq5 = (yse280u.W7Cnq5) objSgXstV;
        Object objSgXstV2 = sFMiYa.sgXstV();
        if (objSgXstV2 == mY3jR.eszJ2B0a()) {
            objSgXstV2 = new SFMiYa(w7Cnq5);
            sFMiYa.z3luKc(objSgXstV2);
        }
        SFMiYa sFMiYa2 = (SFMiYa) objSgXstV2;
        boolean zANB31q = sFMiYa.aNB31q(context);
        Object objSgXstV3 = sFMiYa.sgXstV();
        if (zANB31q || objSgXstV3 == mY3jR.eszJ2B0a()) {
            objSgXstV3 = new VVpVRy(context, sFMiYa2);
            sFMiYa.z3luKc(objSgXstV3);
        }
        androidx.compose.runtime.CWlPQz9u.eLbhX59K(w7Cnq5, (Function1) objSgXstV3, sFMiYa, 0);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return w7Cnq5;
    }

    public static final androidx.compose.runtime.HUx1xD zPJpxWz() {
        return ivfTYNl;
    }
}
