package androidx.compose.foundation.text;

import android.view.KeyEvent;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.GJpNs6;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.BB13E1gA;
import androidx.compose.ui.platform.JyjRhy;
import androidx.compose.ui.platform.KPH7ZX6;
import com.paytm.network.utils.RedirectTrail;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class JQAVH {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.ui.text.input.O5Z56VT6 $imeOptions;
        final /* synthetic */ androidx.compose.foundation.text.selection.ZKBAd $manager;
        final /* synthetic */ PGzD6265 $state;
        final /* synthetic */ androidx.compose.ui.text.input.FsJiNjAN $textInputService;
        final /* synthetic */ QwG7ExJ $writeable$delegate;
        int label;

        /* JADX INFO: renamed from: androidx.compose.foundation.text.JQAVH$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0385AAnYcst implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ androidx.compose.foundation.text.selection.ZKBAd gmzPK;
            public final /* synthetic */ PGzD6265 njNibPNp;
            public final /* synthetic */ androidx.compose.ui.text.input.FsJiNjAN vo5p9AUA;
            public final /* synthetic */ androidx.compose.ui.text.input.O5Z56VT6 zYD7SXW6;

            public C0385AAnYcst(PGzD6265 pGzD6265, androidx.compose.ui.text.input.FsJiNjAN fsJiNjAN, androidx.compose.foundation.text.selection.ZKBAd zKBAd, androidx.compose.ui.text.input.O5Z56VT6 o5z56vt6) {
                this.njNibPNp = pGzD6265;
                this.vo5p9AUA = fsJiNjAN;
                this.gmzPK = zKBAd;
                this.zYD7SXW6 = o5z56vt6;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return eszJ2B0a(((Boolean) obj).booleanValue(), continuation);
            }

            public final Object eszJ2B0a(boolean z10, Continuation continuation) {
                if (z10 && this.njNibPNp.ivfTYNl()) {
                    JQAVH.rJCQt16(this.vo5p9AUA, this.njNibPNp, this.gmzPK.aNB31q(), this.zYD7SXW6, this.gmzPK.d3penA());
                } else {
                    JQAVH.uYRSwDm(this.njNibPNp);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function0 {
            final /* synthetic */ QwG7ExJ $writeable$delegate;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(QwG7ExJ qwG7ExJ) {
                super(0);
                this.$writeable$delegate = qwG7ExJ;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(JQAVH.aXYSYCVY(this.$writeable$delegate));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(PGzD6265 pGzD6265, QwG7ExJ qwG7ExJ, androidx.compose.ui.text.input.FsJiNjAN fsJiNjAN, androidx.compose.foundation.text.selection.ZKBAd zKBAd, androidx.compose.ui.text.input.O5Z56VT6 o5z56vt6, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$state = pGzD6265;
            this.$writeable$delegate = qwG7ExJ;
            this.$textInputService = fsJiNjAN;
            this.$manager = zKBAd;
            this.$imeOptions = o5z56vt6;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$state, this.$writeable$delegate, this.$textInputService, this.$manager, this.$imeOptions, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.flow.HicDZW hicDZWRtsRj = SvaBAkIt.rtsRj(new MY3jR(this.$writeable$delegate));
                    C0385AAnYcst c0385AAnYcst = new C0385AAnYcst(this.$state, this.$textInputService, this.$manager, this.$imeOptions);
                    this.label = 1;
                    if (hicDZWRtsRj.collect(c0385AAnYcst, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                JQAVH.uYRSwDm(this.$state);
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                JQAVH.uYRSwDm(this.$state);
                throw th2;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AXWzg4r extends Lambda implements Function1 {
        final /* synthetic */ long $position;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AXWzg4r(long j10) {
            super(1);
            this.$position = j10;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.semantics.XR9Xco) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.semantics.XR9Xco xR9Xco) {
            xR9Xco.eLbhX59K(androidx.compose.foundation.text.selection.Jg4Z0Io9.zDWsfFRp(), new androidx.compose.foundation.text.selection.JmXmcSi(androidx.compose.foundation.text.VVpVRy.Cursor, this.$position, androidx.compose.foundation.text.selection.AXWzg4r.Middle, true, null));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends Lambda implements Function1 {
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ androidx.compose.ui.focus.LksRT6 $focusRequester;
        final /* synthetic */ androidx.compose.foundation.text.selection.ZKBAd $manager;
        final /* synthetic */ androidx.compose.ui.text.input.AfGFIA $offsetMapping;
        final /* synthetic */ boolean $readOnly;
        final /* synthetic */ PGzD6265 $state;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Bv3FS(PGzD6265 pGzD6265, androidx.compose.ui.focus.LksRT6 lksRT6, boolean z10, boolean z11, androidx.compose.foundation.text.selection.ZKBAd zKBAd, androidx.compose.ui.text.input.AfGFIA afGFIA) {
            super(1);
            this.$state = pGzD6265;
            this.$focusRequester = lksRT6;
            this.$readOnly = z10;
            this.$enabled = z11;
            this.$manager = zKBAd;
            this.$offsetMapping = afGFIA;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m105invokek4lQ0M(((fu36n3.W7Cnq5) obj).bsO5Vo());
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
        public final void m105invokek4lQ0M(long j10) {
            JQAVH.jAM6dcNA(this.$state, this.$focusRequester, !this.$readOnly);
            if (this.$state.ivfTYNl() && this.$enabled) {
                if (this.$state.zDWsfFRp() == androidx.compose.foundation.text.SFMiYa.Selection) {
                    this.$manager.oyaOvpOs(fu36n3.W7Cnq5.zDWsfFRp(j10));
                    return;
                }
                B7egvu b7egvuZPJpxWz = this.$state.zPJpxWz();
                if (b7egvuZPJpxWz != null) {
                    PGzD6265 pGzD6265 = this.$state;
                    QLaNltKD.eszJ2B0a.zPJpxWz(j10, b7egvuZPJpxWz, pGzD6265.uYRSwDm(), this.$offsetMapping, pGzD6265.uTIfLNK0());
                    if (pGzD6265.bsO5Vo().qLLw0g().length() > 0) {
                        pGzD6265.nyeBEo(androidx.compose.foundation.text.SFMiYa.Cursor);
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends Lambda implements Function1 {
        final /* synthetic */ androidx.compose.ui.text.input.AfGFIA $offsetMapping;
        final /* synthetic */ PGzD6265 $state;
        final /* synthetic */ androidx.compose.ui.text.input.CWlPQz9u $value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(PGzD6265 pGzD6265, androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u, androidx.compose.ui.text.input.AfGFIA afGFIA) {
            super(1);
            this.$state = pGzD6265;
            this.$value = cWlPQz9u;
            this.$offsetMapping = afGFIA;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws Throwable {
            invoke((androidx.compose.ui.graphics.drawscope.XbU7b) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b) throws Throwable {
            B7egvu b7egvuZPJpxWz = this.$state.zPJpxWz();
            if (b7egvuZPJpxWz != null) {
                androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u = this.$value;
                PGzD6265 pGzD6265 = this.$state;
                androidx.compose.ui.text.input.AfGFIA afGFIA = this.$offsetMapping;
                QLaNltKD.eszJ2B0a.aXYSYCVY(xbU7b.oG3PNj().zDWsfFRp(), cWlPQz9u, pGzD6265.rJCQt16(), pGzD6265.eLbhX59K(), afGFIA, b7egvuZPJpxWz.osx7Pl0E(), pGzD6265.osx7Pl0E(), pGzD6265.mTWLV());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Gyx10a extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ androidx.compose.foundation.text.selection.ZKBAd $manager;
        final /* synthetic */ boolean $show;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Gyx10a(androidx.compose.foundation.text.selection.ZKBAd zKBAd, boolean z10, int i10) {
            super(2);
            this.$manager = zKBAd;
            this.$show = z10;
            this.$$changed = i10;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            JQAVH.zDWsfFRp(this.$manager, this.$show, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends Lambda implements Function1 {
        final /* synthetic */ androidx.compose.foundation.relocation.AAnYcst $bringIntoViewRequester;
        final /* synthetic */ kotlinx.coroutines.QLaNltKD $coroutineScope;
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ androidx.compose.ui.text.input.O5Z56VT6 $imeOptions;
        final /* synthetic */ androidx.compose.foundation.text.selection.ZKBAd $manager;
        final /* synthetic */ androidx.compose.ui.text.input.AfGFIA $offsetMapping;
        final /* synthetic */ boolean $readOnly;
        final /* synthetic */ PGzD6265 $state;
        final /* synthetic */ androidx.compose.ui.text.input.FsJiNjAN $textInputService;
        final /* synthetic */ androidx.compose.ui.text.input.CWlPQz9u $value;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ androidx.compose.foundation.relocation.AAnYcst $bringIntoViewRequester;
            final /* synthetic */ B7egvu $layoutResult;
            final /* synthetic */ androidx.compose.ui.text.input.AfGFIA $offsetMapping;
            final /* synthetic */ PGzD6265 $state;
            final /* synthetic */ androidx.compose.ui.text.input.CWlPQz9u $value;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(androidx.compose.foundation.relocation.AAnYcst aAnYcst, androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u, PGzD6265 pGzD6265, B7egvu b7egvu, androidx.compose.ui.text.input.AfGFIA afGFIA, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$bringIntoViewRequester = aAnYcst;
                this.$value = cWlPQz9u;
                this.$state = pGzD6265;
                this.$layoutResult = b7egvu;
                this.$offsetMapping = afGFIA;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$bringIntoViewRequester, this.$value, this.$state, this.$layoutResult, this.$offsetMapping, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    androidx.compose.foundation.relocation.AAnYcst aAnYcst = this.$bringIntoViewRequester;
                    androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u = this.$value;
                    UjGBKKw ujGBKKwBsO5Vo = this.$state.bsO5Vo();
                    androidx.compose.ui.text.QLaNltKD qLaNltKDOsx7Pl0E = this.$layoutResult.osx7Pl0E();
                    androidx.compose.ui.text.input.AfGFIA afGFIA = this.$offsetMapping;
                    this.label = 1;
                    if (JQAVH.uTIfLNK0(aAnYcst, cWlPQz9u, ujGBKKwBsO5Vo, qLaNltKDOsx7Pl0E, afGFIA, this) == coroutine_suspended) {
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
        public HicDZW(PGzD6265 pGzD6265, boolean z10, boolean z11, androidx.compose.ui.text.input.FsJiNjAN fsJiNjAN, androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u, androidx.compose.ui.text.input.O5Z56VT6 o5z56vt6, androidx.compose.ui.text.input.AfGFIA afGFIA, androidx.compose.foundation.text.selection.ZKBAd zKBAd, kotlinx.coroutines.QLaNltKD qLaNltKD, androidx.compose.foundation.relocation.AAnYcst aAnYcst) {
            super(1);
            this.$state = pGzD6265;
            this.$enabled = z10;
            this.$readOnly = z11;
            this.$textInputService = fsJiNjAN;
            this.$value = cWlPQz9u;
            this.$imeOptions = o5z56vt6;
            this.$offsetMapping = afGFIA;
            this.$manager = zKBAd;
            this.$coroutineScope = qLaNltKD;
            this.$bringIntoViewRequester = aAnYcst;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.focus.ItX6BnZf) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.focus.ItX6BnZf itX6BnZf) {
            B7egvu b7egvuZPJpxWz;
            if (this.$state.ivfTYNl() == itX6BnZf.isFocused()) {
                return;
            }
            this.$state.wtGiK9b(itX6BnZf.isFocused());
            if (this.$state.ivfTYNl() && this.$enabled && !this.$readOnly) {
                JQAVH.rJCQt16(this.$textInputService, this.$state, this.$value, this.$imeOptions, this.$offsetMapping);
            } else {
                JQAVH.uYRSwDm(this.$state);
            }
            if (itX6BnZf.isFocused() && (b7egvuZPJpxWz = this.$state.zPJpxWz()) != null) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(this.$coroutineScope, null, null, new MY3jR(this.$bringIntoViewRequester, this.$value, this.$state, b7egvuZPJpxWz, this.$offsetMapping, null), 3, null);
            }
            if (itX6BnZf.isFocused()) {
                return;
            }
            androidx.compose.foundation.text.selection.ZKBAd.n84TFkA9(this.$manager, null, 1, null);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.JQAVH$JQAVH, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0386JQAVH extends Lambda implements Function1 {
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ androidx.compose.foundation.text.selection.ZKBAd $manager;
        final /* synthetic */ androidx.compose.ui.text.input.AfGFIA $offsetMapping;
        final /* synthetic */ PGzD6265 $state;
        final /* synthetic */ androidx.compose.ui.text.input.CWlPQz9u $value;
        final /* synthetic */ JyjRhy $windowInfo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0386JQAVH(PGzD6265 pGzD6265, boolean z10, JyjRhy jyjRhy, androidx.compose.foundation.text.selection.ZKBAd zKBAd, androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u, androidx.compose.ui.text.input.AfGFIA afGFIA) {
            super(1);
            this.$state = pGzD6265;
            this.$enabled = z10;
            this.$windowInfo = jyjRhy;
            this.$manager = zKBAd;
            this.$value = cWlPQz9u;
            this.$offsetMapping = afGFIA;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.layout.Jg4Z0Io9) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9) {
            this.$state.fk0tr(jg4Z0Io9);
            B7egvu b7egvuZPJpxWz = this.$state.zPJpxWz();
            if (b7egvuZPJpxWz != null) {
                b7egvuZPJpxWz.rjljd6i(jg4Z0Io9);
            }
            if (this.$enabled) {
                if (this.$state.zDWsfFRp() == androidx.compose.foundation.text.SFMiYa.Selection) {
                    if (this.$state.rtsRj() && this.$windowInfo.eszJ2B0a()) {
                        this.$manager.qCP0O();
                    } else {
                        this.$manager.m7KrVcu();
                    }
                    this.$state.sgXstV(androidx.compose.foundation.text.selection.EY5bX.eLbhX59K(this.$manager, true));
                    this.$state.myMyVU(androidx.compose.foundation.text.selection.EY5bX.eLbhX59K(this.$manager, false));
                    this.$state.d3penA(androidx.compose.ui.text.Kuh1mAB7.oZ7qYn(this.$value.dUI84()));
                } else if (this.$state.zDWsfFRp() == androidx.compose.foundation.text.SFMiYa.Cursor) {
                    this.$state.d3penA(androidx.compose.foundation.text.selection.EY5bX.eLbhX59K(this.$manager, true));
                }
                JQAVH.yxejkub(this.$state, this.$value, this.$offsetMapping);
                B7egvu b7egvuZPJpxWz2 = this.$state.zPJpxWz();
                if (b7egvuZPJpxWz2 != null) {
                    PGzD6265 pGzD6265 = this.$state;
                    androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u = this.$value;
                    androidx.compose.ui.text.input.AfGFIA afGFIA = this.$offsetMapping;
                    androidx.compose.ui.text.input.VX4rr vX4rrDUI84 = pGzD6265.dUI84();
                    if (vX4rrDUI84 == null || !pGzD6265.ivfTYNl()) {
                        return;
                    }
                    QLaNltKD.eszJ2B0a.qLLw0g(vX4rrDUI84, cWlPQz9u, afGFIA, b7egvuZPJpxWz2);
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Jg4Z0Io9 extends Lambda implements Function1 {
        final /* synthetic */ androidx.compose.foundation.text.selection.ZKBAd $manager;
        final /* synthetic */ PGzD6265 $state;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Jg4Z0Io9(PGzD6265 pGzD6265, androidx.compose.foundation.text.selection.ZKBAd zKBAd) {
            super(1);
            this.$state = pGzD6265;
            this.$manager = zKBAd;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return m106invokeZmokQxo(((ye1h9u.AAnYcst) obj).osx7Pl0E());
        }

        /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
        public final Boolean m106invokeZmokQxo(KeyEvent keyEvent) {
            boolean z10;
            if (this.$state.zDWsfFRp() == androidx.compose.foundation.text.SFMiYa.Selection && androidx.compose.foundation.text.AXWzg4r.eszJ2B0a(keyEvent)) {
                z10 = true;
                androidx.compose.foundation.text.selection.ZKBAd.n84TFkA9(this.$manager, null, 1, null);
            } else {
                z10 = false;
            }
            return Boolean.valueOf(z10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JmXmcSi extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ androidx.compose.foundation.text.selection.ZKBAd $manager;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JmXmcSi(androidx.compose.foundation.text.selection.ZKBAd zKBAd, int i10) {
            super(2);
            this.$manager = zKBAd;
            this.$$changed = i10;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            JQAVH.ivfTYNl(this.$manager, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function1 {
        final /* synthetic */ androidx.compose.ui.text.input.O5Z56VT6 $imeOptions;
        final /* synthetic */ PGzD6265 $state;
        final /* synthetic */ androidx.compose.ui.text.input.FsJiNjAN $textInputService;
        final /* synthetic */ androidx.compose.ui.text.input.CWlPQz9u $value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(PGzD6265 pGzD6265, androidx.compose.ui.text.input.FsJiNjAN fsJiNjAN, androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u, androidx.compose.ui.text.input.O5Z56VT6 o5z56vt6) {
            super(1);
            this.$state = pGzD6265;
            this.$textInputService = fsJiNjAN;
            this.$value = cWlPQz9u;
            this.$imeOptions = o5z56vt6;
        }

        @Override // kotlin.jvm.functions.Function1
        public final androidx.compose.runtime.UvR31Td invoke(androidx.compose.runtime.O0DWnU o0DWnU) {
            if (this.$state.ivfTYNl()) {
                PGzD6265 pGzD6265 = this.$state;
                pGzD6265.gA0EO(QLaNltKD.eszJ2B0a.rjljd6i(this.$textInputService, this.$value, pGzD6265.uYRSwDm(), this.$imeOptions, this.$state.uTIfLNK0(), this.$state.q1ORKN()));
            }
            return new MY3jR();
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements androidx.compose.runtime.UvR31Td {
            @Override // androidx.compose.runtime.UvR31Td
            public void dispose() {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends Lambda implements Function1 {
        final /* synthetic */ PGzD6265 $state;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Lx1jI(PGzD6265 pGzD6265) {
            super(1);
            this.$state = pGzD6265;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Boolean) obj).booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z10) {
            this.$state.jdF33N(z10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.text.QLaNltKD) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.text.QLaNltKD qLaNltKD) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function2 {
        final /* synthetic */ androidx.compose.foundation.relocation.AAnYcst $bringIntoViewRequester;
        final /* synthetic */ androidx.compose.ui.JQAVH $cursorModifier;
        final /* synthetic */ Function3<Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit>, androidx.compose.runtime.SFMiYa, Integer, Unit> $decorationBox;
        final /* synthetic */ fxz8mb.LNd998w $density;
        final /* synthetic */ androidx.compose.ui.JQAVH $drawModifier;
        final /* synthetic */ androidx.compose.ui.JQAVH $magnifierModifier;
        final /* synthetic */ androidx.compose.foundation.text.selection.ZKBAd $manager;
        final /* synthetic */ int $maxLines;
        final /* synthetic */ int $minLines;
        final /* synthetic */ androidx.compose.ui.text.input.AfGFIA $offsetMapping;
        final /* synthetic */ androidx.compose.ui.JQAVH $onPositionedModifier;
        final /* synthetic */ Function1<androidx.compose.ui.text.QLaNltKD, Unit> $onTextLayout;
        final /* synthetic */ boolean $readOnly;
        final /* synthetic */ AL02fFI $scrollerPosition;
        final /* synthetic */ boolean $showHandleAndMagnifier;
        final /* synthetic */ PGzD6265 $state;
        final /* synthetic */ androidx.compose.ui.text.ZTkvew3 $textStyle;
        final /* synthetic */ androidx.compose.ui.text.input.CWlPQz9u $value;
        final /* synthetic */ androidx.compose.ui.text.input.B7egvu $visualTransformation;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function2 {
            final /* synthetic */ androidx.compose.foundation.relocation.AAnYcst $bringIntoViewRequester;
            final /* synthetic */ androidx.compose.ui.JQAVH $cursorModifier;
            final /* synthetic */ fxz8mb.LNd998w $density;
            final /* synthetic */ androidx.compose.ui.JQAVH $drawModifier;
            final /* synthetic */ androidx.compose.ui.JQAVH $magnifierModifier;
            final /* synthetic */ androidx.compose.foundation.text.selection.ZKBAd $manager;
            final /* synthetic */ int $maxLines;
            final /* synthetic */ int $minLines;
            final /* synthetic */ androidx.compose.ui.text.input.AfGFIA $offsetMapping;
            final /* synthetic */ androidx.compose.ui.JQAVH $onPositionedModifier;
            final /* synthetic */ Function1<androidx.compose.ui.text.QLaNltKD, Unit> $onTextLayout;
            final /* synthetic */ boolean $readOnly;
            final /* synthetic */ AL02fFI $scrollerPosition;
            final /* synthetic */ boolean $showHandleAndMagnifier;
            final /* synthetic */ PGzD6265 $state;
            final /* synthetic */ androidx.compose.ui.text.ZTkvew3 $textStyle;
            final /* synthetic */ androidx.compose.ui.text.input.CWlPQz9u $value;
            final /* synthetic */ androidx.compose.ui.text.input.B7egvu $visualTransformation;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class AAnYcst extends Lambda implements Function0 {
                final /* synthetic */ PGzD6265 $state;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AAnYcst(PGzD6265 pGzD6265) {
                    super(0);
                    this.$state = pGzD6265;
                }

                @Override // kotlin.jvm.functions.Function0
                public final B7egvu invoke() {
                    return this.$state.zPJpxWz();
                }
            }

            /* JADX INFO: renamed from: androidx.compose.foundation.text.JQAVH$N1vNRFSd$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0387MY3jR extends Lambda implements Function2 {
                final /* synthetic */ fxz8mb.LNd998w $density;
                final /* synthetic */ androidx.compose.foundation.text.selection.ZKBAd $manager;
                final /* synthetic */ int $maxLines;
                final /* synthetic */ androidx.compose.ui.text.input.AfGFIA $offsetMapping;
                final /* synthetic */ Function1<androidx.compose.ui.text.QLaNltKD, Unit> $onTextLayout;
                final /* synthetic */ boolean $readOnly;
                final /* synthetic */ boolean $showHandleAndMagnifier;
                final /* synthetic */ PGzD6265 $state;
                final /* synthetic */ androidx.compose.ui.text.input.CWlPQz9u $value;

                /* JADX INFO: renamed from: androidx.compose.foundation.text.JQAVH$N1vNRFSd$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C0388MY3jR implements androidx.compose.ui.layout.UvR31Td {
                    public final /* synthetic */ Function1 aXYSYCVY;
                    public final /* synthetic */ androidx.compose.ui.text.input.CWlPQz9u eLbhX59K;
                    public final /* synthetic */ PGzD6265 eszJ2B0a;
                    public final /* synthetic */ fxz8mb.LNd998w ivfTYNl;
                    public final /* synthetic */ int osx7Pl0E;
                    public final /* synthetic */ androidx.compose.ui.text.input.AfGFIA zDWsfFRp;

                    /* JADX INFO: renamed from: androidx.compose.foundation.text.JQAVH$N1vNRFSd$MY3jR$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: Obfuscated */
                    public static final class C0389MY3jR extends Lambda implements Function1 {
                        public static final C0389MY3jR INSTANCE = new C0389MY3jR();

                        public C0389MY3jR() {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.layout.CuakH3s9.MY3jR) obj);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.layout.CuakH3s9.MY3jR mY3jR) {
                        }
                    }

                    public C0388MY3jR(PGzD6265 pGzD6265, Function1 function1, androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u, androidx.compose.ui.text.input.AfGFIA afGFIA, fxz8mb.LNd998w lNd998w, int i10) {
                        this.eszJ2B0a = pGzD6265;
                        this.aXYSYCVY = function1;
                        this.eLbhX59K = cWlPQz9u;
                        this.zDWsfFRp = afGFIA;
                        this.ivfTYNl = lNd998w;
                        this.osx7Pl0E = i10;
                    }

                    @Override // androidx.compose.ui.layout.UvR31Td
                    public int maxIntrinsicWidth(androidx.compose.ui.layout.NUIvmoc nUIvmoc, List list, int i10) {
                        this.eszJ2B0a.bsO5Vo().uTIfLNK0(nUIvmoc.getLayoutDirection());
                        return this.eszJ2B0a.bsO5Vo().eLbhX59K();
                    }

                    @Override // androidx.compose.ui.layout.UvR31Td
                    /* JADX INFO: renamed from: measure-3p2s80s */
                    public androidx.compose.ui.layout.O0DWnU mo12measure3p2s80s(androidx.compose.ui.layout.QLaNltKD qLaNltKD, List list, long j10) {
                        androidx.compose.runtime.snapshots.Lx1jI.MY3jR mY3jR = androidx.compose.runtime.snapshots.Lx1jI.ivfTYNl;
                        PGzD6265 pGzD6265 = this.eszJ2B0a;
                        androidx.compose.runtime.snapshots.Lx1jI lx1jIZDWsfFRp = mY3jR.zDWsfFRp();
                        Function1 function1OZ7qYn = lx1jIZDWsfFRp != null ? lx1jIZDWsfFRp.oZ7qYn() : null;
                        androidx.compose.runtime.snapshots.Lx1jI lx1jIOsx7Pl0E = mY3jR.osx7Pl0E(lx1jIZDWsfFRp);
                        try {
                            B7egvu b7egvuZPJpxWz = pGzD6265.zPJpxWz();
                            mY3jR.uTIfLNK0(lx1jIZDWsfFRp, lx1jIOsx7Pl0E, function1OZ7qYn);
                            androidx.compose.ui.text.QLaNltKD qLaNltKDOsx7Pl0E = b7egvuZPJpxWz != null ? b7egvuZPJpxWz.osx7Pl0E() : null;
                            Triple tripleZDWsfFRp = QLaNltKD.eszJ2B0a.zDWsfFRp(this.eszJ2B0a.bsO5Vo(), j10, qLaNltKD.getLayoutDirection(), qLaNltKDOsx7Pl0E);
                            int iIntValue = ((Number) tripleZDWsfFRp.component1()).intValue();
                            int iIntValue2 = ((Number) tripleZDWsfFRp.component2()).intValue();
                            androidx.compose.ui.text.QLaNltKD qLaNltKD2 = (androidx.compose.ui.text.QLaNltKD) tripleZDWsfFRp.component3();
                            if (!Intrinsics.areEqual(qLaNltKDOsx7Pl0E, qLaNltKD2)) {
                                this.eszJ2B0a.z3luKc(new B7egvu(qLaNltKD2, null, b7egvuZPJpxWz != null ? b7egvuZPJpxWz.aXYSYCVY() : null, 2, null));
                                this.aXYSYCVY.invoke(qLaNltKD2);
                                JQAVH.yxejkub(this.eszJ2B0a, this.eLbhX59K, this.zDWsfFRp);
                            }
                            this.eszJ2B0a.egsKh(this.ivfTYNl.n84TFkA9(this.osx7Pl0E == 1 ? QChIE25g.eszJ2B0a(qLaNltKD2.uTIfLNK0(0)) : 0));
                            return qLaNltKD.qTUhfZ(iIntValue, iIntValue2, MapsKt.mapOf(TuplesKt.to(androidx.compose.ui.layout.AAnYcst.eszJ2B0a(), Integer.valueOf(Math.round(qLaNltKD2.oZ7qYn()))), TuplesKt.to(androidx.compose.ui.layout.AAnYcst.aXYSYCVY(), Integer.valueOf(Math.round(qLaNltKD2.qLLw0g())))), C0389MY3jR.INSTANCE);
                        } catch (Throwable th2) {
                            mY3jR.uTIfLNK0(lx1jIZDWsfFRp, lx1jIOsx7Pl0E, function1OZ7qYn);
                            throw th2;
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C0387MY3jR(androidx.compose.foundation.text.selection.ZKBAd zKBAd, PGzD6265 pGzD6265, boolean z10, boolean z11, Function1<? super androidx.compose.ui.text.QLaNltKD, Unit> function1, androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u, androidx.compose.ui.text.input.AfGFIA afGFIA, fxz8mb.LNd998w lNd998w, int i10) {
                    super(2);
                    this.$manager = zKBAd;
                    this.$state = pGzD6265;
                    this.$showHandleAndMagnifier = z10;
                    this.$readOnly = z11;
                    this.$onTextLayout = function1;
                    this.$value = cWlPQz9u;
                    this.$offsetMapping = afGFIA;
                    this.$density = lNd998w;
                    this.$maxLines = i10;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Code duplicated, block: B:33:0x00c9  */
                public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                    boolean z10;
                    if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                        sFMiYa.qLLw0g();
                        return;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-363167407, i10, -1, "androidx.compose.foundation.text.CoreTextField.<anonymous>.<anonymous>.<anonymous> (CoreTextField.kt:721)");
                    }
                    C0388MY3jR c0388MY3jR = new C0388MY3jR(this.$state, this.$onTextLayout, this.$value, this.$offsetMapping, this.$density, this.$maxLines);
                    androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                    int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, mY3jR);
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
                    androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, c0388MY3jR, mY3jR2.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                    Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                    sFMiYa.dUI84();
                    androidx.compose.foundation.text.selection.ZKBAd zKBAd = this.$manager;
                    if (this.$state.zDWsfFRp() == androidx.compose.foundation.text.SFMiYa.None || this.$state.rjljd6i() == null) {
                        z10 = false;
                    } else {
                        androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9Rjljd6i = this.$state.rjljd6i();
                        Intrinsics.checkNotNull(jg4Z0Io9Rjljd6i);
                        if (jg4Z0Io9Rjljd6i.oyaOvpOs() && this.$showHandleAndMagnifier) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    }
                    JQAVH.zDWsfFRp(zKBAd, z10, sFMiYa, 0);
                    if (this.$state.zDWsfFRp() == androidx.compose.foundation.text.SFMiYa.Cursor && !this.$readOnly && this.$showHandleAndMagnifier) {
                        sFMiYa.rJCQt16(-2032274);
                        JQAVH.ivfTYNl(this.$manager, sFMiYa, 0);
                        sFMiYa.uYRSwDm();
                    } else {
                        sFMiYa.rJCQt16(-1955394);
                        sFMiYa.uYRSwDm();
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public MY3jR(PGzD6265 pGzD6265, androidx.compose.ui.text.ZTkvew3 zTkvew3, int i10, int i11, AL02fFI aL02fFI, androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u, androidx.compose.ui.text.input.B7egvu b7egvu, androidx.compose.ui.JQAVH jqavh, androidx.compose.ui.JQAVH jqavh2, androidx.compose.ui.JQAVH jqavh3, androidx.compose.ui.JQAVH jqavh4, androidx.compose.foundation.relocation.AAnYcst aAnYcst, androidx.compose.foundation.text.selection.ZKBAd zKBAd, boolean z10, boolean z11, Function1<? super androidx.compose.ui.text.QLaNltKD, Unit> function1, androidx.compose.ui.text.input.AfGFIA afGFIA, fxz8mb.LNd998w lNd998w) {
                super(2);
                this.$state = pGzD6265;
                this.$textStyle = zTkvew3;
                this.$minLines = i10;
                this.$maxLines = i11;
                this.$scrollerPosition = aL02fFI;
                this.$value = cWlPQz9u;
                this.$visualTransformation = b7egvu;
                this.$cursorModifier = jqavh;
                this.$drawModifier = jqavh2;
                this.$onPositionedModifier = jqavh3;
                this.$magnifierModifier = jqavh4;
                this.$bringIntoViewRequester = aAnYcst;
                this.$manager = zKBAd;
                this.$showHandleAndMagnifier = z10;
                this.$readOnly = z11;
                this.$onTextLayout = function1;
                this.$offsetMapping = afGFIA;
                this.$density = lNd998w;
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
                    androidx.compose.runtime.Gyx10a.rrOpSI(2032502107, i10, -1, "androidx.compose.foundation.text.CoreTextField.<anonymous>.<anonymous> (CoreTextField.kt:698)");
                }
                androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.foundation.text.U080F.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.qLLw0g(androidx.compose.ui.JQAVH.eszJ2B0a, this.$state.qLLw0g(), 0.0f, 2, null), this.$textStyle, this.$minLines, this.$maxLines);
                AL02fFI aL02fFI = this.$scrollerPosition;
                androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u = this.$value;
                androidx.compose.ui.text.input.B7egvu b7egvu = this.$visualTransformation;
                boolean zANB31q = sFMiYa.aNB31q(this.$state);
                PGzD6265 pGzD6265 = this.$state;
                Object objSgXstV = sFMiYa.sgXstV();
                if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new AAnYcst(pGzD6265);
                    sFMiYa.z3luKc(objSgXstV);
                }
                androidx.compose.foundation.text.selection.AliKj1I.eszJ2B0a(androidx.compose.foundation.relocation.LNd998w.aXYSYCVY(ZnYtB8l.eszJ2B0a(ZQB7k.eLbhX59K(jqavhEszJ2B0a, aL02fFI, cWlPQz9u, b7egvu, (Function0) objSgXstV).ivfTYNl(this.$cursorModifier).ivfTYNl(this.$drawModifier), this.$textStyle).ivfTYNl(this.$onPositionedModifier).ivfTYNl(this.$magnifierModifier), this.$bringIntoViewRequester), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-363167407, true, new C0387MY3jR(this.$manager, this.$state, this.$showHandleAndMagnifier, this.$readOnly, this.$onTextLayout, this.$value, this.$offsetMapping, this.$density, this.$maxLines), sFMiYa, 54), sFMiYa, 48, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public N1vNRFSd(Function3<? super Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit>, ? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function3, PGzD6265 pGzD6265, androidx.compose.ui.text.ZTkvew3 zTkvew3, int i10, int i11, AL02fFI aL02fFI, androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u, androidx.compose.ui.text.input.B7egvu b7egvu, androidx.compose.ui.JQAVH jqavh, androidx.compose.ui.JQAVH jqavh2, androidx.compose.ui.JQAVH jqavh3, androidx.compose.ui.JQAVH jqavh4, androidx.compose.foundation.relocation.AAnYcst aAnYcst, androidx.compose.foundation.text.selection.ZKBAd zKBAd, boolean z10, boolean z11, Function1<? super androidx.compose.ui.text.QLaNltKD, Unit> function1, androidx.compose.ui.text.input.AfGFIA afGFIA, fxz8mb.LNd998w lNd998w) {
            super(2);
            this.$decorationBox = function3;
            this.$state = pGzD6265;
            this.$textStyle = zTkvew3;
            this.$minLines = i10;
            this.$maxLines = i11;
            this.$scrollerPosition = aL02fFI;
            this.$value = cWlPQz9u;
            this.$visualTransformation = b7egvu;
            this.$cursorModifier = jqavh;
            this.$drawModifier = jqavh2;
            this.$onPositionedModifier = jqavh3;
            this.$magnifierModifier = jqavh4;
            this.$bringIntoViewRequester = aAnYcst;
            this.$manager = zKBAd;
            this.$showHandleAndMagnifier = z10;
            this.$readOnly = z11;
            this.$onTextLayout = function1;
            this.$offsetMapping = afGFIA;
            this.$density = lNd998w;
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
                androidx.compose.runtime.Gyx10a.rrOpSI(-374338080, i10, -1, "androidx.compose.foundation.text.CoreTextField.<anonymous> (CoreTextField.kt:695)");
            }
            this.$decorationBox.invoke(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2032502107, true, new MY3jR(this.$state, this.$textStyle, this.$minLines, this.$maxLines, this.$scrollerPosition, this.$value, this.$visualTransformation, this.$cursorModifier, this.$drawModifier, this.$onPositionedModifier, this.$magnifierModifier, this.$bringIntoViewRequester, this.$manager, this.$showHandleAndMagnifier, this.$readOnly, this.$onTextLayout, this.$offsetMapping, this.$density), sFMiYa, 54), sFMiYa, 6);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class NUIvmoc implements androidx.compose.foundation.text.selection.HicDZW {
        public final /* synthetic */ long eszJ2B0a;

        public NUIvmoc(long j10) {
            this.eszJ2B0a = j10;
        }

        @Override // androidx.compose.foundation.text.selection.HicDZW
        public final long eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class O5Z56VT6 extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.foundation.text.selection.ZKBAd $manager;
        final /* synthetic */ UvR31Td $observer;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ androidx.compose.ui.input.pointer.RNKsLmd $$this$pointerInput;
            final /* synthetic */ androidx.compose.foundation.text.selection.ZKBAd $manager;
            final /* synthetic */ UvR31Td $observer;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class AAnYcst extends SuspendLambda implements Function2 {
                final /* synthetic */ androidx.compose.ui.input.pointer.RNKsLmd $$this$pointerInput;
                final /* synthetic */ androidx.compose.foundation.text.selection.ZKBAd $manager;
                int label;

                /* JADX INFO: renamed from: androidx.compose.foundation.text.JQAVH$O5Z56VT6$MY3jR$AAnYcst$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C0390MY3jR extends Lambda implements Function1 {
                    final /* synthetic */ androidx.compose.foundation.text.selection.ZKBAd $manager;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C0390MY3jR(androidx.compose.foundation.text.selection.ZKBAd zKBAd) {
                        super(1);
                        this.$manager = zKBAd;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m107invokek4lQ0M(((fu36n3.W7Cnq5) obj).bsO5Vo());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
                    public final void m107invokek4lQ0M(long j10) {
                        this.$manager.qCP0O();
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AAnYcst(androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd, androidx.compose.foundation.text.selection.ZKBAd zKBAd, Continuation<? super AAnYcst> continuation) {
                    super(2, continuation);
                    this.$$this$pointerInput = rNKsLmd;
                    this.$manager = zKBAd;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AAnYcst(this.$$this$pointerInput, this.$manager, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd = this.$$this$pointerInput;
                        C0390MY3jR c0390MY3jR = new C0390MY3jR(this.$manager);
                        this.label = 1;
                        if (androidx.compose.foundation.gestures.YcaGN.zPJpxWz(rNKsLmd, null, null, null, c0390MY3jR, this, 7, null) == coroutine_suspended) {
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
                    return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: renamed from: androidx.compose.foundation.text.JQAVH$O5Z56VT6$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0391MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ androidx.compose.ui.input.pointer.RNKsLmd $$this$pointerInput;
                final /* synthetic */ UvR31Td $observer;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0391MY3jR(androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd, UvR31Td uvR31Td, Continuation<? super C0391MY3jR> continuation) {
                    super(2, continuation);
                    this.$$this$pointerInput = rNKsLmd;
                    this.$observer = uvR31Td;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0391MY3jR(this.$$this$pointerInput, this.$observer, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd = this.$$this$pointerInput;
                        UvR31Td uvR31Td = this.$observer;
                        this.label = 1;
                        if (GMtmhHQ.eLbhX59K(rNKsLmd, uvR31Td, this) == coroutine_suspended) {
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
                    return ((C0391MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd, UvR31Td uvR31Td, androidx.compose.foundation.text.selection.ZKBAd zKBAd, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$$this$pointerInput = rNKsLmd;
                this.$observer = uvR31Td;
                this.$manager = zKBAd;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.$$this$pointerInput, this.$observer, this.$manager, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
                kotlinx.coroutines.CWlPQz9u cWlPQz9u = kotlinx.coroutines.CWlPQz9u.UNDISPATCHED;
                kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, cWlPQz9u, new C0391MY3jR(this.$$this$pointerInput, this.$observer, null), 1, null);
                kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, cWlPQz9u, new AAnYcst(this.$$this$pointerInput, this.$manager, null), 1, null);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public O5Z56VT6(UvR31Td uvR31Td, androidx.compose.foundation.text.selection.ZKBAd zKBAd, Continuation<? super O5Z56VT6> continuation) {
            super(2, continuation);
            this.$observer = uvR31Td;
            this.$manager = zKBAd;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            O5Z56VT6 o5z56vt6 = new O5Z56VT6(this.$observer, this.$manager, continuation);
            o5z56vt6.L$0 = obj;
            return o5z56vt6;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd, Continuation<? super Unit> continuation) {
            return ((O5Z56VT6) create(rNKsLmd, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                MY3jR mY3jR = new MY3jR((androidx.compose.ui.input.pointer.RNKsLmd) this.L$0, this.$observer, this.$manager, null);
                this.label = 1;
                if (kotlinx.coroutines.YcaGN.dUI84(mY3jR, this) == coroutine_suspended) {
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
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        final /* synthetic */ androidx.compose.foundation.text.selection.ZKBAd $manager;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements androidx.compose.runtime.UvR31Td {
            public final /* synthetic */ androidx.compose.foundation.text.selection.ZKBAd eszJ2B0a;

            public MY3jR(androidx.compose.foundation.text.selection.ZKBAd zKBAd) {
                this.eszJ2B0a = zKBAd;
            }

            @Override // androidx.compose.runtime.UvR31Td
            public void dispose() {
                this.eszJ2B0a.m7KrVcu();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(androidx.compose.foundation.text.selection.ZKBAd zKBAd) {
            super(1);
            this.$manager = zKBAd;
        }

        @Override // kotlin.jvm.functions.Function1
        public final androidx.compose.runtime.UvR31Td invoke(androidx.compose.runtime.O0DWnU o0DWnU) {
            return new MY3jR(this.$manager);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa extends Lambda implements Function1 {
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ androidx.compose.ui.focus.LksRT6 $focusRequester;
        final /* synthetic */ androidx.compose.ui.text.input.O5Z56VT6 $imeOptions;
        final /* synthetic */ boolean $isPassword;
        final /* synthetic */ androidx.compose.foundation.text.selection.ZKBAd $manager;
        final /* synthetic */ androidx.compose.ui.text.input.AfGFIA $offsetMapping;
        final /* synthetic */ boolean $readOnly;
        final /* synthetic */ PGzD6265 $state;
        final /* synthetic */ androidx.compose.ui.text.input.ZnYtB8l $transformedText;
        final /* synthetic */ androidx.compose.ui.text.input.CWlPQz9u $value;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends Lambda implements Function1 {
            final /* synthetic */ PGzD6265 $state;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(PGzD6265 pGzD6265) {
                super(1);
                this.$state = pGzD6265;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(List<androidx.compose.ui.text.QLaNltKD> list) {
                boolean z10;
                if (this.$state.zPJpxWz() != null) {
                    B7egvu b7egvuZPJpxWz = this.$state.zPJpxWz();
                    Intrinsics.checkNotNull(b7egvuZPJpxWz);
                    list.add(b7egvuZPJpxWz.osx7Pl0E());
                    z10 = true;
                } else {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class GU39Hcg extends Lambda implements Function0 {
            final /* synthetic */ androidx.compose.foundation.text.selection.ZKBAd $manager;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public GU39Hcg(androidx.compose.foundation.text.selection.ZKBAd zKBAd) {
                super(0);
                this.$manager = zKBAd;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                androidx.compose.foundation.text.selection.ZKBAd.sMxPLer(this.$manager, false, 1, null);
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class HicDZW extends Lambda implements Function0 {
            final /* synthetic */ androidx.compose.foundation.text.selection.ZKBAd $manager;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public HicDZW(androidx.compose.foundation.text.selection.ZKBAd zKBAd) {
                super(0);
                this.$manager = zKBAd;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                androidx.compose.foundation.text.selection.ZKBAd.mTWLV(this.$manager, false, 1, null);
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.text.JQAVH$SFMiYa$JQAVH, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0392JQAVH extends Lambda implements Function0 {
            final /* synthetic */ androidx.compose.foundation.text.selection.ZKBAd $manager;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0392JQAVH(androidx.compose.foundation.text.selection.ZKBAd zKBAd) {
                super(0);
                this.$manager = zKBAd;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                this.$manager.rtsRj();
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w extends Lambda implements Function1 {
            final /* synthetic */ boolean $enabled;
            final /* synthetic */ boolean $readOnly;
            final /* synthetic */ PGzD6265 $state;
            final /* synthetic */ androidx.compose.ui.semantics.XR9Xco $this_semantics;
            final /* synthetic */ androidx.compose.ui.text.input.CWlPQz9u $value;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LNd998w(boolean z10, boolean z11, PGzD6265 pGzD6265, androidx.compose.ui.semantics.XR9Xco xR9Xco, androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u) {
                super(1);
                this.$readOnly = z10;
                this.$enabled = z11;
                this.$state = pGzD6265;
                this.$this_semantics = xR9Xco;
                this.$value = cWlPQz9u;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(androidx.compose.ui.text.LNd998w lNd998w) {
                Unit unit;
                if (this.$readOnly || !this.$enabled) {
                    return Boolean.FALSE;
                }
                androidx.compose.ui.text.input.VX4rr vX4rrDUI84 = this.$state.dUI84();
                if (vX4rrDUI84 != null) {
                    PGzD6265 pGzD6265 = this.$state;
                    QLaNltKD.eszJ2B0a.dUI84(CollectionsKt.listOf((Object[]) new androidx.compose.ui.text.input.HicDZW[]{new androidx.compose.ui.text.input.SFMiYa(), new androidx.compose.ui.text.input.MY3jR(lNd998w, 1)}), pGzD6265.uYRSwDm(), pGzD6265.uTIfLNK0(), vX4rrDUI84);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u = this.$value;
                    this.$state.uTIfLNK0().invoke(new androidx.compose.ui.text.input.CWlPQz9u(StringsKt.replaceRange((CharSequence) cWlPQz9u.oZ7qYn(), androidx.compose.ui.text.Kuh1mAB7.uYRSwDm(cWlPQz9u.dUI84()), androidx.compose.ui.text.Kuh1mAB7.rjljd6i(cWlPQz9u.dUI84()), (CharSequence) lNd998w).toString(), androidx.compose.ui.text.ECK8f.eszJ2B0a(androidx.compose.ui.text.Kuh1mAB7.uYRSwDm(cWlPQz9u.dUI84()) + lNd998w.length()), (androidx.compose.ui.text.Kuh1mAB7) null, 4, (DefaultConstructorMarker) null));
                }
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function0 {
            final /* synthetic */ androidx.compose.foundation.text.selection.ZKBAd $manager;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(androidx.compose.foundation.text.selection.ZKBAd zKBAd) {
                super(0);
                this.$manager = zKBAd;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                this.$manager.hOK23P5();
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class N1vNRFSd extends Lambda implements Function3 {
            final /* synthetic */ boolean $enabled;
            final /* synthetic */ androidx.compose.foundation.text.selection.ZKBAd $manager;
            final /* synthetic */ androidx.compose.ui.text.input.AfGFIA $offsetMapping;
            final /* synthetic */ PGzD6265 $state;
            final /* synthetic */ androidx.compose.ui.text.input.CWlPQz9u $value;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public N1vNRFSd(androidx.compose.ui.text.input.AfGFIA afGFIA, boolean z10, androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u, androidx.compose.foundation.text.selection.ZKBAd zKBAd, PGzD6265 pGzD6265) {
                super(3);
                this.$offsetMapping = afGFIA;
                this.$enabled = z10;
                this.$value = cWlPQz9u;
                this.$manager = zKBAd;
                this.$state = pGzD6265;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke(((Number) obj).intValue(), ((Number) obj2).intValue(), ((Boolean) obj3).booleanValue());
            }

            public final Boolean invoke(int i10, int i11, boolean z10) {
                if (!z10) {
                    i10 = this.$offsetMapping.eszJ2B0a(i10);
                }
                if (!z10) {
                    i11 = this.$offsetMapping.eszJ2B0a(i11);
                }
                boolean z11 = false;
                if (this.$enabled && (i10 != androidx.compose.ui.text.Kuh1mAB7.uYRSwDm(this.$value.dUI84()) || i11 != androidx.compose.ui.text.Kuh1mAB7.rjljd6i(this.$value.dUI84()))) {
                    if (Math.min(i10, i11) < 0 || Math.max(i10, i11) > this.$value.ivfTYNl().length()) {
                        this.$manager.c1pvtY();
                    } else {
                        if (z10 || i10 == i11) {
                            this.$manager.c1pvtY();
                        } else {
                            androidx.compose.foundation.text.selection.ZKBAd.sMxPLer(this.$manager, false, 1, null);
                        }
                        this.$state.uTIfLNK0().invoke(new androidx.compose.ui.text.input.CWlPQz9u(this.$value.ivfTYNl(), androidx.compose.ui.text.ECK8f.aXYSYCVY(i10, i11), (androidx.compose.ui.text.Kuh1mAB7) null, 4, (DefaultConstructorMarker) null));
                        z11 = true;
                    }
                }
                return Boolean.valueOf(z11);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends Lambda implements Function1 {
            final /* synthetic */ PGzD6265 $state;
            final /* synthetic */ androidx.compose.ui.semantics.XR9Xco $this_semantics;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RFQ3AA8(PGzD6265 pGzD6265, androidx.compose.ui.semantics.XR9Xco xR9Xco) {
                super(1);
                this.$state = pGzD6265;
                this.$this_semantics = xR9Xco;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(androidx.compose.ui.text.LNd998w lNd998w) {
                Unit unit;
                androidx.compose.ui.text.input.VX4rr vX4rrDUI84 = this.$state.dUI84();
                if (vX4rrDUI84 != null) {
                    PGzD6265 pGzD6265 = this.$state;
                    QLaNltKD.eszJ2B0a.dUI84(CollectionsKt.listOf((Object[]) new androidx.compose.ui.text.input.HicDZW[]{new androidx.compose.ui.text.input.XbU7b(), new androidx.compose.ui.text.input.MY3jR(lNd998w, 1)}), pGzD6265.uYRSwDm(), pGzD6265.uTIfLNK0(), vX4rrDUI84);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    this.$state.uTIfLNK0().invoke(new androidx.compose.ui.text.input.CWlPQz9u(lNd998w.qLLw0g(), androidx.compose.ui.text.ECK8f.eszJ2B0a(lNd998w.qLLw0g().length()), (androidx.compose.ui.text.Kuh1mAB7) null, 4, (DefaultConstructorMarker) null));
                }
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class W7Cnq5 extends Lambda implements Function0 {
            final /* synthetic */ androidx.compose.ui.focus.LksRT6 $focusRequester;
            final /* synthetic */ boolean $readOnly;
            final /* synthetic */ PGzD6265 $state;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public W7Cnq5(PGzD6265 pGzD6265, androidx.compose.ui.focus.LksRT6 lksRT6, boolean z10) {
                super(0);
                this.$state = pGzD6265;
                this.$focusRequester = lksRT6;
                this.$readOnly = z10;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                JQAVH.jAM6dcNA(this.$state, this.$focusRequester, !this.$readOnly);
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class XbU7b extends Lambda implements Function0 {
            final /* synthetic */ androidx.compose.ui.text.input.O5Z56VT6 $imeOptions;
            final /* synthetic */ PGzD6265 $state;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public XbU7b(PGzD6265 pGzD6265, androidx.compose.ui.text.input.O5Z56VT6 o5z56vt6) {
                super(0);
                this.$state = pGzD6265;
                this.$imeOptions = o5z56vt6;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                this.$state.q1ORKN().invoke(androidx.compose.ui.text.input.NUIvmoc.zPJpxWz(this.$imeOptions.ivfTYNl()));
                return Boolean.TRUE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SFMiYa(androidx.compose.ui.text.input.ZnYtB8l znYtB8l, androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u, boolean z10, boolean z11, boolean z12, androidx.compose.ui.text.input.O5Z56VT6 o5z56vt6, PGzD6265 pGzD6265, androidx.compose.ui.text.input.AfGFIA afGFIA, androidx.compose.foundation.text.selection.ZKBAd zKBAd, androidx.compose.ui.focus.LksRT6 lksRT6) {
            super(1);
            this.$transformedText = znYtB8l;
            this.$value = cWlPQz9u;
            this.$enabled = z10;
            this.$isPassword = z11;
            this.$readOnly = z12;
            this.$imeOptions = o5z56vt6;
            this.$state = pGzD6265;
            this.$offsetMapping = afGFIA;
            this.$manager = zKBAd;
            this.$focusRequester = lksRT6;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.semantics.XR9Xco) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.semantics.XR9Xco xR9Xco) {
            androidx.compose.ui.semantics.XR9Xco xR9Xco2 = xR9Xco;
            androidx.compose.ui.semantics.AXWzg4r.htsFy(xR9Xco, this.$transformedText.aXYSYCVY());
            androidx.compose.ui.semantics.AXWzg4r.asrpyB(xR9Xco, this.$value.dUI84());
            if (!this.$enabled) {
                androidx.compose.ui.semantics.AXWzg4r.qLLw0g(xR9Xco);
            }
            if (this.$isPassword) {
                androidx.compose.ui.semantics.AXWzg4r.sgXstV(xR9Xco);
            }
            boolean z10 = this.$enabled && !this.$readOnly;
            androidx.compose.ui.semantics.AXWzg4r.oqgjooY(xR9Xco, z10);
            androidx.compose.ui.semantics.AXWzg4r.rtsRj(xR9Xco, null, new AAnYcst(this.$state), 1, null);
            if (z10) {
                androidx.compose.ui.semantics.AXWzg4r.ax4dV(xR9Xco, null, new RFQ3AA8(this.$state, xR9Xco), 1, null);
                xR9Xco2 = xR9Xco;
                androidx.compose.ui.semantics.AXWzg4r.sMxPLer(xR9Xco, null, new LNd998w(this.$readOnly, this.$enabled, this.$state, xR9Xco, this.$value), 1, null);
            }
            androidx.compose.ui.semantics.AXWzg4r.ajI4U(xR9Xco, null, new N1vNRFSd(this.$offsetMapping, this.$enabled, this.$value, this.$manager, this.$state), 1, null);
            androidx.compose.ui.semantics.AXWzg4r.nyeBEo(xR9Xco2, this.$imeOptions.ivfTYNl(), null, new XbU7b(this.$state, this.$imeOptions), 2, null);
            androidx.compose.ui.semantics.AXWzg4r.mK94T(xR9Xco, null, new W7Cnq5(this.$state, this.$focusRequester, this.$readOnly), 1, null);
            androidx.compose.ui.semantics.AXWzg4r.jdF33N(xR9Xco, null, new GU39Hcg(this.$manager), 1, null);
            if (!androidx.compose.ui.text.Kuh1mAB7.oZ7qYn(this.$value.dUI84()) && !this.$isPassword) {
                androidx.compose.ui.semantics.AXWzg4r.dUI84(xR9Xco, null, new HicDZW(this.$manager), 1, null);
                if (this.$enabled && !this.$readOnly) {
                    androidx.compose.ui.semantics.AXWzg4r.rjljd6i(xR9Xco, null, new C0392JQAVH(this.$manager), 1, null);
                }
            }
            if (!this.$enabled || this.$readOnly) {
                return;
            }
            androidx.compose.ui.semantics.AXWzg4r.aNB31q(xR9Xco, null, new MY3jR(this.$manager), 1, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F extends Lambda implements Function0 {
        final /* synthetic */ androidx.compose.ui.focus.LksRT6 $focusRequester;
        final /* synthetic */ androidx.compose.ui.text.input.O5Z56VT6 $imeOptions;
        final /* synthetic */ androidx.compose.foundation.text.input.internal.AjKBk $legacyTextInputServiceAdapter;
        final /* synthetic */ PGzD6265 $state;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public U080F(PGzD6265 pGzD6265, androidx.compose.ui.focus.LksRT6 lksRT6, androidx.compose.ui.text.input.O5Z56VT6 o5z56vt6, androidx.compose.foundation.text.input.internal.AjKBk ajKBk) {
            super(0);
            this.$state = pGzD6265;
            this.$focusRequester = lksRT6;
            this.$imeOptions = o5z56vt6;
            this.$legacyTextInputServiceAdapter = ajKBk;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            if (!this.$state.ivfTYNl()) {
                this.$focusRequester.dUI84();
            }
            int iOsx7Pl0E = this.$imeOptions.osx7Pl0E();
            androidx.compose.ui.text.input.LksRT6.MY3jR mY3jR = androidx.compose.ui.text.input.LksRT6.aXYSYCVY;
            if (!androidx.compose.ui.text.input.LksRT6.uYRSwDm(iOsx7Pl0E, mY3jR.osx7Pl0E()) && !androidx.compose.ui.text.input.LksRT6.uYRSwDm(this.$imeOptions.osx7Pl0E(), mY3jR.ivfTYNl())) {
                this.$legacyTextInputServiceAdapter.qLLw0g();
            }
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VI3TfJlk extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $content;
        final /* synthetic */ androidx.compose.foundation.text.selection.ZKBAd $manager;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public VI3TfJlk(androidx.compose.ui.JQAVH jqavh, androidx.compose.foundation.text.selection.ZKBAd zKBAd, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2, int i10) {
            super(2);
            this.$modifier = jqavh;
            this.$manager = zKBAd;
            this.$content = function2;
            this.$$changed = i10;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            JQAVH.eLbhX59K(this.$modifier, this.$manager, this.$content, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy extends Lambda implements Function0 {
        final /* synthetic */ androidx.compose.foundation.gestures.AliKj1I $orientation;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VVpVRy(androidx.compose.foundation.gestures.AliKj1I aliKj1I) {
            super(0);
            this.$orientation = aliKj1I;
        }

        @Override // kotlin.jvm.functions.Function0
        public final AL02fFI invoke() {
            return new AL02fFI(this.$orientation, 0.0f, 2, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends Lambda implements Function1 {
        final /* synthetic */ PGzD6265 $state;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(PGzD6265 pGzD6265) {
            super(1);
            this.$state = pGzD6265;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.layout.Jg4Z0Io9) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9) {
            B7egvu b7egvuZPJpxWz = this.$state.zPJpxWz();
            if (b7egvuZPJpxWz == null) {
                return;
            }
            b7egvuZPJpxWz.oZ7qYn(jg4Z0Io9);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$changed1;
        final /* synthetic */ int $$default;
        final /* synthetic */ androidx.compose.ui.graphics.BcXKTU $cursorBrush;
        final /* synthetic */ Function3<Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit>, androidx.compose.runtime.SFMiYa, Integer, Unit> $decorationBox;
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ androidx.compose.ui.text.input.O5Z56VT6 $imeOptions;
        final /* synthetic */ androidx.compose.foundation.interaction.VVpVRy $interactionSource;
        final /* synthetic */ RkdvoZ $keyboardActions;
        final /* synthetic */ int $maxLines;
        final /* synthetic */ int $minLines;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ Function1<androidx.compose.ui.text.QLaNltKD, Unit> $onTextLayout;
        final /* synthetic */ Function1<androidx.compose.ui.text.input.CWlPQz9u, Unit> $onValueChange;
        final /* synthetic */ boolean $readOnly;
        final /* synthetic */ boolean $softWrap;
        final /* synthetic */ androidx.compose.ui.text.ZTkvew3 $textStyle;
        final /* synthetic */ androidx.compose.ui.text.input.CWlPQz9u $value;
        final /* synthetic */ androidx.compose.ui.text.input.B7egvu $visualTransformation;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public XbU7b(androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u, Function1<? super androidx.compose.ui.text.input.CWlPQz9u, Unit> function1, androidx.compose.ui.JQAVH jqavh, androidx.compose.ui.text.ZTkvew3 zTkvew3, androidx.compose.ui.text.input.B7egvu b7egvu, Function1<? super androidx.compose.ui.text.QLaNltKD, Unit> function2, androidx.compose.foundation.interaction.VVpVRy vVpVRy, androidx.compose.ui.graphics.BcXKTU bcXKTU, boolean z10, int i10, int i11, androidx.compose.ui.text.input.O5Z56VT6 o5z56vt6, RkdvoZ rkdvoZ, boolean z11, boolean z12, Function3<? super Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit>, ? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function3, int i12, int i13, int i14) {
            super(2);
            this.$value = cWlPQz9u;
            this.$onValueChange = function1;
            this.$modifier = jqavh;
            this.$textStyle = zTkvew3;
            this.$visualTransformation = b7egvu;
            this.$onTextLayout = function2;
            this.$interactionSource = vVpVRy;
            this.$cursorBrush = bcXKTU;
            this.$softWrap = z10;
            this.$maxLines = i10;
            this.$minLines = i11;
            this.$imeOptions = o5z56vt6;
            this.$keyboardActions = rkdvoZ;
            this.$enabled = z11;
            this.$readOnly = z12;
            this.$decorationBox = function3;
            this.$$changed = i12;
            this.$$changed1 = i13;
            this.$$default = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            JQAVH.eszJ2B0a(this.$value, this.$onValueChange, this.$modifier, this.$textStyle, this.$visualTransformation, this.$onTextLayout, this.$interactionSource, this.$cursorBrush, this.$softWrap, this.$maxLines, this.$minLines, this.$imeOptions, this.$keyboardActions, this.$enabled, this.$readOnly, this.$decorationBox, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1), FOuNY.eszJ2B0a(this.$$changed1), this.$$default);
        }
    }

    public static final boolean aXYSYCVY(QwG7ExJ qwG7ExJ) {
        return ((Boolean) qwG7ExJ.getValue()).booleanValue();
    }

    public static final void eLbhX59K(androidx.compose.ui.JQAVH jqavh, androidx.compose.foundation.text.selection.ZKBAd zKBAd, Function2 function2, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-20551815);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(jqavh) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(zKBAd) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function2) ? 256 : 128;
        }
        if ((i11 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-20551815, i11, -1, "androidx.compose.foundation.text.CoreTextFieldRootBox (CoreTextField.kt:801)");
            }
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), true);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh);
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
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            androidx.compose.foundation.text.GU39Hcg.eszJ2B0a(zKBAd, function2, sFMiYaMK94T, (i11 >> 3) & 126);
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new VI3TfJlk(jqavh, zKBAd, function2, i10));
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0124  */
    /* JADX WARN: Code duplicated, block: B:103:0x0128  */
    /* JADX WARN: Code duplicated, block: B:105:0x0132  */
    /* JADX WARN: Code duplicated, block: B:106:0x0135  */
    /* JADX WARN: Code duplicated, block: B:110:0x013d  */
    /* JADX WARN: Code duplicated, block: B:111:0x0146  */
    /* JADX WARN: Code duplicated, block: B:113:0x014a  */
    /* JADX WARN: Code duplicated, block: B:115:0x0154  */
    /* JADX WARN: Code duplicated, block: B:116:0x0157  */
    /* JADX WARN: Code duplicated, block: B:118:0x015c  */
    /* JADX WARN: Code duplicated, block: B:121:0x0166  */
    /* JADX WARN: Code duplicated, block: B:123:0x016a  */
    /* JADX WARN: Code duplicated, block: B:126:0x0175 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:130:0x017e  */
    /* JADX WARN: Code duplicated, block: B:133:0x0187  */
    /* JADX WARN: Code duplicated, block: B:134:0x018a  */
    /* JADX WARN: Code duplicated, block: B:136:0x0190  */
    /* JADX WARN: Code duplicated, block: B:138:0x0198  */
    /* JADX WARN: Code duplicated, block: B:139:0x019b  */
    /* JADX WARN: Code duplicated, block: B:141:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:144:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:145:0x01af  */
    /* JADX WARN: Code duplicated, block: B:147:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:149:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:151:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:154:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:155:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:157:0x01db  */
    /* JADX WARN: Code duplicated, block: B:159:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:161:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:164:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:165:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:167:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:169:0x0204  */
    /* JADX WARN: Code duplicated, block: B:173:0x0212  */
    /* JADX WARN: Code duplicated, block: B:179:0x023f  */
    /* JADX WARN: Code duplicated, block: B:181:0x0246  */
    /* JADX WARN: Code duplicated, block: B:188:0x0270 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:189:0x0272  */
    /* JADX WARN: Code duplicated, block: B:191:0x0277  */
    /* JADX WARN: Code duplicated, block: B:193:0x0280  */
    /* JADX WARN: Code duplicated, block: B:194:0x0287  */
    /* JADX WARN: Code duplicated, block: B:196:0x028a  */
    /* JADX WARN: Code duplicated, block: B:197:0x028d  */
    /* JADX WARN: Code duplicated, block: B:199:0x0290  */
    /* JADX WARN: Code duplicated, block: B:201:0x0293  */
    /* JADX WARN: Code duplicated, block: B:203:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:204:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:206:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:207:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:209:0x02af  */
    /* JADX WARN: Code duplicated, block: B:210:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:213:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:214:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:216:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:217:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:219:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:220:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:222:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:223:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:225:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:227:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:230:0x030b  */
    /* JADX WARN: Code duplicated, block: B:233:0x0321  */
    /* JADX WARN: Code duplicated, block: B:236:0x0337  */
    /* JADX WARN: Code duplicated, block: B:239:0x034c  */
    /* JADX WARN: Code duplicated, block: B:242:0x03a3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:246:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:249:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:252:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:256:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:257:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:260:0x0408  */
    /* JADX WARN: Code duplicated, block: B:261:0x040a  */
    /* JADX WARN: Code duplicated, block: B:264:0x0413  */
    /* JADX WARN: Code duplicated, block: B:268:0x041f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0047  */
    /* JADX WARN: Code duplicated, block: B:270:0x0431  */
    /* JADX WARN: Code duplicated, block: B:273:0x043e  */
    /* JADX WARN: Code duplicated, block: B:274:0x0440  */
    /* JADX WARN: Code duplicated, block: B:278:0x0463  */
    /* JADX WARN: Code duplicated, block: B:282:0x0473  */
    /* JADX WARN: Code duplicated, block: B:285:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:286:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:289:0x0515  */
    /* JADX WARN: Code duplicated, block: B:28:0x004c  */
    /* JADX WARN: Code duplicated, block: B:292:0x056e  */
    /* JADX WARN: Code duplicated, block: B:295:0x058e  */
    /* JADX WARN: Code duplicated, block: B:298:0x05a7  */
    /* JADX WARN: Code duplicated, block: B:299:0x05a9  */
    /* JADX WARN: Code duplicated, block: B:302:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:303:0x05bb  */
    /* JADX WARN: Code duplicated, block: B:306:0x05c9  */
    /* JADX WARN: Code duplicated, block: B:307:0x05cb  */
    /* JADX WARN: Code duplicated, block: B:30:0x0050  */
    /* JADX WARN: Code duplicated, block: B:310:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:314:0x05e1  */
    /* JADX WARN: Code duplicated, block: B:316:0x05e7 A[PHI: r55
  0x05e7: PHI (r55v15 androidx.compose.ui.text.input.O5Z56VT6) = (r55v4 androidx.compose.ui.text.input.O5Z56VT6), (r55v16 androidx.compose.ui.text.input.O5Z56VT6) binds: [B:315:0x05e5, B:313:0x05de] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:317:0x05e9  */
    /* JADX WARN: Code duplicated, block: B:320:0x0606  */
    /* JADX WARN: Code duplicated, block: B:324:0x0620  */
    /* JADX WARN: Code duplicated, block: B:327:0x0654 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:32:0x0058  */
    /* JADX WARN: Code duplicated, block: B:330:0x065b  */
    /* JADX WARN: Code duplicated, block: B:333:0x0687  */
    /* JADX WARN: Code duplicated, block: B:337:0x0691  */
    /* JADX WARN: Code duplicated, block: B:339:0x0697 A[PHI: r55
  0x0697: PHI (r55v13 androidx.compose.ui.text.input.O5Z56VT6) = (r55v6 androidx.compose.ui.text.input.O5Z56VT6), (r55v14 androidx.compose.ui.text.input.O5Z56VT6) binds: [B:338:0x0695, B:336:0x068e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:33:0x005b  */
    /* JADX WARN: Code duplicated, block: B:340:0x0699  */
    /* JADX WARN: Code duplicated, block: B:343:0x06a2  */
    /* JADX WARN: Code duplicated, block: B:347:0x06ae  */
    /* JADX WARN: Code duplicated, block: B:350:0x06db  */
    /* JADX WARN: Code duplicated, block: B:352:0x06e1  */
    /* JADX WARN: Code duplicated, block: B:355:0x06f7  */
    /* JADX WARN: Code duplicated, block: B:356:0x06f9  */
    /* JADX WARN: Code duplicated, block: B:359:0x06ff  */
    /* JADX WARN: Code duplicated, block: B:360:0x0701  */
    /* JADX WARN: Code duplicated, block: B:363:0x0713  */
    /* JADX WARN: Code duplicated, block: B:367:0x0721  */
    /* JADX WARN: Code duplicated, block: B:370:0x0769  */
    /* JADX WARN: Code duplicated, block: B:371:0x076b  */
    /* JADX WARN: Code duplicated, block: B:374:0x0778  */
    /* JADX WARN: Code duplicated, block: B:376:0x077e  */
    /* JADX WARN: Code duplicated, block: B:379:0x0794  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:380:0x0796  */
    /* JADX WARN: Code duplicated, block: B:383:0x07aa  */
    /* JADX WARN: Code duplicated, block: B:384:0x07ac  */
    /* JADX WARN: Code duplicated, block: B:387:0x07b9  */
    /* JADX WARN: Code duplicated, block: B:391:0x07c6  */
    /* JADX WARN: Code duplicated, block: B:394:0x07f7  */
    /* JADX WARN: Code duplicated, block: B:395:0x07f9  */
    /* JADX WARN: Code duplicated, block: B:398:0x0802  */
    /* JADX WARN: Code duplicated, block: B:399:0x0804  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:402:0x0810  */
    /* JADX WARN: Code duplicated, block: B:403:0x0812  */
    /* JADX WARN: Code duplicated, block: B:406:0x0827  */
    /* JADX WARN: Code duplicated, block: B:408:0x082d  */
    /* JADX WARN: Code duplicated, block: B:414:0x083b  */
    /* JADX WARN: Code duplicated, block: B:418:0x0848  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:421:0x0875 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:428:0x0890  */
    /* JADX WARN: Code duplicated, block: B:431:0x08af  */
    /* JADX WARN: Code duplicated, block: B:433:0x08b5  */
    /* JADX WARN: Code duplicated, block: B:436:0x08d0  */
    /* JADX WARN: Code duplicated, block: B:437:0x08d2  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:440:0x08d8  */
    /* JADX WARN: Code duplicated, block: B:442:0x08de  */
    /* JADX WARN: Code duplicated, block: B:448:0x08ec  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:450:0x08f2  */
    /* JADX WARN: Code duplicated, block: B:453:0x090e  */
    /* JADX WARN: Code duplicated, block: B:454:0x0911  */
    /* JADX WARN: Code duplicated, block: B:457:0x093d  */
    /* JADX WARN: Code duplicated, block: B:459:0x0943  */
    /* JADX WARN: Code duplicated, block: B:465:0x095c  */
    /* JADX WARN: Code duplicated, block: B:467:0x0962  */
    /* JADX WARN: Code duplicated, block: B:470:0x09a9  */
    /* JADX WARN: Code duplicated, block: B:477:0x09be  */
    /* JADX WARN: Code duplicated, block: B:479:0x09c2  */
    /* JADX WARN: Code duplicated, block: B:482:0x0a13  */
    /* JADX WARN: Code duplicated, block: B:486:0x0a39  */
    /* JADX WARN: Code duplicated, block: B:488:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x0083  */
    /* JADX WARN: Code duplicated, block: B:50:0x0088  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0094  */
    /* JADX WARN: Code duplicated, block: B:55:0x0097  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:89:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:90:0x0104  */
    /* JADX WARN: Code duplicated, block: B:92:0x010a  */
    /* JADX WARN: Code duplicated, block: B:94:0x0110  */
    /* JADX WARN: Code duplicated, block: B:95:0x0113  */
    /* JADX WARN: Code duplicated, block: B:99:0x011d  */
    public static final void eszJ2B0a(androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u, Function1 function1, androidx.compose.ui.JQAVH jqavh, androidx.compose.ui.text.ZTkvew3 zTkvew3, androidx.compose.ui.text.input.B7egvu b7egvu, Function1 function2, androidx.compose.foundation.interaction.VVpVRy vVpVRy, androidx.compose.ui.graphics.BcXKTU bcXKTU, boolean z10, int i10, int i11, androidx.compose.ui.text.input.O5Z56VT6 o5z56vt6, RkdvoZ rkdvoZ, boolean z11, boolean z12, Function3 function3, androidx.compose.runtime.SFMiYa sFMiYa, int i12, int i13, int i14) {
        int i15;
        int i16;
        androidx.compose.ui.JQAVH jqavh2;
        int i17;
        int i18;
        int i19;
        androidx.compose.ui.text.ZTkvew3 zTkvew3EszJ2B0a;
        int i20;
        int i21;
        androidx.compose.ui.text.input.B7egvu b7egvu2;
        int i22;
        int i23;
        Function1 function4;
        int i24;
        int i25;
        androidx.compose.foundation.interaction.VVpVRy vVpVRy2;
        int i26;
        int i27;
        androidx.compose.ui.graphics.BcXKTU bB13E1gA;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        int i40;
        int i41;
        int i42;
        int i43;
        int i44;
        int i45;
        int i46;
        androidx.compose.ui.text.input.B7egvu b7egvuELbhX59K;
        Function1 function5;
        boolean z13;
        int i47;
        int i48;
        androidx.compose.ui.text.input.O5Z56VT6 o5z56vt6EszJ2B0a;
        RkdvoZ rkdvoZEszJ2B0a;
        boolean z14;
        boolean z15;
        androidx.compose.ui.graphics.BcXKTU bcXKTU2;
        Function1 function6;
        Function3 function3EszJ2B0a;
        int i49;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        int i50;
        androidx.compose.ui.focus.LksRT6 lksRT6;
        Object objSgXstV2;
        androidx.compose.foundation.text.input.internal.AjKBk ajKBk;
        Object objSgXstV3;
        boolean z16;
        androidx.compose.ui.text.input.FsJiNjAN fsJiNjAN;
        fxz8mb.LNd998w lNd998w;
        androidx.compose.ui.text.font.VI3TfJlk.AAnYcst aAnYcst;
        JyjRhy jyjRhy;
        androidx.compose.ui.text.ZTkvew3 zTkvew4;
        KPH7ZX6 kph7zx6;
        androidx.compose.foundation.gestures.AliKj1I aliKj1I;
        boolean zMTWLV;
        boolean z17;
        Object objSgXstV4;
        androidx.compose.ui.JQAVH jqavh3;
        int i51;
        boolean z18;
        boolean z19;
        boolean z20;
        Object objSgXstV5;
        androidx.compose.ui.text.input.ZnYtB8l znYtB8lELbhX59K;
        androidx.compose.ui.text.Kuh1mAB7 kuh1mAB7Osx7Pl0E;
        androidx.compose.ui.text.input.ZnYtB8l znYtB8lEszJ2B0a;
        androidx.compose.ui.text.input.ZnYtB8l znYtB8l;
        androidx.compose.ui.text.LNd998w lNd998wAXYSYCVY;
        androidx.compose.ui.text.input.AfGFIA afGFIAEszJ2B0a;
        GJpNs6 gJpNs6AXYSYCVY;
        boolean zMTWLV2;
        Object objSgXstV6;
        androidx.compose.ui.text.ZTkvew3 zTkvew5;
        fxz8mb.LNd998w lNd998w2;
        androidx.compose.ui.text.font.VI3TfJlk.AAnYcst aAnYcst2;
        PGzD6265 pGzD6265;
        Object objSgXstV7;
        ROakya rOakya;
        Object objSgXstV8;
        androidx.compose.foundation.text.selection.ZKBAd zKBAd;
        Object objSgXstV9;
        kotlinx.coroutines.QLaNltKD qLaNltKDEszJ2B0a;
        Object objSgXstV10;
        androidx.compose.foundation.relocation.AAnYcst aAnYcst3;
        boolean z21;
        int i52;
        int i53;
        boolean z22;
        int i54;
        boolean z23;
        boolean z24;
        int i55;
        androidx.compose.ui.text.input.O5Z56VT6 o5z56vt7;
        boolean z25;
        boolean zANB31q;
        Object objSgXstV11;
        androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u2;
        androidx.compose.ui.text.input.AfGFIA afGFIA;
        androidx.compose.foundation.relocation.AAnYcst aAnYcst4;
        androidx.compose.foundation.text.selection.ZKBAd zKBAd2;
        boolean z26;
        QwG7ExJ qwG7ExJJAM6dcNA;
        androidx.compose.ui.text.input.O5Z56VT6 o5z56vt8;
        boolean z27;
        boolean z28;
        Object objSgXstV12;
        androidx.compose.ui.text.input.O5Z56VT6 o5z56vt9;
        boolean zANB31q2;
        Object objSgXstV13;
        boolean z29;
        boolean z30;
        boolean zANB31q3;
        Object objSgXstV14;
        androidx.compose.ui.focus.LksRT6 lksRT7;
        boolean z31;
        androidx.compose.foundation.text.selection.ZKBAd zKBAd3;
        boolean z32;
        androidx.compose.ui.focus.LksRT6 lksRT8;
        boolean z33;
        boolean zANB31q4;
        Object objSgXstV15;
        boolean z34;
        androidx.compose.foundation.text.selection.ZKBAd zKBAd4;
        boolean z35;
        boolean zANB31q5;
        Object objSgXstV16;
        JyjRhy jyjRhy2;
        androidx.compose.foundation.text.selection.ZKBAd zKBAd5;
        boolean z36;
        boolean z37;
        boolean z38;
        boolean z39;
        boolean zANB31q6;
        Object objSgXstV17;
        boolean z40;
        androidx.compose.foundation.text.selection.ZKBAd zKBAd6;
        boolean z41;
        boolean zANB31q7;
        Object objSgXstV18;
        boolean z42;
        boolean z43;
        Object objSgXstV19;
        int i56;
        boolean z44;
        androidx.compose.ui.JQAVH jqavhELbhX59K;
        boolean zANB31q8;
        Object objSgXstV20;
        boolean z45;
        Function3 function7;
        int i57;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        Function1 function8;
        androidx.compose.ui.text.input.O5Z56VT6 o5z56vt10;
        boolean z46;
        androidx.compose.foundation.interaction.VVpVRy vVpVRy3;
        RkdvoZ rkdvoZ2;
        int i58;
        androidx.compose.ui.JQAVH jqavh4;
        boolean z47;
        androidx.compose.ui.text.ZTkvew3 zTkvew6;
        androidx.compose.ui.text.input.B7egvu b7egvu3;
        boolean z48;
        OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-958708118);
        if ((i14 & 1) != 0) {
            i15 = i12 | 6;
        } else if ((i12 & 6) == 0) {
            i15 = (sFMiYaMK94T.mTWLV(cWlPQz9u) ? 4 : 2) | i12;
        } else {
            i15 = i12;
        }
        if ((i14 & 2) == 0) {
            if ((i12 & 48) == 0) {
                i15 |= sFMiYaMK94T.aNB31q(function1) ? 32 : 16;
            }
            i16 = i14 & 4;
            if (i16 != 0) {
                if ((i12 & 384) == 0) {
                    jqavh2 = jqavh;
                    if (sFMiYaMK94T.mTWLV(jqavh2)) {
                        i17 = 256;
                    } else {
                        i17 = 128;
                    }
                    i15 |= i17;
                }
                i18 = i14 & 8;
                i19 = RedirectTrail.MAX_SERIALIZED_LEN;
                if (i18 != 0) {
                    if ((i12 & 3072) == 0) {
                        zTkvew3EszJ2B0a = zTkvew3;
                        if (sFMiYaMK94T.mTWLV(zTkvew3EszJ2B0a)) {
                            i20 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                        } else {
                            i20 = 1024;
                        }
                        i15 |= i20;
                    }
                    i21 = i14 & 16;
                    if (i21 != 0) {
                        if ((i12 & 24576) == 0) {
                            b7egvu2 = b7egvu;
                            if (sFMiYaMK94T.mTWLV(b7egvu2)) {
                                i22 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                            } else {
                                i22 = 8192;
                            }
                            i15 |= i22;
                        }
                        i23 = i14 & 32;
                        if (i23 != 0) {
                            i15 |= 196608;
                            function4 = function2;
                        } else {
                            function4 = function2;
                            if ((i12 & 196608) == 0) {
                                if (sFMiYaMK94T.aNB31q(function4)) {
                                    i24 = 131072;
                                } else {
                                    i24 = 65536;
                                }
                                i15 |= i24;
                            }
                        }
                        i25 = i14 & 64;
                        if (i25 != 0) {
                            i15 |= 1572864;
                            vVpVRy2 = vVpVRy;
                        } else {
                            vVpVRy2 = vVpVRy;
                            if ((i12 & 1572864) == 0) {
                                if (sFMiYaMK94T.mTWLV(vVpVRy2)) {
                                    i26 = 1048576;
                                } else {
                                    i26 = 524288;
                                }
                                i15 |= i26;
                            }
                        }
                        i27 = i14 & 128;
                        if (i27 != 0) {
                            i15 |= 12582912;
                            bB13E1gA = bcXKTU;
                        } else {
                            bB13E1gA = bcXKTU;
                            if ((i12 & 12582912) == 0) {
                                if (sFMiYaMK94T.mTWLV(bB13E1gA)) {
                                    i28 = 8388608;
                                } else {
                                    i28 = 4194304;
                                }
                                i15 |= i28;
                            }
                        }
                        i29 = i14 & 256;
                        if (i29 != 0) {
                            i15 |= 100663296;
                        } else if ((i12 & 100663296) == 0) {
                            if (sFMiYaMK94T.rtsRj(z10)) {
                                i30 = 67108864;
                            } else {
                                i30 = 33554432;
                            }
                            i15 |= i30;
                        }
                        i31 = i14 & ConstantsKt.MINIMUM_BLOCK_SIZE;
                        if (i31 != 0) {
                            if ((i12 & 805306368) == 0) {
                                if (sFMiYaMK94T.n84TFkA9(i10)) {
                                    i32 = 536870912;
                                } else {
                                    i32 = 268435456;
                                }
                                i15 |= i32;
                            }
                            i33 = i14 & RedirectTrail.MAX_SERIALIZED_LEN;
                            if (i33 != 0) {
                                i34 = i13 | 6;
                            } else if ((i13 & 6) == 0) {
                                if (sFMiYaMK94T.n84TFkA9(i11)) {
                                    i35 = 4;
                                } else {
                                    i35 = 2;
                                }
                                i34 = i13 | i35;
                            } else {
                                i34 = i13;
                            }
                            if ((i13 & 48) != 0) {
                                i34 |= ((i14 & EmiUtil.EMI_PLAN_REQUEST_CODE) == 0 || !sFMiYaMK94T.mTWLV(o5z56vt6)) ? 16 : 32;
                            }
                            i36 = i34;
                            i37 = i14 & 4096;
                            if (i37 != 0) {
                                i38 = i36 | 384;
                            } else if ((i13 & 384) == 0) {
                                if (sFMiYaMK94T.mTWLV(rkdvoZ)) {
                                    i39 = 256;
                                } else {
                                    i39 = 128;
                                }
                                i38 = i36 | i39;
                            } else {
                                i38 = i36;
                            }
                            i40 = i14 & 8192;
                            if (i40 != 0) {
                                i42 = i38 | 3072;
                            } else {
                                i41 = i38;
                                if ((i13 & 3072) == 0) {
                                    if (sFMiYaMK94T.rtsRj(z11)) {
                                        i19 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                                    }
                                    i42 = i41 | i19;
                                } else {
                                    i42 = i41;
                                }
                            }
                            i43 = i14 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                            if (i43 != 0) {
                                i45 = i42 | 24576;
                            } else {
                                i44 = i42;
                                if ((i13 & 24576) == 0) {
                                    i45 = i44 | (sFMiYaMK94T.rtsRj(z12) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192);
                                } else {
                                    i45 = i44;
                                }
                            }
                            i46 = i14 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE;
                            if (i46 != 0) {
                                i45 |= 196608;
                            } else if ((i13 & 196608) == 0) {
                                i45 |= sFMiYaMK94T.aNB31q(function3) ? 131072 : 65536;
                            }
                            if ((i15 & 306783379) != 306783378 && (i45 & 74899) == 74898 && sFMiYaMK94T.aXYSYCVY()) {
                                sFMiYaMK94T.qLLw0g();
                                z46 = z10;
                                o5z56vt10 = o5z56vt6;
                                z48 = z11;
                                function7 = function3;
                                sFMiYa2 = sFMiYaMK94T;
                                b7egvu3 = b7egvu2;
                                vVpVRy3 = vVpVRy2;
                                function8 = function4;
                                zTkvew6 = zTkvew3EszJ2B0a;
                                jqavh4 = jqavh2;
                                i58 = i10;
                                i57 = i11;
                                rkdvoZ2 = rkdvoZ;
                                z47 = z12;
                            } else {
                                sFMiYaMK94T.fIz14cTt();
                                if ((i12 & 1) != 0 || sFMiYaMK94T.q1ORKN()) {
                                    if (i16 != 0) {
                                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                    }
                                    if (i18 != 0) {
                                        zTkvew3EszJ2B0a = androidx.compose.ui.text.ZTkvew3.zDWsfFRp.eszJ2B0a();
                                    }
                                    if (i21 != 0) {
                                        b7egvuELbhX59K = androidx.compose.ui.text.input.B7egvu.eszJ2B0a.eLbhX59K();
                                    } else {
                                        b7egvuELbhX59K = b7egvu2;
                                    }
                                    if (i23 != 0) {
                                        function5 = MY3jR.INSTANCE;
                                    } else {
                                        function5 = function4;
                                    }
                                    if (i25 != 0) {
                                        vVpVRy2 = null;
                                    }
                                    if (i27 != 0) {
                                        bB13E1gA = new BB13E1gA(ANa7XE.aXYSYCVY.osx7Pl0E(), null);
                                    }
                                    if (i29 != 0) {
                                        z13 = true;
                                    } else {
                                        z13 = z10;
                                    }
                                    if (i31 != 0) {
                                        i47 = IntCompanionObject.MAX_VALUE;
                                    } else {
                                        i47 = i10;
                                    }
                                    if (i33 != 0) {
                                        i48 = 1;
                                    } else {
                                        i48 = i11;
                                    }
                                    if ((i14 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
                                        o5z56vt6EszJ2B0a = androidx.compose.ui.text.input.O5Z56VT6.dUI84.eszJ2B0a();
                                        i45 &= -113;
                                    } else {
                                        o5z56vt6EszJ2B0a = o5z56vt6;
                                    }
                                    if (i37 != 0) {
                                        rkdvoZEszJ2B0a = RkdvoZ.dUI84.eszJ2B0a();
                                    } else {
                                        rkdvoZEszJ2B0a = rkdvoZ;
                                    }
                                    if (i40 != 0) {
                                        z14 = true;
                                    } else {
                                        z14 = z11;
                                    }
                                    if (i43 != 0) {
                                        z15 = false;
                                    } else {
                                        z15 = z12;
                                    }
                                    if (i46 != 0) {
                                        function3EszJ2B0a = androidx.compose.foundation.text.W7Cnq5.eszJ2B0a.eszJ2B0a();
                                        bcXKTU2 = bB13E1gA;
                                        function6 = function5;
                                    } else {
                                        bcXKTU2 = bB13E1gA;
                                        function6 = function5;
                                        function3EszJ2B0a = function3;
                                    }
                                    i49 = i45;
                                } else {
                                    sFMiYaMK94T.qLLw0g();
                                    if ((i14 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
                                        i45 &= -113;
                                    }
                                    i47 = i10;
                                    i48 = i11;
                                    rkdvoZEszJ2B0a = rkdvoZ;
                                    function3EszJ2B0a = function3;
                                    bcXKTU2 = bB13E1gA;
                                    vVpVRy2 = vVpVRy2;
                                    function6 = function4;
                                    jqavh2 = jqavh2;
                                    i49 = i45;
                                    z13 = z10;
                                    z14 = z11;
                                    z15 = z12;
                                    b7egvuELbhX59K = b7egvu2;
                                    o5z56vt6EszJ2B0a = o5z56vt6;
                                }
                                sFMiYaMK94T.egsKh();
                                androidx.compose.ui.graphics.BcXKTU bcXKTU3 = bcXKTU2;
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(-958708118, i15, i49, "androidx.compose.foundation.text.CoreTextField (CoreTextField.kt:220)");
                                }
                                objSgXstV = sFMiYaMK94T.sgXstV();
                                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                                i50 = i15;
                                if (objSgXstV == mY3jR.eszJ2B0a()) {
                                    objSgXstV = new androidx.compose.ui.focus.LksRT6();
                                    sFMiYaMK94T.z3luKc(objSgXstV);
                                }
                                lksRT6 = (androidx.compose.ui.focus.LksRT6) objSgXstV;
                                objSgXstV2 = sFMiYaMK94T.sgXstV();
                                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                                    objSgXstV2 = androidx.compose.foundation.text.input.internal.Wg91SLQ.aXYSYCVY();
                                    sFMiYaMK94T.z3luKc(objSgXstV2);
                                }
                                ajKBk = (androidx.compose.foundation.text.input.internal.AjKBk) objSgXstV2;
                                objSgXstV3 = sFMiYaMK94T.sgXstV();
                                z16 = z13;
                                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                                    objSgXstV3 = new androidx.compose.ui.text.input.FsJiNjAN(ajKBk);
                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                }
                                fsJiNjAN = (androidx.compose.ui.text.input.FsJiNjAN) objSgXstV3;
                                lNd998w = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
                                aAnYcst = (androidx.compose.ui.text.font.VI3TfJlk.AAnYcst) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.dUI84());
                                long jEszJ2B0a = ((androidx.compose.foundation.text.selection.RNKsLmd) sFMiYaMK94T.gA0EO(androidx.compose.foundation.text.selection.I1KGSb0S.aXYSYCVY())).eszJ2B0a();
                                androidx.compose.ui.focus.VVpVRy vVpVRy4 = (androidx.compose.ui.focus.VVpVRy) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.osx7Pl0E());
                                jyjRhy = (JyjRhy) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.oyaOvpOs());
                                zTkvew4 = zTkvew3EszJ2B0a;
                                kph7zx6 = (KPH7ZX6) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.mTWLV());
                                int i59 = i48;
                                if (i47 == 1 || z16 || !o5z56vt6EszJ2B0a.oZ7qYn()) {
                                    aliKj1I = androidx.compose.foundation.gestures.AliKj1I.Vertical;
                                } else {
                                    aliKj1I = androidx.compose.foundation.gestures.AliKj1I.Horizontal;
                                }
                                Object[] objArr = {aliKj1I};
                                androidx.compose.runtime.saveable.JQAVH jqavhEszJ2B0a = AL02fFI.osx7Pl0E.eszJ2B0a();
                                zMTWLV = sFMiYaMK94T.mTWLV(aliKj1I);
                                z17 = z15;
                                objSgXstV4 = sFMiYaMK94T.sgXstV();
                                if (zMTWLV) {
                                    jqavh3 = jqavh2;
                                } else {
                                    jqavh3 = jqavh2;
                                    if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                                    }
                                    AL02fFI aL02fFI = (AL02fFI) androidx.compose.runtime.saveable.AAnYcst.eLbhX59K(objArr, jqavhEszJ2B0a, null, (Function0) objSgXstV4, sFMiYaMK94T, 0, 4);
                                    i51 = i50 & 14;
                                    if (i51 == 4) {
                                        z18 = true;
                                    } else {
                                        z18 = false;
                                    }
                                    boolean z49 = z18;
                                    if ((i50 & 57344) == 16384) {
                                        z19 = true;
                                    } else {
                                        z19 = false;
                                    }
                                    z20 = z49 | z19;
                                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                                    if (z20 || objSgXstV5 == mY3jR.eszJ2B0a()) {
                                        znYtB8lELbhX59K = Wg91SLQ.eLbhX59K(b7egvuELbhX59K, cWlPQz9u.ivfTYNl());
                                        kuh1mAB7Osx7Pl0E = cWlPQz9u.osx7Pl0E();
                                        if (kuh1mAB7Osx7Pl0E != null) {
                                            znYtB8lEszJ2B0a = QLaNltKD.eszJ2B0a.eszJ2B0a(kuh1mAB7Osx7Pl0E.jAM6dcNA(), znYtB8lELbhX59K);
                                            if (znYtB8lEszJ2B0a == null) {
                                                objSgXstV5 = znYtB8lELbhX59K;
                                            } else {
                                                objSgXstV5 = znYtB8lEszJ2B0a;
                                            }
                                        } else {
                                            objSgXstV5 = znYtB8lELbhX59K;
                                        }
                                        sFMiYaMK94T.z3luKc(objSgXstV5);
                                    }
                                    znYtB8l = (androidx.compose.ui.text.input.ZnYtB8l) objSgXstV5;
                                    lNd998wAXYSYCVY = znYtB8l.aXYSYCVY();
                                    afGFIAEszJ2B0a = znYtB8l.eszJ2B0a();
                                    gJpNs6AXYSYCVY = androidx.compose.runtime.Lx1jI.aXYSYCVY(sFMiYaMK94T, 0);
                                    zMTWLV2 = sFMiYaMK94T.mTWLV(kph7zx6);
                                    objSgXstV6 = sFMiYaMK94T.sgXstV();
                                    if (!zMTWLV2 || objSgXstV6 == mY3jR.eszJ2B0a()) {
                                        UjGBKKw ujGBKKw = new UjGBKKw(lNd998wAXYSYCVY, zTkvew4, 0, 0, z16, 0, lNd998w, aAnYcst, null, 300, null);
                                        zTkvew5 = zTkvew4;
                                        lNd998w2 = lNd998w;
                                        aAnYcst2 = aAnYcst;
                                        z16 = z16;
                                        objSgXstV6 = new PGzD6265(ujGBKKw, gJpNs6AXYSYCVY, kph7zx6);
                                        sFMiYaMK94T.z3luKc(objSgXstV6);
                                    } else {
                                        lNd998w2 = lNd998w;
                                        aAnYcst2 = aAnYcst;
                                        zTkvew5 = zTkvew4;
                                    }
                                    pGzD6265 = (PGzD6265) objSgXstV6;
                                    boolean z50 = z16;
                                    RkdvoZ rkdvoZ3 = rkdvoZEszJ2B0a;
                                    pGzD6265.ydGaB1bU(cWlPQz9u.ivfTYNl(), lNd998wAXYSYCVY, zTkvew5, z50, lNd998w2, aAnYcst2, function1, rkdvoZ3, vVpVRy4, jEszJ2B0a);
                                    pGzD6265.uYRSwDm().zDWsfFRp(cWlPQz9u, pGzD6265.dUI84());
                                    objSgXstV7 = sFMiYaMK94T.sgXstV();
                                    if (objSgXstV7 == mY3jR.eszJ2B0a()) {
                                        objSgXstV7 = new ROakya(0, 1, null);
                                        sFMiYaMK94T.z3luKc(objSgXstV7);
                                    }
                                    rOakya = (ROakya) objSgXstV7;
                                    ROakya.osx7Pl0E(rOakya, cWlPQz9u, 0L, 2, null);
                                    objSgXstV8 = sFMiYaMK94T.sgXstV();
                                    if (objSgXstV8 == mY3jR.eszJ2B0a()) {
                                        objSgXstV8 = new androidx.compose.foundation.text.selection.ZKBAd(rOakya);
                                        sFMiYaMK94T.z3luKc(objSgXstV8);
                                    }
                                    zKBAd = (androidx.compose.foundation.text.selection.ZKBAd) objSgXstV8;
                                    zKBAd.pXVfQS(afGFIAEszJ2B0a);
                                    zKBAd.cn2fu(b7egvuELbhX59K);
                                    zKBAd.baBvqf(pGzD6265.uTIfLNK0());
                                    zKBAd.oFBLnx7(pGzD6265);
                                    zKBAd.supclA(cWlPQz9u);
                                    zKBAd.gOqrBax((androidx.compose.ui.platform.TPlO3) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.zDWsfFRp()));
                                    zKBAd.gbFHS2((androidx.compose.ui.platform.SvaBAkIt) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.rJCQt16()));
                                    zKBAd.dhljW((eypyc9v.MY3jR) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.zPJpxWz()));
                                    zKBAd.oqgjooY(lksRT6);
                                    zKBAd.wZvYQ(!z17);
                                    zKBAd.akPTh9t(z14);
                                    objSgXstV9 = sFMiYaMK94T.sgXstV();
                                    if (objSgXstV9 == mY3jR.eszJ2B0a()) {
                                        objSgXstV9 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                                        sFMiYaMK94T.z3luKc(objSgXstV9);
                                    }
                                    qLaNltKDEszJ2B0a = ((androidx.compose.runtime.AliKj1I) objSgXstV9).eszJ2B0a();
                                    objSgXstV10 = sFMiYaMK94T.sgXstV();
                                    if (objSgXstV10 == mY3jR.eszJ2B0a()) {
                                        objSgXstV10 = androidx.compose.foundation.relocation.LNd998w.eszJ2B0a();
                                        sFMiYaMK94T.z3luKc(objSgXstV10);
                                    }
                                    aAnYcst3 = (androidx.compose.foundation.relocation.AAnYcst) objSgXstV10;
                                    androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                    boolean zANB31q9 = sFMiYaMK94T.aNB31q(pGzD6265);
                                    z21 = z14;
                                    i52 = i49 & 7168;
                                    i53 = i49;
                                    if (i52 == 2048) {
                                        z22 = true;
                                    } else {
                                        z22 = false;
                                    }
                                    boolean z51 = zANB31q9 | z22;
                                    i54 = i53 & 57344;
                                    if (i54 == 16384) {
                                        z23 = true;
                                    } else {
                                        z23 = false;
                                    }
                                    boolean zANB31q10 = z51 | z23 | sFMiYaMK94T.aNB31q(fsJiNjAN);
                                    if (i51 == 4) {
                                        z24 = true;
                                    } else {
                                        z24 = false;
                                    }
                                    boolean z52 = z24 | zANB31q10;
                                    i55 = (i53 & 112) ^ 48;
                                    if (i55 > 32 || !sFMiYaMK94T.mTWLV(o5z56vt6EszJ2B0a)) {
                                        o5z56vt7 = o5z56vt6EszJ2B0a;
                                        if ((i53 & 48) != 32) {
                                            z25 = false;
                                        }
                                        zANB31q = z52 | z25 | sFMiYaMK94T.aNB31q(afGFIAEszJ2B0a) | sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a) | sFMiYaMK94T.aNB31q(aAnYcst3) | sFMiYaMK94T.aNB31q(zKBAd);
                                        objSgXstV11 = sFMiYaMK94T.sgXstV();
                                        if (!zANB31q || objSgXstV11 == mY3jR.eszJ2B0a()) {
                                            objSgXstV11 = new HicDZW(pGzD6265, z21, z17, fsJiNjAN, cWlPQz9u, o5z56vt7, afGFIAEszJ2B0a, zKBAd, qLaNltKDEszJ2B0a, aAnYcst3);
                                            cWlPQz9u2 = cWlPQz9u;
                                            afGFIA = afGFIAEszJ2B0a;
                                            aAnYcst4 = aAnYcst3;
                                            zKBAd2 = zKBAd;
                                            sFMiYaMK94T.z3luKc(objSgXstV11);
                                        } else {
                                            cWlPQz9u2 = cWlPQz9u;
                                            aAnYcst4 = aAnYcst3;
                                            zKBAd2 = zKBAd;
                                            afGFIA = afGFIAEszJ2B0a;
                                        }
                                        androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = BgOcqi.eszJ2B0a(mY3jR2, z21, lksRT6, vVpVRy2, (Function1) objSgXstV11);
                                        if (z21 != 0 || z17) {
                                            z26 = false;
                                        } else {
                                            z26 = true;
                                        }
                                        qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(Boolean.valueOf(z26), sFMiYaMK94T, 0);
                                        Unit unit = Unit.INSTANCE;
                                        boolean zMTWLV3 = sFMiYaMK94T.mTWLV(qwG7ExJJAM6dcNA) | sFMiYaMK94T.aNB31q(
                                        /*  JADX ERROR: Method code generation error
                                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x067f: ARITH (r42v3 'zMTWLV3' boolean) = (wrap boolean:0x0679: ARITH (wrap boolean:0x0673: ARITH (wrap boolean:0x066b: INVOKE (r5v1 'sFMiYaMK94T' androidx.compose.runtime.SFMiYa), (r4v16 'qwG7ExJJAM6dcNA' androidx.compose.runtime.QwG7ExJ) INTERFACE call: androidx.compose.runtime.SFMiYa.mTWLV(java.lang.Object):boolean A[MD:(java.lang.Object):boolean (m), WRAPPED]) | (wrap boolean:0x066f: INVOKE (r5v1 'sFMiYaMK94T' androidx.compose.runtime.SFMiYa), (r50v5 java.lang.Object) INTERFACE call: androidx.compose.runtime.SFMiYa.aNB31q(java.lang.Object):boolean A[MD:(java.lang.Object):boolean (m), WRAPPED]) A[DONT_WRAP, WRAPPED]) | (wrap boolean:0x0675: INVOKE (r5v1 'sFMiYaMK94T' androidx.compose.runtime.SFMiYa), (r53v5 java.lang.Object) INTERFACE call: androidx.compose.runtime.SFMiYa.aNB31q(java.lang.Object):boolean A[MD:(java.lang.Object):boolean (m), WRAPPED]) A[DONT_WRAP, WRAPPED]) | (wrap boolean:0x067b: INVOKE (r5v1 'sFMiYaMK94T' androidx.compose.runtime.SFMiYa), (r8v9 'zKBAd2' androidx.compose.foundation.text.selection.ZKBAd) INTERFACE call: androidx.compose.runtime.SFMiYa.aNB31q(java.lang.Object):boolean A[MD:(java.lang.Object):boolean (m), WRAPPED]) A[DECLARE_VAR] in method: androidx.compose.foundation.text.JQAVH.eszJ2B0a(androidx.compose.ui.text.input.CWlPQz9u, kotlin.jvm.functions.Function1, androidx.compose.ui.JQAVH, androidx.compose.ui.text.ZTkvew3, androidx.compose.ui.text.input.B7egvu, kotlin.jvm.functions.Function1, androidx.compose.foundation.interaction.VVpVRy, androidx.compose.ui.graphics.BcXKTU, boolean, int, int, androidx.compose.ui.text.input.O5Z56VT6, androidx.compose.foundation.text.RkdvoZ, boolean, boolean, kotlin.jvm.functions.Function3, androidx.compose.runtime.SFMiYa, int, int, int):void, file: classes7.dex
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r50v5 java.lang.Object
                                            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                                            */
                                        /*
                                            Method dump skipped, instruction units count: 2641
                                            To view this dump change 'Code comments level' option to 'DEBUG'
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.JQAVH.eszJ2B0a(androidx.compose.ui.text.input.CWlPQz9u, kotlin.jvm.functions.Function1, androidx.compose.ui.JQAVH, androidx.compose.ui.text.ZTkvew3, androidx.compose.ui.text.input.B7egvu, kotlin.jvm.functions.Function1, androidx.compose.foundation.interaction.VVpVRy, androidx.compose.ui.graphics.BcXKTU, boolean, int, int, androidx.compose.ui.text.input.O5Z56VT6, androidx.compose.foundation.text.RkdvoZ, boolean, boolean, kotlin.jvm.functions.Function3, androidx.compose.runtime.SFMiYa, int, int, int):void");
                                    }

                                    public static final void ivfTYNl(androidx.compose.foundation.text.selection.ZKBAd zKBAd, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                                        int i11;
                                        androidx.compose.ui.text.LNd998w lNd998wYdGaB1bU;
                                        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1436003720);
                                        if ((i10 & 6) == 0) {
                                            i11 = (sFMiYaMK94T.aNB31q(zKBAd) ? 4 : 2) | i10;
                                        } else {
                                            i11 = i10;
                                        }
                                        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
                                            sFMiYaMK94T.qLLw0g();
                                        } else {
                                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                                androidx.compose.runtime.Gyx10a.rrOpSI(-1436003720, i11, -1, "androidx.compose.foundation.text.TextFieldCursorHandle (CoreTextField.kt:1189)");
                                            }
                                            PGzD6265 pGzD6265MyMyVU = zKBAd.myMyVU();
                                            if (pGzD6265MyMyVU == null || !pGzD6265MyMyVU.jAM6dcNA() || (lNd998wYdGaB1bU = zKBAd.ydGaB1bU()) == null || lNd998wYdGaB1bU.length() <= 0) {
                                                sFMiYaMK94T.rJCQt16(-284257090);
                                                sFMiYaMK94T.uYRSwDm();
                                            } else {
                                                sFMiYaMK94T.rJCQt16(-285446808);
                                                boolean zMTWLV = sFMiYaMK94T.mTWLV(zKBAd);
                                                Object objSgXstV = sFMiYaMK94T.sgXstV();
                                                if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                                    objSgXstV = zKBAd.jAM6dcNA();
                                                    sFMiYaMK94T.z3luKc(objSgXstV);
                                                }
                                                UvR31Td uvR31Td = (UvR31Td) objSgXstV;
                                                long jNyeBEo = zKBAd.nyeBEo((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl()));
                                                boolean zBsO5Vo = sFMiYaMK94T.bsO5Vo(jNyeBEo);
                                                Object objSgXstV2 = sFMiYaMK94T.sgXstV();
                                                if (zBsO5Vo || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                                    objSgXstV2 = new NUIvmoc(jNyeBEo);
                                                    sFMiYaMK94T.z3luKc(objSgXstV2);
                                                }
                                                androidx.compose.foundation.text.selection.HicDZW hicDZW = (androidx.compose.foundation.text.selection.HicDZW) objSgXstV2;
                                                androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                                                boolean zANB31q = sFMiYaMK94T.aNB31q(uvR31Td) | sFMiYaMK94T.aNB31q(zKBAd);
                                                Object objSgXstV3 = sFMiYaMK94T.sgXstV();
                                                if (zANB31q || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                                    objSgXstV3 = new O5Z56VT6(uvR31Td, zKBAd, null);
                                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                                }
                                                androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.input.pointer.BgOcqi.zDWsfFRp(mY3jR, uvR31Td, (Function2) objSgXstV3);
                                                boolean zBsO5Vo2 = sFMiYaMK94T.bsO5Vo(jNyeBEo);
                                                Object objSgXstV4 = sFMiYaMK94T.sgXstV();
                                                if (zBsO5Vo2 || objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                                    objSgXstV4 = new AXWzg4r(jNyeBEo);
                                                    sFMiYaMK94T.z3luKc(objSgXstV4);
                                                }
                                                androidx.compose.foundation.text.MY3jR.eszJ2B0a(hicDZW, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp, false, (Function1) objSgXstV4, 1, null), 0L, sFMiYaMK94T, 0, 4);
                                                sFMiYaMK94T.uYRSwDm();
                                            }
                                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                                            }
                                        }
                                        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                                        if (oTtpwHNyeBEo != null) {
                                            oTtpwHNyeBEo.eszJ2B0a(new JmXmcSi(zKBAd, i10));
                                        }
                                    }

                                    public static final void jAM6dcNA(PGzD6265 pGzD6265, androidx.compose.ui.focus.LksRT6 lksRT6, boolean z10) {
                                        KPH7ZX6 kph7zx6OZ7qYn;
                                        if (!pGzD6265.ivfTYNl()) {
                                            lksRT6.dUI84();
                                        } else {
                                            if (!z10 || (kph7zx6OZ7qYn = pGzD6265.oZ7qYn()) == null) {
                                                return;
                                            }
                                            kph7zx6OZ7qYn.show();
                                        }
                                    }

                                    public static final androidx.compose.ui.JQAVH mTWLV(androidx.compose.ui.JQAVH jqavh, PGzD6265 pGzD6265, androidx.compose.foundation.text.selection.ZKBAd zKBAd) {
                                        return androidx.compose.ui.input.key.MY3jR.aXYSYCVY(jqavh, new Jg4Z0Io9(pGzD6265, zKBAd));
                                    }

                                    public static final void rJCQt16(androidx.compose.ui.text.input.FsJiNjAN fsJiNjAN, PGzD6265 pGzD6265, androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u, androidx.compose.ui.text.input.O5Z56VT6 o5z56vt6, androidx.compose.ui.text.input.AfGFIA afGFIA) {
                                        pGzD6265.gA0EO(QLaNltKD.eszJ2B0a.oZ7qYn(fsJiNjAN, cWlPQz9u, pGzD6265.uYRSwDm(), o5z56vt6, pGzD6265.uTIfLNK0(), pGzD6265.q1ORKN()));
                                        yxejkub(pGzD6265, cWlPQz9u, afGFIA);
                                    }

                                    public static final Object uTIfLNK0(androidx.compose.foundation.relocation.AAnYcst aAnYcst, androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u, UjGBKKw ujGBKKw, androidx.compose.ui.text.QLaNltKD qLaNltKD, androidx.compose.ui.text.input.AfGFIA afGFIA, Continuation continuation) {
                                        fu36n3.HicDZW hicDZWZDWsfFRp;
                                        int iAXYSYCVY = afGFIA.aXYSYCVY(androidx.compose.ui.text.Kuh1mAB7.qLLw0g(cWlPQz9u.dUI84()));
                                        if (iAXYSYCVY < qLaNltKD.q1ORKN().zPJpxWz().length()) {
                                            hicDZWZDWsfFRp = qLaNltKD.zDWsfFRp(iAXYSYCVY);
                                        } else {
                                            hicDZWZDWsfFRp = iAXYSYCVY != 0 ? qLaNltKD.zDWsfFRp(iAXYSYCVY - 1) : new fu36n3.HicDZW(0.0f, 0.0f, 1.0f, fxz8mb.NUIvmoc.osx7Pl0E(YcaGN.aXYSYCVY(ujGBKKw.zPJpxWz(), ujGBKKw.eszJ2B0a(), ujGBKKw.aXYSYCVY(), null, 0, 24, null)));
                                        }
                                        Object objEszJ2B0a = aAnYcst.eszJ2B0a(hicDZWZDWsfFRp, continuation);
                                        return objEszJ2B0a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEszJ2B0a : Unit.INSTANCE;
                                    }

                                    public static final void uYRSwDm(PGzD6265 pGzD6265) {
                                        androidx.compose.ui.text.input.VX4rr vX4rrDUI84 = pGzD6265.dUI84();
                                        if (vX4rrDUI84 != null) {
                                            QLaNltKD.eszJ2B0a.osx7Pl0E(vX4rrDUI84, pGzD6265.uYRSwDm(), pGzD6265.uTIfLNK0());
                                        }
                                        pGzD6265.gA0EO(null);
                                    }

                                    public static final void yxejkub(PGzD6265 pGzD6265, androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u, androidx.compose.ui.text.input.AfGFIA afGFIA) {
                                        androidx.compose.runtime.snapshots.Lx1jI.MY3jR mY3jR = androidx.compose.runtime.snapshots.Lx1jI.ivfTYNl;
                                        androidx.compose.runtime.snapshots.Lx1jI lx1jIZDWsfFRp = mY3jR.zDWsfFRp();
                                        Function1 function1OZ7qYn = lx1jIZDWsfFRp != null ? lx1jIZDWsfFRp.oZ7qYn() : null;
                                        androidx.compose.runtime.snapshots.Lx1jI lx1jIOsx7Pl0E = mY3jR.osx7Pl0E(lx1jIZDWsfFRp);
                                        try {
                                            B7egvu b7egvuZPJpxWz = pGzD6265.zPJpxWz();
                                            if (b7egvuZPJpxWz == null) {
                                                return;
                                            }
                                            androidx.compose.ui.text.input.VX4rr vX4rrDUI84 = pGzD6265.dUI84();
                                            if (vX4rrDUI84 == null) {
                                                return;
                                            }
                                            androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9Rjljd6i = pGzD6265.rjljd6i();
                                            if (jg4Z0Io9Rjljd6i == null) {
                                                return;
                                            }
                                            QLaNltKD.eszJ2B0a.ivfTYNl(cWlPQz9u, pGzD6265.bsO5Vo(), b7egvuZPJpxWz.osx7Pl0E(), jg4Z0Io9Rjljd6i, vX4rrDUI84, pGzD6265.ivfTYNl(), afGFIA);
                                            Unit unit = Unit.INSTANCE;
                                        } finally {
                                            mY3jR.uTIfLNK0(lx1jIZDWsfFRp, lx1jIOsx7Pl0E, function1OZ7qYn);
                                        }
                                    }

                                    public static final void zDWsfFRp(androidx.compose.foundation.text.selection.ZKBAd zKBAd, boolean z10, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                                        int i11;
                                        B7egvu b7egvuZPJpxWz;
                                        androidx.compose.ui.text.QLaNltKD qLaNltKDOsx7Pl0E;
                                        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(626339208);
                                        if ((i10 & 6) == 0) {
                                            i11 = (sFMiYaMK94T.aNB31q(zKBAd) ? 4 : 2) | i10;
                                        } else {
                                            i11 = i10;
                                        }
                                        if ((i10 & 48) == 0) {
                                            i11 |= sFMiYaMK94T.rtsRj(z10) ? 32 : 16;
                                        }
                                        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
                                            sFMiYaMK94T.qLLw0g();
                                        } else {
                                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                                androidx.compose.runtime.Gyx10a.rrOpSI(626339208, i11, -1, "androidx.compose.foundation.text.SelectionToolbarAndHandles (CoreTextField.kt:1146)");
                                            }
                                            if (z10) {
                                                sFMiYaMK94T.rJCQt16(-1286242594);
                                                PGzD6265 pGzD6265MyMyVU = zKBAd.myMyVU();
                                                androidx.compose.ui.text.QLaNltKD qLaNltKD = null;
                                                if (pGzD6265MyMyVU != null && (b7egvuZPJpxWz = pGzD6265MyMyVU.zPJpxWz()) != null && (qLaNltKDOsx7Pl0E = b7egvuZPJpxWz.osx7Pl0E()) != null) {
                                                    PGzD6265 pGzD6265MyMyVU2 = zKBAd.myMyVU();
                                                    if (!(pGzD6265MyMyVU2 != null ? pGzD6265MyMyVU2.mK94T() : true)) {
                                                        qLaNltKD = qLaNltKDOsx7Pl0E;
                                                    }
                                                }
                                                if (qLaNltKD == null) {
                                                    sFMiYaMK94T.rJCQt16(-1285984396);
                                                } else {
                                                    sFMiYaMK94T.rJCQt16(-1285984395);
                                                    if (androidx.compose.ui.text.Kuh1mAB7.oZ7qYn(zKBAd.aNB31q().dUI84())) {
                                                        sFMiYaMK94T.rJCQt16(-1679637798);
                                                        sFMiYaMK94T.uYRSwDm();
                                                    } else {
                                                        sFMiYaMK94T.rJCQt16(-1680616096);
                                                        int iAXYSYCVY = zKBAd.d3penA().aXYSYCVY(androidx.compose.ui.text.Kuh1mAB7.uYRSwDm(zKBAd.aNB31q().dUI84()));
                                                        int iAXYSYCVY2 = zKBAd.d3penA().aXYSYCVY(androidx.compose.ui.text.Kuh1mAB7.rjljd6i(zKBAd.aNB31q().dUI84()));
                                                        androidx.compose.ui.text.style.HicDZW hicDZWELbhX59K = qLaNltKD.eLbhX59K(iAXYSYCVY);
                                                        androidx.compose.ui.text.style.HicDZW hicDZWELbhX59K2 = qLaNltKD.eLbhX59K(Math.max(iAXYSYCVY2 - 1, 0));
                                                        PGzD6265 pGzD6265MyMyVU3 = zKBAd.myMyVU();
                                                        if (pGzD6265MyMyVU3 == null || !pGzD6265MyMyVU3.n84TFkA9()) {
                                                            sFMiYaMK94T.rJCQt16(-1679975078);
                                                            sFMiYaMK94T.uYRSwDm();
                                                        } else {
                                                            sFMiYaMK94T.rJCQt16(-1680216289);
                                                            androidx.compose.foundation.text.selection.EY5bX.eszJ2B0a(true, hicDZWELbhX59K, zKBAd, sFMiYaMK94T, ((i11 << 6) & 896) | 6);
                                                            sFMiYaMK94T.uYRSwDm();
                                                        }
                                                        PGzD6265 pGzD6265MyMyVU4 = zKBAd.myMyVU();
                                                        if (pGzD6265MyMyVU4 == null || !pGzD6265MyMyVU4.oyaOvpOs()) {
                                                            sFMiYaMK94T.rJCQt16(-1679655654);
                                                            sFMiYaMK94T.uYRSwDm();
                                                        } else {
                                                            sFMiYaMK94T.rJCQt16(-1679895904);
                                                            androidx.compose.foundation.text.selection.EY5bX.eszJ2B0a(false, hicDZWELbhX59K2, zKBAd, sFMiYaMK94T, ((i11 << 6) & 896) | 6);
                                                            sFMiYaMK94T.uYRSwDm();
                                                        }
                                                        sFMiYaMK94T.uYRSwDm();
                                                    }
                                                    PGzD6265 pGzD6265MyMyVU5 = zKBAd.myMyVU();
                                                    if (pGzD6265MyMyVU5 != null) {
                                                        if (zKBAd.rrOpSI()) {
                                                            pGzD6265MyMyVU5.f4bPf(false);
                                                        }
                                                        if (pGzD6265MyMyVU5.ivfTYNl()) {
                                                            if (pGzD6265MyMyVU5.rtsRj()) {
                                                                zKBAd.qCP0O();
                                                            } else {
                                                                zKBAd.m7KrVcu();
                                                            }
                                                        }
                                                        Unit unit = Unit.INSTANCE;
                                                    }
                                                }
                                                sFMiYaMK94T.uYRSwDm();
                                                sFMiYaMK94T.uYRSwDm();
                                            } else {
                                                sFMiYaMK94T.rJCQt16(651305535);
                                                sFMiYaMK94T.uYRSwDm();
                                                zKBAd.m7KrVcu();
                                            }
                                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                                            }
                                        }
                                        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                                        if (oTtpwHNyeBEo != null) {
                                            oTtpwHNyeBEo.eszJ2B0a(new Gyx10a(zKBAd, z10, i10));
                                        }
                                    }
                                }
